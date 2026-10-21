package org.microemu.cldc.datagram;

import emu.bm;
import emu.cK968;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import javax.microedition.io.Datagram;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/datagram/DatagramImpl.class */
public class DatagramImpl implements Datagram {
    public /* synthetic */ DataInputStream d;
    public /* synthetic */ DatagramPacket a;
    public /* synthetic */ bm b;
    public /* synthetic */ DataOutputStream c;
    private static short[] fD = new short[66];

    @Override // java.io.DataInput
    public byte readByte() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d.readByte();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.io.DataOutput
    public void writeByte(int llllllIlIIIIll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.writeByte(llllllIlIIIIll);
        }
    }

    @Override // java.io.DataOutput
    public void write(byte[] llllllIlIllIll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.write(llllllIlIllIll);
        }
    }

    @Override // java.io.DataInput
    public int readInt() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d.readInt();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.io.DataInput
    public void readFully(byte[] lllllllIIIIllI, int lllllllIIIIlIl, int lllllllIIIIlII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.d.read(lllllllIIIIllI, lllllllIIIIlIl, lllllllIIIIlII);
        }
    }

    public DatagramImpl(byte[] lllllllllIIIlI, int lllllllllIIIIl) {
        this.a = new DatagramPacket(lllllllllIIIlI, lllllllllIIIIl);
        a();
    }

    @Override // java.io.DataInput
    public boolean readBoolean() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d.readBoolean();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.io.DataOutput
    public void writeFloat(float llllllIIlIIlIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.writeFloat(llllllIIlIIlIl);
        }
    }

    @Override // javax.microedition.io.Datagram
    public int getOffset() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getOffset();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.io.DataInput
    public short readShort() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d.readShort();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.io.DataInput
    public int skipBytes(int llllllIllIIlIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d.skipBytes(llllllIllIIlIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.io.DataOutput
    public void writeDouble(double llllllIIlIlIll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.writeDouble(llllllIIlIlIll);
        }
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d.readUnsignedShort();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public DatagramImpl(int lllllllllIlIIl) {
        if (lllllllllIlIIl <= 0) {
            throw new IllegalArgumentException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688168, ((cK968.K[4] + 520) ^ 94) - 903645222) + lllllllllIlIIl);
        }
        this.a = new DatagramPacket(new byte[lllllllllIlIIl], lllllllllIlIIl);
        a();
    }

    @Override // javax.microedition.io.Datagram
    public int getLength() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getLength();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.io.DataInput
    public long readLong() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d.readLong();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d.readUnsignedByte();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.io.DataInput
    public char readChar() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d.readChar();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.io.DataOutput
    public void writeShort(int llllllIIIlIIll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.writeShort(llllllIIIlIIll);
        }
    }

    @Override // java.io.DataInput
    public void readFully(byte[] lllllllIIIlllI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.d.readFully(lllllllIIIlllI);
        }
    }

    static {
        mS_i0(fD);
    }

    @Override // java.io.DataInput
    public double readDouble() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d.readDouble();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.io.DataOutput
    public void writeBoolean(boolean llllllIlIIlIIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.writeBoolean(llllllIlIIlIIl);
        }
    }

    @Override // java.io.DataOutput
    public void writeBytes(String llllllIIllllIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.writeBytes(llllllIIllllIl);
        }
    }

    @Override // javax.microedition.io.Datagram
    public void setAddress(Datagram lllllllIllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.setAddress(((DatagramImpl) lllllllIllIlll).a.getAddress());
            this.a.setPort(((DatagramImpl) lllllllIllIlll).a.getPort());
        }
    }

    @Override // javax.microedition.io.Datagram
    public byte[] getData() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getData();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.io.DataOutput
    public void writeInt(int llllllIIIlllll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.writeInt(llllllIIIlllll);
        }
    }

    @Override // javax.microedition.io.Datagram
    public void reset() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            bm bmVar = this.b;
            bmVar.b = bmVar.a;
            this.d.reset();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (IOException llllllllIIlIll) {
            llllllllIIlIll.printStackTrace();
        }
    }

    @Override // java.io.DataOutput
    public void writeChar(int llllllIIllIlll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.writeChar(llllllIIllIlll);
        }
    }

    @Override // java.io.DataInput
    public float readFloat() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d.readFloat();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.io.DataInput
    public String readUTF() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d.readUTF();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.io.DataOutput
    public void writeLong(long llllllIIIllIIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.writeLong(llllllIIIllIIl);
        }
    }

    @Override // java.io.DataOutput
    public void write(int llllllIllIIIIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.write(llllllIllIIIIl);
        }
    }

    @Override // javax.microedition.io.Datagram
    public String getAddress() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getAddress().getCanonicalHostName() + mS(((cK968.K[11] + 249) ^ 885) - 790947321, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903644951) + this.a.getPort();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.io.Datagram
    public void setAddress(String llllllllIIIIII) throws UnknownHostException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llllllllIIIIII == null) {
            throw new NullPointerException(mS(((cK968.K[11] + 249) ^ 885) - 790947320, cK968.K[4] ^ 903688188, ((cK968.K[4] + 520) ^ 94) - 903644439));
        }
        int iIndexOf = llllllllIIIIII.indexOf(cK968.K[14] - 586648882);
        if (iIndexOf == cK968.K[5] - 1168746792) {
            throw new IllegalArgumentException(mS(cK968.K[4] - 903688125, cK968.K[7] ^ 249687396, ((cK968.K[12] ^ 401) + 864) ^ 1055455431) + llllllllIIIIII);
        }
        String strSubstring = llllllllIIIIII.substring(((cK968.K[6] + 244) ^ 242) - 368121914, iIndexOf);
        String strSubstring2 = llllllllIIIIII.substring(iIndexOf + (((cK968.K[6] + 388) ^ 247) - 368122286));
        this.a.setAddress(InetAddress.getByName(strSubstring));
        this.a.setPort(Integer.parseInt(strSubstring2));
    }

    @Override // javax.microedition.io.Datagram
    public void setLength(int lllllllIlIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.setLength(lllllllIlIIIll);
        }
    }

    @Override // java.io.DataInput
    public String readLine() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d.readLine();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.io.DataOutput
    public void write(byte[] llllllIlIlIIll, int llllllIlIlIIlI, int llllllIlIlIIIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.write(llllllIlIlIIll, llllllIlIlIIlI, llllllIlIlIIIl);
        }
    }

    @Override // java.io.DataOutput
    public void writeChars(String llllllIIllIIIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.writeChars(llllllIIllIIIl);
        }
    }

    @Override // javax.microedition.io.Datagram
    public void setData(byte[] lllllllIlIllIl, int lllllllIlIllII, int lllllllIlIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.setData(lllllllIlIllIl, lllllllIlIllII, lllllllIlIlIll);
        }
    }

    public static DatagramPacket a(DatagramImpl llllllIIIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llllllIIIIlIIl.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.b = new bm(this);
        this.c = new DataOutputStream(this.b);
        this.d = new DataInputStream(new ByteArrayInputStream(this.a.getData()));
    }

    @Override // java.io.DataOutput
    public void writeUTF(String llllllIIIIllIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.writeUTF(llllllIIIIllIl);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -12754;
        sArr[1] = 25697;
        sArr[2] = -18978;
        sArr[3] = 14437;
        sArr[4] = 25696;
        sArr[5] = 22620;
        sArr[6] = -22979;
        sArr[7] = -3436;
        sArr[8] = 7796;
        sArr[9] = 22749;
        sArr[10] = -11303;
        sArr[11] = 6813;
        sArr[12] = -10193;
        sArr[13] = 4650;
        sArr[14] = 31038;
        sArr[15] = 28446;
        sArr[16] = 13843;
        sArr[17] = -15207;
        sArr[18] = 26132;
        sArr[19] = -30643;
        sArr[20] = 3158;
        sArr[21] = 14446;
        sArr[22] = 13871;
        sArr[23] = 31236;
        sArr[24] = 7770;
        sArr[25] = 4357;
        sArr[26] = 941;
        sArr[27] = -9596;
        sArr[28] = 14368;
        sArr[29] = -24047;
        sArr[30] = 6518;
        sArr[31] = -28914;
        sArr[32] = 15907;
        sArr[33] = 5255;
        sArr[34] = 26148;
        sArr[35] = 2109;
        sArr[36] = 5192;
        sArr[37] = 20606;
        sArr[38] = 7713;
        sArr[39] = -32236;
        sArr[40] = -2454;
        sArr[41] = 12542;
        sArr[42] = 29599;
        sArr[43] = 25206;
        sArr[44] = 18426;
        sArr[45] = -28159;
        sArr[46] = 2392;
        sArr[47] = -30648;
        sArr[48] = -8389;
        sArr[49] = -9061;
        sArr[50] = -15083;
        sArr[51] = 26892;
        sArr[52] = 32031;
        sArr[53] = -9983;
        sArr[54] = 13692;
        sArr[55] = 19261;
        sArr[56] = 24325;
        sArr[57] = -12276;
        sArr[58] = -25744;
        sArr[59] = 23237;
        sArr[60] = -12471;
        sArr[61] = 29042;
        sArr[62] = 25127;
        sArr[63] = -22461;
        sArr[64] = -28852;
        sArr[65] = -9078;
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
