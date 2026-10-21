package org.microemu.device.ui;

import java.util.Vector;
import javax.microedition.lcdui.CommandListener;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/ui/DisplayableUI.class */
public interface DisplayableUI {
    void showNotify();

    void hideNotify();

    Vector getCommandsUI();

    void removeCommandUI(CommandUI commandUI);

    void addCommandUI(CommandUI commandUI);

    void invalidate();

    void setCommandListener(CommandListener commandListener);
}
