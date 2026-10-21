package org.microemu.app.classloader;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/classloader/InstrumentationConfig.class */
public class InstrumentationConfig {
    public /* synthetic */ boolean a = ((cK968.K[11] + 249) ^ 885) - 790947335;
    public /* synthetic */ boolean b = cK968.K[4] ^ 903688166;

    public void setEnhanceCatchBlock(boolean llIlIIlIllIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b = llIlIIlIllIIlII;
        }
    }

    public boolean isEnhanceThreadCreation() {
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

    public void setEnhanceThreadCreation(boolean llIlIIlIlIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a = llIlIIlIlIllIll;
        }
    }

    public boolean isEnhanceCatchBlock() {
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
