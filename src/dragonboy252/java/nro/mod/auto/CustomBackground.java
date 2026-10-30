package nro.mod.auto;

import java.io.InputStream;
import javax.microedition.io.Connector;
import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.gfx.mGraphics;
import nro.mod.TaiptMod;

public class CustomBackground {
   public static Image bgImage;

   public static void paint(mGraphics g) {
      g.setColor(0);
      g.fillRect(0, 0, GameCanvas.w, GameCanvas.h);
      g.drawImage(bgImage, GameCanvas.w / 2, GameCanvas.h / 2, 3);
   }

   static {
      loadImage();
   }

   public static void loadImage() {
      InputStream inputstream = null;

      try {
         String s = TaiptMod.backgroundImagePath;
         if (s.indexOf("storage/emulated/0") != -1) {
            String s1 = "storage/emulated/0";
            String s2 = "sdcard";
            int i = s.indexOf("storage/emulated/0");
            s = s.substring(0, i) + "sdcard" + s.substring(i + 18);
         }

         if (!s.startsWith("file:///")) {
            if (s.startsWith("file://")) {
               s = "file:///" + s.substring(7);
            } else {
               s = "file:///" + (s.startsWith("/") ? s.substring(1) : s);
            }
         }

         System.out.println("Path sau khi sua: " + s);
         inputstream = Connector.openInputStream(s);
         if (inputstream != null) {
            bgImage = Image.createImage(inputstream);
            System.out.println(">>> Nap anh THANH CONG!");
         }
      } catch (Exception exception1) {
         System.out.println(">>> Loi: " + exception1.getMessage());
      } finally {
         try {
            if (inputstream != null) {
               inputstream.close();
            }
         } catch (Exception exception) {
         }
      }
   }
}
