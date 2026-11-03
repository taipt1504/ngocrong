package nro.hook.supply;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/**
 * The low-HP guard (Recover, FEATURES.md 2.6): when it stops the attack owners, where it waits, when it gives the body
 * back. Numbers from run V1 of bench-2026-11-02.md: max HP 302 k, a mob's hit 30 k (median), 60 k (p90).
 */
public class RecoverTest {
   private static final long FULL = 302000L;

   @Test
   public void entersAtOneRecentHitBetweenTenAndTwentyPercent() {
      assertEquals(30200L, Recover.enterHp(FULL, 0L)); // no hit seen: 10 %
      assertEquals(30200L, Recover.enterHp(FULL, 20000L));
      assertEquals(45000L, Recover.enterHp(FULL, 45000L)); // one recent hit
      assertEquals(60400L, Recover.enterHp(FULL, 90000L)); // never above HomeRest's 20 %
      assertTrue(Recover.low(1L, FULL, 0L)); // held at 1 by the server
      assertTrue(Recover.low(30200L, FULL, 0L));
      assertFalse(Recover.low(30201L, FULL, 0L));
      assertTrue(Recover.low(40000L, FULL, 45000L));
      assertFalse(Recover.low(1L, 0L, 0L)); // max HP not known yet
   }

   @Test
   public void startsOnlyWhileAnOwnerFightsLowWithNoBeanAndNothingElseHoldsTheBody() {
      assertTrue(Recover.start(true, true, false, true));
      assertFalse(Recover.start(false, true, false, true)); // no attack owner
      assertFalse(Recover.start(true, false, false, true)); // HP fine
      assertFalse(Recover.start(true, true, true, true)); // a bean to eat now
      assertFalse(Recover.start(true, true, false, false)); // a trip, HomeRest, a zone change, dead, loading
   }

   @Test
   public void aBeanCountsOnlyWhenARuleWouldEatItNow() {
      assertTrue(Recover.beanUsable(true, false, true, Recover.BEAN_CD_MS)); // eatbean, above the reserve
      assertTrue(Recover.beanUsable(false, true, true, Recover.BEAN_CD_MS)); // the stock rule under TDLT
      assertFalse(Recover.beanUsable(false, false, true, Recover.BEAN_CD_MS)); // no TDLT, eatbean off: nobody eats
      assertFalse(Recover.beanUsable(true, false, false, Recover.BEAN_CD_MS)); // bag empty or at the reserve
      assertFalse(Recover.beanUsable(false, true, true, Recover.BEAN_CD_MS - 1L)); // doUseHP's 10 s cooldown
   }

   @Test
   public void givesTheBodyBackAtTheResumeLevelOrWithABean() {
      assertFalse(Recover.done(FULL * 79L / 100L, FULL, false));
      assertTrue(Recover.done(FULL * 80L / 100L, FULL, false));
      assertTrue(Recover.done(1L, FULL, true));
      assertTrue(Recover.abort(false, false)); // Dừng tất cả, the owner stopped
      assertTrue(Recover.abort(true, true)); // dead: the stock way home and Go back
      assertFalse(Recover.abort(true, false));
      assertTrue("resume well above entry: no flapping", Recover.RESUME_PCT > Recover.CAP_PCT * 2);
   }

   @Test
   public void hitsAreHpDropsNotTheServersHeldOne() {
      assertEquals(30000L, Recover.hitOf(100000L, 70000L));
      assertEquals(0L, Recover.hitOf(1L, 1L)); // held at 1
      assertEquals(0L, Recover.hitOf(1L, 0L));
      assertEquals(0L, Recover.hitOf(5000L, 9000L)); // regen, a bean
      assertEquals(0L, Recover.hitOf(-1L, 9000L)); // first frame
      long[] amount = {30000L, 60000L, 25000L, 0L};
      long[] at = {1000L, 50000L, 60000L, 0L};
      assertEquals(30000L, Recover.recentHit(amount, at, 3, 61000L)); // median of 25, 30, 60 k
      assertEquals(60000L, Recover.recentHit(amount, at, 3, 70000L)); // the 1 s one is out of the window: 25, 60 k
      assertEquals(0L, Recover.recentHit(amount, at, 3, 200000L));
      assertEquals(0L, Recover.recentHit(amount, at, 0, 61000L));
   }

   @Test
   public void waitsAtTheNearestSpotClearOfMobsAndSpawnsElseTheFarthest() {
      int[] cx = {100, 300, 700, 900};
      int[] cy = {264, 264, 264, 264};
      // a mob's spawn at 400, one alive at 500: 300 is 100 px off, 700 is 200 px off
      int[] dx = {400, 500};
      int[] dy = {264, 264};
      assertEquals(2, Recover.pick(cx, cy, 4, dx, dy, 2, 450, 264, Recover.SAFE_PX));
      assertEquals(0, Recover.pick(cx, cy, 4, dx, dy, 2, 250, 264, Recover.SAFE_PX)); // 100 is 300 px off, nearer
      // a climb counts double: 100 px up loses to 150 px across
      assertEquals(1, Recover.pick(new int[]{400, 600}, new int[]{164, 264}, 2, new int[]{0}, new int[]{0}, 1, 450, 264, 150));
      // no safe one: the farthest from every danger point (100 and 700 are 50 px off, 300 is 150, 900 is 250)
      assertEquals(3, Recover.pick(cx, cy, 4, new int[]{150, 650}, new int[]{264, 264}, 2, 450, 264, 400));
      assertEquals(-1, Recover.pick(cx, cy, 0, dx, dy, 2, 450, 264, Recover.SAFE_PX));
      assertEquals(Long.MAX_VALUE, Recover.nearest2(1, 1, dx, dy, 0));
      assertTrue("the server's 100 px and a margin", Recover.SAFE_PX > 100);
   }

   /**
    * The server holds HP at 1 while a mob reaches us (V1: 111 hits at HP 1), so a wait where HP never rises would never
    * end: no HP gained for STALL_MS asks for another zone, also after the first one, under a cap.
    */
   @Test
   public void anotherZoneWhenNoSpotIsSafeOrHpStopsRisingUnderACap() {
      assertTrue(Recover.leaveDue(false, false, 0L, true)); // no safe spot: at once
      assertFalse(Recover.leaveDue(true, false, 0L, true)); // a safe spot here
      assertFalse(Recover.leaveDue(false, true, 0L, true)); // the first leave was made: wait for a stall
      assertTrue(Recover.leaveDue(false, true, Recover.STALL_MS, true)); // HP still not rising
      assertTrue(Recover.leaveDue(true, true, Recover.STALL_MS, true)); // "safe" and still hit (a mob not seen)
      assertFalse(Recover.leaveDue(false, false, Recover.STALL_MS, false)); // the cap: only the state tells
      long now = 10000000L;
      long[] at = {now - 1000L, now - 2000L, now - Recover.LEAVE_WINDOW_MS};
      assertTrue(Recover.underCap(at, now));
      at[2] = now - 3000L;
      assertFalse(Recover.underCap(at, now));
      assertEquals(Recover.MAX_LEAVES, at.length);
   }

   /** Source checks: where the guard runs and who gives way to whom. Gradle runs tests from src/dragonboy252. */
   @Test
   public void wiredAfterHomeRestOutsideTheBeanGatesAndHomeRestGoesFirst() throws IOException {
      String bean = read("manager/nro/hook/supply/BeanKeeper.java");
      int home = bean.indexOf("HomeRest.tick(");
      int guard = bean.indexOf("Recover.tick(");
      int gate = bean.indexOf("if (!eat && !harvest && !ask && !donate)");
      assertTrue("after HomeRest", home > 0 && guard > home);
      assertTrue("before the early return: also with no TDLT and eatbean off", gate > guard);
      assertTrue(bean.indexOf("lastUsePotion") > 0); // the bean cooldown
      String rest = read("manager/nro/hook/supply/HomeRest.java");
      assertTrue("HomeRest takes the trip over from the guard", rest.indexOf("Recover.stop()") > 0
         && rest.indexOf("!GoBackTask.tripFree() && !Recover.on()") > 0);
      String guardSrc = read("manager/nro/hook/supply/Recover.java");
      assertTrue("walks only (E9)", guardSrc.indexOf("MoveCore.walk(") > 0 && guardSrc.indexOf("MoveCore.go(") < 0
         && guardSrc.indexOf("teleport") < 0);
      assertTrue("the zone as Tự đổi khu's rank, never -1 (E14)", guardSrc.indexOf("ZoneCore.busiest(ZoneCore.HOP)") > 0
         && guardSrc.indexOf("escape(") < 0 && guardSrc.indexOf("requestChangeZone") < 0);
      String farm = read("manager/nro/hook/farm/FarmEngine.java");
      assertTrue("farm.state recover", farm.indexOf("Recover.WHO) ? nro.hook.supply.Recover.state()") > 0);
      String hunter = read("manager/nro/hook/farm/EventHunter.java");
      assertTrue("the hunter's RECOVER bucket", hunter.indexOf("TimeBudget.RECOVER") > 0);
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }
}
