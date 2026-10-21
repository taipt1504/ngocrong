package emu;

import javax.microedition.lcdui.Display;
import org.microemu.device.ui.EventDispatcher;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_s.class */
public final class class_s extends EventDispatcher.Event {
    public /* synthetic */ short b;
    public /* synthetic */ int c;
    public /* synthetic */ Display d;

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
        switch (this.b) {
            case 0:
                if (Display.access$000(this.d) != null) {
                    try {
                        Display.access$000(this.d).keyPressed(this.c);
                        int i2 = cK968.K[1];
                        if (((i2 * (i2 + 1)) & 1) != 0) {
                            throw null;
                        }
                        return;
                    } catch (Throwable lllIIllIlIIlI) {
                        throw new RuntimeException(lllIIllIlIIlI);
                    }
                }
                return;
            case 1:
                if (Display.access$000(this.d) != null) {
                    Display.access$000(this.d).keyReleased(this.c);
                    return;
                }
                return;
            case 2:
                if (Display.access$000(this.d) != null) {
                    try {
                        Display.access$000(this.d).keyRepeated(this.c);
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                        return;
                    } catch (Throwable lllIIllIlIIIl) {
                        throw new RuntimeException(lllIIllIlIIIl);
                    }
                }
                return;
            default:
                return;
        }
    }

    public class_s(Display lllIIllIllIll, short lllIIllIllIlI, int lllIIllIllIIl) {
        super(Display.access$100(lllIIllIllIll));
        this.d = lllIIllIllIll;
        Display.access$100(lllIIllIllIll).getClass();
        this.b = lllIIllIllIlI;
        this.c = lllIIllIllIIl;
    }
}
