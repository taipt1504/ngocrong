package nro;

import java.util.Random;

/**
 * Sells listed items at the home-village shop when the bag runs full (features/items.md F25), the way a player
 * does: walk to the shop NPC, open its menu, pick "Cửa hàng", sell one item at a time and press YES on each
 * server confirmation, then walk back. The mod's version sells with no shop open and without waiting for the
 * confirmation. ItemGuard always applies. Game thread only.
 */
public final class SellTrip {
   private static final String LOCK = "sell";
   private static final long STEP_TIMEOUT_MS = 6000L;
   private static final long TRIP_GAP_MS = 60000L;
   private static final Random RANDOM = new Random();

   static boolean enabled;
   static int[] ids = new int[0];
   /** Start a trip when the bag has this many free slots or fewer. */
   static int freeTrigger;
   static int maxPerSession = 200;
   static int sold;
   static long goldGained;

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
   private static final java.util.Hashtable unsellable = new java.util.Hashtable();

   private SellTrip() {
   }

   static void setEnabled(boolean on) {
      if (!on && enabled) {
         abort("tắt");
      }

      enabled = on;
      HeroMod.filterItemEnabled = false; // the mod's shop-less sell / unscoped auto-confirm stays off
   }

   static String state() {
      return enabled ? state : "";
   }

   static void tick() {
      if (!enabled) {
         return;
      }

      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      if (step.equals("IDLE")) {
         if (TripLock.busy() || HeroMod.isMeDead() || GameScr.gI().mobCapcha != null || sold >= maxPerSession
            || now - lastTripEnd < TRIP_GAP_MS || Item.getEmptyBagSlotCount() > freeTrigger || nextIndex(me) < 0) {
            if (sold >= maxPerSession) state = "need:đã bán " + sold + " món (giới hạn phiên)";
            return;
         }

         if (!TripLock.acquire(LOCK)) return;
         returnMap = TileMap.mapID;
         returnZone = TileMap.zoneID;
         goldAtStart = me.xu;
         go("TRAVEL", now);
      }

      if (HeroMod.isMeDead() || GameScr.gI().mobCapcha != null) {
         abort("chết hoặc captcha");
         return;
      }

      int shopMap = me.cgender * 7;
      int shopNpc = me.cgender + 7;
      if (step.equals("TRAVEL")) {
         String r = Travel.to(shopMap);
         if (r.startsWith("need:")) {
            abort(r.substring(5));
         } else if (r.equals("ok")) {
            go("APPROACH", now);
         }

         state = "đi tới shop";
         return;
      }

      if (step.equals("APPROACH")) {
         Npc npc = findNpc(shopNpc);
         if (npc == null) {
            abort("không thấy NPC bán đồ");
            return;
         }

         if (Math.abs(me.cx - npc.cx) >= 60) {
            if (me.currentMovePoint == null) {
               me.currentMovePoint = new MovePoint(npc.cx + (me.cx < npc.cx ? -30 : 30), npc.cy);
            }

            timeout(now, 30000L, "không tới được NPC");
            return;
         }

         me.npcFocus = npc;
         Service.gI().charMove();
         Service.gI().openMenu(shopNpc);
         go("MENU", now);
         return;
      }

      if (step.equals("MENU")) {
         Menu m = GameCanvas.menu;
         if (m != null && m.showMenu && m.menuItems != null) {
            for (int i = 0; i < m.menuItems.size(); i++) {
               Command c = (Command)m.menuItems.elementAt(i);
               if (c.caption != null && c.caption.toLowerCase().indexOf("cửa hàng") >= 0) {
                  m.menuSelectedItem = i;
                  c.performAction(); // the player's tap on "Cửa hàng"
                  go("SHOP", now);
                  return;
               }
            }

            abort("menu NPC không có \"Cửa hàng\"");
            return;
         }

         timeout(now, STEP_TIMEOUT_MS, "NPC không mở menu");
         return;
      }

      if (step.equals("SHOP")) {
         if (GameCanvas.panel != null && GameCanvas.panel.isShow && GameCanvas.panel.typeShop == 0) {
            go("SELL", now);
         } else {
            timeout(now, STEP_TIMEOUT_MS, "shop không mở");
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
      if (GameCanvas.panel != null && GameCanvas.panel.isShow) {
         GameCanvas.panel.hide();
      }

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

   private static Npc findNpc(int templateId) {
      for (int i = 0; i < GameScr.vNpc.size(); i++) {
         Npc n = (Npc)GameScr.vNpc.elementAt(i);
         if (n.template != null && n.template.npcTemplateId == templateId) return n;
      }

      return null;
   }

   private static void go(String s, long now) {
      step = s;
      stepAt = now;
   }

   private static void timeout(long now, long ms, String why) {
      if (now - stepAt > ms) {
         abort(why);
      }
   }

   private static void abort(String why) {
      if (GameCanvas.panel != null && GameCanvas.panel.isShow && step.equals("SELL")) {
         GameCanvas.panel.hide();
      }

      Travel.stop();
      end(System.currentTimeMillis(), "need:" + why);
   }

   private static void end(long now, String result) {
      step = "IDLE";
      state = result;
      lastTripEnd = now;
      TripLock.release(LOCK);
   }

   static int[] parseIds(String text) {
      String[] parts = NinjaUtil.split(text, ",");
      int n = 0;
      int[] tmp = new int[parts.length];
      for (int i = 0; i < parts.length; i++) {
         try {
            tmp[n] = Integer.parseInt(parts[i].trim());
            n++;
         } catch (NumberFormatException e) {
            // skip
         }
      }

      int[] out = new int[n];
      System.arraycopy(tmp, 0, out, 0, n);
      return out;
   }
}
