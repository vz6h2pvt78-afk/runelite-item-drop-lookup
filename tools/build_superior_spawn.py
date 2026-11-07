"""Exact superior spawn context from the pinned Wiki roster; no rate conversion."""
import argparse
import json
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
PRIMARY = ROOT / "tools/fixtures/source_corrections/superior-and-tzhaar.json"
OUTPUT = ROOT / "src/main/resources/superior_spawn_context.json"
TEXT = ("Superior Slayer monster. May spawn when its regular counterpart is killed on a matching "
        "Slayer task with Bigger and Badder unlocked and enabled.")


def build():
    pages = json.loads(PRIMARY.read_text(encoding="utf8"))["query"]["pages"]
    page = next(p for p in pages if p["title"] == "Superior slayer monster")
    revision = page["revisions"][0]
    if revision["revid"] != 15389037:
        raise ValueError("Re-review changed superior primary")
    raw = revision["slots"]["main"]["content"]
    for required in ("as long as ''Bigger and Badder'' is enabled",
                     "player slew the monster on a corresponding Slayer task",
                     "can still be attacked by the player who spawned it after completion of the task",
                     "blood-starved venator"):
        if required not in raw:
            raise ValueError("Missing reviewed superior spawn evidence")
    table = raw.split("==Monsters==")[1].split("==")[0]
    roster = set()
    for block in table.split("|-"):
        links = [x for x in re.findall(r"\[\[([^\]|]+)(?:\|[^\]]*)?\]\]", block) if not x.startswith("File:")]
        if len(links) >= 2:
            roster.add(links[1].casefold())
    drops = json.loads((ROOT / "src/main/resources/wiki_monster_drops.json").read_text(encoding="utf8"))
    names = sorted({r["monsterName"] for r in drops if r["monsterName"].casefold() in roster})
    # Sentinel already has an exact, separately verified spawn fact. The venator
    # exception is not bundled; never silently apply the normal task rule to it.
    if "Blood-starved venator" in names:
        raise ValueError("Review off-task venator exception before adding it")
    names.remove("Basilisk Sentinel")
    if len(names) != 36:
        raise ValueError("Review changed superior roster")
    evidence = [{"page": page["title"], "revisionId": revision["revid"],
                 "sourceUrl": "https://oldschool.runescape.wiki/w/Superior_slayer_monster?oldid=15389037"}]
    return {"schemaVersion": 1, "checkedAt": "2026-11-07T13:30:34Z",
            "facts": [{"id": "superior-" + re.sub(r"[^a-z0-9]+", "-", name.lower()) + "-spawn",
                       "monsterName": name, "scope": "MONSTER", "appliesTo": "ENCOUNTER_CONTEXT",
                       "type": "CONTEXT", "text": TEXT, "evidence": evidence} for name in names]}


if __name__ == "__main__":
    parser = argparse.ArgumentParser()
    parser.add_argument("--check", action="store_true")
    args = parser.parse_args()
    result = json.dumps(build(), ensure_ascii=False, indent=2) + "\n"
    if args.check:
        if OUTPUT.read_text(encoding="utf8") != result:
            raise SystemExit("Superior facts differ from reviewed evidence")
    else:
        OUTPUT.write_text(result, encoding="utf8", newline="\n")
    print("36 reviewed superior spawn facts; existing Sentinel fact retained")
