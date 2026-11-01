package nro.hook.item;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class CapsulePaceTest {
   @Test
   public void viênCapsuleKìBíOpensAtMostOnceEvery300Ms() {
      BuffScheduler.set("itemuse", "380");
      assertTrue(BuffScheduler.capsuleDue(10000));
      assertFalse(BuffScheduler.capsuleDue(10100)); // game frames between: no extra opens
      assertFalse(BuffScheduler.capsuleDue(10299));
      assertTrue(BuffScheduler.capsuleDue(10300));
      assertFalse(BuffScheduler.capsuleDue(10599));
      assertTrue(BuffScheduler.capsuleDue(10600));
   }

   @Test
   public void notOpenedWhenNotChosen() {
      BuffScheduler.set("itemuse", "381:5");
      assertFalse(BuffScheduler.capsuleDue(100000));
      BuffScheduler.set("itemuse", "");
   }
}
