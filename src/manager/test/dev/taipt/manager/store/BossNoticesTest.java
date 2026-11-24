package dev.taipt.manager.store;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.nio.file.Path;
import java.util.List;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

/** Thông báo boss history (MOD DP 250): new lines by sequence, kept in a file, grouped by DP's boss families. */
public class BossNoticesTest {
    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    @Test
    public void newLinesOnlyThenRoundTrip() throws Exception {
        int[] last = {0};
        String lines = "1|1000|a|Black Goku|Rừng nấm|\n2|2000|k|Black Goku||Ab12";
        List<BossNotices.Notice> n = BossNotices.newNotices(lines, last);
        assertEquals(2, n.size());
        assertTrue(n.get(0).appeared);
        assertEquals("Ab12", n.get(1).killer);
        assertEquals(0, BossNotices.newNotices(lines, last).size());
        Path f = tmp.getRoot().toPath().resolve("a").resolve("bossnotices.csv");
        BossNotices.append(f, n);
        List<BossNotices.Notice> back = BossNotices.read(f);
        assertEquals(2, back.size());
        assertEquals("Rừng nấm", back.get(0).map);
        assertFalse(back.get(1).appeared);
    }

    @Test
    public void groupsByDpFamilies() {
        assertEquals("Tiểu Đội Bojack", BossNotices.group("Siêu Bojack"));
        assertEquals("Cooler", BossNotices.group("Cooler 2"));
        assertEquals("Android 13-14-15", BossNotices.group("Android 14"));
        assertEquals("Xên Bọ Hung", BossNotices.group("Xên hoàn thiện"));
        assertEquals("Kuku", BossNotices.group("Kuku"));
    }
}
