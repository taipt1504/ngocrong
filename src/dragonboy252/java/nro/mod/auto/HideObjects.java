package nro.mod.auto;

import nro.mod.TaiptMod;
import nro.model.Char;
import nro.screen.GameScr;

public class HideObjects {
   public static boolean hideChar;
   public static boolean hideMob = TaiptMod.loadRmsBool("RemoveMob");
   public static boolean hideItem = TaiptMod.loadRmsBool("RemoveItem");
   public static boolean hideAura = TaiptMod.loadRmsBool("SuperEff");
   public static boolean hideBombQckk = TaiptMod.loadRmsBool("BombQCKK");
   public static boolean hideFusion = TaiptMod.loadRmsBool("Fusion");
   /** Ẩn hiệu ứng Thái dương hạ san (tdhs): only its white flash in GameScr.paint; being frozen still blocks skills. */
   public static boolean hideTdhs;
   /** MOD DP 250's "Ẩn Pet": other chars' pets are not drawn (our own pet stays). */
   public static boolean hidePet;
   /** MOD DP 250's "Ẩn Vàng" / "Ẩn Ngọc": our own gold and gems show as ****, on this screen only. */
   public static boolean hideMoney;

   /** Our gold or gem figure as drawn: **** while hideMoney. */
   public static String money(String s) {
      return hideMoney ? "****" : s;
   }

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

   /**
    * Ẩn người chơi khác (annguoi) only skips drawing the char: it stays in GameScr.vCharInMap, where the overlay
    * (view2), name search and boss detection read it (FEATURES.md X5). Kept as the mod had it: not oneself, not a
    * cTypePk 5 char. The stock focus paths (tap, key cycling, Char.searchFocus, PK and cừu sát focus) skip a hidden
    * char, so nobody unseen is ever targeted.
    */
   public static boolean hidden(Char c) {
      int me = Char.myCharz().charID;
      if (hidePet && (c.isPet || c.isMiniPet) && c.charID != -me) {
         return true;
      }

      return hideChar && c.cTypePk != 5 && c.charID != me;
   }
}
