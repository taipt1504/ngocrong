package nro.effect;

import java.util.Random;
import nro.GameCanvas;
import nro.gfx.SmallImage;
import nro.gfx.SoundMn;
import nro.gfx.mGraphics;
import nro.map.TileMap;
import nro.model.Char;
import nro.screen.GameScr;
import nro.util.MyVector;
import nro.util.Res;

public final class MonsterDart extends Effect2 {
   public static Random r = new Random(System.currentTimeMillis());
   public static int[] arrowIndex = new int[]{0, 15, 37, 52, 75, 105, 127, 142, 165, 195, 217, 232, 255, 285, 307, 322, 345, 370};
   public static final int[] transform = new int[]{0, 0, 0, 7, 6, 6, 6, 2, 2, 3, 3, 4, 5, 5, 5, 1};
   public static final byte[] frame = new byte[]{0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0};
   public boolean isBoss = false;
   public MyVector darts = new MyVector("vDarts");
   public int dx = 0;
   public int dy = 0;
   public DartInfo info;
   public int x;
   public int y;
   public long dame;
   public long dameMp;
   public Char c;
   public int va;
   public int angle;
   public int vx;
   public int vy;
   public int life;

   public final void paint(mGraphics g) {
      int i = findDirIndexFromAngle(360 - this.angle);
      byte b0 = frame[i];
      int j = transform[i];

      for (int k = this.darts.size() / 2; k < this.darts.size(); k++) {
         SmallDart smalldart = (SmallDart)this.darts.elementAt(k);
         SmallImage.drawSmallImage(g, this.info.tailBorder[smalldart.index], smalldart.x, smalldart.y, 0, 3);
      }

      int l = GameCanvas.gameTick % this.info.headBorder.length;
      SmallImage.drawSmallImage(g, this.info.headBorder[l][b0], this.x, this.y, j, 3);

      for (int i1 = 0; i1 < this.darts.size(); i1++) {
         SmallDart smalldart1 = (SmallDart)this.darts.elementAt(i1);
         SmallImage.drawSmallImage(g, this.info.tail[smalldart1.index], smalldart1.x, smalldart1.y, 0, 3);
      }

      SmallImage.drawSmallImage(g, this.info.head[l][b0], this.x, this.y, j, 3);

      for (int j1 = 0; j1 < this.darts.size(); j1++) {
         SmallDart smalldart2 = (SmallDart)this.darts.elementAt(j1);
         if (Res.abs(r.nextInt(100)) < this.info.xdPercent) {
            SmallImage.drawSmallImage(
               g, GameCanvas.gameTick % 2 == 0 ? this.info.xd2[smalldart2.index] : this.info.xd1[smalldart2.index], smalldart2.x, smalldart2.y, 0, 3
            );
         }
      }
   }

   public static int findDirIndexFromAngle(int angleValue) {
      for (int i = 0; i < arrowIndex.length - 1; i++) {
         if (angleValue >= arrowIndex[i] && angleValue <= arrowIndex[i + 1]) {
            if (i >= 16) {
               return 0;
            }

            return i;
         }
      }

      return 0;
   }

   public MonsterDart(int startX, int startY, boolean isBossDart, long damage, long damageMp, Char target, int dartType) {
      this.info = GameScr.darts[dartType];
      this.x = startX;
      this.y = startY;
      this.dame = damage;
      this.dameMp = damageMp;
      this.c = target;
      this.va = this.info.va;
      int i = Res.angle(target.cx - startX, target.cy - startY);
      this.angle = i;
      this.vx = this.va * Res.cos(i) >> 10;
      this.vy = this.va * Res.sin(i) >> 10;
      if (startX >= GameScr.cmx && startX <= GameScr.cmx + GameCanvas.w) {
         SoundMn.gI();
      }
   }

   public static void addMonsterDart(int startX, int startY, boolean isBossDart, long damage, long damageMp, Char target, int dartType) {
      Effect2.vEffect2.addElement(new MonsterDart(startX, startY, isBossDart, damage, damageMp, target, dartType));
   }

   public final void update() {
      for (short short1 = 0; short1 < this.info.nUpdate; short1++) {
         if (this.info.tail.length > 0) {
            this.darts.addElement(new SmallDart(this.x, this.y));
         }

         this.dx = (this.c != null ? this.c.cx : 0) - this.x;
         this.dy = (this.c != null ? this.c.cy : 0) - 10 - this.y;
         short short2 = 60;
         if (TileMap.mapID == 0) {
            short2 = 600;
         }

         this.life++;
         if (this.c != null && (this.c.statusMe == 5 || this.c.statusMe == 14) || this.c == null) {
            this.x = this.x + ((this.c != null ? this.c.cx : 0) - this.x) / 2;
            this.y = this.y + ((this.c != null ? this.c.cy : 0) - this.y) / 2;
         }

         if (Res.abs(this.dx) < 16 && Res.abs(this.dy) < 16 || this.life > short2) {
            if (this.c != null && this.c.charID >= 0 && this.dameMp != -1L) {
               if (this.dameMp != -100L) {
                  this.c.doInjure(this.dame, this.dameMp, false, true);
               } else {
                  ServerEffect.addServerEffect(80, this.c, 1);
               }
            }

            Effect2.vEffect2.removeElement(this);
            if (this.dameMp != -100L) {
               ServerEffect.addServerEffect(81, this.c, 1);
               if (this.x >= GameScr.cmx && this.x <= GameScr.cmx + GameCanvas.w) {
                  SoundMn.gI();
               }
            }
         }

         int i;
         if (Math.abs((i = Res.angle(this.dx, this.dy)) - this.angle) < 90 || this.dx * this.dx + this.dy * this.dy > 4096) {
            if (Math.abs(i - this.angle) < 15) {
               this.angle = i;
            } else if ((i - this.angle < 0 || i - this.angle >= 180) && i - this.angle >= -180) {
               this.angle = Res.fixangle(this.angle - 15);
            } else {
               this.angle = Res.fixangle(this.angle + 15);
            }
         }

         if (this.va < 8192) {
            this.va += 1024;
         }

         this.vx = this.va * Res.cos(this.angle) >> 10;
         this.vy = this.va * Res.sin(this.angle) >> 10;
         this.dx = this.dx + this.vx;
         this.x = this.x + (this.dx >> 10);
         this.dx &= 1023;
         this.dy = this.dy + this.vy;
         this.y = this.y + (this.dy >> 10);
         this.dy &= 1023;
      }

      for (int j = 0; j < this.darts.size(); j++) {
         SmallDart smalldart;
         SmallDart smalldart1 = smalldart = (SmallDart)this.darts.elementAt(j);
         smalldart1.index++;
         if (smalldart.index >= this.info.tail.length) {
            this.darts.removeElementAt(j);
         }
      }
   }
}
