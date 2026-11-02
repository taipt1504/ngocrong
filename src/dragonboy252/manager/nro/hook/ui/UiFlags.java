package nro.hook.ui;

import nro.hook.core.Values;

/**
 * In-game settings of the new UI (docs/design/client-ui.md 4.1), set from the Control Manager through the mod command
 * (ModControl). uidebug: the diagnostic line (FPS), off by default; -Dnro.uidebug=true turns it on for offline runs.
 * hud: the HUD, 0 Gốc (stock, the default until the new one is benchmarked), 1 Mới (3.2); a rollout switch, not a
 * lasting setting (3.2, open question 5). Listed in ModControl.KEYS (reported as "modKeys"); the manager's catalog
 * has both on the Bảng thông tin card.
 */
public final class UiFlags {
   public static final String DEBUG = "uidebug";
   public static final String HUD = "hud";
   public static final String[] KEYS = {"uidebug", "hud"}; // a literal: ModCatalogTest reads the keys from the source
   public static boolean debug = "true".equals(System.getProperty("nro.uidebug"));
   public static boolean hud = "1".equals(System.getProperty("nro.hud"));

   private UiFlags() {
   }

   public static boolean owns(String key) {
      return DEBUG.equals(key) || HUD.equals(key);
   }

   public static String get(String key) {
      if (DEBUG.equals(key)) {
         return Values.bool(debug);
      }

      return HUD.equals(key) ? (hud ? "1" : "0") : "";
   }

   public static String set(String key, String value) {
      if (DEBUG.equals(key)) {
         debug = Values.on(value);
         return "ok";
      }

      if (HUD.equals(key)) {
         hud = Values.clamp(value, 0, 1) == 1;
         return "ok";
      }

      return "err:unknown key";
   }
}
