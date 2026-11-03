package nro.hook.core;

import java.util.Enumeration;
import java.util.Hashtable;

import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.net.Service;

/**
 * Go back (key gb: 0 off, 1 map + zone, 2 map + zone + spot; FEATURES.md 2.1, P1.7, X9): the one way back to where the
 * character stood, for the three cases: died and went home, taken to another map, logged in again after a drop (the
 * manager sends the map, zone and spot it saved: "goto map zone x,y", resume). It replaces the mod's GoBack and XMap
 * and the manager's walkBack/zoneBack.
 * - The spot (map, zone, x, y) follows the character while it is in the saved map and nothing is going back. A trip
 *   that brings us back itself (Về nhà hồi phục, Cất đồ khi đầy túi, Đi săn boss: hold/takeTrip) goes before Go back:
 *   a running way back gives the body up and the spot is kept, untouched while that trip runs; once it ends Go back
 *   goes on (at once when it was under way, else after OUT_MS out of the saved map, or the spot follows us again when
 *   that trip brought us back). Any other trip (Đi tới map, Auto map, the stash command, the event hunter's trips)
 *   forgets the spot, which starts over where that trip ends; an explicit goto cancels Go back. Logging out forgets
 *   it too (the manager feeds the spot after a drop).
 * - Dead: once the server shows us dead (statusMe 14), one -15 (the dead menu's free "Về nhà"), again only after
 *   TOWN_RETRY_MS still dead; none while the event hunter runs (it sends its own).
 * - Back: a trip (Body TRIP "goback") through Travel (the capsule when Phương tiện allows it; it waits while HomeHeal
 *   eats the chicken at home), then the zone through ZoneCore as an asker (a feature that picks the zone itself,
 *   Tự đổi khu or a hunter, keeps its own; the manager leaves the zone out while Rà boss is on), then with gb 2 the spot
 *   by MoveCore. A failed trip forgets the spot (no retry loop).
 * Game thread only.
 */
public final class GoBackTask {
   static final String WHO = "goback";
   /** Out of the saved map this long (not by a trip of ours) before going back. */
   static final long OUT_MS = 5000L;
   static final long TOWN_RETRY_MS = 30000L;
   /** A hold never outlives this (a holder that failed to let go): Đi săn boss ends at 10 minutes. */
   static final long HOLD_MAX_MS = 900000L;

   static final int IDLE = 0;
   static final int TO_MAP = 1;
   static final int TO_ZONE = 2;
   static final int TO_SPOT = 3;

   /** tick's choice while idle. */
   static final int STAY = 0;
   static final int FORGET = 1;
   static final int SAVE = 2;
   static final int START = 3;

   private static int mode;
   static int map = -1;
   static int zone = -1;
   static int x = -1;
   static int y = -1;
   static int step = IDLE;
   /** A return asked for at once (resume after a login). */
   private static boolean wanted;
   private static long outSince = -1L;
   private static boolean zoneAsked;
   private static long townAskedAt = -TOWN_RETRY_MS;
   private static boolean deadSeen;
   private static String state = "";
   /** Who holds Go back (a trip that brings us back itself) -> since when (Long, ms). */
   private static final Hashtable holders = new Hashtable();

   private GoBackTask() {
   }

   /** gb from the manager: 0 off (forgets the spot), 1 map + zone, 2 also the spot. */
   public static void set(int gb) {
      mode = gb < 0 ? 0 : Math.min(gb, 2);
      if (mode == 0) {
         cancel();
      }
   }

   public static int mode() {
      return mode;
   }

   /** A spot is saved (BossHunt does not overwrite one Go back kept through its hunt). */
   public static boolean hasSpot() {
      return map >= 0;
   }

   /** A return is asked for at once (a resume, or a way back that gave way to a trip and goes on). */
   static boolean wanted() {
      return wanted;
   }

   /** From the manager after a login that followed a drop: go back to this map, zone (-1 any) and spot (x -1 none). */
   public static void resume(int toMap, int toZone, int toX, int toY) {
      map = toMap;
      zone = toZone;
      x = toX;
      y = toY;
      wanted = toMap >= 0;
      state = "";
   }

   /** Out of the game (server list, login, character choice): the spot is the manager's to feed again. */
   public static void offline() {
      if (step != IDLE || map >= 0 || wanted || !holders.isEmpty()) {
         cancel();
      }
   }

   /** Dừng tất cả, an explicit goto, gb 0, or out of the game: the way back ends here and the spot is forgotten. */
   public static void cancel() {
      stop();
      forget();
      holders.clear();
   }

   /** Whether TRIP is free for a trip that brings us back itself: nobody holds it, or only Go back (it gives way). */
   public static boolean tripFree() {
      return !Body.busyAt(Body.TRIP) || Body.ownerAt(Body.TRIP).equals(WHO);
   }

   /**
    * A trip that brings us back itself starts (Đi săn boss for its whole hunt, also while it scans zones off TRIP):
    * a running way back stops and goes on once every holder let go; the spot is kept and left alone meanwhile.
    */
   public static void hold(String who) {
      if (step != IDLE) {
         stop();
         wanted = map >= 0; // under way: on again at once after the hold
      }

      if (!holders.containsKey(who)) {
         holders.put(who, new Long(System.currentTimeMillis()));
      }
   }

   /** The holder's trip ended (done, failed or stopped). */
   public static void unhold(String who) {
      holders.remove(who);
   }

   /**
    * hold, then the TRIP claim (Về nhà hồi phục, Cất đồ khi đầy túi); a refused claim lets go again.
    * @return whether who holds TRIP now
    */
   public static boolean takeTrip(String who) {
      if (!tripFree()) {
         return false;
      }

      hold(who);
      if (!Body.claim(who, Body.TRIP)) {
         unhold(who);
         return false;
      }

      return true;
   }

   /** Whether a holder still holds; one older than HOLD_MAX_MS is dropped. */
   static boolean held(long now) {
      for (Enumeration e = holders.keys(); e.hasMoreElements();) {
         Object who = e.nextElement();
         if (now - ((Long)holders.get(who)).longValue() > HOLD_MAX_MS) {
            holders.remove(who);
         }
      }

      return !holders.isEmpty();
   }

   /** Going back now (a trip, a zone or the spot under way). */
   public static boolean busy() {
      return step != IDLE;
   }

   /** The way back ends here (the spot is kept). */
   public static void stop() {
      if (step == TO_MAP) {
         Travel.stop();
      }

      if (step == TO_SPOT) {
         MoveCore.reset();
      }

      if (step != IDLE) {
         Body.release(WHO);
      }

      step = IDLE;
   }

   private static void forget() {
      map = -1;
      zone = -1;
      x = -1;
      y = -1;
      wanted = false;
      outSince = -1L;
   }

   /**
    * While not going back: what to do with the spot. Pure.
    * @param held      a trip that brings us back itself runs (hold): the spot waits for it, untouched
    * @param otherTrip a trip of someone else holds the body (it moves us on purpose)
    * @param hasSpot   a spot is saved
    * @param inMap     we are in the saved map
    * @param outLong   out of the saved map for OUT_MS
    * @param wantedNow a return was asked for (resume)
    */
   static int idle(int mode, boolean held, boolean otherTrip, boolean hasSpot, boolean inMap, boolean outLong,
      boolean wantedNow) {
      if (mode == 0 || held) return STAY;
      if (otherTrip) return FORGET;
      if (wantedNow) return START;
      if (!hasSpot || inMap) return SAVE;
      return outLong ? START : STAY;
   }

   /** Dead: whether to send the one -15 now. Pure. */
   static boolean askTown(boolean serverDead, boolean hunterOn, long sinceAsked) {
      return serverDead && !hunterOn && sinceAsked >= TOWN_RETRY_MS;
   }

   /** In the map: whether to ask for the saved zone (one asker's join; a zone chooser keeps its own). Pure. */
   static boolean zoneWanted(int here, int saved, boolean mayChoose) {
      return saved >= 0 && here != saved && mayChoose;
   }

   /** In the zone: whether to walk to the saved spot (gb 2, more than 24 px off). Pure. */
   static boolean spotWanted(int mode, int sx, int sy, int cx, int cy) {
      return mode == 2 && sx >= 0 && (Math.abs(cx - sx) > 24 || Math.abs(cy - sy) > 24);
   }

   public static void tick() {
      if (mode == 0) {
         return;
      }

      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      if (TaiptMod.isMeDead()) {
         stop(); // the trip ends; the way back starts again once home and alive
         if (map < 0) {
            save(me); // died before a spot was saved: where we died
         }

         if (!deadSeen) {
            deadSeen = true;
            townAskedAt = -TOWN_RETRY_MS;
         }

         if (askTown(me.statusMe == 14, Values.on(nro.hook.farm.EventHunter.get("evhunt")), now - townAskedAt)) {
            Service.gI().returnTownFromDead(); // the dead menu's free "Về nhà"; never the gem revive
            townAskedAt = now;
         }

         state = "chết: về nhà";
         return;
      }

      deadSeen = false;
      if (Char.isLoadingMap) {
         return;
      }

      if (step == IDLE) {
         boolean otherTrip = Body.busyAt(Body.TRIP) && !Body.holds(WHO);
         boolean inMap = TileMap.mapID == map;
         if (map >= 0 && !inMap && outSince < 0L) {
            outSince = now;
         } else if (inMap) {
            outSince = -1L;
         }

         int a = idle(mode, held(now), otherTrip, map >= 0, inMap, outSince >= 0L && now - outSince >= OUT_MS, wanted);
         if (a == FORGET) {
            forget();
         } else if (a == SAVE) {
            save(me);
         } else if (a == START && Body.claim(WHO, Body.TRIP)) {
            wanted = false;
            outSince = -1L;
            zoneAsked = false;
            MoveCore.reset();
            step = TO_MAP;
            state = "quay lại map " + map;
         }

         if (step == IDLE) {
            return;
         }
      }

      if (step == TO_MAP) {
         String r = Travel.to(map);
         if (r.equals("ok")) {
            step = TO_ZONE;
         } else if (!r.equals("go")) {
            finish(r);
            forget(); // no retry loop: the spot starts over where we are
         }

         return;
      }

      if (step == TO_ZONE) {
         boolean ask = zoneWanted(TileMap.zoneID, zone, ZoneCore.mayChoose(ZoneCore.ASK));
         if (!ask || zoneAsked && !ZoneCore.busy()) {
            if (zoneAsked) ZoneCore.takeFailedZone(zone); // our zone's refusal, not one for a hunter or Tự đổi khu
            step = TO_SPOT; // there, a chooser keeps its zone, or the zone would not take us: the spot in this one
         } else if (!zoneAsked && !ZoneCore.busy()) {
            zoneAsked = true;
            ZoneCore.join(zone, ZoneCore.ASK); // one request ≥ 5 s after any zone change, ≤ 6 tries or 120 s
            state = "quay lại khu " + zone;
         }

         return;
      }

      if (!spotWanted(mode, x, y, me.cx, me.cy) || MoveCore.go(x, y, 24, now) != MoveCore.MOVING) {
         MoveCore.reset(); // there, or no way there: it stands where it got to
         finish("ok");
      } else {
         state = "quay lại chỗ " + x + "," + y;
      }
   }

   private static void save(Char me) {
      map = TileMap.mapID;
      zone = TileMap.zoneID;
      x = me.cx;
      y = me.cy;
   }

   private static void finish(String r) {
      if (step == TO_MAP) {
         Travel.stop();
      }

      step = IDLE;
      Body.release(WHO);
      state = r.equals("ok") ? "" : r;
   }

   public static void report(Hashtable h) {
      if (mode != 0 && state.length() > 0) {
         h.put("goback", state);
      }
   }
}
