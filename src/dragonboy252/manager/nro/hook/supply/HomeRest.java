package nro.hook.supply;

import java.util.Hashtable;

import nro.hook.core.Body;
import nro.hook.core.GoBackTask;
import nro.hook.core.MoveCore;
import nro.hook.core.Travel;
import nro.hook.core.ZoneCore;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;

/**
 * Về nhà hồi phục (FEATURES.md 2.6 and 2.15, C1; no setting, principle 2): while an attack owner (Tàn sát, akb, the
 * event hunter) wants the body and the master's HP or KI is at or under eatpct with no bean the bean keeper would eat
 * (the bag at or under beanreserve) and no clan request of ours still open, the character goes home as a trip
 * (Travel: the capsule when the Phương tiện card allows it, else the way there), lets HomeHeal eat the chicken, then
 * goes back to the map, the zone (unless a feature picks the zone itself, ZoneCore) and the spot it left. At most once per 10 min; a trip that came back still without
 * beans makes the next times a report only, until beans are there again. Ends at once (the trip stopped, the body
 * released) when eatbean goes off (Dừng tất cả turns it off too) or the character dies (the stock way home and Go back
 * take over); stays at home when no attack owner wants the body any more by the end of the stay. Game thread only.
 */
public final class HomeRest {
   static final String WHO = "homerest";
   static final long EVERY_MS = 600000L;
   /** At home with nothing healing us (no chicken, HomeHeal idle), the stay ends this long after arriving. */
   static final long STAY_MS = 15000L;

   static final int NONE = 0;
   static final int GO = 1;
   static final int REPORT = 2;

   static final int IDLE = 0;
   static final int TO_HOME = 1;
   static final int STAY = 2;
   static final int TO_MAP = 3;
   static final int TO_ZONE = 4;
   static final int TO_SPOT = 5;

   static int step = IDLE;
   private static int fromMap = -1;
   private static int fromZone = -1;
   private static int fromX;
   private static int fromY;
   private static long stepAt;
   private static boolean zoneAsked;
   static long lastTripAt = -EVERY_MS;
   /** A trip was made while out of beans and none came since: the next times only report. */
   static boolean triedEmpty;
   private static String state = "";

   private HomeRest() {
   }

   /**
    * Whether to go home now, only tell the manager, or nothing. Pure.
    * @param fighting an attack owner wants the body
    * @param low      the master's HP or KI at or under eatpct
    * @param noBeans  no bean the bean keeper would eat (the bag at or under beanreserve)
    * @param askOpen  our clan bean request is open and may still be given
    * @param here     at home, dead, loading a map, or a trip already holds the body
    */
   static int decide(boolean eat, boolean fighting, boolean low, boolean noBeans, boolean askOpen, boolean here,
      long sinceLast, boolean triedEmpty) {
      if (!eat || !fighting || !low || !noBeans || askOpen || here) {
         return NONE;
      }

      if (triedEmpty) {
         return REPORT;
      }

      return sinceLast >= EVERY_MS ? GO : NONE;
   }

   /** Whether the trip must end now: eatbean off (Dừng tất cả included) or dead. Pure. */
   static boolean abort(boolean eat, boolean dead) {
      return !eat || dead;
   }

   /** At home: whether the stay is over (healed, or nothing heals us after STAY_MS). Pure. */
   static boolean stayOver(boolean full, long stayed, boolean homeHealBusy, boolean harvesting) {
      return full || stayed >= STAY_MS && !homeHealBusy && !harvesting;
   }

   /** Staying at home now (the bean keeper may harvest meanwhile). */
   public static boolean staying() {
      return step == STAY;
   }

   /** From BeanKeeper.tick every frame in game. */
   static void tick(boolean eat, int masterPct, boolean noBeans, boolean askOpen) {
      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      boolean fighting = Body.attackOwnerAbove(Body.AK);
      if (!noBeans) {
         triedEmpty = false;
      }

      if (step != IDLE) {
         if (abort(eat, TaiptMod.isMeDead())) {
            finish(step == TO_HOME || step == TO_MAP ? "dừng" : state);
         } else {
            tripStep(me, now, fighting);
         }

         return;
      }

      boolean low = BeanKeeper.low(me.cHP, me.cHPFull, masterPct) || BeanKeeper.low(me.cMP, me.cMPFull, masterPct);
      // a running Go back gives way and goes on after this trip (GoBackTask.takeTrip)
      boolean here = TileMap.mapID == home(me) || TaiptMod.isMeDead() || Char.isLoadingMap || !GoBackTask.tripFree()
         || Body.busyAt(Body.HOME);
      int d = decide(eat, fighting, low, noBeans, askOpen, here, now - lastTripAt, triedEmpty);
      if (d == REPORT) {
         state = "need:hết đậu, HP/KI thấp (đã về nhà một lần)";
      } else if (d == GO && GoBackTask.takeTrip(WHO)) {
         fromMap = TileMap.mapID;
         fromZone = TileMap.zoneID;
         fromX = me.cx;
         fromY = me.cy;
         lastTripAt = now;
         triedEmpty = true;
         zoneAsked = false;
         to(TO_HOME, now);
      }
   }

   private static void tripStep(Char me, long now, boolean fighting) {
      if (step == TO_HOME || step == TO_MAP) {
         String r = Travel.to(step == TO_HOME ? home(me) : fromMap);
         if (r.equals("ok")) {
            to(step == TO_HOME ? STAY : TO_ZONE, now);
         } else if (!r.equals("go")) {
            finish(r);
         }
      } else if (step == STAY) {
         boolean full = me.cHP >= me.cHPFull && me.cMP >= me.cMPFull;
         if (stayOver(full, now - stepAt, Body.busyAt(Body.HOME), BeanKeeper.harvesting())) {
            if (fighting) {
               to(TO_MAP, now);
            } else {
               finish("ok"); // nothing to go back for
            }
         }
      } else if (step == TO_ZONE) {
         if (TileMap.zoneID == fromZone || zoneAsked && !ZoneCore.busy()) {
            if (zoneAsked) ZoneCore.takeFailedZone(fromZone); // our zone's refusal, not one for a hunter or Tự đổi khu
            to(TO_SPOT, now); // there, or the zone would not take us: the spot in this one
         } else if (!zoneAsked && !ZoneCore.busy()) {
            zoneAsked = true; // a feature that picks the zone itself (Tự đổi khu, a hunter) keeps this one: only asks
            ZoneCore.join(fromZone, ZoneCore.ASK);
         }
      } else if (step == TO_SPOT) {
         if (TileMap.mapID != fromMap || MoveCore.go(fromX, fromY, 24, now) != MoveCore.MOVING) {
            MoveCore.reset();
            finish("ok");
         }
      }
   }

   private static void to(int s, long now) {
      step = s;
      stepAt = now;
      state = s == TO_HOME ? "hết đậu: về nhà hồi phục" : s == STAY ? "ở nhà hồi phục" : "hồi phục xong: quay lại";
   }

   private static void finish(String r) {
      if (step == TO_HOME || step == TO_MAP) {
         Travel.stop();
      }

      step = IDLE;
      Body.release(WHO);
      GoBackTask.unhold(WHO); // Go back goes on, also from home after a rest with nothing to fight
      state = r.equals("ok") ? "" : r;
   }

   private static int home(Char me) {
      return me.cgender + 21;
   }

   static void report(Hashtable h) {
      if (state.length() > 0) {
         h.put("buff.homerest", state);
      }
   }
}
