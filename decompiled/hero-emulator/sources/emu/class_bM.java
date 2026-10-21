package emu;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.List;
import org.microemu.MIDletBridge;
import org.microemu.device.impl.ui.CommandManager;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bM.class */
public final class class_bM implements CommandListener {
    public final /* synthetic */ CommandManager a;

    public class_bM(CommandManager lIIIlIIlIIIIIl) {
        this.a = lIIIlIIlIIIIIl;
    }

    @Override // javax.microedition.lcdui.CommandListener
    public final void commandAction(Command lIIIlIIIlllIll, Displayable displayable) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (CommandManager.a(this.a) == null) {
            CommandManager.b(this.a);
        }
        MIDletBridge.getMIDletAccess().getDisplayAccess().setCurrent(CommandManager.c(this.a));
        if (lIIIlIIIlllIll == CommandManager.a() || lIIIlIIIlllIll == List.SELECT_COMMAND) {
            MIDletBridge.getMIDletAccess().getDisplayAccess().commandAction((Command) CommandManager.d(this.a).elementAt(CommandManager.a(this.a).getSelectedIndex()), CommandManager.c(this.a));
        }
    }
}
