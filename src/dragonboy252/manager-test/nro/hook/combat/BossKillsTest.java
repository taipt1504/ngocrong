package nro.hook.combat;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Lịch sử diệt boss (FEATURES.md 2.13, P2.7): what counts as a death, and the lines the manager reads. */
public class BossKillsTest {
   @Test
   public void hpZeroIsADeathWhereverWeAre() {
      assertTrue(BossKills.died(0L, 1000L, false, false, false, false));
      assertTrue(BossKills.died(0L, 1000L, true, false, true, true));
   }

   @Test
   public void leavingAtFivePercentOrLessInOurZoneIsADeath() {
      assertTrue(BossKills.died(50L, 1000L, true, true, false, false));
      assertFalse(BossKills.died(51L, 1000L, true, true, false, false)); // above 5 %: it left
      assertFalse(BossKills.died(50L, 1000L, false, true, false, false)); // still here: alive
   }

   @Test
   public void ourOwnMoveOrDeathIsNoDeath() {
      assertFalse(BossKills.died(10L, 1000L, true, false, false, false)); // we changed map or zone
      assertFalse(BossKills.died(10L, 1000L, true, true, true, false)); // we died
      assertFalse(BossKills.died(10L, 1000L, true, true, false, true)); // a map change under way
      assertFalse(BossKills.died(10L, 0L, true, true, false, false)); // no full HP known
   }

   @Test
   public void linesCarryTheBossTheMapTheZoneAndTheLastHit() {
      BossKills.clear();
      BossKills.add("Broly|x", 5, 3, 1000L, HitRates.OURS);
      BossKills.add("Cooler", 19, 0, 2000L, HitRates.NOT_OURS);
      BossKills.add("Fide", 80, 1, 3000L, HitRates.UNKNOWN);
      String[] l = BossKills.text().split("\n");
      assertEquals(3, l.length);
      assertTrue(l[0], l[0].endsWith("|1000|Broly/x|5|3|1"));
      assertTrue(l[1], l[1].endsWith("|2000|Cooler|19|0|0"));
      assertTrue(l[2], l[2].endsWith("|3000|Fide|80|1|?"));
      BossKills.clear();
   }

   @Test
   public void aBossGoneWithHpLeftHadItsKillingDropUnseen() {
      assertEquals(HitRates.OURS, BossKills.whose(0L, HitRates.OURS));
      assertEquals(HitRates.NOT_OURS, BossKills.whose(0L, HitRates.NOT_OURS));
      assertEquals(HitRates.UNKNOWN, BossKills.whose(0L, HitRates.UNKNOWN));
      assertEquals("left at 5 %: the last drop seen is not the killing one", HitRates.UNKNOWN,
         BossKills.whose(40L, HitRates.OURS));
   }
}
