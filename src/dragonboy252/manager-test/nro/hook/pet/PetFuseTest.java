package nro.hook.pet;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class PetFuseTest {
   @Test
   public void hợpThểAtMostEvery10sThenBacksOff() {
      assertFalse("fused already", PetKeeper.fuseDue(true, 100000L, 0L, 0));
      assertFalse(PetKeeper.fuseDue(false, 9999L, 0L, 1));
      assertTrue(PetKeeper.fuseDue(false, 10000L, 0L, 1));
      assertFalse("3 unanswered: 2 min", PetKeeper.fuseDue(false, 60000L, 0L, PetKeeper.FUSE_TRIES));
      assertTrue(PetKeeper.fuseDue(false, PetKeeper.FUSE_BACKOFF_MS, 0L, PetKeeper.FUSE_TRIES));
   }

   @Test
   public void onlyOnceTheServerSaidThereIsAPet() {
      assertFalse("no PET_INFO yet this session", PetKeeper.petKnown(-PetInfoSource.EVERY_MS));
      assertTrue(PetKeeper.petKnown(1000L));
   }
}
