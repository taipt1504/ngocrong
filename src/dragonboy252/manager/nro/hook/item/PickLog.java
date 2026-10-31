package nro.hook.item;

import java.util.Vector;

/**
 * Our picks as the server confirmed them, for the manager's "Lịch sử nhặt": the last MAX events as
 * "seq|time ms|templateId|quantity|mapId|source" lines, source being the event creature the pick came from (or "").
 * The manager keeps the ones with a sequence it has not seen yet, so a missed poll loses nothing while fewer than MAX
 * picks happen in between. Game thread only.
 */
public final class PickLog {
   private static final int MAX = 100;
   private static final Vector lines = new Vector();
   private static int seq;

   private PickLog() {
   }

   public static void add(int templateId, int quantity, int mapId, String source) {
      seq++;
      lines.addElement(seq + "|" + System.currentTimeMillis() + "|" + templateId + "|" + Math.max(1, quantity) + "|" + mapId + "|" + source);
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
}
