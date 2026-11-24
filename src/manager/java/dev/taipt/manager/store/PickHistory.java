package dev.taipt.manager.store;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * "Lịch sử nhặt": every pick the server confirmed for an account, appended to accounts/<id>/picks.csv as
 * "time ms;templateId;quantity;mapId[;source]" lines (hook.item.PickLog; source: the event boss the pick came from).
 * Read back for the history views.
 */
public final class PickHistory {
    public static final class Pick {
        public final long at;
        public final int item;
        public final int quantity;
        public final int map;
        /** The event boss the pick came from (Săn boss sự kiện), "" for any other pick. */
        public final String source;

        public Pick(long at, int item, int quantity, int map) {
            this(at, item, quantity, map, "");
        }

        public Pick(long at, int item, int quantity, int map, String source) {
            this.at = at;
            this.item = item;
            this.quantity = quantity;
            this.map = map;
            this.source = source;
        }
    }

    private PickHistory() {
    }

    public static Path file(Path accountsDir, String accountId) {
        return accountsDir.resolve(accountId).resolve("picks.csv");
    }

    public static void append(Path f, List<Pick> picks) throws IOException {
        if (picks.isEmpty()) return;
        StringBuilder b = new StringBuilder();
        for (Pick p : picks) {
            b.append(p.at).append(';').append(p.item).append(';').append(p.quantity).append(';').append(p.map);
            if (!p.source.isEmpty()) b.append(';').append(p.source.replace(';', ','));
            b.append('\n');
        }
        Files.createDirectories(f.getParent());
        Files.write(f, b.toString().getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    /** Oldest first; unreadable lines are skipped. */
    public static List<Pick> read(Path f) throws IOException {
        if (!Files.isRegularFile(f)) return Collections.emptyList();
        List<Pick> out = new ArrayList<>();
        for (String line : Files.readAllLines(f, StandardCharsets.UTF_8)) {
            String[] p = line.split(";");
            if (p.length < 4) continue;
            try {
                out.add(new Pick(Long.parseLong(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2]), Integer.parseInt(p[3]),
                    p.length > 4 ? p[4] : ""));
            } catch (NumberFormatException ignored) {
                // skipped
            }
        }
        return out;
    }

    /** Total quantity and number of picks per item, the item picked most first. */
    public static Map<Integer, long[]> byItem(List<Pick> picks) {
        Map<Integer, long[]> m = new LinkedHashMap<>();
        for (Pick p : picks) {
            long[] t = m.computeIfAbsent(p.item, k -> new long[2]);
            t[0] += p.quantity;
            t[1]++;
        }
        List<Map.Entry<Integer, long[]>> e = new ArrayList<>(m.entrySet());
        e.sort((a, b) -> Long.compare(b.getValue()[1], a.getValue()[1]));
        Map<Integer, long[]> out = new LinkedHashMap<>();
        for (Map.Entry<Integer, long[]> x : e) out.put(x.getKey(), x.getValue());
        return out;
    }

    /** A pause between two picks longer than this is time off (logged out, not farming), not counted in an hour rate. */
    public static final long ACTIVE_GAP_MS = 600_000L;

    /** Time spent picking: the gaps between consecutive picks (oldest first) up to ACTIVE_GAP_MS each. */
    public static long activeMs(List<Pick> picks) {
        long ms = 0;
        for (int i = 1; i < picks.size(); i++) {
            long gap = picks.get(i).at - picks.get(i - 1).at;
            if (gap > 0 && gap <= ACTIVE_GAP_MS) ms += gap;
        }
        return ms;
    }

    /** MOD DP 250's PickStats: quantity per hour, 2 decimals under 10, whole numbers above; "—" with no time yet. */
    public static String perHour(long total, long activeMs) {
        if (activeMs < 60_000L) return "—";
        double h = total * 3_600_000.0 / activeMs;
        return h < 10 ? String.format(java.util.Locale.ROOT, "%.2f", h) : String.format(java.util.Locale.ROOT, "%,.0f", h);
    }

    /**
     * The picks of Săn boss sự kiện (a source set), per item: total quantity and number of picks, the item picked most
     * first.
     * @param sources out: per item, the bosses it came from ("Bí ma, Ma trơi")
     */
    public static Map<Integer, long[]> eventLoot(List<Pick> picks, Map<Integer, String> sources) {
        List<Pick> ev = new ArrayList<>();
        for (Pick p : picks) {
            if (p.source.isEmpty()) continue;
            ev.add(p);
            String had = sources.get(p.item);
            if (had == null) {
                sources.put(p.item, p.source);
            } else if (!(", " + had + ", ").contains(", " + p.source + ", ")) {
                sources.put(p.item, had + ", " + p.source);
            }
        }
        return byItem(ev);
    }

    /**
     * New picks of a snapshot "seq|ms|templateId|qty|mapId[|source]" lines, after lastSeq.
     * @param last in: [last sequence seen]; out: the highest sequence now (a game reload starts again at 1)
     */
    public static List<Pick> newPicks(String lines, int[] last) {
        List<Pick> out = new ArrayList<>();
        if (lines == null || lines.isEmpty()) return out;
        int max = 0;
        List<String[]> rows = new ArrayList<>();
        for (String line : lines.split("\n")) {
            String[] p = line.split("\\|", -1);
            if (p.length < 5) continue;
            try {
                max = Math.max(max, Integer.parseInt(p[0]));
                rows.add(p);
            } catch (NumberFormatException ignored) {
                // skipped
            }
        }
        if (max < last[0]) last[0] = 0; // the game was loaded again: its sequence started over
        for (String[] p : rows) {
            try {
                if (Integer.parseInt(p[0]) > last[0]) {
                    out.add(new Pick(Long.parseLong(p[1]), Integer.parseInt(p[2]), Integer.parseInt(p[3]),
                        Integer.parseInt(p[4]), p.length > 5 ? p[5] : ""));
                }
            } catch (NumberFormatException ignored) {
                // skipped
            }
        }
        last[0] = Math.max(last[0], max);
        return out;
    }
}
