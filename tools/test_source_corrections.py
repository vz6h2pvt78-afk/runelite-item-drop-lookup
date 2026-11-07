import json
from pathlib import Path
import unittest
from build_shop_sources import parse_shop_page
from test_shop_currencies import synthetic_html, metadata, icon
from build_superior_spawn import build

ROOT = Path(__file__).resolve().parents[1]


class SourceCorrectionTest(unittest.TestCase):
    def test_reclaim_service_is_not_imported_as_acquisition(self):
        for name in ("Lost Property shop", "Lost Property shop (Lumbridge)"):
            self.assertEqual([], parse_shop_page(name, metadata("Coins"), synthetic_html(icon("Coins") + "500")))
        self.assertEqual("500 coins", parse_shop_page("Ordinary shop", metadata("Coins"), synthetic_html(icon("Coins") + "500"))[0]["cost"])

    def test_equipment_store_tables_keep_tokkul_and_discount_conditions(self):
        pages = json.loads((ROOT / "tools/fixtures/source_corrections/superior-and-tzhaar.json").read_text(encoding="utf8"))["query"]["pages"]
        for page in pages:
            if "Equipment Store" not in page["title"]:
                continue
            wiki = page["revisions"][0]["slots"]["main"]["content"]
            self.assertIn("|currency=Tokkul", wiki)
            # Isolated purchase table (the GE column contains a different number).
            html = synthetic_html(icon("Tokkul") + "90,000", "Obsidian cape")
            row = parse_shop_page(page["title"], wiki, html)[0]
            self.assertEqual("90,000 Tokkul", row["cost"])

    def test_all_bundled_superiors_have_exact_spawn_context_without_changing_rates(self):
        data = build()
        self.assertEqual(data, json.loads((ROOT / "src/main/resources/superior_spawn_context.json").read_text(encoding="utf8")))
        names = {f["monsterName"] for f in data["facts"]}
        self.assertEqual(36, len(names))
        self.assertTrue({"Insatiable Bloodveld", "Insatiable mutated Bloodveld", "Night beast", "Colossal Hydra"} <= names)
        self.assertFalse({"Bloodveld", "Mutated Bloodveld", "Bloodthirsty bloodveld", "Blood-starved venator"} & names)
        for fact in data["facts"]:
            self.assertEqual("ENCOUNTER_CONTEXT", fact["appliesTo"])
            self.assertIn("may spawn", fact["text"].lower())
            self.assertIn("unlocked and enabled", fact["text"])
            self.assertNotIn("1/200", fact["text"])
            self.assertNotIn("dropSignature", fact)

    def test_prerelease_exclusions_are_confirmed_by_page_marker_and_beta_ids(self):
        fixture = ROOT / "tools/fixtures/source_corrections/beta-matched-pages.json"
        pages = json.loads(fixture.read_text(encoding="utf8"))["query"]["pages"]
        self.assertEqual(22, len(pages))
        for page in pages:
            raw = page["revisions"][0]["slots"]["main"]["content"]
            self.assertRegex(raw, r"^\{\{Sailing Beta Content")
            self.assertRegex(raw, r"\|id[^=]*=\s*beta")
