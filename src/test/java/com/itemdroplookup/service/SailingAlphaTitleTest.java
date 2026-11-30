package com.itemdroplookup.service;

import com.google.gson.*;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class SailingAlphaTitleTest
{
    @Test public void exactMovedAlphaTitleIsRejectedWithoutBroadSailingOrSharkRule()
    {
        for (String name : List.of("Shark (Sailing)"," SHARK (SAILING) ","Shark (Sailing alpha)"))
            assertFalse(name,AcquisitionSourceRules.isAcquisitionSource(name));
        for (String name : List.of("Shark","Great white shark","Tiger shark","Bull shark",
                "Manta ray","Vampyre kraken","Dire Wolf Alpha","Sailing supplies"))
            assertTrue(name,AcquisitionSourceRules.isAcquisitionSource(name));
    }

    @Test public void allThirteenRetainedAlphaRowsAreExcludedBeforeExactAndBroadMatching() throws Exception
    {
        Gson gson = new Gson();
        DropLookupService drops = new DropLookupService(gson);
        int count = 0;
        try (InputStreamReader reader = new InputStreamReader(getClass().getResourceAsStream("/wiki_monster_drops.json"),StandardCharsets.UTF_8))
        {
            for (JsonElement e : gson.fromJson(reader,JsonArray.class))
            {
                JsonObject row=e.getAsJsonObject();
                if (!"Shark (Sailing)".equals(row.get("monsterName").getAsString())) continue;
                count++;
                String item=row.get("itemName").getAsString();
                assertTrue(item,drops.findByExactNames(Set.of(item)).stream().noneMatch(d -> "Shark (Sailing)".equals(d.getMonsterName())));
                assertTrue(item,drops.discoverByItemName(item).stream().noneMatch(d -> "Shark (Sailing)".equals(d.getMonsterName())));
            }
        }
        assertEquals(13,count);
        assertTrue(drops.searchByItemName("Raw seal meat").isEmpty());
        for (String[] pair : new String[][]{{"Great white shark jaw","Great white shark"},
                {"Tiger shark jaw","Tiger shark"},{"Bull shark jaw","Bull shark"},{"Stingray fin","Stingray"}})
            assertTrue(pair[0],drops.searchByItemName(pair[0]).stream().anyMatch(d -> pair[1].equals(d.getMonsterName())));
        assertFalse(drops.searchByItemName("Bones").isEmpty());
        assertFalse(drops.searchByItemName("Raw tuna").isEmpty());
    }
}
