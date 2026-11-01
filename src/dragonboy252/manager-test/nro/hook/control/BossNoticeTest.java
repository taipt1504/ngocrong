package nro.hook.control;

import static org.junit.Assert.assertEquals;

import nro.mod.TaiptMod;
import nro.mod.auto.BossNotify;
import org.junit.Test;

/** Thông báo boss (view1, FEATURES.md 2.8): one enum, 0 off, 1 every boss, 2 only the bosses of "Boss cần auto đánh". */
public class BossNoticeTest {
   @Test
   public void theEnumMapsToTheModsSwitchAndFilterAndBack() {
      for (int v = 0; v <= 2; v++) {
         assertEquals(v, ModFlags.bossNotice(v > 0, ModFlags.filterMode(v)));
      }

      assertEquals(1, ModFlags.filterMode(1)); // the mod's 1 = every boss
      assertEquals(0, ModFlags.filterMode(2)); // the mod's 0 = only listed
   }

   @Test
   public void onlyListedBossesAreKeptUnderTwo() {
      TaiptMod.bossNames = "broly";
      BossNotify.listBoss.removeAllElements();
      TaiptMod.filterBossNoticeMode = ModFlags.filterMode(2);
      BossNotify.onServerChat("BOSS Cooler vừa xuất hiện tại Thành phố Vegeta");
      BossNotify.onServerChat("BOSS Broly vừa xuất hiện tại Đảo Kamê");
      assertEquals(1, BossNotify.listBoss.size());
      TaiptMod.filterBossNoticeMode = ModFlags.filterMode(1);
      BossNotify.onServerChat("BOSS Cooler vừa xuất hiện tại Thành phố Vegeta");
      assertEquals(2, BossNotify.listBoss.size());
      BossNotify.listBoss.removeAllElements();
   }

   @Test
   public void anOlderManagersBossnoticeIsTakenButNotReported() {
      assertEquals(true, ModControl.known("bossnotice"));
      for (int i = 0; i < ModControl.KEYS.length; i++) {
         assertEquals(false, ModControl.KEYS[i].equals("bossnotice"));
      }
   }
}
