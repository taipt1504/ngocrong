package dev.taipt.manager.stats;

import java.io.IOException;
import java.io.Writer;
import java.nio.file.Path;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * What the Thống kê page shows for a filter (docs/design/stats-dashboard.md 5): read and summed on the stats thread,
 * handed to the Swing thread as an immutable StatsView that the charts only paint. The resolution follows the range,
 * not the window: 10 minutes for one day still kept by minute, an hour up to 7 days, a day beyond, so a chart gets at
 * most a few hundred buckets and a resize never reads again.
 */
public final class StatsQuery {
    public enum Resolution {
        TEN_MIN(600_000L), HOUR(3_600_000L), DAY(86_400_000L);

        public final long ms;

        Resolution(long ms) {
            this.ms = ms;
        }
    }

    /** Accounts, an inclusive range of days and a feature (StatRow.FARM...; "" every feature). */
    public static final class Filter {
        public final List<String> accounts;
        public final LocalDate from;
        public final LocalDate to;
        public final String feature;

        public Filter(List<String> accounts, LocalDate from, LocalDate to, String feature) {
            this.accounts = Collections.unmodifiableList(new ArrayList<>(accounts));
            this.from = from.isAfter(to) ? to : from;
            this.to = from.isAfter(to) ? from : to;
            this.feature = feature != null ? feature : "";
        }

        public int days() {
            return (int) ChronoUnit.DAYS.between(from, to) + 1;
        }

        /** The same number of days just before. */
        public Filter previous() {
            int n = days();
            return new Filter(accounts, from.minusDays(n), from.minusDays(1), feature);
        }
    }

    /** An event on the timeline: which account (index in the filter), when, what. */
    public static final class Mark {
        public final int account;
        public final long at;
        public final char type;
        public final int map;

        Mark(int account, long at, char type, int map) {
            this.account = account;
            this.at = at;
            this.type = type;
            this.map = map;
        }
    }

    /** Picks of one item over the range. */
    public static final class DropSum {
        public final int item;
        public long count;
        public long qty;
        public int topMap = -1;
        private final Map<Integer, Long> byMap = new HashMap<>();

        DropSum(int item) {
            this.item = item;
        }
    }

    public static final class StatsView {
        public final Filter filter;
        public final Resolution res;
        /** Sums over the range and over the period just before it. */
        public final StatRow total;
        public final StatRow previous;
        /** One row per bucket of res, from the range's start, empty buckets included. */
        public final List<StatRow> series;
        /** One row per day of the range. */
        public final List<StatRow> days;
        /** TN and in-game ms by day of week (0 Monday) and hour. */
        public final long[][] heatTn = new long[7][24];
        public final long[][] heatMs = new long[7][24];
        /** By map, zone and feature (variant "*"); by variant (map -1). */
        public final List<StatRow> byMap;
        public final List<StatRow> byVariant;
        public final List<Mark> marks;
        public final List<DropSum> drops;
        /** Days of the range whose events are no longer kept (only counts remain). */
        public final int daysWithoutEvents;
        public final long rangeStart;
        public final long rangeEnd;

        StatsView(Filter filter, Resolution res, StatRow total, StatRow previous, List<StatRow> series, List<StatRow> days,
                  List<StatRow> byMap, List<StatRow> byVariant, List<Mark> marks, List<DropSum> drops,
                  int daysWithoutEvents, long rangeStart, long rangeEnd) {
            this.filter = filter;
            this.res = res;
            this.total = total;
            this.previous = previous;
            this.series = Collections.unmodifiableList(series);
            this.days = Collections.unmodifiableList(days);
            this.byMap = Collections.unmodifiableList(byMap);
            this.byVariant = Collections.unmodifiableList(byVariant);
            this.marks = Collections.unmodifiableList(marks);
            this.drops = Collections.unmodifiableList(drops);
            this.daysWithoutEvents = daysWithoutEvents;
            this.rangeStart = rangeStart;
            this.rangeEnd = rangeEnd;
        }

        public boolean empty() {
            return total.empty();
        }
    }

    /** Events kept on the timeline at most (the rest still count in the tiles). */
    static final int MAX_MARKS = 4000;

    private StatsQuery() {
    }

    public static Resolution resolution(Filter f, boolean minutesKept) {
        if (f.days() == 1 && minutesKept) return Resolution.TEN_MIN;
        return f.days() <= 7 ? Resolution.HOUR : Resolution.DAY;
    }

    public static StatsView run(Path accountsDir, Filter f, ZoneId z) throws IOException {
        List<StatsStore.Reader> readers = new ArrayList<>();
        for (String id : f.accounts) readers.add(new StatsStore.Reader(StatsStore.dir(accountsDir, id), z));
        boolean minutes = false;
        for (StatsStore.Reader r : readers) minutes |= r.hasMinutes(f.from);
        Resolution res = resolution(f, minutes || readers.isEmpty());
        long start = StatsStore.startOf(f.from, z);
        long end = StatsStore.startOf(f.to.plusDays(1), z);

        List<StatRow> rows = new ArrayList<>();
        List<Mark> marks = new ArrayList<>();
        Map<Integer, DropSum> drops = new LinkedHashMap<>();
        int noEvents = 0;
        for (LocalDate d = f.from; !d.isAfter(f.to); d = d.plusDays(1)) {
            boolean dayHasRows = false;
            boolean dayHasEvents = false;
            for (int a = 0; a < readers.size(); a++) {
                StatsStore.Reader r = readers.get(a);
                List<StatRow> day = res == Resolution.TEN_MIN ? r.minutes(d) : r.hours(d);
                for (StatRow x : day) {
                    if (f.feature.isEmpty() || f.feature.equals(x.feature)) {
                        rows.add(x);
                        dayHasRows = true;
                    }
                }
                List<StatEvent> ev = r.events(d);
                dayHasEvents |= !ev.isEmpty();
                for (StatEvent e : ev) {
                    if ((e.type == StatEvent.DEATH || e.type == StatEvent.DISCONNECT || e.type == StatEvent.LOGIN
                        || e.type == StatEvent.RELOGIN || e.type == StatEvent.BOSS) && marks.size() < MAX_MARKS) {
                        marks.add(new Mark(a, e.at, e.type, e.map));
                    }
                }
                for (StatsStore.Drop x : r.drops(d)) {
                    DropSum s = drops.computeIfAbsent(x.item, DropSum::new);
                    s.count += x.count;
                    s.qty += x.qty;
                    s.byMap.merge(x.map, x.qty, Long::sum);
                }
            }
            if (dayHasRows && !dayHasEvents) noEvents++;
        }
        marks.sort((p, q) -> Long.compare(p.at, q.at));

        StatRow total = sum(rows, start);
        StatRow previous = previousTotal(readers, f.previous(), z);
        List<StatRow> series = buckets(rows, start, end, res, z);
        List<StatRow> days = buckets(rows, start, end, Resolution.DAY, z);
        StatsView v = new StatsView(f, res, total, previous, series, days, byMap(rows), byVariant(rows), marks,
            dropList(drops), noEvents, start, end);
        for (StatRow x : rows) {
            LocalDateTime t = LocalDateTime.ofInstant(Instant.ofEpochMilli(x.t), z);
            int dow = t.getDayOfWeek().getValue() - DayOfWeek.MONDAY.getValue();
            v.heatTn[dow][t.getHour()] += x.v[StatRow.TN];
            v.heatMs[dow][t.getHour()] += x.v[StatRow.MS];
        }
        return v;
    }

    private static StatRow previousTotal(List<StatsStore.Reader> readers, Filter p, ZoneId z) throws IOException {
        StatRow sum = new StatRow(StatsStore.startOf(p.from, z), -1, -1, "*", "*");
        for (LocalDate d = p.from; !d.isAfter(p.to); d = d.plusDays(1)) {
            for (StatsStore.Reader r : readers) {
                for (StatRow x : r.hours(d)) {
                    if (p.feature.isEmpty() || p.feature.equals(x.feature)) sum.add(x);
                }
            }
        }
        return sum;
    }

    static StatRow sum(List<StatRow> rows, long t) {
        StatRow s = new StatRow(t, -1, -1, "*", "*");
        for (StatRow r : rows) s.add(r);
        return s;
    }

    /** Rows summed into contiguous buckets of res over [start, end), labels dropped; days follow the local calendar. */
    static List<StatRow> buckets(List<StatRow> rows, long start, long end, Resolution res, ZoneId z) {
        List<Long> starts = new ArrayList<>();
        if (res == Resolution.DAY) {
            for (LocalDate d = StatsStore.day(start, z); StatsStore.startOf(d, z) < end; d = d.plusDays(1)) {
                starts.add(StatsStore.startOf(d, z));
            }
        } else {
            for (long t = start; t < end; t += res.ms) starts.add(t);
        }
        List<StatRow> out = new ArrayList<>(starts.size());
        for (long t : starts) out.add(new StatRow(t, -1, -1, "*", "*"));
        for (StatRow r : rows) {
            int i = Collections.binarySearch(starts, r.t);
            if (i < 0) i = -i - 2;
            if (i >= 0 && i < out.size() && r.t < end) out.get(i).add(r);
        }
        return out;
    }

    static List<StatRow> byMap(List<StatRow> rows) {
        Map<String, StatRow> m = new LinkedHashMap<>();
        for (StatRow r : rows) {
            String k = r.map + "\t" + r.zone + "\t" + r.feature;
            StatRow s = m.get(k);
            if (s == null) m.put(k, r.relabel(0, r.map, r.zone, r.feature, "*"));
            else s.add(r);
        }
        List<StatRow> out = new ArrayList<>(m.values());
        out.sort((a, b) -> Long.compare(b.v[StatRow.MS], a.v[StatRow.MS]));
        return out;
    }

    static List<StatRow> byVariant(List<StatRow> rows) {
        Map<String, StatRow> m = new LinkedHashMap<>();
        for (StatRow r : rows) {
            StatRow s = m.get(r.variant);
            if (s == null) m.put(r.variant, r.relabel(0, -1, -1, "*", r.variant));
            else s.add(r);
        }
        List<StatRow> out = new ArrayList<>(m.values());
        out.sort((a, b) -> Long.compare(b.v[StatRow.MS], a.v[StatRow.MS]));
        return out;
    }

    private static List<DropSum> dropList(Map<Integer, DropSum> m) {
        List<DropSum> out = new ArrayList<>(m.values());
        for (DropSum s : out) {
            long best = -1;
            for (Map.Entry<Integer, Long> e : s.byMap.entrySet()) {
                if (e.getValue() > best) {
                    best = e.getValue();
                    s.topMap = e.getKey();
                }
            }
        }
        out.sort((a, b) -> Long.compare(b.qty, a.qty));
        return out;
    }

    // ---- export --------------------------------------------------------------------------------------------

    /**
     * The filter's rows as CSV (comma separated, one row per account, bucket and labels; hourly, by minute for one
     * day still kept by minute). Accounts are named by label (the caller passes the privacy-safe one), maps by name.
     * @return rows written
     */
    public static int exportCsv(Path accountsDir, Filter f, ZoneId z, Map<String, String> labels,
                                java.util.function.IntFunction<String> mapName, Writer out) throws IOException {
        StringBuilder h = new StringBuilder("time,account,map_id,map,zone,feature,variant");
        for (String n : StatRow.NAMES) h.append(',').append(n);
        out.write(h.append('\n').toString());
        int n = 0;
        for (String id : f.accounts) {
            StatsStore.Reader r = new StatsStore.Reader(StatsStore.dir(accountsDir, id), z);
            boolean minutes = f.days() == 1 && r.hasMinutes(f.from);
            for (LocalDate d = f.from; !d.isAfter(f.to); d = d.plusDays(1)) {
                for (StatRow x : minutes ? r.minutes(d) : r.hours(d)) {
                    if (!f.feature.isEmpty() && !f.feature.equals(x.feature)) continue;
                    StringBuilder b = new StringBuilder();
                    b.append(LocalDateTime.ofInstant(Instant.ofEpochMilli(x.t), z)).append(',')
                        .append(csv(labels.getOrDefault(id, id))).append(',').append(x.map).append(',')
                        .append(csv(x.map >= 0 ? mapName.apply(x.map) : "")).append(',').append(x.zone).append(',')
                        .append(x.feature).append(',').append(csv(x.variant));
                    for (long v : x.v) b.append(',').append(v);
                    out.write(b.append('\n').toString());
                    n++;
                }
            }
        }
        return n;
    }

    static String csv(String s) {
        if (s == null) return "";
        if (s.indexOf(',') < 0 && s.indexOf('"') < 0 && s.indexOf('\n') < 0) return s;
        return '"' + s.replace("\"", "\"\"") + '"';
    }
}
