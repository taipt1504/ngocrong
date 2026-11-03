package nro.hook.farm;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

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

   @Test
   public void staysInAZoneWhoseCeilingIsHighEnough() {
      int[] num = {6, 1, 1, 1, 1};
      assertEquals(-1, ZoneHop.decide(0, 96, 20, new Hashtable(), 1000L, ZONES, num, MAX, new Hashtable(), true));
      assertEquals(-1, ZoneHop.decide(0, 10, 5, new Hashtable(), 1000L, ZONES, num, MAX, new Hashtable(), true)); // too few deaths
   }

   @Test
   public void goesBackToAKnownZoneWithAClearlyHigherCeiling() {
      Hashtable known = new Hashtable();
      known.put(new Integer(3), new long[] {90L, 0L, 20L, 18L});
      known.put(new Integer(1), new long[] {60L, 0L, 20L, 12L});
      known.put(new Integer(2), new long[] {50L, 0L, 20L, 10L});
      known.put(new Integer(4), new long[] {40L, 0L, 20L, 8L});
      int[] num = {4, 4, 4, 4, 4};
      assertEquals(3, ZoneHop.decide(0, 70, 20, known, 1000L, ZONES, num, MAX, new Hashtable(), true));
      // every zone judged, none 10 points better: stay
      assertEquals(-1, ZoneHop.decide(0, 85, 20, known, 1000L, ZONES, num, MAX, new Hashtable(), true));
   }

   @Test
   public void triesAnUnjudgedZoneWhenTheCeilingIsLow() {
      Hashtable known = new Hashtable();
      known.put(new Integer(2), new long[] {75L, 0L, 20L, 15L});
      Hashtable left = new Hashtable();
      left.put(new Integer(4), new Long(0L));
      int[] num = {6, 5, 1, 3, 0};
      // zone 2 judged (not 10 points better), zone 4 just left: the emptiest of 1 and 3
      assertEquals(3, ZoneHop.decide(0, 70, 20, known, 1000L, ZONES, num, MAX, left, true));
      assertEquals(-1, ZoneHop.decide(0, 70, 20, known, 1000L, ZONES, num, MAX, left, false)); // tried one lately
   }

   @Test
   public void forgetsOldMeasuresAndSkipsFullZones() {
      Hashtable known = new Hashtable();
      known.put(new Integer(3), new long[] {99L, 0L, 20L, 20L});
      int[] num = {4, 1, 12, 4, 12};
      assertEquals(3, ZoneHop.decide(0, 50, 20, known, 1000L, ZONES, num, MAX, new Hashtable(), true));
      // stale: zone 3 is just another unjudged zone, the emptiest one wins
      assertEquals(1, ZoneHop.decide(0, 50, 20, known, ZoneHop.KNOWN_MS + 1L, ZONES, num, MAX, new Hashtable(), true));
      num[3] = 12; // full
      assertEquals(1, ZoneHop.decide(0, 50, 20, known, 1000L, ZONES, num, MAX, new Hashtable(), true));
   }

   @Test
   public void neverGoesBackToTheZoneItLeftForABoss() {
      Hashtable known = new Hashtable();
      known.put(new Integer(3), new long[] {90L, 0L, 20L, 18L}); // measured before the boss came
      known.put(new Integer(1), new long[] {60L, 0L, 20L, 12L});
      Hashtable left = new Hashtable();
      left.put(new Integer(3), new Long(0L));
      int[] num = {4, 4, 4, 4, 4};
      assertEquals(3, ZoneHop.decide(0, 70, 20, known, 1000L, ZONES, num, MAX, left, false));
      ZoneHop.leftForBoss(known, 3);
      assertEquals(-1, ZoneHop.decide(0, 70, 20, known, 1000L, ZONES, num, MAX, left, false));
      assertEquals("not tried while it is recently left", 2,
         ZoneHop.decide(0, 70, 20, known, 1000L, ZONES, new int[] {4, 4, 1, 0, 4}, MAX, left, true));
   }

   @Test
   public void aBucketMoveWaitsForTheHeldTargetButABossDoesNot() {
      assertTrue("kill through: the live target first", ZoneHop.waits(false, true));
      assertFalse(ZoneHop.waits(false, false));
      assertFalse("a boss in the zone moves at once", ZoneHop.waits(true, true));
   }

   @Test
   public void leavingIsJudgedWithoutTheZoneList() {
      Hashtable known = new Hashtable();
      assertFalse("good zone: stay, no 29", ZoneHop.worthLeaving(0, 90, 20, known, 1000L, true));
      assertFalse("too few deaths", ZoneHop.worthLeaving(0, 40, 5, known, 1000L, true));
      assertTrue("exploring is due", ZoneHop.worthLeaving(0, 60, 20, known, 1000L, true));
      assertFalse("nothing known better, no explore", ZoneHop.worthLeaving(0, 60, 20, known, 1000L, false));
      known.put(new Integer(2), new long[] {75, 900L, 10, 8});
      assertTrue("a known zone 15 points higher", ZoneHop.worthLeaving(0, 60, 20, known, 1000L, false));
      assertFalse("forgotten after KNOWN_MS", ZoneHop.worthLeaving(0, 60, 20, known, 900L + ZoneHop.KNOWN_MS + 1L, false));
   }

   /** P2.8: the ceilings per map and zone survive a login through the manager's farm.zonemem. */
   @Test
   public void theZoneMemoryRoundTripsAndForgetsOldCeilings() {
      long now = 1800000000000L; // wall clock ms: more than an int
      Hashtable mem = new Hashtable();
      Hashtable m5 = new Hashtable();
      m5.put(new Integer(2), new long[] {91, now - 60000L, 12, 11});
      m5.put(new Integer(4), new long[] {40, now - ZoneHop.KNOWN_MS - 1L, 10, 4}); // too old: not written
      mem.put(new Integer(5), m5);
      String text = ZoneHop.text(mem, now);
      assertEquals("5:2=91," + (now - 60000L) + ",12,11", text);

      Hashtable back = new Hashtable();
      ZoneHop.parse(text + "|7:1=55," + (now - 1000L) + ",9,5|x:broken|8:3=1,2", back, now);
      long[] z2 = (long[])((Hashtable)back.get(new Integer(5))).get(new Integer(2));
      assertEquals(91L, z2[0]);
      assertEquals(now - 60000L, z2[1]);
      assertEquals(55L, ((long[])((Hashtable)back.get(new Integer(7))).get(new Integer(1)))[0]);
      assertEquals("a broken entry is skipped", null, back.get(new Integer(8)));
      assertEquals("read later than KNOWN_MS: nothing", 0, sizeAfter(text, now + ZoneHop.KNOWN_MS));
   }

   private static int sizeAfter(String text, long now) {
      Hashtable t = new Hashtable();
      ZoneHop.parse(text, t, now);
      return t.size();
   }
}
