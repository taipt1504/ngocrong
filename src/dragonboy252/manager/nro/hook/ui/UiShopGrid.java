package nro.hook.ui;

/**
 * An NPC shop's items as a grid of cells (docs/design/client-ui.md 3.3.1: "Shop: lưới như hành trang"), with the new
 * HUD; the geometry is UiZoneGrid's (cells of 40 and more). Display and touch only: a cell is the list index the stock
 * row was, so a tap opens the same buy menu with the item's detail (name, price, options), and nothing is bought
 * without that menu's own row. Ký gửi (typeShop 2) keeps the stock list: its pages load with a kigui packet when the
 * list is dragged past an edge, which a grid would change.
 */
public final class UiShopGrid {
   public static final int NONE = 0;
   /** a special currency (Item.buySpec, its own icon) */
   public static final int SPEC = 1;
   /** ngọc (Item.buyGold) */
   public static final int GEM = 2;
   /** vàng (Item.buyCoin) */
   public static final int GOLD = 3;

   private UiShopGrid() {
   }

   /** Whether a shop panel shows its items as cells: hud on, type 1, not Ký gửi, an item tab (not the bag tab). */
   static boolean on(boolean hud, int type, int typeShop, int tab, int tabs, boolean alone) {
      return hud && type == 1 && typeShop != 2 && tab >= 0 && tab < tabs - (alone ? 1 : 0);
   }

   public static boolean on(int type, int typeShop, int tab, int tabs, boolean alone) {
      return on(UiFlags.hud, type, typeShop, tab, tabs, alone);
   }

   /**
    * The price a cell shows, the one the stock row shows first: the special currency, else (no power required, as the
    * stock row) vàng, else ngọc; NONE when the stock row shows none either.
    */
   public static int priceKind(long buySpec, long buyGold, long buyCoin, long powerRequire) {
      if (buySpec > 0) {
         return SPEC;
      }

      if (powerRequire != 0L) {
         return NONE;
      }

      return buyCoin > 0 ? GOLD : buyGold > 0 ? GEM : NONE;
   }
}
