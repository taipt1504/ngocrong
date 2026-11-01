package nro.hook.item;

import static org.junit.Assert.assertFalse;

import org.junit.Test;

public class DropQueueTest {
   @Test
   public void aPromptNotForOurOwnDropShowsAsUsual() {
      DropQueue.set("drop", "0");
      assertFalse(DropQueue.takePrompt(1, 1, 3)); // off
      DropQueue.set("drop", "1");
      assertFalse(DropQueue.takePrompt(1, 1, 3)); // on, but no drop of ours waiting: the player's own drop
   }
}
