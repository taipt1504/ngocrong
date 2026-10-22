package nro.hook.pet;

import java.util.Hashtable;
import java.util.Random;

import nro.hook.core.Values;
import nro.hook.farm.FarmEngine;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoUseBuffItems;
import nro.mod.auto.PetHelper;
import nro.model.Char;
import nro.model.Item;
import nro.model.Mob;
import nro.model.Skill;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * Pet features for the Control Manager (features/pet-beans-tdlt.md 1, 2, 3; items.md F33). Game thread only.
 * - Mode: sets the pet panel status (follow / defend / attack / home) with one PET_STATUS per change, like the panel.
 * - Call: when *our* pet says "sao sư phụ..." (the mod answers anyone in the map), or after 15-25 min without the
 *   master attacking, the master hits one nearby mob through the stock attack path, once.
 * - Power: reports the pet's power for the manager's "stop at pet power" goal (the mod's version exits the game).
 * - Porata: keep fused: use the earring only when not fused (using it while fused splits the fusion).
 */
public final class PetKeeper {
   private static final long CALL_FRESH_MS = 10000L;
   private static final Random RANDOM = new Random();

   /** -1 unmanaged, else 0 follow, 1 defend, 2 attack, 3 home. */
   private static int mode = -1;
   private static boolean answerCall;
   private static boolean keepFused;

   private static long calledAt = -1L;
   private static long answeredCall = -1L;
   private static long nextKeepAlive = -1L;
   private static long lastMasterAttack;
   private static long seenFire;
   private static int hitStep;
   private static long hitAt;
   private static int modeTries;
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

      if (keepFused) {
         AutoUseBuffItems.isAutoPorata = false; // the mod re-uses the earring periodically, which splits the fusion
      }
   }

   /** From Char.addInfo (patched by tools/manager/apply_hooks.py): chat bubbles of every char in the map. */
   public static void onChat(Char c, String text) {
      if (c != null && text != null && c.charID == -Char.myCharz().charID
         && text.toLowerCase().startsWith("sao sư phụ")) {
         calledAt = System.currentTimeMillis();
      }
   }

   private static String state() {
      return state;
   }

   public static void tick() {
      if (mode < 0 && !answerCall && !keepFused) {
         return;
      }

      configure();
      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      trackMasterAttack(me, now);
      if (!me.havePet || TaiptMod.isMeDead() || Char.isLoadingMap) {
         return;
      }

      if (mode >= 0) {
         modeStep(now);
      }

      if (answerCall) {
         callStep(me, now);
      }

      if (keepFused) {
         fusionStep(me, now);
      }
   }

   private static void modeStep(long now) {
      Char pet = Char.myPetz();
      if (pet.petStatus == mode || mode > 3) {
         modeTries = 0;
         return;
      }

      if (modeTries >= 3) {
         state = "need:server không đổi trạng thái đệ";
         return;
      }

      if (now - modeSentAt >= 10000L) {
         Service.gI().petStatus((byte)mode);
         pet.petStatus = (byte)mode; // the panel does the same; the next PET_INFO confirms
         modeSentAt = now;
         modeTries++;
         lastPetPoll = now - PET_INFO_MS + 2000L; // confirm with the next pet info, in 2 s
      }
   }

   private static void trackMasterAttack(Char me, long now) {
      for (int i = 0; GameScr.keySkill != null && i < GameScr.keySkill.length; i++) {
         Skill s = GameScr.keySkill[i];
         if (s != null && s.lastTimeUseThisSkill > seenFire) {
            seenFire = s.lastTimeUseThisSkill;
            lastMasterAttack = now;
         }
      }

      if (nextKeepAlive < 0L) {
         nextKeepAlive = now + 900000L + RANDOM.nextInt(600000);
      }
   }

   private static void callStep(Char me, long now) {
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
      if (now - lastMasterAttack < 10000L || FarmEngine.running() || GameScr.canAutoPlay && GameScr.isAutoPlay) {
         state = "đệ gọi: đang đánh rồi";
         return; // the master is attacking anyway, which is what the pet waits for
      }

      Mob mob = nearestMob(me, 300);
      Skill skill = cheapestSkill(me);
      if (mob == null || skill == null) {
         state = "need:không có quái gần để đánh giúp đệ";
         return;
      }

      me.mobFocus = mob;
      if (me.myskill != skill) {
         GameScr.gI().doSelectSkill(skill, true);
      }

      hitStep = 1;
      hitAt = now;
   }

   /** One hit: arm the stock auto-fire on the mob, then stop it after the first cast (or 8 s). */
   private static void hitStep(Char me, long now) {
      if (hitStep == 1 && now - hitAt > 300L) {
         if (me.mobFocus != null) {
            GameScr.gI().doDoubleClickToObj(me.mobFocus);
         }

         hitStep = 2;
         return;
      }

      if (hitStep == 2 && (now - lastMasterAttack < 1000L || now - hitAt > 8000L)) {
         GameScr.gI().auto = 0;
         hitStep = 0;
         answers++;
         state = "đã đánh giúp đệ " + answers + " lần";
      }
   }

   private static void fusionStep(Char me, long now) {
      if (me.isNhapThe || now - lastFusionUse < 10000L) {
         return;
      }

      int idx = Item.findBagIndexByTemplateId((short)921);
      if (idx < 0) {
         idx = Item.findBagIndexByTemplateId((short)454);
      }

      if (idx < 0) {
         state = "need:không có bông tai Porata";
         return;
      }

      Service.gI().useItem((byte)0, (byte)1, (byte)idx, (short)-1);
      lastFusionUse = now;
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

   private static Skill cheapestSkill(Char me) {
      Skill best = null;
      for (int i = 0; GameScr.keySkill != null && i < GameScr.keySkill.length; i++) {
         Skill s = GameScr.keySkill[i];
         if (s != null && s.template.type == 1 && (best == null || s.manaUse < best.manaUse)) {
            best = s;
         }
      }

      return best;
   }

   public static final String[] KEYS = {"petmode", "petcall", "porata", "petgoalm"};
   /** Pet info is asked for at most this often (the mod asked every ~0.8 s; the stock client only on the panel). */
   private static final long PET_INFO_MS = 60000L;
   /** Pet power goal in millions; the manager acts on it (features/pet-beans-tdlt.md 3). */
   private static int goalMillions;
   private static long lastPetPoll;

   public static String get(String key) {
      if (key.equals("petmode")) return String.valueOf(mode);
      if (key.equals("petcall")) return Values.bool(answerCall);
      if (key.equals("porata")) return Values.bool(keepFused);
      return String.valueOf(goalMillions);
   }

   public static String set(String key, String value) {
      if (key.equals("petmode")) {
         mode = Values.clamp(value, -1, 3);
      } else if (key.equals("petcall")) {
         answerCall = Values.on(value);
      } else if (key.equals("porata")) {
         keepFused = Values.on(value);
      } else {
         goalMillions = Values.clamp(value, 0, 2000000);
      }

      if (key.equals("petcall") || key.equals("porata")) {
         configure();
      }

      return "ok";
   }

   /**
    * Asks for pet info when someone uses it: one of our pet features or the power goal, or a mod pet feature
    * (modFeature), at most every PET_INFO_MS.
    */
   public static void pollPetInfo(long now, boolean modFeature) {
      boolean wanted = modFeature || mode >= 0 || goalMillions > 0;
      if (Char.myCharz().havePet && wanted && now - lastPetPoll >= PET_INFO_MS) {
         lastPetPoll = now;
         Service.gI().petInfo();
      }
   }

   public static void report(Hashtable h) {
      Char pet = Char.myPetz();
      h.put("pet.has", Char.myCharz().havePet ? "1" : "0");
      if (Char.myCharz().havePet) {
         h.put("pet.power", String.valueOf(pet.cPower));
         h.put("pet.status", String.valueOf(pet.petStatus));
      }

      if (mode >= 0 || answerCall || keepFused) {
         h.put("buff.petmode", state());
      }
   }
}
