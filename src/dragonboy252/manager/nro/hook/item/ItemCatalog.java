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

   /** Template ids of the items lying in the map now, "a,b,c" (the manager learns what can be picked up). */
   public static String ground() {
      StringBuffer b = new StringBuffer();
      for (int i = 0; i < nro.screen.GameScr.vItemMap.size(); i++) {
         nro.model.ItemMap it = (nro.model.ItemMap)nro.screen.GameScr.vItemMap.elementAt(i);
         if (it != null && it.template != null) {
            if (b.length() > 0) b.append(',');
            b.append(it.template.id);
         }
      }

      return b.toString();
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

   /** Icon ids the manager asked for, and what the game thread read for them (empty: the game has none). */
   private static final java.util.Vector wanted = new java.util.Vector();
   private static final java.util.Hashtable read = new java.util.Hashtable();

   /**
    * For the manager's thread: the icon's PNG once the game thread read it from RMS, byte[0] when the game has not saved
    * it, null while it is not read yet (the id is queued). Nothing is asked of the server: the server answers only about
    * a hundred icon requests per login (s109-s111), and those are for what the game itself paints. Icons the game
    * fetched are saved in RMS (Controller REQUEST_ICON) and come to the manager from there.
    */
   public static synchronized byte[] icon(int iconId) {
      Integer k = new Integer(iconId);
      byte[] b = (byte[])read.remove(k);
      if (b == null && !wanted.contains(k)) wanted.addElement(k);
      return b;
   }

   /** Icon probe (research only, "act iconprobe gapMs,id,id..."): one stock icon request every gapMs. */
   private static final java.util.Vector probe = new java.util.Vector();
   private static long probeGap = 2000L;
   private static long probeAt;
   private static int probeSent;
   private static int probeRecvAtStart = -1;
   private static String probeLog = "";

   public static void startProbe(String arg) {
      int[] p = nro.hook.core.Values.parseIds(arg);
      probe.removeAllElements();
      probeGap = p.length > 0 ? p[0] : 2000L;
      for (int i = 1; i < p.length; i++) probe.addElement(new Integer(p[i]));
      probeSent = 0;
      probeRecvAtStart = recv();
      probeLog = "";
   }

   private static int recv() {
      return nro.net.Controller.gI() != null ? (int)nro.net.Controller.gI().iconReceivedCount : -1;
   }

   public static String probeState() {
      return probeRecvAtStart < 0 ? "" : "sent " + probeSent + ", answered " + (recv() - probeRecvAtStart) + probeLog;
   }

   private static void probeStep(long now) {
      if (probe.isEmpty() || now - probeAt < probeGap) return;
      Integer id = (Integer)probe.elementAt(0);
      probe.removeElementAt(0);
      probeAt = now;
      probeSent++;
      nro.net.Service.gI().requestIcon(id.intValue());
      probeLog = probeLog + " " + id + "@" + (recv() - probeRecvAtStart);
   }

   /** Game thread: reads a few queued icons from RMS. */
   public static void tick() {
      probeStep(System.currentTimeMillis());
      for (int n = 0; n < 10; n++) {
         Integer k;
         synchronized (ItemCatalog.class) {
            if (wanted.isEmpty()) return;
            k = (Integer)wanted.elementAt(0);
            wanted.removeElementAt(0);
         }

         byte[] b = Rms.loadRMS(mGraphics.zoomLevel + "Small" + k.intValue());
         synchronized (ItemCatalog.class) {
            read.put(k, b != null ? b : new byte[0]);
         }
      }
   }
}
