package nro.hook.combat;

import java.util.Hashtable;

import nro.hook.core.Body;
import nro.hook.core.Clock;
import nro.hook.core.Values;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoHealNamek;
import nro.mod.auto.AutoSkillExecutor;
import nro.model.Char;
import nro.model.Skill;
import nro.screen.GameScr;

/**
 * Auto skill (docs/control-manager/enhance-plan.md 1): per planet, skills the player cannot tap or hotkey ("Đóng băng
 * skill", GameScr.lockedSkills), and skills used on their own once their cooldown is over ("Skill được chọn"). When to
 * use is the mod's choice: Tái tạo năng lượng (8) when HP or KI is at half or less, Trị thương (7) on ourselves under
 * 70 % HP, any other skill as soon as it is ready and affordable, the way the mod's TTNL used it (select twice). One
 * skill per second; the skill selected before is selected again 1.5 s later. "Skill săn boss": while Auto boss holds a
 * boss as the target, the first ready skill of the planet's list is the one it attacks with. Game thread only.
 */
public final class SkillKeeper {
   public static final String[] KEYS = {"skilllock0", "skilllock1", "skilllock2", "autoskill0", "autoskill1", "autoskill2",
      "bossskill0", "bossskill1", "bossskill2"};
   private static final int TTNL = 8;
   private static final int HEAL = 7;
   private static final long GAP_MS = 1000L;
   private static final long RESTORE_MS = 1500L;
   /** A skill tried this recently is not tried again, whatever its cooldown says (the server may not have used it). */
   private static final long RETRY_MS = 3000L;

   private static final int[][] locks = {new int[0], new int[0], new int[0]};
   private static final int[][] autos = {new int[0], new int[0], new int[0]};
   private static final int[][] bossSkills = {new int[0], new int[0], new int[0]};
   private static final Hashtable triedAt = new Hashtable();
   private static long nextAt;
   private static Skill restore;
   /** The last skill used on its own and when ("12@07:31:05"), and how many so far; for the manager's status. */
   private static String last = "";
   private static int used;
   private static long restoreAt;

   private SkillKeeper() {
   }

   public static String get(String key) {
      int p = key.charAt(key.length() - 1) - '0';
      return Values.ids(key.startsWith("skilllock") ? locks[p] : key.startsWith("bossskill") ? bossSkills[p] : autos[p]);
   }

   public static String set(String key, String value) {
      int p = key.charAt(key.length() - 1) - '0';
      if (key.startsWith("skilllock")) {
         locks[p] = Values.parseIds(value);
      } else if (key.startsWith("bossskill")) {
         bossSkills[p] = Values.parseIds(value);
      } else {
         autos[p] = Values.parseIds(value);
      }

      return "ok";
   }

   public static void tick() {
      Char me = Char.myCharz();
      int g = me.cgender >= 0 && me.cgender < 3 ? me.cgender : 0;
      short[] lock = new short[locks[g].length];
      for (int i = 0; i < lock.length; i++) lock[i] = (short)locks[g][i];
      GameScr.lockedSkills = lock;

      long now = System.currentTimeMillis();
      bossSkill(me, g, now);
      if (restore != null && now >= restoreAt) {
         if (me.myskill != restore) GameScr.gI().selectSkill(restore, true);
         restore = null;
      }

      if (autos[g].length == 0 || now < nextAt || TaiptMod.isMeDead() || TileMap.mapID == me.cgender + 21
         || GameScr.gI().isCharging() || !CombatCore.slotFree(now) || !CombatCore.floorOpen(Clock.now())) {
         return; // while an owner attacks, only in the slot after its attack (CombatCore.slotFree); never within the
                 // 500 ms floor of the last attack packet: Trị thương and an attack skill send one (E3)
      }

      for (int i = 0; i < autos[g].length; i++) {
         int id = autos[g][i];
         Skill s = AutoSkillExecutor.getSkillByTemplateId(id);
         if (s == null || !ready(s, now) || !AutoSkillExecutor.hasEnoughMana(s) || !wanted(me, id)) {
            continue;
         }

         Skill before = me.myskill;
         if (id == HEAL) {
            nro.net.Service.gI().selectSkill(HEAL);
            AutoHealNamek.healChar(me);
            if (before != null) nro.net.Service.gI().selectSkill(before.template.id);
         } else {
            CombatCore.useOwn(s);
            // Tàn sát and the event hunter select their own skill again at their next step (one 34 when needed)
            if (before != null && before != s && !Body.holds("farm") && !Body.holds("evhunt")) {
               restore = before;
               restoreAt = now + RESTORE_MS;
            }
         }

         triedAt.put(new Integer(id), new Long(now));
         nextAt = now + GAP_MS;
         used++;
         last = id + " (" + used + " lần)";
         return;
      }
   }

   /** Whether "Boss cần auto đánh" has a skill list for this character's planet (bossskill): then it picks the skill. */
   public static boolean hasBossList(Char me) {
      int g = me.cgender >= 0 && me.cgender < 3 ? me.cgender : 0;
      return bossSkills[g].length > 0;
   }

   /**
    * Auto boss attacks with the selected skill (BossAttack.tick): one skill of the list for the fight (E5, combat audit
    * bug 11: the first ready one every frame made a select - attack - select loop). The selected skill stays while it
    * is on the list and affordable; else the list's first affordable skill, a ready one first.
    */
   private static void bossSkill(Char me, int g, long now) {
      if (bossSkills[g].length == 0 || !BossAttack.enabled || me.charFocus == null
         || !nro.mod.auto.BossInfo.isBossChar(me.charFocus) || TaiptMod.isMeDead()) {
         return;
      }

      Skill[] list = new Skill[bossSkills[g].length];
      boolean[] ready = new boolean[list.length];
      boolean[] mana = new boolean[list.length];
      for (int i = 0; i < list.length; i++) {
         Skill s = AutoSkillExecutor.getSkillByTemplateId(bossSkills[g][i]);
         list[i] = s;
         ready[i] = s != null && (s.lastTimeUseThisSkill == 0L || AutoSkillExecutor.getCooldownRemaining(s) <= 0);
         mana[i] = s != null && AutoSkillExecutor.hasEnoughMana(s);
      }

      Skill s = fightSkill(list, ready, mana, me.myskill);
      if (s != null) {
         CombatCore.select(Body.AKB, s, now); // one 34 when it changes (E5)
      }
   }

   /**
    * The boss skill to fight with, pure: the selected one while listed and affordable; else the first affordable
    * listed skill that is ready, else the first affordable one; null when none.
    */
   static Skill fightSkill(Skill[] list, boolean[] ready, boolean[] mana, Skill selected) {
      Skill first = null;
      for (int i = 0; i < list.length; i++) {
         if (list[i] == null || !mana[i]) {
            continue;
         }

         if (list[i] == selected) {
            return selected;
         }

         if (first == null) {
            first = list[i];
         }
      }

      for (int i = 0; i < list.length; i++) {
         if (list[i] != null && mana[i] && ready[i]) {
            return list[i];
         }
      }

      return first;
   }

   public static void report(Hashtable h) {
      if (last.length() > 0) h.put("buff.autoskill", last);
   }

   private static boolean ready(Skill s, long now) {
      Long t = (Long)triedAt.get(new Integer(s.template.id));
      if (t != null && now - t.longValue() < Math.max(RETRY_MS, (long)s.coolDown)) {
         return false;
      }

      return s.lastTimeUseThisSkill == 0L || AutoSkillExecutor.getCooldownRemaining(s) <= 0;
   }

   private static boolean wanted(Char me, int id) {
      if (id == TTNL) {
         return me.cHP * 2L <= me.cHPFull || me.cMP * 2L <= me.cMPFull;
      }

      if (id == HEAL) {
         return me.cHP * 10L < me.cHPFull * 7L;
      }

      return true;
   }
}
