package nro.hook.core;

import nro.hook.farm.FarmEngine;
import nro.map.MovePoint;
import nro.map.TileMap;
import nro.model.Char;
import nro.screen.GameScr;

/**
 * Trip movement (Auto map: Travel, the Xmap steps, Go back), one leg at a time: a leg is a point in the current map
 * (an exit, the gate NPC, the saved spot). "Di chuyển trong map" (mapmove, user decision 2026-11-02):
 * - TELEPORT (1, default): with TDLT one jump straight onto the ground at the point, whatever the distance; without
 *   TDLT jumps of HOP_PX from the first one (run N3: the server refused every longer jump and kept every 150 px hop;
 *   a refused jump that lands in an exit sends the stock map change at once, and the server changes map by where it
 *   last accepted us, so a jump from the gate we came in by took us back through that gate, 16 <-> 26 for 3 minutes).
 *   The jump is FarmEngine.teleportToward (the codebase's one charMove, CharMoveTest), at most one every
 *   TELE_GAP_MS and never closer than the shared gap of the farm and the hunter (FarmEngine.teleportDue). When the
 *   server pulls us back (RESET_POINT, statusMe 16) within the reset window of a jump (resetWindow: RESET_WINDOW_MS,
 *   or twice the p90 round trip of our hits when longer, up to RESET_WINDOW_MAX_MS), no jump for BACKOFF_MS, then
 *   the leg goes on in hops of HOP_PX; after PULLBACKS_TO_WALK pull-backs it walks. An arrived leg stays arrived
 *   (other movers, the farm's teleports, never reopen it) unless the server pulls that jump back.
 * - WALK (0): the stock walk (a MovePoint, as a tap there), never a teleport.
 * A walk that gets no closer for STUCK_MS (a corner, a wall the stock walk drops its point at) recovers: the stock
 * jump, then a climb (a point straight up, then across), then a retry from another approach x; after that a teleport
 * when mapmove allows it (once per leg), else the leg is STUCK and the caller reports it. Everything but the jump is
 * stock input. Driven every frame (tick) while a caller keeps asking for the leg (go). Game thread only.
 */
public final class MoveCore {
   public static final int WALK = 0;
   public static final int TELEPORT = 1;

   public static final int IDLE = 0;
   public static final int MOVING = 1;
   public static final int ARRIVED = 2;
   public static final int STUCK = 3;

   static final long TELE_GAP_MS = 400L;
   /** A walk that gets no closer than PROGRESS_PX for this long is stuck. */
   static final long STUCK_MS = 1300L;
   static final int PROGRESS_PX = 8;
   /** A pull-back this soon after one of our jumps is the server refusing it (at least; resetWindow). */
   static final long RESET_WINDOW_MS = 1500L;
   /**
    * The window never grows past this: a slow night (Vũ trụ 4, rtt median up to about 1 s) brought a pull-back 1.9 s
    * after the jump, read as no refusal at 1.5 s.
    */
   static final long RESET_WINDOW_MAX_MS = 4000L;
   /** No jump for this long after a pull-back (E9). */
   static final long BACKOFF_MS = 2000L;
   static final int HOP_PX = 150;
   static final int PULLBACKS_TO_HOP = 1;
   static final int PULLBACKS_TO_WALK = 3;
   /** Recoveries of a stuck walk before the teleport (or STUCK): jump, climb, retry from another x. */
   static final int RECOVERIES = 3;
   static final int CLIMB_PX = 72;
   static final int RETRY_PX = 40;
   /** A leg nobody asked for in this long is dropped (the trip ended or moved on). */
   static final long LEG_IDLE_MS = 5000L;
   /** The landing is looked for this far above or below the point. */
   static final int GROUND_DY = 48;
   /** A hop lands on the ground nearest the line to the point, at any height. */
   static final int ANY_DY = 100000;

   /** mapmove: WALK or TELEPORT. */
   public static int mode = TELEPORT;

   /** The game seen through what a leg needs; a fake in tests. */
   public interface Wire {
      int map();

      int x();

      int y();

      /** Changing or loading a map, dead: nothing to measure or do. */
      boolean busy();

      /** statusMe ST_RESET: flying back to where the server reset us. */
      boolean resetting();

      boolean standing();

      /** A stock move point is being followed. */
      boolean walking();

      /** A tap on a point: the stock walk there. */
      void walk(int x, int y);

      /** A tap in the air above: the stock flight up, hovering there. */
      void rise(int x, int y);

      /** The stock jump (up held while standing). */
      void jump(int dir);

      boolean teleportDue(long now);

      /** TDLT on (GameScr.canAutoPlay): the server keeps a jump of any length. */
      boolean farJumps();

      void teleport(int x, int y, long now);

      /** The standable y nearest to y at x within maxDy, or -1. */
      int ground(int x, int y, int maxDy);

      int width();

      /** The p90 send-to-own-exp round trip of our hits (CombatCore.rttP90), -1 unknown. */
      long rttP90();
   }

   private static Wire wire = new GameWire();

   private static boolean active;
   private static int legMap = -1;
   private static int tx;
   private static int ty;
   private static int tol;
   private static int state = IDLE;
   private static long askedAt;
   // teleport
   private static int pullbacks;
   private static boolean walkOnly;
   /** The leg was asked for on foot (walk): walkOnly and teleportRetried stay set. */
   private static boolean onFoot;
   private static boolean teleportRetried;
   private static long jumpAt;
   private static long pulledAt = -1000000L;
   private static long lastJumpAt;
   /** Where the jump onto the point itself landed (its ground, maybe off the point's y), or -1. */
   private static int landY = -1;
   private static long resetAt = -1L;
   private static int jumps;
   // walk
   private static int best;
   private static long bestAt;
   private static int recoveries;
   private static int offset;
   private static boolean across;
   private static long lastDrive = -1L;

   private MoveCore() {
   }

   /** Tests: the game seen through w; null puts the game back. */
   static void use(Wire w) {
      wire = w != null ? w : new GameWire();
   }

   /**
    * One frame toward (x, y) in this map; the same point keeps its leg, another starts a new one.
    * @param within arrived when this close in x (and twice that in y)
    * @return MOVING, ARRIVED or STUCK
    */
   public static int go(int x, int y, int within, long now) {
      return leg(x, y, within, now, false);
   }

   /**
    * As go, on foot whatever mapmove says: the stock walk and its recoveries only, never a teleport, also not as the
    * last recovery of a stuck walk (E9: no jump to a spot that is no attack target; the low-HP guard, Recover).
    */
   public static int walk(int x, int y, int within, long now) {
      return leg(x, y, within, now, true);
   }

   private static int leg(int x, int y, int within, long now, boolean foot) {
      if (!active || x != tx || y != ty || wire.map() != legMap || foot != onFoot) {
         start(x, y, within, now);
         onFoot = foot;
         walkOnly = foot;
         teleportRetried = foot;
      }

      askedAt = now;
      drive(now);
      return state;
   }

   /** Every frame (ModControl.tick): goes on with the leg a caller still asks for. */
   public static void tick(long now) {
      if (active) {
         drive(now);
      }
   }

   /** The caller's own clock says the leg takes too long (Travel: 12 s in one map): recover now. */
   public static void escalate(long now) {
      if (active && state == MOVING) {
         bestAt = now - STUCK_MS;
         if (!walkOnly && mode == TELEPORT) {
            walkOnly = true; // the jumps did not get us out: walk and recover from here
         }
      }
   }

   public static void reset() {
      active = false;
      state = IDLE;
      legMap = -1;
   }

   public static boolean stuck() {
      return active && state == STUCK;
   }

   public static boolean active() {
      return active;
   }

   /** EventBus RESET_POINT: the server put us back where it last accepted us. */
   public static void onReset(long now) {
      resetAt = now;
   }

   /** "go 3:1200,264 p1 j2" for the Bench: state, leg, pull-backs, jumps; "" without a leg. */
   public static String text() {
      return !active ? "" : state + ":" + tx + "," + ty + " p" + pullbacks + " j" + jumps + " r" + recoveries
         + (walkOnly ? " walk" : "");
   }

   private static void start(int x, int y, int within, long now) {
      active = true;
      legMap = wire.map();
      tx = x;
      ty = y;
      tol = Math.max(4, within);
      state = MOVING;
      pullbacks = 0;
      walkOnly = false;
      teleportRetried = false;
      jumpAt = 0L;
      landY = -1;
      jumps = 0;
      recoveries = 0;
      offset = 0;
      across = false;
      best = Integer.MAX_VALUE;
      bestAt = now;
   }

   private static void drive(long now) {
      if (now == lastDrive) {
         return; // go and tick in the same frame
      }

      lastDrive = now;
      if (now - askedAt > LEG_IDLE_MS || wire.map() != legMap) {
         reset();
         return;
      }

      if (state == STUCK) {
         return;
      }

      int x = wire.x();
      int y = wire.y();
      if (jumpAt > 0L && now - jumpAt <= resetWindow(wire.rttP90()) && (wire.resetting() || resetAt >= jumpAt)) {
         jumpAt = 0L;
         pulledAt = now;
         pullbacks++;
         if (pullbacks >= PULLBACKS_TO_WALK) {
            walkOnly = true;
         }

         state = MOVING;
         rebase(now);
         return;
      }

      if (state == ARRIVED) {
         return; // latched: only a pull-back of our jump (above) reopens it
      }

      if (wire.busy() || wire.resetting()) {
         bestAt = now;
         return;
      }

      if (Math.abs(x - tx) <= tol && (Math.abs(y - ty) <= 2 * tol || landY >= 0 && Math.abs(y - landY) <= 2 * tol)) {
         state = ARRIVED;
         return;
      }

      state = MOVING;
      if (mode == TELEPORT && !walkOnly) {
         teleportStep(x, y, now);
      } else {
         walkStep(x, y, now);
      }
   }

   private static void teleportStep(int x, int y, long now) {
      if (now - lastJumpAt < TELE_GAP_MS || now - pulledAt < BACKOFF_MS || !wire.teleportDue(now)) {
         return;
      }

      int dx = tx - x;
      int lx;
      int ly;
      if (pullbacks < PULLBACKS_TO_HOP && wire.farJumps() || Math.abs(dx) <= HOP_PX) {
         lx = tx;
         ly = wire.ground(tx, ty, GROUND_DY);
      } else {
         int s = dx > 0 ? 1 : -1;
         int along = y + (ty - y) * HOP_PX / Math.abs(dx);
         lx = -1;
         ly = -1;
         for (int i = 0; i < 5 && ly < 0; i++) { // 150, 126, 174, 102, 198 px: the nearest x with ground
            int hx = x + s * (HOP_PX + (i == 0 ? 0 : (i % 2 == 1 ? -1 : 1) * 24 * ((i + 1) / 2)));
            int g = hx >= 0 && hx < wire.width() ? wire.ground(hx, along, ANY_DY) : -1;
            if (g >= 0) {
               lx = hx;
               ly = g;
            }
         }
      }

      if (ly < 0) {
         walkOnly = true; // no ground to land on (the sea, the sky): walk this leg
         rebase(now);
         walkStep(x, y, now);
         return;
      }

      wire.teleport(lx, ly, now);
      jumps++;
      jumpAt = now;
      lastJumpAt = now;
      if (lx == tx) {
         landY = ly;
      }
   }

   private static void walkStep(int x, int y, long now) {
      int gx = Math.max(0, Math.min(wire.width() - 1, tx + offset));
      if (offset != 0 && Math.abs(x - gx) <= tol) {
         offset = 0; // the other approach reached: on to the point
         gx = tx;
         best = Integer.MAX_VALUE;
      }

      int d = Math.abs(gx - x) + Math.abs(ty - y);
      if (d + PROGRESS_PX <= best || best == Integer.MAX_VALUE) {
         best = d;
         bestAt = now;
      }

      if (!wire.walking()) {
         wire.walk(gx, across ? Math.min(ty, y) : ty); // after a climb: across at this height, then down
         across = false;
      }

      if (now - bestAt < STUCK_MS) {
         return;
      }

      recoveries++;
      int dir = gx > x ? 1 : -1;
      if (recoveries == 1) {
         if (wire.standing()) {
            wire.jump(dir);
         }
      } else if (recoveries == 2) {
         wire.rise(x, Math.max(0, y - CLIMB_PX));
         across = true;
      } else if (recoveries == 3) {
         offset = (offset != 0 ? -offset : -dir * RETRY_PX); // from the near side of the point
         wire.walk(Math.max(0, Math.min(wire.width() - 1, tx + offset)), ty);
      } else if (mode == TELEPORT && !teleportRetried) {
         teleportRetried = true; // the walk cannot get there: jump, in hops, as mapmove allows
         walkOnly = false;
         pullbacks = Math.max(pullbacks, PULLBACKS_TO_HOP);
         recoveries = 0;
         offset = 0;
      } else {
         state = STUCK;
         return;
      }

      rebase(now);
   }

   private static void rebase(long now) {
      best = Integer.MAX_VALUE;
      bestAt = now;
   }

   /** The game: Char.myCharz(), the stock walk and jump, FarmEngine's one teleport and ground. */
   /** How long after a jump a pull-back is its refusal: max(RESET_WINDOW_MS, 2 x rtt p90) up to RESET_WINDOW_MAX_MS. Pure. */
   static long resetWindow(long rttP90) {
      return Math.min(RESET_WINDOW_MAX_MS, Math.max(RESET_WINDOW_MS, 2L * rttP90));
   }

   static final class GameWire implements Wire {
      private boolean listening;

      public long rttP90() {
         return nro.hook.combat.CombatCore.rttP90();
      }

      public int map() {
         return TileMap.mapID;
      }

      public int x() {
         return Char.myCharz().cx;
      }

      public int y() {
         return Char.myCharz().cy;
      }

      public boolean busy() {
         Char me = Char.myCharz();
         return Char.ischangingMap || Char.isLoadingMap || me.statusMe == 14 || me.cHP <= 0L;
      }

      public boolean resetting() {
         return Char.myCharz().statusMe == FarmEngine.ST_RESET;
      }

      public boolean standing() {
         Char me = Char.myCharz();
         return me.statusMe == 1 && !me.isLockMove;
      }

      public boolean walking() {
         return Char.myCharz().currentMovePoint != null;
      }

      public void walk(int x, int y) {
         Char me = Char.myCharz();
         GameScr.gI().auto = 0;
         me.endMovePointCommand = null;
         me.cdir = x > me.cx ? 1 : -1;
         me.currentMovePoint = new MovePoint(x, y);
      }

      public void rise(int x, int y) {
         Char me = Char.myCharz();
         GameScr.gI().auto = 0;
         me.delayFall = 20; // as a tap in the air: hover there instead of falling back
         me.endMovePointCommand = null;
         me.currentMovePoint = new MovePoint(x, y);
      }

      public void jump(int dir) {
         Char me = Char.myCharz(); // GameScr's jump (up held while standing), as AutoKaioken's bounce
         me.cdir = dir;
         me.cvy = -10;
         me.cvx = 0;
         me.statusMe = 3;
         me.cp1 = 0;
      }

      public boolean teleportDue(long now) {
         return FarmEngine.teleportDue(now);
      }

      public boolean farJumps() {
         return GameScr.canAutoPlay;
      }

      public void teleport(int x, int y, long now) {
         if (!listening) {
            listening = true;
            EventBus.listen(nro.net.Cmd.RESET_POINT, new EventBus.Listener() {
               public void on(EventBus.Event e) {
                  MoveCore.onReset(System.currentTimeMillis());
               }
            });
         }

         FarmEngine.teleportToward(Char.myCharz(), x, y, now);
      }

      public int ground(int x, int y, int maxDy) {
         return FarmEngine.ground(x, y, maxDy);
      }

      public int width() {
         return TileMap.pxw;
      }
   }
}
