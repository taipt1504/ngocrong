package org.microemu.device.ui;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/ui/ListUI.class */
public interface ListUI extends DisplayableUI {
    int append(String str, Image image);

    String getString(int i);

    void setSelectCommand(Command command);

    int getSelectedIndex();
}
