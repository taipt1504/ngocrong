package org.microemu;

import javax.microedition.midlet.MIDlet;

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
