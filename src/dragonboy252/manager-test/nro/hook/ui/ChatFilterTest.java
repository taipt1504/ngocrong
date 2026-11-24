package nro.hook.ui;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** MOD DP 250's chat filter: advertised sites and "#" tagged auto chat are hidden. */
public class ChatFilterTest {
   @Test
   public void hidesAdsAndTaggedLines() {
      assertTrue(ChatFilter.hidden("Mua vang tai VANGNICK . com"));
      assertTrue(ChatFilter.hidden("vào modnro.pro nhé"));
      assertTrue(ChatFilter.hidden("#12dp Dũng Đẹp Trai"));
      assertTrue(ChatFilter.hidden(" #3 hello"));
      assertFalse(ChatFilter.hidden("Sao sư phụ không đánh đi?"));
      assertFalse(ChatFilter.hidden(null));
   }
}
