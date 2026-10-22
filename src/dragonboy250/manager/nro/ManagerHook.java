package nro;

import java.util.Hashtable;
import java.util.Vector;

import nro.hook.combat.Reviver;
import nro.hook.combat.TargetKeeper;
import nro.hook.control.ModControl;
import nro.hook.core.Travel;
import nro.hook.core.TripLock;
import nro.hook.core.ZoneKeeper;
import nro.hook.farm.FarmEngine;
import nro.hook.item.BuffScheduler;
import nro.hook.item.DropQueue;
import nro.hook.item.SellTrip;
import nro.hook.pet.PetKeeper;
import nro.hook.supply.BeanKeeper;
import nro.hook.supply.TdltKeeper;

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
   /** Timers count wall-clock time: the frame period changes with the mod's game speed (td). */
   private static final long SNAPSHOT_MS = 400L;
   /** The connection to the picked server settles this long before "Chơi TK". */
   private static final long CONNECTED_MS = 1000L;
   private static final Vector queue = new Vector();
   private static volatile Hashtable snapshot;
   private static volatile boolean cancelRequested;
   /** Set by the first manager command: from then on the features that fight the manager stay off. */
   private static volatile boolean managed;
   private static String error = "";
   private static String modResult = "";
   private static int seq;
   private static long lastSnapshotAt;
   private static int loginStep;
   private static long connectedSince;

   private ManagerHook() {
   }

   /**
    * Queues a command: {"download"}, {"login", user, pass, serverName}, or {"mod", key1, value1, key2, value2, ...}
    * (ModControl keys; runs once in game with the bag loaded).
    */
   public static void post(String[] cmd) {
      managed = true;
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
      if (cancelRequested) {
         cancelRequested = false;
         queue.removeAllElements();
         loginStep = 0;
         connectedSince = 0L;
      }

      if (managed) {
         guard();
      }

      if (!queue.isEmpty()) {
         String[] cmd = (String[])queue.elementAt(0);
         boolean done;
         try {
            done = runCommand(cmd);
         } catch (Throwable t) {
            // one failing command must not take the others with it
            error = cmd[0] + ": " + t;
            loginStep = 0;
            done = true;
         }

         if (done) {
            queue.removeElementAt(0);
            seq++;
            lastSnapshotAt = 0L;
         }
      }

      if (inGame()) {
         countMyDrops();
         try {
            gotoStep();
         } catch (Throwable t) {
            error = "goto: " + t;
            gotoMap = -1;
            TripLock.release("goto");
         }

         try {
            BuffScheduler.tick();
         } catch (Throwable t) {
            error = "buff: " + t;
         }

         try {
            Reviver.tick();
         } catch (Throwable t) {
            error = "revive: " + t;
         }

         try {
            PetKeeper.tick();
            TargetKeeper.tick();
            BeanKeeper.tick();
            TdltKeeper.tick();
            DropQueue.tick();
            SellTrip.tick();
         } catch (Throwable t) {
            error = "items: " + t;
         }

         try {
            ZoneKeeper.tick();
            FarmEngine.tick();
         } catch (Throwable t) {
            error = "farm: " + t;
         }
      }

      long now = System.currentTimeMillis();
      if (now - lastSnapshotAt >= SNAPSHOT_MS) {
         lastSnapshotAt = now;
         try {
            snapshot = buildSnapshot();
         } catch (Throwable t) {
            error = "snapshot: " + t;
         }
      }
   }

   /**
    * Keeps off the mod features that would take login or the game loop away from the manager
    * (docs/control-manager/MODS.md 2.5): auto reconnect, lag check logout, exit at pet power, Firebase commands.
    */
   private static void guard() {
      AutoReconnect.isAutoReconnect = false;
      LagChecker.enabled = false;
      AutoExitOnPetPower.isEnabled = false;
      HeroMod.remoteControlMode = 1;
   }

   /** The manager tracks a pet power goal for this account: keep pet info coming (60 s). */
   public static boolean petGoalWanted;
   /** The manager says this slot is not on screen: paint about once a second instead of every frame. */
   private static volatile boolean hidden;
   private static long lastPaint;
   private static long lastZonePoll;
   private static long lastPetPoll;

   /**
    * Replaces the mod's unconditional polling in HeroMod.update (zone list and pet info every ~0.8 s, pickItem(-1) at
    * home every ~0.4 s: 56 % of client traffic in docs/research/capture.md; features/display-perf-misc.md F69/F28).
    * Asks only when a feature uses the answer, at most every 30 s (zones) / 60 s (pet), like a player opening the
    * panel. The home pick-up of the mod is dropped: the stock client never sends pickItem(-1).
    */
   /** From Char.addInfo (patched by tools/manager/apply_hooks.py): chat bubbles of every char in the map. */
   public static void onChat(Char c, String text) {
      PetKeeper.onChat(c, text);
   }

   /** A pet status was just changed: confirm it with the next pet info instead of waiting a minute. */
   public static void askPetInfoSoon() {
      lastPetPoll = System.currentTimeMillis() - 58000L;
   }

   /**
    * Called at the top of GameCanvas.paint. A hidden slot still paints about once a second, never zero: some game
    * logic runs inside paint (the captcha mob is cleared in MobCapcha.paint, the TDHS freeze timer in GameScr.paint).
    */
   /** From the manager (any thread): whether this slot is on screen. Not queued: it must not wait behind a login. */
   public static void setVisible(boolean visible) {
      hidden = !visible;
   }

   public static boolean shouldPaint() {
      if (!hidden) {
         return true;
      }

      long now = System.currentTimeMillis();
      if (now - lastPaint < 1000L && GameScr.gI().mobCapcha == null) {
         return false;
      }

      lastPaint = now;
      return true;
   }

   public static void periodicRequests() {
      long now = System.currentTimeMillis();
      if ((BossZoneScanner.isEnabled || AutoJoinZone.isActive) && now - lastZonePoll >= 30000L) {
         lastZonePoll = now;
         Service.gI().openUIZone();
      }

      boolean petFeature = AutoKaioken.autoKaioken || PetHelper.isAttackOnPetCall || ModInfoOverlay.showPetInfo
         || AutoUseBuffItems.isAutoPorata || HeroMod.petBeanMode == 0 || PetKeeper.mode >= 0 || petGoalWanted;
      if (Char.myCharz().havePet && petFeature && now - lastPetPoll >= 60000L) {
         lastPetPoll = now;
         Service.gI().petInfo();
      }
   }

   /** "Đi tới map" from the manager: walk there with the Xmap stepper (Travel); -1 when idle. */
   private static int gotoMap = -1;
   private static String gotoState = "";

   private static void gotoStep() {
      if (gotoMap < 0) {
         return;
      }

      if (!TripLock.acquire("goto")) {
         return;
      }

      String r = Travel.to(gotoMap);
      if (!r.equals("go")) {
         gotoState = r.equals("ok") ? "ok:" + gotoMap : r;
         gotoMap = -1;
         TripLock.release("goto");
      } else {
         gotoState = "go:" + gotoMap;
      }
   }

   private static int myDrops;
   private static final java.util.Hashtable seenDrops = new java.util.Hashtable();

   /** Items that appear on the ground owned by us: the server gives the drop to the killer (comparison metric). */
   private static void countMyDrops() {
      int me = Char.myCharz().charID;
      for (int i = 0; i < GameScr.vItemMap.size(); i++) {
         ItemMap it = (ItemMap)GameScr.vItemMap.elementAt(i);
         Integer key = new Integer(it.itemMapID);
         if (it.playerId == me && !seenDrops.containsKey(key)) {
            seenDrops.put(key, Boolean.TRUE);
            myDrops++;
         }
      }

      if (seenDrops.size() > 1000) {
         seenDrops.clear();
      }
   }

   private static boolean inGame() {
      return GameCanvas.currentScreen != null && GameCanvas.currentScreen == GameScr.instance
         && !Char.isLoadingMap && Char.myCharz().arrItemBag != null;
   }

   /** @return true when the command is done (ran or failed), false to keep it queued for a later tick */
   private static boolean runCommand(String[] cmd) {
      if ("login".equals(cmd[0])) {
         return login(cmd[1], cmd[2], cmd[3]);
      }

      if ("download".equals(cmd[0])) {
         return download();
      }

      if ("goto".equals(cmd[0])) {
         if (!inGame()) {
            return false;
         }

         gotoMap = Integer.parseInt(cmd[1]);
         gotoState = "";
         return true;
      }

      if ("owners".equals(cmd[0])) {
         java.util.Vector v = new java.util.Vector();
         for (int i = 1; i < cmd.length; i++) {
            v.addElement(cmd[i]);
         }

         BeanKeeper.owners = v;
         return true;
      }

      if ("mod".equals(cmd[0])) {
         if (!inGame()) {
            return false;
         }

         StringBuffer sb = new StringBuffer();
         for (int i = 1; i + 1 < cmd.length; i += 2) {
            String r;
            try {
               r = ModControl.known(cmd[i]) ? ModControl.set(cmd[i], cmd[i + 1]) : "err:unknown key";
            } catch (Throwable t) {
               r = "err:" + t;
            }

            if (sb.length() > 0) {
               sb.append(';');
            }

            sb.append(cmd[i]).append('=').append(r);
         }

         modResult = sb.toString();
         return true;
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
    * 2. once the new connection has finished its key exchange and been up for CONNECTED_MS, press "Chơi TK" (perform(3) = loginSelectedServer).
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
         connectedSince = 0L;
         return false;
      }

      Session_ME session = Session_ME.gI();
      if (session == null || !session.isConnected() || !session.getKeyComplete) {
         connectedSince = 0L;
         return false;
      }

      long now = System.currentTimeMillis();
      if (connectedSince == 0L) {
         connectedSince = now;
      }

      if (now - connectedSince < CONNECTED_MS) {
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
         StringBuffer keys = new StringBuffer();
         for (int i = 0; i < ModControl.KEYS.length; i++) {
            String k = ModControl.KEYS[i];
            h.put("mod." + k, ModControl.get(k));
            keys.append(i > 0 ? "," : "").append(k);
         }

         for (int i = 0; i < BuffScheduler.KEYS.length; i++) {
            String st = BuffScheduler.status(i);
            if (st.length() > 0) {
               h.put("buff." + BuffScheduler.KEYS[i], st);
            }
         }

         h.put("modKeys", keys.toString());
         FarmEngine.report(h);
         h.put("zone", String.valueOf(TileMap.zoneID));
         h.put("zone.state", ZoneKeeper.state());
         h.put("bagFree", String.valueOf(Item.getEmptyBagSlotCount()));
         h.put("stat.mydrops", String.valueOf(myDrops));
         h.put("goto", gotoState);
         h.put("mapId", String.valueOf(TileMap.mapID));
         h.put("tdlt.on", TdltKeeper.active() ? "1" : "0");
         h.put("tdlt.stock", String.valueOf(Item.findBagIndexByTemplateId((short)521) >= 0 ? 1 : 0));
         h.put("gems", String.valueOf(Char.myCharz().luong));
         Char pet = Char.myPetz();
         h.put("pet.has", Char.myCharz().havePet ? "1" : "0");
         if (Char.myCharz().havePet) {
            h.put("pet.power", String.valueOf(pet.cPower));
            h.put("pet.status", String.valueOf(pet.petStatus));
         }

         if (PetKeeper.mode >= 0 || PetKeeper.answerCall || PetKeeper.keepFused) {
            h.put("buff.petmode", PetKeeper.state());
         }

         if (BeanKeeper.eat || BeanKeeper.harvest || BeanKeeper.ask || BeanKeeper.donate) {
            h.put("buff.eatbean", BeanKeeper.state());
            h.put("spend.bean", String.valueOf(BeanKeeper.eaten));
         }

         if (BeanKeeper.donate) {
            h.put("spend.chodau", String.valueOf(BeanKeeper.donated));
         }

         if (TdltKeeper.use || TdltKeeper.buy) {
            h.put("buff.tdlt", TdltKeeper.state());
            h.put("tdlt.price", String.valueOf(TdltKeeper.price));
         }

         if (TdltKeeper.buy) {
            h.put("spend.tdltbuy", String.valueOf(TdltKeeper.bought));
            h.put("spend.tdltgems", String.valueOf(TdltKeeper.gemsSpent));
         }

         if (SellTrip.enabled) {
            h.put("spend.sell", String.valueOf(SellTrip.sold));
            h.put("spend.sellgold", String.valueOf(SellTrip.goldGained));
            h.put("buff.sell", SellTrip.state());
         }

         if (DropQueue.enabled) {
            h.put("spend.drop", String.valueOf(DropQueue.dropped));
            h.put("buff.drop", DropQueue.state());
         }

         if (Reviver.enabled) {
            h.put("spend.ahs", String.valueOf(Reviver.used));
            h.put("buff.ahs", Reviver.state());
         }
         // for the manager's alerts (features/display-perf-misc.md (b))
         h.put("captcha", GameScr.gI().mobCapcha != null ? "1" : "0");
         h.put("stamina", String.valueOf(Char.myCharz().cStamina));
         StringBuffer players = new StringBuffer();
         StringBuffer bosses = new StringBuffer();
         for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
            Char c = (Char)GameScr.vCharInMap.elementAt(i);
            if (c == null || c.isPet || c.isMiniPet || c.cName == null || c.cName.length() == 0
               || c.cName.charAt(0) == '$' || c.cName.charAt(0) == '#') { // other players' pets and copies
               continue;
            }

            StringBuffer to = c.charID > 0 ? players : bosses;
            to.append(to.length() > 0 ? "\n" : "").append(c.cName);
         }

         h.put("players", players.toString());
         h.put("bosses", bosses.toString());
      }

      h.put("modResult", modResult);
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
