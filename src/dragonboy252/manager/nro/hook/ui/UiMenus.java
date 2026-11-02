package nro.hook.ui;

/**
 * "Đổi khu" first in the main panel's Chức năng tab (docs/design/client-ui.md 3.3.1): only where it is shown moves;
 * the tap still runs the stock handler of that row (Panel.doFireTool), mapped back to its stock index, so the dead
 * check before openUIZone and every other row work as before. The order of the other rows is kept.
 */
public final class UiMenus {
   /** stock index of Đổi khu in the list last shown, -1 when it is not there */
   static int zoneFrom = -1;

   private UiMenus() {
   }

   /** The tool list with changeZone moved to the top (Panel.setTabTool, after SoundMn.getSoundOption). */
   public static String[] zoneFirst(String[] tools, String changeZone) {
      int at = -1;
      for (int i = 0; i < tools.length; i++) {
         if (tools[i] != null && tools[i].equals(changeZone)) {
            at = i;
            break;
         }
      }

      zoneFrom = at;
      if (at <= 0) {
         return tools;
      }

      String[] out = new String[tools.length];
      out[0] = tools[at];
      int n = 1;
      for (int i = 0; i < tools.length; i++) {
         if (i != at) {
            out[n++] = tools[i];
         }
      }

      return out;
   }

   /** Whether the tool list last shown has Đổi khu, now its first row (UiKeys' Z). */
   public static boolean zoneShownFirst() {
      return zoneFrom >= 0;
   }

   /** The stock row index of a shown row (doFireTool's switch). */
   public static int toolCase(int selected) {
      int z = zoneFrom;
      if (z <= 0 || selected < 0) {
         return selected;
      }

      if (selected == 0) {
         return z;
      }

      return selected <= z ? selected - 1 : selected;
   }
}
