package nro.hook.ui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/** The new HUD's arithmetic (docs/design/client-ui.md 3.2): number text, layout, the KI check, toast motion. */
public class HudTest {
   private static final int[][] SCREENS = {{320, 240}, {480, 320}, {640, 360}, {800, 480}, {1280, 720}, {377, 291}};
   private static final int[] LH = {12, 13, 14};
   private static final String[] HUD_FILES = {"Hud", "HudData", "HudIcons", "HudMinimap", "HudSkillRing", "HudTarget", "HudTopBar", "Toasts",
      "UiFormat", "UiStrings"};

   @Test
   public void amountsAreShortWithOneDecimalBelowAHundredOfTheUnit() {
      assertEquals("0", UiFormat.compact(0L));
      assertEquals("999", UiFormat.compact(999L));
      assertEquals("1K", UiFormat.compact(1000L));
      assertEquals("1,2K", UiFormat.compact(1250L));
      assertEquals("45,3K", UiFormat.compact(45399L));
      assertEquals("820K", UiFormat.compact(820500L));
      assertEquals("1,2Tr", UiFormat.compact(1200000L));
      assertEquals("1,5Tr", UiFormat.compact(1599999L));
      assertEquals("150Tr", UiFormat.compact(150000000L));
      assertEquals("1,2Tỷ", UiFormat.compact(1234567890L));
      assertEquals("1234Tỷ", UiFormat.compact(1234000000000L));
      assertEquals("-1,2K", UiFormat.compact(-1200L));
   }

   @Test
   public void theLevelPercentHasTwoDecimals() {
      assertEquals("45,32%", UiFormat.percent2(4532L));
      assertEquals("0,05%", UiFormat.percent2(5L));
      assertEquals("100,00%", UiFormat.percent2(10000L));
      assertEquals("0,00%", UiFormat.percent2(-3L));
   }

   @Test
   public void buffTimesAndSeconds() {
      assertEquals("45s", UiFormat.clock(45));
      assertEquals("1:00", UiFormat.clock(60));
      assertEquals("3:12", UiFormat.clock(192));
      assertEquals("12:00", UiFormat.clock(720));
      assertEquals("0s", UiFormat.clock(-1));
      assertEquals(0, UiFormat.ceilSecs(0L));
      assertEquals(1, UiFormat.ceilSecs(1L));
      assertEquals(5, UiFormat.ceilSecs(4001L));
      assertEquals(5, UiFormat.ceilSecs(5000L));
      assertTrue("cached", UiFormat.small(7) == UiFormat.small(7));
      assertEquals(0, UiFormat.fill(5L, 0L, 100));
      assertEquals(50, UiFormat.fill(5L, 10L, 100));
      assertEquals(100, UiFormat.fill(50L, 10L, 100));
   }

   @Test
   public void theKiCheckIsTheStockOne() {
      assertTrue(HudSkillRing.noKi(0, 100L, 99L, 1000L));
      assertFalse(HudSkillRing.noKi(0, 100L, 100L, 1000L));
      assertTrue(HudSkillRing.noKi(1, 10L, 99L, 1000L)); // 10 % of 1000
      assertFalse(HudSkillRing.noKi(1, 10L, 100L, 1000L));
      assertTrue(HudSkillRing.noKi(2, 500L, 0L, 1000L));
      assertFalse(HudSkillRing.noKi(2, 500L, 1L, 1000L));
   }

   @Test
   public void toastsSlideInAndOutAndKeepThree() {
      assertEquals(8, Toasts.offset(0L));
      assertEquals(0, Toasts.offset(150L));
      assertEquals(0, Toasts.offset(2800L));
      assertEquals(-8, Toasts.offset(3000L));
      Toasts.clear();
      for (int i = 0; i < 5; i++) {
         Toasts.add("t" + i, UiTheme.OK, 1000L + i);
      }

      assertEquals(Toasts.MAX, Toasts.count());
      Toasts.expire(1000L + Toasts.SHOW_MS + 3L);
      assertEquals(1, Toasts.count()); // only the one added at 1004 is left
      Toasts.clear();
   }

   @Test
   public void theMinimapKeepsTheMapAspect() {
      int[] s = HudMinimap.fit(100, 20, 96, 64);
      assertEquals(96, s[0]);
      assertEquals(19, s[1]);
      s = HudMinimap.fit(20, 40, 96, 64);
      assertEquals(32, s[0]);
      assertEquals(64, s[1]);
   }

   /** No HUD block over a stock touch area (the bar over the character frame it replaces), none over another. */
   @Test
   public void theHudKeepsOutOfTheTouchAreasAndOutOfItsOwnWay() {
      for (int[] sc : SCREENS) {
         for (int lh : LH) {
            int w = sc[0];
            int h = sc[1];
            int[][] l = UiLayout.hud(w, h, lh);
            String at = w + "x" + h + " lh" + lh;
            int[] strip = UiLayout.topRight(w, h, 2000, 2000, l[UiLayout.HUD_STRIP][0], l[UiLayout.HUD_STRIP][1]);
            int[][] blocks = {l[UiLayout.HUD_BAR], l[UiLayout.HUD_MINI], l[UiLayout.HUD_ZONE], l[UiLayout.HUD_BUFFS], l[UiLayout.HUD_TARGET],
               l[UiLayout.HUD_TOASTS], strip, UiLayout.debugLine(w, h, 48, 15)};
            String[] names = {"bar", "minimap", "zone", "buffs", "target", "toasts", "strip", "fps"};
            int[][] touch = UiLayout.touchAreas(w, h);
            for (int i = 0; i < blocks.length; i++) {
               int[] b = blocks[i];
               assertTrue(at + " " + names[i] + " inside the screen", b[0] >= 0 && b[1] >= 0 && b[0] + b[2] <= w && b[1] + b[3] <= h);
               if (b[2] <= 0 || b[3] <= 0) {
                  continue;
               }

               for (int t = 0; t < touch.length; t++) {
                  if (i == 0 && t == 0) {
                     continue; // the bar is drawn where the stock frame was, over its touch area, as stock
                  }

                  assertFalse(at + " " + names[i] + " over touch area " + t, UiLayout.overlaps(b, touch[t]));
               }

               for (int j = i + 1; j < blocks.length; j++) {
                  int[] c = blocks[j];
                  if (c[2] > 0 && c[3] > 0) {
                     assertFalse(at + " " + names[i] + " over " + names[j], UiLayout.overlaps(b, c));
                  }
               }
            }

            assertTrue(at + " bar above the menu button", l[UiLayout.HUD_BAR][3] <= 50);
            assertTrue(at + " one buff row at least", l[UiLayout.HUD_BUFFS][3] >= UiLayout.buffCellH(lh));
            assertTrue(at + " one toast at least", l[UiLayout.HUD_TOASTS][3] >= UiLayout.toastLine(lh));
         }
      }
   }

   @Test
   public void theStockLayoutStaysWhenTheHudIsOff() {
      for (int[] sc : SCREENS) {
         int[] a = UiLayout.topRight(sc[0], sc[1], 100, 50);
         int[] b = UiLayout.topRight(sc[0], sc[1], 100, 50, UiLayout.TOP_RESERVED, UiLayout.LEFT_RESERVED);
         for (int i = 0; i < 4; i++) {
            assertEquals(a[i], b[i]);
         }
      }
   }

   /** The HUD only shows: no HUD class sends anything (R2). Gradle runs tests from src/dragonboy252. */
   @Test
   public void noHudClassSendsAnything() throws IOException {
      for (String f : HUD_FILES) {
         String src = new String(Files.readAllBytes(new File("manager/nro/hook/ui/" + f + ".java").toPath()), StandardCharsets.UTF_8);
         assertFalse(f + " uses Service", src.contains("Service.") || src.contains("nro.net"));
         assertFalse(f + " opens the zone list", src.contains(".openUIZone(") || src.contains(".petInfo("));
      }
   }
}
