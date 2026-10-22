package nro.hook.control;

import nro.AutoAttack;
import nro.AutoKaioken;
import nro.AutoPick;
import nro.AutoSkillExecutor;
import nro.AutoTanSat;
import nro.AutoUseBuffItems;
import nro.AvoidBoss;
import nro.BossZoneScanner;
import nro.Char;
import nro.FarmStats;
import nro.GoBack;
import nro.HeroMod;
import nro.HideObjects;
import nro.Item;
import nro.KeepTarget;
import nro.ManagerHook;
import nro.ModInfoOverlay;
import nro.ReduceGraphics;
import nro.Rms;
import nro.hook.combat.Reviver;
import nro.hook.combat.TargetKeeper;
import nro.hook.farm.FarmEngine;
import nro.hook.item.BuffScheduler;
import nro.hook.item.DropQueue;
import nro.hook.item.SellTrip;
import nro.hook.pet.PetKeeper;
import nro.hook.supply.BeanKeeper;
import nro.hook.supply.TdltKeeper;

/**
 * Reads and sets mod features for the Control Manager, by key (catalog: docs/control-manager/MODS.md section 5).
 *
 * Every set is idempotent: it writes the mod's static field directly and repeats the side effects of the in-game
 * command (RMS save, clearing state), instead of calling the chat toggles, which flip on every call
 * (docs/control-manager/research/). Game thread only, and only in game. Booleans are "1"/"0".
 */
public final class ModControl {
   public static final String[] KEYS = {
      "farm", "farmtele", "farmsuper", "farmzone",
      "ahsmax", "ahs",
      "eatpct", "petpct", "beanreserve", "beanmax", "donatereserve", "donatemax",
      "eatbean", "thudau", "xindau", "chodau",
      "petmode", "petcall", "porata", "petgoalm",
      "keepnames", "keep", "switch",
      "tdltmin", "tdltrefill", "tdltmax", "tdlt", "tdltbuy",
      "sellids", "sellfree", "sellmax", "sell", "dropids", "dropfree", "dropmax", "drop",
      "ts", "kts", "ats", "ttnl", "kok", "ak",
      "view1", "sb", "akb", "fb", "nb",
      "anhat", "x",
      "acn", "abh", "abk", "agx", "aad", "akt", "amd",
      "cskb", "anho",
      "gb", "speed", "td",
      "xdh", "anquai", "anitem", "fx", "view2", "view3", "view4", "view5", "view6"
   };

   /** Pet power goal in millions; the manager acts on it (MODS.md, features/pet-beans-tdlt.md 3). */
   static int petGoalM;

   private ModControl() {
   }

   public static boolean known(String key) {
      int dot = key.indexOf('.');
      String base = dot < 0 ? key : key.substring(0, dot);
      for (int i = 0; i < KEYS.length; i++) {
         if (KEYS[i].equals(base)) {
            return true;
         }
      }

      return false;
   }

   /** Current value as text, the same form set() takes. */
   public static String get(String key) {
      int b = BuffScheduler.index(key);
      if (b >= 0) {
         return bool(BuffScheduler.isEnabled(b));
      }

      if (key.endsWith(".buf")) {
         int i = BuffScheduler.index(key.substring(0, key.length() - 4));
         return i >= 0 ? String.valueOf(BuffScheduler.bufferSec(i)) : "";
      }

      if (key.equals("petmode")) return String.valueOf(PetKeeper.mode);
      if (key.equals("petcall")) return bool(PetKeeper.answerCall);
      if (key.equals("porata")) return bool(PetKeeper.keepFused);
      if (key.equals("petgoalm")) return String.valueOf(petGoalM);
      if (key.equals("eatbean")) return bool(BeanKeeper.eat);
      if (key.equals("eatpct")) return String.valueOf(BeanKeeper.masterPct);
      if (key.equals("petpct")) return String.valueOf(BeanKeeper.petPct);
      if (key.equals("beanreserve")) return String.valueOf(BeanKeeper.reserve);
      if (key.equals("beanmax")) return String.valueOf(BeanKeeper.maxPerHour);
      if (key.equals("thudau")) return bool(BeanKeeper.harvest);
      if (key.equals("xindau")) return bool(BeanKeeper.ask);
      if (key.equals("chodau")) return bool(BeanKeeper.donate);
      if (key.equals("donatereserve")) return String.valueOf(BeanKeeper.donateReserve);
      if (key.equals("donatemax")) return String.valueOf(BeanKeeper.maxDonate);
      if (key.equals("tdlt")) return bool(TdltKeeper.use);
      if (key.equals("tdltbuy")) return bool(TdltKeeper.buy);
      if (key.equals("tdltmin")) return String.valueOf(TdltKeeper.minStock);
      if (key.equals("tdltrefill")) return String.valueOf(TdltKeeper.refillAtMin);
      if (key.equals("tdltmax")) return String.valueOf(TdltKeeper.maxBuys);
      if (key.equals("sell")) return bool(SellTrip.enabled);
      if (key.equals("sellids")) return ids(SellTrip.ids);
      if (key.equals("sellfree")) return String.valueOf(SellTrip.freeTrigger);
      if (key.equals("sellmax")) return String.valueOf(SellTrip.maxPerSession);
      if (key.equals("drop")) return bool(DropQueue.enabled);
      if (key.equals("dropids")) return ids(DropQueue.ids);
      if (key.equals("dropfree")) return String.valueOf(DropQueue.freeTrigger);
      if (key.equals("dropmax")) return String.valueOf(DropQueue.maxPerSession);
      if (key.equals("ahs")) return bool(Reviver.enabled);
      if (key.equals("ahsmax")) return String.valueOf(Reviver.max);
      if (key.equals("farm")) return bool(FarmEngine.enabled);
      if (key.equals("farmtele")) return bool(FarmEngine.teleport);
      if (key.equals("farmsuper")) return bool(FarmEngine.attackSuper);
      if (key.equals("farmzone")) return bool(FarmEngine.pickZone);
      if (key.equals("ts")) return bool(AutoTanSat.isEnabled);
      if (key.equals("kts")) return String.valueOf(HeroMod.tanSatRange);
      if (key.equals("ats")) return bool(AutoSkillExecutor.isAutoSkill);
      if (key.equals("ttnl")) return bool(AutoSkillExecutor.isAutoTtnl);
      if (key.equals("kok")) return bool(AutoKaioken.autoKaioken);
      if (key.equals("ak")) return bool(TargetKeeper.autoFire);
      if (key.equals("keep")) return bool(TargetKeeper.keep);
      if (key.equals("switch")) return bool(TargetKeeper.rotate);
      if (key.equals("keepnames")) return names(TargetKeeper.names);
      if (key.equals("view1")) return bool(ModInfoOverlay.showBossNotice);
      if (key.equals("sb")) return bool(BossZoneScanner.isEnabled);
      if (key.equals("akb")) return bool(AutoAttack.autoAttackBoss);
      if (key.equals("fb")) return bool(KeepTarget.autoTargetByName);
      if (key.equals("nb")) return bool(AvoidBoss.isEnabled);
      if (key.equals("anhat")) return bool(AutoPick.isAutoPick);
      if (key.equals("x")) return String.valueOf(HeroMod.autoPickDistance);
      if (key.equals("cskb")) return bool(HeroMod.autoOpenMysteryCapsule);
      if (key.equals("anho")) return bool(AutoUseBuffItems.isAutoNho);
      if (key.equals("gb")) return bool(GoBack.isEnabled);
      if (key.equals("speed")) return String.valueOf(HeroMod.charSpeed);
      if (key.equals("td")) return String.valueOf(HeroMod.gameSpeedDelay);
      if (key.equals("xdh")) return bool(ReduceGraphics.enabled);
      if (key.equals("anquai")) return bool(HideObjects.hideMob);
      if (key.equals("anitem")) return bool(HideObjects.hideItem);
      if (key.equals("fx")) return bool(HideObjects.hideAura && HideObjects.hideBombQckk && HideObjects.hideFusion);
      if (key.equals("view2")) return bool(ModInfoOverlay.showCharsInMap);
      if (key.equals("view3")) return bool(ModInfoOverlay.showMasterInfo);
      if (key.equals("view4")) return bool(ModInfoOverlay.showPetInfo);
      if (key.equals("view5")) return bool(ModInfoOverlay.showUpInfo);
      if (key.equals("view6")) return bool(ModInfoOverlay.showCheckInfo);
      return "";
   }

   /** @return "ok", "need:<why>" (a game condition is missing) or "err:<why>" */
   public static String set(String key, String value) {
      boolean on = "1".equals(value);
      int b = BuffScheduler.index(key);
      if (b >= 0) {
         BuffScheduler.setEnabled(b, on);
         return "ok";
      }

      if (key.endsWith(".buf")) {
         int i = BuffScheduler.index(key.substring(0, key.length() - 4));
         if (i < 0) {
            return "err:unknown key";
         }

         BuffScheduler.setBufferSec(i, Integer.parseInt(value));
         return "ok";
      }

      if (key.equals("petmode")) {
         PetKeeper.mode = clamp(value, -1, 3);
      } else if (key.equals("petcall")) {
         PetKeeper.answerCall = on;
         PetKeeper.configure();
      } else if (key.equals("porata")) {
         PetKeeper.keepFused = on;
         PetKeeper.configure();
      } else if (key.equals("petgoalm")) {
         petGoalM = clamp(value, 0, 2000000);
         ManagerHook.petGoalWanted = petGoalM > 0; // the manager closes the slot; the hook keeps pet info coming
      } else if (key.equals("eatbean")) {
         BeanKeeper.eat = on;
         BeanKeeper.configure();
      } else if (key.equals("eatpct")) {
         BeanKeeper.masterPct = clamp(value, 0, 90);
      } else if (key.equals("petpct")) {
         BeanKeeper.petPct = clamp(value, 0, 90);
      } else if (key.equals("beanreserve")) {
         BeanKeeper.reserve = clamp(value, 0, 999);
      } else if (key.equals("beanmax")) {
         BeanKeeper.maxPerHour = clamp(value, 0, 360);
      } else if (key.equals("thudau")) {
         BeanKeeper.harvest = on;
         BeanKeeper.configure();
      } else if (key.equals("xindau")) {
         BeanKeeper.ask = on;
         BeanKeeper.configure();
      } else if (key.equals("chodau")) {
         BeanKeeper.donate = on;
         BeanKeeper.configure();
      } else if (key.equals("donatereserve")) {
         BeanKeeper.donateReserve = clamp(value, 0, 999);
      } else if (key.equals("donatemax")) {
         BeanKeeper.maxDonate = clamp(value, 0, 500);
      } else if (key.equals("tdlt")) {
         TdltKeeper.use = on;
         TdltKeeper.configure();
      } else if (key.equals("tdltbuy")) {
         TdltKeeper.buy = on;
         TdltKeeper.configure();
      } else if (key.equals("tdltmin")) {
         TdltKeeper.minStock = Math.max(0, Integer.parseInt(value));
      } else if (key.equals("tdltrefill")) {
         TdltKeeper.refillAtMin = Math.max(1, Math.min(500, Integer.parseInt(value)));
      } else if (key.equals("tdltmax")) {
         TdltKeeper.maxBuys = Math.max(0, Integer.parseInt(value));
      } else if (key.equals("sell")) {
         SellTrip.setEnabled(on);
      } else if (key.equals("sellids")) {
         SellTrip.ids = SellTrip.parseIds(value);
      } else if (key.equals("sellfree")) {
         SellTrip.freeTrigger = Math.max(0, Integer.parseInt(value));
      } else if (key.equals("sellmax")) {
         SellTrip.maxPerSession = Math.max(0, Integer.parseInt(value));
      } else if (key.equals("drop")) {
         DropQueue.setEnabled(on);
      } else if (key.equals("dropids")) {
         DropQueue.ids = SellTrip.parseIds(value);
      } else if (key.equals("dropfree")) {
         DropQueue.freeTrigger = Math.max(0, Integer.parseInt(value));
      } else if (key.equals("dropmax")) {
         DropQueue.maxPerSession = Math.max(0, Integer.parseInt(value));
      } else if (key.equals("ahs")) {
         Reviver.setEnabled(on);
      } else if (key.equals("ahsmax")) {
         Reviver.max = Math.max(0, Integer.parseInt(value));
      } else if (key.equals("farm")) {
         FarmEngine.setEnabled(on);
      } else if (key.equals("farmtele")) {
         FarmEngine.teleport = on;
      } else if (key.equals("farmsuper")) {
         FarmEngine.attackSuper = on;
      } else if (key.equals("farmzone")) {
         FarmEngine.pickZone = on;
      } else if (key.equals("ts")) {
         AutoTanSat.isEnabled = on;
      } else if (key.equals("kts")) {
         int n = Integer.parseInt(value);
         HeroMod.tanSatRange = n > 0 ? n : -1;
         HeroMod.tanSatCenterX = Char.myCharz().cx;
         HeroMod.tanSatCenterY = Char.myCharz().cy;
         Rms.saveRMSString("RangeTanSat", String.valueOf(HeroMod.tanSatRange));
      } else if (key.equals("ats")) {
         AutoSkillExecutor.isAutoSkill = on;
      } else if (key.equals("ttnl")) {
         AutoSkillExecutor.isAutoTtnl = on;
      } else if (key.equals("kok")) {
         AutoKaioken.autoKaioken = on;
      } else if (key.equals("ak")) {
         TargetKeeper.autoFire = on;
         TargetKeeper.configure();
      } else if (key.equals("keep")) {
         TargetKeeper.keep = on;
         TargetKeeper.configure();
      } else if (key.equals("switch")) {
         TargetKeeper.rotate = on;
      } else if (key.equals("keepnames")) {
         TargetKeeper.setNames(value);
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

         HeroMod.autoPickDistance = n;
         Rms.saveRMSString("DistanceAutoPick", String.valueOf(n));
      } else if (key.equals("cskb")) {
         if (on && Item.findBagItemByTemplateId((short)380) == null) {
            HeroMod.autoOpenMysteryCapsule = false;
            return "need:item 380";
         }

         HeroMod.autoOpenMysteryCapsule = on;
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

         HeroMod.charSpeed = n;
         Rms.saveRMSString("SpeedChar", String.valueOf(n));
      } else if (key.equals("td")) {
         long ms = Long.parseLong(value);
         if (ms < 0L || ms > 100L) {
            return "err:0..100 ms";
         }

         HeroMod.gameSpeedDelay = ms;
         Rms.saveRMSString("SpeedGame", String.valueOf(ms));
      } else if (key.equals("xdh")) {
         ReduceGraphics.enabled = on;
         Rms.saveRMSInt("reduceGraphic", on ? 1 : 0);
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
      } else if (key.startsWith("view") && key.length() == 5) {
         return setView(key.charAt(4) - '0', on);
      } else {
         return "err:unknown key";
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

   private static String names(java.util.Vector v) {
      StringBuffer sb = new StringBuffer();
      for (int i = 0; i < v.size(); i++) {
         sb.append(i > 0 ? "," : "").append(v.elementAt(i));
      }

      return sb.toString();
   }

   private static int clamp(String v, int min, int max) {
      return Math.max(min, Math.min(max, Integer.parseInt(v)));
   }

   private static String ids(int[] a) {
      StringBuffer sb = new StringBuffer();
      for (int i = 0; i < a.length; i++) {
         sb.append(i > 0 ? "," : "").append(a[i]);
      }

      return sb.toString();
   }

   private static String bool(boolean b) {
      return b ? "1" : "0";
   }
}
