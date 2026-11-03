package dev.taipt.manager.ui.accounts;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import org.junit.Test;

public class SlotReloadTest {
    @Test
    public void logsInAgainOnceIdleThenForgets() {
        SlotReload r = new SlotReload();
        Set<String> idle = new HashSet<>();
        r.start(Arrays.asList("a", "b"), 0);
        assertTrue(r.due(idle::contains, 100).isEmpty());
        idle.add("a");
        assertEquals(Collections.singletonList("a"), r.due(idle::contains, 200));
        assertTrue("once only", r.due(idle::contains, 300).isEmpty());
        assertFalse(r.pending("a"));
        assertTrue(r.pending("b"));
    }

    @Test
    public void givesUpAfterTheLimit() {
        SlotReload r = new SlotReload();
        r.start(Collections.singletonList("a"), 0);
        assertTrue(r.due(id -> false, SlotReload.LIMIT_MS + 1).isEmpty());
        assertFalse(r.pending("a"));
        assertTrue(r.due(id -> true, SlotReload.LIMIT_MS + 2).isEmpty());
    }
}
