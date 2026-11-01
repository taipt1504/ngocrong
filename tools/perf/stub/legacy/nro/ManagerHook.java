package nro;

import java.util.Hashtable;

import perfstub.Game;

/**
 * The hook surface of a game.jar built before API 2 (no api, setNotifier, slow, setDesired, requestStop): the manager
 * must fall back to polling and the "mod" command. Behaviour: perfstub.Game in API 1 mode.
 */
public final class ManagerHook {
   static {
      Game.legacy = true;
   }

   private ManagerHook() {
   }

   public static Hashtable snapshot() {
      return Game.snapshot();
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
