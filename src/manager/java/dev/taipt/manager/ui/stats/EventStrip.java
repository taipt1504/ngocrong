package dev.taipt.manager.ui.stats;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Path2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.LongFunction;

import javax.swing.JComponent;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableModel;

import dev.taipt.manager.stats.StatEvent;
import dev.taipt.manager.stats.StatsQuery;
import dev.taipt.manager.ui.Theme;

/**
 * Deaths, disconnects and logins on one time axis (docs/design/stats-dashboard.md 5.3): one lane per kind with its
 * name, each kind its own shape as well as its slot color (a cross for a death, a down triangle for a disconnect, a
 * dot for a login), so a mark never relies on color. Hover (nearest mark within 12 px) or the arrow keys show when,
 * which account and which map. table() lists every mark. Swing thread only.
 */
final class EventStrip extends JComponent {
    private static final char[] KINDS = {StatEvent.DEATH, StatEvent.DISCONNECT, StatEvent.LOGIN};
    private static final String[] NAMES = {"Chết", "Mất kết nối", "Đăng nhập"};
    private static final int[] SLOTS = {7, 1, 0};

    private List<StatsQuery.Mark> marks = Collections.emptyList();
    private long from, to;
    private IntFunction<String> account = i -> "";
    private IntFunction<String> mapName = String::valueOf;
    private LongFunction<String> time = String::valueOf;
    private int hover = -1;
    private final List<double[]> where = new ArrayList<>(); // x, y per mark painted

    EventStrip() {
        setFocusable(true);
        setOpaque(false);
        setPreferredSize(new Dimension(Theme.px(420), Theme.px(150)));
        MouseAdapter m = new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int best = -1;
                double bd = 144;
                for (int i = 0; i < where.size(); i++) {
                    double dx = where.get(i)[0] - e.getX();
                    double dy = where.get(i)[1] - e.getY();
                    if (dx * dx + dy * dy < bd) {
                        bd = dx * dx + dy * dy;
                        best = i;
                    }
                }
                set(best);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!isFocusOwner()) set(-1);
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
                int n = shown().size();
                if (n == 0) return;
                if (e.getKeyCode() == KeyEvent.VK_RIGHT) set(Math.min(n - 1, hover + 1));
                else if (e.getKeyCode() == KeyEvent.VK_LEFT) set(hover < 0 ? n - 1 : Math.max(0, hover - 1));
                else if (e.getKeyCode() == KeyEvent.VK_ESCAPE) set(-1);
            }
        });
        addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                set(-1);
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

    void setData(List<StatsQuery.Mark> marks, long from, long to, IntFunction<String> account, IntFunction<String> mapName,
                 LongFunction<String> time) {
        this.marks = marks;
        this.from = from;
        this.to = to;
        this.account = account;
        this.mapName = mapName;
        this.time = time;
        hover = -1;
        repaint();
    }

    /** The marks this strip draws (deaths, disconnects, logins; boss kills have their own chart). */
    private List<StatsQuery.Mark> shown() {
        List<StatsQuery.Mark> out = new ArrayList<>();
        for (StatsQuery.Mark k : marks) {
            if (lane(k.type) >= 0) out.add(k);
        }
        return out;
    }

    private static int lane(char t) {
        if (t == StatEvent.RELOGIN) t = StatEvent.LOGIN;
        for (int i = 0; i < KINDS.length; i++) {
            if (KINDS[i] == t) return i;
        }
        return -1;
    }

    private void set(int i) {
        if (i == hover) return;
        hover = i;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = Viz.smooth(g0);
        g.setFont(Viz.small(getFont()));
        FontMetrics fm = g.getFontMetrics();
        int labelW = 0;
        for (String n : NAMES) labelW = Math.max(labelW, fm.stringWidth(n));
        int px = labelW + 14 + 18;
        int pw = Math.max(20, getWidth() - px - 8);
        int axisH = fm.getHeight() + 4;
        int laneH = Math.max(18, (getHeight() - axisH) / KINDS.length);
        List<StatsQuery.Mark> list = shown();
        for (int l = 0; l < KINDS.length; l++) {
            int cy = l * laneH + laneH / 2;
            shape(g, KINDS[l], labelW + 14, cy, Viz.series(SLOTS[l]));
            g.setColor(Viz.muted());
            g.drawString(NAMES[l], 0, cy + fm.getAscent() / 2 - 1);
            g.setColor(Viz.grid());
            g.drawLine(px, cy, px + pw, cy);
        }
        where.clear();
        double span = Math.max(1, to - from);
        for (StatsQuery.Mark k : list) {
            int l = lane(k.type);
            double x = px + (k.at - from) / span * pw;
            double y = l * laneH + laneH / 2.0;
            where.add(new double[] {x, y});
            shape(g, KINDS[l], x, y, Viz.series(SLOTS[l]));
        }
        g.setColor(Viz.muted());
        int ay = KINDS.length * laneH + fm.getAscent() + 2;
        String a = time.apply(from);
        String b = time.apply(to - 1);
        g.drawString(a, px, ay);
        g.drawString(b, px + pw - fm.stringWidth(b), ay);
        if (list.isEmpty()) {
            String t = "Không có lần chết hay mất kết nối nào.";
            g.drawString(t, px + (pw - fm.stringWidth(t)) / 2, ay);
        }
        if (isFocusOwner()) {
            g.setColor(Theme.lineOn());
            g.setStroke(new BasicStroke(2f));
            g.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 8, 8);
        }
        if (hover >= 0 && hover < list.size()) {
            StatsQuery.Mark k = list.get(hover);
            double[] p = where.get(hover);
            g.setColor(Viz.text());
            g.setStroke(new BasicStroke(2f));
            g.draw(new java.awt.geom.Ellipse2D.Double(p[0] - 8, p[1] - 8, 16, 16));
            List<Viz.Line> lines = new ArrayList<>();
            lines.add(new Viz.Line(null, "Tài khoản", account.apply(k.account)));
            lines.add(new Viz.Line(null, "Map", k.map >= 0 ? mapName.apply(k.map) : "—"));
            Viz.tip(g, getWidth(), getHeight(), (int) p[0], (int) p[1],
                NAMES[lane(k.type)] + (k.type == StatEvent.RELOGIN ? " lại" : "") + " · " + time.apply(k.at), lines);
        }
        g.dispose();
    }

    private static void shape(Graphics2D g, char kind, double x, double y, Color c) {
        g.setColor(Viz.surface());
        g.fill(new java.awt.geom.Ellipse2D.Double(x - 7, y - 7, 14, 14));
        g.setColor(c);
        if (kind == StatEvent.DEATH) {
            g.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.draw(new java.awt.geom.Line2D.Double(x - 4, y - 4, x + 4, y + 4));
            g.draw(new java.awt.geom.Line2D.Double(x - 4, y + 4, x + 4, y - 4));
        } else if (kind == StatEvent.DISCONNECT) {
            Path2D.Double t = new Path2D.Double();
            t.moveTo(x - 5, y - 4);
            t.lineTo(x + 5, y - 4);
            t.lineTo(x, y + 5);
            t.closePath();
            g.fill(t);
        } else {
            g.fill(new java.awt.geom.Ellipse2D.Double(x - 4, y - 4, 8, 8));
        }
    }

    TableModel table() {
        List<StatsQuery.Mark> list = shown();
        return new AbstractTableModel() {
            @Override
            public int getRowCount() {
                return list.size();
            }

            @Override
            public int getColumnCount() {
                return 4;
            }

            @Override
            public String getColumnName(int c) {
                return new String[] {"Thời gian", "Loại", "Tài khoản", "Map"}[c];
            }

            @Override
            public Object getValueAt(int r, int c) {
                StatsQuery.Mark k = list.get(r);
                switch (c) {
                    case 0: return time.apply(k.at);
                    case 1: return NAMES[lane(k.type)] + (k.type == StatEvent.RELOGIN ? " lại" : "");
                    case 2: return account.apply(k.account);
                    default: return k.map >= 0 ? mapName.apply(k.map) : "—";
                }
            }
        };
    }
}
