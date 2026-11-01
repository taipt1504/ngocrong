package dev.taipt.manager.ui.theme;

import java.awt.Color;

/** WCAG 2 contrast of two colors (docs/design/control-manager.md 3.5, 3.8): text >= 4.5, icons and borders >= 3. */
public final class Contrast {
    private Contrast() {
    }

    public static double ratio(Color a, Color b) {
        double la = luminance(a);
        double lb = luminance(b);
        return (Math.max(la, lb) + 0.05) / (Math.min(la, lb) + 0.05);
    }

    /** fg at alpha (0-255) painted over an opaque bg. */
    public static Color over(Color fg, int alpha, Color bg) {
        double a = alpha / 255.0;
        return new Color((int) Math.round(fg.getRed() * a + bg.getRed() * (1 - a)),
            (int) Math.round(fg.getGreen() * a + bg.getGreen() * (1 - a)),
            (int) Math.round(fg.getBlue() * a + bg.getBlue() * (1 - a)));
    }

    static double luminance(Color c) {
        return 0.2126 * channel(c.getRed()) + 0.7152 * channel(c.getGreen()) + 0.0722 * channel(c.getBlue());
    }

    private static double channel(int v) {
        double s = v / 255.0;
        return s <= 0.03928 ? s / 12.92 : Math.pow((s + 0.055) / 1.055, 2.4);
    }
}
