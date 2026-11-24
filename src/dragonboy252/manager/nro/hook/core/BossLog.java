package nro.hook.core;

import java.util.Vector;

/**
 * The server's boss notices as MOD DP 250 keeps them (AutoChatVip.ceg/ceh, docs/research/moddp250/04 section 4.2), for
 * the manager's "Thông báo boss" history: "BOSS X vừa xuất hiện tại Y" (or "appear at") and "P: Đã tiêu diệt được X
 * mọi người đều ngưỡng mộ.". The last MAX as "seq|time ms|a|boss|map name|" (appeared) or "seq|time ms|k|boss||killer"
 * (killed) lines; the manager keeps the lines with a sequence it has not seen yet, as for BossKills. The running text
 * comes on the network thread (GameScr.chatVip), the snapshot reads on the game thread: both under LOCK.
 */
public final class BossLog {
   static final int MAX = 50;
   private static final Object LOCK = new Object();
   private static final Vector lines = new Vector();
   private static int seq;

   private BossLog() {
   }

   /**
    * {kind, boss, map, killer} of a notice: kind "a" appeared, "k" killed; null for any other text. Pure.
    */
   static String[] parse(String text) {
      if (text == null) {
         return null;
      }

      String t = text.trim();
      while (t.startsWith("!")) {
         t = t.substring(1).trim();
      }

      String low = t.toLowerCase();
      int kill = low.indexOf(": đã tiêu diệt được ");
      if (kill > 0) {
         String who = t.substring(0, kill).trim();
         String boss = t.substring(kill + ": đã tiêu diệt được ".length());
         int tail = boss.toLowerCase().indexOf(" mọi người");
         if (tail >= 0) {
            boss = boss.substring(0, tail);
         }

         boss = boss.trim();
         return boss.length() > 0 ? new String[] {"k", boss, "", who} : null;
      }

      int appear = low.indexOf(" appear at ");
      if (low.startsWith("boss ") && appear > 5) {
         return new String[] {"a", t.substring(5, appear).trim(), t.substring(appear + " appear at ".length()).trim(), ""};
      }

      String[] vi = nro.hook.farm.BossHunt.parse(t);
      return vi != null ? new String[] {"a", vi[0], vi[1], ""} : null;
   }

   /** Any thread: a running text line of the server (GameScr.chatVip). */
   public static void onServerChat(String text) {
      String[] p = parse(text);
      if (p == null) {
         return;
      }

      synchronized (LOCK) {
         seq++;
         lines.addElement(seq + "|" + System.currentTimeMillis() + "|" + p[0] + "|" + safe(p[1]) + "|" + safe(p[2]) + "|"
            + safe(p[3]));
         while (lines.size() > MAX) {
            lines.removeElementAt(0);
         }
      }
   }

   private static String safe(String s) {
      return s.replace('|', '/').replace('\n', ' ');
   }

   public static String text() {
      synchronized (LOCK) {
         StringBuffer b = new StringBuffer();
         for (int i = 0; i < lines.size(); i++) {
            if (i > 0) b.append('\n');
            b.append((String)lines.elementAt(i));
         }

         return b.toString();
      }
   }
}
