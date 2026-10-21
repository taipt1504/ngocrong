package org.microemu.cldc.file;

import emu.cK968;
import java.io.IOException;
import org.microemu.microedition.io.ConnectionImplementation;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/file/Connection.class */
public class Connection implements ConnectionImplementation {
    public static /* synthetic */ int a;
    public static final /* synthetic */ String PROTOCOL;
    public static final /* synthetic */ int CONNECTIONTYPE_SYSTEM_FS;
    private static short[] fD = new short[24];

    @Override // org.microemu.microedition.io.ConnectionImplementation
    public javax.microedition.io.Connection openConnection(String lIlIIIllIIIllI, int i, boolean z) throws IOException {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlIIIllIIIllI.startsWith(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688161, ((cK968.K[4] + 520) ^ 94) - 903645611))) {
            return new FileSystemFileConnection((String) null, lIlIIIllIIIllI.substring(cK968.K[7] ^ 249687418), (FileSystemConnectorImpl) null);
        }
        throw new IOException(mS(cK968.K[14] - 586648933, cK968.K[5] - 1168746774, cK968.K[4] - 903644448) + lIlIIIllIIIllI);
    }

    public static int a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
        CONNECTIONTYPE_SYSTEM_FS = 0;
        PROTOCOL = mS(0, 7, 43013);
        a = 0;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -12765;
        sArr[1] = 13413;
        sArr[2] = 15842;
        sArr[3] = 12377;
        sArr[4] = -5010;
        sArr[5] = 16462;
        sArr[6] = 9800;
        sArr[7] = -28097;
        sArr[8] = -12668;
        sArr[9] = -30473;
        sArr[10] = 5079;
        sArr[11] = -17746;
        sArr[12] = -18378;
        sArr[13] = -9667;
        sArr[14] = -26223;
        sArr[15] = -8410;
        sArr[16] = -20918;
        sArr[17] = -15264;
        sArr[18] = 15889;
        sArr[19] = -24508;
        sArr[20] = -7073;
        sArr[21] = -32649;
        sArr[22] = 32308;
        sArr[23] = 23055;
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
