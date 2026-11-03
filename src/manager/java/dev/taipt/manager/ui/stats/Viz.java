package dev.taipt.manager.ui.stats;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.List;
import java.util.Locale;

import dev.taipt.manager.ui.Theme;

/**
 * The chart tokens and helpers of the Thống kê page (docs/design/stats-dashboard.md 5.2, dataviz method): the
 * categorical slots in a fixed order (validated by the skill's validator against the manager's surfaces: light
 * #FFFFFF, worst adjacent CVD ΔE 9.1; dark #1E293B, 8.4), the one-hue blue ramp for magnitude, hairline chrome, the
 * hover box, and number formats. Text always wears the text tokens, never a series color. Status colors (Theme.ok,
 * err...) are never series colors. Swing thread only.
 */
final class Viz {
    private static final int[] LIGHT = {0x2a78d6, 0xeb6834, 0x1baf7a, 0xeda100, 0xe87ba4, 0x008300, 0x6250d6, 0xe34948};
    private static final int[] DARK = {0x3987e5, 0xd95926, 0x199e70, 0xc98500, 0xd55181, 0x008300, 0x9085e9, 0xe66767};
    /** Sequential blue, light → dark (steps 100…700). */
    private static final int[] BLUE = {0xcde2fb, 0xb7d3f6, 0x9ec5f4, 0x86b6ef, 0x6da7ec, 0x5598e7, 0x3987e5, 0x2a78d6,
        0x256abf, 0x1c5cab, 0x184f95, 0x104281, 0x0d366b};

    private Viz() {
    }

    /** Categorical slot i (0 first), in the fixed order. */
    static Color series(int i) {
        int[] p = Theme.dark() ? DARK : LIGHT;
        return new Color(p[Math.floorMod(i, p.length)]);
    }

    /**
     * The sequential ramp at t in [0, 1]: more is further from the surface, so light → dark on the light theme and
     * dark → light on the dark one (its own steps, the darkest ones skipped: they would sink into the surface).
     */
    static Color ramp(double t) {
        t = Math.max(0, Math.min(1, t));
        if (Theme.dark()) {
            int hi = 1;
            int lo = BLUE.length - 3;
            return new Color(BLUE[lo - (int) Math.round(t * (lo - hi))]);
        }
        return new Color(BLUE[(int) Math.round(t * (BLUE.length - 1))]);
    }

    static Color grid() {
        return Theme.line();
    }

    static Color axis() {
        return Theme.dark() ? new Color(0x475569) : new Color(0xCBD5E1);
    }

    static Color text() {
        return Theme.text();
    }

    static Color muted() {
        return Theme.muted();
    }

    static Color surface() {
        return Theme.surface();
    }

    static Graphics2D smooth(java.awt.Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        return g;
    }

    static Font small(Font base) {
        return base.deriveFont(Font.PLAIN, Theme.pt(11f));
    }

    /** A rounded top (4 px) with a square base: a bar growing from the baseline at y + h. */
    static void bar(Graphics2D g, double x, double y, double w, double h, boolean roundTop) {
        if (h <= 0 || w <= 0) return;
        double r = roundTop ? Math.min(4, Math.min(w / 2, h)) : 0;
        java.awt.geom.Path2D.Double p = new java.awt.geom.Path2D.Double();
        p.moveTo(x, y + h);
        p.lineTo(x, y + r);
        if (r > 0) p.quadTo(x, y, x + r, y);
        p.lineTo(x + w - r, y);
        if (r > 0) p.quadTo(x + w, y, x + w, y + r);
        p.lineTo(x + w, y + h);
        p.closePath();
        g.fill(p);
    }

    /** One line of the hover box: a swatch (null for none), a name and a value. */
    static final class Line {
        final Color swatch;
        final String name;
        final String value;

        Line(Color swatch, String name, String value) {
            this.swatch = swatch;
            this.name = name;
            this.value = value;
        }
    }

    /** The hover box near (x, y), kept inside the component: a title, then name … value rows. */
    static void tip(Graphics2D g, int compW, int compH, int x, int y, String title, List<Line> lines) {
        Font f = small(g.getFont());
        Font bold = f.deriveFont(Font.BOLD);
        FontMetrics fm = g.getFontMetrics(f);
        int pad = 8;
        int sw = 10;
        int nameW = 0;
        int valW = 0;
        for (Line l : lines) {
            nameW = Math.max(nameW, fm.stringWidth(l.name));
            valW = Math.max(valW, fm.stringWidth(l.value));
        }
        int w = Math.max(g.getFontMetrics(bold).stringWidth(title), sw + 6 + nameW + 16 + valW) + pad * 2;
        int lh = fm.getHeight();
        int h = pad * 2 + lh * (lines.size() + 1);
        int bx = x + 14;
        if (bx + w > compW - 2) bx = x - 14 - w;
        bx = Math.max(2, bx);
        int by = Math.max(2, Math.min(y - h / 2, compH - h - 2));
        g.setColor(Theme.surfaceRaised());
        g.fillRoundRect(bx, by, w, h, 8, 8);
        g.setColor(Theme.line());
        g.setStroke(new BasicStroke(1f));
        g.drawRoundRect(bx, by, w, h, 8, 8);
        int ty = by + pad + fm.getAscent();
        g.setFont(bold);
        g.setColor(text());
        g.drawString(title, bx + pad, ty);
        g.setFont(f);
        for (Line l : lines) {
            ty += lh;
            int tx = bx + pad;
            if (l.swatch != null) {
                g.setColor(l.swatch);
                g.fillRoundRect(tx, ty - fm.getAscent() + 2, sw, sw, 3, 3);
            }
            g.setColor(muted());
            g.drawString(l.name, tx + sw + 6, ty);
            g.setColor(text());
            g.drawString(l.value, bx + w - pad - fm.stringWidth(l.value), ty);
        }
    }

    // ---- numbers ----------------------------------------------------------------------------------------------

    /** 1 234 → "1,2N", 3 400 000 → "3,4Tr", 2 100 000 000 → "2,1T"; a sign kept; below 1 000 at most one decimal. */
    static String compact(double v) {
        if (Double.isNaN(v)) return "—";
        String sign = v < 0 ? "−" : "";
        double a = Math.abs(v);
        String unit = "";
        if (a >= 1e9) {
            a /= 1e9;
            unit = "T";
        } else if (a >= 1e6) {
            a /= 1e6;
            unit = "Tr";
        } else if (a >= 1e3) {
            a /= 1e3;
            unit = "N";
        }
        String s = a >= 100 || unit.isEmpty() && a == Math.rint(a) ? String.valueOf(Math.round(a))
            : String.format(Locale.ROOT, "%.1f", a).replace('.', ',');
        if (s.endsWith(",0")) s = s.substring(0, s.length() - 2);
        return sign + s + unit;
    }

    /** Exact, grouped by thin spaces: 1 234 567. */
    static String exact(long v) {
        return String.format(Locale.ROOT, "%,d", v).replace(',', ' ');
    }

    static String dec(double v, int digits) {
        if (Double.isNaN(v) || Double.isInfinite(v)) return "—";
        return String.format(Locale.ROOT, "%." + digits + "f", v).replace('.', ',');
    }

    static String percent(double ratio) {
        if (Double.isNaN(ratio)) return "—";
        return dec(ratio * 100, ratio * 100 >= 10 ? 0 : 1) + " %";
    }

    /** 5 400 000 ms → "1 g 30 ph". */
    static String hours(long ms) {
        long m = ms / 60_000L;
        if (m < 60) return m + " ph";
        return (m / 60) + " g" + (m % 60 > 0 ? " " + m % 60 + " ph" : "");
    }

    /** Clean axis ticks from 0 to at least max: 0, step, 2·step… with step 1, 2 or 5 × 10^k. */
    static double[] ticks(double max, int wanted) {
        if (!(max > 0)) return new double[] {0, 1};
        double raw = max / Math.max(1, wanted);
        double p = Math.pow(10, Math.floor(Math.log10(raw)));
        double step = raw / p <= 1 ? p : raw / p <= 2 ? 2 * p : raw / p <= 5 ? 5 * p : 10 * p;
        int n = (int) Math.ceil(max / step - 1e-9);
        double[] t = new double[n + 1];
        for (int i = 0; i <= n; i++) t[i] = i * step;
        return t;
    }
}
