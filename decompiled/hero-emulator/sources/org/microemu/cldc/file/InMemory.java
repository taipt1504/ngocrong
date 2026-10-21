package org.microemu.cldc.file;

import emu.cK968;
import java.util.Map;
import org.microemu.microedition.ImplementationInitialization;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/file/InMemory.class */
public class InMemory implements ImplementationInitialization {
    @Override // org.microemu.microedition.ImplementationInitialization
    public void registerImplementation(Map map) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // org.microemu.microedition.ImplementationInitialization
    public void notifyMIDletDestroyed() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // org.microemu.microedition.ImplementationInitialization
    public void notifyMIDletStart() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }
}
