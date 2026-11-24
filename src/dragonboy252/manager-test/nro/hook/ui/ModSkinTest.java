package nro.hook.ui;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** Mod Skin (MOD DP 250): a chosen part replaces the real one, -1 keeps it; the background folder rotates each 60 s. */
public class ModSkinTest {
   @Test
   public void chosenPartOrTheRealOne() {
      assertEquals(12, ModSkin.part(12, 5));
      assertEquals(5, ModSkin.part(-1, 5));
      assertEquals(0, ModSkin.part(0, 5));
   }

   @Test
   public void keysRoundTrip() {
      ModSkin.set("petskinbody", "33");
      assertEquals("33", ModSkin.get("petskinbody"));
      assertEquals("-1", ModSkin.get("skinbody"));
      ModSkin.set("petskinbody", "-1");
   }
}
