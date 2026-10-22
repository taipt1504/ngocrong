package nro.gfx;

import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Image;

public final class XorImageLoader {
   public static byte[] xorKey = new byte[]{-22, 2, 12, 4, 5, 2, -10};
   public int keyIndex = 0;

   public static Image loadImage(String path) {
      Image image = null;
      path = "/x" + mGraphics.zoomLevel + path;

      try {
         DataInputStream datainputstream;
         int i;
         byte[] abyte = new byte[i = (datainputstream = new DataInputStream("".getClass().getResourceAsStream(path))).available()];
         datainputstream.read(abyte, 0, i);
         XorImageLoader xorimageloader;
         (xorimageloader = new XorImageLoader()).keyIndex = 0;

         for (int j = 0; j < abyte.length; j++) {
            byte b0 = abyte[j];
            b0 = (byte)(xorKey[xorimageloader.keyIndex++] & 0xFF ^ b0 & 0xFF);
            if (xorimageloader.keyIndex >= xorKey.length) {
               xorimageloader.keyIndex = xorimageloader.keyIndex % xorKey.length;
            }

            abyte[j] = b0;
         }

         image = Image.createImage(abyte, 0, i);
      } catch (IOException ioexception1) {
      } catch (IllegalArgumentException illegalargumentexception) {
      } catch (NullPointerException nullpointerexception) {
      }

      if (image == null) {
         try {
            image = Image.createImage(path);
         } catch (IOException ioexception) {
            return null;
         }
      }

      return image;
   }
}
