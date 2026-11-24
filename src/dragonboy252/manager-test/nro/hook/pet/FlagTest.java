package nro.hook.pet;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/** flagoff / flagon (FEATURES.md X25): only an attack on us counts (-11, -60), not any HP loss. */
public class FlagTest {
   @Test
   public void downOnAnAttackUpAfterTheQuietMinutes() {
      PetKeeper.set("flagoff", "1");
      PetKeeper.set("flagon", "1");
      PetKeeper.set("flagonms", "600000");
      long t = 100000000L;
      PetKeeper.holdFlag((byte)0, 0L);
      PetKeeper.hurt(t - 60L * 60000L);
      assertEquals(PetKeeper.FLAG_NONE, PetKeeper.flagAction(8, t)); // HP went down without an attack: nothing
      PetKeeper.hurt(t);
      assertEquals(PetKeeper.FLAG_DOWN, PetKeeper.flagAction(8, t + 100L));
      PetKeeper.holdFlag((byte)8, t + 100L);
      assertEquals(PetKeeper.FLAG_NONE, PetKeeper.flagAction(0, t + 2000L)); // one flag packet per 3 s
      assertEquals(PetKeeper.FLAG_NONE, PetKeeper.flagAction(0, t + 10L * 60000L - 1L));
      assertEquals(PetKeeper.FLAG_UP, PetKeeper.flagAction(0, t + 10L * 60000L));
      PetKeeper.set("flagoff", "0");
      PetKeeper.set("flagon", "0");
   }

   @Test
   public void raisesTheBlackFlagWhenNoneWasTakenDownAsDp() {
      PetKeeper.set("flagon", "1");
      PetKeeper.set("flagonms", "300000");
      long t = 100000000L;
      PetKeeper.holdFlag((byte)0, 0L);
      PetKeeper.hurt(t - 300000L);
      assertEquals(PetKeeper.FLAG_UP, PetKeeper.flagAction(0, t)); // 5 min quiet, no flag: up (BLACK_FLAG)
      assertEquals(8, PetKeeper.BLACK_FLAG);
      PetKeeper.set("flagon", "0");
   }

   @Test
   public void noHpComparisonLeft() throws IOException {
      String src = new String(Files.readAllBytes(new File("manager/nro/hook/pet/PetKeeper.java").toPath()), StandardCharsets.UTF_8);
      assertEquals(-1, src.indexOf("lastHp"));
      assertEquals(true, src.indexOf("Cmd.NPC_ATTACK_ME") > 0 && src.indexOf("Cmd.PLAYER_ATTACK_PLAYER") > 0
         && src.indexOf("Cmd.NPC_ATTACK_PLAYER") > 0);
   }
}
