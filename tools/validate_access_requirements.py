"""Read-only validation of the reviewed requirements sidecar and exact bindings."""
from collections import Counter
from datetime import datetime
import json
from pathlib import Path
import re
from urllib.parse import parse_qs, unquote, urlparse

ROOT = Path(__file__).resolve().parents[1]
SCOPES = {"MONSTER", "LOCATION", "ITEM"}
APPLICABILITY = {"PROTECTION", "FINISHING", "COMBAT", "ACCESS", "TASK_ELIGIBILITY", "ITEM_DROP", "ENCOUNTER_CONTEXT", "ACTIVITY_CONTEXT", "DROP_CONTEXT"}
TYPES = {"SKILL", "ACTIVE_TASK", "QUEST", "EQUIPMENT", "CONTEXT", "UNLOCK"}


def norm(value):
    return re.sub(r"\s+", " ", str(value or "").replace("_", " ").replace("\u2019", "'")).strip().casefold()


def validate(data, locations, drops, *, require_item_signatures=False):
    errors = []
    if not isinstance(data, dict) or data.get("schemaVersion") != 1 or not isinstance(data.get("facts"), list):
        return ["Unsupported or malformed requirements dataset"]
    try:
        stamp = datetime.fromisoformat(data.get("checkedAt", "").replace("Z", "+00:00"))
        if stamp.tzinfo is None:
            raise ValueError("Missing timezone")
    except (ValueError, TypeError, AttributeError):
        errors.append("Missing or invalid checkedAt timestamp")
    by_id = {row["id"]: row for row in locations["locations"]}
    known_monsters = {norm(row.get("monsterName")) for row in drops} | {
        norm(row.get("monsterName")) for row in by_id.values()}
    known_items = {(norm(row.get("monsterName")), norm(row.get("itemName"))) for row in drops}
    identity_fields = ('monsterName','itemName','quantity','dropRate','notes')
    raw_rows = Counter(tuple(row.get(k) for k in identity_fields) for row in drops)
    ids = set()
    allowed = {"id", "monsterName", "scope", "locationId", "itemName", "appliesTo", "type", "text", "skill", "level", "evidence", "dropSignature", "groupRewardRole", "perRoll"}
    for index, fact in enumerate(data["facts"]):
        if not isinstance(fact, dict):
            errors.append(f"Fact {index}: not an object")
            continue
        label = fact.get("id", f"index {index}")
        def fail(reason):
            errors.append(f"{label}: {reason}")
        if fact.get("appliesTo") == "PROTECTION" and (fact.get("scope") != "MONSTER" or fact.get("type") not in {"EQUIPMENT", "CONTEXT"}):
            fail("Protection must be a monster equipment or mitigation fact")
        if fact.get("appliesTo") == "FINISHING" and (fact.get("scope") != "MONSTER" or fact.get("type") != "EQUIPMENT"):
            fail("Finishing must be a monster equipment fact")
        item_roll = (fact.get("scope"), fact.get("appliesTo"), fact.get("type")) == ("ITEM", "DROP_CONTEXT", "CONTEXT") and fact.get("perRoll") is True and "dropSignature" in fact
        if "perRoll" in fact and not item_roll:
            fail("Per-roll basis requires an exact item drop context")
        if fact.get("appliesTo") == "DROP_CONTEXT" and not (item_roll or (fact.get("scope") == "MONSTER" and fact.get("type") == "CONTEXT")):
            fail("Drop context must be a monster context or an exact per-roll item context, not an access requirement")
        if "groupRewardRole" in fact:
            if (fact.get("scope"),fact.get("appliesTo"),fact.get("type")) != ("ITEM","ITEM_DROP","CONTEXT") or (
                    fact["groupRewardRole"] not in {"TOP_DAMAGE","OTHER_ELIGIBLE","PER_KILL_UNIQUE"} or "dropSignature" not in fact):
                fail("Group reward must have an exact item drop context")
        if set(fact) - allowed:
            fail("Unsupported fields (variant constraints must never be silently ignored)")
        for key in ("id", "monsterName", "text"):
            if not isinstance(fact.get(key), str) or not fact[key].strip():
                fail(f"Missing {key}")
        if not isinstance(label, str):
            fail("Invalid id")
            continue
        if label in ids:
            fail("Duplicate id")
        ids.add(label)
        monster = norm(fact.get("monsterName"))
        if monster not in known_monsters:
            fail("Unknown exact monster page")
        if fact.get("scope") not in SCOPES or fact.get("appliesTo") not in APPLICABILITY or fact.get("type") not in TYPES:
            fail("Invalid scope, applicability or type")
        if bool(fact.get("locationId")) != (fact.get("scope") == "LOCATION"):
            fail("locationId must appear only and always with LOCATION scope")
        if bool(fact.get("itemName")) != (fact.get("scope") == "ITEM"):
            fail("itemName must appear only and always with ITEM scope")
        if fact.get("scope") == "LOCATION":
            location = by_id.get(fact.get("locationId"))
            if location is None or norm(location.get("monsterName")) != monster:
                fail("Dangling location reference or monster mismatch; re-review after location regeneration")
        if fact.get("scope") == "ITEM":
            if (monster, norm(fact.get("itemName"))) not in known_items:
                fail("Unknown exact monster/item pair")
            if fact.get("appliesTo") not in {"ITEM_DROP","ACCESS"} and not item_roll:
                fail("ITEM facts must describe a drop condition or bound source access")
        item_access = fact.get("scope") == "ITEM" and fact.get("appliesTo") == "ACCESS"
        if item_access != (fact.get("type") == "UNLOCK"):
            fail("Item-specific ACCESS must be a verified UNLOCK")
        signature = fact.get("dropSignature")
        if "dropSignature" in fact or item_access or (require_item_signatures and fact.get("scope") == "ITEM"):
            keys = {"quantity", "dropRate", "notes"} | ({"verifiedLocationId","dropVersion"} if item_access else set())
            if (fact.get("scope") != "ITEM" or not isinstance(signature, dict)
                    or not isinstance(fact.get("monsterName"),str) or not isinstance(fact.get("itemName"),str)
                    or set(signature) != keys or not all(isinstance(v,str) for v in signature.values())):
                fail("Invalid or missing exact drop signature")
            elif raw_rows[(fact["monsterName"],fact["itemName"],signature["quantity"],signature["dropRate"],signature["notes"])] != 1:
                fail("Orphaned or ambiguous exact drop signature")
            elif item_access:
                values = (fact["monsterName"], fact["itemName"], signature["quantity"], signature["dropRate"], signature["notes"])
                bindings = [b for b in locations.get("dropBindings",[]) if tuple(b.get(k) for k in identity_fields) == values]
                location_id = signature["verifiedLocationId"]
                if (not signature["dropVersion"] or location_id not in by_id or by_id[location_id].get("monsterName") != fact["monsterName"]
                        or len(bindings) != 1 or bindings[0]["locationIds"] != [location_id]
                        or bindings[0].get("dropVersions") != [signature["dropVersion"]]):
                    fail("Item unlock must resolve to exactly one location and drop version")
        if fact.get("type") == "SKILL":
            if not isinstance(fact.get("skill"), str) or not fact["skill"].strip() or type(fact.get("level")) is not int or not 1 <= fact["level"] <= 99:
                fail("Invalid skill requirement")
        elif "skill" in fact or "level" in fact:
            fail("Skill metadata on a non-skill fact")
        evidence = fact.get("evidence")
        if not isinstance(evidence, list) or not evidence:
            fail("Missing provenance")
            continue
        for source in evidence:
            if not isinstance(source, dict) or not isinstance(source.get("page"), str) or not source["page"].strip() or type(source.get("revisionId")) is not int or source["revisionId"] <= 0:
                fail("Malformed provenance")
                continue
            url = urlparse(str(source.get("sourceUrl", "")))
            if (url.scheme != "https" or url.netloc != "oldschool.runescape.wiki" or not url.path.startswith("/w/")
                    or norm(unquote(url.path[3:])) != norm(source["page"])
                    or parse_qs(url.query) != {"oldid": [str(source["revisionId"])]} or url.fragment):
                fail("Evidence URL must identify the exact Wiki page and revision")
    return errors


def main():
    resources = ROOT / "src/main/resources"
    read = lambda name: json.loads((resources / name).read_text(encoding="utf-8"))
    data = read("access_requirements.json")
    supplements = ["superior_spawn_context.json", "reviewed_slayer_access.json", "shark_bounty_access.json", "ocean_bounty_access.json", "item_access.json", "lair_access.json", "group_reward_access.json", "sentinel_spawn_context.json", "sentinel_regular_rolls.json", "superior_regular_rolls.json", "brittle_key_conditions.json", "crystal_shard_conditions.json", "elite_clue_conditions.json"]
    locations, drops = read("monster_locations.json"), read("wiki_monster_drops.json")
    errors = []
    for name in supplements:
        extra = read(name)
        errors.extend(validate(extra, locations, drops, require_item_signatures=name in {'ocean_bounty_access.json','item_access.json','group_reward_access.json'}))
        data["facts"].extend(extra["facts"])
    errors += validate(data, locations, drops)
    for error in errors:
        print(error)
    print(f"Validated {len(data.get('facts', []))} access facts: {len(errors)} error(s)")
    return bool(errors)


if __name__ == "__main__":
    raise SystemExit(main())
