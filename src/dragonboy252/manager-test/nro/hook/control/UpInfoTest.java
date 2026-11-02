package nro.hook.control;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/** view5 (FEATURES.md X29): switching it does not reset the gains; xdh keeps bgcolor (X28). */
public class UpInfoTest {
   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }

   @Test
   public void view5NeverResetsFarmStats() throws IOException {
      assertEquals(-1, read("manager/nro/hook/control/ModFlags.java").indexOf("FarmStats.reset"));
   }

   @Test
   public void reducedGraphicsPaintTheChosenBackgroundColour() throws IOException {
      String s = read("java/nro/GameCanvas.java");
      int xdh = s.indexOf("} else if (ReduceGraphics.enabled) {");
      int custom = s.indexOf("ReduceGraphics.paintCustomBackground(graphics)", xdh);
      int grey = s.indexOf("graphics.setColor(6316128);", xdh);
      assertEquals(true, xdh > 0 && custom > xdh && grey > custom);
   }
}
