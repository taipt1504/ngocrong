package dev.taipt.manager.store;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;

import dev.taipt.manager.ManagerLog;

/**
 * Bosses seen by any character, with the small image of their head (snapshot "bossicons" = "name|iconId" lines), for
 * the boss list of Auto boss. Kept in bosses.properties; icons come through ItemIcons like item icons.
 */
public final class BossNames {
    private static final Map<String, Integer> bosses = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    private static volatile Path file;

    private BossNames() {
    }

    public static synchronized void init(Path dir) {
        file = dir.resolve("bosses.properties");
        bosses.clear();
        if (!Files.isRegularFile(file)) return;
        Properties p = new Properties();
        try (Reader r = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            p.load(r);
        } catch (IOException e) {
            ManagerLog.warn("không đọc được " + file + ": " + e);
            return;
        }
        for (String k : p.stringPropertyNames()) {
            try {
                bosses.put(k, Integer.parseInt(p.getProperty(k).trim()));
            } catch (NumberFormatException ignored) {
                // skipped
            }
        }
    }

    /** From a slot snapshot; any thread. */
    public static void learn(String lines) {
        if (lines == null || lines.isEmpty()) return;
        boolean changed = false;
        synchronized (BossNames.class) {
            for (String line : lines.split("\n")) {
                int bar = line.lastIndexOf('|');
                if (bar <= 0) continue;
                try {
                    Integer icon = Integer.parseInt(line.substring(bar + 1).trim());
                    changed |= !icon.equals(bosses.put(line.substring(0, bar).trim(), icon));
                } catch (NumberFormatException ignored) {
                    // skipped
                }
            }
        }
        if (changed) save();
    }

    /** name -> head icon id, by name. */
    public static synchronized Map<String, Integer> all() {
        return new TreeMap<>(bosses);
    }

    /** The head icon of a boss of the list ("Fide" matches "Fide Đại ca" the way the game matches), or -1. */
    public static synchronized int icon(String name) {
        Integer i = bosses.get(name);
        if (i != null) return i;
        for (Map.Entry<String, Integer> e : bosses.entrySet()) {
            if (e.getKey().toLowerCase().contains(name.toLowerCase())) return e.getValue();
        }
        return -1;
    }

    private static void save() {
        Path f = file;
        if (f == null) return;
        Properties p = new Properties();
        synchronized (BossNames.class) {
            for (Map.Entry<String, Integer> e : bosses.entrySet()) p.setProperty(e.getKey(), String.valueOf(e.getValue()));
        }
        try {
            Files.createDirectories(f.getParent());
            try (Writer w = Files.newBufferedWriter(f, StandardCharsets.UTF_8)) {
                p.store(w, "Bosses seen in game, with their head icon");
            }
        } catch (IOException e) {
            ManagerLog.warn("không lưu được " + f + ": " + e);
        }
    }
}
