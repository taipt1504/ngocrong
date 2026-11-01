package dev.taipt.manager.ui.shell;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import dev.taipt.manager.ui.Icons;
import dev.taipt.manager.ui.Theme;

/**
 * Bands under the top bar for what needs the user (docs/design/control-manager.md 3.3, 3.7): a failed save with
 * "Thử lại", an old game. One band per key: showing the same key again replaces it. Swing thread only.
 */
public final class Banners extends JPanel {
    public enum Kind { ERROR, WARN, INFO }

    public Banners() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false);
    }

    /**
     * @param actions label, action pairs (String, Runnable); each closes the band after running
     */
    public void show(String key, Kind kind, String text, Object... actions) {
        hide(key);
        Band b = new Band(kind);
        b.setName(key);
        JLabel l = new JLabel(text, Icons.icon(kind == Kind.INFO ? Icons.CHECK : Icons.WARN, 16, color(kind)), JLabel.LEFT);
        l.setIconTextGap(8);
        b.add(l, BorderLayout.CENTER);
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, Theme.S1, 0));
        buttons.setOpaque(false);
        for (int i = 0; i + 1 < actions.length; i += 2) {
            Runnable r = (Runnable) actions[i + 1];
            JButton a = new JButton((String) actions[i]);
            a.addActionListener(e -> {
                hide(key);
                r.run();
            });
            buttons.add(a);
        }
        JButton close = Theme.tool(new JButton(Icons.icon(Icons.CLOSE, 14)));
        close.setToolTipText("Đóng");
        close.getAccessibleContext().setAccessibleName("Đóng thông báo");
        close.addActionListener(e -> hide(key));
        buttons.add(close);
        b.add(buttons, BorderLayout.EAST);
        add(b);
        revalidate();
        repaint();
    }

    public void hide(String key) {
        for (java.awt.Component c : getComponents()) {
            if (key.equals(c.getName())) remove(c);
        }
        revalidate();
        repaint();
    }

    public int count() {
        return getComponentCount();
    }

    static Color color(Kind k) {
        return k == Kind.ERROR ? Theme.err() : k == Kind.WARN ? Theme.waitColor() : Theme.busy();
    }

    private static final class Band extends JPanel {
        private final Kind kind;

        Band(Kind kind) {
            super(new BorderLayout(Theme.S2, 0));
            this.kind = kind;
            setBorder(BorderFactory.createCompoundBorder(Theme.lines(0, 0, 1, 0),
                BorderFactory.createEmptyBorder(Theme.S1 + 2, Theme.S3, Theme.S1 + 2, Theme.S2)));
        }

        @Override
        protected void paintComponent(Graphics g) {
            g.setColor(Theme.surface());
            g.fillRect(0, 0, getWidth(), getHeight());
            g.setColor(Theme.tint(color(kind)));
            g.fillRect(0, 0, getWidth(), getHeight());
            g.setColor(color(kind));
            g.fillRect(0, 0, 4, getHeight());
        }
    }
}
