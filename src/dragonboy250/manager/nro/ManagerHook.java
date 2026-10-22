package nro;

import java.util.Hashtable;
import java.util.Vector;

/**
 * Control Manager side of one game instance (one emulator slot).
 *
 * The manager calls snapshot() and post() through reflection from its own threads, so the API uses java.* types
 * only. Commands run in tick(), on the game thread: the slot's RMS is bound to that thread (MIDletBridge.threadRms),
 * and game statics are not thread-safe. tick() is called at the top of GameCanvas.update
 * (tools/manager/apply_hooks.py re-inserts that call after a regen).
 *
 * No lambdas here: game classes are rewritten to class version 49.
 */
public final class ManagerHook {
   private static final int SNAPSHOT_EVERY = 10;
   private static final Vector queue = new Vector();
   private static volatile Hashtable snapshot;
   private static String error = "";
   private static int seq;
   private static int ticks;

   private ManagerHook() {
   }

   /** Queues a command. {"login", user, pass, serverName} is the only one so far. */
   public static void post(String[] cmd) {
      queue.addElement(cmd);
   }

   /** Latest state built by tick(), or null until the game has ticked. Keys: see buildSnapshot(). */
   public static Hashtable snapshot() {
      return snapshot;
   }

   public static void tick() {
      try {
         if (!queue.isEmpty() && runCommand((String[])queue.elementAt(0))) {
            queue.removeElementAt(0);
            seq++;
            ticks = 0;
         }

         if (ticks-- <= 0) {
            ticks = SNAPSHOT_EVERY;
            snapshot = buildSnapshot();
         }
      } catch (Throwable t) {
         error = String.valueOf(t);
         queue.removeAllElements();
      }
   }

   /** @return true when the command is done (ran or failed), false to keep it queued for a later tick */
   private static boolean runCommand(String[] cmd) {
      if ("login".equals(cmd[0])) {
         if (GameCanvas.currentScreen != GameCanvas.serverScreen || ServerListScreen.nameServer == null) {
            return false;
         }

         int idx = -1;
         for (int i = 0; i < ServerListScreen.nameServer.length; i++) {
            if (cmd[3].equals(ServerListScreen.nameServer[i])) {
               idx = i;
               break;
            }
         }

         if (idx < 0) {
            error = "server not found: " + cmd[3];
            return true;
         }

         error = "";
         Rms.saveRMSString(Rms.rmsAcc, cmd[1]);
         Rms.saveRMSString(Rms.rmsPass, cmd[2]);
         ServerListScreen.setIpSelect(idx, true);
         ServerListScreen.tWaitToLogin = 0;
         ServerListScreen.waitToLogin = true;
         return true;
      }

      error = "unknown command: " + cmd[0];
      return true;
   }

   private static Hashtable buildSnapshot() {
      Hashtable h = new Hashtable();
      mScreen s = GameCanvas.currentScreen;
      String screen = "OTHER";
      if (s == null || s == SplashScr.instance) {
         screen = "SPLASH";
      } else if (s == GameCanvas.serverScreen) {
         screen = "SERVER_LIST";
      } else if (s == GameCanvas.loginScr) {
         screen = "LOGIN";
      } else if (s == GameCanvas.selectCharScr) {
         screen = "SELECT_CHAR";
      } else if (s == GameScr.instance) {
         screen = "IN_GAME";
      }

      h.put("screen", screen);
      h.put("connected", String.valueOf(Session_ME.gI() != null && Session_ME.gI().isConnected()));
      h.put("server", LoginScr.serverName != null ? LoginScr.serverName : "");
      if (screen.equals("IN_GAME")) {
         h.put("char", Char.myCharz().cName);
         h.put("map", TileMap.mapName != null ? TileMap.mapName : "");
      }

      if (GameCanvas.currentDialog != null && GameCanvas.currentDialog == GameCanvas.msgdlg && GameCanvas.msgdlg.info != null) {
         h.put("dialog", join(GameCanvas.msgdlg.info, " "));
      }

      if (ServerListScreen.nameServer != null) {
         h.put("servers", join(ServerListScreen.nameServer, "\n"));
      }

      h.put("error", error);
      h.put("seq", String.valueOf(seq));
      h.put("pending", String.valueOf(queue.size()));
      return h;
   }

   private static String join(String[] a, String sep) {
      StringBuffer sb = new StringBuffer();
      for (int i = 0; i < a.length; i++) {
         if (i > 0) {
            sb.append(sep);
         }

         sb.append(a[i]);
      }

      return sb.toString();
   }
}
