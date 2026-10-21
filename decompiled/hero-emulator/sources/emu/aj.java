package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Common;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.MIDletUrlPanel;
import org.microemu.app.ui.swing.SwingDialogWindow;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/aj.class */
public final class aj implements ActionListener {
    public /* synthetic */ Main a;
    private static short[] fD = new short[17];

    /* JADX WARN: Type inference failed for: r3v9, types: [boolean, int] */
    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (Main.d(this.a) == null) {
            Main.a(this.a, new MIDletUrlPanel());
        }
        if (SwingDialogWindow.show(this.a, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688183, ((cK968.K[4] + 520) ^ 94) - 903645165), Main.d(this.a), cK968.K[14] - 586648939)) {
            String text = Main.d(this.a).getText();
            if (this.a.multiScreenPanel != null) {
                this.a.multiScreenPanel.loadGameUrlToActive(text);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                try {
                    Common.openMIDletUrlSafe(text);
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Throwable lIIllIlIllIllII) {
                    throw new RuntimeException(lIIllIlIllIllII);
                }
            }
            if (Main.c(this.a) != null) {
                Main.c(this.a).refresh();
            }
        }
    }

    static {
        mS_i0(fD);
    }

    public aj(Main lIIllIlIlllIIlI) {
        this.a = lIIllIlIlllIIlI;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -6612;
        sArr[1] = 15459;
        sArr[2] = -4620;
        sArr[3] = 8263;
        sArr[4] = 23649;
        sArr[5] = -14245;
        sArr[6] = 9789;
        sArr[7] = 17048;
        sArr[8] = 28276;
        sArr[9] = -22304;
        sArr[10] = -7208;
        sArr[11] = -21857;
        sArr[12] = 20521;
        sArr[13] = -7639;
        sArr[14] = 22912;
        sArr[15] = 28546;
        sArr[16] = -25028;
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
