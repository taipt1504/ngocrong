package nro.hook.combat;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/**
 * Tự đánh (ak, FEATURES.md X3): it only re-arms the stock auto-fire on the player's own target and never clears the
 * target another feature locked (akb's KeepTarget). Gradle runs tests from src/dragonboy252.
 */
public class TargetKeeperTest {
   @Test
   public void akNeverTouchesTheLockedTarget() throws IOException {
      String src = new String(Files.readAllBytes(new File("manager/nro/hook/combat/TargetKeeper.java").toPath()),
         StandardCharsets.UTF_8);
      assertFalse(src.contains("KeepTarget.target"));
   }

   @Test
   public void akIsTheOnlyKeyAndSwitchesCleanly() {
      assertEquals(1, TargetKeeper.KEYS.length);
      assertEquals("ok", TargetKeeper.set("ak", "1"));
      assertEquals("1", TargetKeeper.get("ak"));
      assertEquals("ok", TargetKeeper.set("ak", "0"));
      assertEquals("0", TargetKeeper.get("ak"));
   }
}
