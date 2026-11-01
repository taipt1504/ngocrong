package dev.taipt.manager.link;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;

import org.junit.Test;

/** docs/design/control-manager.md 2.4: a stop holds across relogins until Tiếp tục. */
public class StopStateTest {
    @Test
    public void stoppedUntilResumedAndAcksCountedOnce() {
        StopState s = new StopState();
        long id = s.stop(Arrays.asList("a", "b"), Arrays.asList("a", "b"));
        assertTrue(s.isStopped("a"));
        assertEquals("Đã dừng 0/2", s.summary());
        assertTrue(s.acked("a", id));
        assertFalse(s.acked("a", id));
        assertFalse(s.acked("c", id));
        assertEquals("Đã dừng 1/2", s.summary());
        assertTrue(s.isStopped("b")); // a relogin does not clear it
        assertEquals(Arrays.asList("a", "b"), sorted(s.resume()));
        assertFalse(s.any());
        assertEquals("", s.summary());
    }

    @Test
    public void anOlderStopIdIsNotAnAck() {
        StopState s = new StopState();
        long first = s.stop(Arrays.asList("a"), Arrays.asList("a"));
        s.resume();
        s.stop(Arrays.asList("a"), Arrays.asList("a"));
        assertFalse(s.acked("a", first));
    }

    private static java.util.List<String> sorted(java.util.List<String> l) {
        java.util.Collections.sort(l);
        return l;
    }
}
