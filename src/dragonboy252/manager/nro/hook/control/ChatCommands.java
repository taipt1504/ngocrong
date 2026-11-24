package nro.hook.control;

import nro.model.Char;
import nro.model.Mob;
import nro.screen.GameScr;

/**
 * MOD DP 250's chat commands (AutoMenu.cnj, docs/research/moddp250/02 section 2.3b): typed in the chat box, taken
 * before the line is sent, so the server never sees them (GameScr.onChatFromMe, the player's own send only; auto chat
 * goes through Service.chat and is never read here). A setting a command changes goes through ModEdits.
 * <ul>
 * <li>ts: Tàn sát on / off; tsa: every mob kind of the map; tsi&lt;id&gt;: only mob template id;</li>
 * <li>ak: Tự đánh on / off; gb: Trở lại (Go back) on / off; pick: pick what lies here;</li>
 * <li>k&lt;n&gt;: zone n; gm&lt;n&gt;: go to map n; s&lt;n&gt;: run speed n;</li>
 * <li>goto_&lt;x&gt;_&lt;y&gt;: jump to that point; fake&lt;name&gt;: our name as shown on this screen.</li>
 * </ul>
 * DP's cheat (game speed), sfn / fn (the map-loaded packet held back or faked), protect and td_ (a challenge) are not
 * taken: they can hang the session or start a fight. Game thread only.
 */
public final class ChatCommands {
   private ChatCommands() {
   }

   /** {name, argument} of a command line, or null for a chat line. Pure. */
   static String[] parse(String text) {
      String t = text == null ? "" : text.trim();
      String low = t.toLowerCase();
      if (low.equals("ts") || low.equals("tsa") || low.equals("ak") || low.equals("gb") || low.equals("pick")) {
         return new String[] {low, ""};
      }

      if (low.startsWith("goto_")) {
         int u = low.indexOf('_', 5);
         if (u > 5 && digits(low.substring(5, u)) && digits(low.substring(u + 1))) {
            return new String[] {"goto", low.substring(5, u) + "," + low.substring(u + 1)};
         }

         return null;
      }

      if (low.startsWith("fake") && t.length() > 4) {
         return new String[] {"fake", t.substring(4).trim()};
      }

      String[] prefixed = {"tsi", "gm", "k", "s"};
      for (int i = 0; i < prefixed.length; i++) {
         String p = prefixed[i];
         if (low.startsWith(p) && low.length() > p.length() && low.length() <= p.length() + 6 && digits(low.substring(p.length()))) {
            return new String[] {p, low.substring(p.length())};
         }
      }

      return null;
   }

   private static boolean digits(String s) {
      if (s.length() == 0) {
         return false;
      }

      for (int i = 0; i < s.length(); i++) {
         if (!Character.isDigit(s.charAt(i))) return false;
      }

      return true;
   }

   /** GameScr.onChatFromMe: true when the line was a command (it is then not sent). */
   public static boolean handle(String text) {
      String[] c = parse(text);
      if (c == null) {
         return false;
      }

      try {
         run(c[0], c[1]);
      } catch (Throwable t) {
         GameScr.info1.addInfo("Lệnh lỗi: " + t, 0);
      }

      return true;
   }

   private static void run(String name, String arg) {
      Char me = Char.myCharz();
      if (name.equals("ts")) {
         flip("farm", "Tàn sát");
      } else if (name.equals("ak")) {
         flip("ak", "Tự đánh");
      } else if (name.equals("gb")) {
         boolean on = "0".equals(ModControl.get("gb"));
         ModEdits.edit("gb", on ? "1" : "0");
         GameScr.info1.addInfo("Trở lại: " + (on ? "ON" : "OFF"), 0);
      } else if (name.equals("tsa")) {
         StringBuffer ids = new StringBuffer();
         for (int i = 0; i < GameScr.vMob.size(); i++) {
            Mob m = (Mob)GameScr.vMob.elementAt(i);
            String id = String.valueOf(m.templateId);
            if (("," + ids + ",").indexOf("," + id + ",") < 0) ids.append(ids.length() > 0 ? "," : "").append(id);
         }

         ModEdits.edit("farmmobs", ids.toString());
         GameScr.info1.addInfo("Tàn sát mọi quái trong map: " + ids, 0);
      } else if (name.equals("tsi")) {
         boolean found = false;
         for (int i = 0; i < GameScr.vMob.size() && !found; i++) {
            found = ((Mob)GameScr.vMob.elementAt(i)).templateId == Integer.parseInt(arg);
         }

         if (found) {
            ModEdits.edit("farmmobs", arg);
            GameScr.info1.addInfo("Chỉ đánh quái ID: " + arg, 0);
         } else {
            GameScr.info1.addInfo("Không tìm thấy quái có ID: " + arg, 0);
         }
      } else if (name.equals("pick")) {
         nro.net.Service.gI().pickItem(-1); // as DP: the server picks what lies here
      } else if (name.equals("k")) {
         Actions.run("zone", arg);
      } else if (name.equals("gm")) {
         nro.ManagerHook.gotoMap(Integer.parseInt(arg));
         GameScr.info1.addInfo("Đi tới map " + arg, 0);
      } else if (name.equals("s")) {
         ModEdits.edit("speed", arg);
         GameScr.info1.addInfo("Tốc độ di chuyển: " + ModControl.get("speed"), 0);
      } else if (name.equals("goto")) {
         int comma = arg.indexOf(',');
         nro.hook.core.PickCore.teleportTo(Integer.parseInt(arg.substring(0, comma)), Integer.parseInt(arg.substring(comma + 1)));
      } else if (name.equals("fake")) {
         me.cName = arg; // this screen only, as DP
      }
   }

   private static void flip(String key, String label) {
      boolean on = !"1".equals(ModControl.get(key));
      ModEdits.edit(key, on ? "1" : "0");
      GameScr.info1.addInfo(label + ": " + (on ? "ON" : "OFF"), 0);
   }
}
