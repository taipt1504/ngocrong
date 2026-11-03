package dev.taipt.manager.ui.shell;

import java.awt.Frame;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

import javax.swing.Timer;

/**
 * The manager window's place and size across runs (control-manager.md 3.9), kept in ui.properties as "x,y,w,h" plus
 * a maximized flag. Saved 500 ms after the last move or resize, so "Xếp cạnh nhau" is remembered too. A saved place
 * that no screen shows any more (a monitor unplugged) is not used. Swing thread.
 */
public final class WindowBounds {
    /** At least this much of the window must be on a screen to put it back there. */
    static final int MIN_VISIBLE = 120;

    private WindowBounds() {
    }

    /** "x,y,w,h" to a rectangle, or null when malformed or smaller than min. */
    static Rectangle parse(String s, int minW, int minH) {
        String[] p = s.split(",");
        if (p.length != 4) return null;
        try {
            Rectangle r = new Rectangle(Integer.parseInt(p[0].trim()), Integer.parseInt(p[1].trim()),
                Integer.parseInt(p[2].trim()), Integer.parseInt(p[3].trim()));
            return r.width >= minW && r.height >= minH ? r : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    static String format(Rectangle r) {
        return r.x + "," + r.y + "," + r.width + "," + r.height;
    }

    /** Whether a screen shows at least MIN_VISIBLE x MIN_VISIBLE of r. */
    static boolean visible(Rectangle r, List<Rectangle> screens) {
        for (Rectangle s : screens) {
            Rectangle i = s.intersection(r);
            if (i.width >= MIN_VISIBLE && i.height >= MIN_VISIBLE) return true;
        }
        return false;
    }

    private static List<Rectangle> screens() {
        List<Rectangle> out = new ArrayList<>();
        if (GraphicsEnvironment.isHeadless()) return out;
        for (GraphicsDevice d : GraphicsEnvironment.getLocalGraphicsEnvironment().getScreenDevices()) {
            out.add(d.getDefaultConfiguration().getBounds());
        }
        return out;
    }

    /**
     * Puts the frame where it was (saved = "x,y,w,h", maximized) and keeps saving through store(key, value).
     * @return true when a saved place was used (the caller then does not centre the window)
     */
    public static boolean restoreAndTrack(Frame f, String saved, boolean maximized, BiConsumer<String, String> store) {
        Rectangle r = parse(saved, f.getMinimumSize().width, f.getMinimumSize().height);
        boolean used = r != null && visible(r, screens());
        if (used) {
            f.setBounds(r);
            if (maximized) f.setExtendedState(f.getExtendedState() | Frame.MAXIMIZED_BOTH);
        }
        Timer save = new Timer(500, e -> {
            boolean max = (f.getExtendedState() & Frame.MAXIMIZED_BOTH) == Frame.MAXIMIZED_BOTH;
            store.accept("win.max", max ? "1" : "0");
            if (!max && (f.getExtendedState() & Frame.ICONIFIED) == 0 && f.isShowing()) {
                store.accept("win.bounds", format(f.getBounds())); // the normal place, to go back to after maximized
            }
        });
        save.setRepeats(false);
        f.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentMoved(ComponentEvent e) {
                save.restart();
            }

            @Override
            public void componentResized(ComponentEvent e) {
                save.restart();
            }
        });
        f.addWindowStateListener(e -> save.restart());
        return used;
    }
}
