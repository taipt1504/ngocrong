package nro.hook.supply;

import java.util.Hashtable;
import java.util.Random;

import nro.hook.core.ShopVisit;
import nro.hook.core.Travel;
import nro.hook.core.TripLock;
import nro.hook.core.Values;
import nro.hook.core.ZoneKeeper;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoTDLT;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemTime;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * TDLT (item 521, "Tự động luyện tập") for the Control Manager (features/pet-beans-tdlt.md F46): "use from stock,
 * refill stock", like a player who keeps a few 521 in the bag.
 * - Use (within game mechanics): when the effect (icon 4387) is absent and the bag has 521, use one, then wait for
 *   the icon. Never used while active (using it again switches it off).
 * - Buy (spends gems, user-confirmed, capped): when the bag has fewer than minStock and the effect is absent or
 *   nearly over, walk to Santa (NPC 39, map 5), open "Cửa hàng", check 521 is sold and its price, buy one per
 *   server reply until the stock is met or a cap is hit, walk back.
 * Replaces the mod's AutoTDLT (blind menu index, buys every 300 ms off the game thread, can buy until gems run out).
 * Game thread only.
 */
public final class TdltKeeper {
   private static final short ITEM = 521;
   private static final int ICON = 4387;
   private static final int SANTA = 39;
   private static final int SANTA_MAP = 5;
   private static final String LOCK = "tdlt";
   private static final long USE_WAIT_MS = 10000L;
   private static final Random RANDOM = new Random();

   private static boolean use;
   private static boolean buy;
   private static int minStock = 1;
   private static int refillAtMin = 30;
   private static int maxBuys = 2;
   private static int bought;
   private static int gemsSpent;
   /** Gem price of one 521, learned from the shop; -1 until seen. */
   private static int price = -1;

   private static long usedAt = -1L;
   private static int useMisses;
   private static String step = "IDLE";
   private static long stepAt;
   private static ShopVisit visit;
   private static int returnMap = -1;
   private static int returnZone = -1;
   private static int stockBeforeBuy;
   private static int gemsBeforeBuy;
   private static long pauseUntil;
   private static String state = "";

   private TdltKeeper() {
   }

   private static void configure() {
      AutoTDLT.isEnabled = false; // one TDLT keeper
   }

   private static String state() {
      return use || buy ? state : "";
   }

   private static boolean active() {
      return ItemTime.getItemById(ICON) != null;
   }

   public static void tick() {
      if (!use && !buy) {
         if (!step.equals("IDLE")) {
            abort("tắt");
         }

         return;
      }

      configure();
      long now = System.currentTimeMillis();
      if (!buy && !step.equals("IDLE")) {
         abort("tắt mua TDLT");
         return;
      }

      if (!step.equals("IDLE")) {
         buyStep(now);
         return;
      }

      if (TripLock.busy() || TaiptMod.isMeDead() || Char.isLoadingMap) {
         return;
      }

      ItemTime t = ItemTime.getItemById(ICON);
      int stock = count();
      if (use && t == null && stock > 0 && useMisses < 3) {
         if (usedAt < 0L || now - usedAt > USE_WAIT_MS) {
            if (usedAt >= 0L) {
               useMisses++;
            }

            Service.gI().useItem((byte)0, (byte)1, (byte)Item.findBagIndexByTemplateId(ITEM), (short)-1);
            usedAt = now;
            state = "dùng TDLT";
         }

         return;
      }

      if (t != null) {
         usedAt = -1L;
         useMisses = 0;
         state = "active:" + Math.max(0, t.coutTime / 60) + " phút";
      } else if (useMisses >= 3) {
         state = "need:server không nhận TDLT";
      }

      boolean low = t == null || t.coutTime / 60 <= Math.max(1, Math.min(500, refillAtMin));
      if (buy && stock < minStock && low && now >= pauseUntil) {
         if (bought >= maxBuys) {
            state = "need:đã mua " + bought + " lần (giới hạn phiên)";
            return;
         }

         if (!TripLock.acquire(LOCK)) return;
         returnMap = TileMap.mapID;
         returnZone = TileMap.zoneID;
         visit = new ShopVisit(SANTA_MAP, SANTA);
         go("SHOP", now);
      }
   }

   private static void buyStep(long now) {
      Char me = Char.myCharz();
      if (TaiptMod.isMeDead() || GameScr.gI().mobCapcha != null) {
         abort("chết hoặc captcha");
         return;
      }

      if (step.equals("SHOP")) {
         String r = visit.step();
         if (r.startsWith("need:")) {
            abort(r.substring(5));
         } else if (r.equals("ok")) {
            go("VERIFY", now);
         } else {
            state = "đi mua TDLT";
         }

         return;
      }

      if (step.equals("VERIFY")) {
         int p = shopPrice(me);
         if (p <= 0) {
            abort("shop Santa không bán TDLT (521)");
            return;
         }

         price = p;
         go("BUY", now);
         return;
      }

      if (step.equals("BUY")) {
         if (count() >= minStock || bought >= maxBuys) {
            finish(now);
            return;
         }

         if (me.luong < price) {
            abort("không đủ ngọc (" + me.luong + " < " + price + ")");
            return;
         }

         stockBeforeBuy = count();
         gemsBeforeBuy = me.luong;
         Service.gI().buyItem((byte)1, ITEM, 0);
         go("WAIT_BUY", now);
         state = "mua TDLT";
         return;
      }

      if (step.equals("WAIT_BUY")) {
         if (count() > stockBeforeBuy) {
            bought++;
            gemsSpent += Math.max(0, gemsBeforeBuy - me.luong);
            pauseUntil = now + 800L + RANDOM.nextInt(700); // a person taps again
            go("NEXT", now);
         } else if (now - stepAt > 5000L) {
            abort("server không bán (mua không thành công)");
         }

         return;
      }

      if (step.equals("NEXT")) {
         if (now >= pauseUntil) {
            go("BUY", now);
         }

         return;
      }

      if (step.equals("RETURN")) {
         String r = Travel.to(returnMap);
         if (r.startsWith("need:")) {
            end("need:không về được: " + r.substring(5));
         } else if (r.equals("ok")) {
            if (returnZone >= 0 && TileMap.zoneID != returnZone) {
               ZoneKeeper.join(returnZone);
            }

            end("đã mua " + bought);
         } else {
            state = "về chỗ cũ";
         }
      }
   }

   /** Gem price of 521 in the open shop, or -1. */
   private static int shopPrice(Char me) {
      if (me.arrItemShop == null) return -1;
      for (int tab = 0; tab < me.arrItemShop.length; tab++) {
         Item[] items = me.arrItemShop[tab];
         if (items == null) continue;
         for (int i = 0; i < items.length; i++) {
            if (items[i] != null && items[i].template != null && items[i].template.id == ITEM && items[i].buyGold > 0) {
               return items[i].buyGold;
            }
         }
      }

      return -1;
   }

   private static int count() {
      Item[] bag = Char.myCharz().arrItemBag;
      int n = 0;
      if (bag == null) return 0;
      for (int i = 0; i < bag.length; i++) {
         if (bag[i] != null && bag[i].template != null && bag[i].template.id == ITEM) {
            n += Math.max(1, bag[i].quantity);
         }
      }

      return n;
   }

   private static void finish(long now) {
      ShopVisit.close();
      go("RETURN", now);
   }

   private static void go(String s, long now) {
      step = s;
      stepAt = now;
   }

   private static void abort(String why) {
      ShopVisit.close();
      Travel.stop();
      pauseUntil = System.currentTimeMillis() + 300000L; // not again for 5 minutes
      end("need:" + why);
   }

   private static void end(String result) {
      step = "IDLE";
      state = result;
      TripLock.release(LOCK);
   }

   public static final String[] KEYS = {"tdltmin", "tdltrefill", "tdltmax", "tdlt", "tdltbuy"};

   public static String get(String key) {
      if (key.equals("tdlt")) return Values.bool(use);
      if (key.equals("tdltbuy")) return Values.bool(buy);
      if (key.equals("tdltmin")) return String.valueOf(minStock);
      if (key.equals("tdltrefill")) return String.valueOf(refillAtMin);
      return String.valueOf(maxBuys);
   }

   public static String set(String key, String value) {
      if (key.equals("tdlt")) {
         use = Values.on(value);
      } else if (key.equals("tdltbuy")) {
         buy = Values.on(value);
      } else if (key.equals("tdltmin")) {
         minStock = Math.max(0, Integer.parseInt(value));
      } else if (key.equals("tdltrefill")) {
         refillAtMin = Math.max(1, Math.min(500, Integer.parseInt(value)));
      } else {
         maxBuys = Math.max(0, Integer.parseInt(value));
      }

      if (key.equals("tdlt") || key.equals("tdltbuy")) {
         configure();
      }

      return "ok";
   }

   public static void report(Hashtable h) {
      h.put("tdlt.on", active() ? "1" : "0");
      if (use || buy) {
         h.put("buff.tdlt", state());
         h.put("tdlt.price", String.valueOf(price));
      }

      if (buy) {
         h.put("spend.tdltbuy", String.valueOf(bought));
         h.put("spend.tdltgems", String.valueOf(gemsSpent));
      }
   }
}
