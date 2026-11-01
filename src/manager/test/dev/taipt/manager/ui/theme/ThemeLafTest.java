package dev.taipt.manager.ui.theme;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assume.assumeNotNull;
import static org.junit.Assert.assertTrue;

import java.awt.Color;
import java.awt.Font;

import javax.swing.LookAndFeel;
import javax.swing.UIManager;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 * FlatLaf loads NroLight.properties / NroDark.properties by the class name, and the UI font shows Vietnamese marks
 * (docs/design/control-manager.md 3.5, FontCoverageTest of 4.3).
 */
public class ThemeLafTest {
    private static LookAndFeel before;

    @BeforeClass
    public static void keep() {
        before = UIManager.getLookAndFeel();
    }

    @AfterClass
    public static void restore() throws Exception {
        if (before != null) UIManager.setLookAndFeel(before);
    }

    @Test
    public void tokensLoadWithEachLookAndFeel() throws Exception {
        UIManager.setLookAndFeel(new NroLight());
        assertEquals(new Color(0x157236), UIManager.getColor("Nro.ok"));
        assertEquals(new Color(0xF8FAFC), UIManager.getColor("Panel.background"));
        UIManager.setLookAndFeel(new NroDark());
        assertEquals(new Color(0x4ADE80), UIManager.getColor("Nro.ok"));
        assertNotNull(UIManager.getColor("Nro.onDanger"));
    }

    @Test
    public void theUiFontShowsVietnamese() throws Exception {
        UIManager.setLookAndFeel(new NroLight());
        Font f = UIManager.getFont("defaultFont");
        assumeNotNull(f);
        Font fixed = Fonts.vietnamese(f);
        Font used = fixed != null ? fixed : f;
        assertTrue(used.getFamily() + " cannot show " + Fonts.SAMPLE + " (no Vietnamese fallback installed)",
            Fonts.coversVietnamese(used));
    }

    @Test
    public void wcagRatioOfKnownPairs() {
        assertEquals(21.0, Contrast.ratio(Color.BLACK, Color.WHITE), 0.01);
        assertEquals(1.0, Contrast.ratio(Color.RED, Color.RED), 0.001);
        assertEquals(new Color(128, 128, 128), Contrast.over(Color.WHITE, 128, Color.BLACK));
    }
}
