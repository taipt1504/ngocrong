package nro.hook.combat;

import nro.hook.core.TripLock;
import nro.hook.core.Values;
import nro.hook.farm.FarmEngine;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.IMapObject;
import nro.screen.GameScr;

/**
 * Tự đánh (ak, features/combat-boss.md F18): keeps the stock sticky auto-fire (GameScr.auto, the double-tap) armed on
 * the target the player has selected, never with raw attack packets like the mod's AutoAttack. It never touches
 * another feature's locked target (KeepTarget, FEATURES.md X3). Game thread only.
 */
public final class TargetKeeper {
   private static final long REARM_MS = 1000L;

   private static boolean autoFire;
   private static long lastArm;

   private TargetKeeper() {
   }

   public static void tick() {
      if (!autoFire) {
         return;
      }

      if (FarmEngine.running() || nro.hook.farm.EventHunter.running() || TripLock.busy() || TaiptMod.isMeDead() || Char.isLoadingMap
         || GameScr.gI().mobCapcha != null) {
         return; // the farm engine or a trip owns the attack
      }

      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      IMapObject focus = me.charFocus != null ? (IMapObject)me.charFocus : me.mobFocus;
      if (focus != null && GameScr.gI().auto <= 0 && now - lastArm >= REARM_MS) {
         GameScr.gI().doDoubleClickToObj(focus);
         lastArm = now;
      }
   }

   /** Locking a target by name was removed (enhance-plan.md); bosses are locked by "Boss cần auto đánh". */
   public static final String[] KEYS = {"ak"};

   public static String get(String key) {
      return Values.bool(autoFire);
   }

   public static String set(String key, String value) {
      autoFire = Values.on(value);
      return "ok";
   }
}
