package javax.microedition.midlet;

import org.microemu.MIDletAccessor;
import org.microemu.MIDletBridge;

public abstract class MIDlet {
   public boolean destroyed;

   public abstract void startApp();

   public abstract void pauseApp();

   public abstract void destroyApp(boolean unconditional);

   public MIDlet() {
      MIDletBridge.registerMIDletAccess(new MIDletAccessor(this));
   }

   public final boolean platformRequest(String URL) {
      return MIDletBridge.platformRequest(URL);
   }

   public final void notifyDestroyed() {
      this.destroyed = true;
      MIDletBridge.notifyDestroyed(this);
   }

   public final void notifyPaused() {
   }

   public static boolean access$000(MIDlet x0) {
      return x0.destroyed;
   }

   public static boolean access$002(MIDlet x0, boolean x1) {
      return x0.destroyed = x1;
   }

   public final void resumeRequest() {
   }

   public final String getAppProperty(String key) {
      return MIDletBridge.getAppProperty(key);
   }

   public final int checkPermission(String permission) {
      return MIDletBridge.checkPermission(permission);
   }
}
