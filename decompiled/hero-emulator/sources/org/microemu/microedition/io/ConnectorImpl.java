package org.microemu.microedition.io;

import emu.cK968;
import emu.class_bZ;
import emu.class_e;
import java.io.IOException;
import java.lang.reflect.Proxy;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Vector;
import javax.microedition.io.Connection;
import javax.microedition.io.ConnectionNotFoundException;
import org.microemu.cldc.ClosedConnection;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/microedition/io/ConnectorImpl.class */
public class ConnectorImpl extends ConnectorAdapter {
    public static /* synthetic */ boolean debugConnectionInvocations;
    public static /* synthetic */ Class c;
    public static /* synthetic */ Class d;
    private static short[] fD = new short[310];
    public /* synthetic */ AccessControlContext a = AccessController.getContext();
    public final /* synthetic */ boolean b = a();

    static {
        mS_i0(fD);
        debugConnectionInvocations = false;
    }

    public static Connection a(String lIIIIIIlllllIlI, int lIIIIIIlllllIIl, boolean lIIIIIIlllllIII) throws ConnectionNotFoundException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            try {
                String lIIIIIIllllIllI = lIIIIIIlllllIlI.substring(((cK968.K[11] + 249) ^ 885) - 790947335, lIIIIIIlllllIlI.indexOf(cK968.K[4] ^ 903688156));
                Object lIIIIIlIIIIIIIl = Class.forName(mS(((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648922, cK968.K[5] - 1168703313) + lIIIIIIllllIllI + mS(cK968.K[4] - 903688148, cK968.K[7] ^ 249687414, ((cK968.K[12] ^ 401) + 864) ^ 1055456356)).newInstance();
                if (!(lIIIIIlIIIIIIIl instanceof ConnectionImplementation)) {
                    return ((ClosedConnection) lIIIIIlIIIIIIIl).open(lIIIIIIlllllIlI);
                }
                Connection connectionOpenConnection = ((ConnectionImplementation) lIIIIIlIIIIIIIl).openConnection(lIIIIIIlllllIlI, lIIIIIIlllllIIl, lIIIIIIlllllIII);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
                return connectionOpenConnection;
            } catch (IllegalAccessException lIIIIIIlllllIll) {
                Logger.error(mS(cK968.K[12] ^ 1055413737, cK968.K[9] ^ 1518186707, ((cK968.K[5] ^ 247) + 229) ^ 1168707574), (String) null, lIIIIIIlllllIll);
                throw new ConnectionNotFoundException();
            } catch (InstantiationException lIIIIIIllllllII) {
                Logger.error(mS((-1168746704) + cK968.K[5], cK968.K[9] - 1518186675, ((cK968.K[5] ^ 598) + 452) ^ 1168705654), (String) null, lIIIIIIllllllII);
                throw new ConnectionNotFoundException();
            }
        } catch (IOException lIIIIIIllllllIl) {
            throw new RuntimeException(lIIIIIIllllllIl);
        } catch (ClassNotFoundException lIIIIIIlllllllI) {
            try {
                class_e class_eVar = (class_e) Class.forName(mS(((cK968.K[6] + 244) ^ 242) - 368121885, ((cK968.K[6] + 388) ^ 247) - 368122267, (-1518142358) + cK968.K[9]) + ((String) null) + mS(cK968.K[3] ^ 954838640, cK968.K[13] - 570463766, ((cK968.K[2] + 714) ^ 165) - 1318544407)).newInstance();
                lIIIIIIlllllIlI.substring(lIIIIIIlllllIlI.indexOf(cK968.K[12] ^ 1055413636) + (cK968.K[9] - 1518186690));
                return class_eVar.a();
            } catch (ClassNotFoundException lIIIIIIllllllll) {
                Logger.debug(mS(((cK968.K[9] ^ 808) + 936) ^ 1518188457, ((cK968.K[0] + 194) ^ 441) - 1240755545, (-570422361) + cK968.K[13]) + ((String) null) + mS(cK968.K[6] ^ 368121746, ((cK968.K[15] ^ 262) + 4) ^ 503729702, ((cK968.K[7] ^ 553) + 602) ^ 249647695), (Throwable) lIIIIIIlllllllI);
                Logger.debug(mS(((cK968.K[15] ^ 799) + 720) ^ 503729856, ((cK968.K[10] ^ 391) + 502) ^ 221372081, ((cK968.K[5] ^ 574) + 734) ^ 1168706609) + ((String) null) + mS(cK968.K[7] ^ 249687355, ((cK968.K[7] + 201) ^ 595) - 249687044, cK968.K[13] - 570421822), (Throwable) lIIIIIIllllllll);
                throw new ConnectionNotFoundException(mS(((cK968.K[2] + 110) ^ 745) - 1318589253, ((cK968.K[7] ^ 748) + 697) ^ 249688646, cK968.K[3] ^ 954797959) + ((String) null) + mS(((cK968.K[2] + 230) ^ 977) - 1318588825, ((cK968.K[7] + 871) ^ 141) - 249688152, ((cK968.K[10] ^ 984) + 912) ^ 221331913));
            }
        }
    }

    public static Class a(String lIIIIIIlIllllIl) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lIIIIIIlIllllIl);
        } catch (ClassNotFoundException lIIIIIIlIlllllI) {
            throw new NoClassDefFoundError().initCause(lIIIIIIlIlllllI);
        }
    }

    @Override // org.microemu.microedition.io.ConnectorAdapter, org.microemu.microedition.io.ConnectorDelegate
    public Connection open(String lIIIIIlIIIlIIII, int lIIIIIlIIIIllll, boolean lIIIIIlIIIIlIlI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return (Connection) AccessController.doPrivileged(new class_bZ(this, lIIIIIlIIIlIIII, lIIIIIlIIIIllll, lIIIIIlIIIIlIlI), this.a);
        } catch (PrivilegedActionException lIIIIIlIIIlIIlI) {
            if (lIIIIIlIIIlIIlI.getCause() instanceof IOException) {
                throw ((IOException) lIIIIIlIIIlIIlI.getCause());
            }
            throw new IOException(lIIIIIlIIIlIIlI.toString());
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean, int] */
    public static boolean a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            if (System.getProperty(mS(((cK968.K[11] + 249) ^ 885) - 790947232, cK968.K[4] ^ 903688178, ((cK968.K[4] + 520) ^ 94) - 903641297)) == null) {
                return cK968.K[5] - 1168746791;
            }
            ?? r0 = cK968.K[14] - 586648939;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return r0;
        } catch (SecurityException e) {
            return cK968.K[4] - 903688166;
        }
    }

    public static Connection a(ConnectorImpl connectorImpl, String lIIIIIIllIlllIl, int lIIIIIIllIlllII, boolean lIIIIIIllIllIll, boolean lIIIIIIllIlIIIl) throws Throwable {
        Class clsA;
        Class clsA2;
        Class clsA3;
        Class clsA4;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Connection connectionA = a(lIIIIIIllIlllIl, lIIIIIIllIlllII, lIIIIIIllIllIll);
        Class<?> cls = null;
        Class<?> cls2 = connectionA.getClass();
        Vector vector = new Vector();
        Class<?> superclass = cls2;
        while (superclass != null) {
            Class<?>[] interfaces = superclass.getInterfaces();
            int lIIIIIIlllIIIIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
            while (lIIIIIIlllIIIIl < interfaces.length) {
                vector.add(interfaces[lIIIIIIlllIIIIl]);
                lIIIIIIlllIIIIl++;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            superclass = superclass.getSuperclass();
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        Class<?>[] clsArr = (Class[]) vector.toArray(new Class[vector.size()]);
        int lIIIIIIllIlllll = cK968.K[4] ^ 903688166;
        while (lIIIIIIllIlllll < clsArr.length) {
            if (c == null) {
                clsA2 = a(mS(((cK968.K[4] + 520) ^ 94) - 903688501, cK968.K[14] - 586648908, cK968.K[5] - 1168698496));
                c = clsA2;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                clsA2 = c;
            }
            if (clsA2.isAssignableFrom(clsArr[lIIIIIIllIlllll])) {
                cls = clsArr[lIIIIIIllIlllll];
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) == 0) {
                    break;
                }
                throw null;
            }
            String name = clsArr[lIIIIIIllIlllll].getClass().getName();
            if (c == null) {
                clsA3 = a(mS(cK968.K[4] - 903688043, cK968.K[7] ^ 249687389, ((cK968.K[12] ^ 401) + 864) ^ 1055451944));
                c = clsA3;
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                clsA3 = c;
            }
            if (name.equals(clsA3.getName())) {
                String strMS = mS(((cK968.K[6] + 244) ^ 242) - 368121759, ((cK968.K[6] + 388) ^ 247) - 368122267, (-1518137696) + cK968.K[9]);
                if (c == null) {
                    clsA4 = a(mS(cK968.K[3] ^ 954838586, cK968.K[13] - 570463743, ((cK968.K[2] + 714) ^ 165) - 1318540976));
                    c = clsA4;
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    clsA4 = c;
                }
                Logger.debugClassLoader(strMS, clsA4);
                Logger.debugClassLoader(lIIIIIIllIlllIl + mS(cK968.K[12] ^ 1055413521, cK968.K[9] - 1518186674, ((cK968.K[9] ^ 808) + 936) ^ 1518142877), clsArr[lIIIIIIllIlllll]);
                Logger.error(mS(((cK968.K[0] + 194) ^ 441) - 1240755365, (-570463719) + cK968.K[13], cK968.K[6] ^ 368156860));
            }
            lIIIIIIllIlllll++;
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (cls == null) {
            throw new ClassCastException(connectionA.getClass().getName() + mS(((cK968.K[15] ^ 262) + 4) ^ 503729871, ((cK968.K[7] ^ 553) + 602) ^ 249688506, ((cK968.K[15] ^ 799) + 720) ^ 503759662));
        }
        if (d == null) {
            clsA = a(mS(((cK968.K[10] ^ 391) + 502) ^ 221372337, ((cK968.K[5] ^ 574) + 734) ^ 1168747997, cK968.K[7] ^ 249654311));
            d = clsA;
            int i9 = cK968.K[1];
            if (((i9 * (i9 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsA = d;
        }
        return (Connection) Proxy.newProxyInstance(clsA.getClassLoader(), clsArr, new ConnectionInvocationHandler(connectionA, lIIIIIIllIlIIIl));
    }

    public static Connection a(ConnectorImpl connectorImpl, String lIIIIIIllIIIllI, int lIIIIIIllIIIlIl, boolean lIIIIIIllIIIlII) throws ConnectionNotFoundException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return a(lIIIIIIllIIIllI, lIIIIIIllIIIlIl, lIIIIIIllIIIlII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static boolean a(ConnectorImpl lIIIIIIlllIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIIIIIlllIllIl.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 7725;
        sArr[1] = 25699;
        sArr[2] = -8716;
        sArr[3] = -8119;
        sArr[4] = -13214;
        sArr[5] = -1958;
        sArr[6] = 15927;
        sArr[7] = 664;
        sArr[8] = -24970;
        sArr[9] = 22751;
        sArr[10] = 3019;
        sArr[11] = 15008;
        sArr[12] = -10198;
        sArr[13] = -21975;
        sArr[14] = 16770;
        sArr[15] = -18558;
        sArr[16] = -451;
        sArr[17] = 1105;
        sArr[18] = 28119;
        sArr[19] = 16413;
        sArr[20] = 1079;
        sArr[21] = 2127;
        sArr[22] = -4590;
        sArr[23] = -3507;
        sArr[24] = -22893;
        sArr[25] = -26306;
        sArr[26] = 21390;
        sArr[27] = -23979;
        sArr[28] = -28703;
        sArr[29] = -30246;
        sArr[30] = 30991;
        sArr[31] = -24789;
        sArr[32] = -2508;
        sArr[33] = -29528;
        sArr[34] = -20955;
        sArr[35] = 16492;
        sArr[36] = 29801;
        sArr[37] = 2107;
        sArr[38] = -23076;
        sArr[39] = -5579;
        sArr[40] = -2435;
        sArr[41] = 22820;
        sArr[42] = 31712;
        sArr[43] = 17058;
        sArr[44] = 22580;
        sArr[45] = -32311;
        sArr[46] = -5858;
        sArr[47] = 24346;
        sArr[48] = 30273;
        sArr[49] = 11361;
        sArr[50] = 15870;
        sArr[51] = 26660;
        sArr[52] = -23513;
        sArr[53] = 30827;
        sArr[54] = 1540;
        sArr[55] = 8805;
        sArr[56] = 9979;
        sArr[57] = -18428;
        sArr[58] = 11239;
        sArr[59] = -26052;
        sArr[60] = -22568;
        sArr[61] = -28215;
        sArr[62] = 22958;
        sArr[63] = -16470;
        sArr[64] = 30405;
        sArr[65] = -5016;
        sArr[66] = -12897;
        sArr[67] = -28556;
        sArr[68] = -11133;
        sArr[69] = 14458;
        sArr[70] = 17827;
        sArr[71] = -5545;
        sArr[72] = 30234;
        sArr[73] = -30517;
        sArr[74] = -7169;
        sArr[75] = -19900;
        sArr[76] = -18472;
        sArr[77] = 10735;
        sArr[78] = -9906;
        sArr[79] = 5994;
        sArr[80] = -12699;
        sArr[81] = -5031;
        sArr[82] = -8748;
        sArr[83] = -12133;
        sArr[84] = 1182;
        sArr[85] = -10046;
        sArr[86] = 3475;
        sArr[87] = 23107;
        sArr[88] = -2536;
        sArr[89] = 6339;
        sArr[90] = 5099;
        sArr[91] = 21057;
        sArr[92] = 12225;
        sArr[93] = 4588;
        sArr[94] = 8627;
        sArr[95] = 3915;
        sArr[96] = 1632;
        sArr[97] = -29628;
        sArr[98] = 5605;
        sArr[99] = -26504;
        sArr[100] = -29557;
        sArr[101] = 12491;
        sArr[102] = 11744;
        sArr[103] = 17070;
        sArr[104] = 28404;
        sArr[105] = 16487;
        sArr[106] = -5305;
        sArr[107] = -21730;
        sArr[108] = 4006;
        sArr[109] = 8653;
        sArr[110] = 14848;
        sArr[111] = -18508;
        sArr[112] = 28345;
        sArr[113] = 25827;
        sArr[114] = 17794;
        sArr[115] = -7979;
        sArr[116] = 5360;
        sArr[117] = -26388;
        sArr[118] = -19005;
        sArr[119] = 2750;
        sArr[120] = -20732;
        sArr[121] = 2167;
        sArr[122] = 4951;
        sArr[123] = -23867;
        sArr[124] = -12459;
        sArr[125] = 24942;
        sArr[126] = 18855;
        sArr[127] = 30663;
        sArr[128] = -18740;
        sArr[129] = 15680;
        sArr[130] = 3521;
        sArr[131] = -5987;
        sArr[132] = 21662;
        sArr[133] = -22338;
        sArr[134] = 28025;
        sArr[135] = 4812;
        sArr[136] = 3858;
        sArr[137] = 28869;
        sArr[138] = -29835;
        sArr[139] = 2772;
        sArr[140] = 14184;
        sArr[141] = 8545;
        sArr[142] = -30266;
        sArr[143] = 20406;
        sArr[144] = 14041;
        sArr[145] = -13008;
        sArr[146] = -16948;
        sArr[147] = 141;
        sArr[148] = 13454;
        sArr[149] = 30926;
        sArr[150] = -8855;
        sArr[151] = 4508;
        sArr[152] = -29342;
        sArr[153] = 11221;
        sArr[154] = 12613;
        sArr[155] = -17702;
        sArr[156] = -12448;
        sArr[157] = 24934;
        sArr[158] = 25019;
        sArr[159] = 20409;
        sArr[160] = 24285;
        sArr[161] = -14489;
        sArr[162] = -10522;
        sArr[163] = -1165;
        sArr[164] = -116;
        sArr[165] = 21352;
        sArr[166] = 11999;
        sArr[167] = 10658;
        sArr[168] = 21864;
        sArr[169] = -15395;
        sArr[170] = -18117;
        sArr[171] = 12586;
        sArr[172] = 27826;
        sArr[173] = -5415;
        sArr[174] = 31372;
        sArr[175] = -8216;
        sArr[176] = -22784;
        sArr[177] = 17573;
        sArr[178] = 27968;
        sArr[179] = 10521;
        sArr[180] = 21802;
        sArr[181] = 24874;
        sArr[182] = 15749;
        sArr[183] = -27920;
        sArr[184] = -14650;
        sArr[185] = 18489;
        sArr[186] = 27543;
        sArr[187] = -15632;
        sArr[188] = -24716;
        sArr[189] = -3717;
        sArr[190] = 593;
        sArr[191] = -14363;
        sArr[192] = -28967;
        sArr[193] = 7346;
        sArr[194] = 1361;
        sArr[195] = 20726;
        sArr[196] = 15607;
        sArr[197] = 14539;
        sArr[198] = 5578;
        sArr[199] = -21755;
        sArr[200] = -4381;
        sArr[201] = -28589;
        sArr[202] = -3255;
        sArr[203] = 27404;
        sArr[204] = 26524;
        sArr[205] = -32331;
        sArr[206] = -26130;
        sArr[207] = -2034;
        sArr[208] = 9897;
        sArr[209] = -4897;
        sArr[210] = -4768;
        sArr[211] = -30493;
        sArr[212] = -27420;
        sArr[213] = -16186;
        sArr[214] = 19899;
        sArr[215] = 27412;
        sArr[216] = 14066;
        sArr[217] = 18531;
        sArr[218] = 21335;
        sArr[219] = -23778;
        sArr[220] = -16468;
        sArr[221] = -13915;
        sArr[222] = -26114;
        sArr[223] = -26628;
        sArr[224] = -31047;
        sArr[225] = -21297;
        sArr[226] = 30062;
        sArr[227] = 211;
        sArr[228] = 23766;
        sArr[229] = 4310;
        sArr[230] = -31317;
        sArr[231] = -13596;
        sArr[232] = 1730;
        sArr[233] = -14220;
        sArr[234] = -31964;
        sArr[235] = -32021;
        sArr[236] = 6013;
        sArr[237] = 14741;
        sArr[238] = -11811;
        sArr[239] = 28653;
        sArr[240] = -29046;
        sArr[241] = 32000;
        sArr[242] = -27270;
        sArr[243] = -10044;
        sArr[244] = -25403;
        sArr[245] = -32539;
        sArr[246] = 7584;
        sArr[247] = -3341;
        sArr[248] = 14156;
        sArr[249] = -26120;
        sArr[250] = -5453;
        sArr[251] = 13176;
        sArr[252] = 1808;
        sArr[253] = -22271;
        sArr[254] = 2154;
        sArr[255] = 26218;
        sArr[256] = -235;
        sArr[257] = 32123;
        sArr[258] = 25868;
        sArr[259] = 16689;
        sArr[260] = 23866;
        sArr[261] = -16014;
        sArr[262] = 5391;
        sArr[263] = -5264;
        sArr[264] = -20642;
        sArr[265] = -24057;
        sArr[266] = 14979;
        sArr[267] = -7224;
        sArr[268] = 24228;
        sArr[269] = -24379;
        sArr[270] = -26498;
        sArr[271] = 26268;
        sArr[272] = 4001;
        sArr[273] = -17065;
        sArr[274] = -792;
        sArr[275] = 443;
        sArr[276] = -8850;
        sArr[277] = -26266;
        sArr[278] = 19651;
        sArr[279] = 15268;
        sArr[280] = -26776;
        sArr[281] = 6611;
        sArr[282] = 11071;
        sArr[283] = -29804;
        sArr[284] = 14004;
        sArr[285] = -14155;
        sArr[286] = 2190;
        sArr[287] = -18802;
        sArr[288] = -20559;
        sArr[289] = -10937;
        sArr[290] = 11512;
        sArr[291] = 27051;
        sArr[292] = 21854;
        sArr[293] = 16760;
        sArr[294] = -4941;
        sArr[295] = 27507;
        sArr[296] = 5947;
        sArr[297] = -5661;
        sArr[298] = -25828;
        sArr[299] = 25443;
        sArr[300] = 22151;
        sArr[301] = 6310;
        sArr[302] = -18339;
        sArr[303] = -18819;
        sArr[304] = 8066;
        sArr[305] = 25976;
        sArr[306] = -21262;
        sArr[307] = -1636;
        sArr[308] = 9549;
        sArr[309] = -11899;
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
