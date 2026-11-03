package nro.hook.supply;

import java.util.Hashtable;

import nro.hook.core.Body;
import nro.hook.core.GoBackTask;
import nro.hook.core.MoveCore;
import nro.hook.core.ZoneCore;
import nro.hook.farm.FarmEngine;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Mob;
import nro.screen.GameScr;

/**
 * Hồi HP ngoài tầm quái (FEATURES.md 2.6, no setting, principle 2): while an attack owner (Tàn sát, akb, the event
 * hunter) wants the body, our HP is at or under one recent hit (10 % at least, 20 % at most) and no bean can be eaten
 * now (none the bean rule would eat, or the bean's 10 s cooldown runs), and no trip, HomeRest or zone change runs:
 * the guard takes the trip claim (the owners stop attacking, the stock fire is disarmed), walks (never jumps, E9) to
 * the nearest standable spot with no mob, spawn point or boss within SAFE_PX, and waits there until HP is back to
 * RESUME_PCT or a bean can be eaten. With no such spot in the zone, or no HP gained for STALL_MS (mobs still reach us:
 * the server holds HP at 1 rather than letting regen run), it asks for the most crowded zone that is not full, as a
 * chooser of Tự đổi khu's rank (ZoneCore, the 5 s gap; a hunter's zone is kept), at most MAX_LEAVES in
 * LEAVE_WINDOW_MS, and meanwhile stands at the spot farthest from the mobs, sending no attack. Run V1 of bench-2026-11-02.md: after the beans ran out HP
 * sat at 1 for 31 % of the run among the mobs, 45 % of the attack packets went out at HP under 5 % and 1 % of them
 * landed (50 % at 5 % or more), and HP came back (24 k to full in 90 s) only once no mob was in reach. HomeRest goes
 * first: it takes the trip over from the guard when it would go home. Ends on death or when no owner fights any more.
 * Game thread only.
 */
public final class Recover {
   public static final String WHO = "recover";
   /** The entry level: at least this much of the max HP (V1: a mob's median hit was 30 k of 302 k, 10 %). */
   static final int FLOOR_PCT = 10;
   /** At most this (HomeRest's stock 20 %; V1's p90 hit, 60 k, is 20 %): the guard never starts above HomeRest's level. */
   static final int CAP_PCT = HomeRest.STOCK_PCT;
   /** Back to the fight at this much of the max HP (or as soon as a bean can be eaten). */
   static final int RESUME_PCT = 80;
   /** The server's mob hits its nearest player within 100 px every 2 s (research/external.md 1.2): 100 px and a margin. */
   static final int SAFE_PX = 150;
   /** The spots looked at: every STEP_PX across, EDGE_PX off the map's ends (an exit there would change the map). */
   static final int STEP_PX = 24;
   static final int EDGE_PX = 60;
   /** Hits older than this are not "recent". */
   static final long HIT_WINDOW_MS = 60000L;
   /** The spot is looked at again this often (a mob that came back, a new zone). */
   static final long SPOT_MS = 500L;
   /** No HP gained in this long while waiting: mobs still reach us, another zone is asked for. */
   static final long STALL_MS = 30000L;
   /** At most this many zone changes in LEAVE_WINDOW_MS (as BossDodge), then only the state tells. */
   static final int MAX_LEAVES = 3;
   static final long LEAVE_WINDOW_MS = 600000L;
   /** GameScr.doUseHP's cooldown. */
   static final long BEAN_CD_MS = 10000L;

   private static final int HITS = 8;
   private static final long[] hitAmount = new long[HITS];
   private static final long[] hitAt = new long[HITS];
   private static int hitCount;
   private static int hitNext;
   private static long prevHp = -1L;

   private static boolean on;
   private static String state = "";
   private static int spotMap = -1;
   private static int spotZone = -1;
   private static int spotX = -1;
   private static int spotY = -1;
   private static boolean spotSafe;
   private static long spotAt;
   private static boolean leftZone;
   private static final long[] leftAt = {-LEAVE_WINDOW_MS, -LEAVE_WINDOW_MS, -LEAVE_WINDOW_MS};
   /** The highest HP seen in this wait, and when it last rose (STALL_MS). */
   private static long hpBest;
   private static long gainAt;

   private Recover() {
   }

   /** The HP at or under which the guard starts: one recent hit, FLOOR_PCT at least, CAP_PCT at most. Pure. */
   static long enterHp(long full, long hit) {
      return Math.min(full * CAP_PCT / 100L, Math.max(full * FLOOR_PCT / 100L, hit));
   }

   /** Low enough to stop attacking. Pure. */
   static boolean low(long hp, long full, long hit) {
      return full > 0L && hp <= enterHp(full, hit);
   }

   /**
    * A bean would be eaten now: a rule in force (eatbean, or the stock rule under TDLT) with a bean it would eat, and
    * the 10 s cooldown over. No TDLT and eatbean off: none (the stock client eats nothing by itself). Pure.
    */
   static boolean beanUsable(boolean eat, boolean stock, boolean canEat, long sinceBean) {
      return (eat || stock) && canEat && sinceBean >= BEAN_CD_MS;
   }

   /** Whether to start now. free: alive, no map loading, no trip, HomeRest, HomeHeal, Go back or zone change. Pure. */
   static boolean start(boolean fighting, boolean low, boolean beanUsable, boolean free) {
      return fighting && low && !beanUsable && free;
   }

   /** Whether the wait is over: HP back to RESUME_PCT, or a bean can be eaten. Pure. */
   static boolean done(long hp, long full, boolean beanUsable) {
      return beanUsable || full > 0L && hp * 100L >= full * RESUME_PCT;
   }

   /** Whether to give up at once: dead, or no attack owner fights any more (Dừng tất cả included). Pure. */
   static boolean abort(boolean fighting, boolean dead) {
      return !fighting || dead;
   }

   /**
    * Whether to ask for another zone: no safe spot here and none asked this episode, or no HP gained for STALL_MS;
    * only under the cap. Pure.
    */
   static boolean leaveDue(boolean safe, boolean leftThisEpisode, long sinceGain, boolean underCap) {
      return underCap && (!safe && !leftThisEpisode || sinceGain >= STALL_MS);
   }

   /** Whether another zone change fits: fewer than MAX_LEAVES within LEAVE_WINDOW_MS. Pure. */
   static boolean underCap(long[] at, long now) {
      int n = 0;
      for (int i = 0; i < at.length; i++) {
         if (now - at[i] < LEAVE_WINDOW_MS) n++;
      }

      return n < MAX_LEAVES;
   }

   /**
    * A hit to remember from an HP change: the drop, or 0 (no drop, or HP held at 1 by the server, whose drop says
    * nothing about the hit). Pure.
    */
   static long hitOf(long prev, long hp) {
      return prev > 1L && hp < prev ? prev - hp : 0L;
   }

   /** The median of the hits within HIT_WINDOW_MS of now, 0 when none. Pure. */
   static long recentHit(long[] amount, long[] at, int n, long now) {
      long[] v = new long[Math.min(n, amount.length)];
      int k = 0;
      for (int i = 0; i < v.length; i++) {
         if (now - at[i] <= HIT_WINDOW_MS) {
            v[k++] = amount[i];
         }
      }

      if (k == 0) {
         return 0L;
      }

      for (int i = 1; i < k; i++) {
         long x = v[i];
         int j = i - 1;
         while (j >= 0 && v[j] > x) {
            v[j + 1] = v[j];
            j--;
         }

         v[j + 1] = x;
      }

      return v[k / 2];
   }

   /** The squared distance from (x, y) to the nearest danger point, Long.MAX_VALUE when there is none. Pure. */
   static long nearest2(int x, int y, int[] dx, int[] dy, int nd) {
      long best = Long.MAX_VALUE;
      for (int i = 0; i < nd; i++) {
         long a = x - dx[i];
         long b = y - dy[i];
         best = Math.min(best, a * a + b * b);
      }

      return best;
   }

   /**
    * The spot to wait at: the nearest candidate (|dx| + 2 |dy| from us, a climb counts double) with no danger point
    * within safe px; with none, the one farthest from every danger point (the nearer of equals); -1 without candidates.
    * Pure.
    */
   static int pick(int[] cx, int[] cy, int nc, int[] dx, int[] dy, int nd, int meX, int meY, int safe) {
      long safe2 = (long)safe * safe;
      int best = -1;
      long bestCost = Long.MAX_VALUE;
      int far = -1;
      long farD = -1L;
      long farCost = Long.MAX_VALUE;
      for (int i = 0; i < nc; i++) {
         long d = nearest2(cx[i], cy[i], dx, dy, nd);
         long cost = Math.abs(cx[i] - meX) + 2L * Math.abs(cy[i] - meY);
         if (d >= safe2 && cost < bestCost) {
            best = i;
            bestCost = cost;
         }

         if (d > farD || d == farD && cost < farCost) {
            far = i;
            farD = d;
            farCost = cost;
         }
      }

      return best >= 0 ? best : far;
   }

   /** The guard holds the body now (or waits under HomeHeal with its claim). */
   public static boolean on() {
      return on;
   }

   /** "recover:<step>" while on, for the owners' states (farm.state, event.state; TimeBudget RECOVER). */
   public static String state() {
      return state.length() > 0 ? state : "recover";
   }

   /** HomeRest goes home instead: the trip claim is given up here. */
   static void stop() {
      if (on) {
         finish();
      }
   }

   /** From BeanKeeper.tick every frame in game, after HomeRest. beanUsable: beanUsable() now. */
   static void tick(boolean beanUsable) {
      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      boolean dead = TaiptMod.isMeDead();
      observe(me.cHP, dead, now);
      boolean fighting = Body.attackOwnerAbove(Body.AK);
      if (on) {
         if (abort(fighting, dead) || done(me.cHP, me.cHPFull, beanUsable)) {
            finish();
         } else if (Body.holds(WHO)) {
            step(me, now);
         }

         return;
      }

      boolean free = !dead && !Char.isLoadingMap && HomeRest.step == HomeRest.IDLE && !Body.busyAt(Body.TRIP)
         && !Body.takenAbove(Body.TRIP) && !GoBackTask.busy() && !ZoneCore.busy();
      boolean low = low(me.cHP, me.cHPFull, recentHit(hitAmount, hitAt, hitCount, now));
      if (start(fighting, low, beanUsable, free) && GoBackTask.takeTrip(WHO)) {
         on = true;
         leftZone = false;
         spotMap = -1;
         hpBest = me.cHP;
         gainAt = now;
         me.mobFocus = null; // no stock fire left armed at a mob or a boss (without TDLT)
         me.charFocus = null;
         GameScr.gI().auto = 0;
         MoveCore.reset();
         step(me, now);
      }
   }

   private static void observe(long hp, boolean dead, long now) {
      long hit = dead ? 0L : hitOf(prevHp, hp);
      if (hit > 0L) {
         hitAmount[hitNext] = hit;
         hitAt[hitNext] = now;
         hitNext = (hitNext + 1) % HITS;
         hitCount = Math.min(hitCount + 1, HITS);
      }

      prevHp = hp;
   }

   private static void step(Char me, long now) {
      GameScr.gI().auto = 0; // the stock auto-fire stays disarmed
      if (Char.isLoadingMap) {
         return; // the new zone's mobs are not in yet
      }

      if (spotMap != TileMap.mapID || spotZone != TileMap.zoneID || now - spotAt >= SPOT_MS) {
         spot(me, now);
      }

      if (me.cHP > hpBest) {
         hpBest = me.cHP;
         gainAt = now;
      }

      boolean stalled = now - gainAt >= STALL_MS;
      if (!ZoneCore.busy() && leaveDue(spotSafe, leftZone, now - gainAt, underCap(leftAt, now))
         && ZoneCore.busiest(ZoneCore.HOP)) {
         leftZone = true;
         int oldest = 0;
         for (int i = 1; i < leftAt.length; i++) {
            if (leftAt[i] < leftAt[oldest]) oldest = i;
         }

         leftAt[oldest] = now;
         gainAt = now; // the next zone gets its own STALL_MS
         stalled = false;
         MoveCore.reset();
      }

      if (ZoneCore.busy()) {
         state = "recover:đổi khu";
         return;
      }

      if (spotX < 0) {
         state = "recover:không có chỗ đứng";
         return;
      }

      int r = MoveCore.walk(spotX, spotY, 12, now);
      if (stalled) {
         state = "recover:HP không hồi, quái vẫn trong tầm"; // no zone change left (cap, a hunter keeps the zone)
      } else if (r == MoveCore.MOVING) {
         state = "recover:đi khỏi tầm quái";
      } else if (r == MoveCore.STUCK) {
         state = "recover:kẹt";
      } else {
         state = spotSafe ? "recover:chờ hồi HP" : "recover:không có chỗ an toàn";
      }
   }

   /** Picks the spot again: kept while it is still safe, else the best one now. */
   private static void spot(Char me, long now) {
      boolean sameZone = spotMap == TileMap.mapID && spotZone == TileMap.zoneID;
      spotMap = TileMap.mapID;
      spotZone = TileMap.zoneID;
      spotAt = now;
      int n = GameScr.vMob.size();
      int[] dx = new int[2 * n + GameScr.vCharInMap.size()];
      int[] dy = new int[dx.length];
      int nd = 0;
      for (int i = 0; i < n; i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         dx[nd] = m.xFirst; // where it comes back (respawn in about 5.6 s)
         dy[nd++] = m.yFirst;
         if (nro.hook.combat.CombatCore.alive(m)) {
            dx[nd] = m.x;
            dy[nd++] = m.y;
         }
      }

      for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
         Char c = (Char)GameScr.vCharInMap.elementAt(i);
         if (c != me && c.cHP > 0L && nro.mod.auto.BossInfo.isBossChar(c)) {
            dx[nd] = c.cx;
            dy[nd++] = c.cy;
         }
      }

      long safe2 = (long)SAFE_PX * SAFE_PX;
      boolean had = sameZone && spotX >= 0;
      if (had && spotSafe && nearest2(spotX, spotY, dx, dy, nd) >= safe2) {
         return; // still safe: keep walking there
      }

      int nc = 0;
      int[] cx = new int[TileMap.pxw / STEP_PX + 2];
      int[] cy = new int[cx.length];
      if (FarmEngine.ground(me.cx, me.cy, 24) >= 0 && !FarmEngine.nearWaypoint(me.cx, me.cy)) {
         cx[nc] = me.cx; // where we stand counts too
         cy[nc++] = me.cy;
      }

      for (int x = EDGE_PX; x <= TileMap.pxw - EDGE_PX && nc < cx.length; x += STEP_PX) {
         int y = FarmEngine.ground(x, me.cy, TileMap.pxh);
         if (y >= 0 && !FarmEngine.nearWaypoint(x, y)) {
            cx[nc] = x;
            cy[nc++] = y;
         }
      }

      int i = pick(cx, cy, nc, dx, dy, nd, me.cx, me.cy, SAFE_PX);
      if (i < 0) {
         spotX = -1;
         spotSafe = false;
         return;
      }

      boolean safe = nearest2(cx[i], cy[i], dx, dy, nd) >= safe2;
      if (had && !spotSafe && !safe) {
         return; // still no safe spot: keep the farthest one we walk to, no new leg every SPOT_MS
      }

      spotX = cx[i];
      spotY = cy[i];
      spotSafe = safe;
   }

   private static void finish() {
      on = false;
      state = "";
      MoveCore.reset();
      Body.release(WHO);
      GoBackTask.unhold(WHO); // Go back saves the spot where we are again
   }

   static void report(Hashtable h) {
      if (on) {
         h.put("buff.recover", state());
      }
   }
}
