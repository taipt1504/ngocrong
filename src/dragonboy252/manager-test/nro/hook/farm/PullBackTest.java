package nro.hook.farm;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.Test;

/** E9 for Tàn sát's jumps (combat audit bug 1), as akb and the event hunter: back off 2 s, give up after 3. */
public class PullBackTest {
   @Test
   public void noJumpWhileResetAndForTwoSecondsAfter() {
      PullBack p = new PullBack();
      assertTrue(p.mayJump(1000L, false));
      assertFalse("statusMe 16: flying back", p.mayJump(1000L, true));
      assertFalse(p.mayJump(1000L + PullBack.BACKOFF_MS - 1L, false));
      assertTrue(p.mayJump(1000L + PullBack.BACKOFF_MS, false));
      p.reset(5000L); // RESET_POINT
      assertFalse(p.mayJump(6999L, false));
      assertTrue(p.mayJump(7000L, false));
   }

   @Test
   public void theThirdRefusedJumpToATargetGivesItUp() {
      PullBack p = new PullBack();
      p.jumped(7);
      assertEquals(PullBack.NONE, p.reset(1000L));
      p.jumped(7);
      assertEquals(PullBack.NONE, p.reset(4000L));
      p.jumped(7);
      assertEquals(7, p.reset(7000L));
      assertEquals("given up: the count starts over", PullBack.NONE, p.reset(9000L));
   }

   @Test
   public void aHitThatLandsOrAnotherTargetStartsTheCountOver() {
      PullBack p = new PullBack();
      p.jumped(7);
      p.reset(1000L);
      p.reset(4000L);
      p.held(7); // our hit took HP: the server keeps us there
      assertEquals(PullBack.NONE, p.reset(7000L));
      p.jumped(8);
      assertEquals(PullBack.NONE, p.reset(10000L));
      assertEquals(PullBack.NONE, p.reset(13000L));
      assertEquals(8, p.reset(16000L));
      assertEquals("no jump since: nobody to blame", PullBack.NONE, p.reset(19000L));
   }

   @Test
   public void everyFarmTeleportGoesThroughTheBackOff() throws IOException {
      String src = new String(Files.readAllBytes(new File("manager/nro/hook/farm/FarmEngine.java").toPath()),
         StandardCharsets.UTF_8);
      Matcher m = Pattern.compile("teleportTo\\(").matcher(src);
      int n = 0;
      while (m.find()) n++;
      // the definition, teleportToward (MoveCore, akb: their own back-off) and jump, nothing else
      assertEquals(3, n);
      assertTrue(src.contains("pull.mayJump(now, me.statusMe == ST_RESET)"));
   }

   @Test
   public void killThroughGuardsInTheEngine() throws IOException {
      String src = new String(Files.readAllBytes(new File("manager/nro/hook/farm/FarmEngine.java").toPath()),
         StandardCharsets.UTF_8);
      assertTrue("the stock focus only without a live target", src.contains("if (!held && me.mobFocus != null"));
      assertTrue("a pick yields to the held target", src.contains("pickUp(me, now, true, held || spawnedSince("));
      assertTrue("a bucket hop waits for it", src.contains("ZoneHop.tick(now, hopZone || boss != null, boss, held)"));
      int pre = src.indexOf("public void onPreempt(String by) {");
      String preempt = src.substring(pre, src.indexOf("}", pre));
      assertFalse("a preemption keeps the target", preempt.contains("targetId = -1"));
   }
}
