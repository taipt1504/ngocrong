package org.microemu.cldc.file;

import emu.cK968;
import java.util.Map;
import org.microemu.app.util.MIDletSystemProperties;
import org.microemu.log.Logger;
import org.microemu.microedition.ImplFactory;
import org.microemu.microedition.ImplementationInitialization;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/file/FileSystem.class */
public class FileSystem implements ImplementationInitialization {
    public static /* synthetic */ Class c;
    public /* synthetic */ FileSystemConnectorImpl a;
    public static final /* synthetic */ String detectionProperty;
    public static /* synthetic */ Class b;
    public static final /* synthetic */ String fsRootConfigProperty;
    public static final /* synthetic */ String fsSingleConfigProperty;
    private static short[] fD = new short[190];

    public static void unregisterImplementation(FileSystemConnectorImpl llllIIllllIllI) throws Throwable {
        Class clsA;
        Class clsA2;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        MIDletSystemProperties.clearProperty(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688141, ((cK968.K[4] + 520) ^ 94) - 903644671));
        ImplFactory.unregistedGCF(mS(cK968.K[14] - 586648897, cK968.K[5] - 1168746787, cK968.K[4] - 903643619), llllIIllllIllI);
        if (b == null) {
            clsA = a(mS(cK968.K[7] ^ 249687378, ((cK968.K[12] ^ 401) + 864) ^ 1055414206, ((cK968.K[6] + 244) ^ 242) - 368080204));
            b = clsA;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsA = b;
        }
        if (c == null) {
            clsA2 = a(mS(((cK968.K[6] + 388) ^ 247) - 368122191, (-1518186646) + cK968.K[9], cK968.K[3] ^ 954800118));
            c = clsA2;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsA2 = c;
        }
        ImplFactory.unregister(clsA, clsA2);
    }

    @Override // org.microemu.microedition.ImplementationInitialization
    public void notifyMIDletDestroyed() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        FileSystemConnectorImpl fileSystemConnectorImpl = this.a;
        if (fileSystemConnectorImpl.a.size() > 0) {
            Logger.warn(mS(((cK968.K[11] + 249) ^ 885) - 790947194, cK968.K[4] ^ 903688172, ((cK968.K[4] + 520) ^ 94) - 903640081) + fileSystemConnectorImpl.a.size() + mS(cK968.K[14] - 586648789, cK968.K[5] - 1168746769, cK968.K[4] - 903639025));
        }
    }

    public static Class a(String llllIIlllIlIlI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(llllIIlllIlIlI);
        } catch (ClassNotFoundException llllIIlllIlIll) {
            throw new NoClassDefFoundError().initCause(llllIIlllIlIll);
        }
    }

    @Override // org.microemu.microedition.ImplementationInitialization
    public void registerImplementation(Map llllIIlllllllI) throws Throwable {
        Class clsA;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String str = (String) llllIIlllllllI.get(mS(((cK968.K[11] + 249) ^ 885) - 790947162, cK968.K[4] ^ 903688160, ((cK968.K[4] + 520) ^ 94) - 903643069));
        String llllIIlllllIII = (String) llllIIlllllllI.get(mS(cK968.K[14] - 586648761, cK968.K[5] - 1168746783, cK968.K[4] - 903642351));
        this.a = new FileSystemConnectorImpl(str);
        ImplFactory.registerGCF(mS(cK968.K[7] ^ 249687382, ((cK968.K[12] ^ 401) + 864) ^ 1055414155, ((cK968.K[6] + 244) ^ 242) - 368077367), this.a);
        if (b == null) {
            clsA = a(mS(((cK968.K[6] + 388) ^ 247) - 368122240, (-1518186642) + cK968.K[9], cK968.K[3] ^ 954797231));
            b = clsA;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsA = b;
        }
        ImplFactory.register(clsA, new FileSystemRegistryImpl(str, llllIIlllllIII));
        MIDletSystemProperties.setProperty(mS(cK968.K[13] - 570463775, ((cK968.K[2] + 714) ^ 165) - 1318589228, cK968.K[12] ^ 1055456783), mS(cK968.K[9] - 1518186504, ((cK968.K[9] ^ 808) + 936) ^ 1518188432, ((cK968.K[0] + 194) ^ 441) - 1240709541));
    }

    @Override // org.microemu.microedition.ImplementationInitialization
    public void notifyMIDletStart() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    static {
        mS_i0(fD);
        fsRootConfigProperty = mS(173, 6, 45555);
        detectionProperty = mS(0, 43, 43953);
        fsSingleConfigProperty = mS(179, 8, 45815);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 13886;
        sArr[1] = -27564;
        sArr[2] = 9711;
        sArr[3] = -6088;
        sArr[4] = 9297;
        sArr[5] = 28777;
        sArr[6] = -8660;
        sArr[7] = -3481;
        sArr[8] = 32325;
        sArr[9] = 4336;
        sArr[10] = 17320;
        sArr[11] = -30097;
        sArr[12] = -20487;
        sArr[13] = -28134;
        sArr[14] = 337;
        sArr[15] = -12433;
        sArr[16] = -4594;
        sArr[17] = 5252;
        sArr[18] = -8706;
        sArr[19] = -12219;
        sArr[20] = -21438;
        sArr[21] = -6021;
        sArr[22] = 13853;
        sArr[23] = 23158;
        sArr[24] = 30292;
        sArr[25] = -16130;
        sArr[26] = -15431;
        sArr[27] = 2686;
        sArr[28] = 12298;
        sArr[29] = 29195;
        sArr[30] = -7840;
        sArr[31] = -24740;
        sArr[32] = 5663;
        sArr[33] = -23439;
        sArr[34] = 19982;
        sArr[35] = 2099;
        sArr[36] = -4816;
        sArr[37] = 28940;
        sArr[38] = 28045;
        sArr[39] = 9030;
        sArr[40] = -26972;
        sArr[41] = 8205;
        sArr[42] = 19337;
        sArr[43] = -7600;
        sArr[44] = -20500;
        sArr[45] = -28197;
        sArr[46] = 18754;
        sArr[47] = -22675;
        sArr[48] = 11912;
        sArr[49] = 1050;
        sArr[50] = 28089;
        sArr[51] = 12446;
        sArr[52] = 13473;
        sArr[53] = 24741;
        sArr[54] = 3582;
        sArr[55] = -23945;
        sArr[56] = -27123;
        sArr[57] = 20670;
        sArr[58] = -19470;
        sArr[59] = -21963;
        sArr[60] = -6197;
        sArr[61] = -26140;
        sArr[62] = -18008;
        sArr[63] = 18268;
        sArr[64] = 20051;
        sArr[65] = -29621;
        sArr[66] = -10806;
        sArr[67] = -18289;
        sArr[68] = -11112;
        sArr[69] = -30542;
        sArr[70] = 11756;
        sArr[71] = 4678;
        sArr[72] = 24092;
        sArr[73] = -28465;
        sArr[74] = 1024;
        sArr[75] = -28090;
        sArr[76] = -6178;
        sArr[77] = -9771;
        sArr[78] = 12728;
        sArr[79] = -18612;
        sArr[80] = 11874;
        sArr[81] = 5179;
        sArr[82] = 9690;
        sArr[83] = 4223;
        sArr[84] = -7032;
        sArr[85] = -10044;
        sArr[86] = 3547;
        sArr[87] = 4694;
        sArr[88] = -25045;
        sArr[89] = 4319;
        sArr[90] = 31695;
        sArr[91] = -3434;
        sArr[92] = -14290;
        sArr[93] = -3515;
        sArr[94] = 14727;
        sArr[95] = 30527;
        sArr[96] = 5806;
        sArr[97] = 31972;
        sArr[98] = -10913;
        sArr[99] = -10038;
        sArr[100] = -15135;
        sArr[101] = -7975;
        sArr[102] = 13756;
        sArr[103] = -1257;
        sArr[104] = -26891;
        sArr[105] = 16480;
        sArr[106] = 856;
        sArr[107] = 799;
        sArr[108] = -8279;
        sArr[109] = -20054;
        sArr[110] = 18945;
        sArr[111] = -12287;
        sArr[112] = -2370;
        sArr[113] = 7378;
        sArr[114] = 23919;
        sArr[115] = 24760;
        sArr[116] = 19665;
        sArr[117] = 233;
        sArr[118] = -8790;
        sArr[119] = -9496;
        sArr[120] = 9924;
        sArr[121] = -30611;
        sArr[122] = -15575;
        sArr[123] = -19731;
        sArr[124] = -6278;
        sArr[125] = -20069;
        sArr[126] = 2512;
        sArr[127] = 18412;
        sArr[128] = 1679;
        sArr[129] = 32002;
        sArr[130] = -14978;
        sArr[131] = -28475;
        sArr[132] = -6976;
        sArr[133] = 12540;
        sArr[134] = -29283;
        sArr[135] = -1290;
        sArr[136] = 9940;
        sArr[137] = 8318;
        sArr[138] = 825;
        sArr[139] = 11006;
        sArr[140] = -12406;
        sArr[141] = -26274;
        sArr[142] = 12690;
        sArr[143] = 4014;
        sArr[144] = 22195;
        sArr[145] = -6883;
        sArr[146] = -27206;
        sArr[147] = -32559;
        sArr[148] = -790;
        sArr[149] = 6334;
        sArr[150] = 5463;
        sArr[151] = 17045;
        sArr[152] = 19757;
        sArr[153] = 926;
        sArr[154] = -18158;
        sArr[155] = 12631;
        sArr[156] = 29929;
        sArr[157] = -19708;
        sArr[158] = 23241;
        sArr[159] = -23427;
        sArr[160] = -25224;
        sArr[161] = 1836;
        sArr[162] = 3751;
        sArr[163] = 15278;
        sArr[164] = 1969;
        sArr[165] = 29589;
        sArr[166] = -16626;
        sArr[167] = -9881;
        sArr[168] = 5437;
        sArr[169] = 19374;
        sArr[170] = 26914;
        sArr[171] = -20121;
        sArr[172] = 27899;
        sArr[173] = 20796;
        sArr[174] = 27141;
        sArr[175] = -18428;
        sArr[176] = 12056;
        sArr[177] = 23742;
        sArr[178] = -27297;
        sArr[179] = -32538;
        sArr[180] = 7409;
        sArr[181] = 2284;
        sArr[182] = 19790;
        sArr[183] = 807;
        sArr[184] = 16125;
        sArr[185] = -3994;
        sArr[186] = -21550;
        sArr[187] = 17084;
        sArr[188] = 32575;
        sArr[189] = -30392;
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
