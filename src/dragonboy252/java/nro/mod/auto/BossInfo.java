package nro.mod.auto;

import nro.mod.TaiptMod;
import nro.model.Char;
import nro.util.NinjaUtil;

public class BossInfo {
   public String bossName;
   public String mapName;
   public long time;

   public static boolean isBossChar(Char c) {
      return c != null && isBoss(c.cName, c.charID, c.isPet, c.isMiniPet);
   }

   /**
    * A server boss (FEATURES.md X20): a negative char id that is not a pet. Pets have negative ids too; Char sets isPet
    * and isMiniPet only when it paints the name, so the "$"/"#" name prefixes count as well. Players have positive ids,
    * whatever the case of their name.
    */
   public static boolean isBoss(String name, int charId, boolean pet, boolean miniPet) {
      return charId < 0
         && name != null
         && name.length() != 0
         && !pet
         && !miniPet
         && !name.equals("Trọng tài")
         && !name.startsWith("#")
         && !name.startsWith("$")
         && !name.startsWith("Đệ tử");
   }

   public static boolean isWatchedBoss(String name) {
      String[] astring = NinjaUtil.split(TaiptMod.bossNames, ";");

      for (int i = 0; i < astring.length; i++) {
         if (name.toLowerCase().indexOf(astring[i]) != -1) {
            return true;
         }
      }

      return false;
   }

   public BossInfo(String name, String map, long timeMs) {
      this.bossName = name;
      this.mapName = map;
      this.time = timeMs;
   }
}
