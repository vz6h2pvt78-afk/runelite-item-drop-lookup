# Third-party notices

The exact legacy source exclusion for Shark (Sailing) is supported by OSRS Wiki
move log 929420 and the retained article revision:
https://oldschool.runescape.wiki/w/Shark_(Sailing_alpha)?oldid=15226271.
The evidence fixture in tools/fixtures/source_corrections/shark-alpha-title-review.json
retains its source URL and raw-row fingerprint. The historical input is preserved;
only its eligibility as an ordinary acquisition source changes.

## OSRS Wiki content

The Wiki-derived resources listed below adapt content by **Old School RuneScape
Wiki contributors**, hosted by Weird Gloop: https://oldschool.runescape.wiki/ .
The Wiki identifies its text license as **Creative Commons
Attribution-NonCommercial-ShareAlike 3.0 Unported**:
https://creativecommons.org/licenses/by-nc-sa/3.0/ .
License text: https://creativecommons.org/licenses/by-nc-sa/3.0/legalcode .
Policy and exceptions: https://meta.weirdgloop.org/w/Licensing .
Earlier revisions and separately licensed material may have different terms;
no blanket claim of BSD licensing is made for Wiki content.

These adaptations normalize names, quantities, rates, markup and locations;
select rows; associate exact drop variants; and add reviewed corrections.
Adaptations of licensed Wiki material retain the same applicable Wiki license,
including attribution, noncommercial and share-alike requirements. Original
plugin code is separately licensed. Neither the factual nature of some fields
nor their conversion to JSON is used to remove source credits or restrictions.

Runtime resources under src/main/resources/:

- `superior_spawn_context.json` adapts the exact named roster and spawn conditions in Superior slayer monster revision 15389037. This adds encounter context without converting drop probabilities or changing drop tables. The separately reviewed Basilisk Sentinel fact remains in use. Primary snapshots are retained in `tools/fixtures/source_corrections/`; those snapshots also support the Lost Property recovery-service exclusion (15349467), exact Sailing prerelease exclusions (each source/item retains its own revision), and Tokkul units for TzHaar-Hur-Tel (15318829), TzHaar-Hur-Zal (15318830), and TzHaar-Mej-Roh (15364315). Raw drop/shop snapshots remain available for audit; excluded records are removed before matching.

- `zenyte_production.json` adapts the creation recipes from Zenyte revision 15357771 and Uncut zenyte revision 15218231. The revision-pinned raw articles and rendered recipe tables are retained in `tools/fixtures/zenyte_production.json`, alongside Zenyte shard revision 15209720. Quantities, separate Crafting levels, boostability, the cut Onyx ingredient, quest, greegree and wall-of-flame conditions remain explicit. Existing shard NPC drops are unchanged.

- `league_echo_exclusions.json` identifies 14 exact League encounters using individually pinned source articles in `tools/fixtures/echo_sources/`. Each entry links its own primary revision. Raw drops are retained, while ordinary acquisition views exclude these reviewed sources. Item identities are derived from their recorded rows.
- `bone_reward_lairs.json` reuses the pinned Callisto (15360463), Vet’ion (15360817) and Venenatis (15361982) encounter and bone-recipient excerpts under `tools/fixtures/encounter_lairs/`. The six adapted safety associations preserve the separate recipient conditions and add no exact drop-location bindings.
- `dragon_warhammer_source.json` adapts one direct pre-roll row from `Template:Uniques/Lizardman shaman` revision 14669471 and its ordinary parent transclusion in Lizardman shaman revision 15371945. Both raw primaries are pinned in `tools/fixtures/dragon_warhammer/`. No item-specific location binding is created.
- `elite_clue_conditions.json` adapts three exact elite-clue reward conditions from Aberrant spectre revision 15371564 and King Black Dragon revision 15385987. The pinned direct note and named-reference pair distinguish the next clue step from a final casket. The KBD note supplies the exact clue-request and existing-key conditions. Snapshots are in `tools/fixtures/elite_clue_conditions/`.
- `crystal_shard_conditions.json` adapts nine exact item-location qualifiers from the source monsters\' own direct Crystal shard notes. Revision-pinned snapshots are in `tools/fixtures/crystal_shard_conditions/`, and each fact links to its original page revision. It covers five ordinary and four guaranteed source signatures.
- `brittle_key_conditions.json` adapts the exact Brittle key drop conditions independently recorded in Gargoyle revision 15385687 and Marble gargoyle revision 15383620. Both primary snapshots are pinned in `tools/fixtures/brittle_key_conditions/`. The two facts describe task, roof-access and existing-key conditions while preserving the recorded rates and quantities.
- `superior_regular_rolls.json` adapts 56 exact direct regular-table rows from Cave abomination revision 15373805, Marble gargoyle revision 15383620 and Choke devil revision 15373841. The three cached primary snapshots are pinned in `tools/fixtures/superior_regular_rolls/`. Guaranteed, tertiary and the two Marble gargoyle pre-roll rows are excluded. Raw drops and their quantities are preserved.
- `sentinel_regular_rolls.json` classifies only the 15 recorded direct regular-table signatures marked `rolls=3` in Basilisk Sentinel revision 15373808. The same pinned primary supports the separate guaranteed and tertiary exclusions. Raw source data is preserved.
- `sentinel_spawn_context.json` adapts the exact Basilisk Sentinel encounter trigger from Sentinel revision 15373808 and Basilisk Knight revision 15340714. Both primary snapshots and their revision links are pinned in `tools/fixtures/`. The adaptation describes spawn conditions without calculating an item probability.

- The Nightmare Zone qualification of Kamil’s Chocolate cake drop uses Kamil (Nightmare Zone) revision 15200663, preserved in `tools/fixtures/kamil_nightmare_zone.json`.
- `conditional_drop_rates.json` gives the two task-conditioned Drake rates explicitly identified by the named footnote in Drake revision 15371749. The raw base rows are preserved.
- `animator_rewards.json` uses the seven pinned Animated Armour articles for the exact equipment and Combat Achievement token quantities. Each linked revision is retained under `tools/fixtures/animator_rewards/`.
- `item_access.json` ties the Dragon defender prerequisite to the basement Cyclops row from revision 15337742. The Wiki fixture and verified location/version are preserved with the generator.
- `ocean_bounty_access.json` uses five additional ocean-creature revisions pinned in `tools/fixtures/ocean_bounties/`. It distinguishes assignment from eight individually bound item conditions. Orca contributes only its assignment level.
- `shark_bounty_access.json` adapts three OSRS Wiki shark articles into bounty eligibility and exact jaw/liver conditions. Each fact links its revision, with raw inputs in `tools/fixtures/shark_bounties/`.
- `reviewed_slayer_access.json` adapts the exact monster pages pinned under `tools/fixtures/slayer_access/`. Each skill and separate combat mechanic carries the source revision.
- `shop_locations.json` binds existing offers to the named shop versions in Forestry Shop revision 15374369 and Slayer Rewards revision 15373095. Two ammunition stock rows also distinguish the canonical output and purchase quantity from their stock labels. The reviewed inputs and their source links are in `tools/fixtures/shop_sites/`.
- `wiki_ground_additions.json` selects three Bronze bar spawn locations from the same pinned article. `docs/data/bronze_ground.json` records the individual templates, locations and restrictions.
- cooking_recipes.json adapts the cooking-range table and the successful and burnt outcomes from Shrimps revision 15183319, with Raw shrimps revision 15331265 as supporting evidence. Permanent links are attached to the recipe. The alternate fire mention comes from the article prose.
- `production_recipes.json` uses the Standard normal-furnace recipe in Bronze bar revision 15315107. The offline fixture records its raw text and the saved rendered recipe table.
- `impling_loot.json` adapts the ordinary loot tables and capture routes from the OSRS Wiki impling articles. The exact revisions, source links and offline inputs are preserved in `tools/fixtures/implings/`. The adaptation selects searchable outputs and keeps the listed quantities and chances for each outcome.

- Night beast drop context adapts revision 15373912; the exact Zulrah/Dragonstone
  addition follows Zulrah 15385964, Template:RareDropTable 15104778 and
  Module:RareDropLines 15343549. The rational rate is per roll, with two rolls
  per kill. Their offline evidence fixtures in tools/fixtures/ retain the Wiki
  attribution and license above; no location association is inferred.

- acquisition_events.json: reviewed harvest actions, requirements, location yields
  and ordinary loot/capture routes from Ent (15388968), Dragon impling (15371528),
  Dragon impling jar (15371529), and Impling (15360701). Each association includes
  revision links. The full ordinary loot table is retained separately from the
  subset of outcomes currently exposed in item searches. Offline evidence text in
  tools/fixtures/acquisition_event_evidence.json retains the same Wiki license.
  This fixture also retains Template:Ent Calculator (14807076) and
  Module:Ent calculator (14807078). The ordinary-Logs level-45 disagreement is
  documented in tools/fixtures/ent_boundary_conflict.json without resolving the
  Wiki sources or translating their calculation into gameplay probabilities.
  tools/fixtures/extra_slayer_cases.json retains Dust devil (15386431) and Gargoyle
  (15385687) Wiki text supporting the exact Slayer/protective/finishing facts;
  this fixture and adapted facts retain the same Wiki license.

- wiki_gathering_sources.json: bounded ordinary Gathering adaptations from Iron ore
  (15182636), Iron rocks (15372456), South-west Varrock mine (15127886), Raw shrimps
  (15331265), Fishing spot (small net, bait) (15288182), Logs (15322883), and Tree
  (15226767), by OSRS Wiki contributors. Selected actions, requirements and named
  locations retain the applicable Wiki license above. Source/revision URLs are in
  data_sources.txt; separate offline fixtures/manifests retain the underlying text.

- wiki_ground_sources.json: twelve reviewed ground-pickup rows adapted from
  Spade (revision 15387831), Knife (15350068), Bucket (15390041), Snape grass
  (15225056), and Red spiders' eggs (15183987). docs/data/ground_sources.json
  preserves page/history URLs, revisions, exact templates and adaptation evidence.
  tools/fixtures/ground_spawns.json preserves source wikitext and Small fishing
  net (15384438) as an excluded-method regression fixture. These Wiki-derived
  fixtures, manifest and data retain the attribution and Wiki license above.

- wiki_monster_drops.json: extracted monster drop tables. The monsterName field
  records the source Wiki page title. Exact original revisions were not retained.
- wiki_shop_sources.json: extracted shop tables and shop infobox text. sourceName
  records the source page title. Exact original revisions were not retained.
- monster_locations.json: extracted location/access text and reviewed drop
  associations. Each location retains sourceUrl, sourcePage and revisionId;
  docs/data/monster_locations_report.json contains the revision manifest.
- item_packs.json: reviewed pack contents and selected costs. packName identifies
  the Wiki page; wikiRevision and verifiedOn identify the checked version/date.
- potion_families.json: curated names from the category and linked potion pages:
  https://oldschool.runescape.wiki/w/Category:Potions .
- item_sources.json: curated reward facts and notes from Rune pouch, Slayer
  Rewards, Justine's stuff for the Last Shopper Standing, Mage Training Arena
  Rewards, Grace and Graceful hood Wiki pages.

The bundled data_sources.txt supplies source page URLs and links to contributor
histories. These are attribution links; they do not imply that current page
contents are identical to older snapshots. Offline diagnostics in tools/data/
and docs/data/monster_locations_report.json retain the same source attribution
for any extracted Wiki material. tools/data/monster_location_overrides.json
records the source URLs for reviewed classifications and adapted notes.

## GE snapshot

ge_prices.json was generated by tools/build_ge_prices.py from the OSRS Wiki
real-time price API's mapping and latest endpoints:
https://prices.runescape.wiki/api/v1/osrs/mapping
https://prices.runescape.wiki/api/v1/osrs/latest
API documentation: https://oldschool.runescape.wiki/w/RuneScape:Real-time_Prices .
Credit: OSRS Wiki / Weird Gloop and the RuneLite price-data contributors for
this June 2026 snapshot. The API's current documentation encourages community
tools and describes acceptable use, but does not state a separate explicit
license for redistribution of numerical API responses. This distinction is
recorded in docs/license-review.md; we do not assert that the Wiki text license
automatically grants rights over every API field. Item/game material retains
its applicable Jagex rights. The snapshot contains no item images or examine text.

## Template and build tooling

The project began from the RuneLite example-plugin template. Credit is retained
to the RuneLite template contributors, including Max Weber in the inherited
history. The upstream template license dedicates template contents and generator
output to the public domain unless otherwise noted:
https://github.com/runelite/plugin-hub-tooling/blob/master/LICENSE.templateplugin .
A copy is retained as licenses/RuneLite-template.txt. This does not cover unrelated
RuneLite code; RuneLite is a compile-time/runtime dependency, not bundled in the
standard plugin artifact.

gradlew, gradlew.bat and gradle/wrapper/gradle-wrapper.jar are Gradle build tooling.
They retain their original notices and Apache-2.0 terms; see
licenses/Apache-2.0.txt and https://github.com/gradle/gradle/blob/v8.10.0/LICENSE .
They are not bundled in the standard plugin artifact.

## Historical OSRSBox files

Older commits included tools/monsters-complete.json and its converted
src/main/resources/drops.json. These unused files and their obsolete converter
have been removed from this candidate tree, without rewriting history. They
remain available in historical commits under their original terms, not BSD:
OSRSBox contributors, https://github.com/osrsbox/osrsbox-db .
OSRSBox specifies GPL-3.0 for its code and other content except identified
exceptions, including Wiki-derived CC BY-NC-SA 3.0 content and Jagex material.
See https://github.com/osrsbox/osrsbox-db#project-license and the retained
licenses/OSRSBox-GPL-3.0.txt. Removal from the current artifact does not cancel
obligations associated with redistribution of historical copies.

## Names and game material

RuneScape and Old School RuneScape are Jagex trademarks. Game names, item names
and game facts remain subject to applicable third-party rights. This project
does not claim ownership of them and is not affiliated with Jagex, RuneLite,
Weird Gloop or the OSRS Wiki. The monster portraits described below are bundled
game media; the toolbar icon is drawn by the plugin.

## Atkinson Hyperlegible

The unmodified runtime Atkinson Hyperlegible Regular font is copyright 2020
Braille Institute of America, Inc. It is distributed under SIL Open Font License
1.1, retained in `src/main/resources/fonts/OFL.txt`.
Source: https://github.com/googlefonts/atkinson-hyperlegible
Path: fonts/ttf/AtkinsonHyperlegible-Regular.ttf
Git blob SHA-1: `b3cc4200fcf09d600eac74002ab4ea65b404a536`.
TTF SHA-256: `7fb917c89019896d0b52ee84b7cbb3304c18cb90b19a62f5e32712bd23e97669`.
The font remains under its own license, not this project's BSD license.
No affiliation with or endorsement by Braille Institute is implied.

## Historical OpenDyslexic preview

Test-only design prototypes retain the unmodified OpenDyslexic Regular font by
Abbie Gonzalez, copyright 2012–2019, with Reserved Font Name OpenDyslexic.
Its SIL Open Font License 1.1 is in `src/test/resources/design/OFL.txt`.
It is not included in the current production plugin artifact.
Source: https://github.com/antijingoist/opendyslexic/releases/tag/v0.91.12
(0.910.12-rc2, 2019-10-17). Its license was verified from the same upstream tag:
https://github.com/antijingoist/opendyslexic/blob/v0.91.12/OFL.txt
Regular OTF SHA-256: `c1a0cbf814a75a61abdf0f18143d347222b85e51209f47f8b685a1e0ca594b88`.
The font remains under its own license, not this project's BSD license.

## Gathering evidence

The reviewed Iron ore gathering projection uses OSRS Wiki contributors' Iron ore,
Iron rocks and South-west Varrock mine pages (revisions 15182636, 15372456, 15127886).
Logs revision 15322883 is a negative generator fixture. These adapted texts/data
are CC BY-NC-SA 3.0; see https://oldschool.runescape.wiki/w/RuneScape:Copyrights.
Permanent links and exact revision evidence are retained in
`docs/data/gathering_sources.json` and `tools/fixtures/gathering_sources.json`.

## Reviewed historical-source exclusion

The exact Bloodthirst rockslug exclusion uses OSRS Wiki contributors’ saved page revision 15204801. The primary explicitly describes an unused League variant that could never be encountered. Its pinned text and evidence hash are in tools/fixtures/historical_sources/Bloodthirst_rockslug.json. This adapted data is CC BY-NC-SA 3.0. [Permanent source](https://oldschool.runescape.wiki/w/Bloodthirst_rockslug?oldid=15204801).

The additional exact historical exclusions use General Danknuck 15204759, Scavenger runt 15362673, Demon of Balance 15225385, Demon of Darkness 15355707 and Demon of Light 15375355. Each saved primary explicitly establishes removal or replacement. Exact revision links and text hashes are retained with the pinned evidence in tools/fixtures/historical_sources. These adapted texts and data are CC BY-NC-SA 3.0. [OSRS Wiki copyright terms](https://oldschool.runescape.wiki/w/RuneScape:Copyrights).

The exact Unusual Chicken exclusion uses the saved OSRS Wiki revision 15204760, which explicitly states its removal. The pinned text and hash are retained in tools/fixtures/historical_sources/Unusual_Chicken.json under CC BY-NC-SA 3.0. [Permanent source](https://oldschool.runescape.wiki/w/Unusual_Chicken?oldid=15204760).

## Mage Arena II roaming encounters

The six exact roaming-encounter contexts use OSRS Wiki contributors’ Mage Arena II revision 15368856, Derwen 15317252, Porazdir 15355703 and Justiciar Zachariah 15384376. Pinned text, hashes and revision links are retained in tools/fixtures/mage_arena_roaming and mage_arena_roaming.json. These adapted texts and data are CC BY-NC-SA 3.0. [Pinned shared encounter source](https://oldschool.runescape.wiki/w/Mage_Arena_II?oldid=15368856).

## Monster artwork

Game artwork is copyright Jagex Ltd., obtained from OSRS Wiki game-media files.
The 979 bundled portrait files cover 1,008 exact source names and 64 explicitly
reviewed group headers. Three sources and three group representatives remain
text-only. These images are not covered by the project BSD license or the Wiki
text license. Per-file source links, original hashes, download URLs, own-article
revisions, normalized hashes and review outcomes are recorded in
`tools/data/monster_artwork_review.json`. Portraits are cropped to their alpha
bounds, fitted proportionally and centered within 36 by 40 transparent pixels.
No runtime image downloads occur.

### Preserved S43 Goblin reference

Goblin group illustration
Game artwork copyright Jagex Ltd. Obtained from OSRS Wiki contributors.
File: https://oldschool.runescape.wiki/w/File:Goblin.png
File description revision: https://oldschool.runescape.wiki/w/Special:PermanentLink/14951860
Source thumbnail: https://oldschool.runescape.wiki/images/thumb/Goblin.png/27px-Goblin.png?3c3d8
Downloaded 2026-11-05; 27 by 39 pixels; no further image edits.
This image is game media, not covered by the Wiki text license or this project's BSD license.
It represents the Goblin group only, not the appearance or mechanics of every variant.
SHA-256: 334d2b27eacedfad4e946c6651eaaf981ea1e0697c7371a04e11ec0ae696fe2f
