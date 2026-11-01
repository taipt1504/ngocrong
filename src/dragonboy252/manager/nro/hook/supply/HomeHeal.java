package nro.hook.supply;

import java.util.Hashtable;
import nro.hook.farm.FarmEngine;
import nro.map.MovePoint;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.mod.xmap.XMap;
import nro.model.Char;
import nro.model.ItemMap;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * At home (map cgender + 21) without full HP or KI, picks the Đùi gà nướng lying on the floor first (the game's tip:
 * it heals 100 % HP and KI; e4 trace, Nhà Moori: template 74, no owner). Back home after "Về nhà" a character would
 * otherwise set off again at 1 HP. While it does, every trip (Travel), the event hunter and Go back wait (busy).
 * Teleports with TDLT, else walks as a player. Game thread only.
 */
public final class HomeHeal {
   static final int CHICKEN = 74;
   /** The chicken comes with the map; this long after arriving without one, nothing is waited for. */
   private static final long ARRIVE_WAIT_MS = 5000L;
   private static final boolean TRACE = "true".equals(System.getProperty("nro.farmtrace"));
   private static long tracedAt;
   private static final long PICK_RETRY_MS = 1000L;
   /** One chicken not picked in this long is left for this visit. */
   private static final long GIVE_UP_MS = 10000L;
   private static final int PICK_REACH_PX = 40;
   private static final long TELE_GAP_MS = 400L;

   private static boolean busy;
   private static long arrivedAt;
   private static int itemId = -1;
   private static boolean tracking;
   private static long itemSince, pickAt, teleAt;
   private static final Hashtable given = new Hashtable();

   private HomeHeal() {
   }

   /** Picking the chicken: trips and the hunter wait. */
   public static boolean busy() {
      return busy;
   }

   /** The home chicken: template 74, nobody's or ours. */
   static boolean isChicken(int templateId, int owner, int me) {
      return templateId == CHICKEN && (owner == -1 || owner == me);
   }

   public static void tick() {
      busy = false;
      Char me = Char.myCharz();
      boolean home = TileMap.mapID == me.cgender + 21;
      long now = System.currentTimeMillis();
      ItemMap it = home ? chicken(me) : null;
      if (TRACE && home && now - tracedAt >= 1000L) {
         tracedAt = now;
         StringBuffer b = new StringBuffer("[hometrace] ").append(now).append(" m").append(TileMap.mapID).append(" hp=")
            .append(me.cHP).append('/').append(me.cHPFull).append(" mp=").append(me.cMP).append('/').append(me.cMPFull)
            .append(" me=").append(me.cx).append(',').append(me.cy).append(" st=").append(me.statusMe).append(" load=")
            .append(Char.isLoadingMap).append(" items=");
         for (int i = 0; i < GameScr.vItemMap.size(); i++) {
            ItemMap m = (ItemMap)GameScr.vItemMap.elementAt(i);
            if (m != null && m.template != null) b.append(m.template.id).append('#').append(m.itemMapID).append('@').append(m.x).append(',').append(m.y).append('o').append(m.playerId).append(' ');
         }

         System.out.println(b.append(" chicken=").append(it != null ? it.itemMapID : -1));
      }

      if (TaiptMod.isMeDead() || Char.isLoadingMap || !home) {
         arrivedAt = 0L;
         tracking = false; // hunt run 4: a chicken seen at once as tried for long (a stale or -1 id) was given up
         given.clear();
         return;
      }

      if (arrivedAt == 0L) arrivedAt = now;
      if (me.cHP >= me.cHPFull && me.cMP >= me.cMPFull) {
         return;
      }

      if (it == null) {
         busy = now - arrivedAt < ARRIVE_WAIT_MS;
         return;
      }

      if (!tracking || it.itemMapID != itemId) {
         tracking = true;
         itemId = it.itemMapID;
         itemSince = now;
      } else if (now - itemSince > GIVE_UP_MS) {
         given.put(new Integer(itemId), Boolean.TRUE);
         return;
      }

      busy = true;
      if (XMap.isRunning) XMap.finish(); // Go back's walk out
      GameScr.gI().auto = 0;
      if (Math.abs(me.cx - it.x) <= PICK_REACH_PX && Math.abs(me.cy - it.y) < PICK_REACH_PX) {
         me.currentMovePoint = null;
         if (now - pickAt >= PICK_RETRY_MS) {
            Service.gI().pickItem(it.itemMapID);
            pickAt = now;
         }
      } else if (FarmEngine.teleporting()) {
         me.currentMovePoint = null;
         if (now - teleAt >= TELE_GAP_MS && me.statusMe != FarmEngine.ST_RESET) {
            FarmEngine.teleportToward(me, it.x, it.y, now);
            teleAt = now;
         }
      } else if (me.currentMovePoint == null || me.currentMovePoint.xEnd != it.x) {
         me.currentMovePoint = new MovePoint(it.x, it.y); // a tap on it
      }
   }

   private static ItemMap chicken(Char me) {
      for (int i = 0; i < GameScr.vItemMap.size(); i++) {
         ItemMap it = (ItemMap)GameScr.vItemMap.elementAt(i);
         if (it != null && it.template != null && isChicken(it.template.id, it.playerId, me.charID)
            && !given.containsKey(new Integer(it.itemMapID))) {
            return it;
         }
      }

      return null;
   }
}
