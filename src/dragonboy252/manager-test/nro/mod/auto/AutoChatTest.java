package nro.mod.auto;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Auto chat as MOD DP 250: map and world channels at once, each its own lines and delay. */
public class AutoChatTest {
   @Test
   public void aChannelIsDueOnceItsDelayPassed() {
      AutoChat.Channel c = new AutoChat.Channel(0, 6000);
      assertFalse("off", c.isDue(1000));
      c.isEnabled = true;
      assertFalse("no lines", c.isDue(1000));
      c.content = "a;b";
      assertTrue(c.isDue(1000));
      c.nextAt = 7000;
      assertFalse(c.isDue(6999));
      assertTrue(c.isDue(7000));
   }

   @Test
   public void linesGoOutInTurn() {
      AutoChat.Channel c = new AutoChat.Channel(1, 60000);
      c.content = "a;b";
      assertEquals("a", c.next());
      assertEquals("b", c.next());
      assertEquals("a", c.next());
   }

   @Test
   public void mapChatFloorFiveSecondsWorldChatAsChosen() {
      assertEquals(5000, AutoChat.delay(0, 1000));
      assertEquals(6000, AutoChat.delay(0, 6000));
      assertEquals(6000, AutoChat.delay(1, 6000)); // DP: no 30 s floor
      assertEquals(1000, AutoChat.delay(1, 10));
   }

   @Test
   public void worldChatGoesThroughTheStockWorldChannelOrTheLoa() throws java.io.IOException {
      String src = new String(java.nio.file.Files.readAllBytes(new java.io.File("java/nro/mod/auto/AutoChat.java").toPath()),
         java.nio.charset.StandardCharsets.UTF_8);
      assertTrue(src.contains("Service.gI().chatGlobal("));
      assertTrue(src.contains("findBagIndexByTemplateId((short)LOA)"));
   }

   @Test
   public void bossNoticeMinutesWrapAtAnHour() {
      assertEquals("1:1:40s", BossNotify.formatElapsed(3700000L));
      assertEquals("1:1:0", BossNotify.formatElapsed(3660000L));
      assertEquals("59:59s", BossNotify.formatElapsed(3599000L));
   }
}
