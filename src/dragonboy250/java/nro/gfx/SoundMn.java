package nro.gfx;

import nro.GameCanvas;
import nro.model.Char;
import nro.net.Session_ME;
import nro.screen.GameScr;
import nro.ui.Panel;
import nro.util.Rms;
import nro.util.mResources;

public final class SoundMn {
   public static boolean isShowDeleteAccount = false;
   public static float volume = 0.5F;
   public static int unusedSound30 = 30;
   public static int unusedSound31 = 31;
   public static int unusedSound32 = 32;
   public static int unusedSound33 = 33;
   public static int unusedSound34 = 34;
   public static int unusedSound35 = 35;
   public static int unusedSound36 = 36;
   public static int unusedSound37 = 37;
   public static int unusedSound38 = 38;
   public static SoundMn gIz;

   public static void getStrOption() {
      String s = "[x]   ";
      String s1 = "[  ]   ";
      String s2 = GameScr.isAnalog == 0 ? s1 + mResources.virtualKeyboard3 : s + mResources.virtualKeyboard;
      if (!GameCanvas.isTouch) {
         s2 = !GameScr.isPaintChatVip ? s1 + mResources.serverNotification : s + mResources.serverNotification;
      }

      Panel.strCauhinh = new String[]{
         Char.isPaintAura ? s + mResources.specialAura.trim() : s1 + mResources.specialAura.trim(),
         Char.isPaintAura2 ? s + mResources.powerAura.trim() : s1 + mResources.powerAura.trim(),
         GameCanvas.isPlaySound ? s + mResources.sound.trim() : s1 + mResources.sound.trim(),
         GameCanvas.lowGraphic ? s + mResources.lowConfig.trim() : s1 + mResources.lowConfig.trim(),
         s2
      };
   }

   public final void AuraToolOption() {
      if (Char.isPaintAura) {
         Rms.saveRMSInt("isPaintAura", 0);
         Char.isPaintAura = false;
      } else {
         Rms.saveRMSInt("isPaintAura", 1);
         Char.isPaintAura = true;
      }

      getStrOption();
   }

   public static SoundMn gI() {
      if (gIz == null) {
         gIz = new SoundMn();
      }

      return gIz;
   }

   public final void CaseAnalog() {
      if (!GameCanvas.isTouch) {
         if (GameScr.isPaintChatVip = !GameScr.isPaintChatVip) {
            Rms.saveRMSInt("serverchat", 0);
         } else {
            Rms.saveRMSInt("serverchat", 1);
         }

         getStrOption();
      } else {
         if (GameScr.isAnalog == 0) {
            GameScr.isAnalog = 1;
            Rms.saveRMSInt("analog", GameScr.isAnalog);
            GameScr.setSkillBarPostion();
         } else {
            GameScr.isAnalog = 0;
            Rms.saveRMSInt("analog", GameScr.isAnalog);
            GameScr.setSkillBarPostion();
         }

         getStrOption();
      }
   }

   public static void backToRegister() {
      Session_ME.gI().close();
      GameCanvas.panel.hide();
      GameCanvas.loginScr.endDlg();
      GameCanvas.loginScr.switchToMe();
   }

   public static void getSoundOption() {
      if (GameCanvas.loginScr.isLogin2 && Char.myCharz().taskMaint != null && Char.myCharz().taskMaint.taskId >= 2) {
         Panel.strTool = new String[]{
            mResources.radaCard,
            mResources.miniGame,
            mResources.gameInfo,
            mResources.changeFlag,
            mResources.changeZone,
            mResources.worldChat,
            mResources.account,
            mResources.option,
            mResources.changeAccount,
            mResources.registerToProtect
         };
         if (Char.myCharz().havePet) {
            Panel.strTool = new String[]{
               mResources.radaCard,
               mResources.miniGame,
               mResources.gameInfo,
               mResources.pet,
               mResources.changeFlag,
               mResources.changeZone,
               mResources.worldChat,
               mResources.account,
               mResources.option,
               mResources.changeAccount,
               mResources.registerToProtect
            };
         }
      } else {
         Panel.strTool = new String[]{
            mResources.radaCard,
            mResources.miniGame,
            mResources.gameInfo,
            mResources.changeFlag,
            mResources.changeZone,
            mResources.worldChat,
            mResources.account,
            mResources.option,
            mResources.changeAccount
         };
         if (Char.myCharz().havePet) {
            Panel.strTool = new String[]{
               mResources.radaCard,
               mResources.miniGame,
               mResources.gameInfo,
               mResources.pet,
               mResources.changeFlag,
               mResources.changeZone,
               mResources.worldChat,
               mResources.account,
               mResources.option,
               mResources.changeAccount
            };
         }
      }

      if (isShowDeleteAccount) {
         String[] astring = new String[Panel.strTool.length + 1];

         for (int i = 0; i < Panel.strTool.length; i++) {
            astring[i] = Panel.strTool[i];
         }

         astring[Panel.strTool.length] = mResources.delacc;
         Panel.strTool = astring;
      }
   }

   public final void CaseSizeScr() {
      if (GameCanvas.lowGraphic) {
         Rms.saveRMSInt("lowGraphic", 0);
         GameCanvas.startOK(mResources.plsRestartGame, 8885, null);
      } else {
         Rms.saveRMSInt("lowGraphic", 1);
         GameCanvas.startOK(mResources.plsRestartGame, 8885, null);
      }

      getStrOption();
   }

   public final void AuraToolOption2() {
      if (Char.isPaintAura2) {
         Rms.saveRMSInt("isPaintAura2", 0);
         Char.isPaintAura2 = false;
      } else {
         Rms.saveRMSInt("isPaintAura2", 1);
         Char.isPaintAura2 = true;
      }

      getStrOption();
   }
}
