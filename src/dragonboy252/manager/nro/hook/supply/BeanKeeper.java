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
import nro.ui.Panel;

/**
 * Beans for the Control Manager, as MOD DP 250's Auto Đậu Thần (docs/research/moddp250/03 section 3). Game thread only.
 * - Eat: one keeper for master and pet (one bean heals both), through the stock doUseHP (its own 10 s cooldown). Eight
 *   thresholds as DP: HP or KI under a number, or under a percentage, for the master and for the pet (0 = that one
 *   off; the pet's KI comes from its info, so a pet threshold asks for it). DP eats only when its switch is off (a bug
 *   of DP); here the switch means eat. Keeps a reserve. When out of beans under TDLT while the stock auto-play is off,
 *   asks with requestPean every 12 s as the stock auto-play would (FEATURES.md X21).
 * - Harvest (thudau): only in the home map, walks to the tree, opens it like a tap (magicTree(1)) and picks the
 *   option whose label is "Thu hoạch"; never an option mentioning ngọc / nâng cấp / kết hạt (DP picks index 0
 *   blindly, which is "Nâng cấp nhanh N ngọc" while the tree upgrades). With Tự ăn đậu on and the bag at the reserve,
 *   it also takes bean stacks out of the chest, one every 1 s (DP's "colect-pean"), but never while Cho đậu fills it.
 * - Ask the clan (xindau): in a clan, every 305 s as DP (the server allows one ask per 5 min), whatever the bag holds.
 * - Donate (chodau): every clan member's open request (not ours), one bean every 500 ms as DP, each waiting for the
 *   server's count; the server takes it from our chest. With no bean left in the chest (or DONATE_FAILS gives in a
 *   row with no answer) the bag's beans go into the chest (StashTrip.beans: home, chest, back; with Tự ăn đậu on, the
 *   largest bean stack stays in the bag) and the giving goes on.
 */
public final class BeanKeeper {
   private static final long REQUEST_PEAN_MS = 12000L;
   /** MOD DP 250's "request-pean" timer: one ask every 305 s, no jitter. */
   static final long CLAN_ASK_MS = 305000L;
   /** MOD DP 250's "send-pean" timer: one give every 500 ms while a request is open. */
   static final long DONATE_GAP_MS = 500L;
   /** MOD DP 250's "colect-pean" timer: one bean stack moved every 1 s at home. */
   static final long TAKE_GAP_MS = 1000L;
   private static final Random RANDOM = new Random();

   private static boolean eat;
   /** MOD DP 250's eight thresholds: eat when HP or KI falls under a number or a percentage (0 = that one off). */
   private static int masterPct = 10;
   private static int masterMpPct = 10;
   private static long masterHp = 10L;
   private static long masterMp = 10L;
   private static int petPct;
   private static int petMpPct;
   private static long petHp;
   private static long petMp;
   private static int reserve = 5;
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
   private static int beansBefore = -1;
   private static long lastPeanRequest;
   private static long nextClanAsk;
   private static long lastDonateAt;
   private static int donatingMsg = -1;
   private static int donatingRecv;
   private static String harvestStep = "";
   private static long harvestAt;
   private static long takeAt;
   private static long nextHarvest;
   private static String state = "";

   private BeanKeeper() {
   }

   /** Whether eating watches the pet's HP: the pet's info must then be polled. */
   public static boolean wantsPetHp() {
      return eat && (petPct > 0 || petMpPct > 0 || petHp > 0L || petMp > 0L);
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
      }

      beansBefore = bag;
      if (eat) {
         eatStep(me, bag, now);
      }

      if (harvest) {
         harvestStep(me, now);
         takeStep(me, bag, now);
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

      boolean master = needs(me.cHP, me.cHPFull, me.cMP, me.cMPFull, masterHp, masterMp, masterPct, masterMpPct);
      Char pet = inMapPet(me);
      Char info = Char.myPetz(); // the pet's info (HP live from the map, KI from PET_INFO)
      boolean petLow = pet != null && needs(pet.cHP, pet.cHPFull, info != null ? info.cMP : 0L,
         info != null ? info.cMPFull : 0L, petHp, petMp, petPct, petMpPct);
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
      nextClanAsk = now + CLAN_ASK_MS;
   }

   /**
    * Thu đậu at home also takes beans out of the chest, as MOD DP 250's "colect-pean" (one stack every 1 s): only when
    * Tự ăn đậu is on and the bag holds no more than the reserve, never while Cho đậu is on (it fills the chest).
    */
   private static void takeStep(Char me, int bag, long now) {
      if (!takeWanted(TileMap.mapID == me.cgender + 21, eat, donate, bag, reserve, now - takeAt)) {
         return;
      }

      Item[] box = me.arrItemBox;
      for (int i = 0; box != null && i < box.length && i < 30; i++) {
         if (box[i] != null && box[i].template != null && box[i].template.type == 6) {
            Service.gI().getItem(Panel.BOX_BAG, (byte)i); // the chest panel's "Lấy" on this slot
            takeAt = now;
            state = "lấy đậu từ rương";
            return;
         }
      }
   }

   /** Whether to take a bean stack out of the chest now. Pure. */
   static boolean takeWanted(boolean home, boolean eat, boolean donate, int bag, int reserve, long sinceLast) {
      return home && eat && !donate && bag <= reserve && sinceLast >= TAKE_GAP_MS;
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

      if (now - lastDonateAt < DONATE_GAP_MS || !nro.hook.item.StashTrip.idle()) {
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


   static boolean low(long v, long full, int pct) {
      return pct > 0 && full > 0L && v * 100L / full < pct;
   }

   /**
    * MOD DP 250's rule (AutoPean.Update): eat when HP is under its number, or KI under its number, or HP under its
    * percentage, or KI under its percentage; a threshold of 0 is off. Pure.
    */
   static boolean needs(long hp, long hpFull, long mp, long mpFull, long hpMin, long mpMin, int hpPct, int mpPct) {
      return hpMin > 0L && hpFull > 0L && hp < hpMin || mpMin > 0L && mpFull > 0L && mp < mpMin || low(hp, hpFull, hpPct)
         || low(mp, mpFull, mpPct);
   }

   public static final String[] KEYS = {"eatbean", "eatpct", "eatmppct", "eathp", "eatmp", "petpct", "petmppct", "pethp",
      "petmp", "beanreserve", "thudau", "xindau", "chodau"};

   public static String get(String key) {
      if (key.equals("eatbean")) return Values.bool(eat);
      if (key.equals("eatpct")) return String.valueOf(masterPct);
      if (key.equals("eatmppct")) return String.valueOf(masterMpPct);
      if (key.equals("eathp")) return String.valueOf(masterHp);
      if (key.equals("eatmp")) return String.valueOf(masterMp);
      if (key.equals("petpct")) return String.valueOf(petPct);
      if (key.equals("petmppct")) return String.valueOf(petMpPct);
      if (key.equals("pethp")) return String.valueOf(petHp);
      if (key.equals("petmp")) return String.valueOf(petMp);
      if (key.equals("beanreserve")) return String.valueOf(reserve);
      if (key.equals("thudau")) return Values.bool(harvest);
      if (key.equals("xindau")) return Values.bool(ask);
      return Values.bool(donate);
   }

   public static String set(String key, String value) {
      boolean on = Values.on(value);
      if (key.equals("eatbean")) {
         eat = on;
      } else if (key.equals("eatpct")) {
         masterPct = Values.clamp(value, 0, 100);
      } else if (key.equals("eatmppct")) {
         masterMpPct = Values.clamp(value, 0, 100);
      } else if (key.equals("eathp")) {
         masterHp = Values.clamp(value, 0, Integer.MAX_VALUE);
      } else if (key.equals("eatmp")) {
         masterMp = Values.clamp(value, 0, Integer.MAX_VALUE);
      } else if (key.equals("petpct")) {
         petPct = Values.clamp(value, 0, 100);
      } else if (key.equals("petmppct")) {
         petMpPct = Values.clamp(value, 0, 100);
      } else if (key.equals("pethp")) {
         petHp = Values.clamp(value, 0, Integer.MAX_VALUE);
      } else if (key.equals("petmp")) {
         petMp = Values.clamp(value, 0, Integer.MAX_VALUE);
      } else if (key.equals("beanreserve")) {
         reserve = Values.clamp(value, 0, 999);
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
      return eat ? bag > reserve : bag > 0;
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
