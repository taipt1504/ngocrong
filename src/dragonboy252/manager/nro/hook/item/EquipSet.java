package nro.hook.item;

import nro.model.Char;
import nro.model.Item;
import nro.model.ItemOption;
import nro.net.Service;
import nro.ui.Panel;

/**
 * "Sử Dụng Nhanh" of MOD DP 250 (AutoItem, auto_equip_item): two sets of items, each item known by its template and
 * options (two copies with other options are two items, as DP's Item.cbi; the quantity is left out). Wearing a set goes
 * through the bag from its last slot: an item of the set is put on (getItem bag to body) or used, one every GAP_MS
 * (DP's 50 ms). The sets are mod keys (equipset1, equipset2: "sig;sig"), so the manager keeps them. Game thread only.
 */
public final class EquipSet {
   public static final String[] KEYS = {"equipset1", "equipset2"};
   static final long GAP_MS = 50L;
   private static final String[] sets = {"", ""};
   /** The set being worn (0 or 1), -1 none; the next slot to look at; when the next item may go. */
   private static int wearing = -1;
   private static int slot;
   private static long nextAt;

   private EquipSet() {
   }

   /** An item's signature: "template.optId-param.optId-param". Pure on the item. */
   public static String signature(Item it) {
      StringBuffer b = new StringBuffer(String.valueOf(it.template.id));
      for (int i = 0; it.itemOption != null && i < it.itemOption.length; i++) {
         ItemOption o = it.itemOption[i];
         if (o != null && o.optionTemplate != null) {
            b.append('.').append(o.optionTemplate.id).append('-').append(o.param);
         }
      }

      return b.toString();
   }

   /** Whether the set's text holds this signature. Pure. */
   static boolean holds(String set, String sig) {
      return (";" + set + ";").indexOf(";" + sig + ";") >= 0;
   }

   /** The set's text with the signature added, or taken out when it was in. Pure. */
   static String toggle(String set, String sig) {
      if (holds(set, sig)) {
         String s = (";" + set + ";").replace(";" + sig + ";", ";");
         return s.length() <= 1 ? "" : s.substring(1, s.length() - 1);
      }

      return set.length() == 0 ? sig : set + ";" + sig;
   }

   /** Set n's text with this signature added or taken out. */
   public static String toggleSet(int n, String sig) {
      return toggle(sets[n], sig);
   }

   public static String set(int n) {
      return sets[n];
   }

   /** Wear set n (0 or 1): from the last bag slot up. */
   public static void wear(int n) {
      wearing = n;
      slot = Char.myCharz().arrItemBag.length - 1;
      nextAt = 0L;
   }

   public static void tick() {
      if (wearing < 0) {
         return;
      }

      long now = System.currentTimeMillis();
      if (now < nextAt) {
         return;
      }

      Item[] bag = Char.myCharz().arrItemBag;
      while (slot >= 0) {
         Item it = bag[slot];
         int i = slot--;
         if (it != null && it.template != null && holds(sets[wearing], signature(it))) {
            if (it.isTypeBody()) {
               Service.gI().getItem(Panel.BAG_BODY, (byte)i); // the bag's "Sử dụng" on gear: onto the body
            } else {
               Service.gI().useItem((byte)0, (byte)1, (byte)i, (short)-1);
            }

            nextAt = now + GAP_MS;
            return;
         }
      }

      wearing = -1;
      nro.screen.GameScr.info1.addInfo("Đã mặc xong set", 0);
   }

   public static String get(String key) {
      return sets[key.equals("equipset2") ? 1 : 0];
   }

   public static String set(String key, String value) {
      sets[key.equals("equipset2") ? 1 : 0] = value == null ? "" : value.trim();
      return "ok";
   }
}
