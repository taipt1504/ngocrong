package emu;

import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_f.class */
public final class class_f implements CommandListener {
    @Override // javax.microedition.lcdui.CommandListener
    public final void commandAction(Command command, Displayable lIlIIIIIlllllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            ((Alert) lIlIIIIIlllllIl).currentDisplay.setCurrent(Alert.nextDisplayable);
        }
    }
}
