package nro.gfx;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.model.Char;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.MyVector;
import nro.util.Rms;
import nro.util.mSystem;

public final class SmallImage {
   public static MyVector vKeys = new MyVector("vKeys");
   public static Image imgEmpty = null;
   public static MyVector vt_images_watingDowload = new MyVector("");
   public static Small[] imgNew;
   public static byte[] newSmallVersion;
   public static int[][] smallImg;
   public static Image[] imgbig;
   public static short maxSmall;
   public static int smallCount;

   public static void loadBigImage() {
      System.gc();
      imgEmpty = Image.createRGBImage(new int[]{-2013265920}, 1, 1, true);
   }

   public SmallImage() {
      readImage();
   }

   public static void createImage(mGraphics g, int id, int x, int y, int transform, int anchor) {
      drawSmallImage(g, id, x, y, 0, anchor);
   }

   public static void drawSmallImage(mGraphics g, int id, int x, int y, int transform, int anchor) {
      try {
         if (imgbig == null) {
            Small small3;
            if ((small3 = imgNew[id]) == null) {
               createImage(id);
               return;
            }

            g.drawRegion(small3.img, 0, 0, mGraphics.getImageWidth(small3.img), mGraphics.getImageHeight(small3.img), transform, x, y, anchor);
            return;
         }

         if (smallImg != null) {
            if (id < smallImg.length
               && smallImg[id] != null
               && smallImg[id][1] < 256
               && smallImg[id][3] < 256
               && smallImg[id][2] < 256
               && smallImg[id][4] < 256) {
               if (smallImg[id][0] != 4 && imgbig[smallImg[id][0]] != null) {
                  g.drawRegion(imgbig[smallImg[id][0]], smallImg[id][1], smallImg[id][2], smallImg[id][3], smallImg[id][4], transform, x, y, anchor);
                  return;
               }

               Small small2;
               if ((small2 = imgNew[id]) == null) {
                  createImage(id);
                  return;
               }

               small2.paint(g, transform, x, y, anchor);
               return;
            }

            Small small1;
            if ((small1 = imgNew[id]) == null) {
               createImage(id);
               return;
            }

            small1.paint(g, transform, x, y, anchor);
            return;
         }

         if (GameCanvas.currentScreen != GameScr.gI()) {
            Small small;
            if ((small = imgNew[id]) == null) {
               createImage(id);
               return;
            }

            small.paint(g, transform, x, y, anchor);
            return;
         }
      } catch (Exception exception) {
      }
   }

   public static void readImage() {
      try {
         DataInputStream datainputstream;
         short short1;
         smallImg = new int[short1 = (datainputstream = new DataInputStream(new ByteArrayInputStream(Rms.loadRMS("NR_image")))).readShort()][5];

         for (int i = 0; i < short1; i++) {
            smallImg[i][0] = datainputstream.readUnsignedByte();
            smallImg[i][1] = datainputstream.readShort();
            smallImg[i][2] = datainputstream.readShort();
            smallImg[i][3] = datainputstream.readShort();
            smallImg[i][4] = datainputstream.readShort();
            if ((i < 84 || i > 90)
               && (i < 372 || i > 384)
               && (i < 371 || i > 377)
               && (smallImg[i][1] >= 256 || smallImg[i][3] >= 256 || smallImg[i][2] >= 256 || smallImg[i][4] >= 256)) {
               smallImg[i] = null;
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public static void createImage(int id) {
      Image image = mSystem.load("/SmallImage/Small" + id + ".png");
      if (image != null) {
         imgNew[id] = new Small(image, id);
      } else {
         boolean flag = false;
         byte[] kept = stored(id);
         if (kept != null) {
            try {
               imgNew[id] = new Small(Image.createImage(kept, 0, kept.length), id);
               return;
            } catch (Exception exception) {
               // a broken file: the RMS and the server as before
            }
         }

         byte[] abyte = Rms.loadRMS(mGraphics.zoomLevel + "Small" + id);
         if (abyte != null) {
            if (newSmallVersion != null && abyte.length % 127 != newSmallVersion[id]) {
               flag = false;
            } else {
               try {
                  Image image1 = Image.createImage(abyte, 0, abyte.length);
                  if (image1 != null) {
                     imgNew[id] = new Small(image1, id);
                     flag = true;
                  }
               } catch (Exception exception) {
                  flag = false;
               }
            }
         }

         if (!flag) {
            imgNew[id] = new Small(imgEmpty, id);
            // as client 2.5.2: in game the server answers icon requests sent while a map loads (GameCanvas sends the
            // queue then); asked at once, they go unanswered and the icon stays a dot
            if (GameCanvas.currentScreen == GameCanvas.selectCharScr) {
               Service.gI().requestIcon(id);
            } else {
               vt_images_watingDowload.addElement(imgNew[id]);
            }
         }
      }
   }

   public static void update() {
      int i = 0;
      if (GameCanvas.gameTick % 1000 == 0) {
         for (int j = 0; j < imgNew.length; j++) {
            if (imgNew[j] != null) {
               i++;
               Small small;
               (small = imgNew[j]).timeUpdate++;
               if (small.timeUpdate - small.timePaint > 1 && !Char.myCharz().isPartImageInUse(small.id)) {
                  imgNew[small.id] = null;
               }

               smallCount++;
            }
         }

         if (i > 200 && GameCanvas.lowGraphic) {
            imgNew = new Small[maxSmall];
         }
      }
   }

   /**
    * The Control Manager's icon store on this machine ("<id>.png" files), shared by every slot and account: the server
    * answers only about 130 icon requests per login (docs/control-manager/enhance-plan.md, icons), so an icon is read
    * from here before the RMS and before asking the server. Set through nro.ManagerHook.setIconDir; null without one.
    */
   public static String iconDir;
   /** Icons the server sent in this run ({Integer id, byte[] png}), for the manager to keep. */
   public static final java.util.Vector fresh = new java.util.Vector();

   /** Icons the server sent that could not be read (for the Control Manager's checks). */
   public static int loadFailed;

   /** The icon file of the manager's store, or null. */
   private static byte[] stored(int id) {
      String d = iconDir;
      if (d == null) {
         return null;
      }

      java.io.File f = new java.io.File(d, id + ".png");
      if (!f.isFile() || f.length() > 1048576L) {
         return null;
      }

      try {
         java.io.DataInputStream in = new java.io.DataInputStream(new java.io.FileInputStream(f));
         try {
            byte[] b = new byte[(int)f.length()];
            in.readFully(b);
            return b;
         } finally {
            in.close();
         }
      } catch (java.io.IOException e) {
         return null;
      }
   }

   /** An icon the server sent: into its slot, made again when it was cleared meanwhile (client 2.5.2 method_187). */
   public static void setLoaded(int id, Image img) {
      Small[] a = imgNew;
      if (img == null || a == null || id < 0 || id >= a.length) {
         return;
      }

      if (a[id] == null) {
         a[id] = new Small(img, id);
      } else {
         a[id].img = img;
      }
   }

   public static void init() {
      new SmallImage();
   }

   public static void loadBigRMS() {
      if (imgbig == null) {
         imgbig = new Image[]{
            mSystem.loadImageRMS("/img/Big0.png"),
            mSystem.loadImageRMS("/img/Big1.png"),
            mSystem.loadImageRMS("/img/Big2.png"),
            mSystem.loadImageRMS("/img/Big3.png")
         };
         System.gc();
      }
   }

   public static void createImageDeferred(int id) {
      if (mGraphics.zoomLevel == 1) {
         Image image;
         if ((image = mSystem.load("/SmallImage/Small" + id + ".png")) != null) {
            imgNew[id] = new Small(image, id);
         } else {
            imgNew[id] = new Small(imgEmpty, id);
            if (GameCanvas.currentScreen == GameCanvas.selectCharScr) {
               Service.gI().requestIcon(id);
            } else {
               vt_images_watingDowload.addElement(imgNew[id]);
            }
         }
      } else {
         Image image2;
         if ((image2 = mSystem.load("/SmallImage/Small" + id + ".png")) != null) {
            imgNew[id] = new Small(image2, id);
         } else {
            boolean flag = false;
            byte[] abyte;
            if ((abyte = Rms.loadRMS(mGraphics.zoomLevel + "Small" + id)) != null) {
               if (newSmallVersion != null && abyte.length % 127 != newSmallVersion[id]) {
                  flag = true;
               }

               if (!flag) {
                  Image image1;
                  if ((image1 = Image.createImage(abyte, 0, abyte.length)) != null) {
                     imgNew[id] = new Small(image1, id);
                  } else {
                     flag = true;
                  }
               }
            } else {
               flag = true;
            }

            if (flag) {
               imgNew[id] = new Small(imgEmpty, id);
               if (GameCanvas.currentScreen == GameCanvas.selectCharScr) {
                  Service.gI().requestIcon(id);
                  return;
               }

               vt_images_watingDowload.addElement(imgNew[id]);
            }
         }
      }
   }

   public static void drawSmallImage(mGraphics g, int id, int f, int x, int y, int w, int h, int transform, int anchor) {
      try {
         if (imgbig == null) {
            Small small3;
            if ((small3 = imgNew[id]) == null) {
               createImage(id);
               return;
            }

            g.drawRegion(small3.img, 0, f * w, w, h, transform, x, y, anchor);
            return;
         }

         if (smallImg != null) {
            if (id < smallImg.length
               && smallImg[id] != null
               && smallImg[id][1] < 256
               && smallImg[id][3] < 256
               && smallImg[id][2] < 256
               && smallImg[id][4] < 256) {
               if (smallImg[id][0] != 4 && imgbig[smallImg[id][0]] != null) {
                  g.drawRegion(imgbig[smallImg[id][0]], 0, f * w, w, h, transform, x, y, anchor);
                  return;
               }

               Small small2;
               if ((small2 = imgNew[id]) == null) {
                  createImage(id);
                  return;
               }

               small2.paint(g, transform, f, x, y, w, h, anchor);
               return;
            }

            Small small1;
            if ((small1 = imgNew[id]) == null) {
               createImage(id);
               return;
            }

            small1.paint(g, transform, f, x, y, w, h, anchor);
            return;
         }

         if (GameCanvas.currentScreen != GameScr.gI()) {
            Small small;
            if ((small = imgNew[id]) == null) {
               createImage(id);
               return;
            }

            small.paint(g, transform, f, x, y, w, h, anchor);
            return;
         }
      } catch (Exception exception) {
      }
   }
}
