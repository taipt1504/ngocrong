package org.microemu.device.j2se.ui;

import emu.cK968;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.List;
import org.microemu.device.impl.ui.DisplayableImplUI;
import org.microemu.device.ui.ListUI;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/ui/J2SEListUI.class */
public class J2SEListUI extends DisplayableImplUI implements ListUI {
    @Override // org.microemu.device.ui.ListUI
    public String getString(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return null;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.ui.ListUI
    public int append(String str, Image image) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947336;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.ui.ListUI
    public int getSelectedIndex() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public J2SEListUI(List lIlllIlllllIlll) {
        super(lIlllIlllllIlll);
    }

    @Override // org.microemu.device.ui.ListUI
    public void setSelectCommand(Command command) {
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
