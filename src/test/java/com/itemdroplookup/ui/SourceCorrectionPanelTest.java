package com.itemdroplookup.ui;

import com.google.gson.Gson;
import com.itemdroplookup.service.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class SourceCorrectionPanelTest
{
    @Test public void prereleaseIdentitiesDoNotLeakIntoChooser()
    {
        Gson gson = new Gson();
        DropLookupService drops = new DropLookupService(gson);
        ItemSourceLookupService shops = new ItemSourceLookupService(gson);
        ItemPriceLookupService prices = new ItemPriceLookupService(gson);
        List<String> excluded = List.of("Baby kraken head", "Baby sea kraken blood", "Baby sea kraken tentacle",
                "Crandor shark fin", "Deep sea kraken tentacle", "Famished shark fin", "Karamjan tiger shark fin",
                "Monodon bones", "Pristine monodon horn", "Raw seal meat", "Sea hawk feather", "Shark jaw (Sailing alpha)");
        List<String> queries = new ArrayList<>(excluded);
        queries.addAll(List.of("sailing", "shark", "kraken", "monodon", "fin", "horn", "feather", "meat"));
        for (String name : excluded)
        {
            assertFalse(name, prices.findExactItemName(name).isPresent());
            assertTrue(name, ItemSearchSelection.canonicalItem(name, drops, shops, prices).choices().isEmpty());
        }
        for (String query : queries)
        {
            ItemSearchSelection result = new ItemSearchSelection(query, drops, shops, prices);
            assertTrue(query, result.choices().stream().noneMatch(excluded::contains));
        }
        ItemSearchSelection fish = new ItemSearchSelection("fish", drops, shops, prices);
        assertTrue(fish.choices().contains("Shark"));
        assertTrue(fish.choices().contains("Raw shark"));
        for (String[] pair : new String[][]{{"Great white shark jaw", "Great white shark"}, {"Tiger shark jaw", "Tiger shark"},
                {"Bull shark jaw", "Bull shark"}, {"Stingray fin", "Stingray"}})
        {
            assertTrue(pair[0], drops.searchByItemName(pair[0]).stream().anyMatch(d -> d.getMonsterName().equals(pair[1])));
        }
    }

    @Test public void superiorTaskAndUnlockAreVisibleOnCardAndDetailAndReportStaysExact() throws Exception
    {
        SwingUtilities.invokeAndWait(() -> {
            Gson gson = new Gson();
            List<String> reports = new ArrayList<>();
            ItemDropLookupPanel p = new ItemDropLookupPanel(new DropLookupService(gson), new ItemSourceLookupService(gson),
                    new ItemPriceLookupService(gson), new MonsterLocationLookupService(gson),
                    new AccessRequirementLookupService(gson), reports::add);
            MorningFeedbackTest.search(p, "Rune med helm");
            MorningFeedbackTest.click(p, "showDropSources");
            JTextField finder = (JTextField)PanelTestSupport.find(p, "sourceSearch");
            finder.setText("Insatiable Bloodveld");
            finder.postActionEvent();
            String card = MorningFeedbackTest.labels(p);
            assertTrue(card, card.contains("Superior Slayer monster."));
            assertTrue(card, card.contains("matching Slayer task"));
            assertTrue(card, card.contains("unlocked and enabled"));
            MorningFeedbackTest.click(p, "openLocations");
            assertTrue(MorningFeedbackTest.labels(p).contains("matching Slayer task"));
            MorningFeedbackTest.click(p, "copyReport");
            String report = reports.get(reports.size() - 1);
            assertTrue(report, report.contains("Detail source: Insatiable Bloodveld"));
            assertTrue(report, report.contains("Item: Rune med helm"));
            MorningFeedbackTest.click(p, "backToResults");
            assertTrue(MorningFeedbackTest.labels(p).contains("Superior Slayer monster."));
            p.dispose();
        });
    }
}
