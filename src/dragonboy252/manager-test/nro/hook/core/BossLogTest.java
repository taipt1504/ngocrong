package nro.hook.core;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

/** The server's boss notices as MOD DP 250 reads them: appeared (VI, EN) and killed. */
public class BossLogTest {
   @Test
   public void readsAppearedAndKilled() {
      assertArrayEquals(new String[] {"a", "Black Goku", "Rừng nấm", ""},
         BossLog.parse("BOSS Black Goku vừa xuất hiện tại Rừng nấm"));
      assertArrayEquals(new String[] {"a", "Cooler", "Nappa", ""}, BossLog.parse("!BOSS Cooler appear at Nappa"));
      assertArrayEquals(new String[] {"k", "Black Goku", "", "Ab12"},
         BossLog.parse("Ab12: Đã tiêu diệt được Black Goku mọi người đều ngưỡng mộ."));
      assertNull(BossLog.parse("Chào mừng bạn"));
   }
}
