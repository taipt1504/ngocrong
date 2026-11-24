package nro.hook.ui;

import nro.GameCanvas;
import nro.hook.control.ModEdits;
import nro.hook.item.EquipSet;
import nro.hook.item.ItemRepeat;
import nro.hook.item.SellGold;
import nro.model.Item;
import nro.model.ItemOption;
import nro.net.Service;
import nro.screen.GameScr;
import nro.ui.Command;
import nro.ui.IActionListener;
import nro.ui.InputDlg;
import nro.util.MyVector;

/**
 * MOD DP 250's rows on the game's item menus (NewPanel.csw / ctf, docs/research/moddp250/03 section 2): on a bag item
 * "Auto sử dụng" (by time, by count, advanced) or "Ngừng Auto", on gear "Set 1" / "Set 2" (add or take out, the
 * "Sử Dụng Nhanh" sets), on a gold bar "Bán nhanh" (Auto Sell Gold), on any item "Fake chỉ số" (its options rewritten
 * on this screen only, nothing sent); on a shop item "Mua nhiều" (N buys, one every 1.05 s, as many taps). A setting
 * a row changes goes through ModEdits. Game thread only.
 */
public final class ItemMenu implements IActionListener {
   static final int AUTO = 1;
   static final int AUTO_TIME = 2;
   static final int AUTO_COUNT = 3;
   static final int AUTO_ADVANCED = 4;
   static final int STOP = 5;
   static final int SET = 6;
   static final int SELL = 7;
   static final int FAKE = 8;
   static final int BUY_MANY = 9;
   static final int INPUT_OK = 10;
   static final long BUY_GAP_MS = 1050L;

   private static final ItemMenu LISTENER = new ItemMenu();
   private static InputDlg input;
   /** What the open input box is for: {action, item}. */
   private static Object[] asking;
   /** Mua nhiều: template, price type (0 vàng, 1 ngọc), buys left, next buy. */
   private static int buyTemplate;
   private static int buyType;
   private static int buysLeft;
   private static long buyAt;

   private ItemMenu() {
   }

   /** Panel.doFireInventory, before the menu opens: DP's rows for this bag or body item. */
   public static void bag(MyVector rows, Item it) {
      if (it == null || it.template == null) {
         return;
      }

      int id = it.template.id;
      if (id == 457 || id == 2032) {
         rows.addElement(new Command("Bán nhanh\n" + (SellGold.on() ? "ON" : "OFF"), LISTENER, SELL, it));
      }

      if (it.isTypeBody()) {
         String sig = EquipSet.signature(it);
         for (int n = 0; n < 2; n++) {
            boolean in = (";" + EquipSet.set(n) + ";").indexOf(";" + sig + ";") >= 0;
            rows.addElement(new Command((in ? "Xoá khỏi" : "Thêm vào") + "\nSet " + (n + 1), LISTENER, SET, new Object[] {it,
               new Integer(n)}));
         }
      } else if (ItemRepeat.running(id)) {
         rows.addElement(new Command("Ngừng\nAuto", LISTENER, STOP, it));
      } else {
         rows.addElement(new Command("Auto\nsử dụng", LISTENER, AUTO, it));
      }

      rows.addElement(new Command("Fake\nchỉ số", LISTENER, FAKE, it));
   }

   /** Panel's shop item menu: "Mua nhiều" beside the stock buy rows. */
   public static void shop(MyVector rows, Item it) {
      if (it == null || it.template == null || it.buyCoin <= 0 && it.buyGold <= 0) {
         return;
      }

      rows.addElement(new Command("Mua nhiều\n" + (it.buyGold > 0 ? it.buyGold + " ngọc/1" : it.buyCoin + " vàng/1"),
         LISTENER, BUY_MANY, it));
   }

   /** Every frame: the next buy of "Mua nhiều". */
   public static void tick() {
      long now = System.currentTimeMillis();
      if (buysLeft > 0 && now >= buyAt) {
         if (!GameCanvas.panel.isShow || Item.getEmptyBagSlotCount() == 0 && Item.findBagIndexByTemplateId((short)buyTemplate) < 0) {
            buysLeft = 0; // the shop closed or the bag is full, as DP stops
            return;
         }

         Service.gI().buyItem((byte)buyType, buyTemplate, 0);
         buysLeft--;
         buyAt = now + BUY_GAP_MS;
      }
   }

   /** "optId-param,optId-param" of an item's options (DP's Item.cbk). Pure on the item. */
   static String options(Item it) {
      StringBuffer b = new StringBuffer();
      for (int i = 0; it.itemOption != null && i < it.itemOption.length; i++) {
         ItemOption o = it.itemOption[i];
         if (o != null && o.optionTemplate != null) {
            b.append(b.length() > 0 ? "," : "").append(o.optionTemplate.id).append('-').append(o.param);
         }
      }

      return b.toString();
   }

   /** {optId, param} pairs of "optId-param,..." (a malformed pair is skipped). Pure. */
   static int[][] parseOptions(String text) {
      String[] parts = ModMenu.split(text, ',');
      int[][] out = new int[parts.length][];
      int n = 0;
      for (int i = 0; i < parts.length; i++) {
         String p = parts[i].trim();
         int dash = p.indexOf('-', 1);
         try {
            if (dash > 0) {
               out[n++] = new int[] {Integer.parseInt(p.substring(0, dash).trim()), Integer.parseInt(p.substring(dash + 1).trim())};
            }
         } catch (NumberFormatException e) {
            // skipped
         }
      }

      int[][] r = new int[n][];
      System.arraycopy(out, 0, r, 0, n);
      return r;
   }

   private static void ask(String info, int action, Object item, String start) {
      if (input == null) {
         input = new InputDlg();
      }

      asking = new Object[] {new Integer(action), item};
      input.show(info, new Command("OK", LISTENER, INPUT_OK, null), 0);
      input.tfInput.setText(start);
   }

   public void perform(int idAction, Object p) {
      try {
         act(idAction, p);
      } catch (Throwable t) {
         GameScr.info1.addInfo("Lỗi: " + t, 0);
      }
   }

   private static void act(int idAction, Object p) {
      if (idAction == AUTO) {
         MyVector rows = new MyVector();
         rows.addElement(new Command("Theo\nthời gian", LISTENER, AUTO_TIME, p));
         rows.addElement(new Command("Theo\nsố lượng", LISTENER, AUTO_COUNT, p));
         rows.addElement(new Command("Nâng cao", LISTENER, AUTO_ADVANCED, p));
         GameCanvas.menu.showMenu = false;
         GameCanvas.menu.startAt(rows);
      } else if (idAction == AUTO_TIME) {
         ask("Nhập delay (mili giây, tối thiểu 100)", AUTO_TIME, p, "1000");
      } else if (idAction == AUTO_COUNT) {
         ask("Nhập số lượng", AUTO_COUNT, p, "1");
      } else if (idAction == AUTO_ADVANCED) {
         ask("Số lượng sử dụng, delay (mili giây, tối thiểu 100)", AUTO_ADVANCED, p, "1, 1000");
      } else if (idAction == STOP) {
         ItemRepeat.stopItem(((Item)p).template.id);
      } else if (idAction == SET) {
         Object[] o = (Object[])p;
         int n = ((Integer)o[1]).intValue();
         ModEdits.edit("equipset" + (n + 1), EquipSet.toggleSet(n, EquipSet.signature((Item)o[0])));
         GameScr.info1.addInfo("Set " + (n + 1) + ": " + countOf(EquipSet.set(n)) + " món", 0);
      } else if (idAction == SELL) {
         ModEdits.edit("sellgold", SellGold.on() ? "0" : "1");
         GameScr.info1.addInfo("Auto Sell Gold: " + (SellGold.on() ? "ON" : "OFF"), 0);
      } else if (idAction == FAKE) {
         ask("Thay đổi chỉ số (optId-param, cách nhau dấu phẩy)", FAKE, p, options((Item)p));
      } else if (idAction == BUY_MANY) {
         ask("Nhập số lượng mua", BUY_MANY, p, "1");
      } else if (idAction == INPUT_OK) {
         String v = input.tfInput.getText().trim();
         GameCanvas.currentDialog = null;
         Object[] a = asking;
         asking = null;
         if (a != null) answer(((Integer)a[0]).intValue(), (Item)a[1], v);
      }
   }

   private static int countOf(String set) {
      return set.length() == 0 ? 0 : ModMenu.split(set, ';').length;
   }

   private static void answer(int action, Item it, String v) {
      int id = it.template.id;
      if (action == AUTO_TIME) {
         ItemRepeat.timed(id, Math.max(100, num(v, 1000)));
      } else if (action == AUTO_COUNT) {
         ItemRepeat.command(id + "," + Math.max(1, num(v, 1)) + ",100");
      } else if (action == AUTO_ADVANCED) {
         String[] p = ModMenu.split(v, ',');
         ItemRepeat.command(id + "," + Math.max(1, num(p[0], 1)) + "," + Math.max(100, p.length > 1 ? num(p[1], 100) : 100));
      } else if (action == FAKE) {
         int[][] o = parseOptions(v);
         ItemOption[] opts = new ItemOption[o.length];
         for (int i = 0; i < o.length; i++) opts[i] = new ItemOption(o[i][0], o[i][1]); // 22 / 23 become 6 / 7 x 1000
         it.itemOption = opts; // this screen only: nothing is sent, the server's next bag puts the real ones back
         GameScr.info1.addInfo("Đã đổi chỉ số hiển thị", 0);
      } else if (action == BUY_MANY) {
         buyTemplate = id;
         buyType = it.buyGold > 0 ? 1 : 0;
         buysLeft = Math.max(1, num(v, 1));
         buyAt = 0L;
      }
   }

   private static int num(String v, int def) {
      try {
         return Integer.parseInt(v.trim());
      } catch (Exception e) {
         return def;
      }
   }
}
