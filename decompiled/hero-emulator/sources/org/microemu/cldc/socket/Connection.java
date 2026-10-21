package org.microemu.cldc.socket;

import emu.cK968;
import java.io.IOException;
import org.microemu.cldc.ClosedConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/socket/Connection.class */
public class Connection implements ClosedConnection {
    private static short[] fD = new short[10];

    public void close() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // org.microemu.cldc.ClosedConnection
    public javax.microedition.io.Connection open(String llIIlllIllIIlll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!org.microemu.cldc.http.Connection.isAllowNetworkConnection()) {
            throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688172, ((cK968.K[4] + 520) ^ 94) - 903645554));
        }
        int llIIlllIllIlIlI = llIIlllIllIIlll.lastIndexOf(cK968.K[14] - 586648882);
        int llIIlllIllIlIIl = Integer.parseInt(llIIlllIllIIlll.substring(llIIlllIllIlIlI + (cK968.K[5] - 1168746790)));
        String llIIlllIllIIlll2 = llIIlllIllIIlll.substring(cK968.K[4] - 903688157, llIIlllIllIlIlI);
        if (llIIlllIllIIlll2.length() <= 0) {
            return new ServerSocketConnection(llIIlllIllIlIIl);
        }
        SocketConnection socketConnection = new SocketConnection(llIIlllIllIIlll2, llIIlllIllIlIIl);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return socketConnection;
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 22051;
        sArr[1] = -13208;
        sArr[2] = -23067;
        sArr[3] = -24484;
        sArr[4] = -13203;
        sArr[5] = 20557;
        sArr[6] = -8632;
        sArr[7] = 10875;
        sArr[8] = -18839;
        sArr[9] = -5924;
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
