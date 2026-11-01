package nro.hook.pet;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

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

   /** The server ignores the request (PET_INFO keeps the old status): 3 tries, 10 s apart, then none. */
   @Test
   public void unconfirmedModeStopsAfterThreeTries() {
      PetKeeper.modeTries = 0;
      long t = 1000000L;
      int sent = 0;
      long[] at = {t, t + 5000L, t + 10000L, t + 20000L, t + 30000L, t + 60000L, t + 600000L};
      for (int i = 0; i < at.length; i++) {
         if (PetKeeper.modeDue(2, 0, at[i])) sent++;
      }

      assertEquals(3, sent);
      assertEquals(3, PetKeeper.modeTries);
      assertFalse(PetKeeper.modeDue(2, 2, t + 700000L)); // PET_INFO confirms
      assertEquals(0, PetKeeper.modeTries);
      assertTrue(PetKeeper.modeDue(1, 2, t + 710000L)); // a new status: tries again
   }

   /** Only PET_INFO (Controller) moves the pet's status: PetKeeper never sets it after sending. */
   @Test
   public void petKeeperNeverSetsThePetStatus() throws IOException {
      String src = new String(Files.readAllBytes(new File("manager/nro/hook/pet/PetKeeper.java").toPath()),
         StandardCharsets.UTF_8);
      assertFalse(src.contains("petStatus = "));
   }
}
