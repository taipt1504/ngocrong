package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import org.microemu.RecordStoreManager;
import org.microemu.app.Config;
import org.microemu.app.ui.swing.RecordStoreChangePanel;
import org.microemu.app.ui.swing.RecordStoreManagerDialog;
import org.microemu.app.ui.swing.SwingDialogWindow;
import org.microemu.app.util.FileRecordStoreManager;
import org.microemu.log.Logger;
import org.microemu.util.MemoryRecordStoreManager;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/recordStoreTypeChangeListener.class */
public final class recordStoreTypeChangeListener implements ActionListener {
    public final /* synthetic */ RecordStoreManagerDialog a;
    private static short[] fD = new short[158];

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [boolean, int] */
    public final void actionPerformed(ActionEvent actionEvent) {
        Object lIIllIlIlIIlllI;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (RecordStoreManagerDialog.a(this.a) == null) {
            RecordStoreManagerDialog.a(this.a, new RecordStoreChangePanel(RecordStoreManagerDialog.b(this.a)));
        }
        if (SwingDialogWindow.show(this.a, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688176, ((cK968.K[4] + 520) ^ 94) - 903645326), RecordStoreManagerDialog.a(this.a), cK968.K[14] - 586648939)) {
            String lIIllIlIlIIllIl = RecordStoreManagerDialog.a(this.a).getSelectedRecordStoreName();
            if (lIIllIlIlIIllIl.equals(RecordStoreManagerDialog.b(this.a).getRecordStoreManager().getName()) || JOptionPane.showConfirmDialog(this.a, mS(cK968.K[5] - 1168746769, cK968.K[4] - 903688056, cK968.K[7] ^ 249646757), mS(((cK968.K[12] ^ 401) + 864) ^ 1055414027, ((cK968.K[6] + 244) ^ 242) - 368121905, ((cK968.K[6] + 388) ^ 247) - 368074352), (-1518186691) + cK968.K[9], cK968.K[3] ^ 954838594) != 0) {
                return;
            }
            int lIIllIlIlIlIIlI = RecordStoreManagerDialog.c(this.a).getRowCount() - (cK968.K[13] - 570463774);
            while (lIIllIlIlIlIIlI >= 0) {
                RecordStoreManagerDialog.c(this.a).removeRow(lIIllIlIlIlIIlI);
                lIIllIlIlIlIIlI--;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            if (lIIllIlIlIIllIl.equals(mS(((cK968.K[2] + 714) ^ 165) - 1318589130, cK968.K[12] ^ 1055413679, cK968.K[9] - 1518138271))) {
                lIIllIlIlIIlllI = new FileRecordStoreManager();
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                lIIllIlIlIIlllI = new MemoryRecordStoreManager();
            }
            RecordStoreManagerDialog.b(this.a).setRecordStoreManager((RecordStoreManager) lIIllIlIlIIlllI);
            Config.setRecordStoreManagerClassName(lIIllIlIlIIlllI.getClass().getName());
            this.a.refresh();
            try {
                RecordStoreManagerDialog.b(this.a).initMIDlet(((cK968.K[9] ^ 808) + 936) ^ 1518188434);
            } catch (Exception lIIllIlIlIlIIII) {
                Logger.error((Throwable) lIIllIlIlIlIIII);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (Throwable lIIllIlIlIIllll) {
                throw new RuntimeException(lIIllIlIlIIllll);
            }
        }
    }

    public recordStoreTypeChangeListener(RecordStoreManagerDialog lIIllIlIlIllIIl) {
        this.a = lIIllIlIlIllIIl;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -8661;
        sArr[1] = 5216;
        sArr[2] = 19931;
        sArr[3] = -32671;
        sArr[4] = -924;
        sArr[5] = -1976;
        sArr[6] = 17983;
        sArr[7] = -23935;
        sArr[8] = 28272;
        sArr[9] = -14111;
        sArr[10] = -17451;
        sArr[11] = -7526;
        sArr[12] = 26670;
        sArr[13] = 21029;
        sArr[14] = 22925;
        sArr[15] = -26744;
        sArr[16] = 15931;
        sArr[17] = 17485;
        sArr[18] = -4630;
        sArr[19] = 79;
        sArr[20] = 13398;
        sArr[21] = 8278;
        sArr[22] = 32162;
        sArr[23] = 4740;
        sArr[24] = 11802;
        sArr[25] = -16181;
        sArr[26] = -25601;
        sArr[27] = 6724;
        sArr[28] = 6104;
        sArr[29] = 18929;
        sArr[30] = -7860;
        sArr[31] = 18282;
        sArr[32] = -29083;
        sArr[33] = 11351;
        sArr[34] = 24020;
        sArr[35] = -16229;
        sArr[36] = 17566;
        sArr[37] = 28864;
        sArr[38] = 32147;
        sArr[39] = 29268;
        sArr[40] = -8662;
        sArr[41] = -24357;
        sArr[42] = 3087;
        sArr[43] = -11694;
        sArr[44] = 18408;
        sArr[45] = 14817;
        sArr[46] = -7842;
        sArr[47] = 32601;
        sArr[48] = 9840;
        sArr[49] = 9288;
        sArr[50] = -29209;
        sArr[51] = 22668;
        sArr[52] = 19605;
        sArr[53] = -18223;
        sArr[54] = -2688;
        sArr[55] = 31331;
        sArr[56] = -16839;
        sArr[57] = -20242;
        sArr[58] = -13347;
        sArr[59] = 6820;
        sArr[60] = 18490;
        sArr[61] = 4690;
        sArr[62] = -14035;
        sArr[63] = 30537;
        sArr[64] = -22976;
        sArr[65] = -23432;
        sArr[66] = 3575;
        sArr[67] = -14212;
        sArr[68] = -15227;
        sArr[69] = 30817;
        sArr[70] = 30192;
        sArr[71] = 29235;
        sArr[72] = -10617;
        sArr[73] = 12542;
        sArr[74] = 29679;
        sArr[75] = -3404;
        sArr[76] = -24501;
        sArr[77] = -3520;
        sArr[78] = -22211;
        sArr[79] = 12092;
        sArr[80] = -29105;
        sArr[81] = -19341;
        sArr[82] = 7686;
        sArr[83] = -10135;
        sArr[84] = -27532;
        sArr[85] = 20588;
        sArr[86] = 26083;
        sArr[87] = -3518;
        sArr[88] = 24216;
        sArr[89] = -20225;
        sArr[90] = 9149;
        sArr[91] = -15742;
        sArr[92] = 8218;
        sArr[93] = 27179;
        sArr[94] = -14068;
        sArr[95] = -212;
        sArr[96] = -31201;
        sArr[97] = -13149;
        sArr[98] = 9748;
        sArr[99] = 22618;
        sArr[100] = 1124;
        sArr[101] = 4220;
        sArr[102] = -6701;
        sArr[103] = -17903;
        sArr[104] = -4503;
        sArr[105] = 4370;
        sArr[106] = 17357;
        sArr[107] = -1390;
        sArr[108] = 18474;
        sArr[109] = -3555;
        sArr[110] = 16668;
        sArr[111] = 24347;
        sArr[112] = -31184;
        sArr[113] = -17258;
        sArr[114] = -22989;
        sArr[115] = 26698;
        sArr[116] = -21421;
        sArr[117] = -28533;
        sArr[118] = 1478;
        sArr[119] = 21027;
        sArr[120] = 3703;
        sArr[121] = -9950;
        sArr[122] = 3018;
        sArr[123] = 8931;
        sArr[124] = 30589;
        sArr[125] = 22924;
        sArr[126] = -7703;
        sArr[127] = -18421;
        sArr[128] = -8448;
        sArr[129] = -21306;
        sArr[130] = -31423;
        sArr[131] = 8508;
        sArr[132] = 17572;
        sArr[133] = 24733;
        sArr[134] = 25984;
        sArr[135] = -27941;
        sArr[136] = -4303;
        sArr[137] = -32612;
        sArr[138] = -19580;
        sArr[139] = 31515;
        sArr[140] = -18611;
        sArr[141] = -5797;
        sArr[142] = 12687;
        sArr[143] = -8277;
        sArr[144] = -2378;
        sArr[145] = 23850;
        sArr[146] = 11688;
        sArr[147] = -12051;
        sArr[148] = -15122;
        sArr[149] = -24390;
        sArr[150] = -4775;
        sArr[151] = 6836;
        sArr[152] = 24312;
        sArr[153] = 16549;
        sArr[154] = 7005;
        sArr[155] = 804;
        sArr[156] = -12364;
        sArr[157] = 29003;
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
