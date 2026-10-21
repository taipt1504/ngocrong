package org.microemu.device;

import javax.microedition.lcdui.Font;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/FontManager.class */
public interface FontManager {
    int charWidth(Font font, char c);

    int charsWidth(Font font, char[] cArr, int i, int i2);

    int stringWidth(Font font, String str);

    int getBaselinePosition(Font font);

    int getHeight(Font font);

    void init();
}
