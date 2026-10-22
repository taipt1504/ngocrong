package nro.model;

import nro.GameCanvas;
import nro.effect.EffecMn;
import nro.effect.Effect;
import nro.effect.EffectData;
import nro.gfx.mGraphics;
import nro.screen.GameScr;
import nro.util.Res;
import nro.util.mSystem;

public final class Mabu extends Char {
   public static EffectData effectData;
   public static EffectData effectData1;
   public int tick = 0;
   public int[] skill1 = new int[]{0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5};
   public int[] skill2 = new int[]{0, 0, 6, 6, 7, 7, 8, 8, 9, 9, 9, 9, 9, 10, 10};
   public int[] skill3 = new int[]{0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10, 11, 11, 12, 12};
   public int[] skill4 = new int[]{13, 13, 14, 14, 15, 15, 16, 16};
   public int[][] skills = new int[][]{this.skill1, this.skill2, this.skill3, this.skill4};
   public byte skillID = -1;
   public int pIndex;
   public int yTo;
   public int skillFrame;
   public int footDx;
   public Char[] charAttack;
   public int oldDir;
   public int xTo;
   public boolean addFoot;
   public Char eatChar;
   public Effect effEat;
   public long[] damageAttack;

   public final void paint(mGraphics g) {
      if (this.skillID == -1) {
         super.paint(g);
      } else {
         this.paintShadow(g);
         g.translate(0, GameCanvas.transY);
         this.checkFrameTick(this.skills[this.skillID]);
         if (this.skillID != 0 && this.skillID != 1) {
            effectData1.paintFrame(g, this.skillFrame, super.cx, super.cy + super.yBobMount, super.cdir == 1 ? 0 : 1, 2);
         } else {
            effectData.paintFrame(g, this.skillFrame, super.cx, super.cy + super.yBobMount, super.cdir == 1 ? 0 : 1, 2);
         }

         g.translate(0, -GameCanvas.transY);
      }
   }

   public final void setSkill(byte skillId, short toX, short toY, Char[] targets, long[] damages) {
      this.skillID = skillId;
      this.xTo = toX;
      this.yTo = toY;
      this.oldDir = super.cdir;
      super.cdir = this.xTo > super.cx ? 1 : -1;
      this.charAttack = targets;
      this.damageAttack = damages;
   }

   public Mabu() {
      effectData = null;
      effectData = new EffectData();
      String s = "/x" + mGraphics.zoomLevel + "/effectdata/" + 102 + "/data";

      try {
         effectData.readData2(s);
         effectData.img = mSystem.loadImage("/effectdata/102/img.png");
      } catch (Exception exception1) {
      }

      effectData1 = null;
      effectData1 = new EffectData();
      s = "/x" + mGraphics.zoomLevel + "/effectdata/" + 103 + "/data";

      try {
         effectData1.readData2(s);
         effectData1.img = mSystem.loadImage("/effectdata/103/img.png");
      } catch (Exception exception) {
      }
   }

   public final void checkFrameTick(int[] array) {
      if (this.skillID == 0) {
         if (this.tick == 11) {
            this.addFoot = true;
            EffecMn.addEff(new Effect(19, super.cx, super.cy + 20, 2, 1, -1));
         }

         if (this.tick >= array.length - 1) {
            this.skillID = 2;
            return;
         }
      }

      if (this.skillID == 1 && this.tick == array.length - 1) {
         this.skillID = 3;
         super.cy -= 15;
      } else {
         this.tick++;
         if (this.tick > array.length - 1) {
            this.tick = 0;
         }

         this.skillFrame = array[this.tick];
      }
   }

   public final void update() {
      if (this.eatChar != null) {
         if (this.effEat.t >= 30) {
            Effect effect = this.effEat;
            effect.x = effect.x + (super.cx - this.effEat.x) / 4;
            effect = this.effEat;
            effect.y = effect.y + (super.cy - this.effEat.y) / 4;
            this.eatChar.cx = this.effEat.x;
            this.eatChar.cy = this.effEat.y;
            this.eatChar.isMabuHold = true;
         } else {
            this.effEat.trans = this.effEat.x > this.eatChar.cx ? 1 : 0;
            Effect effect1 = this.effEat;
            effect1.x = effect1.x + (this.eatChar.cx - this.effEat.x) / 3;
            effect1 = this.effEat;
            effect1.y = effect1.y + (this.eatChar.cy - this.effEat.y) / 3;
         }
      }

      if (this.skillID == -1) {
         super.update();
      } else {
         if (this.skillID == 0 && this.addFoot && GameCanvas.gameTick % 2 == 0) {
            this.footDx = this.footDx + (this.xTo > super.cx ? 30 : -30);
            Effect effect2;
            (effect2 = new Effect(103, super.cx + this.footDx, super.cy + 20, 2, 1, -1)).trans = this.xTo > super.cx ? 0 : 1;
            EffecMn.addEff(effect2);
            if (super.cdir == 1 && super.cx + this.footDx >= this.xTo || super.cdir == -1 && super.cx + this.footDx <= this.xTo) {
               this.addFoot = false;
               this.skillID = -1;
               this.footDx = 0;
               this.tick = 0;
               super.cdir = this.oldDir;

               for (int i = 0; i < this.charAttack.length; i++) {
                  this.charAttack[i].doInjure(this.damageAttack[i], 0L, false, false);
               }
            }
         }

         if (this.skillID == 3) {
            this.xTo = this.charAttack[this.pIndex].cx;
            this.yTo = this.charAttack[this.pIndex].cy;
            super.cx = super.cx + (this.xTo - super.cx) / 3;
            super.cy = super.cy + (this.yTo - super.cy) / 3;
            if (GameCanvas.gameTick % 5 == 0) {
               EffecMn.addEff(new Effect(19, super.cx, super.cy, 2, 1, -1));
            }

            if (Res.abs(super.cx - this.xTo) <= 20 && Res.abs(super.cy - this.yTo) <= 20) {
               super.cx = this.xTo;
               super.cy = this.yTo;
               this.charAttack[this.pIndex].doInjure(this.damageAttack[this.pIndex], 0L, false, false);
               this.pIndex++;
               if (this.pIndex == this.charAttack.length) {
                  this.skillID = -1;
                  this.pIndex = 0;
               }
            }
         }
      }
   }

   public final void eat(int charId) {
      this.effEat = new Effect(105, super.cx, super.cy + 20, 2, 1, -1);
      EffecMn.addEff(this.effEat);
      if (charId == Char.myCharz().charID) {
         this.eatChar = Char.myCharz();
      } else {
         this.eatChar = GameScr.findCharInMap(charId);
      }
   }
}
