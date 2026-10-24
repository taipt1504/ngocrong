package nro;

import java.util.Hashtable;
import java.util.Vector;

import nro.hook.combat.Reviver;
import nro.hook.combat.TargetKeeper;
import nro.hook.control.ModControl;
import nro.hook.core.Bench;
import nro.hook.core.Travel;
import nro.hook.core.TripLock;
import nro.hook.core.Values;
import nro.hook.core.ZoneKeeper;
import nro.hook.farm.FarmEngine;
import nro.hook.item.BuffScheduler;
import nro.hook.item.DropQueue;
import nro.hook.item.SellTrip;
import nro.hook.item.StashTrip;
import nro.hook.pet.PetKeeper;
import nro.hook.supply.BeanKeeper;
import nro.hook.supply.TdltKeeper;
import nro.map.TileMap;
import nro.mod.LagChecker;
import nro.mod.ModInfoOverlay;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoExitOnPetPower;
import nro.mod.auto.AutoJoinZone;
import nro.mod.auto.AutoKaioken;
import nro.mod.auto.AutoReconnect;
import nro.mod.auto.AutoUseBuffItems;
import nro.mod.auto.BossZoneScanner;
import nro.mod.auto.PetHelper;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemMap;
import nro.net.Service;
import nro.net.Session_ME;
import nro.screen.GameScr;
import nro.screen.LoginScr;
import nro.screen.ServerListScreen;
import nro.screen.SplashScr;
import nro.screen.mScreen;
import nro.util.Rms;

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
   /** The queued commands the pending cancel drops: only those queued before it, never a later "offline". */
   private static Vector cancelDrop = new Vector();
   /**
    * Auto login keeps the slot between two attempts ("offline"): stay on the server list, connection closed, the
    * game's own 5 s reconnect held off, until the next "login".
    */
   private static boolean holdOffline;
   /** Set by the first manager command: from then on the features that fight the manager stay off. */
   private static volatile boolean managed;
   private static String error = "";
   private static String modResult = "";
   private static int seq;
   private static long lastSnapshotAt;
   private static int loginStep;
   private static long connectedSince;
   /**
    * Manager-paced dialing while a login waits for a crowded server (docs/control-manager/features/auto-login.md):
    * redial dialMs after a drop instead of the game's 5 s, hang up a connection that got no key in keyWaitMs. 0 = the
    * game's own pace. dials / keyMs for the snapshot: dial count of this login, last connect-to-key time.
    */
   private static long dialMs;
   private static long keyWaitMs;
   private static long lastDialAt;
   private static long upSince;
   private static int dials;
   private static long keyMs = -1L;
   /**
    * Keep the keyed connection through "Hệ thống đang quá tải" (docs/control-manager/features/auto-login.md section 6):
    * the server answers the login with that dialog and leaves the socket open, so the login is sent again on the same
    * connection every reloginMs (0 = off) instead of hanging up and dialing again, which on Vũ trụ 15 took up to 200
    * dials before a key. "Vui lòng chờ một lát nữa" (a throttle) waits three intervals.
    */
   private static long reloginMs;
   private static boolean loginActive;
   private static Object dialogSeen;
   private static long dialogSeenAt;
   private static int relogins;
   private static long lastReloginAt;

   private ManagerHook() {
   }

   /**
    * Queues a command: {"download"}, {"login", user, pass, serverName}, or {"mod", key1, value1, key2, value2, ...}
    * (ModControl keys; runs once in game with the bag loaded).
    */
   public static void post(String[] cmd) {
      managed = true;
      synchronized (queue) {
         queue.addElement(cmd);
      }
   }

   /**
    * Drops the commands queued so far and any login half-way (server picked, waiting for the connection) at the next
    * tick. A command posted after this call stays: the manager sends "offline" right behind a cancel, and when the game
    * ticked only after both, the old wholesale clear dropped it too; the game then kept redialing and went to the
    * login screen, where the next attempt waited 60 s for the server list (Vũ trụ 15, 2026-10-24, 13 of 25 attempts).
    */
   public static void cancel() {
      synchronized (queue) {
         for (int i = 0; i < queue.size(); i++) {
            cancelDrop.addElement(queue.elementAt(i));
         }

         cancelRequested = true;
      }
   }

   /** Latest state built by tick(), or null until the game has ticked. Keys: see buildSnapshot(). */
   public static Hashtable snapshot() {
      return snapshot;
   }

   public static void tick() {
      if (cancelRequested) {
         endLogin("cancel");
         synchronized (queue) {
            for (int i = 0; i < cancelDrop.size(); i++) {
               queue.removeElement(cancelDrop.elementAt(i));
            }

            cancelDrop.removeAllElements();
            cancelRequested = false;
         }

         loginStep = 0;
         connectedSince = 0L;
      }

      if (managed) {
         guard();
      }

      if (loginActive) {
         relogin();
      }

      if (holdOffline) {
         ServerListScreen.timeReconnect = System.currentTimeMillis() + 60000L; // no dialing while waiting
         if (Session_ME.gI() != null && Session_ME.gI().isConnected()) {
            Session_ME.gI().close();
         }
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
            queue.removeElement(cmd);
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
            Travel.stop();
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
            StashTrip.tick();
         } catch (Throwable t) {
            error = "items: " + t;
         }

         try {
            Bench.tick();
         } catch (Throwable t) {
            error = "bench: " + t;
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
    * (docs/control-manager/MODS.md 2.5): auto reconnect, lag check logout, exit at pet power.
    */
   private static void guard() {
      AutoReconnect.isAutoReconnect = false;
      LagChecker.enabled = false;
      AutoExitOnPetPower.isEnabled = false;
   }

   /** The manager says this slot is not on screen: paint about once a second instead of every frame. */
   private static volatile boolean hidden;
   private static long lastPaint;
   private static long lastZonePoll;

   /** From Char.addInfo (patched by tools/manager/apply_hooks.py): chat bubbles of every char in the map. */
   public static void onChat(Char c, String text) {
      PetKeeper.onChat(c, text);
   }

   /** From the manager (any thread): whether this slot is on screen. Not queued: it must not wait behind a login. */
   public static void setVisible(boolean visible) {
      hidden = !visible;
   }

   /**
    * Called at the top of GameCanvas.paint. A hidden slot still paints about once a second, never zero: some game
    * logic runs inside paint (the captcha mob is cleared in MobCapcha.paint, the TDHS freeze timer in GameScr.paint,
    * the attack packet at the end of the cast animation).
    */
   public static boolean shouldPaint() {
      if (!hidden) {
         return true;
      }

      long now = System.currentTimeMillis();
      // The attack packet leaves from the cast animation's paint (Char.paintCharWithSkill -> setAttack), and the
      // skill bar paint clears paintCanNotUseSkill: a farming slot off screen paints during casts and at 10 / s.
      Char me = Char.myCharz();
      long gap = me != null && me.skillPaint != null ? 0L : FarmEngine.running() ? 100L : 1000L;
      if (now - lastPaint < gap && GameScr.gI().mobCapcha == null) {
         return false;
      }

      lastPaint = now;
      return true;
   }

   /**
    * Replaces the mod's unconditional polling in TaiptMod.update (zone list and pet info every ~0.8 s, pickItem(-1) at
    * home every ~0.4 s: 56 % of client traffic in docs/research/capture.md; features/display-perf-misc.md F69/F28).
    * Asks only when a feature uses the answer, at most every 30 s (zones) / 60 s (pet), like a player opening the
    * panel. The home pick-up of the mod is dropped: the stock client never sends pickItem(-1).
    */
   public static void periodicRequests() {
      long now = System.currentTimeMillis();
      if ((BossZoneScanner.isEnabled || AutoJoinZone.isActive) && now - lastZonePoll >= 30000L) {
         lastZonePoll = now;
         Service.gI().openUIZone();
      }

      boolean modPetFeature = AutoKaioken.autoKaioken || PetHelper.isAttackOnPetCall || ModInfoOverlay.showPetInfo
         || AutoUseBuffItems.isAutoPorata || TaiptMod.petBeanMode == 0;
      PetKeeper.pollPetInfo(now, modPetFeature);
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

   private static String mapList;
   private static String[] mapListOf;

   /**
    * Map names for the manager's map picker: "planet|id=name;id=name" lines, the mod's planet groups first, then
    * every other named map under "Khác". Built once per name table.
    */
   private static String mapList() {
      if (TileMap.mapNames == null) {
         return "";
      }

      if (mapListOf == TileMap.mapNames) {
         return mapList;
      }

      StringBuffer b = new StringBuffer();
      java.util.Hashtable listed = new java.util.Hashtable();
      String[] order = {"Trái đất", "Namếc", "Xayda", "Fide", "Yardart", "Tương lai", "Cold", "Ngũ Hành Sơn", "Potaufeu", "Bang hội"};
      for (int o = 0; o < order.length; o++) {
         int[] ids = (int[])nro.mod.xmap.XMap.planetMaps.get(order[o]);
         if (ids == null) {
            continue;
         }

         b.append(b.length() > 0 ? "\n" : "").append(order[o]).append('|');
         for (int i = 0; i < ids.length; i++) {
            if (ids[i] >= 0 && ids[i] < TileMap.mapNames.length) {
               b.append(i > 0 ? ";" : "").append(ids[i]).append('=').append(clean(TileMap.mapNames[ids[i]]));
               listed.put(new Integer(ids[i]), Boolean.TRUE);
            }
         }
      }

      StringBuffer other = new StringBuffer();
      for (int i = 0; i < TileMap.mapNames.length; i++) {
         String n = TileMap.mapNames[i];
         if (n != null && n.trim().length() > 0 && !listed.containsKey(new Integer(i))) {
            other.append(other.length() > 0 ? ";" : "").append(i).append('=').append(clean(n));
         }
      }

      if (other.length() > 0) {
         b.append("\nKhác|").append(other);
      }

      mapList = b.toString();
      mapListOf = TileMap.mapNames;
      return mapList;
   }

   private static String clean(String s) {
      return s.replace(';', ',').replace('|', '/').replace('=', '-').replace('\n', ' ');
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
         if (cmd.length >= 6) {
            dialMs = Values.clamp(cmd[4], 0, 60000);
            keyWaitMs = Values.clamp(cmd[5], 1000, 60000);
         }

         reloginMs = cmd.length >= 7 ? Values.clamp(cmd[6], 0, 600000) : 0L;

         return login(cmd[1], cmd[2], cmd[3]);
      }

      if ("download".equals(cmd[0])) {
         return download();
      }

      if ("offline".equals(cmd[0])) {
         loginStep = 0;
         endLogin("offline");
         GameCanvas.endDlg();
         if (Session_ME.gI() != null) {
            Session_ME.gI().close();
         }

         if (GameCanvas.currentScreen != GameCanvas.serverScreen) {
            GameCanvas.serverScreen.switchToMe();
         }

         holdOffline = true;
         return true;
      }

      if ("goto".equals(cmd[0])) {
         if (!inGame()) {
            return false;
         }

         gotoMap = Integer.parseInt(cmd[1]);
         gotoState = "";
         return true;
      }

      if ("stash".equals(cmd[0])) {
         if (!inGame()) {
            return false;
         }

         StashTrip.start(cmd.length > 1 ? cmd[1] : "");
         return true;
      }

      if ("travel".equals(cmd[0])) {
         // {"travel", capsuleMode, normalSaveHops, "landing,map,ids"} (hook.core.Travel)
         Travel.configure(Values.clamp(cmd[1], 0, 2), Values.clamp(cmd[2], 1, 50), cmd.length > 3 ? Values.parseIds(cmd[3]) : null);
         return true;
      }

      if ("owners".equals(cmd[0])) {
         java.util.Vector v = new java.util.Vector();
         for (int i = 1; i < cmd.length; i++) {
            v.addElement(cmd[i]);
         }

         BeanKeeper.setOwners(v);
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
         holdOffline = false;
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
         dials = 0;
         keyMs = -1L;
         upSince = 0L;
         lastDialAt = 0L;
         return false;
      }

      Session_ME session = Session_ME.gI();
      long now = System.currentTimeMillis();
      if (session == null || !session.isConnected() || !session.getKeyComplete) {
         connectedSince = 0L;
         if (session != null && dialMs > 0L) {
            dial(session, now);
         }

         return false;
      }

      if (keyMs < 0L && upSince > 0L) {
         keyMs = now - upSince;
      }

      if (connectedSince == 0L) {
         connectedSince = now;
      }

      if (now - connectedSince < CONNECTED_MS) {
         return false;
      }

      loginStep = 0;
      GameCanvas.serverScreen.perform(3, null);
      loginActive = true;
      relogins = 0;
      dialogSeen = null;
      loginLog("login sent, key after " + keyMs + " ms");
      return true;
   }

   /** While a login waits: send it again on the same connection after an overload answer (see reloginMs). */
   private static void relogin() {
      long now = System.currentTimeMillis();
      Session_ME session = Session_ME.gI();
      if (inGame() || GameCanvas.currentScreen == GameCanvas.selectCharScr) {
         endLogin("in game after " + relogins + " relogins");
         return;
      }

      if (session == null || !session.isConnected()) {
         endLogin("connection closed after " + relogins + " relogins");
         return;
      }

      Object dlg = GameCanvas.currentDialog;
      String text = dlg != null && dlg == GameCanvas.msgdlg && GameCanvas.msgdlg.info != null
         ? join(GameCanvas.msgdlg.info, " ").toLowerCase() : "";
      boolean overload = text.indexOf("quá tải") >= 0;
      boolean throttle = text.indexOf("chờ một lát") >= 0;
      if (!overload && !throttle) {
         return;
      }

      if (dlg != dialogSeen || dialogSeenAt < lastReloginAt) {
         dialogSeen = dlg;
         dialogSeenAt = now;
         loginLog("dialog: " + text);
      }

      long wait = throttle ? 3L * reloginMs : reloginMs;
      if (reloginMs <= 0L || now - dialogSeenAt < wait) {
         return;
      }

      GameCanvas.endDlg();
      if (GameCanvas.loginScr == null) {
         GameCanvas.loginScr = new LoginScr();
      }

      GameCanvas.loginScr.doLogin(); // the stock "Đăng nhập" again: Service.login on the open connection
      relogins++;
      lastReloginAt = now;
      dialogSeen = null;
      loginLog("relogin " + relogins);
   }

   private static void endLogin(String why) {
      if (loginActive) {
         loginLog("end: " + why);
      }

      loginActive = false;
   }

   private static void loginLog(String s) {
      System.out.println("[login] " + System.currentTimeMillis() + " " + s);
   }

   /** One step of manager-paced dialing (see dialMs); the game's own redial is held off meanwhile. */
   private static void dial(Session_ME session, long now) {
      ServerListScreen.timeReconnect = now + 60000L;
      if (session.isConnected() && !session.connecting) {
         if (upSince == 0L) {
            upSince = now;
         } else if (now - upSince >= keyWaitMs) {
            session.close(); // not admitted: hang up and try again rather than wait for the server to drop us
            upSince = 0L;
         }

         return;
      }

      upSince = 0L;
      if (!session.connecting && now - lastDialAt >= dialMs) {
         lastDialAt = now;
         dials++;
         ServerListScreen.connectSelectedServer();
      }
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
      h.put("key", String.valueOf(Session_ME.gI() != null && Session_ME.gI().getKeyComplete));
      h.put("dials", String.valueOf(dials));
      h.put("relogins", String.valueOf(relogins));
      h.put("keyMs", String.valueOf(keyMs));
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

         h.put("modKeys", keys.toString());
         FarmEngine.report(h);
         BuffScheduler.report(h);
         PetKeeper.report(h);
         BeanKeeper.report(h);
         TdltKeeper.report(h);
         SellTrip.report(h);
         StashTrip.report(h);
         DropQueue.report(h);
         Reviver.report(h);
         h.put("zone", String.valueOf(TileMap.zoneID));
         h.put("zone.state", ZoneKeeper.state());
         h.put("bagFree", String.valueOf(Item.getEmptyBagSlotCount()));
         h.put("stat.mydrops", String.valueOf(myDrops));
         h.put("goto", gotoState);
         h.put("mapId", String.valueOf(TileMap.mapID));
         Travel.report(h);
         Bench.report(h);
         h.put("maps", mapList());
         h.put("skillset", FarmEngine.skillset());
         h.put("mobtypes", FarmEngine.mobTypes());
         h.put("tdlt.stock", String.valueOf(Item.findBagIndexByTemplateId((short)521) >= 0 ? 1 : 0));
         h.put("gems", String.valueOf(Char.myCharz().luong));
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
