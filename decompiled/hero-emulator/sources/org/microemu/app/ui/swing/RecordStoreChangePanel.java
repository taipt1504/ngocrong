package org.microemu.app.ui.swing;

import emu.cK968;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import org.microemu.app.Common;
import org.microemu.app.util.FileRecordStoreManager;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/RecordStoreChangePanel.class */
public class RecordStoreChangePanel extends SwingDialogPanel {
    public /* synthetic */ Common c;
    public /* synthetic */ JComboBox d;
    private static short[] fD = new short[54];

    @Override // org.microemu.app.ui.swing.SwingDialogPanel
    public void showNotify() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!(this.c.getRecordStoreManager() instanceof FileRecordStoreManager)) {
            this.d.setSelectedIndex(cK968.K[4] ^ 903688167);
            return;
        }
        this.d.setSelectedIndex(((cK968.K[11] + 249) ^ 885) - 790947335);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public RecordStoreChangePanel(Common lllIlllIllIlllI) {
        String[] strArr = new String[((cK968.K[11] + 249) ^ 885) - 790947333];
        strArr[cK968.K[4] ^ 903688166] = mS(((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648923, cK968.K[5] - 1168703332);
        strArr[cK968.K[4] - 903688165] = mS(cK968.K[7] ^ 249687404, ((cK968.K[12] ^ 401) + 864) ^ 1055414172, ((cK968.K[6] + 244) ^ 242) - 368078044);
        this.d = new JComboBox(strArr);
        this.c = lllIlllIllIlllI;
        add(new JLabel(mS(((cK968.K[6] + 388) ^ 247) - 368122251, (-1518186673) + cK968.K[9], cK968.K[3] ^ 954794059)));
        add(this.d);
    }

    public String getSelectedRecordStoreName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (String) this.d.getSelectedItem();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -468;
        sArr[1] = 1123;
        sArr[2] = 11764;
        sArr[3] = 8263;
        sArr[4] = -13213;
        sArr[5] = 22617;
        sArr[6] = 26172;
        sArr[7] = 4759;
        sArr[8] = 13941;
        sArr[9] = 22752;
        sArr[10] = -5160;
        sArr[11] = 2721;
        sArr[12] = -10197;
        sArr[13] = -5590;
        sArr[14] = -20095;
        sArr[15] = -24703;
        sArr[16] = 26174;
        sArr[17] = -15294;
        sArr[18] = -31266;
        sArr[19] = -32697;
        sArr[20] = -27576;
        sArr[21] = 30792;
        sArr[22] = -23005;
        sArr[23] = 10840;
        sArr[24] = -16740;
        sArr[25] = -32537;
        sArr[26] = -19561;
        sArr[27] = 4702;
        sArr[28] = -14;
        sArr[29] = 18953;
        sArr[30] = -5810;
        sArr[31] = -18592;
        sArr[32] = 3685;
        sArr[33] = 21619;
        sArr[34] = -16914;
        sArr[35] = 16439;
        sArr[36] = -3059;
        sArr[37] = 22600;
        sArr[38] = -535;
        sArr[39] = -21950;
        sArr[40] = 13960;
        sArr[41] = 4401;
        sArr[42] = 9195;
        sArr[43] = 19122;
        sArr[44] = 18390;
        sArr[45] = -30249;
        sArr[46] = -3796;
        sArr[47] = 32551;
        sArr[48] = 9806;
        sArr[49] = 5286;
        sArr[50] = 28229;
        sArr[51] = 20586;
        sArr[52] = -13309;
        sArr[53] = 8405;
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
