package emu;

import java.util.TimerTask;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.device.j2se.J2SEInputMethod;

public final class J2SEInputMethodKeyReleasedDelayTask extends TimerTask {
   public final J2SEInputMethod inputMethod;
   public int repeatModeKeyCode;

   @Override
   public final void run() {
      if (this.repeatModeKeyCode != Integer.MIN_VALUE) {
         MIDletAccess midletaccess;
         if ((midletaccess = MIDletBridge.getMIDletAccess()) == null) {
            return;
         }

         DisplayAccess displayaccess;
         if ((displayaccess = midletaccess.getDisplayAccess()) == null) {
            return;
         }

         displayaccess.keyReleased(this.repeatModeKeyCode);
         J2SEInputMethod.setEventAlreadyConsumed(this.inputMethod, false);
         this.repeatModeKeyCode = Integer.MIN_VALUE;
      }
   }

   public J2SEInputMethodKeyReleasedDelayTask(J2SEInputMethod method, int keyCode) {
      this.inputMethod = method;
      this.repeatModeKeyCode = keyCode;
   }
}
