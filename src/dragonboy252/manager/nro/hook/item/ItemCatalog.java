package nro.hook.item;

import java.util.Enumeration;

import nro.gfx.mGraphics;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemTemplate;
import nro.model.ItemTemplates;
import nro.util.Rms;

/**
 * What the manager shows items by (docs/control-manager/enhance-plan.md, item pickers, Auto item, quick view): the
 * game's item templates as "id|type|iconId|name" lines, the bag as "templateId|quantity" lines, and an icon's image as
 * the game keeps it in RMS. Read only: nothing is asked of the server.
 */
public final class ItemCatalog {
   private static String list = "";
   private static int listSize = -1;

   private ItemCatalog() {
   }

   /** Every item template the server sent, rebuilt when the table changes size (it arrives once per login). */
   public static String list() {
      int n = ItemTemplates.itemTemplate.size();
      if (n == listSize) {
         return list;
      }

      StringBuffer b = new StringBuffer();
      for (Enumeration e = ItemTemplates.itemTemplate.elements(); e.hasMoreElements(); ) {
         ItemTemplate t = (ItemTemplate)e.nextElement();
         if (t == null || t.name == null) {
            continue;
         }

         if (b.length() > 0) b.append('\n');
         b.append(t.id).append('|').append(t.type).append('|').append(t.iconID).append('|')
            .append(t.name.replace('\n', ' ').replace('|', '/'));
      }

      list = b.toString();
      listSize = n;
      return list;
   }

   /** The bag in slot order, "templateId|quantity" per filled slot. */
   public static String bag() {
      Item[] bag = Char.myCharz().arrItemBag;
      StringBuffer b = new StringBuffer();
      if (bag != null) {
         for (int i = 0; i < bag.length; i++) {
            if (bag[i] != null && bag[i].template != null) {
               if (b.length() > 0) b.append('\n');
               b.append(bag[i].template.id).append('|').append(bag[i].quantity);
            }
         }
      }

      return b.toString();
   }

   /** The icon image (PNG) the game saved after the server sent it; null when it never showed that icon. */
   public static byte[] icon(int iconId) {
      return Rms.loadRMS(mGraphics.zoomLevel + "Small" + iconId);
   }
}
