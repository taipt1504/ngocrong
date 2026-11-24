package nro.hook.core;

import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;

/**
 * A hung map change: the client still waits for one (Char.ischangingMap, set by the stock map/zone change and by
 * MAP_CLEAR) WAIT_MS with no map load running and the character alive. The stock lock is then cleared, as the client's
 * own Menu.closeAll does (ischangingMap, isLockKey, the wait dialog); until then the stock client sends no move (-7),
 * so the mod that drives the character stands still (docs/control-manager/features/movement.md, WAIT_MAP). Run E1 of
 * bench-2026-11-02.md: 180 s in a trip, then 5.3 min of the event hunter's zone scan. Only the mods that drive the
 * character look (Travel.to, the event hunter, Tàn sát), every frame; the stock client alone is left as it is.
 * Game thread only.
 */
public final class MapChange {
   static final long WAIT_MS = 20000L;
   /**
    * Not looked at for this long (no mod drove the character): the wait counts again from the next look. The callers
    * look every frame; 5 s rides out a slow frame and stays far below WAIT_MS.
    */
   static final long LOOK_GAP_MS = 5000L;
   private static final boolean TRACE = "true".equals(System.getProperty("nro.farmtrace"));

   /** Since when the client waits for a map change (-1 not), the last look, the hung changes cleared. */
   private static long since = -1L;
   private static long lookedAt;
   private static int unlocks;

   private MapChange() {
   }

   /**
    * One look, from a mod that drives the character (by: its name, for the trace).
    * @return true when a hung map change was just cleared
    */
   public static boolean guard(long now, String by) {
      boolean waiting = Char.ischangingMap && !Char.isLoadingMap && !TaiptMod.isMeDead();
      since = since(since, lookedAt, now, waiting);
      lookedAt = now;
      if (!hung(now, since)) {
         return false;
      }

      if (TRACE) System.out.println("[mapchange] " + now + " unlock by " + by + " m" + TileMap.mapID + " z"
         + TileMap.zoneID + " after " + (now - since) + " ms");
      Char.ischangingMap = false;
      Char.isLockKey = false;
      nro.ui.InfoDlg.hide();
      since = -1L;
      unlocks++;
      return true;
   }

   /** Since when the wait runs after a look at now (-1: not waiting); a gap in the looks starts it over. Pure. */
   static long since(long since, long lookedAt, long now, boolean waiting) {
      if (!waiting) {
         return -1L;
      }

      return since < 0L || now - lookedAt > LOOK_GAP_MS ? now : since;
   }

   /** The client has waited WAIT_MS for a map change (since: -1 not waiting). Pure. */
   static boolean hung(long now, long since) {
      return since >= 0L && now - since >= WAIT_MS;
   }

   /** Ms the current wait has run, -1 when none. */
   static long waited(long now) {
      return since >= 0L ? now - since : -1L;
   }

   static int unlocks() {
      return unlocks;
   }

   /** Map load retry (MOD DP 250): since when the map loads, the last retry, retries made. */
   private static long loadSince = -1L;
   private static long loadAskedAt;
   private static int loadAsks;
   static final long LOAD_RETRY_MS = 1000L;
   static final int LOAD_ASKS_TO_REJOIN = 10;
   static final int LOAD_NONE = 0;
   static final int LOAD_TEMPLATE = 1;
   static final int LOAD_REJOIN = 2;

   /**
    * A map load that hangs (MOD DP 250 ProxySocket): every LOAD_RETRY_MS of loading, ask the map template again; after
    * LOAD_ASKS_TO_REJOIN asks, ask for the same zone again. Pure.
    */
   static int loadRetry(long since, long askedAt, int asks, long now) {
      if (since < 0L || now - since < LOAD_RETRY_MS || now - askedAt < LOAD_RETRY_MS) return LOAD_NONE;
      return asks >= LOAD_ASKS_TO_REJOIN ? LOAD_REJOIN : LOAD_TEMPLATE;
   }

   /** Every frame (ModControl). */
   public static void loadTick(long now) {
      if (!Char.isLoadingMap || TaiptMod.isMeDead()) {
         loadSince = -1L;
         loadAsks = 0;
         return;
      }

      if (loadSince < 0L) {
         loadSince = now;
         loadAskedAt = now;
      }

      int a = loadRetry(loadSince, loadAskedAt, loadAsks, now);
      if (a == LOAD_TEMPLATE) {
         loadAskedAt = now;
         loadAsks++;
         nro.net.Service.gI().requestMaptemplate(TileMap.mapID);
      } else if (a == LOAD_REJOIN) {
         loadAskedAt = now;
         loadAsks = 0;
         ZoneCore.join(TileMap.zoneID, ZoneCore.ASK);
      }
   }
}
