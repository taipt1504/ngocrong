package emu;

import java.io.IOException;
import java.util.Iterator;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.app.Common;
import org.microemu.app.classloader.MIDletClassLoader;
import org.microemu.app.ui.Message;
import org.microemu.app.util.MIDletThread;
import org.microemu.log.Logger;
import org.microemu.util.JadMidletEntry;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cless_L.class */
public final class cless_L extends Thread {
    public final /* synthetic */ Common d;
    public final /* synthetic */ Common a;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String b;
    private static short[] fD = new short[123];

    public cless_L(Common llIllllIIIIlIl, String llIllllIIIIlII, Common llIllllIIIIIll, String llIlllIlllllII, boolean llIllllIIIIIIl) {
        super(llIllllIIIIlII);
        this.d = llIllllIIIIlIl;
        this.a = llIllllIIIIIll;
        this.b = llIlllIlllllII;
        this.c = llIllllIIIIIIl;
    }

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v64, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i2 = ((cK968.K[11] + 249) ^ 885) - 790947334;
        while (true) {
            this.a.jad.clear();
            Logger.debug(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688606, cK968.K[14] - 586605462), this.b);
            try {
                this.a.jad = Common.a(this.b);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                i2 = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
                Iterator llIlllIllIIlII = this.a.jad.getMidletEntries().iterator();
                if (!llIlllIllIIlII.hasNext()) {
                    Message.error(mS(((cK968.K[6] + 244) ^ 242) - 368121873, ((cK968.K[6] + 388) ^ 247) - 368122260, (-1518141781) + cK968.K[9]));
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) == 0) {
                        break;
                    } else {
                        throw null;
                    }
                }
                String className = ((JadMidletEntry) llIlllIllIIlII.next()).getClassName();
                int i5 = cK968.K[3] ^ 954838592;
                while (true) {
                    try {
                        MIDletClassLoader llIlllIllIlIII = Common.a(this.d, (boolean) (cK968.K[13] - 570463774));
                        int i6 = cK968.K[1];
                        if (((i6 * (i6 + 1)) & 1) != 0) {
                            throw null;
                        }
                        String llIlllIllIIlll = this.d.saveJar2TmpFile(this.b, i5);
                        if (llIlllIllIIlll == null) {
                            Logger.debug(mS(((cK968.K[2] + 714) ^ 165) - 1318589203, cK968.K[12] ^ 1055413674, cK968.K[9] - 1518144755));
                            int i7 = cK968.K[1];
                            if (((i7 * (i7 + 1)) & 1) == 0) {
                                break;
                            } else {
                                throw null;
                            }
                        }
                        i5 = ((cK968.K[9] ^ 808) + 936) ^ 1518188435;
                        try {
                            this.d.loadJar(this.b, llIlllIllIIlll, llIlllIllIlIII);
                            Class llIlllIllIIllI = llIlllIllIlIII.loadClass(className);
                            int i8 = cK968.K[1];
                            if (((i8 * (i8 + 1)) & 1) != 0) {
                                throw null;
                            }
                            Logger.debug(mS(((cK968.K[0] + 194) ^ 441) - 1240755469, (-570463754) + cK968.K[13], cK968.K[6] ^ 368161043), className);
                            MIDletContext llIlllIllIIlIl = Common.a(this.d, llIlllIllIIllI, MIDletBridge.getMIDletAccess());
                            if (MIDletBridge.getMIDletContext() == llIlllIllIIlIl) {
                                synchronized (Common.a(this.d)) {
                                    try {
                                        Common.a(this.d).wait();
                                        int i9 = cK968.K[1];
                                        if (((i9 * (i9 + 1)) & 1) != 0) {
                                            throw null;
                                        }
                                    } catch (InterruptedException e) {
                                        return;
                                    }
                                }
                                int i10 = cK968.K[1];
                                if (((i10 * (i10 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                            while (MIDletThread.hasRunningThreads(llIlllIllIIlIl)) {
                                try {
                                    Thread.sleep(100L);
                                    int i11 = cK968.K[1];
                                    if (((i11 * (i11 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } catch (InterruptedException e2) {
                                    int i12 = cK968.K[1];
                                    if (((i12 * (i12 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                }
                            }
                            Logger.debug(mS(((cK968.K[15] ^ 262) + 4) ^ 503729754, ((cK968.K[7] ^ 553) + 602) ^ 249688480, ((cK968.K[15] ^ 799) + 720) ^ 503772849));
                            int i13 = cK968.K[1];
                            if (((i13 * (i13 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } catch (ClassNotFoundException llIlllIllIlIll) {
                            Logger.debug(llIlllIllIlIll);
                            int i14 = cK968.K[1];
                            if (((i14 * (i14 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    } catch (Throwable llIlllIllIllIl) {
                        throw new RuntimeException(llIlllIllIllIl);
                    }
                }
                int i15 = cK968.K[1];
                if (((i15 * (i15 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (IOException llIlllIllIlllI) {
                if (i2 != 0) {
                    Logger.debug(llIlllIllIlllI);
                    int i16 = cK968.K[1];
                    if (((i16 * (i16 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    Logger.debug(mS(cK968.K[5] - 1168746773, cK968.K[4] - 903688143, cK968.K[7] ^ 249643442));
                }
                int i17 = cK968.K[1];
                if (((i17 * (i17 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        if (this.c) {
            System.exit(((cK968.K[10] ^ 391) + 502) ^ 221372093);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 28204;
        sArr[1] = 23651;
        sArr[2] = 17908;
        sArr[3] = -6073;
        sArr[4] = 1123;
        sArr[5] = -26534;
        sArr[6] = -16841;
        sArr[7] = 12952;
        sArr[8] = 32374;
        sArr[9] = 28893;
        sArr[10] = 7115;
        sArr[11] = 4768;
        sArr[12] = -28632;
        sArr[13] = -15831;
        sArr[14] = 8580;
        sArr[15] = -14462;
        sArr[16] = -4547;
        sArr[17] = 21587;
        sArr[18] = 13805;
        sArr[19] = -12253;
        sArr[20] = -978;
        sArr[21] = 8266;
        sArr[22] = 24074;
        sArr[23] = -28092;
        sArr[24] = 18074;
        sArr[25] = -1725;
        sArr[26] = -23673;
        sArr[27] = -1446;
        sArr[28] = -20488;
        sArr[29] = -24087;
        sArr[30] = 31052;
        sArr[31] = -10422;
        sArr[32] = -22939;
        sArr[33] = -13113;
        sArr[34] = -27137;
        sArr[35] = -2030;
        sArr[36] = 31781;
        sArr[37] = -4007;
        sArr[38] = -6664;
        sArr[39] = -26029;
        sArr[40] = -14679;
        sArr[41] = 255;
        sArr[42] = 9121;
        sArr[43] = -30090;
        sArr[44] = -12297;
        sArr[45] = -32256;
        sArr[46] = -30167;
        sArr[47] = -4025;
        sArr[48] = 30523;
        sArr[49] = -15206;
        sArr[50] = 9499;
        sArr[51] = -30450;
        sArr[52] = 1313;
        sArr[53] = 10499;
        sArr[54] = -4746;
        sArr[55] = -7377;
        sArr[56] = -2300;
        sArr[57] = -6131;
        sArr[58] = -25745;
        sArr[59] = 21190;
        sArr[60] = 12104;
        sArr[61] = 369;
        sArr[62] = -9688;
        sArr[63] = -12232;
        sArr[64] = -179;
        sArr[65] = -23413;
        sArr[66] = -15066;
        sArr[67] = 12543;
        sArr[68] = -17309;
        sArr[69] = -6046;
        sArr[70] = 30135;
        sArr[71] = -1424;
        sArr[72] = 22071;
        sArr[73] = 26855;
        sArr[74] = -13285;
        sArr[75] = 8800;
        sArr[76] = 12168;
        sArr[77] = -15965;
        sArr[78] = 8538;
        sArr[79] = -134;
        sArr[80] = -2433;
        sArr[81] = 13427;
        sArr[82] = 32244;
        sArr[83] = -18249;
        sArr[84] = 13392;
        sArr[85] = -28559;
        sArr[86] = 23980;
        sArr[87] = -28033;
        sArr[88] = -23017;
        sArr[89] = -32577;
        sArr[90] = -29717;
        sArr[91] = -28096;
        sArr[92] = 20425;
        sArr[93] = -15927;
        sArr[94] = -3678;
        sArr[95] = 4002;
        sArr[96] = -18850;
        sArr[97] = -21454;
        sArr[98] = 13775;
        sArr[99] = 18520;
        sArr[100] = -7055;
        sArr[101] = 30793;
        sArr[102] = -12724;
        sArr[103] = 10889;
        sArr[104] = 13925;
        sArr[105] = -14128;
        sArr[106] = -23608;
        sArr[107] = -3441;
        sArr[108] = -2021;
        sArr[109] = -22160;
        sArr[110] = -26184;
        sArr[111] = 18392;
        sArr[112] = -4403;
        sArr[113] = -15086;
        sArr[114] = 23950;
        sArr[115] = -18169;
        sArr[116] = -19184;
        sArr[117] = -18304;
        sArr[118] = -19071;
        sArr[119] = -13634;
        sArr[120] = -6380;
        sArr[121] = -16260;
        sArr[122] = 27496;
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
