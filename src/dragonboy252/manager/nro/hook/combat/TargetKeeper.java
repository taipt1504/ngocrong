package nro.hook.combat;

import nro.hook.core.Body;
import nro.hook.core.Values;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.IMapObject;
import nro.screen.GameScr;

/**
 * Tự đánh (ak, features/combat-boss.md F18): keeps the stock sticky auto-fire (GameScr.auto, the double-tap) armed on
 * the target the player has selected, through CombatCore.arm (STOCK mode, never raw attack packets). It never touches
 * another feature's locked target (KeepTarget, FEATURES.md X3). Game thread only.
 */
public final class TargetKeeper {
   private static boolean autoFire;

   private TargetKeeper() {
   }

   public static void tick() {
      if (!autoFire) {
         return;
      }

      if (Body.attackOwnerAbove(Body.AK) || Body.busyAt(Body.TRIP) || TaiptMod.isMeDead() || Char.isLoadingMap
         || GameScr.gI().mobCapcha != null) {
         return; // the farm engine or a trip owns the attack
      }

      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      IMapObject focus = me.charFocus != null ? (IMapObject)me.charFocus : me.mobFocus;
      if (focus != null) {
         CombatCore.arm(Body.AK, focus, true, now); // while the stock fire is not armed, once a second at most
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
