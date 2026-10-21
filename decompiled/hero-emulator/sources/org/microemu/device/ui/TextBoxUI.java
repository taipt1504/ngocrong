package org.microemu.device.ui;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/ui/TextBoxUI.class */
public interface TextBoxUI extends DisplayableUI {
    String getString();

    void setString(String str);

    int getCaretPosition();
}
