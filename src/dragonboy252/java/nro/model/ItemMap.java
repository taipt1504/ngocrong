package nro.model;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.effect.ServerEffect;
import nro.gfx.SmallImage;
import nro.gfx.mGraphics;
import nro.map.TileMap;
import nro.screen.GameScr;
import nro.util.Res;
import nro.util.mSystem;

public final class ItemMap implements IMapObject {
   public static Image imageFlare = mSystem.load("/mainImage/myTexture2dflare.png");
   public static Image imageAuraItem1 = mSystem.load("/mainImage/myTexture2ditemaura1.png");
   public static Image imageAuraItem2 = mSystem.load("/mainImage/myTexture2ditemaura2.png");
   public static Image myTexture2ditemaura3 = mSystem.load("/mainImage/myTexture2ditemaura3.png");
   public int itemMapID;
   public ItemTemplate template;
   public int x;
   public int y;
   public int xEnd;
   public int yEnd;
   public int vx;
   public int vy;
   public int curDot;
   public int xO;
   public int playerId;
   public int iDot;
   public int iAngle;
   public int yO;
   public int rO;
   public int[] yArg;
   public int[] xDot;
   public byte status;
   public int[] yDot;
   public int[] xArg;
   public int angle;
   public int countAura;

   public final int getW() {
      return 20;
   }

   public final int getY() {
      return this.y;
   }

   public final void stopMoving() {
   }

   public ItemMap(short itemMapId, short itemTemplateId, int fromX, int fromY, int toX, int toY) {
      this.itemMapID = itemMapId;
      this.template = ItemTemplates.get(itemTemplateId);
      this.x = toX;
      this.y = fromY;
      this.xEnd = toX;
      this.yEnd = toY;
      this.vx = toX - fromX >> 2;
      this.vy = 5;
   }

   public boolean isAuraItem() {
      boolean flag;
      if (this.template.type == 22) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public final boolean isInvisible() {
      return false;
   }

   public ItemMap(int ownerId, short itemMapId, short itemTemplateId, int pointX, int pointY, short radius) {
      this.itemMapID = itemMapId;
      this.template = ItemTemplates.get(itemTemplateId);
      this.x = this.xEnd = pointX;
      this.y = this.yEnd = pointY;
      this.status = 1;
      this.playerId = ownerId;
      if (this.isAuraItem()) {
         this.rO = radius;
         this.xO = this.x;
         this.yO = this.y;
         this.iDot = 120;
         this.angle = 0;
         if (!GameCanvas.lowGraphic) {
            this.iAngle = 360 / this.iDot;
            this.xArg = new int[this.iDot];
            this.yArg = new int[this.iDot];
            this.xDot = new int[this.iDot];
            this.yDot = new int[this.iDot];
            this.setDotPosition();
         }
      }
   }

   public void setDotPosition() {
      if (!GameCanvas.lowGraphic) {
         for (int i = 0; i < this.yArg.length; i++) {
            this.yArg[i] = Res.abs(this.rO * Res.sin(this.angle) / 1024);
            this.xArg[i] = Res.abs(this.rO * Res.cos(this.angle) / 1024);
            if (this.angle < 90) {
               this.xDot[i] = this.xO + this.xArg[i];
               this.yDot[i] = this.yO - this.yArg[i];
            } else if (this.angle >= 90 && this.angle < 180) {
               this.xDot[i] = this.xO - this.xArg[i];
               this.yDot[i] = this.yO - this.yArg[i];
            } else if (this.angle >= 180 && this.angle < 270) {
               this.xDot[i] = this.xO - this.xArg[i];
               this.yDot[i] = this.yO + this.yArg[i];
            } else {
               this.xDot[i] = this.xO + this.xArg[i];
               this.yDot[i] = this.yO + this.yArg[i];
            }

            this.angle = this.angle + this.iAngle;
         }
      }
   }

   public final void paint(mGraphics g) {
      if (this.isAuraItem()) {
         g.drawImage(TileMap.bong, this.x + 3, this.y, 3);
         if (this.status <= 0) {
            if (this.countAura < 10) {
               g.drawImage(imageAuraItem1, this.x, this.y + this.status + 3, 33);
            } else {
               g.drawImage(imageAuraItem2, this.x, this.y + this.status + 3, 33);
            }
         } else if (this.countAura < 10) {
            g.drawImage(imageAuraItem1, this.x, this.y + 3, 33);
         } else {
            g.drawImage(imageAuraItem2, this.x, this.y + 3, 33);
         }

         mGraphics mgraphics = g;
         ItemMap itemmap = this;
         if (!GameCanvas.lowGraphic && this.isAuraItem()) {
            for (int i = 0; i < itemmap.yArg.length; i++) {
               if (itemmap.curDot == i) {
                  if (itemmap.countAura <= 20) {
                     mgraphics.drawImage(myTexture2ditemaura3, itemmap.xDot[i], itemmap.yDot[i] + 3, 33);
                  } else {
                     SmallImage.drawSmallImage(mgraphics, itemmap.template.iconID, itemmap.xDot[i], itemmap.yDot[i] + 3, 0, 33);
                  }
               }
            }
         }
      } else if (!this.isAuraItem()) {
         if (GameCanvas.gameTick % 4 == 0) {
            g.drawImage(imageFlare, this.x, this.y + this.status + 13, 33);
         }

         if (this.status <= 0) {
            SmallImage.drawSmallImage(g, this.template.iconID, this.x, this.y + this.status + 3, 0, 33);
         } else {
            SmallImage.drawSmallImage(g, this.template.iconID, this.x, this.y + 3, 0, 33);
         }

         if (Char.myCharz().itemFocus != null && Char.myCharz().itemFocus.equals(this) && this.status != 2) {
            g.drawRegion(Mob.imgHP, 0, 24, 9, 6, 0, this.x, this.y - 17, 3);
         }
      }
   }

   public final int getX() {
      return this.x;
   }

   public final void setPoint(int toX, int toY) {
      this.xEnd = toX;
      this.yEnd = toY;
      this.vx = toX - this.x >> 2;
      this.vy = toY - this.y >> 2;
      this.status = 2;
   }

   public final int getH() {
      return 20;
   }

   public final void update() {
      if (this.status == 2 && this.x == this.xEnd && this.y == this.yEnd) {
         GameScr.vItemMap.removeElement(this);
         if (Char.myCharz().itemFocus != null && Char.myCharz().itemFocus.equals(this)) {
            Char.myCharz().itemFocus = null;
         }
      } else {
         if (this.status <= 0) {
            this.status = (byte)(this.status - 4);
            if (this.status < -12) {
               this.y -= 12;
               this.status = 1;
            }
         } else {
            if (this.vx == 0) {
               this.x = this.xEnd;
            }

            if (this.vy == 0) {
               this.y = this.yEnd;
            }

            if (this.x != this.xEnd) {
               this.x = this.x + this.vx;
               if (this.vx > 0 && this.x > this.xEnd || this.vx < 0 && this.x < this.xEnd) {
                  this.x = this.xEnd;
               }
            }

            if (this.y != this.yEnd) {
               this.y = this.y + this.vy;
               if (this.vy > 0 && this.y > this.yEnd || this.vy < 0 && this.y < this.yEnd) {
                  this.y = this.yEnd;
               }
            }
         }

         if (this.isAuraItem()) {
            this.curDot++;
            this.countAura++;
            if (this.countAura >= 40) {
               this.countAura = 0;
            }

            if (this.curDot >= this.iDot) {
               this.curDot = 0;
            }

            if (this.curDot % 10 == 0 && !GameCanvas.lowGraphic) {
               ServerEffect.addServerEffect(114, this.x - 5, this.y - 30, 1);
            }
         }
      }
   }
}
