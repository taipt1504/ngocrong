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
 * game's item templates as "id|type|iconId|name|timed" lines (timed: "1" when the description gives a length, "trong
 * vòng ... phút"), the bag as "templateId|quantity" lines, and an icon's image as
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
         String d = t.description != null ? t.description.toLowerCase() : "";
         boolean timed = d.indexOf("phút") >= 0 || d.indexOf("giây") >= 0 || d.indexOf("trong vòng") >= 0;
         b.append(t.id).append('|').append(t.type).append('|').append(t.iconID).append('|')
            .append(t.name.replace('\n', ' ').replace('|', '/')).append('|').append(timed ? '1' : '0');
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

   /** Icon ids the manager asked for, what the game thread read for them (empty: none), and those asked of the server. */
   private static final java.util.Vector wanted = new java.util.Vector();
   private static final java.util.Hashtable read = new java.util.Hashtable();
   private static final java.util.Hashtable askedAt = new java.util.Hashtable();
   private static final java.util.Hashtable checkedAt = new java.util.Hashtable();
   /** The server's answer is waited for this long before the icon counts as missing. */
   private static final long ASK_WAIT_MS = 15000L;
   /** At most this many icons asked of the server per second, like a panel scrolling through items. */
   private static final int ASK_PER_SECOND = 4;
   private static long askSecond;
   private static int askedThisSecond;

   /**
    * For the manager's thread: the icon's PNG once the game thread has it, byte[0] when the game cannot get it, null
    * while it is not there yet (the id is queued). Game data is only touched on the game thread.
    */
   public static synchronized byte[] icon(int iconId) {
      Integer k = new Integer(iconId);
      byte[] b = (byte[])read.remove(k);
      if (b == null && !wanted.contains(k)) wanted.addElement(k);
      return b;
   }

   /**
    * Game thread: icons the manager wants. One the game saved (RMS) is read at once; one it never had is fetched the
    * way the client fetches any icon it is about to paint (SmallImage.createImage: the stock icon request, whose
    * answer the game saves in RMS), a few per second, then read when the answer is in.
    */
   public static void tick() {
      long now = System.currentTimeMillis();
      if (now / 1000L != askSecond) {
         askSecond = now / 1000L;
         askedThisSecond = 0;
      }

      Integer[] ids;
      synchronized (ItemCatalog.class) {
         ids = new Integer[wanted.size()];
         wanted.copyInto(ids);
      }

      int reads = 0;
      for (int i = 0; i < ids.length && reads < 10; i++) {
         Integer k = ids[i];
         Long asked = (Long)askedAt.get(k);
         Long checked = (Long)checkedAt.get(k);
         if (asked != null && checked != null && now - checked.longValue() < 1000L) {
            continue; // waiting for the server: look in RMS once a second
         }

         reads++;
         checkedAt.put(k, new Long(now));
         byte[] b = Rms.loadRMS(mGraphics.zoomLevel + "Small" + k.intValue());
         if (b == null && asked == null) {
            if (askedThisSecond >= ASK_PER_SECOND || nro.gfx.SmallImage.imgNew == null
               || k.intValue() < 0 || k.intValue() >= nro.gfx.SmallImage.imgNew.length) {
               continue; // later, or never for an id the game has no slot for
            }

            if (nro.gfx.SmallImage.imgNew[k.intValue()] == null) {
               nro.gfx.SmallImage.createImage(k.intValue()); // the stock path: asks the server for this icon
               askedThisSecond++;
            }

            askedAt.put(k, new Long(now));
            continue;
         }

         if (b == null && now - asked.longValue() < ASK_WAIT_MS) {
            continue;
         }

         synchronized (ItemCatalog.class) {
            wanted.removeElement(k);
            read.put(k, b != null ? b : new byte[0]);
         }

         askedAt.remove(k);
         checkedAt.remove(k);
      }
   }
}
