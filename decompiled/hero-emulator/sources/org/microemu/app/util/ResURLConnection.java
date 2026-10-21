package org.microemu.app.util;

import emu.cK968;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Hashtable;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/ResURLConnection.class */
public class ResURLConnection extends URLConnection {
    public /* synthetic */ Hashtable a;
    private static short[] fD = new short[4];

    public ResURLConnection(URL lllIIIlIllIIIIl, Hashtable lllIIIlIllIIIII) {
        super(lllIIIlIllIIIIl);
        this.a = lllIIIlIllIIIII;
    }

    @Override // java.net.URLConnection
    public void connect() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String lllIIIlIlIlIlIl = this.url.toString();
        int lllIIIlIlIlIlII = lllIIIlIlIlIlIl.indexOf(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903645412));
        if (lllIIIlIlIlIlII == cK968.K[14] - 586648941) {
            throw new IOException();
        }
        byte[] bArr = (byte[]) this.a.get(lllIIIlIlIlIlIl.substring(lllIIIlIlIlIlII + (cK968.K[5] - 1168746787)));
        if (bArr == null) {
            throw new IOException();
        }
        return new ByteArrayInputStream(bArr);
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 9765;
        sArr[1] = 11371;
        sArr[2] = -29220;
        sArr[3] = -28575;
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
