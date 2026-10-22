package nro.mod.auto;

import nro.GameCanvas;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.mod.xmap.XMap;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemTime;
import nro.model.Npc;
import nro.net.Service;
import nro.screen.GameScr;
import nro.ui.Menu;

public class AutoTDLT implements Runnable {
   public static int step = 0;
   public static boolean isBuying;
   public static boolean isEnabled;
   public static long lastActionTime;
   public static boolean isRefilling;
   public static long lastBuyStartTime;
   public static boolean refillDone;

   public static int getTdltMinutesLeft() {
      ItemTime itemtime = ItemTime.getItemById(4387);
      return itemtime != null ? itemtime.minute : -1;
   }

   public void run() {
      try {
         if (TileMap.mapID == 5) {
            for (int i = 0; i < GameScr.vNpc.size(); i++) {
               Npc npc = (Npc)GameScr.vNpc.elementAt(i);
               if (npc.template.npcTemplateId == 39) {
                  if (Math.abs(Char.myCharz().cx - npc.cx) > 50) {
                     TaiptMod.teleportTo(npc.cx, Char.myCharz().cy);
                     Thread.sleep(500L);
                  }
                  break;
               }
            }

            Service.gI().openMenu(39);
            Service.gI().confirmMenu((short)39, (byte)0);
            Thread.sleep(1000L);
            int k = Char.myCharz().checkLuong();
            int l = Math.min(k, TaiptMod.tdltTimes);
            if (l > 0) {
               for (int j = 0; j < l; j++) {
                  Service.gI().buyItem((byte)1, 521, 0);
                  Thread.sleep(300L);
               }

               Thread.sleep(1000L);
               GameScr.info1.addInfo("Đã mua " + l + " TDLT!", 0);
               step = 1;
               Menu.closeAll();
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         isBuying = false;
         lastActionTime = System.currentTimeMillis();
      }
   }

   public static void startBuyThread() {
      if (!isBuying && System.currentTimeMillis() - lastBuyStartTime >= 2000L) {
         lastBuyStartTime = System.currentTimeMillis();
         isBuying = true;
         new Thread(new AutoTDLT()).start();
      }
   }

   public static void update() {
      int i = getTdltMinutesLeft();
      boolean flag = i != -1;
      if (isRefilling && GameScr.isAutoPlay) {
         GameScr.isAutoPlay = false;
      }

      if (GoBack.savedMapId != -1 && TileMap.mapID != GoBack.savedMapId && !isRefilling) {
         if (GameScr.isAutoPlay) {
            GameScr.isAutoPlay = false;
         }
      } else if (TileMap.mapID == GoBack.savedMapId && !isRefilling && flag && !GameScr.isAutoPlay) {
         GameScr.isAutoPlay = true;
      }

      if (!flag && !isRefilling && TileMap.mapID == GoBack.savedMapId) {
         if (GameCanvas.gameTick % 50 == 0) {
            int k = Item.findBagIndexByTemplateId((short)521);
            if (k != -1) {
               AutoUseBuffItems.useItemAtIndex(k);
            }
         }
      } else {
         if (!isRefilling && i <= TaiptMod.tdltMinutes && Char.myCharz().checkLuong() > 0) {
            isRefilling = true;
            refillDone = false;
            step = 0;
            GameScr.gI().auto = 0;
            GameScr.isAutoPlay = false;
            if (GoBack.savedMapId == -1) {
               GoBack.savedMapId = TileMap.mapID;
               GoBack.savedZoneId = TileMap.zoneID;
            }

            XMap.start(5);
         }

         if (isRefilling && TileMap.mapID == 5) {
            if (GameScr.isAutoPlay) {
               GameScr.isAutoPlay = false;
            }

            if (System.currentTimeMillis() - lastActionTime < 5000L || isBuying) {
               return;
            }

            if (step == 0) {
               if (i > TaiptMod.tdltMinutes) {
                  isRefilling = false;
                  refillDone = true;
                  GameScr.info1.addInfo("TDLT đủ: " + i + " phút", 0);
                  return;
               }

               startBuyThread();
               return;
            }

            int j = Item.findBagIndexByTemplateId((short)521);
            if (j == -1) {
               step = 0;
               return;
            }

            if (step == 1) {
               if (flag) {
                  AutoUseBuffItems.useItemAtIndex(j);
                  lastActionTime = System.currentTimeMillis();
                  step = 2;
                  GameScr.info1.addInfo("Bước 1: Tắt hiệu ứng...", 0);
               } else {
                  step = 2;
               }

               return;
            }

            if (step == 2) {
               if (!flag) {
                  AutoUseBuffItems.useItemAtIndex(j);
                  lastActionTime = System.currentTimeMillis();
                  step = 3;
                  GameScr.info1.addInfo("Bước 2: Bật lại hiệu ứng...", 0);
               } else {
                  step = 3;
               }

               return;
            }

            if (step == 3) {
               step = 0;
               lastActionTime = System.currentTimeMillis();
               GameScr.info1.addInfo("Bước 3: Đang kiểm tra kết quả...", 0);
            }
         }
      }
   }

   public static int getOption1Param(Item item) {
      for (int i = 0; i < item.itemOption.length; i++) {
         if (item.itemOption[i].optionTemplate.id == 1) {
            return item.itemOption[i].param;
         }
      }

      return -1;
   }
}
