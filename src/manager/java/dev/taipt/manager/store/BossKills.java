package dev.taipt.manager.store;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * "Lịch sử diệt boss" (FEATURES.md 2.13, C4, P2.7): every boss that died while the account's akb, Đi săn boss or event
 * hunter fought it, appended to accounts/<id>/bosskills.csv as "time ms;mapId;zone;ours;boss" lines (hook.combat.
 * BossKills; ours 1 when the last hit was ours, 0 when another's, ? when the hook could not tell). Only the server
 * boss's name, never a player's.
 */
public final class BossKills {
    public static final class Kill {
        public final long at;
        public final String boss;
        public final int map;
        public final int zone;
        /** The boss's last HP drop was our hit. */
        public final boolean ours;
        /** Whose the last HP drop was is known (false: the hook saw no drop, or the killing one was unseen). */
        public final boolean known;

        public Kill(long at, String boss, int map, int zone, boolean ours) {
            this(at, boss, map, zone, ours, true);
        }

        public Kill(long at, String boss, int map, int zone, boolean ours, boolean known) {
            this.at = at;
            this.boss = boss;
            this.map = map;
            this.zone = zone;
            this.ours = ours && known;
            this.known = known;
        }

        /** The hook's and the file's column: "1" ours, "0" another's, "?" (anything else) unknown. */
        static Kill of(long at, String boss, int map, int zone, String ours) {
            return new Kill(at, boss, map, zone, "1".equals(ours), "1".equals(ours) || "0".equals(ours));
        }
    }

    private BossKills() {
    }

    /** The manager log's line for a kill, saying whose the last hit was; mapLabel is the map's name as shown. */
    public static String logLine(Kill k, String mapLabel) {
        return "hạ boss " + k.boss + " ở " + mapLabel + " khu " + k.zone
            + (!k.known ? " (đòn cuối không rõ của ai)." : k.ours ? " (đòn cuối của mình)." : " (đòn cuối không phải của mình).");
    }

    public static Path file(Path accountsDir, String accountId) {
        return accountsDir.resolve(accountId).resolve("bosskills.csv");
    }

    public static void append(Path f, List<Kill> kills) throws IOException {
        if (kills.isEmpty()) return;
        StringBuilder b = new StringBuilder();
        for (Kill k : kills) {
            b.append(k.at).append(';').append(k.map).append(';').append(k.zone).append(';').append(!k.known ? "?" : k.ours ? "1" : "0")
                .append(';').append(k.boss.replace(';', ',').replace('\n', ' ')).append('\n');
        }
        Files.createDirectories(f.getParent());
        Files.write(f, b.toString().getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    /** Oldest first; unreadable lines are skipped. */
    public static List<Kill> read(Path f) throws IOException {
        if (!Files.isRegularFile(f)) return Collections.emptyList();
        List<Kill> out = new ArrayList<>();
        for (String line : Files.readAllLines(f, StandardCharsets.UTF_8)) {
            String[] p = line.split(";", 5);
            if (p.length < 5) continue;
            try {
                out.add(Kill.of(Long.parseLong(p[0]), p[4], Integer.parseInt(p[1]), Integer.parseInt(p[2]), p[3]));
            } catch (NumberFormatException ignored) {
                // skipped
            }
        }
        return out;
    }

    /**
     * New kills of a snapshot "seq|ms|boss|mapId|zone|ours" lines, after lastSeq.
     * @param last in: [last sequence seen]; out: the highest sequence now (a game reload starts again at 1)
     */
    public static List<Kill> newKills(String lines, int[] last) {
        List<Kill> out = new ArrayList<>();
        if (lines == null || lines.isEmpty()) return out;
        int max = 0;
        List<String[]> rows = new ArrayList<>();
        for (String line : lines.split("\n")) {
            String[] p = line.split("\\|", -1);
            if (p.length < 6) continue;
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
                    out.add(Kill.of(Long.parseLong(p[1]), p[2], Integer.parseInt(p[3]), Integer.parseInt(p[4]), p[5]));
                }
            } catch (NumberFormatException ignored) {
                // skipped
            }
        }
        last[0] = Math.max(last[0], max);
        return out;
    }
}
