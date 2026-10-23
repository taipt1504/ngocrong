package nro.hook.farm;

import static org.junit.Assert.assertEquals;

import java.util.Hashtable;

import org.junit.Test;

public class ZoneHopTest {
   private static final int[] ZONES = {0, 1, 2, 3, 4};
   private static final int[] MAX = {12, 12, 12, 12, 12};

   @Test
   public void picksTheEmptiestZoneThatIsWorthTheMove() {
      int[] num = {9, 6, 2, 3, 12};
      assertEquals(2, ZoneHop.pick(ZONES, num, MAX, 0, new Hashtable(), ZoneHop.MIN_GAIN));
   }

   @Test
   public void staysWhenNoZoneHasAtLeastTwoFewerPlayers() {
      int[] num = {4, 3, 5, 6, 4};
      assertEquals(-1, ZoneHop.pick(ZONES, num, MAX, 0, new Hashtable(), ZoneHop.MIN_GAIN));
   }

   @Test
   public void skipsFullAndRecentlyLeftZones() {
      int[] num = {9, 1, 2, 3, 0};
      int[] max = {12, 12, 12, 12, 0}; // zone 4 full
      Hashtable avoid = new Hashtable();
      avoid.put(new Integer(1), new Long(0L));
      assertEquals(2, ZoneHop.pick(ZONES, num, max, 0, avoid, ZoneHop.MIN_GAIN));
   }

   @Test
   public void idleShareNeedsHistoryAndOnlyCountsTheWindow() {
      ZoneHop.reset();
      long t = 1000000L;
      for (int i = 0; i < 100; i++) ZoneHop.sample(t + i * 100L, false); // 10 s busy
      assertEquals(-1, ZoneHop.idlePercent(t + 10000L)); // < 20 s of history
      for (int i = 0; i < 200; i++) ZoneHop.sample(t + 10000L + i * 150L, true); // 30 s idle
      assertEquals(100, ZoneHop.idlePercent(t + 40000L)); // the busy part is older than the 30 s window
   }

   @Test
   public void aZoneWithoutLiveMobsIsLeftEvenForABusierOne() {
      int[] num = {0, 3, 5, 4, 6};
      assertEquals(-1, ZoneHop.pick(ZONES, num, MAX, 0, new Hashtable(), ZoneHop.MIN_GAIN));
      assertEquals(1, ZoneHop.pick(ZONES, num, MAX, 0, new Hashtable(), Integer.MIN_VALUE));
   }
}
