package org.microemu.cldc.https;

import emu.cK968;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import javax.microedition.io.HttpsConnection;
import javax.microedition.io.SecurityInfo;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import org.microemu.cldc.CertificateImpl;
import org.microemu.cldc.SecurityInfoImpl;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/https/Connection.class */
public class Connection extends org.microemu.cldc.http.Connection implements HttpsConnection {
    public /* synthetic */ SecurityInfo b;
    public /* synthetic */ SSLContext a;
    private static short[] fD = new short[8];

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    @Override // javax.microedition.io.HttpsConnection
    public SecurityInfo getSecurityInfo() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.b == null) {
            if (this.cn == null) {
                throw new IOException();
            }
            if (!this.connected) {
                this.cn.connect();
                this.connected = ((cK968.K[11] + 249) ^ 885) - 790947334;
            }
            HttpsURLConnection llIIlIlIIlIIlII = (HttpsURLConnection) this.cn;
            Certificate[] llIIlIlIIlIIIll = llIIlIlIIlIIlII.getServerCertificates();
            if (llIIlIlIIlIIIll.length == 0) {
                throw new IOException();
            }
            this.b = new SecurityInfoImpl(llIIlIlIIlIIlII.getCipherSuite(), this.a.getProtocol(), new CertificateImpl((X509Certificate) llIIlIlIIlIIIll[cK968.K[4] ^ 903688166]));
        }
        return this.b;
    }

    public Connection() {
        try {
            this.a = SSLContext.getInstance(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688165, ((cK968.K[4] + 520) ^ 94) - 903645431));
        } catch (NoSuchAlgorithmException llIIlIlIIlIlIll) {
            Logger.error((Throwable) llIIlIlIIlIlIll);
        }
        this.b = null;
    }

    @Override // org.microemu.cldc.http.Connection, javax.microedition.io.HttpConnection
    public String getProtocol() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return mS(((cK968.K[11] + 249) ^ 885) - 790947332, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903645538);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.cldc.http.Connection, javax.microedition.io.HttpConnection
    public int getPort() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn == null) {
            return ((cK968.K[11] + 249) ^ 885) - 790947336;
        }
        int llIIlIlIIIllIll = this.cn.getURL().getPort();
        if (llIIlIlIIIllIll != (cK968.K[4] ^ (-903688167))) {
            return llIIlIlIIIllIll;
        }
        int i2 = ((cK968.K[4] + 520) ^ 94) - 903688181;
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
        return i2;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -31193;
        sArr[1] = 1131;
        sArr[2] = -25114;
        sArr[3] = 14387;
        sArr[4] = -948;
        sArr[5] = -2008;
        sArr[6] = 32287;
        sArr[7] = 8802;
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
