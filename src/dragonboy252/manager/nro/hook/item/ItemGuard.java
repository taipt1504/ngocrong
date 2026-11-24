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

   public static boolean isProtected(Item item, boolean listed) {
      if (item == null || item.template == null) {
         return true;
      }
      for (int i = 0; item.itemOption != null && i < item.itemOption.length; i++) {
         ItemOption o = item.itemOption[i];
         if (o != null && o.optionTemplate != null && activation(o.optionTemplate.type)) {
            return true; // a set activation or a "$[n]" skill line: never dropped (MOD DP 250 Item.caq)
         }
      }

      ItemOption[] opts = item.itemOption != null ? item.itemOption : new ItemOption[0];
      int[] ids = new int[opts.length];
      int[] params = new int[opts.length];
      for (int i = 0; i < opts.length; i++) {
         ids[i] = opts[i] != null && opts[i].optionTemplate != null ? opts[i].optionTemplate.id : -1;
         params[i] = opts[i] != null ? opts[i].param : 0;
      }

      return isProtected(item.template.type, ids, params, listed);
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
