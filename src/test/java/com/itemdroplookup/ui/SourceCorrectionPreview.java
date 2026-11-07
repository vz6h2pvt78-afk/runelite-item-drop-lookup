package com.itemdroplookup.ui;
import com.google.gson.Gson;
import com.itemdroplookup.service.*;
import java.io.File;
import java.awt.Component;
import javax.swing.*;

/** Render the changed sidebar locally, without game input. */
public final class SourceCorrectionPreview
{
    public static void main(String[] args) throws Exception
    {
        File out = new File(args[0]); out.mkdirs();
        SwingUtilities.invokeAndWait(() -> {
            Gson gson = new Gson();
            for (String[] scenario : new String[][]{{"Rune med helm", "NPC Drops", "Insatiable"},
                    {"Obsidian cape", "Shops", ""}, {"Chronicle", "Shops", ""},
                    {"Shark jaw (Sailing alpha)", "", ""}})
            {
                ItemDropLookupPanel panel = new ItemDropLookupPanel(new DropLookupService(gson),
                        new ItemSourceLookupService(gson), new ItemPriceLookupService(gson),
                        new MonsterLocationLookupService(gson), new AccessRequirementLookupService(gson));
                try
                {
                    MorningFeedbackTest.search(panel, scenario[0]);
                    if (!scenario[1].isEmpty())
                    {
                        PanelTestSupport.openSources(panel);
                        ((JComboBox<?>)PanelTestSupport.find(panel, "sourceTypeFilter")).setSelectedItem(scenario[1]);
                        JTextField search = (JTextField)PanelTestSupport.find(panel, "sourceSearch");
                        search.setText(scenario[2]); search.postActionEvent();
                    }
                    for (String size : new String[]{"Standard text", "Larger text"})
                    {
                        Component selector = PanelTestSupport.find(panel, "textSize");
                        if (selector instanceof JComboBox) ((JComboBox<?>)selector).setSelectedItem(size);
                        JComponent wrap = panel.getWrappedPanel(); wrap.setSize(242, 1250);
                        for (int i = 0; i < 10; i++) AcquisitionPreview.layout(wrap);
                        AcquisitionPreview.save(wrap, new File(out, scenario[0].replaceAll("[^A-Za-z0-9]+", "-") + "-" + size + ".png"));
                    }
                }
                finally { panel.dispose(); }
            }
        });
    }
}
