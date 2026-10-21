package emu;

import javax.microedition.midlet.MIDlet;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;

public final class MIDletAccessor extends MIDletAccess {
   public MIDletAccessor(MIDlet targetMidlet) {
      super(targetMidlet);
      MIDlet.access$002(targetMidlet, false);
   }

   @Override
   public final void startApp() {
      MIDletBridge.setCurrentMIDlet(this.midlet);
      this.midlet.startApp();
   }

   @Override
   public final void pauseApp() {
      this.midlet.pauseApp();
   }

   @Override
   public final void destroyApp(boolean unconditional) {
      if (!MIDlet.access$000(this.midlet)) {
         this.midlet.destroyApp(unconditional);
      }

      DisplayAccess displayaccess;
      if ((displayaccess = this.getDisplayAccess()) != null) {
         displayaccess.clean();
         this.setDisplayAccess((DisplayAccess)null);
      }

      MIDletBridge.destroyMIDletContext(MIDletBridge.getMIDletContext(this.midlet));
   }
}
