package org.microemu;

import javax.microedition.midlet.MIDlet;
import org.microemu.app.launcher.Launcher;

public class MIDletContext {
   public MicroEmulator microEmulator;
   public MIDletAccess midletAccess;

   public boolean isLauncher() {
      return this.getMIDlet() instanceof Launcher;
   }

   public MIDlet getMIDlet() {
      return this.midletAccess == null ? null : this.midletAccess.midlet;
   }

   public void setMicroEmulator(MicroEmulator emulator) {
      this.microEmulator = emulator;
   }

   public void setMIDletAccess(MIDletAccess access) {
      this.midletAccess = access;
   }

   public MicroEmulator getMicroEmulator() {
      return this.microEmulator;
   }

   public MIDletAccess getMIDletAccess() {
      return this.midletAccess;
   }
}
