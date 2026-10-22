package nro.mod;

import nro.GameCanvas;
import nro.mod.auto.AutoReconnect;
import nro.mod.auto.AutoSkillExecutor;
import nro.mod.auto.AutoTanSat;
import nro.mod.auto.AutoUseBuffItems;
import nro.model.Char;
import nro.model.Skill;
import nro.screen.GameScr;
import nro.ui.ChatTextField;
import nro.util.Rms;
import nro.util.mResources;

public class ModSettingInput {
   public static String strSpeedChar = "Tốc độ chạy";
   public static String strSpeedGame = "Tốc độ game";
   public static String strColorBg = "Màu nền background";
   public static String strPowerPet = "Sức mạnh đệ tử";
   public static String strDelayXmap = "Delay xmap";
   public static String strDelayLogin = "Delay login";
   public static String strItemList = "Danh sách item";
   public static String strPickDistance = "Khoảng cách nhặt";
   public static String strTanSatRange = "Khoảng cách tàn sát";
   public static String strSkillPriority = "Thứ tự ưu tiên (1-10):";

   public static void closeIfModInput() {
      ChatTextField chattextfield = ChatTextField.gI();
      if (chattextfield.strChat != null
         && (
            chattextfield.strChat.equals(strPickDistance)
               || chattextfield.strChat.equals(strTanSatRange)
               || chattextfield.strChat.equals(strPowerPet)
               || chattextfield.strChat.equals(strSpeedChar)
               || chattextfield.strChat.equals(strSpeedGame)
               || chattextfield.strChat.equals(strColorBg)
               || chattextfield.strChat.equals(strDelayXmap)
               || chattextfield.strChat.equals(strDelayLogin)
               || chattextfield.strChat.equals(strItemList)
               || chattextfield.strChat.equals(strSkillPriority)
         )) {
         resetChatField();
      }
   }

   public static void openInput(String title, String inputName, int inputType) {
      ChatTextField.gI().right.caption = "Đóng";
      ChatTextField.gI().strChat = title;
      ChatTextField.gI().tfChat.name = inputName;
      ChatTextField.gI().tfChat.setText("");
      ChatTextField.gI().to = "";
      if (GameCanvas.currentDialog == null) {
         ChatTextField.gI().isShow = true;
         ChatTextField.gI().tfChat.setIputType(inputType);
         if (GameCanvas.isTouch) {
            ChatTextField.gI().tfChat.doChangeToTextBox();
         }
      }
   }

   public static boolean handleInput(String text) {
      String s = ChatTextField.gI().strChat;
      if (s == null) {
         return false;
      }

      boolean flag = s.equals(strSkillPriority)
         || s.equals(strPickDistance)
         || s.equals(strTanSatRange)
         || s.equals(strDelayLogin)
         || s.equals(strSpeedChar)
         || s.equals(strDelayXmap)
         || s.equals(strSpeedGame)
         || s.equals(strColorBg)
         || s.equals(strPowerPet)
         || s.equals(strItemList);
      if (!flag) {
         return false;
      }

      try {
         if (s.equals(strSkillPriority)) {
            try {
               int i = Integer.parseInt(text);
               int j = Integer.parseInt(ChatTextField.gI().to);
               if (i >= 1 && i <= 10) {
                  Skill skill = AutoSkillExecutor.getSkillByTemplateId(j);
                  if (skill != null) {
                     if (AutoTanSat.autoSkills.size() < 10) {
                        while (AutoTanSat.autoSkills.size() < 10) {
                           AutoTanSat.autoSkills.addElement(null);
                        }
                     }

                     for (int k = 0; k < AutoTanSat.autoSkills.size(); k++) {
                        Skill skill1 = (Skill)AutoTanSat.autoSkills.elementAt(k);
                        if (skill1 != null && skill1.template.id == j) {
                           AutoTanSat.autoSkills.setElementAt(null, k);
                        }
                     }

                     AutoTanSat.autoSkills.setElementAt(skill, i - 1);
                     AutoTanSat.saveAutoSkills();
                     GameScr.info1.addInfo("Đã đặt " + skill.template.name + " vào slot auto " + i, 0);
                  }
               } else {
                  GameScr.info1.addInfo("Slot auto từ 1-10", 0);
               }
            } catch (Exception exception8) {
               GameScr.info1.addInfo("Vui lòng nhập số từ 1-10", 0);
            }
         } else if (s.equals(strPickDistance)) {
            try {
               int l = Integer.parseInt(text);
               if (text.length() == 0) {
                  TaiptMod.autoPickDistance = -1;
               } else if (l > 0) {
                  TaiptMod.autoPickDistance = l;
               } else {
                  GameScr.info1.addInfo("Không thể đặt giá trị <= 0", 0);
               }

               GameScr.info1.addInfo("Khoảng cách nhặt: " + String.valueOf(TaiptMod.autoPickDistance), 0);
               Rms.saveRMSString("DistanceAutoPick", String.valueOf(TaiptMod.autoPickDistance));
            } catch (Exception exception5) {
               GameScr.info1.addInfo("Vui lòng nhập số", 0);
            }
         } else if (s.equals(strTanSatRange)) {
            try {
               int i1 = Integer.parseInt(text);
               if (text.length() == 0) {
                  TaiptMod.tanSatRange = -1;
               } else if (i1 > 0) {
                  TaiptMod.tanSatRange = i1;
               } else {
                  GameScr.info1.addInfo("Không thể đặt giá trị <= 0", 0);
               }

               TaiptMod.tanSatCenterX = Char.myCharz().cx;
               TaiptMod.tanSatCenterY = Char.myCharz().cy;
               GameScr.info1
                  .addInfo(
                     "Khoảng cách tàn sát: " + String.valueOf(TaiptMod.tanSatRange) + " tại (" + TaiptMod.tanSatCenterX + "," + TaiptMod.tanSatCenterY + ")", 0
                  );
               Rms.saveRMSString("RangeTanSat", String.valueOf(TaiptMod.tanSatRange));
            } catch (Exception exception4) {
               GameScr.info1.addInfo("Vui lòng nhập số", 0);
            }
         } else if (s.equals(strDelayLogin)) {
            try {
               AutoReconnect.delayLogin = Integer.parseInt(text);
               GameScr.info1.addInfo("Delay login: " + AutoReconnect.delayLogin + "ms", 0);
               Rms.saveRMSString("DelayLogin", String.valueOf(AutoReconnect.delayLogin));
            } catch (Exception exception3) {
               GameScr.info1.addInfo("Vui lòng nhập số", 0);
            }
         } else if (s.equals(strSpeedChar)) {
            try {
               TaiptMod.charSpeed = Integer.parseInt(text);
               GameScr.info1.addInfo("Tốc độ chạy: " + TaiptMod.charSpeed, 0);
               Rms.saveRMSString("SpeedChar", String.valueOf(TaiptMod.charSpeed));
            } catch (Exception exception2) {
               GameScr.info1.addInfo("Vui lòng nhập số", 0);
            }
         } else if (s.equals(strDelayXmap)) {
            try {
               TaiptMod.xmapDelay = Long.parseLong(text);
               GameScr.info1.addInfo("Delay xmap: " + TaiptMod.xmapDelay + "ms", 0);
               Rms.saveRMSString("DelayXmap", String.valueOf(TaiptMod.xmapDelay));
            } catch (Exception exception1) {
               GameScr.info1.addInfo("Vui lòng nhập số", 0);
            }
         } else if (s.equals(strSpeedGame)) {
            try {
               long j1 = Long.parseLong(text);
               if (j1 >= 0L && j1 <= 100L) {
                  TaiptMod.gameSpeedDelay = 100L - j1;
                  GameScr.info1.addInfo("Tốc độ game: " + j1, 0);
                  Rms.saveRMSString("SpeedGame", String.valueOf(TaiptMod.gameSpeedDelay));
               } else {
                  GameScr.info1.addInfo("Tốc độ game từ 0 đến 100", 0);
               }
            } catch (Exception exception7) {
               GameScr.info1.addInfo("Vui lòng nhập số", 0);
            }
         } else if (s.equals(strColorBg)) {
            try {
               int k1 = Integer.parseInt(text);
               if (k1 >= -1 && k1 <= 16777215) {
                  TaiptMod.backgroundColor = k1;
                  Rms.saveRMSString("ColorBG", String.valueOf(TaiptMod.backgroundColor));
               } else {
                  GameScr.info1.addInfo("Màu nền từ -1 đến 16777215", 0);
               }
            } catch (Exception exception6) {
               GameScr.info1.addInfo("Vui lòng nhập số", 0);
            }
         } else if (s.equals(strPowerPet)) {
            try {
               TaiptMod.petPowerExitLimit = Long.parseLong(text);
               Rms.saveRMSString("PowerPet", String.valueOf(TaiptMod.petPowerExitLimit));
               TaiptMod.getInstance().handleChatCommand("out");
            } catch (Exception exception) {
               GameScr.info1.addInfo("Vui lòng nhập số", 0);
            }
         } else if (s.equals(strItemList)) {
            AutoUseBuffItems.itemConfigList = text;
            GameScr.info1.addInfo("Danh sách item: " + AutoUseBuffItems.itemConfigList, 0);
            Rms.saveRMSString("ItemConfig", AutoUseBuffItems.itemConfigList);
         }
      } catch (Exception exception9) {
      }

      resetChatField();
      return true;
   }

   public static void resetChatField() {
      ChatTextField chattextfield = ChatTextField.gI();
      chattextfield.strChat = mResources.chat + " ";
      chattextfield.tfChat.name = mResources.chat;
      chattextfield.to = "";
      chattextfield.tfChat.setText("");
      chattextfield.tfChat.justReturnFromTextBox = false;
      chattextfield.tfChat.setIputType(0);
      chattextfield.isShow = false;
   }
}
