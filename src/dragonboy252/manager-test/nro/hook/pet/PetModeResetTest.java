package nro.hook.pet;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** FEATURES.md X23: the pet state's three tries start over when the group is applied again. */
public class PetModeResetTest {
   @Test
   public void triesStartOverWhenApplied() {
      String[] keys = {"petmode", "petgoal", "petgoalmode"};
      String[] values = {"1", "0", "3"};
      for (int i = 0; i < keys.length; i++) {
         PetKeeper.modeTries = 3;
         PetKeeper.set(keys[i], values[i]);
         assertEquals(keys[i], 0, PetKeeper.modeTries);
      }
   }
}
