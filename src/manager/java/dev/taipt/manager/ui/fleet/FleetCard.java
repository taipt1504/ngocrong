package dev.taipt.manager.ui.fleet;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

import dev.taipt.manager.ui.Theme;

/**
 * One account on Tổng quan (3.2): status shape and name, slot, where it stands, what it runs, the mod chip. Fixed
 * size, texts swapped in place on update (never rebuilt). Swing thread only.
 */
final class FleetCard extends JPanel {
    static final Dimension SIZE = new Dimension(Theme.px(250), Theme.px(96));
    final String id;
    private final JLabel name = new JLabel();
    private final JLabel slot = new JLabel();
    private final JLabel place = new JLabel();
    private final JLabel engine = new JLabel();
    private final JLabel mod = new JLabel();
    private String shown = "";
    private boolean selected;
    private FleetRow row;

    FleetCard(String id) {
        super(new BorderLayout(0, 2));
        this.id = id;
        setOpaque(false);
        setFocusable(true);
        setBorder(BorderFactory.createEmptyBorder(Theme.S2, Theme.S3, Theme.S2, Theme.S3));
        setPreferredSize(SIZE);
        name.setFont(name.getFont().deriveFont(Font.BOLD, Theme.pt(13f)));
        name.setIconTextGap(6);
        slot.setFont(slot.getFont().deriveFont(Font.PLAIN, Theme.pt(11.5f)));
        for (JLabel l : new JLabel[] {place, engine}) l.setFont(l.getFont().deriveFont(Font.PLAIN, Theme.pt(12f)));
        mod.setFont(mod.getFont().deriveFont(Font.BOLD, Theme.pt(11.5f)));
        mod.setIconTextGap(5);
        JPanel head = new JPanel(new BorderLayout(Theme.S2, 0));
        head.setOpaque(false);
        head.add(name, BorderLayout.CENTER);
        head.add(slot, BorderLayout.EAST);
        JPanel body = new JPanel(new GridLayout(3, 1, 0, 1));
        body.setOpaque(false);
        body.add(place);
        body.add(engine);
        body.add(mod);
        add(head, BorderLayout.NORTH);
        add(body, BorderLayout.CENTER);
    }

    /**
     * Swaps in what changed only: a label repaints itself when its text changes, a status icon is set again only when
     * its kind changed, and the card itself (background, error stripe) only when the row's kind changed. An ack then
     * repaints the mod line, not the whole card.
     *
     * @return whether anything shown changed
     */
    boolean update(FleetRow r) {
        FleetRow old = row;
        row = r;
        String k = r.key();
        if (k.equals(shown)) return false;
        shown = k;
        name.setText(r.label);
        if (old == null || old.kind != r.kind) name.setIcon(new StatusIcon(r.kind));
        slot.setText(r.slot);
        place.setText(r.state + (r.place.isEmpty() ? "" : " · " + r.place));
        engine.setText(r.engine.isEmpty() ? " " : r.engine);
        mod.setText(r.mod.isEmpty() ? " " : "Mod: " + r.mod);
        if (old == null || old.mod.isEmpty() != r.mod.isEmpty() || old.modKind != r.modKind) {
            mod.setIcon(r.mod.isEmpty() ? null : new StatusIcon(r.modKind, 10));
        }
        mod.setToolTipText(r.modDetails.isEmpty() ? null : "<html>" + String.join("<br>", r.modDetails) + "</html>");
        getAccessibleContext().setAccessibleName(r.label + ", " + r.state + (r.mod.isEmpty() ? "" : ", mod " + r.mod));
        recolor();
        if (old == null || old.kind != r.kind) repaint();
        return true;
    }

    void recolor() {
        if (row == null) return;
        name.setForeground(Theme.text());
        slot.setForeground(Theme.muted());
        place.setForeground(row.kind == Kind.ERROR || row.kind == Kind.WARN ? StatusIcon.color(row.kind) : Theme.text());
        engine.setForeground(Theme.muted());
        mod.setForeground(row.mod.isEmpty() ? Theme.muted() : StatusIcon.color(row.modKind));
    }

    void setSelected(boolean on) {
        if (selected != on) {
            selected = on;
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(selected ? Theme.selected() : Theme.surface());
        g.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
        g.setColor(selected || isFocusOwner() ? Theme.lineOn() : Theme.line());
        g.setStroke(new java.awt.BasicStroke(selected || isFocusOwner() ? 2f : 1f));
        g.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 12, 12);
        if (row != null && (row.kind == Kind.ERROR || row.kind == Kind.WARN)) {
            g.setColor(StatusIcon.color(row.kind));
            g.fillRoundRect(0, 10, 4, getHeight() - 20, 4, 4);
        }
        g.dispose();
    }
}
