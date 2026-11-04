package nro.hook.control;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import nro.hook.supply.TdltKeeperAccess;

import org.junit.Test;

/** docs/design/control-manager.md 2.4: every key of a new desired version is set, unchanged ones too. */
public class ModApplierTest {
   @Test
   public void reapplyingTheSameValuesStillStartsTheTriesOver() {
      TdltKeeperAccess.setMisses(3);
      assertEquals("tdlt=ok", ModApplier.apply(new String[] {"tdlt", "1"}));
      assertEquals(0, TdltKeeperAccess.misses());
      TdltKeeperAccess.setMisses(3);
      ModApplier.apply(new String[] {"tdlt", "1"}); // same value, next version: the tries start over again
      assertEquals(0, TdltKeeperAccess.misses());
      ModApplier.apply(new String[] {"tdlt", "0"});
   }

   @Test
   public void resultsKeepTheKeyOrderAndReportUnknownKeys() {
      String r = ModApplier.apply(new String[] {"tdlt", "0", "nosuchkey", "1"});
      assertEquals("tdlt=ok;nosuchkey=err:unknown key", r);
   }

   @Test
   public void stopKeysAreHookKeysWithAnOffValue() {
      for (int i = 0; i < StopSwitch.KEYS.length; i++) {
         String k = StopSwitch.KEYS[i];
         assertTrue(k + " is a ModControl key", ModControl.known(k));
         assertEquals(k.equals("itemusems") ? "" : "0", StopSwitch.off(k));
      }
   }
}
