package nro.hook.combat;

import nro.model.Char;
import nro.model.Skill;
import nro.screen.GameScr;

/**
 * The skill choosers of every mod feature on the same rules (audit 2026-11-07 R1): which skill a template id is,
 * what it costs, whether it is a plain attack, whether the player froze it, and the strategies (the first listed
 * that is ready, the fastest, the cheapest). Each feature keeps only its own strategy and its own "ready" (Tàn sát
 * blocks a cast that the server refused, Skill được chọn waits after a try). Game thread only.
 */
public final class SkillPick {
   /** Whether a skill may be fired now; the features' own cooldown rules. */
   public interface Ready {
      boolean ready(Skill s, long now);
   }

   /** Template ids no automatic attack uses: Trị thương (7), the charged ones (10, 11), Tự phát nổ (14), Trói (23). */
   static final int[] NEVER_ATTACK = {7, 10, 11, 14, 23};

   private SkillPick() {
   }

   /** KI one use of the skill takes: all of it (type 2, kept at 1), a share of the max (type 1) or a number. Pure. */
   public static long manaCost(int manaUseType, int manaUse, long mpFull) {
      if (manaUseType == 2) return 1L;
      if (manaUseType == 1) return manaUse * mpFull / 100L;
      return manaUse;
   }

   public static long manaCost(Char me, Skill s) {
      return manaCost(s.template.manaUseType, s.manaUse, me.cMPFull);
   }

   public static boolean affordable(Char me, Skill s) {
      return me.cMP >= manaCost(me, s);
   }

   /** A plain attack (type 1, not used alone) that an automatic attack may fire. Pure. */
   public static boolean plainAttack(int type, boolean useAlone, int templateId) {
      if (type != 1 || useAlone) return false;
      for (int i = 0; i < NEVER_ATTACK.length; i++) {
         if (NEVER_ATTACK[i] == templateId) return false;
      }

      return true;
   }

   public static boolean plainAttack(Skill s) {
      return s != null && s.template != null && plainAttack(s.template.type, s.template.isUseAlone(), s.template.id);
   }

   /** Đóng băng skill: the player froze this template id (GameScr.lockedSkills). */
   public static boolean locked(int templateId) {
      short[] l = GameScr.lockedSkills;
      for (int i = 0; l != null && i < l.length; i++) {
         if (l[i] == templateId) return true;
      }

      return false;
   }

   /** Our skill of this template id: the combat skills, then every learned one, then the shortcut bar; null none. */
   public static Skill find(Char me, int templateId) {
      Skill s = find(me.vSkillFight, templateId);
      if (s == null) s = find(me.vSkill, templateId);
      for (int i = 0; s == null && GameScr.keySkill != null && i < GameScr.keySkill.length; i++) {
         Skill k = GameScr.keySkill[i];
         if (k != null && k.template != null && k.template.id == templateId) s = k;
      }

      return s;
   }

   private static Skill find(java.util.Vector v, int templateId) {
      for (int i = 0; v != null && i < v.size(); i++) {
         Skill s = (Skill)v.elementAt(i);
         if (s != null && s.template != null && s.template.id == templateId) return s;
      }

      return null;
   }

   /**
    * A list's choice: the first listed skill that is ready; while none is, the first listed one we can afford
    * (preferring the selected one when it is listed, so the stock fire keeps waiting on it); null when nothing listed
    * is learned or affordable. attackOnly: the waiting choice must be a plain attack.
    */
   public static Skill firstReady(Char me, int[] ids, Ready ready, long now, boolean attackOnly) {
      Skill wait = null;
      for (int i = 0; i < ids.length; i++) {
         Skill s = find(me, ids[i]);
         if (s == null) continue;
         if (ready.ready(s, now)) return s;
         if (affordable(me, s) && (!attackOnly || s.template.type == 1) && (wait == null || s == me.myskill)) {
            wait = s;
         }
      }

      return wait;
   }

   /** Among the learned combat skills: the plain attack we can afford with the shortest cooldown; null none. */
   public static Skill fastest(Char me) {
      Skill best = null;
      for (int i = 0; me.vSkillFight != null && i < me.vSkillFight.size(); i++) {
         Skill s = (Skill)me.vSkillFight.elementAt(i);
         if (plainAttack(s) && affordable(me, s) && (best == null || s.coolDown < best.coolDown)) best = s;
      }

      return best;
   }

   /** On the shortcut bar: the plain attack with the lowest KI cost; null none. */
   public static Skill cheapest(Char me) {
      Skill best = null;
      for (int i = 0; GameScr.keySkill != null && i < GameScr.keySkill.length; i++) {
         Skill s = GameScr.keySkill[i];
         if (plainAttack(s) && (best == null || manaCost(me, s) < manaCost(me, best))) best = s;
      }

      return best;
   }
}
