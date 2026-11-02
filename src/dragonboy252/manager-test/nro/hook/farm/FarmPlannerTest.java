package nro.hook.farm;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.Vector;

import org.junit.Test;

public class FarmPlannerTest {
   private static FarmPlanner.MobView mob(int id, int x, long hp) {
      return new FarmPlanner.MobView(id, x, 300, hp, 1000, hp > 0);
   }

   private static Vector list(FarmPlanner.MobView... ms) {
      Vector v = new Vector();
      for (FarmPlanner.MobView m : ms) v.addElement(m);
      return v;
   }

   private static FarmPlanner.Params params() {
      FarmPlanner.Params p = new FarmPlanner.Params();
      p.dx = 40;
      p.speed = 0.1;
      p.cadenceMs = 500;
      p.dmgPerHit = 400;
      return p;
   }

   @Test
   public void standsAtRangeOnTheNearSide() {
      FarmPlanner.MobView m = mob(1, 500, 1000);
      assertEquals(480, FarmPlanner.standPoint(m, 100, 40)[0]);
      assertEquals(520, FarmPlanner.standPoint(m, 900, 40)[0]);
      assertEquals(500 - 180, FarmPlanner.standPoint(m, 100, 200)[0]); // ranged skill stands far back
   }

   @Test
   public void keepsTheCurrentTargetWhileItLives() {
      Vector ms = list(mob(1, 1000, 1000), mob(2, 110, 1000));
      assertEquals(1, FarmPlanner.chooseTarget(ms, 100, 300, 1, params()));
   }

   @Test
   public void prefersTheMobThatKeepsUsInTheCluster() {
      // mob 1 is nearer (stand 140 px away vs 160) but alone on the left; 2, 3, 4 form a cluster on the right
      Vector ms = list(mob(1, 360, 1000), mob(2, 720, 1000), mob(3, 760, 1000), mob(4, 800, 1000));
      assertEquals(2, FarmPlanner.chooseTarget(ms, 520, 300, -1, params()));
      // without the cluster, the nearer one wins
      assertEquals(1, FarmPlanner.chooseTarget(list(mob(1, 360, 1000), mob(2, 720, 1000)), 520, 300, -1, params()));
   }

   @Test
   public void prefersALowHpMobWhenDistancesAreEqual() {
      Vector ms = list(mob(1, 300, 1000), mob(2, 700, 200));
      assertEquals(2, FarmPlanner.chooseTarget(ms, 500, 300, -1, params()));
   }

   @Test
   public void skipsSuperMobsAndMobsOutsideTheRadius() {
      FarmPlanner.MobView sup = mob(1, 110, 1000);
      sup.superMob = true;
      Vector ms = list(sup, mob(2, 2000, 1000), mob(3, 400, 1000));
      FarmPlanner.Params p = params();
      p.radius = 500;
      p.centerX = 100;
      p.centerY = 300;
      assertEquals(3, FarmPlanner.chooseTarget(ms, 100, 300, -1, p));
   }

   @Test
   public void noLiveMobMeansNoTargetAndWaitForTheSoonestRespawn() {
      FarmPlanner.MobView a = mob(1, 100, 0);
      a.respawnAt = 5000;
      FarmPlanner.MobView b = mob(2, 900, 0);
      b.respawnAt = 3000;
      Vector ms = list(a, b);
      assertEquals(-1, FarmPlanner.chooseTarget(ms, 100, 300, -1, params()));
      assertEquals(2, FarmPlanner.nextRespawn(ms, params()).id);
      assertNull(FarmPlanner.nextRespawn(list(mob(3, 1, 0)), params()));
   }

   @Test
   public void lastHitAndKillTime() {
      assertTrue(FarmPlanner.lastHit(300, 400));
      assertFalse(FarmPlanner.lastHit(500, 400));
      assertFalse(FarmPlanner.lastHit(10, -1));
      FarmPlanner.Params p = params();
      assertEquals(3 * 500, FarmPlanner.killMs(mob(1, 0, 1000), p));
      p.dmgPerHit = -1;
      assertEquals(3 * 500, FarmPlanner.killMs(mob(1, 0, 10), p));
   }

   @Test
   public void hpBoundsLimitTheMobsByTheirFullHp() {
      FarmPlanner.Params p = params();
      FarmPlanner.MobView weak = new FarmPlanner.MobView(1, 0, 0, 50L, 100L, true);
      FarmPlanner.MobView strong = new FarmPlanner.MobView(2, 0, 0, 5000L, 10000L, true);
      assertTrue(FarmPlanner.eligible(weak, p));
      p.hpMin = 1000L;
      assertFalse(FarmPlanner.eligible(weak, p));
      assertTrue(FarmPlanner.eligible(strong, p));
      p.hpMin = 0L;
      p.hpMax = 1000L;
      assertTrue(FarmPlanner.eligible(weak, p));
      assertFalse(FarmPlanner.eligible(strong, p));
   }

   @Test
   public void aDamagedTargetIsNeverDroppedForAnotherMob() {
      // our target at 1 HP of 1000 (a fresh mob after the capped first hit), far away; a fresh, near mob beside us
      FarmPlanner.MobView ours = new FarmPlanner.MobView(1, 1500, 300, 1L, 1000L, true);
      FarmPlanner.MobView fresh = mob(2, 110, 1000);
      assertEquals(1, FarmPlanner.chooseTarget(list(fresh, ours), 100, 300, 1, params()));
      ours.alive = false; // dead: the next one
      assertEquals(2, FarmPlanner.chooseTarget(list(fresh, ours), 100, 300, 1, params()));
   }

   private static FarmPlanner.Params kt() {
      FarmPlanner.Params p = params();
      p.kt = true;
      p.teleport = true;
      p.gateCadenceMs = 500L;
      p.oneWayMs = 100L;
      return p;
   }

   @Test
   public void ktLeavesALowMobOthersAreKillingForAFreshOne() {
      FarmPlanner.MobView fresh = mob(1, 300, 1000);
      FarmPlanner.MobView contested = mob(2, 700, 200);
      contested.otherRate = 2.0; // others take 2 HP a ms: dead in ~100 ms, before our hit lands
      // base (bug 6 of the combat audit): the low one, the fewest hits left
      assertEquals(2, FarmPlanner.chooseTarget(list(fresh, contested), 500, 300, -1, params()));
      assertEquals(1, FarmPlanner.chooseTarget(list(fresh, contested), 500, 300, -1, kt()));
   }

   @Test
   public void ktTakesAnUncontestedLastHitAndKeepsTheTarget() {
      FarmPlanner.MobView fresh = mob(1, 300, 1000);
      FarmPlanner.MobView low = mob(2, 700, 200); // nobody else on it: one hit, its drop is ours
      assertEquals(2, FarmPlanner.chooseTarget(list(fresh, low), 500, 300, -1, kt()));
      low.otherRate = 2.0;
      assertEquals("kill through whatever the score", 2, FarmPlanner.chooseTarget(list(fresh, low), 500, 300, 2, kt()));
   }

   @Test
   public void ktUnderTdltIgnoresTheDistance() {
      FarmPlanner.MobView far = mob(1, 3000, 1000);
      FarmPlanner.MobView near = mob(2, 520, 1000);
      FarmPlanner.Params p = kt();
      assertEquals(FarmPlanner.scoreKt(far, 500, 300, p), FarmPlanner.scoreKt(near, 500, 300, p), 1e-12);
      p.teleport = false; // walking: the near one
      assertEquals(2, FarmPlanner.chooseTarget(list(far, near), 500, 300, -1, p));
   }

   @Test
   public void ktAFreshMobAloneNeedsTwoHits() {
      FarmPlanner.Params p = kt();
      p.dmgPerHit = 5000L; // more than its HP: the first hit is capped to hp - 1
      FarmPlanner.MobView fresh = mob(1, 300, 1000);
      double v = FarmPlanner.scoreKt(fresh, 300, 300, p);
      // pay 1000/5000 = 0.2 hit, the last hit 1: over one way 100 + two hits of 500
      assertEquals((0.2 + FarmPlanner.DROP_HITS) / 1100.0, v, 1e-12);
   }

   @Test
   public void theOtherPlayersRateDecays() {
      assertEquals(0.0, FarmPlanner.decay(500.0, 0L, 1000L), 0.0);
      assertEquals(500.0, FarmPlanner.decay(500.0, 1000L, 1000L), 1e-9);
      assertEquals(500.0 * Math.exp(-1.0), FarmPlanner.decay(500.0, 1000L, 1000L + (long)FarmPlanner.TAU_MS), 1e-9);
   }
}
