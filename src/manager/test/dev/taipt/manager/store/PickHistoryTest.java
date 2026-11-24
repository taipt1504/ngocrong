package dev.taipt.manager.store;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

public class PickHistoryTest {
    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    @Test
    public void onlyNewSequencesAreTakenAndAReloadStartsOver() {
        int[] last = {0};
        assertEquals(2, PickHistory.newPicks("1|100|76|1|5\n2|200|76|3|5", last).size());
        assertEquals(2, last[0]);
        List<PickHistory.Pick> next = PickHistory.newPicks("1|100|76|1|5\n2|200|76|3|5\n3|300|14|1|6", last);
        assertEquals(1, next.size());
        assertEquals(14, next.get(0).item);
        assertEquals(1, PickHistory.newPicks("1|900|190|2|5", last).size()); // game loaded again
        assertEquals(1, last[0]);
    }

    @Test
    public void historyRoundTripsAndGroupsByItem() throws Exception {
        Path f = PickHistory.file(tmp.getRoot().toPath(), "a1");
        List<PickHistory.Pick> p = new ArrayList<>();
        p.add(new PickHistory.Pick(1L, 76, 100, 5));
        p.add(new PickHistory.Pick(2L, 14, 1, 5));
        p.add(new PickHistory.Pick(3L, 76, 250, 6));
        PickHistory.append(f, p);
        List<PickHistory.Pick> back = PickHistory.read(f);
        assertEquals(3, back.size());
        Map<Integer, long[]> g = PickHistory.byItem(back);
        assertEquals(Integer.valueOf(76), g.keySet().iterator().next());
        assertArrayEquals(new long[] {350L, 2L}, g.get(76));
    }

    @Test
    public void readsOldLinesAndLinesWithASource() throws Exception {
        Path f = tmp.getRoot().toPath().resolve("a").resolve("picks.csv");
        Files.createDirectories(f.getParent());
        Files.write(f, "1000;901;1;37\n".getBytes(StandardCharsets.UTF_8)); // written before sources existed
        PickHistory.append(f, Arrays.asList(new PickHistory.Pick(2000, 708, 1, 84, "Ma trơi"),
            new PickHistory.Pick(3000, 76, 5, 84)));
        List<PickHistory.Pick> all = PickHistory.read(f);
        assertEquals(3, all.size());
        assertEquals("", all.get(0).source);
        assertEquals("Ma trơi", all.get(1).source);
        assertEquals("", all.get(2).source);
    }

    @Test
    public void snapshotLinesWithAndWithoutSource() {
        int[] last = {0};
        List<PickHistory.Pick> p = PickHistory.newPicks("1|1000|901|1|37|Bí ma\n2|1100|76|3|37|\n3|1200|20|1|5", last);
        assertEquals(3, p.size());
        assertEquals("Bí ma", p.get(0).source);
        assertEquals("", p.get(1).source);
        assertEquals("", p.get(2).source);
        assertEquals(3, last[0]);
    }

    @Test
    public void eventLootCountsOnlyBossPicksAndNamesTheBosses() {
        List<PickHistory.Pick> all = Arrays.asList(new PickHistory.Pick(1, 901, 1, 37, "Bí ma"),
            new PickHistory.Pick(2, 901, 2, 29, "Bí ma"), new PickHistory.Pick(3, 901, 1, 99, "Ma trơi"),
            new PickHistory.Pick(4, 76, 9, 37), new PickHistory.Pick(5, 708, 1, 84, "Ma trơi"));
        Map<Integer, String> from = new HashMap<>();
        Map<Integer, long[]> loot = PickHistory.eventLoot(all, from);
        assertEquals(Arrays.asList(901, 708), new java.util.ArrayList<>(loot.keySet()));
        assertEquals(4L, loot.get(901)[0]);
        assertEquals(3L, loot.get(901)[1]);
        assertEquals("Bí ma, Ma trơi", from.get(901));
        assertEquals("Ma trơi", from.get(708));
    }

    @Test
    public void hourRateCountsOnlyTimeSpentPicking() {
        List<PickHistory.Pick> p = Arrays.asList(new PickHistory.Pick(0L, 1, 1, 5), new PickHistory.Pick(1_800_000L, 1, 1, 5),
            new PickHistory.Pick(1_800_000L + 300_000L, 1, 1, 5), new PickHistory.Pick(1_800_000L + 900_000L, 1, 1, 5));
        // gaps 30 min (off), 5 min, 10 min: 15 min spent picking
        assertEquals(900_000L, PickHistory.activeMs(p));
        assertEquals("12", PickHistory.perHour(3, 900_000L));
        assertEquals("2.00", PickHistory.perHour(1, 1_800_000L));
        assertEquals("1,200", PickHistory.perHour(300, 900_000L));
        assertEquals("—", PickHistory.perHour(5, 59_000L));
    }
}
