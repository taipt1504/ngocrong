package nro.hook.control;

import nro.hook.combat.BossAttack;
import nro.hook.combat.SkillKeeper;
import nro.hook.combat.TargetKeeper;
import nro.hook.core.Pace;
import nro.hook.core.Values;
import nro.hook.farm.FarmEngine;
import nro.hook.item.BuffScheduler;
import nro.hook.item.DropQueue;
import nro.hook.pet.PetKeeper;
import nro.hook.supply.BeanKeeper;
import nro.hook.supply.TdltKeeper;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoChat;
import nro.model.Char;

/**
 * Reads and sets features for the Control Manager by key (catalog: docs/control-manager/MODS.md section 5): routes
 * each key to the domain that owns it. Every set is idempotent. Game thread only, and only in game.
 * Booleans are "1"/"0"; a buff key may carry ".buf" (its buffer in seconds).
 */
public final class ModControl {
   /** Every key the hook implements, reported to the manager as "modKeys". */
   public static final String[] KEYS = concat(new String[][] {
      FarmEngine.KEYS, nro.hook.farm.EventHunter.KEYS, SkillKeeper.KEYS, BeanKeeper.KEYS, PetKeeper.KEYS, TargetKeeper.KEYS, TdltKeeper.KEYS,
      nro.hook.item.StashTrip.KEYS, nro.hook.farm.BossHunt.KEYS, nro.hook.core.DeadHome.KEYS,
      DropQueue.KEYS, BuffScheduler.KEYS, nro.hook.supply.PointPlan.KEYS, AutoClose.KEYS, nro.hook.ui.ChatFilter.KEYS, nro.hook.ui.ModSkin.KEYS, nro.hook.item.EquipSet.KEYS, nro.hook.item.SellGold.KEYS, ModFlags.KEYS, ModOptions.KEYS,
      nro.hook.ui.UiFlags.KEYS});

   private ModControl() {
   }

   public static boolean known(String key) {
      return Values.contains(KEYS, base(key)) || key.equals(ModFlags.LEGACY_BOSS_NOTICE);
   }

   /** Current value as text, the same form set() takes. */
   public static String get(String key) {
      String k = base(key);
      if (Values.contains(FarmEngine.KEYS, k)) return FarmEngine.get(key);
      if (Values.contains(nro.hook.farm.EventHunter.KEYS, k)) return nro.hook.farm.EventHunter.get(key);
      if (Values.contains(SkillKeeper.KEYS, k)) return SkillKeeper.get(key);
      if (Values.contains(BeanKeeper.KEYS, k)) return BeanKeeper.get(key);
      if (Values.contains(PetKeeper.KEYS, k)) return PetKeeper.get(key);
      if (Values.contains(TargetKeeper.KEYS, k)) return TargetKeeper.get(key);
      if (Values.contains(TdltKeeper.KEYS, k)) return TdltKeeper.get(key);
      if (Values.contains(nro.hook.item.StashTrip.KEYS, k)) return nro.hook.item.StashTrip.get(key);
      if (Values.contains(nro.hook.farm.BossHunt.KEYS, k)) return nro.hook.farm.BossHunt.get(key);
      if (Values.contains(nro.hook.core.DeadHome.KEYS, k)) return nro.hook.core.DeadHome.get(key);
      if (Values.contains(DropQueue.KEYS, k)) return DropQueue.get(key);
      if (Values.contains(BuffScheduler.KEYS, k)) return BuffScheduler.get(key);
      if (Values.contains(nro.hook.supply.PointPlan.KEYS, k)) return nro.hook.supply.PointPlan.get(key);
      if (Values.contains(AutoClose.KEYS, k)) return AutoClose.get(key);
      if (Values.contains(nro.hook.ui.ChatFilter.KEYS, k)) return nro.hook.ui.ChatFilter.get(key);
      if (Values.contains(nro.hook.ui.ModSkin.KEYS, k)) return nro.hook.ui.ModSkin.get(key);
      if (Values.contains(nro.hook.item.EquipSet.KEYS, k)) return nro.hook.item.EquipSet.get(key);
      if (Values.contains(nro.hook.item.SellGold.KEYS, k)) return nro.hook.item.SellGold.get(key);
      if (Values.contains(ModOptions.KEYS, k)) return ModOptions.get(key);
      if (nro.hook.ui.UiFlags.owns(k)) return nro.hook.ui.UiFlags.get(key);
      return ModFlags.get(key);
   }

   /** @return "ok", "need:<why>" (a game condition is missing) or "err:<why>" */
   public static String set(String key, String value) {
      String k = base(key);
      if (Values.contains(FarmEngine.KEYS, k)) return FarmEngine.set(key, value);
      if (Values.contains(nro.hook.farm.EventHunter.KEYS, k)) return nro.hook.farm.EventHunter.set(key, value);
      if (Values.contains(SkillKeeper.KEYS, k)) return SkillKeeper.set(key, value);
      if (Values.contains(BeanKeeper.KEYS, k)) return BeanKeeper.set(key, value);
      if (Values.contains(PetKeeper.KEYS, k)) return PetKeeper.set(key, value);
      if (Values.contains(TargetKeeper.KEYS, k)) return TargetKeeper.set(key, value);
      if (Values.contains(TdltKeeper.KEYS, k)) return TdltKeeper.set(key, value);
      if (Values.contains(nro.hook.item.StashTrip.KEYS, k)) return nro.hook.item.StashTrip.set(key, value);
      if (Values.contains(nro.hook.farm.BossHunt.KEYS, k)) return nro.hook.farm.BossHunt.set(key, value);
      if (Values.contains(nro.hook.core.DeadHome.KEYS, k)) return nro.hook.core.DeadHome.set(key, value);
      if (Values.contains(DropQueue.KEYS, k)) return DropQueue.set(key, value);
      if (Values.contains(BuffScheduler.KEYS, k)) return BuffScheduler.set(key, value);
      if (Values.contains(nro.hook.supply.PointPlan.KEYS, k)) return nro.hook.supply.PointPlan.set(key, value);
      if (Values.contains(AutoClose.KEYS, k)) return AutoClose.set(key, value);
      if (Values.contains(nro.hook.ui.ChatFilter.KEYS, k)) return nro.hook.ui.ChatFilter.set(key, value);
      if (Values.contains(nro.hook.ui.ModSkin.KEYS, k)) return nro.hook.ui.ModSkin.set(key, value);
      if (Values.contains(nro.hook.item.EquipSet.KEYS, k)) return nro.hook.item.EquipSet.set(key, value);
      if (Values.contains(nro.hook.item.SellGold.KEYS, k)) return nro.hook.item.SellGold.set(key, value);
      if (Values.contains(ModFlags.KEYS, k)) return ModFlags.set(key, value);
      if (Values.contains(ModOptions.KEYS, k)) return ModOptions.set(key, value);
      if (k.equals(ModFlags.LEGACY_BOSS_NOTICE)) return ModFlags.setLegacyBossNotice(value);
      if (nro.hook.ui.UiFlags.owns(k)) return nro.hook.ui.UiFlags.set(key, value);
      return "err:unknown key";
   }

   /**
    * The mod's own work that ran on its AutoThread every 100 ms (removed: packets leave from the game thread only,
    * FEATURES.md X12), kept at that pace of real time: the run speed check (speed), auto chat (atc*). akb runs every frame.
    */
   static final long MOD_MS = 100L;
   private static final Pace modPace = new Pace(MOD_MS);

   /** Per-frame work of the mod settings (game thread, in game). */
   public static void tick() {
      // who decides the zone (FEATURES.md 4.5): Tự đổi khu, Săn boss sự kiện, Đi săn boss while it hunts; Go back and
      // the others only ask
      nro.hook.core.ZoneCore.choosers(Values.on(FarmEngine.get("farmhop")),
         Values.on(nro.hook.farm.EventHunter.get("evhunt")) || nro.hook.farm.BossHunt.hunting());
      long now = System.currentTimeMillis();
      nro.hook.core.MoveCore.tick(now); // a trip leg (Auto map, Go back) goes on between its steps
      nro.hook.core.Travel.declineEvents(); // event invitations do not block the way (MOD DP 250)
      nro.hook.core.MapChange.loadTick(now); // a hanging map load: template again each 1 s, the zone again after 10
      if (modPace.due(now)) {
         int speed = speedToWrite(TaiptMod.charSpeed, Char.myCharz().cspeed);
         if (speed >= 0) {
            Char.myCharz().cspeed = speed;
         }

         if (!TaiptMod.isMeDead()) {
            AutoChat.update(now);
         }
      }

      if (!TaiptMod.isMeDead()) {
         BossAttack.tick(); // every frame: the attack goes out on the frame its gate opens (combat audit bug 12)
         nro.hook.core.PickCore.tick(now); // Auto nhặt: every frame, its packets on the shared 1 s clock (E18)
      }
   }

   /** The last speed choice seen, the last cspeed this hook wrote (-1 none) and the last value the server set. */
   private static int speedChosen;
   private static int speedWritten = -1;
   private static int serverSpeed = -1;

   /**
    * Tốc chạy (speed, FEATURES.md X4, E12): 0 leaves the server's speed (ME_LOAD_POINT) alone; 1..8 is written once,
    * and again only after the server set another value, never every frame. A cspeed other than what this hook last
    * wrote came from the server (it can land after the message count moves, so the value itself is compared). Going
    * back to 0 writes the server's last value back once.
    * @return the cspeed to write now, or -1 for none
    */
   static int speedToWrite(int chosen, int cspeed) {
      if (cspeed != speedWritten) {
         serverSpeed = cspeed;
      }

      int out = -1;
      if (chosen >= 1) {
         if (cspeed != chosen) {
            out = chosen;
         }
      } else if (speedChosen >= 1 && cspeed == speedWritten && serverSpeed >= 1) {
         out = serverSpeed;
      }

      speedChosen = chosen;
      if (out >= 0) {
         speedWritten = out;
      }

      return out;
   }

   private static String base(String key) {
      int dot = key.indexOf('.');
      return dot < 0 ? key : key.substring(0, dot);
   }

   private static String[] concat(String[][] parts) {
      int n = 0;
      for (int i = 0; i < parts.length; i++) n += parts[i].length;
      String[] out = new String[n];
      int at = 0;
      for (int i = 0; i < parts.length; i++) {
         System.arraycopy(parts[i], 0, out, at, parts[i].length);
         at += parts[i].length;
      }

      return out;
   }
}
