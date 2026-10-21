package org.microemu.device.impl;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/impl/Color.class */
public class Color {
    public /* synthetic */ int a;

    public int getGreen() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (this.a >> (((cK968.K[11] + 249) ^ 885) - 790947327)) & (cK968.K[4] ^ 903687961);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Color(int lIllIIIlIIlIlll) {
        this.a = lIllIIIlIIlIlll;
    }

    public int getBlue() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a & (((cK968.K[11] + 249) ^ 885) - 790947080);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getRed() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (this.a >> (((cK968.K[11] + 249) ^ 885) - 790947319)) & (cK968.K[4] ^ 903687961);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getRGB() {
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
}
