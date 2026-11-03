package dev.taipt.manager.ui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import java.util.Properties;

import org.junit.After;
import org.junit.Test;

/** Cỡ chữ (control-manager.md 3.5): the saved choice becomes flatlaf.uiScale at the next start. */
public class UiScaleTest {
    private final String before = System.getProperty("flatlaf.uiScale");

    @After
    public void restore() {
        if (before == null) System.clearProperty("flatlaf.uiScale");
        else System.setProperty("flatlaf.uiScale", before);
    }

    private static Properties saved(String scale) {
        Properties p = new Properties();
        p.setProperty("ui.scale", scale);
        return p;
    }

    @Test
    public void savedScaleIsUsedUnlessGivenOnTheCommandLine() {
        System.clearProperty("flatlaf.uiScale");
        Theme.useScale(saved("1"));
        assertNull("100 %: nothing set", System.getProperty("flatlaf.uiScale"));
        Theme.useScale(saved("2.5"));
        assertNull("not one of the choices", System.getProperty("flatlaf.uiScale"));
        Theme.useScale(saved("1.3"));
        assertEquals("1.3", System.getProperty("flatlaf.uiScale"));
        System.setProperty("flatlaf.uiScale", "1.15");
        Theme.useScale(saved("0.9"));
        assertEquals("the command line wins", "1.15", System.getProperty("flatlaf.uiScale"));
    }
}
