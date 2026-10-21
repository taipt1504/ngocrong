package org.microemu.app.ui.swing.logconsole;

import emu.cK968;
import java.awt.Rectangle;
import javax.swing.text.DefaultCaret;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/logconsole/LogTextCaret.class */
public class LogTextCaret extends DefaultCaret {
    public /* synthetic */ boolean a = ((cK968.K[11] + 249) ^ 885) - 790947334;

    public void adjustVisibility(Rectangle llllIllIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.a) {
            super.adjustVisibility(llllIllIIlIIl);
        }
    }

    public void setVisibilityAdjustment(boolean llllIllIIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a = llllIllIIIIll;
        }
    }
}
