package nro.hook.control;

import nro.hook.core.Values;
import nro.mod.ModInfoOverlay;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoKaioken;
import nro.mod.auto.AutoPick;
import nro.mod.auto.HideObjects;
import nro.mod.auto.KeepTarget;
import nro.mod.auto.ReduceGraphics;
import nro.util.Rms;

/**
 * The mod's own features, set directly on its static fields with the side effects of its in-game command (RMS save,
 * clearing state) instead of the chat toggles, which flip on every call (docs/control-manager/research/).
 */
final class ModFlags {
   static final String[] KEYS = {
      "kok",
      "view1", "akb",
      "anhat",
      "gb", "speed", "tg", "mapmove", "mapdelay", "maplock",
      "gfx", "anquai", "anitem", "fx", "view2", "view3", "view4", "view5", "view6", "view7", "dbq", "loginmask",
      "listboss", "listtd", "listnm", "listxd", "listpet", "listnoclan", "anpet", "anmoney"
   };

   /** The key an older manager sent with view1 ("only listed bosses"); taken but not reported (FEATURES.md 2.16). */
   static final String LEGACY_BOSS_NOTICE = "bossnotice";
   /** bossnotice = 1 from an older manager: its view1 = 1 means only the listed bosses. */
   private static boolean legacyListedOnly;

   private ModFlags() {
   }

   /** An older manager's bossnotice: remembered for the view1 that follows it, and applied now if view1 is already 1. */
   static String setLegacyBossNotice(String value) {
      legacyListedOnly = Values.on(value);
      if (legacyListedOnly && ModInfoOverlay.showBossNotice) {
         TaiptMod.filterBossNoticeMode = filterMode(2);
      }

      return "ok";
   }

   /** view1 as the manager sees it: 0 off, 1 every boss, 2 only listed bosses (the mod's filter 0 = only listed). */
   static int bossNotice(boolean shown, byte filter) {
      return !shown ? 0 : filter == 0 ? 2 : 1;
   }

   /** The mod's BossNotify filter for a view1 value: 0 only the listed bosses, 1 every boss. */
   static byte filterMode(int view1) {
      return (byte)(view1 == 2 ? 0 : 1);
   }

   static String get(String key) {
      if (key.equals("kok")) return Values.bool(AutoKaioken.autoKaioken);
      if (key.equals("view1")) return String.valueOf(bossNotice(ModInfoOverlay.showBossNotice, TaiptMod.filterBossNoticeMode));
      if (key.equals("akb")) return Values.bool(nro.hook.combat.BossAttack.enabled);
      if (key.equals("anhat")) return Values.bool(AutoPick.isAutoPick);
      if (key.equals("gb")) return String.valueOf(nro.hook.core.GoBackTask.mode());
      if (key.equals("speed")) return String.valueOf(TaiptMod.charSpeed);
      if (key.equals("mapmove")) return String.valueOf(nro.hook.core.MoveCore.mode);
      if (key.equals("mapdelay")) return String.valueOf(TaiptMod.xmapDelay);
      if (key.equals("maplock")) return Values.bool(nro.hook.core.Travel.mapLock);
      if (key.equals("tg")) return String.valueOf(100L - TaiptMod.gameSpeedDelay);
      if (key.equals("gfx")) return String.valueOf(ReduceGraphics.level);
      if (key.equals("anquai")) return Values.bool(HideObjects.hideMob);
      if (key.equals("dbq")) return Values.bool(TaiptMod.freezeMobs);
      if (key.equals("loginmask")) return Values.bool(nro.hook.ui.LoginMask.on());
      if (key.equals("anitem")) return Values.bool(HideObjects.hideItem);
      if (key.equals("fx")) return Values.bool(HideObjects.hideAura && HideObjects.hideBombQckk && HideObjects.hideFusion);
      if (key.equals("view2")) return Values.bool(ModInfoOverlay.showCharsInMap);
      if (key.equals("listboss")) return Values.bool(nro.hook.ui.ModStrip.listBoss);
      if (key.equals("listtd")) return Values.bool(nro.hook.ui.ModStrip.listTd);
      if (key.equals("listnm")) return Values.bool(nro.hook.ui.ModStrip.listNm);
      if (key.equals("listxd")) return Values.bool(nro.hook.ui.ModStrip.listXd);
      if (key.equals("listpet")) return Values.bool(nro.hook.ui.ModStrip.listPet);
      if (key.equals("listnoclan")) return Values.bool(nro.hook.ui.ModStrip.listNoClan);
      if (key.equals("anpet")) return Values.bool(HideObjects.hidePet);
      if (key.equals("anmoney")) return Values.bool(HideObjects.hideMoney);
      if (key.equals("view3")) return Values.bool(ModInfoOverlay.showMasterInfo);
      if (key.equals("view4")) return Values.bool(ModInfoOverlay.showPetInfo);
      if (key.equals("view5")) return Values.bool(ModInfoOverlay.showUpInfo);
      if (key.equals("view6")) return Values.bool(ModInfoOverlay.showCheckInfo);
      if (key.equals("view7")) return Values.bool(nro.hook.ui.EffectClock.on);
      return "";
   }

   static String set(String key, String value) {
      boolean on = Values.on(value);
      if (key.equals("kok")) {
         AutoKaioken.autoKaioken = on;
      } else if (key.equals("listboss")) {
         nro.hook.ui.ModStrip.listBoss = on; // "Danh sách trong khu" filters (MOD DP 250 AutoScreen)
      } else if (key.equals("listtd")) {
         nro.hook.ui.ModStrip.listTd = on;
      } else if (key.equals("listnm")) {
         nro.hook.ui.ModStrip.listNm = on;
      } else if (key.equals("listxd")) {
         nro.hook.ui.ModStrip.listXd = on;
      } else if (key.equals("listpet")) {
         nro.hook.ui.ModStrip.listPet = on;
      } else if (key.equals("listnoclan")) {
         nro.hook.ui.ModStrip.listNoClan = on;
      } else if (key.equals("anpet")) {
         HideObjects.hidePet = on;
      } else if (key.equals("anmoney")) {
         HideObjects.hideMoney = on;
      } else if (key.equals("view1")) {
         // 0 off, 1 every boss, 2 only the bosses of "Boss cần auto đánh" (FEATURES.md 2.8, one enum for the old two BOOLs)
         int mode = Values.clamp(value, 0, 2);
         if (mode == 1 && legacyListedOnly) {
            mode = 2; // an older manager sent bossnotice = 1 before view1 = 1 (FEATURES.md 2.16)
         }

         ModInfoOverlay.showBossNotice = mode > 0;
         TaiptMod.filterBossNoticeMode = filterMode(mode);
         Rms.saveRMSInt("PaintBoss", mode > 0 ? 1 : 0);
      } else if (key.equals("akb")) {
         // "Boss cần auto đánh": attack the listed bosses and keep them as the target. An empty list lists none
         // (BossInfo.isWatchedBoss), so there is nothing to attack
         boolean listed = TaiptMod.bossNames != null && TaiptMod.bossNames.trim().length() > 0;
         nro.hook.combat.BossAttack.enabled = on && listed;
         KeepTarget.autoTargetByName = on && listed;
         if (on && !listed) {
            return "need:danh sách boss";
         }
      } else if (key.equals("anhat")) {
         AutoPick.isAutoPick = on; // PickCore.tick lets its item go once it is off
      } else if (key.equals("gb")) {
         // 0 off, 1 back to the map and zone, 2 also to the same point. An older manager's 3 (map only) is 1: the zone is
         // left to the feature that picks it by itself (ZoneCore's chooser, FEATURES.md 2.1 and 2.16)
         int gb = Values.clamp(value, 0, 3);
         nro.hook.core.GoBackTask.set(gb == 3 ? 1 : gb);
      } else if (key.equals("mapmove")) {
         // Auto map's way across a map: 0 the stock walk, 1 teleport (user decision 2026-11-02, FEATURES.md E9)
         nro.hook.core.MoveCore.mode = Values.clamp(value, 0, 1);
      } else if (key.equals("maplock")) {
         nro.hook.core.Travel.mapLock = on; // Khóa đổi map (MOD DP 250)
      } else if (key.equals("mapdelay")) {
         TaiptMod.xmapDelay = Values.clamp(value, 100, 10000); // Auto map: wait after a map loads (MOD DP 250, 1000)
      } else if (key.equals("speed")) {
         TaiptMod.charSpeed = Values.clamp(value, 0, 8); // 0 = the server's speed; not kept in RMS (the manager re-applies)
      } else if (key.equals("tg")) {
         long v = Long.parseLong(value);
         if (v < 0L || v > 100L) {
            return "err:0..100";
         }

         TaiptMod.gameSpeedDelay = 100L - v; // the mod's "Tốc Game" input does the same
         Rms.saveRMSString("SpeedGame", String.valueOf(TaiptMod.gameSpeedDelay));
      } else if (key.equals("gfx")) {
         ReduceGraphics.level = Values.clamp(value, 0, 5); // Mức đồ hoạ (MOD DP 250: 0 Cao .. 5 Siêu thấp)
         Rms.saveRMSInt("reduceGraphic", ReduceGraphics.level >= 5 ? 1 : 0);
      } else if (key.equals("dbq")) {
         TaiptMod.freezeMobs = on;
      } else if (key.equals("loginmask")) {
         nro.hook.ui.LoginMask.set(on);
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
            ModInfoOverlay.showUpInfo = on; // the gains keep counting: no reset on a switch (FEATURES.md X29)
            Rms.saveRMSInt("InfoUp", on ? 1 : 0);
            break;
         case 6: ModInfoOverlay.showCheckInfo = on; Rms.saveRMSInt("CheckInfo", on ? 1 : 0); break;
         case 7: nro.hook.ui.EffectClock.on = on; break; // Đồng hồ hiệu ứng: hook only, the manager applies it again
         default: return "err:unknown key";
      }

      return "ok";
   }
}
