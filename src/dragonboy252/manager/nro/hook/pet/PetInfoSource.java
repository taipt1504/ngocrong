package nro.hook.pet;

import nro.hook.core.EventBus;
import nro.net.Cmd;
import nro.net.Service;

/**
 * The pet's info: every PET_INFO (-107) the server sends counts, whoever asked for it (the stock pet panel, a push of
 * the server, our own ask). The mod asks while a feature wants it (view4, the power goal, the pet status, flag, fusion,
 * the pet's bean thresholds) and the last info and the last ask are both older than EVERY_MS: 1 s, as MOD DP 250 asks
 * while its "Chức Năng Up Đệ" run (the 5 min of FEATURES.md E16 is gone with the old principles, 2026-11-24); once
 * more AFTER_STATUS_MS after the mod sent a PET_STATUS (-108), unless an info came meanwhile. Game thread only.
 */
public final class PetInfoSource {
   static final long EVERY_MS = 1000L;
   static final long AFTER_STATUS_MS = 2000L;

   private static long infoAt = -EVERY_MS;
   private static long askedAt = -EVERY_MS;
   /** One ask due at this time after our PET_STATUS; -1 none. */
   private static long followUpAt = -1L;
   private static long statusAt = -1L;
   private static boolean wired;

   private PetInfoSource() {
   }

   /** The server's PET_INFO came (drained) now. */
   static void onInfo(long now) {
      infoAt = now;
   }

   /** The mod sent a PET_STATUS now: one info soon, to see whether the server took it. */
   public static void afterStatus(long now) {
      statusAt = now;
      followUpAt = now + AFTER_STATUS_MS;
   }

   /** When the last PET_INFO came. */
   public static long infoAt() {
      return infoAt;
   }

   /**
    * Whether to ask now; counts the ask when it does. Pure on this class.
    * @param wanted  a feature reads the pet's info
    * @param havePet the character has a pet
    */
   static boolean ask(long now, boolean wanted, boolean havePet) {
      if (!havePet) {
         return false;
      }

      if (followUpAt >= 0L) {
         if (infoAt >= statusAt) {
            followUpAt = -1L; // an info came after our PET_STATUS: nothing to ask
         } else if (now >= followUpAt) {
            followUpAt = -1L;
            askedAt = now;
            return true;
         }
      }

      if (wanted && now - askedAt >= EVERY_MS && now - infoAt >= EVERY_MS) {
         askedAt = now;
         return true;
      }

      return false;
   }

   /** Each frame from the pet keeper: asks the server when due. */
   public static void poll(long now, boolean wanted, boolean havePet) {
      if (!wired) {
         wired = true;
         EventBus.listen(Cmd.PET_INFO, new EventBus.Listener() {
            public void on(EventBus.Event e) {
               onInfo(nro.hook.core.Clock.now());
            }
         });
      }

      if (ask(now, wanted, havePet)) {
         Service.gI().petInfo();
      }
   }

   /**
    * Logged out (ManagerHook): the next session knows nothing of the pet yet and asks at once. Without it an ask of the
    * session before (a login that ended on a dialog, a drop) kept the next one waiting EVERY_MS, so Tự hợp thể and Tự
    * tách hợp thể did nothing for up to 5 min after each login (E2E 2026-11-07).
    */
   public static void offline() {
      reset();
   }

   /** Tests: as at start. */
   static void reset() {
      infoAt = -EVERY_MS;
      askedAt = -EVERY_MS;
      followUpAt = -1L;
      statusAt = -1L;
   }
}
