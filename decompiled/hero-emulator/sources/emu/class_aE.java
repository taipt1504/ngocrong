package emu;

import javax.swing.JTextField;
import javax.swing.text.Document;
import org.microemu.app.ui.swing.ResizeDeviceDisplayDialog;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aE.class */
public final class class_aE extends JTextField {
    public /* synthetic */ int b;
    public /* synthetic */ int a;

    public static int b(class_aE lIlIlllllIIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIlIlllllIIlIlI.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final Document createDefaultModel() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new class_aF(this);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public class_aE(ResizeDeviceDisplayDialog lIlIlllllIlIllI, int lIlIlllllIlIlIl, int lIlIlllllIlIlII, int lIlIlllllIlIIll) {
        super(((cK968.K[11] + 249) ^ 885) - 790947330);
        this.a = cK968.K[4] ^ 903688167;
        this.b = ((cK968.K[4] + 520) ^ 94) - 903678625;
    }

    public static int a(class_aE lIlIlllllIIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIlIlllllIIllIl.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
