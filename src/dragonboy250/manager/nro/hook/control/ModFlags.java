package nro.hook.control;

import nro.hook.core.Values;
import nro.mod.FarmStats;
import nro.mod.ModInfoOverlay;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoAttack;
import nro.mod.auto.AutoKaioken;
import nro.mod.auto.AutoPick;
import nro.mod.auto.AutoSkillExecutor;
import nro.mod.auto.AutoTanSat;
import nro.mod.auto.AutoUseBuffItems;
import nro.mod.auto.AvoidBoss;
import nro.mod.auto.BossZoneScanner;
import nro.mod.auto.GoBack;
import nro.mod.auto.HideObjects;
import nro.mod.auto.KeepTarget;
import nro.mod.auto.ReduceGraphics;
import nro.model.Char;
import nro.model.Item;
import nro.util.Rms;

/**
 * The mod's own features, set directly on its static fields with the side effects of its in-game command (RMS save,
 * clearing state) instead of the chat toggles, which flip on every call (docs/control-manager/research/).
 */
final class ModFlags {
   static final String[] KEYS = {
      "ts", "kts", "ats", "ttnl", "kok",
      "view1", "sb", "akb", "fb", "nb",
      "anhat", "x",
      "cskb", "anho",
      "gb", "speed", "tg", "td",
      "xdh", "anquai", "anitem", "fx", "view2", "view3", "view4", "view5", "view6", "dbq"
   };

   private ModFlags() {
   }

   static String get(String key) {
      if (key.equals("ts")) return Values.bool(AutoTanSat.isEnabled);
      if (key.equals("kts")) return String.valueOf(TaiptMod.tanSatRange);
      if (key.equals("ats")) return Values.bool(AutoSkillExecutor.isAutoSkill);
      if (key.equals("ttnl")) return Values.bool(AutoSkillExecutor.isAutoTtnl);
      if (key.equals("kok")) return Values.bool(AutoKaioken.autoKaioken);
      if (key.equals("view1")) return Values.bool(ModInfoOverlay.showBossNotice);
      if (key.equals("sb")) return Values.bool(BossZoneScanner.isEnabled);
      if (key.equals("akb")) return Values.bool(AutoAttack.autoAttackBoss);
      if (key.equals("fb")) return Values.bool(KeepTarget.autoTargetByName);
      if (key.equals("nb")) return Values.bool(AvoidBoss.isEnabled);
      if (key.equals("anhat")) return Values.bool(AutoPick.isAutoPick);
      if (key.equals("x")) return String.valueOf(TaiptMod.autoPickDistance);
      if (key.equals("cskb")) return Values.bool(TaiptMod.autoOpenMysteryCapsule);
      if (key.equals("anho")) return Values.bool(AutoUseBuffItems.isAutoNho);
      if (key.equals("gb")) return Values.bool(GoBack.isEnabled);
      if (key.equals("speed")) return String.valueOf(TaiptMod.charSpeed);
      if (key.equals("tg")) return String.valueOf(100L - TaiptMod.gameSpeedDelay);
      if (key.equals("td")) return String.valueOf(TaiptMod.gameSpeedDelay);
      if (key.equals("xdh")) return Values.bool(ReduceGraphics.enabled);
      if (key.equals("anquai")) return Values.bool(HideObjects.hideMob);
      if (key.equals("dbq")) return Values.bool(TaiptMod.freezeMobs);
      if (key.equals("anitem")) return Values.bool(HideObjects.hideItem);
      if (key.equals("fx")) return Values.bool(HideObjects.hideAura && HideObjects.hideBombQckk && HideObjects.hideFusion);
      if (key.equals("view2")) return Values.bool(ModInfoOverlay.showCharsInMap);
      if (key.equals("view3")) return Values.bool(ModInfoOverlay.showMasterInfo);
      if (key.equals("view4")) return Values.bool(ModInfoOverlay.showPetInfo);
      if (key.equals("view5")) return Values.bool(ModInfoOverlay.showUpInfo);
      if (key.equals("view6")) return Values.bool(ModInfoOverlay.showCheckInfo);
      return "";
   }

   static String set(String key, String value) {
      boolean on = Values.on(value);
      if (key.equals("ts")) {
         AutoTanSat.isEnabled = on;
      } else if (key.equals("kts")) {
         int n = Integer.parseInt(value);
         TaiptMod.tanSatRange = n > 0 ? n : -1;
         TaiptMod.tanSatCenterX = Char.myCharz().cx;
         TaiptMod.tanSatCenterY = Char.myCharz().cy;
         Rms.saveRMSString("RangeTanSat", String.valueOf(TaiptMod.tanSatRange));
      } else if (key.equals("ats")) {
         AutoSkillExecutor.isAutoSkill = on;
      } else if (key.equals("ttnl")) {
         AutoSkillExecutor.isAutoTtnl = on;
      } else if (key.equals("kok")) {
         AutoKaioken.autoKaioken = on;
      } else if (key.equals("view1")) {
         ModInfoOverlay.showBossNotice = on;
         Rms.saveRMSInt("PaintBoss", on ? 1 : 0);
      } else if (key.equals("sb")) {
         BossZoneScanner.isEnabled = on;
      } else if (key.equals("akb")) {
         AutoAttack.autoAttackBoss = on;
      } else if (key.equals("fb")) {
         KeepTarget.autoTargetByName = on;
      } else if (key.equals("nb")) {
         AvoidBoss.isEnabled = on;
      } else if (key.equals("anhat")) {
         AutoPick.isAutoPick = on;
         if (!on) {
            AutoPick.isPicking = false;
         }
      } else if (key.equals("x")) {
         int n = Integer.parseInt(value);
         if (n <= 0) {
            return "err:khoảng cách phải > 0";
         }

         TaiptMod.autoPickDistance = n;
         Rms.saveRMSString("DistanceAutoPick", String.valueOf(n));
      } else if (key.equals("cskb")) {
         if (on && Item.findBagItemByTemplateId((short)380) == null) {
            TaiptMod.autoOpenMysteryCapsule = false;
            return "need:item 380";
         }

         TaiptMod.autoOpenMysteryCapsule = on;
      } else if (key.equals("anho")) {
         AutoUseBuffItems.isAutoNho = on;
      } else if (key.equals("gb")) {
         GoBack.isEnabled = on;
         if (!on) {
            GoBack.savedMapId = -1;
            GoBack.savedZoneId = -1;
         }
      } else if (key.equals("speed")) {
         int n = Integer.parseInt(value);
         if (n < 1) {
            return "err:tốc chạy phải ≥ 1";
         }

         TaiptMod.charSpeed = n;
         Rms.saveRMSString("SpeedChar", String.valueOf(n));
      } else if (key.equals("tg")) {
         long v = Long.parseLong(value);
         if (v < 0L || v > 100L) {
            return "err:0..100";
         }

         TaiptMod.gameSpeedDelay = 100L - v; // the mod's "Tốc Game" input does the same
         Rms.saveRMSString("SpeedGame", String.valueOf(TaiptMod.gameSpeedDelay));
      } else if (key.equals("td")) {
         long ms = Long.parseLong(value);
         if (ms < 0L || ms > 100L) {
            return "err:0..100 ms";
         }

         TaiptMod.gameSpeedDelay = ms;
         Rms.saveRMSString("SpeedGame", String.valueOf(ms));
      } else if (key.equals("xdh")) {
         ReduceGraphics.enabled = on;
         Rms.saveRMSInt("reduceGraphic", on ? 1 : 0);
      } else if (key.equals("dbq")) {
         TaiptMod.freezeMobs = on;
      } else if (key.equals("anquai")) {
         HideObjects.hideMob = on;
         Rms.saveRMSInt("RemoveMob", on ? 1 : 0);
      } else if (key.equals("anitem")) {
         HideObjects.hideItem = on;
         Rms.saveRMSInt("RemoveItem", on ? 1 : 0);
      } else if (key.equals("fx")) {
         HideObjects.hideAura = on;
         HideObjects.hideBombQckk = on;
         HideObjects.hideFusion = on;
         Rms.saveRMSInt("SuperEff", on ? 1 : 0);
         Rms.saveRMSInt("BombQCKK", on ? 1 : 0);
         Rms.saveRMSInt("Fusion", on ? 1 : 0);
      } else {
         return setView(key.charAt(4) - '0', on);
      }

      return "ok";
   }

   private static String setView(int n, boolean on) {
      switch (n) {
         case 2: ModInfoOverlay.showCharsInMap = on; Rms.saveRMSInt("PaintChar", on ? 1 : 0); break;
         case 3: ModInfoOverlay.showMasterInfo = on; Rms.saveRMSInt("InfoChar", on ? 1 : 0); break;
         case 4: ModInfoOverlay.showPetInfo = on; Rms.saveRMSInt("InfoPet", on ? 1 : 0); break;
         case 5:
            if (ModInfoOverlay.showUpInfo != on) {
               FarmStats.reset();
            }

            ModInfoOverlay.showUpInfo = on;
            Rms.saveRMSInt("InfoUp", on ? 1 : 0);
            break;
         case 6: ModInfoOverlay.showCheckInfo = on; Rms.saveRMSInt("CheckInfo", on ? 1 : 0); break;
         default: return "err:unknown key";
      }

      return "ok";
   }
}
