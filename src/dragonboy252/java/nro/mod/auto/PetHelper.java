package nro.mod.auto;

import nro.GameCanvas;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Mob;
import nro.net.Service;
import nro.screen.GameScr;
import nro.ui.Panel;
import nro.util.MyVector;
import nro.util.Res;
import nro.util.mResources;

public class PetHelper {
   public static boolean isPetCalled;
   public static int petCallAttackMode;
   public static int lockX;
   public static boolean isAttackOnPetCall;
   public static int lockY;
   public static long lastLockMoveTime;
   public static boolean isLockPosition;
   public static int lockMapId;

   public static Mob findNearestMob() {
      Mob mob = null;
      int i = 9999;

      for (int j = 0; j < GameScr.vMob.size(); j++) {
         Mob mob1 = (Mob)GameScr.vMob.elementAt(j);
         if (mob1.status != 0 && mob1.status != 1 && mob1.hp > 0L && !mob1.isMobMe) {
            int k = Res.distance(mob1.x, mob1.y, Char.myCharz().cx, Char.myCharz().cy);
            if (i > k) {
               i = k;
               mob = mob1;
            }
         }
      }

      return mob;
   }

   public static void nudgeCharMove() {
      Char c0 = Char.myCharz();
      c0.cy--;
      Service.gI().charMove();
      Char c1 = Char.myCharz();
      c1.cy++;
   }

   public static void updateAttackOnPetCall() {
      try {
         if (isPetCalled && GameScr.vMob.size() != 0) {
            isPetCalled = false;
            switch (petCallAttackMode) {
               case 0:
                  MyVector myvector1 = new MyVector("");
                  myvector1.addElement(findNearestMob());
                  Service.gI().sendPlayerAttack(myvector1, new MyVector(""), 1);
                  break;
               case 1:
                  if (Char.myCharz().cFlag != 8) {
                     Service.gI().getFlag((byte)1, (byte)8);
                  }

                  Service.gI().sendPlayerAttack(new MyVector(""), getMyCharVector(), 2);
                  break;
               case 2:
                  if (Char.myCharz().cFlag != 8) {
                     Service.gI().getFlag((byte)1, (byte)8);
                  }

                  MyVector myvector = new MyVector("");
                  myvector.addElement(GameScr.findCharInMap(-Char.myCharz().charID));
                  Service.gI().sendPlayerAttack(new MyVector(""), myvector, 2);
            }
         }
      } catch (Exception exception) {
      }
   }

   public static void openPetPanel() {
      if (GameCanvas.w > 2 * Panel.WIDTH_PANEL) {
         (GameCanvas.panel2 = new Panel()).tabName[7] = new String[][]{{""}};
         GameCanvas.panel2.setTypeBodyOnly();
         GameCanvas.panel2.show();
         GameCanvas.panel.setTypePetMain();
         GameCanvas.panel.show();
      } else {
         GameCanvas.panel.tabName[21] = mResources.petTabNames;
         GameCanvas.panel.setTypePetMain();
         GameCanvas.panel.show();
      }
   }

   public static MyVector getMyCharVector() {
      MyVector myvector = new MyVector("");
      myvector.addElement(Char.myCharz());
      return myvector;
   }

   public static void updateLockPosition() {
      try {
         if (!isLockPosition || AutoPick.isPicking || TileMap.mapID != lockMapId || TaiptMod.isMeDead()) {
            return;
         }

         if (System.currentTimeMillis() - lastLockMoveTime >= 600L) {
            lastLockMoveTime = System.currentTimeMillis();
            Char.myCharz().cx = lockX;
            Char.myCharz().cy = lockY;
            Service.gI().charMove();
         }
      } catch (Exception exception) {
      }
   }
}
