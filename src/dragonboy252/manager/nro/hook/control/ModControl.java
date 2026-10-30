package nro.hook.control;

import nro.hook.combat.Reviver;
import nro.hook.combat.TargetKeeper;
import nro.hook.core.Values;
import nro.hook.farm.FarmEngine;
import nro.hook.item.BuffScheduler;
import nro.hook.item.DropQueue;
import nro.hook.item.SellTrip;
import nro.hook.pet.PetKeeper;
import nro.hook.supply.BeanKeeper;
import nro.hook.supply.TdltKeeper;

/**
 * Reads and sets features for the Control Manager by key (catalog: docs/control-manager/MODS.md section 5): routes
 * each key to the domain that owns it. Every set is idempotent. Game thread only, and only in game.
 * Booleans are "1"/"0"; a buff key may carry ".buf" (its buffer in seconds).
 */
public final class ModControl {
   /** Every key the hook implements, reported to the manager as "modKeys". */
   public static final String[] KEYS = concat(new String[][] {
      FarmEngine.KEYS, Reviver.KEYS, BeanKeeper.KEYS, PetKeeper.KEYS, TargetKeeper.KEYS, TdltKeeper.KEYS,
      SellTrip.KEYS, DropQueue.KEYS, BuffScheduler.KEYS, ModFlags.KEYS, ModOptions.KEYS});

   private ModControl() {
   }

   public static boolean known(String key) {
      return Values.contains(KEYS, base(key));
   }

   /** Current value as text, the same form set() takes. */
   public static String get(String key) {
      String k = base(key);
      if (Values.contains(FarmEngine.KEYS, k)) return FarmEngine.get(key);
      if (Values.contains(Reviver.KEYS, k)) return Reviver.get(key);
      if (Values.contains(BeanKeeper.KEYS, k)) return BeanKeeper.get(key);
      if (Values.contains(PetKeeper.KEYS, k)) return PetKeeper.get(key);
      if (Values.contains(TargetKeeper.KEYS, k)) return TargetKeeper.get(key);
      if (Values.contains(TdltKeeper.KEYS, k)) return TdltKeeper.get(key);
      if (Values.contains(SellTrip.KEYS, k)) return SellTrip.get(key);
      if (Values.contains(DropQueue.KEYS, k)) return DropQueue.get(key);
      if (Values.contains(BuffScheduler.KEYS, k)) return BuffScheduler.get(key);
      if (Values.contains(ModOptions.KEYS, k)) return ModOptions.get(key);
      return ModFlags.get(key);
   }

   /** @return "ok", "need:<why>" (a game condition is missing) or "err:<why>" */
   public static String set(String key, String value) {
      String k = base(key);
      if (Values.contains(FarmEngine.KEYS, k)) return FarmEngine.set(key, value);
      if (Values.contains(Reviver.KEYS, k)) return Reviver.set(key, value);
      if (Values.contains(BeanKeeper.KEYS, k)) return BeanKeeper.set(key, value);
      if (Values.contains(PetKeeper.KEYS, k)) return PetKeeper.set(key, value);
      if (Values.contains(TargetKeeper.KEYS, k)) return TargetKeeper.set(key, value);
      if (Values.contains(TdltKeeper.KEYS, k)) return TdltKeeper.set(key, value);
      if (Values.contains(SellTrip.KEYS, k)) return SellTrip.set(key, value);
      if (Values.contains(DropQueue.KEYS, k)) return DropQueue.set(key, value);
      if (Values.contains(BuffScheduler.KEYS, k)) return BuffScheduler.set(key, value);
      if (Values.contains(ModFlags.KEYS, k)) return ModFlags.set(key, value);
      if (Values.contains(ModOptions.KEYS, k)) return ModOptions.set(key, value);
      return "err:unknown key";
   }

   /** Per-frame work of the mod settings (game thread, in game). */
   public static void tick() {
      ModOptions.tick();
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
