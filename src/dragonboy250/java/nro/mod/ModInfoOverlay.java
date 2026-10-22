package nro.mod;

import java.util.Calendar;
import java.util.TimeZone;
import nro.GameCanvas;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.map.TileMap;
import nro.mod.auto.AutoPick;
import nro.mod.auto.AutoTanSat;
import nro.mod.auto.BossNotify;
import nro.mod.auto.KeepTarget;
import nro.model.Char;
import nro.model.Mob;
import nro.screen.GameScr;
import nro.util.NinjaUtil;

public class ModInfoOverlay {
   public static int unusedInt = 5;
   public static boolean showMasterInfo = TaiptMod.loadRmsBool("InfoChar");
   public static boolean showPetInfo = TaiptMod.loadRmsBool("InfoPet");
   public static boolean showBossNotice = TaiptMod.loadRmsBool("PaintBoss");
   public static boolean showCharsInMap = TaiptMod.loadRmsBool("PaintChar");
   public static boolean showCheckInfo = TaiptMod.loadRmsBool("CheckInfo");
   public static boolean showUpInfo = TaiptMod.loadRmsBool("InfoUp");

   public static int getMonth() {
      return Calendar.getInstance().get(2) + 1;
   }

   public static String getGenderShort(Char c) {
      boolean flag = c.cgender == 0;
      String s;
      if (flag) {
         s = "TĐ";
      } else {
         boolean flag1 = c.cgender == 1;
         if (flag1) {
            s = "NM";
         } else {
            s = "XD";
         }
      }

      return s;
   }

   public static void paintCharsInMap(mGraphics g) {
      int i = 0;
      int b0 = 105;

      for (int j = 0; j < GameScr.vCharInMap.size(); j++) {
         Char c0 = (Char)GameScr.vCharInMap.elementAt(j);
         if (c0 != null
            && !c0.cName.equals("")
            && !c0.isPet
            && !c0.isMiniPet
            && !c0.cName.startsWith("$")
            && !c0.cName.startsWith("#")
            && !c0.cName.equals("Trọng tài")) {
            String s = Char.myCharz().cx < c0.cx ? " >" : " <";
            if (c0 != Char.myCharz().charFocus) {
               if (c0.cTypePk != 5 && !c0.cName.startsWith("Ông già") && !c0.cName.startsWith("Tuần lộc")) {
                  mFont.tahoma_7_white
                     .drawString(
                        g,
                        i + "." + c0.cName + " [" + NinjaUtil.getMoneys(c0.cHP) + " - " + getGenderShort(c0) + "]" + s,
                        GameCanvas.w - 2,
                        b0,
                        1,
                        mFont.tahoma_7_grey
                     );
               } else {
                  mFont.tahoma_7_red
                     .drawString(
                        g,
                        i + "." + c0.cName + " [" + NinjaUtil.getMoneys(c0.cHP) + " - " + getGenderShort(c0) + "]" + s,
                        GameCanvas.w - 2,
                        b0,
                        1,
                        mFont.tahoma_7_grey
                     );
               }
            } else {
               mFont.tahoma_7_red
                  .drawString(
                     g,
                     i + "." + c0.cName + " [" + NinjaUtil.getMoneys(c0.cHP) + " - " + getGenderShort(c0) + "]" + s,
                     GameCanvas.w - 2,
                     b0,
                     1,
                     mFont.tahoma_7_grey
                  );
            }

            b0 += 10;
            i++;
         }
      }
   }

   public static int getYear() {
      return Calendar.getInstance().get(1);
   }

   public static void updateCharListTouch() {
      int i = 0;
      int b0 = 105;

      for (int j = 0; j < GameScr.vCharInMap.size(); j++) {
         Char c0 = (Char)GameScr.vCharInMap.elementAt(j);
         if (c0 != null
            && !c0.cName.equals("")
            && !c0.isPet
            && !c0.isMiniPet
            && !c0.cName.startsWith("$")
            && !c0.cName.startsWith("#")
            && !c0.cName.equals("Trọng tài")) {
            int k = GameCanvas.w - 150;
            int l = b0 - 5;
            short short1 = 150;
            byte b1 = 10;
            if (GameCanvas.isPointerHoldIn(k, l, 150, 10) && GameCanvas.isPointerJustRelease && GameCanvas.isPointerClick) {
               GameCanvas.isNewPointerPress = false;
               Char.myCharz().charFocus = c0;
               TaiptMod.teleportTo(c0.cx, c0.cy);
               Char.myCharz().currentMovePoint = null;
               GameCanvas.clearAllPointerEvent();
               break;
            }

            b0 += 10;
            i++;
         }
      }
   }

   public static void paintModInfo(mGraphics g) {
      mFont.tahoma_7_yellow.drawString(g, TileMap.mapName + " [" + TileMap.mapID + "] - Khu: " + TileMap.zoneID, 5, 80, 0, mFont.tahoma_7_grey);
      Calendar calendar = nowGmt7();
      mFont.tahoma_7_yellow.drawString(g, "Time: " + calendar.get(11) + ":" + calendar.get(12) + ":" + calendar.get(13), 5, 90, 0, mFont.tahoma_7_grey);
      int i = 100;
      if (AutoTanSat.isEnabled) {
         if (GameCanvas.gameTick % 10 != 0
            && GameCanvas.gameTick % 10 != 1
            && GameCanvas.gameTick % 10 != 2
            && GameCanvas.gameTick % 10 != 3
            && GameCanvas.gameTick % 10 != 4) {
            mFont.tahoma_7_yellow.drawString(g, "Tàn sát", 5, i, 0, mFont.tahoma_7_grey);
         } else {
            mFont.tahoma_7_red.drawString(g, "Tàn sát", 5, i, 0, mFont.tahoma_7_grey);
         }

         i += 10;
      }

      i += 10;
      if (showUpInfo) {
         i = FarmStats.paint(g, 5, i);
         i += 10;
      }

      int j = i;
      if (showMasterInfo) {
         mFont.tahoma_7_yellow.drawString(g, "[Sư phụ]", 5, i, 0, mFont.tahoma_7_grey);
         mFont.tahoma_7_yellow.drawString(g, "SM: " + NinjaUtil.getMoneys(Char.myCharz().cPower), 5, i + 10, 0, mFont.tahoma_7_grey);
         mFont.tahoma_7_yellow.drawString(g, "TN: " + NinjaUtil.getMoneys(Char.myCharz().cTiemNang), 5, i + 20, 0, mFont.tahoma_7_grey);
         mFont.tahoma_7_yellow
            .drawString(
               g,
               "HP: " + NinjaUtil.getMoneys(Char.myCharz().cHP) + " (" + Char.myCharz().cHP * 100L / Char.myCharz().cHPFull + "%)",
               5,
               i + 30,
               0,
               mFont.tahoma_7_grey
            );
         mFont.tahoma_7_yellow
            .drawString(
               g,
               "KI: " + NinjaUtil.getMoneys(Char.myCharz().cMP) + " (" + Char.myCharz().cMP * 100L / Char.myCharz().cMPFull + "%)",
               5,
               i + 40,
               0,
               mFont.tahoma_7_grey
            );
         mFont.tahoma_7_yellow.drawString(g, "SĐ: " + NinjaUtil.getMoneys(Char.myCharz().cDamFull), 5, i + 50, 0, mFont.tahoma_7_grey);
         mFont.tahoma_7_yellow.drawString(g, "TL: " + Char.myCharz().cStamina * 100 / Char.myCharz().cMaxStamina + "%", 5, i + 60, 0, mFont.tahoma_7_grey);
         i += 70;
      }

      if (showPetInfo && Char.myCharz().havePet) {
         int k = showMasterInfo ? 120 : 5;
         mFont.tahoma_7_yellow.drawString(g, "[Đệ tử]", k, j, 0, mFont.tahoma_7_grey);
         mFont.tahoma_7_yellow.drawString(g, "SM: " + NinjaUtil.getMoneys(Char.myPetz().cPower), k, j + 10, 0, mFont.tahoma_7_grey);
         mFont.tahoma_7_yellow.drawString(g, "TN: " + NinjaUtil.getMoneys(Char.myPetz().cTiemNang), k, j + 20, 0, mFont.tahoma_7_grey);
         mFont.tahoma_7_yellow
            .drawString(
               g,
               "HP: " + NinjaUtil.getMoneys(Char.myPetz().cHP) + " (" + Char.myPetz().cHP * 100L / Char.myPetz().cHPFull + "%)",
               k,
               j + 30,
               0,
               mFont.tahoma_7_grey
            );
         mFont.tahoma_7_yellow
            .drawString(
               g,
               "KI: " + NinjaUtil.getMoneys(Char.myPetz().cMP) + " (" + Char.myPetz().cMP * 100L / Char.myPetz().cMPFull + "%)",
               k,
               j + 40,
               0,
               mFont.tahoma_7_grey
            );
         mFont.tahoma_7_yellow.drawString(g, "SĐ: " + NinjaUtil.getMoneys(Char.myPetz().cDamFull), k, j + 50, 0, mFont.tahoma_7_grey);
         mFont.tahoma_7_yellow.drawString(g, "TL: " + Char.myPetz().cStamina * 100 / Char.myPetz().cMaxStamina + "%", k, j + 60, 0, mFont.tahoma_7_grey);
      }

      if (showBossNotice) {
         BossNotify.paint(g);
      }

      if (showCharsInMap) {
         paintCharsInMap(g);
      }

      if (KeepTarget.target != null) {
         KeepTarget.paintTargetLine(g, KeepTarget.target);
      }

      if (showCheckInfo) {
         if (Char.myCharz().charFocus != null) {
            paintCharFocusInfo(g, Char.myCharz().charFocus);
         }

         if (Char.myCharz().mobFocus != null) {
            paintMobFocusInfo(g, Char.myCharz().mobFocus);
         }

         paintBindAndBombWarnings(g, 5, i);
         i += 10;
      }

      if (AutoPick.isAutoPick) {
         g.setStrokeStyle(0);
         g.setColor(5635865);
         g.drawArc(
            Char.myCharz().cx - GameScr.cmx - TaiptMod.autoPickDistance,
            Char.myCharz().cy - GameScr.cmy - TaiptMod.autoPickDistance,
            TaiptMod.autoPickDistance * 2,
            TaiptMod.autoPickDistance * 2,
            0,
            360
         );
      }

      if (AutoTanSat.isEnabled && TaiptMod.tanSatRange != -1) {
         g.setStrokeStyle(0);
         g.setColor(16711680);
         g.drawArc(
            TaiptMod.tanSatCenterX - GameScr.cmx - TaiptMod.tanSatRange,
            TaiptMod.tanSatCenterY - GameScr.cmy - TaiptMod.tanSatRange,
            TaiptMod.tanSatRange * 2,
            TaiptMod.tanSatRange * 2,
            0,
            360
         );
      }

      TaiptMenu.gI().paintButtons(g);
      ChatCommandMenu.paint(g);
   }

   public static String getFlagName(int flagId) {
      if (flagId != -1 && flagId != 0) {
         String s = "";
         switch (flagId) {
            case 1:
               s = "Cờ xanh";
               break;
            case 2:
               s = "Cờ đỏ";
               break;
            case 3:
               s = "Cờ tím";
               break;
            case 4:
               s = "Cờ vàng";
               break;
            case 5:
               s = "Cờ lục";
               break;
            case 6:
               s = "Cờ hồng";
               break;
            case 7:
               s = "Cờ cam";
               break;
            case 8:
               s = "Cờ đen";
               break;
            case 9:
               s = "Cờ Kaio";
               break;
            case 10:
               s = "Cờ Mabu";
               break;
            case 11:
               s = "Cờ xanh dương";
         }

         return !s.equals("") ? " - (" + s + ")" : s;
      } else {
         return "";
      }
   }

   public static void paintBindAndBombWarnings(mGraphics g, int x, int y) {
      int i = y;

      for (int j = 0; j < GameScr.vCharInMap.size(); j++) {
         Char c0 = (Char)GameScr.vCharInMap.elementAt(j);
         if (c0.charHold != null) {
            if (c0.charHold.charID == Char.myCharz().charID) {
               mFont.tahoma_7_yellow.drawString(g, c0.cName + " đang trói bạn", x, i, 0, mFont.tahoma_7_grey);
            } else {
               mFont.tahoma_7_yellow.drawString(g, c0.cName + " đang trói " + c0.charHold.cName, x, i, 0, mFont.tahoma_7_grey);
            }

            i += 10;
         }

         if (c0.isStandAndCharge && c0.cgender == 2) {
            mFont.tahoma_7_red
               .drawString(
                  g,
                  c0.cName
                     + " ["
                     + NinjaUtil.getMoneys(c0.cHPFull)
                     + "]"
                     + getFlagName(c0.cFlag)
                     + " đang bom: "
                     + (Math.abs(Char.myCharz().cx - c0.cx) <= 900 ? "Trong tầm" : "Ngoài tầm"),
                  x,
                  i,
                  0,
                  mFont.tahoma_7_grey
               );
            i += 10;
         }
      }
   }

   public static int getDay() {
      return Calendar.getInstance().get(5);
   }

   public static void paintMobFocusInfo(mGraphics g, Mob mob) {
      mFont.tahoma_7_red
         .drawString(
            g,
            mob.getTemplate().name + " [" + NinjaUtil.getMoneys(mob.hp) + "/" + NinjaUtil.getMoneys(mob.holdEffID) + "]",
            GameCanvas.w / 2,
            62,
            2,
            mFont.tahoma_7_grey
         );
      int i = 72;
      byte b0 = 10;
      if (mob.sleepEff) {
         mFont.tahoma_7_red.drawString(g, "Bị thôi miên", GameCanvas.w / 2, i, 2, mFont.tahoma_7_grey);
         i += 10;
      }

      if (mob.blindEff) {
         mFont.tahoma_7_red.drawString(g, "Bị choáng", GameCanvas.w / 2, i, 2, mFont.tahoma_7_grey);
         i += 10;
      }

      if (mob.isFreez) {
         mFont.tahoma_7_red.drawString(g, "Bị TDHS", GameCanvas.w / 2, i, 2, mFont.tahoma_7_grey);
         i += 10;
      }

      if (mob.holdEffID != 0) {
         mFont.tahoma_7_red.drawString(g, "Bị trói", GameCanvas.w / 2, i, 2, mFont.tahoma_7_grey);
         i += 10;
      }
   }

   public static Calendar nowGmt7() {
      return Calendar.getInstance(TimeZone.getTimeZone("GMT+7"));
   }

   public static void paintCharFocusInfo(mGraphics g, Char c) {
      mFont.tahoma_7_red
         .drawString(g, c.cName + " [" + NinjaUtil.getMoneys(c.cHP) + "/" + NinjaUtil.getMoneys(c.cHPFull) + "]", GameCanvas.w / 2, 62, 2, mFont.tahoma_7_grey);
      int i = 72;
      byte b0 = 10;
      if (c.protectEff) {
         mFont.tahoma_7_red.drawString(g, "Đang khiên: " + c.protectSeconds + " giây", GameCanvas.w / 2, i, 2, mFont.tahoma_7_grey);
         i += 10;
      }

      if (c.isMonkey == 1) {
         mFont.tahoma_7_red.drawString(g, "Đang khỉ: " + c.monkeySeconds + " giây", GameCanvas.w / 2, i, 2, mFont.tahoma_7_grey);
         i += 10;
      }

      if (c.huytSaoSeconds > 0) {
         mFont.tahoma_7_red.drawString(g, "Đang có huýt sáo: " + c.huytSaoSeconds + " giây", GameCanvas.w / 2, i, 2, mFont.tahoma_7_grey);
         i += 10;
      }

      if (c.sleepEff) {
         mFont.tahoma_7_red.drawString(g, "Bị thôi miên: " + c.sleepSeconds + " giây", GameCanvas.w / 2, i, 2, mFont.tahoma_7_grey);
         i += 10;
      }

      if (c.blindEff) {
         mFont.tahoma_7_red.drawString(g, "Bị choáng: " + c.stunSeconds + " giây", GameCanvas.w / 2, i, 2, mFont.tahoma_7_grey);
         i += 10;
      }

      if (c.isFreez) {
         mFont.tahoma_7_red.drawString(g, "Bị TDHS: " + c.handPointY + " giây", GameCanvas.w / 2, i, 2, mFont.tahoma_7_grey);
         i += 10;
      }

      if (c.holdEffID != 0) {
         mFont.tahoma_7_red.drawString(g, "Bị trói", GameCanvas.w / 2, i, 2, mFont.tahoma_7_grey);
         i += 10;
      }
   }
}
