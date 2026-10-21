package emu;

import java.security.PrivilegedExceptionAction;
import org.microemu.microedition.ImplFactory;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bV.class */
public final class class_bV implements PrivilegedExceptionAction {
    public final /* synthetic */ String a;
    private static short[] fD = new short[69];

    static {
        mS_i0(fD);
    }

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() throws IllegalAccessException, InstantiationException {
        Class clsA;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            if (ImplFactory.a == null) {
                clsA = ImplFactory.a(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688131, ((cK968.K[4] + 520) ^ 94) - 903645041));
                ImplFactory.a = clsA;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                clsA = ImplFactory.a;
            }
            Class<?> clsLoadClass = clsA.getClassLoader().loadClass(this.a);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
            try {
                clsLoadClass.getConstructor((Class[]) null);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
                return clsLoadClass.newInstance();
            } catch (NoSuchMethodException e) {
                throw new InstantiationException(mS(cK968.K[14] - 586648903, cK968.K[5] - 1168746759, cK968.K[4] - 903643309) + this.a);
            }
        } catch (Throwable lIIIlllIIIIllll) {
            throw new RuntimeException(lIIIlllIIIIllll);
        }
    }

    public class_bV(ImplFactory lIIIlllIIIlIllI, String lIIIlllIIIlIlIl) {
        this.a = lIIIlllIIIlIlIl;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 22066;
        sArr[1] = 15448;
        sArr[2] = -27149;
        sArr[3] = -26546;
        sArr[4] = -31651;
        sArr[5] = -24483;
        sArr[6] = 30264;
        sArr[7] = -17781;
        sArr[8] = 22137;
        sArr[9] = -32532;
        sArr[10] = -15412;
        sArr[11] = -15709;
        sArr[12] = 8229;
        sArr[13] = 558;
        sArr[14] = -24187;
        sArr[15] = 14197;
        sArr[16] = 15874;
        sArr[17] = 21640;
        sArr[18] = 1539;
        sArr[19] = 18492;
        sArr[20] = 9293;
        sArr[21] = -14227;
        sArr[22] = -23000;
        sArr[23] = -11685;
        sArr[24] = -8631;
        sArr[25] = 22778;
        sArr[26] = 25501;
        sArr[27] = -32141;
        sArr[28] = 28663;
        sArr[29] = -30178;
        sArr[30] = 22868;
        sArr[31] = -22683;
        sArr[32] = 13843;
        sArr[33] = 3189;
        sArr[34] = -10734;
        sArr[35] = 30761;
        sArr[36] = 9276;
        sArr[37] = -32718;
        sArr[38] = 7636;
        sArr[39] = 21035;
        sArr[40] = 1667;
        sArr[41] = -26324;
        sArr[42] = -27688;
        sArr[43] = 23213;
        sArr[44] = -12407;
        sArr[45] = 4402;
        sArr[46] = 16887;
        sArr[47] = -10219;
        sArr[48] = -16626;
        sArr[49] = 19664;
        sArr[50] = 21837;
        sArr[51] = -14012;
        sArr[52] = -15025;
        sArr[53] = -7997;
        sArr[54] = 19780;
        sArr[55] = -13571;
        sArr[56] = 1747;
        sArr[57] = 18492;
        sArr[58] = -19544;
        sArr[59] = -11525;
        sArr[60] = -20583;
        sArr[61] = -32478;
        sArr[62] = 25093;
        sArr[63] = 20482;
        sArr[64] = 18199;
        sArr[65] = -17215;
        sArr[66] = 15712;
        sArr[67] = 18741;
        sArr[68] = -6844;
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
