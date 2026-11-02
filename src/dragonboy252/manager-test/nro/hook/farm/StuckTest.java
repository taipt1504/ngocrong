package nro.hook.farm;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import nro.model.Char;
import nro.model.Mob;
import nro.model.Skill;
import org.junit.Test;

/** Variant st: a walk without TDLT that gets no closer: jump, the other side, give up. */
public class StuckTest {
   private static final long FRAME = 40L;

   /** Steps every frame from t0 to t1 (inclusive of t0, exclusive of t1) at dist; the first action seen, or NONE. */
   private static int walk(Stuck s, int target, int dist, boolean engaged, long t0, long t1) {
      for (long t = t0; t < t1; t += FRAME) {
         int a = s.step(target, dist, engaged, t);
         if (a != Stuck.NONE) return a;
      }

      return Stuck.NONE;
   }

   @Test
   public void noProgressForOneAndAHalfSecondsStepsUp() {
      Stuck s = new Stuck();
      assertEquals(Stuck.NONE, walk(s, 7, 400, false, 0L, 1480L));
      assertEquals(Stuck.NONE, s.step(7, 395, false, 1480L)); // 5 px: no progress
      assertEquals(Stuck.JUMP, s.step(7, 395, false, 1500L));
      assertEquals(Stuck.NONE, walk(s, 7, 395, false, 1540L, 3000L));
      assertEquals(Stuck.OTHER_SIDE, s.step(7, 395, false, 3000L));
      assertEquals(Stuck.NONE, walk(s, 7, 395, false, 3040L, 4500L));
      assertEquals(Stuck.GIVE_UP, s.step(7, 395, false, 4500L));
      assertEquals("once given up, nothing more", Stuck.NONE, walk(s, 7, 395, false, 4540L, 9000L));
   }

   @Test
   public void progressOrANewTargetStartsOver() {
      Stuck s = new Stuck();
      s.step(7, 400, false, 0L);
      assertEquals(Stuck.NONE, walk(s, 7, 400, false, 40L, 1400L));
      assertEquals(Stuck.NONE, s.step(7, 380, false, 1400L)); // 20 px closer
      assertEquals(Stuck.NONE, walk(s, 7, 380, false, 1440L, 2900L));
      assertEquals(Stuck.JUMP, s.step(7, 380, false, 2900L));
      assertEquals(Stuck.NONE, s.step(8, 380, false, 2940L)); // another mob
      assertEquals(Stuck.NONE, walk(s, 8, 380, false, 2980L, 4440L));
      assertEquals(Stuck.JUMP, s.step(8, 380, false, 4440L));
      s.clear();
      assertEquals(Stuck.NONE, s.step(8, 380, false, 4480L));
   }

   /** N1: the stock fire stands 29 px from a 100 HP mob and hits it every 0.5-0.7 s; that was taken for a wall. */
   @Test
   public void standingAndHittingIsNeverStuck() {
      Stuck s = new Stuck();
      for (long t = 0L; t < 20000L; t += FRAME) {
         boolean fired = t % 600L < FRAME; // a cast every 600 ms: the caller says engaged for a while after each
         assertEquals("t=" + t, Stuck.NONE, s.step(3, 29, fired || t % 600L < 3 * FRAME, t));
      }
   }

   @Test
   public void aCooldownGapWhileEngagedIsNoStuck() {
      Stuck s = new Stuck();
      // engaged (a fire within the caller's window) all along, then the walk resumes without progress
      assertEquals(Stuck.NONE, walk(s, 3, 50, true, 0L, 3000L));
      assertEquals(Stuck.NONE, walk(s, 3, 50, false, 3000L, 4480L));
      assertEquals("no fire and no progress for 1.5 s after it", Stuck.JUMP, s.step(3, 50, false, 4500L));
   }

   /** N1: the walk's last step was before the mob died; it came back and the old clock fired at once. */
   @Test
   public void aWalkNotSteppedForAWhileStartsOver() {
      Stuck s = new Stuck();
      assertEquals(Stuck.NONE, walk(s, 3, 29, false, 0L, 1000L));
      // picks in between: no step for longer than IDLE_MS; back on it at the same distance
      long back = 960L + Stuck.IDLE_MS + 1L;
      assertEquals(Stuck.NONE, s.step(3, 29, false, back));
      assertEquals(Stuck.NONE, walk(s, 3, 29, false, back + 40L, back + 1480L));
      assertEquals(Stuck.JUMP, s.step(3, 29, false, back + 1500L));
   }

   /** A real wall: the climb after a JUMP steps nothing for up to 3 s (FarmEngine.CLIMB_MS); the ladder goes on. */
   @Test
   public void aClimbBetweenStepsDoesNotRestartTheLadder() {
      Stuck s = new Stuck();
      assertEquals(Stuck.NONE, walk(s, 7, 300, false, 0L, 1500L));
      assertEquals(Stuck.JUMP, s.step(7, 300, false, 1500L));
      // climbing: no step for 700 ms, then the walk goes on, still no closer
      assertEquals(Stuck.NONE, walk(s, 7, 300, false, 2200L, 3000L));
      assertEquals(Stuck.OTHER_SIDE, s.step(7, 300, false, 3000L));
      // the go-around: no step until the next one is due, still no closer
      assertEquals(Stuck.NONE, s.step(7, 300, false, 4499L));
      assertEquals(Stuck.GIVE_UP, s.step(7, 300, false, 4500L));
   }

   /** N1, skill 4 (dx 42): the stock fire casts from 26-48 px; inReach (dx - 20 = 24) said out of reach. */
   @Test
   public void theStockFireReachIsTheSkillBox() {
      Char me = new Char();
      Skill s = new Skill();
      s.dx = 42;
      s.dy = 40;
      me.myskill = s;
      me.cx = 100;
      me.cy = 360;
      Mob m = new Mob();
      m.x = 129;
      m.y = 360;
      assertTrue("29 px: where the stock fire stands and casts", FarmEngine.stockReach(me, m));
      m.x = 143;
      assertFalse("43 px: the stock walk goes on", FarmEngine.stockReach(me, m));
      m.x = 129;
      m.y = 410;
      assertFalse(FarmEngine.stockReach(me, m));
      me.myskill = null;
      m.y = 360;
      assertFalse(FarmEngine.stockReach(me, m));
   }
}
