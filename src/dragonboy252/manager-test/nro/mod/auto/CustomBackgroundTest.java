package nro.mod.auto;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** Ảnh nền from a folder (MOD DP 250): the images rotate each 60 s; only image files count. */
public class CustomBackgroundTest {
   @Test
   public void backgroundFolderRotatesEveryMinute() {
      assertEquals(0, CustomBackground.at(59999L, 3));
      assertEquals(1, CustomBackground.at(60000L, 3));
      assertEquals(0, CustomBackground.at(180000L, 3));
      assertEquals(true, CustomBackground.isImage("a.PNG"));
      assertEquals(false, CustomBackground.isImage("a.txt"));
   }
}
