package nro.hook.combat;

import nro.hook.core.Values;
import nro.model.Char;

/**
 * Every per-planet skill list of the mod cards in one place (audit 2026-11-07 R1): Skill auto luyện tập (farmskill),
 * Skill được chọn (autoskill), Đóng băng skill (skilllock), Skill săn boss (bossskill), Đánh quái khi đệ gọi
 * (petcallskill). Each key is a family prefix and the planet's digit (0 Trái Đất, 1 Namek, 2 Xayda); the value is
 * template ids, comma separated, in order of preference. The features read their list from here and choose with
 * SkillPick. Game thread only.
 */
public final class SkillBook {
   public static final int FARM = 0;
   public static final int AUTO = 1;
   public static final int LOCK = 2;
   public static final int BOSS = 3;
   public static final int PETCALL = 4;
   /** The key prefix of each family, by index. */
   static final String[] PREFIX = {"farmskill", "autoskill", "skilllock", "bossskill", "petcallskill"};
   /** Before the manager sends anything: Namek's Tàn sát uses Liên hoàn (17), as the catalog's default. */
   private static final int[][][] DEFAULTS = {{new int[0], new int[] {17}, new int[0]}};

   private static final int[][][] lists = new int[PREFIX.length][3][];

   static {
      reset();
   }

   private SkillBook() {
   }

   /** Every list back to its default (a new game, and tests). */
   public static void reset() {
      for (int f = 0; f < PREFIX.length; f++) {
         for (int p = 0; p < 3; p++) {
            lists[f][p] = f < DEFAULTS.length ? DEFAULTS[f][p] : new int[0];
         }
      }
   }

   /** The family of a key ("farmskill2" -> FARM), -1 when the key is no skill list. Pure. */
   public static int family(String key) {
      for (int f = 0; f < PREFIX.length; f++) {
         if (key.startsWith(PREFIX[f]) && key.length() == PREFIX[f].length() + 1) {
            int p = key.charAt(key.length() - 1) - '0';
            if (p >= 0 && p < 3) return f;
         }
      }

      return -1;
   }

   private static int planet(String key) {
      return key.charAt(key.length() - 1) - '0';
   }

   public static String get(String key) {
      return Values.ids(lists[family(key)][planet(key)]);
   }

   public static String set(String key, String value) {
      lists[family(key)][planet(key)] = Values.parseIds(value);
      return "ok";
   }

   /** A family's list of one planet (index 0..2; another index reads 0). */
   public static int[] of(int family, int planet) {
      return lists[family][planet >= 0 && planet < 3 ? planet : 0];
   }

   /** A family's list for our character's planet. */
   public static int[] mine(int family) {
      return of(family, Char.myCharz().cgender);
   }
}
