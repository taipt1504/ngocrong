package nro.hook.item;

import nro.hook.core.Values;
import nro.map.TileMap;
import nro.model.Char;
import nro.model.Item;
import nro.model.Npc;
import nro.net.Service;
import nro.screen.ClientInput;
import nro.screen.GameScr;

/**
 * "Bán Nhanh" / Auto Sell Gold of MOD DP 250 (AutoMenu.Sale, docs/research/moddp250/03 section 2.6): while gold bars
 * (Thỏi vàng 457, else 2032) are in the bag, go to Đảo Kamê (map 5), stand by Santa (NPC 39), ask the sale of the
 * stack (ITEM_SALE 0), give the count the server asks (as many as keep the gold under 2 billion at 36.9 million a bar)
 * and confirm (ITEM_SALE 1); again until none is left or the gold would pass the cap. Key sellgold; on the bag menu of
 * a gold bar. Spends nothing, sells gold bars for gold: never run on a test account (workflow: no selling). Game
 * thread only.
 */
public final class SellGold {
   public static final String[] KEYS = {"sellgold"};
   static final long CAP = 2000000000L;
   static final long BAR = 36900000L;
   static final int SANTA = 39;
   static final int KAME = 5;

   private static boolean on;
   private static int step;
   private static long stepAt;
   private static int index;
   private static String state = "";

   private SellGold() {
   }

   /** Bars to sell now: as many as keep the gold under the cap, at least 1, at most what the bag holds. Pure. */
   static int count(long gold, int have) {
      long room = (CAP - gold) / BAR;
      return (int)Math.max(0L, Math.min(have, room));
   }

   private static int bar() {
      int i = Item.findBagIndexByTemplateId((short)457);
      return i >= 0 ? i : Item.findBagIndexByTemplateId((short)2032);
   }

   public static void tick() {
      if (!on) {
         return;
      }

      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      index = bar();
      if (index < 0) {
         stop("hết thỏi vàng");
         return;
      }

      int have = Math.max(1, me.arrItemBag[index].quantity);
      if (count(me.xu, have) <= 0) {
         stop("vàng sắp đầy 2 tỉ");
         return;
      }

      if (TileMap.mapID != KAME) {
         if (step != -1) {
            nro.ManagerHook.gotoMap(KAME);
            step = -1;
            state = "đi tới Đảo Kamê";
         }

         return;
      }

      if (step == -1) {
         step = 0;
         stepAt = now + 500L;
      }

      if (now < stepAt) {
         return;
      }

      Npc santa = GameScr.findNPCInMap((short)SANTA);
      if (step == 0) {
         if (santa == null) {
            state = "need:không thấy Santa";
            stepAt = now + 2000L;
            return;
         }

         if (Math.abs(me.cx - santa.cx) >= 61 || Math.abs(me.cy - santa.cy) >= 61) {
            nro.hook.core.PickCore.teleportTo(santa.cx, santa.cy - 3);
            stepAt = now + 300L;
            return;
         }

         Service.gI().openMenu(SANTA);
         step = 1;
         stepAt = now + 100L;
      } else if (step == 1) {
         Service.gI().saleItem((byte)0, (byte)1, (short)index); // ask the price, as the bag's "Bán"
         step = 2;
         stepAt = now + (have >= 2 ? 100L : 1000L);
      } else if (step == 2) {
         if (have >= 2) {
            ClientInput in = ClientInput.instance;
            if (in == null || nro.GameCanvas.currentScreen != in || in.tf == null || in.tf.length == 0) {
               if (now - stepAt > 2000L) {
                  step = 0; // no count box: start over
               }

               return;
            }

            in.tf[0].setText(String.valueOf(count(me.xu, have)));
            Service.gI().sendClientInput(in.tf);
            GameScr.gI().switchToMe();
         }

         nro.GameCanvas.endDlg();
         Service.gI().saleItem((byte)1, (byte)1, (short)index); // confirm
         state = "bán thỏi vàng";
         step = 0;
         stepAt = now + 1000L;
      }
   }

   private static void stop(String why) {
      on = false;
      step = 0;
      state = "";
      GameScr.info1.addInfo("Auto Sell Gold: dừng (" + why + ")", 0);
   }

   public static boolean on() {
      return on;
   }

   public static String get(String key) {
      return Values.bool(on);
   }

   public static String set(String key, String value) {
      on = Values.on(value);
      step = 0;
      return "ok";
   }

   public static void report(java.util.Hashtable h) {
      if (on) {
         h.put("buff.sellgold", state);
      }
   }
}
