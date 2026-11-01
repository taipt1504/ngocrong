package nro.mod.auto;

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
}
