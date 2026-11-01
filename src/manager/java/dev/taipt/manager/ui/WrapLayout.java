package dev.taipt.manager.ui;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Insets;

/** FlowLayout that wraps to more rows and reports the height it needs (plain FlowLayout cuts the overflow off). */
public final class WrapLayout extends FlowLayout {
    public WrapLayout(int align, int hgap, int vgap) {
        super(align, hgap, vgap);
    }

    @Override
    public Dimension preferredLayoutSize(Container target) {
        return size(target, true);
    }

    @Override
    public Dimension minimumLayoutSize(Container target) {
        Dimension d = size(target, false);
        d.width -= getHgap() + 1;
        return d;
    }

    private Dimension size(Container target, boolean preferred) {
        synchronized (target.getTreeLock()) {
            int width = target.getWidth() > 0 ? target.getWidth() : Integer.MAX_VALUE;
            Insets in = target.getInsets();
            int max = width - in.left - in.right - getHgap() * 2;
            int rowW = 0;
            int rowH = 0;
            int w = 0;
            int h = 0;
            for (int i = 0; i < target.getComponentCount(); i++) {
                java.awt.Component c = target.getComponent(i);
                if (!c.isVisible()) continue;
                Dimension d = preferred ? c.getPreferredSize() : c.getMinimumSize();
                if (rowW + d.width > max && rowW > 0) {
                    w = Math.max(w, rowW);
                    h += rowH + getVgap();
                    rowW = 0;
                    rowH = 0;
                }
                rowW += d.width + getHgap();
                rowH = Math.max(rowH, d.height);
            }
            w = Math.max(w, rowW);
            h += rowH;
            return new Dimension(w + in.left + in.right + getHgap() * 2, h + in.top + in.bottom + getVgap() * 2);
        }
    }
}
