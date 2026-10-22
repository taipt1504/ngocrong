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
   private static volatile boolean cancelRequested;
   private static String error = "";
   private static int seq;
   private static int ticks;
   /** About one second at the game's frame rate: the connection to the picked server settles before "Chơi TK". */
   private static final int CONNECTED_TICKS = 25;
   private static int loginStep;
   private static int connectedTicks;

   private ManagerHook() {
   }

   /** Queues a command: {"download"} or {"login", user, pass, serverName}. */
   public static void post(String[] cmd) {
      queue.addElement(cmd);
   }

   /** Drops queued commands and any login half-way (server picked, waiting for the connection) at the next tick. */
   public static void cancel() {
      cancelRequested = true;
   }

   /** Latest state built by tick(), or null until the game has ticked. Keys: see buildSnapshot(). */
   public static Hashtable snapshot() {
      return snapshot;
   }

   public static void tick() {
      try {
         if (cancelRequested) {
            cancelRequested = false;
            queue.removeAllElements();
            loginStep = 0;
            connectedTicks = 0;
         }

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
         loginStep = 0;
      }
   }

   /** @return true when the command is done (ran or failed), false to keep it queued for a later tick */
   private static boolean runCommand(String[] cmd) {
      if ("login".equals(cmd[0])) {
         return login(cmd[1], cmd[2], cmd[3]);
      }

      if ("download".equals(cmd[0])) {
         return download();
      }

      error = "unknown command: " + cmd[0];
      return true;
   }

   /** Presses "Tải dữ liệu" on the server screen, as a player does once per fresh install (one slot = one install). */
   private static boolean download() {
      if (ServerListScreen.loadScreen) {
         return true;
      }

      if (GameCanvas.currentScreen != GameCanvas.serverScreen || ServerListScreen.cmdDownload == null) {
         return false;
      }

      if (!ServerListScreen.isGetData) {
         GameCanvas.serverScreen.perform(2, null);
      }

      return true;
   }

   /**
    * Logs in the way a player does on the server screen, one step per tick:
    * 1. pick the server (ServerScr: setIpSelect + selectServer), with the account saved in RMS;
    * 2. once the new connection has finished its key exchange and been up for CONNECTED_TICKS, press "Chơi TK" (perform(3) = loginSelectedServer).
    * Waits while the game data is not downloaded yet.
    */
   private static boolean login(String user, String pass, String serverName) {
      if (GameCanvas.currentScreen != GameCanvas.serverScreen || ServerListScreen.nameServer == null
         || !ServerListScreen.loadScreen) {
         return false;
      }

      if (loginStep == 0) {
         int idx = -1;
         for (int i = 0; i < ServerListScreen.nameServer.length; i++) {
            if (serverName.equals(ServerListScreen.nameServer[i])) {
               idx = i;
               break;
            }
         }

         if (idx < 0) {
            error = "server not found: " + serverName;
            return true;
         }

         error = "";
         Rms.saveRMSString(Rms.rmsAcc, user);
         Rms.saveRMSString(Rms.rmsPass, pass);
         ServerListScreen.setIpSelect(idx, true);
         GameCanvas.serverScreen.selectServer();
         loginStep = 1;
         connectedTicks = 0;
         return false;
      }

      Session_ME session = Session_ME.gI();
      connectedTicks = session != null && session.isConnected() && session.getKeyComplete ? connectedTicks + 1 : 0;
      if (connectedTicks < CONNECTED_TICKS) {
         return false;
      }

      loginStep = 0;
      GameCanvas.serverScreen.perform(3, null);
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

      h.put("data", ServerListScreen.loadScreen ? "ready" : ServerListScreen.isGetData ? "downloading" : "missing");
      h.put("percent", String.valueOf(ServerListScreen.percent));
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
