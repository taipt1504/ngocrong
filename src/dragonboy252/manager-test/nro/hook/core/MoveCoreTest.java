package nro.hook.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/**
 * MoveCore (Auto map's way across a map, mapmove): a fake game with positions the test moves, stepped time, and the
 * server's pull-backs played by the test. Frames are 100 ms apart.
 */
public class MoveCoreTest {
   private static long base = 1000000000L;

   /** A flat map 2000 px wide, ground at y 264 everywhere unless noGround. */
   static class Fake implements MoveCore.Wire {
      int map = 5;
      int x = 100;
      int y = 264;
      boolean busy;
      boolean walking;
      boolean noGround;
      boolean tdlt = true;
      long lastTele = -1000000L;
      final List<String> calls = new ArrayList<String>();
      final List<Long> teleAt = new ArrayList<Long>();
      int teleports;

      public int map() { return map; }
      public int x() { return x; }
      public int y() { return y; }
      public boolean busy() { return busy; }
      public boolean resetting() { return false; }
      public boolean standing() { return true; }
      public boolean walking() { return walking; }

      public void walk(int wx, int wy) {
         calls.add("walk " + wx + "," + wy);
         walking = true;
      }

      public void rise(int rx, int ry) {
         calls.add("rise " + rx + "," + ry);
         walking = true;
      }

      public void jump(int dir) {
         calls.add("jump " + dir);
      }

      public boolean teleportDue(long now) {
         return now - lastTele >= 400L;
      }

      public boolean farJumps() { return tdlt; }

      public void teleport(int tx, int ty, long now) {
         calls.add("tele " + tx + "," + ty);
         teleports++;
         teleAt.add(new Long(now));
         lastTele = now;
         x = tx;
         y = ty;
         walking = false;
      }

      public int ground(int gx, int gy, int maxDy) {
         return noGround ? -1 : Math.abs(264 - gy) <= maxDy ? 264 : -1;
      }

      public int width() { return 2000; }

      long rtt = -1L;

      public long rttP90() { return rtt; }

      int count(String prefix) {
         int n = 0;
         for (String c : calls) if (c.startsWith(prefix)) n++;
         return n;
      }
   }

   private Fake f;
   private long t;

   @Before
   public void setUp() {
      f = new Fake();
      MoveCore.use(f);
      MoveCore.reset();
      MoveCore.mode = MoveCore.TELEPORT;
      base += 100000000L; // MoveCore keeps its last jump time across legs
      t = base;
   }

   @After
   public void tearDown() {
      MoveCore.reset();
      MoveCore.use(null);
      MoveCore.mode = MoveCore.TELEPORT;
   }

   @Test
   public void teleportModeJumpsOnceOntoTheExitWhateverTheDistance() {
      assertEquals(MoveCore.MOVING, MoveCore.go(1900, 264, 12, t)); // landed; arrival is seen next frame
      assertEquals(1, f.teleports);
      assertEquals("tele 1900,264", f.calls.get(0));
      for (int i = 1; i <= 30; i++) {
         MoveCore.tick(t + i * 100L);
         if (i % 10 == 0) assertEquals(MoveCore.ARRIVED, MoveCore.go(1900, 264, 12, t + i * 100L));
      }

      assertEquals("one jump per leg", 1, f.teleports);
      assertEquals(0, f.count("walk"));
   }

   /**
    * Run N3 (no TDLT, goto 20): in map 16 the one 930 px jump from the gate we came in by (26) onto the exit to 17 was
    * refused, but it landed in the exit, so the stock map change went out at once and the server, which changes map by
    * where it last accepted us, sent us back to 26; 16 <-> 26 for 3 minutes. Without TDLT a leg goes in 150 px hops
    * from its first jump (every 150 px hop of N3 was kept), so the step into the exit starts from a kept spot.
    */
   @Test
   public void withoutTdltTheLegGoesInHopsFromTheFirstJump() {
      f.tdlt = false;
      int lastX = f.x;
      int r = MoveCore.MOVING;
      for (int i = 0; i < 100 && r != MoveCore.ARRIVED; i++) {
         int before = f.teleports;
         r = MoveCore.go(1900, 264, 12, t);
         if (f.teleports > before) {
            assertTrue("hop of " + (f.x - lastX) + " px", Math.abs(f.x - lastX) <= MoveCore.HOP_PX);
            lastX = f.x;
         }

         t += 100L;
      }

      assertEquals(MoveCore.ARRIVED, r);
      assertEquals("tele 250,264", f.calls.get(0));
      assertEquals("tele 1900,264", f.calls.get(f.calls.size() - 1));
      assertEquals(12, f.teleports);
      assertEquals(0, f.count("walk"));
      assertTrue(MoveCore.text(), MoveCore.text().contains(" p0 "));
   }

   @Test
   public void anArrivedLegStaysArrivedWhenSomethingElseMovesUs() {
      MoveCore.go(1900, 264, 12, t);
      assertEquals(MoveCore.ARRIVED, MoveCore.go(1900, 264, 12, t + 100L));
      f.x = 1600; // the farm's teleport to a mob, no reset
      for (int i = 2; i <= 40; i++) {
         MoveCore.tick(t + i * 100L);
      }

      assertEquals(MoveCore.ARRIVED, MoveCore.go(1900, 264, 12, t + 4100L));
      assertEquals(1, f.teleports);
      assertTrue(MoveCore.text(), MoveCore.text().contains(" p0 "));
   }

   @Test
   public void aPullBackReopensAnArrivedLegAfterTheBackOff() {
      MoveCore.go(1900, 264, 12, t);
      assertEquals(MoveCore.ARRIVED, MoveCore.go(1900, 264, 12, t + 100L));
      f.x = 100;
      MoveCore.onReset(t + 300L);
      MoveCore.tick(t + 300L);
      for (int i = 4; i < 23; i++) MoveCore.tick(t + i * 100L);
      assertEquals("no jump for 2 s", 1, f.teleports);
      MoveCore.go(1900, 264, 12, t + 2300L);
      assertEquals(2, f.teleports);
      assertEquals("tele 250,264", f.calls.get(1));
   }

   @Test
   public void theResetWindowFollowsTheRoundTripOfOurHits() {
      assertEquals("no hit measured yet", 1500L, MoveCore.resetWindow(-1L));
      assertEquals("a fast server keeps the floor", 1500L, MoveCore.resetWindow(400L));
      assertEquals("twice the p90", 2400L, MoveCore.resetWindow(1200L));
      assertEquals("capped", 4000L, MoveCore.resetWindow(3000L));
   }

   /** Vũ trụ 4 at night: a pull-back 1.9 s after the jump, rtt p90 about 1 s, is the server refusing that jump. */
   @Test
   public void aLatePullBackCountsWhenTheServerIsSlow() {
      f.rtt = 1000L;
      MoveCore.go(1900, 264, 12, t);
      assertEquals(MoveCore.ARRIVED, MoveCore.go(1900, 264, 12, t + 100L));
      f.x = 100;
      MoveCore.onReset(t + 1900L);
      MoveCore.tick(t + 1900L);
      assertEquals(MoveCore.MOVING, MoveCore.go(1900, 264, 12, t + 2000L));
      assertEquals("backs off after the refusal", 1, f.teleports);
   }

   @Test
   public void aLatePullBackOnAFastServerIsNotOurJumps() {
      MoveCore.go(1900, 264, 12, t);
      assertEquals(MoveCore.ARRIVED, MoveCore.go(1900, 264, 12, t + 100L));
      f.x = 100;
      MoveCore.onReset(t + 1900L);
      MoveCore.tick(t + 1900L);
      assertEquals("1.5 s window: the arrived leg stays arrived", MoveCore.ARRIVED, MoveCore.go(1900, 264, 12, t + 2000L));
   }

   @Test
   public void theLandingIsTheGroundNearThePoint() {
      MoveCore.go(800, 250, 12, t); // the exit's bottom 14 px above the ground
      assertEquals("tele 800,264", f.calls.get(0));
      assertEquals(MoveCore.ARRIVED, MoveCore.go(800, 250, 12, t + 100L));
   }

   @Test
   public void pullBacksTurnTheJumpIntoHopsThenAWalk() {
      // every jump refused: direct, then two 150 px hops, then the leg walks
      MoveCore.go(1900, 264, 12, t);
      assertEquals("tele 1900,264", f.calls.get(0));
      for (int n = 0; n < 100 && f.count("walk") == 0; n++) {
         int before = f.teleports;
         t += 100L;
         if (n % 10 == 9) MoveCore.go(1900, 264, 12, t); else MoveCore.tick(t);
         if (f.teleports > before || n == 0) {
            t += 100L;
            f.x = 100; // pulled back (RESET_POINT)
            MoveCore.onReset(t);
            MoveCore.tick(t);
         }
      }

      assertEquals(3, f.teleports);
      assertEquals("tele 250,264", f.calls.get(1));
      assertEquals("tele 250,264", f.calls.get(2));
      for (int i = 1; i < f.teleAt.size(); i++) {
         assertTrue("2 s after a pull-back", f.teleAt.get(i).longValue() - f.teleAt.get(i - 1).longValue() >= 2000L);
      }

      assertTrue("walks after the third pull-back", f.count("walk") >= 1);
      assertTrue(MoveCore.text().endsWith("walk"));
   }

   @Test
   public void aHopThatIsKeptGoesOnHopByHop() {
      MoveCore.go(1000, 264, 12, t);
      t += 100L;
      f.x = 100; // the direct jump refused
      MoveCore.onReset(t);
      MoveCore.tick(t);
      for (int i = 0; i < 80 && MoveCore.go(1000, 264, 12, t) != MoveCore.ARRIVED; i++) {
         t += 100L;
         MoveCore.tick(t);
      }

      assertEquals(MoveCore.ARRIVED, MoveCore.go(1000, 264, 12, t));
      assertEquals(f.calls.toString(), "tele 1000,264", f.calls.get(0));
      assertEquals("tele 250,264", f.calls.get(1));
      assertEquals("tele 400,264", f.calls.get(2));
      assertEquals("tele 1000,264", f.calls.get(f.calls.size() - 1));
      assertEquals(0, f.count("walk"));
   }

   @Test
   public void walkModeNeverTeleportsAndAStuckWalkJumpsClimbsRetriesThenReportsStuck() {
      MoveCore.mode = MoveCore.WALK;
      assertEquals(MoveCore.MOVING, MoveCore.go(1900, 264, 12, t));
      assertEquals("walk 1900,264", f.calls.get(0));
      int r = MoveCore.MOVING;
      for (int i = 1; i <= 80 && r != MoveCore.STUCK; i++) {
         t += 100L;
         f.walking = false; // the stock walk drops its point at the wall: no x progress
         if (i % 10 == 0) {
            r = MoveCore.go(1900, 264, 12, t);
         } else {
            MoveCore.tick(t);
            r = MoveCore.stuck() ? MoveCore.STUCK : MoveCore.MOVING;
         }
      }

      assertEquals(MoveCore.STUCK, r);
      assertEquals(0, f.teleports);
      List<String> rec = new ArrayList<String>();
      for (String c : f.calls) if (!c.equals("walk 1900,264")) rec.add(c);
      assertEquals("jump 1", rec.get(0));
      assertEquals("rise 100,192", rec.get(1));
      assertTrue(rec.get(2), rec.get(2).startsWith("walk 1860,")); // the near side of the exit
      assertTrue(f.calls.indexOf("jump 1") > 0);
   }

   @Test
   public void aStuckWalkInTeleportModeEndsWithAJump() {
      f.noGround = true; // no ground at the exit: the leg walks
      MoveCore.go(1900, 264, 12, t);
      assertEquals(0, f.teleports);
      assertEquals("walk 1900,264", f.calls.get(0));
      f.noGround = false;
      for (int i = 1; i <= 80 && f.teleports == 0; i++) {
         t += 100L;
         f.walking = false;
         if (i % 10 == 0) MoveCore.go(1900, 264, 12, t); else MoveCore.tick(t);
      }

      assertEquals(1, f.teleports);
      assertTrue(f.count("jump") == 1 && f.count("rise") == 1);
      assertEquals("tele 250,264", f.calls.get(f.calls.size() - 1)); // in hops after the walk failed
      assertFalse(MoveCore.stuck());
   }

   /**
    * The low-HP guard's leg (Recover, E9: no jump to a spot that is no attack target): on foot under mapmove 1 and
    * TDLT, and a stuck walk ends STUCK after its recoveries instead of the jump a trip leg makes.
    */
   @Test
   public void aWalkLegNeverTeleportsEvenInTeleportModeOrWhenStuck() {
      assertEquals(MoveCore.TELEPORT, MoveCore.mode);
      assertTrue(f.tdlt);
      assertEquals(MoveCore.MOVING, MoveCore.walk(1900, 264, 12, t));
      assertEquals("walk 1900,264", f.calls.get(0));
      int r = MoveCore.MOVING;
      for (int i = 1; i <= 80 && r != MoveCore.STUCK; i++) {
         t += 100L;
         f.walking = false; // no x progress: a wall
         if (i % 10 == 0) {
            r = MoveCore.walk(1900, 264, 12, t);
         } else {
            MoveCore.tick(t);
            r = MoveCore.stuck() ? MoveCore.STUCK : MoveCore.MOVING;
         }
      }

      assertEquals(MoveCore.STUCK, r);
      assertEquals(0, f.teleports);
      assertTrue(f.count("jump") == 1 && f.count("rise") == 1);
      // the same point asked by a trip (go) is a new leg, which may jump again
      MoveCore.go(1900, 264, 12, t + 100L);
      assertEquals(1, f.teleports);
   }

   @Test
   public void walkingThatProgressesIsNeverStuck() {
      MoveCore.mode = MoveCore.WALK;
      MoveCore.go(1100, 264, 12, t);
      int r = MoveCore.MOVING;
      for (int i = 1; i <= 200 && r != MoveCore.ARRIVED; i++) {
         t += 100L;
         f.x = Math.min(1100, f.x + 10); // 100 px/s, the stock walk
         r = i % 10 == 0 ? MoveCore.go(1100, 264, 12, t) : MoveCore.MOVING;
         MoveCore.tick(t);
      }

      assertEquals(MoveCore.ARRIVED, MoveCore.go(1100, 264, 12, t + 100L));
      assertEquals(0, f.count("jump") + f.count("rise") + f.teleports);
   }

   @Test
   public void aLegNobodyAsksForEndsAndAMapChangeEndsIt() {
      MoveCore.mode = MoveCore.WALK;
      MoveCore.go(1900, 264, 12, t);
      MoveCore.tick(t + MoveCore.LEG_IDLE_MS + 100L);
      assertFalse(MoveCore.active());
      MoveCore.go(1900, 264, 12, t + 6000L);
      f.map = 6;
      MoveCore.tick(t + 6100L);
      assertFalse(MoveCore.active());
   }

   @Test
   public void travelRecoversAfterTwelveSecondsInOneMapAndEveryTwelveAfter() {
      assertFalse(Travel.overdue(11999L, 0L, 0L));
      assertTrue(Travel.overdue(12000L, 0L, 0L));
      assertFalse(Travel.overdue(15000L, 0L, 12000L));
      assertTrue(Travel.overdue(24000L, 0L, 12000L));
   }
}
