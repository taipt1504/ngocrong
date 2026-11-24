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
      "bossskill0", "bossskill1", "bossskill2", "namekbuff"};
   /** MOD DP 250's "Tự Buff Vào Bản Thân (Dành Cho Namếc)": Trị thương on ourselves every NAMEK_BUFF_MS, no HP check. */
   private static boolean namekBuff;
   static final long NAMEK_BUFF_MS = 5000L;
   private static long namekBuffAt;
   private static final int TTNL = 8;
   private static final int HEAL = 7;
   private static final long GAP_MS = 1000L;
   private static final long RESTORE_MS = 1500L;
   /** A skill tried this recently is not tried again, whatever its cooldown says (the server may not have used it). */
   private static final long RETRY_MS = 3000L;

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
      return key.equals("namekbuff") ? nro.hook.core.Values.bool(namekBuff) : SkillBook.get(key);
   }

   public static String set(String key, String value) {
      if (key.equals("namekbuff")) {
         namekBuff = nro.hook.core.Values.on(value);
         return "ok";
      }

      return SkillBook.set(key, value);
   }

   /** Whether the Namek self buff is due: on, a Namek (gender 1), NAMEK_BUFF_MS since the last one. Pure. */
   static boolean namekBuffDue(boolean on, int gender, long now, long lastAt) {
      return on && gender == 1 && now - lastAt >= NAMEK_BUFF_MS;
   }

   public static void tick() {
      Char me = Char.myCharz();
      int[] locks = SkillBook.mine(SkillBook.LOCK);
      short[] lock = new short[locks.length];
      for (int i = 0; i < lock.length; i++) lock[i] = (short)locks[i];
      GameScr.lockedSkills = lock;

      long now = System.currentTimeMillis();
      bossSkill(me, now);
      int[] autos = SkillBook.mine(SkillBook.AUTO);
      if (restore != null && now >= restoreAt) {
         if (me.myskill != restore) GameScr.gI().selectSkill(restore, true);
         restore = null;
      }

      if (namekBuffDue(namekBuff, me.cgender, now, namekBuffAt) && !TaiptMod.isMeDead() && !GameScr.gI().isCharging()
         && CombatCore.slotFree(now) && CombatCore.floorOpen(Clock.now())) {
         Skill heal = SkillPick.find(me, HEAL);
         if (heal != null && ready(heal, now) && SkillPick.affordable(me, heal)) {
            Skill before = me.myskill;
            nro.net.Service.gI().selectSkill(HEAL);
            AutoHealNamek.healChar(me); // Trị thương on ourselves
            if (before != null) nro.net.Service.gI().selectSkill(before.template.id);
            namekBuffAt = now;
            System.out.println("[namekbuff] " + now + " Trị thương lên mình");
            return;
         }
      }

      if (autos.length == 0 || now < nextAt || TaiptMod.isMeDead() || TileMap.mapID == me.cgender + 21
         || GameScr.gI().isCharging() || !CombatCore.slotFree(now) || !CombatCore.floorOpen(Clock.now())) {
         return; // while an owner attacks, only in the slot after its attack (CombatCore.slotFree); never within the
                 // 500 ms floor of the last attack packet: Trị thương and an attack skill send one (E3)
      }

      for (int i = 0; i < autos.length; i++) {
         int id = autos[i];
         Skill s = SkillPick.find(me, id);
         if (s == null || !ready(s, now) || !SkillPick.affordable(me, s) || !wanted(me, id)) {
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
      return SkillBook.of(SkillBook.BOSS, me.cgender).length > 0;
   }

   /**
    * Auto boss attacks with the selected skill (BossAttack.tick): one skill of the list for the fight (E5, combat audit
    * bug 11: the first ready one every frame made a select - attack - select loop). The selected skill stays while it
    * is on the list and affordable; else the list's first affordable skill, a ready one first.
    */
   private static void bossSkill(Char me, long now) {
      int[] bossSkills = SkillBook.of(SkillBook.BOSS, me.cgender);
      if (bossSkills.length == 0 || !BossAttack.enabled || me.charFocus == null
         || !nro.mod.auto.BossInfo.isBossChar(me.charFocus) || TaiptMod.isMeDead()) {
         return;
      }

      Skill[] list = new Skill[bossSkills.length];
      boolean[] ready = new boolean[list.length];
      boolean[] mana = new boolean[list.length];
      for (int i = 0; i < list.length; i++) {
         Skill s = SkillPick.find(me, bossSkills[i]);
         list[i] = s;
         ready[i] = s != null && (s.lastTimeUseThisSkill == 0L || AutoSkillExecutor.getCooldownRemaining(s) <= 0);
         mana[i] = s != null && SkillPick.affordable(me, s);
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
      return wanted(id, me.cHP, me.cHPFull, me.cMP, me.cMPFull);
   }

   /** Skill được chọn: Tái tạo năng lượng at half HP or KI or less, Trị thương under 70 % HP, any other when ready. Pure. */
   static boolean wanted(int id, long hp, long hpFull, long mp, long mpFull) {
      if (id == TTNL) {
         return hp * 2L <= hpFull || mp * 2L <= mpFull;
      }

      if (id == HEAL) {
         return hp * 10L < hpFull * 7L;
      }

      return true;
   }
}
