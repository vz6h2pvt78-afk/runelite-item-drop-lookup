package com.itemdroplookup.service;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import static com.itemdroplookup.service.AcquisitionEventLookupService.*;
import java.util.Set;

/** Narrow exclusions for records that cannot provide ordinary-game acquisition. */
public final class AcquisitionSourceRules
{
    // Each exact Wiki title was checked on 2026-11-02. All belong to the removed
    // Trailblazer Reloaded League relic family, including cache-only variants.
    // https://oldschool.runescape.wiki/w/Bloodthirsty
    // Keep the raw drop records unchanged; do not exclude by a name prefix.
    private static final Set<String> HISTORICAL_LEAGUE_NPCS = Set.of(
            "bloodthirsty abomination", "bloodthirsty abyssal demon", "bloodthirsty banshee",
            "bloodthirsty basilisk", "bloodthirsty basilisk sentinel", "bloodthirsty bloodveld",
            "bloodthirsty choke devil", "bloodthirsty cockathrice", "bloodthirsty crawler",
            "bloodthirsty drake", "bloodthirsty gargoyle", "bloodthirsty hand", "bloodthirsty hydra",
            "bloodthirsty infernal pyrelord", "bloodthirsty jelly", "bloodthirsty kurask",
            "bloodthirsty mage", "bloodthirsty mutated bloodveld", "bloodthirsty nechryarch",
            "bloodthirsty night beast", "bloodthirsty pyrelord", "bloodthirsty repugnant spectre",
            "bloodthirsty shadow wyrm", "bloodthirsty smoke devil", "bloodthirsty spectre",
            "bloodthirsty turoth", "bloodthirsty twisted banshee", "bloodthirsty warped jelly");
    private static final Map<String, Integer> HISTORICAL_PRIMARY_REVISIONS = Map.of(
            "Bloodthirst rockslug", 15204801,
            "General Danknuck", 15204759,
            "Scavenger runt", 15362673,
            "Demon of Balance", 15225385,
            "Demon of Darkness", 15355707,
            "Demon of Light", 15375355,
            "Unusual Chicken", 15204760);
    private static final Map<String, Integer> ECHO_PRIMARY_REVISIONS = Map.ofEntries(
            Map.entry("Amoxliatl (Echo)", 15210490),
            Map.entry("Cerberus (Echo)", 15286453),
            Map.entry("Corrupted Hunllef (Echo)", 15371262),
            Map.entry("Dagannoth Kings (Echo)", 15289940),
            Map.entry("Dagannoth Prime (Echo)", 15289941),
            Map.entry("Dagannoth Rex (Echo)", 15289943),
            Map.entry("Dagannoth Supreme (Echo)", 15289942),
            Map.entry("Dusk (Echo)", 15289933),
            Map.entry("Grotesque Guardians (Echo)", 15356130),
            Map.entry("Hespori (Echo)", 15365104),
            Map.entry("Kalphite Queen (Echo)", 15286450),
            Map.entry("King Black Dragon (Echo)", 15286460),
            Map.entry("Sol Heredit (Echo)", 15349115),
            Map.entry("Thermonuclear smoke devil (Echo)", 15286455));

    static Set<String> reviewedEchoSources(Gson gson)
    {
        return Collections.unmodifiableSet(new HashSet<>(ReviewedRows.read(gson, "/league_echo_exclusions.json",
                "sources", "monsterName", AcquisitionSourceRules::readEchoExclusion).values()));
    }

    static Set<String> reviewedHistoricalSources(Gson gson)
    {
        return Collections.unmodifiableSet(new HashSet<>(ReviewedRows.read(gson, "/historical_source_exclusions.json",
                "sources", "monsterName", AcquisitionSourceRules::readHistoricalExclusion).values()));
    }

    private static String readHistoricalExclusion(JsonObject row, String name)
    {
        fields(row, "monsterName,revisionId,sourceUrl", "");
        Integer revision = HISTORICAL_PRIMARY_REVISIONS.get(name);
        require(revision != null, "Unreviewed historical encounter");
        integer(row, "revisionId", revision, revision);
        require(string(row, "sourceUrl").equals("https://oldschool.runescape.wiki/w/"
                + name.replace(' ', '_') + "?oldid=" + revision), "Changed historical encounter evidence");
        return name;
    }

    private static String readEchoExclusion(JsonObject row, String name)
    {
        fields(row, "monsterName,revisionId,league,sourceUrl", "");
        Integer revision = ECHO_PRIMARY_REVISIONS.get(name);
        require(revision != null, "Unreviewed League encounter");
        integer(row, "revisionId", revision, revision);
        String league = name.equals("Sol Heredit (Echo)") ? "Raging Echoes League" : "Demonic Pacts League";
        require(string(row, "league").equals(league)
                && string(row, "sourceUrl").equals("https://oldschool.runescape.wiki/w/"
                        + name.replace(' ', '_') + "?oldid=" + revision), "Changed League encounter evidence");
        return name;
    }

    private static final Set<String> ANIMATOR_METALS = Set.of("bronze", "iron", "steel", "black", "mithril", "adamant", "rune");

    // Exact prerelease identities, verified against Sailing Beta Content and beta
    // cache IDs. See tools/fixtures/source_corrections/beta-matched-pages.json.
    // Keep raw Wiki snapshots for audit; exclude before any matching or indexing.
    private static final Set<String> SAILING_TEST_SOURCES = Set.of(
            "baby sea kraken",
            "catherby monodon",
            "crandor shark",
            "deep sea kraken",
            "famished shark",
            "karamjan tiger shark",
            "kharazi monodon",
            "ogre monodon",
            "sea hawk",
            "sea monodon",
            // Wiki move log 929420 proves this legacy title is Sailing alpha,
            // revision 15226271, beta15039/beta15040; exact 13-row proof is pinned.
            "shark (sailing)");
    private static final Set<String> SAILING_TEST_ITEMS = Set.of(
            "baby kraken head",
            "baby sea kraken blood",
            "baby sea kraken tentacle",
            "crandor shark fin",
            "deep sea kraken tentacle",
            "famished shark fin",
            "karamjan tiger shark fin",
            "monodon bones",
            "pristine monodon horn",
            "raw seal meat",
            "sea hawk feather",
            "shark jaw (sailing alpha)");

    public static boolean isPlayableItem(String itemName)
    {
        String item = normalized(itemName);
        return !SAILING_TEST_ITEMS.contains(item)
                && !item.contains("(sailing alpha)") && !item.contains("(sailing beta)");
    }

    static boolean isAcquisitionSource(String sourceName)
    {
        String source = normalized(sourceName);
        return !source.equals("lost property shop") && !source.startsWith("lost property shop (")
                && !SAILING_TEST_SOURCES.contains(source)
                && !source.contains("(sailing alpha)") && !source.contains("(sailing beta)");
    }

    private static String normalized(String value)
    {
        return value == null ? "" : value.replace('_', ' ').replace('’', '\'')
                .trim().toLowerCase(Locale.ROOT);
    }

    private AcquisitionSourceRules() { }

    static boolean isOrdinaryDrop(String itemName, String monsterName)
    {
        if (!isPlayableItem(itemName) || !isAcquisitionSource(monsterName)) return false;
        String monster = monsterName.trim().toLowerCase(Locale.ROOT);
        if (HISTORICAL_LEAGUE_NPCS.contains(monster))
        {
            return false;
        }
        // Quest-encounter supplies are not an ordinary farming recommendation.
        // https://oldschool.runescape.wiki/w/Kamil (verified 2026-11-02)
        if ("kamil".equals(monster))
        {
            return false;
        }
        // The animator returns the player's supplied equipment. Preserve tokens.
        // https://oldschool.runescape.wiki/w/Animated_Adamant_Armour
        if (monster.startsWith("animated ") && monster.endsWith(" armour"))
        {
            String metal = monster.substring("animated ".length(), monster.length() - " armour".length());
            if (ANIMATOR_METALS.contains(metal))
            {
                String item = itemName.trim().toLowerCase(Locale.ROOT);
                return !item.equals(metal + " platebody") && !item.equals(metal + " platelegs")
                        && !item.equals(metal + " full helm");
            }
        }
        return true;
    }
}
