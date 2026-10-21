package nro;

public class ReduceGraphics {
   public static boolean enabled = HeroMod.loadRmsBool("reduceGraphic") || HeroMod.loadRmsBool("lowGraphic");

   public static void paintTopTileOutlines(mGraphics g) {
      g.cachedTextures.setColor(0, 0, 102);
      byte b0 = TileMap.size;
      int i = TileMap.tmw;
      int[] aint = TileMap.types;
      int j = GameScr.gssx;
      int k = GameScr.gssxe;
      int l = GameScr.gssy;
      int i1 = GameScr.gssye;

      for (int j1 = j; j1 < k; j1++) {
         int k1 = j1 * b0;
         int l1 = l * b0;

         for (int i2 = l; i2 < i1; i2++) {
            if ((aint[i2 * i + j1] & 2) == 2) {
               g.cachedTextures.drawRect(k1, l1, b0, b0);
            }

            l1 += b0;
         }
      }
   }

   public static boolean paintCustomBackground(mGraphics g) {
      int i = HeroMod.backgroundColor;
      if (i != -1) {
         g.setColor(i);
         g.fillRect(0, 0, GameCanvas.w, GameCanvas.h);
         return true;
      } else {
         return false;
      }
   }
}
