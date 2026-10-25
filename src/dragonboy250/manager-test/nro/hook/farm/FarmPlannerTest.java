package nro.hook.farm;

import static org.junit.Assert.assertArrayEquals;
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
   public void avoidsContestedMobsUnlessNothingElseIsLeft() {
      FarmPlanner.MobView c = mob(1, 110, 1000);
      c.contested = true;
      assertEquals(2, FarmPlanner.chooseTarget(list(c, mob(2, 900, 1000)), 100, 300, -1, params()));
      assertEquals(1, FarmPlanner.chooseTarget(list(c), 100, 300, -1, params()));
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
   public void surviveSkipsMobsOthersKillBeforeOurHitLands() {
      FarmPlanner.Params p = params();
      p.survive = true;
      p.teleport = true;
      p.landLeadMs = 600L;
      FarmPlanner.MobView dying = mob(1, 10, 1000);
      dying.lifeMs = 300L; // others finish it in 0.3 s
      FarmPlanner.MobView fresh = mob(2, 400, 1000);
      assertEquals(2, FarmPlanner.chooseTarget(list(dying, fresh), 0, 300, -1, p));
      assertEquals(1, FarmPlanner.chooseTarget(list(dying, fresh), 0, 300, 1, p)); // the current target is kept
      dying.lifeMs = 5000L;
      assertEquals(1, FarmPlanner.chooseTarget(list(dying, fresh), 0, 300, -1, p));
      p.survive = false;
      dying.lifeMs = 300L;
      assertEquals(1, FarmPlanner.chooseTarget(list(dying, fresh), 0, 300, -1, p));
   }

   @Test
   public void surviveStillAttacksWhenEveryLiveMobIsAboutToDie() {
      FarmPlanner.Params p = params();
      p.survive = true;
      p.teleport = true;
      p.landLeadMs = 600L;
      FarmPlanner.MobView a = mob(1, 10, 1000);
      a.lifeMs = 100L;
      FarmPlanner.MobView b = mob(2, 400, 1000);
      b.lifeMs = 300L;
      assertEquals(2, FarmPlanner.chooseTarget(list(a, b), 0, 300, -1, p)); // the one that lives longest
   }

   @Test
   public void tagModeMovesOnAfterOneLandedHit() {
      FarmPlanner.Params p = params();
      p.tagMode = true;
      FarmPlanner.MobView hit = mob(1, 10, 1000);
      hit.tagged = true;
      FarmPlanner.MobView fresh = mob(2, 400, 1000);
      assertEquals(2, FarmPlanner.chooseTarget(list(hit, fresh), 0, 300, 1, p));
      fresh.tagged = true;
      assertEquals(1, FarmPlanner.chooseTarget(list(hit, fresh), 0, 300, 1, p)); // nothing new: finish the current one
   }

   @Test
   public void restsFarthestFromEveryMob() {
      Vector mobs = new Vector();
      mobs.addElement(new FarmPlanner.MobView(1, 100, 300, 0L, 100L, false));
      mobs.addElement(new FarmPlanner.MobView(2, 400, 300, 50L, 100L, true));
      int[][] cand = {{250, 300}, {700, 300}, {-50, 300}};
      assertArrayEquals(new int[] {700, 300}, FarmPlanner.restPoint(mobs, cand));
      assertNull(FarmPlanner.restPoint(mobs, new int[0][]));
   }

   @Test
   public void underTeleportTheHitThatPaysMostWins() {
      FarmPlanner.Params p = params();
      p.teleport = true;
      p.tagMode = true;
      p.payHp = 500;
      FarmPlanner.MobView left = mob(1, 10, 100); // what others left: pays a fifth
      FarmPlanner.MobView fresh = mob(2, 900, 1000);
      assertEquals(2, FarmPlanner.chooseTarget(list(left, fresh), 0, 300, -1, p));
      // all tagged: not "finish the current one" but the one still paying in full
      left.tagged = true;
      fresh.tagged = true;
      assertEquals(2, FarmPlanner.chooseTarget(list(left, fresh), 0, 300, 1, p));
      // both pay in full: keep the current one, then the nearest
      FarmPlanner.MobView near = mob(3, 50, 600);
      near.tagged = true;
      assertEquals(2, FarmPlanner.chooseTarget(list(near, fresh), 0, 300, 2, p));
      assertEquals(3, FarmPlanner.chooseTarget(list(near, fresh), 0, 300, -1, p));
   }

   @Test
   public void payHpFromCappedExp() {
      // s87-like: hits of 150-260 k pay 48 k, small hits pay about 0.3 per HP, one 5x bonus hit
      long[] dmg = {263000, 250000, 200000, 160000, 263000, 20000, 60000, 30000, 40000, 50000, 263000};
      long[] exp = {48000, 47000, 48000, 46000, 240000, 6000, 18000, 9000, 12000, 15000, 48000};
      long t = FarmPlanner.payHp(dmg, exp, dmg.length);
      assertTrue(t > 140000 && t < 170000);
      assertEquals(-1, FarmPlanner.payHp(dmg, exp, 4));
   }
}
