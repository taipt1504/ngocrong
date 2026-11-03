package nro.hook.ui;

/**
 * Number text of the new HUD (docs/design/client-ui.md 3.2.1): short amounts (1,2Tr, 820K), the level percent with
 * two decimals, buff times. Pure; the HUD calls these only when the value changed, never per frame.
 */
public final class UiFormat {
   private static final String[] SMALL = new String[100];

   private UiFormat() {
   }

   /** 0..999 as is, then K / Tr / Tỷ with one decimal below 100 of the unit (",0" dropped), whole above: 1,2Tr, 45,3K, 820K. */
   public static String compact(long v) {
      if (v < 0L) {
         return "-" + compact(-v);
      }

      if (v < 1000L) {
         return String.valueOf(v);
      }

      long unit;
      String name;
      if (v < 1000000L) {
         unit = 1000L;
         name = UiStrings.THOUSAND;
      } else if (v < 1000000000L) {
         unit = 1000000L;
         name = UiStrings.MILLION;
      } else {
         unit = 1000000000L;
         name = UiStrings.BILLION;
      }

      long whole = v / unit;
      if (whole >= 100L) {
         return whole + name;
      }

      long tenth = v % unit * 10L / unit;
      return tenth == 0L ? whole + name : whole + "," + tenth + name;
   }

   /** Char.cLevelPercent (0..10000) as 45,32%. */
   public static String percent2(long x100) {
      if (x100 < 0L) {
         x100 = 0L;
      }

      long r = x100 % 100L;
      return x100 / 100L + (r < 10L ? ",0" : ",") + r + "%";
   }

   /** A buff's time left: 12:00, 3:12 from a minute up, 45s under. */
   public static String clock(int secs) {
      if (secs < 0) {
         secs = 0;
      }

      if (secs < 60) {
         return secs + "s";
      }

      int s = secs % 60;
      return secs / 60 + (s < 10 ? ":0" : ":") + s;
   }

   /** An item's time left in minutes, whole units rounded down: 45p under an hour, 11g under a day, 3n from a day up. */
   public static String left(int minutes) {
      if (minutes < 60) {
         return Math.max(0, minutes) + UiStrings.MINUTES;
      }

      return minutes < 1440 ? minutes / 60 + UiStrings.HOURS : minutes / 1440 + UiStrings.DAYS;
   }

   /** Seconds left of ms, rounded up: 4001 ms -> 5. */
   public static int ceilSecs(long ms) {
      return ms <= 0L ? 0 : (int)((ms + 999L) / 1000L);
   }

   /** 0..99 as text, made once each (the cooldown seconds every frame); other values as String.valueOf. */
   public static String small(int n) {
      if (n < 0 || n >= SMALL.length) {
         return String.valueOf(n);
      }

      String s = SMALL[n];
      if (s == null) {
         s = String.valueOf(n);
         SMALL[n] = s;
      }

      return s;
   }

   /** Filled length of a bar w long for value of full, 0..w (full <= 0: empty). */
   public static int fill(long value, long full, int w) {
      if (full <= 0L || value <= 0L || w <= 0) {
         return 0;
      }

      if (value >= full) {
         return w;
      }

      return (int)(value * w / full);
   }
}
