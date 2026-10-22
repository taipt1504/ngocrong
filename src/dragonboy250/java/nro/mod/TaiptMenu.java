package nro.mod;

import nro.GameCanvas;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.mod.auto.AutoExitOnPetPower;
import nro.mod.auto.AutoFlag;
import nro.mod.auto.AutoKaioken;
import nro.mod.auto.AutoPean;
import nro.mod.auto.AutoPick;
import nro.mod.auto.AutoReconnect;
import nro.mod.auto.AutoTanSat;
import nro.mod.auto.AutoUpPotential;
import nro.mod.auto.AutoUseBuffItems;
import nro.mod.auto.AvoidBoss;
import nro.mod.auto.BossNotify;
import nro.mod.auto.GoBack;
import nro.mod.auto.HideObjects;
import nro.mod.auto.KeepTarget;
import nro.mod.auto.PetHelper;
import nro.mod.xmap.AutoMove;
import nro.mod.xmap.XMap;
import nro.mod.xmap.XmapStep;
import nro.model.Char;
import nro.model.Item;
import nro.net.Service;
import nro.screen.GameScr;
import nro.ui.Command;
import nro.ui.IActionListener;
import nro.util.MyVector;
import nro.util.Rms;
import nro.util.mSystem;

public class TaiptMenu implements IActionListener {
   public static String panelTitle = "";
   public static int stopXmapW = 100;
   public static int stopXmapH = 30;
   public static int stopXmapX = GameCanvas.w / 2 - stopXmapW / 2;
   public static int stopXmapY = GameCanvas.h / 2 - stopXmapH / 2;
   public static TaiptMenu instance;
   public Command cmdKeyK;
   public Command cmdKeyL;
   public Command cmdKeyG;
   public Command cmdCapsule;
   public Command cmdBongTai;
   public Command cmdOpenMenu;
   public Command cmdChangeZone;
   public Command unusedCommand;
   public Command cmdXmap;
   public Command cmdKeyJ;
   public Command cmdKeyS;

   public void showTitleMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      MyVector myvector = new MyVector("");
      myvector.addElement(new Command("Nhập ngọc rồng", this, 810, null));
      myvector.addElement(new Command("Thường", this, 820, null));
      myvector.addElement(new Command("< Quay lại", this, 1007, null));

      for (int i = 0; i < myvector.size(); i++) {
         GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(i));
      }

      panelTitle = "TIÊU ĐỀ";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public void paintButtons(mGraphics g) {
      if (XMap.isRunning) {
         g.cachedTextures.setColor(16711680);
         g.cachedTextures.fillRect(stopXmapX, stopXmapY, stopXmapW, stopXmapH);
         g.cachedTextures.setColor(0);
         g.cachedTextures.fillRect(stopXmapX + 1, stopXmapY + 1, stopXmapW - 2, stopXmapH - 2);
         mFont.tahoma_7_white.drawStringBd(g, "Dừng Xmap", stopXmapX + stopXmapW / 2, stopXmapY + stopXmapH / 2 - 5, 2, mFont.tahoma_7_grey);
      }

      if (this.cmdOpenMenu != null) {
         this.cmdOpenMenu.paint(g);
      }

      if (TaiptMod.hotkeyEnabled) {
         if (this.cmdKeyJ != null) {
            this.cmdKeyJ.paint(g);
         }

         if (this.cmdKeyK != null) {
            this.cmdKeyK.paint(g);
         }

         if (this.cmdKeyL != null) {
            this.cmdKeyL.paint(g);
         }

         if (this.cmdCapsule != null) {
            this.cmdCapsule.paint(g);
         }

         if (this.cmdBongTai != null) {
            this.cmdBongTai.paint(g);
         }

         if (this.cmdChangeZone != null) {
            this.cmdChangeZone.paint(g);
         }

         if (this.cmdKeyG != null) {
            this.cmdKeyG.paint(g);
         }

         if (this.cmdKeyS != null) {
            this.cmdKeyS.paint(g);
         }

         if (this.cmdXmap != null) {
            this.cmdXmap.paint(g);
         }
      }
   }

   public static TaiptMenu gI() {
      if (instance == null) {
         instance = new TaiptMenu();
      }

      return instance;
   }

   public void showUtilityMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      MyVector myvector = new MyVector("vMenu");
      myvector.addElement(new Command("Hiển Thị", this, 10, null));
      myvector.addElement(new Command("Ẩn/Hiện", this, 15, null));
      myvector.addElement(new Command("Xóa\nHiệu Ứng", this, 19, null));
      myvector.addElement(new Command("Cộng\nTiềm Năng", this, 23, null));
      if (KeepTarget.target == null) {
         myvector.addElement(new Command("Khoá\nMục Tiêu", this, 25, null));
      } else {
         myvector.addElement(new Command("Huỷ Khoá\nMục Tiêu", this, 27, null));
      }

      myvector.addElement(new Command("Tùy Chỉnh", this, 69, null));
      myvector.addElement(new Command("< Quay lại", this, 1007, null));
      sortCommandsByCaption(myvector);

      for (int i = 0; i < myvector.size(); i++) {
         GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(i));
      }

      panelTitle = "TIỆN ÍCH";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public static void sortCommandsByCaption(MyVector commands) {
      for (int i = 0; i < commands.size() - 1; i++) {
         for (int j = i + 1; j < commands.size(); j++) {
            Command command = (Command)commands.elementAt(i);
            Command command1 = (Command)commands.elementAt(j);
            if (command.caption.compareTo(command1.caption) > 0) {
               commands.setElementAt(command1, i);
               commands.setElementAt(command, j);
            }
         }
      }
   }

   public void perform(int idAction, Object p) {
      switch (idAction) {
         case 1:
            GameCanvas.panel.setTypeMain();
            GameCanvas.panel.show();
            break;
         case 2:
            int k = Item.findBagIndexByTemplateId((short)193);
            int i1 = Item.findBagIndexByTemplateId((short)194);
            if (k != -1) {
               Service.gI().useItem((byte)0, (byte)1, (byte)k, (short)-1);
            } else if (i1 != -1) {
               Service.gI().useItem((byte)0, (byte)1, (byte)i1, (short)-1);
            } else {
               GameScr.info1.addInfo("Không có Capsule", 0);
            }
            break;
         case 3:
            int j = Item.findBagIndexByTemplateId((short)454);
            int l = Item.findBagIndexByTemplateId((short)921);
            if (j != -1) {
               Service.gI().useItem((byte)0, (byte)1, (byte)j, (short)-1);
            } else if (l != -1) {
               Service.gI().useItem((byte)0, (byte)1, (byte)l, (short)-1);
            } else {
               GameScr.info1.addInfo("Không có Bông tai", 0);
            }
            break;
         case 4:
            Service.gI().openUIZone();
            GameCanvas.panel.setTypeZone();
            GameCanvas.panel.show();
            break;
         case 5:
            TaiptMod.getInstance().handleChatCommand("xmap");
            break;
         case 8:
            TaiptMod.getInstance().handleChatCommand("ts");
            break;
         case 9:
            this.showUtilityMenu();
            break;
         case 10:
            this.showDisplayMenu();
            break;
         case 11:
            TaiptMod.getInstance().handleChatCommand("view1");
            this.showDisplayMenu();
            break;
         case 12:
            TaiptMod.getInstance().handleChatCommand("view2");
            this.showDisplayMenu();
            break;
         case 13:
            TaiptMod.getInstance().handleChatCommand("view3");
            this.showDisplayMenu();
            break;
         case 14:
            TaiptMod.getInstance().handleChatCommand("view4");
            this.showDisplayMenu();
            break;
         case 15:
            this.showHideMenu();
            break;
         case 16:
            TaiptMod.getInstance().handleChatCommand("annguoi");
            this.showHideMenu();
            break;
         case 17:
            TaiptMod.getInstance().handleChatCommand("anquai");
            this.showHideMenu();
            break;
         case 18:
            TaiptMod.getInstance().handleChatCommand("anitem");
            this.showHideMenu();
            break;
         case 19:
            this.showEffectMenu();
            break;
         case 20:
            Rms.saveRMSInt("SuperEff", (HideObjects.hideAura = !HideObjects.hideAura) ? 1 : 0);
            GameScr.info1.addInfo("Xóa hào quang: " + (HideObjects.hideAura ? "Bật" : "Tắt"), 0);
            this.showEffectMenu();
            break;
         case 21:
            Rms.saveRMSInt("BombQCKK", (HideObjects.hideBombQckk = !HideObjects.hideBombQckk) ? 1 : 0);
            GameScr.info1.addInfo("Xóa hiệu ứng bom và qckk: " + (HideObjects.hideBombQckk ? "Bật" : "Tắt"), 0);
            this.showEffectMenu();
            break;
         case 22:
            Rms.saveRMSInt("Fusion", (HideObjects.hideFusion = !HideObjects.hideFusion) ? 1 : 0);
            GameScr.info1.addInfo("Xóa hiệu ứng hợp thể: " + (HideObjects.hideFusion ? "Bật" : "Tắt"), 0);
            this.showEffectMenu();
            break;
         case 23:
            GameCanvas.panel.vPlayerMenu.removeAllElements();
            MyVector myvector = new MyVector("vMenu");
            myvector.addElement(new Command("< Quay lại", this, 1008, null));
            myvector.addElement(new Command("HP", this, 24, new Integer(0)));
            myvector.addElement(new Command("KI", this, 24, new Integer(1)));
            myvector.addElement(new Command("Sức Đánh", this, 24, new Integer(2)));
            myvector.addElement(new Command("Giáp", this, 24, new Integer(3)));

            for (int i = 0; i < myvector.size(); i++) {
               GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(i));
            }

            panelTitle = "CỘNG TIỀM NĂNG";
            GameCanvas.panel.setTypePlayerMenu((Char)null);
            GameCanvas.panel.type = 51;
            GameCanvas.panel.yScroll = 75;
            GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
            GameCanvas.panel.setTabPlayerMenu();
            GameCanvas.panel.show();
            break;
         case 24:
            AutoUpPotential.statType = (Integer)p;
            AutoUpPotential.isRunning = true;
            new Thread(new AutoUpPotential()).start();
            break;
         case 25:
            this.showTargetMenu();
            break;
         case 26:
            KeepTarget.target = (Char)p;
            GameScr.info1.addInfo("Đã khoá mục tiêu " + KeepTarget.target.cName, 0);
            break;
         case 27:
            KeepTarget.target = null;
            GameScr.info1.addInfo("Đã huỷ khoá mục tiêu", 0);
            this.showUtilityMenu();
            break;
         case 28:
            this.showFunctionMenu();
            break;
         case 29:
            this.showAutoLoginMenu();
            break;
         case 30:
            TaiptMod.getInstance().handleChatCommand("alogin");
            this.showAutoLoginMenu();
            break;
         case 31:
            TaiptMod.getInstance().handleChatCommand("sz");
            this.showAutoLoginMenu();
            break;
         case 32:
            this.showAutoItemMenu();
            break;
         case 33:
            TaiptMod.getInstance().handleChatCommand("acn");
            this.showAutoItemMenu();
            break;
         case 34:
            TaiptMod.getInstance().handleChatCommand("abh");
            this.showAutoItemMenu();
            break;
         case 35:
            TaiptMod.getInstance().handleChatCommand("abk");
            this.showAutoItemMenu();
            break;
         case 36:
            TaiptMod.getInstance().handleChatCommand("agx");
            this.showAutoItemMenu();
            break;
         case 37:
            TaiptMod.getInstance().handleChatCommand("aad");
            this.showAutoItemMenu();
            break;
         case 38:
            TaiptMod.getInstance().handleChatCommand("akt");
            this.showAutoItemMenu();
            break;
         case 39:
            TaiptMod.getInstance().handleChatCommand("amd");
            this.showAutoItemMenu();
            break;
         case 40:
            TaiptMod.getInstance().handleChatCommand("anhat");
            this.showFunctionMenu();
            break;
         case 41:
            TaiptMod.getInstance().handleChatCommand("locdo");
            this.showFunctionMenu();
            break;
         case 42:
            this.showPetFunctionMenu();
            break;
         case 43:
            this.showPetCallAttackMenu();
            break;
         case 44:
            PetHelper.petCallAttackMode = (Integer)p;
            PetHelper.isAttackOnPetCall = true;
            if (PetHelper.petCallAttackMode == 0) {
               GameScr.info1.addInfo("Đánh quái gần nhất: Bật", 0);
            } else if (PetHelper.petCallAttackMode == 1) {
               GameScr.info1.addInfo("Đánh sư phụ: Bật", 0);
            } else {
               GameScr.info1.addInfo("Đánh đệ tử: Bật", 0);
            }

            this.showPetFunctionMenu();
            break;
         case 45:
            PetHelper.petCallAttackMode = -1;
            PetHelper.isAttackOnPetCall = false;
            GameScr.info1.addInfo("Đánh khi đệ kêu: Tắt", 0);
            this.showPetFunctionMenu();
            break;
         case 46:
            TaiptMod.getInstance().handleChatCommand("cflag");
            this.showPetFunctionMenu();
            break;
         case 47:
            if (!AutoExitOnPetPower.isEnabled) {
               ModSettingInput.openInput(ModSettingInput.strPowerPet, "Giới hạn sức mạnh", 1);
               return;
            }

            TaiptMod.getInstance().handleChatCommand("out");
            break;
         case 48:
            TaiptMod.getInstance().handleChatCommand("kok");
            this.showPetFunctionMenu();
            break;
         case 49:
            TaiptMod.getInstance().handleChatCommand("nb");
            this.showPetFunctionMenu();
            break;
         case 50:
            TaiptMod.getInstance().handleChatCommand("kvt");
            this.showPetFunctionMenu();
            break;
         case 51:
            this.showMainMenu();
            break;
         case 52:
            this.showAutoBeanMenu();
            break;
         case 53:
            TaiptMod.getInstance().handleChatCommand("xindau");
            this.showAutoBeanMenu();
            break;
         case 54:
            TaiptMod.getInstance().handleChatCommand("chodau");
            this.showAutoBeanMenu();
            break;
         case 55:
            TaiptMod.getInstance().handleChatCommand("thudau");
            this.showAutoBeanMenu();
            break;
         case 56:
            TaiptMod.getInstance().handleChatCommand("gb");
            this.showFunctionMenu();
            break;
         case 57:
            TaiptMod.autoChatSettings.show();
            break;
         case 58:
            TaiptMod.buffBeanSettings.show();
            break;
         case 59:
            TaiptMod.tanSatSettings.show();
            break;
         case 60:
            TaiptMod.autoPickSettings.show();
            break;
         case 61:
            TaiptMod.porataSettings.show();
            break;
         case 62:
            TaiptMod.switchTargetSettings.show();
            break;
         case 63:
            TaiptMod.kaiokenSettings.show();
            break;
         case 64:
            TaiptMod.ttnlSettings.show();
            break;
         case 65:
            TaiptMod.filterItemSettings.show();
            break;
         case 66:
            TaiptMod.bossSettings.show();
            break;
         case 68:
            Rms.saveRMSInt("TDHS", (HideObjects.hideTdhs = !HideObjects.hideTdhs) ? 1 : 0);
            GameScr.info1.addInfo("Xóa hiệu ứng TDHS: " + (HideObjects.hideTdhs ? "Bật" : "Tắt"), 0);
            this.showEffectMenu();
            break;
         case 69:
            this.showCustomizeMenu();
            break;
         case 70:
            ModSettingInput.openInput(ModSettingInput.strColorBg, "Nhập mã màu rgb", 1);
            break;
         case 71:
            ModSettingInput.openInput(ModSettingInput.strSpeedChar, "Nhập tốc chạy (0 - 100)", 1);
            break;
         case 72:
            ModSettingInput.openInput(ModSettingInput.strSpeedGame, "Nhập tốc game (0 - 100)", 1);
            break;
         case 73:
            ModSettingInput.openInput(ModSettingInput.strDelayXmap, "Nhập delay xmap", 1);
            break;
         case 74:
            ModSettingInput.openInput(ModSettingInput.strDelayLogin, "Nhập delay login", 1);
            break;
         case 75:
            TaiptMod.remoteControlSettings.show();
            break;
         case 76:
            TaiptMod.autoOnOffSettings.show();
            break;
         case 77:
            TaiptMod.xmapSettings.show();
            break;
         case 78:
            TaiptMod.getInstance().handleChatCommand("view5");
            this.showDisplayMenu();
            break;
         case 79:
            TaiptMod.backgroundSettings.show();
            break;
         case 80:
            TaiptMod.getInstance().handleChatCommand("view6");
            this.showDisplayMenu();
            break;
         case 81:
            TaiptMod.tdltSettings.show();
            break;
         case 82:
            ModSettingInput.openInput(ModSettingInput.strPickDistance, "Nhập KC nhặt", 1);
            break;
         case 83:
            ModSettingInput.openInput(ModSettingInput.strTanSatRange, "Nhập KC tàn sát", 1);
            break;
         case 101:
            ModSettingInput.openInput(ModSettingInput.strItemList, "itemId-effectId;itemId-effectId", 0);
            break;
         case 200:
            this.showSettingsMenu();
            break;
         case 1000:
            XmapStep.goLeft();
            break;
         case 1001:
            XmapStep.goCenter();
            break;
         case 1002:
            XmapStep.goRight();
            break;
         case 1003:
            TaiptMod.getInstance().handleChatCommand("g");
            break;
         case 1004:
            TaiptMod.keyPressHint.show();
            break;
         case 1005:
            TaiptMod.getInstance().handleChatCommand("xmap");
            break;
         case 1006:
            XMap.finish();
            GameScr.info1.addInfo("Đã dừng Xmap", 0);
            break;
         case 1007:
            this.showMainMenu();
            break;
         case 1008:
            this.showUtilityMenu();
            break;
         case 1009:
            this.showFunctionMenu();
            break;
         case 1010:
            this.showGuide();
      }
   }

   public void showAutoItemMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      MyVector myvector = new MyVector("vMenu");
      myvector.addElement(new Command("Cuồng Nộ: " + (AutoUseBuffItems.isAutoCuongNo ? "Bật" : "Tắt"), this, 33, null));
      myvector.addElement(new Command("Bổ Huyết: " + (AutoUseBuffItems.isAutoBoHuyet ? "Bật" : "Tắt"), this, 34, null));
      myvector.addElement(new Command("Bổ Khí: " + (AutoUseBuffItems.isAutoBoKhi ? "Bật" : "Tắt"), this, 35, null));
      myvector.addElement(new Command("Giáp Xên: " + (AutoUseBuffItems.isAutoGiapXen ? "Bật" : "Tắt"), this, 36, null));
      myvector.addElement(new Command("Ẩn Danh: " + (AutoUseBuffItems.isAutoAnDanh ? "Bật" : "Tắt"), this, 37, null));
      myvector.addElement(new Command("Khẩu Trang: " + (AutoUseBuffItems.isAutoKhauTrang ? "Bật" : "Tắt"), this, 38, null));
      myvector.addElement(new Command("Máy Dò: " + (AutoUseBuffItems.isAutoMayDo ? "Bật" : "Tắt"), this, 39, null));
      myvector.addElement(new Command("List Item: " + AutoUseBuffItems.itemConfigList, this, 101, null));
      myvector.addElement(new Command("< Quay lại", this, 1009, null));
      sortCommandsByCaption(myvector);

      for (int i = 0; i < myvector.size(); i++) {
         GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(i));
      }

      panelTitle = "AUTO ITEM";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public void showPetCallAttackMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      MyVector myvector = new MyVector("vMenu");
      myvector.addElement(new Command("Đánh Quái\nGần Nhất", this, 44, new Integer(0)));
      myvector.addElement(new Command("Đánh Sư Phụ", this, 44, new Integer(1)));
      myvector.addElement(new Command("Đánh Đệ Tử", this, 44, new Integer(2)));
      myvector.addElement(new Command("< Quay lại", this, 42, null));
      sortCommandsByCaption(myvector);

      for (int i = 0; i < myvector.size(); i++) {
         GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(i));
      }

      panelTitle = "ĐÁNH KHI ĐỆ KÊU";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public void showHideMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      MyVector myvector = new MyVector("vMenu");
      myvector.addElement(new Command("Ẩn Người: " + (HideObjects.hideChar ? "Bật" : "Tắt"), this, 16, null));
      myvector.addElement(new Command("Ẩn Quái: " + (HideObjects.hideMob ? "Bật" : "Tắt"), this, 17, null));
      myvector.addElement(new Command("Ẩn Item: " + (HideObjects.hideItem ? "Bật" : "Tắt"), this, 18, null));
      myvector.addElement(new Command("< Quay lại", this, 1008, null));
      sortCommandsByCaption(myvector);

      for (int i = 0; i < myvector.size(); i++) {
         GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(i));
      }

      panelTitle = "ẨN/HIỆN";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public void showEffectMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      MyVector myvector = new MyVector("vMenu");
      myvector.addElement(new Command("Hào Quang: " + (HideObjects.hideAura ? "Bật" : "Tắt"), this, 20, null));
      myvector.addElement(new Command("Bom & QCKK: " + (HideObjects.hideBombQckk ? "Bật" : "Tắt"), this, 21, null));
      myvector.addElement(new Command("Hợp Thể: " + (HideObjects.hideFusion ? "Bật" : "Tắt"), this, 22, null));
      myvector.addElement(new Command("Thái Dương Hạ San: " + (HideObjects.hideTdhs ? "Bật" : "Tắt"), this, 68, null));
      myvector.addElement(new Command("< Quay lại", this, 1008, null));
      sortCommandsByCaption(myvector);

      for (int i = 0; i < myvector.size(); i++) {
         GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(i));
      }

      panelTitle = "HIỆU ỨNG";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public void showTargetMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      MyVector myvector = new MyVector("vCharInMap");
      int i = 0;

      for (int j = 0; j < GameScr.vCharInMap.size(); j++) {
         Char c0 = (Char)GameScr.vCharInMap.elementAt(j);
         if (c0 != null && !c0.cName.equals("") && !c0.isPet && !c0.isMiniPet && c0.cName.length() != 0 && !c0.cName.equals("Trọng tài")) {
            myvector.addElement(new Command(i + "." + c0.cName, this, 26, c0));
         }

         i++;
      }

      myvector.addElement(new Command("< Quay lại", this, 1008, null));

      for (int k = 0; k < myvector.size(); k++) {
         GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(k));
      }

      panelTitle = "MỤC TIÊU";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public void showAutoLoginMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      MyVector myvector = new MyVector("vMenu");
      myvector.addElement(new Command("Tự Kết Nối: " + (AutoReconnect.isAutoReconnect ? "Bật" : "Tắt"), this, 30, null));
      myvector.addElement(new Command("Vào Lại Khu: " + (AutoReconnect.isReturnZone ? "Bật" : "Tắt"), this, 31, null));
      myvector.addElement(new Command("< Quay lại", this, 1009, null));
      sortCommandsByCaption(myvector);

      for (int i = 0; i < myvector.size(); i++) {
         GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(i));
      }

      panelTitle = "AUTO LOGIN";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public void showFunctionMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      MyVector myvector = new MyVector("vMenu");
      myvector.addElement(new Command("Auto Login", this, 29, null));
      myvector.addElement(new Command("Auto Item", this, 32, null));
      myvector.addElement(new Command("Auto Nhặt: " + (AutoPick.isAutoPick ? "Bật" : "Tắt"), this, 40, null));
      myvector.addElement(new Command("Auto Đậu", this, 52, null));
      myvector.addElement(new Command("Goback: " + (GoBack.isEnabled ? "Bật" : "Tắt"), this, 56, null));
      myvector.addElement(new Command("Lọc Đồ: " + (TaiptMod.filterItemEnabled ? "Bật" : "Tắt"), this, 41, null));
      myvector.addElement(new Command("Chức Năng Đệ Tử", this, 42, null));
      myvector.addElement(new Command("< Quay lại", this, 1007, null));
      sortCommandsByCaption(myvector);

      for (int i = 0; i < myvector.size(); i++) {
         GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(i));
      }

      panelTitle = "CHỨC NĂNG";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public void update() {
      if (ModInfoOverlay.showCharsInMap) {
         ModInfoOverlay.updateCharListTouch();
      }

      if (ModInfoOverlay.showBossNotice) {
         BossNotify.updateTouch();
      }

      if (XMap.isRunning
         && GameCanvas.isPointerHoldIn(stopXmapX, stopXmapY, stopXmapW, stopXmapH)
         && GameCanvas.isPointerJustRelease
         && GameCanvas.isPointerClick) {
         GameCanvas.isNewPointerPress = false;
         GameScr.info1.addInfo("Dừng xmap", 0);
         XMap.finish();
         AutoMove.clearPath();
         Char.myCharz().currentMovePoint = null;
         GameCanvas.clearAllPointerEvent();
      }

      if (this.cmdOpenMenu != null && this.cmdOpenMenu.isPointerPressInside()) {
         this.cmdOpenMenu.performAction();
      }

      if (TaiptMod.hotkeyEnabled) {
         if (this.cmdKeyJ != null && this.cmdKeyJ.isPointerPressInside()) {
            this.cmdKeyJ.performAction();
         }

         if (this.cmdKeyK != null && this.cmdKeyK.isPointerPressInside()) {
            this.cmdKeyK.performAction();
         }

         if (this.cmdKeyL != null && this.cmdKeyL.isPointerPressInside()) {
            this.cmdKeyL.performAction();
         }

         if (this.cmdCapsule != null && this.cmdCapsule.isPointerPressInside()) {
            this.cmdCapsule.performAction();
         }

         if (this.cmdBongTai != null && this.cmdBongTai.isPointerPressInside()) {
            this.cmdBongTai.performAction();
         }

         if (this.cmdChangeZone != null && this.cmdChangeZone.isPointerPressInside()) {
            this.cmdChangeZone.performAction();
         }

         if (this.cmdKeyG != null && this.cmdKeyG.isPointerPressInside()) {
            this.cmdKeyG.performAction();
         }

         if (this.cmdKeyS != null && this.cmdKeyS.isPointerPressInside()) {
            this.cmdKeyS.performAction();
         }

         if (this.cmdXmap != null && this.cmdXmap.isPointerPressInside()) {
            this.cmdXmap.performAction();
         }
      }
   }

   public void showSettingsMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      MyVector myvector = new MyVector("vMenu");
      myvector.addElement(new Command("Auto Chat", this, 57, null));
      myvector.addElement(new Command("Buff Đậu", this, 58, null));
      myvector.addElement(new Command("Đánh quái", this, 59, null));
      myvector.addElement(new Command("Nhặt Đồ", this, 60, null));
      myvector.addElement(new Command("Porata", this, 61, null));
      myvector.addElement(new Command("Đánh Chuyển Mục Tiêu", this, 62, null));
      myvector.addElement(new Command("Auto Kaioken", this, 63, null));
      myvector.addElement(new Command("Auto Skill", this, 64, null));
      myvector.addElement(new Command("Lọc Đồ", this, 65, null));
      myvector.addElement(new Command("Săn Boss", this, 66, null));
      myvector.addElement(new Command("Điều Khiển Từ Xa", this, 75, null));
      myvector.addElement(new Command("Auto On-Off", this, 76, null));
      myvector.addElement(new Command("Xmap", this, 77, null));
      myvector.addElement(new Command("Ảnh Nền", this, 79, null));
      myvector.addElement(new Command("Tự Động Luyện Tập", this, 81, null));
      myvector.addElement(new Command("< Quay lại", this, 1007, null));
      sortCommandsByCaption(myvector);

      for (int i = 0; i < myvector.size(); i++) {
         GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(i));
      }

      panelTitle = "CÀI ĐẶT";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public void showGuide() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      MyVector myvector = new MyVector("vMenu");
      String s = Rms.loadResourceText("ReadMe.txt");
      if (s != null) {
         int i = GameCanvas.panel.wScroll - 10;
         String[] astring = ChatCommandMenu.split(s, "\n");
         ChatCommandMenu.sortIgnoreCase(astring);

         for (int j = 0; j < astring.length; j++) {
            String s1 = astring[j].replace('\r', ' ').trim();
            if (s1.length() > 0) {
               String[] astring1 = mFont.tahoma_7b_dark.splitFontArray(s1, i);

               for (int k = 0; k < astring1.length; k++) {
                  myvector.addElement(new Command(astring1[k], this, -1111, null));
               }
            }
         }
      }

      for (int l = 0; l < myvector.size(); l++) {
         GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(l));
      }

      panelTitle = "HƯỚNG DẪN";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.ITEM_HEIGHT = 15;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.cmyLim = GameCanvas.panel.vPlayerMenu.size() * GameCanvas.panel.ITEM_HEIGHT - GameCanvas.panel.hScroll;
      if (GameCanvas.panel.cmyLim < 0) {
         GameCanvas.panel.cmyLim = 0;
      }

      GameCanvas.panel.selected = -1;
      GameCanvas.panel.cmy = GameCanvas.panel.cmtoY = 0;
      GameCanvas.panel.show();
   }

   public void showPetFunctionMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      MyVector myvector = new MyVector("vMenu");
      if (!PetHelper.isAttackOnPetCall) {
         myvector.addElement(new Command("Đánh Khi Đệ Kêu: Tắt", this, 43, null));
      } else {
         String s = "";
         if (PetHelper.petCallAttackMode == 0) {
            s = "Quái gần nhất";
         } else if (PetHelper.petCallAttackMode == 1) {
            s = "Đánh sư phụ";
         } else if (PetHelper.petCallAttackMode == 2) {
            s = "Đánh đệ tử";
         }

         myvector.addElement(new Command("Đánh Khi Đệ Kêu: " + s, this, 45, null));
      }

      myvector.addElement(new Command("Treo Cờ Chống PK: " + (AutoFlag.isEnabled ? "Bật" : "Tắt"), this, 46, null));
      myvector.addElement(new Command("Thoát Khi Đủ SM: " + (AutoExitOnPetPower.isEnabled ? "Bật" : "Tắt"), this, 47, null));
      myvector.addElement(new Command("Auto Kaioken: " + (AutoKaioken.autoKaioken ? "Bật" : "Tắt"), this, 48, null));
      myvector.addElement(new Command("Né Boss: " + (AvoidBoss.isEnabled ? "Bật" : "Tắt"), this, 49, null));
      myvector.addElement(new Command("Khoá Vị Trí: " + (PetHelper.isLockPosition ? "Bật" : "Tắt"), this, 50, null));
      myvector.addElement(new Command("< Quay lại", this, 1009, null));
      sortCommandsByCaption(myvector);

      for (int i = 0; i < myvector.size(); i++) {
         GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(i));
      }

      panelTitle = "CHỨC NĂNG ĐỆ TỬ";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public void initButtons() {
      this.cmdOpenMenu = new Command("", this, 51, null);
      this.cmdOpenMenu.img = mSystem.load("/mainImage/myTexture2dmenu.png");
      this.cmdOpenMenu.w = mGraphics.getImageWidthSafe(this.cmdOpenMenu.img) + 20;
      this.cmdOpenMenu.playClickSound = false;
      this.cmdOpenMenu.x = 0;
      this.cmdOpenMenu.y = 90;
      this.cmdCapsule = new Command("", this, 2, null);
      this.cmdCapsule.img = mSystem.load("/button/btn_C.png");
      this.cmdCapsule.w = mGraphics.getImageWidthSafe(this.cmdCapsule.img);
      this.cmdCapsule.playClickSound = false;
      this.cmdCapsule.x = 20;
      this.cmdCapsule.y = 120;
      this.cmdBongTai = new Command("", this, 3, null);
      this.cmdBongTai.img = mSystem.load("/button/btn_B.png");
      this.cmdBongTai.w = mGraphics.getImageWidthSafe(this.cmdBongTai.img);
      this.cmdBongTai.playClickSound = false;
      this.cmdBongTai.x = 50;
      this.cmdBongTai.y = 120;
      this.cmdChangeZone = new Command("", this, 4, null);
      this.cmdChangeZone.img = mSystem.load("/button/btn_Z.png");
      this.cmdChangeZone.w = mGraphics.getImageWidthSafe(this.cmdChangeZone.img);
      this.cmdChangeZone.playClickSound = false;
      this.cmdChangeZone.x = 80;
      this.cmdChangeZone.y = 120;
      this.cmdKeyJ = new Command("", this, 1000, null);
      this.cmdKeyJ.img = mSystem.load("/button/btn_J.png");
      this.cmdKeyJ.w = mGraphics.getImageWidthSafe(this.cmdKeyJ.img);
      this.cmdKeyJ.playClickSound = false;
      this.cmdKeyJ.x = 20;
      this.cmdKeyJ.y = 150;
      this.cmdKeyK = new Command("", this, 1001, null);
      this.cmdKeyK.img = mSystem.load("/button/btn_K.png");
      this.cmdKeyK.w = mGraphics.getImageWidthSafe(this.cmdKeyK.img);
      this.cmdKeyK.playClickSound = false;
      this.cmdKeyK.x = 50;
      this.cmdKeyK.y = 150;
      this.cmdKeyL = new Command("", this, 1002, null);
      this.cmdKeyL.img = mSystem.load("/button/btn_L.png");
      this.cmdKeyL.w = mGraphics.getImageWidthSafe(this.cmdKeyL.img);
      this.cmdKeyL.playClickSound = false;
      this.cmdKeyL.x = 80;
      this.cmdKeyL.y = 150;
      this.cmdKeyG = new Command("", this, 1003, null);
      this.cmdKeyG.img = mSystem.load("/button/btn_G.png");
      this.cmdKeyG.w = mGraphics.getImageWidthSafe(this.cmdKeyG.img);
      this.cmdKeyG.playClickSound = false;
      this.cmdKeyG.x = 20;
      this.cmdKeyG.y = 180;
      this.cmdKeyS = new Command("", this, 1004, null);
      this.cmdKeyS.img = mSystem.load("/button/btn_S.png");
      this.cmdKeyS.w = mGraphics.getImageWidthSafe(this.cmdKeyS.img);
      this.cmdKeyS.playClickSound = false;
      this.cmdKeyS.x = 50;
      this.cmdKeyS.y = 180;
      this.cmdXmap = new Command("", this, 1005, null);
      this.cmdXmap.img = mSystem.load("/button/btn_X.png");
      this.cmdXmap.w = mGraphics.getImageWidthSafe(this.cmdXmap.img);
      this.cmdXmap.playClickSound = false;
      this.cmdXmap.x = 80;
      this.cmdXmap.y = 180;
   }

   public void showMainMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      MyVector myvector = new MyVector("vMenu");
      if (Item.findBagIndexByTemplateId((short)193) != -1 || Item.findBagIndexByTemplateId((short)194) != -1) {
         myvector.addElement(new Command("Capsule", this, 2, null));
      }

      if (Item.findBagIndexByTemplateId((short)454) != -1 || Item.findBagIndexByTemplateId((short)921) != -1) {
         myvector.addElement(new Command("Bông tai", this, 3, null));
      }

      myvector.addElement(new Command("Chuyển khu", this, 4, null));
      myvector.addElement(new Command("Di chuyển", this, 5, null));
      myvector.addElement(new Command("Tàn Sát: " + (AutoTanSat.isEnabled ? "Bật" : "Tắt"), this, 8, null));
      myvector.addElement(new Command("Tiện ích", this, 9, null));
      myvector.addElement(new Command("Chức năng", this, 28, null));
      myvector.addElement(new Command("Cài đặt", this, 200, null));
      myvector.addElement(new Command("Hướng dẫn", this, 1010, null));
      sortCommandsByCaption(myvector);

      for (int i = 0; i < myvector.size(); i++) {
         GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(i));
      }

      panelTitle = "MENU TaiPT.DEV";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public void showDisplayMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      MyVector myvector = new MyVector("vMenu");
      myvector.addElement(new Command("Thông Báo Boss: " + (ModInfoOverlay.showBossNotice ? "Bật" : "Tắt"), this, 11, null));
      myvector.addElement(new Command("Người Trong Map: " + (ModInfoOverlay.showCharsInMap ? "Bật" : "Tắt"), this, 12, null));
      myvector.addElement(new Command("Thông Tin Sư Phụ: " + (ModInfoOverlay.showMasterInfo ? "Bật" : "Tắt"), this, 13, null));
      myvector.addElement(new Command("Thông Tin Đệ Tử: " + (ModInfoOverlay.showPetInfo ? "Bật" : "Tắt"), this, 14, null));
      myvector.addElement(new Command("Thông Tin Up: " + (ModInfoOverlay.showUpInfo ? "Bật" : "Tắt"), this, 78, null));
      myvector.addElement(new Command("Check Thông Tin: " + (ModInfoOverlay.showCheckInfo ? "Bật" : "Tắt"), this, 80, null));
      myvector.addElement(new Command("< Quay lại", this, 1008, null));
      sortCommandsByCaption(myvector);

      for (int i = 0; i < myvector.size(); i++) {
         GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(i));
      }

      panelTitle = "HIỂN THỊ";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public void showAutoBeanMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      MyVector myvector = new MyVector("vMenu");
      myvector.addElement(new Command("Xin Đậu: " + (AutoPean.isAutoRequest ? "Bật" : "Tắt"), this, 53, null));
      myvector.addElement(new Command("Cho Đậu: " + (AutoPean.isAutoDonate ? "Bật" : "Tắt"), this, 54, null));
      myvector.addElement(new Command("Thu Đậu: " + (AutoPean.isAutoHarvest ? "Bật" : "Tắt"), this, 55, null));
      myvector.addElement(new Command("< Quay lại", this, 1009, null));
      sortCommandsByCaption(myvector);

      for (int i = 0; i < myvector.size(); i++) {
         GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(i));
      }

      panelTitle = "AUTO ĐẬU";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public void showCustomizeMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      MyVector myvector = new MyVector("vMenu");
      myvector.addElement(new Command("Màu Nền: " + TaiptMod.backgroundColor, this, 70, null));
      myvector.addElement(new Command("Tốc Chạy: " + TaiptMod.charSpeed, this, 71, null));
      myvector.addElement(new Command("Tốc Game: " + (100L - TaiptMod.gameSpeedDelay), this, 72, null));
      myvector.addElement(new Command("Delay Xmap: " + TaiptMod.xmapDelay + "ms", this, 73, null));
      myvector.addElement(new Command("Delay Login: " + AutoReconnect.delayLogin + "ms", this, 74, null));
      myvector.addElement(new Command("KC Nhặt: " + TaiptMod.autoPickDistance, this, 82, null));
      myvector.addElement(new Command("KC Tàn Sát: " + TaiptMod.tanSatRange, this, 83, null));
      myvector.addElement(new Command("< Quay lại", this, 1008, null));
      sortCommandsByCaption(myvector);

      for (int i = 0; i < myvector.size(); i++) {
         GameCanvas.panel.vPlayerMenu.addElement(myvector.elementAt(i));
      }

      panelTitle = "TÙY CHỈNH";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }
}
