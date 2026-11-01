package dev.taipt.manager.ui.shell;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JRootPane;
import javax.swing.KeyStroke;

import dev.taipt.manager.ui.Theme;

/**
 * A card over a dimmed window, in the root pane's popup layer rather than a separate window: no focus quirks of an
 * owner-less JWindow, and it paints with the window (screenshots). Esc or a click outside closes it. Swing thread only.
 */
abstract class Overlay extends JPanel {
    private final JRootPane root;
    protected final JPanel card = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            g.setColor(Theme.surface());
            g.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
            g.setColor(Theme.line());
            g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
        }
    };
    private final int cardWidth;
    private final int cardHeight;

    Overlay(JRootPane root, int width, int height) {
        super(null);
        this.root = root;
        this.cardWidth = width;
        this.cardHeight = height;
        setOpaque(false);
        card.setOpaque(false);
        add(card);
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!card.getBounds().contains(e.getPoint())) close();
            }
        });
        getInputMap(WHEN_ANCESTOR_OF_FOCUSED_COMPONENT).put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "close");
        getActionMap().put("close", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                close();
            }
        });
        root.getLayeredPane().addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                if (isShowing()) place();
            }
        });
    }

    boolean isOpen() {
        return getParent() != null;
    }

    void open() {
        if (!isOpen()) root.getLayeredPane().add(this, JLayeredPane.MODAL_LAYER);
        place();
        setVisible(true);
        revalidate();
        repaint();
        focusFirst();
    }

    void close() {
        if (!isOpen()) return;
        JLayeredPane lp = root.getLayeredPane();
        lp.remove(this);
        lp.repaint();
        closed();
    }

    /** After close: hand focus back. */
    protected void closed() {
    }

    protected abstract void focusFirst();

    private void place() {
        JLayeredPane lp = root.getLayeredPane();
        setBounds(0, 0, lp.getWidth(), lp.getHeight());
        int w = Math.min(cardWidth, lp.getWidth() - 32);
        int h = Math.min(cardHeight, lp.getHeight() - 120);
        card.setBounds((lp.getWidth() - w) / 2, 72, w, h);
        card.revalidate();
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(new Color(0, 0, 0, Theme.dark() ? 110 : 60));
        g.fillRect(0, 0, getWidth(), getHeight());
    }

    @Override
    public Dimension getPreferredSize() {
        return getSize();
    }

    static void noFocusTraversal(JComponent c) {
        c.setFocusTraversalKeysEnabled(false);
    }
}
