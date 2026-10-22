package nro.ui;

import nro.GameCanvas;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.util.mResources;

public final class InfoDlg {
   public static String title;
   public static boolean isLock;
   public static boolean isShow;
   public static int delay;
   public static String subtitke;

   public static void hide() {
      title = "";
      subtitke = null;
      isLock = false;
      delay = 0;
      isShow = false;
   }

   public static void paint(mGraphics g) {
      if (isShow && (!isLock || delay <= 4990)) {
         Paint.paintCmdBar(GameCanvas.hw - 75, 10, 150, 55, g);
         if (isLock) {
            GameCanvas.paintShukiren(GameCanvas.hw - mFont.tahoma_8b.getWidth(title) / 2 - 10, 38, g);
            mFont.tahoma_8b.drawString(g, title, GameCanvas.hw + 5, 31, 2);
         } else if (subtitke != null) {
            mFont.tahoma_8b.drawString(g, title, GameCanvas.hw, 23, 2);
            mFont.tahoma_7_green2.drawString(g, subtitke, GameCanvas.hw, 40, 2);
         } else {
            mFont.tahoma_8b.drawString(g, title, GameCanvas.hw, 31, 2);
         }
      }
   }

   public static void show(String text, String subtitle, int duration) {
      if (text != null) {
         isShow = true;
         title = text;
         subtitke = subtitle;
         delay = duration;
      }
   }

   public static void update() {
      if (isShow && delay > 0 && --delay <= 0) {
         hide();
      }
   }

   public static void showWait() {
      show(mResources.pleaseWait, (String)null, 1000);
      isLock = true;
   }
}
