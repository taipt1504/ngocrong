package org.microemu.app.ui.swing;

import emu.cK968;
import javax.swing.JTextField;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/MIDletUrlPanel.class */
public class MIDletUrlPanel extends SwingDialogPanel {
    public /* synthetic */ JTextField c = new JTextField(((cK968.K[11] + 249) ^ 885) - 790947285);

    @Override // org.microemu.app.ui.swing.SwingDialogPanel
    public void showNotify() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.setText("");
        }
    }

    public MIDletUrlPanel() {
        add(this.c);
    }

    public String getText() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.c.getText();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
