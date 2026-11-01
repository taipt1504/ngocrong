package dev.taipt.manager.ui.shell;

import java.awt.FlowLayout;

import javax.swing.JPanel;

import dev.taipt.manager.ui.WrapLayout;

/** A row of buttons that wraps to more lines when narrow. */
public final class WrapRow extends JPanel {
    public WrapRow(int gap) {
        super(new WrapLayout(FlowLayout.LEFT, gap, gap));
        setOpaque(false);
    }
}
