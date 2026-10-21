package org.microemu.device;

import java.util.Map;
import java.util.Vector;
import javax.microedition.lcdui.Image;
import org.microemu.device.ui.UIFactory;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/Device.class */
public interface Device {
    Image getOverImage();

    void destroy();

    InputMethod getInputMethod();

    boolean hasRepeatEvents();

    Vector getButtons();

    Image getPressedImage();

    void init();

    Vector getSoftButtons();

    Map getSystemProperties();

    boolean hasPointerEvents();

    UIFactory getUIFactory();

    Image getNormalImage();

    boolean vibrate(int i);

    boolean hasPointerMotionEvents();

    String getName();

    FontManager getFontManager();

    DeviceDisplay getDeviceDisplay();
}
