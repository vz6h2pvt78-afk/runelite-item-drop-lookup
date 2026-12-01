# Obtainable runtime review

This update keeps the submitted S49 feature set and adds focused corrections:
exclude the Lost Property reclaim shop and verified Sailing alpha/beta records,
correct two TzHaar equipment shops to Tokkul, show verified superior Slayer
task/unlock prerequisites, and reject conflicting IDs for reviewed item icons.
Known items from the removed reclaim shop remain identifiable by exact or
unique compact name; missing acquisition coverage cannot substitute an upgrade
such as a Barrelchest anchor imbue scroll for the anchor itself.
It does not include the separate clue-reward, expanded browse, bones/ashes or
superior-unique-outcome development branches.

## Runtime boundaries

- The plugin is a sidebar lookup. It does not invoke game actions, send packets,
  inspect the scene, read account credentials or change combat/gameplay state.
- Lookup data, fonts and monster portraits are bundled classpath resources.
  There are no plugin HTTP requests, data downloads or telemetry.
- Item icons use RuneLite's ItemManager and ClientThread. Reviewed IDs must
  match the native definition, exact name and non-note/non-placeholder form.
- Wiki links open only after a button click through LinkBrowser.browse.
  Query strings are URL-encoded. Bundled acquisition evidence cites the Wiki.
- Copy report writes only after its button is clicked. It includes the lookup,
  selected source/filter state and bundled build/data identity. There is no
  clipboard read, automatic export or clipboard retry loop.
- Portrait decoding uses one daemon worker, a 32-job queue and a 96-entry cache.
  UI callbacks return to Swing's event thread and reject stale generations.
  Disposal cancels the worker and removes viewport/hierarchy listeners.
  The source-search timer is also stopped when the panel is disposed.
- No reflective invocation, subprocesses, native libraries or direct filesystem
  access are used by runtime code. Gson TypeToken/Type declarations describe
  deserialization types; they do not perform reflective method/field access.

## Build and review scope

Java 11 and the standard Plugin Hub build remain in use. No runtime dependencies,
config group/key changes or alternate build permissions were added.
Tests, previews, data preparation scripts and evidence fixtures are development
tools; they are excluded from the runtime JAR.

Review the current Plugin Hub build checks on the submission before release.
For native testing, see the [manual testing checklist](manual-testing.md).

One explicitly reviewed loose-search difference is `west`: removing Western
banner's invalid reclaim source lets the existing fuzzy search find nest items.
Exact `Western banner` and unique compact `westernbanner` still identify the
banner with no recorded sources. The general matching algorithm is unchanged.
