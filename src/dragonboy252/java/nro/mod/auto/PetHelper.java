package nro.mod.auto;

import nro.GameCanvas;
import nro.ui.Panel;
import nro.util.mResources;

public class PetHelper {
   /** The mod's old "attack when the pet calls": never on (the pet keeper's petcall answers the call). */
   public static boolean isAttackOnPetCall;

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
}
