package org.microemu.device.impl;

import emu.cK968;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/impl/PositionedImage.class */
public class PositionedImage {
    public /* synthetic */ Rectangle b;
    public /* synthetic */ Image a;

    public PositionedImage(Image lIIIlIIllIIIIlI, Rectangle lIIIlIIllIIIIIl) {
        this.a = lIIIlIIllIIIIlI;
        this.b = lIIIlIIllIIIIIl;
    }

    public Image getImage() {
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

    public Rectangle getRectangle() {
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
