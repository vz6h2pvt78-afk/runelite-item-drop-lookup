package com.itemdroplookup.service;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.itemdroplookup.model.AccessRequirement;
import com.itemdroplookup.model.DropSource;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.Test;
import static org.junit.Assert.*;

public class SourceCorrectionTest
{
    private final Gson gson = new Gson();
    private final DropLookupService drops = new DropLookupService(gson);
    private final ItemSourceLookupService sources = new ItemSourceLookupService(gson);

    private JsonArray read(String name) throws Exception
    {
        try (InputStreamReader reader = new InputStreamReader(getClass().getResourceAsStream("/" + name), StandardCharsets.UTF_8))
        {
            return gson.fromJson(reader, JsonArray.class);
        }
    }

    @Test public void recoveryShopIsRemovedFromEveryAffectedExactItemAndDiscovery() throws Exception
    {
        int removed = 0;
        for (com.google.gson.JsonElement entry : read("wiki_shop_sources.json"))
        {
            JsonObject row = entry.getAsJsonObject();
            if (!row.get("sourceName").getAsString().equals("Lost Property shop")) continue;
            removed++;
            String item = row.get("itemName").getAsString();
            assertEquals(item, java.util.Optional.of(item), sources.findReclaimedItemName(item));
            assertTrue(item, sources.findByExactNames(Set.of(item)).stream()
                    .noneMatch(s -> s.getSourceName().equals("Lost Property shop")));
            assertTrue(item, sources.discoverByItemName(item).stream()
                    .noneMatch(s -> s.getSourceName().equals("Lost Property shop")));
        }
        assertEquals(57, removed);
        assertTrue(sources.searchByItemName("Chronicle").stream()
                .anyMatch(s -> s.getSourceName().equals("Diango's Toy Store")));
        assertTrue(sources.searchByItemName("Air rune").stream().anyMatch(s -> s.getCost().contains("coins")));
        assertTrue(sources.searchByItemName("Air rune").stream().anyMatch(s -> s.getPackName() != null));
    }

    @Test public void prereleaseSourcesAndItemsAreExcludedBeforeMatching() throws Exception
    {
        Set<String> excluded = Set.of("Baby sea kraken", "Catherby monodon", "Crandor shark",
                "Deep sea kraken", "Famished shark", "Karamjan tiger shark", "Kharazi monodon",
                "Ogre monodon", "Sea hawk", "Sea monodon");
        Set<String> items = new java.util.HashSet<>();
        for (com.google.gson.JsonElement entry : read("wiki_monster_drops.json"))
        {
            JsonObject row = entry.getAsJsonObject();
            if (excluded.contains(row.get("monsterName").getAsString()))
                items.add(row.get("itemName").getAsString());
        }
        for (String item : items)
        {
            assertTrue(item, drops.findByExactNames(Set.of(item)).stream()
                    .noneMatch(d -> excluded.contains(d.getMonsterName())));
            assertTrue(item, drops.discoverByItemName(item).stream()
                    .noneMatch(d -> excluded.contains(d.getMonsterName())));
        }
        assertTrue(drops.searchByItemName("Shark jaw (Sailing alpha)").isEmpty());
        assertNull(drops.findReviewedSourceItemName("Shark jaw (Sailing alpha)").orElse(null));
        assertTrue(drops.searchByItemName("Karamjan tiger shark fin").isEmpty());
        assertFalse(drops.searchByItemName("Raw tuna").isEmpty());
        assertTrue(AcquisitionSourceRules.isAcquisitionSource("Great white shark"));
        assertTrue(AcquisitionSourceRules.isAcquisitionSource("Dire Wolf Alpha"));
        assertTrue(AcquisitionSourceRules.isPlayableItem("Shark jaw"));
    }

    @Test public void equipmentPricesUseTokkulAndKeepExactNumericPrices()
    {
        List<com.itemdroplookup.model.ItemSource> cape = sources.searchByItemName("Obsidian cape");
        assertEquals(2, cape.size());
        for (com.itemdroplookup.model.ItemSource shop : cape)
        {
            assertEquals("90,000 Tokkul", shop.getCost());
            assertTrue(shop.getNotes().contains("Karamja gloves reduce the price."));
        }
        assertTrue(sources.searchByItemName("Toktz-ket-xil").stream()
                .filter(s -> s.getSourceName().startsWith("TzHaar-"))
                .allMatch(s -> s.getCost().endsWith("Tokkul")));
    }

    @Test public void superiorContextIsExactAndDoesNotReplaceItsDropTable()
    {
        AccessRequirementLookupService access = new AccessRequirementLookupService(gson, drops);
        for (String monster : List.of("Insatiable Bloodveld", "Insatiable mutated Bloodveld"))
        {
            DropSource ordinaryDrop = drops.searchByItemName("Rune med helm").stream()
                    .filter(d -> d.getMonsterName().equals(monster)).findFirst().get();
            assertEquals(monster.equals("Insatiable Bloodveld") ? "1/128" : "2/128", ordinaryDrop.getDropRate());
            List<AccessRequirement> spawn = access.forSource(ordinaryDrop).stream()
                    .filter(AccessRequirement::isSpawnContext).collect(Collectors.toList());
            assertEquals(1, spawn.size());
            assertTrue(spawn.get(0).isSourceCardFact());
            assertTrue(spawn.get(0).getText().contains("matching Slayer task"));
            assertTrue(spawn.get(0).getText().contains("unlocked and enabled"));
            assertEquals(AccessRequirement.AppliesTo.ENCOUNTER_CONTEXT, spawn.get(0).getAppliesTo());
            assertEquals("1", ordinaryDrop.getQuantity());
        }
        for (String normal : List.of("Bloodveld", "Mutated Bloodveld", "Goblin", "Bloodthirsty bloodveld", "Blood-starved venator"))
            assertTrue(access.forSource(new DropSource("Rune med helm", normal, "1", "1/128", "")).stream()
                    .noneMatch(AccessRequirement::isSpawnContext));
    }
}
