package nro.screen;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.TaiptMidlet;
import nro.effect.Effect2;
import nro.gfx.SoundMn;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.map.TileMap;
import nro.net.Service;
import nro.net.Session_ME;
import nro.ui.ChatPopup;
import nro.ui.Command;
import nro.ui.IActionListener;
import nro.ui.PopUp;
import nro.ui.TField;
import nro.util.MyVector;
import nro.util.Res;
import nro.util.Rms;
import nro.util.mResources;
import nro.util.mSystem;

public final class LoginScr extends mScreen implements IActionListener {
   public static boolean isContinueToLogin = false;
   public static boolean isUpdateData;
   public static long lastTimeLogin;
   public static Image imgTitle;
   public static short timeLogin;
   public static long currTimeLogin;
   public static String serverName;
   public static boolean isUpdateItem;
   public static boolean isUpdateAll;
   public static boolean isUpdateSkill;
   public static boolean isUpdateMap;
   public boolean isCheck = false;
   public boolean isRes = false;
   public int tipIndex = -1;
   public boolean isLogin2 = false;
   public int v = 2;
   public int g = 0;
   public int ylogo = -40;
   public int dir = 1;
   public int yLog = GameCanvas.hh - 30;
   public int defYL;
   public int yL;
   public int wC;
   public int yt;
   public TField tfUser;
   public TField tfPass;
   public Command cmdCallHotline;
   public int focus;
   public Command cmdLoginPlay;
   public Command cmdRes;
   public Command cmdBackFromRegister;
   public Command cmdChangeServer;
   public Command cmdMenu;
   public int unusedFormWidth;
   public int xLog;
   public Command cmdRegisterOK;
   public Command cmdOK;

   public final void keyPress(int keyCode) {
      if (this.tfUser.isFocus) {
         this.tfUser.keyPressed(keyCode);
      } else if (this.tfPass.isFocus) {
         this.tfPass.keyPressed(keyCode);
      }

      super.keyPress(keyCode);
   }

   public final void paint(mGraphics graphics) {
      GameCanvas.paintBGGameScr(graphics);
      int i = this.tfUser.y - 50;
      if (GameCanvas.h <= 220) {
         i += 5;
      }

      mFont.tahoma_7_white.drawString(graphics, "v2.5.0", GameCanvas.w - 2, 17, 1, mFont.tahoma_7_grey);
      if (mSystem.clientType == 1 && !GameCanvas.isTouch) {
         mFont.tahoma_7_white.drawString(graphics, ServerListScreen.linkweb, GameCanvas.w - 2, GameCanvas.h - 15, 1, mFont.tahoma_7_grey);
      } else {
         mFont.tahoma_7_white.drawString(graphics, ServerListScreen.linkweb, GameCanvas.w - 2, 2, 1, mFont.tahoma_7_grey);
      }

      if (GameCanvas.currentDialog == null) {
         int j = GameCanvas.w >= 200 ? 180 : 160;
         PopUp.paintPopUp(graphics, this.xLog, this.yLog - 10, j, 105, -1, true);
         if (GameCanvas.h > 160 && imgTitle != null) {
            graphics.drawImage(imgTitle, GameCanvas.hw, i, 3);
         }

         short short1 = 184;
         if (184 >= GameCanvas.w) {
            short1 = 152;
         }

         this.xLog = GameCanvas.w / 2 - short1 / 2;
         this.tfUser.x = this.xLog + 10;
         this.tfUser.y = this.yLog + 20;
         this.tfPass.x = this.xLog + 10;
         this.tfPass.y = this.yLog + 55;
         this.tfUser.paint(graphics);
         this.tfPass.paint(graphics);
         if (GameCanvas.w < 176) {
            mFont.tahoma_7b_green2.drawString(graphics, mResources.acc + ":", this.tfUser.x - 35, this.tfUser.y + 7, 0);
            mFont.tahoma_7b_green2.drawString(graphics, mResources.pwd + ":", this.tfPass.x - 35, this.tfPass.y + 7, 0);
            mFont.tahoma_7b_green2.drawString(graphics, mResources.server + ": " + serverName, GameCanvas.w / 2, this.tfPass.y + 32, 2);
         }
      }

      super.paint(graphics);
      this.cmdChangeServer.paint(graphics);
   }

   public void actRegisterLeft() {
      if (this.isLogin2) {
         this.doLogin();
      } else {
         this.isRes = false;
         this.tfPass.isFocus = false;
         this.tfUser.isFocus = true;
         super.left = this.cmdMenu;
      }
   }

   public final void update() {
      if (timeLogin > 0) {
         GameCanvas.startWaitDlg();
         if ((currTimeLogin = System.currentTimeMillis()) - lastTimeLogin >= 1000L) {
            if (--timeLogin == 0) {
               GameCanvas.loginScr.doLogin();
            }

            lastTimeLogin = currTimeLogin;
         }
      }

      if (this.isLogin2 && !this.isRes) {
         this.tfUser.name = (mResources.language == 2 ? "" : mResources.phone + "/") + mResources.email;
         this.tfPass.name = mResources.password;
         this.tfUser.isPaintCarret = false;
         this.tfPass.isPaintCarret = false;
         this.tfUser.update();
         this.tfPass.update();
      } else {
         this.tfUser.name = (mResources.language == 2 ? "" : mResources.phone + "/") + mResources.email;
         this.tfPass.name = mResources.password;
         this.tfUser.update();
         this.tfPass.update();
      }

      for (int i = 0; i < Effect2.vEffect2.size(); i++) {
         ((Effect2)Effect2.vEffect2.elementAt(i)).update();
      }

      if (isUpdateAll && !isUpdateData && !isUpdateItem && !isUpdateMap && !isUpdateSkill) {
         isUpdateAll = false;
         System.gc();
         Service.gI().finishUpdate();
      }

      if (++GameScr.cmx > GameCanvas.w * 3 + 100) {
         GameScr.cmx = 100;
      }

      if (ChatPopup.currChatPopup == null) {
         if (this.defYL != this.yL) {
            this.yL = this.yL + (this.defYL - this.yL >> 1);
         }

         if (this.g >= 0) {
            this.ylogo = this.ylogo + this.dir * this.g;
            this.g = this.g + this.dir * this.v;
            if (this.g <= 0) {
               this.dir = -this.dir;
            }

            if (this.ylogo > 0) {
               this.dir = -this.dir;
               this.g = this.g - 2 * this.v;
            }
         }

         if (this.tipIndex >= 0 && GameCanvas.gameTick % 100 == 0) {
            this.tipIndex++;
            if (this.tipIndex >= mResources.gameTips.length) {
               this.tipIndex = 0;
            }

            if (GameCanvas.currentDialog == GameCanvas.msgdlg && GameCanvas.msgdlg.isWait) {
               GameCanvas.msgdlg.setInfo(mResources.gameTips[this.tipIndex]);
            }
         }

         if (this.isLogin2 && !this.isRes) {
            this.tfUser.isPaintCarret = false;
            this.tfPass.isPaintCarret = false;
            this.tfUser.update();
            this.tfPass.update();
         } else {
            this.tfUser.name = (mResources.language == 2 ? "" : mResources.phone + "/") + mResources.email;
            this.tfPass.name = mResources.password;
            this.tfUser.update();
            this.tfPass.update();
         }

         if (GameCanvas.isTouch) {
            if (this.isRes) {
               super.center = this.cmdRes;
               super.left = this.cmdBackFromRegister;
            } else {
               super.center = this.cmdRegisterOK;
               super.left = this.cmdOK;
            }

            if (this.cmdChangeServer != null && this.cmdChangeServer.isPointerPressInside()) {
               this.cmdChangeServer.performAction();
               return;
            }
         } else {
            if (this.isRes) {
               super.center = this.cmdRes;
               super.left = this.cmdBackFromRegister;
               return;
            }

            super.center = this.cmdRegisterOK;
            super.left = this.cmdOK;
         }
      }
   }

   public static void backToRegister() {
      mSystem.currentTimeMillis();
      if (GameCanvas.loginScr.isLogin2) {
         GameCanvas.startYesNoDlg(
            mResources.confirmChangeAccount,
            new Command(mResources.YES, GameCanvas.panel, 10019, null),
            new Command(mResources.NO, GameCanvas.panel, 10020, null)
         );
      } else {
         ServerScr.onlyShowPlayedServers = false;
         GameCanvas.resetToLoginScr();
      }
   }

   public final void endDlg() {
      GameCanvas.endDlg();
      GameCanvas.startOKDlg(mResources.registerGuide);
      this.isRes = true;
      this.tfPass.isFocus = false;
      this.tfUser.isFocus = true;
   }

   public final void updateKey() {
      if (GameCanvas.isTouch && this.cmdCallHotline != null && this.cmdCallHotline.isPointerPressInside()) {
         this.cmdCallHotline.performAction();
      }

      if (!isContinueToLogin) {
         if (!GameCanvas.isTouch) {
            if (this.tfUser.isFocus) {
               super.right = this.tfUser.cmdClear;
            } else {
               super.right = this.tfPass.cmdClear;
            }
         }

         if (GameCanvas.keyPressed[2]) {
            this.focus--;
            if (this.focus < 0) {
               this.focus = 1;
            }
         } else if (GameCanvas.keyPressed[8]) {
            this.focus++;
            if (this.focus > 1) {
               this.focus = 1;
            }
         }

         if (GameCanvas.keyPressed[2] || GameCanvas.keyPressed[8]) {
            GameCanvas.clearKeyPressed();
            if (!this.isLogin2 || this.isRes) {
               if (this.focus == 1) {
                  this.tfUser.isFocus = false;
                  this.tfPass.isFocus = true;
               } else if (this.focus == 0) {
                  this.tfUser.isFocus = true;
                  this.tfPass.isFocus = false;
               } else {
                  this.tfUser.isFocus = false;
                  this.tfPass.isFocus = false;
               }
            }
         }

         if (GameCanvas.isTouch) {
            if (this.isRes) {
               super.center = this.cmdRes;
               super.left = this.cmdBackFromRegister;
            } else {
               super.center = this.cmdRegisterOK;
               super.left = this.cmdOK;
            }
         } else if (this.isRes) {
            super.center = this.cmdRes;
            super.left = this.cmdBackFromRegister;
         } else {
            super.center = this.cmdRegisterOK;
            super.left = this.cmdOK;
         }

         if (GameCanvas.isPointerJustRelease && (!this.isLogin2 || this.isRes)) {
            if (GameCanvas.isPointerHoldIn(this.tfUser.x, this.tfUser.y, this.tfUser.width, this.tfUser.height)) {
               this.focus = 0;
            } else if (GameCanvas.isPointerHoldIn(this.tfPass.x, this.tfPass.y, this.tfPass.width, this.tfPass.height)) {
               this.focus = 1;
            }
         }

         super.updateKey();
         GameCanvas.clearKeyPressed();
      }
   }

   public final void doLogin() {
      Res.outz("user ao= " + Rms.loadRMSString(Rms.rmsUserAo + ServerListScreen.ipSelect));
      String s = Rms.loadRMSString(Rms.rmsAcc);
      String s1 = Rms.loadRMSString(Rms.rmsPass);
      if ((s == null || s.equals(""))
         && Rms.loadRMSString(Rms.rmsUserAo + ServerListScreen.ipSelect) != null
         && !Rms.loadRMSString(Rms.rmsUserAo + ServerListScreen.ipSelect).equals("")) {
         this.isLogin2 = true;
      } else {
         this.isLogin2 = false;
      }

      Res.outz("isLogin 2= " + this.isLogin2);
      if ((s == null || s.equals("")) && this.isLogin2) {
         s = Rms.loadRMSString(Rms.rmsUserAo + ServerListScreen.ipSelect);
         s1 = "a";
      }

      Res.outz("user = " + s + " pass= " + s1);
      if (s != null && s1 != null && !s.equals("")) {
         if (s1.equals("")) {
            this.focus = 1;
            this.tfUser.isFocus = false;
            this.tfPass.isFocus = true;
            if (!GameCanvas.isTouch) {
               super.right = this.tfPass.cmdClear;
            }
         } else {
            if (!Session_ME.gI().isConnected()) {
               GameCanvas.connect();
            }

            Service.gI().login(s, s1, "2.5.0", (byte)(this.isLogin2 ? 1 : 0));
            Rms.saveRMSInt(ServerListScreen.rmsSvSelect, ServerListScreen.ipSelect);
            if (Session_ME.gI().connected) {
               GameCanvas.startWaitDlg();
            } else {
               GameCanvas.startOK(mResources.maychutathoacmatsong + " [0]", 8884, null);
            }

            this.focus = 0;
            if (!this.isLogin2) {
               this.actRegisterLeft();
            }

            mSystem.currentTimeMillis();
         }
      }
   }

   public final void perform(int idAction, Object p) {
      switch (idAction) {
         case 13:
            switch (mSystem.clientType) {
               case 1:
                  mSystem.openHotlineUrl();
                  return;
               case 2:
               case 4:
               default:
                  return;
               case 3:
               case 5:
                  return;
               case 6:
                  return;
            }
         case 101:
            GameCanvas.serverScreen.switchToMe();
            return;
         case 1000:
            try {
               TaiptMidlet.instance.platformRequest((String)p);
            } catch (Exception exception1) {
               exception1.printStackTrace();
            }

            GameCanvas.endDlg();
            return;
         case 1001:
            GameCanvas.endDlg();
            this.isRes = false;
            return;
         case 1002:
            GameCanvas.startWaitDlg();
            String s;
            if ((s = Rms.loadRMSString("userAo" + ServerListScreen.ipSelect)) != null && !s.equals("")) {
               GameCanvas.loginScr.isLogin2 = true;
               GameCanvas.connect();
               Service.gI().setClientType();
               Service.gI().login(s, "", "2.5.0", (byte)1);
               return;
            }

            Service.gI().login2("");
            return;
         case 1003:
            GameCanvas.startOKDlg(mResources.recoverPasswordUrlMsg);
            return;
         case 1004:
            ServerListScreen.doUpdateServer();
            GameCanvas.serverScreen.switchToMe();
            return;
         case 1005:
            try {
               TaiptMidlet.instance.platformRequest("http://ngocrongonline.com");
               return;
            } catch (Exception exception) {
               exception.printStackTrace();
               return;
            }
         case 2000:
            return;
         case 2001:
            if (this.isCheck) {
               this.isCheck = false;
               return;
            }

            this.isCheck = true;
            return;
         case 2002:
            LoginScr loginscr = this;
            if (this.tfUser.getText().equals("")) {
               GameCanvas.startOKDlg(mResources.emailOrPhoneBlank);
            } else {
               this.tfUser.getText().toCharArray();
               if (this.tfPass.getText().equals("")) {
                  GameCanvas.startOKDlg(mResources.passwordBlank);
               } else {
                  if (this.tfUser.getText().length() >= 5) {
                     String s4 = null;
                     boolean flag;
                     if (mResources.language == 2) {
                        if (this.tfUser.getText().indexOf("@") == -1 || this.tfUser.getText().indexOf(".") == -1) {
                           s4 = mResources.invalidEmail;
                        }

                        flag = false;
                     } else {
                        try {
                           Long.parseLong(loginscr.tfUser.getText());
                           if (loginscr.tfUser.getText().length() < 8
                              || loginscr.tfUser.getText().length() > 12
                              || !loginscr.tfUser.getText().startsWith("0") && !loginscr.tfUser.getText().startsWith("84")) {
                              s4 = mResources.invalidPhone;
                           }

                           flag = true;
                        } catch (Exception exception2) {
                           if (this.tfUser.getText().indexOf("@") == -1 || this.tfUser.getText().indexOf(".") == -1) {
                              s4 = mResources.invalidEmail;
                           }

                           flag = false;
                        }
                     }

                     if (s4 != null) {
                        GameCanvas.startOKDlg(s4);
                     } else {
                        GameCanvas.msgdlg
                           .setInfo(
                              mResources.checkInfoToRecover
                                 + (flag ? mResources.phone + ": " : mResources.email + ": ")
                                 + this.tfUser.getText()
                                 + "\n"
                                 + mResources.password
                                 + ": "
                                 + this.tfPass.getText(),
                              new Command(mResources.ACCEPT, this, 4000, null),
                              (Command)null,
                              new Command(mResources.NO, GameCanvas.instance, 8882, null)
                           );
                     }

                     GameCanvas.currentDialog = GameCanvas.msgdlg;
                     return;
                  }

                  GameCanvas.startOKDlg(mResources.usernameTooShort);
               }
            }
            break;
         case 2003:
            MyVector myvector;
            (myvector = new MyVector("vMenu Login")).addElement(new Command(mResources.registerNewAccount, this, 2004, null));
            if (!this.isLogin2) {
               myvector.addElement(new Command(mResources.selectServerTwoLine, this, 1004, null));
            }

            myvector.addElement(new Command(mResources.forgotPassword, this, 1003, null));
            myvector.addElement(new Command(mResources.websiteForum, this, 1005, null));
            if (Rms.loadRMSInt("lowGraphic") == 1) {
               myvector.addElement(new Command(mResources.highGraphics, this, 10041, null));
            } else {
               myvector.addElement(new Command(mResources.lowGraphics, this, 10042, null));
            }

            myvector.addElement(new Command(mResources.exit, GameCanvas.instance, 8885, null));
            GameCanvas.menu.startAt(myvector);
            return;
         case 2004:
            this.endDlg();
            return;
         case 2008:
            Rms.saveRMSString(Rms.rmsAcc, this.tfUser.getText().trim());
            Rms.saveRMSString(Rms.rmsPass, this.tfPass.getText().trim());
            if (ServerListScreen.loadScreen) {
               GameCanvas.serverScreen.switchToMe();
               return;
            }

            GameCanvas.serverScreen.show2();
            return;
         case 4000:
            String s1 = this.tfUser.getText();
            GameCanvas.startWaitDlg(mResources.connecting);
            GameCanvas.connect();
            GameCanvas.startWaitDlg(mResources.registering);
            Service service = Service.gI();
            String s2 = this.tfPass.getText();
            String s3 = Rms.loadRMSString(Rms.rmsUserAo + ServerListScreen.ipSelect);
            Rms.loadRMSString("passAo");
            service.requestRegister(s1, s2, s3, "2.5.0");
            Rms.saveRMSString("acc", s1);
            Rms.saveRMSString(Rms.rmsPass, this.tfPass.getText());
            break;
         case 10021:
            this.actRegisterLeft();
            return;
         case 10041:
            Rms.saveRMSInt("lowGraphic", 0);
            GameCanvas.startOK(mResources.plsRestartGame, 8885, null);
            return;
         case 10042:
            Rms.saveRMSInt("lowGraphic", 1);
            GameCanvas.startOK(mResources.plsRestartGame, 8885, null);
            return;
      }
   }

   public LoginScr() {
      if ((TileMap.bgID = (byte)(System.currentTimeMillis() % 9L)) == 5 || TileMap.bgID == 6) {
         TileMap.bgID = 4;
      }

      GameScr.loadCamera(-1, -1);
      GameScr.cmx = 100;
      GameScr.cmy = 200;
      if (GameCanvas.h > 200) {
         this.defYL = GameCanvas.hh - 80;
      } else {
         this.defYL = GameCanvas.hh - 65;
      }

      this.yL = -50;
      int i = GameCanvas.w >= 200 ? 160 : 140;
      this.wC = i;
      this.yt = GameCanvas.hh - mScreen.ITEM_HEIGHT - 5;
      if (GameCanvas.h <= 160) {
         this.yt = 20;
      }

      this.tfUser = new TField();
      this.tfUser.y = GameCanvas.hh - mScreen.ITEM_HEIGHT - 9;
      this.tfUser.width = this.wC;
      this.tfUser.height = mScreen.ITEM_HEIGHT + 2;
      this.tfUser.isFocus = true;
      this.tfUser.setIputType(0);
      this.tfUser.name = (mResources.language == 2 ? "" : mResources.phone + "/") + mResources.email;
      this.tfPass = new TField();
      this.tfPass.y = GameCanvas.hh - 4;
      this.tfPass.setIputType(2);
      this.tfPass.width = this.wC;
      this.tfPass.height = mScreen.ITEM_HEIGHT + 2;
      this.yt += 35;
      this.isCheck = true;
      if ((i = Rms.loadRMSInt(Rms.rmsCheck)) == 1) {
         this.isCheck = true;
      } else if (i == 2) {
         this.isCheck = false;
      }

      this.tfUser.setText(Rms.loadRMSString(Rms.rmsAcc));
      this.tfPass.setText(Rms.loadRMSString(Rms.rmsPass));
      this.tfUser.setText((String)null);
      this.tfPass.setText((String)null);
      if (this.cmdCallHotline == null) {
         this.cmdCallHotline = new Command("Gọi hotline", this, 13, null);
         this.cmdCallHotline.x = GameCanvas.w - 75;
         if (mSystem.clientType == 1 && !GameCanvas.isTouch) {
            this.cmdCallHotline.y = GameCanvas.h - 20;
         } else {
            this.cmdCallHotline.y = 8;
         }
      }

      this.focus = 0;
      this.cmdLoginPlay = new Command(GameCanvas.w > 200 ? mResources.login : mResources.loginShort, GameCanvas.instance, 888393, null);
      new Command(mResources.remember, this, 2001, null);
      this.cmdRes = new Command(mResources.register, this, 2002, null);
      this.cmdBackFromRegister = new Command(mResources.CANCEL, this, 10021, null);
      this.cmdChangeServer = new Command(mResources.close, this, 101, null);
      super.left = this.cmdMenu = new Command(mResources.menu, this, 2003, null);
      if (GameCanvas.isTouch) {
         this.cmdLoginPlay.x = GameCanvas.w / 2 + 8;
         this.cmdMenu.x = GameCanvas.w / 2 - mScreen.cmdW - 8;
         if (GameCanvas.h >= 200) {
            this.cmdLoginPlay.y = this.yLog + 110;
            this.cmdMenu.y = this.yLog + 110;
         }

         this.cmdBackFromRegister.x = GameCanvas.w / 2 + 3;
         this.cmdBackFromRegister.y = this.yLog + 110;
         this.cmdRes.x = GameCanvas.w / 2 - 84;
         this.cmdRes.y = this.cmdMenu.y;
         this.cmdChangeServer.x = 2;
         this.cmdChangeServer.y = GameCanvas.h - mScreen.cmdH;
      }

      this.unusedFormWidth = 170;
      short short1 = 184;
      if (184 >= GameCanvas.w) {
         short1 = 152;
      }

      this.xLog = GameCanvas.w / 2 - short1 / 2;
      this.yLog = GameCanvas.hh - 30;
      this.tfUser.x = this.xLog + 10;
      this.tfUser.y = this.yLog + 20;
      this.cmdRegisterOK = new Command(mResources.OK, this, 2008, null);
      this.cmdRegisterOK.x = GameCanvas.w / 2 - 84;
      this.cmdRegisterOK.y = this.cmdLoginPlay.y;
      this.cmdOK = new Command(mResources.forgotPassword, this, 1003, null);
      this.cmdOK.x = GameCanvas.w / 2 + 3;
      this.cmdOK.y = this.cmdLoginPlay.y;
      super.center = this.cmdRegisterOK;
      super.left = this.cmdOK;
   }

   static {
      int[] aint = new int[]{0, 8, 2, 6, 9};
   }

   public final void switchToMe() {
      SoundMn.gI();
      this.tfUser.isFocus = true;
      this.tfPass.isFocus = false;
      if (GameCanvas.isTouch) {
         this.tfUser.isFocus = false;
      }

      GameCanvas.loadBG(0);
      super.left = new Command(mResources.close, this, 101, null);
      super.switchToMe();
      System.gc();
   }

   public final void saveAccount() {
      if (this.isCheck) {
         Rms.saveRMSInt(Rms.rmsCheck, 1);
         Rms.saveRMSString(Rms.rmsAcc, this.tfUser.getText().toLowerCase().trim());
         Rms.saveRMSString(Rms.rmsPass, this.tfPass.getText().toLowerCase().trim());
      } else {
         Rms.saveRMSInt(Rms.rmsCheck, 2);
         Rms.saveRMSString(Rms.rmsAcc, "");
         Rms.saveRMSString(Rms.rmsPass, "");
      }
   }
}
