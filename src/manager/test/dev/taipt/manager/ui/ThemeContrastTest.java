package dev.taipt.manager.ui;

import static org.junit.Assert.assertTrue;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.junit.Test;

import dev.taipt.manager.ui.theme.Contrast;

/**
 * Every pair the manager paints from its tokens (ui/theme/NroLight.properties, NroDark.properties) in both themes:
 * text >= 4.5:1, status icons >= 3:1 (docs/design/control-manager.md 3.5, 3.8). Chip text is checked on the chip's
 * tint blended over the surfaces it sits on.
 */
public class ThemeContrastTest {
    private static final String[] SURFACES = {"bg", "surface", "surfaceRaised", "selected", "managed"};
    private static final String[] STATUS = {"ok", "warn", "danger", "info"};

    @Test
    public void lightPairsReachWcagAa() throws IOException {
        check("NroLight", Theme.TINT_LIGHT);
    }

    @Test
    public void darkPairsReachWcagAa() throws IOException {
        check("NroDark", Theme.TINT_DARK);
    }

    private static void check(String laf, int tint) throws IOException {
        Properties p = new Properties();
        try (InputStream in = ThemeContrastTest.class.getResourceAsStream("/dev/taipt/manager/ui/theme/" + laf + ".properties")) {
            p.load(in);
        }
        List<String> fails = new ArrayList<>();
        for (String s : SURFACES) {
            need(fails, p, "text", s, 4.5);
            need(fails, p, "textMuted", s, 4.5);
            need(fails, p, "icon", s, 4.5);
            need(fails, p, "accent", s, 4.5); // links and the selected nav item; never a chip
            for (String st : STATUS) {
                need(fails, p, st, s, 4.5);
                Color chip = Contrast.over(color(p, st), tint, color(p, s));
                double r = Contrast.ratio(color(p, st), chip);
                if (r < 4.5) fails.add(st + " on its chip over " + s + ": " + fmt(r));
            }
        }
        need(fails, p, "onAccent", "accent", 4.5);
        need(fails, p, "onAccent", "accentHover", 4.5);
        need(fails, p, "onAccent", "accentPressed", 4.5);
        need(fails, p, "onDanger", "dangerFill", 4.5);
        need(fails, p, "onDanger", "dangerFillHover", 4.5);
        need(fails, p, "onOk", "ok", 4.5);
        need(fails, p, "selectedBorder", "surface", 3);
        need(fails, p, "selectedBorder", "bg", 3);
        // the global FlatLaf base colors
        Color bg = Color.decode(p.getProperty("@background"));
        Color fg = Color.decode(p.getProperty("@foreground"));
        if (Contrast.ratio(fg, bg) < 4.5) fails.add("@foreground on @background: " + fmt(Contrast.ratio(fg, bg)));
        assertTrue(laf + ": " + fails, fails.isEmpty());
    }

    private static void need(List<String> fails, Properties p, String fg, String bg, double min) {
        double r = Contrast.ratio(color(p, fg), color(p, bg));
        if (r < min) fails.add(fg + " on " + bg + ": " + fmt(r) + " < " + min);
    }

    private static Color color(Properties p, String token) {
        String v = p.getProperty("Nro." + token);
        if (v == null) throw new AssertionError("no token Nro." + token);
        return Color.decode(v.trim());
    }

    private static String fmt(double r) {
        return String.format(java.util.Locale.ROOT, "%.2f", r);
    }
}
