package nro.screen;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.gfx.FrameImage;
import nro.gfx.SmallImage;
import nro.gfx.SoundMn;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.model.Mob;
import nro.net.Service;
import nro.ui.ChatTextField;
import nro.ui.InfoDlg;
import nro.util.MyVector;
import nro.util.StaticObj;
import nro.util.mSystem;

public final class RadarScr extends mScreen {
   public static int[] xCmd = new int[0];
   public static int[] dxCmd = new int[0];
   public static boolean TYPE_UI;
   public static int[] pageCardIds = new int[]{-2, -1, 0, 1, 2};
   public static FrameImage fraImgCard;
   public static FrameImage fraImgEmptySlot;
   public static FrameImage fraImgSmall;
   public static Image imgBg;
   public static Image imgArrowLeft;
   public static Image imgArrowRight;
   public static Image imgInfoBg;
   public static Image imgFocus;
   public static Image imgLock;
   public static Image imgCmdUse;
   public static Image[] imgRank;
   public static Image imgUse;
   public static Image imgCmdRight;
   public static Image imgCmdLeft;
   public static Image imgBarFill;
   public static Image imgProgressBg;
   public static Image imgProgressFill;
   public static Image imgBarBg;
   public static int wUi;
   public static int hM;
   public static int xUi;
   public static int yUi;
   public static int xText;
   public static int yText;
   public static int wText;
   public static int hText;
   public static int[][] xyArrow;
   public static int[][] xyItem;
   public static int xMob;
   public static int yMob;
   public static int yCmd;
   public static MyVector list;
   public static MyVector listUse;
   public static int numCollected;
   public static RadarScr instance;
   public static int cmyText;
   public int indexFocus = 0;
   public int dyDrag = 0;
   public int lastPointerY = 0;
   public int[] dxArrow;
   public int dyArrow;
   public int yBarBottom;
   public int hClip;
   public int page;
   public int maxpage;
   public Info_RadaScr focus_card;
   public int wProgress;

   public final void SetRadarScr(MyVector cards, int num, int numMax) {
      list = cards;
      numCollected = num;
      this.page = 1;
      this.indexFocus = 2;
      this.updatePageCards();
      TYPE_UI = true;
      updateListUse();
      if (TYPE_UI) {
         this.maxpage = cards.size() / 5 + (cards.size() % 5 > 0 ? 1 : 0);
      } else {
         this.maxpage = listUse.size() / 5 + (listUse.size() % 5 > 0 ? 1 : 0);
      }
   }

   public final void paint(mGraphics g) {
      try {
         GameScr.gI().paint(g);
         g.translate(-GameScr.cmx, -GameScr.cmy);
         g.translate(0, GameCanvas.transY);
         GameScr.resetTranslate(g);
         g.drawImage(imgBg, xUi, yUi, 0);
         g.drawImage(imgProgressBg, xUi + wUi / 2 - mSystem.getWidth(imgProgressBg) / 2, yUi - mSystem.getHeight(imgProgressBg) / 2 - 2, 0);
         g.setClip(
            xUi + wUi / 2 - mSystem.getWidth(imgProgressBg) / 2 + 13,
            yUi - mSystem.getHeight(imgProgressBg) / 2 + 3,
            this.wProgress,
            mSystem.getHeight(imgProgressBg)
         );
         g.drawImage(imgProgressFill, xUi + wUi / 2 - mSystem.getWidth(imgProgressBg) / 2 + 13, yUi - mSystem.getHeight(imgProgressBg) / 2 + 3, 0);
         GameScr.resetTranslate(g);
         g.drawImage(imgCmdLeft, xCmd[0], yCmd + dxCmd[0], 0);
         g.drawImage(imgCmdUse, xCmd[1], yCmd + dxCmd[1], 0);
         g.drawImage(imgCmdRight, xCmd[2], yCmd + dxCmd[2], 0);
         if (TYPE_UI) {
            g.drawRegion(imgUse, 0, 0, 17, 17, 0, xCmd[1], yCmd + dxCmd[1], 0);
         } else {
            g.drawRegion(imgUse, 0, 0, 17, 17, 1, xCmd[1], yCmd + dxCmd[1], 0);
         }

         if (this.focus_card != null) {
            g.setClip(xUi + 30, yUi + 13, wUi - 60, hM / 2);
            Info_RadaScr info_radascr = this.focus_card;
            int i = yMob;
            int j = xMob;
            Info_RadaScr info_radascr1 = info_radascr;
            info_radascr.frameIndex++;
            if (info_radascr1.frameIndex > info_radascr1.frames.length - 1) {
               info_radascr1.frameIndex = 0;
            }

            if (info_radascr1.type == 0) {
               if (Mob.arrMobTemplate[info_radascr1.mobInfo.templateId] != null) {
                  if (Mob.arrMobTemplate[info_radascr1.mobInfo.templateId].data != null) {
                     Mob.arrMobTemplate[info_radascr1.mobInfo.templateId].data.paintFrame(g, info_radascr1.frames[info_radascr1.frameIndex], j, i, 0, 0);
                  } else if (info_radascr1.timeRequest - GameCanvas.timeNow < 0L) {
                     info_radascr1.timeRequest = GameCanvas.timeNow + 1500L;
                     info_radascr1.mobInfo.getData();
                  }
               }
            } else if (info_radascr1.charInfo != null) {
               info_radascr1.charInfo.paintCharBody(g, j, i, 1, info_radascr1.frames[info_radascr1.frameIndex], true);
            }

            GameScr.resetTranslate(g);
            mFont.tahoma_7b_yellow
               .drawString(g, (this.focus_card.level > 0 ? "Lv." + this.focus_card.level + " " : "") + this.focus_card.name, xUi + wUi / 2, yUi + 15, 2);
            mFont.tahoma_7_white.drawString(g, "no." + this.focus_card.no, xUi + 30, yText - 2, 0);
            g.drawImage(imgBarBg, xUi + 36, yText + 10, 0);
            g.setClip(xUi + 36, this.yBarBottom - this.hClip, 7, this.hClip);
            g.drawImage(imgBarFill, xUi + 36, yText + 10, 0);
            GameScr.resetTranslate(g);
            g.drawImage(imgRank[this.focus_card.rank], xUi + 39 - 5 + 14, yText + 12, 0);
         }

         g.setClip(xText, yText, wText + 5, hText + 8);
         if (this.focus_card != null) {
            g.drawImage(imgInfoBg, xText, yText, 0);
         }

         GameScr.resetTranslate(g);
         g.setClip(xText, yText + 1, wText, hText + 5);
         if (this.focus_card != null && this.focus_card.cp != null && this.focus_card.cp.says != null) {
            this.focus_card.cp.paintRada(g, cmyText);
         }

         GameScr.resetTranslate(g);
         if (!TYPE_UI && listUse.size() > 5 || TYPE_UI) {
            if (this.page > 1) {
               g.drawImage(imgArrowLeft, xyArrow[0][0], xyArrow[0][1] + this.dxArrow[0], 0);
            }

            if (this.page < this.maxpage) {
               g.drawImage(imgArrowRight, xyArrow[2][0], xyArrow[2][1] + this.dxArrow[1], 0);
            }
         }

         for (int k = 0; k < pageCardIds.length; k++) {
            int l = 0;
            byte b0 = 0;
            byte b1 = 0;
            if (k == this.indexFocus) {
               l = this.dyArrow;
               b0 = -10;
               b1 = 1;
               g.drawImage(imgFocus, xyItem[k][0] + 10, xyItem[k][1] + this.dyArrow + 29 + -10, 0);
            }

            Info_RadaScr info_radascr2 = Info_RadaScr.GetInfo(listUse, pageCardIds[k]);
            if (TYPE_UI) {
               info_radascr2 = Info_RadaScr.GetInfo(list, pageCardIds[k]);
            }

            if (info_radascr2 != null) {
               fraImgCard.drawFrame(info_radascr2.rank, xyItem[k][0], xyItem[k][1] + l + b0, 0, 0, g);
               SmallImage.drawSmallImage(g, info_radascr2.idIcon, xyItem[k][0] + 14, xyItem[k][1] + 14 + l + b0, 0, StaticObj.VCENTER_HCENTER);
               info_radascr2.paintEffect(g, xyItem[k][0], xyItem[k][1] + l + b0);
               if (info_radascr2.level == 0) {
                  g.drawImage(imgLock, xyItem[k][0], xyItem[k][1] + l + b0, 0);
               }

               if (k == this.indexFocus) {
                  fraImgCard.drawFrame(7, xyItem[k][0], xyItem[k][1] + l + b0, 0, 0, g);
               }

               if (info_radascr2.isUse == 1) {
                  fraImgCard.drawFrame(8, xyItem[k][0], xyItem[k][1] + l + b0, 0, 0, g);
               }
            } else {
               fraImgEmptySlot.drawFrame(b1, xyItem[k][0] - 1, xyItem[k][1] - 1 + l + b0, 0, 0, g);
            }
         }
      } catch (Exception exception) {
         System.out.println("-paint-radaScr-null: " + exception.toString());
      }
   }

   public static void updateListUse() {
      listUse = new MyVector("");

      for (int i = 0; i < list.size(); i++) {
         Info_RadaScr info_radascr;
         if ((info_radascr = (Info_RadaScr)list.elementAt(i)) != null && info_radascr.isUse == 1) {
            listUse.addElement(info_radascr);
         }
      }
   }

   public final void switchToMe() {
      GameScr.isPaintOther = true;
      super.switchToMe();
   }

   public void changePage(int dir) {
      if (TYPE_UI) {
         this.maxpage = list.size() / 5 + (list.size() % 5 > 0 ? 1 : 0);
      } else {
         this.maxpage = listUse.size() / 5 + (listUse.size() % 5 > 0 ? 1 : 0);
      }

      int i = this.page;
      if (dir == 0) {
         if (this.page == 1) {
            return;
         }

         if (--i <= 0) {
            i = 1;
         }
      } else {
         if (this.page == this.maxpage) {
            return;
         }

         if (++i > this.maxpage) {
            i = this.maxpage;
         }
      }

      if (i != this.page) {
         this.page = i;
         this.updatePageCards();
      }
   }

   public final void updateKey() {
      if (!InfoDlg.isLock) {
         if (GameCanvas.isTouch && !ChatTextField.gI().isShow && !GameCanvas.menu.showMenu) {
            RadarScr radarscr = this;
            if (!GameCanvas.isPointerClick) {
               dxCmd[0] = 0;
               dxCmd[1] = 0;
               dxCmd[2] = 0;
               this.dxArrow[0] = 0;
               this.dxArrow[1] = 0;
            } else {
               for (int i = 0; i < 5; i++) {
                  if (GameCanvas.isPointerHoldIn(xyItem[i][0], xyItem[i][1], 30, 30)
                     && GameCanvas.isPointerClick
                     && GameCanvas.isPointerJustRelease
                     && i != radarscr.indexFocus) {
                     radarscr.indexFocus = i;
                     radarscr.updatePageCards();
                  }
               }

               if (GameCanvas.isPointerHoldIn(xyArrow[0][0] - 5, xyArrow[0][1] - 5, 20, 20)) {
                  if (GameCanvas.isPointerDown) {
                     radarscr.dxArrow[0] = 1;
                  }

                  if (GameCanvas.isPointerClick && GameCanvas.isPointerJustRelease) {
                     radarscr.changePage(0);
                     radarscr.dxArrow[0] = 0;
                  }
               }

               if (GameCanvas.isPointerHoldIn(xyArrow[2][0] - 5, xyArrow[2][1] - 5, 20, 20)) {
                  if (GameCanvas.isPointerDown) {
                     radarscr.dxArrow[1] = 1;
                  }

                  if (GameCanvas.isPointerClick && GameCanvas.isPointerJustRelease) {
                     radarscr.changePage(1);
                     radarscr.dxArrow[1] = 0;
                  }
               }

               for (int j = 0; j < xCmd.length; j++) {
                  if (GameCanvas.isPointerHoldIn(xCmd[j] - 5, yCmd - 5, 20, 20)) {
                     if (GameCanvas.isPointerDown) {
                        dxCmd[j] = 1;
                     }

                     if (GameCanvas.isPointerClick && GameCanvas.isPointerJustRelease) {
                        radarscr.doClickUse(j);
                        dxCmd[j] = 0;
                     }
                  }
               }
            }

            if (GameCanvas.isPointerHoldIn(xText, 0, wText, yText + hText)) {
               if (GameCanvas.isPointerMove) {
                  if (radarscr.lastPointerY == 0) {
                     radarscr.lastPointerY = GameCanvas.py;
                  }

                  radarscr.dyDrag = radarscr.lastPointerY - GameCanvas.py;
                  if (radarscr.dyDrag != 0) {
                     cmyText = cmyText + radarscr.dyDrag;
                     radarscr.lastPointerY = GameCanvas.py;
                  }

                  if (cmyText < 0) {
                     cmyText = 0;
                  }

                  if (cmyText > radarscr.focus_card.cp.lim) {
                     cmyText = radarscr.focus_card.cp.lim;
                  }
               } else {
                  radarscr.lastPointerY = 0;
                  radarscr.lastPointerY = 0;
               }
            }
         }

         if (GameCanvas.keyPressed[8]) {
            GameCanvas.keyPressed[8] = false;
            this.doKeyText(1);
         }

         if (GameCanvas.keyPressed[2]) {
            GameCanvas.keyPressed[2] = false;
            this.doKeyText(-1);
         }

         if (GameCanvas.keyPressed[4]) {
            GameCanvas.keyPressed[4] = false;
            this.doKeyItem(1);
         }

         if (GameCanvas.keyPressed[6]) {
            GameCanvas.keyPressed[6] = false;
            this.doKeyItem(0);
         }

         if (GameCanvas.keyPressed[12]) {
            GameCanvas.keyPressed[12] = false;
            this.doClickUse(0);
         }

         if (GameCanvas.keyPressed[5]) {
            GameCanvas.keyPressed[5] = false;
            this.doClickUse(1);
         }

         if (GameCanvas.keyPressed[13]) {
            this.doClickUse(2);
         }

         GameCanvas.clearKeyPressed();
      }
   }

   public void doClickUse(int i) {
      if (i == 0) {
         TYPE_UI = !TYPE_UI;
         this.page = 1;
         this.indexFocus = 0;
         if (TYPE_UI) {
            this.maxpage = list.size() / 5 + (list.size() % 5 > 0 ? 1 : 0);
         } else {
            this.maxpage = listUse.size() / 5 + (listUse.size() % 5 > 0 ? 1 : 0);
         }

         this.updatePageCards();
         hText = 0;
      } else if (i == 1) {
         if (this.focus_card != null) {
            Service.gI().SendRada(1, this.focus_card.id);
         }
      } else if (i == 2) {
         GameScr.gI().switchToMe();
      }

      SoundMn.gI();
   }

   public static void SetNum(int num, int numMax) {
      numCollected = num;
   }

   public void doKeyItem(int type) {
      int i = this.indexFocus;
      int j = this.page;
      if (type == 0) {
         i++;
      } else {
         i--;
      }

      if (i >= pageCardIds.length) {
         if (this.page < this.maxpage) {
            i = 0;
            j++;
         } else {
            i = pageCardIds.length - 1;
         }
      }

      if (i < 0) {
         if (this.page > 1) {
            i = pageCardIds.length - 1;
            j--;
         } else {
            i = 0;
         }
      }

      if (i != this.indexFocus) {
         this.indexFocus = i;
         cmyText = 0;
         hText = 0;
      }

      if (j != this.page) {
         this.page = j;
         this.updatePageCards();
      }
   }

   public void updatePageCards() {
      MyVector myvector = listUse;
      if (TYPE_UI) {
         myvector = list;
      }

      int i;
      int j = (i = (this.page - 1) * 5) + 5;

      for (int k = i; k < j; k++) {
         if (k < 0 || k >= myvector.size()) { // page 0: "next" on an empty list (run T3: the game thread died, slot closed)
            pageCardIds[k - i] = -1;
         } else {
            Info_RadaScr info_radascr;
            if ((info_radascr = (Info_RadaScr)myvector.elementAt(k)) != null) {
               pageCardIds[k - i] = info_radascr.id;
            }
         }
      }

      SoundMn.gI();
   }

   public void doKeyText(int type) {
      if ((cmyText += type * 12) < 0) {
         cmyText = 0;
      }

      if (cmyText > this.focus_card.cp.lim) {
         cmyText = this.focus_card.cp.lim;
      }
   }

   public final void update() {
      try {
         if (hText < 80 && (hText += 4) > 80) {
            hText = 80;
         }

         this.focus_card = Info_RadaScr.GetInfo(listUse, pageCardIds[this.indexFocus]);
         if (TYPE_UI) {
            this.focus_card = Info_RadaScr.GetInfo(list, pageCardIds[this.indexFocus]);
         }

         GameScr.gI().update();
         if (GameCanvas.gameTick % 10 < 6) {
            if (GameCanvas.gameTick % 2 == 0) {
               this.dyArrow--;
            }
         } else {
            this.dyArrow = 0;
         }

         if (this.focus_card != null) {
            int i = this.focus_card.amount * 100 / this.focus_card.maxAmount;
            this.hClip = i * imgBarFill.getHeight() / 100;
            i = numCollected * 100 / list.size();
            this.wProgress = i * imgProgressFill.getWidth() / 100;
            return;
         }
      } catch (Exception exception) {
         System.out.println("-upd-radaScr-null: " + exception.toString());
      }
   }

   public RadarScr() {
      TYPE_UI = true;
      Image image = mSystem.load("/radar/17.png");
      Image image1 = mSystem.load("/radar/3.png");
      Image image2 = mSystem.load("/radar/23.png");
      fraImgCard = new FrameImage(image, 28, 28);
      fraImgEmptySlot = new FrameImage(image1, 30, 30);
      fraImgSmall = new FrameImage(image2, 11, 11);
      imgBg = mSystem.load("/radar/0.png");
      imgArrowLeft = mSystem.load("/radar/1.png");
      imgArrowRight = mSystem.load("/radar/2.png");
      imgInfoBg = mSystem.load("/radar/17.png");
      imgFocus = mSystem.load("/radar/4.png");
      imgLock = mSystem.load("/radar/5.png");
      imgCmdUse = mSystem.load("/radar/6.png");
      imgRank = new Image[7];

      for (int i = 0; i < 7; i++) {
         imgRank[i] = mSystem.load("/radar/" + (i + 7) + ".png");
      }

      imgUse = mSystem.load("/radar/14.png");
      imgCmdRight = mSystem.load("/radar/15.png");
      imgCmdLeft = mSystem.load("/radar/16.png");
      imgInfoBg = mSystem.load("/radar/18.png");
      imgBarFill = mSystem.load("/radar/19.png");
      imgProgressBg = mSystem.load("/radar/20.png");
      imgProgressFill = mSystem.load("/radar/21.png");
      imgBarBg = mSystem.load("/radar/22.png");
      wUi = 200;
      hM = 219;
      xUi = GameCanvas.hw - (wUi + 40) / 2;
      yUi = GameCanvas.hh - hM / 2;
      xText = xUi + wUi - 81;
      yText = yUi + 29;
      wText = 120;
      hText = 80;
      xyArrow = new int[][]{{xUi + 34, yUi + hM - 42}, {xUi + wUi / 2 - imgFocus.getWidth() / 2, yUi + hM / 2 + 33}, {xUi + wUi - 41, yUi + hM - 42}};
      xyItem = new int[][]{
         {xUi + 25, yUi + hM - 82},
         {xUi + 57, yUi + hM - 62},
         {xUi + wUi / 2 - 14, yUi + hM - 102},
         {xUi + wUi - 57 - 28, yUi + hM - 62},
         {xUi + wUi - 25 - 28, yUi + hM - 82}
      };
      this.dxArrow = new int[2];
      this.dyArrow = 0;
      xMob = xUi + 73;
      yMob = yUi + hM / 2 + 5;
      yCmd = yUi + hM - 22;
      xCmd = new int[]{xUi + wUi / 2 - 8 - 80, xUi + wUi / 2 - 8, xUi + wUi / 2 - 8 + 80};
      dxCmd = new int[3];
      this.yBarBottom = yText + 10 + 70;
      this.hClip = 0;
      list = new MyVector("");
      listUse = new MyVector("");
      this.page = 1;
      this.maxpage = 2;
   }

   public static RadarScr getInstance() {
      if (instance == null) {
         instance = new RadarScr();
      }

      return instance;
   }
}
