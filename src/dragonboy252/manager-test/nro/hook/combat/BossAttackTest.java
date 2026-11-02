package nro.hook.combat;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import nro.hook.core.Body;
import nro.hook.farm.EventHunter;
import nro.hook.farm.FarmEngine;
import nro.mod.auto.BossInfo;
import org.junit.Test;

/**
 * akb on CombatCore (FEATURES.md X2, P1.3): above Tàn sát while it has a boss, below the event hunter, bosses by id,
 * one jump and the core's packet. Gradle runs tests from src/dragonboy252.
 */
public class BossAttackTest {
   @Test
   public void standsAsideForTheEventHunterOnlyAndItsFocusForTànSát() throws Exception {
      assertFalse(BossAttack.standsAside());
      setEnabled(FarmEngine.class, true);
      try {
         assertFalse("akb is above Tàn sát now", BossAttack.standsAside());
         assertTrue("Tàn sát's focus while akb has no boss", BossAttack.focusStandsAside());
      } finally {
         setEnabled(FarmEngine.class, false);
      }

      setEnabled(EventHunter.class, true);
      try {
         assertTrue(BossAttack.standsAside());
         assertTrue(BossAttack.focusStandsAside());
      } finally {
         setEnabled(EventHunter.class, false);
      }

      assertFalse(BossAttack.standsAside());
      assertFalse(BossAttack.focusStandsAside());
   }

   @Test
   public void itsLevelIsBetweenTheEventHunterAndTànSát() {
      assertTrue(Body.AKB > Body.FARM);
      assertTrue(Body.AKB < Body.EVENT);
      assertTrue(Body.AKB > Body.AK);
   }

   @Test
   public void noClaimWhileOff() {
      BossAttack.enabled = false;
      BossAttack.boss(); // the class is loaded: its claim is registered
      assertFalse(Body.busyAt(Body.AKB));
      assertFalse(Body.attackOwnerAbove(Body.FARM));
   }

   @Test
   public void bossesAreNegativeIdsThatAreNotPets() {
      assertTrue(BossInfo.isBoss("Zombie 160", -1000000433, false, false));
      assertTrue(BossInfo.isBoss("số 4", -1000002673, false, false)); // lower case name, still a boss
      assertFalse(BossInfo.isBoss("Goku", 12345, false, false)); // a player with a capital letter
      assertFalse(BossInfo.isBoss("$Đệ tử", -12345, false, false)); // a pet not painted yet
      assertFalse(BossInfo.isBoss("Đệ tử", -12345, true, false));
      assertFalse(BossInfo.isBoss("#Mini", -12345, false, false));
      assertFalse(BossInfo.isBoss("Bọ", -12345, false, true));
      assertFalse(BossInfo.isBoss("", -1, false, false));
      assertFalse(BossInfo.isBoss(null, -1, false, false));
   }

   @Test
   public void oneJumpPerSlotAndTheCoresPacket() throws IOException {
      String src = read("manager/nro/hook/combat/BossAttack.java");
      assertFalse("TaiptMod.teleportTo (3 charMove)", Pattern.compile("teleportTo\\s*\\(").matcher(src).find());
      assertFalse("charMove of its own", src.contains("charMove()"));
      assertFalse("a packet of its own", src.contains("sendPlayerAttack("));
      assertEquals("one jump per slot", 1, count(src, "FarmEngine.teleportToward("));
      assertEquals(1, count(src, "CombatCore.hitChar("));
      String quick = body(src, "private static void quickHit(");
      int reset = quick.indexOf("me.statusMe == FarmEngine.ST_RESET");
      assertTrue("the pull-back is checked before any jump", reset >= 0 && reset < quick.indexOf("teleportToward("));
      assertTrue(quick.indexOf("CombatCore.ready(") < quick.indexOf("teleportToward("));
      assertTrue(quick.contains("now - resetAt < RESET_BACKOFF_MS"));
      assertTrue(quick.contains("resets >= RESET_GIVE_UP"));
   }

   private static void setEnabled(Class<?> c, boolean on) throws Exception {
      Field f = c.getDeclaredField("enabled");
      f.setAccessible(true);
      f.setBoolean(null, on);
   }

   private static String body(String src, String signature) {
      int from = src.indexOf(signature);
      assertTrue(signature, from >= 0);
      return src.substring(from, src.indexOf("\n   }\n", from));
   }

   private static int count(String s, String what) {
      Matcher m = Pattern.compile(Pattern.quote(what)).matcher(s);
      int n = 0;
      while (m.find()) n++;
      return n;
   }

   /**
    * ks2: in a hidden slot with akb alone the skill bar paints once a second, and only that paint clears
    * paintCanNotUseSkill; the gate alone decides. The final skill is not chosen over a bossskill list (bug 11 loop).
    */
   @Test
   public void ks2FiresAtTheGateWhateverThePaintAndLeavesTheBossListAlone() throws IOException {
      String src = read("manager/nro/hook/combat/BossAttack.java");
      assertTrue(src.contains("|| s.paintCanNotUseSkill && !CombatCore.has(\"ks2\")) {"));
      int fin = src.indexOf("KillShot.finalWindow(");
      String block = src.substring(fin, src.indexOf("if (CombatCore.quick()) {\n         quickHit", fin));
      assertTrue(block.contains("if (!SkillKeeper.hasBossList(me)) {"));
      assertTrue("once per boss", block.contains("finalSeen = true;"));
   }

   /**
    * A hidden slot running akb alone paints at Tàn sát's rate while akb holds a boss: the 1 s paint held its stock fire
    * back through paintCanNotUseSkill by up to 1 s.
    */
   @Test
   public void aHiddenSlotPaintsFastWhileAkbHoldsABoss() throws IOException {
      BossAttack.enabled = false;
      assertFalse("no boss, no claim: the slow paint", BossAttack.holdingTarget());
      String hook = read("manager/nro/ManagerHook.java");
      int from = hook.indexOf("public static boolean shouldPaint() {");
      String body = hook.substring(from, hook.indexOf("\n   }\n", from));
      assertTrue(body.contains("FarmEngine.running() || nro.hook.farm.EventHunter.running() || nro.hook.combat.BossAttack.holdingTarget() ? 100L : 1000L"));
      String src = read("manager/nro/hook/combat/BossAttack.java");
      assertTrue(src.contains("return target != null && Body.holds(\"akb\");"));
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }

   @Test
   public void akbStandsAsideWhileATripOrHomeHealHoldsTheBody() {
      assertFalse(CombatCore.tripHolds(Body.AKB));
      assertTrue(Body.claim("t-goto", Body.TRIP));
      try {
         assertTrue("a trip holds the body over akb", CombatCore.tripHolds(Body.AKB));
         assertTrue(CombatCore.tripHolds(Body.FARM));
         assertTrue(CombatCore.tripHolds(Body.EVENT));
      } finally {
         Body.release("t-goto");
      }

      assertTrue(Body.claim("event", Body.TRIP));
      try {
         assertFalse("the event hunter's own travel", CombatCore.tripHolds(Body.EVENT));
         assertTrue(CombatCore.tripHolds(Body.AKB));
      } finally {
         Body.release("event");
      }

      assertTrue(Body.claim("t-home", Body.HOME));
      try {
         assertTrue(CombatCore.tripHolds(Body.AKB));
         assertTrue(CombatCore.tripHolds(Body.EVENT));
      } finally {
         Body.release("t-home");
      }

      assertFalse(CombatCore.tripHolds(Body.AKB));
   }

   @Test
   public void akbRunsEveryFrameAndKeepsItsBoss() throws IOException {
      String mod = read("manager/nro/hook/control/ModControl.java");
      int paced = mod.indexOf("if (modPace.due(now)) {");
      int tick = mod.indexOf("BossAttack.tick();");
      int paceEnd = mod.indexOf("\n      }\n", paced);
      assertTrue(paced > 0 && tick > 0);
      assertTrue("BossAttack.tick is outside the 100 ms pace", tick > paceEnd);
      String akb = read("manager/nro/hook/combat/BossAttack.java");
      assertTrue(akb.contains("chars.contains(target) && attackable(me, target, now)"));
   }

   @Test
   public void oneBossSkillForTheFight() {
      nro.model.Skill a = new nro.model.Skill();
      nro.model.Skill b = new nro.model.Skill();
      nro.model.Skill[] list = {a, b};
      boolean[] mana = {true, true};
      // a is on cooldown, b is ready: a selected stays (no select - attack - select loop)
      assertTrue(a == SkillKeeper.fightSkill(list, new boolean[] {false, true}, mana, a));
      assertTrue(b == SkillKeeper.fightSkill(list, new boolean[] {true, true}, mana, b));
      // nothing of the list selected: the first ready one, else the first affordable one
      assertTrue(b == SkillKeeper.fightSkill(list, new boolean[] {false, true}, mana, null));
      assertTrue(a == SkillKeeper.fightSkill(list, new boolean[] {false, false}, mana, null));
      // the selected one without KI: another
      assertTrue(b == SkillKeeper.fightSkill(list, new boolean[] {true, true}, new boolean[] {false, true}, a));
      assertTrue(null == SkillKeeper.fightSkill(list, new boolean[] {true, true}, new boolean[] {false, false}, a));
   }
}
