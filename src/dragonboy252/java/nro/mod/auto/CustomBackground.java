package nro.mod.auto;

import java.io.InputStream;
import java.util.Vector;
import javax.microedition.io.Connector;
import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.gfx.mGraphics;
import nro.mod.TaiptMod;

public class CustomBackground {
   public static Image bgImage;
   /** Ảnh nền from a folder (MOD DP 250's Backgrounds\\): every image in it, one after another every ROTATE_MS. */
   static final Vector images = new Vector();
   public static final long ROTATE_MS = 60000L;
   static final int MAX_IMAGES = 20;

   public static void paint(mGraphics g) {
      if (images.size() > 1) {
         bgImage = (Image)images.elementAt(at(System.currentTimeMillis(), images.size()));
      }

      g.setColor(0);
      g.fillRect(0, 0, GameCanvas.w, GameCanvas.h);
      g.drawImage(bgImage, GameCanvas.w / 2, GameCanvas.h / 2, 3);
   }

   /** The image shown at this time among n, each ROTATE_MS. Pure. */
   static int at(long now, int n) {
      return n <= 0 ? 0 : (int)(now / ROTATE_MS % n);
   }

   /** Whether a file name is an image the game can read. Pure. */
   static boolean isImage(String name) {
      String n = name.toLowerCase();
      return n.endsWith(".png") || n.endsWith(".jpg") || n.endsWith(".jpeg");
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
         images.removeAllElements();
         if (loadFolder(s)) {
            return;
         }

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

   /** A folder: its images (up to MAX_IMAGES, by name) rotate. @return false when the path is no folder */
   private static boolean loadFolder(String url) {
      try {
         java.io.File dir = new java.io.File(url.substring("file://".length())); // the emulator runs on a desktop JVM
         if (!dir.isDirectory()) {
            return false;
         }

         String[] all = dir.list();
         Vector names = new Vector();
         for (int k = 0; all != null && k < all.length; k++) {
            if (isImage(all[k])) {
               int at = 0;
               while (at < names.size() && ((String)names.elementAt(at)).compareTo(all[k]) < 0) at++;
               names.insertElementAt(all[k], at);
            }
         }

         for (int i = 0; i < names.size() && images.size() < MAX_IMAGES; i++) {
            InputStream in = null;
            try {
               in = new java.io.FileInputStream(new java.io.File(dir, (String)names.elementAt(i)));
               images.addElement(Image.createImage(in));
            } catch (Exception ex) {
               // an unreadable image is skipped
            } finally {
               try {
                  if (in != null) in.close();
               } catch (Exception ex) {
               }
            }
         }

         bgImage = images.size() > 0 ? (Image)images.elementAt(0) : null;
         System.out.println(">>> Thu muc anh nen: " + images.size() + " anh");
         return true;
      } catch (Throwable t) {
         return false;
      }
   }
}
