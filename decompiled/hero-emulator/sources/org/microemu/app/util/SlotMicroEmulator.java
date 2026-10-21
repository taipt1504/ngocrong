package org.microemu.app.util;

import emu.cK968;
import java.io.InputStream;
import java.util.Locale;
import java.util.Map;
import org.microemu.MIDletContext;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;
import org.microemu.app.launcher.Launcher;
import org.microemu.app.ui.swing.EmulatorSlotPanel;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/SlotMicroEmulator.class */
public class SlotMicroEmulator implements MicroEmulator {
    public final /* synthetic */ RecordStoreManager recordStoreManager;
    public /* synthetic */ Map<String, String> appProperties;
    public final /* synthetic */ Launcher launcher;
    public final /* synthetic */ EmulatorSlotPanel slotPanel;
    private static short[] fD = new short[155];

    @Override // org.microemu.MicroEmulator
    public void destroyMIDletContext(MIDletContext mIDletContext) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.slotPanel != null) {
            this.slotPanel.onMidletDestroyed();
        }
    }

    @Override // org.microemu.MicroEmulator
    public RecordStoreManager getRecordStoreManager() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.recordStoreManager;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.MicroEmulator
    public String getAppProperty(String lIIIlIlIIIIIIl) {
        String lIIIlIlIIIIIll;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688179, ((cK968.K[4] + 520) ^ 94) - 903645345).equals(lIIIlIlIIIIIIl)) {
            return mS(cK968.K[14] - 586648919, cK968.K[5] - 1168746778, cK968.K[4] - 903644006);
        }
        if (mS(cK968.K[7] ^ 249687391, ((cK968.K[12] ^ 401) + 864) ^ 1055414170, ((cK968.K[6] + 244) ^ 242) - 368077121).equals(lIIIlIlIIIIIIl)) {
            return mS(((cK968.K[6] + 388) ^ 247) - 368122232, (-1518186683) + cK968.K[9], cK968.K[3] ^ 954797642);
        }
        if (mS(cK968.K[13] - 570463712, ((cK968.K[2] + 714) ^ 165) - 1318589245, cK968.K[12] ^ 1055454775).equals(lIIIlIlIIIIIIl)) {
            return mS(cK968.K[9] - 1518186602, ((cK968.K[9] ^ 808) + 936) ^ 1518188443, ((cK968.K[0] + 194) ^ 441) - 1240713072);
        }
        if (mS((-570463678) + cK968.K[13], cK968.K[6] ^ 368121799, ((cK968.K[15] ^ 262) + 4) ^ 503769561).equals(lIIIlIlIIIIIIl)) {
            return Locale.getDefault().getLanguage();
        }
        if (mS(((cK968.K[7] ^ 553) + 602) ^ 249688538, ((cK968.K[15] ^ 799) + 720) ^ 503729903, ((cK968.K[10] ^ 391) + 502) ^ 221340782).equals(lIIIlIlIIIIIIl)) {
            return System.getProperty(mS(((cK968.K[5] ^ 574) + 734) ^ 1168747902, cK968.K[7] ^ 249687408, ((cK968.K[7] + 201) ^ 595) - 249638865), mS(cK968.K[13] - 570463625, ((cK968.K[2] + 110) ^ 745) - 1318589306, ((cK968.K[7] ^ 748) + 697) ^ 249646279));
        }
        if (this.appProperties == null || (lIIIlIlIIIIIll = this.appProperties.get(lIIIlIlIIIIIIl)) == null) {
            return null;
        }
        return lIIIlIlIIIIIll;
    }

    @Override // org.microemu.MicroEmulator
    public InputStream getResourceAsStream(String lIIIlIIllllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.slotPanel == null || this.slotPanel.getSlotContext() == null) {
            return null;
        }
        return this.slotPanel.getSlotContext().getResourceAsStream(lIIIlIIllllIlI);
    }

    public SlotMicroEmulator(Launcher lIIIlIlIIlllll, RecordStoreManager lIIIlIlIIllllI, EmulatorSlotPanel lIIIlIlIIlllIl) {
        this.launcher = lIIIlIlIIlllll;
        this.recordStoreManager = lIIIlIlIIllllI;
        this.slotPanel = lIIIlIlIIlllIl;
    }

    @Override // org.microemu.MicroEmulator
    public int checkPermission(String str) {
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

    @Override // org.microemu.MicroEmulator
    public void notifyDestroyed(MIDletContext mIDletContext) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.slotPanel != null) {
            this.slotPanel.onMidletDestroyed();
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    @Override // org.microemu.MicroEmulator
    public boolean platformRequest(String lIIIlIIllIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (this.slotPanel == null || this.slotPanel.getSlotContext() == null) ? ((cK968.K[11] + 249) ^ 885) - 790947335 : this.slotPanel.getSlotContext().platformRequest(lIIIlIIllIlIlI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getSlotId() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.slotPanel == null) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        int slotId = this.slotPanel.getSlotId();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return slotId;
    }

    /* JADX WARN: Generic types in debug info not equals: java.lang.Exception != java.util.Map<java.lang.String, java.lang.String> */
    public void setAppProperties(Map<String, String> lIIIlIlIIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.appProperties = lIIIlIlIIlIlIl;
        }
    }

    @Override // org.microemu.MicroEmulator
    public Launcher getLauncher() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.launcher;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public EmulatorSlotPanel getSlotPanel() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.slotPanel;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public SlotMicroEmulator(RecordStoreManager lIIIlIlIlIlIIl, EmulatorSlotPanel lIIIlIlIlIlIII) {
        this(null, lIIIlIlIlIlIIl, lIIIlIlIlIlIII);
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -14805;
        sArr[1] = 25693;
        sArr[2] = 13786;
        sArr[3] = -1951;
        sArr[4] = 5220;
        sArr[5] = 16456;
        sArr[6] = -12735;
        sArr[7] = -7550;
        sArr[8] = 3696;
        sArr[9] = 24801;
        sArr[10] = 21461;
        sArr[11] = -25958;
        sArr[12] = -24532;
        sArr[13] = 27175;
        sArr[14] = 2444;
        sArr[15] = -22648;
        sArr[16] = -29132;
        sArr[17] = -25522;
        sArr[18] = -10771;
        sArr[19] = 30802;
        sArr[20] = -31653;
        sArr[21] = 20527;
        sArr[22] = 5606;
        sArr[23] = 551;
        sArr[24] = -4499;
        sArr[25] = -32490;
        sArr[26] = -3135;
        sArr[27] = 29335;
        sArr[28] = -26593;
        sArr[29] = 23000;
        sArr[30] = -12015;
        sArr[31] = -16591;
        sArr[32] = 1588;
        sArr[33] = 27818;
        sArr[34] = -6659;
        sArr[35] = -32746;
        sArr[36] = -27617;
        sArr[37] = 6231;
        sArr[38] = 30202;
        sArr[39] = 25173;
        sArr[40] = 11947;
        sArr[41] = -16042;
        sArr[42] = 11158;
        sArr[43] = 685;
        sArr[44] = -2231;
        sArr[45] = -1704;
        sArr[46] = 31261;
        sArr[47] = 20543;
        sArr[48] = 7988;
        sArr[49] = 29946;
        sArr[50] = 15629;
        sArr[51] = 262;
        sArr[52] = 27919;
        sArr[53] = 8423;
        sArr[54] = 5482;
        sArr[55] = -9623;
        sArr[56] = -29139;
        sArr[57] = 28832;
        sArr[58] = -15342;
        sArr[59] = -26022;
        sArr[60] = 22506;
        sArr[61] = -24059;
        sArr[62] = -15928;
        sArr[63] = -28826;
        sArr[64] = -8565;
        sArr[65] = 31777;
        sArr[66] = -6724;
        sArr[67] = 22661;
        sArr[68] = 15518;
        sArr[69] = 182;
        sArr[70] = -519;
        sArr[71] = 16972;
        sArr[72] = -8686;
        sArr[73] = -26438;
        sArr[74] = -31754;
        sArr[75] = 21049;
        sArr[76] = 4039;
        sArr[77] = 23016;
        sArr[78] = -15971;
        sArr[79] = 22353;
        sArr[80] = 24156;
        sArr[81] = -9138;
        sArr[82] = 24011;
        sArr[83] = 12434;
        sArr[84] = -25459;
        sArr[85] = 201;
        sArr[86] = 32234;
        sArr[87] = 6747;
        sArr[88] = 26145;
        sArr[89] = -22357;
        sArr[90] = -15387;
        sArr[91] = 29226;
        sArr[92] = 32708;
        sArr[93] = 6582;
        sArr[94] = 27039;
        sArr[95] = -22629;
        sArr[96] = 11954;
        sArr[97] = 17446;
        sArr[98] = 26071;
        sArr[99] = 28746;
        sArr[100] = -923;
        sArr[101] = 4157;
        sArr[102] = -14790;
        sArr[103] = -30085;
        sArr[104] = -6463;
        sArr[105] = -30526;
        sArr[106] = 25518;
        sArr[107] = -28029;
        sArr[108] = -24565;
        sArr[109] = -26066;
        sArr[110] = 2405;
        sArr[111] = -10363;
        sArr[112] = 13961;
        sArr[113] = -23465;
        sArr[114] = -12846;
        sArr[115] = -16325;
        sArr[116] = -15190;
        sArr[117] = -8022;
        sArr[118] = 13695;
        sArr[119] = -1320;
        sArr[120] = -26834;
        sArr[121] = 16543;
        sArr[122] = 19331;
        sArr[123] = -7336;
        sArr[124] = 3952;
        sArr[125] = -7815;
        sArr[126] = 20898;
        sArr[127] = -24638;
        sArr[128] = -24905;
        sArr[129] = 17723;
        sArr[130] = 7612;
        sArr[131] = 12527;
        sArr[132] = 21658;
        sArr[133] = 2234;
        sArr[134] = -6801;
        sArr[135] = -25944;
        sArr[136] = 22269;
        sArr[137] = 2151;
        sArr[138] = 21271;
        sArr[139] = -17698;
        sArr[140] = -10382;
        sArr[141] = -30325;
        sArr[142] = -20017;
        sArr[143] = 12267;
        sArr[144] = 9958;
        sArr[145] = -15120;
        sArr[146] = -17043;
        sArr[147] = -28492;
        sArr[148] = -29513;
        sArr[149] = -16165;
        sArr[150] = 25928;
        sArr[151] = 10921;
        sArr[152] = -271;
        sArr[153] = 8343;
        sArr[154] = -29881;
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
