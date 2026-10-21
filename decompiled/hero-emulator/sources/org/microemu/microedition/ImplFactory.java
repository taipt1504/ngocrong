package org.microemu.microedition;

import emu.cK968;
import emu.class_bV;
import emu.class_bW;
import emu.class_bX;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.util.HashMap;
import java.util.Map;
import org.microemu.microedition.io.ConnectorDelegate;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/microedition/ImplFactory.class */
public class ImplFactory {
    public static final /* synthetic */ String DEFAULT;
    public static /* synthetic */ Class e;
    public static /* synthetic */ Class a;
    public /* synthetic */ Map c;
    public /* synthetic */ AccessControlContext d;
    public /* synthetic */ Map b;
    private static short[] fD = new short[107];

    public Object a(Class llIIIllIlIlIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            String name = llIIIllIlIlIlII.getName();
            String llIIIllIlIlIlll = name;
            if (name.endsWith(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688174, ((cK968.K[4] + 520) ^ 94) - 903645592))) {
                llIIIllIlIlIlll = llIIIllIlIlIlll.substring(cK968.K[14] - 586648940, llIIIllIlIlIlll.length() - (cK968.K[5] - 1168746783));
            }
            return AccessController.doPrivileged(new class_bV(this, llIIIllIlIlIlll + mS(cK968.K[4] - 903688158, cK968.K[7] ^ 249687417, ((cK968.K[12] ^ 401) + 864) ^ 1055456891)), this.d);
        } catch (Throwable llIIIllIlIlIllI) {
            throw new RuntimeException(mS(((cK968.K[6] + 244) ^ 242) - 368121902, ((cK968.K[6] + 388) ^ 247) - 368122273, (-1518143101) + cK968.K[9]) + llIIIllIlIlIlII.getName() + mS(cK968.K[3] ^ 954838619, cK968.K[13] - 570463760, ((cK968.K[2] + 714) ^ 165) - 1318545144), llIIIllIlIlIllI);
        }
    }

    public static Implementation getImplementation(Class cls, Class llIIIllIIlllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Object obj = instance().b.get(llIIIllIIlllIll);
        if (obj == null) {
            return (Implementation) instance().a(llIIIllIIlllIll);
        }
        if (!(obj instanceof Class)) {
            return (Implementation) obj;
        }
        Implementation implementation = (Implementation) instance().b((Class) obj);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return implementation;
    }

    static {
        mS_i0(fD);
        DEFAULT = mS(41, 20, 45033);
    }

    public ImplFactory(byte llIIIllIIllIlIl) {
        this();
    }

    public static Class a(String llIIIllIIllIIII) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(llIIIllIIllIIII);
        } catch (ClassNotFoundException llIIIllIIllIIIl) {
            throw new NoClassDefFoundError().initCause(llIIIllIIllIIIl);
        }
    }

    public static void register(Class llIIIllIlllIlIl, Class llIIIllIlllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            instance().b.put(llIIIllIlllIlIl, llIIIllIlllIlII);
        }
    }

    public static ImplFactory instance() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return class_bX.a();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void registerGCF(String llIIIllIllIIIll, Object llIIIllIllIIlII) throws Throwable {
        Class clsA;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (e == null) {
            clsA = a(mS(((cK968.K[11] + 249) ^ 885) - 790947274, cK968.K[4] ^ 903688136, ((cK968.K[4] + 520) ^ 94) - 903646453));
            e = clsA;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsA = e;
        }
        if (!clsA.isAssignableFrom(llIIIllIllIIlII.getClass())) {
            throw new IllegalArgumentException();
        }
        if (llIIIllIllIIIll == null) {
            llIIIllIllIIIll = mS(cK968.K[14] - 586648899, cK968.K[5] - 1168746771, cK968.K[4] - 903643133);
        }
        Object obj = instance().c.get(llIIIllIllIIIll);
        if (obj instanceof ImplementationUnloadable) {
            ((ImplementationUnloadable) obj).unregisterImplementation();
        }
        instance().c.put(llIIIllIllIIIll, llIIIllIllIIlII);
    }

    public static String getCGFScheme(String llIIIllIlIIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llIIIllIlIIIllI.substring(((cK968.K[11] + 249) ^ 885) - 790947335, llIIIllIlIIIllI.indexOf(cK968.K[4] ^ 903688156));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void unregister(Class cls, Class cls2) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public static void register(Class llIIIllIllIllll, Object llIIIllIllIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            instance().b.put(llIIIllIllIllll, llIIIllIllIlllI);
        }
    }

    public ImplFactory() {
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = AccessController.getContext();
    }

    public static ConnectorDelegate getCGFImplementation(String llIIIllIlIIIIlI) throws Throwable {
        Class clsA;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        ConnectorDelegate llIIIllIlIIIIIl = (ConnectorDelegate) instance().c.get(getCGFScheme(llIIIllIlIIIIlI));
        if (llIIIllIlIIIIIl != null) {
            return llIIIllIlIIIIIl;
        }
        ConnectorDelegate llIIIllIlIIIIIl2 = (ConnectorDelegate) instance().c.get(mS(((cK968.K[11] + 249) ^ 885) - 790947294, cK968.K[4] ^ 903688178, ((cK968.K[4] + 520) ^ 94) - 903643591));
        if (llIIIllIlIIIIIl2 != null) {
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return llIIIllIlIIIIIl2;
        }
        ImplFactory implFactoryInstance = instance();
        if (e == null) {
            clsA = a(mS(cK968.K[14] - 586648879, cK968.K[5] - 1168746745, cK968.K[4] - 903645995));
            e = clsA;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsA = e;
        }
        return (ConnectorDelegate) implFactoryInstance.a(clsA);
    }

    public Object b(Class llIIIllIlIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return AccessController.doPrivileged(new class_bW(this, llIIIllIlIIlIll), this.d);
        } catch (Throwable llIIIllIlIIllIl) {
            throw new RuntimeException(mS(((cK968.K[11] + 249) ^ 885) - 790947323, cK968.K[4] ^ 903688168, ((cK968.K[4] + 520) ^ 94) - 903645034) + llIIIllIlIIlIll.getName() + mS(cK968.K[14] - 586648914, cK968.K[5] - 1168746776, cK968.K[4] - 903644039), llIIIllIlIIllIl);
        }
    }

    public static void unregistedGCF(String llIIIllIlIllllI, Object llIIIllIlIlllIl) throws Throwable {
        Class clsA;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (e == null) {
            clsA = a(mS(((cK968.K[11] + 249) ^ 885) - 790947274, cK968.K[4] ^ 903688136, ((cK968.K[4] + 520) ^ 94) - 903646453));
            e = clsA;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsA = e;
        }
        if (!clsA.isAssignableFrom(llIIIllIlIlllIl.getClass())) {
            throw new IllegalArgumentException();
        }
        if (llIIIllIlIllllI == null) {
            llIIIllIlIllllI = mS(cK968.K[14] - 586648899, cK968.K[5] - 1168746771, cK968.K[4] - 903643133);
        }
        if (instance().c.get(llIIIllIlIllllI) == llIIIllIlIlllIl) {
            instance().c.remove(llIIIllIlIllllI);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 13858;
        sArr[1] = -13211;
        sArr[2] = -27166;
        sArr[3] = -30631;
        sArr[4] = -21396;
        sArr[5] = -22448;
        sArr[6] = -27063;
        sArr[7] = 19082;
        sArr[8] = 32366;
        sArr[9] = -5918;
        sArr[10] = 5074;
        sArr[11] = 8857;
        sArr[12] = 28669;
        sArr[13] = -24083;
        sArr[14] = 18774;
        sArr[15] = -22698;
        sArr[16] = -22935;
        sArr[17] = 31887;
        sArr[18] = 17950;
        sArr[19] = -6012;
        sArr[20] = 21541;
        sArr[21] = -2019;
        sArr[22] = 19968;
        sArr[23] = -28069;
        sArr[24] = 28337;
        sArr[25] = -12006;
        sArr[26] = -1143;
        sArr[27] = 29264;
        sArr[28] = 30692;
        sArr[29] = -26115;
        sArr[30] = -9918;
        sArr[31] = 22366;
        sArr[32] = 30297;
        sArr[33] = -19253;
        sArr[34] = -29216;
        sArr[35] = 6183;
        sArr[36] = -27606;
        sArr[37] = 14414;
        sArr[38] = 30215;
        sArr[39] = 584;
        sArr[40] = 28318;
        sArr[41] = 10490;
        sArr[42] = -11402;
        sArr[43] = -13637;
        sArr[44] = -18603;
        sArr[45] = -18076;
        sArr[46] = 2605;
        sArr[47] = -20403;
        sArr[48] = 22336;
        sArr[49] = 11422;
        sArr[50] = 27919;
        sArr[51] = -26349;
        sArr[52] = 27932;
        sArr[53] = -24330;
        sArr[54] = 25975;
        sArr[55] = 6962;
        sArr[56] = 30472;
        sArr[57] = -10229;
        sArr[58] = 27507;
        sArr[59] = 4810;
        sArr[60] = -6298;
        sArr[61] = 22934;
        sArr[62] = 8539;
        sArr[63] = 24439;
        sArr[64] = 26224;
        sArr[65] = -29596;
        sArr[66] = -16927;
        sArr[67] = -18264;
        sArr[68] = 1195;
        sArr[69] = -10137;
        sArr[70] = 7584;
        sArr[71] = 2657;
        sArr[72] = -16841;
        sArr[73] = 4330;
        sArr[74] = 7196;
        sArr[75] = -5535;
        sArr[76] = -28683;
        sArr[77] = 12678;
        sArr[78] = 18795;
        sArr[79] = -12441;
        sArr[80] = -18814;
        sArr[81] = 11348;
        sArr[82] = -10767;
        sArr[83] = 26776;
        sArr[84] = 27803;
        sArr[85] = 20599;
        sArr[86] = -14962;
        sArr[87] = -21903;
        sArr[88] = -4473;
        sArr[89] = -28421;
        sArr[90] = -5142;
        sArr[91] = 23216;
        sArr[92] = 26696;
        sArr[93] = 20983;
        sArr[94] = -26310;
        sArr[95] = 32598;
        sArr[96] = -18869;
        sArr[97] = -25467;
        sArr[98] = 26116;
        sArr[99] = -32632;
        sArr[100] = -17262;
        sArr[101] = -16378;
        sArr[102] = 7677;
        sArr[103] = 23104;
        sArr[104] = 7830;
        sArr[105] = -16119;
        sArr[106] = 23545;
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
