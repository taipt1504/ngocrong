package dev.taipt.manager.store;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import java.nio.file.Path;
import java.util.ArrayList;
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
}
