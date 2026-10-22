package nro.screen;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.effect.EffecMn;
import nro.effect.Effect;
import nro.gfx.FrameImage;
import nro.gfx.SmallImage;
import nro.gfx.SoundMn;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.map.TileMap;
import nro.mod.auto.AutoCrackBallTask;
import nro.model.BallInfo;
import nro.model.Char;
import nro.net.Service;
import nro.ui.ChatTextField;
import nro.ui.IActionListener;
import nro.ui.InfoDlg;
import nro.ui.Paint;
import nro.ui.Panel;
import nro.util.Res;
import nro.util.StaticObj;
import nro.util.mResources;
import nro.util.mSystem;

public final class CrackBallScr extends mScreen implements IActionListener {
   public static boolean isAutoCrackBall = false;
   public static boolean isStopAutoCrack = false;
   public static int[] xSkill;
   public static int ySkill;
   public static FrameImage frameBeam;
   public static FrameImage frameBeamHead;
   public static Image imgNut2;
   public static Image imgNut3;
   public static CrackBallScr instance;
   public byte step = 0;
   public int countFr = 0;
   public int countKame = 0;
   public byte[] charFrames = new byte[]{19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 20};
   public byte[] beamFrames = new byte[]{0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3};
   public int popupW;
   public int popupX;
   public int popupH;
   public int yP;
   public int frame;
   public int xCenter;
   public boolean isCanSkill;
   public int radius;
   public long timeSpinEnd;
   public boolean isSendSv;
   public int selectedBall;
   public short[] idItem;
   public int[] dySin;
   public int[] dxCos;
   public int vp;
   public byte typePrice;
   public int[] pathX;
   public int pricePerBall;
   public long timeSendCrack;
   public int indexSkillSelect;
   public int angle;
   public int[] pathY;
   public int numTicket;
   public boolean isKame;
   public BallInfo[] listBall;
   public short ticketItemId;
   public int angleStep;
   public int yCenter;
   public int pathLength;
   public int totalCost;
   public int yBallLand;

   public CrackBallScr() {
      (xSkill = new int[3])[0] = 16;
      ySkill = GameCanvas.h - 41;
      xSkill[1] = GameCanvas.w - 40;
      xSkill[2] = (xSkill[0] + xSkill[1]) / 2;
      Image image = mSystem.load("/e/e_1.png");
      frameBeam = new FrameImage(image, 30, 30);
      image = mSystem.load("/e/e_0.png");
      frameBeamHead = new FrameImage(image, 68, 65);
      image = mSystem.load("/e/e_2.png");
      new FrameImage(image, 66, 70);
      imgNut2 = mSystem.load("/e/nut2.png");
      imgNut3 = mSystem.load("/e/nut3.png");
      this.popupW = 230;
      this.popupX = GameCanvas.hw - this.popupW / 2;
      this.popupH = 40;
      this.yP = -this.popupH;
   }

   public final void updateKey() {
      if (!InfoDlg.isLock) {
         if (GameCanvas.isTouch && !ChatTextField.gI().isShow && !GameCanvas.menu.showMenu) {
            CrackBallScr crackballscr = this;
            if (this.step == 1 && GameCanvas.isPointerClick) {
               for (int i = 0; i < crackballscr.listBall.length; i++) {
                  if (GameCanvas.isPointerHoldIn(crackballscr.listBall[i].x - 20 - GameScr.cmx, crackballscr.listBall[i].y - 10 - GameScr.cmy, 30, 30)
                     && GameCanvas.isPointerClick
                     && GameCanvas.isPointerJustRelease) {
                     crackballscr.selectBall(i);
                  }
               }
            }

            if (GameCanvas.isPointerClick) {
               for (int k = 0; k < xSkill.length; k++) {
                  if (GameCanvas.isPointerHoldIn(xSkill[k], ySkill, 36, 36) && GameCanvas.isPointerClick && GameCanvas.isPointerJustRelease) {
                     if (isAutoCrackBall && k != 2) {
                        break;
                     }

                     crackballscr.doClickSkill(k);
                  }
               }
            }
         }

         if (isAutoCrackBall && !GameCanvas.keyPressed[0]) {
            GameCanvas.clearKeyHold();
            GameCanvas.clearKeyPressed();
         }

         if (GameCanvas.keyPressed[0]) {
            this.doClickSkill(2);
         }

         for (int j = 1; j < 8; j++) {
            if (GameCanvas.keyPressed[j]) {
               GameCanvas.keyPressed[j] = false;
               this.selectBall(j - 1);
            }
         }

         if (GameCanvas.keyPressed[12]) {
            GameCanvas.keyPressed[12] = false;
            this.doClickSkill(0);
         }

         if (GameCanvas.keyPressed[13]) {
            GameCanvas.keyPressed[13] = false;
            this.doClickSkill(1);
         }

         GameCanvas.clearKeyPressed();
      }
   }

   public final void stopAutoCrack() {
      isAutoCrackBall = false;
      this.indexSkillSelect = -1;
      isStopAutoCrack = false;
   }

   public final void perform(int idAction, Object p) {
   }

   public final void paint(mGraphics g) {
      try {
         GameScr.gI().paint(g);
         g.translate(-GameScr.cmx, -GameScr.cmy);
         g.translate(0, GameCanvas.transY);

         for (int i = 0; i < this.listBall.length; i++) {
            if (this.listBall[i].isPaint && this.listBall[i].y > this.listBall[i].yEnd - 20) {
               g.drawImage(TileMap.bong, this.listBall[i].x, this.listBall[i].yEnd + 7, 3);
            }
         }

         for (int l = 0; l < this.listBall.length; l++) {
            if (this.listBall[l].isPaint) {
               SmallImage.drawSmallImage(g, this.listBall[l].idImg, this.listBall[l].x, this.listBall[l].y, 0, 3);
            }
         }

         if (this.isKame) {
            if (frameBeam != null) {
               int i1 = Char.myCharz().cx - frameBeam.frameWidth - 28;

               for (int j = 0; j < GameCanvas.w / frameBeam.frameWidth + 1; j++) {
                  frameBeam.drawFrame(this.frame, i1 - j * (frameBeam.frameWidth - 1), Char.myCharz().cy - frameBeam.frameHeight / 2 - 12 + 2, 0, 0, g);
               }
            }

            if (frameBeamHead != null) {
               int j1 = Char.myCharz().cx - frameBeamHead.frameWidth - 10;
               frameBeamHead.drawFrame(this.frame, j1 - 5, Char.myCharz().cy - frameBeamHead.frameHeight / 2 - 12, 0, 0, g);
            }
         }

         GameScr.resetTranslate(g);
         int k1 = GameCanvas.w - 240;
         g.setColor(13524492);
         g.fillRect(k1, 0, 240, 15);
         g.drawImage(Panel.imgTienHoa, k1 + 11, 8, 3);
         g.drawImage(Panel.imgTicket, k1 + 90, 7, 3);
         mFont.tahoma_7_yellow.drawString(g, Char.myCharz().xuStr, k1 + 24, 2, 0, mFont.tahoma_7_grey);
         mFont.tahoma_7_yellow.drawString(g, Char.myCharz().luongStr, k1 + 100, 2, 0, mFont.tahoma_7_grey);
         g.drawImage(Panel.imgLuong, k1 + 150, 8, 3);
         mFont.tahoma_7_yellow.drawString(g, Char.myCharz().luongKhoaStr, k1 + 160, 2, 0, mFont.tahoma_7_grey);
         g.drawImage(Panel.imgXu, k1 + 200, 8, 3);
         mFont.tahoma_7_yellow.drawString(g, String.valueOf(this.numTicket), k1 + 210, 2, 0, mFont.tahoma_7_grey);
         if (this.step < 4) {
            k1 = GameCanvas.w - 140;
            g.setColor(11837316);
            g.fillRect(k1, 15, 140, 15);
            if (this.typePrice == 0) {
               g.drawImage(Panel.imgTienHoa, k1 + 21, 23, 3);
            } else {
               g.drawImage(Panel.imgLuong, k1 + 21, 22, 3);
               g.drawImage(Panel.imgTicket, k1 + 18, 22, 3);
            }

            mFont.tahoma_7_red.drawString(g, "-" + this.totalCost, k1 + 30, 17, 0, mFont.tahoma_7_grey);
            g.drawImage(Panel.imgXu, k1 + 80, 22, 3);
            mFont.tahoma_7_red.drawString(g, "-" + this.countTicketBalls(), k1 + 90, 17, 0, mFont.tahoma_7_grey);
         }

         g.drawImage(GameScr.imgSkill, xSkill[0], ySkill, 0);
         if (this.indexSkillSelect == 0) {
            g.drawImage(GameScr.imgSkill2, xSkill[0], ySkill, 0);
         }

         if (this.step < 3) {
            SmallImage.drawSmallImage(g, 540, xSkill[0] + 14, ySkill + 14, 0, StaticObj.VCENTER_HCENTER);
         } else {
            g.drawImage(imgNut2, xSkill[0] + 14 - 10, ySkill + 14 - 10, 0);
         }

         g.drawImage(GameScr.imgSkill, xSkill[1], ySkill, 0);
         if (this.indexSkillSelect == 1) {
            g.drawImage(GameScr.imgSkill2, xSkill[1], ySkill, 0);
         }

         g.drawImage(imgNut3, xSkill[1] + 14 - 10, ySkill + 14 - 10, 0);
         if (this.step > 3) {
            Paint.paintFrameSimple(this.popupX, this.yP, this.popupW, this.popupH, g);
            int l1 = GameCanvas.hw - this.idItem.length * 30 / 2;

            for (int k = 0; k < this.idItem.length; k++) {
               SmallImage.drawSmallImage(g, this.idItem[k], l1 + 5 + k * 30, this.yP + 10, 0, 0);
            }
         }

         if (isAutoCrackBall) {
            g.drawImage(GameScr.imgSkill2, (xSkill[0] + xSkill[1]) / 2, ySkill, 0);
         } else {
            g.drawImage(GameScr.imgSkill, (xSkill[0] + xSkill[1]) / 2, ySkill, 0);
         }

         SmallImage.drawSmallImage(g, 4387, (xSkill[0] + xSkill[1]) / 2 + 14, ySkill + 14, 0, StaticObj.VCENTER_HCENTER);
      } catch (Exception exception) {
         System.out.println("-paint--null: " + exception.toString());
      }
   }

   public void updateTicketCount() {
      for (int i = 0; i < Char.myCharz().arrItemBag.length; i++) {
         if (Char.myCharz().arrItemBag[i] != null && Char.myCharz().arrItemBag[i].template.id == this.ticketItemId) {
            this.numTicket = Char.myCharz().arrItemBag[i].quantity;
            return;
         }
      }
   }

   public final void DoneCrackBallScr(short[] idImage) {
      this.step = 3;
      this.idItem = idImage;
   }

   public final void switchToMe() {
      GameScr.isPaintOther = true;
      GameScr.gI().isRongThanXuatHien = true;
      super.switchToMe();
   }

   public static void accessCrack(CrackBallScr screen) {
      if (screen.step < 2) {
         if (screen.countTicketBalls() + screen.countPaidBalls() > 0) {
            screen.step = 2;
            SoundMn.gI();
            Char.myCharz().setSkillPaint(GameScr.sks[13], 0);
            screen.timeSendCrack = GameCanvas.timeNow + Res.random(2000, 3000);
            return;
         }
      } else if (screen.yP == GameCanvas.hh / 3) {
         Service.gI().SendCrackBall(screen.typePrice, (byte)0);
      }
   }

   public final void update() {
      try {
         this.totalCost = this.pricePerBall * this.countPaidBalls();
         this.updateTicketCount();
         GameScr.gI().update();
         if (this.timeSpinEnd - GameCanvas.timeNow > 0L) {
            for (int j1 = 0; j1 < this.listBall.length; j1++) {
               BallInfo ballinfo5 = this.listBall[j1];
               ballinfo5.count += 2;
               if (this.listBall[j1].count >= this.pathLength) {
                  this.listBall[j1].count = 0;
               }

               this.listBall[j1].x = this.pathX[this.listBall[j1].count];
               this.listBall[j1].y = this.pathY[this.listBall[j1].count];
            }

            return;
         }

         if (this.step == 0) {
            this.step = 1;
         }

         if (this.step == 1) {
            for (int i = 0; i < this.listBall.length; i++) {
               if (this.listBall[i].yEnd != -999 && !this.listBall[i].isDone) {
                  if (this.listBall[i].y < this.listBall[i].yEnd) {
                     if (this.listBall[i].vy < 0) {
                        this.listBall[i].vy = 0;
                     }

                     if (this.listBall[i].y + this.listBall[i].vy > this.listBall[i].yEnd) {
                        this.listBall[i].y = this.listBall[i].yEnd;
                     } else {
                        BallInfo ballinfo = this.listBall[i];
                        ballinfo.y = ballinfo.y + this.listBall[i].vy;
                     }

                     this.listBall[i].vy++;
                  } else {
                     if (this.listBall[i].vy > 0) {
                        this.listBall[i].vy = 0;
                     }

                     BallInfo ballinfo1 = this.listBall[i];
                     ballinfo1.y = ballinfo1.y + this.listBall[i].vy;
                     this.listBall[i].vy--;
                  }

                  if (this.listBall[i].y == this.listBall[i].yEnd) {
                     EffecMn.addEff(new Effect(19, this.listBall[i].x - 5, this.listBall[i].y + 25, 2, 1, -1));
                     SoundMn.gI();
                     this.listBall[i].isDone = true;
                     if (!this.isCanSkill) {
                        this.isCanSkill = true;
                     }
                  }
               }
            }
         }

         if (this.step == 2) {
            for (int j = 0; j < this.listBall.length; j++) {
               if (!this.listBall[j].isDone) {
                  if (this.listBall[j].y > -10) {
                     if (this.listBall[j].vy > 0) {
                        this.listBall[j].vy = 0;
                     }

                     BallInfo ballinfo2 = this.listBall[j];
                     ballinfo2.y = ballinfo2.y + this.listBall[j].vy;
                     this.listBall[j].vy--;
                     ballinfo2 = this.listBall[j];
                     ballinfo2.x = ballinfo2.x + this.listBall[j].vx * this.listBall[j].dir;
                     ballinfo2 = this.listBall[j];
                     ballinfo2.vx -= 3;
                  }

                  if (this.listBall[j].y == -10) {
                     this.listBall[j].isPaint = false;
                  }
               }
            }

            this.countFr++;
            if (this.countFr > this.charFrames.length - 1) {
               this.countFr = this.charFrames.length - 1;
               this.isKame = true;
               SoundMn.gI();
               if (!this.isSendSv && this.timeSendCrack - GameCanvas.timeNow < 0L) {
                  Service.gI().SendCrackBall((byte)2, (byte)(this.countTicketBalls() + this.countPaidBalls()));
                  this.isSendSv = true;
               }
            }

            Char.myCharz().cf = this.charFrames[this.countFr];
            this.countKame++;
            if (this.countKame > 5) {
               this.countKame = 0;
            }

            this.frame = this.beamFrames[this.countKame];
         }

         if (this.step == 3) {
            if (this.countKame <= 5) {
               this.countKame = 5;
            }

            this.countKame++;
            if (this.countKame > this.beamFrames.length - 1) {
               this.countKame = this.beamFrames.length - 1;
               this.step = 4;
               this.isKame = false;
               int k = 0;

               for (int k1 = 0; k1 < this.listBall.length; k1++) {
                  if (this.listBall[k1].isDone && !this.listBall[k1].isSetImg) {
                     this.listBall[k1].idImg = this.idItem[k];
                     this.listBall[k1].isSetImg = true;
                     k++;
                  }
               }
            }

            this.frame = this.beamFrames[this.countKame];
         }

         if (this.step == 4) {
            for (int l = 0; l < this.listBall.length; l++) {
               if (this.listBall[l].isPaint) {
                  this.listBall[l].xTo = Char.myCharz().cx;
               }
            }

            this.step = 5;
         }

         if (this.step == 5) {
            this.vp++;
            if (this.yP < GameCanvas.hh / 3) {
               if (this.yP + this.vp > GameCanvas.hh / 3) {
                  this.yP = GameCanvas.hh / 3;
               } else {
                  this.yP = this.yP + this.vp;
               }
            }

            for (int i1 = 0; i1 < this.listBall.length; i1++) {
               if (this.listBall[i1].isPaint) {
                  if (this.listBall[i1].x < this.listBall[i1].xTo) {
                     if (this.listBall[i1].vx < 0) {
                        this.listBall[i1].vx = 0;
                     }

                     if (this.listBall[i1].x + this.listBall[i1].vx > this.listBall[i1].xTo) {
                        this.listBall[i1].x = this.listBall[i1].xTo;
                     } else {
                        BallInfo ballinfo3 = this.listBall[i1];
                        ballinfo3.x = ballinfo3.x + this.listBall[i1].vx;
                     }

                     this.listBall[i1].vx++;
                  } else {
                     if (this.listBall[i1].vx > 0) {
                        this.listBall[i1].vx = 0;
                     }

                     BallInfo ballinfo4 = this.listBall[i1];
                     ballinfo4.x = ballinfo4.x + this.listBall[i1].vx;
                     this.listBall[i1].vx--;
                  }

                  if (this.listBall[i1].x == this.listBall[i1].xTo) {
                     this.listBall[i1].isPaint = false;
                  }
               }
            }

            return;
         }
      } catch (Exception exception) {
         System.out.println("-upd--null: " + exception.toString());
      }
   }

   public void doClickSkill(int index) {
      this.indexSkillSelect = index;
      if (this.indexSkillSelect == 2) {
         if (isAutoCrackBall = !isAutoCrackBall) {
            new Thread(new AutoCrackBallTask(this)).start();
         } else {
            isStopAutoCrack = true;
         }
      } else if (index == 0) {
         if (this.step < 2) {
            if (this.countTicketBalls() + this.countPaidBalls() > 0) {
               this.step = 2;
               SoundMn.gI();
               Char.myCharz().setSkillPaint(GameScr.sks[13], 0);
               this.timeSendCrack = GameCanvas.timeNow + Res.random(2000, 3000);
               return;
            }
         } else if (this.yP == GameCanvas.hh / 3) {
            Service.gI().SendCrackBall(this.typePrice, (byte)0);
            return;
         }
      } else {
         if (isAutoCrackBall) {
            this.stopAutoCrack();
         }

         GameScr.gI().isRongThanXuatHien = false;
         GameScr.gI().switchToMe();
      }
   }

   public byte countTicketBalls() {
      byte b0 = 0;

      for (int i = 0; i < this.listBall.length; i++) {
         if (this.listBall[i].isDone) {
            b0++;
         }
      }

      if (b0 > this.numTicket) {
         b0 = (byte)this.numTicket;
      }

      return b0;
   }

   public void selectBall(int ballIndex) {
      if (!this.listBall[ballIndex].isDone) {
         SoundMn.gI();
         long i = this.typePrice == 0 ? Char.myCharz().xu : Char.myCharz().checkLuong();
         if (this.countTicketBalls() >= this.numTicket && i < this.totalCost + this.pricePerBall) {
            String s = mResources.not_enough_money_1 + " " + (this.typePrice == 0 ? mResources.gold : mResources.ngoc);
            GameScr.info1.addInfo(s, 0);
         } else {
            this.selectedBall = ballIndex;
            this.listBall[this.selectedBall].yEnd = this.yBallLand + Res.random(-3, 3);
         }
      }
   }

   public static CrackBallScr getInstance() {
      if (instance == null) {
         instance = new CrackBallScr();
      }

      return instance;
   }

   public static void accessSelectBall(CrackBallScr screen, int ballIndex) {
      screen.selectBall(ballIndex);
   }

   public final void SetCrackBallScr(short[] idImage, byte priceType, int price, short idTicket) {
      if (idImage != null && idImage.length > 0) {
         this.yBallLand = Char.myCharz().cy - 10;
         this.radius = GameCanvas.hh / 3 + 10;
         if (this.radius > 50) {
            this.radius = 50;
         }

         this.xCenter = 360;
         GameScr.cmx = GameScr.cmxLim / 2;
         this.yCenter = GameScr.cmy + GameCanvas.hh / 3 + 30;
         this.pathLength = 175;
         this.angle = 0;
         this.angleStep = 360 / this.pathLength;
         this.dxCos = new int[this.pathLength];
         this.dySin = new int[this.pathLength];
         this.pathX = new int[this.pathLength];
         this.pathY = new int[this.pathLength];
         CrackBallScr crackballscr = this;
         if (!GameCanvas.lowGraphic) {
            for (int i = 0; i < crackballscr.dySin.length; i++) {
               crackballscr.dySin[i] = Res.abs(crackballscr.radius * Res.sin(crackballscr.angle) / 1024);
               crackballscr.dxCos[i] = Res.abs(crackballscr.radius * Res.cos(crackballscr.angle) / 1024);
               if (crackballscr.angle < 90) {
                  crackballscr.pathX[i] = crackballscr.xCenter + crackballscr.dxCos[i];
                  crackballscr.pathY[i] = crackballscr.yCenter - crackballscr.dySin[i];
               } else if (crackballscr.angle >= 90 && crackballscr.angle < 180) {
                  crackballscr.pathX[i] = crackballscr.xCenter - crackballscr.dxCos[i];
                  crackballscr.pathY[i] = crackballscr.yCenter - crackballscr.dySin[i];
               } else if (crackballscr.angle >= 180 && crackballscr.angle < 270) {
                  crackballscr.pathX[i] = crackballscr.xCenter - crackballscr.dxCos[i];
                  crackballscr.pathY[i] = crackballscr.yCenter + crackballscr.dySin[i];
               } else {
                  crackballscr.pathX[i] = crackballscr.xCenter + crackballscr.dxCos[i];
                  crackballscr.pathY[i] = crackballscr.yCenter + crackballscr.dySin[i];
               }

               crackballscr.angle = crackballscr.angle + crackballscr.angleStep;
            }
         }

         this.listBall = new BallInfo[idImage.length];

         for (int j = 0; j < this.listBall.length; j++) {
            this.listBall[j] = new BallInfo();
            this.listBall[j].idImg = idImage[j];
            this.listBall[j].count = j * 25;
            this.listBall[j].yEnd = -999;
            this.listBall[j].vx = Res.random(2, 5);
            this.listBall[j].dir = Res.random(-1, 2);
            BallInfo ballinfo;
            (ballinfo = this.listBall[j]).character = new Char();
            ballinfo.character.charID = Res.random(-999, -800);
            ballinfo.character.head = -1;
            ballinfo.character.body = -1;
            ballinfo.character.leg = -1;
            ballinfo.character.bag = -1;
            ballinfo.character.cName = "";
            ballinfo.character.cHP = ballinfo.character.cHPFull = 20L;
         }

         this.isCanSkill = false;
         this.isKame = false;
         this.isSendSv = false;
         this.timeSpinEnd = GameCanvas.timeNow + Res.random(1000, 2000);
         this.step = 0;
         this.selectedBall = -1;
         this.indexSkillSelect = -1;
         this.typePrice = priceType;
         this.pricePerBall = price;
         this.totalCost = 0;
         Char.myCharz().moveTo(470, 408, 1);
         Char.myCharz().cdir = -1;
         Char.myCharz().statusMe = 1;
         this.countFr = 0;
         this.countKame = 0;
         this.frame = 0;
         this.vp = 0;
         this.yP = -this.popupH;
         this.ticketItemId = idTicket;
         this.numTicket = 0;
         this.updateTicketCount();
         this.switchToMe();
         SoundMn.gI();
      }
   }

   public byte countPaidBalls() {
      byte b0 = 0;

      for (int i = 0; i < this.listBall.length; i++) {
         if (this.listBall[i].isDone) {
            b0++;
         }
      }

      if ((b0 = (byte)(b0 - this.countTicketBalls())) <= 0) {
         b0 = 0;
      }

      return b0;
   }
}
