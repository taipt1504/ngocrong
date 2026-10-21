package org.microemu.device.j2se.ui;

import emu.cK968;
import javax.microedition.lcdui.Alert;
import org.microemu.device.impl.ui.DisplayableImplUI;
import org.microemu.device.ui.AlertUI;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/ui/J2SEAlertUI.class */
public class J2SEAlertUI extends DisplayableImplUI implements AlertUI {
    public J2SEAlertUI(Alert lllIIlllIIlIl) {
        super(lllIIlllIIlIl);
    }

    @Override // org.microemu.device.ui.AlertUI
    public void setString(String str) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }
}
