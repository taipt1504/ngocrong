package org.microemu.app.util;

import emu.bh;
import emu.cK968;
import java.util.Map;
import java.util.WeakHashMap;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.log.Logger;
import org.microemu.util.ThreadUtils;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/MIDletThread.class */
public class MIDletThread extends Thread {
    public static /* synthetic */ int c;
    public static /* synthetic */ Class e;
    public /* synthetic */ String d;
    public static /* synthetic */ Map b;
    public static /* synthetic */ int graceTerminationPeriod;
    public static /* synthetic */ boolean a;
    private static short[] fD = new short[252];

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            super.run();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable lIIlIIIlllllIll) {
            Logger.debug(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688181, ((cK968.K[4] + 520) ^ 94) - 903645127), lIIlIIIlllllIll);
        }
    }

    public static boolean hasRunningThreads(MIDletContext mIDletContext) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public MIDletThread() throws Throwable {
        super(mS(((cK968.K[11] + 249) ^ 885) - 790947316, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903644794) + a());
        a(this);
    }

    public MIDletThread(Runnable lIIlIIlIIIllIII) throws Throwable {
        super(lIIlIIlIIIllIII, mS(((cK968.K[11] + 249) ^ 885) - 790947316, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903644794) + a());
        a(this);
    }

    public static void a(MIDletThread lIIlIIlIIIIIIlI) throws Throwable {
        Class clsA;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        MIDletContext lIIlIIlIIIIIIIl = MIDletBridge.getMIDletContext();
        if (lIIlIIlIIIIIIIl == null) {
            Logger.error(mS(((cK968.K[11] + 249) ^ 885) - 790947303, cK968.K[4] ^ 903688128, ((cK968.K[4] + 520) ^ 94) - 903643582), new Throwable());
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (e == null) {
            clsA = a(mS(cK968.K[14] - 586648870, cK968.K[5] - 1168746757, cK968.K[4] - 903646146));
            e = clsA;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsA = e;
        }
        lIIlIIlIIIIIIlI.d = ThreadUtils.getCallLocation(clsA.getName());
        Map map = (Map) b.get(lIIlIIlIIIIIIIl);
        Map weakHashMap = map;
        if (map == null) {
            weakHashMap = new WeakHashMap();
            b.put(lIIlIIlIIIIIIIl, weakHashMap);
        }
        weakHashMap.put(lIIlIIlIIIIIIlI, lIIlIIlIIIIIIIl);
    }

    static {
        mS_i0(fD);
        graceTerminationPeriod = 5000;
        a = false;
        b = new WeakHashMap();
    }

    public static synchronized int a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i2 = c;
        c = i2 + (((cK968.K[11] + 249) ^ 885) - 790947334);
        return i2;
    }

    public MIDletThread(String lIIlIIlIIIIlIIl) throws Throwable {
        super(mS(((cK968.K[11] + 249) ^ 885) - 790947316, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903644794) + lIIlIIlIIIIlIIl);
        a(this);
    }

    public MIDletThread(Runnable lIIlIIlIIIlIIIl, String lIIlIIlIIIlIIII) throws Throwable {
        super(lIIlIIlIIIlIIIl, mS(((cK968.K[11] + 249) ^ 885) - 790947316, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903644794) + lIIlIIlIIIlIIII);
        a(this);
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [boolean, int] */
    public static void contextDestroyed(MIDletContext lIIlIIIllllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIlIIIllllIlII != null) {
            Map lIIlIIIllllIlIl = (Map) b.remove(lIIlIIIllllIlII);
            if (lIIlIIIllllIlIl != null && lIIlIIIllllIlIl.size() != 0) {
                a = ((cK968.K[11] + 249) ^ 885) - 790947334;
                new bh(mS(cK968.K[4] ^ 903688078, ((cK968.K[4] + 520) ^ 94) - 903688601, cK968.K[14] - 586601775), lIIlIIIllllIlIl).start();
            }
            MIDletTimer.contextDestroyed(lIIlIIIllllIlII);
        }
    }

    public static Class a(String lIIlIIIlllIllIl) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lIIlIIIlllIllIl);
        } catch (ClassNotFoundException lIIlIIIlllIlllI) {
            throw new NoClassDefFoundError().initCause(lIIlIIIlllIlllI);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Map lIIlIIIlllIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        long lIIlIIIlllIIIII = System.currentTimeMillis() + ((long) graceTerminationPeriod);
        for (Object lIIlIIIlllIIIll : lIIlIIIlllIIIIl.keySet()) {
            if (lIIlIIIlllIIIll != null) {
                if (lIIlIIIlllIIIll instanceof MIDletThread) {
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                    MIDletThread lIIlIIIlllIIIlI = (MIDletThread) lIIlIIIlllIIIll;
                    if (lIIlIIIlllIIIlI.isAlive()) {
                        Logger.info(mS(((cK968.K[2] + 714) ^ 165) - 1318589099, cK968.K[12] ^ 1055413683, cK968.K[9] - 1518141296) + lIIlIIIlllIIIlI.getName() + mS(((cK968.K[9] ^ 808) + 936) ^ 1518188330, ((cK968.K[0] + 194) ^ 441) - 1240755552, (-570417795) + cK968.K[13]));
                        while (lIIlIIIlllIIIII > System.currentTimeMillis() && lIIlIIIlllIIIlI.isAlive()) {
                            try {
                                lIIlIIIlllIIIlI.join(700L);
                                int i3 = cK968.K[1];
                                if (((i3 * (i3 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } catch (InterruptedException e2) {
                                int i4 = cK968.K[1];
                                if (((i4 * (i4 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                        }
                        if (lIIlIIIlllIIIlI.isAlive()) {
                            Logger.warn(mS(cK968.K[6] ^ 368121706, ((cK968.K[15] ^ 262) + 4) ^ 503729720, ((cK968.K[7] ^ 553) + 602) ^ 249644477) + lIIlIIIlllIIIlI.getName() + mS(((cK968.K[15] ^ 799) + 720) ^ 503729719, ((cK968.K[10] ^ 391) + 502) ^ 221372082, ((cK968.K[5] ^ 574) + 734) ^ 1168710601) + ThreadUtils.getTreadStackTrace(lIIlIIIlllIIIlI));
                            if (lIIlIIIlllIIIlI.d != null) {
                                Logger.info(mS(cK968.K[7] ^ 249687457, ((cK968.K[7] + 201) ^ 595) - 249687048, cK968.K[13] - 570428892) + lIIlIIIlllIIIlI.getName() + mS(((cK968.K[2] + 110) ^ 745) - 1318589078, ((cK968.K[7] ^ 748) + 697) ^ 249688665, cK968.K[3] ^ 954803671) + lIIlIIIlllIIIlI.d);
                            }
                            lIIlIIIlllIIIlI.interrupt();
                        }
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Logger.debug(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414041, ((cK968.K[6] + 244) ^ 242) - 368121893, ((cK968.K[6] + 388) ^ 247) - 368073202) + lIIlIIIlllIIIll.getClass().getName() + mS((-1518186520) + cK968.K[9], cK968.K[3] ^ 954838592, cK968.K[13] - 570418645));
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
        }
        Logger.debug(mS(((cK968.K[11] + 249) ^ 885) - 790947208, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903640969) + lIIlIIIlllIIIIl.size() + mS(cK968.K[14] - 586648809, cK968.K[5] - 1168746772, cK968.K[4] - 903639822));
        a = cK968.K[7] ^ 249687421;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -2515;
        sArr[1] = 21589;
        sArr[2] = 24052;
        sArr[3] = 22602;
        sArr[4] = 13411;
        sArr[5] = -18337;
        sArr[6] = 7735;
        sArr[7] = -17767;
        sArr[8] = 3703;
        sArr[9] = 12522;
        sArr[10] = -3125;
        sArr[11] = 6816;
        sArr[12] = 8234;
        sArr[13] = -17879;
        sArr[14] = -1662;
        sArr[15] = -4222;
        sArr[16] = 26173;
        sArr[17] = 9299;
        sArr[18] = 26116;
        sArr[19] = -12247;
        sArr[20] = -11212;
        sArr[21] = -18390;
        sArr[22] = 24072;
        sArr[23] = 21097;
        sArr[24] = -16705;
        sArr[25] = 14633;
        sArr[26] = 15332;
        sArr[27] = 10817;
        sArr[28] = -18471;
        sArr[29] = -28182;
        sArr[30] = 6451;
        sArr[31] = -26799;
        sArr[32] = 24093;
        sArr[33] = 17574;
        sArr[34] = -4827;
        sArr[35] = 31002;
        sArr[36] = -6861;
        sArr[37] = 6415;
        sArr[38] = -19066;
        sArr[39] = -29879;
        sArr[40] = -14683;
        sArr[41] = -4070;
        sArr[42] = 890;
        sArr[43] = 25297;
        sArr[44] = -4263;
        sArr[45] = -9856;
        sArr[46] = 25139;
        sArr[47] = -18351;
        sArr[48] = 32492;
        sArr[49] = 7318;
        sArr[50] = -6859;
        sArr[51] = -20217;
        sArr[52] = -15072;
        sArr[53] = -24294;
        sArr[54] = 15735;
        sArr[55] = 13146;
        sArr[56] = 11959;
        sArr[57] = -26592;
        sArr[58] = -7286;
        sArr[59] = 4832;
        sArr[60] = 28520;
        sArr[61] = -3735;
        sArr[62] = -15804;
        sArr[63] = 12354;
        sArr[64] = 16125;
        sArr[65] = -23405;
        sArr[66] = 25924;
        sArr[67] = 22775;
        sArr[68] = -31470;
        sArr[69] = -3798;
        sArr[70] = -612;
        sArr[71] = 25175;
        sArr[72] = -16867;
        sArr[73] = 24778;
        sArr[74] = 27648;
        sArr[75] = 31302;
        sArr[76] = 8150;
        sArr[77] = -32273;
        sArr[78] = -1728;
        sArr[79] = 24416;
        sArr[80] = 28259;
        sArr[81] = 15449;
        sArr[82] = -2600;
        sArr[83] = -18275;
        sArr[84] = 1184;
        sArr[85] = 4288;
        sArr[86] = 30095;
        sArr[87] = -9626;
        sArr[88] = -22996;
        sArr[89] = -10019;
        sArr[90] = -7151;
        sArr[91] = -15784;
        sArr[92] = -4121;
        sArr[93] = -9760;
        sArr[94] = 8529;
        sArr[95] = -26800;
        sArr[96] = -20877;
        sArr[97] = -19383;
        sArr[98] = -23061;
        sArr[99] = 28813;
        sArr[100] = -27504;
        sArr[101] = 14544;
        sArr[102] = -29187;
        sArr[103] = -11722;
        sArr[104] = 5856;
        sArr[105] = -20397;
        sArr[106] = -1211;
        sArr[107] = 31499;
        sArr[108] = 6047;
        sArr[109] = -26186;
        sArr[110] = 31228;
        sArr[111] = 24589;
        sArr[112] = -4438;
        sArr[113] = -11040;
        sArr[114] = -10917;
        sArr[115] = -18204;
        sArr[116] = 9445;
        sArr[117] = 6342;
        sArr[118] = -2624;
        sArr[119] = 2835;
        sArr[120] = -26895;
        sArr[121] = 12388;
        sArr[122] = 11092;
        sArr[123] = -27877;
        sArr[124] = 8111;
        sArr[125] = -15962;
        sArr[126] = -13811;
        sArr[127] = -24661;
        sArr[128] = -31042;
        sArr[129] = 5348;
        sArr[130] = 25987;
        sArr[131] = -14187;
        sArr[132] = 11432;
        sArr[133] = -14148;
        sArr[134] = -25221;
        sArr[135] = 25270;
        sArr[136] = 1804;
        sArr[137] = -22345;
        sArr[138] = -13471;
        sArr[139] = -11570;
        sArr[140] = -14512;
        sArr[141] = -30373;
        sArr[142] = 14784;
        sArr[143] = -30788;
        sArr[144] = -303;
        sArr[145] = 17723;
        sArr[146] = -27174;
        sArr[147] = 2183;
        sArr[148] = 9368;
        sArr[149] = 10444;
        sArr[150] = -6848;
        sArr[151] = 31395;
        sArr[152] = -8455;
        sArr[153] = -7252;
        sArr[154] = -12004;
        sArr[155] = 29027;
        sArr[156] = 29947;
        sArr[157] = 15122;
        sArr[158] = -32147;
        sArr[159] = -9079;
        sArr[160] = 25982;
        sArr[161] = -4296;
        sArr[162] = -12619;
        sArr[163] = -3141;
        sArr[164] = 24517;
        sArr[165] = 7073;
        sArr[166] = -6480;
        sArr[167] = -28301;
        sArr[168] = 27977;
        sArr[169] = 19390;
        sArr[170] = -28371;
        sArr[171] = 29347;
        sArr[172] = -10460;
        sArr[173] = 24901;
        sArr[174] = -24066;
        sArr[175] = -28642;
        sArr[176] = -20701;
        sArr[177] = -29481;
        sArr[178] = 28008;
        sArr[179] = -1733;
        sArr[180] = 17646;
        sArr[181] = 24806;
        sArr[182] = -12989;
        sArr[183] = -21722;
        sArr[184] = 30443;
        sArr[185] = 4120;
        sArr[186] = -9341;
        sArr[187] = 13016;
        sArr[188] = 20312;
        sArr[189] = 6471;
        sArr[190] = -28215;
        sArr[191] = 30695;
        sArr[192] = 32474;
        sArr[193] = -17183;
        sArr[194] = 5474;
        sArr[195] = -9963;
        sArr[196] = 23846;
        sArr[197] = -1720;
        sArr[198] = -17131;
        sArr[199] = 10958;
        sArr[200] = -2396;
        sArr[201] = 20565;
        sArr[202] = 7033;
        sArr[203] = -1328;
        sArr[204] = 1871;
        sArr[205] = -7933;
        sArr[206] = -30235;
        sArr[207] = -10269;
        sArr[208] = -20738;
        sArr[209] = -15136;
        sArr[210] = -4739;
        sArr[211] = -22252;
        sArr[212] = -29407;
        sArr[213] = 6387;
        sArr[214] = -23276;
        sArr[215] = 15085;
        sArr[216] = 32451;
        sArr[217] = -16276;
        sArr[218] = -1128;
        sArr[219] = 29421;
        sArr[220] = 20204;
        sArr[221] = -22275;
        sArr[222] = 8262;
        sArr[223] = 13926;
        sArr[224] = 12120;
        sArr[225] = 3488;
        sArr[226] = -4837;
        sArr[227] = 31124;
        sArr[228] = -15051;
        sArr[229] = -7923;
        sArr[230] = 19728;
        sArr[231] = 11085;
        sArr[232] = -2144;
        sArr[233] = 16856;
        sArr[234] = -21821;
        sArr[235] = -11368;
        sArr[236] = 26392;
        sArr[237] = -3833;
        sArr[238] = -6068;
        sArr[239] = 13926;
        sArr[240] = 16219;
        sArr[241] = 1405;
        sArr[242] = 9468;
        sArr[243] = -14031;
        sArr[244] = 17730;
        sArr[245] = 18774;
        sArr[246] = -4841;
        sArr[247] = -25776;
        sArr[248] = 16294;
        sArr[249] = 20969;
        sArr[250] = 17041;
        sArr[251] = -5274;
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
