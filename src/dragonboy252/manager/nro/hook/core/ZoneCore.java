package nro.hook.core;

import nro.map.MovePoint;
import nro.map.TileMap;
import nro.model.Char;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * Zone changes the way a player makes them (FEATURES.md 4.5, P1.5; docs/control-manager/features/movement.md 0.6),
 * replacing ZoneKeeper. The one place in the hook that sends 21 (requestChangeZone) and 29 (openUIZone):
 * - the 29 only right before a zone choice (E15): a join or a feature's choice asks for it (askList), a list that came
 *   within LIST_FRESH_MS is used as it is, so one decision costs one 29;
 * - at least 5 s between zone change requests of any code (E14, X11; 5 s confirmed by the user on 2026-11-02): ours,
 *   the stock auto-play's -1 when hit, a tap in the zone list; Service.requestChangeZone stamps each one (sent). A
 *   server notice "vui lòng đợi N giây" / "chờ N giây nữa" backs every request off N s more; "Khu vực (này) đã đầy"
 *   gives the asked zone up at once (takeFailedZone, the caller avoids it);
 * - give up after 6 tries or 120 s; a given zone that refused us twice is given up and reported (takeFailedZone):
 *   Đảo Balê, Vũ trụ 15, zone 0 took 38 requests over 4 minutes without one landing (s105);
 * - one chooser decides the zone (FEATURES.md 4.5): the manager's act zone (Rà boss, a player's command) above the
 *   hunters (evhunt, bosshunt) above Tự đổi khu (farmhop) above the rest (Go back, Về nhà hồi phục), which only ask:
 *   their join is refused while a higher chooser is on. Leaving for safety (escape: a Zombie blowing up, a player's
 *   attack C21, an unlisted boss C7 through BossDodge) is never refused.
 * Game thread only, but for sent.
 */
public final class ZoneCore {
   static final long GAP_MS = 5000L;
   private static final long LIST_WAIT_MS = 3000L;
   /** A zone list this young is the one the decision reads: no second 29. */
   static final long LIST_FRESH_MS = 3000L;
   private static final long MOVE_WAIT_MS = 8000L;
   private static final long GIVE_UP_MS = 120000L;
   private static final int MAX_TRIES = 6;
   /** Only move when the emptiest zone has at least this many fewer players than ours. */
   private static final int MIN_GAIN = 2;

   /** Who may choose the zone (FEATURES.md 4.5), lowest first. */
   public static final int ASK = 1;
   public static final int HOP = 2;
   public static final int HUNT = 3;
   public static final int MANAGER = 4;

   /** -1 idle, -2 least crowded, ESCAPE, BUSIEST, else a zone id. */
   private static int target = -1;
   private static final int ESCAPE = -3;
   private static final int BUSIEST = -4;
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
   /** "vui lòng đợi N giây": no request before this. */
   private static long backoffUntil;
   /** When the last zone list (29) came in; when we last asked for one. */
   private static long listGotAt = -LIST_FRESH_MS;
   private static long listAt = -LIST_WAIT_MS;
   /** The highest chooser on now (ModControl.tick), 0 none. */
   private static int holder;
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

   private ZoneCore() {
   }

   /** The choosers on now (ModControl.tick, every frame): Tự đổi khu, a hunter (evhunt, bosshunt). */
   public static void choosers(boolean hop, boolean hunt) {
      holder = holderRank(hop, hunt);
   }

   /** The highest chooser rank on, 0 none. Pure. */
   static int holderRank(boolean hop, boolean hunt) {
      return hunt ? HUNT : hop ? HOP : 0;
   }

   /** Whether a join of this rank is taken while the holder is on. Pure. */
   static boolean allowed(int rank, int holderRank) {
      return rank >= holderRank;
   }

   /** Whether a chooser of this rank decides the zone now (no higher one is on). */
   public static boolean mayChoose(int rank) {
      return allowed(rank, holder);
   }

   /** The least crowded zone (as a chooser of this rank); false when a higher chooser holds the zone. */
   public static boolean leastCrowded(int rank) {
      if (!mayChoose(rank)) return false;
      start(-2);
      return true;
   }

   /**
    * The most crowded other zone that is not full (as a chooser of this rank): the low-HP guard (Recover), where other
    * players keep the mobs dead and take their hits; false when a higher chooser holds the zone (nothing sent).
    */
   public static boolean busiest(int rank) {
      if (!mayChoose(rank)) return false;
      start(BUSIEST);
      return true;
   }

   /** Zone zoneId (as a chooser of this rank); false when a higher chooser holds the zone (nothing sent). */
   public static boolean join(int zoneId, int rank) {
      if (!mayChoose(rank)) {
         state = "need:khu do tính năng khác chọn";
         return false;
      }

      start(zoneId);
      return true;
   }

   /**
    * Leave this zone now, as the stock auto-play does when hit (Controller: requestChangeZone(-1), the server picks
    * the zone), without opening the list first. Still never within the gap of the previous request: until then the
    * stock walk takes us FLEE_PX away from the danger at x (a Zombie blowing up; its blast's reach is not measured).
    * Never refused by the chooser.
    */
   public static void escape(int fromX) {
      dangerX = fromX;
      start(ESCAPE);
   }

   /** Service.requestChangeZone: a zone change request (cmd 21) left now, whoever sent it. */
   public static void sent(long now) {
      lastZoneChangeAt = now;
   }

   /** Ms until the next zone change request may go out (the 5 s gap, or a server's "wait N s"), 0 when it may now. */
   public static long gapLeft(long now) {
      return wait(now, lastZoneChangeAt, backoffUntil);
   }

   /** The wait: GAP_MS since the last request, and the server's back-off. Pure. */
   static long wait(long now, long lastChangeAt, long backoff) {
      long w = Math.max(GAP_MS - (now - lastChangeAt), backoff - now);
      return w > 0L ? w : 0L;
   }

   /**
    * Asks for the zone list (29) for a decision about to be made, unless one came within LIST_FRESH_MS or one was
    * asked for within LIST_WAIT_MS. The answer fills GameScr.zones (no panel).
    */
   public static void askList(long now) {
      if (listFresh(now) || now - listAt < LIST_WAIT_MS) {
         return;
      }

      Service.gI().openUIZone();
      listAt = now;
   }

   /** A zone list came in within LIST_FRESH_MS. */
   public static boolean listFresh(long now) {
      return now - listGotAt <= LIST_FRESH_MS && GameScr.gI().zones != null;
   }

   /** When the last zone list came in. */
   public static long listGotAt() {
      return listGotAt;
   }

   private static void start(int t) {
      long now = System.currentTimeMillis();
      target = t;
      mapAtStart = TileMap.mapID;
      zoneAtStart = TileMap.zoneID;
      tries = 0;
      startedAt = now;
      listAskedAt = 0L;
      listSeen = listFresh(now) ? null : GameScr.gI().zones; // a list just in: decide on it, no second 29
      requestedZone = -1;
      state = "list";
   }

   /** The zone that last refused us (then forgotten), or -1. */
   public static int takeFailedZone() {
      int z = failedZone;
      failedZone = -1;
      return z;
   }

   /**
    * Whether zone refused us (then forgotten), for a caller that only asks (Go back, Về nhà hồi phục): its refusal is
    * not left for a hunter or Tự đổi khu to read as one of theirs; another zone's refusal stays for its caller.
    */
   public static boolean takeFailedZone(int zone) {
      if (!refusedZone(failedZone, zone)) return false;
      failedZone = -1;
      return true;
   }

   /** Whether the refused zone failed is zone. Pure. */
   static boolean refusedZone(int failed, int zone) {
      return failed >= 0 && failed == zone;
   }

   public static boolean busy() {
      return target != -1;
   }

   /**
    * The move holds the character: a zone change asked of the server and not yet answered, or the escape walk. Asking
    * for the list and waiting out the 5 s gap do not: the farm keeps hitting meanwhile (user report 2026-11-05: in a
    * zone with a boss the character stood waiting for the move instead of hitting its mobs).
    */
   public static boolean moving() {
      return target == ESCAPE || requestedZone >= 0;
   }

   public static String state() {
      return state;
   }

   public static void tick() {
      if (!wired) {
         wire();
      }

      long now = System.currentTimeMillis();
      if (target == -1) {
         BossDodge.tick(now); // C7: an unlisted boss makes the owners that stand still leave
         return;
      }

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
            listAt = now;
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
      if (target == BUSIEST) {
         return busiest(g.zones, g.numPlayer, g.maxPlayer, TileMap.zoneID);
      }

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

   /** The other zone with the most players that is not full, or -1 (the first of equals). Pure. */
   static int busiest(int[] zones, int[] num, int[] max, int here) {
      int best = -1;
      for (int i = 0; i < zones.length && i < num.length && i < max.length; i++) {
         if (zones[i] != here && num[i] < max[i] && (best < 0 || num[i] > num[best])) {
            best = i;
         }
      }

      return best < 0 ? -1 : zones[best];
   }

   /**
    * The seconds a server notice tells us to wait before the next zone change ("Không thể đổi khu vực lúc này, vui
    * lòng đợi 5s", "Chưa thể chuyển khu vực lúc này vui lòng chờ 4 giây nữa"), or -1 when it is no such notice. Pure.
    */
   static int waitSeconds(String text) {
      if (text == null) return -1;
      String t = text.toLowerCase();
      if (t.indexOf("khu vực") < 0 || t.indexOf("đợi") < 0 && t.indexOf("chờ") < 0) return -1;
      int from = Math.max(t.indexOf("đợi"), t.indexOf("chờ"));
      int n = -1;
      for (int i = from; i < t.length(); i++) {
         char c = t.charAt(i);
         if (c >= '0' && c <= '9') {
            n = (n < 0 ? 0 : n * 10) + (c - '0');
            if (n > 600) return 600;
         } else if (n >= 0) {
            break;
         }
      }

      return n;
   }

   /** "Khu vực đã đầy", "Khu vực này đã đầy": the zone asked for is full. Pure. */
   static boolean fullNotice(String text) {
      if (text == null) return false;
      String t = text.toLowerCase();
      return t.indexOf("khu vực") >= 0 && t.indexOf("đã đầy") >= 0;
   }

   /** A server notice while a request of ours waits for its reply: back off, or give the full zone up. */
   static void notice(String text, long now) {
      int s = waitSeconds(text);
      if (s >= 0) {
         backoffUntil = Math.max(backoffUntil, now + s * 1000L);
         if (requestedZone != -1) {
            requestedZone = -1; // refused: asked again once the back-off is over
            listSeen = GameScr.gI().zones;
            listAskedAt = 0L;
         }

         return;
      }

      if (fullNotice(text) && target >= 0 && requestedZone == target) {
         failedZone = target;
         finish("need:khu " + target + " đầy");
      }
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
            BossDodge.newZone();
         }
      });
      EventBus.listen(nro.net.Cmd.OPEN_UI_ZONE, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            listGotAt = System.currentTimeMillis();
            if (listAt > 0L && listGotAt - listAt < LIST_WAIT_MS) {
               Ping.sample(listGotAt - listAt, listGotAt); // a zone list we asked for: one round trip
            }
         }
      });
      EventBus.listen(EventBus.SERVER_TEXT, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            if (e.obj instanceof String) {
               notice((String)e.obj, System.currentTimeMillis());
            }
         }
      });
   }

   /** Whether a PLAYER_ATTACK_PLAYER on us makes us leave the zone now (C21). Pure. */
   static boolean fleePlayer(int attackerId, boolean modHoldsBody, boolean reactedHere, boolean zoneBusy) {
      return attackerId > 0 && modHoldsBody && !reactedHere && !zoneBusy;
   }

   /** For the manager: who attacked us last and made us leave, with when ("" none); the boss we left for (C7). */
   public static void report(java.util.Hashtable h) {
      if (attacker.length() > 0) {
         h.put("zone.attackedby", attacker);
         h.put("zone.attackedat", String.valueOf(attackedAt));
      }

      BossDodge.report(h);
   }

   private static void finish(String result) {
      target = -1;
      requestedZone = -1;
      state = result;
   }
}
