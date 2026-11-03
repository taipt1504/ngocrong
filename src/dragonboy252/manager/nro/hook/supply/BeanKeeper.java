package nro.hook.supply;

import java.util.Hashtable;
import java.util.Random;
import java.util.Vector;

import nro.GameCanvas;
import nro.hook.core.Body;
import nro.hook.core.Values;
import nro.map.MovePoint;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.ClanMessage;
import nro.model.Item;
import nro.model.MagicTree;
import nro.net.Service;
import nro.screen.GameScr;
import nro.ui.Command;
import nro.ui.Menu;

/**
 * Beans for the Control Manager (features/pet-beans-tdlt.md 5 and 7). Game thread only.
 * - Eat: one keeper for master and pet (one bean heals both). Eats through the stock doUseHP (its own 10 s
 *   cooldown) when the master's HP or KI, or the in-map pet's HP, falls under a percentage; keeps a reserve and an
 *   hourly cap. Within game mechanics at the stock 20 % while TDLT is on. When out of beans under TDLT while the
 *   stock auto-play is off (Tàn sát, a trip), asks with requestPean every 12 s as the stock auto-play would; while it
 *   is on, the stock loop asks itself and this keeper never does (FEATURES.md X21, E22).
 * - Harvest (thudau): only in the home map, walks to the tree, opens it like a tap (magicTree(1)) and picks the
 *   option whose label is "Thu hoạch"; never an option mentioning ngọc / nâng cấp / kết hạt (the mod picks index 0
 *   blindly, which is "Nâng cấp nhanh N ngọc" while the tree upgrades).
 * - Ask the clan (xindau): only in a clan, with few beans, no open request of ours, every 5 min + jitter.
 * - Donate (chodau): only to requests of other players named by the manager (own accounts), from the box, with a
 *   reserve, one at a time, capped per session. The mod donates to its own request every 0.8 s.
 */
public final class BeanKeeper {
   private static final long REQUEST_PEAN_MS = 12000L;
   private static final long CLAN_ASK_MS = 300000L;
   private static final Random RANDOM = new Random();

   private static boolean eat;
   private static int masterPct = 20;
   private static int petPct;
   private static int reserve = 5;
   private static int maxPerHour = 60;
   private static boolean harvest;
   private static boolean ask;
   private static boolean donate;
   private static int donateReserve = 10;
   private static int maxDonate = 20;
   /** Character names of the accounts this manager runs (posted by the manager), for donating. */
   private static Vector owners = new Vector();

   private static int eaten;
   private static int donated;
   private static final long[] eatTimes = new long[256];
   private static int eatCount;
   private static int beansBefore = -1;
   private static long lastPeanRequest;
   private static long nextClanAsk;
   private static long lastDonateAt;
   private static int donatingMsg = -1;
   private static int donatingRecv;
   private static String harvestStep = "";
   private static long harvestAt;
   private static long nextHarvest;
   private static String state = "";

   private BeanKeeper() {
   }

   /** Whether eating watches the pet's HP: the pet's info must then be polled. */
   public static boolean wantsPetHp() {
      return eat && petPct > 0;
   }

   private static String state() {
      return state;
   }

   public static void tick() {
      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      boolean stock = !eat && GameScr.canAutoPlay; // the stock bean rule (CombatCore.stockBean) stands in for eatbean
      if (eat || stock || HomeRest.step != HomeRest.IDLE) {
         int beans = beans(me.arrItemBag);
         HomeRest.tick(eat, stock, HomeRest.pct(eat, masterPct), HomeRest.noBeans(eat, beans, reserve), askOpen(me, now)); // C1
         if (stockAsk(stock, Body.attackOwnerAbove(Body.AK), beans, now - lastPeanRequest)) {
            Service.gI().requestPean(); // the stock TDLT loop's ask, which CombatCore's hold of the auto-play stops
            lastPeanRequest = now;
         }
      }

      if (!eat && !harvest && !ask && !donate) {
         return;
      }

      int bag = beans(me.arrItemBag);
      if (beansBefore >= 0 && bag < beansBefore && now - lastEatSent < 2000L) {
         eaten++;
         eatTimes[eatCount++ % eatTimes.length] = now;
      }

      beansBefore = bag;
      if (eat) {
         eatStep(me, bag, now);
      }

      if (harvest) {
         harvestStep(me, now);
      }

      if (ask) {
         askStep(me, bag, now);
      }

      if (donate) {
         donateStep(me, now);
      }
   }

   private static long lastEatSent;

   private static void eatStep(Char me, int bag, long now) {
      if (TaiptMod.isMeDead()) {
         return;
      }

      boolean master = low(me.cHP, me.cHPFull, masterPct) || low(me.cMP, me.cMPFull, masterPct);
      Char pet = inMapPet(me);
      boolean petLow = petPct > 0 && pet != null && low(pet.cHP, pet.cHPFull, petPct);
      if (!master && !petLow) {
         return;
      }

      if (bag <= reserve) {
         state = "need:hết đậu (còn " + bag + ", giữ " + reserve + ")";
         if (bag == 0 && mayRequestPean(GameScr.canAutoPlay, GameScr.isAutoPlay) && now - lastPeanRequest >= REQUEST_PEAN_MS) {
            Service.gI().requestPean(); // what the stock TDLT loop does with an empty bag
            lastPeanRequest = now;
         }

         return;
      }

      if (eatenLastHour(now) >= maxPerHour) {
         state = "need:đã ăn " + maxPerHour + " đậu/giờ";
         return;
      }

      GameScr.gI().doUseHP(); // stock path, 10 s cooldown inside
      lastEatSent = now;
      state = "";
   }

   /**
    * Under the stock bean rule (eatbean off, TDLT on) while an attack owner holds the stock auto-play off: requestPean
    * with an empty bag every REQUEST_PEAN_MS, as that auto-play would (GameScr.update, every 150 ticks). Pure.
    */
   static boolean stockAsk(boolean stock, boolean fighting, int bag, long sinceLast) {
      return stock && fighting && bag == 0 && sinceLast >= REQUEST_PEAN_MS;
   }

   /** requestPean only under TDLT, and never beside the stock auto-play, whose loop then asks on its own. */
   static boolean mayRequestPean(boolean canAutoPlay, boolean isAutoPlay) {
      return canAutoPlay && !isAutoPlay;
   }

   private static void harvestStep(Char me, long now) {
      MagicTree tree = GameScr.gI().magicTree;
      boolean home = TileMap.mapID == me.cgender + 21;
      if (!home || tree == null || Body.busyAt(Body.TRIP) && !HomeRest.staying() || now < nextHarvest) {
         harvestStep = "";
         return;
      }

      if (harvestStep.length() == 0) {
         if (tree.isUpdate || tree.currPeas <= 0 || Item.getEmptyBagSlotCount() == 0) {
            nextHarvest = now + 60000L;
            return;
         }

         harvestStep = "WALK";
         harvestAt = now;
      }

      if (harvestStep.equals("WALK")) {
         if (Math.abs(me.cx - tree.cx) >= 40) {
            if (me.currentMovePoint == null) {
               me.currentMovePoint = new MovePoint(tree.cx + (me.cx < tree.cx ? -25 : 25), tree.cy);
            }

            if (now - harvestAt > 20000L) giveUpHarvest(now, "không tới được cây đậu");
            return;
         }

         me.npcFocus = tree;
         Service.gI().magicTree((byte)1);
         harvestStep = "MENU";
         harvestAt = now;
         return;
      }

      Menu m = GameCanvas.menu;
      if (m != null && m.showMenu && m.menuItems != null) {
         for (int i = 0; i < m.menuItems.size(); i++) {
            Command c = (Command)m.menuItems.elementAt(i);
            String cap = c.caption != null ? c.caption.toLowerCase().replace('\n', ' ') : "";
            if (cap.indexOf("ngọc") >= 0 || cap.indexOf("nâng cấp") >= 0 || cap.indexOf("kết hạt") >= 0) {
               continue;
            }

            if (cap.indexOf("thu") >= 0 && cap.indexOf("hoạch") >= 0) {
               m.menuSelectedItem = i;
               c.performAction(); // the player's tap on "Thu hoạch"
               nextHarvest = now + 30000L;
               harvestStep = "";
               state = "thu đậu";
               return;
            }
         }

         m.showMenu = false; // only paid options: close it, like tapping away
         giveUpHarvest(now, "cây không có \"Thu hoạch\" (đang nâng cấp?)");
         return;
      }

      if (now - harvestAt > 6000L) {
         giveUpHarvest(now, "cây đậu không mở menu");
      }
   }

   private static void giveUpHarvest(long now, String why) {
      harvestStep = "";
      nextHarvest = now + 300000L;
      state = "need:" + why;
   }

   private static void askStep(Char me, int bag, long now) {
      if (me.clan == null || bag >= 10 || now < nextClanAsk || askOpen(me, now)) {
         return; // or our request is still open
      }

      Service.gI().clanMessage(1, null, -1);
      nextClanAsk = now + CLAN_ASK_MS + RANDOM.nextInt(120000);
   }

   private static void donateStep(Char me, long now) {
      if (me.clan == null || donated >= maxDonate) {
         if (donated >= maxDonate) state = "need:đã cho " + donated + " đậu (giới hạn phiên)";
         return;
      }

      if (donatingMsg >= 0) {
         ClanMessage cm = findMessage(donatingMsg);
         if (cm == null || cm.recieve > donatingRecv) {
            donated++;
            donatingMsg = -1;
            lastDonateAt = now;
         } else if (now - lastDonateAt > 5000L) {
            donatingMsg = -1; // no answer: try again later
            lastDonateAt = now;
         }

         return;
      }

      if (now - lastDonateAt < 2000L + RANDOM.nextInt(2000)) {
         return;
      }

      if (me.arrItemBox == null) {
         state = "need:chưa mở rương (không biết số đậu trong rương)";
         return;
      }

      if (beans(me.arrItemBox) <= donateReserve) {
         return;
      }

      for (int i = 0; i < ClanMessage.vMessage.size(); i++) {
         ClanMessage cm = (ClanMessage)ClanMessage.vMessage.elementAt(i);
         if (cm.type == 1 && cm.playerId != me.charID && cm.recieve < cm.maxCap && owners.contains(cm.playerName)) {
            donatingMsg = cm.id;
            donatingRecv = cm.recieve;
            lastDonateAt = now;
            Service.gI().clanDonate(cm.id);
            return;
         }
      }
   }

   /** Our clan bean request is open (asked within 5 min, not filled): beans may still come. */
   static boolean askOpen(Char me, long now) {
      if (me.clan == null) {
         return false;
      }

      for (int i = 0; i < ClanMessage.vMessage.size(); i++) {
         ClanMessage cm = (ClanMessage)ClanMessage.vMessage.elementAt(i);
         if (cm.type == 1 && cm.playerId == me.charID && cm.recieve < cm.maxCap && now - cm.time < CLAN_ASK_MS) {
            return true;
         }
      }

      return false;
   }

   /** A harvest is under way (walking to the tree or in its menu). */
   static boolean harvesting() {
      return harvestStep.length() > 0;
   }

   private static ClanMessage findMessage(int id) {
      for (int i = 0; i < ClanMessage.vMessage.size(); i++) {
         ClanMessage cm = (ClanMessage)ClanMessage.vMessage.elementAt(i);
         if (cm.id == id) return cm;
      }

      return null;
   }

   private static Char inMapPet(Char me) {
      for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
         Char c = (Char)GameScr.vCharInMap.elementAt(i);
         if (c != null && c.charID == -me.charID) return c;
      }

      return null;
   }

   public static int beans(Item[] items) {
      int n = 0;
      if (items == null) return 0;
      for (int i = 0; i < items.length; i++) {
         if (items[i] != null && items[i].template != null && items[i].template.type == 6) {
            n += Math.max(1, items[i].quantity);
         }
      }

      return n;
   }

   private static int eatenLastHour(long now) {
      int n = 0;
      for (int i = 0; i < Math.min(eatCount, eatTimes.length); i++) {
         if (now - eatTimes[i] < 3600000L) n++;
      }

      return n;
   }

   static boolean low(long v, long full, int pct) {
      return pct > 0 && full > 0L && v * 100L / full <= pct;
   }

   public static final String[] KEYS = {"eatbean", "eatpct", "petpct", "beanreserve", "beanmax", "thudau", "xindau",
      "chodau", "donatereserve", "donatemax"};

   public static String get(String key) {
      if (key.equals("eatbean")) return Values.bool(eat);
      if (key.equals("eatpct")) return String.valueOf(masterPct);
      if (key.equals("petpct")) return String.valueOf(petPct);
      if (key.equals("beanreserve")) return String.valueOf(reserve);
      if (key.equals("beanmax")) return String.valueOf(maxPerHour);
      if (key.equals("thudau")) return Values.bool(harvest);
      if (key.equals("xindau")) return Values.bool(ask);
      if (key.equals("chodau")) return Values.bool(donate);
      if (key.equals("donatereserve")) return String.valueOf(donateReserve);
      return String.valueOf(maxDonate);
   }

   public static String set(String key, String value) {
      boolean on = Values.on(value);
      if (key.equals("eatbean")) {
         eat = on;
      } else if (key.equals("eatpct")) {
         masterPct = Values.clamp(value, 0, 90);
      } else if (key.equals("petpct")) {
         petPct = Values.clamp(value, 0, 90);
      } else if (key.equals("beanreserve")) {
         reserve = Values.clamp(value, 0, 999);
      } else if (key.equals("beanmax")) {
         maxPerHour = Values.clamp(value, 0, 360);
      } else if (key.equals("thudau")) {
         harvest = on;
      } else if (key.equals("xindau")) {
         ask = on;
      } else if (key.equals("chodau")) {
         donate = on;
      } else if (key.equals("donatereserve")) {
         donateReserve = Values.clamp(value, 0, 999);
      } else {
         maxDonate = Values.clamp(value, 0, 500);
      }

      return "ok";
   }

   /** Whether a bean would be eaten at low HP now: one in the bag above the reserve and under the hourly cap. */
   public static boolean canEat(Char me) {
      int bag = beans(me.arrItemBag);
      return eat ? bag > reserve && eatenLastHour(System.currentTimeMillis()) < maxPerHour : bag > 0;
   }

   public static void setOwners(Vector names) {
      owners = names;
   }

   public static void report(Hashtable h) {
      HomeRest.report(h);
      if (eat || harvest || ask || donate) {
         h.put("buff.eatbean", state());
         h.put("spend.bean", String.valueOf(eaten));
      }

      if (donate) {
         h.put("spend.chodau", String.valueOf(donated));
      }
   }
}
