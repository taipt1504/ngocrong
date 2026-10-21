package org.microemu.microedition.io;

import emu.cK968;
import emu.class_bY;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import javax.microedition.io.Connection;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/microedition/io/ConnectionInvocationHandler.class */
public class ConnectionInvocationHandler implements InvocationHandler {
    public static /* synthetic */ Class c;
    public /* synthetic */ Connection a;
    public /* synthetic */ AccessControlContext b;
    private static short[] fD = new short[73];

    public static Connection a(ConnectionInvocationHandler llllIIIIIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llllIIIIIIllI.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public ConnectionInvocationHandler(Connection llllIIIlIIIII, boolean llllIIIIlllll) {
        this.a = llllIIIlIIIII;
        if (llllIIIIlllll) {
            this.b = AccessController.getContext();
        }
    }

    public static Class a(String llllIIIIIlIlI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(llllIIIIIlIlI);
        } catch (ClassNotFoundException llllIIIIIlIll) {
            throw new NoClassDefFoundError().initCause(llllIIIIIlIll);
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method llllIIIIlIIll, Object[] llllIIIIlIIlI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (ConnectorImpl.debugConnectionInvocations) {
            Logger.debug(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688160, ((cK968.K[4] + 520) ^ 94) - 903645374), llllIIIIlIIll);
        }
        try {
            if (this.b == null) {
                return llllIIIIlIIll.invoke(this.a, llllIIIIlIIlI);
            }
            Object objDoPrivileged = AccessController.doPrivileged(new class_bY(this, llllIIIIlIIll, llllIIIIlIIlI), this.b);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return objDoPrivileged;
        } catch (InvocationTargetException llllIIIIlIllI) {
            if (ConnectorImpl.debugConnectionInvocations) {
                Logger.error(mS(((cK968.K[6] + 388) ^ 247) - 368122281, (-1518186680) + cK968.K[9], cK968.K[3] ^ 954795886) + llllIIIIlIIll.getName(), llllIIIIlIllI.getCause());
            }
            throw llllIIIIlIllI.getCause();
        } catch (PrivilegedActionException llllIIIIlIlll) {
            if (llllIIIIlIlll.getCause() instanceof InvocationTargetException) {
                if (ConnectorImpl.debugConnectionInvocations) {
                    Logger.error(mS(cK968.K[14] - 586648934, cK968.K[5] - 1168746780, cK968.K[4] - 903644855) + llllIIIIlIIll.getName(), llllIIIIlIlll.getCause().getCause());
                }
                throw llllIIIIlIlll.getCause().getCause();
            }
            if (ConnectorImpl.debugConnectionInvocations) {
                Logger.error(mS(cK968.K[7] ^ 249687419, ((cK968.K[12] ^ 401) + 864) ^ 1055414148, ((cK968.K[6] + 244) ^ 242) - 368078603) + llllIIIIlIIll.getName(), llllIIIIlIlll.getCause());
            }
            throw llllIIIIlIlll.getCause();
        }
    }

    static {
        Class clsA;
        mS_i0(fD);
        try {
            if (c == null) {
                clsA = a(mS(17, 56, 44573));
                c = clsA;
            } else {
                clsA = c;
            }
            Logger.addLogOrigin(clsA);
        } catch (Throwable llllIIIIIIIll) {
            throw new RuntimeException(llllIIIIIIIll);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 3620;
        sArr[1] = -23458;
        sArr[2] = 30173;
        sArr[3] = 2146;
        sArr[4] = 7275;
        sArr[5] = 30791;
        sArr[6] = -14859;
        sArr[7] = -7633;
        sArr[8] = -29051;
        sArr[9] = 2288;
        sArr[10] = 29656;
        sArr[11] = -32081;
        sArr[12] = 8239;
        sArr[13] = -3522;
        sArr[14] = 8505;
        sArr[15] = -4299;
        sArr[16] = -29108;
        sArr[17] = -13207;
        sArr[18] = 13832;
        sArr[19] = -6115;
        sArr[20] = -27596;
        sArr[21] = -26510;
        sArr[22] = 11785;
        sArr[23] = 19052;
        sArr[24] = -18766;
        sArr[25] = -14083;
        sArr[26] = -29795;
        sArr[27] = 14964;
        sArr[28] = -12292;
        sArr[29] = 513;
        sArr[30] = -30378;
        sArr[31] = -24750;
        sArr[32] = -16777;
        sArr[33] = -23399;
        sArr[34] = 23832;
        sArr[35] = 30989;
        sArr[36] = 17702;
        sArr[37] = 14594;
        sArr[38] = 17785;
        sArr[39] = -25796;
        sArr[40] = -8446;
        sArr[41] = 16397;
        sArr[42] = 21359;
        sArr[43] = -25916;
        sArr[44] = -24756;
        sArr[45] = -32399;
        sArr[46] = 31269;
        sArr[47] = 12357;
        sArr[48] = 22344;
        sArr[49] = -15210;
        sArr[50] = -29401;
        sArr[51] = -14086;
        sArr[52] = 17685;
        sArr[53] = -18163;
        sArr[54] = 7530;
        sArr[55] = 9035;
        sArr[56] = 28434;
        sArr[57] = -16366;
        sArr[58] = 4990;
        sArr[59] = 10963;
        sArr[60] = 32603;
        sArr[61] = 31068;
        sArr[62] = 16949;
        sArr[63] = -24523;
        sArr[64] = -8360;
        sArr[65] = 17542;
        sArr[66] = 25912;
        sArr[67] = 22762;
        sArr[68] = 5381;
        sArr[69] = 20765;
        sArr[70] = -31398;
        sArr[71] = -1253;
        sArr[72] = 14049;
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
