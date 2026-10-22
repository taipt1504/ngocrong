package nro.model;

import nro.GameCanvas;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.mod.TaiptMod;
import nro.mod.form.AutoPickSetupForm;
import nro.util.MyVector;
import nro.util.NinjaUtil;

public final class Item {
   public short iconSpec = -1;
   public byte buyType = -1;
   public boolean isBuySpec = false;
   public String reason = "";
   public int headTemp = -1;
   public int bodyTemp = -1;
   public int legTemp = -1;
   public int bagTemp = -1;
   public String nameNguoiKyGui = "";
   public int sys;
   public long powerRequire;
   public int playerId;
   public int compare;
   public int saleCoinLock;
   public boolean isExpires;
   public int quantilyToBuy;
   public int itemId;
   public MyVector options;
   public boolean isSelect;
   public int kiguiPrice;
   public boolean newItem;
   public int typeUI;
   public int buyGold;
   public boolean isLock;
   public int buyCoinLock;
   public byte isMe;
   public ItemOption[] itemOption;
   public int buyGoldLock;
   public int buySpec;
   public int indexUI;
   public int quantity;
   public int upgrade;
   public ItemTemplate template;
   public int buyCoin;

   public static int getEmptyBagSlotCount() {
      Item[] aitem = Char.myCharz().arrItemBag;
      int i = 0;

      for (int j = 0; j < aitem.length; j++) {
         if (aitem[j] == null) {
            i++;
         }
      }

      return i;
   }

   public static boolean isInNoPickList(String idText) {
      if (TaiptMod.ignoreItemIds != null && idText != null && !idText.equals("")) {
         String[] astring = NinjaUtil.split(TaiptMod.ignoreItemIds, ";");

         for (int i = 0; i < astring.length; i++) {
            if (astring[i].trim().equals(idText.trim())) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static int findBagIndexByTemplateId(short templateId) {
      for (int i = 0; i < Char.myCharz().arrItemBag.length; i++) {
         Item item = Char.myCharz().arrItemBag[i];
         if (item != null && item.template.id == templateId) {
            return i;
         }
      }

      return -1;
   }

   public static void addToNoPickList(String idText) {
      if (idText != null && !idText.trim().equals("") && !isInNoPickList(idText)) {
         if (TaiptMod.ignoreItemIds != null && !TaiptMod.ignoreItemIds.trim().equals("")) {
            TaiptMod.ignoreItemIds = TaiptMod.ignoreItemIds.trim() + ";" + idText.trim();
         } else {
            TaiptMod.ignoreItemIds = idText.trim();
         }

         AutoPickSetupForm.save();
      }
   }

   public static boolean isInPickList(String idText) {
      if (TaiptMod.pickItemIds != null && idText != null && !idText.equals("")) {
         String[] astring = NinjaUtil.split(TaiptMod.pickItemIds, ";");

         for (int i = 0; i < astring.length; i++) {
            if (astring[i].trim().equals(idText.trim())) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public final void getCompare() {
      this.compare = GameCanvas.panel.getCompare(this);
   }

   public static void removeFromNoPickList(String idText) {
      if (idText != null) {
         String[] astring = NinjaUtil.split(TaiptMod.ignoreItemIds, ";");
         String s = "";

         for (int i = 0; i < astring.length; i++) {
            String s1 = astring[i].trim();
            if (!s1.equals("") && !s1.equals(idText.trim())) {
               s = s + s1 + ";";
            }
         }

         if (s.endsWith(";")) {
            s = s.substring(0, s.length() - 1);
         }

         TaiptMod.ignoreItemIds = s;
         AutoPickSetupForm.save();
      }
   }

   public final void setPartTemp(int head, int body, int leg, int bag) {
      this.headTemp = head;
      this.bodyTemp = body;
      this.legTemp = leg;
      this.bagTemp = bag;
   }

   public static String getStarCount(Item item) {
      for (int i = 0; i < item.itemOption.length; i++) {
         String s = Integer.toString(item.itemOption[i].param);
         if (item.itemOption[i].optionTemplate.id == 107) {
            return s;
         }
      }

      return "0";
   }

   public static void paintItemIdName(mGraphics g, Item item, String suffix, int x, int y) {
      mFont.tahoma_7_green2.drawString(g, "[" + item.template.id + "] " + item.template.name + suffix, x + 5, y + 1, 0);
      mFont.tahoma_7b_red.drawString(g, getStarText(item), x + 110, y + 1, 0);
   }

   public static ItemOptionTemplate getOptionTemplate(ItemOption option) {
      return option.optionTemplate;
   }

   public static String getStarText(Item item) {
      return (item == null || item.template.type > 5) && item.template.type != 32 ? "" : getStarCount(item) + " sao";
   }

   public static boolean hasSetOption(Item item) {
      for (int i = 0; i < getItemOptions(item).length; i++) {
         ItemOption itemoption = getItemOptions(item)[i];
         if (getOptionTemplate(itemoption).id >= 127 && getOptionTemplate(itemoption).id <= 144) {
            return true;
         }
      }

      return false;
   }

   public final boolean isHaveOption(int id) {
      for (int i = 0; i < this.itemOption.length; i++) {
         ItemOption itemoption;
         if ((itemoption = this.itemOption[i]) != null && itemoption.optionTemplate.id == 87) {
            return true;
         }
      }

      return false;
   }

   public static boolean hasStarOption(Item item) {
      for (int i = 0; i < getItemOptions(item).length; i++) {
         if (getOptionTemplate(getItemOptions(item)[i]).id == 107) {
            return true;
         }
      }

      return false;
   }

   public static void addToPickList(String idText) {
      if (idText != null && !idText.trim().equals("") && !isInPickList(idText)) {
         if (TaiptMod.pickItemIds != null && !TaiptMod.pickItemIds.trim().equals("")) {
            TaiptMod.pickItemIds = TaiptMod.pickItemIds.trim() + ";" + idText.trim();
         } else {
            TaiptMod.pickItemIds = idText.trim();
         }

         AutoPickSetupForm.save();
      }
   }

   public static boolean isInSellList(String idText) {
      String[] astring = NinjaUtil.split(TaiptMod.filterItemIds, ";");

      for (int i = 0; i < astring.length; i++) {
         if (idText.equals(astring[i])) {
            return true;
         }
      }

      return false;
   }

   public static void removeFromPickList(String idText) {
      if (idText != null) {
         String[] astring = NinjaUtil.split(TaiptMod.pickItemIds, ";");
         String s = "";

         for (int i = 0; i < astring.length; i++) {
            String s1 = astring[i].trim();
            if (!s1.equals("") && !s1.equals(idText.trim())) {
               s = s + s1 + ";";
            }
         }

         if (s.endsWith(";")) {
            s = s.substring(0, s.length() - 1);
         }

         TaiptMod.pickItemIds = s;
         AutoPickSetupForm.save();
      }
   }

   public static Item findBagItemByTemplateId(short templateId) {
      for (int i = 0; i < Char.myCharz().arrItemBag.length; i++) {
         Item item = Char.myCharz().arrItemBag[i];
         if (item != null && item.template.id == templateId) {
            return item;
         }
      }

      return null;
   }

   public static ItemOption[] getItemOptions(Item item) {
      return item.itemOption;
   }

   public Item() {
      int[] aint1 = new int[]{
         0, 0, 0, 0, 600841, 600841, 667658, 667658, 3346944, 3346688, 4199680, 5052928, 3276851, 3932211, 4587571, 5046280, 6684682, 3359744
      };
      int[][] aint = new int[][]{
         {18687, 16869, 15052, 13235, 11161, 9344},
         {45824, 39168, 32768, 26112, 19712, 13056},
         {16744192, 15037184, 13395456, 11753728, 10046464, 8404992},
         {13500671, 12058853, 10682572, 9371827, 7995545, 6684800},
         {16711705, 15007767, 13369364, 11730962, 10027023, 8388621}
      };
      aint1 = new int[]{2, 1, 1, 1, 1, 1};
   }

   public final boolean isTypeBody() {
      return this.template.type >= 0 && this.template.type < 6
         || this.template.type == 32
         || this.template.type == 35
         || this.template.type == 11
         || this.template.type == 23;
   }
}
