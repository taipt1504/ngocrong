package org.microemu.cldc.datagram;

import emu.cK968;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import javax.microedition.io.Datagram;
import javax.microedition.io.DatagramConnection;
import javax.microedition.io.UDPDatagramConnection;
import org.microemu.microedition.io.ConnectionImplementation;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/datagram/Connection.class */
public class Connection implements UDPDatagramConnection, ConnectionImplementation, DatagramConnection {
    public static final /* synthetic */ String PROTOCOL;
    public /* synthetic */ String b;
    public /* synthetic */ DatagramSocket a;
    private static short[] fD = new short[50];

    @Override // javax.microedition.io.DatagramConnection
    public int getNominalLength() throws SocketException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getMaximumLength();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.io.DatagramConnection
    public int getMaximumLength() throws SocketException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return Math.min(this.a.getReceiveBufferSize(), this.a.getSendBufferSize());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.microedition.io.ConnectionImplementation
    public javax.microedition.io.Connection openConnection(String lllIIIIIIlIlIlI, int i, boolean z) throws IOException {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!org.microemu.cldc.http.Connection.isAllowNetworkConnection()) {
            throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688172, ((cK968.K[4] + 520) ^ 94) - 903645554));
        }
        if (!lllIIIIIIlIlIlI.startsWith(mS(cK968.K[14] - 586648930, cK968.K[5] - 1168746780, cK968.K[4] - 903644451))) {
            throw new IOException(mS(cK968.K[7] ^ 249687400, ((cK968.K[12] ^ 401) + 864) ^ 1055414174, ((cK968.K[6] + 244) ^ 242) - 368077678) + lllIIIIIIlIlIlI);
        }
        this.b = lllIIIIIIlIlIlI.substring(((cK968.K[6] + 388) ^ 247) - 368122276);
        int lllIIIIIIlIlIIl = this.b.indexOf((-1518186633) + cK968.K[9]);
        if (lllIIIIIIlIlIIl == (cK968.K[3] ^ (-954838594))) {
            throw new IOException(mS(cK968.K[13] - 570463737, ((cK968.K[2] + 714) ^ 165) - 1318589259, cK968.K[12] ^ 1055456092));
        }
        int lllIIIIIIlIllII = Integer.parseInt(this.b.substring(lllIIIIIIlIlIIl + (cK968.K[9] - 1518186690)));
        if (lllIIIIIIlIlIIl == 0) {
            this.a = new DatagramSocket(lllIIIIIIlIllII);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            String strSubstring = this.b.substring(((cK968.K[9] ^ 808) + 936) ^ 1518188435, lllIIIIIIlIlIIl);
            this.a = new DatagramSocket();
            this.a.connect(InetAddress.getByName(strSubstring), lllIIIIIIlIllII);
        }
        return this;
    }

    @Override // javax.microedition.io.DatagramConnection
    public void send(Datagram lllIIIIIlllIIII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.send(((DatagramImpl) lllIIIIIlllIIII).a);
        }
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
        } else {
            this.a.close();
        }
    }

    @Override // javax.microedition.io.DatagramConnection
    public Datagram newDatagram(byte[] lllIIIIIlIIIlII, int lllIIIIIlIIIIll, String lllIIIIIlIIIIlI) throws UnknownHostException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        DatagramImpl datagramImpl = new DatagramImpl(lllIIIIIlIIIlII, lllIIIIIlIIIIll);
        datagramImpl.setAddress(lllIIIIIlIIIIlI);
        return datagramImpl;
    }

    @Override // javax.microedition.io.UDPDatagramConnection
    public String getLocalAddress() throws UnknownHostException {
        InetAddress lllIIIIIIlllIII;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.a.getInetAddress() == null) {
            lllIIIIIIlllIII = InetAddress.getLocalHost();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lllIIIIIIlllIII = this.a.getLocalAddress();
        }
        return lllIIIIIIlllIII.getHostAddress();
    }

    @Override // javax.microedition.io.DatagramConnection
    public Datagram newDatagram(byte[] lllIIIIIlIIlllI, int lllIIIIIlIIllIl) throws UnknownHostException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return newDatagram(lllIIIIIlIIlllI, lllIIIIIlIIllIl, this.b);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.io.UDPDatagramConnection
    public int getLocalPort() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getLocalPort();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.io.DatagramConnection
    public Datagram newDatagram(int lllIIIIIlIlllll) throws UnknownHostException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return newDatagram(lllIIIIIlIlllll, this.b);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.io.DatagramConnection
    public void receive(Datagram lllIIIIIllIIlll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.receive(((DatagramImpl) lllIIIIIllIIlll).a);
        }
    }

    @Override // javax.microedition.io.DatagramConnection
    public Datagram newDatagram(int lllIIIIIlIllIII, String lllIIIIIlIlIlll) throws UnknownHostException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        DatagramImpl lllIIIIIlIlIllI = new DatagramImpl(lllIIIIIlIllIII);
        lllIIIIIlIlIllI.setAddress(lllIIIIIlIlIlll);
        return lllIIIIIlIlIllI;
    }

    static {
        mS_i0(fD);
        PROTOCOL = mS(10, 11, 43715);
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
        sArr[10] = 15295;
        sArr[11] = -11644;
        sArr[12] = 24592;
        sArr[13] = -3567;
        sArr[14] = -24219;
        sArr[15] = -12447;
        sArr[16] = 13958;
        sArr[17] = -11104;
        sArr[18] = 19925;
        sArr[19] = -24518;
        sArr[20] = -31685;
        sArr[21] = 4141;
        sArr[22] = -29209;
        sArr[23] = 2586;
        sArr[24] = -10640;
        sArr[25] = 14627;
        sArr[26] = 29635;
        sArr[27] = -9574;
        sArr[28] = -8164;
        sArr[29] = 23004;
        sArr[30] = -5868;
        sArr[31] = -14556;
        sArr[32] = 32313;
        sArr[33] = 9375;
        sArr[34] = -22983;
        sArr[35] = -32688;
        sArr[36] = -17309;
        sArr[37] = -10179;
        sArr[38] = 13770;
        sArr[39] = -26083;
        sArr[40] = 1651;
        sArr[41] = 16675;
        sArr[42] = -3131;
        sArr[43] = 19100;
        sArr[44] = 24608;
        sArr[45] = -17879;
        sArr[46] = 10518;
        sArr[47] = 12050;
        sArr[48] = 26365;
        sArr[49] = -9025;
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
