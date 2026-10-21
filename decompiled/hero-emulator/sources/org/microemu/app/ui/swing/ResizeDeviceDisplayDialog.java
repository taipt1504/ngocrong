package org.microemu.app.ui.swing;

import emu.cK968;
import emu.class_aD;
import emu.class_aE;
import javax.swing.JButton;
import javax.swing.JLabel;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/ResizeDeviceDisplayDialog.class */
public class ResizeDeviceDisplayDialog extends SwingDialogPanel {
    private static short[] fD = new short[17];
    public /* synthetic */ class_aE c = new class_aE(this, ((cK968.K[11] + 249) ^ 885) - 790947330, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903678625);
    public /* synthetic */ class_aE d = new class_aE(this, cK968.K[14] - 586648935, cK968.K[5] - 1168746790, cK968.K[4] - 903678167);

    public static class_aE b(ResizeDeviceDisplayDialog lIIIllIIIlIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIIllIIIlIllll.d;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setDeviceDisplaySize(int lIIIllIIIlllllI, int lIIIllIIIllllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.setText("" + lIIIllIIIlllllI);
            this.d.setText("" + lIIIllIIIllllIl);
        }
    }

    public int getDeviceDisplayHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return Integer.parseInt(this.d.getText());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public ResizeDeviceDisplayDialog() {
        add(new JLabel(mS(cK968.K[7] ^ 249687421, ((cK968.K[12] ^ 401) + 864) ^ 1055414153, ((cK968.K[6] + 244) ^ 242) - 368078664)));
        add(this.c);
        add(new JLabel(mS(((cK968.K[6] + 388) ^ 247) - 368122281, (-1518186684) + cK968.K[9], cK968.K[3] ^ 954795938)));
        add(this.d);
        JButton jButton = new JButton(mS(cK968.K[13] - 570463762, ((cK968.K[2] + 714) ^ 165) - 1318589267, cK968.K[12] ^ 1055457043));
        jButton.addActionListener(new class_aD(this));
        add(jButton);
    }

    static {
        mS_i0(fD);
    }

    public int getDeviceDisplayWidth() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return Integer.parseInt(this.c.getText());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static class_aE a(ResizeDeviceDisplayDialog lIIIllIIIllIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIIllIIIllIIlI.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -475;
        sArr[1] = -25506;
        sArr[2] = -6691;
        sArr[3] = -12190;
        sArr[4] = 1131;
        sArr[5] = -32699;
        sArr[6] = -525;
        sArr[7] = -11707;
        sArr[8] = -10613;
        sArr[9] = 8446;
        sArr[10] = -17425;
        sArr[11] = -25932;
        sArr[12] = -12218;
        sArr[13] = 2535;
        sArr[14] = -18101;
        sArr[15] = -185;
        sArr[16] = 1634;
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
