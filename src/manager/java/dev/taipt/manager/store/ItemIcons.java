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
 * The UI asks with get(), which never touches the disk: an icon not in memory is decoded on "manager-icons" (or, when
 * no file has it, queued and fetched by the core thread from a game in play, take/putLater); the listeners then
 * repaint (docs/design/control-manager.md 2.9). An icon the game never showed stays missing: nothing is asked of the
 * server for it.
 */
public final class ItemIcons {
    public interface Listener {
        void onIcons();
    }

    private static final Map<Integer, BufferedImage> cache = new java.util.concurrent.ConcurrentHashMap<>();
    /** Icons being decoded on manager-icons, so each is read once. */
    private static final Set<Integer> loading = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private static final java.util.concurrent.ExecutorService ICONS = java.util.concurrent.Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "manager-icons");
        t.setDaemon(true);
        return t;
    });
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

    /**
     * @return the icon from memory, or null for now: it is then read from the store on manager-icons, or fetched from
     * a game, and the listeners are told. Any thread; never reads the disk itself.
     */
    public static BufferedImage get(int iconId) {
        if (iconId < 0) return null;
        BufferedImage img = cache.get(iconId);
        if (img != null) return img;
        synchronized (ItemIcons.class) {
            if (absent.contains(iconId)) return null;
        }
        if (loading.add(iconId)) {
            ICONS.execute(() -> {
                try {
                    load(iconId);
                } finally {
                    loading.remove(iconId);
                }
            });
        }
        return null;
    }

    /** manager-icons: decodes the stored file, or queues the icon for a game. */
    private static void load(int iconId) {
        long t0 = dev.taipt.manager.perf.Perf.start();
        BufferedImage img = null;
        Path d = dir;
        if (d != null) {
            Path f = d.resolve(iconId + ".png");
            if (Files.isRegularFile(f)) {
                try {
                    img = ImageIO.read(f.toFile());
                } catch (IOException ignored) {
                    // fetched again below
                }
            }
        }
        if (img == null) {
            synchronized (ItemIcons.class) {
                wanted.add(iconId);
            }
            return;
        }
        cache.put(iconId, img);
        dev.taipt.manager.perf.Perf.end("icons.decode", t0);
        for (Listener l : listeners) l.onIcons();
    }

    /** The core thread got icon bytes from a game: decoded and stored on manager-icons, never on the caller's thread. */
    public static void putLater(int iconId, byte[] png) {
        ICONS.execute(() -> put(iconId, png));
    }

    /** Up to n icons to fetch now (core thread). */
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
        return importFolder(from, null, () -> false);
    }

    /**
     * The same, off the Swing thread (SwingWorker on the caller's side): progress gets {files seen, total}, cancelled
     * stops between two files.
     */
    public static int importFolder(Path from, java.util.function.BiConsumer<Integer, Integer> progress,
                                   java.util.function.BooleanSupplier cancelled) throws IOException {
        Path d = dir();
        if (d == null) return 0;
        int n = 0;
        List<Path> all = new ArrayList<>();
        try (java.util.stream.Stream<Path> files = Files.list(from)) {
            for (Path f : (Iterable<Path>) files::iterator) all.add(f);
        }
        int seen = 0;
        {
            for (Path f : all) {
                if (cancelled.getAsBoolean()) break;
                if (progress != null && ++seen % 100 == 0) progress.accept(seen, all.size());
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

    /** Whether the icon is in the cache already (memory or disk); not on the Swing thread. */
    public static boolean cached(int iconId) {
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
        }
        cache.put(iconId, img);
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
