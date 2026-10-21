package org.microemu.device.impl;

import java.net.URL;
import org.microemu.device.FontManager;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/impl/FontManagerImpl.class */
public interface FontManagerImpl extends FontManager {
    void setFont(String str, String str2, String str3, Font font);

    Font createSystemFont(String str, String str2, int i, boolean z);

    void setAntialiasing(boolean z);

    Font createTrueTypeFont(URL url, String str, int i, boolean z);
}
