package nro.hook.core;

import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Mob;
import nro.net.Session_ME;
import nro.screen.GameScr;

/**
 * A session that stays connected but no longer answers (run S1, bench-2026-11-02.md): bytes kept coming, so the
 * manager's "nothing received" check never fired, but from 00:27 no mob update, no map change, no zone change and no
 * -15 got an answer, and what came in parsed as garbage (a power of 1.7e18, a death at 8333/10151, UTFDataFormat).
 * Link closes such a session and takes the client the way a real drop does (mSystem.onDisconnected: the "Máy chủ tắt
 * hoặc mất sóng" dialog, back to the login screen; Session_ME.close alone clears connected first, so the collector
 * thread never reports the drop), and the manager's auto login takes the character back in (Go back returns to the
 * spot). It closes on the first of:
 * - HUNG map change waits in a row (MapChange cleared them, 20 s each) with no map loaded in between;
 * - dead and TOWN -15 sent (DeadHome) with no answer RETRY_MS after the last;
 * - Tàn sát with no mob alive in the map for EMPTY_MS, or with UNANSWERED attack packets out and no mob HP, mob death
 *   or exp for DEAF_MS (run T10d, Vũ trụ 4: 4 min of attacks at "live" mobs whose HP, like ours, never moved again
 *   while the session stayed connected): a zone list asked (ZoneCore, no panel) and not answered within PROBE_MS,
 *   PROBES times; an answered one starts the wait over. Only in a map where a zone list was answered
 *   before (a map with one zone or an instance, where mobs do not come back, may not answer one).
 * - a map load that never ends: Char.isLoadingMap on the game screen for LOAD_HUNG_MS (user report 2026-11-05,
 *   Rừng băng: the map's tiles drawn as outlines, no character, no mob, no info bar, no skill bar, for good; every
 *   other guard skips a loading map, and ManagerHook's in-game work does not run, so nothing ever ended it).
 * At most once per GAP_MS. Game thread only.
 */
public final class Link {
   static final int HUNG = 3;
   static final int TOWN = 3;
   static final long EMPTY_MS = 45000L;
   static final long PROBE_MS = 15000L;
   static final int PROBES = 2;
   static final long GAP_MS = 300000L;
   static final long LOAD_HUNG_MS = 45000L;
   static final int UNANSWERED = 10;
   static final long DEAF_MS = 20000L;

   private static int unlocksAtLoad = -1;
   private static int mapSeen = -1;
   private static long mapSince;
   private static int zoneSeen = -1;
   private static long emptySince = -1L;
   private static long probeAt;
   private static int probesLost;
   /** Mobs were seen in this map: an empty mob list later is a map that never loaded, not a map without mobs. */
   private static boolean mapHadMobs;
   private static int answers = -1;
   private static long answerAt;
   private static int packetsAtAnswer;
   private static long closedAt = -GAP_MS;
   /** Since when the game screen shows a map load (-1 not loading). */
   private static long loadingSince = -1L;
   private static int closes;
   private static String why = "";

   private Link() {
   }

   /**
    * Why to close the session now, "" to keep it. Pure.
    * @param hung          hung map changes cleared since the last map load
    * @param townUnanswered dead, TOWN -15 sent and the last one RETRY_MS ago
    * @param lost          zone lists asked and not answered in a row
    */
   static String verdict(int hung, boolean townUnanswered, int lost) {
      if (hung >= HUNG) return hung + " lần đổi map không được trả lời";
      if (townUnanswered) return TOWN + " lần Về nhà không được trả lời";
      if (lost >= PROBES) return lost + " lần hỏi danh sách khu không được trả lời";
      return "";
   }

   /** Dead with TOWN -15 out and none answered RETRY_MS after the last. Pure. */
   static boolean townUnanswered(boolean dead, int asks, long sinceAsked) {
      return dead && asks >= TOWN && sinceAsked >= DeadHome.RETRY_MS;
   }

   /** A close is allowed: GAP_MS since the last. Pure. */
   static boolean mayClose(long now, long lastClosedAt) {
      return now - lastClosedAt >= GAP_MS;
   }

   /** The map load has run LOAD_HUNG_MS on the game screen. Pure. */
   static boolean loadHung(long since, long now) {
      return since >= 0L && now - since >= LOAD_HUNG_MS;
   }

   /** Every frame, in game or loading (gameScreen: the game screen is current): a map load that never ends closes. */
   public static void loadTick(boolean gameScreen) {
      long now = System.currentTimeMillis();
      if (!gameScreen || !Char.isLoadingMap) {
         loadingSince = -1L;
         return;
      }

      if (loadingSince < 0L) {
         loadingSince = now;
      }

      if (loadHung(loadingSince, now) && mayClose(now, closedAt)) {
         close(now, "tải map " + (now - loadingSince) / 1000L + " s không xong");
         loadingSince = -1L;
      }
   }

   public static void tick() {
      long now = System.currentTimeMillis();
      if (TileMap.mapID != mapSeen) {
         mapSince = now;
      }

      if (Char.isLoadingMap || TileMap.mapID != mapSeen || TileMap.zoneID != zoneSeen || unlocksAtLoad < 0) {
         if (TileMap.mapID != mapSeen) {
            mapHadMobs = false;
         }

         mapSeen = TileMap.mapID;
         zoneSeen = TileMap.zoneID;
         unlocksAtLoad = MapChange.unlocks();
         emptySince = -1L;
         probeAt = 0L;
         probesLost = 0;
      }

      probe(now);
      String w = verdict(MapChange.unlocks() - unlocksAtLoad,
         townUnanswered(TaiptMod.isMeDead(), DeadHome.asks(), DeadHome.sinceAsked(now)), probesLost);
      if (w.length() == 0 || !mayClose(now, closedAt)) {
         return;
      }

      close(now, w);
   }

   /** Closes the session the way a real drop does, with the reason w (the manager's auto login takes us back). */
   private static void close(long now, String w) {
      Session_ME session = Session_ME.gI();
      if (session == null || !session.isConnected()) {
         return;
      }

      System.out.println("[login] " + now + " the server answers nothing (" + w + "): closing");
      NetTrace.dumpNow("link: " + w); // the frames before the close (-Dnro.nettrace=true)
      closedAt = now;
      closes++;
      why = w;
      unlocksAtLoad = MapChange.unlocks();
      emptySince = -1L;
      probeAt = 0L;
      probesLost = 0;
      session.close();
      nro.util.mSystem.onDisconnected(true);
   }

   /** Whether an empty zone may be probed: Tàn sát on, alive, no map change waited, a zone list answered in this map. Pure. */
   static boolean probeHere(boolean farm, boolean dead, boolean changing, boolean listedHere) {
      return farm && !dead && !changing && listedHere;
   }

   /** Attacks went out with no answer of the fight at all: sent packets since the last answer, how long ago it was. Pure. */
   static boolean deaf(int packetsSince, long sinceAnswer) {
      return packetsSince >= UNANSWERED && sinceAnswer >= DEAF_MS;
   }

   /** Tàn sát in a map with mobs and none alive EMPTY_MS, or attacking with no answer: is the server still there? */
   private static void probe(long now) {
      int a = EventBus.count(nro.net.Cmd.MOB_HP) + EventBus.count(nro.net.Cmd.NPC_DIE)
         + EventBus.count(nro.net.Cmd.PLAYER_UP_EXP);
      if (a != answers) {
         answers = a;
         answerAt = now;
         packetsAtAnswer = nro.hook.combat.CombatCore.packets();
      }

      boolean here = probeHere(nro.hook.farm.FarmEngine.running(), TaiptMod.isMeDead(), Char.ischangingMap,
         ZoneCore.listGotAt() >= mapSince);
      boolean empty = here && (noMobAlive()
         || deaf(nro.hook.combat.CombatCore.packets() - packetsAtAnswer, now - answerAt));
      if (!empty) {
         emptySince = -1L;
         probeAt = 0L;
         probesLost = 0;
         return;
      }

      if (emptySince < 0L) {
         emptySince = now;
      }

      if (probeAt > 0L) {
         if (ZoneCore.listGotAt() >= probeAt) {
            probeAt = 0L;
            probesLost = 0;
            emptySince = now; // answered: the server is there, the zone is only empty
         } else if (now - probeAt >= PROBE_MS) {
            probeAt = 0L;
            probesLost++;
         }

         return;
      }

      if (now - emptySince >= EMPTY_MS) {
         if (ZoneCore.listFresh(now)) {
            emptySince = now;
         } else {
            ZoneCore.askList(now);
            probeAt = now;
         }
      }
   }

   /**
    * No mob alive in a map with mobs. A mob list that stays empty in a map where mobs were seen counts too (user report
    * 2026-11-05, Rừng băng: the character stood still with no other player and no mob drawn, the zone never loaded).
    */
   private static boolean noMobAlive() {
      int mobs = 0;
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         if (m != null && !m.isMobMe) {
            mobs++;
            if (m.status != 0 && m.status != 1 && m.hp > 0) {
               mapHadMobs = true;
               return false;
            }
         }
      }

      if (mobs > 0) {
         mapHadMobs = true;
      }

      return emptyZone(mobs, mapHadMobs);
   }

   /** Pure part of noMobAlive: mobs listed and none alive, or none listed where there were. */
   static boolean emptyZone(int mobs, boolean mapHadMobs) {
      return mobs > 0 || mapHadMobs;
   }

   /** Sessions closed, and why the last one: the farm report. */
   public static int closes() {
      return closes;
   }

   public static String why() {
      return why;
   }
}
