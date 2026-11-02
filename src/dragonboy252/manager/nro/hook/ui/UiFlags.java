package nro.hook.ui;

import nro.hook.core.Values;

/**
 * In-game settings of the new UI (docs/design/client-ui.md 4.1), set from the Control Manager through the mod command
 * (ModControl). uidebug: the diagnostic line (FPS), off by default; -Dnro.uidebug=true turns it on for offline runs.
 * hud: the HUD, 0 Gốc (stock, the default until the new one is benchmarked), 1 Mới (3.2); a rollout switch, not a
 * lasting setting (3.2, open question 5). uikeys: the desktop shortcuts (3.3.4, UiKeys), on by default; each runs the
 * stock handler of its on-screen row. Listed in ModControl.KEYS (reported as "modKeys"); the manager's catalog has
 * them on the Bảng thông tin card.
 */
public final class UiFlags {
   public static final String DEBUG = "uidebug";
   public static final String HUD = "hud";
   public static final String SHORTCUTS = "uikeys";
   public static final String[] KEYS = {"uidebug", "hud", "uikeys"}; // a literal: ModCatalogTest reads the keys from the source
   public static boolean debug = "true".equals(System.getProperty("nro.uidebug"));
   public static boolean hud = "1".equals(System.getProperty("nro.hud"));
   public static boolean keys = !"false".equals(System.getProperty("nro.uikeys"));

   private UiFlags() {
   }

   public static boolean owns(String key) {
      return DEBUG.equals(key) || HUD.equals(key) || SHORTCUTS.equals(key);
   }

   public static String get(String key) {
      if (DEBUG.equals(key)) {
         return Values.bool(debug);
      }

      if (SHORTCUTS.equals(key)) {
         return Values.bool(keys);
      }

      return HUD.equals(key) ? (hud ? "1" : "0") : "";
   }

   public static String set(String key, String value) {
      if (DEBUG.equals(key)) {
         debug = Values.on(value);
         return "ok";
      }

      if (SHORTCUTS.equals(key)) {
         keys = Values.on(value);
         return "ok";
      }

      if (HUD.equals(key)) {
         hud = Values.clamp(value, 0, 1) == 1;
         return "ok";
      }

      return "err:unknown key";
   }
}
