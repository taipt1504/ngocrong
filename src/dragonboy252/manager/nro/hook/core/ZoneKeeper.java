package nro.hook.core;

import nro.map.MovePoint;
import nro.map.TileMap;
import nro.model.Char;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * Zone changes the way a player makes them (docs/control-manager/features/movement.md 0.6): open the zone list,
 * pick, send one request, wait for the map to reload; at least 5 s between requests (servers refuse faster ones; 5 s
 * confirmed by the user on 2026-11-02), give up after 6 tries or 120 s. A given zone that refused us twice is given
 * up at once and reported (takeFailedZone): Đảo Balê, Vũ trụ 15, zone 0 took 38 requests over 4 minutes without one landing (s105), while the
 * farm stood still waiting for it. The 5 s count from any zone change request (FEATURES.md E14, X11): ours, the
 * stock auto-play's -1 when hit, a tap in the zone list; Service.requestChangeZone stamps each one (sent). Game
 * thread only, but for sent.
 */
public final class ZoneKeeper {
   private static final long GAP_MS = 5000L;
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
   /** When our own last request left (MOVE_WAIT_MS); the 5 s gap counts from lastZoneChangeAt. */
   private static long lastRequestAt = -GAP_MS;
   /** When the last zone change request (cmd 21) of any code left; written from the network thread too. */
   private static volatile long lastZoneChangeAt = -GAP_MS;
   /** Escape: where the danger is, how far from it the walk goes while the gap runs, and how far off the map's ends. */
   private static int dangerX;
   static final int FLEE_PX = 240;
   static final int EDGE_PX = 60;
   static final int ESC_DONE = 0;
   static final int ESC_REPLY = 1;
   static final int ESC_GIVE_UP = 2;
   static final int ESC_WALK = 3;
   static final int ESC_SEND = 4;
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
    * the zone), without opening the list first. Still never within GAP_MS of the previous request: until then the
    * stock walk takes us FLEE_PX away from the danger at x (a Zombie blowing up; its blast's reach is not measured).
    */
   public static void escape(int fromX) {
      dangerX = fromX;
      start(ESCAPE);
   }

   /** Service.requestChangeZone: a zone change request (cmd 21) left now, whoever sent it. */
   public static void sent(long now) {
      lastZoneChangeAt = now;
   }

   /** Ms until the next zone change request may go out (GAP_MS since the last one of any code), 0 when it may now. */
   public static long gapLeft(long now) {
      long w = GAP_MS - (now - lastZoneChangeAt);
      return w > 0L ? w : 0L;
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
      if (!wired) {
         wire();
      }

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

      long left = gapLeft(now);
      if (left > 0L) {
         state = "wait:" + (left / 1000L + 1L);
         return;
      }

      Service.gI().requestChangeZone(z);
      lastRequestAt = now;
      requestedZone = z;
      tries++;
      state = "request:" + z;
   }

   private static void escapeStep(long now) {
      long left = gapLeft(now);
      int a = escapeAction(TileMap.zoneID != zoneAtStart, requestedZone == ESCAPE && now - lastRequestAt < MOVE_WAIT_MS,
         tries >= MAX_TRIES || now - startedAt > GIVE_UP_MS, left);
      if (a == ESC_DONE) {
         finish("ok:" + TileMap.zoneID);
      } else if (a == ESC_REPLY) {
         state = "request:-1";
      } else if (a == ESC_GIVE_UP) {
         finish("need:không rời được khu");
      } else if (a == ESC_WALK) {
         state = "wait:" + (left / 1000L + 1L);
         Char me = Char.myCharz();
         if (me.currentMovePoint == null && Math.abs(me.cx - dangerX) < FLEE_PX) {
            me.currentMovePoint = new MovePoint(fleeX(me.cx, dangerX, TileMap.pxw), me.cy); // stock walk, no charMove of ours
         }
      } else {
         Service.gI().requestChangeZone(-1);
         lastRequestAt = now;
         requestedZone = ESCAPE;
         tries++;
         state = "request:-1";
      }
   }

   /** The escape's next step: done (zone changed), wait for the reply, give up, walk while the gap runs, or send. Pure. */
   static int escapeAction(boolean zoneChanged, boolean awaitingReply, boolean outOfTries, long gapLeft) {
      if (zoneChanged) return ESC_DONE;
      if (awaitingReply) return ESC_REPLY;
      if (outOfTries) return ESC_GIVE_UP;
      return gapLeft > 0L ? ESC_WALK : ESC_SEND;
   }

   /**
    * Where to walk: FLEE_PX from the danger on our side of it, or on the other side when only that one has room, kept
    * EDGE_PX off the map's ends (a waypoint there would change the map). Pure.
    */
   static int fleeX(int meX, int dangerX, int mapW) {
      int lo = EDGE_PX;
      int hi = mapW - EDGE_PX;
      int dir = meX >= dangerX ? 1 : -1;
      int x = dangerX + dir * FLEE_PX;
      int other = dangerX - dir * FLEE_PX;
      if ((x < lo || x > hi) && other >= lo && other <= hi) {
         x = other;
      }

      return Math.max(lo, Math.min(hi, x));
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

   /**
    * Attacked by a player (FEATURES.md 2.15 C21), as the stock auto-play reacts (Controller: requestChangeZone(-1)
    * once per zone while it plays): while a mod owner holds the body (Tàn sát, akb, the event hunter) the stock
    * auto-play is held off (CombatCore.tick) and cannot, so the escape leaves the zone instead, one -1 within the 5 s
    * gap (walking away until then). The stock auto-play still reacts on its own when it plays; never both, never a
    * hit back. Once per zone visit, a boss (char id < 0) is no player.
    */
   private static boolean wired;
   private static boolean reacted;
   private static String attacker = "";
   private static long attackedAt;

   private static void wire() {
      wired = true;
      EventBus.listen(nro.net.Cmd.PLAYER_ATTACK_PLAYER, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            Char c = (Char)e.obj;
            if (fleePlayer(e.a, Body.attackOwnerAbove(Body.AK), reacted, busy())) {
               reacted = true;
               attacker = c != null && c.cName != null ? c.cName : String.valueOf(e.a);
               attackedAt = System.currentTimeMillis();
               escape(c != null ? c.cx : Char.myCharz().cx);
            }
         }
      });
      EventBus.listen(EventBus.MAP_READY, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            reacted = false; // a new map or zone: the stock auto-play's suspension ends there too
         }
      });
   }

   /** Whether a PLAYER_ATTACK_PLAYER on us makes us leave the zone now (C21). Pure. */
   static boolean fleePlayer(int attackerId, boolean modHoldsBody, boolean reactedHere, boolean zoneBusy) {
      return attackerId > 0 && modHoldsBody && !reactedHere && !zoneBusy;
   }

   /** For the manager: who attacked us last and made us leave, with when ("" none). */
   public static void report(java.util.Hashtable h) {
      if (attacker.length() > 0) {
         h.put("zone.attackedby", attacker);
         h.put("zone.attackedat", String.valueOf(attackedAt));
      }
   }

   private static void finish(String result) {
      target = -1;
      requestedZone = -1;
      state = result;
   }
}
