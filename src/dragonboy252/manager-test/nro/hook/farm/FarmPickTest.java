package nro.hook.farm;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import nro.hook.core.PickCore;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemMap;
import nro.model.Mob;
import nro.screen.GameScr;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/**
 * The event hunter's and Tàn sát's picks through PickCore (FarmEngine.pick): Tàn sát's targetId (kept while it is
 * off) never blocks the hunter's pick; a full bag blocks it; Tàn sát's own decide passes its live target as yield.
 */
public class FarmPickTest {
   private Char me;
   private Item[] bag;

   @Before
   public void setUp() throws Exception {
      PickCore.use(new PickCore.Wire() {
         public void teleport(nro.model.Char c, int x, int y) {
         }

         public void pick(int itemMapId) {
         }

         public boolean stopped() {
            return false;
         }
      });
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
      PickCore.stop(EventHunter.PICK);
      PickCore.use(null);
      GameScr.vMob.removeAllElements();
      GameScr.vItemMap.removeAllElements();
      me.arrItemBag = bag;
      set("targetId", -1);
   }

   @Test
   public void aStaleFarmTargetDoesNotBlockTheEventHuntersPick() throws Exception {
      assertTrue(FarmEngine.pick(EventHunter.PICK, me, 0L, false));
      assertEquals(55, PickCore.itemId(EventHunter.PICK));
   }

   @Test
   public void aFullBagStillBlocksIt() throws Exception {
      me.arrItemBag = new Item[] {new Item()};
      assertFalse(FarmEngine.pick(EventHunter.PICK, me, 0L, false));
   }

   /** Tàn sát's own decide keeps the kill through: its live target (held) holds every pick back. */
   @Test
   public void tanSatsOwnDecideKeepsTheLiveTargetGuard() throws IOException {
      String src = new String(Files.readAllBytes(new File("manager/nro/hook/farm/FarmEngine.java").toPath()), StandardCharsets.UTF_8);
      assertTrue(src.contains("boolean held = holding();"));
      assertTrue(src.contains("pick(PICK, me, now, held || spawnedSince(views, PickCore.startedAt(PICK), p))"));
   }

   private static void set(String name, int v) throws Exception {
      Field f = FarmEngine.class.getDeclaredField(name);
      f.setAccessible(true);
      f.setInt(null, v);
   }
}
