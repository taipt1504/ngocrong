package nro.hook.item;

import java.util.Hashtable;
import java.util.Vector;

import nro.hook.core.Values;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Item;
import nro.net.Service;

/**
 * "Sử Dụng Theo Số Lượng" and "Sử Dụng Nâng Cao" of MOD DP 250 (AutoItem.chc): use one item N times, one use every
 * delay ms (at least MIN_DELAY_MS, DP's 100 ms by default), until the bag holds N fewer of it than at the start or
 * none is left. A count above what the bag holds is cut to it, as DP. Run from the manager: "act useitem id,n[,ms]";
 * n 0 stops that item. Several items may run at once. Game thread only.
 */
public final class ItemRepeat {
   public static final long MIN_DELAY_MS = 100L;

   /** One running item: template, how many the bag must still hold to stop, delay, when the next use is due. */
   static final class Run {
      final int itemId;
      final int stopAt;
      final long delayMs;
      long nextAt;

      Run(int itemId, int stopAt, long delayMs) {
         this.itemId = itemId;
         this.stopAt = stopAt;
         this.delayMs = delayMs;
      }
   }

   private static final Vector runs = new Vector();
   private static String last = "";

   private ItemRepeat() {
   }

   /**
    * The bag count at which a run of n uses stops. Pure.
    * @param have the item's count in the bag now
    * @param n    uses asked (above have: cut to have; under 1: 1)
    */
   static int stopAt(int have, int n) {
      return have - Math.max(1, Math.min(n, have));
   }

   /** "id,n[,ms]": starts (or replaces) a run, or stops it with n 0. @return false when malformed */
   public static boolean command(String arg) {
      String[] p = split(arg);
      if (p.length < 2) {
         return false;
      }

      int id = Values.clamp(p[0], 0, 32767);
      int n = Values.clamp(p[1], 0, 1000000);
      long delay = Math.max(MIN_DELAY_MS, p.length > 2 ? Values.clamp(p[2], 0, 3600000) : MIN_DELAY_MS);
      stop(id);
      if (n == 0) {
         nro.screen.GameScr.info1.addInfo("Ngừng Auto " + id, 0);
         return true;
      }

      int have = count(id);
      if (have <= 0) {
         nro.screen.GameScr.info1.addInfo("Không có item " + id, 0);
         return true;
      }

      int to = stopAt(have, n);
      runs.addElement(new Run(id, to, delay));
      last = "Auto '" + id + "': x" + (have - to) + " (" + delay + " Mili Giây)";
      nro.screen.GameScr.info1.addInfo(last, 0);
      return true;
   }

   /** DP's "Sử Dụng Theo Thời Gian": use the item every delay ms while its effect is off, until stopped or none left. */
   public static void timed(int id, long delayMs) {
      stop(id);
      runs.addElement(new Run(id, -1, Math.max(MIN_DELAY_MS, delayMs)));
      nro.screen.GameScr.info1.addInfo("Auto '" + id + "': theo thời gian (" + Math.max(MIN_DELAY_MS, delayMs) + " Mili Giây)", 0);
   }

   /** Whether an auto use of this item runs (the bag menu then shows "Ngừng Auto"). */
   public static boolean running(int id) {
      for (int i = 0; i < runs.size(); i++) {
         if (((Run)runs.elementAt(i)).itemId == id) return true;
      }

      return false;
   }

   /** DP's "Ngừng Auto". */
   public static void stopItem(int id) {
      stop(id);
      nro.screen.GameScr.info1.addInfo("Ngừng Auto " + id, 0);
   }

   private static String[] split(String arg) {
      Vector v = new Vector();
      int from = 0;
      while (from <= arg.length()) {
         int c = arg.indexOf(',', from);
         v.addElement((c < 0 ? arg.substring(from) : arg.substring(from, c)).trim());
         if (c < 0) {
            break;
         }

         from = c + 1;
      }

      String[] a = new String[v.size()];
      v.copyInto(a);
      return a;
   }

   private static void stop(int id) {
      for (int i = runs.size() - 1; i >= 0; i--) {
         if (((Run)runs.elementAt(i)).itemId == id) {
            runs.removeElementAt(i);
         }
      }
   }

   /** Whether this run is over: the bag holds stopAt or fewer. Pure. */
   static boolean done(Run r, int have) {
      return have <= Math.max(0, r.stopAt);
   }

   public static void tick() {
      if (runs.isEmpty() || TaiptMod.isMeDead() || Char.isLoadingMap) {
         return;
      }

      long now = System.currentTimeMillis();
      for (int i = runs.size() - 1; i >= 0; i--) {
         Run r = (Run)runs.elementAt(i);
         int have = count(r.itemId);
         if (r.stopAt < 0 && have > 0 && BuffScheduler.effectOn(r.itemId)) {
            continue; // by time (DP's "Sử Dụng Theo Thời Gian"): not while its effect shows
         }

         if (done(r, have)) {
            runs.removeElementAt(i);
            nro.screen.GameScr.info1.addInfo("Xong Auto " + r.itemId, 0);
            continue;
         }

         if (now >= r.nextAt) {
            int idx = Item.findBagIndexByTemplateId((short)r.itemId);
            if (idx >= 0) {
               Service.gI().useItem((byte)0, (byte)1, (byte)idx, (short)-1);
            }

            r.nextAt = now + r.delayMs;
         }
      }
   }

   private static int count(int id) {
      Item[] bag = Char.myCharz().arrItemBag;
      int n = 0;
      for (int i = 0; bag != null && i < bag.length; i++) {
         if (bag[i] != null && bag[i].template != null && bag[i].template.id == id) {
            n += Math.max(1, bag[i].quantity);
         }
      }

      return n;
   }

   /** Logged out: runs end with the session, as DP's Close. */
   public static void offline() {
      runs.removeAllElements();
   }

   public static void report(Hashtable h) {
      for (int i = 0; i < runs.size(); i++) {
         Run r = (Run)runs.elementAt(i);
         h.put("buff.useitem" + r.itemId, r.stopAt < 0 ? "auto:theo thời gian" : "auto:đến khi còn " + r.stopAt);
      }
   }
}
