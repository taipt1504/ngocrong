package dev.taipt.manager.mod;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

import dev.taipt.manager.ManagerLog;

/**
 * Skill names per planet for the "Tàn sát v2: skill" fields. The game reports its planet's skill list whenever a
 * character is in game (snapshot "skillset" = "gender|id=name;id=name"); the lists are kept in skills.properties so
 * the picker works without a game running. Until a character of a planet was seen, that planet's usual list is
 * offered: Namek as read from the game on Vũ trụ 15, Trái Đất and Xayda from the clients and the ids' behaviour
 * (docs/research/gameplay.md 2.6), to be corrected by the game's own list.
 */
public final class SkillNames {
    public static final String[] PLANETS = {"Trái Đất", "Namek", "Xayda"};
    private static final List<Map<Integer, String>> DEFAULTS = new ArrayList<>();
    private static final Map<Integer, Map<Integer, String>> LEARNED = new ConcurrentHashMap<>();
    private static volatile Path file;

    static {
        String[][] d = {
            {"0", "Chiêu đấm Dragon", "1", "Chiêu Kamejoko", "6", "Thái Dương Hạ San", "9", "Kaioken",
                "10", "Quả cầu kênh khí", "20", "Dịch chuyển tức thời", "22", "Thôi miên", "19", "Khiên năng lượng",
                "24", "Super Kamejoko"},
            {"2", "Chiêu đấm Demon", "3", "Chiêu Masenko", "7", "Trị thương", "11", "Makankosappo", "12", "Đẻ trứng",
                "17", "Liên hoàn", "18", "Biến Sôcôla", "19", "Khiên năng lượng", "26", "Ma phong ba"},
            {"4", "Chiêu đấm Galick", "5", "Chiêu Antomic", "8", "Tái tạo năng lượng", "13", "Biến khỉ",
                "14", "Tự phát nổ (nhân vật chết)", "21", "Huýt sáo", "23", "Trói", "19", "Khiên năng lượng",
                "25", "Cađíc liên hoàn chưởng"},
        };
        for (String[] k : d) {
            Map<Integer, String> m = new LinkedHashMap<>();
            for (int i = 0; i < k.length; i += 2) m.put(Integer.parseInt(k[i]), k[i + 1]);
            DEFAULTS.add(Collections.unmodifiableMap(m));
        }
    }

    private SkillNames() {
    }

    /** Reads the lists saved by earlier runs from {@code dir}/skills.properties. */
    public static void init(Path dir) {
        file = dir.resolve("skills.properties");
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
        for (int g = 0; g < PLANETS.length; g++) {
            String v = p.getProperty("planet." + g);
            if (v != null) learn(g + "|" + v, false);
        }
    }

    /** From a slot snapshot; any thread. */
    public static void learn(String skillset) {
        learn(skillset, true);
    }

    private static void learn(String skillset, boolean save) {
        if (skillset == null || skillset.indexOf('|') < 0) {
            return;
        }
        int gender;
        try {
            gender = Integer.parseInt(skillset.substring(0, skillset.indexOf('|')));
        } catch (NumberFormatException e) {
            return;
        }
        Map<Integer, String> names = new LinkedHashMap<>();
        for (String pair : skillset.substring(skillset.indexOf('|') + 1).split(";")) {
            int eq = pair.indexOf('=');
            try {
                if (eq > 0) names.put(Integer.parseInt(pair.substring(0, eq)), pair.substring(eq + 1));
            } catch (NumberFormatException ignored) {
                // skip
            }
        }
        if (gender < 0 || gender >= PLANETS.length || names.isEmpty() || names.equals(LEARNED.get(gender))) {
            return;
        }
        LEARNED.put(gender, Collections.unmodifiableMap(names));
        if (save) save();
    }

    private static synchronized void save() {
        Path f = file;
        if (f == null) {
            return;
        }
        Properties p = new Properties();
        for (Map.Entry<Integer, Map<Integer, String>> e : LEARNED.entrySet()) {
            StringBuilder b = new StringBuilder();
            for (Map.Entry<Integer, String> s : e.getValue().entrySet()) {
                b.append(b.length() > 0 ? ";" : "").append(s.getKey()).append('=').append(s.getValue());
            }
            p.setProperty("planet." + e.getKey(), b.toString());
        }
        try (Writer w = Files.newBufferedWriter(f, StandardCharsets.UTF_8)) {
            p.store(w, "Skill names per planet, from the game (Control Manager)");
        } catch (IOException e) {
            ManagerLog.warn("không lưu được " + f + ": " + e);
        }
    }

    /** The planet's skills, id to name, in the game's order; the usual list when that planet was never seen. */
    public static Map<Integer, String> skills(int planet) {
        Map<Integer, String> l = LEARNED.get(planet);
        return l != null ? l : DEFAULTS.get(planet);
    }

    private static Map<Integer, Integer> icons;

    /** The small image of a skill template (skill_templates.tsv bundled with the manager), or -1. */
    public static synchronized int iconOf(int templateId) {
        if (icons == null) {
            icons = new java.util.HashMap<>();
            for (String[] p : dev.taipt.manager.store.GameData.rows("/dev/taipt/manager/store/skill_templates.tsv")) {
                try {
                    if (p.length >= 8) icons.put(Integer.parseInt(p[2].trim()), Integer.parseInt(p[7].trim()));
                } catch (NumberFormatException ignored) {
                    // skipped
                }
            }
        }
        Integer i = icons.get(templateId);
        return i != null ? i : -1;
    }

    public static boolean learned(int planet) {
        return LEARNED.containsKey(planet);
    }

    /** Skill lists by planet: "farmskill1", "autoskill0", "skilllock2"... -> the planet; -1 for other keys. */
    public static int planetOf(String key) {
        for (String p : new String[] {"farmskill", "skilllock", "autoskill", "bossskill", "petcallskill"}) {
            if (key.startsWith(p) && key.length() == p.length() + 1) {
                int n = key.charAt(p.length()) - '0';
                return n >= 0 && n < PLANETS.length ? n : -1;
            }
        }
        return -1;
    }

    /** "id name, id name" for a value "9,1". */
    public static String describe(int planet, String ids) {
        return describe(planet, ids, "tự chọn theo sát thương");
    }

    public static String describe(int planet, String ids, String whenEmpty) {
        Map<Integer, String> names = skills(planet);
        StringBuilder b = new StringBuilder();
        for (String s : ids.split(",")) {
            s = s.trim();
            if (s.isEmpty()) continue;
            String n = null;
            try {
                n = names.get(Integer.parseInt(s));
            } catch (NumberFormatException ignored) {
                // shown as is
            }
            b.append(b.length() > 0 ? ", " : "").append(n != null ? n : "id " + s);
        }
        return b.length() > 0 ? b.toString() : whenEmpty;
    }
}
