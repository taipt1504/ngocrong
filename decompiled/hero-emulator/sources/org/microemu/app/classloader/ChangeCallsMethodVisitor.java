package org.microemu.app.classloader;

import emu.MethodAdapter;
import emu.MethodVisitor;
import emu.Opcodes;
import emu.as;
import emu.cK968;
import emu.ct;
import java.util.HashMap;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/classloader/ChangeCallsMethodVisitor.class */
public class ChangeCallsMethodVisitor extends MethodAdapter implements Opcodes {
    public /* synthetic */ HashMap l;
    public static final /* synthetic */ String INJECTED_CLASS;
    public static /* synthetic */ String i;
    public static /* synthetic */ Class q;
    public static /* synthetic */ Class o;
    public /* synthetic */ InstrumentationConfig m;
    public static /* synthetic */ String j;
    public static /* synthetic */ Class n;
    public static /* synthetic */ Class p;
    public static /* synthetic */ String k;
    private static short[] fD = new short[428];

    public ChangeCallsMethodVisitor(MethodVisitor lIlIIIlllIIIlII, InstrumentationConfig lIlIIIlllIIIIll) {
        super(lIlIIIlllIIIlII);
        this.m = lIlIIIlllIIIIll;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [char, int] */
    public static String codeName(Class cls) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return cls.getName().replace((char) (((cK968.K[11] + 249) ^ 885) - 790947289), (cK968.K[4] ^ 903688137) == true ? (char) 1 : (char) 0);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Class a(String lIlIIIlIlllIlll) throws Throwable {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lIlIIIlIlllIlll);
        } catch (ClassNotFoundException lIlIIIlIllllIII) {
            throw new NoClassDefFoundError().initCause(lIlIIIlIllllIII);
        }
    }

    @Override // emu.MethodAdapter, emu.MethodVisitor
    public void visitMethodInsn(int lIlIIIllIlIIlll, String lIlIIIllIlIIIIl, String lIlIIIllIlIIlIl, String lIlIIIllIlIIlII) throws Throwable {
        Class clsA;
        Class clsA2;
        Class clsA3;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        switch (lIlIIIllIlIIlll) {
            case 182:
                if (lIlIIIllIlIIlIl.equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688181, ((cK968.K[4] + 520) ^ 94) - 903645127)) && lIlIIIllIlIIIIl.equals(mS(cK968.K[14] - 586648921, cK968.K[5] - 1168746776, cK968.K[4] - 903644298))) {
                    this.mv.visitMethodInsn(cK968.K[7] ^ 249687493, k, lIlIIIllIlIIlIl, mS(((cK968.K[12] ^ 401) + 864) ^ 1055414189, ((cK968.K[6] + 244) ^ 242) - 368121856, ((cK968.K[6] + 388) ^ 247) - 368080887));
                    return;
                } else if (lIlIIIllIlIIlIl.equals(mS((-1518186599) + cK968.K[9], cK968.K[3] ^ 954838606, cK968.K[13] - 570421046)) && lIlIIIllIlIIIIl.equals(mS(((cK968.K[2] + 714) ^ 165) - 1318589164, cK968.K[12] ^ 1055413677, cK968.K[9] - 1518139491))) {
                    this.mv.visitMethodInsn(((cK968.K[9] ^ 808) + 936) ^ 1518188331, INJECTED_CLASS, lIlIIIllIlIIlIl, mS(((cK968.K[0] + 194) ^ 441) - 1240755431, (-570463751) + cK968.K[13], cK968.K[6] ^ 368159914));
                    return;
                }
            case 183:
                if (this.m.isEnhanceThreadCreation() && lIlIIIllIlIIlIl.equals(mS(((cK968.K[15] ^ 262) + 4) ^ 503729825, ((cK968.K[7] ^ 553) + 602) ^ 249688488, ((cK968.K[15] ^ 799) + 720) ^ 503771226))) {
                    if (lIlIIIllIlIIIIl.equals(mS(((cK968.K[10] ^ 391) + 502) ^ 221371937, ((cK968.K[5] ^ 574) + 734) ^ 1168748024, cK968.K[7] ^ 249647700))) {
                        if (o == null) {
                            clsA3 = a(mS(((cK968.K[7] + 201) ^ 595) - 249686890, cK968.K[13] - 570463742, ((cK968.K[2] + 110) ^ 745) - 1318543317));
                            o = clsA3;
                            int i3 = cK968.K[1];
                            if (((i3 * (i3 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            clsA3 = o;
                        }
                        lIlIIIllIlIIIIl = codeName(clsA3);
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (lIlIIIllIlIIIIl.equals(mS(((cK968.K[7] ^ 748) + 697) ^ 249688710, cK968.K[3] ^ 954838610, ((cK968.K[2] + 230) ^ 977) - 1318542202))) {
                        if (p == null) {
                            clsA2 = a(mS(((cK968.K[7] + 871) ^ 141) - 249687946, ((cK968.K[10] ^ 984) + 912) ^ 221372941, (-1168711341) + cK968.K[5]));
                            p = clsA2;
                            int i5 = cK968.K[1];
                            if (((i5 * (i5 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            clsA2 = p;
                        }
                        lIlIIIllIlIIIIl = codeName(clsA2);
                        int i6 = cK968.K[1];
                        if (((i6 * (i6 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (lIlIIIllIlIIIIl.equals(mS(cK968.K[9] - 1518186431, ((cK968.K[5] ^ 598) + 452) ^ 1168747813, cK968.K[12] ^ 1055448058))) {
                        if (q == null) {
                            clsA = a(mS(cK968.K[9] ^ 1518186967, ((cK968.K[5] ^ 247) + 229) ^ 1168747159, ((cK968.K[14] + 653) ^ 333) - 586615754));
                            q = clsA;
                            int i7 = cK968.K[1];
                            if (((i7 * (i7 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            clsA = q;
                        }
                        lIlIIIllIlIIIIl = codeName(clsA);
                        int i8 = cK968.K[1];
                        if (((i8 * (i8 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
                break;
            case 184:
                if (lIlIIIllIlIIlIl.equals(mS(((cK968.K[12] + 434) ^ 403) - 1055413677, cK968.K[7] - 249687410, cK968.K[4] - 903654087)) && lIlIIIllIlIIIIl.equals(mS(((cK968.K[8] + 526) ^ 443) - 406611450, ((cK968.K[2] + 374) ^ 28) - 1318589042, ((cK968.K[0] + 905) ^ 804) - 1240720754))) {
                    this.mv.visitMethodInsn(lIlIIIllIlIIlll, j, lIlIIIllIlIIlIl, lIlIIIllIlIIlII);
                    return;
                }
                break;
        }
        this.mv.visitMethodInsn(lIlIIIllIlIIlll, lIlIIIllIlIIIIl, lIlIIIllIlIIlIl, lIlIIIllIlIIlII);
    }

    @Override // emu.MethodAdapter, emu.MethodVisitor
    public void visitFieldInsn(int lIlIIIllIllIllI, String lIlIIIllIllIlIl, String lIlIIIllIllIlII, String lIlIIIllIllIIll) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        switch (lIlIIIllIllIllI) {
            case 178:
                if (lIlIIIllIllIlII.equals(mS(((cK968.K[11] + 249) ^ 885) - 790946998, cK968.K[4] ^ 903688165, ((cK968.K[4] + 520) ^ 94) - 903649602)) && lIlIIIllIllIlIl.equals(mS(cK968.K[14] - 586648619, cK968.K[5] - 1168746775, cK968.K[4] - 903653585))) {
                    this.mv.visitFieldInsn(lIlIIIllIllIllI, i, lIlIIIllIllIlII, lIlIIIllIllIIll);
                    return;
                } else if (lIlIIIllIllIlII.equals(mS(cK968.K[7] ^ 249687081, ((cK968.K[12] ^ 401) + 864) ^ 1055414156, ((cK968.K[6] + 244) ^ 242) - 368082525)) && lIlIIIllIllIlIl.equals(mS(((cK968.K[6] + 388) ^ 247) - 368121966, (-1518186675) + cK968.K[9], cK968.K[3] ^ 954804564))) {
                    this.mv.visitFieldInsn(lIlIIIllIllIllI, i, lIlIIIllIllIlII, lIlIIIllIllIIll);
                    return;
                }
        }
        this.mv.visitFieldInsn(lIlIIIllIllIllI, lIlIIIllIllIlIl, lIlIIIllIllIlII, lIlIIIllIllIIll);
    }

    @Override // emu.MethodAdapter, emu.MethodVisitor
    public void visitTryCatchBlock(ct lIlIIIllIIIllIl, ct lIlIIIllIIIllII, ct lIlIIIllIIIlIll, String lIlIIIllIIIlIlI) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.m.isEnhanceCatchBlock() || lIlIIIllIIIlIlI == null) {
            this.mv.visitTryCatchBlock(lIlIIIllIIIllIl, lIlIIIllIIIllII, lIlIIIllIIIlIll, lIlIIIllIIIlIlI);
            return;
        }
        if (this.l == null) {
            this.l = new HashMap();
        }
        as asVar = (as) this.l.get(lIlIIIllIIIlIll);
        as lIlIIIllIIIllll = asVar;
        if (asVar == null) {
            lIlIIIllIIIllll = new as(lIlIIIllIIIlIlI);
            this.l.put(lIlIIIllIIIlIll, lIlIIIllIIIllll);
        }
        this.mv.visitTryCatchBlock(lIlIIIllIIIllIl, lIlIIIllIIIllII, lIlIIIllIIIllll.a, lIlIIIllIIIlIlI);
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    static {
        Class clsA;
        mS_i0(fD);
        try {
            if (n == null) {
                clsA = a(mS(343, 21, 39842));
                n = clsA;
            } else {
                clsA = n;
            }
            String strCodeName = codeName(clsA);
            INJECTED_CLASS = strCodeName;
            i = strCodeName;
            j = INJECTED_CLASS;
            k = INJECTED_CLASS;
        } catch (Throwable lIlIIIlIlllIIll) {
            throw new RuntimeException(lIlIIIlIlllIIll);
        }
    }

    @Override // emu.MethodAdapter, emu.MethodVisitor
    public void visitTypeInsn(int lIlIIIllIIllIlI, String lIlIIIllIIllIIl) throws Throwable {
        Class clsA;
        Class clsA2;
        Class clsA3;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlIIIllIIllIlI == ((cK968.K[11] + 249) ^ 885) - 790947148 && this.m.isEnhanceThreadCreation()) {
            if (mS(cK968.K[4] ^ 903688058, ((cK968.K[4] + 520) ^ 94) - 903688609, cK968.K[14] - 586600003).equals(lIlIIIllIIllIIl)) {
                if (o == null) {
                    clsA3 = a(mS(cK968.K[5] - 1168746620, cK968.K[4] - 903688133, cK968.K[7] ^ 249650903));
                    o = clsA3;
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    clsA3 = o;
                }
                lIlIIIllIIllIIl = codeName(clsA3);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (mS(((cK968.K[12] ^ 401) + 864) ^ 1055414083, ((cK968.K[6] + 244) ^ 242) - 368121895, ((cK968.K[6] + 388) ^ 247) - 368075594).equals(lIlIIIllIIllIIl)) {
                if (p == null) {
                    clsA2 = a(mS((-1518186468) + cK968.K[9], cK968.K[3] ^ 954838628, cK968.K[13] - 570428325));
                    p = clsA2;
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    clsA2 = p;
                }
                lIlIIIllIIllIIl = codeName(clsA2);
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (mS(((cK968.K[2] + 714) ^ 165) - 1318589011, cK968.K[12] ^ 1055413678, cK968.K[9] - 1518150271).equals(lIlIIIllIIllIIl)) {
                if (q == null) {
                    clsA = a(mS(((cK968.K[9] ^ 808) + 936) ^ 1518188167, ((cK968.K[0] + 194) ^ 441) - 1240755523, (-570430261) + cK968.K[13]));
                    q = clsA;
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    clsA = q;
                }
                lIlIIIllIIllIIl = codeName(clsA);
            }
        }
        this.mv.visitTypeInsn(lIlIIIllIIllIlI, lIlIIIllIIllIIl);
    }

    @Override // emu.MethodAdapter, emu.MethodVisitor
    public void visitLabel(ct lIlIIIlIllllllI) throws Throwable {
        as lIlIIIllIIIIIII;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.m.isEnhanceCatchBlock() && this.l != null && (lIlIIIllIIIIIII = (as) this.l.get(lIlIIIlIllllllI)) != null) {
            this.mv.visitLabel(lIlIIIllIIIIIII.a);
            this.mv.visitMethodInsn(((cK968.K[11] + 249) ^ 885) - 790947151, INJECTED_CLASS, mS(cK968.K[4] ^ 903687818, ((cK968.K[4] + 520) ^ 94) - 903688604, cK968.K[14] - 586608340), mS(cK968.K[5] - 1168746407, cK968.K[4] - 903688122, cK968.K[7] ^ 249659193));
            this.mv.visitTypeInsn(((cK968.K[12] ^ 401) + 864) ^ 1055414095, lIlIIIllIIIIIII.b);
        }
        this.mv.visitLabel(lIlIIIlIllllllI);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -22996;
        sArr[1] = 13398;
        sArr[2] = -8715;
        sArr[3] = -22455;
        sArr[4] = 13411;
        sArr[5] = -32673;
        sArr[6] = -14794;
        sArr[7] = 21145;
        sArr[8] = 3703;
        sArr[9] = 234;
        sArr[10] = -11317;
        sArr[11] = 12959;
        sArr[12] = -30680;
        sArr[13] = -32214;
        sArr[14] = 6530;
        sArr[15] = -4222;
        sArr[16] = 13885;
        sArr[17] = -27565;
        sArr[18] = -27132;
        sArr[19] = -18389;
        sArr[20] = -7116;
        sArr[21] = 22576;
        sArr[22] = 26119;
        sArr[23] = 21096;
        sArr[24] = 20160;
        sArr[25] = -24269;
        sArr[26] = -9245;
        sArr[27] = 21058;
        sArr[28] = 6108;
        sArr[29] = 29168;
        sArr[30] = -30412;
        sArr[31] = 10064;
        sArr[32] = 13893;
        sArr[33] = -19265;
        sArr[34] = -14971;
        sArr[35] = -12149;
        sArr[36] = -11123;
        sArr[37] = -26495;
        sArr[38] = -18976;
        sArr[39] = 31419;
        sArr[40] = 32383;
        sArr[41] = -3860;
        sArr[42] = -29700;
        sArr[43] = -15805;
        sArr[44] = -16429;
        sArr[45] = -5680;
        sArr[46] = 6564;
        sArr[47] = -26719;
        sArr[48] = -28986;
        sArr[49] = -29600;
        sArr[50] = -25193;
        sArr[51] = -6022;
        sArr[52] = 25724;
        sArr[53] = 16529;
        sArr[54] = -29232;
        sArr[55] = 17035;
        sArr[56] = -29103;
        sArr[57] = 26878;
        sArr[58] = 25548;
        sArr[59] = 14866;
        sArr[60] = 30626;
        sArr[61] = 10683;
        sArr[62] = -1674;
        sArr[63] = -4205;
        sArr[64] = -22889;
        sArr[65] = 1165;
        sArr[66] = -12890;
        sArr[67] = -16279;
        sArr[68] = -17300;
        sArr[69] = 18574;
        sArr[70] = 19907;
        sArr[71] = 4761;
        sArr[72] = 22112;
        sArr[73] = -26351;
        sArr[74] = 13277;
        sArr[75] = -17886;
        sArr[76] = -76;
        sArr[77] = -9813;
        sArr[78] = 31108;
        sArr[79] = -28798;
        sArr[80] = -12634;
        sArr[81] = 25725;
        sArr[82] = -31306;
        sArr[83] = -26535;
        sArr[84] = -23460;
        sArr[85] = -30565;
        sArr[86] = 9777;
        sArr[87] = 25194;
        sArr[88] = -20816;
        sArr[89] = 6433;
        sArr[90] = 27565;
        sArr[91] = -5517;
        sArr[92] = 16281;
        sArr[93] = 10648;
        sArr[94] = 4459;
        sArr[95] = -4249;
        sArr[96] = 24204;
        sArr[97] = -7067;
        sArr[98] = -507;
        sArr[99] = 4266;
        sArr[100] = 9283;
        sArr[101] = 24599;
        sArr[102] = -490;
        sArr[103] = -30128;
        sArr[104] = 30358;
        sArr[105] = -7929;
        sArr[106] = -3077;
        sArr[107] = -25885;
        sArr[108] = 1914;
        sArr[109] = -18031;
        sArr[110] = -32300;
        sArr[111] = 14322;
        sArr[112] = 28389;
        sArr[113] = -31457;
        sArr[114] = -610;
        sArr[115] = -3909;
        sArr[116] = -2878;
        sArr[117] = 10401;
        sArr[118] = 19863;
        sArr[119] = -9510;
        sArr[120] = 30512;
        sArr[121] = 12451;
        sArr[122] = -31853;
        sArr[123] = 23282;
        sArr[124] = -4214;
        sArr[125] = -24191;
        sArr[126] = -11855;
        sArr[127] = 10164;
        sArr[128] = 26328;
        sArr[129] = -29458;
        sArr[130] = 9609;
        sArr[131] = -14126;
        sArr[132] = -29459;
        sArr[133] = -7933;
        sArr[134] = 7518;
        sArr[135] = 12953;
        sArr[136] = 3807;
        sArr[137] = -1912;
        sArr[138] = 13123;
        sArr[139] = 777;
        sArr[140] = -6251;
        sArr[141] = -1612;
        sArr[142] = -22141;
        sArr[143] = -12381;
        sArr[144] = -22872;
        sArr[145] = 25886;
        sArr[146] = 15769;
        sArr[147] = -26428;
        sArr[148] = 15581;
        sArr[149] = -20204;
        sArr[150] = 17738;
        sArr[151] = 23210;
        sArr[152] = 5872;
        sArr[153] = -18279;
        sArr[154] = 17221;
        sArr[155] = -7396;
        sArr[156] = -4265;
        sArr[157] = -20138;
        sArr[158] = -5715;
        sArr[159] = -26707;
        sArr[160] = -31024;
        sArr[161] = -10968;
        sArr[162] = -573;
        sArr[163] = 21452;
        sArr[164] = 24445;
        sArr[165] = 17239;
        sArr[166] = -296;
        sArr[167] = 20882;
        sArr[168] = 5464;
        sArr[169] = -11327;
        sArr[170] = 18749;
        sArr[171] = -7491;
        sArr[172] = 12093;
        sArr[173] = -32442;
        sArr[174] = 10737;
        sArr[175] = -2033;
        sArr[176] = -18686;
        sArr[177] = 25864;
        sArr[178] = -12919;
        sArr[179] = 24788;
        sArr[180] = 5351;
        sArr[181] = 20743;
        sArr[182] = -2751;
        sArr[183] = 27382;
        sArr[184] = 30410;
        sArr[185] = 30845;
        sArr[186] = 23453;
        sArr[187] = 27278;
        sArr[188] = -26864;
        sArr[189] = -26313;
        sArr[190] = -28178;
        sArr[191] = 32766;
        sArr[192] = 3857;
        sArr[193] = -27400;
        sArr[194] = -27245;
        sArr[195] = -18236;
        sArr[196] = -9002;
        sArr[197] = -28394;
        sArr[198] = 32049;
        sArr[199] = 15109;
        sArr[200] = -18726;
        sArr[201] = 4237;
        sArr[202] = 29613;
        sArr[203] = 2716;
        sArr[204] = -28899;
        sArr[205] = -12012;
        sArr[206] = -13833;
        sArr[207] = -18445;
        sArr[208] = -22774;
        sArr[209] = -2846;
        sArr[210] = 7552;
        sArr[211] = -20189;
        sArr[212] = -17210;
        sArr[213] = -24320;
        sArr[214] = -8934;
        sArr[215] = 29436;
        sArr[216] = 14034;
        sArr[217] = -3973;
        sArr[218] = 11127;
        sArr[219] = -9413;
        sArr[220] = 22380;
        sArr[221] = -16003;
        sArr[222] = -24122;
        sArr[223] = 1577;
        sArr[224] = -28860;
        sArr[225] = -23194;
        sArr[226] = -29435;
        sArr[227] = -11942;
        sArr[228] = -10907;
        sArr[229] = -32415;
        sArr[230] = -21182;
        sArr[231] = 819;
        sArr[232] = 14217;
        sArr[233] = -3598;
        sArr[234] = -11554;
        sArr[235] = -13391;
        sArr[236] = -26865;
        sArr[237] = 6432;
        sArr[238] = -18331;
        sArr[239] = -29157;
        sArr[240] = 14100;
        sArr[241] = -17002;
        sArr[242] = 13587;
        sArr[243] = 22858;
        sArr[244] = 27991;
        sArr[245] = 29040;
        sArr[246] = -2767;
        sArr[247] = -9470;
        sArr[248] = -167;
        sArr[249] = 12802;
        sArr[250] = 23211;
        sArr[251] = -25725;
        sArr[252] = 22274;
        sArr[253] = 28945;
        sArr[254] = -28556;
        sArr[255] = -4600;
        sArr[256] = -16610;
        sArr[257] = -27257;
        sArr[258] = 25894;
        sArr[259] = -7877;
        sArr[260] = 17678;
        sArr[261] = 10566;
        sArr[262] = 1251;
        sArr[263] = -5308;
        sArr[264] = -4216;
        sArr[265] = -32204;
        sArr[266] = -1300;
        sArr[267] = 21427;
        sArr[268] = 11991;
        sArr[269] = 22744;
        sArr[270] = 4140;
        sArr[271] = 9773;
        sArr[272] = -30894;
        sArr[273] = -12888;
        sArr[274] = -701;
        sArr[275] = -32180;
        sArr[276] = 7531;
        sArr[277] = -7841;
        sArr[278] = -9026;
        sArr[279] = -23657;
        sArr[280] = -12433;
        sArr[281] = 31194;
        sArr[282] = 15170;
        sArr[283] = 17305;
        sArr[284] = -24911;
        sArr[285] = -10080;
        sArr[286] = 2147;
        sArr[287] = -382;
        sArr[288] = 22391;
        sArr[289] = -17029;
        sArr[290] = 9468;
        sArr[291] = 20911;
        sArr[292] = -27304;
        sArr[293] = 22906;
        sArr[294] = -15185;
        sArr[295] = 7016;
        sArr[296] = 18238;
        sArr[297] = -15891;
        sArr[298] = -13550;
        sArr[299] = 7015;
        sArr[300] = 18049;
        sArr[301] = 4265;
        sArr[302] = -14222;
        sArr[303] = 30322;
        sArr[304] = 1924;
        sArr[305] = 30059;
        sArr[306] = -19188;
        sArr[307] = 31135;
        sArr[308] = 27978;
        sArr[309] = 20874;
        sArr[310] = 25749;
        sArr[311] = 13134;
        sArr[312] = -8412;
        sArr[313] = 31190;
        sArr[314] = 19193;
        sArr[315] = 25422;
        sArr[316] = -16690;
        sArr[317] = 4343;
        sArr[318] = 18520;
        sArr[319] = -16808;
        sArr[320] = -18581;
        sArr[321] = -23263;
        sArr[322] = -4928;
        sArr[323] = 8549;
        sArr[324] = -21138;
        sArr[325] = -13912;
        sArr[326] = 17601;
        sArr[327] = -25692;
        sArr[328] = -26758;
        sArr[329] = 18885;
        sArr[330] = 6839;
        sArr[331] = 2941;
        sArr[332] = 28436;
        sArr[333] = 10539;
        sArr[334] = -32658;
        sArr[335] = -16758;
        sArr[336] = -28801;
        sArr[337] = 21978;
        sArr[338] = -31653;
        sArr[339] = -13874;
        sArr[340] = -2638;
        sArr[341] = 18834;
        sArr[342] = -4985;
        sArr[343] = -31819;
        sArr[344] = 4107;
        sArr[345] = 8564;
        sArr[346] = -30117;
        sArr[347] = 21492;
        sArr[348] = 22160;
        sArr[349] = 159;
        sArr[350] = 10470;
        sArr[351] = 1694;
        sArr[352] = 14227;
        sArr[353] = -2535;
        sArr[354] = 21652;
        sArr[355] = -13873;
        sArr[356] = -10795;
        sArr[357] = -5650;
        sArr[358] = 27825;
        sArr[359] = 21380;
        sArr[360] = 2010;
        sArr[361] = 14725;
        sArr[362] = 21037;
        sArr[363] = -25596;
        sArr[364] = 30298;
        sArr[365] = 18515;
        sArr[366] = -24392;
        sArr[367] = 9908;
        sArr[368] = 6095;
        sArr[369] = -4575;
        sArr[370] = -13121;
        sArr[371] = -30235;
        sArr[372] = 5504;
        sArr[373] = 22980;
        sArr[374] = -27555;
        sArr[375] = 9149;
        sArr[376] = -18860;
        sArr[377] = -12091;
        sArr[378] = 11321;
        sArr[379] = 14974;
        sArr[380] = -16470;
        sArr[381] = -11837;
        sArr[382] = 12680;
        sArr[383] = -20572;
        sArr[384] = -18445;
        sArr[385] = 9624;
        sArr[386] = 1080;
        sArr[387] = 2571;
        sArr[388] = -31202;
        sArr[389] = -13795;
        sArr[390] = 11382;
        sArr[391] = 25675;
        sArr[392] = 32697;
        sArr[393] = -20180;
        sArr[394] = -5492;
        sArr[395] = 31717;
        sArr[396] = -27034;
        sArr[397] = 110;
        sArr[398] = 16709;
        sArr[399] = 32565;
        sArr[400] = -12350;
        sArr[401] = -12856;
        sArr[402] = -15293;
        sArr[403] = -7684;
        sArr[404] = -25075;
        sArr[405] = -26065;
        sArr[406] = -25498;
        sArr[407] = -7140;
        sArr[408] = -22647;
        sArr[409] = 18748;
        sArr[410] = -7588;
        sArr[411] = -29773;
        sArr[412] = -12747;
        sArr[413] = -24482;
        sArr[414] = 22805;
        sArr[415] = -2267;
        sArr[416] = -12334;
        sArr[417] = 15798;
        sArr[418] = -2990;
        sArr[419] = 16876;
        sArr[420] = -23043;
        sArr[421] = -17856;
        sArr[422] = -5031;
        sArr[423] = 3130;
        sArr[424] = 26520;
        sArr[425] = -24247;
        sArr[426] = -1427;
        sArr[427] = -9280;
    }

    private static String mS(int i2, int i3, int i4) {
        char[] cArr = new char[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = (cK968.K[(i2 + i5) & 15] ^ (i4 + (i5 * 31))) & 65535;
            int i7 = (fD[i2 + i5] - ((i5 & 7) * 13)) & 65535;
            cArr[i5] = (char) ((((i7 << 5) | (i7 >>> 11)) & 65535) ^ i6);
        }
        return new String(cArr);
    }
}
