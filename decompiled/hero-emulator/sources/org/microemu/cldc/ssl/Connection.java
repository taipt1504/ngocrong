package org.microemu.cldc.ssl;

import emu.cK968;
import emu.class_bL;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import javax.microedition.io.SecureConnection;
import javax.microedition.io.SecurityInfo;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import org.microemu.cldc.CertificateImpl;
import org.microemu.cldc.ClosedConnection;
import org.microemu.cldc.SecurityInfoImpl;
import org.microemu.cldc.socket.SocketConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/ssl/Connection.class */
public class Connection extends SocketConnection implements ClosedConnection, SecureConnection {
    public /* synthetic */ SecurityInfo a = null;
    private static short[] fD = new short[13];

    static {
        mS_i0(fD);
    }

    @Override // javax.microedition.io.SecureConnection
    public SecurityInfo getSecurityInfo() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.a == null) {
            SSLSession session = ((SSLSocket) this.socket).getSession();
            Certificate[] peerCertificates = session.getPeerCertificates();
            if (peerCertificates.length == 0) {
                throw new IOException();
            }
            this.a = new SecurityInfoImpl(session.getCipherSuite(), session.getProtocol(), new CertificateImpl((X509Certificate) peerCertificates[((cK968.K[11] + 249) ^ 885) - 790947335]));
        }
        return this.a;
    }

    @Override // org.microemu.cldc.socket.SocketConnection, javax.microedition.io.Connection
    public void close() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.socket.close();
        }
    }

    @Override // org.microemu.cldc.ClosedConnection
    public javax.microedition.io.Connection open(String lIllIIIIIIllIl) throws IOException {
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
        int lIllIIIIIlIIIl = lIllIIIIIIllIl.lastIndexOf(cK968.K[14] - 586648882);
        int i2 = Integer.parseInt(lIllIIIIIIllIl.substring(lIllIIIIIlIIIl + (cK968.K[5] - 1168746790)));
        String strSubstring = lIllIIIIIIllIl.substring(cK968.K[4] - 903688160, lIllIIIIIlIIIl);
        TrustManager[] trustManagerArr = new TrustManager[cK968.K[7] ^ 249687420];
        trustManagerArr[((cK968.K[12] ^ 401) + 864) ^ 1055414159] = new class_bL(this);
        try {
            SSLContext lIllIIIIIlIlIl = SSLContext.getInstance(mS(((cK968.K[6] + 244) ^ 242) - 368121904, ((cK968.K[6] + 388) ^ 247) - 368122284, (-1518143384) + cK968.K[9]));
            lIllIIIIIlIlIl.init((KeyManager[]) null, trustManagerArr, new SecureRandom());
            this.socket = lIllIIIIIlIlIl.getSocketFactory().createSocket(strSubstring, i2);
            return this;
        } catch (KeyManagementException lIllIIIIIlIIlI) {
            throw new IOException(lIllIIIIIlIIlI.toString());
        } catch (NoSuchAlgorithmException lIllIIIIIlIIll) {
            throw new IOException(lIllIIIIIlIIll.toString());
        }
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
        sArr[10] = -15455;
        sArr[11] = 632;
        sArr[12] = -8194;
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
