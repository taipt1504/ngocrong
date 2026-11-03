package nro.ui;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.effect.Effect2;
import nro.gfx.SoundMn;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.model.Char;
import nro.screen.GameScr;
import nro.screen.mScreen;
import nro.util.MyVector;
import nro.util.Res;
import nro.util.mResources;
import nro.util.mSystem;

public final class Menu {
   public static Image imgMenu1 = mSystem.load("/mainImage/myTexture2dbtMenu1.png");
   public static Image imgMenu2 = mSystem.load("/mainImage/myTexture2dbtMenu2.png");
   public static int cmx;
   public static int[] menuTemY;
   public static int cmtoX;
   public static int cmxLim;
   public static int xc;
   public Command left = new Command(mResources.SELECT, 0);
   public Command right;
   public Command center;
   public int[] pointerDownLastX;
   public int menuW;
   public boolean isClose;
   public int cmdx;
   public boolean[] isNotClose;
   public int w;
   public boolean isDownWhenRunning;
   public int cmRun;
   public int menuY;
   public int menuX;
   public int menuH;
   public int pointerDownTime;
   public MyVector menuItems;
   public boolean disableClose;
   public int pointerDownFirstX;
   public boolean touch;
   public int tDelay;
   public boolean pointerIsDowning;
   public int cmvx;
   public int waitToPerform;
   public int menuSelectedItem;
   public boolean showMenu;
   public boolean close;

   public final void startAt(MyVector items, int x, int y) {
      this.startAt(items);
      this.menuX = x;
      this.menuY = y;

      while (this.menuY + this.menuH > GameCanvas.h) {
         this.menuY -= 2;
      }
      nro.hook.ui.UiMenuV.fit(this); // Control Manager: UI
   }

   public final void updateMenu() {
      if (this.cmRun != 0 && !this.pointerIsDowning) {
         if ((cmtoX = cmtoX + this.cmRun / 100) < 0) {
            cmtoX = 0;
         } else if (cmtoX > cmxLim) {
            cmtoX = cmxLim;
         } else {
            cmx = cmtoX;
         }

         this.cmRun = this.cmRun * 9 / 10;
         if (this.cmRun < 100 && this.cmRun > -100) {
            this.cmRun = 0;
         }
      }

      if (cmx != cmtoX && !this.pointerIsDowning) {
         this.cmvx = cmtoX - cmx << 2;
         this.cmdx = this.cmdx + this.cmvx;
         cmx = cmx + (this.cmdx >> 4);
         this.cmdx &= 15;
      }

      if (!this.isClose) {
         this.tDelay++;

         for (int i = 0; i < menuTemY.length; i++) {
            menuTemY[i] = this.menuY;
         }

         if (menuTemY[menuTemY.length - 1] <= this.menuY) {
            this.tDelay = 0;
         }
      } else {
         this.tDelay++;

         for (int j = 0; j < menuTemY.length; j++) {
            menuTemY[j] = GameCanvas.h;
         }

         if (menuTemY[menuTemY.length - 1] >= GameCanvas.h) {
            this.tDelay = 0;
            this.isClose = false;
            this.showMenu = false;
            InfoDlg.hide();
            if (this.close) {
               GameCanvas.panel.cp = null;
               Char.chatPopup = null;
               if (GameCanvas.panel2 != null && GameCanvas.panel2.cp != null) {
                  GameCanvas.panel2.cp = null;
               }
            } else if (this.touch) {
               GameCanvas.panel.cp = null;
               if (GameCanvas.panel2 != null && GameCanvas.panel2.cp != null) {
                  GameCanvas.panel2.cp = null;
               }

               Command command;
               if (this.menuSelectedItem >= 0 && (command = (Command)this.menuItems.elementAt(this.menuSelectedItem)) != null) {
                  SoundMn.gI();
                  command.performAction();
               }
            }
         }
      }

      if (xc != 0 && (xc >>= 1) < 0) {
         xc = 0;
      }

      if (!this.isScrolling() && this.waitToPerform > 0) {
         this.waitToPerform--;
         if (this.waitToPerform == 0) {
            if (this.menuSelectedItem >= 0 && !this.isNotClose[this.menuSelectedItem]) {
               this.isClose = true;
               this.touch = true;
               GameCanvas.panel.cp = null;
               return;
            }

            InfoDlg.hide();
            Command command1;
            if (this.menuSelectedItem >= 0 && (command1 = (Command)this.menuItems.elementAt(this.menuSelectedItem)) != null) {
               command1.performAction();
            }
         }
      }
   }

   public final void startAt(MyVector items) {
      if (!this.showMenu) {
         this.isClose = false;
         this.touch = false;
         this.close = false;
         this.tDelay = 0;
         if (items.size() == 1) {
            this.menuSelectedItem = 0;
            Command command;
            if ((command = (Command)items.elementAt(0)) != null && command.caption.equals(mResources.talk)) {
               command.performAction();
               this.showMenu = false;
               InfoDlg.showWait();
               return;
            }
         }

         SoundMn.gI();
         this.isNotClose = new boolean[items.size()];

         for (int i = 0; i < this.isNotClose.length; i++) {
            this.isNotClose[i] = false;
         }

         this.disableClose = false;
         ChatPopup.currChatPopup = null;
         Effect2.vEffect2.removeAllElements();
         Effect2.vEffect2Outside.removeAllElements();
         InfoDlg.hide();
         if (items.size() != 0) {
            this.menuItems = items;
            this.menuW = 60;
            this.menuH = 60;

            for (int j = 0; j < items.size(); j++) {
               Command command1;
               (command1 = (Command)items.elementAt(j)).playClickSound = false;
               mFont.tahoma_7_yellow.getWidth(command1.caption);
               command1.subCaption = mFont.tahoma_7_yellow.splitFontArray(command1.caption, this.menuW - 10);
            }

            menuTemY = new int[items.size()];
            this.menuX = (GameCanvas.w - items.size() * this.menuW) / 2;
            if (this.menuX <= 0) {
               this.menuX = 1;
            }

            this.menuY = GameCanvas.h - this.menuH - (Paint.hTab + 1) - 1;
            if (GameCanvas.isTouch) {
               this.menuY -= 3;
            }

            this.menuY += 27;

            for (int k = 0; k < menuTemY.length; k++) {
               menuTemY[k] = GameCanvas.h;
            }

            this.showMenu = true;
            this.menuSelectedItem = 0;
            if ((cmxLim = this.menuItems.size() * this.menuW - GameCanvas.w) < 0) {
               cmxLim = 0;
            }

            cmtoX = 0;
            cmx = 0;
            xc = 50;
            this.w = items.size() * this.menuW - 1;
            if (this.w > GameCanvas.w - 2) {
               this.w = GameCanvas.w - 2;
            }
            nro.hook.ui.UiMenuV.layout(this); // Control Manager: UI

            if (GameCanvas.isTouch) {
               this.menuSelectedItem = -1;
            }
         }
      }
   }

   public final void paintMenu(mGraphics g) {
      if (nro.hook.ui.UiMenuV.paint(this, g)) { // Control Manager: UI
         return; // Control Manager: UI
      } // Control Manager: UI
      if (!GameScr.gI().activeRongThan || !GameScr.gI().isUseFreez) {
         g.translate(-g.getTranslateX(), -g.getTranslateY());
         g.translate(-cmx, 0);

         for (int i = 0; i < this.menuItems.size(); i++) {
            if (i == this.menuSelectedItem) {
               g.drawImage(imgMenu2, this.menuX + i * this.menuW + 1, menuTemY[i] + 1, 0);
            } else {
               g.drawImage(imgMenu1, this.menuX + i * this.menuW + 1, menuTemY[i] + 1, 0);
            }

            Command command;
            String[] astring;
            if ((astring = (command = (Command)this.menuItems.elementAt(i)).subCaption) == null) {
               astring = new String[]{((Command)this.menuItems.elementAt(i)).caption};
            }

            int j = menuTemY[i] + (this.menuH - astring.length * 14) / 2 + 1;

            for (int k = 0; k < astring.length; k++) {
               if (i == this.menuSelectedItem) {
                  mFont.tahoma_7b_green2.drawString(g, astring[k], this.menuX + i * this.menuW + this.menuW / 2, j + k * 14, 2);
               } else if (command.isPlaySoundButton) {
                  mFont.tahoma_7b_red.drawString(g, astring[k], this.menuX + i * this.menuW + this.menuW / 2, j + k * 14, 2);
               } else {
                  mFont.tahoma_7b_dark.drawString(g, astring[k], this.menuX + i * this.menuW + this.menuW / 2, j + k * 14, 2);
               }
            }
         }

         g.translate(-g.getTranslateX(), -g.getTranslateY());
      }
   }

   public static void closeAll() {
      GameCanvas.menu.showMenu = false;
      GameCanvas.panel.isShow = false;
      GameCanvas.panel2.isShow = false;
      ChatPopup.currChatPopup = null;
      ChatPopup.serverChatPopUp = null;
      ChatPopup.scr = null;
      Effect2.vEffect2.removeAllElements();
      Effect2.vEffect2Outside.removeAllElements();
      Char.isLockKey = false;
      Char.ischangingMap = false;
      PopUp.vPopups.removeAllElements();
      GameScr.gI().auto = 0;
      GameCanvas.endDlg();
   }

   public Menu() {
      this.right = new Command(mResources.CLOSE, 0, GameCanvas.w - 71, GameCanvas.h - mScreen.cmdH + 1);
      this.center = null;
      this.pointerDownLastX = new int[3];
   }

   public boolean isScrolling() {
      return !this.isClose && menuTemY[menuTemY.length - 1] > this.menuY || this.isClose && menuTemY[menuTemY.length - 1] < GameCanvas.h;
   }

   public final void startAt(MyVector items, int pos) {
      this.startAt(items);
      this.disableClose = true;
   }

   public final void updateMenuKey() {
      if (nro.hook.ui.UiMenuV.updateKey(this)) { // Control Manager: UI
         return; // Control Manager: UI
      } // Control Manager: UI
      if ((!GameScr.gI().activeRongThan || !GameScr.gI().isUseFreez) && this.showMenu && !this.isScrolling()) {
         boolean i = false;
         int iDelta;
         if (GameCanvas.keyPressed[2] || GameCanvas.keyPressed[4]) {
            i = true;
            this.menuSelectedItem--;
            if (this.menuSelectedItem < 0) {
               this.menuSelectedItem = this.menuItems.size() - 1;
            }
         } else if (GameCanvas.keyPressed[8] || GameCanvas.keyPressed[6]) {
            i = true;
            this.menuSelectedItem++;
            if (this.menuSelectedItem > this.menuItems.size() - 1) {
               this.menuSelectedItem = 0;
            }
         } else if (GameCanvas.keyPressed[5]) {
            this.waitToPerform = 2;
         } else if (GameCanvas.keyPressed[12] && !GameScr.gI().isRongThanMenu()) {
            if (this.isScrolling()) {
               return;
            }

            if (this.left.idAction <= 0) {
               this.waitToPerform = 2;
            }

            SoundMn.gI();
         } else if (!GameScr.gI().isRongThanMenu() && !this.disableClose && (GameCanvas.keyPressed[13] || mScreen.getCmdPointerLast(this.right))) {
            if (this.isScrolling()) {
               return;
            }

            if (!this.close) {
               this.close = true;
            }

            this.isClose = true;
            SoundMn.gI();
         }

         if (i) {
            if ((cmtoX = this.menuSelectedItem * this.menuW + this.menuW - GameCanvas.w / 2) > cmxLim) {
               cmtoX = cmxLim;
            }

            if (cmtoX < 0) {
               cmtoX = 0;
            }

            if (this.menuSelectedItem == this.menuItems.size() - 1 || this.menuSelectedItem == 0) {
               cmx = cmtoX;
            }
         }

         i = true;
         if (GameCanvas.panel.cp != null && GameCanvas.panel.cp.isClip) {
            if (!GameCanvas.isPointerHoldIn(GameCanvas.panel.cp.cx, 0, GameCanvas.panel.cp.sayWidth + 2, GameCanvas.panel.cp.ch)) {
               i = true;
            } else {
               i = false;
               GameCanvas.panel.cp.updateKey();
            }
         }

         if (!nro.hook.ui.UiBag.secondTap(this) && !this.disableClose // Control Manager: UI (client-ui.md)
            && GameCanvas.isPointerJustRelease
            && !GameCanvas.isPointerHoldInRect(this.menuX, this.menuY, this.w, this.menuH)
            && !this.pointerIsDowning
            && !GameScr.gI().isRongThanMenu()
            && i) {
            if (!this.isScrolling()) {
               this.pointerDownTime = this.pointerDownFirstX = 0;
               this.pointerIsDowning = false;
               GameCanvas.clearAllPointerEvent();
               this.isClose = true;
               this.close = true;
               SoundMn.gI();
            }
         } else {
            if (GameCanvas.isPointerDown) {
               if (!this.pointerIsDowning && GameCanvas.isPointerHoldInRect(this.menuX, this.menuY, this.w, this.menuH)) {
                  for (int k = 0; k < this.pointerDownLastX.length; k++) {
                     this.pointerDownLastX[0] = GameCanvas.px;
                  }

                  this.pointerDownFirstX = GameCanvas.px;
                  this.pointerIsDowning = true;
                  this.isDownWhenRunning = this.cmRun != 0;
                  this.cmRun = 0;
               } else if (this.pointerIsDowning) {
                  this.pointerDownTime++;
                  if (this.pointerDownTime > 5 && this.pointerDownFirstX == GameCanvas.px && !this.isDownWhenRunning) {
                     this.pointerDownFirstX = -1000;
                     this.menuSelectedItem = (cmtoX + GameCanvas.px - this.menuX) / this.menuW;
                  }

                  if ((iDelta = GameCanvas.px - this.pointerDownLastX[0]) != 0 && this.menuSelectedItem != -1) {
                     this.menuSelectedItem = -1;
                  }

                  for (int j = this.pointerDownLastX.length - 1; j > 0; j--) {
                     this.pointerDownLastX[j] = this.pointerDownLastX[j - 1];
                  }

                  this.pointerDownLastX[0] = GameCanvas.px;
                  if ((cmtoX -= iDelta) < 0) {
                     cmtoX = 0;
                  }

                  if (cmtoX > cmxLim) {
                     cmtoX = cmxLim;
                  }

                  if (cmx < 0 || cmx > cmxLim) {
                     iDelta /= 2;
                  }

                  cmx -= iDelta;
               }
            }

            if (GameCanvas.isPointerJustRelease && this.pointerIsDowning) {
               iDelta = GameCanvas.px - this.pointerDownLastX[0];
               GameCanvas.isPointerJustRelease = false;
               if (Res.abs(iDelta) < 20 && Res.abs(GameCanvas.px - this.pointerDownFirstX) < 20 && !this.isDownWhenRunning) {
                  this.cmRun = 0;
                  cmtoX = cmx;
                  this.pointerDownFirstX = -1000;
                  this.menuSelectedItem = (cmtoX + GameCanvas.px - this.menuX) / this.menuW;
                  this.pointerDownTime = 0;
                  this.waitToPerform = nro.hook.ui.UiWaits.MENU_TAP; // Control Manager: UI (client-ui.md)
               } else if (this.menuSelectedItem != -1 && this.pointerDownTime > 5) {
                  this.pointerDownTime = 0;
                  this.waitToPerform = 1;
               } else if (this.menuSelectedItem == -1 && !this.isDownWhenRunning) {
                  if (cmx < 0) {
                     cmtoX = 0;
                  } else if (cmx > cmxLim) {
                     cmtoX = cmxLim;
                  } else {
                     int l;
                     byte b0;
                     if ((
                           l = GameCanvas.px
                              - this.pointerDownLastX[0]
                              + (this.pointerDownLastX[0] - this.pointerDownLastX[1])
                              + (this.pointerDownLastX[1] - this.pointerDownLastX[2])
                        )
                        > 10) {
                        b0 = 10;
                     } else if (l < -10) {
                        b0 = -10;
                     } else {
                        b0 = 0;
                     }

                     this.cmRun = -b0 * 100;
                  }
               }

               this.pointerIsDowning = false;
               this.pointerDownTime = 0;
               GameCanvas.isPointerJustRelease = false;
            }

            GameCanvas.clearKeyPressed();
            GameCanvas.clearKeyHold();
         }
      }
   }
}
