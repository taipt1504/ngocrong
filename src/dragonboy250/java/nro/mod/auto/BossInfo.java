package nro.mod.auto;

import nro.mod.TaiptMod;
import nro.model.Char;
import nro.util.NinjaUtil;

public class BossInfo {
   public String bossName;
   public String mapName;
   public long time;

   public static boolean isBossChar(Char c) {
      return c != null
         && c.cName != null
         && c.cName.length() != 0
         && !c.isPet
         && !c.isMiniPet
         && Character.isUpperCase(c.cName.charAt(0))
         && !c.cName.equals("Trọng tài")
         && !c.cName.startsWith("#")
         && !c.cName.startsWith("$");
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
