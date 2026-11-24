package nro.hook.supply;

import nro.net.Service;
import nro.screen.CrackBallScr;
import nro.screen.GameScr;

/**
 * Auto quay of the Vòng quay ngọc rồng screen, as MOD DP 250 (CrackBallScr.bcc, docs/research/moddp250/03 section 5):
 * "act crackball N" spins N turns, at most 7 balls a packet (the most a player picks by hand), one packet every
 * GAP_MS (DP: every 20 game frames, about 333 ms at 60 FPS; here in real time, since Tốc game changes the frame rate).
 * The packet is the stock SendCrackBall(2, n). Only while the screen is open; closing it or "act crackball 0" stops.
 * Game thread only.
 */
public final class CrackSpin {
   static final long GAP_MS = 333L;
   static final int MAX_BALLS = 7;

   private static int remaining;
   private static long nextAt;

   private CrackSpin() {
   }

   /** "N": spin N turns (0 stops). @return false when not a number */
   public static boolean command(String arg) {
      int n;
      try {
         n = Integer.parseInt(arg.trim());
      } catch (NumberFormatException e) {
         return false;
      }

      if (n < 0) {
         GameScr.info1.addInfo("Số lượt quay không hợp lệ, vui lòng nhập lại!", 0);
         return true;
      }

      remaining = n;
      nextAt = 0L;
      return true;
   }

   /** The screen's "Auto" button (MOD DP 250): asks "Nhập số lượt quay:" with the price; "Stop" while spinning. */
   public static void button() {
      if (remaining > 0) {
         remaining = 0;
         return;
      }

      CrackBallScr scr = CrackBallScr.instance;
      String price = scr == null ? "" : "\n" + scr.pricePerBall + (scr.typePrice == 0 ? " vàng" : " ngọc") + "/1 lượt";
      if (input == null) {
         input = new nro.ui.InputDlg();
      }

      input.show("Nhập số lượt quay:" + price, new nro.ui.Command("OK", new nro.ui.IActionListener() {
         public void perform(int idAction, Object p) {
            String v = input.tfInput.getText().trim();
            nro.GameCanvas.currentDialog = null;
            int n;
            try {
               n = Integer.parseInt(v);
            } catch (NumberFormatException e) {
               n = 0;
            }

            if (n < 1) {
               GameScr.info1.addInfo("Số lượt quay không hợp lệ, vui lòng nhập lại!", 0);
            } else {
               command(String.valueOf(n));
            }
         }
      }, 1, null), 0);
   }

   private static nro.ui.InputDlg input;

   public static boolean running() {
      return remaining > 0;
   }

   /** Balls of the next packet, 0 when done. Pure. */
   static int balls(int remaining) {
      return Math.max(0, Math.min(MAX_BALLS, remaining));
   }

   public static void tick() {
      if (remaining <= 0) {
         return;
      }

      if (!(nro.GameCanvas.currentScreen instanceof CrackBallScr)) {
         remaining = 0; // the screen closed: stop, as DP's Stop
         return;
      }

      long now = System.currentTimeMillis();
      if (now < nextAt) {
         return;
      }

      int n = balls(remaining);
      Service.gI().SendCrackBall((byte)2, (byte)n);
      remaining -= MAX_BALLS;
      nextAt = now + GAP_MS;
   }

   public static String state() {
      return remaining > 0 ? "còn " + remaining + " lượt" : "";
   }

   static int remaining() {
      return remaining;
   }

   static void reset() {
      remaining = 0;
      nextAt = 0L;
   }
}
