package dev.taipt.manager.ui;

import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JTable;
import javax.swing.table.TableModel;

/** A table that says what to do when it has no rows, instead of a blank area that looks broken. */
final class EmptyTable extends JTable {
    private String empty;

    EmptyTable(TableModel model, String empty) {
        super(model);
        this.empty = empty;
        setFillsViewportHeight(true); // paint the message over the whole viewport, not a 0-px table
    }

    void setEmptyText(String text) {
        empty = text;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        if (getRowCount() > 0 || empty == null || empty.isEmpty()) {
            return;
        }
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setColor(Theme.muted());
        g.setFont(getFont().deriveFont(Font.PLAIN));
        FontMetrics fm = g.getFontMetrics();
        String[] lines = empty.split("\n");
        int y = Math.max(fm.getAscent() + Theme.S4, getVisibleRect().height / 3);
        for (String line : lines) {
            g.drawString(line, (getVisibleRect().width - fm.stringWidth(line)) / 2, y);
            y += fm.getHeight() + 2;
        }
        g.dispose();
    }
}
