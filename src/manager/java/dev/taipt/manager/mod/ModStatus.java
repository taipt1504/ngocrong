package dev.taipt.manager.mod;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Compares a mod group's values with what the game reports after an apply (MODS.md 4.2). Pure logic.
 *
 * Never triggers a re-apply: features that switch themselves off (no mobs, no item) are expected to drift.
 */
public final class ModStatus {
    public enum State {
        NONE(""),
        OK("Khớp"),
        SELF_OFF("Đã tự tắt"),
        CHANGED("Đổi trong game"),
        NEED("Thiếu điều kiện");

        public final String label;

        State(String label) {
            this.label = label;
        }
    }

    public final State state;
    /** One line per problem, for the tooltip / detail column. */
    public final List<String> details;

    private ModStatus(State state, List<String> details) {
        this.state = state;
        this.details = details;
    }

    public static final ModStatus NONE = new ModStatus(State.NONE, new ArrayList<>());

    /**
     * @param desired   the group's values (only managed keys)
     * @param actual    "mod.<key>" values from the snapshot, without the prefix
     * @param modResult the hook's result of the last apply: "key=ok;key=need:...;key=err:..."
     * @param buff      "buff.<key>" statuses from the snapshot, without the prefix
     * @param matched   keys that have matched since the last apply; updated here
     */
    public static ModStatus compute(Map<String, String> desired, Map<String, String> actual, String modResult,
                                    Map<String, String> buff, Set<String> matched) {
        List<String> need = new ArrayList<>();
        List<String> selfOff = new ArrayList<>();
        List<String> changed = new ArrayList<>();
        for (String part : modResult.split(";")) {
            int eq = part.indexOf('=');
            if (eq > 0 && !part.substring(eq + 1).equals("ok")) {
                need.add(label(part.substring(0, eq)) + ": " + part.substring(eq + 1).replaceFirst("^(need|err):", ""));
            }
        }
        for (Map.Entry<String, String> e : desired.entrySet()) {
            String key = e.getKey();
            ModCatalog.Feature f = ModCatalog.get(key);
            if (f == null || key.endsWith(".buf")) {
                continue;
            }
            String b = buff.get(key);
            if (b != null && (b.startsWith("need:") || b.startsWith("idle:"))) {
                need.add(f.label + ": " + b.substring(5));
            }
            if (key.equals("itemusems")) { // Auto item reports per item id
                for (Map.Entry<String, String> it : buff.entrySet()) {
                    String v = it.getValue();
                    if (it.getKey().matches("\\d+") && (v.startsWith("need:") || v.startsWith("idle:"))) {
                        need.add(itemName(Integer.parseInt(it.getKey())) + ": " + v.substring(5));
                    }
                }
            }
            String now = actual.get(key);
            if (now == null) {
                continue;
            }
            if (same(now, e.getValue())) {
                matched.add(key);
            } else if (f.selfOff && "1".equals(e.getValue()) && matched.contains(key)) {
                selfOff.add(f.label);
            } else if (!containsKey(need, f.label)) {
                changed.add(f.label + ": " + now + " (nhóm: " + e.getValue() + ")");
            }
        }
        List<String> all = new ArrayList<>(need);
        all.addAll(changed);
        for (String s : selfOff) {
            all.add(s + ": đã tự tắt");
        }
        State st = !need.isEmpty() ? State.NEED : !changed.isEmpty() ? State.CHANGED
            : !selfOff.isEmpty() ? State.SELF_OFF : State.OK;
        return new ModStatus(st, all);
    }

    /**
     * The game's value is the group's: equal, or equal but for spaces (a list the game writes "225, 226" for the
     * group's "225,226": Item cần bỏ showed "Đổi trong game" for it, user 2026-11-24). Pure.
     */
    static boolean same(String game, String group) {
        return game.equals(group) || game.replace(" ", "").equals(group.replace(" ", ""));
    }

    private static String itemName(int id) {
        dev.taipt.manager.store.ItemNames.Item it = dev.taipt.manager.store.ItemNames.get(id);
        return it != null ? it.name : "item " + id;
    }

    private static boolean containsKey(List<String> lines, String label) {
        for (String l : lines) {
            if (l.startsWith(label + ":")) {
                return true;
            }
        }
        return false;
    }

    private static String label(String key) {
        ModCatalog.Feature f = ModCatalog.get(key);
        return f != null ? f.label : key;
    }
}
