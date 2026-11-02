package nro.hook.farm;

import java.util.Hashtable;

import nro.hook.combat.BossAttack;
import nro.hook.core.Body;
import nro.hook.core.EventBus;
import nro.hook.core.GoBackTask;
import nro.hook.core.PickCore;
import nro.hook.core.Travel;
import nro.hook.core.Values;
import nro.hook.core.ZoneCore;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.net.Cmd;
import nro.screen.GameScr;

/**
 * Đi săn boss được thông báo (bosshunt, FEATURES.md 2.4, C6, proposals 2.3; off by default): when the server's 93
 * (CHAT_VIP) says "BOSS X vừa xuất hiện tại <map>" with X in "Boss cần auto đánh" (bossnames), the character goes to
 * that map as a trip (Travel under Body.TRIP, the capsule as Phương tiện allows), looks through its zones (ZoneCore as
 * a hunter: one 29 right before each choice, 5 s between zone changes, at most ZONES zones, full ones skipped), and
 * once the boss is in the zone lets akb's owner (BossAttack, Body.AKB) fight it, even with akb itself off. Its own
 * claim (Body.BOSSHUNT: below HomeHeal and the trips, above akb and Tàn sát) holds Tàn sát and the others aside only
 * while it scans or picks, never while the boss is there. After the kill it picks its own drops (PickCore) for
 * LOOT_MS; then, or when the zones are done without the boss, the kill notice came, or TRIP_MS passed, Go back
 * (GoBackTask, as gb says) takes us back to where we were. Not while the event hunter runs. Off (Dừng tất cả too)
 * ends a hunt at once. Game thread only.
 */
public final class BossHunt {
   public static final String[] KEYS = {"bosshunt"};
   static final String WHO = "bosshunt";
   /** Its trips (Travel) are a trip like any other (Body.TRIP). */
   static final String TRIP_WHO = "bosshunt.go";
   static final int ZONES = 15;
   static final long TRIP_MS = 600000L;
   static final long SETTLE_MS = 1500L;
   static final long LOOT_MS = 4000L;

   static final int IDLE = 0;
   static final int GO = 1;
   static final int SCAN = 2;
   static final int FIGHT = 3;
   static final int LOOT = 4;

   private static boolean enabled;
   static int step = IDLE;
   private static String boss = "";
   private static int map = -1;
   private static long startedAt;
   private static long stepAt;
   private static int fromMap = -1;
   private static int fromZone = -1;
   private static int fromX = -1;
   private static int fromY = -1;
   private static int scanZone = -1;
   private static long zoneAt;
   private static final Hashtable visited = new Hashtable();
   /** The boss akb fights now, to tell its death from its leaving. */
   private static Char fought;
   private static String state = "";
   private static boolean wired;
   /** Own and free drops within 120 px, as "Item cần auto nhặt" says, a jump to one under TDLT. */
   static final PickCore.Spec PICK = new PickCore.Spec(WHO, 120, false, true, true);

   private BossHunt() {
   }

   /** The claim while it scans or picks; never while the boss is in the zone (akb fights) nor while evhunt runs. */
   static {
      Body.claim(WHO, Body.BOSSHUNT, new Body.Owner() {
         public boolean wants() {
            return enabled && !EventHunter.running()
               && (step == SCAN && BossAttack.bossInZone() == null || step == LOOT);
         }

         public void onPreempt(String by) {
            Char.myCharz().currentMovePoint = null;
         }
      });
   }

   public static String get(String key) {
      return Values.bool(enabled);
   }

   public static String set(String key, String value) {
      boolean on = Values.on(value);
      boolean listed = TaiptMod.bossNames != null && TaiptMod.bossNames.trim().length() > 0;
      enabled = on && listed; // an empty list would match every boss (BossInfo.isWatchedBoss)
      if (!enabled && step != IDLE) {
         finish("dừng", false);
      }

      return on && !listed ? "need:danh sách boss" : "ok";
   }

   /** A hunt runs: the zone is ours to choose (ZoneCore hunter rank). */
   public static boolean hunting() {
      return enabled && step != IDLE;
   }

   /**
    * "BOSS X vừa xuất hiện tại Y" (any case, a leading "!", extra spaces, a trailing "." or "khu N") as {X, Y}, or
    * null for any other text. Pure.
    */
   static String[] parse(String text) {
      String t = clean(text);
      String low = t.toLowerCase();
      int at = low.indexOf(" vừa xuất hiện tại ");
      if (!low.startsWith("boss ") || at < 5) {
         return null;
      }

      String name = t.substring(5, at).trim();
      String where = t.substring(at + " vừa xuất hiện tại ".length()).trim();
      int khu = where.toLowerCase().indexOf(" khu");
      if (khu > 0) {
         where = where.substring(0, khu).trim();
      }

      while (where.length() > 0 && ".!,;".indexOf(where.charAt(where.length() - 1)) >= 0) {
         where = where.substring(0, where.length() - 1).trim();
      }

      return name.length() > 0 && where.length() > 0 ? new String[] {name, where} : null;
   }

   /** Whether the text tells that this boss was killed ("BOSS X vừa bị ... tiêu diệt", "... đã tiêu diệt X"). Pure. */
   static boolean killed(String text, String bossName) {
      String low = clean(text).toLowerCase();
      return bossName.length() > 0 && low.indexOf("tiêu diệt") >= 0 && low.indexOf(bossName.toLowerCase()) >= 0
         && low.indexOf("xuất hiện") < 0;
   }

   private static String clean(String text) {
      String t = text == null ? "" : text.trim();
      while (t.startsWith("!")) {
         t = t.substring(1).trim();
      }

      StringBuffer b = new StringBuffer();
      for (int i = 0; i < t.length(); i++) {
         char c = t.charAt(i);
         if (c != ' ' || b.length() == 0 || b.charAt(b.length() - 1) != ' ') {
            b.append(c);
         }
      }

      return b.toString();
   }

   /**
    * The map of a notice's map name: the first map of exactly that name (any case), else the longest map name of at
    * least 4 letters the text holds; -1 none. Pure.
    */
   static int mapFor(String name, String[] mapNames) {
      if (name == null || mapNames == null) {
         return -1;
      }

      String n = name.trim().toLowerCase();
      for (int i = 0; i < mapNames.length; i++) {
         if (mapNames[i] != null && mapNames[i].trim().toLowerCase().equals(n)) {
            return i;
         }
      }

      int best = -1;
      int bestLen = 3;
      for (int i = 0; i < mapNames.length; i++) {
         String m = mapNames[i] != null ? mapNames[i].trim().toLowerCase() : "";
         if (m.length() > bestLen && n.indexOf(m) >= 0) {
            best = i;
            bestLen = m.length();
         }
      }

      return best;
   }

   /**
    * Whether a boss name is in bossnames (";" separated, any case). Unlike BossInfo.isWatchedBoss, an empty entry
    * ("Broly;", "a;;b") matches nothing: here a match is a trip across maps. Pure.
    */
   static boolean watched(String name, String list) {
      if (name == null || list == null) {
         return false;
      }

      String n = name.toLowerCase();
      int from = 0;
      while (from <= list.length()) {
         int end = list.indexOf(';', from);
         if (end < 0) end = list.length();
         String t = list.substring(from, end).trim().toLowerCase();
         if (t.length() > 0 && n.indexOf(t) >= 0) {
            return true;
         }

         from = end + 1;
      }

      return false;
   }

   /** One server notice (93, also -25 and 94): a hunt to start, or the end of ours. */
   static void onNotice(String text, long now) {
      if (!enabled) {
         return;
      }

      if (step != IDLE) {
         if (killed(text, boss)) {
            finish("boss đã bị hạ", true);
         }

         return;
      }

      String[] p = parse(text);
      if (p == null || !watched(p[0], TaiptMod.bossNames)) {
         return;
      }

      int m = mapFor(p[1], TileMap.mapNames);
      if (m < 0) {
         state = "need:không biết map " + p[1];
         return;
      }

      if (EventHunter.running() || TaiptMod.isMeDead() || Body.busyAt(Body.TRIP) || Body.busyAt(Body.HOME)) {
         state = "bỏ qua " + p[0] + ": đang bận";
         return;
      }

      Char me = Char.myCharz();
      boss = p[0];
      map = m;
      startedAt = now;
      fromMap = TileMap.mapID;
      fromZone = TileMap.zoneID;
      fromX = me.cx;
      fromY = me.cy;
      visited.clear();
      scanZone = -1;
      fought = null;
      BossAttack.hunt = true;
      to(TileMap.mapID == m ? SCAN : GO, now);
   }

   public static void tick() {
      if (!wired) {
         wired = true;
         EventBus.Listener l = new EventBus.Listener() {
            public void on(EventBus.Event e) {
               if (e.obj instanceof String) {
                  onNotice((String)e.obj, System.currentTimeMillis());
               }
            }
         };
         EventBus.listen(Cmd.CHAT_VIP, l);
         EventBus.listen(EventBus.SERVER_TEXT, l);
      }

      if (step == IDLE) {
         return;
      }

      long now = System.currentTimeMillis();
      if (now - startedAt > TRIP_MS) {
         finish("hết " + TRIP_MS / 60000L + " phút", true);
         return;
      }

      if (EventHunter.running()) {
         finish("Săn boss sự kiện đang chạy", true);
         return;
      }

      if (TaiptMod.isMeDead()) {
         finish("chết", true); // Go back: home by its one -15, then to where the hunt started (not the boss map)
         return;
      }

      if (step == GO) {
         if (!Body.claim(TRIP_WHO, Body.TRIP)) {
            state = "chờ " + Body.ownerAt(Body.TRIP);
            return;
         }

         String r = Travel.to(map);
         if (r.equals("ok")) {
            Body.release(TRIP_WHO);
            to(SCAN, now);
         } else if (!r.equals("go")) {
            finish(r, true);
         } else {
            state = "đi tới map " + map + " (" + boss + ")";
         }

         return;
      }

      if (Char.isLoadingMap || Char.ischangingMap) {
         return;
      }

      if (TileMap.mapID != map) {
         finish("đã rời map " + map, true);
         return;
      }

      if (step == SCAN || step == FIGHT) {
         Char c = BossAttack.bossInZone();
         if (c != null) {
            fought = c;
            if (step != FIGHT) to(FIGHT, now);
            state = "đánh " + c.cName + " khu " + TileMap.zoneID;
            return;
         }

         if (step == FIGHT) {
            Char f = fought;
            boolean gone = f == null || GameScr.vCharInMap == null || !GameScr.vCharInMap.contains(f);
            if (f != null && (f.cHP <= 0L || gone && f.cHPFull > 0L && f.cHP * 20L <= f.cHPFull)) {
               to(LOOT, now); // dead: our drops, then back
               return;
            }

            to(SCAN, now); // it left: look again
         }

         scan(now);
         return;
      }

      if (step == LOOT) {
         boolean picking = FarmEngine.pick(PICK, Char.myCharz(), now, false);
         long in = now - stepAt;
         if (in < LOOT_MS || picking && in < 3L * LOOT_MS) { // a pick under way may end, for a while
            state = "nhặt đồ";
            return;
         }

         finish("ok", true);
      }
   }

   /** Settled in a zone without the boss: the next zone (ZoneCore as a hunter), or the end after ZONES zones. */
   private static void scan(long now) {
      if (scanZone != TileMap.zoneID) {
         scanZone = TileMap.zoneID;
         zoneAt = now;
         visited.put(new Integer(TileMap.zoneID), Boolean.TRUE);
      }

      if (ZoneCore.busy() || now - zoneAt < SETTLE_MS) {
         state = "dò khu " + TileMap.zoneID;
         return;
      }

      int failed = ZoneCore.takeFailedZone();
      if (failed >= 0) {
         visited.put(new Integer(failed), Boolean.TRUE);
      }

      if (visited.size() >= ZONES) {
         finish("không thấy " + boss + " sau " + visited.size() + " khu", true);
         return;
      }

      if (!ZoneCore.listFresh(now)) {
         ZoneCore.askList(now); // the 29 right before the choice (E15)
         state = "danh sách khu";
         return;
      }

      GameScr g = GameScr.gI();
      int z = EventHunter.nextZone(g.zones, g.numPlayer, g.maxPlayer, TileMap.zoneID, null, visited, 0);
      if (z < 0) {
         finish("không thấy " + boss + " ở map " + map, true);
         return;
      }

      visited.put(new Integer(z), Boolean.TRUE);
      if (ZoneCore.join(z, ZoneCore.HUNT)) {
         state = "sang khu " + z;
         zoneAt = now;
      }
   }

   private static void to(int s, long now) {
      step = s;
      stepAt = now;
   }

   /** The hunt ends: claims let go, and Go back (as gb says) takes us to where the hunt started. */
   private static void finish(String why, boolean goBack) {
      if (step == GO) {
         Travel.stop();
      }

      PickCore.stop(PICK);
      Body.release(TRIP_WHO);
      step = IDLE;
      BossAttack.hunt = false;
      fought = null;
      state = why.equals("ok") ? "" : why;
      // only while Go back is on: a resume under gb 0 would stay wanted and fire once gb is turned on later
      if (goBack && GoBackTask.mode() != 0 && fromMap >= 0
         && (TaiptMod.isMeDead() || TileMap.mapID != fromMap || TileMap.zoneID != fromZone)) {
         GoBackTask.resume(fromMap, fromZone, fromX, fromY);
      }

      fromMap = -1;
   }

   public static void report(Hashtable h) {
      if (enabled || state.length() > 0) {
         h.put("bosshunt.state", step == IDLE ? state : boss + ": " + state);
      }
   }
}
