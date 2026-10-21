package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;
import org.microemu.device.impl.Rectangle;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/menuLogConsoleListener.class */
public final class menuLogConsoleListener implements ActionListener {
    public final /* synthetic */ Main a;
    private static short[] fD = new short[10];

    public menuLogConsoleListener(Main llIIlIlIIllIlll) {
        this.a = llIIlIlIIllIlll;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v25, types: [boolean, int] */
    public final void actionPerformed(ActionEvent actionEvent) {
        boolean z;
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (Main.m(this.a) == null) {
            Main.a(this.a, new SwingLogConsoleDialog(this.a, Main.n(this.a)));
            Main.m(this.a).addWindowListener(new cless_Q(this));
            Main.m(this.a).pack();
            Main.m(this.a).setFocusableWindowState(((cK968.K[11] + 249) ^ 885) - 790947335);
            Rectangle window = Config.getWindow(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688614, cK968.K[14] - 586605870), new Rectangle(cK968.K[5] - 1168746791, cK968.K[4] - 903688166, cK968.K[7] ^ 249688061, ((cK968.K[12] ^ 401) + 864) ^ 1055413967));
            Main.m(this.a).setBounds(window.x, window.y, window.width, window.height);
        }
        SwingLogConsoleDialog swingLogConsoleDialogM = Main.m(this.a);
        if (Main.m(this.a).isVisible()) {
            z = ((cK968.K[6] + 388) ^ 247) - 368122287;
        } else {
            i = ((cK968.K[6] + 244) ^ 242) - 368121913;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                z = i;
                throw null;
            }
        }
        z = i;
        swingLogConsoleDialogM.setVisible(z);
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 17954;
        sArr[1] = -13208;
        sArr[2] = -25117;
        sArr[3] = -14245;
        sArr[4] = -25491;
        sArr[5] = -32691;
        sArr[6] = -440;
        sArr[7] = 10875;
        sArr[8] = 18025;
        sArr[9] = -26404;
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
