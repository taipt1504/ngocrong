package emu;

import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import org.microemu.MIDletBridge;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.device.impl.Rectangle;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/ae.class */
public final class ae extends WindowAdapter {
    public /* synthetic */ Main a;
    private static short[] fD = new short[4];

    public final void windowDeiconified(WindowEvent windowEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            MIDletBridge.getMIDletAccess(MIDletBridge.getCurrentMIDlet()).startApp();
        }
    }

    public final void windowIconified(WindowEvent windowEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            MIDletBridge.getMIDletAccess(MIDletBridge.getCurrentMIDlet()).pauseApp();
        }
    }

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void windowClosing(WindowEvent windowEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.a != null && this.a.getWidth() > ((cK968.K[11] + 249) ^ 885) - 790947135 && this.a.getHeight() > (cK968.K[4] ^ 903687982) && (this.a.getExtendedState() & (((cK968.K[4] + 520) ^ 94) - 903688623)) == 0) {
            Config.setWindow(mS(cK968.K[14] - 586648940, cK968.K[5] - 1168746787, cK968.K[4] - 903644954), new Rectangle(this.a.getX(), this.a.getY(), this.a.getWidth(), this.a.getHeight()), cK968.K[7] ^ 249687420);
        }
        Main.y(this.a).actionPerformed((ActionEvent) null);
    }

    public ae(Main lIlIIlllIIllIIl) {
        this.a = lIlIIlllIIllIIl;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -8667;
        sArr[1] = 3179;
        sArr[2] = 24028;
        sArr[3] = 12383;
    }

    private static String mS(int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = (cK968.K[(i + i4) & 15] ^ (i3 + (i4 * 31))) & 65535;
            int i6 = (fD[i + i4] - ((i4 & 7) * 13)) & 65535;
            cArr[i4] = (char) ((((i6 << 5) | (i6 >>> 11)) & 65535) ^ i5);
        }
        return new String(cArr);
    }
}
