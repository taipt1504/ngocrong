package emu;

import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_m.class */
public final class class_m implements Runnable {
    public /* synthetic */ int a;
    public /* synthetic */ Display b;

    public class_m(Display llIIllllIIIIIlI, int llIIlllIllllllI) {
        this.b = llIIllllIIIIIlI;
        this.a = llIIlllIllllllI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            Thread.sleep(this.a);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (InterruptedException llIIlllIllllIIl) {
            llIIlllIllllIIl.printStackTrace();
        }
        Displayable displayableAccess$000 = Display.access$000(this.b);
        if (displayableAccess$000 == null || !(displayableAccess$000 instanceof Alert)) {
            return;
        }
        Alert alert = (Alert) displayableAccess$000;
        if (alert.time != ((cK968.K[11] + 249) ^ 885) - 790947337) {
            try {
                alert.getCommandListener().commandAction((Command) alert.getCommands().get(cK968.K[4] ^ 903688166), alert);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (Throwable llIIlllIllllIII) {
                throw new RuntimeException(llIIlllIllllIII);
            }
        }
    }
}
