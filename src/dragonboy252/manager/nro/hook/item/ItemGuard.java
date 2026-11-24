package nro.hook.item;

import nro.model.Item;
import nro.model.ItemOption;

/**
 * Items the manager must never sell, drop or consume by itself (features/items.md 0.4). Hard-coded; the manager
 * cannot switch it off. The mod's own check (Item.hasStarOption) only looks at option 107.
 */
public final class ItemGuard {
   private static final int[] GEAR_TYPES = {0, 1, 2, 3, 4, 5, 11, 23, 24, 32, 35};
   private static final int[] VALUABLE_TYPES = {6, 9, 10, 12, 34};

   private ItemGuard() {
   }

   /**
    * @param listed the user put this template in the list explicitly; it lifts only the type rules (gear, beans,
    *               dragon balls, currency), never the option rules
    */
   public static boolean isProtected(int type, int[] optionIds, int[] optionParams, boolean listed) {
      for (int i = 0; i < optionIds.length; i++) {
         int id = optionIds[i];
         if (id == 102 || id == 107 || id == 30 || id >= 127 && id <= 144 || id == 72 && optionParams[i] >= 1) {
            return true; // stars, "không giao dịch", set, +N
         }
      }

      if (listed) {
         return false;
      }

      return in(type, GEAR_TYPES) || in(type, VALUABLE_TYPES);
   }

   /**
    * Worth keeping (Cất đồ vào rương khi đầy túi, stashfull, FEATURES.md 2.5): an option a plain item never has: stars
    * (102, 107), a set (127..144), an upgrade +1 or more (72). Only the option rules: a plain copy of a valuable
    * template is not valuable, and "không giao dịch" (30) alone is not either. Pure.
    */
   public static boolean isValuable(int[] optionIds, int[] optionParams) {
      for (int i = 0; i < optionIds.length; i++) {
         int id = optionIds[i];
         if (id == 102 || id == 107 || id >= 127 && id <= 144 || id == 72 && optionParams[i] >= 1) {
            return true;
         }
      }

      return false;
   }

   public static boolean isValuable(Item item) {
      if (item == null || item.template == null || item.itemOption == null) {
         return false;
      }

      ItemOption[] opts = item.itemOption;
      int[] ids = new int[opts.length];
      int[] params = new int[opts.length];
      for (int i = 0; i < opts.length; i++) {
         ids[i] = opts[i] != null && opts[i].optionTemplate != null ? opts[i].optionTemplate.id : -1;
         params[i] = opts[i] != null ? opts[i].param : 0;
      }

      return isValuable(ids, params);
   }

   /**
    * Tự vứt keeps this listed item as MOD DP 250 does: gear with crystal stars (an option "# Sao Pha Lê", 102 or 107,
    * above 0: holes made or stars set; user 2026-11-24: "N sao" in an item's name is no star option), or an option
    * whose template type is 9 or 10 (DP's Item.caq; none on Vũ trụ 15, E2E 2026-11-24). "Không giao dịch", +N and
    * the set lines no longer keep a listed item (Bí ngô N sao were never dropped).
    */
   public static boolean keepOnDrop(Item item) {
      if (item == null || item.template == null) {
         return true;
      }

      for (int i = 0; item.itemOption != null && i < item.itemOption.length; i++) {
         ItemOption o = item.itemOption[i];
         if (o != null && o.optionTemplate != null && keeps(o.optionTemplate.id, o.optionTemplate.type, o.param)) {
            return true;
         }
      }

      return false;
   }

   /** Whether one option keeps a listed item from Tự vứt. Pure. */
   static boolean keeps(int optionId, int optionType, int param) {
      return (optionId == 102 || optionId == 107) && param > 0 || activation(optionType);
   }

   /** Driver: the option templates of type 9 or 10, and the type of each star option (102, 107), as the server sent. */
   public static String optionTypes() {
      nro.model.ItemOptionTemplate[] t = nro.screen.GameScr.gI().iOptionTemplates;
      StringBuffer b = new StringBuffer();
      for (int i = 0; t != null && i < t.length; i++) {
         if (t[i] != null && (activation(t[i].type) || i == 102 || i == 107 || i == 30 || i == 72)) {
            b.append(i).append(':').append(t[i].type).append(' ');
         }
      }

      return b.toString();
   }

   /** Option template types 9 (set activation) and 10 ("$[n]" skill lines). Pure. */
   static boolean activation(int optionTemplateType) {
      return optionTemplateType == 9 || optionTemplateType == 10;
   }

   private static boolean in(int v, int[] a) {
      for (int i = 0; i < a.length; i++) {
         if (a[i] == v) return true;
      }

      return false;
   }
}
