package dev.taipt.manager.store;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

import javax.imageio.ImageIO;

/**
 * Item icons as the game saved them in RMS after the server sent them, copied once into manager/icons/<iconId>.png.
 * The UI asks with get(); a missing icon is queued and fetched by the poll thread from a game in play (take/put); the
 * listeners then repaint. An icon the game never showed stays missing: nothing is asked of the server for it.
 */
public final class ItemIcons {
    public interface Listener {
        void onIcons();
    }

    private static final Map<Integer, BufferedImage> cache = new HashMap<>();
    /** Icons asked for and not found on disk, to fetch from a game; and those no game had. */
    private static final Set<Integer> wanted = new LinkedHashSet<>();
    private static final Set<Integer> absent = new java.util.HashSet<>();
    private static final List<Listener> listeners = new CopyOnWriteArrayList<>();
    private static volatile Path dir;

    private ItemIcons() {
    }

    public static void init(Path managerDir) {
        dir = managerDir.resolve("icons");
    }

    public static void addListener(Listener l) {
        listeners.add(l);
    }

    public static void removeListener(Listener l) {
        listeners.remove(l);
    }

    /** @return the icon, or null for now (it is then fetched if a game has it) */
    public static synchronized BufferedImage get(int iconId) {
        if (iconId < 0) return null;
        BufferedImage img = cache.get(iconId);
        if (img != null || absent.contains(iconId)) return img;
        Path d = dir;
        if (d != null) {
            Path f = d.resolve(iconId + ".png");
            if (Files.isRegularFile(f)) {
                try {
                    img = ImageIO.read(f.toFile());
                } catch (IOException ignored) {
                    // fetched again below
                }
                if (img != null) {
                    cache.put(iconId, img);
                    return img;
                }
            }
        }
        wanted.add(iconId);
        return null;
    }

    /** Up to n icons to fetch now (poll thread). */
    public static synchronized List<Integer> take(int n) {
        List<Integer> out = new ArrayList<>();
        for (Integer id : wanted) {
            if (out.size() >= n) break;
            out.add(id);
        }
        wanted.removeAll(out);
        return out;
    }

    /** The store's folder (created on demand), or null before init. */
    public static Path dir() {
        Path d = dir;
        if (d == null) return null;
        try {
            Files.createDirectories(d);
        } catch (IOException ignored) {
            // the game simply finds nothing there
        }
        return d;
    }

    /**
     * Copies the "<id>.png" icons of a folder into the store, those it does not have (an icon pack, or another
     * machine's store). @return how many were added
     */
    public static int importFolder(Path from) throws IOException {
        Path d = dir();
        if (d == null) return 0;
        int n = 0;
        try (java.util.stream.Stream<Path> files = Files.list(from)) {
            for (Path f : (Iterable<Path>) files::iterator) {
                String name = f.getFileName().toString();
                if (!name.matches("\\d+\\.png") || Files.size(f) > 1 << 20) continue;
                Path to = d.resolve(name);
                if (Files.exists(to)) continue;
                Files.copy(f, to);
                n++;
            }
        }
        synchronized (ItemIcons.class) {
            absent.clear();
        }
        for (Listener l : listeners) l.onIcons();
        return n;
    }

    /** Whether the icon is in the cache already (memory or disk). */
    public static synchronized boolean cached(int iconId) {
        Path d = dir;
        return cache.containsKey(iconId) || d != null && Files.isRegularFile(d.resolve(iconId + ".png"));
    }

    /**
     * The bytes a game returned for an icon, or null when it has none (asked again after the next login).
     * @return whether it was an image and is kept
     */
    public static boolean put(int iconId, byte[] png) {
        BufferedImage img = null;
        if (png != null) {
            try {
                img = ImageIO.read(new ByteArrayInputStream(png));
            } catch (IOException ignored) {
                // not an image the JDK reads
            }
        }
        synchronized (ItemIcons.class) {
            if (img == null) {
                absent.add(iconId);
                return false;
            }
            cache.put(iconId, img);
        }
        Path d = dir;
        if (d != null) {
            try {
                Files.createDirectories(d);
                Files.write(d.resolve(iconId + ".png"), png);
            } catch (IOException ignored) {
                // kept in memory for this run
            }
        }
        for (Listener l : listeners) l.onIcons();
        return true;
    }

    /** Not read by the game yet: asked again on a later poll. */
    public static synchronized void again(int iconId) {
        wanted.add(iconId);
    }

    /** A game came in: icons it may have saved since are worth asking for again. */
    public static synchronized void retryAbsent() {
        wanted.addAll(absent);
        absent.clear();
    }
}
