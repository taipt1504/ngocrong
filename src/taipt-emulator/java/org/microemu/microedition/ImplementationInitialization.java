package org.microemu.microedition;

import java.util.Map;

public interface ImplementationInitialization {
   String PARAM_EMULATOR_ID = "emulatorID";

   void registerImplementation(Map parameters) throws Throwable;

   void notifyMIDletStart();

   void notifyMIDletDestroyed();
}
