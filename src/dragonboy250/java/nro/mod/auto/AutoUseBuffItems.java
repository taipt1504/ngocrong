package nro.mod.auto;

import nro.GameCanvas;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemTime;
import nro.net.Service;
import nro.util.NinjaUtil;

public class AutoUseBuffItems {
   public static String itemConfigList = "";
   public static int delayMs;
   public static long delayStartTime;
   public static boolean isDelaying;
   public static boolean isAutoNho;

   public static boolean hasItemTime(int itemId) {
      return ItemTime.isExistItem(itemId);
   }

   public static boolean isDelayRunning() {
      boolean flag = isDelaying && System.currentTimeMillis() - delayStartTime >= delayMs;
      if (flag) {
         isDelaying = false;
      }

      return isDelaying;
   }

   public static void update() {
      if (isAutoNho) {
         updateAutoNho();
      }

      updateItemConfigList();
   }

   public static void useItemAtIndex(int index) {
      Service.gI().useItem((byte)0, (byte)1, (byte)index, (short)-1);
   }

   public static void updateItemConfigList() {
      if (itemConfigList != null && !itemConfigList.equals("") && !TaiptMod.isMeDead() && GameCanvas.gameTick % 100 == 0) {
         try {
            String[] astring = NinjaUtil.split(itemConfigList, ";");

            for (int i = 0; i < astring.length; i++) {
               String[] astring1 = NinjaUtil.split(astring[i], "-");
               if (astring1.length == 2) {
                  short short1 = Short.parseShort(astring1[0]);
                  int j = Integer.parseInt(astring1[1]);
                  if (!ItemTime.isExistItem(j)) {
                     int k = Item.findBagIndexByTemplateId(short1);
                     if (k != -1) {
                        useItemAtIndex(k);
                     }
                  }
               }
            }
         } catch (Exception exception) {
         }
      }
   }

   public static void startDelay(int delay) {
      isDelaying = true;
      delayStartTime = System.currentTimeMillis();
      delayMs = delay;
   }

   public static void updateAutoNho() {
      if (!isDelayRunning() && !TaiptMod.isMeDead()) {
         if (Char.myCharz().cStamina * 100 / Char.myCharz().cMaxStamina <= 10) {
            for (int i = 0; i < Char.myCharz().arrItemBag.length; i++) {
               Item item = Char.myCharz().arrItemBag[i];
               if (item != null && (item.template.id == 211 || item.template.id == 212)) {
                  Service.gI().useItem((byte)0, (byte)1, (byte)-1, item.template.id);
                  startDelay(1000);
                  return;
               }
            }
         }
      }
   }

}
