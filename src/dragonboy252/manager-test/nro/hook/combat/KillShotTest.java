package nro.hook.combat;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Variant ks: the last hit on a shared boss; HitRates, who takes its HP. */
public class KillShotTest {
   @Test
   public void holdsOnlyWhenOthersWouldTakeTheLastHitBeforeOurNextOne() {
      // boss 1500 HP, our hit 1000, others 2 HP/ms, cadence 500, one way 50
      assertTrue("sent now it leaves 500: gone before our next hit", KillShot.hold(1500L, 1000L, 2.0, 500L, 50L, 0L));
      assertFalse("within our damage when it lands: now", KillShot.hold(1080L, 1000L, 2.0, 500L, 50L, 0L));
      assertFalse("plenty of HP: hit now", KillShot.hold(10000L, 1000L, 2.0, 500L, 50L, 0L));
      assertFalse("nobody else: never hold", KillShot.hold(1500L, 1000L, 0.0, 500L, 50L, 0L));
      assertFalse("our damage unknown", KillShot.hold(1500L, -1L, 2.0, 500L, 50L, 0L));
      assertFalse("held one cadence already", KillShot.hold(1500L, 1000L, 2.0, 500L, 50L, 500L));
   }

   @Test
   public void ourDropIsTheOneWithOurExpTheRestIsTheOthers() {
      HitRates r = new HitRates();
      r.target(10000L);
      r.sent(1000L);
      r.observe(9000L, 1050L, -1L); // someone else's 1000
      assertEquals(1000.0 / HitRates.TAU_MS, r.others(1050L), 1e-9);
      r.observe(8600L, 1100L, 1100L); // ours: the own exp in this frame, 100 ms after the send
      assertEquals(400L, r.damage());
      assertEquals(100L, r.rtt());
      assertTrue(r.others(1100L) < 1000.0 / HitRates.TAU_MS);
      r.observe(8600L, 1140L, 1100L); // the same exp again: no second sample
      assertEquals(400L, r.damage());
      r.target(5000L);
      assertEquals(0.0, r.others(1200L), 0.0);
      assertEquals("our damage stays", 400L, r.damage());
   }

   @Test
   public void ourDropBeforeOurExpIsStillOurs() {
      HitRates r = new HitRates();
      r.target(10000L);
      r.sent(1000L);
      r.observe(9600L, 1080L, -1L); // the drop first: booked to the others for now
      assertTrue(r.others(1080L) > 0.0);
      r.observe(9600L, 1110L, 1105L); // our exp a frame later
      assertEquals(400L, r.damage());
      assertEquals(0.0, r.others(1110L), 1e-9);
      // an exp that comes too late leaves the drop with the others
      r.sent(2000L);
      r.observe(9000L, 2050L, 1105L);
      r.observe(9000L, 2300L, 2290L);
      assertEquals(400L, r.damage());
      assertTrue(r.others(2300L) > 0.0);
   }

   @Test
   public void theOwnersHoldOnlyInVariantKs() throws Exception {
      String akb = new String(java.nio.file.Files.readAllBytes(new java.io.File("manager/nro/hook/combat/BossAttack.java").toPath()), "UTF-8");
      String ev = new String(java.nio.file.Files.readAllBytes(new java.io.File("manager/nro/hook/farm/EventHunter.java").toPath()), "UTF-8");
      assertTrue(akb.contains("if (!CombatCore.ready(s, now) || holdForLastHit(c, s, now))"));
      assertTrue(akb.contains("CombatCore.has(\"ks\")"));
      assertTrue(ev.contains("if (ready && CombatCore.has(\"ks\"))"));
   }
}
