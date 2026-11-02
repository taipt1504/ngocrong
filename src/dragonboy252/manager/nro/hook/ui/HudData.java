package nro.hook.ui;

/**
 * What the new HUD shows, as plain fields (docs/design/client-ui.md 3.2): Hud.gather copies them from the client's
 * own state each painted frame (Char, TileMap, GameScr; no request, no packet), the offline harness fills them with
 * made-up data. The widgets only read these, so they draw without the game. Game thread only. Text is built again
 * only when its value changed (the shown* fields).
 */
public final class HudData {
   public static final int MAX_BUFFS = 12;
   public static final int MAX_DOTS = 96;
   public static final int TARGET_NONE = 0;
   public static final int TARGET_MOB = 1;
   public static final int TARGET_CHAR = 2;
   public static final int TARGET_NPC = 3;
   /** standing on a waypoint: the stock "enter" hint, no bar */
   public static final int TARGET_ENTER = 4;
   public static final int DOT_MOB = 0;
   public static final int DOT_CHAR = 1;
   public static final int DOT_BOSS = 2;
   public static final int DOT_GATE = 3;
   public static final int DOT_ME = 4;

   // --- me ---
   public static long hp;
   public static long hpFull;
   /** stock dHP / dMP: the delayed bar, lowered in GameScr.update */
   public static long hpLag;
   public static long ki;
   public static long kiFull;
   public static long kiLag;
   public static int level;
   /** Char.cLevelPercent, 0..10000 */
   public static long expPct;
   /** the head's small image id, -1 none (offline) */
   public static int head = -1;

   // --- buffs (Char.vItemTime) ---
   public static int buffs;
   public static final int[] buffIcon = new int[MAX_BUFFS];
   public static final int[] buffSecs = new int[MAX_BUFFS];

   // --- target ---
   public static int targetKind;
   public static String targetName = "";
   public static boolean targetBoss;
   public static long targetHp;
   public static long targetHpFull;

   // --- map ---
   public static String mapName = "";
   public static int mapId = -1;
   public static int zone = -1;
   public static long zoneWaitMs;
   /** the map's tiles (TileMap.maps: 0 empty), tmw x tmh, and the map size in pixels */
   public static int[] tiles;
   public static int tilesW;
   public static int tilesH;
   public static int mapPxW;
   public static int mapPxH;
   /** bumped when tiles change: the minimap image is made again */
   public static int tilesVersion;
   public static int dots;
   public static final int[] dotX = new int[MAX_DOTS];
   public static final int[] dotY = new int[MAX_DOTS];
   public static final int[] dotKind = new int[MAX_DOTS];

   // --- text, built when the value changes ---
   private static long shownHp = -1L;
   private static long shownHpFull = -1L;
   private static long shownKi = -1L;
   private static long shownKiFull = -1L;
   private static int shownLevel = -1;
   private static long shownExp = -1L;
   private static long shownTargetHp = -1L;
   private static long shownTargetFull = -1L;
   private static String shownMap = null;
   private static int shownMapId = -2;
   private static int shownZone = -2;
   private static int shownWait = -1;
   private static final int[] shownBuff = new int[MAX_BUFFS];
   static String hpText = "";
   static String kiText = "";
   static String levelText = "";
   static String expText = "";
   static String targetHpText = "";
   static String zoneText = "";
   static final String[] buffText = new String[MAX_BUFFS];

   static {
      for (int i = 0; i < MAX_BUFFS; i++) {
         shownBuff[i] = -1;
         buffText[i] = "";
      }
   }

   private HudData() {
   }

   /** The texts whose value changed since the last frame; nothing is allocated when nothing changed. */
   static void texts() {
      if (hp != shownHp || hpFull != shownHpFull) {
         shownHp = hp;
         shownHpFull = hpFull;
         hpText = UiStrings.HP + UiFormat.compact(hp) + "/" + UiFormat.compact(hpFull);
      }

      if (ki != shownKi || kiFull != shownKiFull) {
         shownKi = ki;
         shownKiFull = kiFull;
         kiText = UiStrings.KI + UiFormat.compact(ki) + "/" + UiFormat.compact(kiFull);
      }

      if (level != shownLevel) {
         shownLevel = level;
         levelText = UiStrings.LEVEL + level;
      }

      if (expPct != shownExp) {
         shownExp = expPct;
         expText = UiFormat.percent2(expPct);
      }

      for (int i = 0; i < buffs; i++) {
         if (buffSecs[i] != shownBuff[i]) {
            shownBuff[i] = buffSecs[i];
            buffText[i] = UiFormat.clock(buffSecs[i]);
         }
      }

      if (targetHp != shownTargetHp || targetHpFull != shownTargetFull) {
         shownTargetHp = targetHp;
         shownTargetFull = targetHpFull;
         long pct = targetHpFull > 0L ? Math.min(100L, Math.max(0L, targetHp) * 100L / targetHpFull) : 0L;
         targetHpText = pct + "% " + UiFormat.compact(targetHp);
      }

      int wait = UiFormat.ceilSecs(zoneWaitMs);
      if (mapName != shownMap || mapId != shownMapId || zone != shownZone || wait != shownWait) {
         shownMap = mapName;
         shownMapId = mapId;
         shownZone = zone;
         shownWait = wait;
         zoneText = mapName + " [" + mapId + "]" + UiStrings.ZONE + zone + (wait > 0 ? UiStrings.ZONE_WAIT + wait + "s" : "");
      }
   }
}
