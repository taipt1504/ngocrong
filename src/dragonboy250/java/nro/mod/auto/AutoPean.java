package nro.mod.auto;

import nro.GameCanvas;
import nro.map.TileMap;
import nro.model.Char;
import nro.model.ClanMessage;
import nro.model.MagicTree;
import nro.model.Npc;
import nro.net.Service;
import nro.screen.GameScr;

public class AutoPean {
   public static boolean isAutoHarvest;
   public static long lastRequestTime;
   public static boolean isAutoDonate;
   public static boolean isAutoRequest;

   public static void autoHarvest() {
      try {
         if (TileMap.mapID != 21 && TileMap.mapID != 22 && TileMap.mapID != 23) {
            return;
         }

         Npc npc = null;

         for (int i = 0; i < GameScr.vNpc.size(); i++) {
            Object object = GameScr.vNpc.elementAt(i);
            if (object instanceof Npc) {
               Npc npc1 = (Npc)object;
               if (npc1.template != null && npc1.template.name != null && npc1.template.name.toLowerCase().indexOf("rương") != -1) {
                  npc = npc1;
                  break;
               }
            }
         }

         if (Char.myCharz().arrItemBox == null) {
            if (GameCanvas.gameTick % 100 == 0 && npc != null) {
               Service.gI().openMenu(npc.template.npcTemplateId);
            }

            return;
         }

         int j = 0;

         for (int k = 0; k < Char.myCharz().arrItemBox.length; k++) {
            if (Char.myCharz().arrItemBox[k] != null && Char.myCharz().arrItemBox[k].template.type == 6) {
               j += Char.myCharz().arrItemBox[k].quantity;
            }
         }

         int l = 0;

         for (int i1 = 0; i1 < Char.myCharz().arrItemBag.length; i1++) {
            if (Char.myCharz().arrItemBag[i1] != null && Char.myCharz().arrItemBag[i1].template.type == 6) {
               l += Char.myCharz().arrItemBag[i1].quantity;
            }
         }

         if (j < 30 && GameCanvas.gameTick % 100 == 0) {
            for (int j1 = 0; j1 < Char.myCharz().arrItemBag.length; j1++) {
               if (Char.myCharz().arrItemBag[j1] != null && Char.myCharz().arrItemBag[j1].template.type == 6) {
                  Service.gI().getItem((byte)1, (byte)j1);
                  break;
               }
            }
         }

         MagicTree magictree = GameScr.gI().magicTree;
         if (magictree != null && magictree.currPeas > 0 && l < 20 && GameCanvas.gameTick % 100 == 0) {
            Char.myCharz().npcFocus = magictree;
            Service.gI().openMenu(magictree.template.npcTemplateId);
            Service.gI().menu(magictree.template.npcTemplateId, 0, 0);
            Service.gI().confirmMenu((short)magictree.template.npcTemplateId, (byte)0);
         }
      } catch (Exception exception) {
      }
   }

   public static void autoRequest() {
      try {
         if (System.currentTimeMillis() - lastRequestTime >= 301000L) {
            Service.gI().clanMessage(1, null, -1);
            lastRequestTime = System.currentTimeMillis();
         }
      } catch (Exception exception) {
      }
   }

   public static void autoDonate() {
      for (int i = 0; i < ClanMessage.vMessage.size(); i++) {
         ClanMessage clanmessage = (ClanMessage)ClanMessage.vMessage.elementAt(i);
         if (clanmessage.maxCap != 0 && clanmessage.playerName != Char.myCharz().cName && clanmessage.recieve != clanmessage.maxCap) {
            Service.gI().clanDonate(clanmessage.id);
            return;
         }
      }
   }
}
