package nro.map;

import java.io.IOException;
import java.io.DataInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.TaiptMidlet;
import nro.effect.BackgroudEffect;
import nro.effect.FireWorkMn;
import nro.gfx.mGraphics;
import nro.mod.auto.ReduceGraphics;
import nro.model.Char;
import nro.screen.GameScr;
import nro.util.MyVector;
import nro.util.Rms;
import nro.util.mSystem;

public final class TileMap {
   public static int lastTileID = -1;
   public static byte size = 24;
   public static boolean isMapDouble = false;
   public static String mapName = "";
   public static int lastBgID = -1;
   public static int lastType = -1;
   public static byte lastPlanetId = -1;
   public static MyVector vGo = new MyVector("vGO");
   public static MyVector vItemBg = new MyVector("vItemBg");
   public static MyVector vCurrItem = new MyVector("vCurrItem");
   public static Image bong = mSystem.load("/mainImage/myTexture2dbong.png");
   public static int[] offlineId = new int[]{21, 22, 23, 39, 40, 41};
   public static Image imgLight = mSystem.load("/bg/light.png");
   public static int yWater = 0;
   public static int gssxe;
   public static int pxw;
   public static String[] mapNames;
   public static int parallaxPaintX;
   public static Image imgWaterlowN2;
   public static int pxh;
   public static int countx;
   public static Image imgTopWaterfall;
   public static int gssye;
   public static Image imgWaterflow;
   public static Image imgWaterfall;
   public static int tileID;
   public static int bgID;
   public static int tmw;
   public static int[][] tileType;
   public static int gssx;
   public static int parallaxDx;
   public static int bgType;
   public static Image imgWaterlowN;
   public static int[] maps;
   public static int county;
   public static int zoneID;
   public static int[] types;
   public static int gssy;
   public static Image[] imgTile;
   public static int tmh;
   public static int[][][] tileIndex;
   public static byte planetID;
   public static int mapID;
   public static int parallaxScreenX;
   public static int parallaxScaledDx;

   public static boolean isPhuBanMap() {
      return GameScr.infoPhuBan != null && mapID == GameScr.infoPhuBan.idmapPaint;
   }

   public static boolean isDoubleMap() {
      return isMapDouble
         || mapID == 45
         || mapID == 46
         || mapID == 48
         || mapID == 51
         || mapID == 52
         || mapID == 103
         || mapID == 112
         || mapID == 113
         || mapID == 115
         || mapID == 117
         || mapID == 118
         || mapID == 119
         || mapID == 120
         || mapID == 121
         || mapID == 125
         || mapID == 129
         || mapID == 130;
   }

   public static boolean isOfflineMap() {
      for (int i = 0; i < offlineId.length; i++) {
         if (mapID == offlineId[i]) {
            return true;
         }
      }

      return false;
   }

   public static boolean hasWaterLineEffect() {
      return mapID != 54 && mapID != 55 && mapID != 56 && mapID != 57 && mapID != 138 && mapID != 167;
   }

   public static final int tileXofPixel(int px) {
      return px / size * size;
   }

   public static void loadTileImage() {
      System.gc();
      if (!ReduceGraphics.enabled) {
         if (lastTileID != tileID) {
            if (mSystem.clientType != 5 && mSystem.clientType != 3 && mSystem.clientType != 8) {
               if (mSystem.loadImageRMS("/t/" + tileID + "$1.png") != null) {
                  Rms.DeleteStorage("x" + mGraphics.zoomLevel + "t" + tileID);
                  imgTile = new Image[100];

                  for (int j = 0; j < imgTile.length; j++) {
                     imgTile[j] = mSystem.loadImageRMS("/t/" + tileID + "$" + (j + 1) + ".png");
                  }
               } else {
                  Image image;
                  if ((image = mSystem.loadImageRMS("/t/" + tileID + ".png")) != null) {
                     (imgTile = new Image[1])[0] = image;
                  }
               }
            } else if (mGraphics.zoomLevel == 1) {
               (imgTile = new Image[1])[0] = mSystem.loadImage("/t/" + tileID + ".png");
            } else {
               imgTile = new Image[100];

               for (int i = 0; i < imgTile.length; i++) {
                  imgTile[i] = mSystem.loadImage("/t/" + tileID + "/" + (i + 1) + ".png");
               }
            }

            lastTileID = tileID;
         }
      }
   }

   static {
      new MyVector("vObject");
      int[] aint = new int[]{21, 22, 23, 24, 25, 26};
      aint = new int[]{0, 7, 14};
      aint = new int[]{5257738, 8807192};
   }

   public static final void addTileType(int x, int y, int type) {
      int[] aint = types;
      int i = y / size * tmw + x / size;
      aint[i] |= 512;
   }

   public static void paintTile(mGraphics g, int frame, int indexX, int indexY) {
      try {
         if (imgTile == null) {
            return;
         }

         if (imgTile.length != 1) {
            g.drawImage(imgTile[frame], indexX * size, indexY * size, 0);
            return;
         }

         g.drawRegion(imgTile[0], 0, frame * size, size, size, 0, indexX * size, indexY * size, 0);
      } catch (Exception exception) {
      }
   }

   public static void loadMap(int tileId) {
      pxh = tmh * size;
      pxw = tmw * size;
      tileId--;

      try {
         for (int i = 0; i < tmw * tmh; i++) {
            for (int j = 0; j < tileType[tileId].length; j++) {
               int[] aint = tileIndex[tileId][j];
               int k = tileType[tileId][j];
               int[] aint1 = aint;
               int l = i;

               for (int i1 = 0; i1 < aint1.length; i1++) {
                  if (maps[l] == aint1[i1]) {
                     int[] aint2 = types;
                     aint2[l] |= k;
                     break;
                  }
               }
            }
         }
      } catch (Exception exception) {
         System.out.println("Error Load Map");
         exception.printStackTrace();
         TaiptMidlet.instance.exit();
      }
   }

   public static boolean isInAirMap() {
      return mapID == 45 || mapID == 46 || mapID == 48;
   }

   public static void loadMapFromResource(int mapId) throws IOException {
      InputStream inputstream = FireWorkMn.loadResourceStream("/mymap/" + mapId);
      DataInputStream datainputstream;
      tmw = (char)(datainputstream = new DataInputStream(inputstream)).read();
      tmh = (char)datainputstream.read();
      maps = new int[datainputstream.available()];

      for (int i = 0; i < tmw * tmh; i++) {
         maps[i] = (char)datainputstream.read();
      }

      types = new int[maps.length];
   }

   public static final void removeTileType(int x, int y, int type) {
      int[] aint = types;
      int i = y / size * tmw + x / size;
      aint[i] &= -513;
   }

   public static final void loadWaterImages() {
      if (!ReduceGraphics.enabled) {
         if (imgWaterfall == null) {
            imgWaterfall = mSystem.loadImageRMS("/tWater/wtf.png");
         }

         if (imgTopWaterfall == null) {
            imgTopWaterfall = mSystem.loadImageRMS("/tWater/twtf.png");
         }

         if (imgWaterflow == null) {
            imgWaterflow = mSystem.loadImageRMS("/tWater/wts.png");
         }

         if (imgWaterlowN == null) {
            imgWaterlowN = mSystem.loadImageRMS("/tWater/wtsN.png");
         }

         if (imgWaterlowN2 == null) {
            imgWaterlowN2 = mSystem.loadImageRMS("/tWater/wtsN2.png");
         }

         System.gc();
      }
   }

   public static final void paintTilemap(mGraphics g) {
      if (!GameCanvas.lowGraphic) {
         try {
            for (int i = GameScr.gssx; i < GameScr.gssxe; i++) {
               for (int j = GameScr.gssy; j < GameScr.gssye; j++) {
                  if ((tileTypeAt(i, j) & 64) == 64) {
                     Image image;
                     if (tileID == 5) {
                        image = imgWaterlowN;
                     } else if (tileID == 8) {
                        image = imgWaterlowN2;
                     } else {
                        image = imgWaterflow;
                     }

                     if (!hasWaterLineEffect()) {
                        g.drawRegion(image, 0, 0, 24, 24, 0, i * size, j * size - 1, 0);
                        g.drawRegion(image, 0, 0, 24, 24, 0, i * size, j * size - 3, 0);
                     }

                     g.drawRegion(image, 0, (GameCanvas.gameTick % 8 >> 2) * 24, 24, 24, 0, i * size, j * size - 12, 0);
                     if (yWater == 0 && hasWaterLineEffect()) {
                        yWater = j * size - 12;
                        int k = 16777215;
                        if (GameCanvas.typeBg == 2) {
                           k = 10871287;
                        } else if (GameCanvas.typeBg == 4) {
                           k = 8111470;
                        } else if (GameCanvas.typeBg == 7) {
                           k = 5693125;
                        } else if (GameCanvas.typeBg == 19) {
                           k = 16711680;
                        }

                        BackgroudEffect.addWater(k, yWater + 15);
                     }
                  }
               }
            }

            BackgroudEffect.paintWaterAll(g);
         } catch (Exception exception) {
         }
      }
   }

   public static final int tileTypeAt(int x, int y) {
      try {
         return types[y * tmw + x];
      } catch (Exception exception) {
         return 1000;
      }
   }

   public static final boolean tileTypeAt(int px, int py, int t) {
      try {
         return (types[py / size * tmw + px / size] & t) == t;
      } catch (Exception exception) {
         return false;
      }
   }

   public static boolean isVoDaiMap() {
      return mapID == 51 || mapID == 103 || mapID == 112 || mapID == 113 || mapID == 129 || mapID == 130;
   }

   public static boolean isTrainingMap() {
      return mapID == 39 || mapID == 40 || mapID == 41;
   }

   public static void paintTileAt(mGraphics g, int tile, int x, int y, int tileSize) {
      try {
         if (imgTile != null) {
            if (imgTile.length == 1) {
               g.drawRegion(imgTile[0], 0, tile * 24, 24, 24, 0, x, y, 0);
            } else {
               g.drawImage(imgTile[tile], x, y, 0);
            }
         }
      } catch (Exception exception) {
      }
   }

   public static boolean isExistMoreOne(int id) {
      if (id != 156 && id != 330 && id != 345 && id != 334) {
         if (mapID != 54 && mapID != 55 && mapID != 56 && mapID != 57 && mapID != 58 && mapID != 59 && mapID != 103) {
            int i = 0;

            for (int j = 0; j < vCurrItem.size(); j++) {
               if (((BgItem)vCurrItem.elementAt(j)).id == id) {
                  i++;
               }
            }

            return i > 2;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static final int tileYofPixel(int py) {
      return py / size * size;
   }

   public static final void paintOutTilemap(mGraphics g) {
      try {
         if (ReduceGraphics.enabled) {
            ReduceGraphics.paintTopTileOutlines(g);
         } else {
            if (Char.isLoadingMap) {
               return;
            }

            GameScr.gI();
            GameScr.paintBgItem(g, 1);

            for (int i = GameScr.gssx; i < GameScr.gssxe; i++) {
               for (int j = GameScr.gssy; j < GameScr.gssye; j++) {
                  if (i != 0 && i != tmw - 1) {
                     int k = maps[j * tmw + i] - 1;
                     if ((tileTypeAt(i, j) & 256) != 256) {
                        if ((tileTypeAt(i, j) & 32) == 32) {
                           g.drawRegion(imgWaterfall, 0, 24 * (GameCanvas.gameTick % 8 >> 1), 24, 24, 0, i * size, j * size, 0);
                        } else if ((tileTypeAt(i, j) & 128) == 128) {
                           g.drawRegion(imgTopWaterfall, 0, 24 * (GameCanvas.gameTick % 8 >> 1), 24, 24, 0, i * size, j * size, 0);
                        } else if (tileID != 13 || k == -1) {
                           if (tileID == 2 && (tileTypeAt(i, j) & 512) == 512 && k != -1) {
                              paintTileAt(g, k, i * size, j * size, 24);
                              paintTileAt(g, k, i * size, j * size + 1, 24);
                           }

                           if ((tileTypeAt(i, j) & 16) == 16) {
                              parallaxDx = (parallaxScreenX = i * size - GameScr.cmx) - GameScr.gW2;
                              parallaxPaintX = (parallaxScaledDx = (size - 2) * parallaxDx / size) + GameScr.gW2;
                              paintTileAt(g, k, parallaxPaintX + GameScr.cmx, j * size, 24);
                           } else if ((tileTypeAt(i, j) & 512) == 512) {
                              if (k != -1) {
                                 paintTileAt(g, k, i * size, j * size, 24);
                                 paintTileAt(g, k, i * size, j * size + 1, 24);
                              }
                           } else if (k != -1) {
                              paintTile(g, k, i, j);
                           }
                        }
                     }
                  }
               }
            }
         }

         if (GameScr.cmx < 24) {
            for (int l = GameScr.gssy; l < GameScr.gssye; l++) {
               int j1;
               if ((j1 = maps[l * tmw + 1] - 1) != -1) {
                  paintTile(g, j1, 0, l);
               }
            }
         }

         if (GameScr.cmx > GameScr.cmxLim) {
            int i1 = tmw - 2;

            for (int k1 = GameScr.gssy; k1 < GameScr.gssye; k1++) {
               int l1;
               if ((l1 = maps[k1 * tmw + i1] - 1) != -1) {
                  paintTile(g, l1, i1 + 1, k1);
               }
            }

            return;
         }
      } catch (Exception exception) {
      }
   }

   public static final int tileTypeAtPixel(int px, int py) {
      try {
         return types[py / size * tmw + px / size];
      } catch (Exception exception) {
         return 1000;
      }
   }

   public static BgItem getBIById(int id) {
      for (int i = 0; i < vItemBg.size(); i++) {
         BgItem bgitem;
         if ((bgitem = (BgItem)vItemBg.elementAt(i)).id == id) {
            return bgitem;
         }
      }

      return null;
   }
}
