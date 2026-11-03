package nro.hook.combat;

import java.util.Vector;

/**
 * Lịch sử diệt boss (FEATURES.md 2.13, C4, P2.7): the bosses that died while akb (or Đi săn boss) or the event hunter
 * fought them, for the manager's history: the last MAX as "seq|time ms|boss name|mapId|zone|ours" lines, ours 1 when
 * the boss's last HP drop was our hit, 0 when another's, ? when unknown (HitRates.lastDrop: no drop seen since the
 * target was taken, or it left the map at 5 % or less with its killing drop never seen). Only the boss's own name (a server boss, char id < 0)
 * is kept, never a player's. The manager keeps the lines with a sequence it has not seen yet, as for PickLog. Game
 * thread only.
 */
public final class BossKills {
   private static final int MAX = 50;
   private static final Vector lines = new Vector();
   private static int seq;

   private BossKills() {
   }

   /**
    * Whether a boss we fought died rather than left: HP 0, or gone from the map at 5 % HP or less while we stayed in
    * the map and zone we fought it in, alive and not changing map (a char that leaves the list in our own map or zone
    * change, or while we are dead, is no death). Pure.
    */
   public static boolean died(long hp, long hpFull, boolean gone, boolean sameZone, boolean meDead, boolean changing) {
      if (hp <= 0L) {
         return true;
      }

      return gone && sameZone && !meDead && !changing && hpFull > 0L && hp * 20L <= hpFull;
   }

   /**
    * Whose the killing drop was for the history (HitRates.OURS, NOT_OURS, UNKNOWN): a boss gone from the map with HP
    * left (died through its 5 % rule) had its killing drop unseen, so that is unknown. Pure.
    */
   public static int whose(long hp, int lastDrop) {
      return hp > 0L ? HitRates.UNKNOWN : lastDrop;
   }

   /** @param whose HitRates.OURS, NOT_OURS or UNKNOWN */
   public static void add(String boss, int mapId, int zone, long at, int whose) {
      String name = boss == null ? "" : boss.replace('|', '/').replace('\n', ' ');
      seq++;
      String ours = whose == HitRates.OURS ? "1" : whose == HitRates.NOT_OURS ? "0" : "?";
      lines.addElement(seq + "|" + at + "|" + name + "|" + mapId + "|" + zone + "|" + ours);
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

   static void clear() {
      lines.removeAllElements();
   }
}
