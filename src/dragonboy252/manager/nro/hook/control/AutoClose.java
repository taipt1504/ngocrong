package nro.hook.control;

import java.util.Calendar;
import java.util.Hashtable;

import nro.hook.core.EventBus;
import nro.hook.core.Values;
import nro.model.Char;

/**
 * "Cài Đặt Thoát Game" of MOD DP 250 (AutoClose, docs/research/moddp250/04 section 5): leave the game when the pet's
 * power passes a number (closepet, in millions, 0 = off), after N minutes online in this session (closeonline), at a clock time
 * "HH:MM" (closeat: within that hour, from that minute on, as DP), or when the server says "Hệ thống sẽ bảo trì sau"
 * (closemaint). DP quits the whole client; here one emulator holds many accounts, so the hook reports "quit" with the
 * reason and the manager logs this account out, and auto login does not bring it back. Checked every 1 s. Game thread
 * only.
 */
public final class AutoClose {
   public static final String[] KEYS = {"closepet", "closeonline", "closeat", "closemaint"};
   static final long CHECK_MS = 1000L;
   static final String MAINTENANCE = "hệ thống sẽ bảo trì";

   private static long petPower;
   private static int onlineMin;
   private static String at = "";
   private static boolean maint;

   private static long inGameSince = -1L;
   private static long checkedAt;
   private static boolean maintSeen;
   private static boolean wired;
   private static String quit = "";

   private AutoClose() {
   }

   /**
    * Why to leave now, "" to stay. Pure.
    * @param hour   the clock's hour now (0-23), minute its minute
    * @param atHour the "HH:MM" hour (-1 off), atMinute its minute
    */
   static String reason(long petPowerGoal, long petPowerNow, boolean havePet, int onlineMinGoal, long onlineMs, int atHour,
      int atMinute, int hour, int minute, boolean maintOn, boolean maintSeen) {
      if (petPowerGoal > 0L && havePet && petPowerNow >= petPowerGoal) {
         return "sức mạnh đệ đạt " + petPowerGoal;
      }

      if (onlineMinGoal > 0 && onlineMs > onlineMinGoal * 60000L) {
         return "online quá " + onlineMinGoal + " phút";
      }

      if (atHour >= 0 && hour == atHour && minute >= atMinute) {
         return "tới mốc " + atHour + ":" + (atMinute < 10 ? "0" : "") + atMinute;
      }

      if (maintOn && maintSeen) {
         return "server báo bảo trì";
      }

      return "";
   }

   /** "HH:MM" (or "H") to {hour, minute}; {-1, 0} when empty or malformed. Pure. */
   static int[] parseAt(String v) {
      String t = v == null ? "" : v.trim();
      if (t.length() == 0) {
         return new int[] {-1, 0};
      }

      int colon = t.indexOf(':');
      try {
         int h = Integer.parseInt((colon < 0 ? t : t.substring(0, colon)).trim());
         int m = colon < 0 ? 0 : Integer.parseInt(t.substring(colon + 1).trim());
         if (h < 0 || h > 23 || m < 0 || m > 59) {
            return new int[] {-1, 0};
         }

         return new int[] {h, m};
      } catch (NumberFormatException e) {
         return new int[] {-1, 0};
      }
   }

   /** Any server line (notice, running text): the maintenance notice counts. */
   public static void onText(String text) {
      if (text != null && text.toLowerCase().indexOf(MAINTENANCE) >= 0) {
         maintSeen = true;
      }
   }

   public static void tick() {
      if (!wired) {
         wired = true;
         EventBus.listen(EventBus.SERVER_TEXT, new EventBus.Listener() {
            public void on(EventBus.Event e) {
               onText(String.valueOf(e.obj));
            }
         });
      }

      long now = System.currentTimeMillis();
      if (inGameSince < 0L) {
         inGameSince = now;
      }

      if (quit.length() > 0 || now - checkedAt < CHECK_MS || petPower <= 0L && onlineMin <= 0 && at.length() == 0 && !maint) {
         return;
      }

      checkedAt = now;
      Calendar c = Calendar.getInstance();
      int[] hm = parseAt(at);
      Char me = Char.myCharz();
      quit = reason(petPower, me.havePet ? Char.myPetz().cPower : 0L, me.havePet, onlineMin, now - inGameSince, hm[0], hm[1],
         c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), maint, maintSeen);
      if (quit.length() > 0) {
         System.out.println("[autoclose] " + now + " thoát game: " + quit);
      }
   }

   /** Whether the pet's power is read: then its info is asked for. */
   public static boolean wantsPetInfo() {
      return petPower > 0L;
   }

   /** Logged out: the next session counts its own minutes and notices. */
   public static void offline() {
      inGameSince = -1L;
      maintSeen = false;
      quit = "";
   }

   public static String get(String key) {
      if (key.equals("closepet")) return String.valueOf(petPower / 1000000L);
      if (key.equals("closeonline")) return String.valueOf(onlineMin);
      if (key.equals("closeat")) return at;
      return Values.bool(maint);
   }

   public static String set(String key, String value) {
      if (key.equals("closepet")) {
         petPower = Values.clamp(value, 0, 2000000) * 1000000L; // millions, as petgoal
      } else if (key.equals("closeonline")) {
         onlineMin = Values.clamp(value, 0, 100000);
      } else if (key.equals("closeat")) {
         at = value == null ? "" : value.trim();
      } else {
         maint = Values.on(value);
      }

      return "ok";
   }

   public static void report(Hashtable h) {
      if (quit.length() > 0) {
         h.put("quit", quit);
      }
   }
}
