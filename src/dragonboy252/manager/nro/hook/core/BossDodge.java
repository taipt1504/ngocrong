package nro.hook.core;

import java.util.Hashtable;

import nro.mod.TaiptMod;
import nro.model.Char;
import nro.screen.GameScr;

/**
 * Né boss lạ (FEATURES.md 2.15 C7, P2.4; no setting): a boss that is not in bossnames ("boss tôi quan tâm") kills a
 * character that stands in one place. The farm leaves for it through Tự đổi khu's choice (ZoneHop, unlisted() is its
 * check); every other owner that stands still in a zone (akb waiting for a listed boss, Auto nhặt, Up đệ Kaioken,
 * Chống mất kết nối, Đánh quái khi đệ gọi) leaves the zone here, once per zone visit, by ZoneCore.escape (walk away
 * while the 5 s gap runs, then one -1). Not while a hunter holds the zone (evhunt, bosshunt), a trip or Go back moves
 * us, akb fights a listed boss, or we are dead or loading. Game thread only.
 */
public final class BossDodge {
   private static boolean leftHere;
   private static String boss = "";
   private static long leftAt;

   private BossDodge() {
   }

   /** Whether this boss name is in the list (";"-separated, lower case; empty entries match nothing). Pure. */
   static boolean listed(String name, String names) {
      if (name == null || names == null) return false;
      String n = name.toLowerCase();
      String[] parts = nro.util.NinjaUtil.split(names, ";");
      for (int i = 0; i < parts.length; i++) {
         String p = parts[i].trim();
         if (p.length() > 0 && n.indexOf(p) >= 0) {
            return true;
         }
      }

      return false;
   }

   /** The first boss in the zone that is not in bossnames, or null. */
   public static Char unlisted() {
      for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
         Char c = (Char)GameScr.vCharInMap.elementAt(i);
         if (nro.mod.auto.BossInfo.isBossChar(c) && !listed(c.cName, TaiptMod.bossNames)) {
            return c;
         }
      }

      return null;
   }

   /**
    * Whether to leave the zone now. Pure.
    * @param standStill an owner that stands in the zone is on (akb, Auto nhặt, Kaioken, anti-idle, pet call)
    * @param farm       Tàn sát runs: it leaves through its own zone choice
    * @param exempt     a hunter holds the zone, a trip or Go back moves us, akb fights, dead or loading
    */
   static boolean dodge(boolean standStill, boolean farm, boolean exempt, boolean leftHere, boolean boss) {
      return boss && standStill && !farm && !exempt && !leftHere;
   }

   /** From ZoneCore.tick while no zone change runs. */
   static void tick(long now) {
      boolean standStill = nro.hook.combat.BossAttack.enabled || nro.mod.auto.AutoPick.isAutoPick
         || nro.mod.auto.AutoKaioken.autoKaioken || Values.on(nro.hook.pet.PetKeeper.get("antiidle"))
         || Values.on(nro.hook.pet.PetKeeper.get("petcall"));
      if (!standStill || leftHere) {
         return;
      }

      boolean exempt = !ZoneCore.mayChoose(ZoneCore.HOP) || Body.busyAt(Body.TRIP) || Body.takenAbove(Body.TRIP)
         || GoBackTask.busy() || Body.holds("akb") || TaiptMod.isMeDead() || Char.isLoadingMap;
      Char c = unlisted();
      if (dodge(standStill, nro.hook.farm.FarmEngine.running(), exempt, leftHere, c != null)) {
         leftHere = true;
         boss = c.cName;
         leftAt = now;
         ZoneCore.escape(c.cx);
      }
   }

   /** MAP_READY: a new zone, one more leave allowed. */
   static void newZone() {
      leftHere = false;
   }

   static void report(Hashtable h) {
      if (boss.length() > 0) {
         h.put("zone.dodged", boss);
         h.put("zone.dodgedat", String.valueOf(leftAt));
      }
   }
}
