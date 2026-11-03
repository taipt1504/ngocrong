package nro.hook.combat;

import java.util.Hashtable;

import nro.hook.core.Body;
import nro.hook.core.Clock;
import nro.hook.farm.FarmEngine;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.mod.auto.BossInfo;
import nro.model.Char;
import nro.model.Skill;
import nro.screen.GameScr;
import nro.util.MyVector;

/**
 * "Boss cần auto đánh" (akb, FEATURES.md X2, P1.3), on CombatCore; it replaces the mod's AutoAttack. Run from
 * ModControl.tick, every frame. Attacks, until it dies or leaves, the nearest listed boss (bossnames) that is alive, attackable and at or under the HP limit. Its body claim (Body.AKB) is above Tàn sát and below the event hunter (FEATURES.md 4.2): while
 * such a boss is in the zone, Tàn sát waits and gets the body back once it is dead or gone. Without TDLT the stock
 * sticky fire on the boss (CombatCore.arm) walks into reach and fires at the stock pace. With TDLT, one jump onto the
 * ground under the boss (one charMove, FarmEngine.teleportToward) in a slot the attack may go out in, then the stock
 * attack packet with the boss as its one target (CombatCore.hitChar). A boss it cannot hurt (no HP lost for STALL_MS)
 * or that makes the server pull us back RESET_GIVE_UP times is left for SKIP_MS (E9), so Tàn sát is never held up by
 * a boss over the sea. Game thread only.
 */
public final class BossAttack {
   /** akb: on, with a boss list (ModFlags). */
   public static boolean enabled;
   /** Đi săn boss (BossHunt) runs a hunt: the listed boss it finds is fought as by akb, akb on or not. */
   public static boolean hunt;
   /** After the server pulled us back (FarmEngine.ST_RESET), no teleport for this long (E9). */
   private static final long RESET_BACKOFF_MS = 2000L;
   static final int RESET_GIVE_UP = 3;
   /** A boss whose HP has not gone down in this long while we attack it is left alone for SKIP_MS. */
   static final long STALL_MS = 20000L;
   static final long SKIP_MS = 120000L;
   private static Char target;
   private static long resetAt;
   private static boolean inReset;
   private static int resets;
   private static long hpSeen;
   private static long progressAt;
   /** Variant ks: who takes the boss's HP, and since when the hit the gate allows has been held (-1 none). */
   private static final HitRates rates = new HitRates();
   private static long heldSince = -1L;
   /**
    * Variant ks2: the boss's final window was seen (the skill is chosen once per boss: KillShot.floorSkill), and the
    * skill selected before the switch, given back when the boss is let go.
    */
   private static boolean finalSeen;
   private static Skill before;
   /** charID -> Long: until when a boss is left alone. */
   private static final Hashtable skipped = new Hashtable();
   /** The map and zone we started on the target in (BossKills: a boss that leaves after we moved did not die). */
   private static int targetMap = -1;
   private static int targetZone = -1;
   /** The boss scan of the last ms it ran in: wants() is asked many times a frame. */
   private static Char found;
   private static long foundAt = -1L;

   private BossAttack() {
   }

   /** The claim on the body (Body.AKB): wanted while on and a boss to attack is in the zone. */
   static {
      Body.claim("akb", Body.AKB, new Body.Owner() {
         public boolean wants() {
            return (enabled || hunt) && boss() != null;
         }

         public void onPreempt(String by) {
            letGo();
         }
      });
   }

   /** The event hunter chooses and fires on its own: akb stands back while it runs (Body). */
   public static boolean standsAside() {
      return Body.attackOwnerAbove(Body.AKB);
   }

   /**
    * The boss focus by name (KeepTarget) stands back while another owner chooses the targets: the event hunter, or
    * Tàn sát while akb does not hold the body.
    */
   public static boolean focusStandsAside() {
      return standsAside() || FarmEngine.running() && !Body.holds("akb");
   }

   /** akb holds the body with a boss as its target: its hits go out from the cast paint like Tàn sát's. */
   public static boolean holdingTarget() {
      return target != null && Body.holds("akb");
   }

   /** The listed boss akb would attack in this zone now, or null (BossHunt). */
   public static Char bossInZone() {
      return boss();
   }

   /** The boss to attack now, or null; scanned once per ms. */
   static Char boss() {
      long now = Clock.now();
      if (now != foundAt) {
         foundAt = now;
         found = scan(now);
      }

      return found;
   }

   /** A boss akb may attack now: listed, alive, attackable, at or under the HP limit, not left alone. */
   private static boolean attackable(Char me, Char c, long now) {
      if (c == null || c.cName == null || !BossInfo.isBossChar(c) || c.cHP <= 0L || !me.isMeCanAttackOtherPlayer(c)) {
         return false;
      }

      // listed bosses only (the mod's old attackBossMode, 0 = any boss, is gone): a boss off the list must never take
      // the body from Tàn sát
      if (!BossInfo.isWatchedBoss(c.cName) || c.cHP > TaiptMod.bossHpLimit) {
         return false;
      }

      Long until = (Long)skipped.get(new Integer(c.charID));
      return until == null || until.longValue() <= now;
   }

   private static Char scan(long now) {
      Char me = Char.myCharz();
      MyVector chars = GameScr.vCharInMap;
      // the boss we attack is kept until it dies, leaves or is left alone (combat audit bug 10: with the nearest boss
      // chosen every ms, a jump to one made the other the nearest, and the counters started over on every switch)
      if (target != null && chars != null && chars.contains(target) && attackable(me, target, now)) {
         return target;
      }

      Char best = null;
      double bestD = Double.MAX_VALUE;
      for (int i = 0; chars != null && i < chars.size(); i++) {
         Char c = (Char)chars.elementAt(i);
         if (!attackable(me, c, now)) {
            continue;
         }

         double dx = (double)me.cx - c.cx;
         double dy = (double)me.cy - c.cy;
         double d = Math.sqrt(dx * dx + dy * dy);
         if (d < bestD) {
            bestD = d;
            best = c;
         }
      }

      return best;
   }

   public static void tick() {
      if (!enabled && !hunt || standsAside() || TaiptMod.isMeDead()) {
         return;
      }

      if (CombatCore.tripHolds(Body.AKB)) {
         letGo(); // a trip or HomeHeal holds the body (FEATURES.md 4.2, combat audit bug 2): no focus, jump or fire
         return;
      }

      Char me = Char.myCharz();
      long now = Clock.now();
      Char c = boss();
      if (target != null && c != target) {
         ended(target, now); // Lịch sử diệt boss: did it die, and was the last hit ours
      }

      if (c == null) {
         letGo(); // dead or gone: never a packet at it, and the stock fire lets it go too
         return;
      }

      if (c != target) {
         target = c;
         targetMap = TileMap.mapID;
         targetZone = TileMap.zoneID;
         resets = 0;
         hpSeen = c.cHP;
         progressAt = now;
         heldSince = -1L;
         finalSeen = false;
         rates.target(c.cHP);
         CombatCore.rearm();
      }

      rates.observe(c.cHP, now, CombatCore.ownExpAt());

      if (c.cHP < hpSeen) {
         hpSeen = c.cHP;
         progressAt = now;
      } else if (now - progressAt > STALL_MS) {
         skip(c, now); // it never loses HP to us: out of reach (over the sea, high up)
         return;
      }

      if (me.charFocus != c) {
         me.mobFocus = null; // as KeepTarget.clearMyFocus: the boss is the only focus
         me.npcFocus = null;
         me.itemFocus = null;
         me.charFocus = c;
      }

      if (CombatCore.quick() && CombatCore.has("ks2") && !finalSeen && me.myskill != null
         && KillShot.finalWindow(c.cHP, rates.damage(), rates.others(now), KillShot.cadence(me.myskill.coolDown))) {
         finalSeen = true;
         CombatTrace.mark("FINAL", now, "akb," + c.charID + "," + c.cHP + "," + rates.damage() + "," + rates.others(now));
         if (!SkillKeeper.hasBossList(me)) {
            Skill s = finalSkill(me);
            if (s != null && s != me.myskill && CombatCore.select(Body.AKB, s, now)) {
               before = me.myskill;
            }
         }
      }

      if (CombatCore.quick()) {
         quickHit(me, c, now);
      } else if (me.currentMovePoint == null) {
         CombatCore.arm(Body.AKB, c, true, now); // stock sticky fire: walks into reach, fires at the skill's pace
      }
   }

   /**
    * Under TDLT: out of reach, one jump onto the ground under the boss, whatever the distance, only in a slot the
    * attack may go out in (so at most one charMove per attack); then the stock attack packet with the boss as its one
    * target.
    */
   private static void quickHit(Char me, Char c, long now) {
      Skill s = me.myskill;
      // paintCanNotUseSkill is cleared by the skill bar's paint only: a hidden slot with akb alone paints once a second,
      // so under ks2 the gate (CombatCore.ready) alone decides
      if (s == null || s.template.type == 3 || s.template.id == 10 || s.template.id == 11
         || s.paintCanNotUseSkill && !CombatCore.has("ks2")) {
         return;
      }

      CombatCore.holdFire(); // the stock auto-fire would cast at it too
      me.currentMovePoint = null;
      if (me.statusMe == FarmEngine.ST_RESET) {
         if (!inReset) {
            inReset = true;
            if (++resets >= RESET_GIVE_UP) {
               skip(c, now); // the server keeps refusing the jump to it
               return;
            }
         }

         resetAt = now; // the server refused a teleport and pulls us back: wait it out
         return;
      }

      inReset = false;
      if (!CombatCore.ready(s, now) || holdForLastHit(c, s, now)) {
         return;
      }

      if (!CombatCore.reach(me.cx - c.cx, me.cy - c.cy, s.dx, s.dy)) {
         int gy = FarmEngine.ground(c.cx, c.cy, Math.max(24, s.dy));
         if (gy < 0 || !FarmEngine.teleportDue(now) || now - resetAt < RESET_BACKOFF_MS) {
            return;
         }

         FarmEngine.teleportToward(me, c.cx, gy, now);
      }

      if (CombatCore.hitChar(Body.AKB, c, s, now) == CombatCore.SENT) { // FAR when it landed off its reach (a step top): the next slot
         rates.sent(now);
         heldSince = -1L;
      }
   }

   /**
    * Variant ks: the hit the gate allows now waits for the boss's HP to come within our damage when the other players
    * will finish it before our next hit (KillShot); at most one cadence.
    */
   private static boolean holdForLastHit(Char c, Skill s, long now) {
      if (!CombatCore.has("ks") || CombatCore.has("ks2")) {
         return false; // ks2 never holds
      }

      if (heldSince < 0L) {
         heldSince = now;
      }

      long cadence = Math.max(s.coolDown + CombatCore.MARGIN_MS, CombatCore.MIN_GAP_MS);
      return KillShot.hold(c.cHP, rates.damage(), rates.others(now), cadence, rates.rtt() / 2L, now - heldSince);
   }

   /**
    * Variant ks2, the final window, no bossskill list: the strongest affordable attack skill at the floor cadence
    * (KillShot.floorSkill), or null to keep the selected one.
    */
   private static Skill finalSkill(Char me) {
      int n = me.vSkillFight != null ? me.vSkillFight.size() : 0;
      Skill[] list = new Skill[n];
      int[] cd = new int[n];
      int[] dmg = new int[n];
      boolean[] ok = new boolean[n];
      int current = -1;
      for (int i = 0; i < n; i++) {
         Skill s = (Skill)me.vSkillFight.elementAt(i);
         list[i] = s;
         if (s == null || s.template == null) continue;
         cd[i] = s.coolDown;
         dmg[i] = s.damage;
         int id = s.template.id;
         ok[i] = s.template.type == 1 && !s.template.isUseAlone() && id != 10 && id != 11 && !locked(id)
            && nro.mod.auto.AutoSkillExecutor.hasEnoughMana(s);
         if (s == me.myskill) current = i;
      }

      int i = KillShot.floorSkill(cd, dmg, ok, current);
      return i >= 0 ? list[i] : null;
   }

   private static boolean locked(int templateId) {
      short[] l = GameScr.lockedSkills;
      for (int i = 0; l != null && i < l.length; i++) {
         if (l[i] == templateId) return true;
      }

      return false;
   }

   /** The target is no longer the one to attack: a kill goes to BossKills (its final HP drop observed first). */
   private static void ended(Char t, long now) {
      rates.observe(t.cHP, now, CombatCore.ownExpAt()); // the frame it dies in: its last drop
      boolean gone = GameScr.vCharInMap == null || !GameScr.vCharInMap.contains(t);
      boolean same = TileMap.mapID == targetMap && TileMap.zoneID == targetZone;
      if (BossKills.died(t.cHP, t.cHPFull, gone, same, TaiptMod.isMeDead(), Char.isLoadingMap || Char.ischangingMap)) {
         BossKills.add(t.cName, targetMap, targetZone, System.currentTimeMillis(), BossKills.whose(t.cHP, rates.lastDrop()));
      }
   }

   private static void skip(Char c, long now) {
      skipped.put(new Integer(c.charID), new Long(now + SKIP_MS));
      foundAt = -1L;
      letGo();
   }

   /** Lets the boss go: the focus on it and the stock fire (dead, gone, left alone, or the body taken). */
   private static void letGo() {
      Char me = Char.myCharz();
      if (target != null && me.charFocus == target) {
         me.charFocus = null;
         CombatCore.holdFire();
      }

      target = null;
      if (before != null) {
         CombatCore.select(Body.AKB, before, Clock.now()); // the skill selected before the final window's switch
         before = null;
      }
   }
}
