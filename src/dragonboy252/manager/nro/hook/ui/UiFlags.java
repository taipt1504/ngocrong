package nro.hook.ui;

import nro.hook.core.Values;

/**
 * In-game settings of the new UI (docs/design/client-ui.md 4.1), set from the Control Manager through the mod command
 * (ModControl). uidebug: the diagnostic line (FPS), off by default; -Dnro.uidebug=true turns it on for offline runs.
 * Listed in ModControl.KEYS (reported as "modKeys"); the manager's catalog has it on the Bảng thông tin card.
 */
public final class UiFlags {
   public static final String DEBUG = "uidebug";
   public static final String[] KEYS = {"uidebug"}; // a literal: ModCatalogTest reads the keys from the source
   public static boolean debug = "true".equals(System.getProperty("nro.uidebug"));

   private UiFlags() {
   }

   public static boolean owns(String key) {
      return DEBUG.equals(key);
   }

   public static String get(String key) {
      return DEBUG.equals(key) ? Values.bool(debug) : "";
   }

   public static String set(String key, String value) {
      if (!DEBUG.equals(key)) {
         return "err:unknown key";
      }

      debug = Values.on(value);
      return "ok";
   }
}
