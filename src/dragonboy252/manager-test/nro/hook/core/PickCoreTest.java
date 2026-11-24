package nro.hook.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import nro.hook.farm.FarmEngine;
import nro.mod.auto.AutoPick;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemMap;
import nro.model.ItemTemplate;
import nro.screen.GameScr;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/**
 * PickCore (FEATURES.md 4.4, E18, X1, X8): the stock 40 x 40 box, one 1 s clock for every pick of the client, 3 tries
 * per item, the give-up timer, our drops first, the bag, and no pick while another owner holds the body. A fake Clock
 * and a recording Wire. Gradle runs tests from src/dragonboy252.
 */
public class PickCoreTest {
   private final List<String> teleports = new ArrayList<String>();
   private static final long T0 = 1000000L;
   private static final long LONG_AGO = Long.MAX_VALUE;

   private final long[] t = {T0};
   private final List<Integer> sent = new ArrayList<Integer>();
   private Char me;
   private Item[] bag;
   private int charId;
   private final PickCore.Spec farm = new PickCore.Spec("farm", 120, false, true, true);
   private final PickCore.Spec hunt = new PickCore.Spec("evhunt", 120, false, false, true);

   @Before
   public void setUp() {
      Clock.use(new Clock() {
         public long millis() {
            return t[0];
         }
      });
      PickCore.use(new PickCore.Wire() {
         public void teleport(nro.model.Char c, int x, int y) {
            teleports.add(x + "," + y);
            c.cx = x;
            c.cy = y;
         }

         public void pick(int itemMapId) {
            if (PickCore.packet()) { // as Service.pickItem
               sent.add(itemMapId);
            }
         }

         public boolean stopped() {
            return false;
         }
      });
      PickCore.reset();
      me = Char.myCharz();
      charId = me.charID;
      me.charID = 77;
      me.cx = 100;
      me.cy = 240;
      me.currentMovePoint = null;
      bag = me.arrItemBag;
      me.arrItemBag = new Item[1]; // one free slot
      GameScr.vItemMap.removeAllElements();
      GameScr.canAutoPlay = false;
   }

   @After
   public void tearDown() throws Exception {
      Clock.use(null);
      PickCore.use(null);
      PickCore.reset();
      GameScr.vItemMap.removeAllElements();
      GameScr.canAutoPlay = false;
      me.arrItemBag = bag;
      me.charID = charId;
      me.currentMovePoint = null;
      setEnabled(FarmEngine.class, false);
      AutoPick.isAutoPick = false;
   }

   @Test
   public void picksOnlyInsideTheStock40PxBox() {
      assertEquals(PickCore.PICK, PickCore.act(40, 39, 0, 0L, LONG_AGO));
      assertEquals(PickCore.PICK, PickCore.act(-40, -39, 0, 0L, LONG_AGO));
      assertEquals(PickCore.WALK, PickCore.act(41, 0, 0, 0L, LONG_AGO));
      assertEquals(PickCore.WALK, PickCore.act(0, 40, 0, 0L, LONG_AGO)); // |dy| < 40, as GameScr.pickItem
      assertEquals(PickCore.WALK, PickCore.act(150, 0, 0, 0L, LONG_AGO)); // in Auto nhặt's reach: walk, no packet
   }

   @Test
   public void oneSecondBetweenTwoPicksThreeTriesThenLeftAndGiveUpAfterFiveSeconds() {
      assertEquals(PickCore.WAIT, PickCore.act(0, 0, 1, 0L, 999L));
      assertEquals(PickCore.PICK, PickCore.act(0, 0, 1, 0L, 1000L));
      assertEquals(PickCore.PICK, PickCore.act(0, 0, 2, 0L, 1000L));
      assertEquals("the third try's answer may still come", PickCore.WAIT, PickCore.act(0, 0, 3, 0L, 999L));
      assertEquals(PickCore.LEAVE, PickCore.act(0, 0, 3, 0L, 1000L));
      assertEquals(PickCore.WALK, PickCore.act(100, 0, 0, 4999L, LONG_AGO));
      assertEquals(PickCore.LEAVE, PickCore.act(100, 0, 0, 5000L, LONG_AGO));
   }

   @Test
   public void threeTriesAtOneSecondThenTheItemIsLeftForGood() {
      ItemMap it = item(5, 110, 240, -1);
      for (int ms = 0; ms <= 6000; ms += 100) {
         t[0] = T0 + ms;
         PickCore.step(farm, me, t[0], false);
      }

      assertEquals("[5, 5, 5]", sent.toString());
      assertEquals(3, farm.sent());
      assertEquals(-1, PickCore.itemId(farm));
      assertTrue(GameScr.vItemMap.contains(it));
   }

   @Test
   public void oneClockForEveryPickOfTheClientByHandToo() {
      item(5, 110, 240, -1);
      assertTrue(PickCore.packet()); // a pick by hand (Service.pickItem), or HomeHeal's
      t[0] += 550L;
      assertFalse("within the client's 551 ms gate: not sent", PickCore.packet());
      t[0] += 449L;
      assertEquals(PickCore.BUSY, PickCore.step(farm, me, t[0], false));
      assertEquals("Tàn sát keeps its own second: no packet", 0, sent.size());
      t[0] += 1L;
      PickCore.step(farm, me, t[0], false);
      assertEquals(1, sent.size());
      t[0] += 500L;
      PickCore.step(hunt, me, t[0], false); // another feature, the same clock
      assertEquals(1, sent.size());
   }

   @Test
   public void anItemOutOfTheBoxIsWalkedToAndLeftAfterFiveSeconds() {
      item(5, 200, 240, -1);
      assertEquals(PickCore.BUSY, PickCore.step(farm, me, t[0], false));
      assertEquals(200, me.currentMovePoint.xEnd);
      assertEquals(0, sent.size());
      t[0] += PickCore.GIVE_UP_MS;
      assertEquals(PickCore.NONE, PickCore.step(farm, me, t[0], false));
      assertEquals(-1, PickCore.itemId(farm));
      assertEquals("not started again while it lies there", PickCore.NONE, PickCore.step(farm, me, t[0] + 10L, false));
   }

   @Test
   public void underTdltTheFarmAndTheHunterJumpAutoNhatTeleports() {
      item(5, 200, 240, -1);
      GameScr.canAutoPlay = true;
      assertEquals(PickCore.JUMP, PickCore.step(farm, me, t[0], false));
      assertNull("the caller jumps: no walk", me.currentMovePoint);
      PickCore.stop(farm);
      AutoPick.isAutoPick = true;
      PickCore.pickAll = true;
      assertEquals(PickCore.BUSY, PickCore.step(PickCore.AUTO, me, t[0], false));
      assertEquals("MOD DP 250: onto the item", "[200,240]", teleports.toString());
      PickCore.pickAll = false;
   }

   @Test
   public void ourDropsFirstThenTheNearest() {
      item(1, 140, 240, -1); // free, nearer
      item(2, 200, 240, 77); // ours
      item(3, 105, 240, 12); // someone else's, nearest: never
      PickCore.step(farm, me, t[0], false);
      assertEquals(2, PickCore.itemId(farm));
      PickCore.stop(farm);
      GameScr.vItemMap.removeElementAt(1);
      PickCore.step(farm, me, t[0], false);
      assertEquals(1, PickCore.itemId(farm));
   }

   @Test
   public void theListsTheBagAndMoney() {
      ItemMap junk = item(1, 110, 240, -1);
      junk.template = template(342, 0); // "Item auto bỏ qua không nhặt" by default
      assertEquals(PickCore.NONE, PickCore.step(farm, me, t[0], false));
      junk.template = template(20, 0);
      PickCore.setLists(new int[] {76}, null);
      assertEquals("not on the pick list", PickCore.NONE, PickCore.step(farm, me, t[0], false));
      assertEquals("the hunter takes every item but the never list", PickCore.BUSY, PickCore.step(hunt, me, t[0], false));
      PickCore.stop(hunt);
      PickCore.setLists(new int[0], null);
      me.arrItemBag = new Item[] {new Item()};
      assertEquals("a full bag", PickCore.NONE, PickCore.step(farm, me, t[0], false));
      junk.template = template(76, 9); // xu: the purse, no bag slot
      assertEquals(PickCore.BUSY, PickCore.step(farm, me, t[0], false));
      assertEquals(1, sent.size());
   }

   @Test
   public void noPickWhileAnotherOwnerHoldsTheBodyButItsOwn() throws Exception {
      item(5, 110, 240, -1);
      setEnabled(FarmEngine.class, true); // Tàn sát's claim wants the body
      Body.tick();
      AutoPick.isAutoPick = true;
      assertEquals(PickCore.NONE, PickCore.step(PickCore.AUTO, me, t[0], false));
      assertEquals(PickCore.NONE, PickCore.step(hunt, me, t[0], false));
      assertEquals(PickCore.BUSY, PickCore.step(farm, me, t[0], false));
      assertEquals(1, sent.size());
      setEnabled(FarmEngine.class, false);
      Body.tick();
      t[0] += PickCore.GAP_MS;
      assertEquals("Tàn sát stopped: Auto nhặt takes the item over", PickCore.BUSY, PickCore.step(PickCore.AUTO, me, t[0], false));
      assertEquals(-1, PickCore.itemId(farm));
      assertEquals(5, PickCore.itemId(PickCore.AUTO));
   }

   @Test
   public void aMobFirstKeepsThePickInProgress() {
      item(5, 200, 240, -1);
      PickCore.step(farm, me, t[0], false);
      long started = PickCore.startedAt(farm);
      assertEquals(PickCore.NONE, PickCore.step(farm, me, t[0] + 100L, true));
      assertEquals(5, PickCore.itemId(farm));
      assertEquals(started, PickCore.startedAt(farm));
   }

   @Test
   public void aPickedItemCountsAndAConfirmationSoonAfterTheirPacketIsTheFeaturesOwn() {
      ItemMap it = item(5, 110, 240, -1);
      PickCore.step(farm, me, t[0], false);
      GameScr.vItemMap.removeElement(it); // the server's ITEMMAP_MYPICK
      PickCore.onPicked(t[0] + PickCore.GOT_MS);
      PickCore.step(farm, me, t[0] + PickCore.GOT_MS, false);
      assertEquals(1, farm.gone());
      assertEquals(1, farm.got());
      PickCore.onPicked(t[0] + PickCore.GOT_MS + 1L);
      assertEquals(1, farm.got());
   }

   /** DP 250: Auto nhặt takes items within 50 px (or the whole map), others' too when asked, and stays put after. */
   @Test
   public void autoNhatAsModDp250() {
      AutoPick.isAutoPick = true;
      ItemMap far = item(5, 180, 240, -1);
      assertEquals("80 px away: out of the 50 px reach", PickCore.NONE, PickCore.step(PickCore.AUTO, me, t[0], false));
      ItemMap near = item(6, 140, 240, 12); // someone else's, 40 px
      assertEquals(PickCore.NONE, PickCore.step(PickCore.AUTO, me, t[0], false));
      PickCore.pickOthers = true;
      assertEquals(PickCore.BUSY, PickCore.step(PickCore.AUTO, me, t[0], false));
      assertEquals(6, PickCore.itemId(PickCore.AUTO));
      assertEquals("in the 50 px box: a pick at once", 1, sent.size());
      GameScr.vItemMap.removeElement(near);
      PickCore.pickAll = true;
      t[0] += PickCore.DP_GAP_MS;
      PickCore.step(PickCore.AUTO, me, t[0], false);
      assertEquals(5, PickCore.itemId(PickCore.AUTO));
      assertEquals("[180,240]", teleports.toString());
      assertNull("no walk back", me.currentMovePoint);
      PickCore.pickOthers = false;
      PickCore.pickAll = false;
      assertTrue(GameScr.vItemMap.contains(far));
   }

   @Test
   public void autoNhatPicksEvery551msInA50pxBox() {
      assertEquals(PickCore.PICK, PickCore.actDp(50, -50, 0, 0L, Long.MAX_VALUE));
      assertEquals(PickCore.TELEPORT, PickCore.actDp(51, 0, 0, 0L, Long.MAX_VALUE));
      assertEquals(PickCore.WAIT, PickCore.actDp(0, 0, 1, 0L, 550L));
      assertEquals(PickCore.PICK, PickCore.actDp(0, 0, 1, 0L, 551L));
      assertEquals(PickCore.LEAVE, PickCore.actDp(0, 0, 3, 0L, 551L));
   }

   /** The pick packets of the hook go out of PickCore only, but HomeHeal's chicken and the player's "pick" command. */
   @Test
   public void onlyPickCoreSendsPicksInTheHook() throws IOException {
      List<String> senders = new ArrayList<String>();
      collect(new File("manager"), Pattern.compile("\\.pickItem\\("), senders);
      collect(new File("java/nro/mod"), Pattern.compile("\\.pickItem\\("), senders);
      java.util.Collections.sort(senders);
      assertEquals("[manager/nro/hook/control/ChatCommands.java, manager/nro/hook/core/PickCore.java, "
         + "manager/nro/hook/supply/HomeHeal.java]", senders.toString()); // ChatCommands: the player's own "pick"
      assertTrue(read("java/nro/net/Service.java").contains("if (!nro.hook.core.PickCore.packet()) {"));
   }

   /** X1: nobody turns Auto nhặt off but the setting. */
   @Test
   public void onlyTheManagerSettingWritesTheFlag() throws IOException {
      List<String> writers = new ArrayList<String>();
      collect(new File("manager"), Pattern.compile("isAutoPick\\s*=[^=]"), writers);
      collect(new File("java/nro"), Pattern.compile("isAutoPick\\s*=[^=]"), writers);
      List<String> expected = new ArrayList<String>();
      expected.add("manager/nro/hook/control/ModFlags.java");
      assertEquals("files that assign AutoPick.isAutoPick", expected, writers);
   }

   private ItemMap item(int id, int x, int y, int owner) {
      ItemMap it = new ItemMap((short)id, (short)-1, x, y, x, y);
      it.playerId = owner;
      GameScr.vItemMap.addElement(it);
      return it;
   }

   private static ItemTemplate template(int id, int type) {
      return new ItemTemplate((short)id, (byte)type, (byte)0, "", "", (byte)0, 0, (short)0, (short)0, false);
   }

   private static void collect(File dir, Pattern p, List<String> out) throws IOException {
      File[] list = dir.listFiles();
      assertTrue(dir + " exists", list != null);
      for (File f : list) {
         if (f.isDirectory()) {
            collect(f, p, out);
         } else if (f.getName().endsWith(".java") && p.matcher(read(f.getPath())).find()) {
            out.add(f.getPath());
         }
      }
   }

   private static void setEnabled(Class<?> c, boolean on) throws Exception {
      Field f = c.getDeclaredField("enabled");
      f.setAccessible(true);
      f.setBoolean(null, on);
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }
}
