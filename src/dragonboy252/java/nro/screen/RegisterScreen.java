package nro.screen;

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
import nro.util.Rms;
import nro.util.mResources;

public final class RegisterScreen extends mScreen implements IActionListener {
   public static boolean isContinueToLogin = false;
   public boolean isCheck = false;
   public boolean isRes = false;
   public int yLog = 130;
   public int tipid = -1;
   public boolean unusedFlag = false;
   public int gravity = 2;
   public int vLogo = 0;
   public int yLogo = -40;
   public int logoDir = 1;
   public int defYL;
   public int yL;
   public int yt;
   public TField tfSodt;
   public TField tfUser;
   public TField tfNgay;
   public TField tfThang;
   public TField tfNam;
   public TField tfDiachi;
   public TField tfCMND;
   public TField tfNgayCap;
   public TField tfNoiCap;
   public int focus;
   public Command cmdLogin;
   public Command cmdRes;
   public Command cmdBackFromRegister;
   public Command cmdMenu;
   public int unusedFormWidth;
   public int xLog;
   public Command cmdOK;
   public Command cmdFogetPass;

   static {
      int[] aint = new int[]{0, 8, 2, 6, 9};
   }

   public final void keyPress(int keyCode) {
      if (this.tfUser.isFocus) {
         this.tfUser.keyPressed(keyCode);
      } else if (this.tfNgay.isFocus) {
         this.tfNgay.keyPressed(keyCode);
      }

      super.keyPress(keyCode);
   }

   public final void switchToMe() {
      System.out.println("Res switch");
      SoundMn.gI();
      this.tfUser.isFocus = true;
      this.tfNgay.isFocus = false;
      if (GameCanvas.isTouch) {
         this.tfUser.isFocus = false;
      }

      super.switchToMe();
   }

   public final void update() {
      this.tfUser.update();
      this.tfSodt.update();
      this.tfNgay.update();
      this.tfThang.update();
      this.tfNam.update();

      for (int i = 0; i < Effect2.vEffect2.size(); i++) {
         ((Effect2)Effect2.vEffect2.elementAt(i)).update();
      }

      if (++GameScr.cmx > GameCanvas.w * 3 + 100) {
         GameScr.cmx = 100;
      }

      if (ChatPopup.currChatPopup == null) {
         if (this.defYL != this.yL) {
            this.yL = this.yL + (this.defYL - this.yL >> 1);
         }

         if (this.vLogo >= 0) {
            this.yLogo = this.yLogo + this.logoDir * this.vLogo;
            this.vLogo = this.vLogo + this.logoDir * this.gravity;
            if (this.vLogo <= 0) {
               this.logoDir = -this.logoDir;
            }

            if (this.yLogo > 0) {
               this.logoDir = -this.logoDir;
               this.vLogo = this.vLogo - 2 * this.gravity;
            }
         }

         if (this.tipid >= 0 && GameCanvas.gameTick % 100 == 0) {
            this.tipid++;
            if (this.tipid >= mResources.gameTips.length) {
               this.tipid = 0;
            }

            if (GameCanvas.currentDialog == GameCanvas.msgdlg && GameCanvas.msgdlg.isWait) {
               GameCanvas.msgdlg.setInfo(mResources.gameTips[this.tipid]);
            }
         }

         if (GameCanvas.isTouch) {
            if (this.isRes) {
               super.center = this.cmdRes;
               super.left = this.cmdBackFromRegister;
            } else {
               super.center = this.cmdOK;
               super.left = this.cmdFogetPass;
            }
         } else if (this.isRes) {
            super.center = this.cmdRes;
            super.left = this.cmdBackFromRegister;
         } else {
            super.center = this.cmdOK;
            super.left = this.cmdFogetPass;
         }
      }
   }

   public RegisterScreen(byte type) {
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
      this.yt = GameCanvas.hh - mScreen.ITEM_HEIGHT - 5;
      if (GameCanvas.h <= 160) {
         this.yt = 20;
      }

      this.tfSodt = new TField();
      this.tfSodt.setIputType(1);
      this.tfSodt.width = 220;
      this.tfSodt.height = mScreen.ITEM_HEIGHT + 2;
      this.tfSodt.name = "Số điện thoại";
      if (type == 1) {
         this.tfSodt.setText("01234567890");
      }

      this.tfUser = new TField();
      this.tfUser.width = 220;
      this.tfUser.height = mScreen.ITEM_HEIGHT + 2;
      this.tfUser.isFocus = true;
      this.tfUser.name = "Họ và tên";
      if (type == 1) {
         this.tfUser.setText("Nguyễn Văn A");
      }

      this.tfUser.setIputType(0);
      this.tfNgay = new TField();
      this.tfNgay.setIputType(1);
      this.tfNgay.width = 70;
      this.tfNgay.height = mScreen.ITEM_HEIGHT + 2;
      this.tfNgay.name = "Ngày sinh";
      if (type == 1) {
         this.tfNgay.setText("01");
      }

      this.tfThang = new TField();
      this.tfThang.setIputType(1);
      this.tfThang.width = 70;
      this.tfThang.height = mScreen.ITEM_HEIGHT + 2;
      this.tfThang.name = "Tháng sinh";
      if (type == 1) {
         this.tfThang.setText("01");
      }

      this.tfNam = new TField();
      this.tfNam.setIputType(1);
      this.tfNam.width = 70;
      this.tfNam.height = mScreen.ITEM_HEIGHT + 2;
      this.tfNam.name = "Năm sinh";
      if (type == 1) {
         this.tfNam.setText("1980");
      }

      this.tfDiachi = new TField();
      this.tfDiachi.setIputType(0);
      this.tfDiachi.width = 220;
      this.tfDiachi.height = mScreen.ITEM_HEIGHT + 2;
      this.tfDiachi.name = "Địa chỉ đăng ký thường trú";
      if (type == 1) {
         this.tfDiachi.setText("123 đường số 1, Quận 1, TP.HCM");
      }

      this.tfCMND = new TField();
      this.tfCMND.setIputType(1);
      this.tfCMND.width = 220;
      this.tfCMND.height = mScreen.ITEM_HEIGHT + 2;
      this.tfCMND.name = "Số Chứng minh nhân dân hoặc số hộ chiếu";
      if (type == 1) {
         this.tfCMND.setText("123456789");
      }

      this.tfNgayCap = new TField();
      this.tfNgayCap.setIputType(0);
      this.tfNgayCap.width = 220;
      this.tfNgayCap.height = mScreen.ITEM_HEIGHT + 2;
      this.tfNgayCap.name = "Ngày cấp";
      if (type == 1) {
         this.tfNgayCap.setText("01/01/1990");
      }

      this.tfNoiCap = new TField();
      this.tfNoiCap.setIputType(0);
      this.tfNoiCap.width = 220;
      this.tfNoiCap.height = mScreen.ITEM_HEIGHT + 2;
      this.tfNoiCap.name = "Nơi cấp";
      if (type == 1) {
         this.tfNoiCap.setText("TP.HCM");
      }

      this.yt += 35;
      this.isCheck = true;
      this.focus = 0;
      this.cmdLogin = new Command(GameCanvas.w > 200 ? mResources.login : mResources.loginShort, GameCanvas.instance, 888393, null);
      new Command(mResources.remember, this, 2001, null);
      this.cmdRes = new Command(mResources.register, this, 2002, null);
      this.cmdBackFromRegister = new Command(mResources.CANCEL, this, 10021, null);
      super.left = this.cmdMenu = new Command(mResources.menu, this, 2003, null);
      if (GameCanvas.isTouch) {
         this.cmdLogin.x = GameCanvas.w / 2 - 100;
         this.cmdMenu.x = GameCanvas.w / 2 - mScreen.cmdW - 8;
         if (GameCanvas.h >= 200) {
            this.cmdLogin.y = GameCanvas.h / 2 - 40;
            this.cmdMenu.y = this.yLog + 110;
         }

         this.cmdBackFromRegister.x = GameCanvas.w / 2 + 3;
         this.cmdBackFromRegister.y = this.yLog + 110;
         this.cmdRes.x = GameCanvas.w / 2 - 84;
         this.cmdRes.y = this.cmdMenu.y;
      }

      this.unusedFormWidth = 170;
      short short1 = 184;
      if (184 >= GameCanvas.w) {
         short1 = 152;
      }

      this.xLog = GameCanvas.w / 2 - short1 / 2;
      this.yLog = 5;
      this.tfUser.x = this.xLog + 10;
      this.tfUser.y = this.yLog + 20;
      this.cmdOK = new Command(mResources.OK, this, 2008, null);
      this.cmdOK.x = 260;
      this.cmdOK.y = GameCanvas.h - 60;
      this.cmdFogetPass = new Command("Thoát", this, 1003, null);
      this.cmdFogetPass.x = 260;
      this.cmdFogetPass.y = GameCanvas.h - 30;
      this.cmdOK.x = GameCanvas.w / 2 - 80;
      this.cmdFogetPass.x = GameCanvas.w / 2 + 10;
      this.cmdFogetPass.y = this.cmdOK.y = GameCanvas.h - 25;
      super.center = this.cmdOK;
      super.left = this.cmdFogetPass;
   }

   public final void perform(int idAction, Object p) {
      switch (idAction) {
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
            return;
         case 1003:
            GameCanvas.serverScreen.switchToMe();
            Session_ME.gI().close();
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
            RegisterScreen registerscreen = this;
            if (this.tfUser.getText().equals("")) {
               GameCanvas.startOKDlg(mResources.emailOrPhoneBlank);
            } else {
               this.tfUser.getText().toCharArray();
               if (this.tfNgay.getText().equals("")) {
                  GameCanvas.startOKDlg(mResources.passwordBlank);
               } else {
                  if (this.tfUser.getText().length() >= 5) {
                     String s = null;
                     boolean flag;
                     if (mResources.language == 2) {
                        if (this.tfUser.getText().indexOf("@") == -1 || this.tfUser.getText().indexOf(".") == -1) {
                           s = mResources.invalidEmail;
                        }

                        flag = false;
                     } else {
                        try {
                           Long.parseLong(registerscreen.tfUser.getText());
                           if (registerscreen.tfUser.getText().length() < 8
                              || registerscreen.tfUser.getText().length() > 12
                              || !registerscreen.tfUser.getText().startsWith("0") && !registerscreen.tfUser.getText().startsWith("84")) {
                              s = mResources.invalidPhone;
                           }

                           flag = true;
                        } catch (Exception exception2) {
                           if (this.tfUser.getText().indexOf("@") == -1 || this.tfUser.getText().indexOf(".") == -1) {
                              s = mResources.invalidEmail;
                           }

                           flag = false;
                        }
                     }

                     if (s != null) {
                        GameCanvas.startOKDlg(s);
                     } else {
                        GameCanvas.msgdlg
                           .setInfo(
                              mResources.checkInfoToRecover
                                 + (flag ? mResources.phone + ": " : mResources.email + ": ")
                                 + this.tfUser.getText()
                                 + "\n"
                                 + mResources.password
                                 + ": "
                                 + this.tfNgay.getText(),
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
            myvector.addElement(new Command(mResources.selectServerTwoLine, this, 1004, null));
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
            GameCanvas.endDlg();
            GameCanvas.startOKDlg(mResources.registerGuide);
            this.isRes = true;
            this.tfNgay.isFocus = false;
            this.tfUser.isFocus = true;
            return;
         case 2008:
            if (this.tfNgay.getText().equals("")
               || this.tfThang.getText().equals("")
               || this.tfNam.getText().equals("")
               || this.tfSodt.getText().equals("")
               || this.tfUser.getText().equals("")) {
               GameCanvas.startOKDlg("Vui lòng điền đầy đủ thông tin");
               return;
            }

            GameCanvas.startOKDlg(mResources.pleaseWait);
            Service.gI()
               .charInfo(this.tfNgay.getText(), this.tfThang.getText(), this.tfNam.getText(), "", "", "", "", this.tfSodt.getText(), this.tfUser.getText());
         case 4000:
         default:
            break;
         case 10021:
            this.isRes = false;
            this.tfNgay.isFocus = false;
            this.tfUser.isFocus = true;
            super.left = this.cmdMenu;
            return;
         case 10041:
            return;
         case 10042:
            return;
      }
   }

   public final void paint(mGraphics g) {
      GameCanvas.paintBGGameScr(g);
      if (ChatPopup.currChatPopup == null && ChatPopup.serverChatPopUp == null) {
         if (GameCanvas.currentDialog == null) {
            this.xLog = GameCanvas.hw - 120;
            this.yLog = (GameCanvas.h - 110) / 2;
            PopUp.paintPopUp(g, this.xLog, this.yLog, 240, 110, -1, true);
            this.tfUser.x = this.xLog + 10;
            this.tfUser.y = this.yLog + 15;
            this.tfSodt.x = this.tfUser.x;
            this.tfSodt.y = this.tfUser.y + 30;
            this.tfNgay.x = this.xLog + 10;
            this.tfNgay.y = this.tfSodt.y + 30;
            this.tfThang.x = this.tfNgay.x + 75;
            this.tfThang.y = this.tfNgay.y;
            this.tfNam.x = this.tfThang.x + 75;
            this.tfNam.y = this.tfThang.y;
            mFont.tahoma_7b_focus.drawString(g, "Cập nhật thông tin", GameCanvas.hw, this.yLog + 2, 2);
            this.tfUser.paint(g);
            this.tfSodt.paint(g);
            this.tfNgay.paint(g);
            this.tfThang.paint(g);
            this.tfNam.paint(g);
         }

         GameCanvas.resetTrans(g);
         String s = "2.5.2";
         g.setColor(GameCanvas.skyColor);
         g.fillRect(GameCanvas.w - 40, 4, 36, 11);
         mFont.tahoma_7_grey.drawString(g, s, GameCanvas.w - 22, 4, 2);
         g.drawImage(GameCanvas.img18, 10, 10, 0);
         super.paint(g);
      }
   }

   public final void updateKey() {
      if (!GameCanvas.isTouch) {
         if (this.tfUser.isFocus) {
            super.right = this.tfUser.cmdClear;
         } else {
            super.right = this.tfNgay.cmdClear;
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
         if (this.focus == 1) {
            this.tfUser.isFocus = false;
            this.tfNgay.isFocus = true;
         } else if (this.focus == 0) {
            this.tfUser.isFocus = true;
            this.tfNgay.isFocus = false;
         } else {
            this.tfUser.isFocus = false;
            this.tfNgay.isFocus = false;
         }
      }

      if (GameCanvas.isTouch) {
         if (this.isRes) {
            super.center = this.cmdRes;
            super.left = this.cmdBackFromRegister;
         } else {
            super.center = this.cmdOK;
            super.left = this.cmdFogetPass;
         }
      } else if (this.isRes) {
         super.center = this.cmdRes;
         super.left = this.cmdBackFromRegister;
      } else {
         super.center = this.cmdOK;
         super.left = this.cmdFogetPass;
      }

      if (GameCanvas.isPointerJustRelease) {
         if (GameCanvas.isPointerHoldIn(this.tfUser.x, this.tfUser.y, this.tfUser.width, this.tfUser.height)) {
            this.focus = 0;
         } else if (GameCanvas.isPointerHoldIn(this.tfNgay.x, this.tfNgay.y, this.tfNgay.width, this.tfNgay.height)) {
            this.focus = 1;
         }
      }

      super.updateKey();
      GameCanvas.clearKeyPressed();
   }
}
