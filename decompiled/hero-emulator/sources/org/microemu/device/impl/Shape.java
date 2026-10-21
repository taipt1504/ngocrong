package org.microemu.device.impl;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/impl/Shape.class */
public abstract class Shape implements Cloneable {
    public Object clone() throws CloneNotSupportedException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return super.clone();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public abstract Rectangle getBounds();

    public abstract boolean contains(int i, int i2);
}
