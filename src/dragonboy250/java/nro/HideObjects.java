package nro;

public class HideObjects {
   public static boolean hideChar = HeroMod.loadRmsBool("RemoveChar");
   public static boolean hideMob = HeroMod.loadRmsBool("RemoveMob");
   public static boolean hideItem = HeroMod.loadRmsBool("RemoveItem");
   public static boolean hideAura = HeroMod.loadRmsBool("SuperEff");
   public static boolean hideBombQckk = HeroMod.loadRmsBool("BombQCKK");
   public static boolean hideFusion = HeroMod.loadRmsBool("Fusion");
   public static boolean hideTdhs = HeroMod.loadRmsBool("TDHS");

   public static void clearItemMap() {
      for (int i = 0; i < GameScr.vItemMap.size(); i++) {
         GameScr.vItemMap.removeElementAt(i);
      }
   }

   public static void clearMobs() {
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         GameScr.vMob.removeElementAt(i);
      }
   }

   public static void clearOtherChars() {
      for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
         Char c0 = (Char)GameScr.vCharInMap.elementAt(i);
         if (c0.cTypePk != 5 && c0.charID != Char.myCharz().charID) {
            GameScr.vCharInMap.removeElementAt(i);
         }
      }
   }
}
