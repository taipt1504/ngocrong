package dev.taipt.manager.stats;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/**
 * The statistics files of one account, accounts/<id>/stats/ (docs/design/stats-dashboard.md 4): text, tab separated,
 * a version line and a header naming the columns, so a reader takes the columns it knows by name.
 * <ul>
 * <li>min-YYYY-MM-DD.tsv: minute rows, appended as minutes end; kept keepDays.</li>
 * <li>ev-YYYY-MM-DD.tsv: events (login, logout, disconnect, death, boss kill, pick); kept keepDays.</li>
 * <li>hour-YYYY-MM.tsv: the hourly rollup of every closed day; kept for good (a few hundred KB a year).</li>
 * <li>drop-YYYY-MM.tsv: picks per day, item and map; kept for good.</li>
 * <li>rolled.txt: the days already rolled up. A day is rolled (again, idempotently: its rows are replaced) before its
 * minute file may go.</li>
 * </ul>
 * Appends run on manager-io (StoreWriter.execute keeps their order); maintenance too; reads on the stats thread skip a
 * last line still being written. No player names in any file.
 */
public final class StatsStore {
    static final String VERSION = "1";
    private static final String ROW_HEAD;
    static {
        StringBuilder b = new StringBuilder("t\tmap\tzone\tfeature\tvariant");
        for (String n : StatRow.NAMES) b.append('\t').append(n);
        ROW_HEAD = b.toString();
    }
    private static final String EV_HEAD = "t\ttype\tmap\tzone\tn\tdetail";
    private static final String DROP_HEAD = "day\titem\tmap\tcount\tqty";

    /** Picks of one day, item and map. */
    public static final class Drop {
        public final long day;
        public final int item;
        public final int map;
        public final long count;
        public final long qty;

        Drop(long day, int item, int map, long count, long qty) {
            this.day = day;
            this.item = item;
            this.map = map;
            this.count = count;
            this.qty = qty;
        }
    }

    private StatsStore() {
    }

    public static Path dir(Path accountsDir, String accountId) {
        return accountsDir.resolve(accountId).resolve("stats");
    }

    static Path minuteFile(Path dir, LocalDate d) {
        return dir.resolve("min-" + d + ".tsv");
    }

    static Path eventFile(Path dir, LocalDate d) {
        return dir.resolve("ev-" + d + ".tsv");
    }

    static Path hourFile(Path dir, LocalDate d) {
        return dir.resolve("hour-" + d.toString().substring(0, 7) + ".tsv");
    }

    static Path dropFile(Path dir, LocalDate d) {
        return dir.resolve("drop-" + d.toString().substring(0, 7) + ".tsv");
    }

    public static LocalDate day(long ms, ZoneId z) {
        return Instant.ofEpochMilli(ms).atZone(z).toLocalDate();
    }

    public static long startOf(LocalDate d, ZoneId z) {
        return d.atStartOfDay(z).toInstant().toEpochMilli();
    }

    /** The start of the hour holding ms, in zone z (a zone off by half an hour keeps its own hours). */
    public static long hourOf(long ms, ZoneId z) {
        return Instant.ofEpochMilli(ms).atZone(z).truncatedTo(ChronoUnit.HOURS).toInstant().toEpochMilli();
    }

    // ---- writing (manager-io) --------------------------------------------------------------------------------

    public static void appendRows(Path dir, List<StatRow> rows, ZoneId z) throws IOException {
        Map<LocalDate, StringBuilder> byDay = new LinkedHashMap<>();
        for (StatRow r : rows) byDay.computeIfAbsent(day(r.t, z), k -> new StringBuilder()).append(line(r)).append('\n');
        for (Map.Entry<LocalDate, StringBuilder> e : byDay.entrySet()) {
            append(minuteFile(dir, e.getKey()), "min", ROW_HEAD, e.getValue());
        }
    }

    public static void appendEvents(Path dir, List<StatEvent> events, ZoneId z) throws IOException {
        Map<LocalDate, StringBuilder> byDay = new LinkedHashMap<>();
        for (StatEvent e : events) {
            byDay.computeIfAbsent(day(e.at, z), k -> new StringBuilder()).append(e.at).append('\t').append(e.type)
                .append('\t').append(e.map).append('\t').append(e.zone).append('\t').append(e.n).append('\t')
                .append(e.detail).append('\n');
        }
        for (Map.Entry<LocalDate, StringBuilder> e : byDay.entrySet()) {
            append(eventFile(dir, e.getKey()), "ev", EV_HEAD, e.getValue());
        }
    }

    private static void append(Path f, String kind, String head, CharSequence lines) throws IOException {
        Files.createDirectories(f.getParent());
        StringBuilder b = new StringBuilder();
        if (!Files.exists(f)) {
            b.append("# nro-stats ").append(kind).append(" v").append(VERSION).append('\n').append(head).append('\n');
        } else if (Files.size(f) > 0 && !endsWithNewline(f)) {
            b.append('\n'); // a torn line of a crash stays a line of its own, skipped when read
        }
        b.append(lines);
        Files.write(f, b.toString().getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    private static boolean endsWithNewline(Path f) throws IOException {
        try (java.nio.channels.SeekableByteChannel c = Files.newByteChannel(f)) {
            c.position(c.size() - 1);
            java.nio.ByteBuffer one = java.nio.ByteBuffer.allocate(1);
            c.read(one);
            return one.get(0) == '\n';
        }
    }

    static String line(StatRow r) {
        StringBuilder b = new StringBuilder();
        b.append(r.t).append('\t').append(r.map).append('\t').append(r.zone).append('\t').append(r.feature).append('\t')
            .append(r.variant);
        for (long x : r.v) b.append('\t').append(x);
        return b.toString();
    }

    // ---- reading -----------------------------------------------------------------------------------------------

    /** Lines after the two header lines, without a last line that has no line break yet. */
    private static List<String[]> body(Path f, List<String> head) throws IOException {
        if (!Files.isRegularFile(f)) return Collections.emptyList();
        String all = new String(Files.readAllBytes(f), StandardCharsets.UTF_8);
        int end = all.lastIndexOf('\n');
        if (end < 0) return Collections.emptyList();
        String[] lines = all.substring(0, end).split("\n");
        List<String[]> out = new ArrayList<>();
        for (int i = 0; i < lines.length; i++) {
            String l = lines[i];
            if (l.startsWith("#") || l.isEmpty()) continue;
            if (head.isEmpty()) {
                for (String c : l.split("\t", -1)) head.add(c);
                continue;
            }
            String[] p = l.split("\t", -1);
            if (p.length == head.size()) out.add(p);
        }
        return out;
    }

    public static List<StatRow> readRows(Path f) throws IOException {
        List<String> head = new ArrayList<>();
        List<String[]> lines = body(f, head);
        int[] col = new int[head.size()];
        for (int i = 0; i < col.length; i++) col[i] = i < 5 ? -1 : StatRow.index(head.get(i));
        List<StatRow> out = new ArrayList<>(lines.size());
        for (String[] p : lines) {
            try {
                StatRow r = new StatRow(Long.parseLong(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2]), p[3], p[4]);
                for (int i = 5; i < p.length; i++) {
                    if (col[i] >= 0) r.v[col[i]] = Long.parseLong(p[i]);
                }
                out.add(r);
            } catch (NumberFormatException ignored) {
                // a damaged line
            }
        }
        return out;
    }

    public static List<StatEvent> readEvents(Path f) throws IOException {
        List<String> head = new ArrayList<>();
        List<StatEvent> out = new ArrayList<>();
        for (String[] p : body(f, head)) {
            try {
                out.add(new StatEvent(Long.parseLong(p[0]), p[1].isEmpty() ? '?' : p[1].charAt(0), Integer.parseInt(p[2]),
                    Integer.parseInt(p[3]), Long.parseLong(p[4]), p[5]));
            } catch (NumberFormatException ignored) {
                // a damaged line
            }
        }
        return out;
    }

    static List<Drop> readDrops(Path f) throws IOException {
        List<String> head = new ArrayList<>();
        List<Drop> out = new ArrayList<>();
        for (String[] p : body(f, head)) {
            try {
                out.add(new Drop(Long.parseLong(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2]), Long.parseLong(p[3]),
                    Long.parseLong(p[4])));
            } catch (NumberFormatException ignored) {
                // a damaged line
            }
        }
        return out;
    }

    /** Rows summed per start (the time floored by floor) and labels, in time order. */
    public static List<StatRow> group(List<StatRow> rows, java.util.function.LongUnaryOperator floor) {
        Map<String, StatRow> m = new LinkedHashMap<>();
        for (StatRow r : rows) {
            long t = floor.applyAsLong(r.t);
            String k = t + "\t" + r.key();
            StatRow had = m.get(k);
            if (had == null) m.put(k, r.at(t));
            else had.add(r);
        }
        List<StatRow> out = new ArrayList<>(m.values());
        out.sort((a, b) -> Long.compare(a.t, b.t));
        return out;
    }

    static List<Drop> drops(List<StatEvent> events, ZoneId z) {
        Map<String, long[]> m = new LinkedHashMap<>();
        for (StatEvent e : events) {
            if (e.type != StatEvent.PICK) continue;
            int item;
            try {
                item = Integer.parseInt(e.detail);
            } catch (NumberFormatException x) {
                continue;
            }
            long day = startOf(day(e.at, z), z);
            long[] a = m.computeIfAbsent(day + "\t" + item + "\t" + e.map, k -> new long[2]);
            a[0]++;
            a[1] += Math.max(0, e.n);
        }
        List<Drop> out = new ArrayList<>();
        for (Map.Entry<String, long[]> e : m.entrySet()) {
            String[] k = e.getKey().split("\t");
            out.add(new Drop(Long.parseLong(k[0]), Integer.parseInt(k[1]), Integer.parseInt(k[2]), e.getValue()[0],
                e.getValue()[1]));
        }
        return out;
    }

    // ---- rollup and retention (manager-io) -------------------------------------------------------------------

    /**
     * Rolls closed days up and deletes what is past keepDays: every day before today with a minute or event file and
     * not in rolled.txt is rolled first; a minute or event file older than keepDays goes only once its day is rolled.
     * @return the days rolled now
     */
    public static List<LocalDate> maintain(Path dir, LocalDate today, int keepDays, ZoneId z) throws IOException {
        List<LocalDate> rolledNow = new ArrayList<>();
        if (!Files.isDirectory(dir)) return rolledNow;
        TreeSet<LocalDate> days = new TreeSet<>();
        try (DirectoryStream<Path> ds = Files.newDirectoryStream(dir, "{min,ev}-*.tsv")) {
            for (Path f : ds) {
                LocalDate d = dateOf(f.getFileName().toString());
                if (d != null) days.add(d);
            }
        }
        TreeSet<LocalDate> rolled = rolled(dir);
        for (LocalDate d : days) {
            if (!d.isBefore(today)) continue;
            if (!rolled.contains(d)) {
                rollup(dir, d, z);
                rolled.add(d);
                rolledNow.add(d);
                writeRolled(dir, rolled);
            }
            if (d.isBefore(today.minusDays(keepDays - 1L)) && rolled.contains(d)) {
                Files.deleteIfExists(minuteFile(dir, d));
                Files.deleteIfExists(eventFile(dir, d));
            }
        }
        return rolledNow;
    }

    private static LocalDate dateOf(String name) {
        int dash = name.indexOf('-');
        int dot = name.lastIndexOf('.');
        if (dash < 0 || dot < dash) return null;
        try {
            return LocalDate.parse(name.substring(dash + 1, dot));
        } catch (java.time.format.DateTimeParseException e) {
            return null;
        }
    }

    static TreeSet<LocalDate> rolled(Path dir) throws IOException {
        TreeSet<LocalDate> out = new TreeSet<>();
        Path f = dir.resolve("rolled.txt");
        if (!Files.isRegularFile(f)) return out;
        for (String l : Files.readAllLines(f, StandardCharsets.UTF_8)) {
            try {
                out.add(LocalDate.parse(l.trim()));
            } catch (java.time.format.DateTimeParseException ignored) {
                // skipped
            }
        }
        return out;
    }

    private static void writeRolled(Path dir, TreeSet<LocalDate> days) throws IOException {
        StringBuilder b = new StringBuilder();
        for (LocalDate d : days) b.append(d).append('\n');
        replace(dir.resolve("rolled.txt"), b.toString());
    }

    /** The day's hourly rows and drops replace any it had in the month files (so rolling twice changes nothing). */
    static void rollup(Path dir, LocalDate d, ZoneId z) throws IOException {
        long from = startOf(d, z);
        long to = startOf(d.plusDays(1), z);
        List<StatRow> hours = group(readRows(minuteFile(dir, d)), t -> hourOf(t, z));
        Path hf = hourFile(dir, d);
        StringBuilder b = new StringBuilder("# nro-stats hour v" + VERSION + "\n" + ROW_HEAD + "\n");
        for (StatRow r : readRows(hf)) {
            if (r.t < from || r.t >= to) b.append(line(r)).append('\n');
        }
        for (StatRow r : hours) b.append(line(r)).append('\n');
        replace(hf, b.toString());

        Path df = dropFile(dir, d);
        StringBuilder c = new StringBuilder("# nro-stats drop v" + VERSION + "\n" + DROP_HEAD + "\n");
        for (Drop x : readDrops(df)) {
            if (x.day != from) c.append(dropLine(x)).append('\n');
        }
        for (Drop x : drops(readEvents(eventFile(dir, d)), z)) c.append(dropLine(x)).append('\n');
        replace(df, c.toString());
    }

    private static String dropLine(Drop x) {
        return x.day + "\t" + x.item + "\t" + x.map + "\t" + x.count + "\t" + x.qty;
    }

    private static void replace(Path f, String text) throws IOException {
        Files.createDirectories(f.getParent());
        Path tmp = f.resolveSibling(f.getFileName() + ".tmp");
        Files.write(tmp, text.getBytes(StandardCharsets.UTF_8));
        Files.move(tmp, f, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }

    // ---- what a query reads --------------------------------------------------------------------------------

    /** Reads an account's days for a query, each month file once. Stats thread only. */
    public static final class Reader {
        private final Path dir;
        private final ZoneId z;
        private final TreeSet<LocalDate> rolled;
        private final Map<Path, List<StatRow>> hourFiles = new HashMap<>();
        private final Map<Path, List<Drop>> dropFiles = new HashMap<>();

        public Reader(Path dir, ZoneId z) throws IOException {
            this.dir = dir;
            this.z = z;
            this.rolled = rolled(dir);
        }

        /** Whether minute rows of the day are still on disk. */
        public boolean hasMinutes(LocalDate d) {
            return Files.isRegularFile(minuteFile(dir, d));
        }

        public List<StatRow> minutes(LocalDate d) throws IOException {
            return readRows(minuteFile(dir, d));
        }

        /** The day by hour: from the rollup once rolled, else summed from its minute rows. */
        public List<StatRow> hours(LocalDate d) throws IOException {
            if (!rolled.contains(d)) return group(minutes(d), t -> hourOf(t, z));
            long from = startOf(d, z);
            long to = startOf(d.plusDays(1), z);
            Path f = hourFile(dir, d);
            List<StatRow> all = hourFiles.get(f);
            if (all == null) {
                all = readRows(f);
                hourFiles.put(f, all);
            }
            List<StatRow> out = new ArrayList<>();
            for (StatRow r : all) {
                if (r.t >= from && r.t < to) out.add(r);
            }
            return out;
        }

        /** Events of the day while its file is kept (else none). */
        public List<StatEvent> events(LocalDate d) throws IOException {
            return readEvents(eventFile(dir, d));
        }

        public List<Drop> drops(LocalDate d) throws IOException {
            if (!rolled.contains(d)) return StatsStore.drops(events(d), z);
            long from = startOf(d, z);
            Path f = dropFile(dir, d);
            List<Drop> all = dropFiles.get(f);
            if (all == null) {
                all = readDrops(f);
                dropFiles.put(f, all);
            }
            List<Drop> out = new ArrayList<>();
            for (Drop x : all) {
                if (x.day == from) out.add(x);
            }
            return out;
        }
    }
}
