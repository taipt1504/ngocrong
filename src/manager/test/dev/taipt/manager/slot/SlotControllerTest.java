package dev.taipt.manager.slot;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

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
    public void bossScanMatchesListedBossesOrAnyWhenNoList() {
        assertTrue(SlotController.wantedBoss(Arrays.asList("Super Black Goku"), Arrays.asList("black goku")));
        assertFalse(SlotController.wantedBoss(Arrays.asList("Fide"), Arrays.asList("black goku")));
        assertTrue(SlotController.wantedBoss(Arrays.asList("Fide"), Collections.<String>emptyList()));
        assertFalse(SlotController.wantedBoss(Collections.<String>emptyList(), Collections.<String>emptyList()));
    }

    /**
     * Go back after a drop leaves the zone to Tự đổi khu, Rà boss, Săn boss sự kiện or Đi săn boss (FEATURES.md 2.1,
     * gb 3 gone): a relogin during a hunt does not ask for the old zone.
     */
    @Test
    public void goBackLeavesTheZoneToAFeatureThatPicksIt() {
        java.util.Map<String, String> v = new java.util.HashMap<>();
        v.put("gb", "1");
        assertFalse(SlotController.zoneChosenByMod(v));
        for (String k : new String[] {"farmhop", "bossscan", "evhunt", "bosshunt"}) {
            v.put(k, "1");
            assertTrue(k, SlotController.zoneChosenByMod(v));
            v.put(k, "0");
        }
        assertFalse(SlotController.zoneChosenByMod(v));
    }

    @org.junit.Test
    public void aGameJarFromTheSettingsThatIsNotTheLaunchOneIsFlagged() {
        org.junit.Assert.assertFalse(SlotController.otherJar("", "/a/game.jar"));
        org.junit.Assert.assertFalse(SlotController.otherJar("/a/game.jar", "/a/game.jar"));
        org.junit.Assert.assertFalse(SlotController.otherJar("/a/./game.jar", "/a/game.jar"));
        org.junit.Assert.assertTrue(SlotController.otherJar("/old/nro-mod-1.0.0-beta.13/game.jar", "/a/game.jar"));
    }

    /** Map đích: go only when a goal is set, we are elsewhere and the account is not stopped (Dừng tất cả). */
    @org.junit.Test
    public void theGoalMapIsAskedOnlyFromElsewhere() {
        org.junit.Assert.assertTrue(SlotController.goalDue(14, 22, false));
        org.junit.Assert.assertFalse("there", SlotController.goalDue(14, 14, false));
        org.junit.Assert.assertFalse("no goal", SlotController.goalDue(-1, 22, false));
        org.junit.Assert.assertFalse("stopped", SlotController.goalDue(14, 22, true));
    }

    /** Rà boss: a boss seen counts when its name contains a listed one (case aside); an empty list takes any boss. */
    @org.junit.Test
    public void aSeenBossIsWantedByItsListedName() {
        java.util.List<String> seen = java.util.Arrays.asList("Broly 24", "Số 2");
        org.junit.Assert.assertTrue(SlotController.wantedBoss(seen, java.util.Arrays.asList("broly")));
        org.junit.Assert.assertFalse(SlotController.wantedBoss(seen, java.util.Arrays.asList("cell")));
        org.junit.Assert.assertTrue(SlotController.wantedBoss(seen, java.util.Collections.<String>emptyList()));
        org.junit.Assert.assertFalse(SlotController.wantedBoss(java.util.Collections.<String>emptyList(), java.util.Collections.<String>emptyList()));
    }

    /** DoD: a game from another build (an old game.jar in Cài đặt) is named by the feature keys it lacks. */
    @Test
    public void theGamesMissingKeysAreListedInCatalogOrder() {
        assertEquals(Arrays.asList("b", "d"), SlotController.missingKeys("a,c", Arrays.asList("a", "b", "c", "d")));
        assertTrue(SlotController.missingKeys("a,b", Arrays.asList("a", "b")).isEmpty());
    }

    @Test
    public void modArgumentsPairUpInOrder() {
        assertEquals("{farm=1, ak=0}", SlotController.pairs(Arrays.asList("farm", "1", "ak", "0", "odd")).toString());
    }
}
