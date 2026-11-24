package nro.hook.control;

import nro.hook.core.Values;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoChat;
import nro.mod.auto.CustomBackground;
import nro.mod.auto.HideObjects;

/**
 * Settings of the mod's features that only had an in-game form or chat command before the in-game menu was removed
 * (boss names, pick lists, auto chat, hide players, background). The Control Manager is the only place they are set; nothing is kept in RMS.
 * Game thread only.
 */
final class ModOptions {
   static final String[] KEYS = {
      "bossnames",
      "pickids", "nopickids", "pickall", "pickothers",
      "atc", "atctext", "atcdelay", "atcw", "atcwtext", "atcwdelay", "atcwloa",
      "annguoi", "tdhs", "bg", "bgpath", "bgcolor"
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
         TaiptMod.bossNames = list(value).toLowerCase(); // lower case, as the names are compared (BossInfo.isWatchedBoss)
      } else if (key.equals("pickids")) {
         nro.hook.core.PickCore.setLists(Values.parseIds(value), null); // empty list: every item
      } else if (key.equals("nopickids")) {
         nro.hook.core.PickCore.setLists(null, Values.parseIds(value));
      } else if (key.equals("pickall")) {
         nro.hook.core.PickCore.pickAll = on; // Nhặt toàn map (MOD DP 250)
      } else if (key.equals("pickothers")) {
         nro.hook.core.PickCore.pickOthers = on; // Nhặt vật phẩm của người khác (MOD DP 250)
      } else if (key.equals("atc")) {
         AutoChat.MAP.isEnabled = on;
         if (on && AutoChat.MAP.content.length() == 0) {
            return "need:nội dung chat";
         }
      } else if (key.equals("atctext")) {
         AutoChat.MAP.content = lines(value);
         AutoChat.MAP.chatIndex = 0;
      } else if (key.equals("atcdelay")) {
         AutoChat.MAP.delayMs = Values.clamp(value, AutoChat.MAP_FLOOR_MS, 3600000);
      } else if (key.equals("atcw")) {
         AutoChat.WORLD.isEnabled = on;
         if (on && !AutoChat.worldLoa && AutoChat.WORLD.content.length() == 0) {
            return "need:nội dung chat thế giới";
         }
      } else if (key.equals("atcwtext")) {
         AutoChat.WORLD.content = lines(value);
         AutoChat.WORLD.chatIndex = 0;
      } else if (key.equals("atcwdelay")) {
         AutoChat.WORLD.delayMs = Values.clamp(value, AutoChat.WORLD_FLOOR_MS, 36000000);
      } else if (key.equals("atcwloa")) {
         AutoChat.worldLoa = on;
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
