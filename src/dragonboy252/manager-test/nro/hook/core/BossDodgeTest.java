package nro.hook.core;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Né boss lạ (FEATURES.md 2.15 C7, P2.4): who leaves for an unlisted boss, and what counts as listed. */
public class BossDodgeTest {
   @Test
   public void anEmptyListListsNoBoss() {
      assertFalse("every boss is a stranger with no list", BossDodge.listed("Thỏ đại ca", ""));
      assertFalse(BossDodge.listed("Thỏ đại ca", ";;"));
      assertTrue(BossDodge.listed("Thỏ Đại Ca", "thỏ đại ca;fide"));
      assertTrue("part of the name, as the list is used elsewhere", BossDodge.listed("Fide đại ca 1", "fide"));
      assertFalse(BossDodge.listed("Cooler", "fide;broly"));
      assertFalse(BossDodge.listed(null, "fide"));
   }

   @Test
   public void theOwnersThatStandStillLeaveOncePerZone() {
      assertTrue("akb waiting, Auto nhặt, Kaioken, anti-idle, pet call", BossDodge.dodge(true, false, false, false, true));
      assertFalse("no boss", BossDodge.dodge(true, false, false, false, false));
      assertFalse("nothing stands here", BossDodge.dodge(false, false, false, false, true));
      assertFalse("Tàn sát leaves through its own zone choice", BossDodge.dodge(true, true, false, false, true));
      assertFalse("a hunter holds the zone, a trip, Go back, akb fighting", BossDodge.dodge(true, false, true, false, true));
      assertFalse("once per zone visit", BossDodge.dodge(true, false, false, true, true));
   }

   @Test
   public void atMostThreeLeavesInTenMinutes() {
      long t = 5000000L;
      long[] at = {-BossDodge.DODGE_WINDOW_MS, -BossDodge.DODGE_WINDOW_MS, -BossDodge.DODGE_WINDOW_MS};
      assertTrue(BossDodge.underCap(at, t));
      at[0] = t - 1000L;
      at[1] = t - 2000L;
      assertTrue(BossDodge.underCap(at, t));
      at[2] = t - 3000L;
      assertFalse("three in the window: stay and report", BossDodge.underCap(at, t));
      assertTrue("the oldest out of the window", BossDodge.underCap(at, t - 3000L + BossDodge.DODGE_WINDOW_MS));
   }
}
