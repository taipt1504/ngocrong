package org.microemu;

import javax.microedition.midlet.MIDlet;

public abstract class MIDletAccess {
   public MIDlet midlet;
   public DisplayAccess displayAccess;

   public DisplayAccess getDisplayAccess() {
      return this.displayAccess;
   }

   public abstract void destroyApp(boolean unconditional);

   public MIDletAccess(MIDlet midletInstance) {
      this.midlet = midletInstance;
   }

   public abstract void startApp();

   public void setDisplayAccess(DisplayAccess adisplayAccess) {
      this.displayAccess = adisplayAccess;
   }

   public abstract void pauseApp();
}
