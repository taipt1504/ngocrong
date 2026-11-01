package nro.mod.auto;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class AutoChatTest {
   @Test
   public void nextLineWaitsTheChatDelayOfRealTime() {
      AutoChat.isEnabled = true;
      AutoChat.isWaiting = false;
      assertTrue(AutoChat.isDue(1000));
      AutoChat.startDelay(1000, 6000); // a line went out
      assertFalse(AutoChat.isDue(1100));
      assertFalse(AutoChat.isDue(6999));
      assertTrue(AutoChat.isDue(7000));
      AutoChat.isEnabled = false;
      assertFalse(AutoChat.isDue(20000));
   }

   @Test
   public void theGapNeverGoesUnderTheChannelFloor() {
      assertEquals(5000, AutoChat.delay(0, 1000)); // map chat
      assertEquals(6000, AutoChat.delay(0, 6000));
      assertEquals(30000, AutoChat.delay(1, 6000)); // world chat
      assertEquals(45000, AutoChat.delay(1, 45000));
   }

   @Test
   public void worldChatGoesThroughTheStockWorldChannel() throws java.io.IOException {
      String src = new String(java.nio.file.Files.readAllBytes(new java.io.File("java/nro/mod/auto/AutoChat.java").toPath()),
         java.nio.charset.StandardCharsets.UTF_8);
      assertTrue(src.contains("Service.gI().chatGlobal("));
   }

   @Test
   public void bossNoticeMinutesWrapAtAnHour() {
      assertEquals("1:1:40s", BossNotify.formatElapsed(3700000L));
      assertEquals("1:1:0", BossNotify.formatElapsed(3660000L));
      assertEquals("59:59s", BossNotify.formatElapsed(3599000L));
   }
}
