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
 * take over); stays at home when no attack owner wants the body any more by the end of the stay.
 * With eatbean off under TDLT, the stock bean rule CombatCore keeps for an attack owner (20 %, every bean) stands in
 * for eatbean's: out of beans at 20 % the character goes home the same way (run V1 of bench-2026-11-02.md: 8 beans
 * gone in 3 min, then 15 of 38 min with HP held at 1-1581 among the mobs, 89 attack packets a minute and 1-2 % of them
 * landed); that trip ends when the owner stops (Dừng tất cả turns it off) instead of eatbean. Game thread only.
 */
public final class HomeRest {
   static final String WHO = "homerest";
   static final long EVERY_MS = 600000L;
   /** At home with nothing healing us (no chicken, HomeHeal idle), the stay ends this long after arriving. */
   static final long STAY_MS = 15000L;

   /** The stock TDLT auto-play's bean threshold (GameScr.update), CombatCore.stockBean's. */
   static final int STOCK_PCT = 20;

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

   /**
    * Whether a bean rule is in force for this: eatbean on, or (stock: eatbean off, TDLT on) the stock rule while an
    * attack owner fights (its claim stays during the trip, so a running trip stays active). Pure.
    */
   static boolean active(boolean eat, boolean stock, boolean fighting) {
      return eat || stock && fighting;
   }

   /** The HP/KI percentage that counts as low: eatpct with eatbean on, the stock 20 % otherwise. Pure. */
   static int pct(boolean eat, int masterPct) {
      return eat ? masterPct : STOCK_PCT;
   }

   /** Out of beans: at or under beanreserve with eatbean on, an empty bag under the stock rule (it eats every one). Pure. */
   static boolean noBeans(boolean eat, int bag, int reserve) {
      return eat ? bag <= reserve : bag == 0;
   }

   /** Whether the trip must end now: no bean rule in force any more (Dừng tất cả included) or dead. Pure. */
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

   /** From BeanKeeper.tick every frame in game. stock: eatbean off and TDLT on (the stock bean rule). */
   static void tick(boolean eat, boolean stock, int masterPct, boolean noBeans, boolean askOpen) {
      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      boolean fighting = Body.attackOwnerAbove(Body.AK);
      boolean on = active(eat, stock, fighting);
      if (!noBeans) {
         triedEmpty = false;
      }

      if (step != IDLE) {
         if (abort(on, TaiptMod.isMeDead())) {
            finish(step == TO_HOME || step == TO_MAP ? "dừng" : state);
         } else {
            tripStep(me, now, fighting);
         }

         return;
      }

      boolean low = BeanKeeper.low(me.cHP, me.cHPFull, masterPct) || BeanKeeper.low(me.cMP, me.cMPFull, masterPct);
      // a running Go back gives way and goes on after this trip (GoBackTask.takeTrip), the low-HP guard too (Recover)
      boolean here = TileMap.mapID == home(me) || TaiptMod.isMeDead() || Char.isLoadingMap
         || !GoBackTask.tripFree() && !Recover.on() || Body.busyAt(Body.HOME);
      int d = decide(on, fighting, low, noBeans, askOpen, here, now - lastTripAt, triedEmpty);
      if (d == REPORT) {
         state = "need:hết đậu, HP/KI thấp (đã về nhà một lần)";
      } else if (d == GO && stopRecover() && GoBackTask.takeTrip(WHO)) {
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

   /** Going home ends the low-HP guard's wait first (its trip claim). Always true. */
   private static boolean stopRecover() {
      Recover.stop();
      return true;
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
