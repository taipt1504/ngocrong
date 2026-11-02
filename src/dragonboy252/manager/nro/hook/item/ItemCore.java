package nro.hook.item;

import nro.hook.core.EventBus;
import nro.model.Item;
import nro.net.Cmd;
import nro.net.Service;

/**
 * One clock for every item use of the mod (FEATURES.md 4.6, P1.6): TDLT, the timed buffs of "Item dùng tự động", the
 * pet's items (Bùa x2, the earring) and Viên Capsule kì bí. Two uses are at least SPACING_MS apart, counted from any
 * use of the client (Service.useItem stamps sent: the stock bean, Travel's capsule, act capsule, a tap by hand), and
 * the next one waits for the server's reply to the last (a bag, item-time or auto-play message) up to REPLY_MS, so a
 * lost reply never stops the items for good. When two owners want the clock, the higher priority (the lower number)
 * goes first: a long run of Viên Capsule kì bí never keeps TDLT or a buff waiting. The bag slot is read at the send.
 * Game thread only, but for sent.
 */
public final class ItemCore {
   static final long SPACING_MS = 1500L;
   static final long REPLY_MS = 5000L;
   /** A want older than this is gone: its owner did not ask again in the last frames. */
   static final long WANT_MS = 500L;
   public static final int TDLT = 0;
   public static final int BUFF = 1;
   public static final int PET = 2;
   public static final int CAPSULE = 3;

   /** When the last item use (cmd -43, type 0) of any code left; written by Service.useItem. */
   private static volatile long sentAt = -100000L;
   /** The reply count when that use left. */
   private static volatile int repliesAtSend;
   /** When each owner last wanted the clock and did not get it; 0 when it does not want it. */
   private static final long[] wantAt = new long[4];

   private ItemCore() {
   }

   /** Service.useItem: an item use (type 0) left now, whoever sent it. */
   public static void sent(long now) {
      repliesAtSend = replies();
      sentAt = now;
   }

   /** Replies of the server an item use can bring, drained so far. */
   static int replies() {
      return EventBus.count(Cmd.BAG) + EventBus.count(Cmd.ITEM_TIME) + EventBus.count(Cmd.AUTOPLAY);
   }

   /**
    * Whether the owner of this priority may use an item now: SPACING_MS since the last use, its reply seen (or
    * REPLY_MS gone), and no owner of a higher priority waiting. No side effect: callers ask every frame.
    */
   public static boolean free(int prio, long now) {
      long s = sentAt;
      if (now - s < SPACING_MS || replies() == repliesAtSend && now - s < REPLY_MS) {
         return false;
      }

      for (int p = 0; p < prio; p++) {
         if (wantAt[p] > 0L && now - wantAt[p] < WANT_MS) {
            return false;
         }
      }

      return true;
   }

   /** The owner wanted the clock and was refused (free was false): owners below it wait for it. */
   public static void want(int prio, long now) {
      wantAt[prio] = now;
   }

   /**
    * Uses the item with this template from the bag now (the caller asked free first).
    * @return false when the bag holds none
    */
   public static boolean use(int prio, int templateId) {
      int idx = Item.findBagIndexByTemplateId((short)templateId);
      if (idx < 0) {
         return false;
      }

      wantAt[prio] = 0L;
      Service.gI().useItem((byte)0, (byte)1, (byte)idx, (short)-1); // stamps sent
      return true;
   }

   /** Tests: forget every use and want. */
   static void reset() {
      sentAt = -100000L;
      repliesAtSend = replies();
      for (int i = 0; i < wantAt.length; i++) wantAt[i] = 0L;
   }
}
