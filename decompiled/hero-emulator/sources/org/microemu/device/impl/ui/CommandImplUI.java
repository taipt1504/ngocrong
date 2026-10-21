package org.microemu.device.impl.ui;

import emu.cK968;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Image;
import org.microemu.device.ui.CommandUI;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/impl/ui/CommandImplUI.class */
public class CommandImplUI implements CommandUI {
    public /* synthetic */ Command a;

    public CommandImplUI(Command llIIlllIIIllIlI) {
        this.a = llIIlllIIIllIlI;
    }

    @Override // org.microemu.device.ui.CommandUI
    public void setImage(Image image) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // org.microemu.device.ui.CommandUI
    public Command getCommand() {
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
