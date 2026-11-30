# Obtainable runtime review — 2026-11-30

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
  Query strings are URL-encoded; evidence links are restricted to the Wiki.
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

The exact submitted S49 and S60 source archives both passed local official
Plugin Hub tooling v6 builds against RuneLite 1.13.8 on 2026-11-30, including the
official API checks. The original PR had no review submission or public rejection
reason at the start of this audit. Passing packaging is not approval.

RuneLite's review documentation says automated approval covers most simple
updates, with other cases requiring human review or bot configuration. It does
not promise automatic approval for every successful build. The underlying
plugin change is large; the public size label alone does not establish why
this particular PR has not been approved.

Primary review references:

- https://github.com/runelite/runelite/wiki/Plugin-Hub-Review
- https://github.com/runelite/runelite/wiki/Rejected-or-Rolled-Back-Features
- https://github.com/runelite/plugin-hub/blob/master/README.md

The maintainer authorized this conservative update and automated verification
without another human testing session. This does not represent new live-game
or visual acceptance, nor approval by RuneLite.

One explicitly reviewed loose-search difference is `west`: removing Western
banner's invalid reclaim source lets the existing fuzzy search find nest items.
Exact `Western banner` and unique compact `westernbanner` still identify the
banner with no recorded sources. The general matching algorithm is unchanged.
