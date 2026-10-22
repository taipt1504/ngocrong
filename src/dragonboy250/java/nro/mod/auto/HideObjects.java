package nro.mod.auto;

import nro.mod.TaiptMod;
import nro.model.Char;
import nro.screen.GameScr;

public class HideObjects {
   public static boolean hideChar = TaiptMod.loadRmsBool("RemoveChar");
   public static boolean hideMob = TaiptMod.loadRmsBool("RemoveMob");
   public static boolean hideItem = TaiptMod.loadRmsBool("RemoveItem");
   public static boolean hideAura = TaiptMod.loadRmsBool("SuperEff");
   public static boolean hideBombQckk = TaiptMod.loadRmsBool("BombQCKK");
   public static boolean hideFusion = TaiptMod.loadRmsBool("Fusion");
   public static boolean hideTdhs = TaiptMod.loadRmsBool("TDHS");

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
