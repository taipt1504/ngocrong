package nro.hook.control;

import java.util.Vector;

/**
 * Settings changed in game (the mod menu, hotkeys, chat commands; MOD DP 250 changes them there too): the one entry
 * point that sets a key and tells the Control Manager, so the manager keeps it as this account's own value over its
 * mod group ("Lưu cho tài khoản") and sends it back at the next login. The last MAX as "seq|key|value" lines in the
 * snapshot ("edits"); the manager keeps those with a sequence it has not seen yet. Two pseudo keys ask the manager:
 * "@group" puts this account's own values into its mod group ("Lưu cho toàn bộ"), "@reset" drops them and applies
 * the group again ("Reload cài đặt (theo nhóm)"). Game thread only.
 */
public final class ModEdits {
   static final int MAX = 50;
   public static final String SAVE_TO_GROUP = "@group";
   public static final String RESET = "@reset";
   private static final Vector lines = new Vector();
   private static int seq;

   private ModEdits() {
   }

   /**
    * Sets the key in game and records the change for the manager.
    * @return ModControl.set's result ("ok", "need:...", "err:...")
    */
   public static String edit(String key, String value) {
      String v = value == null ? "" : value;
      if (key.equals(SAVE_TO_GROUP) || key.equals(RESET)) {
         record(key, "");
         return "ok";
      }

      if (!ModControl.known(key)) {
         return "err:unknown key";
      }

      String r = ModControl.set(key, v);
      if (!r.startsWith("err:")) {
         record(key, ModControl.get(key)); // what the game took (a clamped number), as the manager will compare
      }

      return r;
   }

   static void record(String key, String value) {
      seq++;
      lines.addElement(seq + "|" + key + "|" + value.replace('\n', ' '));
      while (lines.size() > MAX) {
         lines.removeElementAt(0);
      }
   }

   public static String text() {
      StringBuffer b = new StringBuffer();
      for (int i = 0; i < lines.size(); i++) {
         if (i > 0) b.append('\n');
         b.append((String)lines.elementAt(i));
      }

      return b.toString();
   }

   /** Tests. */
   static void clear() {
      lines.removeAllElements();
      seq = 0;
   }
}
