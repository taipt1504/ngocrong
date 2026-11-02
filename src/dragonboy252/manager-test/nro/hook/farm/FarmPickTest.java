package nro.hook.farm;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import nro.model.Char;
import nro.model.Item;
import nro.model.ItemMap;
import nro.model.Mob;
import nro.screen.GameScr;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/** FarmEngine.pickUp for the event hunter: Tàn sát's targetId (kept while it is off) never blocks its pick. */
public class FarmPickTest {
   private Char me;
   private Item[] bag;

   @Before
   public void setUp() throws Exception {
      me = Char.myCharz();
      me.cx = 100;
      me.cy = 240;
      bag = me.arrItemBag;
      me.arrItemBag = new Item[1]; // one free slot
      Mob mob = new Mob();
      mob.mobId = 7;
      mob.status = 5;
      mob.hp = 1000L;
      GameScr.vMob.addElement(mob);
      GameScr.vItemMap.addElement(new ItemMap((short)55, (short)-1, 110, 240, 110, 240));
      set("targetId", 7); // a live mob Tàn sát was on when it was turned off
   }

   @After
   public void tearDown() throws Exception {
      GameScr.vMob.removeAllElements();
      GameScr.vItemMap.removeAllElements();
      me.arrItemBag = bag;
      set("targetId", -1);
      set("pickItemId", -1);
   }

   @Test
   public void aStaleFarmTargetDoesNotBlockTheEventHuntersPick() throws Exception {
      assertTrue(FarmEngine.pickUp(me, 0L, false));
      assertTrue(((Integer)get("pickItemId")).intValue() == 55);
   }

   @Test
   public void aFullBagStillBlocksIt() throws Exception {
      me.arrItemBag = new Item[] {new Item()};
      assertFalse(FarmEngine.pickUp(me, 0L, false));
   }

   /** Tàn sát's own decide keeps the kill through: its call passes own = true, so a live target blocks a new pick. */
   @Test
   public void tanSatsOwnDecideKeepsTheLiveTargetGuard() throws IOException {
      String src = new String(Files.readAllBytes(new File("manager/nro/hook/farm/FarmEngine.java").toPath()), StandardCharsets.UTF_8);
      assertTrue(src.contains("pickUp(me, now, true, held || spawnedSince(views, pickStartedAt, p), true)"));
      assertTrue(src.contains("if (own && targetId >= 0 && findMob(targetId) != null && alive(findMob(targetId))"));
   }

   private static void set(String name, int v) throws Exception {
      Field f = FarmEngine.class.getDeclaredField(name);
      f.setAccessible(true);
      f.setInt(null, v);
   }

   private static Object get(String name) throws Exception {
      Field f = FarmEngine.class.getDeclaredField(name);
      f.setAccessible(true);
      return f.get(null);
   }
}
