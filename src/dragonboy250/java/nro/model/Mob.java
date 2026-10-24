package nro.model;

import nro.mod.TaiptMod;
import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.effect.EffecMn;
import nro.effect.Effect;
import nro.effect.EffectData;
import nro.effect.MonsterDart;
import nro.effect.ServerEffect;
import nro.gfx.SmallImage;
import nro.gfx.SoundMn;
import nro.gfx.mGraphics;
import nro.map.TileMap;
import nro.mod.auto.ReduceGraphics;
import nro.net.Controller;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.MyVector;
import nro.util.Res;
import nro.util.mSystem;

public class Mob implements IMapObject {
   public static MyVector lastMob = new MyVector("lastMob");
   public static MyVector newMob = new MyVector("newMob");
   public static Image imgHP = mSystem.load("/mainImage/myTexture2dmobHP.png");
   public static MobTemplate[] arrMobTemplate;
   public boolean isFreez = false;
   public int dir = 1;
   public int dirV = 1;
   public MyVector vMobMove = new MyVector("vMobMove");
   public boolean isMafuba = false;
   public boolean isShadown = true;
   public boolean isBusyAttackSomeOne = true;
   public int[] stand = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1};
   public int[] move = new int[]{1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 2, 2, 2};
   public int[] moveFast = new int[]{1, 1, 2, 2, 3, 3, 2};
   public int[] attack1 = new int[]{4, 5, 6};
   public int[] attack2 = new int[]{7, 8, 9};
   public int[] hurt = new int[1];
   public int unusedMobParam = 24;
   public int per = 100;
   public int per_tem = 100;
   public int offset = 0;
   public boolean isHide = false;
   public boolean isDisable;
   public int[][] frameArr;
   public boolean isFire;
   public boolean isDontMove;
   public boolean isIce;
   public boolean isWind;
   public int sys;
   public int mobId;
   public int templateId;
   public long hp;
   public int x;
   public int xFirst;
   public int y;
   public int yFirst;
   public int status;
   public long maxHp;
   public byte levelBoss;
   public boolean isDie;
   public int xSd;
   public int ySd;
   public int freezeTick;
   public long last;
   public int forceWait;
   public int yMFB;
   public Mob mobToAttack;
   public int p1;
   public int fy;
   public int p3;
   public boolean isBoss;
   public int tick;
   public int xMFB;
   public boolean blindEff;
   public Char cFocus;
   public int shadowCount;
   public Char injureBy;
   public long dame;
   public boolean isShadowFall;
   public boolean wy;
   public boolean isMobMe;
   public boolean isHintFocus;
   public boolean sleepEff;
   public int flyCount;
   public short smallBody;
   public int p2;
   public Image imgHPtem;
   public boolean changBody;
   public int frame;
   public int seconds;
   public int timeStatus;
   public long dameMp;
   public int h;
   public int typeSuperEff;
   public int holdEffID;
   public int w;

   public void updateMobAttack() {
      int[] aint = this.p3 == 0 ? this.attack1 : this.attack2;
      if (this.tick < aint.length) {
         this.checkFrameTick(aint);
         if (this.x >= GameScr.cmx && this.x <= GameScr.cmx + GameCanvas.w && this.p3 == 0 && GameCanvas.gameTick % 2 == 0) {
            SoundMn.gI();
         }
      }

      if (this.p1 == 0) {
         int i = this.cFocus != null ? this.cFocus.cx : this.mobToAttack.x;
         int j = this.cFocus != null ? this.cFocus.cy : this.mobToAttack.y;
         if (!this.isNewMod()) {
            if (this.x > this.xFirst + arrMobTemplate[this.templateId].rangeMove) {
               this.p1 = 1;
            }

            if (this.x < this.xFirst - arrMobTemplate[this.templateId].rangeMove) {
               this.p1 = 1;
            }
         }

         if ((arrMobTemplate[this.templateId].type == 4 || arrMobTemplate[this.templateId].type == 5) && !this.isDontMove) {
            this.y = this.y + (j - this.y) / 20;
         }

         this.p2++;
         if (this.p2 > aint.length - 1 || this.p1 == 1) {
            this.p1 = 1;
            if (this.p3 == 0) {
               if (this.cFocus != null) {
                  this.cFocus.doInjure(this.dame, this.dameMp, false, true);
               } else {
                  this.mobToAttack.setInjure();
               }

               this.isBusyAttackSomeOne = false;
            } else {
               if (this.cFocus != null) {
                  MonsterDart.addMonsterDart(
                     this.x + this.dir * this.w, this.y, this.checkIsBoss(), this.dame, this.dameMp, this.cFocus, this.getTemplate().dartType
                  );
               } else {
                  Char c0;
                  (c0 = new Char()).cx = this.mobToAttack.x;
                  c0.cy = this.mobToAttack.y;
                  c0.charID = -100;
                  MonsterDart.addMonsterDart(this.x + this.dir * this.w, this.y, this.checkIsBoss(), this.dame, this.dameMp, c0, this.getTemplate().dartType);
               }

               this.isBusyAttackSomeOne = false;
            }
         }

         this.dir = this.x < i ? 1 : -1;
      } else if (this.p1 == 1 && this.tick == aint.length) {
         this.status = 2;
         this.p1 = 0;
         this.p2 = 0;
         this.tick = 0;
      }

      if (this.tick == 5 && this.cFocus != null && this.cFocus.charID == Char.myCharz().charID) {
         if (this.templateId == 88 && this.p3 != 0) {
            GameScr.shock_scr = 2;
         }

         if (this.templateId == 89) {
            GameScr.shock_scr = 2;
         }
      }
   }

   public void updateMobWalk() {
      try {
         if (this.isDisable) {
            this.status = 1;
            this.p2 = this.injureBy.cdir << 3;
            this.p1 = -5;
            this.p3 = 0;
         }

         if (this.isIce) {
            return;
         }

         if (this.isDontMove || this.isWind || TaiptMod.freezeMobs) {
            if (TaiptMod.freezeMobs && !this.isMobMe) {
               this.x = this.xFirst;
               this.y = this.yFirst;
            }

            this.checkFrameTick(this.stand);
            return;
         }

         switch (arrMobTemplate[this.templateId].type) {
            case 0:
               if (!this.isNewModStand()) {
                  this.frame = 0;
                  return;
               }

               this.frame = this.stand[GameCanvas.gameTick % this.stand.length];
               break;
            case 1:
            case 2:
            case 3:
               byte b0 = arrMobTemplate[this.templateId].speed;
               if (arrMobTemplate[this.templateId].speed == 1) {
                  if (GameCanvas.gameTick % 2 == 1) {
                     return;
                  }
               } else if (b0 > 2) {
                  b0 = (byte)(b0 + this.mobId % 2);
               } else if (GameCanvas.gameTick % 2 == 1) {
                  b0--;
               }

               this.x = this.x + b0 * this.dir;
               if (this.x > this.xFirst + arrMobTemplate[this.templateId].rangeMove) {
                  this.dir = -1;
               } else if (this.x < this.xFirst - arrMobTemplate[this.templateId].rangeMove) {
                  this.dir = 1;
               }

               if (Res.abs(this.x - Char.myCharz().cx) < 40 && Res.abs(this.x - this.xFirst) < arrMobTemplate[this.templateId].rangeMove) {
                  this.dir = this.x > Char.myCharz().cx ? -1 : 1;
                  if (Res.abs(this.x - Char.myCharz().cx) < 20) {
                     this.x = this.x - this.dir * 10;
                  }

                  this.status = 2;
                  this.forceWait = 20;
               }

               this.checkFrameTick(this.w > 30 ? this.move : this.moveFast);
               return;
            case 4:
               byte b1 = (byte)(arrMobTemplate[this.templateId].speed + this.mobId % 2);
               this.x = this.x + b1 * this.dir;
               if (GameCanvas.gameTick % 10 > 2) {
                  this.y = this.y + b1 * this.dirV;
               }

               if (this.x > this.xFirst + arrMobTemplate[this.templateId].rangeMove) {
                  this.dir = -1;
                  this.status = 2;
                  this.forceWait = GameCanvas.gameTick % 20 + 20;
                  this.p1 = 0;
               } else if (this.x < this.xFirst - arrMobTemplate[this.templateId].rangeMove) {
                  this.dir = 1;
                  this.status = 2;
                  this.forceWait = GameCanvas.gameTick % 20 + 20;
                  this.p1 = 0;
               }

               if (this.y > this.yFirst + 24) {
                  this.dirV = -1;
               } else if (this.y < this.yFirst - (20 + GameCanvas.gameTick % 10)) {
                  this.dirV = 1;
               }

               this.checkFrameTick(this.move);
               return;
            case 5:
               byte b2 = (byte)(arrMobTemplate[this.templateId].speed + this.mobId % 2);
               this.x = this.x + b2 * this.dir;
               b2 = (byte)(b2 + (GameCanvas.gameTick + this.mobId) % 2);
               if (GameCanvas.gameTick % 10 > 2) {
                  this.y = this.y + b2 * this.dirV;
               }

               if (this.x > this.xFirst + arrMobTemplate[this.templateId].rangeMove) {
                  this.dir = -1;
                  this.status = 2;
                  this.forceWait = GameCanvas.gameTick % 20 + 20;
                  this.p1 = 0;
               } else if (this.x < this.xFirst - arrMobTemplate[this.templateId].rangeMove) {
                  this.dir = 1;
                  this.status = 2;
                  this.forceWait = GameCanvas.gameTick % 20 + 20;
                  this.p1 = 0;
               }

               if (this.y > this.yFirst + 24) {
                  this.dirV = -1;
               } else if (this.y < this.yFirst - (20 + GameCanvas.gameTick % 10)) {
                  this.dirV = 1;
               }

               if (!TileMap.tileTypeAt(this.x, this.y, 2)) {
                  break;
               }

               if (GameCanvas.gameTick % 10 > 5) {
                  this.y = TileMap.tileYofPixel(this.y);
                  this.status = 4;
                  this.p1 = 0;
                  this.dirV = -1;
                  return;
               }

               this.dirV = -1;
            default:
               return;
         }
      } catch (Exception exception) {
      }
   }

   public boolean isNewMod() {
      return this.templateId >= 73 && !this.isNewModStand();
   }

   public int getW() {
      return this.w;
   }

   public final MobTemplate getTemplate() {
      return arrMobTemplate[this.templateId];
   }

   public void startDie() {
      this.hp = 0L;
      this.isDisable = true;
      this.hp = 0L;
      this.status = 1;
      this.p1 = -3;
      this.p2 = -this.dir;
      this.p3 = 0;
   }

   public static BigBoss2 getBigBoss2() {
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob mob;
         if ((mob = (Mob)GameScr.vMob.elementAt(i)) instanceof BigBoss2) {
            return (BigBoss2)mob;
         }
      }

      return null;
   }

   public final void getData() {
      if (arrMobTemplate[this.templateId].data == null) {
         arrMobTemplate[this.templateId].data = new EffectData();
         String s = "/Mob/" + this.templateId;
         if ("".getClass().getResourceAsStream(s) != null) {
            arrMobTemplate[this.templateId].data.readData(s + "/data");
            arrMobTemplate[this.templateId].data.img = mSystem.load(s + "/img.png");
         } else {
            Service.gI().requestModTemplate(this.templateId);
         }

         if (lastMob.size() > 15) {
            arrMobTemplate[Integer.parseInt((String)lastMob.elementAt(0))].data = null;
            lastMob.removeElementAt(0);
         }

         lastMob.addElement(String.valueOf(this.templateId));
      } else {
         this.w = arrMobTemplate[this.templateId].data.width;
         this.h = arrMobTemplate[this.templateId].data.height;
      }
   }

   public static BachTuoc getBachTuoc() {
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob mob;
         if ((mob = (Mob)GameScr.vMob.elementAt(i)) instanceof BachTuoc) {
            return (BachTuoc)mob;
         }
      }

      return null;
   }

   public boolean isUpdate() {
      if (arrMobTemplate[this.templateId] == null) {
         return false;
      } else {
         return arrMobTemplate[this.templateId].data == null ? false : this.status != 0;
      }
   }

   public int getX() {
      return this.x;
   }

   public void removeHoldEff() {
      if (this.holdEffID != 0) {
         this.holdEffID = 0;
      }
   }

   public Mob(
      int id,
      boolean disable,
      boolean dontMove,
      boolean fire,
      boolean ice,
      boolean wind,
      int mobTemplateId,
      int mobSys,
      long mobHp,
      byte mobLevel,
      long mobMaxHp,
      short pointX,
      short pointY,
      byte mobStatus,
      byte bossLevel
   ) {
      byte[] abyte = new byte[]{-1, 1};
      this.isDisable = false;
      this.frameArr = new int[][]{
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1}
      };
      this.isFire = true;
      this.isDontMove = dontMove;
      this.isIce = ice;
      this.isWind = wind;
      this.sys = mobSys;
      this.mobId = id;
      this.templateId = mobTemplateId;
      this.hp = mobHp;
      this.xFirst = this.x = pointX;
      this.yFirst = this.y = pointY;
      this.status = mobStatus;
      if (mobTemplateId != 70) {
         checkData();
         this.getData();
      }

      if (!isExistNewMob(String.valueOf(mobTemplateId))) {
         newMob.addElement(String.valueOf(mobTemplateId));
      }

      this.maxHp = mobMaxHp;
      this.levelBoss = bossLevel;
      this.updateHp_bar();
      this.isDie = false;
      this.xSd = pointX;
      this.ySd = pointY;
      if (this.isNewModStand()) {
         this.stand = new int[]{0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2};
         this.move = new int[]{0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2};
         this.moveFast = new int[]{0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2};
         this.attack1 = new int[]{3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5};
         this.attack2 = new int[]{3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5};
      } else if (this.isNewMod()) {
         this.stand = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1};
         this.move = new int[]{1, 1, 1, 1, 2, 2, 2, 2, 1, 1, 1, 1, 3, 3, 3, 3};
         this.moveFast = new int[]{1, 1, 2, 2, 1, 1, 3, 3};
         this.attack1 = new int[]{4, 4, 4, 5, 5, 5, 6, 6, 6, 6, 6};
         this.attack2 = new int[]{7, 7, 7, 8, 8, 8, 9, 9, 9, 9, 9};
      } else if (this.isSpecial()) {
         this.stand = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1};
         this.move = new int[]{2, 2, 3, 3, 2, 2, 4, 4, 2, 2, 3, 3, 2, 2, 4, 4};
         this.moveFast = new int[]{2, 2, 3, 3, 2, 2, 4, 4};
         this.attack1 = new int[]{5, 6, 7, 8, 9, 10, 11, 12};
         this.attack2 = new int[]{5, 12, 13, 14};
      } else {
         this.stand = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1};
         this.move = new int[]{1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 2, 2, 2};
         this.moveFast = new int[]{1, 1, 2, 2, 3, 3, 2};
         this.attack1 = new int[]{4, 5, 6};
         this.attack2 = new int[]{7, 8, 9};
      }

      Res.outz("MOB ID= " + id);
   }

   public void checkFrameTick(int[] array) {
      if (this.tick > array.length - 1) {
         this.tick = 0;
      }

      this.frame = array[this.tick];
      this.tick++;
   }

   public int getY() {
      return this.y;
   }

   public Mob() {
      byte[] abyte = new byte[]{-1, 1};
      this.isDisable = false;
      this.frameArr = new int[][]{
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1}
      };
      this.isFire = true;
   }

   public int getH() {
      return this.h;
   }

   public boolean isNewModStand() {
      return this.templateId == 76;
   }

   public void removeBlindEff() {
      this.blindEff = false;
   }

   public void updateSuperEff() {
      if (this.typeSuperEff == 0 && GameCanvas.gameTick % 25 == 0) {
         ServerEffect.addServerEffect(114, this, 1);
      }

      if (this.typeSuperEff == 1 && GameCanvas.gameTick % 4 == 0) {
         ServerEffect.addServerEffect(132, this, 1);
      }

      if (this.typeSuperEff == 2 && GameCanvas.gameTick % 7 == 0) {
         ServerEffect.addServerEffect(131, this, 1);
      }
   }

   public boolean isTypeNewMod() {
      return arrMobTemplate[this.templateId].data != null && arrMobTemplate[this.templateId].data.typeData == 2;
   }

   public static boolean isExistNewMob(String id) {
      for (int i = 0; i < newMob.size(); i++) {
         if (((String)newMob.elementAt(i)).equals(id)) {
            return true;
         }
      }

      return false;
   }

   public void clearBody() {
      this.changBody = false;
   }

   public void attackOtherMob(Mob targetMob) {
      this.mobToAttack = targetMob;
      this.isBusyAttackSomeOne = true;
      this.cFocus = null;
      this.p1 = 0;
      this.p2 = 0;
      this.status = 3;
      this.tick = 0;
      this.dir = targetMob.x > this.x ? 1 : -1;
      int i = targetMob.x;
      int j = targetMob.y;
      if (Res.abs(i - this.x) < this.w << 1 && Res.abs(j - this.y) < this.h << 1) {
         if (this.x < i) {
            this.x = i - this.w;
         } else {
            this.x = i + this.w;
         }

         this.p3 = 0;
      } else {
         this.p3 = 1;
      }
   }

   public void removeSleepEff() {
      this.sleepEff = false;
   }

   public void setInjure() {
      if (this.hp > 0L && this.status != 3 && this.status != 7) {
         this.timeStatus = 4;
         this.status = 7;
         if (this.getTemplate().type != 0 && Res.abs(this.x - this.xFirst) < 30) {
            this.x = this.x - 10 * this.dir;
         }
      }
   }

   public void setAttack(Char targetChar) {
      this.isBusyAttackSomeOne = true;
      this.mobToAttack = null;
      this.cFocus = targetChar;
      this.p1 = 0;
      this.p2 = 0;
      this.status = 3;
      this.tick = 0;
      this.dir = targetChar.cx > this.x ? 1 : -1;
      int i = targetChar.cx;
      int j = targetChar.cy;
      if (Res.abs(i - this.x) < this.w << 1 && Res.abs(j - this.y) < this.h << 1) {
         this.p3 = 0;
      } else {
         this.p3 = 1;
      }
   }

   public void paint(mGraphics g) {
      if (!this.isHide) {
         if (this.isMafuba) {
            if (!this.changBody) {
               arrMobTemplate[this.templateId].data.paintFrame(g, this.frame, this.xMFB, this.yMFB, this.dir == 1 ? 0 : 1, 2);
            } else {
               SmallImage.drawSmallImage(g, this.smallBody, this.xMFB, this.yMFB, this.dir == 1 ? 0 : 2, 33);
            }
         } else {
            if (!ReduceGraphics.enabled && this.isShadown && this.status != 0) {
               byte b0 = TileMap.size;
               if (TileMap.tileTypeAt(this.xSd + b0 / 2, this.ySd + 1, 4)) {
                  g.setClip(this.xSd / b0 * b0, (this.ySd - 30) / b0 * b0, b0, 100);
               } else if (TileMap.tileTypeAt((this.xSd - b0 / 2) / b0, (this.ySd + 1) / b0) == 0) {
                  g.setClip(this.xSd / b0 * b0, (this.ySd - 30) / b0 * b0, 100, 100);
               } else if (TileMap.tileTypeAt((this.xSd + b0 / 2) / b0, (this.ySd + 1) / b0) == 0) {
                  g.setClip(this.xSd / b0 * b0, (this.ySd - 30) / b0 * b0, b0, 100);
               } else if (TileMap.tileTypeAt(this.xSd - b0 / 2, this.ySd + 1, 8)) {
                  g.setClip(this.xSd / 24 * b0, (this.ySd - 30) / b0 * b0, b0, 100);
               }

               g.drawImage(TileMap.bong, this.xSd, this.ySd, 3);
               g.setClip(GameScr.cmx, GameScr.cmy - GameCanvas.transY, GameScr.gW, GameScr.gH + 2 * GameCanvas.transY);
            }

            if (this.isPaint() && (this.status != 1 || this.p3 <= 0 || GameCanvas.gameTick % 3 != 0)) {
               g.translate(0, GameCanvas.transY);
               if (!this.changBody) {
                  arrMobTemplate[this.templateId].data.paintFrame(g, this.frame, this.x, this.y + this.fy, this.dir == 1 ? 0 : 1, 2);
               } else {
                  SmallImage.drawSmallImage(g, this.smallBody, this.x, this.y + this.fy - 9, this.dir == 1 ? 0 : 2, 33);
               }

               g.translate(0, -GameCanvas.transY);
               if (Char.myCharz().mobFocus != null && Char.myCharz().mobFocus.equals(this) && this.status != 1 && this.hp > 0L && this.imgHPtem != null) {
                  int k1 = mGraphics.getImageWidth(this.imgHPtem);
                  int i = mGraphics.getImageHeight(this.imgHPtem);
                  int j;
                  int k = j = k1 * this.per / 100;
                  if (this.per_tem >= this.per) {
                     int l = this.per_tem;
                     int i1;
                     if (GameCanvas.gameTick % 6 > 3) {
                        int j1 = this.offset;
                        i1 = j1;
                        this.offset = j1 + 1;
                     } else {
                        i1 = this.offset;
                     }

                     k = k1 * (this.per_tem = l - i1) / 100;
                     if (this.per_tem <= 0) {
                        this.per_tem = 0;
                     }

                     if (this.per_tem < this.per) {
                        this.per_tem = this.per;
                     }

                     if (this.offset >= 3) {
                        this.offset = 3;
                     }
                  }

                  g.drawImage(GameScr.imgHP_tm_xam, this.x - (k1 >> 1), this.y - this.h - 5, 20);
                  g.setColor(16777215);
                  g.fillRect(this.x - (k1 >> 1), this.y - this.h - 5, k, 2);
                  g.drawRegion(this.imgHPtem, 0, 0, j, i, 0, this.x - (k1 >> 1), this.y - this.h - 5, 20);
               }
            }
         }
      }
   }

   public boolean isInvisible() {
      return this.status == 0 || this.status == 1;
   }

   public static NewBoss getNewBoss(byte idBoss) {
      Mob mob;
      return (mob = (Mob)GameScr.vMob.elementAt(idBoss)) instanceof NewBoss ? (NewBoss)mob : null;
   }

   public boolean isSpecial() {
      return this.templateId >= 58 && this.templateId <= 65 || this.templateId == 67 || this.templateId == 68;
   }

   public boolean isPaint() {
      if (this.x < GameScr.cmx) {
         return false;
      } else if (this.x > GameScr.cmx + GameScr.gW) {
         return false;
      } else if (this.y < GameScr.cmy) {
         return false;
      } else if (this.y > GameScr.cmy + GameScr.gH + 30) {
         return false;
      } else if (arrMobTemplate[this.templateId] == null) {
         return false;
      } else if (arrMobTemplate[this.templateId].data == null) {
         return false;
      } else {
         return arrMobTemplate[this.templateId].data.img == null ? false : this.status != 0;
      }
   }

   public void update() {
      if (!this.isMafuba) {
         this.loadNewBossFrames();
         if (this.blindEff && GameCanvas.gameTick % 5 == 0) {
            ServerEffect.addServerEffect(113, this.x, this.y, 1);
         }

         if (this.sleepEff && GameCanvas.gameTick % 10 == 0) {
            EffecMn.addEff(new Effect(41, this.x, this.y, 3, 1, 1));
         }

         if (!GameCanvas.lowGraphic && this.status != 1 && this.status != 0 && !GameCanvas.lowGraphic && GameCanvas.gameTick % (15 + (this.mobId << 1)) == 0) {
            for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
               Char c0;
               if ((c0 = (Char)GameScr.vCharInMap.elementAt(i)) != null && c0.isFlyAndCharge && c0.cf == 32) {
                  Char c1;
                  (c1 = new Char()).cx = c0.cx;
                  c1.cy = c0.cy - c0.ch;
                  if (c0.cgender == 0) {
                     MonsterDart.addMonsterDart(this.x + this.dir * this.w, this.y, this.checkIsBoss(), -100L, -100L, c1, 25);
                  }
               }
            }

            if (Char.myCharz().isFlyAndCharge && Char.myCharz().cf == 32) {
               Char c2;
               (c2 = new Char()).cx = Char.myCharz().cx;
               c2.cy = Char.myCharz().cy - Char.myCharz().ch;
               if (Char.myCharz().cgender == 0) {
                  MonsterDart.addMonsterDart(this.x + this.dir * this.w, this.y, this.checkIsBoss(), -100L, -100L, c2, 25);
               }
            }
         }

         if (this.holdEffID != 0 && GameCanvas.gameTick % 5 == 0) {
            EffecMn.addEff(new Effect(this.holdEffID, this.x, this.y + 24, 3, 5, 1));
         }

         if (this.isFreez) {
            if (GameCanvas.gameTick % 5 == 0) {
               ServerEffect.addServerEffect(113, this.x, this.y, 1);
            }

            long j;
            if ((j = System.currentTimeMillis()) - this.last >= 1000L) {
               this.seconds--;
               this.last = j;
               if (this.seconds < 0) {
                  this.isFreez = false;
                  this.seconds = 0;
               }
            }

            if (this.isTypeNewMod()) {
               this.frame = this.hurt[GameCanvas.gameTick % this.hurt.length];
            } else if (this.isNewModStand()) {
               this.frame = this.attack1[GameCanvas.gameTick % this.attack1.length];
            } else if (this.isNewMod()) {
               if (GameCanvas.gameTick % 20 > 5) {
                  this.frame = 11;
               } else {
                  this.frame = 10;
               }
            } else if (this.isSpecial()) {
               if (GameCanvas.gameTick % 20 > 5) {
                  this.frame = 1;
               } else {
                  this.frame = 15;
               }
            } else if (GameCanvas.gameTick % 20 > 5) {
               this.frame = 11;
            } else {
               this.frame = 10;
            }
         }

         if (this.isUpdate()) {
            if (this.isShadown) {
               Mob mob = this;
               byte b0 = TileMap.size;
               this.xSd = this.x;
               this.shadowCount = 0;
               if (this.ySd > 0 && !TileMap.tileTypeAt(this.xSd, this.ySd, 2)) {
                  if (TileMap.tileTypeAt(this.xSd / b0, this.ySd / b0) == 0) {
                     this.isShadowFall = true;
                  } else if (TileMap.tileTypeAt(this.xSd / b0, this.ySd / b0) != 0 && !TileMap.tileTypeAt(this.xSd, this.ySd, 2)) {
                     this.xSd = this.x;
                     this.ySd = this.y;
                     this.isShadowFall = false;
                  }

                  while (mob.isShadowFall && mob.shadowCount < 10) {
                     mob.shadowCount++;
                     mob.ySd += 24;
                     if (TileMap.tileTypeAt(mob.xSd, mob.ySd, 2)) {
                        if (mob.ySd % 24 != 0) {
                           mob.ySd = mob.ySd - mob.ySd % 24;
                        }
                        break;
                     }
                  }
               }
            }

            if (this.vMobMove != null || arrMobTemplate[this.templateId].rangeMove == 0) {
               if (this.status != 3 && this.isBusyAttackSomeOne) {
                  if (this.cFocus != null) {
                     this.cFocus.doInjure(this.dame, this.dameMp, false, true);
                  } else if (this.mobToAttack != null) {
                     this.mobToAttack.setInjure();
                  }

                  this.isBusyAttackSomeOne = false;
               }

               if (this.levelBoss > 0) {
                  this.updateSuperEff();
               }

               switch (this.status) {
                  case 1:
                     this.isDontMove = false;
                     this.isIce = false;
                     this.isWind = false;
                     this.y = this.y + this.p1;
                     if (GameCanvas.gameTick % 2 == 0) {
                        if (this.p2 > 1) {
                           this.p2--;
                        } else if (this.p2 < -1) {
                           this.p2++;
                        }
                     }

                     this.x = this.x + this.p2;
                     if (this.isTypeNewMod()) {
                        this.frame = this.hurt[GameCanvas.gameTick % this.hurt.length];
                     } else if (this.isNewModStand()) {
                        this.frame = this.attack1[GameCanvas.gameTick % this.attack1.length];
                     } else if (!this.isNewMod() && this.isSpecial()) {
                        this.frame = 15;
                     } else {
                        this.frame = 11;
                     }

                     if (this.isDie) {
                        this.isDie = false;
                        if (this.isMobMe) {
                           for (int l = 0; l < GameScr.vMob.size(); l++) {
                              if (((Mob)GameScr.vMob.elementAt(l)).mobId == this.mobId) {
                                 GameScr.vMob.removeElementAt(l);
                              }
                           }
                        }

                        this.p1 = 0;
                        this.p2 = 0;
                        this.x = this.y = 0;
                        this.hp = this.getTemplate().hp;
                        this.status = 0;
                        this.timeStatus = 0;
                        return;
                     }

                     if ((TileMap.tileTypeAtPixel(this.x, this.y) & 2) == 2) {
                        this.p1 = this.p1 > 4 ? -4 : -this.p1;
                        if (this.p3 == 0) {
                           this.p3 = 16;
                        }
                     } else {
                        this.p1++;
                     }

                     if (this.p3 > 0) {
                        this.p3--;
                        if (this.p3 == 0) {
                           this.isDie = true;
                           return;
                        }
                     }
                     break;
                  case 2:
                     if (this.holdEffID != 0) {
                        return;
                     }

                     if (this.isFreez) {
                        return;
                     }

                     if (this.blindEff) {
                        return;
                     }

                     if (this.sleepEff) {
                        return;
                     }

                     this.timeStatus = 0;
                     this.checkFrameTick(this.stand);
                     switch (arrMobTemplate[this.templateId].type) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                           this.p1++;
                           if (this.p1 > 10 + this.mobId % 10
                              && (this.cFocus == null || Res.abs(this.cFocus.cx - this.x) > 80)
                              && (this.mobToAttack == null || Res.abs(this.mobToAttack.x - this.x) > 80)) {
                              this.status = 5;
                           }
                           break;
                        case 4:
                        case 5:
                           this.p1++;
                           if (this.p1 > this.mobId % 3
                              && (this.cFocus == null || Res.abs(this.cFocus.cx - this.x) > 80)
                              && (this.mobToAttack == null || Res.abs(this.mobToAttack.x - this.x) > 80)) {
                              this.status = 5;
                           }
                     }

                     if (this.cFocus != null && GameCanvas.gameTick % (10 + this.p1 % 20) == 0) {
                        if (this.cFocus.cx > this.x) {
                           this.dir = 1;
                        } else {
                           this.dir = -1;
                        }
                     } else if (this.mobToAttack != null && GameCanvas.gameTick % (10 + this.p1 % 20) == 0) {
                        if (this.mobToAttack.x > this.x) {
                           this.dir = 1;
                        } else {
                           this.dir = -1;
                        }
                     }

                     if (this.forceWait > 0) {
                        this.forceWait--;
                        this.status = 2;
                     }

                     return;
                  case 3:
                     if (this.holdEffID != 0) {
                        return;
                     }

                     if (this.blindEff) {
                        return;
                     }

                     if (this.sleepEff) {
                        return;
                     }

                     if (this.isFreez) {
                        return;
                     }

                     this.updateMobAttack();
                     return;
                  case 4:
                     if (this.holdEffID != 0) {
                        return;
                     }

                     if (this.blindEff) {
                        return;
                     }

                     if (this.sleepEff) {
                        return;
                     }

                     if (this.isFreez) {
                        return;
                     }

                     this.timeStatus = 0;
                     this.p1++;
                     if (this.p1 > 40 + this.mobId % 5) {
                        this.y -= 2;
                        this.status = 5;
                        this.p1 = 0;
                        return;
                     }
                     break;
                  case 5:
                     if (this.holdEffID != 0) {
                        return;
                     }

                     if (this.blindEff) {
                        return;
                     }

                     if (this.sleepEff) {
                        return;
                     }

                     if (this.isFreez) {
                        if (arrMobTemplate[this.templateId].type == 4) {
                           this.freezeTick++;
                           this.flyCount++;
                           this.fy = this.fy + (!this.wy ? 1 : -1);
                           if (this.flyCount == 10) {
                              this.flyCount = 0;
                              this.wy = !this.wy;
                           }
                        }

                        return;
                     }

                     this.timeStatus = 0;
                     this.updateMobWalk();
                     return;
                  case 6:
                     this.timeStatus = 0;
                     this.p1++;
                     this.y = this.y + this.p1;
                     if (this.y >= this.yFirst) {
                        this.y = this.yFirst;
                        this.p1 = 0;
                        this.status = 5;
                        return;
                     }
                     break;
                  case 7:
                     if (!this.isBusyAttackSomeOne && GameCanvas.gameTick % 4 == 0) {
                        if (this.isTypeNewMod()) {
                           this.frame = this.hurt[GameCanvas.gameTick % this.hurt.length];
                        } else if (this.isNewModStand()) {
                           this.frame = this.attack1[GameCanvas.gameTick % this.attack1.length];
                        } else if (this.isNewMod()) {
                           if (this.frame != 10) {
                              this.frame = 10;
                           } else {
                              this.frame = 11;
                           }
                        } else if (this.isSpecial()) {
                           if (this.frame != 1) {
                              this.frame = 1;
                           } else {
                              this.frame = 15;
                           }
                        } else if (this.frame != 10) {
                           this.frame = 10;
                        } else {
                           this.frame = 11;
                        }
                     }

                     this.timeStatus--;
                     if (this.timeStatus <= 0
                        && (
                           this.isTypeNewMod()
                              || this.isNewModStand()
                              || this.isNewMod() && this.frame == 11
                              || this.isSpecial() && this.frame == 15
                              || this.templateId < 58 && this.frame == 11
                        )) {
                        if ((this.injureBy == null || !this.isDisable) && this.hp != 0L) {
                           this.status = 5;
                           if (this.injureBy != null) {
                              this.dir = -this.injureBy.cdir;
                              if (Res.abs(this.x - this.injureBy.cx) < 24) {
                                 this.status = 2;
                              }
                           }

                           this.p1 = this.p2 = this.p3 = 0;
                           this.timeStatus = 0;
                        } else {
                           this.status = 1;
                           this.p2 = this.injureBy.cdir << 1;
                           this.p1 = -3;
                           this.p3 = 0;
                        }

                        this.injureBy = null;
                        return;
                     }

                     if (arrMobTemplate[this.templateId].type != 0 && this.injureBy != null) {
                        int k = -this.injureBy.cdir << 1;
                        if (this.x > this.xFirst - arrMobTemplate[this.templateId].rangeMove
                           && this.x < this.xFirst + arrMobTemplate[this.templateId].rangeMove) {
                           this.x -= k;
                        }
                     }
               }
            }
         }
      }
   }

   public final boolean isBigBoss() {
      return this instanceof BachTuoc || this instanceof BigBoss2 || this instanceof BigBoss || this instanceof NewBoss;
   }

   public void setBody(short id) {
      this.changBody = true;
      this.smallBody = id;
   }

   public static void checkData() {
      int i = 0;

      for (int j = 0; j < arrMobTemplate.length; j++) {
         if (arrMobTemplate[j].data != null) {
            i++;
         }
      }

      if (i >= 10) {
         for (int k = 0; k < arrMobTemplate.length; k++) {
            if (arrMobTemplate[k].data != null && i > 5) {
               arrMobTemplate[k].data = null;
            }
         }
      }
   }

   public void loadNewBossFrames() {
      if (this.isFire && this.isTypeNewMod() && arrMobTemplate[this.templateId].data != null) {
         this.frameArr = (int[][])Controller.frameNewBoss.get(String.valueOf(this.templateId));
         this.stand = this.frameArr[0];
         this.move = this.frameArr[1];
         this.moveFast = this.frameArr[2];
         this.attack1 = this.frameArr[3];
         this.attack2 = this.frameArr[4];
         this.hurt = this.frameArr[5];
         this.isFire = false;
      }
   }

   public void stopMoving() {
      if (this.status == 5) {
         this.status = 2;
         this.p1 = this.p2 = this.p3 = 0;
         this.forceWait = 50;
      }
   }

   public final void updateHp_bar() {
      this.per = (int)(this.hp * 100L / this.maxHp);
      if (this.per >= 100) {
         this.per_tem = this.per;
      }

      this.offset = 0;
      if (this.per < 30) {
         this.imgHPtem = GameScr.imgHpTmDo;
      } else if (this.per < 60) {
         this.imgHPtem = GameScr.imgHpTmVang;
      } else {
         this.imgHPtem = GameScr.imgHP_tm_vang;
      }
   }

   public static BigBoss getBigBoss() {
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob mob;
         if ((mob = (Mob)GameScr.vMob.elementAt(i)) instanceof BigBoss) {
            return (BigBoss)mob;
         }
      }

      return null;
   }

   public boolean checkIsBoss() {
      return this.isBoss || this.levelBoss > 0;
   }
}
