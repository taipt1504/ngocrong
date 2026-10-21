package org.microemu.cldc.socket;

import emu.cK968;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.Socket;
import javax.microedition.midlet.MIDlet;
import org.microemu.MIDletBridge;
import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;
import org.microemu.util.Base64Coder;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/socket/SocketConnection.class */
public class SocketConnection implements javax.microedition.io.SocketConnection {
    public /* synthetic */ String midletId;
    public /* synthetic */ Socket socket;
    private static short[] fD = new short[296];

    static {
        mS_i0(fD);
    }

    @Override // javax.microedition.io.SocketConnection
    public int getLocalPort() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.socket == null || this.socket.isClosed()) {
            throw new IOException();
        }
        return this.socket.getLocalPort();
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

    @Override // javax.microedition.io.SocketConnection
    public int getPort() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.socket == null || this.socket.isClosed()) {
            throw new IOException();
        }
        return this.socket.getPort();
    }

    public SocketConnection(String lIIIllllIllIIl, int lIIIllllIllIII) throws IOException {
        ProxyManager.getInstance().verifyApplication();
        final ProxyInfo proxyForCurrentThread = ProxyManager.getInstance().getProxyForCurrentThread();
        Integer lIIIllllIlIllI = MIDletBridge.getThreadSlotId();
        if (lIIIllllIlIllI == null || lIIIllllIlIllI.intValue() <= 0) {
            MIDlet lIIIllllIlllIl = MIDletBridge.getCurrentMIDlet();
            if (lIIIllllIlllIl != null) {
                this.midletId = lIIIllllIlllIl.getClass().getName();
            }
        } else {
            this.midletId = mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903645393) + lIIIllllIlIllI;
        }
        if (proxyForCurrentThread == null || !proxyForCurrentThread.isEnabled()) {
            System.out.println(mS(cK968.K[15] ^ 503730078, ((cK968.K[6] ^ 601) + 152) ^ 368121364, (-1055367396) + cK968.K[12]) + lIIIllllIllIIl + mS((-586648906) + cK968.K[14], cK968.K[9] ^ 1518186690, cK968.K[15] ^ 503767880) + lIIIllllIllIII + mS(((cK968.K[1] ^ 30) + 292) ^ 740172873, ((cK968.K[4] ^ 742) + 309) ^ 903687741, (-1168701983) + cK968.K[5]) + lIIIllllIlIllI + mS((-368121756) + cK968.K[6], cK968.K[5] - 1168746790, ((cK968.K[5] ^ 211) + 1000) ^ 1168706935));
            this.socket = new Socket(lIIIllllIllIIl, lIIIllllIllIII);
            ProxyManager.getInstance().registerConnection(this.midletId, this);
            return;
        }
        try {
            if (proxyForCurrentThread.getType() == ProxyInfo.Type.SOCKS5) {
                System.out.println(mS(cK968.K[14] - 586648935, cK968.K[5] - 1168746762, cK968.K[4] - 903644550) + lIIIllllIllIIl + mS(cK968.K[7] ^ 249687391, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368077757) + lIIIllllIllIII + mS(((cK968.K[6] + 388) ^ 247) - 368122252, (-1518186678) + cK968.K[9], cK968.K[3] ^ 954794183) + proxyForCurrentThread.getHost() + mS(cK968.K[13] - 570463741, ((cK968.K[2] + 714) ^ 165) - 1318589270, cK968.K[12] ^ 1055455683) + proxyForCurrentThread.getPort() + mS(cK968.K[9] - 1518186643, ((cK968.K[9] ^ 808) + 936) ^ 1518188443, ((cK968.K[0] + 194) ^ 441) - 1240710749) + lIIIllllIlIllI + mS((-570463719) + cK968.K[13], cK968.K[6] ^ 368121813, ((cK968.K[15] ^ 262) + 4) ^ 503770780));
                Proxy lIIIllllIlllII = new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(proxyForCurrentThread.getHost(), proxyForCurrentThread.getPort()));
                if (proxyForCurrentThread.getUsername() != null && !proxyForCurrentThread.getUsername().isEmpty()) {
                    Authenticator.setDefault(new Authenticator() { // from class: org.microemu.cldc.socket.SocketConnection.1
                        private static short[] fD = new short[40];

                        static {
                            mS_i0(fD);
                        }

                        @Override // java.net.Authenticator
                        public PasswordAuthentication getPasswordAuthentication() {
                            int i = cK968.K[0];
                            if (((i * (i + 1)) & 1) != 0) {
                                try {
                                    throw null;
                                } catch (Throwable unused) {
                                    throw null;
                                }
                            }
                            System.out.println(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688142, ((cK968.K[4] + 520) ^ 94) - 903644984) + proxyForCurrentThread.getUsername());
                            return new PasswordAuthentication(proxyForCurrentThread.getUsername(), proxyForCurrentThread.getPassword().toCharArray());
                        }

                        private static void mS_i0(short[] sArr) {
                            sArr[0] = -12751;
                            sArr[1] = 25689;
                            sArr[2] = 26105;
                            sArr[3] = -10162;
                            sArr[4] = 21599;
                            sArr[5] = 26707;
                            sArr[6] = -8653;
                            sArr[7] = 25227;
                            sArr[8] = 7802;
                            sArr[9] = -14106;
                            sArr[10] = -11314;
                            sArr[11] = -7515;
                            sArr[12] = -16347;
                            sArr[13] = -11756;
                            sArr[14] = -28329;
                            sArr[15] = -20621;
                            sArr[16] = -29184;
                            sArr[17] = 27786;
                            sArr[18] = -10743;
                            sArr[19] = 26686;
                            sArr[20] = 25679;
                            sArr[21] = 6243;
                            sArr[22] = -18908;
                            sArr[23] = 31326;
                            sArr[24] = -4534;
                            sArr[25] = -1796;
                            sArr[26] = -21602;
                            sArr[27] = -17805;
                            sArr[28] = -16394;
                            sArr[29] = 8735;
                            sArr[30] = -32410;
                            sArr[31] = 8038;
                            sArr[32] = -31215;
                            sArr[33] = -7051;
                            sArr[34] = 24088;
                            sArr[35] = 14379;
                            sArr[36] = -17346;
                            sArr[37] = 12414;
                            sArr[38] = -6635;
                            sArr[39] = 25198;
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
                    });
                }
                this.socket = new Socket(lIIIllllIlllII);
                this.socket.connect(new InetSocketAddress(lIIIllllIllIIl, lIIIllllIllIII), ((cK968.K[7] ^ 553) + 602) ^ 249678646);
            } else {
                System.out.println(mS(((cK968.K[15] ^ 799) + 720) ^ 503729919, ((cK968.K[10] ^ 391) + 502) ^ 221372064, ((cK968.K[5] ^ 574) + 734) ^ 1168705431) + lIIIllllIllIIl + mS(cK968.K[7] ^ 249687391, ((cK968.K[7] + 201) ^ 595) - 249687060, cK968.K[13] - 570419618) + lIIIllllIllIII + mS(((cK968.K[2] + 110) ^ 745) - 1318589254, ((cK968.K[7] ^ 748) + 697) ^ 249688664, cK968.K[3] ^ 954797906) + proxyForCurrentThread.getHost() + mS(((cK968.K[2] + 230) ^ 977) - 1318588861, ((cK968.K[7] + 871) ^ 141) - 249688168, ((cK968.K[10] ^ 984) + 912) ^ 221335125) + proxyForCurrentThread.getPort() + mS((-1168746743) + cK968.K[5], cK968.K[9] - 1518186683, ((cK968.K[5] ^ 598) + 452) ^ 1168704061) + lIIIllllIlIllI + mS(cK968.K[12] ^ 1055413638, cK968.K[9] ^ 1518186690, ((cK968.K[5] ^ 247) + 229) ^ 1168706078));
                this.socket = createTunnelSocket(proxyForCurrentThread, lIIIllllIllIIl, lIIIllllIllIII);
            }
            System.out.println(mS(((cK968.K[14] + 653) ^ 333) - 586649193, ((cK968.K[12] + 434) ^ 403) - 1055413950, cK968.K[7] - 249645159));
            ProxyManager.getInstance().registerConnection(this.midletId, this);
        } catch (IOException lIIIllllIllIll) {
            System.err.println(mS(cK968.K[4] - 903688054, ((cK968.K[8] + 526) ^ 443) - 406611737, ((cK968.K[2] + 374) ^ 28) - 1318541388) + lIIIllllIllIll.getMessage());
            throw new IOException(mS(((cK968.K[0] + 905) ^ 804) - 1240755189, ((cK968.K[7] + 448) ^ 742) - 249687490, cK968.K[6] ^ 368159137) + lIIIllllIllIll.getMessage());
        }
    }

    @Override // javax.microedition.io.SocketConnection
    public String getAddress() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.socket == null || this.socket.isClosed()) {
            throw new IOException();
        }
        return this.socket.getInetAddress().toString();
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

    @Override // javax.microedition.io.Connection
    public void close() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            ProxyManager.getInstance().unregisterConnection(this.midletId, this);
            this.socket.close();
        }
    }

    @Override // javax.microedition.io.SocketConnection
    public int getSocketOption(byte lIIIlllIIlllII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.socket != null && this.socket.isClosed()) {
            throw new IOException();
        }
        switch (lIIIlllIIlllII) {
            case 0:
                return this.socket.getTcpNoDelay() ? ((cK968.K[11] + 249) ^ 885) - 790947334 : cK968.K[4] ^ 903688166;
            case 1:
                byte lIIIlllIIlllII2 = (byte) this.socket.getSoLinger();
                return lIIIlllIIlllII2 == ((cK968.K[4] + 520) ^ 94) - 903688625 ? cK968.K[14] - 586648940 : lIIIlllIIlllII2;
            case 2:
                return this.socket.getKeepAlive() ? cK968.K[5] - 1168746790 : cK968.K[4] - 903688166;
            case 3:
                return this.socket.getReceiveBufferSize();
            case 4:
                return this.socket.getSendBufferSize();
            default:
                throw new IllegalArgumentException();
        }
    }

    public SocketConnection() {
    }

    @Override // javax.microedition.io.SocketConnection
    public String getLocalAddress() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.socket == null || this.socket.isClosed()) {
            throw new IOException();
        }
        return this.socket.getLocalAddress().toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // javax.microedition.io.SocketConnection
    public void setSocketOption(byte b, int i) throws IOException {
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5 = cK968.K[0];
        if (((i5 * (i5 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.socket.isClosed()) {
            throw new IOException();
        }
        switch (b) {
            case 0:
                if (i == 0) {
                    i4 = ((cK968.K[11] + 249) ^ 885) - 790947335;
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    i4 = cK968.K[4] ^ 903688167;
                }
                this.socket.setTcpNoDelay(i4);
                return;
            case 1:
                if (i < 0) {
                    throw new IllegalArgumentException();
                }
                Socket socket = this.socket;
                if (i != 0) {
                    i3 = ((cK968.K[4] + 520) ^ 94) - 903688623;
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        z = i3;
                        throw null;
                    }
                } else {
                    z = cK968.K[14] - 586648940;
                }
                z = i3;
                socket.setSoLinger(z, i);
                return;
            case 2:
                if (i == 0) {
                    i2 = cK968.K[5] - 1168746791;
                    int i8 = cK968.K[1];
                    if (((i8 * (i8 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    i2 = cK968.K[4] - 903688165;
                }
                this.socket.setKeepAlive(i2);
                return;
            case 3:
                if (i <= 0) {
                    throw new IllegalArgumentException();
                }
                this.socket.setReceiveBufferSize(i);
                return;
            case 4:
                if (i <= 0) {
                    throw new IllegalArgumentException();
                }
                this.socket.setSendBufferSize(i);
                return;
            default:
                throw new IllegalArgumentException();
        }
    }

    @Override // javax.microedition.io.InputConnection
    public InputStream openInputStream() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.socket.getInputStream();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public SocketConnection(Socket lIIIlllIlIlllI) {
        this.socket = lIIIlllIlIlllI;
    }

    public Socket createTunnelSocket(ProxyInfo lIIIllllIIIIll, String lIIIllllIIIIlI, int lIIIllllIIIIIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Socket lIIIllllIIIIII = new Socket(lIIIllllIIIIll.getHost(), lIIIllllIIIIll.getPort());
        lIIIllllIIIIII.setSoTimeout(((cK968.K[11] + 249) ^ 885) - 790932335);
        OutputStream outputStream = lIIIllllIIIIII.getOutputStream();
        String lIIIlllIlllllI = mS(cK968.K[4] ^ 903687994, ((cK968.K[4] + 520) ^ 94) - 903688616, cK968.K[14] - 586613896) + lIIIllllIIIIlI + mS(cK968.K[5] - 1168746757, cK968.K[4] - 903688165, cK968.K[7] ^ 249643264) + lIIIllllIIIIIl + mS(((cK968.K[12] ^ 401) + 864) ^ 1055414123, ((cK968.K[6] + 244) ^ 242) - 368121903, ((cK968.K[6] + 388) ^ 247) - 368087146);
        outputStream.write(lIIIlllIlllllI.getBytes());
        if (lIIIllllIIIIll.getUsername() != null && !lIIIllllIIIIll.getUsername().isEmpty()) {
            String lIIIllllIIIllI = lIIIllllIIIIll.getUsername() + mS((-1518186657) + cK968.K[9], cK968.K[3] ^ 954838592, cK968.K[13] - 570419618) + lIIIllllIIIIll.getPassword();
            String lIIIlllIllIIll = Base64Coder.encode(lIIIllllIIIllI);
            outputStream.write((mS(((cK968.K[2] + 714) ^ 165) - 1318589032, cK968.K[12] ^ 1055413669, cK968.K[9] - 1518150839) + lIIIlllIllIIll + mS(((cK968.K[9] ^ 808) + 936) ^ 1518188185, ((cK968.K[0] + 194) ^ 441) - 1240755555, (-570427399) + cK968.K[13])).getBytes());
        }
        outputStream.write(mS(cK968.K[6] ^ 368121566, ((cK968.K[15] ^ 262) + 4) ^ 503729717, ((cK968.K[7] ^ 553) + 602) ^ 249659318).getBytes());
        outputStream.flush();
        InputStream lIIIlllIllllIl = lIIIllllIIIIII.getInputStream();
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i2 = lIIIlllIllllIl.read();
            if (i2 == (((cK968.K[15] ^ 799) + 720) ^ (-503729915))) {
                break;
            }
            sb.append((char) i2);
            if (sb.toString().endsWith(mS(((cK968.K[10] ^ 391) + 502) ^ 221372337, ((cK968.K[5] ^ 574) + 734) ^ 1168748019, cK968.K[7] ^ 249651957))) {
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) == 0) {
                    break;
                }
                throw null;
            }
        }
        if (sb.toString().indexOf(mS(((cK968.K[7] + 201) ^ 595) - 249686789, cK968.K[13] - 570463772, ((cK968.K[2] + 110) ^ 745) - 1318552694)) != (((cK968.K[7] ^ 748) + 697) ^ (-249688651))) {
            return lIIIllllIIIIII;
        }
        lIIIllllIIIIII.close();
        throw new IOException(mS(cK968.K[3] ^ 954838866, ((cK968.K[2] + 230) ^ 977) - 1318588874, ((cK968.K[7] + 871) ^ 141) - 249654939) + sb.toString().split(mS(((cK968.K[10] ^ 984) + 912) ^ 221373218, (-1168746789) + cK968.K[5], cK968.K[9] - 1518150315))[((cK968.K[5] ^ 598) + 452) ^ 1168747829]);
    }

    @Override // javax.microedition.io.OutputConnection
    public OutputStream openOutputStream() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.socket.getOutputStream();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -18907;
        sArr[1] = -13205;
        sArr[2] = -10788;
        sArr[3] = 18527;
        sArr[4] = 5227;
        sArr[5] = -8168;
        sArr[6] = -8708;
        sArr[7] = -30122;
        sArr[8] = 1692;
        sArr[9] = 14599;
        sArr[10] = 5119;
        sArr[11] = -3385;
        sArr[12] = 16464;
        sArr[13] = -24088;
        sArr[14] = -24256;
        sArr[15] = 1856;
        sArr[16] = 9829;
        sArr[17] = -11141;
        sArr[18] = 32278;
        sArr[19] = -26527;
        sArr[20] = -23432;
        sArr[21] = -16344;
        sArr[22] = -21013;
        sArr[23] = -5594;
        sArr[24] = -10644;
        sArr[25] = 24855;
        sArr[26] = -1073;
        sArr[27] = -11626;
        sArr[28] = -12254;
        sArr[29] = -32295;
        sArr[30] = 22798;
        sArr[31] = 16176;
        sArr[32] = -31179;
        sArr[33] = 31913;
        sArr[34] = 32235;
        sArr[35] = 14343;
        sArr[36] = -21482;
        sArr[37] = 20566;
        sArr[38] = -18959;
        sArr[39] = -1466;
        sArr[40] = 1689;
        sArr[41] = 24908;
        sArr[42] = -7187;
        sArr[43] = 25178;
        sArr[44] = -30752;
        sArr[45] = -19994;
        sArr[46] = 26939;
        sArr[47] = 32571;
        sArr[48] = -27111;
        sArr[49] = 9327;
        sArr[50] = -4597;
        sArr[51] = 16433;
        sArr[52] = 27700;
        sArr[53] = -32648;
        sArr[54] = 26127;
        sArr[55] = -7568;
        sArr[56] = -31193;
        sArr[57] = -32625;
        sArr[58] = 9197;
        sArr[59] = 2628;
        sArr[60] = 32716;
        sArr[61] = -32271;
        sArr[62] = 20901;
        sArr[63] = 26563;
        sArr[64] = 5832;
        sArr[65] = -31736;
        sArr[66] = 5542;
        sArr[67] = -8068;
        sArr[68] = -9066;
        sArr[69] = 28818;
        sArr[70] = -6679;
        sArr[71] = -5428;
        sArr[72] = -10606;
        sArr[73] = -12129;
        sArr[74] = 5119;
        sArr[75] = -24055;
        sArr[76] = -8301;
        sArr[77] = -13901;
        sArr[78] = -32406;
        sArr[79] = -118;
        sArr[80] = -26993;
        sArr[81] = 13444;
        sArr[82] = 15874;
        sArr[83] = -8128;
        sArr[84] = 9306;
        sArr[85] = 16530;
        sArr[86] = -23115;
        sArr[87] = -28016;
        sArr[88] = 32342;
        sArr[89] = 22783;
        sArr[90] = 9273;
        sArr[91] = -32232;
        sArr[92] = -20572;
        sArr[93] = -22109;
        sArr[94] = 20858;
        sArr[95] = -22662;
        sArr[96] = 32415;
        sArr[97] = 29813;
        sArr[98] = -25073;
        sArr[99] = -1972;
        sArr[100] = 17481;
        sArr[101] = 28709;
        sArr[102] = 26150;
        sArr[103] = 8799;
        sArr[104] = 30373;
        sArr[105] = 16654;
        sArr[106] = 9226;
        sArr[107] = 19047;
        sArr[108] = -2061;
        sArr[109] = 14868;
        sArr[110] = -26295;
        sArr[111] = -2203;
        sArr[112] = -16717;
        sArr[113] = 29911;
        sArr[114] = 30067;
        sArr[115] = -5940;
        sArr[116] = 25821;
        sArr[117] = 30941;
        sArr[118] = -12871;
        sArr[119] = -27891;
        sArr[120] = 32504;
        sArr[121] = 2156;
        sArr[122] = 31564;
        sArr[123] = -13533;
        sArr[124] = -28761;
        sArr[125] = 4526;
        sArr[126] = 8707;
        sArr[127] = -28683;
        sArr[128] = -24958;
        sArr[129] = 1288;
        sArr[130] = 5507;
        sArr[131] = 14524;
        sArr[132] = 15565;
        sArr[133] = -28435;
        sArr[134] = -4696;
        sArr[135] = 27370;
        sArr[136] = 5832;
        sArr[137] = -3973;
        sArr[138] = -11492;
        sArr[139] = 6897;
        sArr[140] = 28535;
        sArr[141] = 20896;
        sArr[142] = -30251;
        sArr[143] = 14319;
        sArr[144] = -18799;
        sArr[145] = -2825;
        sArr[146] = 28024;
        sArr[147] = 14482;
        sArr[148] = -11101;
        sArr[149] = 26851;
        sArr[150] = -6786;
        sArr[151] = 27347;
        sArr[152] = -2265;
        sArr[153] = 4314;
        sArr[154] = 6930;
        sArr[155] = -9495;
        sArr[156] = -30867;
        sArr[157] = -20108;
        sArr[158] = -30261;
        sArr[159] = -23365;
        sArr[160] = -27216;
        sArr[161] = 8054;
        sArr[162] = 28299;
        sArr[163] = 7042;
        sArr[164] = 10131;
        sArr[165] = 25459;
        sArr[166] = -12562;
        sArr[167] = -15967;
        sArr[168] = 19830;
        sArr[169] = 15337;
        sArr[170] = -5919;
        sArr[171] = -15737;
        sArr[172] = -16619;
        sArr[173] = -22219;
        sArr[174] = -24088;
        sArr[175] = -8188;
        sArr[176] = -18679;
        sArr[177] = 5378;
        sArr[178] = -8832;
        sArr[179] = 222;
        sArr[180] = -15136;
        sArr[181] = -24300;
        sArr[182] = -31437;
        sArr[183] = -19698;
        sArr[184] = 24276;
        sArr[185] = 30849;
        sArr[186] = 17335;
        sArr[187] = -7530;
        sArr[188] = -12506;
        sArr[189] = -14043;
        sArr[190] = 29176;
        sArr[191] = -30732;
        sArr[192] = 24345;
        sArr[193] = 13555;
        sArr[194] = 11666;
        sArr[195] = 8399;
        sArr[196] = 15566;
        sArr[197] = 6308;
        sArr[198] = 5540;
        sArr[199] = -29987;
        sArr[200] = 22307;
        sArr[201] = -8044;
        sArr[202] = 31624;
        sArr[203] = 31461;
        sArr[204] = -2187;
        sArr[205] = 14736;
        sArr[206] = -26167;
        sArr[207] = 28647;
        sArr[208] = 1770;
        sArr[209] = -738;
        sArr[210] = 23969;
        sArr[211] = 2236;
        sArr[212] = -15169;
        sArr[213] = 30879;
        sArr[214] = 5524;
        sArr[215] = -11537;
        sArr[216] = -207;
        sArr[217] = -10076;
        sArr[218] = 9112;
        sArr[219] = -25865;
        sArr[220] = -12568;
        sArr[221] = -26361;
        sArr[222] = 58;
        sArr[223] = -10664;
        sArr[224] = -163;
        sArr[225] = -17004;
        sArr[226] = 5397;
        sArr[227] = -7783;
        sArr[228] = 7476;
        sArr[229] = 22797;
        sArr[230] = 7434;
        sArr[231] = 23371;
        sArr[232] = 8099;
        sArr[233] = 25097;
        sArr[234] = 29426;
        sArr[235] = 19405;
        sArr[236] = -26883;
        sArr[237] = 28911;
        sArr[238] = -6062;
        sArr[239] = 19995;
        sArr[240] = 7951;
        sArr[241] = 30101;
        sArr[242] = -13040;
        sArr[243] = -32439;
        sArr[244] = 25948;
        sArr[245] = 379;
        sArr[246] = 9525;
        sArr[247] = 27392;
        sArr[248] = -12458;
        sArr[249] = 29193;
        sArr[250] = -25943;
        sArr[251] = -31872;
        sArr[252] = -8445;
        sArr[253] = 300;
        sArr[254] = 10337;
        sArr[255] = 1557;
        sArr[256] = 30496;
        sArr[257] = -638;
        sArr[258] = 23841;
        sArr[259] = -14028;
        sArr[260] = -25270;
        sArr[261] = -32371;
        sArr[262] = -27354;
        sArr[263] = 799;
        sArr[264] = 5989;
        sArr[265] = -30184;
        sArr[266] = -21862;
        sArr[267] = 9055;
        sArr[268] = -8495;
        sArr[269] = -28454;
        sArr[270] = 14383;
        sArr[271] = -10707;
        sArr[272] = 3865;
        sArr[273] = -25233;
        sArr[274] = -756;
        sArr[275] = 14718;
        sArr[276] = -641;
        sArr[277] = -1675;
        sArr[278] = 31956;
        sArr[279] = -17492;
        sArr[280] = -14477;
        sArr[281] = 8670;
        sArr[282] = 19288;
        sArr[283] = -29897;
        sArr[284] = -2363;
        sArr[285] = -16188;
        sArr[286] = -10089;
        sArr[287] = -16746;
        sArr[288] = -4167;
        sArr[289] = 21843;
        sArr[290] = -2831;
        sArr[291] = -26260;
        sArr[292] = -2705;
        sArr[293] = -1681;
        sArr[294] = -21306;
        sArr[295] = 15231;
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
