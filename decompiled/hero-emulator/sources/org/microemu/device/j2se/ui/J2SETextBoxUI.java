package org.microemu.device.j2se.ui;

import emu.cK968;
import javax.microedition.lcdui.TextBox;
import org.microemu.device.impl.ui.DisplayableImplUI;
import org.microemu.device.ui.TextBoxUI;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/ui/J2SETextBoxUI.class */
public class J2SETextBoxUI extends DisplayableImplUI implements TextBoxUI {
    public /* synthetic */ String a;

    @Override // org.microemu.device.ui.TextBoxUI
    public void setString(String lIIllIlIIIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a = lIIllIlIIIlIIIl;
        }
    }

    public J2SETextBoxUI(TextBox lIIllIlIIIllIll) {
        super(lIIllIlIIIllIll);
    }

    @Override // org.microemu.device.ui.TextBoxUI
    public int getCaretPosition() {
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

    @Override // org.microemu.device.ui.TextBoxUI
    public String getString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
