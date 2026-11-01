package dev.taipt.manager.ui.shell;

import java.awt.BasicStroke;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;

import dev.taipt.manager.ui.Icons;
import dev.taipt.manager.ui.Theme;

/** The left rail of the shell (docs/design/control-manager.md 3.1): five sections, icon over label. Swing thread only. */
public final class NavRail extends JPanel {
    private static final String[] ICONS = {Icons.HOME, Icons.USER, Icons.GROUP, Icons.LOG, Icons.SETTINGS};
    private final List<JToggleButton> items = new ArrayList<>();
    private final NavState nav;

    public NavRail(NavState nav) {
        this.nav = nav;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createCompoundBorder(Theme.lines(0, 0, 0, 1),
            BorderFactory.createEmptyBorder(Theme.S2, Theme.S1, Theme.S2, Theme.S1)));
        for (int i = 0; i < NavState.PAGES.size(); i++) {
            String page = NavState.PAGES.get(i);
            Item b = new Item(NavState.TITLES.get(i), ICONS[i]);
            String key = Shortcuts.text(Shortcuts.menu(KeyEvent.VK_1 + i));
            b.setToolTipText(NavState.TITLES.get(i) + " (" + key + ")");
            b.getAccessibleContext().setAccessibleName(NavState.TITLES.get(i));
            b.addActionListener(e -> nav.select(page));
            b.setAlignmentX(CENTER_ALIGNMENT);
            items.add(b);
            add(b);
            add(Box.createVerticalStrut(Theme.S1));
        }
        add(Box.createVerticalGlue());
        nav.addListener(this::sync);
        sync();
    }

    /** A count on a section (unread warnings of Nhật ký), 0 for none. */
    public void setBadge(String page, int n) {
        int i = NavState.PAGES.indexOf(page);
        if (i < 0) return;
        Item it = (Item) items.get(i);
        if (it.badge != n) {
            it.badge = n;
            it.getAccessibleContext().setAccessibleName(NavState.TITLES.get(i) + (n > 0 ? ", " + n + " cảnh báo mới" : ""));
            it.repaint();
        }
    }

    private void sync() {
        for (int i = 0; i < items.size(); i++) items.get(i).setSelected(i == nav.index());
    }

    /** One section: painted selection (tinted fill and an accent bar), the label in the accent color when selected. */
    private static final class Item extends JToggleButton {
        int badge;

        Item(String text, String icon) {
            super(text, Icons.icon(icon, 20));
            setVerticalTextPosition(SwingConstants.BOTTOM);
            setHorizontalTextPosition(SwingConstants.CENTER);
            setIconTextGap(3);
            setFocusable(false); // ⌘/Ctrl+1…5 reach every section; a focused rail item read as a second selection
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFont(getFont().deriveFont(Font.PLAIN, 11.5f));
            setBorder(BorderFactory.createEmptyBorder(Theme.S2, Theme.S1, Theme.S2, Theme.S1));
            Dimension d = new Dimension(76, 56);
            setPreferredSize(d);
            setMaximumSize(d);
            setMinimumSize(d);
            addChangeListener(e -> setForeground(isSelected() ? Theme.accent() : Theme.text()));
        }

        @Override
        protected void paintComponent(Graphics g0) {
            Graphics2D g = (Graphics2D) g0.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (isSelected() || getModel().isRollover()) {
                g.setColor(isSelected() ? Theme.selected() : Theme.surfaceRaised());
                g.fillRoundRect(2, 0, getWidth() - 4, getHeight(), 10, 10);
            }
            if (isSelected()) {
                g.setColor(Theme.accent());
                g.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.drawLine(2, 10, 2, getHeight() - 10);
            }
            if (isFocusOwner()) {
                g.setColor(Theme.lineOn());
                g.setStroke(new BasicStroke(2f));
                g.drawRoundRect(3, 1, getWidth() - 6, getHeight() - 2, 10, 10);
            }
            g.dispose();
            setForeground(isSelected() ? Theme.accent() : Theme.text());
            super.paintComponent(g0);
            if (badge > 0) {
                Graphics2D b = (Graphics2D) g0.create();
                b.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                String t = badge > 99 ? "99+" : String.valueOf(badge);
                b.setFont(getFont().deriveFont(Font.BOLD, 10f));
                int w = Math.max(16, b.getFontMetrics().stringWidth(t) + 8);
                int x = getWidth() / 2 + 6;
                b.setColor(Theme.err());
                b.fillRoundRect(x, 4, w, 16, 16, 16);
                b.setColor(Theme.dark() ? Theme.bg() : java.awt.Color.WHITE);
                b.drawString(t, x + (w - b.getFontMetrics().stringWidth(t)) / 2, 16);
                b.dispose();
            }
        }
    }

    /** For tests and the palette: the button of a page. */
    JComponent item(int i) {
        return items.get(i);
    }
}
