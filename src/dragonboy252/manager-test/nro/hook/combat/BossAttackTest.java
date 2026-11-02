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

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }
}
