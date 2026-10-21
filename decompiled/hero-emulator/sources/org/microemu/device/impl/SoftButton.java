package org.microemu.device.impl;

import javax.microedition.lcdui.Command;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/impl/SoftButton.class */
public interface SoftButton {
    public static final /* synthetic */ int TYPE_ICON = 2;
    public static final /* synthetic */ int TYPE_COMMAND = 1;

    boolean isVisible();

    void setVisible(boolean z);

    Rectangle getPaintable();

    boolean preferredCommandType(Command command);

    void setPressed(boolean z);

    String getName();

    int getType();

    Command getCommand();

    void setCommand(Command command);

    boolean isPressed();

    void setPaintable(Rectangle rectangle);
}
