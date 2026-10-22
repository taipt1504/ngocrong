package nro.hook.item;

import java.util.Hashtable;
import java.util.Random;

import nro.GameCanvas;
import nro.hook.core.ShopVisit;
import nro.hook.core.Travel;
import nro.hook.core.TripLock;
import nro.hook.core.Values;
import nro.hook.core.ZoneKeeper;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemObject;
import nro.net.Service;
import nro.screen.GameScr;
import nro.ui.Dialog;

/**
 * Sells listed items at the home-village shop when the bag runs full (features/items.md F25), the way a player
 * does: walk to the shop NPC, open its menu, pick "Cửa hàng", sell one item at a time and press YES on each
 * server confirmation, then walk back. The mod's version sells with no shop open and without waiting for the
 * confirmation. ItemGuard always applies. Game thread only.
 */
public final class SellTrip {
   private static final String LOCK = "sell";
   private static final long TRIP_GAP_MS = 60000L;
   private static final Random RANDOM = new Random();

   private static boolean enabled;
   private static int[] ids = new int[0];
   /** Start a trip when the bag has this many free slots or fewer. */
   private static int freeTrigger;
   private static int maxPerSession = 200;
   private static int sold;
   private static long goldGained;

   private static String step = "IDLE";
   private static String state = "";
   private static long stepAt;
   private static long lastTripEnd = -TRIP_GAP_MS;
   private static int returnMap = -1;
   private static int returnZone = -1;
   private static int pendingIndex = -1;
   private static int pendingTemplate = -1;
   private static long confirmDelay;
   private static long goldAtStart;
   private static ShopVisit visit;
   private static final java.util.Hashtable unsellable = new java.util.Hashtable();

   private SellTrip() {
   }

   private static void setEnabled(boolean on) {
      if (!on && enabled) {
         abort("tắt");
      }

      enabled = on;
      TaiptMod.filterItemEnabled = false; // the mod's shop-less sell / unscoped auto-confirm stays off
   }

   private static String state() {
      return enabled ? state : "";
   }

   public static void tick() {
      if (!enabled) {
         return;
      }

      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      if (step.equals("IDLE")) {
         if (TripLock.busy() || TaiptMod.isMeDead() || GameScr.gI().mobCapcha != null || sold >= maxPerSession
            || now - lastTripEnd < TRIP_GAP_MS || Item.getEmptyBagSlotCount() > freeTrigger || nextIndex(me) < 0) {
            if (sold >= maxPerSession) state = "need:đã bán " + sold + " món (giới hạn phiên)";
            return;
         }

         if (!TripLock.acquire(LOCK)) return;
         returnMap = TileMap.mapID;
         returnZone = TileMap.zoneID;
         goldAtStart = me.xu;
         visit = new ShopVisit(me.cgender * 7, me.cgender + 7); // home village shop: Bunma / Dende / Appule
         go("SHOP", now);
      }

      if (TaiptMod.isMeDead() || GameScr.gI().mobCapcha != null) {
         abort("chết hoặc captcha");
         return;
      }

      if (step.equals("SHOP")) {
         String r = visit.step();
         if (r.startsWith("need:")) {
            abort(r.substring(5));
         } else if (r.equals("ok")) {
            go("SELL", now);
         } else {
            state = "đi tới shop";
         }

         return;
      }

      if (step.equals("SELL")) {
         int idx = sold < maxPerSession ? nextIndex(me) : -1;
         if (idx < 0) {
            finishSelling(now);
            return;
         }

         pendingIndex = idx;
         pendingTemplate = me.arrItemBag[idx].template.id;
         Service.gI().saleItem((byte)0, (byte)1, (short)idx);
         confirmDelay = 400L + RANDOM.nextInt(500);
         state = "bán ô " + idx;
         go("CONFIRM", now);
         return;
      }

      if (step.equals("CONFIRM")) {
         Dialog d = GameCanvas.currentDialog;
         if (d != null && d.left != null && d.left.idAction == 3003 && d.left.p instanceof ItemObject
            && ((ItemObject)d.left.p).id == pendingIndex) {
            if (now - stepAt >= confirmDelay) {
               d.left.performAction(); // YES, with the type and index the server echoed
               go("WAIT_BAG", now);
            }

            return;
         }

         if (now - stepAt > 3000L) {
            unsellable.put(new Integer(pendingTemplate), Boolean.TRUE);
            go("SELL", now);
         }

         return;
      }

      if (step.equals("WAIT_BAG")) {
         Item it = me.arrItemBag[pendingIndex];
         if (it == null || it.template.id != pendingTemplate) {
            sold++;
            go("PAUSE", now);
            confirmDelay = 300L + RANDOM.nextInt(400);
         } else if (now - stepAt > 3000L) {
            unsellable.put(new Integer(pendingTemplate), Boolean.TRUE);
            go("SELL", now);
         }

         return;
      }

      if (step.equals("PAUSE")) {
         if (now - stepAt >= confirmDelay) {
            go("SELL", now);
         }

         return;
      }

      if (step.equals("RETURN")) {
         String r = Travel.to(returnMap);
         if (r.startsWith("need:")) {
            end(now, "không về được: " + r.substring(5));
         } else if (r.equals("ok")) {
            if (returnZone >= 0 && TileMap.zoneID != returnZone) {
               ZoneKeeper.join(returnZone);
            }

            end(now, "xong, đã bán " + sold);
         } else {
            state = "về chỗ cũ";
         }
      }
   }

   private static void finishSelling(long now) {
      ShopVisit.close();
      goldGained += Math.max(0L, Char.myCharz().xu - goldAtStart);
      go("RETURN", now);
   }

   /** Highest bag index first, so the lower indices stay valid while selling. */
   private static int nextIndex(Char me) {
      if (me.arrItemBag == null) return -1;
      for (int i = me.arrItemBag.length - 1; i >= 0; i--) {
         Item it = me.arrItemBag[i];
         if (it != null && it.template != null && listed(it.template.id)
            && !unsellable.containsKey(new Integer(it.template.id)) && !ItemGuard.isProtected(it, true)) {
            return i;
         }
      }

      return -1;
   }

   private static boolean listed(int templateId) {
      for (int i = 0; i < ids.length; i++) {
         if (ids[i] == templateId) return true;
      }

      return false;
   }

   private static void go(String s, long now) {
      step = s;
      stepAt = now;
   }

   private static void abort(String why) {
      ShopVisit.close();
      Travel.stop();
      end(System.currentTimeMillis(), "need:" + why);
   }

   private static void end(long now, String result) {
      step = "IDLE";
      state = result;
      lastTripEnd = now;
      TripLock.release(LOCK);
   }

   public static final String[] KEYS = {"sellids", "sellfree", "sellmax", "sell"};

   public static String get(String key) {
      if (key.equals("sell")) return Values.bool(enabled);
      if (key.equals("sellids")) return Values.ids(ids);
      if (key.equals("sellfree")) return String.valueOf(freeTrigger);
      return String.valueOf(maxPerSession);
   }

   public static String set(String key, String value) {
      if (key.equals("sell")) {
         setEnabled(Values.on(value));
      } else if (key.equals("sellids")) {
         ids = Values.parseIds(value);
      } else if (key.equals("sellfree")) {
         freeTrigger = Math.max(0, Integer.parseInt(value));
      } else {
         maxPerSession = Math.max(0, Integer.parseInt(value));
      }

      return "ok";
   }

   public static void report(Hashtable h) {
      if (enabled) {
         h.put("spend.sell", String.valueOf(sold));
         h.put("spend.sellgold", String.valueOf(goldGained));
         h.put("buff.sell", state());
      }
   }
}
