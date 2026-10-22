package nro.map;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.gfx.mGraphics;
import nro.mod.auto.ReduceGraphics;
import nro.model.Char;
import nro.screen.GameScr;
import nro.util.MyHashTable;
import nro.util.MyVector;

public final class BgItem {
   public static MyHashTable imgNew = new MyHashTable("imgNew BgItem");
   public static MyVector vKeysNew = new MyVector("vKeyNews");
   public static MyVector vKeysLast = new MyVector("vKeyLast");
   public static int[] parallaxImageIds = new int[]{79, 80, 81, 85, 86, 90, 91, 92, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108};
   public static byte[] newSmallVersion;
   public int transX = 0;
   public int transY = 0;
   public int id;
   public int x;
   public int dy;
   public short idImage;
   public int dx;
   public int y;
   public byte layer;
   public int trans;
   public int[] tileX;
   public int[] tileY;

   public final void paint(mGraphics g) {
      if (!ReduceGraphics.enabled) {
         if (!Char.isLoadingMap && (this.idImage != 279 || GameScr.gI().tMabuEff < 110)) {
            int i = GameScr.cmx;
            int j = GameScr.cmy;
            Image image;
            if ((image = (Image)imgNew.get(String.valueOf(this.idImage))) != null) {
               if (this.idImage == 96) {
                  return;
               }

               if (this.layer == 4) {
                  this.transX = -i / 2 + 100;
               }

               if (this.idImage == 28 && this.layer == 3) {
                  this.transX = -i / 3 + 200;
               }

               if ((this.idImage == 67 || this.idImage == 68 || this.idImage == 69 || this.idImage == 70) && this.layer == 3) {
                  this.transX = -i / 3 + 200;
               }

               if (this.isParallax() && this.layer < 4) {
                  this.transX = -(i >> 4) + 50;
                  this.transY = (j >> 5) - 15;
               }

               int k = this.x + this.dx + this.transX;
               int l = this.y + this.dy + this.transY;
               if (this.x + this.dx + image.getWidth() + this.transX >= i
                  && this.x + this.dx + this.transX <= i + GameCanvas.w
                  && this.y + this.dy + this.transY + image.getHeight() >= j
                  && this.y + this.dy + this.transY <= j + GameCanvas.h) {
                  g.drawRegion(
                     image,
                     0,
                     0,
                     mGraphics.getImageWidth(image),
                     mGraphics.getImageHeight(image),
                     this.trans,
                     this.x + this.dx + this.transX,
                     this.y + this.dy + this.transY,
                     0
                  );
                  if (this.idImage == 11 && TileMap.mapID != 122) {
                     g.setClip(k, l + 24, 48, 14);

                     for (int i1 = 0; i1 < 2; i1++) {
                        g.drawRegion(TileMap.imgWaterflow, 0, (GameCanvas.gameTick % 8 >> 2) * 24, 24, 24, 0, k + i1 * 24, l + 24, 0);
                     }

                     g.setClip(GameScr.cmx, GameScr.cmy, GameScr.gW, GameScr.gH);
                  }
               }

               if (TileMap.isDoubleMap()
                  && this.idImage > 137
                  && this.idImage != 156
                  && this.idImage != 159
                  && this.idImage != 157
                  && this.idImage != 165
                  && this.idImage != 167
                  && this.idImage != 168
                  && this.idImage != 169
                  && this.idImage != 170
                  && this.idImage != 238
                  && TileMap.pxw - (this.x + this.dx + this.transX) >= i
                  && TileMap.pxw - (this.x + this.dx + this.transX + image.getWidth()) <= i + GameCanvas.w
                  && this.y + this.dy + this.transY + image.getHeight() >= j
                  && this.y + this.dy + this.transY <= j + GameCanvas.h
                  && (this.idImage < 241 || this.idImage >= 266)) {
                  g.drawRegion(
                     image,
                     0,
                     0,
                     mGraphics.getImageWidth(image),
                     mGraphics.getImageHeight(image),
                     2,
                     TileMap.pxw - (this.x + this.dx + this.transX) - mGraphics.getImageWidth(image),
                     this.y + this.dy + this.transY,
                     0
                  );
               }
            }
         }
      }
   }

   public static boolean isExistKeyNews(String keyNew) {
      for (int i = 0; i < vKeysNew.size(); i++) {
         if (((String)vKeysNew.elementAt(i)).equals(keyNew)) {
            return true;
         }
      }

      return false;
   }

   public static void clearHashTable() {
      imgNew.clear();
      vKeysNew.removeAllElements();
      vKeysLast.removeAllElements();
   }

   public boolean isParallax() {
      for (int i = 0; i < parallaxImageIds.length; i++) {
         if (this.idImage == parallaxImageIds[i]) {
            return true;
         }
      }

      return false;
   }
}
