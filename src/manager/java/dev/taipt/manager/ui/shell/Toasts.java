package dev.taipt.manager.ui.shell;

import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JRootPane;
import javax.swing.Timer;

import dev.taipt.manager.ui.Icons;
import dev.taipt.manager.ui.Theme;

/**
 * Feedback that does not need an answer (docs/design/control-manager.md 3.3): one pill at the bottom of the window,
 * gone after 4 s, never a dialog. Swing thread only.
 */
public final class Toasts {
    public static final int MS = 4000;
    private final JRootPane root;
    private final Pill pill = new Pill();
    private final Timer hide = new Timer(MS, e -> pill.setVisible(false));

    public Toasts(JRootPane root) {
        this.root = root;
        hide.setRepeats(false);
        pill.setVisible(false);
        root.getLayeredPane().add(pill, JLayeredPane.POPUP_LAYER);
    }

    public void show(String text) {
        show(text, false);
    }

    /** @param warn amber icon instead of the check. Names are masked in privacy mode (Privacy.scrub). */
    public void show(String text, boolean warn) {
        pill.setText(dev.taipt.manager.ui.Privacy.scrub(text));
        pill.setIcon(Icons.icon(warn ? Icons.WARN : Icons.CHECK, 14));
        pill.setSize(pill.getPreferredSize());
        int w = root.getLayeredPane().getWidth();
        int h = root.getLayeredPane().getHeight();
        pill.setLocation((w - pill.getWidth()) / 2, h - pill.getHeight() - 44);
        pill.setVisible(true);
        pill.repaint();
        hide.restart();
    }

    /** Test and screenshot access. */
    public String text() {
        return pill.isVisible() ? pill.getText() : "";
    }

    private static final class Pill extends JLabel {
        Pill() {
            setOpaque(false);
            setIconTextGap(8);
            setFont(getFont().deriveFont(Font.BOLD));
            setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 16));
        }

        @Override
        protected void paintComponent(Graphics g0) {
            Graphics2D g = (Graphics2D) g0.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(Theme.surface());
            g.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, getHeight(), getHeight());
            g.setColor(Theme.lineOn());
            g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, getHeight(), getHeight());
            g.dispose();
            setForeground(Theme.text());
            super.paintComponent(g0);
        }
    }
}
