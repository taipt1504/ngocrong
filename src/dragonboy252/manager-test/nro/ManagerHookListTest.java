package nro;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ManagerHookListTest {
   @Test
   public void theLoginWaitsForAListFromTheServerOnce() {
      assertEquals("a list came: log in", 0, ManagerHook.listStep(5000L, 0L, 6000L));
      assertEquals("none yet: ask the first server", 1, ManagerHook.listStep(0L, 0L, 6000L));
      assertEquals("asked: wait", 2, ManagerHook.listStep(0L, 6000L, 6000L + ManagerHook.LIST_WAIT_MS - 1L));
      assertEquals("no list in time: go on", 0, ManagerHook.listStep(0L, 6000L, 6000L + ManagerHook.LIST_WAIT_MS));
   }
}
