package nro;

public class AutoSellItems implements Runnable {
   public static boolean isSelling = false;
   public static boolean isDone;
   public static boolean isActive;
   public static long timeReachNpc;
   public static long unusedTime;
   public static boolean unusedFlag;

   public void run() {
      try {
         for (int i = Char.myCharz().arrItemBag.length - 1; i >= 0; i--) {
            Item item = Char.myCharz().arrItemBag[i];
            if (item != null && !Item.hasStarOption(item) && !Item.hasSetOption(item) && Item.isInSellList(String.valueOf(item.template.id))) {
               Service.gI().saleItem((byte)0, (byte)1, (short)i);
               Service.gI().saleItem((byte)1, (byte)1, (short)i);
               Thread.sleep(250L);
            }

            Thread.sleep(500L);
         }

         isDone = true;
         isSelling = false;
      } catch (Exception exception) {
      }
   }

   public static void update() {
      if (!isActive && HeroMod.sellItemTrigger == 0 && GameScr.isBagFull()
         || HeroMod.sellItemTrigger == 1 && Item.getEmptyBagSlotCount() == HeroMod.sellAtFreeSlots) {
         isActive = true;
         isDone = false;
         XMap.start(Char.myCharz().cgender * 7);
      }

      if (isActive && !isDone && TileMap.mapID == Char.myCharz().cgender * 7) {
         for (int i = 0; i < GameScr.vNpc.size(); i++) {
            Npc npc = (Npc)GameScr.vNpc.elementAt(i);
            if (Math.abs(Char.myCharz().cx - npc.cx) > 24 && npc.template.npcTemplateId == Char.myCharz().cgender + 7) {
               HeroMod.teleportTo(npc.cx, Char.myCharz().cy);
               timeReachNpc = System.currentTimeMillis();
               break;
            }
         }
      }

      if (timeReachNpc != 0L && System.currentTimeMillis() - timeReachNpc >= 2000L) {
         timeReachNpc = 0L;
         if (!isSelling) {
            isSelling = true;
            new Thread(new AutoSellItems()).start();
         }
      }
   }
}
