package dev.taipt.manager.link;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.Collections;

import org.junit.Test;

/** docs/design/control-manager.md 3.4: what "Lưu và áp dụng" reports per account and as one line. */
public class ApplyTrackerTest {
    private long now = 1_000_000_000L;
    private final ApplyTracker t = new ApplyTracker(() -> now);

    @Test
    public void allAckedShowsTheTimeFromTheClick() {
        t.begin(now, Arrays.asList("a", "b"), Collections.<String>emptyList());
        t.sent("a", 5, true);
        t.sent("b", 6, true);
        assertEquals("Đang áp… 0/2 slot", t.summary());
        now += 40_000_000L;
        assertTrue(t.acked("a", 5, "anquai=ok"));
        now += 80_000_000L;
        assertTrue(t.acked("b", 6, "anquai=ok"));
        assertEquals("Đã áp 2/2 slot · 120 ms", t.summary());
        assertEquals(ApplyTracker.State.OK, t.state("a"));
    }

    @Test
    public void warningsErrorsAndWaitingForTheGameAreCountedApart() {
        t.begin(now, Arrays.asList("a", "b", "c"), Collections.singletonList("d"));
        t.sent("a", 1, true);
        t.sent("b", 2, true);
        t.sent("c", 3, false);
        t.acked("a", 1, "akb=need:danh sách boss;anquai=ok");
        t.acked("b", 2, "tg=err:0..100");
        assertEquals(ApplyTracker.State.WARN, t.state("a"));
        assertEquals(ApplyTracker.State.ERROR, t.state("b"));
        assertEquals(ApplyTracker.State.WAIT_GAME, t.state("c"));
        assertEquals("Đã áp 1/3 slot · 1 thiếu điều kiện · 1 lỗi · 1 chờ vào game · 1 đang dừng", t.summary());
    }

    @Test
    public void anOlderVersionIsNotThisBatchsAckAndANewerOneIs() {
        t.begin(now, Collections.singletonList("a"), Collections.<String>emptyList());
        t.sent("a", 10, false);
        assertFalse(t.acked("a", 9, "x=ok"));
        assertTrue(t.acked("a", 11, "x=ok")); // the login apply after entering the game carries a later version
    }

    @Test
    public void noAckWithinThreeSecondsInGameIsUnconfirmed() {
        t.begin(now, Collections.singletonList("a"), Collections.<String>emptyList());
        t.sent("a", 1, true);
        now += ApplyTracker.UNCONFIRMED_NS + 1;
        assertEquals(ApplyTracker.State.UNCONFIRMED, t.state("a"));
        assertEquals("Đã áp 0/1 slot · 1 chưa xác nhận", t.summary());
    }

    @Test
    public void skippedAndBrokenAccounts() {
        t.begin(now, Arrays.asList("a", "b"), Collections.<String>emptyList());
        t.skip("a");
        t.broken("b");
        assertEquals("Đã áp 0/1 slot · 1 liên kết hỏng", t.summary());
    }

    @Test
    public void aLaterStopOrReloginAckDoesNotRewriteTheBatch() {
        t.begin(now, Collections.singletonList("a"), Collections.<String>emptyList());
        t.sent("a", 1, true);
        now += 30_000_000L;
        assertTrue(t.acked("a", 1, "x=ok"));
        String done = t.summary();
        now += 40_000_000_000L;
        assertFalse(t.acked("a", 7, "x=err:stop")); // the stop's own desired write, acknowledged much later
        assertEquals(done, t.summary());
        assertEquals("Đã áp 1/1 slot · 30 ms", done);
    }
}
