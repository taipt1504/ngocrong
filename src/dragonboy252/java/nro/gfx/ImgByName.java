package nro.gfx;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Enumeration;
import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.net.Service;
import nro.util.MyHashTable;
import nro.util.MyVector;
import nro.util.Rms;

public final class ImgByName {
   public static MyHashTable hashImagePath = new MyHashTable("h ImgByName");

   public static void saveRMS(String nameImg, byte nFrame, byte[] data) {
      nameImg = mGraphics.zoomLevel + "ImgByName_" + nameImg;
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      DataOutputStream dataoutputstream = new DataOutputStream(bytearrayoutputstream);

      try {
         dataoutputstream.writeByte(nFrame);

         for (int i = 0; i < data.length; i++) {
            dataoutputstream.writeByte(data[i]);
         }

         Rms.saveRMS(nameImg, bytearrayoutputstream.toByteArray());
         dataoutputstream.close();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public static MainImage getImagePath(String nameImg, MyHashTable hash) {
      MainImage mainimage;
      if ((mainimage = (MainImage)hash.get(nameImg)) == null) {
         mainimage = new MainImage();
         MainImage mainimage1;
         if ((mainimage1 = getFromRms(nameImg)) != null) {
            mainimage.img = mainimage1.img;
            mainimage.nFrame = mainimage1.nFrame;
         }

         hash.put(nameImg, mainimage);
      }

      mainimage.count = GameCanvas.timeNow / 1000L;
      if (mainimage.img == null) {
         mainimage.timeImageNull--;
         if (mainimage.timeImageNull <= 0) {
            Service.gI().getImgByName(nameImg);
            mainimage.timeImageNull = 200;
         }
      }

      return mainimage;
   }

   public static void checkDelHash(MyHashTable hash, int limit) {
      MyVector myvector = new MyVector("checkDelHash");
      Enumeration enumeration = hash.keys();

      while (enumeration.hasMoreElements()) {
         String s = (String)enumeration.nextElement();
         MainImage mainimage = (MainImage)hash.get(s);
         if (GameCanvas.timeNow / 1000L - mainimage.count > 600L) {
            myvector.addElement(s);
         }
      }

      for (int i = 0; i < myvector.size(); i++) {
         hash.remove((String)myvector.elementAt(i));
      }
   }

   public static void SetImage(String name, Image img, byte nFrame) {
      hashImagePath.put(name, new MainImage(img, nFrame));
   }

   public static MainImage getFromRms(String nameImg) {
      byte[] abyte;
      if ((abyte = Rms.loadRMS(mGraphics.zoomLevel + "ImgByName_" + nameImg)) == null) {
         return null;
      }

      try {
         MainImage mainimage;
         (mainimage = new MainImage()).nFrame = abyte[0];
         mainimage.img = Image.createImage(abyte, 1, abyte.length - 1);
         return mainimage;
      } catch (Exception exception) {
         return null;
      }
   }
}
