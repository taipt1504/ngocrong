package dev.taipt.manager.store;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;

import dev.taipt.manager.ManagerLog;

/**
 * Mob kinds by map for the Tàn sát v2 mob picker (farmmobs). A character in game reports its map's mobs (snapshot
 * "mobtypes" = "mapId|templateId=name;..."); every map seen is kept in mobs.properties, so the picker knows maps the
 * group's accounts are not in right now.
 */
public final class MobNames {
    /** map id -> (template id -> name), maps in id order. */
    private static final Map<Integer, Map<Integer, String>> maps = new TreeMap<>();
    private static volatile Path file;

    private MobNames() {
    }

    public static synchronized void init(Path dir) {
        file = dir.resolve("mobs.properties");
        maps.clear();
        if (!Files.isRegularFile(file)) {
            return;
        }
        Properties p = new Properties();
        try (Reader r = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            p.load(r);
        } catch (IOException e) {
            ManagerLog.warn("không đọc được " + file + ": " + e);
            return;
        }
        for (String k : p.stringPropertyNames()) {
            put(p.getProperty(k));
        }
    }

    /** From a slot snapshot; any thread. */
    public static void learn(String mobTypes) {
        boolean changed;
        synchronized (MobNames.class) {
            changed = put(mobTypes);
        }
        if (changed) {
            save();
        }
    }

    /** @return whether something new was learned */
    private static boolean put(String line) {
        if (line == null) return false;
        int bar = line.indexOf('|');
        if (bar <= 0) return false;
        int mapId;
        try {
            mapId = Integer.parseInt(line.substring(0, bar));
        } catch (NumberFormatException e) {
            return false;
        }
        Map<Integer, String> m = maps.computeIfAbsent(mapId, k -> new LinkedHashMap<>());
        boolean changed = false;
        for (String pair : line.substring(bar + 1).split(";")) {
            int eq = pair.indexOf('=');
            if (eq <= 0) continue;
            try {
                Integer id = Integer.parseInt(pair.substring(0, eq));
                String name = pair.substring(eq + 1);
                if (!name.equals(m.get(id))) {
                    m.put(id, name);
                    changed = true;
                }
            } catch (NumberFormatException ignored) {
                // dropped
            }
        }
        return changed;
    }

    private static Map<Integer, String> kinds;

    /** Every mob kind of the bundled table (mobs.tsv): template id -> "name · HP". */
    public static synchronized Map<Integer, String> allKinds() {
        if (kinds == null) {
            kinds = new java.util.TreeMap<>();
            for (String[] p : GameData.rows("mobs.tsv")) {
                try {
                    if (p.length >= 4) kinds.put(Integer.parseInt(p[0].trim()), p[2].trim() + " · HP " + p[3].trim());
                } catch (NumberFormatException ignored) {
                    // skipped
                }
            }
        }
        return Collections.unmodifiableMap(kinds);
    }

    /** map id -> (template id -> name). */
    public static synchronized Map<Integer, Map<Integer, String>> byMap() {
        Map<Integer, Map<Integer, String>> out = new LinkedHashMap<>();
        for (Map.Entry<Integer, Map<Integer, String>> e : maps.entrySet()) {
            out.put(e.getKey(), Collections.unmodifiableMap(new LinkedHashMap<>(e.getValue())));
        }
        return out;
    }

    /** "Xên con cấp 3 (60), ..." for the ids, or "mọi quái" when empty. */
    public static synchronized String describe(String ids) {
        StringBuilder b = new StringBuilder();
        for (String s : ids.split(",")) {
            if (s.trim().isEmpty()) continue;
            String name = null;
            try {
                int id = Integer.parseInt(s.trim());
                for (Map<Integer, String> m : maps.values()) {
                    if (m.containsKey(id)) name = m.get(id);
                }
            } catch (NumberFormatException ignored) {
                // shown as is
            }
            if (name == null) {
                try {
                    String k = allKinds().get(Integer.parseInt(s.trim()));
                    if (k != null) name = k.substring(0, k.indexOf(" · "));
                } catch (NumberFormatException ignored) {
                    // shown as is
                }
            }
            b.append(b.length() > 0 ? ", " : "").append(name != null ? name + " (" + s.trim() + ")" : s.trim());
        }
        return b.length() == 0 ? "mọi quái" : b.toString();
    }

    private static void save() {
        Path f = file;
        if (f == null) return;
        Properties p = new Properties();
        synchronized (MobNames.class) {
            for (Map.Entry<Integer, Map<Integer, String>> e : maps.entrySet()) {
                StringBuilder b = new StringBuilder().append(e.getKey()).append('|');
                int n = 0;
                for (Map.Entry<Integer, String> m : e.getValue().entrySet()) {
                    b.append(n++ > 0 ? ";" : "").append(m.getKey()).append('=').append(m.getValue());
                }
                p.setProperty("map." + e.getKey(), b.toString());
            }
        }
        try {
            Files.createDirectories(f.getParent());
            try (Writer w = Files.newBufferedWriter(f, StandardCharsets.UTF_8)) {
                p.store(w, "Mob kinds by map, learned from the game");
            }
        } catch (IOException e) {
            ManagerLog.warn("không lưu được " + f + ": " + e);
        }
    }
}
