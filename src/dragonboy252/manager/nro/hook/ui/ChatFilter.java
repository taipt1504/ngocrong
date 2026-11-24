package nro.hook.ui;

import nro.hook.core.Values;

/**
 * MOD DP 250's chat filter (Info.bxm, docs/research/moddp250/04 section 3.3): a chat bubble advertising a mod or
 * account shop (modnro.pro, vangnick.com, shopngocrong.vn) is not shown, nor another mod's auto chat line ("#..."
 * tagged); only on this screen, nothing is sent. Char.addInfo asks before showing. Any thread (a static read).
 */
public final class ChatFilter {
   public static final String[] KEYS = {"chatfilter"};
   static final String[] ADS = {"modnro.pro", "vangnick.com", "shopngocrong.vn"};
   public static boolean on = true;

   private ChatFilter() {
   }

   /** Whether the line is hidden. Pure but for the switch. */
   public static boolean hides(String text) {
      return on && hidden(text);
   }

   /** DP's rule: spaces out, lower case; a "#" line or one naming an advertised site. Pure. */
   static boolean hidden(String text) {
      if (text == null) {
         return false;
      }

      StringBuffer b = new StringBuffer();
      String t = text.toLowerCase();
      for (int i = 0; i < t.length(); i++) {
         char c = t.charAt(i);
         if (c != ' ') b.append(c);
      }

      String s = b.toString();
      if (s.startsWith("#")) {
         return true;
      }

      for (int i = 0; i < ADS.length; i++) {
         if (s.indexOf(ADS[i]) >= 0) return true;
      }

      return false;
   }

   public static String get(String key) {
      return Values.bool(on);
   }

   public static String set(String key, String value) {
      on = Values.on(value);
      return "ok";
   }
}
