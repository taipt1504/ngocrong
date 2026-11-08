package dev.taipt.manager.slot;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * One account's in-game alerts (moved out of SlotController, audit 2026-11-07 R4): captcha, routine spends, no
 * stamina, strangers entering the map (one line a minute at most), bosses in the map. Keeps the latches so each thing
 * is told once. Poll thread only.
 */
final class SlotAlerts {
    /** Where the lines go: Nhật ký in the manager, a list in tests. */
    interface Sink {
        void error(String text);

        void warn(String text);

        void info(String text);

        /** The captcha appeared: beep and bring the slot to the front. */
        void captcha();

        /** A spend key's label (ModCatalog), or the key. */
        String label(String key);
    }

    static final long STRANGER_LOG_MS = 60_000L;
    static final int STRANGERS_SHOWN = 3;

    private boolean captchaSeen;
    private boolean staminaSeen;
    private String map = "";
    private final Set<String> knownPlayers = new HashSet<>();
    private final Set<String> knownBosses = new HashSet<>();
    private final List<String> newStrangers = new ArrayList<>();
    private final Map<String, String> spendSeen = new HashMap<>();
    private long strangerLogAt;
    /** The last "Chẩn đoán màn hình" line (event.diag, "seq|text") and the event hunter's last warning. */
    private String diagSeen = "";
    private String eventWarn = "";

    /**
     * One poll's alerts.
     * @param slotId for the lines' "(slot N)"
     * @param own the characters of this manager's accounts: never strangers
     */
    void check(int slotId, boolean captcha, Map<String, String> spend, int stamina, boolean inGame, String mapName,
        Collection<String> players, Collection<String> bosses, Set<String> own, long now, Sink out) {
        String tag = "(slot " + slotId + ") ";
        if (captcha && !captchaSeen) {
            out.error(tag + "CAPTCHA — cần trả lời bằng tay. Tàn sát v2 đã tạm dừng.");
            out.captcha();
        }
        captchaSeen = captcha;
        for (Map.Entry<String, String> e : spend.entrySet()) {
            String before = spendSeen.put(e.getKey(), e.getValue());
            if (before != null && !before.equals(e.getValue())) {
                // routine use of a feature the player turned on (MODS.md 0.7): info, not a warning in Cảnh báo và lỗi
                out.info(tag + out.label(e.getKey()) + " — lần thứ " + e.getValue() + " trong phiên.");
            }
        }
        if (stamina <= 0 && !staminaSeen && inGame) {
            out.warn(tag + "hết thể lực, không đánh được.");
        }
        staminaSeen = stamina <= 0;
        if (!mapName.equals(map)) {
            map = mapName;
            knownPlayers.clear();
            knownPlayers.addAll(players); // who was already there is not news
            knownBosses.clear();
        }
        for (String p : players) {
            if (knownPlayers.add(p) && !own.contains(p)) {
                newStrangers.add(p);
            }
        }
        if (!newStrangers.isEmpty() && now - strangerLogAt >= STRANGER_LOG_MS) { // busy maps: one line a minute at most
            List<String> shown = newStrangers.subList(0, Math.min(STRANGERS_SHOWN, newStrangers.size()));
            out.warn(tag + newStrangers.size() + " người lạ vào map " + mapName + ": " + String.join(", ", shown)
                + (newStrangers.size() > STRANGERS_SHOWN ? "…" : "") + ".");
            newStrangers.clear();
            strangerLogAt = now;
        }
        for (String b : bosses) {
            if (knownBosses.add(b)) {
                out.warn(tag + "boss trong map " + mapName + ": " + b + ".");
            }
        }
    }

    /**
     * The hook's event lines (warnings), each once: a new "Chẩn đoán màn hình" (diag "seq|text"), and the event
     * hunter's warning each time it changes to a non-empty one.
     */
    List<String> events(int slotId, String diag, String warn) {
        List<String> out = new ArrayList<>();
        if (!diag.isEmpty() && !diag.equals(diagSeen)) {
            diagSeen = diag;
            out.add("Chẩn đoán màn hình (slot " + slotId + "): " + diag.substring(diag.indexOf('|') + 1));
        }
        if (!warn.equals(eventWarn)) {
            eventWarn = warn;
            if (!warn.isEmpty()) out.add("Săn boss sự kiện: " + warn + ".");
        }
        return out;
    }
}
