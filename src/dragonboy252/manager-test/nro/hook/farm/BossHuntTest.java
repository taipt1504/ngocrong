package nro.hook.farm;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Đi săn boss được thông báo (bosshunt, FEATURES.md 2.4, P2.1): reading the 93 notice and choosing its map. */
public class BossHuntTest {
   @Test
   public void theNoticeGivesTheBossAndTheMap() {
      assertArrayEquals(new String[] {"Broly", "Đảo Kamê"}, BossHunt.parse("BOSS Broly vừa xuất hiện tại Đảo Kamê"));
      assertArrayEquals(new String[] {"Cooler", "Thành phố Vegeta"}, BossHunt.parse("Boss Cooler vừa xuất hiện tại Thành phố Vegeta"));
      assertArrayEquals(new String[] {"Số 4", "Thung lũng Nappa"}, BossHunt.parse("!BOSS  Số 4  vừa xuất hiện tại  Thung lũng Nappa."));
      assertArrayEquals(new String[] {"Fide", "Núi khỉ đỏ"}, BossHunt.parse("boss Fide vừa xuất hiện tại Núi khỉ đỏ khu vực 3"));
      assertArrayEquals(new String[] {"Fide", "Núi khỉ đỏ"}, BossHunt.parse("BOSS Fide vừa xuất hiện tại Núi khỉ đỏ khu 3!"));
   }

   @Test
   public void otherTextIsNoNotice() {
      assertNull(BossHunt.parse("Chúc mừng bạn nhận được 10 ngọc"));
      assertNull(BossHunt.parse("BOSS Broly vừa bị tiêu diệt"));
      assertNull(BossHunt.parse("BOSS  vừa xuất hiện tại Đảo Kamê"));
      assertNull(BossHunt.parse(null));
   }

   @Test
   public void theKillNoticeEndsTheHunt() {
      assertTrue(BossHunt.killed("BOSS Broly vừa bị tiêu diệt", "Broly"));
      assertTrue(BossHunt.killed("!Boss broly đã bị tiêu diệt bởi người chơi", "Broly"));
      assertFalse(BossHunt.killed("BOSS Cooler vừa bị tiêu diệt", "Broly"));
      assertFalse(BossHunt.killed("BOSS Broly vừa xuất hiện tại Đảo Kamê", "Broly"));
      assertFalse(BossHunt.killed("BOSS Broly vừa bị tiêu diệt", ""));
   }

   @Test
   public void theMapIsTheExactNameElseTheLongestNameInTheText() {
      String[] maps = {"Làng Aru", "Đồi hoa cúc", "Thung lũng tre", "Rừng nấm", "Đảo Kamê", "Đảo", "Làng"};
      assertEquals(4, BossHunt.mapFor("Đảo Kamê", maps));
      assertEquals(4, BossHunt.mapFor("đảo kamê ", maps));
      assertEquals(0, BossHunt.mapFor("Làng Aru (Trái Đất)", maps)); // the longest name it holds, not "Làng"
      assertEquals(-1, BossHunt.mapFor("Hành tinh Kaio", maps));
      assertEquals(-1, BossHunt.mapFor("Đả", maps)); // too short to guess
      assertEquals(-1, BossHunt.mapFor("Đảo Kamê", null));
   }

   @Test
   public void onlyANonEmptyEntryOfTheListMatchesAnyCase() {
      assertTrue(BossHunt.watched("Broly", "broly"));
      assertTrue(BossHunt.watched("Super Broly", "Cooler; BROLY"));
      assertFalse(BossHunt.watched("Cooler", "Broly;")); // the empty entry after ";" matches nothing
      assertFalse(BossHunt.watched("Cooler", "a;;b"));
      assertFalse(BossHunt.watched("Cooler", " "));
      assertFalse(BossHunt.watched(null, "Broly"));
   }
}
