package dev.taipt.manager.store;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.nio.file.Path;
import java.util.List;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

/** Lịch sử diệt boss (FEATURES.md 2.13, P2.7): the hook's lines read once each, and the account's file. */
public class BossKillsTest {
    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    @Test
    public void newKillsAreTakenOnceAndAReloadStartsOver() {
        int[] last = {0};
        List<BossKills.Kill> k = BossKills.newKills("1|1000|Broly|5|3|1\n2|2000|Cooler|19|0|0", last);
        assertEquals(2, k.size());
        assertEquals("Broly", k.get(0).boss);
        assertEquals(5, k.get(0).map);
        assertEquals(3, k.get(0).zone);
        assertTrue(k.get(0).ours);
        assertFalse(k.get(1).ours);
        assertEquals(2, last[0]);
        assertEquals(0, BossKills.newKills("1|1000|Broly|5|3|1\n2|2000|Cooler|19|0|0", last).size());
        assertEquals(1, BossKills.newKills("1|3000|Fide|80|1|1", last).size()); // the game was loaded again
    }

    @Test
    public void theLogLineSaysWhoseTheLastHitWas() {
        assertEquals("hạ boss Broly ở Rừng nấm khu 3 (đòn cuối của mình).",
            BossKills.logLine(new BossKills.Kill(1000L, "Broly", 5, 3, true), "Rừng nấm"));
        assertEquals("hạ boss Cooler ở Thành phố khu 0 (đòn cuối không phải của mình).",
            BossKills.logLine(new BossKills.Kill(2000L, "Cooler", 19, 0, false), "Thành phố"));
        assertEquals("hạ boss Fide ở Thành phố khu 1 (đòn cuối không rõ của ai).",
            BossKills.logLine(new BossKills.Kill(3000L, "Fide", 19, 1, false, false), "Thành phố"));
    }

    @Test
    public void anUnknownLastHitStaysUnknownInTheFileAndOldLinesStillRead() throws Exception {
        List<BossKills.Kill> k = BossKills.newKills("1|1000|Fide|80|1|?\n2|2000|Broly|5|3|1", new int[] {0});
        assertFalse(k.get(0).known);
        assertFalse(k.get(0).ours);
        assertTrue(k.get(1).known);
        Path f = BossKills.file(tmp.getRoot().toPath(), "acc");
        BossKills.append(f, k);
        java.nio.file.Files.write(f, "3000;19;0;0;Cooler\n".getBytes("UTF-8"), java.nio.file.StandardOpenOption.APPEND);
        List<BossKills.Kill> all = BossKills.read(f);
        assertEquals(3, all.size());
        assertFalse(all.get(0).known);
        assertTrue(all.get(1).ours);
        assertTrue("an old 0/1 line", all.get(2).known);
        assertFalse(all.get(2).ours);
    }

    @Test
    public void theFileKeepsEveryKillInOrder() throws Exception {
        Path f = BossKills.file(tmp.getRoot().toPath(), "acc");
        BossKills.append(f, BossKills.newKills("1|1000|Broly;x|5|3|1", new int[] {0}));
        BossKills.append(f, BossKills.newKills("1|2000|Cooler|19|0|0", new int[] {0}));
        List<BossKills.Kill> all = BossKills.read(f);
        assertEquals(2, all.size());
        assertEquals("Broly,x", all.get(0).boss);
        assertEquals(1000L, all.get(0).at);
        assertTrue(all.get(0).ours);
        assertEquals("Cooler", all.get(1).boss);
        assertEquals(19, all.get(1).map);
    }
}
