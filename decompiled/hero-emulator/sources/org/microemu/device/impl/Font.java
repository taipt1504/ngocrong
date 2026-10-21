package org.microemu.device.impl;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/impl/Font.class */
public interface Font {
    int charWidth(char c);

    int charsWidth(char[] cArr, int i, int i2);

    int stringWidth(String str);

    int getBaselinePosition();

    int getHeight();
}
