package org.microemu.device;

import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/DeviceDisplay.class */
public interface DeviceDisplay {
    int getWidth();

    boolean isFullScreenMode();

    MutableImage getDisplayImage();

    Image createRGBImage(int[] iArr, int i, int i2, boolean z);

    Image createImage(String str) throws IOException;

    Image createImage(InputStream inputStream) throws IOException;

    Image createImage(Image image);

    Image createImage(int i, int i2);

    void repaint(int i, int i2, int i3, int i4);

    void setScrollUp(boolean z);

    int numAlphaLevels();

    boolean isColor();

    void setScrollDown(boolean z);

    int getFullWidth();

    int getFullHeight();

    int numColors();

    Image createImage(byte[] bArr, int i, int i2) throws IOException;

    int getHeight();

    Image createImage(Image image, int i, int i2, int i3, int i4, int i5);
}
