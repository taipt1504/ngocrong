package org.microemu.cldc;

import emu.cK968;
import javax.microedition.io.SecurityInfo;
import javax.microedition.pki.Certificate;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/SecurityInfoImpl.class */
public class SecurityInfoImpl implements SecurityInfo {
    public /* synthetic */ String b;
    public /* synthetic */ Certificate c;
    public /* synthetic */ String a;
    private static short[] fD = new short[12];

    static {
        mS_i0(fD);
    }

    @Override // javax.microedition.io.SecurityInfo
    public String getCipherSuite() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.io.SecurityInfo
    public Certificate getServerCertificate() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public SecurityInfoImpl(String lIllIlIlIIIIIl, String lIllIlIlIIIIII, Certificate lIllIlIIllllll) {
        this.a = lIllIlIlIIIIIl;
        this.b = lIllIlIlIIIIII;
        this.c = lIllIlIIllllll;
    }

    @Override // javax.microedition.io.SecurityInfo
    public String getProtocolName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.b.startsWith(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688165, ((cK968.K[4] + 520) ^ 94) - 903645431))) {
            return mS(cK968.K[14] - 586648940, cK968.K[5] - 1168746788, cK968.K[4] - 903644973);
        }
        if (this.b.startsWith(mS(cK968.K[7] ^ 249687422, ((cK968.K[12] ^ 401) + 864) ^ 1055414156, ((cK968.K[6] + 244) ^ 242) - 368078866))) {
            return mS(((cK968.K[6] + 388) ^ 247) - 368122284, (-1518186688) + cK968.K[9], cK968.K[3] ^ 954795625);
        }
        try {
            throw new RuntimeException();
        } catch (RuntimeException lIllIlIIllIlIl) {
            Logger.error((Throwable) lIllIlIIllIlIl);
            throw lIllIlIIllIlIl;
        }
    }

    @Override // javax.microedition.io.SecurityInfo
    public String getProtocolVersion() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.b.startsWith(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688165, ((cK968.K[4] + 520) ^ 94) - 903645431))) {
            return mS(cK968.K[14] - 586648934, cK968.K[5] - 1168746788, cK968.K[4] - 903644751);
        }
        if (getProtocolName().equals(mS(cK968.K[7] ^ 249687422, ((cK968.K[12] ^ 401) + 864) ^ 1055414156, ((cK968.K[6] + 244) ^ 242) - 368078866))) {
            return mS(((cK968.K[6] + 388) ^ 247) - 368122278, (-1518186688) + cK968.K[9], cK968.K[3] ^ 954795847);
        }
        try {
            throw new RuntimeException();
        } catch (RuntimeException lIllIlIIlIllll) {
            Logger.error((Throwable) lIllIlIIlIllll);
            throw lIllIlIIlIllll;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -16857;
        sArr[1] = -917;
        sArr[2] = 26086;
        sArr[3] = -12239;
        sArr[4] = -27572;
        sArr[5] = 26658;
        sArr[6] = -31245;
        sArr[7] = 10804;
        sArr[8] = -18810;
        sArr[9] = -20273;
        sArr[10] = 23471;
        sArr[11] = 27266;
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
