package org.microemu;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/MIDletEntry.class */
public class MIDletEntry {
    public /* synthetic */ String a;
    public /* synthetic */ Class b;

    public String getName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public MIDletEntry(String lIIIIlIIIlIIIIl, Class lIIIIlIIIlIIIII) {
        this.a = lIIIIlIIIlIIIIl;
        this.b = lIIIIlIIIlIIIII;
    }

    public Class getMIDletClass() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
