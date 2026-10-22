package nro.mod.auto;

import nro.model.Char;
import nro.model.Item;
import nro.net.Service;

public class AutoDropFilteredItems {
   public static void useListedBagItems() {
      try {
         for (int i = 0; i < Char.myCharz().arrItemBag.length; i++) {
            Item item = Char.myCharz().arrItemBag[i];
            if (item != null && !Item.hasStarOption(item) && !Item.hasSetOption(item) && Item.isInSellList(String.valueOf(item.template.id))) {
               Service.gI().useItem((byte)1, (byte)1, (byte)i, (short)-1);
               Thread.sleep(250L);
            }

            Thread.sleep(500L);
         }
      } catch (Exception exception) {
      }
   }
}
