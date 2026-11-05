package nro.hook.ui;

import nro.GameCanvas;
import nro.util.Rms;

/**
 * Che tên đăng nhập (loginmask, on by default; user's request 2026-11-05): the game shows MASK wherever it would show
 * the account name (the login screen's account field, the game panel's "Máy chủ ...: <account>" line). Only the drawing
 * changes: the field keeps the real name, so the login sends the real name and password. Kept in the RMS, so it holds
 * from the login screen on, before a mod group reaches the game. Game thread only.
 */
public final class LoginMask {
   public static final String MASK = "taiptdev";
   /** -1 (never set) counts as on. */
   private static boolean on = Rms.loadRMSInt("loginMask") != 0;

   private LoginMask() {
   }

   public static boolean on() {
      return on;
   }

   public static void set(boolean value) {
      on = value;
      Rms.saveRMSInt("loginMask", value ? 1 : 0);
      tick();
   }

   /** Every frame: the login screen's account field paints MASK while on. */
   public static void tick() {
      if (GameCanvas.loginScr != null && GameCanvas.loginScr.tfUser != null) {
         GameCanvas.loginScr.tfUser.mask = on ? MASK : null;
      }
   }

   /** What a screen shows for the account name: MASK while on and a name is set. */
   public static String shown(String user) {
      return on && user != null && user.length() > 0 ? MASK : user;
   }
}
