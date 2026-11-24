package dev.taipt.manager.store;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/**
 * "Thông báo boss" history as MOD DP 250 keeps it (AutoChatVip, docs/research/moddp250/04 section 4.2): the server's
 * running text "BOSS X vừa xuất hiện tại Y" and "P: Đã tiêu diệt được X", seen by an account in game (hook.core.
 * BossLog), appended to accounts/<id>/bossnotices.csv as "time ms;a|k;boss;map;killer" lines, grouped by DP's boss
 * families. Only on this machine.
 */
public final class BossNotices {
    public static final class Notice {
        public final long at;
        /** True: appeared; false: killed. */
        public final boolean appeared;
        public final String boss;
        public final String map;
        public final String killer;

        public Notice(long at, boolean appeared, String boss, String map, String killer) {
            this.at = at;
            this.appeared = appeared;
            this.boss = boss;
            this.map = map;
            this.killer = killer;
        }
    }

    private BossNotices() {
    }

    public static Path file(Path accountsDir, String accountId) {
        return accountsDir.resolve(accountId).resolve("bossnotices.csv");
    }

    private static String clean(String s) {
        return s.replace(';', ',').replace('\n', ' ');
    }

    public static void append(Path f, List<Notice> notices) throws IOException {
        if (notices.isEmpty()) return;
        StringBuilder b = new StringBuilder();
        for (Notice n : notices) {
            b.append(n.at).append(';').append(n.appeared ? 'a' : 'k').append(';').append(clean(n.boss)).append(';')
                .append(clean(n.map)).append(';').append(clean(n.killer)).append('\n');
        }
        Files.createDirectories(f.getParent());
        Files.write(f, b.toString().getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    /** Oldest first; unreadable lines are skipped. */
    public static List<Notice> read(Path f) throws IOException {
        if (!Files.isRegularFile(f)) return Collections.emptyList();
        List<Notice> out = new ArrayList<>();
        for (String line : Files.readAllLines(f, StandardCharsets.UTF_8)) {
            String[] p = line.split(";", 5);
            if (p.length < 5) continue;
            try {
                out.add(new Notice(Long.parseLong(p[0]), "a".equals(p[1]), p[2], p[3], p[4]));
            } catch (NumberFormatException ignored) {
                // skipped
            }
        }
        return out;
    }

    /**
     * New notices of a snapshot's "seq|ms|a|boss|map|killer" lines, after lastSeq.
     * @param last in: [last sequence seen]; out: the highest sequence now (a game reload starts again at 1)
     */
    public static List<Notice> newNotices(String lines, int[] last) {
        List<Notice> out = new ArrayList<>();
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
        if (max < last[0]) last[0] = 0;
        for (String[] p : rows) {
            try {
                if (Integer.parseInt(p[0]) > last[0]) {
                    out.add(new Notice(Long.parseLong(p[1]), "a".equals(p[2]), p[3], p[4], p[5]));
                }
            } catch (NumberFormatException ignored) {
                // skipped
            }
        }
        last[0] = Math.max(last[0], max);
        return out;
    }

    /** MOD DP 250's boss families (AutoChatVip.cei): the group a boss is listed under; its own name otherwise. */
    public static String group(String boss) {
        String b = boss.toLowerCase(Locale.ROOT).trim();
        if (b.contains("broly")) return "Super Broly";
        if (b.contains("black goku") || b.contains("goku black")) return "Black Goku";
        if (b.equals("pic") || b.equals("poc") || b.contains("king kong")) return "Pic - Poc - King Kong";
        if (b.matches("android 1[345]")) return "Android 13-14-15";
        if (b.contains("kôrê") || b.contains("kore") || b.matches("android (19|20)")) return "Android 19-20";
        if (b.startsWith("cooler")) return "Cooler";
        if (b.startsWith("fide")) return "Fide Đại Ca";
        if (b.contains("xên") || b.contains("bọ hung")) return "Xên Bọ Hung";
        if (b.matches(".*(bujin|bido|zangya|kugo|bojack).*")) return "Tiểu Đội Bojack";
        if (b.matches("số [1-4]") || b.contains("tiểu đội trưởng")) return "Tiểu Đội Sát Thủ";
        return boss.trim();
    }
}
