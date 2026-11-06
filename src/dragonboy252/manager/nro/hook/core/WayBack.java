package nro.hook.core;

import nro.map.TileMap;
import nro.model.Char;

/**
 * The way back to a spot (audit 2026-11-07 R3: Go back and the trips walked it with two copies): the map (Travel),
 * the zone (asked once through ZoneCore, the caller says whether to), then the spot (MoveCore). One instance per
 * owner. Game thread only.
 */
public final class WayBack {
   public static final int IDLE = 0;
   public static final int TO_MAP = 1;
   public static final int TO_ZONE = 2;
   public static final int TO_SPOT = 3;

   public int map = -1;
   public int zone = -1;
   public int x;
   public int y;
   public int step = IDLE;
   private boolean zoneAsked;

   /** Starts the way back to this map, zone (-1 any) and spot. */
   public void start(int toMap, int toZone, int toX, int toY) {
      map = toMap;
      zone = toZone;
      x = toX;
      y = toY;
      zoneAsked = false;
      MoveCore.reset();
      step = TO_MAP;
   }

   /** Stops where it is (Travel and the walk let go). */
   public void stop() {
      if (step == TO_MAP) {
         Travel.stop();
      }

      MoveCore.reset();
      step = IDLE;
   }

   public boolean running() {
      return step != IDLE;
   }

   /**
    * One frame of the way back.
    * @param askZone whether to ask for the zone now (not there, and no feature keeps its own zone)
    * @param wantSpot whether to walk to the spot once in the map and zone
    * @return "go" while under way, "ok" once there (or as far as it gets), "need:..." when the map cannot be reached
    */
   public String tick(Char me, long now, boolean askZone, boolean wantSpot) {
      if (step == TO_MAP) {
         String r = Travel.to(map);
         if (r.equals("ok")) {
            step = TO_ZONE;
         } else if (!r.equals("go")) {
            step = IDLE;
            Travel.stop();
            return r;
         }

         return "go";
      }

      if (step == TO_ZONE) {
         if (!askZone || zoneAsked && !ZoneCore.busy()) {
            if (zoneAsked) ZoneCore.takeFailedZone(zone); // our zone's refusal, not a hunter's or Tự đổi khu's
            step = TO_SPOT; // there, a chooser keeps its zone, or the zone would not take us: the spot in this one
         } else if (!zoneAsked && !ZoneCore.busy()) {
            zoneAsked = true;
            ZoneCore.join(zone, ZoneCore.ASK); // one request ≥ 5 s after any zone change
         }

         return "go";
      }

      if (step == TO_SPOT) {
         if (TileMap.mapID != map || !wantSpot || MoveCore.go(x, y, 24, now) != MoveCore.MOVING) {
            MoveCore.reset(); // there, or no way there: it stands where it got to
            step = IDLE;
            return "ok";
         }

         return "go";
      }

      return "ok";
   }

   /** Asked for the zone and waiting for it (the callers' state text). */
   public boolean askingZone() {
      return step == TO_ZONE && zoneAsked;
   }
}
