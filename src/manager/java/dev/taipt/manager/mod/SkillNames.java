package dev.taipt.manager.mod;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Skill names per planet for the "Tàn sát v2: skill" fields. The game reports its planet's skill list while the farm
 * engine runs (snapshot "farm.skillset" = "gender|id=name;id=name"); until a character of that planet was seen, a
 * short list of ids whose names are known from the clients is shown (docs/research/gameplay.md 2.6).
 */
public final class SkillNames {
    public static final String[] PLANETS = {"Trái Đất", "Namek", "Xayda"};
    private static final String KNOWN = "0 Đấm Dragon, 6 Thái Dương Hạ San, 7 Trị thương, 8 Tái tạo năng lượng, "
        + "9 Kaioken, 10 Quả cầu kênh khí, 11 Makankosappo, 14 Tự phát nổ, 22 Thôi miên, 23 Trói";
    private static final Map<Integer, String> LEARNED = new ConcurrentHashMap<>();

    private SkillNames() {
    }

    /** From a slot snapshot; any thread. */
    public static void learn(String skillset) {
        if (skillset == null || skillset.indexOf('|') < 0) {
            return;
        }
        try {
            int gender = Integer.parseInt(skillset.substring(0, skillset.indexOf('|')));
            Map<String, String> names = new LinkedHashMap<>();
            for (String pair : skillset.substring(skillset.indexOf('|') + 1).split(";")) {
                int eq = pair.indexOf('=');
                if (eq > 0) names.put(pair.substring(0, eq), pair.substring(eq + 1));
            }
            StringBuilder b = new StringBuilder();
            for (Map.Entry<String, String> e : names.entrySet()) {
                b.append(b.length() > 0 ? ", " : "").append(e.getKey()).append(' ').append(e.getValue());
            }
            if (gender >= 0 && gender < PLANETS.length && b.length() > 0) {
                LEARNED.put(gender, b.toString());
            }
        } catch (NumberFormatException ignored) {
            // not a skill list
        }
    }

    /** Hint under the field of feature key "farmskillN", or null for other keys. */
    public static String hint(String key) {
        if (!key.startsWith("farmskill") || key.length() != 10) {
            return null;
        }
        String l = LEARNED.get(key.charAt(9) - '0');
        return l != null ? l : "Id đã biết: " + KNOWN + ". Tên đủ hiện sau khi một nhân vật hành tinh này chạy Tàn sát v2.";
    }
}
