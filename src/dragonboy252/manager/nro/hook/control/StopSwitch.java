package nro.hook.control;

import nro.hook.core.Values;

/**
 * "Dừng tất cả" (FEATURES C24, P1.10; docs/design/control-manager.md 2.4): turns off every feature that acts in game,
 * for this session only. Each key goes through ModControl.set with its off value; none of these setters writes RMS,
 * and the mod group is not touched (the manager applies it again on "Tiếp tục"). Display keys stay as they are. Until
 * the Body owner (P1.2) exists, the engines are switched off one by one. Game thread only, in game.
 */
public final class StopSwitch {
   /** The keys that make the character act; the manager's ModCatalog.STOP_KEYS lists the same (ModCatalogTest). */
   public static final String[] KEYS = {
      "farm", "evhunt", "ak", "akb", "anhat", "kok", "atc", "atcw", "tdlt", "eatbean", "thudau", "xindau", "chodau", "autopoint", "sellgold", "drop",
      "petcall", "antiidle", "autoskill0", "autoskill1", "autoskill2", "itemusems", "stashfull", "bosshunt", "hoisinh"
   };

   private StopSwitch() {
   }

   /** The value that turns a stop key off: "" for the item list, "0" for the switches. */
   public static String off(String key) {
      return key.equals("itemusems") ? "" : "0";
   }

   /** @return how many keys were on and are now off */
   public static int stop() {
      int n = 0;
      for (int i = 0; i < KEYS.length; i++) {
         String k = KEYS[i];
         try {
            if (ModControl.known(k) && !off(k).equals(ModControl.get(k))) {
               ModControl.set(k, off(k));
               n++;
            }
         } catch (Throwable t) {
            // one engine failing to stop must not keep the others running
         }
      }

      return n;
   }

   static boolean isStopKey(String key) {
      return Values.contains(KEYS, key);
   }
}
