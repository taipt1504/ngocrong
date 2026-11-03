package dev.taipt.manager.ui.stats;

import java.awt.BasicStroke;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JComponent;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableModel;

import dev.taipt.manager.ui.Theme;

/**
 * TN/giờ by hour of day × day of week (docs/design/stats-dashboard.md 5.3): one blue ramp light → dark for more, a
 * cell with no time in game left as an outline, a scale legend with its numbers, 2 px of surface between cells. Hover
 * or the arrow keys show the cell's TN/giờ and its hours; table() is the twin. Swing thread only.
 */
final class HeatMap extends JComponent {
    static final String[] DAYS = {"T2", "T3", "T4", "T5", "T6", "T7", "CN"};
    private double[][] rate = new double[7][24];
    private long[][] ms = new long[7][24];
    private double max;
    private int hd = -1, hh = -1;
    private int cellX, cellY, cellW, cellH;

    HeatMap() {
        setFocusable(true);
        setOpaque(false);
        setPreferredSize(new Dimension(Theme.px(420), Theme.px(220)));
        MouseAdapter m = new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                if (cellW <= 0) return;
                int h = (e.getX() - cellX) / cellW;
                int d = (e.getY() - cellY) / cellH;
                if (e.getX() < cellX || e.getY() < cellY || h > 23 || d > 6) set(-1, -1);
                else set(d, h);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!isFocusOwner()) set(-1, -1);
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
                int d = Math.max(0, hd);
                int h = Math.max(0, hh);
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_RIGHT: h = Math.min(23, h + 1); break;
                    case KeyEvent.VK_LEFT: h = Math.max(0, h - 1); break;
                    case KeyEvent.VK_DOWN: d = Math.min(6, d + 1); break;
                    case KeyEvent.VK_UP: d = Math.max(0, d - 1); break;
                    case KeyEvent.VK_ESCAPE: set(-1, -1); return;
                    default: return;
                }
                set(d, h);
            }
        });
        addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                set(-1, -1);
            }
        });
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

    void setData(long[][] tn, long[][] inGameMs) {
        rate = new double[7][24];
        ms = inGameMs;
        max = 0;
        for (int d = 0; d < 7; d++) {
            for (int h = 0; h < 24; h++) {
                rate[d][h] = inGameMs[d][h] > 0 ? tn[d][h] * 3_600_000.0 / inGameMs[d][h] : Double.NaN;
                if (!Double.isNaN(rate[d][h])) max = Math.max(max, rate[d][h]);
            }
        }
        repaint();
    }

    private void set(int d, int h) {
        if (d == hd && h == hh) return;
        hd = d;
        hh = h;
        getAccessibleContext().setAccessibleDescription(d >= 0 ? DAYS[d] + " " + h + " giờ: " + value(d, h) : null);
        repaint();
    }

    private String value(int d, int h) {
        return Double.isNaN(rate[d][h]) ? "không chơi" : Viz.compact(rate[d][h]) + " TN/giờ";
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = Viz.smooth(g0);
        g.setFont(Viz.small(getFont()));
        FontMetrics fm = g.getFontMetrics();
        int labelW = fm.stringWidth("CN") + 8;
        int legendH = fm.getHeight() + 14;
        int axisH = fm.getHeight() + 2;
        cellX = labelW;
        cellY = 0;
        cellW = Math.max(6, (getWidth() - labelW) / 24);
        cellH = Math.max(8, Math.min(Theme.px(26), (getHeight() - axisH - legendH) / 7));
        for (int d = 0; d < 7; d++) {
            g.setColor(Viz.muted());
            g.drawString(DAYS[d], 0, cellY + d * cellH + (cellH + fm.getAscent()) / 2 - 2);
            for (int h = 0; h < 24; h++) {
                int x = cellX + h * cellW;
                int y = cellY + d * cellH;
                if (Double.isNaN(rate[d][h])) {
                    g.setColor(Viz.grid());
                    g.drawRoundRect(x + 1, y + 1, cellW - 3, cellH - 3, 3, 3);
                } else {
                    g.setColor(Viz.ramp(max > 0 ? rate[d][h] / max : 0));
                    g.fillRoundRect(x + 1, y + 1, cellW - 2, cellH - 2, 3, 3); // 2 px of surface between cells
                }
                if (d == hd && h == hh) {
                    g.setColor(Viz.text());
                    g.setStroke(new BasicStroke(2f));
                    g.drawRoundRect(x, y, cellW - 1, cellH - 1, 4, 4);
                }
            }
        }
        int axisY = cellY + 7 * cellH + fm.getAscent() + 2;
        g.setColor(Viz.muted());
        for (int h = 0; h < 24; h += cellW < 18 ? 6 : 3) {
            g.drawString(String.valueOf(h), cellX + h * cellW + (cellW - fm.stringWidth(String.valueOf(h))) / 2, axisY);
        }
        // scale legend: the ramp in 6 steps with its two ends in numbers
        int ly = axisY + 8;
        String lo = "0";
        String hi = Viz.compact(max) + " TN/giờ";
        int lx = cellX;
        g.drawString(lo, lx, ly + fm.getAscent());
        lx += fm.stringWidth(lo) + 6;
        for (int i = 0; i < 6; i++) {
            g.setColor(Viz.ramp(i / 5.0));
            g.fillRoundRect(lx + i * 18, ly + 2, 16, fm.getAscent() - 2, 3, 3);
        }
        g.setColor(Viz.muted());
        g.drawString(hi, lx + 6 * 18 + 6, ly + fm.getAscent());
        String none = "ô viền: không chơi";
        int nx = lx + 6 * 18 + 6 + fm.stringWidth(hi) + 16;
        if (nx + fm.stringWidth(none) < getWidth()) g.drawString(none, nx, ly + fm.getAscent());
        if (isFocusOwner()) {
            g.setColor(Theme.lineOn());
            g.setStroke(new BasicStroke(2f));
            g.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 8, 8);
        }
        if (hd >= 0) {
            List<Viz.Line> l = new ArrayList<>();
            l.add(new Viz.Line(null, "TN/giờ", Double.isNaN(rate[hd][hh]) ? "—" : Viz.exact(Math.round(rate[hd][hh]))));
            l.add(new Viz.Line(null, "Thời gian chơi", Viz.hours(ms[hd][hh])));
            Viz.tip(g, getWidth(), getHeight(), cellX + hh * cellW + cellW / 2, cellY + hd * cellH + cellH / 2,
                DAYS[hd] + ", " + hh + ":00–" + (hh + 1) + ":00", l);
        }
        g.dispose();
    }

    TableModel table() {
        return new AbstractTableModel() {
            @Override
            public int getRowCount() {
                return 7;
            }

            @Override
            public int getColumnCount() {
                return 25;
            }

            @Override
            public String getColumnName(int c) {
                return c == 0 ? "Thứ" : (c - 1) + "h";
            }

            @Override
            public Object getValueAt(int r, int c) {
                if (c == 0) return DAYS[r];
                double v = rate[r][c - 1];
                return Double.isNaN(v) ? "—" : Viz.compact(v);
            }
        };
    }
}
