package nro.effect;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.gfx.FrameImage;
import nro.gfx.Line;
import nro.gfx.Point;
import nro.gfx.mGraphics;
import nro.map.TileMap;
import nro.model.Char;
import nro.model.Mob;
import nro.screen.GameScr;
import nro.util.MyVector;
import nro.util.Res;
import nro.util.mSystem;

public final class Effect_End {
   public static short[][] arrInfoEff = new short[][]{
      {68, 264, 4},
      {30, 120, 4},
      {66, 280, 4},
      {0, 0, 1},
      {111, 68, 2},
      {90, 68, 2},
      {125, 68, 2},
      {47, 282, 6},
      {10, 40, 4},
      {92, 525, 7},
      {62, 372, 6},
      {80, 352, 4},
      {80, 352, 4},
      {80, 352, 4},
      {72, 240, 3},
      {20, 42, 3},
      {65, 160, 4},
      {50, 300, 6},
      {84, 168, 2},
      {90, 540, 6},
      {180, 900, 6},
      {62, 186, 3},
      {34, 80, 4},
      {140, 560, 4},
      {64, 600, 6},
      {36, 200, 5},
      {35, 200, 5},
      {50, 250, 5},
      {50, 240, 6}
   };
   public static int[][] colorStar = new int[][]{{16310304, 16298056, 16777215}, {7045120, 12643960, 16777215}, {2407423, 11987199, 16777215}};
   public MyVector vecEffEnd = new MyVector("EffectEnd VecEffEnd");
   public byte[] frameSequence = new byte[10];
   public byte[] frameSequence2 = new byte[10];
   public int levelSkill = 0;
   public int typeEffect = 0;
   public int typeSub = 0;
   public int range = 0;
   public int indexColorStar;
   public int f;
   public int phase;
   public int x;
   public int y;
   public int levelPaint;
   public int dir;
   public int dirFlip;
   public long timeBegin;
   public short timeRemove;
   public boolean isAddSub;
   public boolean isRemove;
   public int frameSpeed;
   public Point[] listObj;
   public int[] yHold;
   public FrameImage[] fra_skill;
   public int angleStep;
   public FrameImage fraImgSubEff;
   public int lineMaxLen;
   public int angle;
   public int sparkMinY;
   public int frameIndex;
   public int effHeight;
   public int speed;
   public int numHold;
   public int frameIndex2;
   public int[] dyHold;
   public int subOffsetY;
   public Point target;
   public int stepDelay;
   public int y1000;
   public int timeLife;
   public Char charUse;
   public int baseAngle;
   public int[] colorpaint;
   public int groundY;
   public int effWidth;
   public int[] dxHold;
   public int[] xHold;
   public int accelY;
   public int vy;
   public int radius;
   public int x1000;
   public int lineMinLen;

   public void setHoldObjects(boolean isHold) {
      if (this.listObj != null) {
         for (int i = 0; i < this.listObj.length; i++) {
            if (this.listObj[i] != null) {
               if (this.listObj[i].type == 0) {
                  Mob mob;
                  if ((mob = GameScr.findMobInMap(this.listObj[i].id)) != null) {
                     mob.isMafuba = isHold;
                     mob.isHide = false;
                     mob.xMFB = this.xHold[i];
                     mob.yMFB = this.yHold[i];
                  }
               } else {
                  Point point = this.listObj[i];
                  Char c0;
                  if (Char.myCharz().charID == point.id) {
                     c0 = Char.myCharz();
                  } else {
                     c0 = GameScr.findCharInMap(this.listObj[i].id);
                  }

                  if (c0 != null) {
                     c0.isMafuba = isHold;
                     c0.isHide = false;
                     c0.fixedPaintX = this.xHold[i];
                     c0.fixedPaintY = this.yHold[i];
                  }
               }
            }
         }
      }
   }

   public Effect_End(int effectType, int subType, int skillLevel, int posX, int posY, int paintLevel, int direction, short removeTime, Point[] objects) {
      byte[] abyte = new byte[]{12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 0, 23, 22, 21, 20, 19, 18, 17, 16, 15, 14, 13};
      abyte = new byte[]{0, 0, 2, 1, 1, 2, 0, 0, 2, 1, 1, 2, 0, 0, 2, 1, 1, 2, 0, 0, 2, 1, 1, 2};
      abyte = new byte[]{2, 2, 3, 3, 3, 4, 5, 5, 5, 5, 5, 1, 0, 0, 0, 0, 0, 7, 6, 6, 6, 6, 6, 2};
      this.indexColorStar = 0;
      this.f = 0;
      this.phase = 0;
      this.typeEffect = effectType;
      this.typeSub = subType;
      this.levelSkill = skillLevel;
      this.x = posX;
      this.y = posY;
      this.levelPaint = paintLevel;
      this.dir = direction;
      this.dirFlip = direction == -1 ? 2 : 0;
      this.timeBegin = mSystem.currentTimeMillis();
      this.timeRemove = removeTime;
      this.isRemove = this.isAddSub = false;
      this.frameSpeed = 4;
      if (objects != null) {
         this.listObj = new Point[objects.length];

         for (int i = 0; i < this.listObj.length; i++) {
            this.listObj[i] = objects[i];
         }
      }

      this.get_Img_Skill();
      this.createEffect();
   }

   public void paintFirstFrame(mGraphics g, int anchor) {
      this.fra_skill[0].drawFrame(this.f / this.frameSpeed % this.fra_skill[0].nFrame, this.x, this.y, this.dir, anchor, g);
   }

   public void createSparkPoints() {
      this.fraImgSubEff = new FrameImage(8);
      this.timeLife = Res.random(23, 27);
      int i = Res.random(1, 3);
      this.sparkMinY = this.y - 40;

      for (int j = 0; j < i; j++) {
         Point point;
         (point = new Point()).x = this.x + Res.random_Am(0, 20);
         point.y = this.y + Res.random_Am_0(7);
         if (this.typeEffect == 10) {
            point.dir = Res.random(0, this.fraImgSubEff.nFrame - 2);
         } else if (this.typeEffect == 11) {
            point.dir = Res.random(2, this.fraImgSubEff.nFrame);
         } else {
            point.dir = Res.random(0, this.fraImgSubEff.nFrame);
         }

         Res.random(2);
         point.vy = -Res.random(1, 4);
         this.vecEffEnd.addElement(point);
      }
   }

   public void create_Star_Line_In(int vline, int minline, int maxline, int numpoint) {
      if (this.f == -1) {
         this.vecEffEnd.removeAllElements();
      }

      this.colorpaint = new int[4];
      if (maxline <= minline) {
         maxline = minline + 1;
      }

      for (int i = 0; i < 4; i++) {
         if (Res.random(2) == 0) {
            this.colorpaint[i] = colorStar[this.indexColorStar][Res.random(3)];
         } else {
            this.colorpaint[i] = colorStar[this.indexColorStar][2];
         }
      }

      for (int j1 = 0; j1 < 4; j1++) {
         Line line = new Line();
         int j = 5 + j1 * 45;
         int k;
         if ((k = 45 + j1 * 45 - 5) <= j) {
            k = j + 1;
         }

         int l = Res.random(minline, maxline);
         int i1 = Res.random(vline, vline + 3);
         j = Res.random(j, k);
         k = Res.random(13, 23);
         boolean flag = Res.random(4) == 0;
         j = Res.fixangle(j % 360);
         line.setLine(
            this.x1000 - Res.sin(j) * (l + k),
            this.y1000 - Res.cos(j) * (l + k),
            this.x1000 - Res.sin(j) * k,
            this.y1000 - Res.cos(j) * k,
            Res.sin(j) * i1,
            Res.cos(j) * i1,
            flag
         );
         this.vecEffEnd.addElement(line);
         line = new Line();
         j = Res.fixangle((j + 180 + Res.random_Am(2, 5)) % 360);
         line.setLine(
            this.x1000 - Res.sin(j) * (l + k),
            this.y1000 - Res.cos(j) * (l + k),
            this.x1000 - Res.sin(j) * k,
            this.y1000 - Res.cos(j) * k,
            Res.sin(j) * i1,
            Res.cos(j) * i1,
            flag
         );
         this.vecEffEnd.addElement(line);
      }
   }

   public Effect_End(int effectType, int subType, int skillLevel, Char c, Point targetPoint, int paintLevel, short removeTime, short effectRange) {
      byte[] abyte = new byte[]{12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 0, 23, 22, 21, 20, 19, 18, 17, 16, 15, 14, 13};
      abyte = new byte[]{0, 0, 2, 1, 1, 2, 0, 0, 2, 1, 1, 2, 0, 0, 2, 1, 1, 2, 0, 0, 2, 1, 1, 2};
      abyte = new byte[]{2, 2, 3, 3, 3, 4, 5, 5, 5, 5, 5, 1, 0, 0, 0, 0, 0, 7, 6, 6, 6, 6, 6, 2};
      this.indexColorStar = 0;
      this.f = 0;
      this.phase = 0;
      this.typeEffect = effectType;
      this.typeSub = subType;
      this.levelSkill = skillLevel;
      this.charUse = c;
      if (c.hasOutfit1265(1265)) {
         if (this.typeEffect == 21 || this.typeEffect == 22 || this.typeEffect == 23) {
            Char c2 = this.charUse;
            c2.cx = c2.cx + 10 * this.charUse.cdir;
         } else if (this.typeEffect != 18 && this.typeEffect != 19 && this.typeEffect != 20) {
            Char c1 = this.charUse;
            c1.cx = c1.cx + 15 * this.charUse.cdir;
         } else {
            Char c0 = this.charUse;
            c0.cx = c0.cx + -15 * this.charUse.cdir;
         }
      }

      this.x = this.charUse.cx;
      this.y = this.charUse.cy;
      this.dir = this.charUse.cdir;
      this.dirFlip = this.dir == -1 ? 2 : 0;
      this.target = targetPoint;
      this.levelPaint = paintLevel;
      this.timeBegin = mSystem.currentTimeMillis();
      this.timeRemove = removeTime;
      this.range = effectRange;
      this.isRemove = this.isAddSub = false;
      this.frameSpeed = 4;
      this.get_Img_Skill();
      this.createEffect();
   }

   public void createSmokePoints() {
      int i = Res.random(3, 5);
      this.timeLife = 90;

      for (int j = 0; j < i; j++) {
         Point point;
         (point = new Point()).x = this.x + Res.random_Am_0(4);
         point.y = this.y + Res.random_Am_0(5);
         if (this.typeSub == 0) {
            point.delay = Res.random(10);
            byte b0 = 1;
            if (j % 2 == 0) {
               b0 = -1;
            }

            point.x = this.x + Res.random(arrInfoEff[5][0] / 2) * b0;
            point.y = this.y - Res.random(arrInfoEff[5][1] / 2);
            point.fraImgEff = new FrameImage(7);
         }

         this.vecEffEnd.addElement(point);
      }
   }

   public static Image getImage(int id) {
      if (id < 0) {
         return null;
      }

      String s = "/e/e_" + id + ".png";
      Image image = null;

      try {
         image = mSystem.load(s);
      } catch (Exception exception) {
      }

      return image;
   }

   public void get_Img_Skill() {
      byte b0 = 0;
      int[] aint = null;
      int[] aint1 = null;
      switch (this.typeEffect) {
         case 16:
            b0 = 26;
            if (this.typeSub == 0) {
               aint = new int[]{7};
               aint1 = new int[]{28};
            }

            if (this.typeSub == 1) {
               aint = new int[]{2};
               aint1 = new int[]{23};
            }
            break;
         case 17:
            b0 = 25;
            aint = new int[]{2};
            aint1 = new int[]{16};
            break;
         case 18:
            b0 = 24;
            aint = new int[1];
            aint1 = new int[]{9};
            break;
         case 19:
            b0 = 25;
            aint = new int[1];
            aint1 = new int[]{14};
            break;
         case 20:
            b0 = 26;
            aint = new int[1];
            aint1 = new int[]{21};
            break;
         case 21:
            b0 = 24;
            aint = new int[]{1};
            aint1 = new int[]{10};
            break;
         case 22:
            b0 = 25;
            aint = new int[]{1};
            aint1 = new int[]{15};
            break;
         case 23:
            b0 = 26;
            aint = new int[]{1};
            aint1 = new int[]{22};
            break;
         case 24:
            b0 = 24;
            aint = new int[]{2, 3, 4};
            aint1 = new int[]{11, 12, 13};
            break;
         case 25:
            b0 = 25;
            aint = new int[]{3, 4, 5, 6};
            aint1 = new int[]{17, 18, 19, 20};
            break;
         case 26:
            b0 = 26;
            byte b1 = 0;
            byte b2 = 0;
            if (this.typeSub == 0) {
               b1 = 4;
               b2 = 25;
            } else if (this.typeSub == 1) {
               b1 = 5;
               b2 = 26;
            } else if (this.typeSub == 2) {
               b1 = 6;
               b2 = 27;
            }

            aint = new int[]{b1, 3};
            aint1 = new int[]{b2, 24};
      }

      if (aint != null && aint1 != null) {
         this.fra_skill = new FrameImage[aint.length];

         for (int i = 0; i < aint.length; i++) {
            FrameImage frameimage;
            if ((frameimage = mSystem.getFrameImage("Skills_" + b0 + "_" + this.levelSkill + "_" + aint[i])) == null) {
               frameimage = new FrameImage(aint1[i]);
            }

            if (frameimage != null) {
               this.fra_skill[i] = frameimage;
            }
         }
      }
   }

   public void createProjectiles() {
      this.x = this.charUse.cx + 20 * this.charUse.cdir;
      this.stepDelay = this.timeRemove / 15;
      if (this.target != null) {
         for (int i = 0; i < 15; i++) {
            Point point;
            (point = new Point()).fraImgEff = this.fra_skill[0];
            point.fraImgSubEff = this.fra_skill[2];
            point.x = this.x;
            point.y = this.y;
            if (this.target != null) {
               point.toX = this.target.x;
               point.toY = this.target.y;
               if (this.range > 0) {
                  point.toX = point.toX + Res.random_Am(0, this.range);
                  point.toY = point.toY + Res.random_Am(0, this.range);
               }
            }

            this.speed = Res.random(9, 12);
            if (i == 14) {
               point.fraImgEff = this.fra_skill[1];
               point.fraImgSubEff = this.fra_skill[3];
               point.toX = this.target.x;
               point.toY = this.target.y;
               this.speed = 9;
            }

            point.isStarted = false;
            point.isArrived = false;
            point.isRemove = false;
            int j = this.speed;
            point.speed = j;
            j = point.toX - point.x;
            int k = point.toY - point.y;
            int l = Res.angle(j, k);
            point.dir = point.setFrameAngle(l);
            int i1;
            if ((i1 = Res.getDistance(j, k) / point.speed) == 0) {
               i1 = 1;
            }

            l = j / i1;
            int j1 = k / i1;
            if (l == 0 && j < i1) {
               l = j < 0 ? -1 : 1;
            }

            if (j1 == 0 && k < i1) {
               j1 = k < 0 ? -1 : 1;
            }

            if (Res.abs(l) > Res.abs(j)) {
               l = j;
            }

            if (Res.abs(j1) > Res.abs(k)) {
               j1 = k;
            }

            point.vx = l;
            point.vy = j1;
            this.vecEffEnd.addElement(point);
         }
      } else {
         this.isRemove = true;
      }
   }

   public void createEffect() {
      try {
         int i = this.y;
         int j = this.x;

         try {
            Res.random(3);
         } catch (Exception exception) {
            Res.err("ERR setSoundSkill_END: " + exception.toString());
         }

         switch (this.typeEffect) {
            case 0:
            case 1:
            case 2:
               i = this.typeEffect;
               switch (i) {
                  case 0:
                     this.fraImgSubEff = new FrameImage(4);
                     break;
                  case 1:
                     this.fraImgSubEff = new FrameImage(5);
                     break;
                  case 2:
                     this.fraImgSubEff = new FrameImage(6);
               }

               this.timeLife = 100;
               this.groundY = GameCanvas.h / 3 + 10;
               this.vy = 10;
               this.y1000 = 0;
               this.isAddSub = false;
               return;
            case 3:
               this.createSmokePoints();
               return;
            case 9:
               this.indexColorStar = this.typeSub;
               this.x1000 = this.x * 1000;
               this.y1000 = this.y * 1000;
               this.timeLife = Res.random(4, 6);
               this.speed = 5;
               this.lineMinLen = 10;
               this.lineMaxLen = 20;
               this.create_Star_Line_In(this.speed, this.lineMinLen, this.lineMaxLen, 0);
               return;
            case 10:
            case 11:
               this.createSparkPoints();
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 12:
            case 13:
            case 14:
            case 15:
            default:
               return;
            case 16:
            case 17:
               if (this.typeEffect == 17) {
                  this.x = this.x + (this.dir == 0 ? 0 : -this.fra_skill[0].frameWidth);
                  this.y = this.y - this.fra_skill[0].frameHeight / 2;
               }

               return;
            case 18:
            case 19:
            case 20:
               this.frameSequence = null;
               this.frameSpeed = 3;
               if (this.typeEffect == 18) {
                  if (this.typeSub == 0) {
                     this.frameSequence = new byte[]{0, 0, 0, 1, 1, 1, 2, 2, 2};
                     break;
                  }

                  this.frameSequence = new byte[]{3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6};
               }

               return;
            case 21:
            case 22:
            case 23:
               if (this.charUse != null) {
                  if (this.typeEffect == 21) {
                     this.x = this.charUse.cx - 3 * this.charUse.cdir;
                     this.y = this.charUse.cy;
                     break;
                  }

                  if (this.typeEffect == 22) {
                     this.x = this.charUse.cx + 20 * this.charUse.cdir;
                     this.y = this.charUse.cy - 4;
                     break;
                  }

                  if (this.typeEffect == 23) {
                     this.x = this.charUse.cx;
                     this.y = this.charUse.cy - 50;
                     break;
                  }

                  this.x = this.charUse.cx;
                  this.y = this.charUse.cy;
               }

               return;
            case 24:
               this.effWidth = this.fra_skill[0].frameWidth;
               this.effHeight = this.fra_skill[0].frameHeight;
               this.speed = Res.abs(this.x - this.target.x);
               this.frameSequence = new byte[]{0, 0, 0, 1, 1, 1};
               this.isAddSub = false;
               return;
            case 25:
               this.createProjectiles();
               return;
            case 26:
               this.frameSequence = new byte[]{0, 0, 0, 1, 1, 1, 2, 2, 2};
               this.isAddSub = false;
               this.stepDelay = 10;
               this.x1000 = this.x;
               this.y1000 = this.y + 12;
               this.subOffsetY = 25;
               this.groundY = 19;
               if (this.typeSub == 1) {
                  this.groundY = 21;
               } else if (this.typeSub == 2) {
                  this.groundY = 31;
               }

               this.effHeight = this.fra_skill[1].frameHeight + 50 - this.groundY;
               this.vy = 1;
               this.accelY = 1;
               this.y = this.y1000 - this.effHeight;
               this.radius = 90;
               this.speed = 1;
               this.angle = this.baseAngle = 25;
               this.numHold = 1;
               if (this.listObj != null && this.listObj.length > 0) {
                  this.numHold = this.listObj.length;
               }

               this.angleStep = 360 / this.numHold;
               this.dxHold = new int[this.numHold];
               this.dyHold = new int[this.numHold];
               this.xHold = new int[this.numHold];
               this.yHold = new int[this.numHold];
               GameScr.addEffectEnd(16, 0, this.levelSkill, this.x1000, this.y1000, 1, 0, (short)-1, (Point[])null);
               return;
         }
      } catch (Exception exception1) {
         Res.err("ERR create_Effect: " + exception1.toString());
         this.isRemove = true;
      }
   }

   public final void paint(mGraphics g) {
      try {
         if (this.isRemove || this.f < 0) {
            return;
         }

         switch (this.typeEffect) {
            case 0:
            case 1:
            case 2:
               if (this.fraImgSubEff != null) {
                  this.fraImgSubEff.drawFrame(this.f / 5 % this.fraImgSubEff.nFrame, this.x, this.y, 0, 33, g);
               }

               return;
            case 3:
               mGraphics mgraphicsxxxx = g;
               Effect_End effect_end = this;

               for (int i2 = 0; i2 < effect_end.vecEffEnd.size(); i2++) {
                  Point point;
                  if ((point = (Point)effect_end.vecEffEnd.elementAt(i2)).f - point.delay >= 0 && point.fraImgEff != null) {
                     point.fraImgEff.drawFrame((point.f - point.delay) / 3 % point.fraImgEff.nFrame, point.x, point.y, 0, 3, mgraphicsxxxx);
                  }
               }

               return;
            case 9:
               mGraphics mgraphicsxxx = g;
               Effect_End effect_end1 = this;

               for (int j2 = 0; j2 < effect_end1.vecEffEnd.size(); j2++) {
                  Line line;
                  if ((line = (Line)effect_end1.vecEffEnd.elementAt(j2)) != null) {
                     int l2 = 0;
                     if (j2 / 2 < effect_end1.colorpaint.length) {
                        l2 = effect_end1.colorpaint[j2 / 2];
                     }

                     mgraphicsxxx.setColor(l2);
                     mgraphicsxxx.drawLine(line.x0 / 1000, line.y0 / 1000, line.x1 / 1000, line.y1 / 1000);
                     if (line.is2Line) {
                        mgraphicsxxx.drawLine(line.x0 / 1000 + 1, line.y0 / 1000, line.x1 / 1000 + 1, line.y1 / 1000);
                     }
                  }
               }

               return;
            case 10:
            case 11:
               mGraphics mgraphicsxx = g;
               Effect_End effect_end2 = this;

               for (int k2 = 0; k2 < effect_end2.vecEffEnd.size(); k2++) {
                  Point point1 = (Point)effect_end2.vecEffEnd.elementAt(k2);
                  if (effect_end2.fraImgSubEff != null) {
                     effect_end2.fraImgSubEff.drawFrame(point1.dir, point1.x, point1.y, 0, 3, mgraphicsxx);
                  }
               }
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 12:
            case 13:
            case 14:
            case 15:
            default:
               return;
            case 16:
               if (this.typeSub == 0) {
                  this.paintFirstFrame(g, 33);
                  return;
               }

               this.paintFirstFrame(g, 3);
               return;
            case 17:
               this.paintFirstFrame(g, 0);
               return;
            case 18:
            case 19:
            case 20:
               boolean flag = true;
               if (this.fra_skill[0] != null) {
                  if (this.frameSequence != null) {
                     this.fra_skill[0].drawFrame(this.frameSequence[this.f % this.frameSequence.length], this.x, this.y, this.dirFlip, 33, g);
                     break;
                  }

                  this.fra_skill[0].drawFrame(this.f / this.frameSpeed % this.fra_skill[0].nFrame, this.x, this.y, this.dirFlip, 33, g);
               }

               return;
            case 21:
            case 22:
            case 23:
               boolean flag1 = true;
               if (this.fra_skill[0] != null) {
                  this.fra_skill[0].drawFrame(this.f / this.frameSpeed % this.fra_skill[0].nFrame, this.x, this.y, this.dirFlip, 3, g);
               }

               return;
            case 24:
               if (this.fra_skill != null) {
                  g.setClip(this.x, this.y - this.effHeight / 2, this.effWidth, this.effHeight);
                  FrameImage frameimage3 = this.fra_skill[0];
                  FrameImage frameimage4 = this.fra_skill[1];
                  FrameImage frameimage5 = this.fra_skill[2];
                  byte b2 = this.frameSequence[this.f];
                  int j = this.speed;
                  int k = this.y;
                  int l = this.x;
                  byte b1 = b2;
                  FrameImage frameimage = frameimage5;
                  FrameImage frameimage1 = frameimage4;
                  FrameImage frameimage2 = frameimage3;
                  mGraphics mgraphics = g;
                  int i1 = j;
                  boolean flag2 = false;
                  if (frameimage2 != null && frameimage != null) {
                     flag2 = true;
                     i1 = j - (frameimage2.frameWidth + frameimage.frameWidth);
                  }

                  if (i1 > 0) {
                     int j1 = i1 / frameimage1.frameWidth;
                     if (i1 % frameimage1.frameWidth > 0) {
                        j1++;
                     }

                     if (this.dir == -1) {
                        for (int k1 = 0; k1 < j1; k1++) {
                           int l1;
                           if (k1 == j1 - 1) {
                              if (flag2) {
                                 l1 = l + frameimage.frameWidth;
                              } else {
                                 l1 = l + j - frameimage1.frameWidth;
                              }
                           } else if (flag2) {
                              l1 = l + frameimage.frameWidth + frameimage1.frameWidth + k1 * frameimage1.frameWidth;
                           } else {
                              l1 = l + k1 * frameimage1.frameWidth;
                           }

                           frameimage1.drawFrame(b1, l1, k - frameimage1.frameHeight / 2, 2, 0, mgraphics);
                        }
                     } else {
                        for (int j3 = 0; j3 < j1; j3++) {
                           int k3;
                           if (j3 == j1 - 1) {
                              if (flag2) {
                                 k3 = l + j - (frameimage1.frameWidth + frameimage.frameWidth);
                              } else {
                                 k3 = l + j - frameimage1.frameWidth;
                              }
                           } else if (flag2) {
                              k3 = l + j3 * frameimage1.frameWidth + frameimage2.frameWidth;
                           } else {
                              k3 = l + j3 * frameimage1.frameWidth;
                           }

                           frameimage1.drawFrame(b1, k3, k - frameimage1.frameHeight / 2, 0, 0, mgraphics);
                        }
                     }
                  }

                  if (this.dir == -1) {
                     if (frameimage2 != null) {
                        frameimage2.drawFrame(b1, l + j - frameimage2.frameWidth, k - frameimage2.frameHeight / 2, 2, 0, mgraphics);
                     }

                     if (frameimage != null) {
                        frameimage.drawFrame(b1, l, k - frameimage.frameHeight / 2, 2, 0, mgraphics);
                     }
                  } else {
                     if (frameimage2 != null) {
                        frameimage2.drawFrame(b1, l, k - frameimage2.frameHeight / 2, 0, 0, mgraphics);
                     }

                     if (frameimage != null) {
                        frameimage.drawFrame(b1, l + j - frameimage.frameWidth - 1, k - frameimage.frameHeight / 2, 0, 0, mgraphics);
                     }
                  }

                  GameCanvas.resetTransToCamera(g);
                  if (this.dir == -1 && this.fra_skill[0] != null) {
                     this.fra_skill[0]
                        .drawFrame(
                           this.frameSequence[this.f],
                           this.x + this.effWidth - this.fra_skill[0].frameWidth,
                           this.y - this.fra_skill[0].frameHeight / 2 - 1,
                           2,
                           0,
                           g
                        );
                  }
               }

               return;
            case 25:
               mGraphics mgraphicsx = g;
               Effect_End effect_end3 = this;

               for (int i3 = 0; i3 < effect_end3.vecEffEnd.size(); i3++) {
                  Point point2;
                  if ((point2 = (Point)effect_end3.vecEffEnd.elementAt(i3)).isStarted && !point2.isRemove) {
                     if (!point2.isArrived) {
                        point2.paint_Arrow(mgraphicsx, point2.fraImgEff, 3, false);
                     }

                     if (point2.isArrived) {
                        point2.fraImgSubEff
                           .drawFrame(point2.f / effect_end3.frameSpeed % point2.fraImgSubEff.nFrame, point2.x, point2.y, effect_end3.dirFlip, 3, mgraphicsx);
                     }
                  }
               }

               return;
            case 26:
               if (this.fra_skill != null) {
                  if (this.frameSequence != null) {
                     this.fra_skill[0].drawFrame(this.frameSequence[this.frameIndex], this.x1000, this.y1000, 0, 33, g);
                  }

                  if (this.phase == 1 || this.phase == 2) {
                     byte b0 = 33;
                     int i = this.subOffsetY;
                     if (this.frameSequence2[this.frameIndex2] == 0 || this.frameSequence2[this.frameIndex2] == 1) {
                        b0 = 3;
                        i = 0;
                     }

                     this.fra_skill[1].drawFrame(this.frameSequence2[this.frameIndex2], this.x, this.y + i + this.vy, 0, b0, g);
                  }
               }

               return;
         }
      } catch (Exception exception) {
         Res.err(exception.toString());
         this.isRemove = true;
      }
   }

   public final void update() {
      try {
         this.f++;
         switch (this.typeEffect) {
            case 0:
            case 1:
            case 2:
               this.x = GameCanvas.hw;
               this.y = this.y1000;
               if (this.f > this.timeLife) {
                  this.isRemove = true;
               }

               this.vy++;
               if (this.vy > 15) {
                  this.vy = 15;
               }

               if (this.y1000 + this.vy >= this.groundY) {
                  this.y1000 = this.groundY;
                  if (!this.isAddSub) {
                     this.isAddSub = true;
                     if (this.typeSub != -1) {
                        GameScr.addEffectEnd(this.typeSub, 0, 0, this.x, this.y, this.levelPaint, 0, (short)-1, (Point[])null);
                     }
                  }

                  return;
               }

               this.y1000 = this.y1000 + this.vy;
               break;
            case 3:
               Effect_End effect_end = this;

               for (int i1 = 0; i1 < effect_end.vecEffEnd.size(); i1++) {
                  Point point;
                  (point = (Point)effect_end.vecEffEnd.elementAt(i1)).update();
                  if (point.f - point.delay > point.fraImgEff.nFrame * 3 - 1) {
                     point.f = 0;
                     if (effect_end.typeSub == 0) {
                        point.delay = Res.random(10);
                        byte b0 = 1;
                        if (i1 % 2 == 0) {
                           b0 = -1;
                        }

                        point.x = effect_end.x + Res.random(arrInfoEff[5][0] / 2) * b0;
                        point.y = effect_end.y - Res.random(arrInfoEff[5][1] / 2);
                     }
                  }
               }

               if (effect_end.f >= effect_end.timeLife) {
                  effect_end.isRemove = true;
               }

               return;
            case 9:
               Effect_End effect_end1 = this;

               for (int j1 = 0; j1 < effect_end1.vecEffEnd.size(); j1++) {
                  Line line;
                  Line line1;
                  Line line2 = line1 = line = (Line)effect_end1.vecEffEnd.elementAt(j1);
                  line2.x0 = line2.x0 + line1.vx;
                  line1.x1 = line1.x1 + line1.vx;
                  line1.y0 = line1.y0 + line1.vy;
                  line1.y1 = line1.y1 + line1.vy;
                  line1.f++;
                  if (effect_end1.f >= effect_end1.timeLife) {
                     effect_end1.vecEffEnd.removeElement(line);
                     j1--;
                  }
               }

               if (effect_end1.f >= effect_end1.timeLife) {
                  if (GameCanvas.timeNow - effect_end1.timeBegin >= effect_end1.timeRemove) {
                     effect_end1.vecEffEnd.removeAllElements();
                     effect_end1.isRemove = true;
                     break;
                  }

                  effect_end1.timeLife = Res.random(4, 6);
                  effect_end1.f = 0;
                  effect_end1.create_Star_Line_In(effect_end1.speed, effect_end1.lineMinLen, effect_end1.lineMaxLen, 0);
               }

               return;
            case 10:
            case 11:
               Effect_End effect_end2 = this;

               for (int k1 = 0; k1 < effect_end2.vecEffEnd.size(); k1++) {
                  Point point1;
                  (point1 = (Point)effect_end2.vecEffEnd.elementAt(k1)).update();
                  if (point1.y < effect_end2.sparkMinY) {
                     effect_end2.vecEffEnd.removeElementAt(k1);
                     k1--;
                  }
               }

               if (effect_end2.f >= effect_end2.timeLife) {
                  effect_end2.isRemove = true;
               }
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 12:
            case 13:
            case 14:
            case 15:
            default:
               return;
            case 16:
            case 17:
               if (this.timeRemove > 0) {
                  if (GameCanvas.timeNow - this.timeBegin >= this.timeRemove) {
                     this.isRemove = true;
                     break;
                  }
               } else if (this.f >= this.fra_skill[0].nFrame * this.frameSpeed) {
                  this.isRemove = true;
               }

               return;
            case 18:
            case 19:
            case 20:
               if (this.charUse != null) {
                  this.x = this.charUse.cx;
                  this.y = this.charUse.cy + 13;
               }

               if (this.timeRemove > 0) {
                  if (GameCanvas.timeNow - this.timeBegin >= this.timeRemove) {
                     this.isRemove = true;
                     break;
                  }
               } else if (this.frameSequence != null) {
                  if (this.f > this.frameSequence.length) {
                     this.isRemove = true;
                     break;
                  }
               } else if (this.f >= this.fra_skill[0].nFrame * this.frameSpeed) {
                  this.isRemove = true;
               }

               return;
            case 21:
            case 22:
            case 23:
               if (this.charUse != null) {
                  if (this.typeEffect == 21) {
                     this.x = this.charUse.cx - 3 * this.charUse.cdir;
                     this.y = this.charUse.cy;
                  } else if (this.typeEffect == 22) {
                     this.x = this.charUse.cx + 20 * this.charUse.cdir;
                     this.y = this.charUse.cy - 4;
                  } else if (this.typeEffect == 23) {
                     this.x = this.charUse.cx;
                     this.y = this.charUse.cy - 50;
                  } else {
                     this.x = this.charUse.cx;
                     this.y = this.charUse.cy;
                  }
               }

               if (this.timeRemove > 0) {
                  if (GameCanvas.timeNow - this.timeBegin >= this.timeRemove) {
                     this.isRemove = true;
                     break;
                  }
               } else if (this.f >= this.fra_skill[0].nFrame * this.frameSpeed) {
                  this.isRemove = true;
               }

               return;
            case 24:
               this.frameIndex2++;
               this.effWidth += 20;
               if (this.effWidth > this.speed) {
                  this.effWidth = this.speed;
               }

               this.x = this.charUse.cx + 10;
               this.y = this.charUse.cy - 3;
               if (this.dir == -1) {
                  this.x = this.charUse.cx - this.effWidth - 10;
               }

               if (!this.isAddSub && GameCanvas.timeNow - this.timeBegin >= this.timeRemove) {
                  this.f = 0;
                  this.frameSequence = new byte[]{2, 2, 2, 3, 3, 3};
                  this.isAddSub = true;
               }

               if (this.f > this.frameSequence.length - 1) {
                  if (this.isAddSub) {
                     this.isRemove = true;
                     break;
                  }

                  this.f = 0;
               }

               return;
            case 25:
               Effect_End effect_end3 = this;
               int i = 0;

               for (int l1 = 0; l1 < effect_end3.vecEffEnd.size(); l1++) {
                  Point point2;
                  if (!(point2 = (Point)effect_end3.vecEffEnd.elementAt(l1)).isStarted
                     && GameCanvas.timeNow - effect_end3.timeBegin >= l1 * effect_end3.stepDelay) {
                     point2.isStarted = true;
                     GameScr.addEffectEnd(
                        17, 0, effect_end3.levelSkill, effect_end3.charUse.cx, effect_end3.charUse.cy - 3, 2, effect_end3.dirFlip, (short)-1, (Point[])null
                     );
                     effect_end3.vecEffEnd.size();
                  }

                  if (point2.isStarted && !point2.isRemove) {
                     point2.f++;
                     if (!point2.isArrived) {
                        if (point2.f < 10
                           && l1 == effect_end3.vecEffEnd.size() - 1
                           && effect_end3.charUse != null
                           && !TileMap.tileTypeAt(
                              effect_end3.charUse.cx - (effect_end3.charUse.chw + 1) * effect_end3.charUse.cdir,
                              effect_end3.charUse.cy,
                              effect_end3.charUse.cdir == 1 ? 8 : 4
                           )) {
                           Char c1 = effect_end3.charUse;
                           c1.cx = c1.cx - effect_end3.charUse.cdir;
                        }

                        int i2 = point2.toY;
                        int j2 = point2.toX;
                        int k2 = j2 - point2.x;
                        int l = i2 - point2.y;
                        if (k2 > 1) {
                           k2 = Res.angle(k2, l);
                           point2.dir = point2.setFrameAngle(k2);
                        }

                        if (Res.abs(point2.vx) > 0 && Res.abs(point2.x - j2) >= Res.abs(point2.vx)) {
                           point2.x = point2.x + point2.vx;
                        } else {
                           point2.x = j2;
                           point2.vx = 0;
                        }

                        if (Res.abs(point2.vy) > 0 && Res.abs(point2.y - i2) >= Res.abs(point2.vy)) {
                           point2.y = point2.y + point2.vy;
                        } else {
                           point2.y = i2;
                           point2.vy = 0;
                        }

                        if (point2.x == point2.toX) {
                           point2.isArrived = true;
                           point2.f = 0;
                        }
                     }

                     if (point2.isArrived && point2.f >= effect_end3.frameSpeed * point2.fraImgSubEff.nFrame) {
                        point2.isRemove = true;
                     }
                  }

                  if (point2.isRemove) {
                     i++;
                  }
               }

               if (i == effect_end3.vecEffEnd.size()) {
                  effect_end3.isRemove = true;
               }

               return;
            case 26:
               if (this.phase == 0) {
                  this.frameIndex++;
                  if (this.frameIndex > this.frameSequence.length - 1) {
                     this.frameIndex = this.frameSequence.length - 1;
                  }

                  if (this.f == this.stepDelay + 4) {
                     GameScr.addEffectEnd(16, 1, this.levelSkill, this.x, this.y, 3, 0, (short)2945, (Point[])null);
                  }

                  if (this.f > this.stepDelay + 4) {
                     this.radius--;
                     if (this.radius < 0) {
                        this.radius = 0;
                        this.f = 0;
                        this.frameIndex2 = 0;
                        this.frameSequence2 = new byte[]{1, 1, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 0, 0, 1, 1, 1, 2};
                        boolean flag = true;
                        Effect_End effect_end5 = this;
                        if (this.listObj != null) {
                           for (int k = 0; k < effect_end5.listObj.length; k++) {
                              if (effect_end5.listObj[k] != null) {
                                 if (effect_end5.listObj[k].type == 0) {
                                    Mob mob;
                                    if ((mob = GameScr.findMobInMap(effect_end5.listObj[k].id)) != null) {
                                       mob.isHide = true;
                                    }
                                 } else {
                                    Point point3 = effect_end5.listObj[k];
                                    Char c0;
                                    if (Char.myCharz().charID == point3.id) {
                                       c0 = Char.myCharz();
                                    } else {
                                       c0 = GameScr.findCharInMap(effect_end5.listObj[k].id);
                                    }

                                    if (c0 != null) {
                                       c0.isHide = true;
                                    }
                                 }
                              }
                           }
                        }

                        this.phase = 1;
                     } else {
                        if (this.speed < 40) {
                           this.speed += 2;
                        }

                        this.angle = this.baseAngle;
                        this.angle = this.angle - this.speed;
                        if (this.angle >= 360) {
                           this.angle -= 360;
                        }

                        if (this.angle < 0) {
                           this.angle += 360;
                        }

                        this.baseAngle = this.angle;
                        Effect_End effect_end4 = this;

                        for (int j = 0; j < effect_end4.dyHold.length; j++) {
                           if (effect_end4.angle >= 360) {
                              effect_end4.angle -= 360;
                           }

                           if (effect_end4.angle < 0) {
                              effect_end4.angle += 360;
                           }

                           effect_end4.dyHold[j] = Res.abs(effect_end4.radius * Res.sin(effect_end4.angle) / 1024);
                           effect_end4.dxHold[j] = Res.abs(effect_end4.radius * Res.cos(effect_end4.angle) / 1024);
                           if (effect_end4.angle < 90) {
                              effect_end4.xHold[j] = effect_end4.x + effect_end4.dxHold[j];
                              effect_end4.yHold[j] = effect_end4.y - effect_end4.dyHold[j];
                           } else if (effect_end4.angle >= 90 && effect_end4.angle < 180) {
                              effect_end4.xHold[j] = effect_end4.x - effect_end4.dxHold[j];
                              effect_end4.yHold[j] = effect_end4.y - effect_end4.dyHold[j];
                           } else if (effect_end4.angle >= 180 && effect_end4.angle < 270) {
                              effect_end4.xHold[j] = effect_end4.x - effect_end4.dxHold[j];
                              effect_end4.yHold[j] = effect_end4.y + effect_end4.dyHold[j];
                           } else {
                              effect_end4.xHold[j] = effect_end4.x + effect_end4.dxHold[j];
                              effect_end4.yHold[j] = effect_end4.y + effect_end4.dyHold[j];
                           }

                           effect_end4.angle = effect_end4.angle - effect_end4.angleStep;
                        }

                        this.setHoldObjects(true);
                     }

                     return;
                  }
               } else if (this.phase == 1) {
                  this.frameIndex2++;
                  if (this.frameIndex2 > this.frameSequence2.length - 1) {
                     this.frameIndex2 = this.frameSequence2.length - 1;
                     if (GameCanvas.gameTick % 2 == 0) {
                        this.accelY++;
                     }

                     this.vy = this.vy + this.accelY;
                     if (this.vy >= this.effHeight - this.fra_skill[0].frameHeight - this.subOffsetY + this.groundY) {
                        this.vy = this.effHeight - this.fra_skill[0].frameHeight - this.subOffsetY + this.groundY;
                        this.f = 0;
                        this.frameIndex2 = 0;
                        this.phase = 2;
                        this.frameSequence2 = new byte[]{3, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5};
                        return;
                     }
                  }
               } else if (this.phase == 2) {
                  this.frameIndex2++;
                  if (this.frameIndex2 > this.frameSequence2.length - 1) {
                     this.phase = 3;
                     this.frameIndex = 0;
                     this.frameSequence = new byte[]{2, 2, 1, 1, 0, 0, 3, 3, 3, 0, 0, 0, 4, 4, 4, 0, 0};
                     return;
                  }
               } else if (this.phase == 3) {
                  this.frameIndex++;
                  if (this.frameIndex > this.frameSequence.length - 1) {
                     this.frameIndex = 0;
                     this.phase = 4;
                     this.frameSequence = new byte[]{
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        3,
                        3,
                        3,
                        0,
                        0,
                        0,
                        4,
                        4,
                        4,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        0,
                        3,
                        3,
                        0,
                        0,
                        4,
                        4
                     };
                     return;
                  }
               } else {
                  this.frameIndex++;
                  if (this.frameIndex > this.frameSequence.length - 1) {
                     this.frameIndex = 0;
                  }

                  if (GameCanvas.timeNow - this.timeBegin >= this.timeRemove) {
                     GameScr.addEffectEnd(16, 0, this.levelSkill, this.x1000, this.y1000, 1, 0, (short)-1, (Point[])null);
                     this.setHoldObjects(false);
                     this.isRemove = true;
                  }
               }

               return;
         }
      } catch (Exception exception) {
         Res.err("ERR update: " + exception.toString());
         this.isRemove = true;
      }
   }
}
