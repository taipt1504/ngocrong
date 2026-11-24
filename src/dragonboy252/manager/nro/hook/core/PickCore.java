package nro.hook.core;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import nro.hook.combat.CombatCore;
import nro.hook.farm.FarmEngine;
import nro.map.MovePoint;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoPick;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemMap;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * The one pick engine (FEATURES.md 4.4, E18, X1, X8): Auto nhặt (anhat), Tàn sát's drops and the event hunter's drops
 * all pick through here, one item at a time for the one body. A pick goes out only inside the stock 40 x 40 box
 * (GameScr.pickItem: |dx| <= 40, |dy| < 40), at most one pick a second for the whole client (the stamp sits in
 * Service.pickItem, packet(), so a pick by hand or by HomeHeal counts too), at most MAX_TRIES per item, and an item
 * not picked within GIVE_UP_MS is left. Only our drops and free ones (playerId = us or -1), ours first, then the
 * nearest; never one by a map exit (a walk there changes map), never with a full bag unless it is money (xu, ngọc:
 * not a bag slot), never while dead, loading a map, at a captcha or out of stamina (E7).
 *
 * Who may pick: Tàn sát and the event hunter while they hold the body (Body.owner() is their claim), and only from
 * their own decision step (they pass yield while a mob comes first); Auto nhặt only while nobody holds the body (no
 * attack owner, no trip, no HomeHeal) and not at home (the chicken is HomeHeal's). The way to an item out of the box
 * is the stock walk (one MovePoint, E8); Tàn sát and the event hunter jump to it under TDLT instead (step returns
 * JUMP, the caller jumps with its PullBack): the time-limited exception of E9 (a) until benchmark B3. Game thread only.
 */
public final class PickCore {
   /** The stock pick box (GameScr.pickItem): |dx| <= BOX_DX and |dy| < BOX_DY. */
   public static final int BOX_DX = 40;
   public static final int BOX_DY = 40;
   /** Tàn sát and the event hunter: one pick a second (their own pace, kept with Tàn sát's algorithm). */
   public static final long GAP_MS = 1000L;
   /** Auto nhặt as MOD DP 250 (AutoPick.cki): the pick box |dx| < 51, |dy| < 51, a pick every 551 ms. */
   public static final int DP_BOX = 50;
   public static final long DP_GAP_MS = 551L;
   /** The client's shared gate (Service.pickItem): the shortest pace of any feature. */
   static final long PACKET_GAP_MS = DP_GAP_MS;
   /** Auto nhặt's teleports to an item, at most one per this (DP: 100 ms). */
   static final long DP_TELE_MS = 100L;
   public static final int MAX_TRIES = 3;
   /** An item not picked in this long from its first step is left (Đảo Balê, Vũ trụ 15: a ledge no walk reaches). */
   public static final long GIVE_UP_MS = 5000L;
   /** An own pick the server confirms this soon after a feature's pick packet is that feature's (bench pick.got). */
   static final long GOT_MS = 3000L;
   /** A full stack: Auto nhặt with its list leaves an item the bag holds this many of (the mod's rule). */
   static final int STACK = 99;

   /** step results: no pick owns this frame; a pick of the caller's owns it; it does, and the caller jumps now. */
   public static final int NONE = 0;
   public static final int BUSY = 1;
   public static final int JUMP = 2;

   /** act results (pure): walk to the item, send the pick, wait for the 1 s clock, leave the item. */
   static final int WALK = 0;
   static final int PICK = 1;
   static final int WAIT = 2;
   static final int LEAVE = 3;

   /** How one feature picks. */
   public static final class Spec {
      /** Its Body claim name; Auto nhặt has none ("anhat" stands for it). */
      final String who;
      /** How far from us an item is a candidate: a square box of this half side, or a circle of this radius. */
      int reach;
      final boolean round;
      /** false: every item but "Item auto bỏ qua không nhặt" (the event hunter's loot, FEATURES.md 2.14). */
      final boolean useList;
      /** Under TDLT the caller jumps to an item out of the box (step returns JUMP); else the stock walk. */
      final boolean jump;
      /** Pick packets sent, confirmed picks of ours soon after one (onPicked), current items that went away. */
      int sent;
      int got;
      int gone;
      long sentAt = -1L;

      public Spec(String who, int reach, boolean round, boolean useList, boolean jump) {
         this.who = who;
         this.reach = reach;
         this.round = round;
         this.useList = useList;
         this.jump = jump;
      }

      public int sent() {
         return sent;
      }

      public int got() {
         return got;
      }

      /** Items this feature was picking that left the ground (Tàn sát's farm.picks). */
      public int gone() {
         return gone;
      }
   }

   /**
    * Auto nhặt (anhat) as MOD DP 250: items within 50 px on both axes (pickall: the whole map), ours and free ones
    * (pickothers: anyone's), a teleport to the item (DP AutoPick.ckl), then the pick in its 50 px box every 551 ms.
    */
   public static final Spec AUTO = new Spec("anhat", DP_BOX, false, true, false);
   /** Nhặt toàn map, Nhặt vật phẩm của người khác (MOD DP 250). */
   public static boolean pickAll;
   public static boolean pickOthers;
   private static long teleAt = -1L;

   /** The game calls: Service and CombatCore in the game, a recorder in a test. */
   public interface Wire {
      /** One pick packet (Service.pickItem, which stamps the clock through packet()). */
      void pick(int itemMapId);

      /** Hard stop (E7): CombatCore.stopped. */
      boolean stopped();

      /** Auto nhặt's teleport onto an item (MOD DP 250 AutoPick.ckl). */
      void teleport(Char me, int x, int y);
   }

   private static Wire wire = game();

   /** A jump to (x, y) in this map as Auto nhặt jumps (MOD DP 250: three moves without TDLT); StripTap's tap on a char. */
   public static void teleportTo(int x, int y) {
      wire.teleport(Char.myCharz(), x, y);
   }

   /** "Item cần auto nhặt" (empty = every item) and "Item auto bỏ qua không nhặt" (the manager's default). */
   private static int[] pickOnly = new int[0];
   private static int[] pickNever = {342, 343, 344, 345};

   /** The last pick packet of the client (Service.pickItem), -1 before the first. */
   private static long lastPacketAt = -1L;
   private static int gated;
   private static Spec lastSender;

   private static ItemMap current;
   private static Spec currentSpec;
   private static int tries;
   private static long startedAt;
   /** Items left (tried out, not reached, refused jumps): not again while they lie there. Keyed by the object. */
   private static final Hashtable skipped = new Hashtable();
   /** Auto nhặt walks back here once its items are done, as it did (a walk, never a teleport). */
   private static boolean autoBatch;
   private static int returnX;
   private static int returnY;

   private PickCore() {
   }

   /** Tests: no pick, no stamp, nothing left, the default lists. */
   static void reset() {
      drop();
      skipped.clear();
      lastPacketAt = -1L;
      teleAt = -1L;
      lastSender = null;
      autoBatch = false;
      pickOnly = new int[0];
      pickNever = new int[] {342, 343, 344, 345};
   }

   /** Tests: the calls go to w from now on; null puts the game's back. */
   public static void use(Wire w) {
      wire = w != null ? w : game();
   }

   private static Wire game() {
      return new Wire() {
         public void pick(int itemMapId) {
            Service.gI().pickItem(itemMapId);
         }

         public boolean stopped() {
            return CombatCore.stopped();
         }

         public void teleport(Char me, int x, int y) {
            // stand on it and send the move; without TDLT three moves (y, y + 1, y), as DP does; with TDLT one
            me.cx = x;
            me.cy = y;
            Service.gI().charMove();
            if (!GameScr.canAutoPlay) {
               me.cy = y + 1;
               Service.gI().charMove();
               me.cy = y;
               Service.gI().charMove();
            }
         }
      };
   }

   /**
    * Service.pickItem, every pick of the client (by hand, HomeHeal, us): stamps the shared clock. A pick within
    * GAP_MS of the last one is not sent (the server would drop it anyway, E18).
    * @return whether the packet may go
    */
   public static boolean packet() {
      long now = Clock.now();
      if (lastPacketAt >= 0L && now - lastPacketAt < PACKET_GAP_MS) {
         gated++;
         return false;
      }

      lastPacketAt = now;
      return true;
   }

   /** Picks Service.pickItem did not send (within GAP_MS of the last). */
   public static int gated() {
      return gated;
   }

   /**
    * What to do about the item now, pure: LEAVE it (tried MAX_TRIES times and the last try had its second, or not
    * picked in GIVE_UP_MS), WALK while it is out of the stock box, WAIT for the 1 s clock, else PICK.
    * @param sinceLast ms since the last pick packet of the client, Long.MAX_VALUE for none
    */
   static int act(int dx, int dy, int tried, long elapsed, long sinceLast) {
      if (elapsed >= GIVE_UP_MS || tried >= MAX_TRIES && sinceLast >= GAP_MS) {
         return LEAVE;
      }

      if (tried >= MAX_TRIES) {
         return WAIT; // the last try's answer may still come
      }

      if (Math.abs(dx) > BOX_DX || Math.abs(dy) >= BOX_DY) {
         return WALK;
      }

      return sinceLast < GAP_MS ? WAIT : PICK;
   }

   /** Auto nhặt's step as MOD DP 250: TELEPORT out of the 50 px box, WAIT for 551 ms, else PICK. Pure. */
   static final int TELEPORT = 4;

   static int actDp(int dx, int dy, int tried, long elapsed, long sinceLast) {
      if (elapsed >= GIVE_UP_MS || tried >= MAX_TRIES && sinceLast >= DP_GAP_MS) {
         return LEAVE;
      }

      if (Math.abs(dx) > DP_BOX || Math.abs(dy) > DP_BOX) {
         return TELEPORT;
      }

      return sinceLast < DP_GAP_MS || tried >= MAX_TRIES ? WAIT : PICK;
   }

   /** Whether s may pick now (Body): its own claim holds the body; Auto nhặt only while nobody's does. Pure on Body. */
   static boolean mayAct(Spec s) {
      if (s == AUTO) {
         return !Body.attackOwnerAbove(Body.PICK) && !Body.busyAt(Body.TRIP) && !Body.busyAt(Body.HOME);
      }

      String o = Body.owner();
      return o.length() == 0 || o.equals(s.who);
   }

   /**
    * One step of s's picking: carries its pick on or starts the next one.
    * @param yield a mob to hit comes first: no pick is started or carried on now (the one in progress is kept)
    * @return NONE, BUSY (walking to, waiting for or picking an item: the frame is the pick's) or JUMP (BUSY, and the
    *         caller jumps to item() now, or skip()s it when there is nowhere to stand)
    */
   public static int step(Spec s, Char me, long now, boolean yield) {
      if (!mayAct(s) || wire.stopped()) {
         return NONE;
      }

      if (current != null && currentSpec != s) {
         drop(); // another feature's pick: it stopped or lost the body
      }

      if (yield) {
         return NONE;
      }

      prune();
      for (int n = 0; n < 2; n++) { // a pick that ended goes straight on to the next item
         if (current == null && !choose(s, me, now)) {
            autoBatch = false; // MOD DP 250 stays where the last item was

            return NONE;
         }

         ItemMap it = current;
         if (!GameScr.vItemMap.contains(it)) {
            s.gone++; // picked (ours or by the server's answer to someone), or expired
            drop();
            continue;
         }

         if (!wanted(it, s.useList) || !bagTakes(me, it) || s == AUTO && full(me, it)) {
            drop(); // the lists or the bag changed: not now, maybe later
            continue;
         }

         long since = lastPacketAt < 0L ? Long.MAX_VALUE : now - lastPacketAt;
         int a = s == AUTO ? actDp(it.x - me.cx, it.y - me.cy, tries, now - startedAt, since)
            : act(it.x - me.cx, it.y - me.cy, tries, now - startedAt, since);
         if (a == TELEPORT) {
            if (teleAt < 0L || now - teleAt > DP_TELE_MS) {
               teleAt = now;
               wire.teleport(me, it.x, it.y);
            }

            return BUSY;
         }

         if (a == LEAVE) {
            skip(it);
            continue;
         }

         if (a == PICK) {
            wire.pick(it.itemMapID);
            lastPacketAt = now;
            tries++;
            s.sent++;
            s.sentAt = now;
            lastSender = s;
         } else if (a == WALK) {
            if (s.jump && CombatCore.quick()) {
               return JUMP;
            }

            MovePoint p = me.currentMovePoint;
            if (p == null || p.xEnd != it.x || p.yEnd != it.y) {
               me.currentMovePoint = new MovePoint(it.x, it.y); // the stock walk, as a tap on the ground
            }
         }

         return BUSY;
      }

      return current != null ? BUSY : NONE;
   }

   /** Auto nhặt (anhat), every frame from ModControl.tick: in game, alive, not at home, no stock map trip running. */
   public static void tick(long now) {
      Char me = Char.myCharz();
      if (!AutoPick.isAutoPick || TileMap.mapID == me.cgender + 21 || GoBackTask.busy() || !mayAct(AUTO)) {
         stop(AUTO); // a trip or an owner took the body: the item is let go, not timed out and left for good
         return;
      }

      step(AUTO, me, now, false);
   }

   /** s stops picking (its feature went off): its item is let go, not left; Auto nhặt does not walk back. */
   public static void stop(Spec s) {
      if (currentSpec == s) {
         drop();
      }

      if (s == AUTO) {
         autoBatch = false;
      }
   }

   /** Game thread (EventBus PICKED): a confirmed pick of ours soon after a feature's packet is that feature's. */
   public static void onPicked(long now) {
      if (lastSender != null && lastSender.sentAt >= 0L && now - lastSender.sentAt <= GOT_MS) {
         lastSender.got++;
      }
   }

   /** The item being picked, or null. */
   public static ItemMap item() {
      return current;
   }

   /** The item s is picking, -1 when none. */
   public static int itemId(Spec s) {
      return current != null && currentSpec == s ? current.itemMapID : -1;
   }

   /** When s's current pick started (its first step), -1 when it picks nothing. */
   public static long startedAt(Spec s) {
      return current != null && currentSpec == s ? startedAt : -1L;
   }

   /** Whether any feature walks to or picks an item now (Up đệ Kaioken waits). */
   public static boolean busy() {
      return current != null;
   }

   /** Leaves the item with this id for as long as it lies there (a jump to it refused, nowhere to stand by it). */
   public static void skip(int itemMapId) {
      for (int i = 0; i < GameScr.vItemMap.size(); i++) {
         ItemMap it = (ItemMap)GameScr.vItemMap.elementAt(i);
         if (it.itemMapID == itemMapId) {
            skip(it);
            return;
         }
      }
   }

   private static void skip(ItemMap it) {
      skipped.put(it, Boolean.TRUE);
      if (current == it) {
         drop();
      }
   }

   private static void drop() {
      current = null;
      currentSpec = null;
   }

   /** Items no longer on the ground leave the skip set (picked, or gone with the map or zone). */
   private static void prune() {
      if (skipped.isEmpty()) {
         return;
      }

      Vector gone = new Vector();
      for (Enumeration e = skipped.keys(); e.hasMoreElements();) {
         Object it = e.nextElement();
         if (!GameScr.vItemMap.contains(it)) {
            gone.addElement(it);
         }
      }

      for (int i = 0; i < gone.size(); i++) {
         skipped.remove(gone.elementAt(i));
      }
   }

   /** The next item for s: ours before free ones, then the nearest. */
   private static boolean choose(Spec s, Char me, long now) {
      ItemMap best = null;
      long bestD = 0L;
      boolean bestOwn = false;
      for (int i = 0; i < GameScr.vItemMap.size(); i++) {
         ItemMap it = (ItemMap)GameScr.vItemMap.elementAt(i);
         if (it == null || it.playerId != me.charID && it.playerId != -1 && !(s == AUTO && pickOthers)
            || skipped.containsKey(it)) {
            continue;
         }

         long dx = it.x - me.cx;
         long dy = it.y - me.cy;
         long d = dx * dx + dy * dy;
         int reach = s == AUTO && pickAll ? Integer.MAX_VALUE / 2 : s.reach; // Nhặt toàn map (MOD DP 250)
         boolean in = s.round ? d <= (long)reach * reach : Math.abs(dx) <= reach && Math.abs(dy) <= reach;
         if (!in || !wanted(it, s.useList) || !bagTakes(me, it) || s == AUTO && full(me, it) || FarmEngine.nearWaypoint(it.x, it.y)) {
            continue;
         }

         boolean own = it.playerId == me.charID;
         if (best == null || own && !bestOwn || own == bestOwn && d < bestD) {
            best = it;
            bestD = d;
            bestOwn = own;
         }
      }

      if (best == null) {
         return false;
      }

      if (s == AUTO && !autoBatch) {
         autoBatch = true;
         returnX = me.cx;
         returnY = me.cy;
      }

      current = best;
      currentSpec = s;
      tries = 0;
      startedAt = now;
      return true;
   }

   /** Money (xu, ngọc, ngọc khoá: ITEMMAP_MYPICK adds it to the purse) needs no bag slot. */
   static boolean money(int templateType) {
      return templateType == 9 || templateType == 10 || templateType == 34;
   }

   /** A free bag slot, or money. */
   private static boolean bagTakes(Char me, ItemMap it) {
      if (it.template != null && money(it.template.type)) {
         return true;
      }

      if (me.arrItemBag == null) {
         return false;
      }

      for (int i = 0; i < me.arrItemBag.length; i++) {
         if (me.arrItemBag[i] == null) {
            return true;
         }
      }

      return false;
   }

   /** Auto nhặt with its list: the bag holds a full stack of the item already. */
   private static boolean full(Char me, ItemMap it) {
      if (pickOnly.length == 0 || it.template == null || me.arrItemBag == null) {
         return false;
      }

      int n = 0;
      Item[] bag = me.arrItemBag;
      for (int i = 0; i < bag.length; i++) {
         if (bag[i] != null && bag[i].template != null && bag[i].template.id == it.template.id) {
            n += bag[i].quantity;
         }
      }

      return n >= STACK;
   }

   /** pickids / nopickids from the manager (null keeps that list). */
   public static void setLists(int[] only, int[] never) {
      if (only != null) pickOnly = only;
      if (never != null) pickNever = never;
   }

   /** Whether "Item cần auto nhặt" lists any item. */
   public static boolean hasList() {
      return pickOnly.length > 0;
   }

   /** Whether "Item cần auto nhặt" lists this item template. */
   public static boolean listed(int templateId) {
      int[] only = pickOnly;
      for (int i = 0; i < only.length; i++) {
         if (only[i] == templateId) return true;
      }

      return false;
   }

   /** Not on the never list and, with useList and a list set, on it. */
   public static boolean wanted(ItemMap it, boolean useList) {
      int id = it.template != null ? it.template.id : -1;
      int[] never = pickNever;
      for (int i = 0; i < never.length; i++) {
         if (never[i] == id) return false;
      }

      return !useList || pickOnly.length == 0 || listed(id);
   }
}
