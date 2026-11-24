package nro;

import java.util.Hashtable;
import java.util.Vector;

import nro.hook.combat.TargetKeeper;
import nro.hook.control.Actions;
import nro.hook.control.ModApplier;
import nro.hook.control.ModControl;
import nro.hook.control.StopSwitch;
import nro.hook.core.Bench;
import nro.hook.core.Body;
import nro.hook.core.EventBus;
import nro.hook.core.GoBackTask;
import nro.hook.core.Perf;
import nro.hook.core.Scheduler;
import nro.hook.core.Travel;
import nro.hook.core.Values;
import nro.hook.core.ZoneCore;
import nro.hook.farm.FarmEngine;
import nro.hook.item.BuffScheduler;
import nro.hook.item.DropQueue;
import nro.hook.item.ItemCatalog;
import nro.hook.item.StashTrip;
import nro.hook.pet.PetKeeper;
import nro.hook.supply.BeanKeeper;
import nro.hook.supply.TdltKeeper;
import nro.map.TileMap;
import nro.mod.ModInfoOverlay;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoKaioken;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemMap;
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
 * The manager calls snapshot(), slow(), post(), setDesired() and requestStop() through reflection from its own
 * threads, so the API uses java.* types only (contract API 2, docs/design/control-manager.md 2.3). Those calls only
 * assign a volatile field or queue a command; the work happens in tick(). Snapshots are pushed: a fast part rebuilt
 * when something the manager shows changed (at most every 250 ms, at once for an ack, a stop, a screen change or a
 * finished command, checked every second otherwise), a slow part (items, maps, mod values...) republished only when it
 * changed, and the manager's notifier run after each publish. Commands run in tick(), on the game thread: the slot's RMS is bound to that thread (MIDletBridge.threadRms),
 * and game statics are not thread-safe. tick() is called at the top of GameCanvas.update
 * (tools/manager/apply_hooks.py re-inserts that call after a regen).
 *
 * No lambdas here: game classes are rewritten to class version 49.
 */
public final class ManagerHook {
   /** Timers count wall-clock time: the frame period changes with the mod's game speed (td). */
   private static final long FAST_MS = 250L;
   /** Without a change in the cheap signature, the fast part is still rebuilt and compared this often. */
   private static final long CHECK_MS = 1000L;
   /** The slow part is rebuilt and compared this often, or at once after an apply, a stop or a screen change. */
   private static final long SLOW_MS = 1000L;
   /** The connection to the picked server settles this long before "Chơi TK". */
   private static final long CONNECTED_MS = 1000L;
   private static final Vector queue = new Vector();
   private static volatile Hashtable snapshot;
   private static volatile Hashtable slowSnapshot;
   private static volatile Runnable notifier;
   /** Desired-state register {Long ver, String[] kv, Long nanos}: only the latest counts (setDesired). */
   private static volatile Object[] desired;
   private static volatile long stopId;
   private static long stoppedId;
   private static long appliedVer;
   private static String modAck = "";
   private static long modAckNanos;
   private static int slowVer;
   private static boolean urgent = true;
   private static boolean slowDirty = true;
   private static long fastBuiltAt;
   private static long slowBuiltAt;
   private static long fastSig;
   private static long urgentSig;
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
    * In game with nothing received for STALL_MS: the connection is dead without the game noticing (lượt 78, 03:02-03:16:
    * no byte for 14 minutes, then "Máy chủ tắt hoặc mất sóng"). Closing it lets the manager's auto login start at once.
    */
   private static final long STALL_MS = 60000L;
   private static int recvSeen = -1;
   private static long recvSeenAt;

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
   /**
    * The manager's icon store (a folder of "<id>.png"): the game reads an icon there before its RMS and before asking
    * the server; icons still drawn as the placeholder are looked up again.
    */
   public static void setIconDir(String dir) {
      nro.gfx.SmallImage.iconDir = dir;
      nro.gfx.Small[] slots = nro.gfx.SmallImage.imgNew;
      for (int i = 0; slots != null && i < slots.length; i++) {
         if (slots[i] != null && slots[i].img == nro.gfx.SmallImage.imgEmpty) {
            slots[i] = null; // drawn again from the store on the next paint (SmallImage.createImage)
         }
      }
   }

   /** Icons the server sent since the last call, {int[] ids, byte[][] png}, for the manager's store; null when none. */
   public static Object[] takeFreshIcons() {
      java.util.Vector f = nro.gfx.SmallImage.fresh;
      if (f.isEmpty()) return null;
      synchronized (f) {
         int n = f.size();
         int[] ids = new int[n];
         byte[][] png = new byte[n][];
         for (int i = 0; i < n; i++) {
            Object[] e = (Object[])f.elementAt(i);
            ids[i] = ((Integer)e[0]).intValue();
            png[i] = (byte[])e[1];
         }

         f.removeAllElements();
         return new Object[] {ids, png};
      }
   }

   /** An item icon's image for the manager (ItemCatalog.icon): byte[0] none, null not read yet; manager's thread. */
   public static byte[] icon(int iconId) {
      try {
         return ItemCatalog.icon(iconId);
      } catch (Throwable t) {
         return null;
      }
   }

   public static void cancel() {
      synchronized (queue) {
         for (int i = 0; i < queue.size(); i++) {
            cancelDrop.addElement(queue.elementAt(i));
         }

         cancelRequested = true;
      }
   }

   /** Latest fast part built by tick(), or null until the game has ticked. Keys: see buildFast(). Never changed after. */
   public static Hashtable snapshot() {
      return snapshot;
   }

   /** The contract version the manager binds to (HookAdapter): 2 = push, slow part, desired register, stop flag. */
   public static int api() {
      return 2;
   }

   /** Latest slow part (buildSlow), read by the manager when the fast part's slowVer changes. Never changed after. */
   public static Hashtable slow() {
      return slowSnapshot;
   }

   /**
    * The manager's wake-up, run on the game thread after each publish; it only queues the slot id (no lock, no I/O),
    * and anything it throws is dropped. java.lang.Runnable: the game never sees the manager's classes.
    */
   public static void setNotifier(Runnable r) {
      notifier = r;
   }

   /**
    * Desired-state register: the whole group as key, value pairs with a version (any manager thread). Overwrites a
    * version not applied yet. Applied on the first tick in game whose version differs from the last one applied, then
    * acknowledged in the fast part (modVer, modAck, modAckNanos = nanos).
    */
   public static void setDesired(long ver, String[] kv, long nanos) {
      managed = true;
      desired = new Object[] {new Long(ver), kv, new Long(nanos)};
   }

   /** "Dừng tất cả" (any manager thread): seen at the top of the next tick, before the command queue. Not queued. */
   public static void requestStop(long id) {
      managed = true;
      stopId = id;
   }

   /** The manager runs with -Dnro.perf=true: time the hook too (hook.core.Perf). */
   public static void setPerf(boolean on) {
      Perf.setOn(on);
   }

   public static void tick() {
      long perfT0 = Perf.start();
      // what the network thread posted (Controller) reaches the features here, before anything acts this frame
      if (!wired) {
         wire();
      }

      EventBus.drain();
      Scheduler.runDue();
      Body.tick();
      if (stopId != stoppedId) {
         stopNow();
      }

      if (cancelRequested) {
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
            urgent = true;
         }
      }

      Object[] want = desired;
      if (want != null && ((Long)want[0]).longValue() != appliedVer && inGame()) {
         long t0 = Perf.start();
         String[] kv = (String[])want[1];
         modAck = ModApplier.apply(kv);
         modResult = modAck;
         appliedVer = ((Long)want[0]).longValue();
         modAckNanos = ((Long)want[2]).longValue();
         urgent = true;
         slowDirty = true;
         Perf.end("apply", t0); // probe 14
         Perf.record("apply.keys", kv.length / 2);
      }

      mScreen scr = GameCanvas.currentScreen;
      if (scr == GameCanvas.serverScreen || scr == GameCanvas.loginScr || scr == GameCanvas.selectCharScr) {
         GoBackTask.offline(); // logged out: after a drop the manager feeds the spot back (goto map zone x,y)
         nro.hook.core.TnGain.offline();
         nro.hook.core.DeadHome.offline();
         nro.hook.item.ItemRepeat.offline();
         nro.hook.control.AutoClose.offline();
         nro.hook.pet.PetInfoSource.offline(); // the next session asks for the pet's info at once (E2E petunfuse)
      }

      try {
         nro.hook.core.Link.loadTick(scr == GameScr.instance); // a map load that never ends (inGame() is false then)
         nro.hook.ui.LoginMask.tick(); // the account field shows "taiptdev" (loginmask)
         pickServer(System.currentTimeMillis()); // the stock server picker during a login of ours
      } catch (Throwable t) {
         error = "link: " + t;
      }

      if (inGame()) {
         try {
            nro.hook.combat.CombatCore.tick(); // before the attack owners: the stock TDLT auto-play held off for them
         } catch (Throwable t) {
            error = "combat: " + t;
         }

         watchStall();
         try {
            nro.hook.core.DeadHome.tick(); // dead: the free "Về nhà" for every mod feature
            nro.hook.core.Link.tick(); // connected but answering nothing: close, the auto login takes us back
         } catch (Throwable t) {
            error = "link: " + t;
         }

         countMyDrops();
         nro.hook.core.TnGain.tick(); // view5's TN/hour counts whether view5 is shown or not
         try {
            nro.hook.supply.HomeHeal.tick();
         } catch (Throwable t) {
            error = "home: " + t;
         }

         try {
            GoBackTask.tick(); // Đi tới map, the stash command make it start over; Cất đồ, bosshunt: it waits
         } catch (Throwable t) {
            error = "goback: " + t;
            GoBackTask.stop();
         }

         try {
            gotoStep();
         } catch (Throwable t) {
            error = "goto: " + t;
            gotoMap = -1;
            Travel.stop();
            Body.release("goto");
         }

         try {
            BuffScheduler.tick();
         } catch (Throwable t) {
            error = "buff: " + t;
         }

         try {
            ModControl.tick(); // its own block: a throw in the item keepers must not stop chat, akb or the run speed
         } catch (Throwable t) {
            error = "mod: " + t;
         }

         try {
            nro.mod.auto.AutoUpPotential.tick(System.currentTimeMillis(), EventBus.count(nro.net.Cmd.ME_LOAD_POINT));
         } catch (Throwable t) {
            error = "uppoint: " + t;
         }

         try {
            PetKeeper.tick();
            TargetKeeper.tick();
            nro.hook.combat.SkillKeeper.tick();
            ItemCatalog.tick();
            BeanKeeper.tick();
            TdltKeeper.tick();
            DropQueue.tick();
            nro.hook.item.ItemRepeat.tick();
            nro.hook.supply.PointPlan.tick();
            nro.hook.supply.CrackSpin.tick();
            nro.hook.control.AutoClose.tick();
            nro.hook.ui.StripTap.tick();
            nro.hook.ui.ModSkin.tick();
            nro.hook.item.EquipSet.tick();
            nro.hook.item.SellGold.tick();
            nro.hook.ui.ItemMenu.tick();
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
            ZoneCore.tick();
            FarmEngine.tick();
            nro.hook.farm.EventHunter.tick();
            nro.hook.farm.BossHunt.tick(); // Đi săn boss được thông báo (bosshunt)
         } catch (Throwable t) {
            error = "farm: " + t;
         }
      }

      long now = System.currentTimeMillis();
      try {
         publish(now);
      } catch (Throwable t) {
         error = "snapshot: " + t;
      }

      Perf.end("tick", perfT0); // probe 2
      Perf.tick(now);
   }

   /** The out-of-band stop: in game, every acting feature off for this session (StopSwitch); acknowledged at once. */
   private static void stopNow() {
      if (inGame()) {
         StopSwitch.stop();
         gotoMap = -1;
         Travel.stop();
         Body.release("goto");
         GoBackTask.cancel(); // a Go back walking now ends too, its spot forgotten (FEATURES.md 2.15)
      }

      stoppedId = stopId;
      urgent = true;
      slowDirty = true;
   }

   /** Rebuilds the slow part when due and the fast part when its signature says so; tells the manager on a change. */
   private static void publish(long now) {
      long t0 = Perf.start();
      boolean changed = false;
      long us = urgentSignature();
      if (us != urgentSig) {
         urgentSig = us;
         urgent = true;
         slowDirty = true;
      }

      if (slowDirty || now - slowBuiltAt >= SLOW_MS) {
         slowDirty = false;
         slowBuiltAt = now;
         Hashtable s = buildSlow();
         if (slowSnapshot == null || !same(s, slowSnapshot)) {
            slowSnapshot = s;
            slowVer++;
            urgent = true;
         }
      }

      long sig = signature();
      if (urgent || sig != fastSig && now - fastBuiltAt >= FAST_MS || now - fastBuiltAt >= CHECK_MS) {
         fastSig = sig;
         fastBuiltAt = now;
         Hashtable f = buildFast();
         if (urgent || snapshot == null || !same(f, snapshot)) {
            snapshot = f;
            changed = true;
         }

         urgent = false;
      }

      if (!changed) {
         return;
      }

      Perf.end("snapshot", t0); // probe 1
      Runnable r = notifier;
      if (r != null) {
         long tn = Perf.start();
         try {
            r.run();
         } catch (Throwable t) {
            // the manager's problem, never the game's
         }

         Perf.end("notify", tn); // probe 15
      }
   }

   /** Screen, connection, captcha: a change is published in the same tick. */
   private static long urgentSignature() {
      mScreen s = GameCanvas.currentScreen;
      boolean connected = Session_ME.gI() != null && Session_ME.gI().isConnected();
      boolean captcha = s == GameScr.instance && GameScr.gI().mobCapcha != null;
      return (s != null ? System.identityHashCode(s) : 0) * 4L + (connected ? 2 : 0) + (captcha ? 1 : 0);
   }

   /** A few numbers that move with what the manager shows; the fast part is rebuilt when they change. */
   private static long signature() {
      long h = seq * 31L + queue.size();
      h = h * 31L + ServerListScreen.percent;
      h = h * 31L + System.identityHashCode(GameCanvas.currentDialog);
      h = h * 31L + System.identityHashCode(error);
      if (inGame()) {
         Char me = Char.myCharz();
         h = h * 31L + TileMap.mapID;
         h = h * 31L + TileMap.zoneID;
         h = h * 31L + me.cx;
         h = h * 31L + me.cy;
         h = h * 31L + me.cHP;
         h = h * 31L + me.cMP;
         h = h * 31L + me.cStamina;
         h = h * 31L + myDrops;
         h = h * 31L + GameScr.vCharInMap.size();
      }

      return h;
   }

   /** Keys that move with the clock alone (build time, seconds in game, frame rate, icon counters): no change by themselves. */
   private static final String[] CLOCK_KEYS = {"nanos", "bench.sec", "bench.fps", "icons"};

   private static boolean same(Hashtable a, Hashtable b) {
      if (a.size() != b.size()) {
         return false;
      }

      java.util.Enumeration e = a.keys();
      while (e.hasMoreElements()) {
         Object k = e.nextElement();
         if (!Values.contains(CLOCK_KEYS, (String)k) && !a.get(k).equals(b.get(k))) {
            return false;
         }
      }

      return true;
   }

   /**
    * Keeps the game loop with the manager (docs/control-manager/MODS.md 2.5): the stock idle quit must not close a
    * managed game.
    */
   private static void guard() {
      // the stock client quits once gameTick passes 10 000 frames and nobody pressed a key for 20 s while the login
      // screen shows (GameCanvas.update); at a fast game speed that is a few minutes in, so a relogin in the same slot
      // closed the game half-way (lượt 79, 03:26: "slot 1 đã đóng", no retry after). Nobody presses keys here.
      GameCanvas.lastTimePress = System.currentTimeMillis();
   }

   /** The manager says this slot is not on screen: paint about once a second instead of every frame. */
   private static volatile boolean hidden;
   private static long lastPaint;

   /** From Char.addInfo (patched by tools/manager/apply_hooks.py): chat bubbles of every char in the map. */
   /** The small image of a char's head, as the panel paints our own; -1 when its part is unknown. */
   private static int headIcon(Char c) {
      try {
         return GameScr.parts[c.head].pi[Char.CharInfo[0][0][0]].id;
      } catch (Throwable t) {
         return -1;
      }
   }

   /** Quick view figures of the master or the pet (read only). */
   private static void stats(Hashtable h, String p, Char c) {
      h.put(p + "name", c.cName != null ? c.cName : "");
      h.put(p + "power", String.valueOf(c.cPower));
      h.put(p + "hp", c.cHP + "/" + c.cHPFull);
      h.put(p + "mp", c.cMP + "/" + c.cMPFull);
      h.put(p + "dam", String.valueOf(c.cDamFull));
      h.put(p + "def", String.valueOf(c.cDefull));
      h.put(p + "crit", String.valueOf(c.cCriticalFull));
      h.put(p + "stamina", c.cStamina + "/" + c.cMaxStamina);
   }

   /**
    * Our own pick the server confirmed (Controller ITEMMAP_MYPICK, network thread): for the manager's pick history,
    * handed to the game thread (EventBus PICKED, wire).
    */
   public static void onPick(int templateId, int quantity) {
      System.out.println("[pick] " + System.currentTimeMillis() + " picked " + templateId + " x" + quantity);
      EventBus.post(EventBus.PICKED, templateId, quantity, new Integer(TileMap.mapID));
   }

   /** From Char.addInfo (patched by tools/manager/apply_hooks.py), mostly on the network thread: EventBus CHAT. */
   public static void onChat(Char c, String text) {
      EventBus.post(EventBus.CHAT, 0, 0, new Object[] {c, text});
   }

   private static boolean wired;

   /**
    * The EventBus listeners of the features, registered once from here (not from static initializers, so a test of
    * one class never loses another's listener): what used to run on the network thread now runs on the game thread.
    */
   private static void wire() {
      wired = true;
      EventBus.listen(EventBus.PICKED, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            nro.hook.item.PickLog.add(e.a, e.b, ((Integer)e.obj).intValue(), nro.hook.farm.EventHunter.pickSource());
            nro.hook.farm.EventHunter.onPick(e.a, e.b);
            nro.hook.core.PickCore.onPicked(System.currentTimeMillis());
         }
      });
      EventBus.listen(nro.net.Cmd.UPDATE_COOLDOWN, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            nro.hook.combat.CombatCore.onCooldown(e.a, e.b);
            nro.hook.combat.CombatTrace.onSync(e.a, nro.hook.core.Clock.now());
         }
      });
      if (nro.hook.combat.CombatTrace.on()) {
         wireTrace(); // -Dnro.combattrace=true only: no listener at all otherwise
      }
      EventBus.listen(nro.net.Cmd.RESET_POINT, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            FarmEngine.onReset();
         }
      });
      EventBus.listen(EventBus.CHAT, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            Object[] o = (Object[])e.obj;
            PetKeeper.onChat((Char)o[0], (String)o[1]);
         }
      });
      EventBus.listen(EventBus.USE_PROMPT, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            int[] o = (int[])e.obj;
            DropQueue.onPrompt(e.a, e.b, o[0], o[1]);
         }
      });
   }

   /** CombatTrace's server messages: mob HP, deaths, respawns and exp, at the frame that drains them. */
   private static void wireTrace() {
      EventBus.listen(nro.net.Cmd.MOB_HP, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            nro.model.Mob m = (nro.model.Mob)e.obj;
            nro.hook.combat.CombatTrace.onMobHp(m.mobId, m.hp, nro.hook.core.Clock.now());
         }
      });
      EventBus.listen(nro.net.Cmd.NPC_DIE, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            nro.model.Mob m = (nro.model.Mob)e.obj;
            nro.hook.combat.CombatTrace.onMobDie(m.mobId, nro.hook.core.Clock.now(), TileMap.mapID, TileMap.zoneID);
         }
      });
      EventBus.listen(nro.net.Cmd.PLAYER_ATTACK_NPC, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            nro.hook.combat.CombatTrace.onOtherAttack(e.a, (nro.model.Mob[])e.obj, nro.hook.core.Clock.now());
         }
      });
      EventBus.listen(nro.net.Cmd.NPC_LIVE, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            nro.model.Mob m = (nro.model.Mob)e.obj;
            nro.hook.combat.CombatTrace.onMobLive(m.mobId, m.templateId, m.xFirst, m.yFirst, m.hp,
               nro.hook.core.Clock.now(), TileMap.mapID, TileMap.zoneID);
         }
      });
      EventBus.listen(nro.net.Cmd.PLAYER_UP_EXP, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            nro.hook.combat.CombatTrace.onExp(e.a, e.b, nro.hook.core.Clock.now()); // a: the stat that rises (0 power, 1 potential, 2 both)
         }
      });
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
      // akb with a boss too: alone in a hidden slot, the 1 s paint held its stock fire back by up to 1 s.
      Char me = Char.myCharz();
      long gap = me != null && me.skillPaint != null ? 0L
         : FarmEngine.running() || nro.hook.farm.EventHunter.running() || nro.hook.combat.BossAttack.holdingTarget() ? 100L : 1000L;
      if (now - lastPaint < gap && GameScr.gI().mobCapcha == null) {
         return false;
      }

      lastPaint = now;
      return true;
   }

   /**
    * Replaces the mod's unconditional polling in TaiptMod.update (zone list and pet info every ~0.8 s, pickItem(-1) at
    * home every ~0.4 s: 56 % of client traffic in docs/research/capture.md; features/display-perf-misc.md F69/F28).
    * Asks only when a feature uses the answer (the pet's info, PetKeeper.pollPetInfo), like a player opening the
    * panel; the zone list only right before a zone choice (E15). The home pick-up of the mod is dropped: the stock client never sends pickItem(-1).
    */
   public static void periodicRequests() {
      long now = System.currentTimeMillis();
      boolean modPetFeature = AutoKaioken.autoKaioken || ModInfoOverlay.showPetInfo || BeanKeeper.wantsPetHp()
         || nro.hook.control.AutoClose.wantsPetInfo();
      PetKeeper.pollPetInfo(now, modPetFeature);
   }

   /** "Đi tới map" from the manager: walk there with the Xmap stepper (Travel); -1 when idle. */
   private static int gotoMap = -1;

   /** A trip to this map, as the manager's "goto" (BossTap: a tapped boss notice line). Game thread. */
   public static void gotoMap(int map) {
      GoBackTask.cancel();
      gotoMap = map;
      gotoState = "";
   }
   private static String gotoState = "";

   private static void gotoStep() {
      if (gotoMap < 0) {
         return;
      }

      if (!Body.claim("goto", Body.TRIP)) {
         return;
      }

      String r = Travel.to(gotoMap);
      if (!r.equals("go")) {
         gotoState = r.equals("ok") ? "ok:" + gotoMap : r;
         gotoMap = -1;
         Body.release("goto");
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
         int[] ids = (int[])nro.hook.core.MapLinks.planetMaps.get(order[o]);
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

         return login(cmd[1], cmd[2], cmd[3]);
      }

      if ("download".equals(cmd[0])) {
         return download();
      }

      if ("offline".equals(cmd[0])) {
         loginStep = 0;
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

         if (cmd.length > 2) {
            // {"goto", map, zone, "x,y"}: Go back after a login that followed a drop (FEATURES.md 2.1, P1.7)
            int[] p = Values.parseIds(cmd.length > 3 ? cmd[3] : "");
            GoBackTask.resume(Integer.parseInt(cmd[1]), Integer.parseInt(cmd[2]), p.length == 2 ? p[0] : -1,
               p.length == 2 ? p[1] : -1);
            return true;
         }

         GoBackTask.cancel(); // an explicit trip wins; Go back starts over where it ends
         gotoMap = Integer.parseInt(cmd[1]);
         gotoState = "";
         return true;
      }

      if ("act".equals(cmd[0])) {
         // one-shot player actions from the manager (they replace the mod's in-game buttons and chat commands)
         return inGame() && cmd.length > 1 && Actions.run(cmd[1], cmd.length > 2 ? cmd[2] : "");
      }

      if ("modcat".equals(cmd[0])) {
         nro.hook.ui.ModMenu.setCatalog(cmd); // the in-game mod menu's labels (ModCatalog.menuLines)
         return true;
      }

      if ("stash".equals(cmd[0])) {
         if (!inGame()) {
            return false;
         }

         StashTrip.start(cmd.length > 1 ? cmd[1] : "");
         return true;
      }

      if ("zonemem".equals(cmd[0])) {
         // {"zonemem", farm.zonemem as saved}: Tự đổi khu's zone ceilings across logins (FEATURES.md P2.8)
         FarmEngine.zoneMemory(cmd.length > 1 ? cmd[1] : "");
         return true;
      }

      if ("travel".equals(cmd[0])) {
         // {"travel", capsule bits, "landing,map,ids"} (hook.core.Travel)
         Travel.configure(Values.clamp(cmd[1], 0, 3), cmd.length > 2 ? Values.parseIds(cmd[2]) : null);
         return true;
      }

      if ("mod".equals(cmd[0])) {
         if (!inGame()) {
            return false;
         }

         long perfT0 = Perf.start();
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
         slowDirty = true;
         Perf.end("mod", perfT0); // probe 5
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

      if (GameCanvas.currentScreen == GameCanvas.serverScr && GameCanvas.serverScr != null
         && ServerListScreen.nameServer != null && ServerListScreen.nameServer.length > 0) {
         GameCanvas.serverScr.perform(100, null); // the stock picker on a fresh slot: a pick, then the server list
         return false;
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
   /** When a server list from the server last came this run (Controller: EXTRA_LINK, messageNotLogin), 0 never. */
   private static volatile long listAt;
   /** When the login asked the first server for a fresh list (0 not yet). */
   private static long refreshAt;
   /** The login waits this long at most for that list, then goes on with the one it has (user run 2026-11-06 13:34: the list came 69 s after the login started, past the old 20 s, so the login dialled the stale address once more). */
   static final long LIST_WAIT_MS = 90000L;

   /** Network thread (Controller, after ServerListScreen.getServerList with the server's list). */
   public static void onServerList() {
      listAt = System.currentTimeMillis();
   }

   /**
    * Before the login picks its server: a run that has no list from the server yet connects to the first server once
    * and waits for the list it sends (pre-login), so the account's server is dialled at its live address. A slot's
    * cached list (NRlink3), or the one built into the client, may hold a stale address (Vũ trụ 15 was at 27.0.14.69,
    * then 210.211.109.199, now 103.77.167.154), and a slot that saved the account's server dialled that address
    * first and never got the list (user report 2026-11-06, beta 11 and 12: "Máy chủ tắt hoặc mất sóng [2]" in every
    * tab). Pure.
    */
   static int listStep(long listAt, long refreshAt, long now) {
      if (listAt > 0L) return 0; // have one: log in
      if (refreshAt == 0L) return 1; // ask the first server
      return now - refreshAt < LIST_WAIT_MS ? 2 : 0; // wait, then go on anyway
   }

   /** The server of the last login command, for the stock server picker that may show up during it; null none. */
   private static String lastServer;
   private static long pickedAt;

   /**
    * Every frame: the stock server picker (ServerScr) waits for a player's pick, after a login of ours too (its
    * server list answer shows it while the slot has no saved server and the account has characters on several):
    * pick the server of the last login, at most once per 10 s.
    */
   private static void pickServer(long now) {
      if (GameCanvas.currentScreen != GameCanvas.serverScr || GameCanvas.serverScr == null || lastServer == null
         || ServerListScreen.nameServer == null || now - pickedAt < 10000L) {
         return;
      }

      for (int i = 0; i < ServerListScreen.nameServer.length; i++) {
         if (lastServer.equals(ServerListScreen.nameServer[i])) {
            pickedAt = now;
            GameCanvas.serverScr.perform(100 + i, null);
            return;
         }
      }
   }

   private static boolean login(String user, String pass, String serverName) {
      if (GameCanvas.currentScreen == GameCanvas.serverScr && GameCanvas.serverScr != null
         && ServerListScreen.nameServer != null) {
         // a slot that never picked a server shows the stock server picker (ServerScr: ipSelect -1, "VIỆT NAM / GLOBAL")
         // instead of the server list, so the login never started there (user report 2026-11-06: tab 5 always
         // failed, the same account in a used tab 6 got in): pick the account's server as a player does on it
         for (int i = 0; i < ServerListScreen.nameServer.length; i++) {
            if (serverName.equals(ServerListScreen.nameServer[i])) {
               lastServer = serverName;
               GameCanvas.serverScr.perform(100 + i, null); // stock: setIpSelect, connect, then the server list
               return false; // the login itself goes on from the server list
            }
         }

         error = "server not found: " + serverName;
         return true;
      }

      if (GameCanvas.currentScreen != GameCanvas.serverScreen || ServerListScreen.nameServer == null
         || !ServerListScreen.loadScreen) {
         return false;
      }

      if (loginStep == 0) {
         long t = System.currentTimeMillis();
         int ls = listStep(listAt, refreshAt, t);
         if (ls == 1 && ServerListScreen.address != null && ServerListScreen.address.length > 0) {
            refreshAt = t;
            ServerListScreen.setIpSelect(0, false);
            GameCanvas.serverScreen.selectServer(); // the stock pick of the first server: it connects, the list comes
            return false;
         }

         if (ls == 2) {
            return false;
         }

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
         lastServer = serverName;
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
      return true;
   }

   private static void watchStall() {
      Session_ME session = Session_ME.gI();
      long now = System.currentTimeMillis();
      if (session == null || !session.isConnected() || session.recvByteCount != recvSeen) {
         recvSeen = session != null ? session.recvByteCount : -1;
         recvSeenAt = now;
         return;
      }

      if (now - recvSeenAt >= STALL_MS) {
         System.out.println("[login] " + now + " nothing received for " + (now - recvSeenAt) + " ms in game: closing");
         nro.hook.core.NetTrace.dumpNow("stall"); // the frames before the close (-Dnro.nettrace=true)
         recvSeenAt = now;
         session.close();
         nro.util.mSystem.onDisconnected(true); // as a real drop, like Link: close alone clears connected, nobody reports it
      }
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

   private static String screenName() {
      mScreen s = GameCanvas.currentScreen;
      if (s == null || s == SplashScr.instance) {
         return "SPLASH";
      } else if (s == GameCanvas.serverScreen || s == GameCanvas.serverScr && GameCanvas.serverScr != null) {
         return "SERVER_LIST"; // the first-run server picker too: the manager sends the login, which picks the server
      } else if (s == GameCanvas.loginScr) {
         return "LOGIN";
      } else if (s == GameCanvas.selectCharScr) {
         return "SELECT_CHAR";
      } else if (s == GameScr.instance) {
         return "IN_GAME";
      }

      return "OTHER";
   }

   /** What changes often: screen, connection, position, HP, engine reports, alerts, acks. */
   private static Hashtable buildFast() {
      Hashtable h = new Hashtable();
      String screen = screenName();
      h.put("screen", screen);
      h.put("connected", String.valueOf(Session_ME.gI() != null && Session_ME.gI().isConnected()));
      h.put("net.ping", String.valueOf(nro.hook.core.Ping.now(System.currentTimeMillis())));
      h.put("net.addr", nro.TaiptMidlet.IP + ":" + nro.TaiptMidlet.PORT); // the server the game dials
      h.put("net.list", String.valueOf(listAt > 0L));
      h.put("key", String.valueOf(Session_ME.gI() != null && Session_ME.gI().getKeyComplete));
      h.put("dials", String.valueOf(dials));
      h.put("keyMs", String.valueOf(keyMs));
      h.put("server", LoginScr.serverName != null ? LoginScr.serverName : "");
      if (screen.equals("IN_GAME")) {
         h.put("char", Char.myCharz().cName);
         h.put("map", TileMap.mapName != null ? TileMap.mapName : "");
         FarmEngine.report(h);
         nro.hook.core.Diag.report(h); // Chẩn đoán màn hình (act diag)
         nro.hook.farm.EventHunter.report(h);
         nro.hook.farm.BossHunt.report(h);
         BuffScheduler.report(h);
         PetKeeper.report(h);
         BeanKeeper.report(h);
         TdltKeeper.report(h);
         StashTrip.report(h);
         DropQueue.report(h);
         nro.hook.item.ItemRepeat.report(h);
         nro.hook.supply.PointPlan.report(h);
         nro.hook.control.AutoClose.report(h);
         nro.hook.item.SellGold.report(h);
         nro.hook.combat.SkillKeeper.report(h);
         h.put("zone", String.valueOf(TileMap.zoneID));
         h.put("pos", Char.myCharz().cx + "," + Char.myCharz().cy);
         h.put("zone.state", ZoneCore.state());
         ZoneCore.report(h); // who attacked us last and made us leave (C21)
         GoBackTask.report(h);
         h.put("bagFree", String.valueOf(Item.getEmptyBagSlotCount()));
         h.put("stat.mydrops", String.valueOf(myDrops));
         h.put("goto", gotoState);
         h.put("mapId", String.valueOf(TileMap.mapID));
         Travel.report(h);
         Bench.report(h);
         stats(h, "me.", Char.myCharz());
         h.put("me.tn", String.valueOf(Char.myCharz().cTiemNang));
         h.put("me.gold", String.valueOf(Char.myCharz().xu));
         h.put("me.gem", String.valueOf(Char.myCharz().luong));
         h.put("me.ruby", String.valueOf(Char.myCharz().luongKhoa));
         h.put("me.gender", String.valueOf(Char.myCharz().cgender));
         h.put("me.fused", Char.myCharz().isNhapThe ? "1" : "0");
         if (Char.myCharz().havePet) {
            stats(h, "petinfo.", Char.myPetz()); // as of the last pet info the game asked for
         }
         h.put("tdlt.stock", String.valueOf(Item.findBagIndexByTemplateId((short)521) >= 0 ? 1 : 0));
         h.put("gems", String.valueOf(Char.myCharz().luong));
         h.put("captcha", GameScr.gI().mobCapcha != null ? "1" : "0");
         h.put("stamina", String.valueOf(Char.myCharz().cStamina));
         StringBuffer players = new StringBuffer();
         StringBuffer bosses = new StringBuffer();
         StringBuffer bossIcons = new StringBuffer();
         for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
            Char c = (Char)GameScr.vCharInMap.elementAt(i);
            if (c == null || c.isPet || c.isMiniPet || c.cName == null || c.cName.length() == 0
               || c.cName.charAt(0) == '$' || c.cName.charAt(0) == '#') { // other players' pets and copies
               continue;
            }

            StringBuffer to = c.charID > 0 ? players : bosses;
            to.append(to.length() > 0 ? "\n" : "").append(c.cName);
            if (c.charID <= 0) {
               int icon = headIcon(c);
               if (icon >= 0) bossIcons.append(bossIcons.length() > 0 ? "\n" : "").append(c.cName).append('|').append(icon);
            }
         }

         h.put("players", players.toString());
         h.put("bosses", bosses.toString());
         h.put("bossicons", bossIcons.toString());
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
      h.put("slowVer", String.valueOf(slowVer));
      h.put("modVer", String.valueOf(appliedVer));
      h.put("modAck", modAck);
      h.put("modAckNanos", String.valueOf(modAckNanos));
      h.put("stopId", String.valueOf(stoppedId));
      h.put("nanos", String.valueOf(System.nanoTime()));
      return h;
   }

   /** Big or rarely changing strings and the mod values; republished (slowVer + 1) only when one of them changed. */
   private static Hashtable buildSlow() {
      Hashtable h = new Hashtable();
      if (!screenName().equals("IN_GAME")) {
         return h;
      }

      StringBuffer keys = new StringBuffer();
      for (int i = 0; i < ModControl.KEYS.length; i++) {
         String k = ModControl.KEYS[i];
         h.put("mod." + k, ModControl.get(k));
         keys.append(i > 0 ? "," : "").append(k);
      }

      h.put("modKeys", keys.toString());
      h.put("maps", mapList());
      h.put("items", ItemCatalog.list());
      h.put("bag", ItemCatalog.bag());
      h.put("ground", ItemCatalog.ground());
      h.put("pickers", String.valueOf(nro.net.Service.pickCallers));
      h.put("picks", nro.hook.item.PickLog.text());
      h.put("kills", nro.hook.combat.BossKills.text()); // Lịch sử diệt boss (FEATURES.md 2.13)
      h.put("bosslog", nro.hook.core.BossLog.text()); // Thông báo boss history (MOD DP 250)
      h.put("edits", nro.hook.control.ModEdits.text()); // settings changed in game (menu, hotkeys, chat commands)
      h.put("icons", "recv " + (nro.net.Controller.gI() != null ? (int)nro.net.Controller.gI().iconReceivedCount : -1)
         + ", failed " + nro.gfx.SmallImage.loadFailed + ", queue " + nro.gfx.SmallImage.vt_images_watingDowload.size() + ", sent " + nro.net.Service.iconRequests
         + ", cmd-67 " + nro.net.Controller.cmdCount[0xBD] + ", cmd66 " + nro.net.Controller.cmdCount[66] + ", cmd-74 "
         + nro.net.Controller.cmdCount[0xB6] + ", probe " + ItemCatalog.probeState());
      h.put("skillset", FarmEngine.skillset());
      h.put("mobtypes", FarmEngine.mobTypes());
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
