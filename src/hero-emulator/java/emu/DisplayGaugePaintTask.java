package emu;

import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Gauge;

public final class DisplayGaugePaintTask implements Runnable {
   public Display display;

   public DisplayGaugePaintTask(Display ownerDisplay, byte ignored) {
      this(ownerDisplay);
   }

   @Override
   public final void run() {
      if (Display.access$000(this.display) != null) {
         if (Display.access$000(this.display) instanceof Alert) {
            Gauge gauge1;
            if ((gauge1 = ((Alert)Display.access$000(this.display)).indicator) != null && gauge1.hasIndefiniteRange() && gauge1.getValue() == 2) {
               gauge1.updateIndefiniteFrame();
            }

            return;
         }

         if (Display.access$000(this.display) instanceof Form) {
            javax.microedition.lcdui.Item[] aitem = ((Form)Display.access$000(this.display)).items;

            for (int i = 0; i < aitem.length; i++) {
               javax.microedition.lcdui.Item item;
               Gauge gauge;
               if ((item = aitem[i]) != null && item instanceof Gauge && (gauge = (Gauge)item).hasIndefiniteRange() && gauge.getValue() == 2) {
                  gauge.updateIndefiniteFrame();
               }
            }
         }
      }
   }

   public DisplayGaugePaintTask(Display ownerDisplay) {
      this.display = ownerDisplay;
   }
}
