package nro.hook.core;

/**
 * The old name of ZoneCore (FEATURES.md 4.5, P1.5), kept only for callers outside this change: the stamp in
 * Service.requestChangeZone and the HUD's zone wait (both pinned by the UI tests), work in progress elsewhere. New code
 * calls ZoneCore. Remove once nothing calls it. A join here asks as a hunter.
 */
public final class ZoneKeeper {
   private ZoneKeeper() {
   }

   /** Service.requestChangeZone's stamp (UiZoneTest pins this name there). */
   public static void sent(long now) {
      ZoneCore.sent(now);
   }

   public static long gapLeft(long now) {
      return ZoneCore.gapLeft(now);
   }

   public static boolean join(int zoneId) {
      return ZoneCore.join(zoneId, ZoneCore.HUNT);
   }

   public static void escape(int fromX) {
      ZoneCore.escape(fromX);
   }

   public static boolean busy() {
      return ZoneCore.busy();
   }

   public static String state() {
      return ZoneCore.state();
   }

   public static int takeFailedZone() {
      return ZoneCore.takeFailedZone();
   }
}
