package nro.effect;

import nro.GameCanvas;
import nro.gfx.SmallImage;
import nro.gfx.SoundMn;
import nro.gfx.mGraphics;
import nro.model.Char;
import nro.model.IMapObject;
import nro.screen.GameScr;
import nro.util.MyVector;
import nro.util.Res;

public final class PlayerDart {
   public MyVector darts = new MyVector("vDARTS");
   public int dx = 0;
   public int dy = 0;
   public boolean isSpeedUp = false;
   public boolean isActive = true;
   public SkillPaint skillPaint;
   public Char charBelong;
   public DartInfo info;
   public int va;
   public int x;
   public int y;
   public int angle;
   public int vx;
   public int vy;
   public int life;

   public final void paint(mGraphics g) {
      if (this.isActive) {
         int i = MonsterDart.findDirIndexFromAngle(360 - this.angle);
         byte b0 = MonsterDart.frame[i];
         i = MonsterDart.transform[i];

         for (int j = this.darts.size() / 2; j < this.darts.size(); j++) {
            SmallDart smalldart = (SmallDart)this.darts.elementAt(j);
            SmallImage.drawSmallImage(g, this.info.tailBorder[smalldart.index], smalldart.x, smalldart.y, 0, 3);
         }

         int k = GameCanvas.gameTick % this.info.headBorder.length;
         SmallImage.drawSmallImage(g, this.info.headBorder[k][b0], this.x, this.y, i, 3);

         for (int l = 0; l < this.darts.size(); l++) {
            SmallDart smalldart1 = (SmallDart)this.darts.elementAt(l);
            SmallImage.drawSmallImage(g, this.info.tail[smalldart1.index], smalldart1.x, smalldart1.y, 0, 3);
         }

         SmallImage.drawSmallImage(g, this.info.head[k][b0], this.x, this.y, i, 3);

         for (int i1 = 0; i1 < this.darts.size(); i1++) {
            SmallDart smalldart2 = (SmallDart)this.darts.elementAt(i1);
            if (Res.abs(MonsterDart.r.nextInt(100)) < this.info.xdPercent) {
               SmallImage.drawSmallImage(
                  g, GameCanvas.gameTick % 2 == 0 ? this.info.xd2[smalldart2.index] : this.info.xd1[smalldart2.index], smalldart2.x, smalldart2.y, 0, 3
               );
            }
         }

         g.setColor(16711680);
      }
   }

   public final void update() {
      if (this.isActive) {
         if (this.charBelong.mobFocus == null && this.charBelong.charFocus == null) {
            this.endMe();
         } else {
            IMapObject imapobject;
            if (this.charBelong.mobFocus == null) {
               imapobject = this.charBelong.charFocus;
            } else {
               imapobject = this.charBelong.mobFocus;
            }

            for (int i = 0; i < this.info.nUpdate; i++) {
               if (this.info.tail.length > 0) {
                  this.darts.addElement(new SmallDart(this.x, this.y));
               }

               int j = this.charBelong.getX() > imapobject.getX() ? 10 : -10;
               this.dx = imapobject.getX() + j - this.x;
               this.dy = imapobject.getY() - imapobject.getH() / 2 - this.y;
               this.life++;
               if (Res.abs(this.dx) < 20 && Res.abs(this.dy) < 20) {
                  if (this.charBelong.charFocus != null && this.charBelong.charFocus.me) {
                     this.charBelong.charFocus.doInjure(this.charBelong.charFocus.damHP, 0L, this.charBelong.charFocus.isCrit, this.charBelong.charFocus.isMob);
                  }

                  this.endMe();
                  return;
               }

               if (Math.abs((j = Res.angle(this.dx, this.dy)) - this.angle) < 90 || this.dx * this.dx + this.dy * this.dy > 4096) {
                  if (Math.abs(j - this.angle) < 15) {
                     this.angle = j;
                  } else if ((j - this.angle < 0 || j - this.angle >= 180) && j - this.angle >= -180) {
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
               j = this.dx >> 10;
               this.x += j;
               this.dx &= 1023;
               this.dy = this.dy + this.vy;
               j = this.dy >> 10;
               this.y += j;
               this.dy &= 1023;
            }

            for (int k = 0; k < this.darts.size(); k++) {
               SmallDart smalldart;
               (smalldart = (SmallDart)this.darts.elementAt(k)).index++;
               if (smalldart.index >= this.info.tail.length) {
                  this.darts.removeElementAt(k);
               }
            }
         }
      }
   }

   public void endMe() {
      Res.outz("END ME!");
      if (!this.charBelong.isUseSkillAfterCharge && this.x >= GameScr.cmx && this.x <= GameScr.cmx + GameCanvas.w) {
         SoundMn.gI();
      }

      this.charBelong.setAttack();
      if (this.charBelong.isUseSkillAfterCharge) {
         this.charBelong.isUseSkillAfterCharge = false;
         if (this.charBelong.isLockMove && this.charBelong.me && this.charBelong.statusMe != 14 && this.charBelong.statusMe != 5) {
            this.charBelong.isLockMove = false;
         }

         if (this.charBelong.cgender == 2) {
            int i;
            if (this.charBelong.me) {
               i = Char.myCharz().myskill.skillId;
            } else {
               i = this.charBelong.skillTemplateId;
            }

            if (i < 77 || i > 83) {
               GameScr.gI().activeSuperPower(this.x, this.y);
            }
         } else {
            GameScr.gI().activeSuperPower(this.x, this.y);
         }
      }

      this.charBelong.dart = null;
      this.charBelong.isCreateDark = false;
      this.charBelong.skillPaint = null;
      this.charBelong.skillPaintRandomPaint = null;
      this.charBelong.stopUseChargeSkill();
   }

   public PlayerDart(Char owner, int dartId, SkillPaint sp, int startX, int startY) {
      this.skillPaint = sp;
      this.charBelong = owner;
      this.info = GameScr.darts[dartId];
      this.va = this.info.va;
      this.x = startX;
      this.y = startY;
      IMapObject imapobject;
      if (owner.mobFocus == null) {
         imapobject = owner.charFocus;
      } else {
         imapobject = owner.mobFocus;
      }

      dartId = Res.angle(imapobject.getX() - startX, imapobject.getY() - startY);
      this.angle = dartId;
      this.vx = this.va * Res.cos(dartId) >> 10;
      this.vy = this.va * Res.sin(dartId) >> 10;
   }
}
