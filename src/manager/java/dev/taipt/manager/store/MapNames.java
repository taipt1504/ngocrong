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

import dev.taipt.manager.ManagerLog;

/**
 * Map names by planet for the "Đi tới map" picker. The game reports them whenever a character is in game (snapshot
 * "maps" = lines "planet|id=name;id=name"); they are kept in maps.properties so the picker works before any login.
 */
public final class MapNames {
    private static volatile Map<String, Map<Integer, String>> planets = Collections.emptyMap();
    private static volatile String raw = "";
    private static volatile Path file;

    private MapNames() {
    }

    public static void init(Path dir) {
        file = dir.resolve("maps.properties");
        if (!Files.isRegularFile(file)) {
            bundled();
            return;
        }
        Properties p = new Properties();
        try (Reader r = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            p.load(r);
        } catch (IOException e) {
            ManagerLog.warn("không đọc được " + file + ": " + e);
            return;
        }
        learn(p.getProperty("maps", ""), false);
    }

    /** Before any character was in game: every map of the bundled table (maps.tsv) under one group. */
    private static void bundled() {
        Map<Integer, String> all = new LinkedHashMap<>();
        for (String[] p : GameData.rows("maps.tsv")) {
            try {
                if (p.length >= 2 && !p[1].trim().isEmpty()) all.put(Integer.parseInt(p[0].trim()), p[1].trim());
            } catch (NumberFormatException ignored) {
                // skipped
            }
        }
        if (!all.isEmpty()) {
            Map<String, Map<Integer, String>> out = new LinkedHashMap<>();
            out.put("Mọi map (dữ liệu game)", Collections.unmodifiableMap(all));
            planets = Collections.unmodifiableMap(out);
        }
    }

    /** From a slot snapshot; any thread. */
    public static void learn(String maps) {
        learn(maps, true);
    }

    private static void learn(String maps, boolean save) {
        if (maps == null || maps.isEmpty() || maps.equals(raw)) {
            return;
        }
        Map<String, Map<Integer, String>> out = new LinkedHashMap<>();
        for (String line : maps.split("\n")) {
            int bar = line.indexOf('|');
            if (bar <= 0) continue;
            Map<Integer, String> m = new LinkedHashMap<>();
            for (String pair : line.substring(bar + 1).split(";")) {
                int eq = pair.indexOf('=');
                try {
                    if (eq > 0) m.put(Integer.parseInt(pair.substring(0, eq)), pair.substring(eq + 1));
                } catch (NumberFormatException ignored) {
                    // skip
                }
            }
            if (!m.isEmpty()) out.put(line.substring(0, bar), Collections.unmodifiableMap(m));
        }
        if (out.isEmpty()) {
            return;
        }
        planets = Collections.unmodifiableMap(out);
        raw = maps;
        if (save) save();
    }

    private static synchronized void save() {
        Path f = file;
        if (f == null) return;
        Properties p = new Properties();
        p.setProperty("maps", raw);
        try (Writer w = Files.newBufferedWriter(f, StandardCharsets.UTF_8)) {
            p.store(w, "Map names by planet, from the game (Control Manager)");
        } catch (IOException e) {
            ManagerLog.warn("không lưu được " + f + ": " + e);
        }
    }

    /** Planet name to (map id to name), in the game's order; empty before any character was in game. */
    public static Map<String, Map<Integer, String>> planets() {
        return planets;
    }

    /** "Rừng nấm (3)", or "map 3" when unknown. */
    public static String label(int mapId) {
        for (Map<Integer, String> m : planets.values()) {
            String n = m.get(mapId);
            if (n != null) return n + " (" + mapId + ")";
        }
        return "map " + mapId;
    }
}
