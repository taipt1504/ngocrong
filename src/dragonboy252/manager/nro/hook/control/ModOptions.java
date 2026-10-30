package nro.hook.control;

import nro.hook.core.Values;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoChat;
import nro.mod.auto.AutoHealNamek;
import nro.mod.auto.AutoUseBuffItems;
import nro.mod.auto.CustomBackground;
import nro.mod.auto.HideObjects;

/**
 * Settings of the mod's features that only had an in-game form or chat command before the in-game menu was removed
 * (boss names and notice, pick lists, Namek heal, auto chat, hide players, background, item list). The Control Manager is the only place they are set; nothing is kept in RMS.
 * Game thread only.
 */
final class ModOptions {
   static final String[] KEYS = {
      "bossnames", "bossnotice",
      "pickids", "nopickids",
      "ahsnm",
      "atc", "atcmode", "atctext", "atcdelay",
      "annguoi", "tdhs", "bg", "bgpath", "bgcolor", "itemlist"
   };

   /**
    * The last value the manager set per key, reported back as is: nothing in game changes these settings any more
    * (no menu, no chat command), and the manager compares the text it sent.
    */
   private static final java.util.Hashtable values = new java.util.Hashtable();

   private ModOptions() {
   }

   static String get(String key) {
      Object v = values.get(key);
      return v != null ? (String)v : "";
   }

   static String set(String key, String value) {
      values.put(key, value);
      boolean on = Values.on(value);
      if (key.equals("bossnames")) {
         TaiptMod.bossNames = list(value);
      } else if (key.equals("bossnotice")) {
         TaiptMod.filterBossNoticeMode = (byte)(on ? 0 : 1); // the mod's 0 = filter on
      } else if (key.equals("pickids")) {
         nro.hook.farm.FarmEngine.setPickLists(Values.parseIds(value), null);
         TaiptMod.pickItemIds = ids(value);
         TaiptMod.autoPickMode = (byte)(TaiptMod.pickItemIds.length() > 0 ? 1 : 0); // empty list: every item
      } else if (key.equals("nopickids")) {
         nro.hook.farm.FarmEngine.setPickLists(null, Values.parseIds(value));
         TaiptMod.ignoreItemIds = ids(value);
      } else if (key.equals("ahsnm")) {
         AutoHealNamek.isEnabled = on;
      } else if (key.equals("atc")) {
         AutoChat.isEnabled = on && TaiptMod.autoChatContent.length() > 0;
         if (on && !AutoChat.isEnabled) {
            return "need:nội dung chat";
         }
      } else if (key.equals("atcmode")) {
         TaiptMod.autoChatType = (byte)Values.clamp(value, 0, 1);
      } else if (key.equals("atctext")) {
         TaiptMod.autoChatContent = lines(value);
         AutoChat.chatIndex = 0;
      } else if (key.equals("atcdelay")) {
         TaiptMod.autoChatDelay = Values.clamp(value, 1000, 3600000);
      } else if (key.equals("annguoi")) {
         HideObjects.hideChar = on;
      } else if (key.equals("tdhs")) {
         HideObjects.hideTdhs = on;
      } else if (key.equals("bg")) {
         TaiptMod.backgroundMode = (byte)(on ? 0 : 1); // the mod's 0 = on
         if (on) {
            CustomBackground.loadImage();
            if (CustomBackground.bgImage == null) {
               return "need:ảnh nền đọc được";
            }
         }
      } else if (key.equals("bgpath")) {
         TaiptMod.backgroundImagePath = value.trim();
         CustomBackground.bgImage = null;
         if (TaiptMod.backgroundMode == 0) {
            CustomBackground.loadImage();
         }
      } else if (key.equals("bgcolor")) {
         TaiptMod.backgroundColor = Values.clamp(value, -1, 0xFFFFFF);
      } else if (key.equals("itemlist")) {
         AutoUseBuffItems.itemConfigList = list(value);
      }

      return "ok";
   }

   /** Manager lists are comma separated; the mod's are ';' separated. */
   private static String list(String csv) {
      StringBuffer b = new StringBuffer();
      java.util.Vector v = Values.parseNames(csv);
      for (int i = 0; i < v.size(); i++) {
         if (i > 0) b.append(';');
         b.append((String)v.elementAt(i));
      }

      return b.toString();
   }

   private static String ids(String csv) {
      int[] a = Values.parseIds(csv);
      StringBuffer b = new StringBuffer();
      for (int i = 0; i < a.length; i++) {
         if (i > 0) b.append(';');
         b.append(a[i]);
      }

      return b.toString();
   }

   /** Chat lines are separated by " | " in the manager (a line may hold commas). */
   private static String lines(String text) {
      StringBuffer b = new StringBuffer();
      int from = 0;
      while (from <= text.length()) {
         int bar = text.indexOf('|', from);
         String part = (bar < 0 ? text.substring(from) : text.substring(from, bar)).trim();
         if (part.length() > 0) {
            if (b.length() > 0) b.append(';');
            b.append(part);
         }

         if (bar < 0) break;
         from = bar + 1;
      }

      return b.toString();
   }
}
