package dev.taipt.manager.stats;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

public class StatsStoreTest {
    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    private static final ZoneId Z = ZoneId.of("Asia/Ho_Chi_Minh");
    private static final LocalDate D = LocalDate.of(2026, 10, 1);

    private static StatRow row(long t, int map, String feature, long ms, long tn, long landed) {
        StatRow r = new StatRow(t, map, 1, feature, "A");
        r.v[StatRow.MS] = ms;
        r.v[StatRow.TN] = tn;
        r.v[StatRow.LANDED] = landed;
        r.v[StatRow.MOB_MS] = ms * 5;
        return r;
    }

    private static long at(LocalDate d, int hour, int minute) {
        return d.atTime(hour, minute).atZone(Z).toInstant().toEpochMilli();
    }

    @Test
    public void rowsRoundTripAndATornLastLineIsSkipped() throws Exception {
        Path dir = tmp.getRoot().toPath();
        StatRow a = row(at(D, 9, 0), 5, StatRow.FARM, 60_000, 1234, 40);
        a.v[StatRow.T_ATTACK] = 777;
        StatsStore.appendRows(dir, Arrays.asList(a, row(at(D, 9, 1), 5, StatRow.FARM, 60_000, 1, 2)), Z);
        Files.write(StatsStore.minuteFile(dir, D), "123\t5\t1\tfarm".getBytes(StandardCharsets.UTF_8), StandardOpenOption.APPEND);
        List<StatRow> back = StatsStore.readRows(StatsStore.minuteFile(dir, D));
        assertEquals(2, back.size());
        assertArrayEquals(a.v, back.get(0).v);
        assertEquals("farm", back.get(0).feature);
        assertEquals("A", back.get(0).variant);
        // the next append starts on a fresh line: the torn one stays skipped, the new one reads
        StatsStore.appendRows(dir, Collections.singletonList(row(at(D, 9, 2), 6, StatRow.EVENT, 1, 1, 1)), Z);
        assertEquals(3, StatsStore.readRows(StatsStore.minuteFile(dir, D)).size());
    }

    @Test
    public void aReaderTakesColumnsByNameSoAnOlderFileStillReads() throws Exception {
        Path f = tmp.getRoot().toPath().resolve("min-2026-10-01.tsv");
        Files.write(f, ("# nro-stats min v1\nt\tmap\tzone\tfeature\tvariant\ttn\tms\tunknown\n"
            + "1000\t5\t1\tfarm\t-\t50\t60000\t9\n").getBytes(StandardCharsets.UTF_8));
        StatRow r = StatsStore.readRows(f).get(0);
        assertEquals(50, r.v[StatRow.TN]);
        assertEquals(60_000, r.v[StatRow.MS]);
        assertEquals(0, r.v[StatRow.LANDED]);
    }

    @Test
    public void rollupSumsByHourIsIdempotentAndRetentionDeletesOnlyRolledDays() throws Exception {
        Path dir = tmp.getRoot().toPath();
        List<StatRow> rows = new ArrayList<>();
        for (int m = 0; m < 90; m++) rows.add(row(at(D, 9, 0) + m * 60_000L, 5, StatRow.FARM, 60_000, 10, 1));
        StatsStore.appendRows(dir, rows, Z);
        StatsStore.appendEvents(dir, Arrays.asList(new StatEvent(at(D, 9, 5), StatEvent.PICK, 5, -1, 3, "457"),
            new StatEvent(at(D, 9, 6), StatEvent.PICK, 5, -1, 2, "457")), Z);

        LocalDate today = D.plusDays(1);
        assertEquals(Collections.singletonList(D), StatsStore.maintain(dir, today, 30, Z));
        assertTrue(StatsStore.maintain(dir, today, 30, Z).isEmpty()); // already rolled
        StatsStore.rollup(dir, D, Z); // again by hand: replaces, never doubles
        StatsStore.Reader r = new StatsStore.Reader(dir, Z);
        List<StatRow> hours = r.hours(D);
        assertEquals(2, hours.size());
        assertEquals(600, hours.get(0).v[StatRow.TN]);
        assertEquals(300, hours.get(1).v[StatRow.TN]);
        assertEquals(1, r.drops(D).size());
        assertEquals(5, r.drops(D).get(0).qty);
        assertEquals(2, r.drops(D).get(0).count);

        // 31 days later the minute and event files go, the rollup stays
        assertTrue(Files.exists(StatsStore.minuteFile(dir, D)));
        StatsStore.maintain(dir, D.plusDays(31), 30, Z);
        assertFalse(Files.exists(StatsStore.minuteFile(dir, D)));
        assertFalse(Files.exists(StatsStore.eventFile(dir, D)));
        StatsStore.Reader later = new StatsStore.Reader(dir, Z);
        assertEquals(900, later.hours(D).get(0).v[StatRow.TN] + later.hours(D).get(1).v[StatRow.TN]);
        assertEquals(5, later.drops(D).get(0).qty);
    }

    @Test
    public void aDayIsNeverDeletedBeforeItIsRolled() throws Exception {
        Path dir = tmp.getRoot().toPath();
        StatsStore.appendRows(dir, Collections.singletonList(row(at(D, 10, 0), 5, StatRow.FARM, 60_000, 7, 1)), Z);
        StatsStore.maintain(dir, D.plusDays(100), 30, Z); // first maintenance long after: rolls, then deletes
        assertEquals(7, new StatsStore.Reader(dir, Z).hours(D).get(0).v[StatRow.TN]);
        assertTrue(StatsStore.rolled(dir).contains(D));
    }

    @Test
    public void queryBucketsRatesPreviousPeriodHeatmapAndTables() throws Exception {
        Path accounts = tmp.getRoot().toPath();
        Path a = StatsStore.dir(accounts, "a1");
        Path b = StatsStore.dir(accounts, "a2");
        StatsStore.appendRows(a, Arrays.asList(row(at(D, 9, 0), 5, StatRow.FARM, 3_600_000, 3600, 600),
            row(at(D.minusDays(1), 9, 0), 5, StatRow.FARM, 3_600_000, 1800, 300)), Z);
        StatsStore.appendRows(b, Collections.singletonList(row(at(D, 21, 30), 7, StatRow.EVENT, 1_800_000, 900, 0)), Z);
        StatsStore.appendEvents(a, Collections.singletonList(new StatEvent(at(D, 9, 10), StatEvent.DEATH, 5, 1, 0, "")), Z);

        StatsQuery.Filter f = new StatsQuery.Filter(Arrays.asList("a1", "a2"), D, D, "");
        StatsQuery.StatsView v = StatsQuery.run(accounts, f, Z);
        assertEquals(StatsQuery.Resolution.TEN_MIN, v.res);
        assertEquals(144, v.series.size());
        assertEquals(4500, v.total.v[StatRow.TN]);
        assertEquals(3000.0, v.total.perHour(StatRow.TN), 1e-6); // 4500 TN over 1.5 h, not a mean of rates
        assertEquals(1800, v.previous.v[StatRow.TN]);
        assertEquals(2, v.byMap.size());
        assertEquals(1, v.byVariant.size());
        assertEquals(1, v.marks.size());
        int thu = D.getDayOfWeek().getValue() - 1;
        assertEquals(3600, v.heatTn[thu][9]);
        assertEquals(900, v.heatTn[thu][21]);

        StatsQuery.StatsView farm = StatsQuery.run(accounts, new StatsQuery.Filter(Arrays.asList("a1", "a2"), D,
            D.plusDays(6), StatRow.FARM), Z);
        assertEquals(StatsQuery.Resolution.HOUR, farm.res);
        assertEquals(3600, farm.total.v[StatRow.TN]);
        assertEquals(7, farm.days.size());
        StatsQuery.StatsView month = StatsQuery.run(accounts, new StatsQuery.Filter(Arrays.asList("a1"), D.minusDays(29),
            D, ""), Z);
        assertEquals(StatsQuery.Resolution.DAY, month.res);
        assertEquals(30, month.series.size());
        assertEquals(5400, month.total.v[StatRow.TN]);
    }

    @Test
    public void csvExportNamesAccountsByTheLabelGivenAndQuotes() throws Exception {
        Path accounts = tmp.getRoot().toPath();
        StatsStore.appendRows(StatsStore.dir(accounts, "a1"),
            Collections.singletonList(row(at(D, 9, 0), 5, StatRow.FARM, 60_000, 10, 1)), Z);
        StringWriter w = new StringWriter();
        int n = StatsQuery.exportCsv(accounts, new StatsQuery.Filter(Collections.singletonList("a1"), D, D, ""), Z,
            Collections.singletonMap("a1", "TK 1"), m -> "Làng Aru, Trái Đất", w);
        assertEquals(1, n);
        String[] lines = w.toString().split("\n");
        assertTrue(lines[0].startsWith("time,account,map_id,map,zone,feature,variant,ms,tn"));
        assertTrue(lines[1].contains(",TK 1,5,\"Làng Aru, Trái Đất\",1,farm,A,60000,10,"));
    }

    @Test
    public void downsampleKeepsGapsAndWeightsByTime() {
        double[] x = {0, 1, 2, 3, 4, 5};
        double[] y = {10, 20, Double.NaN, Double.NaN, 30, 30};
        double[] w = {1, 3, 0, 0, 1, 1};
        double[][] d = Downsample.mean(x, y, w, 3);
        assertArrayEquals(new double[] {0, 2, 4}, d[0], 1e-9);
        assertEquals(17.5, d[1][0], 1e-9);
        assertTrue(Double.isNaN(d[1][1]));
        assertEquals(30, d[1][2], 1e-9);
        assertEquals(6, Downsample.mean(x, y, null, 10)[0].length);
    }
}
