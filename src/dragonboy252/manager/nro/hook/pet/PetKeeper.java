package nro.hook.pet;

import java.util.Hashtable;
import java.util.Random;

import nro.hook.core.Body;
import nro.hook.core.EventBus;
import nro.hook.core.Values;
import nro.hook.item.ItemCore;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.mod.auto.PetHelper;
import nro.model.Char;
import nro.model.Item;
import nro.model.Mob;
import nro.model.Skill;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * Auto up đệ (docs/control-manager/enhance-plan.md 1; features/pet-beans-tdlt.md; items.md F33). Game thread only.
 * - Mode: sets the pet panel status (follow / defend / attack / home) with one PET_STATUS per change, like the panel;
 *   once the pet's power reaches the goal, the goal's status instead.
 * - Call: when *our* pet says "sao sư phụ..." (the mod answers anyone in the map), or after 15-25 min without the
 *   master attacking, the master hits the nearest mob once through the stock attack path, with the planet's chosen
 *   skill (the cheapest attack skill when none is chosen).
 * - Beans: when our pet asks for beans, eat one (one bean heals master and pet), through the stock bean path.
 * - Anti idle: standing still for 4-7 min, step 12 px aside and back like a player, so the session is not idle.
 * - Flag: hit (a mob's -11 or a player's -60 on us, not any HP loss: poison, our own Kaioken) -> take the flag down;
 *   not hit for N minutes -> raise the flag held before again (FEATURES.md X25).
 * - Unfuse: fused -> use the Porata earring, which splits the fusion, so the pet fights and gains on its own.
 * - x2: keep "Bùa x2 tn,sm đệ tử" (1628) going: used again 30 min (its length) + 5 s after the last use, or after its
 *   icon is gone when the game shows one.
 */
public final class PetKeeper {
   private static final long CALL_FRESH_MS = 10000L;
   private static final Random RANDOM = new Random();

   /** -1 unmanaged, else 0 follow, 1 defend, 2 attack, 3 home. */
   private static int mode = -1;
   private static boolean answerCall;
   private static boolean unfuse;
   /** petfuse: not fused -> the pet panel's "Hợp thể" (PET_STATUS 4), as a player picks it. */
   private static boolean fuse;
   /** One "Hợp thể" at most this often; after FUSE_TRIES unanswered ones, FUSE_BACKOFF_MS. */
   static final long FUSE_GAP_MS = 2000L;
   /** MOD DP 250's "Hợp Thể Theo HP": fuse when HP is under a number or a percentage (0 = off), 1 s between earrings. */
   private static long fuseHp;
   private static int fuseHpPct;
   static final long FUSE_HP_GAP_MS = 1000L;
   /** MOD DP 250's "Hợp Thể Theo Thời Gian": fuse fuseAfterS after the last split, split unfuseAfterS after the fuse. */
   private static boolean fuseTimed;
   private static int fuseAfterS = 60;
   private static int unfuseAfterS = 60;
   /** MOD DP 250's "Cho Đệ Về Nhà": the f key's split sends the pet home. */
   private static boolean fuseHome = true;

   /** The f key (MOD DP 250 AutoFusion.cfd): the earring; a split sends the pet home when fusehome is on. */
   public static void fuseKey() {
      boolean fused = Char.myCharz().isNhapThe;
      nro.hook.control.Actions.run("earring", "");
      if (fused && fuseHome) {
         Service.gI().petStatus((byte)3);
      }
   }
   static final int FUSE_TRIES = 3;
   static final long FUSE_BACKOFF_MS = 120000L;
   private static long fuseAt = -FUSE_GAP_MS;
   private static int fuseTries;
   private static boolean beanOnAsk;
   private static boolean antiIdle;
   private static boolean flagOff;
   private static boolean flagOn;
   private static int flagOnMs = 300000;
   /** MOD DP 250's "Tự Động Bật Cờ Đen": the flag raised when none was taken down before. */
   static final byte BLACK_FLAG = 8;
   private static boolean x2;
   /** Pet power goal (millions) and the status to set once reached; 0 = none. */
   private static int goalMillions;
   private static int goalMode = 3;

   private static long beanAskedAt = -1L;
   private static long beanAnswered = -1L;
   private static int idleX = -1;
   private static int idleY = -1;
   private static long idleSince;
   private static long idleLimit;
   private static int idleBack;
   private static long hurtAt = -3600000L;
   private static boolean wired;
   /** The flag taken down when hit, raised again later; 0 = none taken down, nothing to raise. */
   private static byte heldFlag;
   private static long flagSentAt;
   private static long x2Due;
   private static final int X2 = 1628;
   private static final long X2_MS = 30L * 60000L + 5000L;

   /** A skill stamp this soon after a cooldown update from the server is that update, not a cast. */
   private static final long SYNC_MS = 500L;
   private static long calledAt = -1L;
   private static long answeredCall = -1L;
   private static long nextKeepAlive = -1L;
   private static long lastMasterAttack;
   private static long seenFire;
   private static int hitStep;
   private static Mob hitMob;
   private static boolean hitCast;
   private static long hitAt;
   static int modeTries;
   private static long modeSentAt;
   private static long lastFusionUse;
   private static int answers;
   private static String state = "";

   private PetKeeper() {
   }

   private static void configure() {
      if (answerCall) {
         PetHelper.isAttackOnPetCall = false; // the mod's path answers any speaker
      }
   }

   /** From Char.addInfo (patched by tools/manager/apply_hooks.py): chat bubbles of every char in the map. */
   public static void onChat(Char c, String text) {
      if (c != null && text != null && c.charID == -Char.myCharz().charID) {
         String t = text.toLowerCase();
         if (t.startsWith("sao sư phụ")) {
            calledAt = System.currentTimeMillis();
         } else if (t.indexOf("đậu") >= 0) {
            beanAskedAt = System.currentTimeMillis();
         }
      }
   }

   private static String state() {
      return state;
   }

   public static void tick() {
      if (mode < 0 && !answerCall && !unfuse && !fuse && !fuseTimed && fuseHp <= 0L && fuseHpPct <= 0 && !beanOnAsk
         && !antiIdle && !flagOff && !flagOn && !x2 && goalMillions <= 0) {
         return;
      }

      configure();
      wire();
      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      trackMasterAttack(me, now);
      if ((flagOff || flagOn) && !TaiptMod.isMeDead() && !Char.isLoadingMap) {
         flagStep(me, now); // the flag is the master's: with a pet or not
      }

      if (!me.havePet || TaiptMod.isMeDead() || Char.isLoadingMap) {
         return;
      }

      if (mode >= 0 || goalReached()) {
         modeStep(now);
      }

      if (answerCall) {
         callStep(me, now);
      }

      boolean byHp = fuseHp > 0L || fuseHpPct > 0;
      if ((unfuse || fuse || fuseTimed || byHp) && !petKnown(PetInfoSource.infoAt())) {
         // Char.havePet starts true and only the server's PET_INFO says otherwise: no hợp thể or tách before it
         // came (user's rule 2026-11-06: only a character with a pet uses these; pollPetInfo asks for it)
         state = "chờ thông tin đệ tử";
      } else if (fuseTimed) {
         if (timedDue(me.isNhapThe, now, lastFusionUse, fuseAfterS * 1000L, unfuseAfterS * 1000L)) {
            useEarring(now, me.isNhapThe ? "tách theo thời gian" : "hợp thể theo thời gian");
         }
      } else if (unfuse) {
         unfuseStep(me, now);
      } else {
         if (byHp && hpDue(me.isNhapThe, me.cHP, me.cHPFull, fuseHp, fuseHpPct, now, lastFusionUse)) {
            useEarring(now, "HP thấp: hợp thể");
         } else if (fuse) {
            fuseStep(me, now); // both on would split and fuse in turns: Tự tách wins
         }
      }

      if (beanOnAsk && beanAskedAt > beanAnswered && now - beanAskedAt < CALL_FRESH_MS) {
         beanAnswered = beanAskedAt;
         if (nro.hook.supply.BeanKeeper.canEat(me)) {
            GameScr.gI().doUseHP(); // stock path, its own 10 s cooldown
            state = "đệ xin đậu: đã ăn";
         } else {
            state = "need:đệ xin đậu nhưng không có đậu";
         }
      }

      if (antiIdle) {
         idleStep(me, now);
      }

      if (x2) {
         x2Step(now);
      }
   }

   private static boolean goalReached() {
      return goalMillions > 0 && Char.myCharz().havePet && Char.myPetz().cPower >= goalMillions * 1000000L;
   }

   private static void unfuseStep(Char me, long now) {
      if (!unfuseDue(me.isNhapThe, now, lastFusionUse)) {
         return;
      }

      int id = earring();
      if (id < 0) {
         state = "need:không có bông tai Porata để tách";
         return;
      }

      if (!ItemCore.free(ItemCore.PET, now)) {
         ItemCore.want(ItemCore.PET, now);
         return;
      }

      ItemCore.use(ItemCore.PET, id); // the earring while fused splits the fusion
      lastFusionUse = now;
   }

   /** Uses the Porata earring now (fuses, or splits while fused), through the shared item clock. */
   private static void useEarring(long now, String why) {
      int id = earring();
      if (id < 0) {
         state = "need:không có bông tai Porata";
         return;
      }

      if (!ItemCore.free(ItemCore.PET, now)) {
         ItemCore.want(ItemCore.PET, now);
         return;
      }

      ItemCore.use(ItemCore.PET, id);
      lastFusionUse = now;
      flagSentAt = now; // the server's answer of the next 3 s is printed ([flag] server: ...)
      state = why;
      System.out.println("[fuse] " + now + " bông tai " + id + ": " + why + " (map " + nro.map.TileMap.mapID + ")");
   }

   /** Hợp Thể Theo HP (MOD DP 250): not fused, 1 s since the last earring, HP under its number or percentage. Pure. */
   static boolean hpDue(boolean fused, long hp, long hpFull, long hpMin, int pct, long now, long lastUse) {
      if (fused || now - lastUse < FUSE_HP_GAP_MS) {
         return false;
      }

      return hpMin > 0L && hp < hpMin || pct > 0 && hpFull > 0L && hp * 100L / hpFull < pct;
   }

   /** Hợp Thể Theo Thời Gian (MOD DP 250): fuse fuseAfter after the last earring, split unfuseAfter after it. Pure. */
   static boolean timedDue(boolean fused, long now, long lastUse, long fuseAfterMs, long unfuseAfterMs) {
      return now - lastUse >= (fused ? unfuseAfterMs : fuseAfterMs);
   }

   /** Tự tách hợp thể: fused, and 2 s since the last earring use (MOD DP 250). Pure. */
   static boolean unfuseDue(boolean fused, long now, long lastUse) {
      return fused && now - lastUse >= 2000L;
   }

   /** Chống mất kết nối: the step aside is due once standing still this long. Pure. */
   static boolean idleDue(long stillSince, long limit, long now) {
      return now - stillSince >= limit;
   }

   /** Chống mất kết nối: the step of this idle period, +-12 px out, then back by the same. Pure. */
   static int idleStep(int lastStep, boolean right) {
      return lastStep == 0 ? (right ? 12 : -12) : -lastStep;
   }

   /** The server told this session whether the character has a pet (a PET_INFO came: its infoAt). Pure. */
   static boolean petKnown(long infoAt) {
      return infoAt >= 0L;
   }

   /** Whether "Hợp thể" goes out now: not fused, the gap since the last one, the back-off after unanswered ones. Pure. */
   static boolean fuseDue(boolean fused, long now, long lastAt, int tries) {
      if (fused) return false;
      return now - lastAt >= (tries >= FUSE_TRIES ? FUSE_BACKOFF_MS : FUSE_GAP_MS);
   }

   private static void fuseStep(Char me, long now) {
      if (me.isNhapThe) {
         fuseTries = 0;
         state = "đã hợp thể";
         return;
      }

      if (TileMap.mapID == 128 || !fuseDue(false, now, fuseAt, fuseTries)) {
         return; // map 128: the server refuses (K Pet.changeStatus)
      }

      if (fuseTries >= FUSE_TRIES) {
         fuseTries = 0; // the back-off is over: three more
      }

      int earring = earring();
      if (earring >= 0) {
         // the Porata earring first (user's rule 2026-11-06): used while not fused it fuses, as the player uses it
         if (!ItemCore.free(ItemCore.PET, now)) {
            ItemCore.want(ItemCore.PET, now);
            return;
         }

         ItemCore.use(ItemCore.PET, earring);
         state = "hợp thể bằng bông tai Porata (lần " + (fuseTries + 1) + ")";
      } else {
         Service.gI().petStatus((byte)4); // no earring: the stock pet panel's Hợp thể; the server says if it cannot
         state = "hợp thể (lần " + (fuseTries + 1) + ")";
      }

      fuseAt = now;
      fuseTries++;
   }

   /** The first Porata earring template in the bag, -1 none. */
   private static int earring() {
      short[] ids = {921, 454, 1884};
      for (int i = 0; i < ids.length; i++) {
         if (Item.findBagIndexByTemplateId(ids[i]) >= 0) return ids[i];
      }

      return -1;
   }

   private static void idleStep(Char me, long now) {
      if (me.cx != idleX || me.cy != idleY || Body.attackOwnerAbove(Body.PET) || Body.busyAt(Body.TRIP)) {
         if (idleBack != 0 && me.currentMovePoint == null) {
            idleBack = 0;
         }

         idleX = me.cx;
         idleY = me.cy;
         idleSince = now;
         idleLimit = 240000L + RANDOM.nextInt(180000);
         return;
      }

      if (!idleDue(idleSince, idleLimit, now)) {
         return;
      }

      // a short step aside; the next idle period steps back
      int dx = idleStep(idleBack, RANDOM.nextBoolean());
      idleBack = idleBack == 0 ? dx : 0;
      me.currentMovePoint = new nro.map.MovePoint(me.cx + dx, me.cy);
      idleSince = now;
      state = "chống treo: bước " + dx + " px";
   }

   /** The attacks on us (FEATURES.md X25): a mob's NPC_ATTACK_ME, a PLAYER_ATTACK_PLAYER with us among the targets. */
   private static void wire() {
      if (wired) {
         return;
      }

      wired = true;
      final EventBus.Listener hit = new EventBus.Listener() {
         public void on(EventBus.Event e) {
            long now = System.currentTimeMillis();
            if (heldFlag > 0 && now - hurtAt > 5000L) {
               System.out.println("[flag] " + now + " bị đánh (cmd " + e.type + "), chờ lại " + flagOnMs + " ms"); // what keeps the flag down
            }

            hurtAt = now;
         }
      };
      EventBus.listen(EventBus.SERVER_TEXT, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            if (System.currentTimeMillis() - flagSentAt < 3000L) {
               System.out.println("[flag] " + System.currentTimeMillis() + " server: " + e.obj); // why a flag change was refused
               state = "cờ: " + e.obj;
            }
         }
      });
      EventBus.listen(nro.net.Cmd.NPC_ATTACK_ME, hit);
      EventBus.listen(nro.net.Cmd.NPC_ATTACK_PLAYER, hit); // posted only when our pet is the target (MOD DP 250)
      EventBus.listen(nro.net.Cmd.PLAYER_ATTACK_PLAYER, new EventBus.Listener() {
         public void on(EventBus.Event e) {
            // us among the targets (b 0), or our pet (b 1) by a char with a flag, as MOD DP 250 counts it
            Char by = (Char)e.obj;
            if (e.b == 0 || by != null && by.cFlag != 0) {
               hit.on(e);
            }
         }
      }); // posted only when we or our pet are a target
   }

   /** Tests and the listener: an attack on us landed now. */
   static void hurt(long now) {
      hurtAt = now;
   }

   private static void flagStep(Char me, long now) {
      int a = flagAction(me.cFlag, now);
      if (a == FLAG_DOWN) {
         heldFlag = me.cFlag;
         Service.gI().getFlag((byte)1, (byte)0); // the flag panel's own request
         flagSentAt = now;
         System.out.println("[flag] " + now + " bị đánh: tắt cờ " + heldFlag);
         state = "bị đánh: tắt cờ";
      } else if (a == FLAG_UP) {
         byte up = heldFlag > 0 ? heldFlag : BLACK_FLAG; // none taken down by us: the black flag, as MOD DP 250
         Service.gI().getFlag((byte)1, up);
         flagSentAt = now;
         System.out.println("[flag] " + now + " bật cờ " + up);
         state = flagOnMs + " ms không bị đánh: bật cờ";
      }
   }

   static final int FLAG_NONE = 0;
   static final int FLAG_DOWN = 1;
   static final int FLAG_UP = 2;

   /**
    * What the flag does now: down within 1.5 s of an attack on us or our pet, up (the flag held before, else the black
    * one) after flagOnMs without one, also when no flag was ever up (MOD DP 250); one per 3 s.
    */
   static int flagAction(int flag, long now) {
      if (now - flagSentAt < 3000L) {
         return FLAG_NONE;
      }

      if (flagOff && flag > 0 && now - hurtAt < 1500L) {
         return FLAG_DOWN;
      }

      if (flagOn && flag == 0 && now - hurtAt >= flagOnMs) {
         return FLAG_UP;
      }

      return FLAG_NONE;
   }

   /** Tests: the flag held down by flagoff. */
   static void holdFlag(byte flag, long sentAt) {
      heldFlag = flag;
      flagSentAt = sentAt;
   }

   /** Item x2 TNSM đệ tử: used when its icon is not shown, the time is due and one is in the bag. Pure. */
   static boolean x2Due(boolean iconShown, long now, long due, boolean inBag) {
      return !iconShown && now >= due && inBag;
   }

   private static void x2Step(long now) {
      nro.model.ItemTemplate t = nro.model.ItemTemplates.get((short)X2);
      if (t != null && nro.model.ItemTime.getItemById(t.iconID) != null) {
         x2Due = now + 5000L; // shown: used again 5 s after its icon is gone
         return;
      }

      if (now < x2Due || TaiptMod.isMeDead() || Char.isLoadingMap) {
         return;
      }

      int idx = Item.findBagIndexByTemplateId((short)X2);
      if (idx < 0) {
         state = "need:không có item x2 TNSM đệ tử (" + X2 + "), mua ở Santa";
         x2Due = now + 60000L;
         return;
      }

      if (!ItemCore.free(ItemCore.PET, now)) {
         ItemCore.want(ItemCore.PET, now);
         return;
      }

      ItemCore.use(ItemCore.PET, X2);
      x2Due = now + X2_MS;
      state = "đã dùng x2 tiềm năng sức mạnh cho đệ";
   }

   private static void modeStep(long now) {
      int mode = goalReached() ? goalMode : PetKeeper.mode;
      if (modeDue(mode, Char.myPetz().petStatus, now)) {
         Service.gI().petStatus((byte)mode); // petStatus is left to the next PET_INFO, which confirms or not
         PetInfoSource.afterStatus(now); // one pet info in 2 s confirms it
      }
   }

   /**
    * Whether PET_STATUS goes out now. petStatus moves only on the server's PET_INFO, so a request the server ignores
    * counts as a try, 10 s apart, until 3 (X23); a confirmed status starts the tries over.
    */
   static boolean modeDue(int mode, int petStatus, long now) {
      if (mode < 0 || petStatus == mode || mode > 3) {
         modeTries = 0;
         return false;
      }

      if (modeTries >= 3) {
         state = "need:server không đổi trạng thái đệ";
         return false;
      }

      if (now - modeSentAt < 10000L) {
         return false;
      }

      modeSentAt = now;
      modeTries++;
      return true;
   }

   private static void trackMasterAttack(Char me, long now) {
      for (int i = 0; GameScr.keySkill != null && i < GameScr.keySkill.length; i++) {
         Skill s = GameScr.keySkill[i];
         if (s != null && s.lastTimeUseThisSkill > seenFire) {
            seenFire = s.lastTimeUseThisSkill;
            // the server's cooldown update (Controller UPDATE_COOLDOWN) moves the stamp too, every few seconds while
            // standing among mobs (seen on Vũ trụ 4): that is not an attack of ours, or the keep-alive never comes
            if (now - nro.hook.combat.CombatCore.syncAt() > SYNC_MS) {
               lastMasterAttack = now;
            }
         }
      }

      if (nextKeepAlive < 0L) {
         nextKeepAlive = now + 900000L + RANDOM.nextInt(600000);
      }
   }

   private static void callStep(Char me, long now) {
      if (Body.busyAt(Body.TRIP) || Body.busyAt(Body.HOME)) {
         // X26: a trip or HomeHeal moves the character; the call stays fresh for after it (not answered now)
         if (hitStep > 0) {
            GameScr.gI().auto = 0;
            hitStep = 0;
            hitMob = null;
            hitCast = false;
         }

         return;
      }

      if (hitStep > 0) {
         hitStep(me, now);
         return;
      }

      boolean called = calledAt > answeredCall && now - calledAt < CALL_FRESH_MS;
      boolean idle = now - lastMasterAttack > 900000L && now >= nextKeepAlive;
      if (!called && !idle) {
         return;
      }

      answeredCall = calledAt;
      nextKeepAlive = now + 900000L + RANDOM.nextInt(600000);
      if (now - lastMasterAttack < 10000L || Body.attackOwnerAbove(Body.PET) || GameScr.canAutoPlay && GameScr.isAutoPlay) {
         state = "đệ gọi: đang đánh rồi";
         return; // the master is attacking anyway, which is what the pet waits for
      }

      Mob mob = nearestMob(me, 300);
      Skill skill = chosenSkill(me);
      if (skill == null) skill = cheapestSkill(me);
      if (mob == null || skill == null) {
         state = "need:không có quái gần để đánh giúp đệ";
         return;
      }

      me.mobFocus = mob;
      hitMob = mob;
      if (me.myskill != skill) {
         nro.hook.combat.CombatCore.select(Body.PET, skill, now); // one 34 (E5)
      }

      hitStep = 1;
      hitAt = now;
      System.out.println("[petcall] " + now + " " + (called ? "đệ gọi" : "đứng lâu") + ": đánh quái " + mob.mobId + " bằng skill "
         + skill.template.id);
   }

   /** One hit: arm the stock auto-fire on the mob, then stop it after the first cast (or 8 s). */
   private static void hitStep(Char me, long now) {
      if (hitStep == 1 && now - hitAt > 300L) {
         // the stock focus search (Char.searchFocus) may have dropped or changed mobFocus meanwhile: click our mob
         if (hitMob != null && hitMob.hp > 0L) {
            me.mobFocus = hitMob;
            nro.hook.combat.CombatCore.arm(Body.PET, hitMob, false, now); // the stock fire, one cast
         }

         hitStep = 2;
         return;
      }

      if (hitStep == 2 && me.skillPaint != null) {
         hitCast = true; // the cast animation: a server cooldown update right after can hide its stamp (SYNC_MS)
      }

      if (hitStep == 2 && (now - lastMasterAttack < 1000L || hitCast || now - hitAt > 8000L)) {
         GameScr.gI().auto = 0;
         hitStep = 0;
         hitMob = null;
         boolean cast = hitCast;
         hitCast = false;
         if (lastMasterAttack < hitAt && !cast) {
            state = "need:không đánh được quái gần nhất để đánh giúp đệ";
            return;
         }

         answers++;
         state = "đã đánh giúp đệ " + answers + " lần";
      }
   }

   private static Mob nearestMob(Char me, int maxPx) {
      Mob best = null;
      int bestD = Integer.MAX_VALUE;
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         int d = Math.abs(m.x - me.cx) + Math.abs(m.y - me.cy);
         if (m.status != 0 && m.status != 1 && m.hp > 0L && !m.isMobMe && m.levelBoss == 0 && d <= maxPx && d < bestD
            && GameScr.isMeCanAttackMob(m)) {
            best = m;
            bestD = d;
         }
      }

      return best;
   }

   /** The planet's "Đánh quái khi đệ gọi" skill list: its first learned skill. */
   private static Skill chosenSkill(Char me) {
      int[] ids = nro.hook.combat.SkillBook.of(nro.hook.combat.SkillBook.PETCALL, me.cgender);
      for (int i = 0; i < ids.length; i++) {
         Skill s = nro.hook.combat.SkillPick.find(me, ids[i]);
         if (s != null) return s;
      }

      return null;
   }

   private static Skill cheapestSkill(Char me) {
      return nro.hook.combat.SkillPick.cheapest(me);
   }

   public static final String[] KEYS = {"petmode", "petcall", "petcallskill0", "petcallskill1", "petcallskill2", "petbean",
      "antiidle", "petgoal", "petgoalmode", "flagoff", "flagon", "flagonms", "petx2", "petunfuse", "petfuse", "fusehp",
      "fusehppct", "fusetimed", "fuseafter", "unfuseafter", "fusehome"};

   public static String get(String key) {
      if (key.equals("petmode")) return String.valueOf(mode);
      if (key.startsWith("petcallskill")) return nro.hook.combat.SkillBook.get(key);
      if (key.equals("petbean")) return Values.bool(beanOnAsk);
      if (key.equals("antiidle")) return Values.bool(antiIdle);
      if (key.equals("petgoal")) return String.valueOf(goalMillions);
      if (key.equals("petgoalmode")) return String.valueOf(goalMode);
      if (key.equals("flagoff")) return Values.bool(flagOff);
      if (key.equals("flagon")) return Values.bool(flagOn);
      if (key.equals("flagonms")) return String.valueOf(flagOnMs);
      if (key.equals("petx2")) return Values.bool(x2);
      if (key.equals("petunfuse")) return Values.bool(unfuse);
      if (key.equals("petfuse")) return Values.bool(fuse);
      if (key.equals("fusehp")) return String.valueOf(fuseHp);
      if (key.equals("fusehppct")) return String.valueOf(fuseHpPct);
      if (key.equals("fusetimed")) return Values.bool(fuseTimed);
      if (key.equals("fuseafter")) return String.valueOf(fuseAfterS);
      if (key.equals("unfuseafter")) return String.valueOf(unfuseAfterS);
      if (key.equals("fusehome")) return Values.bool(fuseHome);
      return Values.bool(answerCall);
   }

   public static String set(String key, String value) {
      boolean on = Values.on(value);
      if (key.equals("petmode") || key.equals("petgoal") || key.equals("petgoalmode")) {
         modeTries = 0; // applied again: three more tries (FEATURES.md X23)
      }

      if (key.equals("petmode")) {
         mode = Values.clamp(value, -1, 3);
      } else if (key.startsWith("petcallskill")) {
         nro.hook.combat.SkillBook.set(key, value);
      } else if (key.equals("petbean")) {
         beanOnAsk = on;
      } else if (key.equals("antiidle")) {
         antiIdle = on;
         idleX = -1;
      } else if (key.equals("petgoal")) {
         goalMillions = Values.clamp(value, 0, 2000000);
      } else if (key.equals("petgoalmode")) {
         goalMode = Values.clamp(value, 0, 3);
      } else if (key.equals("flagoff")) {
         flagOff = on;
      } else if (key.equals("flagon")) {
         flagOn = on;
      } else if (key.equals("flagonms")) {
         flagOnMs = Values.clamp(value, 60000, 36000000);
      } else if (key.equals("petx2")) {
         x2 = on;
      } else if (key.equals("petunfuse")) {
         unfuse = on;
      } else if (key.equals("petfuse")) {
         fuse = on;
         fuseTries = 0;
      } else if (key.equals("fusehp")) {
         fuseHp = Values.clamp(value, 0, Integer.MAX_VALUE);
      } else if (key.equals("fusehppct")) {
         fuseHpPct = Values.clamp(value, 0, 100);
      } else if (key.equals("fusetimed")) {
         fuseTimed = on;
      } else if (key.equals("fuseafter")) {
         fuseAfterS = Values.clamp(value, 1, 86400);
      } else if (key.equals("unfuseafter")) {
         unfuseAfterS = Values.clamp(value, 1, 86400);
      } else if (key.equals("fusehome")) {
         fuseHome = on;
      } else {
         answerCall = Values.on(value);
         configure();
      }

      return "ok";
   }

   /**
    * Asks for pet info when someone uses it: the pet status or the power goal, or a mod pet feature (modFeature: view4
    * and the like), through PetInfoSource (at most once per 5 min, plus once after our PET_STATUS; FEATURES.md X18).
    */
   public static void pollPetInfo(long now, boolean modFeature) {
      PetInfoSource.poll(now, modFeature || mode >= 0 || goalMillions > 0 || fuse || unfuse || fuseTimed || fuseHp > 0L
         || fuseHpPct > 0 || flagOff || flagOn, Char.myCharz().havePet);
   }

   public static void report(Hashtable h) {
      Char pet = Char.myPetz();
      h.put("pet.has", Char.myCharz().havePet ? "1" : "0");
      if (Char.myCharz().havePet) {
         h.put("pet.power", String.valueOf(pet.cPower));
         h.put("pet.status", String.valueOf(pet.petStatus));
      }

      if (mode >= 0 || answerCall || unfuse || fuse || fuseTimed || fuseHp > 0L || fuseHpPct > 0 || beanOnAsk || antiIdle
         || flagOff || flagOn || x2 || goalMillions > 0) {
         h.put("buff.petmode", state());
      }
   }
}
