package nro.mod.auto;

import nro.model.Char;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * "act uppoint": adds potential points to one stat until there is not enough. Runs on the game thread from
 * ManagerHook.tick (it was a thread of its own that added every 500 ms): one add, then the next once the server has
 * sent the new points (ME_LOAD_POINT, -42) and STEP_MS has passed.
 */
public class AutoUpPotential {
   /** The old thread's pause between two adds. */
   public static final long STEP_MS = 500L;
   /** No new points this long after an add: the run stops rather than add blind. */
   public static final long REPLY_MS = 5000L;
   public static boolean isRunning;
   public static int statType;
   public static int upCount;
   /** Started and not yet finished ("Xong" shown), whatever stopped isRunning. */
   private static boolean active;
   private static boolean sentOnce;
   private static boolean waiting;
   private static long sentAt;
   private static int repliesAtSend;

   public static void start(int stat) {
      statType = stat;
      upCount = 0;
      sentOnce = false;
      waiting = false;
      active = true;
      isRunning = true;
   }

   public static void checkStopMessage(String text) {
      if (isRunning
         && (
            text.toLowerCase().endsWith("tối đa")
               || text.toLowerCase().startsWith("bạn chỉ có")
               || text.toLowerCase().startsWith("bạn cần thêm")
               || text.startsWith("Vui lòng mở giới hạn sức mạnh")
         )) {
         isRunning = false;
      }
   }

   /**
    * Game thread, in game. replies: ME_LOAD_POINT messages the client has received so far (Controller.cmdCount).
    */
   public static void tick(long now, int replies) {
      if (!active) {
         return;
      }

      if (isDue(now, replies)) {
         try {
            add();
         } catch (Exception exception) {
         }

         sent(now, replies);
      }

      if (!isRunning) {
         active = false;
         statType = -1;
         upCount = -1;
         GameScr.info1.addInfo("Xong", 0);
      }
   }

   /** Whether to add now: running, the last add answered by new points (or none yet) and STEP_MS past it. */
   public static boolean isDue(long now, int replies) {
      if (!isRunning) {
         return false;
      }

      if (waiting) {
         if (replies == repliesAtSend) {
            if (now - sentAt >= REPLY_MS) {
               isRunning = false;
            }

            return false;
         }

         waiting = false;
      }

      return !sentOnce || now - sentAt >= STEP_MS;
   }

   /** An add was sent (or tried) at now: wait for the points it brings. */
   public static void sent(long now, int replies) {
      sentOnce = true;
      waiting = true;
      sentAt = now;
      repliesAtSend = replies;
   }

   private static void add() {
      long i = 0L;
      switch (statType) {
         case 0:
            i = Char.myCharz().cHPGoc;
            break;
         case 1:
            i = Char.myCharz().cMPGoc;
            break;
         case 2:
            i = Char.myCharz().cDamGoc;
            break;
         case 3:
            i = Char.myCharz().cDefGoc;
      }

      long j = statType != 0 && statType != 1 ? Char.myCharz().expForOneAdd : 1000L;
      long k = Char.myCharz().cTiemNang;
      long l = 0L;
      if (statType == 3) {
         l = i * 1000L + 50000L;
      } else if (statType == 2) {
         l = i * j;
      } else if (statType == 1 || statType == 0) {
         l = i + j;
      }

      if (k < l) {
         isRunning = false;
         GameScr.info1.addInfo("Không đủ tiềm năng", 0);
         return;
      }

      if (statType != 0 && statType != 1) {
         if (statType == 2) {
            if (k > i && k < 10L * (2L * i + 9L) / 2L * j) {
               upCount = 1;
            }

            if (k > 10L * (2L * i + 9L) / 2L * j && k < 100L * (2L * i + 99L) / 2L * j) {
               upCount = 10;
            }

            if (k > 100L * (2L * i + 99L) / 2L * j) {
               upCount = 100;
            }
         } else if (statType == 3) {
            upCount = 1;
         }
      } else {
         if (k > i && k < 10L * (2L * (i + j) + 180L) / 2L) {
            upCount = 1;
         }

         if (k > 10L * (2L * (i + j) + 180L) / 2L && k < 100L * (2L * (i + j) + 1980L) / 2L) {
            upCount = 10;
         }

         if (k > 100L * (2L * (i + j) + 1980L) / 2L) {
            upCount = 100;
         }
      }

      Service.gI().upPotential(statType, upCount);
   }
}
