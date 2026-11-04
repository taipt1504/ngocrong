package nro.screen;

import static org.junit.Assert.assertEquals;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import nro.util.MyVector;

import org.junit.Test;

/** "Next" on an empty radar list sets page 0 (stock); it read card -5 and the game thread died (run T3, slot closed). */
public class RadarScrTest {
   @Test
   public void nextOnAnEmptyListKeepsTheGameAlive() throws Exception {
      Field f = Class.forName("sun.misc.Unsafe").getDeclaredField("theUnsafe");
      f.setAccessible(true);
      Object unsafe = f.get(null);
      Method alloc = unsafe.getClass().getMethod("allocateInstance", Class.class);
      RadarScr r = (RadarScr)alloc.invoke(unsafe, RadarScr.class);
      RadarScr.TYPE_UI = false;
      RadarScr.listUse = new MyVector();
      RadarScr.list = new MyVector();
      r.page = 1;
      r.changePage(1);
      assertEquals(0, r.page);
      for (int i = 0; i < 5; i++) {
         assertEquals(-1, RadarScr.pageCardIds[i]);
      }
   }
}
