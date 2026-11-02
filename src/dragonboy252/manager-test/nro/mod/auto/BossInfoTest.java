package nro.mod.auto;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** bossnames as akb, the boss notices, Đi săn boss and Né boss lạ read it (BossInfo.isWatchedBoss). */
public class BossInfoTest {
   @Test
   public void onlyANonEmptyEntryMatchesAnyCaseAndPartOfTheName() {
      assertTrue(BossInfo.isWatchedBoss("Broly", "broly"));
      assertTrue(BossInfo.isWatchedBoss("Super Broly", "Cooler; BROLY"));
      assertTrue(BossInfo.isWatchedBoss("Thỏ Đại Ca", "thỏ đại ca;fide"));
      assertTrue("part of the name", BossInfo.isWatchedBoss("Fide đại ca 1", "fide"));
      assertFalse(BossInfo.isWatchedBoss("Cooler", "fide;broly"));
      assertFalse("the empty entry after \";\" matches nothing", BossInfo.isWatchedBoss("Cooler", "Broly;"));
      assertFalse(BossInfo.isWatchedBoss("Cooler", ";Broly"));
      assertFalse(BossInfo.isWatchedBoss("Cooler", "a;;b"));
      assertFalse(BossInfo.isWatchedBoss("Cooler", " "));
      assertFalse("an empty list lists no boss", BossInfo.isWatchedBoss("Thỏ đại ca", ""));
      assertFalse(BossInfo.isWatchedBoss("Thỏ đại ca", ";;"));
      assertFalse(BossInfo.isWatchedBoss(null, "Broly"));
      assertFalse(BossInfo.isWatchedBoss("Broly", null));
   }
}
