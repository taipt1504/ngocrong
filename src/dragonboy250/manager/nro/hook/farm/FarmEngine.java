package nro.hook.farm;

import java.util.Hashtable;
import java.util.Vector;

import nro.hook.core.TripLock;
import nro.hook.core.Values;
import nro.hook.core.ZoneKeeper;
import nro.hook.supply.BeanKeeper;
import nro.map.MovePoint;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoAttack;
import nro.mod.auto.AutoPick;
import nro.mod.auto.AutoTanSat;
import nro.model.Char;
import nro.model.ItemMap;
import nro.model.Mob;
import nro.model.Skill;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * Tàn sát v2 (docs/control-manager/TANSAT.md): chooses which mob to kill next and lets the stock client do the
 * rest. Game thread only.
 *
 * Stock-client behaviour is kept on purpose: the engine only sets the focus and the skill, then arms the stock
 * auto-fire (doDoubleClickToObj -> GameScr.auto = 10). The stock loop fires every 5 frames through doFire, which
 * walks to dx - 20 px of the mob, honours cooldown, KI, stamina and the cast animation, and sends one attack packet
 * with one target. What the engine adds is the choice: sticky targets, travel + kill time with one step of
 * look-ahead, skipping mobs other players are hitting, waiting at the next respawn instead of hopping zones, picking
 * up own drops, and teleporting to mobs only while TDLT (canAutoPlay) is on, as the stock auto-play does.
 */
public final class FarmEngine {
   private static final long DECIDE_MS = 150L;
   /** A mob whose HP dropped while we were not attacking it counts as contested for this long. */
   private static final long CONTESTED_MS = 4000L;
   private static final long TELEPORT_GAP_MS = 1000L;
   private static final int TELEPORT_MIN_PX = 200;
   private static final int PICK_REACH_PX = 120;
   private static final int PICK_TRIES = 3;
   private static final long PICK_RETRY_MS = 1000L;
   private static final int UNREACHABLE_CLICKS = 4;
   private static final long UNREACHABLE_MS = 30000L;
   private static final int NO_DAMAGE_FIRES = 8;

   private static boolean enabled;
   /** Teleport to mobs while TDLT is active (in game mechanics); walking otherwise. */
   private static boolean teleport = true;
   private static boolean attackSuper;
   /** Move to the least crowded zone when farming starts and after each map change (crowds take the last hits). */
   private static boolean pickZone = true;
   private static int zoneCheckedMap = -1;

   private static final Hashtable tracks = new Hashtable();
   private static long lastDecide;
   private static long enabledAt;
   private static long lastTeleport;
   private static int targetId = -1;
   private static long targetHpSeen = -1L;
   private static final long[] dmgSamples = new long[8];
   private static int dmgCount;
   private static final long[] respawnSamples = new long[16];
   private static int respawnCount;
   private static int kills;
   /** Diagnostics: focus re-arms and our own casts (myskill.lastTimeUseThisSkill changes). */
   private static int clicks;
   private static int fires;
   private static long lastFireSeen;
   private static int lastFireTarget = -1;
   private static long lastFireAt;
   private static int drops;
   private static final Hashtable seenDrops = new Hashtable();
   private static int picks;
   private static int pickItemId = -1;
   private static int pickTries;
   private static long pickAt;
   private static String state = "";

   /** Per-mob memory: death time, last HP, when someone else last damaged it. */
   private static final class Track {
      boolean alive;
      long diedAt = -1L;
      long lastHp = -1L;
      long otherHitAt = -1L;
      /** We damaged it since it last spawned. */
      boolean hitByUs;
      /** Re-arms of the stock auto-fire on it without a cast in between, and how long it is skipped after too many. */
      int clicksNoFire;
      /** Own casts on it since its HP last dropped, and its HP at the first of them. */
      int firesNoDamage;
      long hpAtFirstFire;
      long blockedUntil = -1L;
   }

   private FarmEngine() {
   }

   private static void setEnabled(boolean on) {
      if (on && !enabled) {
         enabledAt = System.currentTimeMillis();
         kills = 0;
         drops = 0;
         seenDrops.clear();
         picks = 0;
         tracks.clear();
         dmgCount = 0;
         respawnCount = 0;
         targetId = -1;
         zoneCheckedMap = -1;
      }

      if (!on && enabled) {
         GameScr.gI().auto = 0;
         state = "";
      }

      enabled = on;
   }

   /** Status for the manager: "farm.*" snapshot keys. */
   public static void report(Hashtable h) {
      if (!enabled) {
         return;
      }

      long hours = Math.max(1L, System.currentTimeMillis() - enabledAt);
      h.put("farm.state", state);
      h.put("farm.kills", String.valueOf(kills));
      h.put("farm.picks", String.valueOf(picks));
      h.put("farm.drops", String.valueOf(drops));
      h.put("farm.fires", String.valueOf(fires));
      h.put("farm.clicks", String.valueOf(clicks));
      h.put("farm.kph", String.valueOf(kills * 3600000L / hours));
      h.put("farm.respawnMs", String.valueOf(median(respawnSamples, respawnCount)));
      h.put("farm.dmg", String.valueOf(median(dmgSamples, dmgCount)));
   }

   public static void tick() {
      if (!enabled) {
         return;
      }

      // one decision maker: the mod's tàn sát, auto attack, auto pick and the stock TDLT loop stay out of the way
      AutoTanSat.isEnabled = false;
      AutoAttack.autoAttack = false;
      AutoPick.isAutoPick = false;
      GameScr.isAutoPlay = false;

      long now = System.currentTimeMillis();
      observe(now);
      if (now - lastDecide < DECIDE_MS) {
         return;
      }

      lastDecide = now;
      Char me = Char.myCharz();
      String pause = pauseReason(me);
      if (pause.length() > 0) {
         state = "paused:" + pause;
         return;
      }

      // never let the stock focus land on a player: the stock auto-fire would then send player attacks (-60)
      me.charFocus = null;

      // what the stock TDLT loop does at <= 20 % HP or KI; doUseHP keeps the game's own 10 s bean cooldown
      if (!BeanKeeper.eats() && (lowPercent(me.cHP, me.cHPFull) || lowPercent(me.cMP, me.cMPFull))) {
         GameScr.gI().doUseHP();
      }

      if (TripLock.busy()) {
         state = "trip:" + TripLock.owner(); // a sell/drop/refill trip owns the character
         return;
      }

      if (pickZone && zoneCheckedMap != TileMap.mapID) {
         zoneCheckedMap = TileMap.mapID;
         ZoneKeeper.leastCrowded();
      }

      if (ZoneKeeper.busy()) {
         state = "zone:" + ZoneKeeper.state();
         return;
      }

      if (pickUp(me, now)) {
         return;
      }

      FarmPlanner.Params p = params(me);
      Vector views = views(now);
      // The stock client re-focuses the nearest mob in its search box (Char.searchFocus) while auto-fire runs.
      // Fighting it means re-clicking, which cancels the walk; when its pick is a mob we would attack anyway, adopt it.
      if (me.mobFocus != null && me.mobFocus.mobId != targetId && acceptable(views, me.mobFocus.mobId, p)) {
         targetId = me.mobFocus.mobId;
      }

      int id = FarmPlanner.chooseTarget(views, me.cx, me.cy, targetId, p);
      if (id < 0) {
         targetId = -1;
         waitForRespawn(me, views, p);
         return;
      }

      Mob mob = findMob(id);
      if (mob == null) {
         return;
      }

      if (id != targetId) {
         targetId = id;
         targetHpSeen = mob.hp;
         if (teleport && GameScr.canAutoPlay && !GameScr.isAutoPlaySuspended && Math.abs(me.cx - mob.x) > TELEPORT_MIN_PX
            && now - lastTeleport >= TELEPORT_GAP_MS) {
            // what the stock auto-play does under TDLT: jump onto the mob with one move packet
            me.cx = mob.x;
            me.cy = mob.y;
            Service.gI().charMove();
            lastTeleport = now;
         }
      }

      Skill skill = bestSkill(me, mob);
      if (skill == null) {
         state = "paused:hết KI";
         return;
      }

      if (me.myskill != skill) {
         GameScr.gI().doSelectSkill(skill, true); // sends the skill select once; fire comes on a later tick
         state = "skill:" + skill.template.name;
         return;
      }

      if (me.mobFocus != mob || GameScr.gI().auto <= 0) {
         Track t = (Track)tracks.get(new Integer(mob.mobId));
         if (t != null && ++t.clicksNoFire > UNREACHABLE_CLICKS) {
            // the stock auto keeps dropping it (a ceiling between us, out of reach): leave it for a while
            t.blockedUntil = now + UNREACHABLE_MS;
            t.clicksNoFire = 0;
            targetId = -1;
            state = "skip:" + mob.mobId;
            return;
         }

         me.mobFocus = mob;
         GameScr.gI().doDoubleClickToObj(mob);
         clicks++;
      }

      state = "attack:" + id;
   }

   private static boolean acceptable(Vector views, int mobId, FarmPlanner.Params p) {
      for (int i = 0; i < views.size(); i++) {
         FarmPlanner.MobView m = (FarmPlanner.MobView)views.elementAt(i);
         if (m.id == mobId) {
            return m.alive && !m.contested && FarmPlanner.eligible(m, p);
         }
      }

      return false;
   }

   private static String pauseReason(Char me) {
      if (TaiptMod.isMeDead()) return "chết";
      if (Char.isLoadingMap) return "đang tải map";
      if (GameScr.gI().mobCapcha != null) return "captcha";
      if (me.cStamina <= 0) return "hết thể lực";
      if (GameScr.isAutoPlaySuspended) return "bị tấn công";
      return "";
   }

   private static FarmPlanner.Params params(Char me) {
      FarmPlanner.Params p = new FarmPlanner.Params();
      Skill s = me.myskill;
      if (s != null) {
         p.dx = s.dx;
         p.dy = s.dy;
         p.cadenceMs = Math.max(200L, s.coolDown);
      }

      p.speed = Math.max(1, me.cspeed) / (double)Math.max(1L, TaiptMod.gameSpeedDelay);
      p.dmgPerHit = median(dmgSamples, dmgCount);
      p.skipSuper = !attackSuper;
      p.radius = TaiptMod.tanSatRange;
      p.centerX = TaiptMod.tanSatCenterX;
      p.centerY = TaiptMod.tanSatCenterY;
      return p;
   }

   /** Damage, deaths, respawns and other players' hits, from the HP values the server keeps sending. */
   private static void observe(long now) {
      Skill sk = Char.myCharz().myskill;
      if (sk != null && sk.lastTimeUseThisSkill != lastFireSeen) {
         lastFireSeen = sk.lastTimeUseThisSkill;
         fires++;
         lastFireAt = now;
         lastFireTarget = Char.myCharz().mobFocus != null ? Char.myCharz().mobFocus.mobId : -1;
         Track ft = (Track)tracks.get(new Integer(lastFireTarget));
         if (ft != null) {
            ft.clicksNoFire = 0;
            Mob fm = findMob(lastFireTarget);
            if (fm != null && ++ft.firesNoDamage > NO_DAMAGE_FIRES && fm.hp >= ft.hpAtFirstFire) {
               // we keep hitting it and its HP never moves (out of the server's reach, immune): leave it
               ft.blockedUntil = now + UNREACHABLE_MS;
               ft.firesNoDamage = 0;
               if (lastFireTarget == targetId) {
                  targetId = -1;
               }
            } else if (fm != null && ft.firesNoDamage == 1) {
               ft.hpAtFirstFire = fm.hp;
            }
         }
      }

      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         Integer key = new Integer(m.mobId);
         Track t = (Track)tracks.get(key);
         if (t == null) {
            t = new Track();
            t.alive = alive(m);
            t.lastHp = m.hp;
            tracks.put(key, t);
            continue;
         }

         boolean nowAlive = alive(m);
         if (t.alive && !nowAlive) {
            t.diedAt = now;
            if (t.hitByUs) {
               kills++; // we took part; the last hit (and the drop) may still be someone else's: see "drops"
            }

            if (m.mobId == targetId) {
               targetId = -1;
            }
         } else if (!t.alive && nowAlive) {
            t.hitByUs = false;
            if (t.diedAt > 0L) {
               add(respawnSamples, respawnCount++, now - t.diedAt);
            }
         }

         if (nowAlive && t.lastHp > 0L && m.hp < t.lastHp) {
            long d = t.lastHp - m.hp;
            t.firesNoDamage = 0;
            if (m.mobId == lastFireTarget && now - lastFireAt < 1500L) {
               add(dmgSamples, dmgCount++, d); // the first drop after our own cast is our hit
               t.hitByUs = true;
               lastFireTarget = -1;
            } else if (m.mobId != targetId) {
               t.otherHitAt = now;
            }
         }

         t.alive = nowAlive;
         t.lastHp = m.hp;
      }

      // drops owned by us = kills where we made the last hit (the server gives the drop to the killer)
      int me = Char.myCharz().charID;
      for (int i = 0; i < GameScr.vItemMap.size(); i++) {
         ItemMap it = (ItemMap)GameScr.vItemMap.elementAt(i);
         Integer key = new Integer(it.itemMapID);
         if (it.playerId == me && !seenDrops.containsKey(key)) {
            seenDrops.put(key, Boolean.TRUE);
            drops++;
         }
      }

      if (seenDrops.size() > 500) {
         seenDrops.clear();
      }
   }

   private static Vector views(long now) {
      long respawn = median(respawnSamples, respawnCount);
      Vector v = new Vector();
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         Track t = (Track)tracks.get(new Integer(m.mobId));
         if (m.isMobMe || !GameScr.isMeCanAttackMob(m) || t != null && t.blockedUntil > now) {
            continue;
         }

         FarmPlanner.MobView mv = new FarmPlanner.MobView(m.mobId, m.xFirst, m.yFirst, m.hp, m.maxHp, alive(m));
         mv.superMob = m.levelBoss > 0;
         if (t != null) {
            mv.contested = t.otherHitAt > 0L && now - t.otherHitAt < CONTESTED_MS;
            if (!mv.alive && t.diedAt > 0L && respawn > 0L) {
               mv.respawnAt = t.diedAt + respawn;
            }
         }

         v.addElement(mv);
      }

      return v;
   }

   private static void waitForRespawn(Char me, Vector views, FarmPlanner.Params p) {
      FarmPlanner.MobView next = FarmPlanner.nextRespawn(views, p);
      if (next == null) {
         state = "wait";
         return;
      }

      int[] s = FarmPlanner.standPoint(next, me.cx, p.dx);
      if (Math.abs(me.cx - s[0]) > 24 && me.currentMovePoint == null) {
         me.currentMovePoint = new MovePoint(s[0], s[1]);
      }

      state = "wait:" + next.id;
   }

   /** Own (or free) drops near us are picked before the next mob; one item at a time, a few tries each. */
   private static boolean pickUp(Char me, long now) {
      if (pickItemId >= 0) {
         ItemMap it = findItem(pickItemId);
         if (it == null) {
            picks++;
            pickItemId = -1;
         } else if (pickTries >= PICK_TRIES) {
            pickItemId = -1;
         } else {
            if (Math.abs(me.cx - it.x) <= 40 && Math.abs(me.cy - it.y) < 40) {
               if (now - pickAt >= PICK_RETRY_MS) {
                  Service.gI().pickItem(it.itemMapID);
                  pickAt = now;
                  pickTries++;
               }
            } else if (me.currentMovePoint == null) {
               me.currentMovePoint = new MovePoint(it.x, it.y);
            }

            state = "pick:" + it.itemMapID;
            return true;
         }
      }

      if (targetId >= 0 && findMob(targetId) != null && alive(findMob(targetId)) || !bagHasRoom(me)) {
         return false; // finish the current mob first; never pick with a full bag
      }

      for (int i = 0; i < GameScr.vItemMap.size(); i++) {
         ItemMap it = (ItemMap)GameScr.vItemMap.elementAt(i);
         if ((it.playerId == me.charID || it.playerId == -1) && Math.abs(me.cx - it.x) <= PICK_REACH_PX
            && Math.abs(me.cy - it.y) <= PICK_REACH_PX) {
            pickItemId = it.itemMapID;
            pickTries = 0;
            pickAt = 0L;
            return true;
         }
      }

      return false;
   }

   /**
    * The one skill to farm with: the attack skill on the shortcut bar with the best sustained damage per second
    * (damage % / max(cooldown, 400 ms)) that we can afford, skipping what the stock auto skips. It does not depend on
    * which skill is ready right now, so the choice stays stable: every switch sends a skill-select packet and resets
    * the stock auto-fire. The stock loop fires it whenever its cooldown allows.
    */
   private static Skill bestSkill(Char me, Mob mob) {
      Skill best = null;
      double bestRate = -1.0;
      boolean lowHp = me.cHPFull > 0L && me.cHP * 100L / me.cHPFull < 30L;
      for (int i = 0; i < GameScr.keySkill.length; i++) {
         Skill s = GameScr.keySkill[i];
         if (s == null || s.template.type != 1 || s.paintCanNotUseSkill) {
            continue;
         }

         int id = s.template.id;
         if (id == 7 || id == 10 || id == 11 || id == 14 || id == 23 || id == 9 && lowHp) {
            continue;
         }

         if (me.cMP < manaCost(me, s)) {
            continue;
         }

         double rate = Math.max(1, (int)s.damage) / (double)Math.max(400, s.coolDown);
         if (rate > bestRate) {
            bestRate = rate;
            best = s;
         }
      }

      Skill cur = me.myskill;
      if (best != null && cur != null && cur != best && cur.template.type == 1 && me.cMP >= 2L * manaCost(me, cur)
         && Math.max(1, (int)cur.damage) / (double)Math.max(400, cur.coolDown) >= 0.7 * bestRate) {
         return cur; // close enough: not worth a skill-select packet and a stop of the auto-fire
      }

      return best;
   }

   private static boolean lowPercent(long v, long full) {
      return full > 0L && v * 100L / full <= 20L;
   }

   private static long manaCost(Char me, Skill s) {
      if (s.template.manaUseType == 2) return 1L;
      if (s.template.manaUseType == 1) return s.manaUse * me.cMPFull / 100L;
      return s.manaUse;
   }

   private static boolean bagHasRoom(Char me) {
      if (me.arrItemBag == null) return false;
      for (int i = 0; i < me.arrItemBag.length; i++) {
         if (me.arrItemBag[i] == null) return true;
      }

      return false;
   }

   private static boolean alive(Mob m) {
      return m.status != 0 && m.status != 1 && m.hp > 0L;
   }

   private static Mob findMob(int id) {
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         if (m.mobId == id) return m;
      }

      return null;
   }

   private static ItemMap findItem(int id) {
      for (int i = 0; i < GameScr.vItemMap.size(); i++) {
         ItemMap it = (ItemMap)GameScr.vItemMap.elementAt(i);
         if (it.itemMapID == id) return it;
      }

      return null;
   }

   private static void add(long[] ring, int index, long v) {
      ring[index % ring.length] = v;
   }

   private static long median(long[] ring, int count) {
      int n = Math.min(count, ring.length);
      if (n == 0) return -1L;
      long[] c = new long[n];
      System.arraycopy(ring, 0, c, 0, n);
      java.util.Arrays.sort(c);
      return c[n / 2];
   }

   public static final String[] KEYS = {"farm", "farmtele", "farmsuper", "farmzone"};

   public static String get(String key) {
      if (key.equals("farm")) return Values.bool(enabled);
      if (key.equals("farmtele")) return Values.bool(teleport);
      if (key.equals("farmsuper")) return Values.bool(attackSuper);
      return Values.bool(pickZone);
   }

   public static String set(String key, String value) {
      boolean on = Values.on(value);
      if (key.equals("farm")) {
         setEnabled(on);
      } else if (key.equals("farmtele")) {
         teleport = on;
      } else if (key.equals("farmsuper")) {
         attackSuper = on;
      } else {
         pickZone = on;
      }

      return "ok";
   }

   /** Whether the farm engine runs: the other attack features stand back while it does. */
   public static boolean running() {
      return enabled;
   }
}
