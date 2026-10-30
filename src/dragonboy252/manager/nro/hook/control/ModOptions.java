package nro.hook.control;

import nro.hook.core.Values;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoChat;
import nro.mod.auto.AutoFlag;
import nro.mod.auto.AutoHealNamek;
import nro.mod.auto.AutoKaioken;
import nro.mod.auto.AutoUseBuffItems;
import nro.mod.auto.CustomBackground;
import nro.mod.auto.HideObjects;
import nro.mod.auto.LockPlayer;
import nro.mod.auto.PetHelper;
import nro.model.Char;
import nro.screen.GameScr;

/**
 * Settings of the mod's features that only had an in-game form or chat command before the in-game menu was removed
 * (boss, Kaioken, pick, TTNL, Namek heal, anti-PK flag, auto chat, follow a char, hide players, pet call, position
 * lock, background, item list). The Control Manager is the only place they are set; nothing is kept in RMS.
 * Game thread only.
 */
final class ModOptions {
   static final String[] KEYS = {
      "bossnames", "bosshp", "bosszone", "bossmode", "bossnotice",
      "kokmode", "koktarget", "kokmove", "kokmobs",
      "pickmode", "pickmove", "pickids", "nopickids",
      "ttnlmode", "ttnlpct", "ahsnm", "ahsnmmode", "ahsnmpct",
      "cflag", "atc", "atcmode", "atctext", "atcdelay", "gsm", "gsmname",
      "annguoi", "tdhs", "petcallhit", "kvt", "bg", "bgpath", "bgcolor", "itemlist", "xmapdelay", "checklag",
      // done by the manager (back to the old zone after a drop, on/off schedule): only echoed here
      "sz", "onoff", "offat", "onat"
   };

   /** "checklag" (the mod's LagChecker): no potential gained for this long counts as a stuck connection. */
   private static final long LAG_MS = 60000L;
   private static boolean checkLag;
   private static long tnSeen = -1L;
   private static long tnSeenAt;

   /**
    * The last value the manager set per key, reported back as is: nothing in game changes these settings any more
    * (no menu, no chat command), and the manager compares the text it sent.
    */
   private static final java.util.Hashtable values = new java.util.Hashtable();
   /** Name of the char "gsm" follows, until it is seen in a map and its id is known. */
   private static String followName = "";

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
      } else if (key.equals("bosshp")) {
         TaiptMod.bossHpLimit = Values.clamp(value, 1, Integer.MAX_VALUE);
      } else if (key.equals("bosszone")) {
         TaiptMod.bossZoneOrder = (byte)Values.clamp(value, 0, 2);
      } else if (key.equals("bossmode")) {
         TaiptMod.attackBossMode = (byte)Values.clamp(value, 0, 1);
      } else if (key.equals("bossnotice")) {
         TaiptMod.filterBossNoticeMode = (byte)(on ? 0 : 1); // the mod's 0 = filter on
      } else if (key.equals("kokmode")) {
         TaiptMod.kaiokenMode = (byte)Values.clamp(value, 0, 1);
      } else if (key.equals("koktarget")) {
         TaiptMod.kaiokenTargetMode = (byte)Values.clamp(value, 0, 1);
      } else if (key.equals("kokmove")) {
         TaiptMod.kaiokenMoveType = (byte)Values.clamp(value, 0, 2);
      } else if (key.equals("kokmobs")) {
         AutoKaioken.targetTemplates = Values.parseIds(value);
      } else if (key.equals("pickmode")) {
         TaiptMod.autoPickMode = (byte)Values.clamp(value, 0, 1);
      } else if (key.equals("pickmove")) {
         TaiptMod.autoPickMoveType = (byte)Values.clamp(value, 0, 2);
      } else if (key.equals("pickids")) {
         TaiptMod.pickItemIds = ids(value);
      } else if (key.equals("nopickids")) {
         TaiptMod.ignoreItemIds = ids(value);
      } else if (key.equals("ttnlmode")) {
         TaiptMod.ttnlMode = (byte)Values.clamp(value, 0, 1);
      } else if (key.equals("ttnlpct")) {
         TaiptMod.ttnlHpMpPercent = Values.clamp(value, 1, 99);
      } else if (key.equals("ahsnm")) {
         AutoHealNamek.isEnabled = on;
      } else if (key.equals("ahsnmmode")) {
         TaiptMod.namekReviveMode = (byte)Values.clamp(value, 0, 1);
      } else if (key.equals("ahsnmpct")) {
         TaiptMod.namekReviveHpMpPercent = Values.clamp(value, 1, 99);
      } else if (key.equals("cflag")) {
         AutoFlag.isEnabled = on;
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
      } else if (key.equals("gsmname")) {
         followName = value.trim();
         LockPlayer.lockedCharId = -1;
      } else if (key.equals("gsm")) {
         LockPlayer.enabled = on;
         if (!on) {
            LockPlayer.lockedCharId = -1;
         }
      } else if (key.equals("annguoi")) {
         HideObjects.hideChar = on;
      } else if (key.equals("tdhs")) {
         HideObjects.hideTdhs = on;
      } else if (key.equals("petcallhit")) {
         int mode = Values.clamp(value, 0, 2);
         PetHelper.isAttackOnPetCall = mode > 0; // mode 0 of the mod (nearest mob) is PetKeeper's "petcall"
         PetHelper.petCallAttackMode = mode;
      } else if (key.equals("kvt")) {
         PetHelper.isLockPosition = on;
         if (on) {
            PetHelper.lockX = Char.myCharz().cx;
            PetHelper.lockY = Char.myCharz().cy;
            PetHelper.lockMapId = nro.map.TileMap.mapID;
         }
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
      } else if (key.equals("xmapdelay")) {
         TaiptMod.xmapDelay = Values.clamp(value, 500, 10000);
      } else if (key.equals("checklag")) {
         checkLag = on;
         tnSeenAt = System.currentTimeMillis();
         tnSeen = -1L;
      }

      return "ok";
   }

   /** "gsm" by name: the id is learnt the first time the char is in the map with us (LockPlayer works by id). */
   static void tick() {
      long now = System.currentTimeMillis();
      if (checkLag && nro.hook.farm.FarmEngine.running()) {
         // only while Tàn sát v2 runs: standing in town gains nothing and would relogin every minute
         long tn = Char.myCharz().cTiemNang;
         if (tn != tnSeen) {
            tnSeen = tn;
            tnSeenAt = now;
         } else if (now - tnSeenAt >= LAG_MS) {
            // what the mod did: drop the connection; the manager's auto login logs in again
            tnSeen = -1L;
            nro.net.Session_ME.gI().close();
            return;
         }
      } else {
         tnSeen = -1L; // a new start is timed from its first frame
      }

      if (LockPlayer.enabled && LockPlayer.lockedCharId == -1 && followName.length() > 0) {
         for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
            Char c = (Char)GameScr.vCharInMap.elementAt(i);
            if (c != null && c.cName != null && c.cName.equalsIgnoreCase(followName)) {
               LockPlayer.lockedCharId = c.charID;
               break;
            }
         }
      }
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
