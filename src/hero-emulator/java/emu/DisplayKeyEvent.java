package emu;

import javax.microedition.lcdui.Display;
import org.microemu.device.ui.DispatchEvent;

public final class DisplayKeyEvent extends DispatchEvent {
   public Display display;
   public short type;
   public int keyCode;

   @Override
   public final void run() {
      switch (this.type) {
         case 0:
            if (Display.access$000(this.display) != null) {
               try {
                  Display.access$000(this.display).keyPressed(this.keyCode);
                  return;
               } catch (Throwable throwable) {
                  throw new RuntimeException(throwable);
               }
            }
            break;
         case 1:
            if (Display.access$000(this.display) != null) {
               Display.access$000(this.display).keyReleased(this.keyCode);
               return;
            }
            break;
         case 2:
            if (Display.access$000(this.display) != null) {
               try {
                  Display.access$000(this.display).keyRepeated(this.keyCode);
               } catch (Throwable throwable1) {
                  throw new RuntimeException(throwable1);
               }
            }
      }
   }

   public DisplayKeyEvent(Display targetDisplay, short eventType, int code) {
      super(Display.access$100(targetDisplay));
      this.display = targetDisplay;
      Display.access$100(targetDisplay).getClass();
      this.type = eventType;
      this.keyCode = code;
   }
}
