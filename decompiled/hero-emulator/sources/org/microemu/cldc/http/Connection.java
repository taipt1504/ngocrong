package org.microemu.cldc.http;

import emu.cK968;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import javax.microedition.io.HttpConnection;
import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;
import org.microemu.microedition.io.ConnectionImplementation;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/http/Connection.class */
public class Connection implements HttpConnection, ConnectionImplementation {
    public static /* synthetic */ boolean allowNetworkConnection;
    public /* synthetic */ URLConnection cn;
    public /* synthetic */ boolean connected = ((cK968.K[11] + 249) ^ 885) - 790947335;
    private static short[] fD = new short[154];

    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    @Override // javax.microedition.io.HttpConnection
    public long getHeaderFieldDate(String lIllllIIIllIIlI, long lIllllIIIllIIIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn == null) {
            throw new IOException();
        }
        if (!this.connected) {
            this.cn.connect();
            this.connected = ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        return this.cn.getHeaderFieldDate(lIllllIIIllIIlI, lIllllIIIllIIIl);
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    @Override // javax.microedition.io.HttpConnection
    public int getHeaderFieldInt(String lIllllIIIlllIll, int lIllllIIIlllIlI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn == null) {
            throw new IOException();
        }
        if (!this.connected) {
            this.cn.connect();
            this.connected = ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        return this.cn.getHeaderFieldInt(lIllllIIIlllIll, lIllllIIIlllIlI);
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    @Override // javax.microedition.io.HttpConnection
    public long getDate() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn == null) {
            throw new IOException();
        }
        if (!this.connected) {
            this.cn.connect();
            this.connected = ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        return this.cn.getDate();
    }

    @Override // javax.microedition.io.HttpConnection
    public String getRef() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn != null) {
            return this.cn.getURL().getRef();
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    @Override // javax.microedition.io.InputConnection
    public InputStream openInputStream() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn == null) {
            throw new IOException();
        }
        this.connected = ((cK968.K[11] + 249) ^ 885) - 790947334;
        return this.cn.getInputStream();
    }

    @Override // javax.microedition.io.HttpConnection
    public String getRequestProperty(String lIllllIIllIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn != null) {
            return this.cn.getRequestProperty(lIllllIIllIIIII);
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return null;
    }

    @Override // javax.microedition.io.HttpConnection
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
        int port = this.cn.getURL().getPort();
        if (port != (cK968.K[4] ^ (-903688167))) {
            return port;
        }
        int i2 = ((cK968.K[4] + 520) ^ 94) - 903688544;
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
        return i2;
    }

    public static boolean isAllowNetworkConnection() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return allowNetworkConnection;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    @Override // javax.microedition.io.HttpConnection
    public long getExpiration() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn == null) {
            throw new IOException();
        }
        if (!this.connected) {
            this.cn.connect();
            this.connected = ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        return this.cn.getExpiration();
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    @Override // javax.microedition.io.OutputConnection
    public OutputStream openOutputStream() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn == null) {
            throw new IOException();
        }
        this.connected = ((cK968.K[11] + 249) ^ 885) - 790947334;
        return this.cn.getOutputStream();
    }

    @Override // javax.microedition.io.Connection
    public void close() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.cn != null) {
            if (this.cn instanceof HttpURLConnection) {
                ((HttpURLConnection) this.cn).disconnect();
            }
            this.cn = null;
        }
    }

    static {
        mS_i0(fD);
        allowNetworkConnection = true;
    }

    public int a(int lIllllIIIIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn.getHeaderFieldKey(((cK968.K[11] + 249) ^ 885) - 790947335) == null && this.cn.getHeaderField(cK968.K[4] ^ 903688166) != null) {
            lIllllIIIIllllI++;
        }
        return lIllllIIIIllllI;
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [boolean, int] */
    @Override // javax.microedition.io.HttpConnection
    public int getResponseCode() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn == null) {
            throw new IOException();
        }
        if (!this.connected) {
            this.cn.connect();
            this.connected = ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        if (!(this.cn instanceof HttpURLConnection)) {
            return cK968.K[4] ^ (-903688167);
        }
        int responseCode = ((HttpURLConnection) this.cn).getResponseCode();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return responseCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [boolean, int] */
    @Override // javax.microedition.io.HttpConnection
    public void setRequestMethod(String lIllllIIllIIllI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn == null) {
            throw new IOException();
        }
        if (lIllllIIllIIllI.equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903645412))) {
            this.cn.setDoOutput(cK968.K[14] - 586648939);
        }
        if (this.cn instanceof HttpURLConnection) {
            ((HttpURLConnection) this.cn).setRequestMethod(lIllllIIllIIllI);
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    @Override // javax.microedition.io.HttpConnection
    public long getLastModified() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn == null) {
            throw new IOException();
        }
        if (!this.connected) {
            this.cn.connect();
            this.connected = ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        return this.cn.getLastModified();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    @Override // javax.microedition.io.HttpConnection
    public String getHeaderFieldKey(int lIllllIIIlIIlII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn == null) {
            throw new IOException();
        }
        if (!this.connected) {
            this.cn.connect();
            this.connected = ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        return this.cn.getHeaderFieldKey(a(lIllllIIIlIIlII));
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    @Override // javax.microedition.io.HttpConnection
    public String getHeaderField(String lIllllIIlIIIIlI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn == null) {
            throw new IOException();
        }
        if (!this.connected) {
            this.cn.connect();
            this.connected = ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        return this.cn.getHeaderField(lIllllIIlIIIIlI);
    }

    @Override // javax.microedition.io.HttpConnection
    public String getProtocol() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return mS(((cK968.K[11] + 249) ^ 885) - 790947331, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903645520);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    @Override // javax.microedition.io.HttpConnection
    public String getHeaderField(int lIllllIIIlIlIlI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn == null) {
            throw new IOException();
        }
        if (!this.connected) {
            this.cn.connect();
            this.connected = ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        return this.cn.getHeaderField(a(lIllllIIIlIlIlI));
    }

    @Override // javax.microedition.io.ContentConnection
    public String getType() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return getHeaderField(mS(((cK968.K[11] + 249) ^ 885) - 790947327, cK968.K[4] ^ 903688170, ((cK968.K[4] + 520) ^ 94) - 903644964));
        } catch (IOException e) {
            return null;
        }
    }

    @Override // javax.microedition.io.ContentConnection
    public String getEncoding() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return getHeaderField(mS(((cK968.K[11] + 249) ^ 885) - 790947315, cK968.K[4] ^ 903688182, ((cK968.K[4] + 520) ^ 94) - 903644444));
        } catch (IOException e) {
            return null;
        }
    }

    @Override // javax.microedition.io.OutputConnection
    public DataOutputStream openDataOutputStream() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new DataOutputStream(openOutputStream());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.io.InputConnection
    public DataInputStream openDataInputStream() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new DataInputStream(openInputStream());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.io.HttpConnection
    public void setRequestProperty(String lIllllIIlIllIIl, String lIllllIIlIllIII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn == null || this.connected) {
            throw new IOException();
        }
        this.cn.setRequestProperty(lIllllIIlIllIIl, lIllllIIlIllIII);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public static void setAllowNetworkConnection(boolean lIlllIlllllllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            allowNetworkConnection = lIlllIlllllllII;
        }
    }

    @Override // javax.microedition.io.HttpConnection
    public String getHost() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn != null) {
            return this.cn.getURL().getHost();
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return null;
    }

    @Override // javax.microedition.io.HttpConnection
    public String getFile() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn != null) {
            return this.cn.getURL().getFile();
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v23, types: [boolean, int] */
    @Override // org.microemu.microedition.io.ConnectionImplementation
    public javax.microedition.io.Connection openConnection(String lIllllIlIIIllIl, int i, boolean z) throws IOException {
        Proxy lIllllIlIIlIIIl;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        ProxyManager.getInstance().verifyApplication();
        if (!isAllowNetworkConnection()) {
            throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790947299, cK968.K[4] ^ 903688172, ((cK968.K[4] + 520) ^ 94) - 903644222));
        }
        try {
            URL url = new URL(lIllllIlIIIllIl);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
            ProxyInfo proxyForCurrentThread = ProxyManager.getInstance().getProxyForCurrentThread();
            if (proxyForCurrentThread == null || !proxyForCurrentThread.isEnabled()) {
                System.out.println(mS(((cK968.K[10] ^ 391) + 502) ^ 221372127, ((cK968.K[5] ^ 574) + 734) ^ 1168747997, cK968.K[7] ^ 249648309) + lIllllIlIIIllIl);
                this.cn = url.openConnection();
            } else {
                if (proxyForCurrentThread.getType() == ProxyInfo.Type.SOCKS5) {
                    System.out.println(mS(cK968.K[14] - 586648894, cK968.K[5] - 1168746770, cK968.K[4] - 903647025) + lIllllIlIIIllIl + mS(cK968.K[7] ^ 249687358, ((cK968.K[12] ^ 401) + 864) ^ 1055414146, ((cK968.K[6] + 244) ^ 242) - 368080404) + proxyForCurrentThread.getHost() + mS(((cK968.K[6] + 388) ^ 247) - 368122207, (-1518186690) + cK968.K[9], cK968.K[3] ^ 954797410) + proxyForCurrentThread.getPort());
                    lIllllIlIIlIIIl = new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(proxyForCurrentThread.getHost(), proxyForCurrentThread.getPort()));
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    System.out.println(mS(cK968.K[13] - 570463729, ((cK968.K[2] + 714) ^ 165) - 1318589250, cK968.K[12] ^ 1055454475) + lIllllIlIIIllIl + mS(cK968.K[9] - 1518186610, ((cK968.K[9] ^ 808) + 936) ^ 1518188418, ((cK968.K[0] + 194) ^ 441) - 1240713453) + proxyForCurrentThread.getHost() + mS((-570463695) + cK968.K[13], cK968.K[6] ^ 368121813, ((cK968.K[15] ^ 262) + 4) ^ 503770388) + proxyForCurrentThread.getPort());
                    lIllllIlIIlIIIl = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(proxyForCurrentThread.getHost(), proxyForCurrentThread.getPort()));
                }
                this.cn = url.openConnection(lIllllIlIIlIIIl);
                this.cn.setConnectTimeout(((cK968.K[7] ^ 553) + 602) ^ 249678646);
                this.cn.setReadTimeout(((cK968.K[15] ^ 799) + 720) ^ 503739490);
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            this.cn.setDoOutput(((cK968.K[7] + 201) ^ 595) - 249687060);
            if (this.cn instanceof HttpURLConnection) {
                ((HttpURLConnection) this.cn).setInstanceFollowRedirects(cK968.K[13] - 570463775);
            }
            return this;
        } catch (MalformedURLException lIllllIlIIlIIll) {
            throw new IOException(lIllllIlIIlIIll.toString());
        }
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [boolean, int] */
    @Override // javax.microedition.io.HttpConnection
    public String getResponseMessage() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn == null) {
            throw new IOException();
        }
        if (!this.connected) {
            this.cn.connect();
            this.connected = ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        if (!(this.cn instanceof HttpURLConnection)) {
            return null;
        }
        String responseMessage = ((HttpURLConnection) this.cn).getResponseMessage();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return responseMessage;
    }

    @Override // javax.microedition.io.HttpConnection
    public String getQuery() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn != null) {
            return null;
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return null;
    }

    @Override // javax.microedition.io.HttpConnection
    public String getRequestMethod() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn == null || !(this.cn instanceof HttpURLConnection)) {
            return null;
        }
        String requestMethod = ((HttpURLConnection) this.cn).getRequestMethod();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return requestMethod;
    }

    @Override // javax.microedition.io.HttpConnection
    public String getURL() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.cn != null) {
            return this.cn.getURL().toString();
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return null;
    }

    @Override // javax.microedition.io.ContentConnection
    public long getLength() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return getHeaderFieldInt(mS(((cK968.K[11] + 249) ^ 885) - 790947195, cK968.K[4] ^ 903688168, ((cK968.K[4] + 520) ^ 94) - 903640042), cK968.K[14] - 586648941);
        } catch (IOException e) {
            return -1L;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 13860;
        sArr[1] = 31852;
        sArr[2] = -29219;
        sArr[3] = -8096;
        sArr[4] = 29759;
        sArr[5] = 24598;
        sArr[6] = -2541;
        sArr[7] = -32172;
        sArr[8] = -4492;
        sArr[9] = 14557;
        sArr[10] = 9177;
        sArr[11] = 8862;
        sArr[12] = -24534;
        sArr[13] = -19925;
        sArr[14] = -3712;
        sArr[15] = -4226;
        sArr[16] = 22079;
        sArr[17] = -29615;
        sArr[18] = -10770;
        sArr[19] = 10325;
        sArr[20] = -29672;
        sArr[21] = -10180;
        sArr[22] = 17909;
        sArr[23] = -15818;
        sArr[24] = 15996;
        sArr[25] = 4397;
        sArr[26] = -11311;
        sArr[27] = -13660;
        sArr[28] = -16446;
        sArr[29] = -11797;
        sArr[30] = 10528;
        sArr[31] = -24772;
        sArr[32] = -18873;
        sArr[33] = 11433;
        sArr[34] = 1606;
        sArr[35] = 6237;
        sArr[36] = -11242;
        sArr[37] = -14285;
        sArr[38] = 9708;
        sArr[39] = -7635;
        sArr[40] = -12669;
        sArr[41] = -11978;
        sArr[42] = -9242;
        sArr[43] = -5459;
        sArr[44] = 14301;
        sArr[45] = -5676;
        sArr[46] = 4460;
        sArr[47] = -28790;
        sArr[48] = -8578;
        sArr[49] = -19400;
        sArr[50] = 3511;
        sArr[51] = 16572;
        sArr[52] = -23356;
        sArr[53] = 18591;
        sArr[54] = -29263;
        sArr[55] = 10868;
        sArr[56] = 28232;
        sArr[57] = -14149;
        sArr[58] = 19502;
        sArr[59] = -3469;
        sArr[60] = 20491;
        sArr[61] = -7678;
        sArr[62] = 14717;
        sArr[63] = -14471;
        sArr[64] = -16754;
        sArr[65] = 29736;
        sArr[66] = 19909;
        sArr[67] = 14434;
        sArr[68] = -21381;
        sArr[69] = 20595;
        sArr[70] = -18992;
        sArr[71] = -1357;
        sArr[72] = 1656;
        sArr[73] = 24801;
        sArr[74] = -7078;
        sArr[75] = 25145;
        sArr[76] = -30781;
        sArr[77] = -20027;
        sArr[78] = 27032;
        sArr[79] = 32664;
        sArr[80] = 7800;
        sArr[81] = -25544;
        sArr[82] = 19899;
        sArr[83] = -3986;
        sArr[84] = -27519;
        sArr[85] = -26461;
        sArr[86] = 32213;
        sArr[87] = -9586;
        sArr[88] = -16794;
        sArr[89] = 6319;
        sArr[90] = 31700;
        sArr[91] = 14886;
        sArr[92] = 4007;
        sArr[93] = -7728;
        sArr[94] = -1639;
        sArr[95] = 14233;
        sArr[96] = 20142;
        sArr[97] = 7208;
        sArr[98] = -8891;
        sArr[99] = -20276;
        sArr[100] = -27450;
        sArr[101] = 26818;
        sArr[102] = 17827;
        sArr[103] = 15100;
        sArr[104] = 28483;
        sArr[105] = 4269;
        sArr[106] = 17214;
        sArr[107] = -27900;
        sArr[108] = -22638;
        sArr[109] = -28271;
        sArr[110] = -32281;
        sArr[111] = 4065;
        sArr[112] = -30970;
        sArr[113] = -17120;
        sArr[114] = -2729;
        sArr[115] = -1860;
        sArr[116] = -2883;
        sArr[117] = -22319;
        sArr[118] = 1426;
        sArr[119] = 21195;
        sArr[120] = 20241;
        sArr[121] = 188;
        sArr[122] = -21748;
        sArr[123] = -21805;
        sArr[124] = 10083;
        sArr[125] = -3710;
        sArr[126] = -13899;
        sArr[127] = -2093;
        sArr[128] = -14632;
        sArr[129] = 25936;
        sArr[130] = 32103;
        sArr[131] = 12458;
        sArr[132] = -31571;
        sArr[133] = -32543;
        sArr[134] = -640;
        sArr[135] = 13019;
        sArr[136] = 20257;
        sArr[137] = 22734;
        sArr[138] = -11490;
        sArr[139] = 13028;
        sArr[140] = -8384;
        sArr[141] = -22167;
        sArr[142] = 12722;
        sArr[143] = 6066;
        sArr[144] = -4411;
        sArr[145] = 9515;
        sArr[146] = -6708;
        sArr[147] = -26398;
        sArr[148] = -23415;
        sArr[149] = -1847;
        sArr[150] = 13668;
        sArr[151] = 2743;
        sArr[152] = -6387;
        sArr[153] = -28480;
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
