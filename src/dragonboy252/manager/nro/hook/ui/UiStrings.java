package nro.hook.ui;

/** Text of the new UI (docs/design/client-ui.md 3.4.2): one table, no strings written into the drawing code. */
public final class UiStrings {
   public static final String THOUSAND = "K";
   public static final String MILLION = "Tr";
   public static final String BILLION = "Tỷ";
   public static final String HP = "HP ";
   public static final String KI = "KI ";
   public static final String LEVEL = "Lv";
   public static final String ZONE = " K";
   /** before the zone change countdown: an estimate (the 5 s gap of ZoneCore), so "~" */
   public static final String ZONE_WAIT = " ~";
   public static final String BOSS = "Boss";
   public static final String BOSS_AT = " - ";
   public static final String DROP = "Rơi: ";
   public static final String HP_LOW = "HP thấp: ";
   /** an item's time left in a bag cell (UiItemCell): minutes, hours, days */
   public static final String MINUTES = "p";
   public static final String HOURS = "g";
   public static final String DAYS = "n";
   /** the end of a name cut to fit its row (tahoma_7 has no ellipsis glyph) */
   public static final String CUT = "..";

   private UiStrings() {
   }
}
