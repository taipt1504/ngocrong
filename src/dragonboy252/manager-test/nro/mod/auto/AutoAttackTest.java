package nro.mod.auto;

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

import nro.hook.farm.EventHunter;
import nro.hook.farm.FarmEngine;
import org.junit.Test;

/** akb (FEATURES.md X2, P0.3): Tàn sát's gate, stands back, one jump, bosses by id. Gradle runs tests from src/dragonboy252. */
public class AutoAttackTest {
   @Test
   public void noAttackSoonerThanTheFarmGate() {
      long cd = 300L; // shorter than the 500 ms floor
      long t = 100000L;
      assertTrue(FarmEngine.attackDue(t, 0L, cd, 0L)); // nothing sent yet
      assertFalse(FarmEngine.attackDue(t + 329, t, cd, t)); // cooldown + 30 ms not over
      assertFalse(FarmEngine.attackDue(t + 499, t, cd, t)); // the 500 ms floor
      assertTrue(FarmEngine.attackDue(t + 500, t, cd, t));
      cd = 1000L;
      assertFalse(FarmEngine.attackDue(t + 1029, t, cd, t));
      assertTrue(FarmEngine.attackDue(t + 1030, t, cd, t));
      // the stock fire stamped the skill later than our last packet: its cooldown counts from the stamp
      assertFalse(FarmEngine.attackDue(t + 1100, t + 200, cd, t));
   }

   @Test
   public void standsAsideWhileTànSátOrTheEventHunterRuns() throws Exception {
      assertFalse(AutoAttack.standsAside());
      setEnabled(FarmEngine.class, true);
      try {
         assertTrue(AutoAttack.standsAside());
      } finally {
         setEnabled(FarmEngine.class, false);
      }

      setEnabled(EventHunter.class, true);
      try {
         assertTrue(AutoAttack.standsAside());
      } finally {
         setEnabled(EventHunter.class, false);
      }

      assertFalse(AutoAttack.standsAside());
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
   public void noTeleportOfItsOwnAndOneTargetPerPacket() throws IOException {
      String src = read("java/nro/mod/auto/AutoAttack.java");
      assertFalse("TaiptMod.teleportTo (3 charMove)", Pattern.compile("teleportTo\\s*\\(").matcher(src).find());
      assertFalse("charMove of its own", src.contains("charMove()"));
      assertEquals("one attack packet send", 1, count(src, "sendPlayerAttack("));
      assertEquals("one jump per slot", 1, count(src, "FarmEngine.teleportToward("));
      assertTrue(src.contains("FarmEngine.attackDue("));
      assertEquals("v.addElement(c): one char", 1, count(src, "addElement("));
      // the jump: one charMove
      String farm = read("manager/nro/hook/farm/FarmEngine.java");
      int from = farm.indexOf("static void teleportTo(Char me");
      String body = farm.substring(from, farm.indexOf("\n   }\n", from));
      assertEquals(1, count(body, "Service.gI().charMove()"));
   }

   private static void setEnabled(Class<?> c, boolean on) throws Exception {
      Field f = c.getDeclaredField("enabled");
      f.setAccessible(true);
      f.setBoolean(null, on);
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
