package nro;

import java.util.Hashtable;

import perfstub.Game;

/**
 * Bench stand-in for the real nro.ManagerHook (src/dragonboy252/manager/nro/ManagerHook.java): the same public static
 * methods with the same java.* signatures, so the manager binds it exactly as it binds the game. Behaviour: perfstub.Game.
 */
public final class ManagerHook {
   private ManagerHook() {
   }

   public static int api() {
      return Game.api();
   }

   public static void setNotifier(Runnable r) {
      Game.setNotifier(r);
   }

   public static Hashtable snapshot() {
      return Game.snapshot();
   }

   public static Hashtable slow() {
      return Game.slow();
   }

   public static void setDesired(long ver, String[] kv, long nanos) {
      Game.setDesired(ver, kv, nanos);
   }

   public static void requestStop(long id) {
      Game.requestStop(id);
   }

   public static void setPerf(boolean on) {
   }

   public static void post(String[] cmd) {
      Game.post(cmd);
   }

   public static void cancel() {
      Game.cancel();
   }

   public static void setVisible(boolean visible) {
      Game.setVisible(visible);
   }

   public static byte[] icon(int iconId) {
      return new byte[0];
   }

   public static void setIconDir(String dir) {
   }

   public static Object[] takeFreshIcons() {
      return null;
   }

   public static void tick() {
      Game.tick();
   }
}
