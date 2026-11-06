package nro.hook.combat;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import nro.model.Char;
import nro.model.Skill;
import nro.model.SkillTemplate;
import nro.screen.GameScr;

/**
 * One skill list and one set of choosing rules for every card (audit 2026-11-07 R1). DoD: the skills a player lists
 * in Skill auto luyện tập, Skill được chọn, Skill săn boss or Đánh quái khi đệ gọi are the ones used, in order; a
 * frozen skill (Đóng băng skill) and the charge, heal, self-destruct and bind skills are never an automatic attack.
 */
public class SkillPickTest {
   private Char me;

   @Before
   public void setUp() {
      SkillBook.reset();
      me = new Char();
      me.cMP = 1000L;
      me.cMPFull = 1000L;
      GameScr.keySkill = new Skill[0];
      GameScr.lockedSkills = new short[0];
   }

   @After
   public void tearDown() {
      SkillBook.reset();
      GameScr.lockedSkills = new short[0];
   }

   private Skill learn(int id, int type, int coolDown, int manaUse) {
      Skill s = new Skill();
      s.template = new SkillTemplate();
      s.template.id = (byte)id;
      s.template.type = type;
      s.coolDown = coolDown;
      s.manaUse = manaUse;
      me.vSkillFight.addElement(s);
      return s;
   }

   private static SkillPick.Ready readyIf(final Skill yes) {
      return new SkillPick.Ready() {
         public boolean ready(Skill s, long now) {
            return s == yes;
         }
      };
   }

   @Test
   public void eachKeyIsAFamilyAndAPlanet() {
      assertEquals(SkillBook.FARM, SkillBook.family("farmskill2"));
      assertEquals(SkillBook.AUTO, SkillBook.family("autoskill0"));
      assertEquals(SkillBook.LOCK, SkillBook.family("skilllock1"));
      assertEquals(SkillBook.BOSS, SkillBook.family("bossskill2"));
      assertEquals(SkillBook.PETCALL, SkillBook.family("petcallskill0"));
      assertEquals(-1, SkillBook.family("farmskill3"));
      assertEquals(-1, SkillBook.family("farm"));
   }

   @Test
   public void aListComesBackAsSetAndNamekFarmsWithLienHoanByDefault() {
      assertEquals("17", SkillBook.get("farmskill1"));
      assertEquals("", SkillBook.get("autoskill2"));
      SkillBook.set("autoskill2", "4, 21");
      assertEquals("4,21", SkillBook.get("autoskill2"));
      assertEquals(2, SkillBook.of(SkillBook.AUTO, 2).length);
      assertEquals(0, SkillBook.of(SkillBook.AUTO, 7).length); // an unknown planet reads planet 0
   }

   @Test
   public void kiCostIsAllAShareOrANumber() {
      assertEquals(1L, SkillPick.manaCost(2, 50, 1000L));
      assertEquals(500L, SkillPick.manaCost(1, 50, 1000L));
      assertEquals(50L, SkillPick.manaCost(0, 50, 1000L));
   }

   @Test
   public void neverAnAutomaticAttackWithHealChargeSelfDestructOrBind() {
      assertTrue(SkillPick.plainAttack(1, false, 4));
      assertFalse("type 3", SkillPick.plainAttack(3, false, 21));
      assertFalse("used alone", SkillPick.plainAttack(1, true, 4));
      int[] never = {7, 10, 11, 14, 23};
      for (int i = 0; i < never.length; i++) assertFalse(String.valueOf(never[i]), SkillPick.plainAttack(1, false, never[i]));
   }

   @Test
   public void theFirstListedReadySkillWinsElseTheSelectedOneWaits() {
      Skill galick = learn(4, 1, 500, 10);
      Skill antomic = learn(5, 1, 1000, 10);
      int[] list = {4, 5};
      assertSame(galick, SkillPick.firstReady(me, list, readyIf(galick), 0L, true));
      assertSame("the first ready one, in list order", antomic, SkillPick.firstReady(me, list, readyIf(antomic), 0L, true));
      me.myskill = antomic;
      assertSame("none ready: the selected listed one waits", antomic, SkillPick.firstReady(me, list, readyIf(null), 0L, true));
      me.myskill = null;
      assertSame("none ready, none selected: the first listed", galick, SkillPick.firstReady(me, list, readyIf(null), 0L, true));
   }

   @Test
   public void aListedBuffWaitsOnlyWhenNotAttackOnly() {
      Skill whistle = learn(21, 3, 30000, 10);
      int[] list = {21};
      assertNull(SkillPick.firstReady(me, list, readyIf(null), 0L, true));
      assertSame(whistle, SkillPick.firstReady(me, list, readyIf(null), 0L, false));
      assertSame("ready: even a buff when listed", whistle, SkillPick.firstReady(me, list, readyIf(whistle), 0L, true));
   }

   @Test
   public void unlearnedOrUnaffordableListedSkillsAreSkipped() {
      learn(4, 1, 500, 2000); // costs more KI than we have
      assertNull(SkillPick.firstReady(me, new int[] {4, 99}, readyIf(null), 0L, true));
   }

   @Test
   public void fastestAndCheapestAmongPlainAttacks() {
      Skill slow = learn(4, 1, 1000, 10);
      Skill fast = learn(5, 1, 400, 30);
      learn(23, 1, 100, 1); // Trói: never
      learn(21, 3, 100, 1); // a buff: never
      assertSame(fast, SkillPick.fastest(me));
      GameScr.keySkill = new Skill[] {slow, fast, null};
      assertSame(slow, SkillPick.cheapest(me));
   }

   @Test
   public void aFrozenSkillIsLocked() {
      GameScr.lockedSkills = new short[] {13};
      assertTrue(SkillPick.locked(13));
      assertFalse(SkillPick.locked(4));
   }
}
