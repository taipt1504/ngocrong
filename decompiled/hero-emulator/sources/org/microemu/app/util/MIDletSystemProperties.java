package org.microemu.app.util;

import emu.bg;
import emu.cK968;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import org.microemu.device.Device;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/MIDletSystemProperties.class */
public class MIDletSystemProperties {
    public static /* synthetic */ Map c;
    public static /* synthetic */ List d;
    public static /* synthetic */ AccessControlContext g;
    public static /* synthetic */ boolean applyToJavaSystemProperties;
    public static /* synthetic */ boolean f;
    public static final /* synthetic */ Map a;
    public static final /* synthetic */ Map b;
    public static /* synthetic */ boolean e;
    private static short[] fD = new short[183];

    public static void initContext() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            g = AccessController.getContext();
        }
    }

    public static String a(String lllllIIllIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return (String) AccessController.doPrivileged(new bg(lllllIIllIllllI), g);
        } catch (Throwable th) {
            return null;
        }
    }

    static {
        mS_i0(fD);
        applyToJavaSystemProperties = true;
        a = new HashMap();
        b = new HashMap();
        e = true;
        f = false;
    }

    public static void setProperties(Map lllllIIllIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        a();
        for (Map.Entry lllllIIllIIlIIl : lllllIIllIIlIII.entrySet()) {
            setProperty((String) lllllIIllIIlIIl.getKey(), (String) lllllIIllIIlIIl.getValue());
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public static int getPermission(String lllllIIllIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Integer lllllIIllIIIIII = (Integer) b.get(lllllIIllIIIIIl);
        if (lllllIIllIIIIII != null) {
            return lllllIIllIIIIII.intValue();
        }
        int i2 = ((cK968.K[11] + 249) ^ 885) - 790947336;
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
        return i2;
    }

    public static void setPermission(String lllllIIlIlllIll, int lllllIIlIlllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            b.put(lllllIIlIlllIll, Integer.valueOf(lllllIIlIlllIlI));
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    public static String clearProperty(String lllllIIllIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (applyToJavaSystemProperties) {
            try {
                System.getProperties().remove(lllllIIllIIllll);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (SecurityException lllllIIllIlIIII) {
                if (e) {
                    e = ((cK968.K[11] + 249) ^ 885) - 790947335;
                    Logger.error(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688588, cK968.K[14] - 586605376), lllllIIllIlIIII);
                }
            }
        }
        return (String) a.remove(lllllIIllIIllll);
    }

    public static String getSystemProperty(String lllllIIlllIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            if (g == null) {
                return System.getProperty(lllllIIlllIIlII);
            }
            String strA = a(lllllIIlllIIlII);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return strA;
        } catch (SecurityException e2) {
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    public static String setProperty(String lllllIIllIlIlll, String lllllIIllIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        a();
        if (applyToJavaSystemProperties) {
            try {
                if (lllllIIllIlIllI == null) {
                    System.getProperties().remove(lllllIIllIlIlll);
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    System.setProperty(lllllIIllIlIlll, lllllIIllIlIllI);
                }
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (SecurityException lllllIIllIllIII) {
                if (e) {
                    e = ((cK968.K[11] + 249) ^ 885) - 790947335;
                    Logger.error(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688588, cK968.K[14] - 586605376), lllllIIllIllIII);
                    Logger.debug(mS(cK968.K[5] - 1168746755, cK968.K[4] - 903688106, cK968.K[7] ^ 249646165));
                }
            }
        }
        return (String) a.put(lllllIIllIlIlll, lllllIIllIlIllI);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    public static void a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (f) {
                return;
            }
            f = ((cK968.K[11] + 249) ^ 885) - 790947334;
            setProperty(mS(cK968.K[4] ^ 903688070, ((cK968.K[4] + 520) ^ 94) - 903688603, cK968.K[14] - 586605949), mS(cK968.K[5] - 1168746674, cK968.K[4] - 903688153, cK968.K[7] ^ 249648157));
            setProperty(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414029, ((cK968.K[6] + 244) ^ 242) - 368121893, ((cK968.K[6] + 388) ^ 247) - 368073942), getSystemProperty(mS((-1518186540) + cK968.K[9], cK968.K[3] ^ 954838604, cK968.K[13] - 570415061)));
        }
    }

    public static Set getPropertiesSet() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        a();
        return a.entrySet();
    }

    public static void setDevice(Device lllllIIlIlIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        a();
        if (d != null) {
            Iterator lllllIIlIllIIll = d.iterator();
            while (lllllIIlIllIIll.hasNext()) {
                clearProperty((String) lllllIIlIllIIll.next());
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        if (c != null) {
            for (Map.Entry lllllIIlIllIIIl : c.entrySet()) {
                setProperty((String) lllllIIlIllIIIl.getKey(), (String) lllllIIlIllIIIl.getValue());
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        d = new Vector();
        c = new HashMap();
        for (Map.Entry lllllIIlIllIIII : lllllIIlIlIlllI.getSystemProperties().entrySet()) {
            String str = (String) lllllIIlIllIIII.getKey();
            if (a.containsKey(str)) {
                c.put(str, a.get(str));
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                d.add(str);
            }
            setProperty(str, (String) lllllIIlIllIIII.getValue());
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public static String getProperty(String lllllIIlllIllII) {
        String language;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        a();
        if (a.containsKey(lllllIIlllIllII)) {
            return (String) a.get(lllllIIlllIllII);
        }
        if (lllllIIlllIllII.equals(mS(((cK968.K[11] + 249) ^ 885) - 790947171, cK968.K[4] ^ 903688181, ((cK968.K[4] + 520) ^ 94) - 903643155))) {
            language = Locale.getDefault().getLanguage();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            language = null;
        }
        String lllllIIlllIlllI = language;
        if (lllllIIlllIlllI != null) {
            return lllllIIlllIlllI;
        }
        try {
            return getSystemProperty(lllllIIlllIllII);
        } catch (SecurityException e2) {
            return null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -20941;
        sArr[1] = 3160;
        sArr[2] = 26099;
        sArr[3] = 12364;
        sArr[4] = 3165;
        sArr[5] = -24483;
        sArr[6] = -27082;
        sArr[7] = 27275;
        sArr[8] = 13945;
        sArr[9] = 8428;
        sArr[10] = 7116;
        sArr[11] = 25251;
        sArr[12] = -8153;
        sArr[13] = 557;
        sArr[14] = -15995;
        sArr[15] = 20352;
        sArr[16] = -31229;
        sArr[17] = -29563;
        sArr[18] = -27132;
        sArr[19] = 22586;
        sArr[20] = 15436;
        sArr[21] = 6256;
        sArr[22] = -18903;
        sArr[23] = 27242;
        sArr[24] = 24136;
        sArr[25] = -3845;
        sArr[26] = 5020;
        sArr[27] = -11662;
        sArr[28] = 4086;
        sArr[29] = 543;
        sArr[30] = 14676;
        sArr[31] = 22384;
        sArr[32] = 5651;
        sArr[33] = 19573;
        sArr[34] = 15890;
        sArr[35] = -10199;
        sArr[36] = 27764;
        sArr[37] = 30797;
        sArr[38] = -6704;
        sArr[39] = 25227;
        sArr[40] = -415;
        sArr[41] = 28876;
        sArr[42] = -17356;
        sArr[43] = -5493;
        sArr[44] = -2115;
        sArr[45] = 27056;
        sArr[46] = -18027;
        sArr[47] = -10350;
        sArr[48] = 13993;
        sArr[49] = -947;
        sArr[50] = 5610;
        sArr[51] = -5951;
        sArr[52] = 25700;
        sArr[53] = -30624;
        sArr[54] = -19007;
        sArr[55] = 2714;
        sArr[56] = 20080;
        sArr[57] = -3879;
        sArr[58] = 3141;
        sArr[59] = 17048;
        sArr[60] = -12402;
        sArr[61] = -13921;
        sArr[62] = -20124;
        sArr[63] = -30848;
        sArr[64] = -18823;
        sArr[65] = 29821;
        sArr[66] = 28154;
        sArr[67] = 16559;
        sArr[68] = -9132;
        sArr[69] = -32656;
        sArr[70] = -19023;
        sArr[71] = -13718;
        sArr[72] = 5696;
        sArr[73] = 10473;
        sArr[74] = -29675;
        sArr[75] = -15768;
        sArr[76] = 22430;
        sArr[77] = 31120;
        sArr[78] = -28299;
        sArr[79] = -8337;
        sArr[80] = -380;
        sArr[81] = 7278;
        sArr[82] = 13837;
        sArr[83] = -5982;
        sArr[84] = -25525;
        sArr[85] = -32643;
        sArr[86] = -27233;
        sArr[87] = -11655;
        sArr[88] = 20047;
        sArr[89] = 250;
        sArr[90] = -17374;
        sArr[91] = -11655;
        sArr[92] = -10351;
        sArr[93] = -13824;
        sArr[94] = 14659;
        sArr[95] = 24415;
        sArr[96] = -14756;
        sArr[97] = 25702;
        sArr[98] = 13797;
        sArr[99] = -1958;
        sArr[100] = 5235;
        sArr[101] = 16463;
        sArr[102] = -12730;
        sArr[103] = -7543;
        sArr[104] = 3687;
        sArr[105] = 24794;
        sArr[106] = 21434;
        sArr[107] = -25967;
        sArr[108] = -24549;
        sArr[109] = 27200;
        sArr[110] = 2419;
        sArr[111] = -22641;
        sArr[112] = -29139;
        sArr[113] = -25501;
        sArr[114] = -10764;
        sArr[115] = 30791;
        sArr[116] = -31646;
        sArr[117] = 20608;
        sArr[118] = 5507;
        sArr[119] = 702;
        sArr[120] = -4332;
        sArr[121] = -32641;
        sArr[122] = -3224;
        sArr[123] = 29502;
        sArr[124] = -26662;
        sArr[125] = 22881;
        sArr[126] = -11832;
        sArr[127] = -16440;
        sArr[128] = 1757;
        sArr[129] = 27907;
        sArr[130] = -6804;
        sArr[131] = -32605;
        sArr[132] = -27474;
        sArr[133] = 6346;
        sArr[134] = 30091;
        sArr[135] = 25284;
        sArr[136] = 12058;
        sArr[137] = -16189;
        sArr[138] = 11015;
        sArr[139] = 732;
        sArr[140] = -2184;
        sArr[141] = -1687;
        sArr[142] = 31180;
        sArr[143] = -6198;
        sArr[144] = -283;
        sArr[145] = 5447;
        sArr[146] = 30076;
        sArr[147] = 26771;
        sArr[148] = 17566;
        sArr[149] = 30938;
        sArr[150] = -19077;
        sArr[151] = -30054;
        sArr[152] = -26912;
        sArr[153] = 14475;
        sArr[154] = 4931;
        sArr[155] = -29944;
        sArr[156] = -2150;
        sArr[157] = -22119;
        sArr[158] = 25068;
        sArr[159] = -14464;
        sArr[160] = -347;
        sArr[161] = 5375;
        sArr[162] = -12899;
        sArr[163] = -16192;
        sArr[164] = -19216;
        sArr[165] = -28460;
        sArr[166] = 25933;
        sArr[167] = -21746;
        sArr[168] = 9956;
        sArr[169] = -4011;
        sArr[170] = -25655;
        sArr[171] = 13070;
        sArr[172] = -198;
        sArr[173] = 4403;
        sArr[174] = -32232;
        sArr[175] = 20500;
        sArr[176] = 12077;
        sArr[177] = -17215;
        sArr[178] = 17758;
        sArr[179] = 24901;
        sArr[180] = 21728;
        sArr[181] = 14564;
        sArr[182] = -10947;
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
