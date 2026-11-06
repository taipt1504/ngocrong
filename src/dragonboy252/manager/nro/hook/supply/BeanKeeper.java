package nro.hook.supply;

import java.util.Hashtable;
import java.util.Random;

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
 * - Ask the clan (xindau): in a clan, every 5 min (the server's own limit, "Bạn chỉ có thể xin đậu 5 phút 1 lần")
 *   plus a few seconds, whatever the bag holds (user 2026-11-07: it never asked, since it waited for under 10 beans).
 * - Donate (chodau): every clan member's open request (not ours), one bean at a time as the stock "Cho" button, the
 *   server taking it from our chest; no cap and no reserve (user 2026-11-07: it gave nothing, since it gave only to the
 *   manager's own accounts, kept 10 in the chest and stopped at 20 a session). With no bean left in the chest (or
 *   DONATE_FAILS gives in a row with no answer) the bag's beans go into the chest (StashTrip.beans: home, chest, back;
 *   with Tự ăn đậu on, the largest bean stack stays in the bag) and the giving goes on.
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
   /** Gives in a row the server did not answer: the chest is likely empty even if its count says otherwise. */
   static final int DONATE_FAILS = 3;
   /** After a bean trip, the next one waits this long (a chest that takes no more, a trip that failed). */
   static final long REFILL_GAP_MS = 600000L;
   private static int donateFails;
   private static long refillAt;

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
      // low HP with no bean to eat now: out of mob reach until HP is back
      Recover.tick(Recover.beanUsable(eat, stock, canEat(me), now - GameScr.gI().lastUsePotion));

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

   /** requestPean only under TDLT, and never beside the stock auto-play, whose loop then asks on its own. */
   static boolean mayRequestPean(boolean canAutoPlay, boolean isAutoPlay) {
      return canAutoPlay && !isAutoPlay;
   }

   private static void harvestStep(Char me, long now) {
      MagicTree tree = GameScr.gI().magicTree;
      boolean home = TileMap.mapID == me.cgender + 21;
      if (!home || tree == null || Body.busyAt(Body.TRIP) || now < nextHarvest) {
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
      if (me.clan == null || now < nextClanAsk) {
         return;
      }

      Service.gI().clanMessage(1, null, -1); // the clan panel's "Xin đậu"
      System.out.println("[bean] " + now + " xin đậu bang (túi " + bag + ")");
      nextClanAsk = now + askGap(RANDOM.nextInt(20000));
   }

   /** The wait before the next ask: the server's 5 min and a few seconds. Pure. */
   static long askGap(int jitter) {
      return CLAN_ASK_MS + 1000L + Math.max(0, jitter);
   }

   /** An open bean request of another member to give to. Pure. */
   static boolean givable(int type, int playerId, int me, int recieve, int maxCap) {
      return type == 1 && playerId != me && recieve < maxCap;
   }

   /** The chest has nothing to give: no bean in it, or gives in a row went unanswered. Pure. */
   static boolean chestEmpty(int boxBeans, int fails) {
      return boxBeans <= 0 || fails >= DONATE_FAILS;
   }

   private static void donateStep(Char me, long now) {
      if (me.clan == null) {
         return;
      }

      if (donatingMsg >= 0) {
         ClanMessage cm = findMessage(donatingMsg);
         if (cm == null || cm.recieve > donatingRecv) {
            donated++;
            donateFails = 0;
            System.out.println("[bean] " + now + " cho đậu #" + donated + " vào tin " + donatingMsg);
            donatingMsg = -1;
            lastDonateAt = now;
            state = "";
         } else if (now - lastDonateAt > 5000L) {
            donateFails++; // no answer: try again later
            System.out.println("[bean] " + now + " cho đậu tin " + donatingMsg + " không được trả lời (" + donateFails + ")");
            donatingMsg = -1;
            lastDonateAt = now;
         }

         return;
      }

      if (now - lastDonateAt < 2000L + RANDOM.nextInt(2000) || !nro.hook.item.StashTrip.idle()) {
         return;
      }

      ClanMessage target = null;
      for (int i = 0; i < ClanMessage.vMessage.size() && target == null; i++) {
         ClanMessage cm = (ClanMessage)ClanMessage.vMessage.elementAt(i);
         if (givable(cm.type, cm.playerId, me.charID, cm.recieve, cm.maxCap)) {
            target = cm;
         }
      }

      if (target == null) {
         return;
      }

      if (chestEmpty(beans(me.arrItemBox), donateFails)) {
         int keep = eat ? largestBeanStack(me.arrItemBag) : -1;
         if (beans(me.arrItemBag) - (keep >= 0 ? stackOf(me.arrItemBag, keep) : 0) <= 0) {
            state = "need:hết đậu trong rương và hành trang để cho";
            return;
         }

         if (now < refillAt) {
            state = "need:rương không còn đậu để cho, thử cất đậu lại sau";
            return;
         }

         if (nro.hook.item.StashTrip.beans(keep)) {
            System.out.println("[bean] " + now + " rương hết đậu: cất đậu từ hành trang (giữ " + keep + ")");
            refillAt = now + REFILL_GAP_MS;
            donateFails = 0;
            state = "cho đậu: cất đậu từ hành trang vào rương";
         }

         return;
      }

      donatingMsg = target.id;
      donatingRecv = target.recieve;
      lastDonateAt = now;
      Service.gI().clanDonate(target.id); // the stock "Cho" on this request
   }

   /** The bean template with the most beans in the bag, -1 none. */
   private static int largestBeanStack(Item[] items) {
      int best = -1;
      int most = 0;
      for (int i = 0; items != null && i < items.length; i++) {
         Item it = items[i];
         if (it != null && it.template != null && it.template.type == 6 && it.quantity > most) {
            most = it.quantity;
            best = it.template.id;
         }
      }

      return best;
   }

   private static int stackOf(Item[] items, int templateId) {
      int n = 0;
      for (int i = 0; items != null && i < items.length; i++) {
         if (items[i] != null && items[i].template != null && items[i].template.id == templateId) {
            n += Math.max(1, items[i].quantity);
         }
      }

      return n;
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
      "chodau"};

   public static String get(String key) {
      if (key.equals("eatbean")) return Values.bool(eat);
      if (key.equals("eatpct")) return String.valueOf(masterPct);
      if (key.equals("petpct")) return String.valueOf(petPct);
      if (key.equals("beanreserve")) return String.valueOf(reserve);
      if (key.equals("beanmax")) return String.valueOf(maxPerHour);
      if (key.equals("thudau")) return Values.bool(harvest);
      if (key.equals("xindau")) return Values.bool(ask);
      return Values.bool(donate);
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
      } else {
         donate = on;
         donateFails = 0;
      }

      return "ok";
   }

   /** Whether a bean would be eaten at low HP now: one in the bag above the reserve and under the hourly cap. */
   public static boolean canEat(Char me) {
      int bag = beans(me.arrItemBag);
      return eat ? bag > reserve && eatenLastHour(System.currentTimeMillis()) < maxPerHour : bag > 0;
   }

   public static void report(Hashtable h) {
      Recover.report(h);
      if (eat || harvest || ask || donate) {
         h.put("buff.eatbean", state());
         h.put("spend.bean", String.valueOf(eaten));
      }

      if (donate) {
         h.put("spend.chodau", String.valueOf(donated));
      }
   }
}
