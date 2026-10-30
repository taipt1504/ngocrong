package dev.taipt.manager.slot;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

import org.junit.Test;

public class SlotControllerTest {
    private static List<Integer> ids(int n) {
        Integer[] a = new Integer[n];
        for (int i = 0; i < n; i++) a[i] = i + 1;
        return Arrays.asList(a);
    }

    @Test
    public void preferredSlotWinsWhenEmpty() {
        assertEquals(3, SlotController.pickSlot(ids(4), new HashSet<>(Arrays.asList(2, 3)), 3, 10));
    }

    @Test
    public void busyPreferredSlotFallsBackToFirstEmpty() {
        assertEquals(2, SlotController.pickSlot(ids(4), new HashSet<>(Arrays.asList(2, 4)), 3, 10));
    }

    @Test
    public void autoPicksFirstEmpty() {
        assertEquals(4, SlotController.pickSlot(ids(4), new HashSet<>(Collections.singletonList(4)), 0, 10));
    }

    @Test
    public void noEmptySlotOpensANewTabBelowTheLimit() {
        assertEquals(SlotController.NEW_TAB, SlotController.pickSlot(ids(9), new HashSet<>(), 0, 10));
    }

    @Test
    public void noEmptySlotAtTheLimitMeansNone() {
        assertEquals(0, SlotController.pickSlot(ids(10), new HashSet<>(), 5, 10));
    }

    @Test
    public void scheduleWindowMayCrossMidnight() {
        assertEquals(23 * 60 + 30, SlotController.hm("2330"));
        assertEquals(6 * 60, SlotController.hm("600"));
        assertEquals(-1, SlotController.hm("2460"));
        int off = SlotController.hm("2330");
        int on = SlotController.hm("600");
        org.junit.Assert.assertTrue(SlotController.inWindow(off, on, 23 * 60 + 45));
        org.junit.Assert.assertTrue(SlotController.inWindow(off, on, 3 * 60));
        org.junit.Assert.assertFalse(SlotController.inWindow(off, on, 12 * 60));
        org.junit.Assert.assertTrue(SlotController.inWindow(SlotController.hm("100"), SlotController.hm("500"), 2 * 60));
        org.junit.Assert.assertFalse(SlotController.inWindow(off, off, 0));
    }
}
