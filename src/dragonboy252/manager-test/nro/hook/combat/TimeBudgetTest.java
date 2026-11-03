package nro.hook.combat;

import static org.junit.Assert.assertEquals;

import java.util.Hashtable;

import org.junit.Test;

/** TimeBudget: each frame's time goes to the bucket named on that frame; the farm's and hunter's states map to buckets. */
public class TimeBudgetTest {
   private static final long T0 = 1000000L;

   @Test
   public void theTimeUntilTheNextStepGoesToTheBucketNamed() {
      TimeBudget b = new TimeBudget();
      b.reset(T0);
      b.step(T0 + 10, TimeBudget.TRAVEL); // before the first bucket: not counted
      b.step(T0 + 50, TimeBudget.ATTACK_READY);
      b.step(T0 + 60, TimeBudget.COOLDOWN_WAIT);
      b.step(T0 + 560, TimeBudget.COOLDOWN_WAIT);
      b.step(T0 + 600, TimeBudget.RESPAWN_WAIT);
      assertEquals(40L, b.ms(TimeBudget.TRAVEL));
      assertEquals(10L, b.ms(TimeBudget.ATTACK_READY));
      assertEquals(540L, b.ms(TimeBudget.COOLDOWN_WAIT));
      assertEquals(0L, b.ms(TimeBudget.RESPAWN_WAIT));
      Hashtable h = new Hashtable();
      b.report(h, "farm");
      assertEquals("540", h.get("farm.t.COOLDOWN_WAIT"));
      assertEquals(TimeBudget.NAMES.length, h.size());
      assertEquals("RESPAWN_WAIT=0,TRAVEL=40,ATTACK_READY=10,COOLDOWN_WAIT=540,PICK=0,ZONE_HOP=0,PREEMPTED=0,STALL=0,"
         + "RECOVER=0",
         b.line());
      b.reset(T0 + 1000);
      b.step(T0 + 1100, TimeBudget.PICK);
      assertEquals(0L, b.ms(TimeBudget.COOLDOWN_WAIT));
      assertEquals(0L, b.ms(TimeBudget.PICK));
   }

   @Test
   public void statesToBuckets() {
      assertEquals(TimeBudget.ATTACK_READY, TimeBudget.of("attack:3"));
      assertEquals(TimeBudget.ATTACK_READY, TimeBudget.of("hit:Bí ma 10/20"));
      assertEquals(TimeBudget.COOLDOWN_WAIT, TimeBudget.of("cd:3"));
      assertEquals(TimeBudget.TRAVEL, TimeBudget.of("tele-wait:3"));
      assertEquals(TimeBudget.TRAVEL, TimeBudget.of("tele:server kéo về"));
      assertEquals(TimeBudget.TRAVEL, TimeBudget.of("climb:3"));
      assertEquals(TimeBudget.TRAVEL, TimeBudget.of("far:3"));
      assertEquals(TimeBudget.TRAVEL, TimeBudget.of("go:5"));
      assertEquals(TimeBudget.PICK, TimeBudget.of("pick:12"));
      assertEquals(TimeBudget.PICK, TimeBudget.of("pick"));
      assertEquals(TimeBudget.ZONE_HOP, TimeBudget.of("zone:đổi khu"));
      assertEquals(TimeBudget.ZONE_HOP, TimeBudget.of("scan:khu 4"));
      assertEquals(TimeBudget.PREEMPTED, TimeBudget.of("trip:stash"));
      assertEquals(TimeBudget.RECOVER, TimeBudget.of("recover"));
      assertEquals(TimeBudget.RECOVER, TimeBudget.of("recover:đi khỏi tầm quái"));
      assertEquals(TimeBudget.RESPAWN_WAIT, TimeBudget.of("wait"));
      assertEquals(TimeBudget.RESPAWN_WAIT, TimeBudget.of("wait:5"));
      assertEquals(TimeBudget.STALL, TimeBudget.of("wait:chết"));
      assertEquals(TimeBudget.STALL, TimeBudget.of("paused:hết KI"));
      assertEquals(TimeBudget.STALL, TimeBudget.of("skill:Đấm"));
      assertEquals(TimeBudget.STALL, TimeBudget.of("dead:3"));
      assertEquals(TimeBudget.STALL, TimeBudget.of(""));
   }
}
