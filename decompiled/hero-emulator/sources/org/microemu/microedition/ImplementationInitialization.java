package org.microemu.microedition;

import java.util.Map;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/microedition/ImplementationInitialization.class */
public interface ImplementationInitialization {
    public static final /* synthetic */ String PARAM_EMULATOR_ID = "emulatorID";

    void registerImplementation(Map map) throws Throwable;

    void notifyMIDletStart();

    void notifyMIDletDestroyed();
}
