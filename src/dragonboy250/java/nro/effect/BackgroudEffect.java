package nro.effect;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.gfx.SmallImage;
import nro.gfx.mGraphics;
import nro.map.Teleport;
import nro.map.TileMap;
import nro.mod.auto.ReduceGraphics;
import nro.screen.GameScr;
import nro.util.MyVector;
import nro.util.Res;
import nro.util.mSystem;

public final class BackgroudEffect {
   public static MyVector vBgEffect = new MyVector("vBG Effect");
   public static int leafFrameH = 16;
   public static Image water1 = mSystem.load("/mainImage/myTexture2dwater1.png");
   public static Image water2 = mSystem.load("/mainImage/myTexture2dwater2.png");
   public static Image imgWater = null;
   public static Image imgHatMua;
   public static Image imgMua1;
   public static Image imgMua2;
   public static Image imgLacay;
   public static Image imgSao;
   public static Image imgShip;
   public static Image imgFire1;
   public static Image imgFire2;
   public static Image imgChamTron1;
   public static Image imgChamTron2;
   public static int[] speed;
   public static boolean isPaintCloudFront;
   public static int nCloud;
   public static boolean isFog;
   public static Image imgCloud1;
   public static int fogw;
   public static int cloudw;
   public static int xfog;
   public static Image imgFog;
   public static short waterImageId;
   public static int yfog;
   public int[] starFrames = new int[]{0, 1, 2, 1, 0, 0};
   public int typeEff;
   public int num;
   public int[] x;
   public int[] y;
   public int[] vx;
   public int[] vy;
   public int[] type;
   public int[] t;
   public int[] frame;
   public boolean[] isRainEffect;
   public boolean[] activeEff;
   public int[] starFrameIndex;
   public int shipDelay;
   public boolean isShipMoving;
   public int sum;
   public int shipSpeed;
   public int yWater;
   public int fireTick;
   public int waterColor;
   public int shipTrans;
   public int shipDir;
   public int shipY;
   public int shipX;
   public int fireFrame;

   public static void updateEff() {
      if (!ReduceGraphics.enabled) {
         for (int i = 0; i < vBgEffect.size(); i++) {
            BackgroudEffect backgroudeffect = (BackgroudEffect)vBgEffect.elementAt(i);

            try {
               switch (backgroudeffect.typeEff) {
                  case 0:
                  case 12:
                     for (int i2 = 0; i2 < backgroudeffect.num; i2++) {
                        if (i2 % 3 != 0
                           && backgroudeffect.typeEff != 12
                           && TileMap.tileTypeAt(backgroudeffect.x[i2], backgroudeffect.y[i2] - GameCanvas.transY, 2)) {
                           backgroudeffect.activeEff[i2] = true;
                        }

                        if (i2 % 3 == 0 && backgroudeffect.y[i2] > GameCanvas.h + GameScr.cmy) {
                           backgroudeffect.x[i2] = Res.random(-10, GameCanvas.w + 300) + GameScr.cmx;
                           backgroudeffect.y[i2] = Res.random(-100, 0) + GameScr.cmy;
                        }

                        if (!backgroudeffect.activeEff[i2]) {
                           int[] aint4 = backgroudeffect.y;
                           aint4[i2] += backgroudeffect.vy[i2];
                           aint4 = backgroudeffect.x;
                           aint4[i2] += backgroudeffect.vx[i2];
                        }

                        if (backgroudeffect.activeEff[i2]) {
                           backgroudeffect.t[i2]++;
                           if (backgroudeffect.t[i2] > 2) {
                              backgroudeffect.frame[i2]++;
                              backgroudeffect.t[i2] = 0;
                              if (backgroudeffect.frame[i2] > 1) {
                                 backgroudeffect.frame[i2] = 0;
                                 backgroudeffect.activeEff[i2] = false;
                                 backgroudeffect.x[i2] = Res.random(-10, GameCanvas.w + 300) + GameScr.cmx;
                                 backgroudeffect.y[i2] = Res.random(-100, 0) + GameScr.cmy;
                              }
                           }
                        }
                     }
                     break;
                  case 1:
                  case 2:
                  case 5:
                  case 6:
                  case 7:
                  case 11:
                  case 15:
                     for (int l1 = 0; l1 < backgroudeffect.num; l1++) {
                        if (l1 % 3 != 0 && TileMap.tileTypeAt(backgroudeffect.x[l1], backgroudeffect.y[l1] + (TileMap.tileID == 15 ? 10 : 0), 2)) {
                           backgroudeffect.activeEff[l1] = true;
                        }

                        if (l1 % 3 == 0 && backgroudeffect.y[l1] > TileMap.pxh) {
                           backgroudeffect.x[l1] = Res.random(-10, TileMap.pxw + 50);
                           backgroudeffect.y[l1] = Res.random(-50, 0);
                        }

                        if (backgroudeffect.activeEff[l1]) {
                           backgroudeffect.t[l1]++;
                           if (backgroudeffect.t[l1] == 100) {
                              backgroudeffect.t[l1] = 0;
                              backgroudeffect.x[l1] = Res.random(-10, TileMap.pxw + 50);
                              backgroudeffect.y[l1] = Res.random(-50, 0);
                              backgroudeffect.activeEff[l1] = false;
                           }
                        } else {
                           for (int j2 = 0; j2 < Teleport.vTeleport.size(); j2++) {
                              Teleport teleport;
                              if ((teleport = (Teleport)Teleport.vTeleport.elementAt(j2)) != null
                                 && teleport.paintFire
                                 && backgroudeffect.x[l1] < teleport.x + 80
                                 && backgroudeffect.x[l1] > teleport.x - 80
                                 && backgroudeffect.y[l1] < teleport.y + 80
                                 && backgroudeffect.y[l1] > teleport.y - 80) {
                                 int[] aint5 = backgroudeffect.x;
                                 aint5[l1] += backgroudeffect.x[l1] < teleport.x ? -10 : 10;
                              }
                           }

                           int[] aint3 = backgroudeffect.y;
                           aint3[l1] += backgroudeffect.vy[l1];
                           aint3 = backgroudeffect.x;
                           aint3[l1] += backgroudeffect.vx[l1];
                           backgroudeffect.t[l1]++;
                           if (backgroudeffect.t[l1] > (backgroudeffect.typeEff != 2 ? 2 : 4)) {
                              if (backgroudeffect.typeEff != 11 && backgroudeffect.typeEff != 15) {
                                 backgroudeffect.frame[l1]++;
                              }

                              backgroudeffect.t[l1] = 0;
                              if (backgroudeffect.frame[l1] > 3) {
                                 backgroudeffect.frame[l1] = 0;
                              }
                           }
                        }
                     }
                  case 3:
                  default:
                     break;
                  case 4:
                     for (int k1 = 0; k1 < backgroudeffect.num; k1++) {
                        backgroudeffect.t[k1]++;
                        if (backgroudeffect.t[k1] > 10) {
                           backgroudeffect.starFrameIndex[k1]++;
                           backgroudeffect.t[k1] = 0;
                           if (backgroudeffect.starFrameIndex[k1] > 5) {
                              backgroudeffect.starFrameIndex[k1] = 0;
                           }

                           backgroudeffect.frame[k1] = backgroudeffect.starFrames[backgroudeffect.starFrameIndex[k1]];
                        }
                     }
                     break;
                  case 8:
                     backgroudeffect.fireTick++;
                     if (backgroudeffect.fireTick == 3) {
                        backgroudeffect.fireTick = 0;
                        backgroudeffect.fireFrame++;
                        if (backgroudeffect.fireFrame > 1) {
                           backgroudeffect.fireFrame = 0;
                        }
                     }

                     if (GameCanvas.gameTick % backgroudeffect.shipDelay == 0) {
                        backgroudeffect.isShipMoving = true;
                     }

                     if (backgroudeffect.isShipMoving) {
                        if (backgroudeffect.shipDir == 1) {
                           backgroudeffect.shipX = backgroudeffect.shipX + backgroudeffect.shipSpeed;
                           if (backgroudeffect.shipX > TileMap.pxw + 50) {
                              backgroudeffect.resetShip();
                           }
                        } else if (backgroudeffect.shipDir == 2) {
                           backgroudeffect.shipX = backgroudeffect.shipX - backgroudeffect.shipSpeed;
                           if (backgroudeffect.shipX < -50) {
                              backgroudeffect.resetShip();
                           }
                        } else if (backgroudeffect.shipDir == 3) {
                           backgroudeffect.shipY = backgroudeffect.shipY + backgroudeffect.shipSpeed;
                           if (backgroudeffect.shipY > TileMap.pxh + 50) {
                              backgroudeffect.resetShip();
                           }
                        } else if (backgroudeffect.shipDir == 4) {
                           backgroudeffect.shipY = backgroudeffect.shipY - backgroudeffect.shipSpeed;
                           if (backgroudeffect.shipY < -50) {
                              backgroudeffect.resetShip();
                           }
                        }
                     }
                     break;
                  case 9:
                     for (int j1 = 0; j1 < backgroudeffect.sum; j1++) {
                        int[] aint2 = backgroudeffect.x;
                        aint2[j1] -= backgroudeffect.vx[j1];
                        if (backgroudeffect.x[j1] < -backgroudeffect.vx[j1]) {
                           speed[j1] = Res.abs(Res.random(1, 3));
                           backgroudeffect.vx[j1] = speed[j1];
                           backgroudeffect.x[j1] = GameCanvas.w + backgroudeffect.vx[j1];
                        }
                     }
                     break;
                  case 10:
                     for (int i1 = 0; i1 < backgroudeffect.sum; i1++) {
                        int[] aint1 = backgroudeffect.x;
                        aint1[i1] -= backgroudeffect.vx[i1];
                        if (backgroudeffect.x[i1] < -backgroudeffect.vx[i1] + GameScr.cmx) {
                           backgroudeffect.x[i1] = GameCanvas.w + backgroudeffect.vx[i1] + GameScr.cmx;
                        }
                     }
                     break;
                  case 13:
                     if (mSystem.clientType != 1 && !GameCanvas.lowGraphic && nCloud > 0) {
                        int j = GameCanvas.currentScreen == GameScr.gI() ? TileMap.pxw : GameScr.cmx + GameCanvas.w;

                        for (int k = 0; k < nCloud; k++) {
                           int l = k + 1;
                           int[] aint = GameCanvas.cloudX;
                           aint[k] -= l;
                           if (GameCanvas.cloudX[k] < -cloudw) {
                              GameCanvas.cloudX[k] = j + 100;
                           }
                        }
                     }
                     break;
                  case 14:
                     if (mSystem.clientType != 1 && !GameCanvas.lowGraphic && isFog && --xfog < -fogw) {
                        xfog = 0;
                     }
               }
            } catch (Exception exception) {
            }
         }
      }
   }

   public BackgroudEffect(int effectType) {
      if (!ReduceGraphics.enabled) {
         this.typeEff = effectType;
         switch (this.typeEff) {
            case 0:
            case 12:
               if (imgHatMua == null) {
                  imgHatMua = mSystem.loadImageRMS("/bg/mua.png");
               }

               if (imgMua1 == null) {
                  imgMua1 = mSystem.loadImageRMS("/bg/mua1.png");
               }

               if (imgMua2 == null) {
                  imgMua2 = mSystem.loadImageRMS("/bg/mua2.png");
               }

               this.num = Res.random(GameCanvas.w / 3, GameCanvas.w / 2);
               this.x = new int[this.num];
               this.y = new int[this.num];
               this.vx = new int[this.num];
               this.vy = new int[this.num];
               this.type = new int[this.num];
               this.t = new int[this.num];
               this.frame = new int[this.num];
               this.isRainEffect = new boolean[this.num];
               this.activeEff = new boolean[this.num];

               for (int i1 = 0; i1 < this.num; i1++) {
                  this.y[i1] = Res.random(-10, GameCanvas.h + 100) + GameScr.cmy;
                  this.x[i1] = Res.random(-10, GameCanvas.w + 300) + GameScr.cmx;
                  this.t[i1] = Res.random(0, 1);
                  this.vx[i1] = -12;
                  this.vy[i1] = 12;
                  this.type[i1] = Res.random(1, 3);
                  this.isRainEffect[i1] = false;
                  if (this.type[i1] == 2 && i1 % 2 == 0) {
                     this.isRainEffect[i1] = true;
                  }

                  this.activeEff[i1] = false;
                  this.frame[i1] = Res.random(1, 2);
               }

               return;
            case 1:
            case 2:
            case 5:
            case 6:
            case 7:
            case 11:
            case 15:
               if (this.typeEff == 1) {
                  imgLacay = mSystem.loadImageRMS("/bg/lacay.png");
                  leafFrameH = 10;
               }

               if (this.typeEff == 2) {
                  imgLacay = mSystem.loadImageRMS("/bg/lacay2.png");
                  leafFrameH = 18;
               }

               if (this.typeEff == 5) {
                  imgLacay = mSystem.loadImageRMS("/bg/lacay3.png");
                  leafFrameH = 14;
               }

               if (this.typeEff == 6) {
                  imgLacay = mSystem.loadImageRMS("/bg/lacay4.png");
                  leafFrameH = 14;
               }

               if (this.typeEff == 7) {
                  imgLacay = mSystem.loadImageRMS("/bg/lacay5.png");
                  leafFrameH = 12;
               }

               if (this.typeEff == 11) {
                  imgLacay = mSystem.loadImageRMS("/bg/tuyet.png");
               }

               if (this.typeEff == 15) {
                  if (SmallImage.imgNew[11120] == null) {
                     SmallImage.createImage(11120);
                  }

                  leafFrameH = 16;
               }

               this.num = Res.random(15, 25);
               if (this.typeEff == 11) {
                  this.num = 100;
               }

               this.x = new int[this.num];
               this.y = new int[this.num];
               this.vx = new int[this.num];
               this.vy = new int[this.num];
               this.t = new int[this.num];
               this.frame = new int[this.num];
               this.activeEff = new boolean[this.num];

               for (int l = 0; l < this.num; l++) {
                  this.x[l] = Res.random(-10, TileMap.pxw + 10);
                  this.y[l] = Res.random(0, TileMap.pxh);
                  this.frame[l] = Res.random(0, 1);
                  this.t[l] = Res.random(0, 1);
                  this.vx[l] = Res.random(-3, 3);
                  this.vy[l] = Res.random(1, 4);
                  if (this.typeEff == 11) {
                     this.frame[l] = Res.random(0, 2);
                     this.vx[l] = Res.abs(Res.random(1, 3));
                     this.vy[l] = Res.abs(Res.random(1, 3));
                  }

                  if (this.typeEff == 15) {
                     this.frame[l] = Res.random(0, 2);
                     this.vx[l] = Res.abs(Res.random(1, 3));
                     this.vy[l] = Res.abs(Res.random(1, 3));
                  }
               }

               return;
            case 3:
               GameCanvas.isBoltEff = true;
               return;
            case 4:
               this.num = Res.random(5, 10);
               if (imgSao == null) {
                  imgSao = mSystem.loadImageRMS("/bg/sao.png");
               }

               this.x = new int[this.num];
               this.y = new int[this.num];
               this.frame = new int[this.num];
               this.t = new int[this.num];
               this.starFrameIndex = new int[this.num];

               for (int k = 0; k < this.num; k++) {
                  this.x[k] = Res.random(0, GameCanvas.w);
                  this.y[k] = Res.random(0, 50);
                  if (k % 2 == 0) {
                     this.starFrameIndex[k] = 0;
                  } else if (k % 3 == 0) {
                     this.starFrameIndex[k] = 1;
                  } else if (k % 4 == 0) {
                     this.starFrameIndex[k] = 2;
                  } else {
                     this.starFrameIndex[k] = 3;
                  }

                  this.t[k] = Res.random(0, 10);
               }

               return;
            case 8:
               this.shipDelay = Res.random(100, 300);
               if (imgShip == null) {
                  imgShip = mSystem.loadImageRMS("/bg/ship.png");
               }

               if (imgFire1 == null) {
                  imgFire1 = mSystem.loadImageRMS("/bg/fire1.png");
               }

               if (imgFire2 == null) {
                  imgFire2 = mSystem.loadImageRMS("/bg/fire2.png");
               }

               this.isShipMoving = false;
               this.resetShip();
               return;
            case 9:
               if (imgChamTron1 == null) {
                  imgChamTron1 = mSystem.loadImageRMS("/bg/cham-tron1.png");
               }

               if (imgChamTron2 == null) {
                  imgChamTron2 = mSystem.loadImageRMS("/bg/cham-tron2.png");
               }

               this.sum = 20;
               this.x = new int[this.sum];
               this.y = new int[this.sum];
               speed = new int[this.sum];
               this.vx = new int[this.sum];

               for (int j = 0; j < this.sum; j++) {
                  this.x[j] = Res.abs(Res.random(0, GameCanvas.w));
                  this.y[j] = Res.abs(Res.random(10, 80));
                  speed[j] = Res.abs(Res.random(1, 3));
                  this.vx[j] = speed[j];
               }

               return;
            case 10:
               this.sum = 30;
               this.x = new int[this.sum];
               this.y = new int[this.sum];
               speed = new int[this.sum];
               this.vx = new int[this.sum];
               effectType = 0;

               for (int i = 0; i < this.sum; i++) {
                  this.x[i] = Res.abs(Res.random(0, GameCanvas.w)) + GameScr.cmx;
                  if (++effectType > this.sum / 2) {
                     this.y[i] = Res.abs(Res.random(20, 60));
                     speed[i] = 10;
                  } else {
                     this.y[i] = Res.abs(Res.random(0, 20));
                     speed[i] = 7;
                  }

                  this.vx[i] = speed[i] / 2 - 2;
               }

               return;
            case 13:
               if (Res.abs(Res.random(0, 2)) == 0) {
                  if (Res.abs(Res.random(0, 2)) == 0) {
                     isPaintCloudFront = true;
                  } else {
                     isPaintCloudFront = false;
                  }

                  nCloud = Res.abs(Res.random(2, 5));
                  initCloud();
                  return;
               }
               break;
            case 14:
               if (Res.abs(Res.random(0, 2)) == 0) {
                  isFog = true;
                  initCloud();
               }
         }
      }
   }

   public static void paintFarAll(mGraphics g) {
      if (!ReduceGraphics.enabled) {
         for (int i = 0; i < vBgEffect.size(); i++) {
            BackgroudEffect backgroudeffect;
            switch ((backgroudeffect = (BackgroudEffect)vBgEffect.elementAt(i)).typeEff) {
               case 8:
                  g.drawRegion(
                     imgShip, 0, 0, imgShip.getWidth(), imgShip.getHeight(), backgroudeffect.shipTrans, backgroudeffect.shipX, backgroudeffect.shipY, 3
                  );
                  if (backgroudeffect.shipDir != 1 && backgroudeffect.shipDir != 2) {
                     int k = backgroudeffect.shipTrans == 0 ? 11 : -11;
                     g.drawRegion(
                        imgFire2, 0, backgroudeffect.fireFrame * 18, 8, 18, backgroudeffect.shipTrans, backgroudeffect.shipX + k, backgroudeffect.shipY + 22, 3
                     );
                  } else {
                     int j = backgroudeffect.shipTrans == 0 ? -25 : 25;
                     g.drawRegion(
                        imgFire1, 0, backgroudeffect.fireFrame << 3, 20, 8, backgroudeffect.shipTrans, backgroudeffect.shipX + j, backgroudeffect.shipY + 5, 3
                     );
                  }
                  break;
               case 13:
                  if (isPaintCloudFront) {
                     paintCloud(g);
                  }
            }
         }
      }
   }

   public static void addEffect(int id) {
      if (!GameCanvas.lowGraphic) {
         BackgroudEffect backgroudeffect = new BackgroudEffect(id);
         vBgEffect.addElement(backgroudeffect);
      }
   }

   public static void initCloud() {
      if (!ReduceGraphics.enabled) {
         if (mSystem.clientType == 1) {
            imgCloud1 = null;
            imgFog = null;
         } else if (GameCanvas.lowGraphic) {
            imgCloud1 = null;
            imgFog = null;
         } else {
            if (nCloud > 0) {
               if (imgCloud1 == null) {
                  cloudw = (imgCloud1 = mSystem.load("/bg/fog1.png")).getWidth();
               }
            } else {
               imgCloud1 = null;
            }

            if (!isFog) {
               imgFog = null;
            } else {
               if (imgFog == null) {
                  imgFog = mSystem.load("/bg/fog0.png");
               }

               fogw = 287;
            }
         }
      }
   }

   public static boolean isHaveRain() {
      for (int i = 0; i < vBgEffect.size(); i++) {
         BackgroudEffect backgroudeffect;
         if ((backgroudeffect = (BackgroudEffect)vBgEffect.elementAt(i)).typeEff == 0 || backgroudeffect.typeEff == 12) {
            return true;
         }
      }

      return false;
   }

   public static void addWater(int color, int waterY) {
      BackgroudEffect backgroudeffect;
      (backgroudeffect = new BackgroudEffect(10)).waterColor = color;
      backgroudeffect.yWater = waterY;
      vBgEffect.addElement(backgroudeffect);
   }

   public static void paintFront(mGraphics g) {
      if (!ReduceGraphics.enabled) {
         for (int i = 0; i < vBgEffect.size(); i++) {
            BackgroudEffect backgroudeffect = (BackgroudEffect)vBgEffect.elementAt(i);
            mGraphics mgraphics = g;
            BackgroudEffect backgroudeffect1 = backgroudeffect;

            try {
               switch (backgroudeffect1.typeEff) {
                  case 0:
                  case 12:
                     for (int k = 0; k < backgroudeffect1.num; k++) {
                        if (backgroudeffect1.type[k] == 2
                           && backgroudeffect1.x[k] >= GameScr.cmx
                           && backgroudeffect1.x[k] <= GameCanvas.w + GameScr.cmx
                           && backgroudeffect1.y[k] >= GameScr.cmy
                           && backgroudeffect1.y[k] <= GameCanvas.h + GameScr.cmy) {
                           if (backgroudeffect1.activeEff[k]) {
                              mgraphics.drawRegion(
                                 imgHatMua, 0, 10 * backgroudeffect1.frame[k], 13, 10, 0, backgroudeffect1.x[k], backgroudeffect1.y[k] - 10, 0
                              );
                           } else {
                              mgraphics.drawImage(imgMua1, backgroudeffect1.x[k], backgroudeffect1.y[k], 0);
                           }
                        }
                     }
                     break;
                  case 1:
                  case 2:
                  case 5:
                  case 6:
                  case 7:
                  case 11:
                  case 15:
                     if (backgroudeffect1.typeEff == 15) {
                        if (SmallImage.imgNew[11120] != null && SmallImage.imgNew[11120].img != null) {
                           imgLacay = SmallImage.imgNew[11120].img;
                        }

                        if (imgLacay == null) {
                           continue;
                        }
                     }

                     Image image = imgLacay;
                     mgraphics = mgraphics;
                     backgroudeffect1 = backgroudeffect1;
                     if (backgroudeffect1.typeEff == 11) {
                        leafFrameH = 5;
                     }

                     try {
                        for (int j = 0; j < backgroudeffect1.num; j++) {
                           if (j % 3 == 0
                              && backgroudeffect1.x[j] >= GameScr.cmx
                              && backgroudeffect1.x[j] <= GameCanvas.w + GameScr.cmx
                              && backgroudeffect1.y[j] >= GameScr.cmy
                              && backgroudeffect1.y[j] <= GameCanvas.h + GameScr.cmy
                              && image != null) {
                              mgraphics.drawRegion(
                                 image,
                                 0,
                                 leafFrameH * backgroudeffect1.frame[j],
                                 image.getWidth(),
                                 leafFrameH,
                                 0,
                                 backgroudeffect1.x[j],
                                 backgroudeffect1.y[j],
                                 0
                              );
                           }
                        }
                     } catch (Exception exception) {
                     }
                  case 3:
                  case 4:
                  case 8:
                  case 9:
                  case 10:
                  case 14:
                  default:
                     break;
                  case 13:
                     if (!isPaintCloudFront) {
                        paintCloud(mgraphics);
                     }
               }
            } catch (Exception exception1) {
            }
         }
      }
   }

   public static void paintWaterAll(mGraphics g) {
      for (int i = 0; i < vBgEffect.size(); i++) {
         BackgroudEffect backgroudeffect = (BackgroudEffect)vBgEffect.elementAt(i);
         mGraphics mgraphics = g;
         BackgroudEffect backgroudeffect1 = backgroudeffect;
         if (backgroudeffect.typeEff == 10) {
            g.setColor(backgroudeffect1.waterColor);

            for (int j = 0; j < backgroudeffect1.sum; j++) {
               mgraphics.drawImage(j < backgroudeffect1.sum / 2 ? water2 : water1, backgroudeffect1.x[j], backgroudeffect1.y[j] + backgroudeffect1.yWater, 0);
            }

            if (waterImageId != 0 && imgWater == null) {
               imgWater = SmallImage.imgNew[waterImageId].img;
            }

            if (imgWater != null) {
               for (int k = 0; k < backgroudeffect1.sum / 2; k++) {
                  mgraphics.drawImage(imgWater, backgroudeffect1.x[k], backgroudeffect1.y[k] + backgroudeffect1.yWater, 0);
               }
            }
         }
      }
   }

   public static void paintBehindTile(mGraphics g) {
      if (!ReduceGraphics.enabled) {
         for (int i = 0; i < vBgEffect.size(); i++) {
            BackgroudEffect backgroudeffect = (BackgroudEffect)vBgEffect.elementAt(i);
            mGraphics mgraphics = g;
            BackgroudEffect backgroudeffect1 = backgroudeffect;
            switch (backgroudeffect.typeEff) {
               case 0:
                  g.setColor(10742731);

                  for (int k = 0; k < backgroudeffect1.num; k++) {
                     if (backgroudeffect1.type[k] != 2
                        && backgroudeffect1.x[k] >= GameScr.cmx
                        && backgroudeffect1.x[k] <= GameCanvas.w + GameScr.cmx
                        && backgroudeffect1.y[k] >= GameScr.cmy
                        && backgroudeffect1.y[k] <= GameCanvas.h + GameScr.cmy) {
                        mgraphics.drawImage(imgMua2, backgroudeffect1.x[k], backgroudeffect1.y[k], 0);
                     }
                  }
                  break;
               case 1:
               case 2:
               case 5:
               case 6:
               case 7:
               case 11:
               case 15:
                  if (backgroudeffect1.typeEff == 15) {
                     if (SmallImage.imgNew[11120] != null && SmallImage.imgNew[11120].img != null) {
                        imgLacay = SmallImage.imgNew[11120].img;
                     }

                     if (imgLacay == null) {
                        continue;
                     }
                  }

                  Image image = imgLacay;
                  mgraphics = g;
                  backgroudeffect1 = backgroudeffect1;
                  if (backgroudeffect1.typeEff == 11) {
                     leafFrameH = 5;
                  }

                  try {
                     for (int j = 0; j < backgroudeffect1.num; j++) {
                        if (j % 3 != 0
                           && backgroudeffect1.x[j] >= GameScr.cmx
                           && backgroudeffect1.x[j] <= GameCanvas.w + GameScr.cmx
                           && backgroudeffect1.y[j] >= GameScr.cmy
                           && backgroudeffect1.y[j] <= GameCanvas.h + GameScr.cmy
                           && image != null) {
                           mgraphics.drawRegion(
                              image,
                              0,
                              leafFrameH * backgroudeffect1.frame[j],
                              image.getWidth(),
                              leafFrameH,
                              0,
                              backgroudeffect1.x[j],
                              backgroudeffect1.y[j],
                              0
                           );
                        }
                     }
                  } catch (Exception exception) {
                  }
               case 3:
               case 4:
               case 8:
               case 9:
               case 10:
               case 12:
               case 13:
               case 14:
            }
         }
      }
   }

   public void resetShip() {
      int i = GameScr.cmx;
      int j = GameScr.cmy;
      this.shipDir = Res.random(1, 3);
      this.isShipMoving = false;
      this.shipSpeed = Res.random(3, 5);
      BackgroudEffect backgroudeffect;
      byte b0;
      if (this.shipDir == 1) {
         this.shipX = -50;
         this.shipY = Res.random(j, GameCanvas.h - 100 + j);
         backgroudeffect = this;
         b0 = 0;
      } else {
         label34: {
            if (this.shipDir == 2) {
               this.shipX = TileMap.pxw + 50;
               this.shipY = Res.random(j, GameCanvas.h - 100 + j);
               backgroudeffect = this;
            } else {
               if (this.shipDir == 3) {
                  this.shipX = Res.random(i + 50, GameCanvas.w - 50 + i);
                  this.shipY = -50;
                  i = Res.random(0, 2);
                  this.shipTrans = i == 0 ? 0 : 2;
                  return;
               }

               if (this.shipDir != 4) {
                  return;
               }

               this.shipX = Res.random(i + 50, GameCanvas.w - 50 + i);
               this.shipY = TileMap.pxh + 50;
               i = Res.random(0, 2);
               backgroudeffect = this;
               if (i == 0) {
                  b0 = 0;
                  break label34;
               }
            }

            b0 = 2;
         }
      }

      backgroudeffect.shipTrans = b0;
   }

   public static void paintFog(mGraphics g) {
      if (mSystem.clientType != 1 && !GameCanvas.lowGraphic && isFog && imgFog != null) {
         for (int i = xfog; i < TileMap.pxw; i += fogw) {
            if (i >= GameScr.cmx - fogw) {
               g.drawImage(imgFog, (float)i, (float)yfog, 0);
            }
         }
      }
   }

   public static void paintCloud(mGraphics g) {
      if (mSystem.clientType != 1 && !GameCanvas.lowGraphic && nCloud != 0 && imgCloud1 != null) {
         for (int i = 0; i < nCloud; i++) {
            g.drawImage(imgCloud1, (float)GameCanvas.cloudX[i], (float)GameCanvas.cloudY[i], 3);
         }
      }
   }

   public static void resetWaterY() {
      TileMap.yWater = 0;
   }

   public static void paintBack(mGraphics g) {
      if (!ReduceGraphics.enabled) {
         for (int i = 0; i < vBgEffect.size(); i++) {
            BackgroudEffect backgroudeffect = (BackgroudEffect)vBgEffect.elementAt(i);
            mGraphics mgraphics = g;
            BackgroudEffect backgroudeffect1 = backgroudeffect;
            g.translate(-g.getTranslateX(), -g.getTranslateY());
            if (backgroudeffect1.typeEff == 4) {
               for (int j = 0; j < backgroudeffect1.num; j++) {
                  mgraphics.drawRegion(imgSao, 0, 16 * backgroudeffect1.frame[j], 16, 16, 0, backgroudeffect1.x[j], backgroudeffect1.y[j], 0);
               }
            }

            if (backgroudeffect1.typeEff == 9) {
               mgraphics.setColor(16777215);

               for (int k = 0; k < backgroudeffect1.sum; k++) {
                  mgraphics.drawImage(speed[k] == 1 ? imgChamTron1 : imgChamTron2, backgroudeffect1.x[k], backgroudeffect1.y[k], 3);
               }
            }
         }
      }
   }
}
