package dev.taipt.manager.ui;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;

import javax.swing.Icon;

import dev.taipt.manager.store.ItemIcons;

/**
 * Item icons for renderers and labels (docs/design/control-manager.md 2.9): a fixed-size Icon that paints the image
 * once ItemIcons has it in memory and nothing until then. Asking never reads a file on the Swing thread (ItemIcons
 * decodes on manager-icons); when the image arrives the listeners repaint and the same Icon paints it. Swing thread.
 */
public final class IconCache {
    private static final Map<Long, Icon> icons = new HashMap<>();

    private IconCache() {
    }

    /** @return the icon of iconId at size x size px, or null for no icon (negative id) */
    public static Icon icon(int iconId, int size) {
        if (iconId < 0) return null;
        return icons.computeIfAbsent((long) iconId << 8 | size, k -> new Lazy(iconId, size));
    }

    private static final class Lazy implements Icon {
        private final int id;
        private final int size;

        Lazy(int id, int size) {
            this.id = id;
            this.size = size;
        }

        @Override
        public int getIconWidth() {
            return size;
        }

        @Override
        public int getIconHeight() {
            return size;
        }

        @Override
        public void paintIcon(Component c, Graphics g0, int x, int y) {
            BufferedImage img = ItemIcons.get(id);
            if (img == null) return; // placeholder: blank until decoded
            double k = Math.min((double) size / img.getWidth(), (double) size / img.getHeight());
            int w = Math.max(1, (int) (img.getWidth() * k));
            int h = Math.max(1, (int) (img.getHeight() * k));
            Graphics2D g = (Graphics2D) g0.create();
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g.drawImage(img, x + (size - w) / 2, y + (size - h) / 2, w, h, null);
            g.dispose();
        }
    }
}
