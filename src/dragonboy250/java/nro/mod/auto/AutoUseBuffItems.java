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
   public static boolean isUnused;
   public static boolean isAutoGiapXen;
   public static int delayMs;
   public static long delayStartTime;
   public static boolean isAutoMayDo;
   public static boolean isAutoPorata;
   public static boolean isAutoBoHuyet;
   public static boolean isAutoBoKhi;
   public static boolean isAutoCuongNo;
   public static boolean isAutoAnDanh;
   public static boolean isDelaying;
   public static boolean isAutoKhauTrang;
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

      if (isAutoPorata) {
         updateAutoPorata();
      }

      if (isAutoCuongNo && !hasItemTime(2754) && GameCanvas.gameTick % 100 == 0) {
         int i = Item.findBagIndexByTemplateId((short)381);
         if (i != -1) {
            useItemAtIndex(i);
         }
      }

      if (isAutoBoHuyet && !hasItemTime(2755) && GameCanvas.gameTick % 100 == 0) {
         int j = Item.findBagIndexByTemplateId((short)382);
         if (j != -1) {
            useItemAtIndex(j);
         }
      }

      if (isAutoBoKhi && !hasItemTime(2756) && GameCanvas.gameTick % 100 == 0) {
         int k = Item.findBagIndexByTemplateId((short)383);
         if (k != -1) {
            useItemAtIndex(k);
         }
      }

      if (isAutoGiapXen && !hasItemTime(2757) && GameCanvas.gameTick % 100 == 0) {
         int l = Item.findBagIndexByTemplateId((short)384);
         if (l != -1) {
            useItemAtIndex(l);
         }
      }

      if (isAutoAnDanh && !hasItemTime(2760) && GameCanvas.gameTick % 100 == 0) {
         int i1 = Item.findBagIndexByTemplateId((short)385);
         if (i1 != -1) {
            useItemAtIndex(i1);
         }
      }

      if (isAutoKhauTrang && !hasItemTime(7149) && GameCanvas.gameTick % 100 == 0) {
         int j1 = Item.findBagIndexByTemplateId((short)764);
         if (j1 != -1) {
            useItemAtIndex(j1);
         }
      }

      if (isAutoMayDo && !hasItemTime(2758) && GameCanvas.gameTick % 100 == 0) {
         int k1 = Item.findBagIndexByTemplateId((short)379);
         if (k1 != -1) {
            useItemAtIndex(k1);
         }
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

   public static void updateAutoPorata() {
      if (!isDelayRunning() && !TaiptMod.isMeDead()) {
         if (TaiptMod.porataMode == 0
            && (
               Char.myCharz().cHP <= Char.myCharz().cHPFull * TaiptMod.porataHpMpPercent / 100L
                  || Char.myCharz().cMP <= Char.myCharz().cMPFull * TaiptMod.porataHpMpPercent / 100L
            )) {
            for (int i = 0; i < Char.myCharz().arrItemBag.length; i++) {
               Item item = Char.myCharz().arrItemBag[i];
               if (item != null && (item.template.id == 454 || item.template.id == 921)) {
                  Service.gI().useItem((byte)0, (byte)1, (byte)-1, item.template.id);
                  startDelay(1000);
                  return;
               }
            }
         }

         if (TaiptMod.porataMode == 1) {
            for (int j = 0; j < Char.myCharz().arrItemBag.length; j++) {
               Item item1 = Char.myCharz().arrItemBag[j];
               if (item1 != null && (item1.template.id == 454 || item1.template.id == 921)) {
                  Service.gI().useItem((byte)0, (byte)1, (byte)-1, item1.template.id);
                  startDelay(TaiptMod.porataDelay);
                  return;
               }
            }
         }
      }
   }
}
