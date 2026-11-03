package dev.taipt.manager.ui.stats;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Path2D;
import java.util.ArrayList;
import java.util.List;
import java.util.function.DoubleFunction;
import java.util.function.IntFunction;

import javax.swing.JComponent;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableModel;

import dev.taipt.manager.stats.Downsample;
import dev.taipt.manager.ui.Theme;

/**
 * A time chart of the Thống kê page (docs/design/stats-dashboard.md 5.3): a 2 px line with a 10 % wash (one series)
 * or stacked bars (≤ 24 px, 4 px rounded top, 2 px surface gaps), one y axis from 0, hairline grid, a legend for two
 * series or more, the last value labeled on a line. Hover or the arrow keys (it takes focus) show the bucket's exact
 * values in a box; the same values are the table twin (table()). More buckets than the plot holds are merged by
 * time-weighted mean (stats.Downsample) when painted; the data itself never changes on the Swing thread.
 */
final class XYChart extends JComponent {
    enum Mode { LINE, STACK }

    private final Mode mode;
    private String[] names = new String[0];
    private int[] slots = new int[0];
    private double[] x = new double[0];
    private double[][] y = new double[0][];
    private double[] w;
    private IntFunction<String> label = i -> "";
    private DoubleFunction<String> axisFmt = Viz::compact;
    private DoubleFunction<String> valueFmt = Viz::compact;
    /** Hover box and table twin: exact values (valueFmt stays for the end label). */
    private DoubleFunction<String> exactFmt;
    private String unit = "";
    private String empty = "Chưa có số liệu trong khoảng này.";
    /** Extra lines of the hover box for a bucket (the "trong đó" parts), or null. */
    private IntFunction<List<Viz.Line>> extra;
    private int hover = -1;
    /** The y axis top when fixed (100 for shares), 0 for one from the data. */
    private double fixedMax;
    // painted layout, for the hit test
    private double[][] shown = new double[0][];
    private double[] shownX = new double[0];
    private int[] shownFrom = new int[0];
    private int plotX, plotW, plotY, plotH;

    XYChart(Mode mode) {
        this.mode = mode;
        setFocusable(true);
        setOpaque(false);
        setPreferredSize(new Dimension(Theme.px(420), Theme.px(220)));
        MouseAdapter m = new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                setHover(hit(e.getX()));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!isFocusOwner()) setHover(-1);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                requestFocusInWindow();
            }
        };
        addMouseListener(m);
        addMouseMotionListener(m);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int n = shownX.length;
                if (n == 0) return;
                int k = e.getKeyCode();
                if (k == KeyEvent.VK_RIGHT) setHover(Math.min(n - 1, hover + 1));
                else if (k == KeyEvent.VK_LEFT) setHover(hover < 0 ? n - 1 : Math.max(0, hover - 1));
                else if (k == KeyEvent.VK_HOME) setHover(0);
                else if (k == KeyEvent.VK_END) setHover(n - 1);
                else if (k == KeyEvent.VK_ESCAPE) setHover(-1);
            }
        });
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                setHover(-1);
            }

            @Override
            public void focusGained(FocusEvent e) {
                repaint();
            }
        });
    }

    /**
     * @param names series names (legend, hover, table)
     * @param slots categorical slot of each series (color follows the series, never its rank)
     * @param x bucket starts (ms)
     * @param y values per series and bucket, NaN for none
     * @param w weight of each bucket (in-game ms) for merging, null for equal
     * @param label a bucket's name ("Thứ 3 04/11 14:00")
     */
    void setData(String[] names, int[] slots, double[] x, double[][] y, double[] w, IntFunction<String> label) {
        this.names = names;
        this.slots = slots;
        this.x = x;
        this.y = y;
        this.w = w;
        this.label = label;
        hover = -1;
        repaint();
    }

    /** A name and the hovered value for screen readers (a plain JComponent has no accessible context). */
    @Override
    public javax.accessibility.AccessibleContext getAccessibleContext() {
        if (accessibleContext == null) {
            accessibleContext = new AccessibleJComponent() {
                @Override
                public javax.accessibility.AccessibleRole getAccessibleRole() {
                    return javax.accessibility.AccessibleRole.CANVAS;
                }
            };
        }
        return accessibleContext;
    }

    void setFormats(DoubleFunction<String> axis, DoubleFunction<String> value, String unit) {
        this.axisFmt = axis;
        this.valueFmt = value;
        this.unit = unit;
    }

    void setExact(DoubleFunction<String> f) {
        exactFmt = f;
    }

    private String exactValue(double v) {
        return Double.isNaN(v) ? "—" : (exactFmt != null ? exactFmt : valueFmt).apply(v);
    }

    void setFixedMax(double max) {
        fixedMax = max;
    }

    void setExtra(IntFunction<List<Viz.Line>> extra) {
        this.extra = extra;
    }

    void setEmptyText(String t) {
        empty = t;
    }

    private void setHover(int i) {
        if (i == hover) return;
        hover = i;
        getAccessibleContext().setAccessibleDescription(i >= 0 ? describe(i) : null);
        repaint();
    }

    private String describe(int i) {
        StringBuilder b = new StringBuilder(label.apply(shownFrom[i]));
        for (int s = 0; s < names.length; s++) b.append(", ").append(names[s]).append(' ').append(exactValue(shown[s][i]));
        return b.toString();
    }

    private int hit(int px) {
        int n = shownX.length;
        if (n == 0 || plotW <= 0 || px < plotX - 8 || px > plotX + plotW + 8) return -1;
        double band = plotW / (double) n;
        return Math.max(0, Math.min(n - 1, (int) ((px - plotX) / band)));
    }

    private boolean hasData() {
        for (double[] s : y) {
            for (double v : s) {
                if (!Double.isNaN(v) && v != 0) return true;
            }
        }
        return false;
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = Viz.smooth(g0);
        g.setFont(Viz.small(getFont()));
        FontMetrics fm = g.getFontMetrics();
        int width = getWidth();
        int height = getHeight();
        boolean any = x.length > 0 && hasData();
        int legendH = names.length >= 2 && any ? paintLegend(g, fm) + 6 : 0;
        if (!any) {
            g.setColor(Viz.muted());
            g.drawString(empty, (width - fm.stringWidth(empty)) / 2, legendH + (height - legendH) / 2);
            shownX = new double[0];
            g.dispose();
            return;
        }

        int bottomH = fm.getHeight() + 6;
        plotY = legendH + fm.getAscent() / 2 + 2;
        plotH = Math.max(20, height - plotY - bottomH);
        // merge buckets to fit: at least 3 px per bucket for a line, 4 px for a bar
        int estW = Math.max(40, width - 60);
        int max = Math.max(2, estW / (mode == Mode.LINE ? 3 : 4));
        shown = new double[y.length][];
        double[][] first = Downsample.mean(x, y.length > 0 ? y[0] : new double[x.length], w, max);
        shownX = first[0];
        for (int s = 0; s < y.length; s++) shown[s] = s == 0 ? first[1] : Downsample.mean(x, y[s], w, max)[1];
        int n = shownX.length;
        shownFrom = new int[n];
        for (int i = 0, j = 0; i < n; i++) {
            while (j < x.length && x[j] < shownX[i]) j++;
            shownFrom[i] = Math.min(j, x.length - 1);
        }

        double top = 0;
        for (int i = 0; i < n; i++) {
            double sum = 0;
            for (int s = 0; s < shown.length; s++) {
                double v = shown[s][i];
                if (Double.isNaN(v)) continue;
                if (mode == Mode.STACK) sum += Math.max(0, v);
                else top = Math.max(top, v);
            }
            if (mode == Mode.STACK) top = Math.max(top, sum);
        }
        double[] ticks = Viz.ticks(fixedMax > 0 ? fixedMax : top * 1.05, Math.max(2, plotH / Theme.px(40)));
        double yMax = ticks[ticks.length - 1];
        int axisW = 0;
        for (double t : ticks) axisW = Math.max(axisW, fm.stringWidth(axisFmt.apply(t)));
        plotX = axisW + 8;
        int endLabel = mode == Mode.LINE ? fm.stringWidth(valueFmt.apply(lastValue())) + 10 : 4;
        plotW = Math.max(20, width - plotX - endLabel);

        // grid and y labels
        g.setStroke(new BasicStroke(1f));
        for (double t : ticks) {
            int yy = yOf(t, yMax);
            g.setColor(t == 0 ? Viz.axis() : Viz.grid());
            g.drawLine(plotX, yy, plotX + plotW, yy);
            g.setColor(Viz.muted());
            String s = axisFmt.apply(t);
            g.drawString(s, plotX - 6 - fm.stringWidth(s), yy + fm.getAscent() / 2 - 1);
        }
        double band = plotW / (double) n;
        if (hover >= 0 && hover < n) {
            g.setColor(Theme.surfaceRaised());
            g.fillRect((int) (plotX + hover * band), plotY, Math.max(1, (int) Math.ceil(band)), plotH);
        }
        if (mode == Mode.STACK) paintBars(g, n, band, yMax);
        else paintLines(g, fm, n, band, yMax);
        paintXLabels(g, fm, n, band, height);
        if (isFocusOwner()) {
            g.setColor(Theme.lineOn());
            g.setStroke(new BasicStroke(2f));
            g.drawRoundRect(1, 1, width - 3, height - 3, 8, 8);
        }
        if (hover >= 0 && hover < n) {
            List<Viz.Line> lines = new ArrayList<>();
            for (int s = shown.length - 1; s >= 0; s--) {
                lines.add(new Viz.Line(Viz.series(slots[s]),
                    names[s], exactValue(shown[s][hover]) + (unit.isEmpty() ? "" : " " + unit)));
            }
            if (extra != null && n == x.length) {
                List<Viz.Line> more = extra.apply(hover);
                if (more != null) lines.addAll(more);
            }
            String title = label.apply(shownFrom[hover]) + (n < x.length ? " (gộp)" : "");
            int hx = (int) (plotX + (hover + 0.5) * band);
            Viz.tip(g, width, height, hx, plotY + plotH / 3, title, lines);
        }
        g.dispose();
    }

    private double lastValue() {
        if (shown.length == 0) return Double.NaN;
        double[] s = shown[0];
        for (int i = s.length - 1; i >= 0; i--) {
            if (!Double.isNaN(s[i])) return s[i];
        }
        return Double.NaN;
    }

    private int yOf(double v, double yMax) {
        return plotY + plotH - (int) Math.round(v / yMax * plotH);
    }

    private void paintBars(Graphics2D g, int n, double band, double yMax) {
        double bw = Math.min(Theme.px(24), Math.max(1, band * 0.72));
        for (int i = 0; i < n; i++) {
            double bx = plotX + i * band + (band - bw) / 2;
            double base = plotY + plotH;
            int topSeries = -1;
            for (int s = 0; s < shown.length; s++) {
                if (!Double.isNaN(shown[s][i]) && shown[s][i] > 0) topSeries = s;
            }
            for (int s = 0; s < shown.length; s++) {
                double v = shown[s][i];
                if (Double.isNaN(v) || v <= 0) continue;
                double h = v / yMax * plotH;
                double gap = s == topSeries || h < 3 ? 0 : 2; // 2 px of surface between segments
                g.setColor(Viz.series(slots[s]));
                Viz.bar(g, bx, base - h, bw, Math.max(0.5, h - gap), s == topSeries);
                base -= h;
            }
        }
    }

    private void paintLines(Graphics2D g, FontMetrics fm, int n, double band, double yMax) {
        for (int s = 0; s < shown.length; s++) {
            Color c = Viz.series(slots[s]);
            Path2D.Double line = new Path2D.Double();
            Path2D.Double area = new Path2D.Double();
            boolean open = false;
            double firstX = 0;
            double lastX = 0;
            for (int i = 0; i < n; i++) {
                double v = shown[s][i];
                double px = plotX + (i + 0.5) * band;
                if (Double.isNaN(v)) { // a gap in play stays a gap
                    if (open) closeArea(area, lastX, firstX);
                    open = false;
                    continue;
                }
                double py = yOf(v, yMax);
                if (!open) {
                    line.moveTo(px, py);
                    area.moveTo(px, plotY + plotH);
                    area.lineTo(px, py);
                    firstX = px;
                    open = true;
                } else {
                    line.lineTo(px, py);
                    area.lineTo(px, py);
                }
                lastX = px;
            }
            if (open) closeArea(area, lastX, firstX);
            if (shown.length == 1) {
                g.setColor(new Color(c.getRed(), c.getGreen(), c.getBlue(), 26));
                g.fill(area);
            }
            g.setColor(c);
            g.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.draw(line);
            // single points (no neighbour) and the hovered point get a dot with a surface ring
            for (int i = 0; i < n; i++) {
                double v = shown[s][i];
                if (Double.isNaN(v)) continue;
                boolean alone = (i == 0 || Double.isNaN(shown[s][i - 1])) && (i == n - 1 || Double.isNaN(shown[s][i + 1]));
                if (alone || i == hover) dot(g, plotX + (i + 0.5) * band, yOf(v, yMax), c);
            }
            if (s == 0) {
                for (int i = n - 1; i >= 0; i--) {
                    if (Double.isNaN(shown[s][i])) continue;
                    double px = plotX + (i + 0.5) * band;
                    int py = yOf(shown[s][i], yMax);
                    dot(g, px, py, c);
                    g.setColor(Viz.text());
                    g.drawString(valueFmt.apply(shown[s][i]), (int) px + 7, py + fm.getAscent() / 2 - 1);
                    break;
                }
            }
        }
    }

    private void closeArea(Path2D.Double area, double lastX, double firstX) {
        area.lineTo(lastX, plotY + plotH);
        area.lineTo(firstX, plotY + plotH);
        area.closePath();
    }

    private static void dot(Graphics2D g, double px, double py, Color c) {
        g.setColor(Viz.surface());
        g.fill(new java.awt.geom.Ellipse2D.Double(px - 6, py - 6, 12, 12));
        g.setColor(c);
        g.fill(new java.awt.geom.Ellipse2D.Double(px - 4, py - 4, 8, 8));
    }

    private void paintXLabels(Graphics2D g, FontMetrics fm, int n, double band, int height) {
        g.setColor(Viz.muted());
        int y0 = height - fm.getDescent() - 2;
        int lastEnd = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            String s = shortLabel(shownFrom[i]);
            if (s.isEmpty()) continue;
            int sw = fm.stringWidth(s);
            int cx = (int) (plotX + (i + 0.5) * band - sw / 2.0);
            cx = Math.max(0, Math.min(getWidth() - sw, cx));
            if (cx < lastEnd + 10) continue;
            g.drawString(s, cx, y0);
            lastEnd = cx + sw;
        }
    }

    /** The axis name of a bucket: the part of its label after "|" when the label has one, else the label. */
    private String shortLabel(int i) {
        String s = axisLabel != null ? axisLabel.apply(i) : label.apply(i);
        return s != null ? s : "";
    }

    private IntFunction<String> axisLabel;

    /** Short axis labels per bucket ("" to skip one); the hover keeps the full label. */
    void setAxisLabels(IntFunction<String> f) {
        axisLabel = f;
    }

    /** The values as a table: one row per bucket, one column per series. */
    TableModel table() {
        return new AbstractTableModel() {
            @Override
            public int getRowCount() {
                return x.length;
            }

            @Override
            public int getColumnCount() {
                return names.length + 1;
            }

            @Override
            public String getColumnName(int c) {
                return c == 0 ? "Thời gian" : names[c - 1] + (unit.isEmpty() ? "" : " (" + unit + ")");
            }

            @Override
            public Object getValueAt(int r, int c) {
                if (c == 0) return label.apply(r);
                double v = y[c - 1][r];
                return exactValue(v);
            }
        };
    }

    /** Swatch and name per series, wrapping to more rows when narrow. @return the height used */
    private int paintLegend(Graphics2D g, FontMetrics fm) {
        int lx = 0;
        int ly = fm.getAscent();
        for (int s = 0; s < names.length; s++) {
            int need = 14 + fm.stringWidth(names[s]) + 14;
            if (lx + need > getWidth() && lx > 0) {
                lx = 0;
                ly += fm.getHeight();
            }
            g.setColor(Viz.series(slots[s]));
            g.fillRoundRect(lx, ly - fm.getAscent() + 2, 10, 10, 3, 3);
            g.setColor(Viz.muted());
            g.drawString(names[s], lx + 14, ly);
            lx += need;
        }
        return ly + fm.getDescent();
    }

    // ---- painting into an image without a screen (tests) --------------------------------------------------------

    int shownCount() {
        return shownX.length;
    }
}
