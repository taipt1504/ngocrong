package org.microemu.app.ui.swing;

import emu.cK968;
import javax.swing.JButton;
import javax.swing.JPanel;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/SwingDialogPanel.class */
public class SwingDialogPanel extends JPanel {
    public /* synthetic */ boolean b;
    public /* synthetic */ boolean a;
    public /* synthetic */ JButton btOk = new JButton(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688164, ((cK968.K[4] + 520) ^ 94) - 903645450));
    public /* synthetic */ JButton btCancel = new JButton(mS(cK968.K[14] - 586648938, cK968.K[5] - 1168746785, cK968.K[4] - 903645098));
    private static short[] fD = new short[8];

    static {
        mS_i0(fD);
    }

    public boolean isExtraButtonPressed() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void hideNotify() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public JButton getExtraButton() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return null;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void showNotify() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    public boolean check(boolean z) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -25049;
        sArr[1] = 11371;
        sArr[2] = -16950;
        sArr[3] = -10176;
        sArr[4] = -27559;
        sArr[5] = -6091;
        sArr[6] = 20012;
        sArr[7] = 12911;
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
