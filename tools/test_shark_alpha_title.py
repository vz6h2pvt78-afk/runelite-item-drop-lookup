import hashlib
import json
from pathlib import Path
import unittest
from build_monster_locations import templates

ROOT = Path(__file__).resolve().parents[1]
class SharkAlphaTitleTest(unittest.TestCase):
    def setUp(self):
        self.proof=json.loads((ROOT/"tools/fixtures/source_corrections/shark-alpha-title-review.json").read_text(encoding="utf8"))

    def test_exact_move_log_and_beta_identity_prove_old_title_lineage(self):
        p=self.proof
        self.assertEqual(("Shark (Sailing)","Shark (Sailing alpha)",15226271),(p["oldTitle"],p["targetTitle"],p["revisionId"]))
        self.assertEqual(p["wikitextSha256"],hashlib.sha256(p["wikitext"].encode()).hexdigest())
        log=p["moveLog"]
        self.assertEqual((929420,573487,15226271,"move","move","2026-06-05T18:39:11Z"),
                         tuple(log[k] for k in ("logid","logpage","revid","type","action","timestamp")))
        self.assertEqual(p["oldTitle"],log["title"])
        self.assertEqual({"target_ns":0,"target_title":p["targetTitle"],"suppressredirect":True},log["params"])
        self.assertTrue(p["wikitext"].startswith("{{Sailing Beta Content|alpha}}"))
        switches=[params for _,_,kind,params,_ in templates(p["wikitext"]) if kind=="switch infobox"]
        self.assertEqual(1,len(switches))
        switch=switches[0]
        self.assertEqual(("In combat","Defeated"),(switch["text1"],switch["text2"]))
        boxes={kind:params for key in ("item1","item2") for _,_,kind,params,_ in templates(switch[key])
               if kind in {"infobox monster","infobox npc"}}
        self.assertEqual("beta15039",boxes["infobox monster"]["id"])
        self.assertEqual("beta15040",boxes["infobox npc"]["id"])
        self.assertEqual("https://oldschool.runescape.wiki/w/Shark_(Sailing_alpha)?oldid=15226271",p["sourceUrl"])

    def test_full_thirteen_row_fingerprint_and_raw_snapshot_are_preserved(self):
        p=self.proof
        raw_path=ROOT/"src/main/resources/wiki_monster_drops.json"
        self.assertEqual(p["rawDropsSha256"],hashlib.sha256(raw_path.read_bytes().replace(b"\r\n",b"\n")).hexdigest())
        raw=json.loads(raw_path.read_text(encoding="utf8"))
        rows=[r for r in raw if r["monsterName"]==p["oldTitle"]]
        primary=[dict(itemName=v["name"],monsterName=p["oldTitle"],quantity=v["quantity"],dropRate=v["rarity"],notes="")
                 for _,_,kind,v,_ in templates(p["wikitext"]) if kind=="dropsline"]
        ordered=lambda x:sorted(x,key=lambda r:r["itemName"])
        self.assertEqual(13,len(rows))
        self.assertEqual(ordered(p["rawRows"]),ordered(rows))
        self.assertEqual(ordered(primary),ordered(rows))
        self.assertEqual(1,sum(r["itemName"]=="Raw seal meat" for r in rows))
        self.assertTrue(any(r["monsterName"]=="Great white shark" for r in raw))

if __name__=="__main__":
    unittest.main()
