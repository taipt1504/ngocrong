package nro.hook.core;

import nro.map.TileMap;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * Zone changes the way a player makes them (docs/control-manager/features/movement.md 0.6): open the zone list,
 * pick, send one request, wait for the map to reload; at least 10 s between requests (servers refuse faster ones),
 * give up after 6 tries or 120 s. A given zone that refused us twice is given up at once and reported
 * (takeFailedZone): Đảo Balê, Vũ trụ 15, zone 0 took 38 requests over 4 minutes without one landing (s105), while the
 * farm stood still waiting for it. Game thread only.
 */
public final class ZoneKeeper {
   private static final long GAP_MS = 10000L;
   private static final long LIST_WAIT_MS = 3000L;
   private static final long MOVE_WAIT_MS = 8000L;
   private static final long GIVE_UP_MS = 120000L;
   private static final int MAX_TRIES = 6;
   /** Only move when the emptiest zone has at least this many fewer players than ours. */
   private static final int MIN_GAIN = 2;

   /** -1 idle, -2 least crowded, ESCAPE, else a zone id. */
   private static int target = -1;
   private static final int ESCAPE = -3;
   private static int mapAtStart = -1;
   private static int zoneAtStart = -1;
   private static int tries;
   private static long startedAt;
   private static long listAskedAt;
   private static int[] listSeen;
   private static long lastRequestAt = -GAP_MS;
   private static int requestedZone = -1;
   private static String state = "";
   /** A zone asked for by id that refused us, for the caller to avoid; -1 when none. */
   private static int failedZone = -1;
   /** Requests a given zone may refuse before it is given up. */
   private static final int TARGET_TRIES = 2;

   private ZoneKeeper() {
   }

   public static void leastCrowded() {
      start(-2);
   }

   public static void join(int zoneId) {
      start(zoneId);
   }

   /**
    * Leave this zone now, as the stock auto-play does when hit (Controller: requestChangeZone(-1), the server picks
    * the zone), without opening the list first. Still never within GAP_MS of the previous request.
    */
   public static void escape() {
      start(ESCAPE);
   }

   private static void start(int t) {
      target = t;
      mapAtStart = TileMap.mapID;
      zoneAtStart = TileMap.zoneID;
      tries = 0;
      startedAt = System.currentTimeMillis();
      listAskedAt = 0L;
      listSeen = GameScr.gI().zones;
      requestedZone = -1;
      state = "list";
   }

   /** The zone that last refused us (then forgotten), or -1. */
   public static int takeFailedZone() {
      int z = failedZone;
      failedZone = -1;
      return z;
   }

   public static boolean busy() {
      return target != -1;
   }

   public static String state() {
      return state;
   }

   public static void tick() {
      if (target == -1) {
         return;
      }

      long now = System.currentTimeMillis();
      if (TileMap.mapID != mapAtStart) {
         finish("map đổi");
         return;
      }

      if (target == ESCAPE) {
         escapeStep(now);
         return;
      }

      if (requestedZone >= 0) {
         if (TileMap.zoneID == requestedZone) {
            finish("ok:" + requestedZone);
            return;
         }

         if (now - lastRequestAt < MOVE_WAIT_MS) {
            return;
         }

         if (target >= 0 && tries >= TARGET_TRIES) {
            failedZone = target;
            finish("need:khu " + target + " không vào được");
            return;
         }

         requestedZone = -1; // refused (full, cooldown): list again and retry after the gap
         listSeen = GameScr.gI().zones;
         listAskedAt = 0L;
      }

      if (tries >= MAX_TRIES || now - startedAt > GIVE_UP_MS) {
         finish("need:không vào được khu");
         return;
      }

      GameScr g = GameScr.gI();
      if (g.zones == null || g.zones == listSeen) {
         if (listAskedAt == 0L || now - listAskedAt > LIST_WAIT_MS) {
            Service.gI().openUIZone();
            listAskedAt = now;
            state = "list";
         }

         return;
      }

      int z = choose(g);
      if (z < 0) {
         finish(target == -2 ? "ok:ở lại" : "need:khu đầy");
         return;
      }

      if (now - lastRequestAt < GAP_MS) {
         state = "wait:" + ((GAP_MS - (now - lastRequestAt)) / 1000L + 1L);
         return;
      }

      Service.gI().requestChangeZone(z);
      lastRequestAt = now;
      requestedZone = z;
      tries++;
      state = "request:" + z;
   }

   private static void escapeStep(long now) {
      if (TileMap.zoneID != zoneAtStart) {
         finish("ok:" + TileMap.zoneID);
      } else if (requestedZone == ESCAPE && now - lastRequestAt < MOVE_WAIT_MS) {
         state = "request:-1";
      } else if (tries >= MAX_TRIES || now - startedAt > GIVE_UP_MS) {
         finish("need:không rời được khu");
      } else if (now - lastRequestAt < GAP_MS) {
         state = "wait:" + ((GAP_MS - (now - lastRequestAt)) / 1000L + 1L);
      } else {
         Service.gI().requestChangeZone(-1);
         lastRequestAt = now;
         requestedZone = ESCAPE;
         tries++;
         state = "request:-1";
      }
   }

   /** @return the zone to request, or -1 when there is none worth moving to */
   private static int choose(GameScr g) {
      int here = -1;
      int best = -1;
      for (int i = 0; i < g.zones.length; i++) {
         if (g.zones[i] == TileMap.zoneID) {
            here = i;
         }

         boolean full = g.numPlayer[i] >= g.maxPlayer[i];
         if (target >= 0) {
            if (g.zones[i] == target) {
               return full || target == TileMap.zoneID ? -1 : target;
            }
         } else if (!full && g.zones[i] != TileMap.zoneID && (best < 0 || g.numPlayer[i] < g.numPlayer[best])) {
            best = i;
         }
      }

      if (target >= 0 || best < 0) {
         return -1;
      }

      return here >= 0 && g.numPlayer[here] - g.numPlayer[best] < MIN_GAIN ? -1 : g.zones[best];
   }

   private static void finish(String result) {
      target = -1;
      requestedZone = -1;
      state = result;
   }
}
