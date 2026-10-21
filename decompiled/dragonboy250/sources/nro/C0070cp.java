package nro;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.cp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cp.class */
public final class C0070cp {
    private static int[] ea;
    public C0040bm[] a;
    public short[] g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public bZ[] f338a;
    public int bF;
    public int di;
    public int cu;
    public Image K;
    public static final int ic;
    public short[][] d = new short[(ea[0] ^ ic) ^ ic][];
    public int bD = (ea[1] ^ ic) ^ ic;

    public void b(DataInputStream dataInputStream) {
        int i = (ea[1] ^ ic) ^ ic;
        int i2 = (ea[1] ^ ic) ^ ic;
        int i3 = (ea[1] ^ ic) ^ ic;
        int i4 = (ea[1] ^ ic) ^ ic;
        try {
            int i5 = dataInputStream.readByte();
            this.f338a = new bZ[i5];
            for (int i6 = (ea[1] ^ ic) ^ ic; i6 < i5; i6++) {
                this.f338a[i6] = new bZ();
                this.f338a[i6].bC = dataInputStream.readByte();
                this.f338a[i6].bH = (short) dataInputStream.readUnsignedByte();
                this.f338a[i6].bB = (short) dataInputStream.readUnsignedByte();
                this.f338a[i6].bF = (short) dataInputStream.readUnsignedByte();
                this.f338a[i6].bD = (short) dataInputStream.readUnsignedByte();
            }
            this.a = new C0040bm[dataInputStream.readShort()];
            for (int i7 = (ea[1] ^ ic) ^ ic; i7 < this.a.length; i7++) {
                this.a[i7] = new C0040bm();
                int i8 = dataInputStream.readByte();
                this.a[i7].f = new short[i8];
                this.a[i7].g = new short[i8];
                this.a[i7].i = new byte[i8];
                for (int i9 = (ea[1] ^ ic) ^ ic; i9 < i8; i9++) {
                    this.a[i7].f[i9] = dataInputStream.readShort();
                    this.a[i7].g[i9] = dataInputStream.readShort();
                    this.a[i7].i[i9] = dataInputStream.readByte();
                    if (i7 == 0) {
                        if (i > this.a[i7].f[i9]) {
                            i = this.a[i7].f[i9];
                        }
                        if (i2 > this.a[i7].g[i9]) {
                            i2 = this.a[i7].g[i9];
                        }
                        if (i3 < this.a[i7].f[i9] + this.f338a[this.a[i7].i[i9]].bF) {
                            i3 = this.a[i7].f[i9] + this.f338a[this.a[i7].i[i9]].bF;
                        }
                        if (i4 < this.a[i7].g[i9] + this.f338a[this.a[i7].i[i9]].bD) {
                            i4 = this.a[i7].g[i9] + this.f338a[this.a[i7].i[i9]].bD;
                        }
                        this.cu = i3 - i;
                        this.di = i4 - i2;
                    }
                }
            }
            this.g = new short[dataInputStream.readShort()];
            for (int i10 = (ea[1] ^ ic) ^ ic; i10 < this.g.length; i10++) {
                this.g[i10] = dataInputStream.readShort();
            }
        } catch (Exception e) {
        }
    }

    public void a(DataInputStream dataInputStream) {
        int i = (ea[1] ^ ic) ^ ic;
        int i2 = (ea[1] ^ ic) ^ ic;
        int i3 = (ea[1] ^ ic) ^ ic;
        int i4 = (ea[1] ^ ic) ^ ic;
        try {
            int i5 = dataInputStream.readByte();
            C0007ag.k(new StringBuffer().append(Y.b("\u001b\u0018\u000f\u000b\u0004E\u001c\u001a\u0005HN")).append(i5).toString());
            this.f338a = new bZ[i5];
            for (int i6 = (ea[1] ^ ic) ^ ic; i6 < i5; i6++) {
                this.f338a[i6] = new bZ();
                this.f338a[i6].bC = dataInputStream.readByte();
                this.f338a[i6].bH = (short) dataInputStream.readUnsignedByte();
                this.f338a[i6].bB = (short) dataInputStream.readUnsignedByte();
                this.f338a[i6].bF = (short) dataInputStream.readUnsignedByte();
                this.f338a[i6].bD = (short) dataInputStream.readUnsignedByte();
            }
            int i7 = dataInputStream.readShort();
            this.a = new C0040bm[i7];
            for (int i8 = (ea[1] ^ ic) ^ ic; i8 < i7; i8++) {
                this.a[i8] = new C0040bm();
                int i9 = dataInputStream.readByte();
                this.a[i8].f = new short[i9];
                this.a[i8].g = new short[i9];
                this.a[i8].i = new byte[i9];
                for (int i10 = (ea[1] ^ ic) ^ ic; i10 < i9; i10++) {
                    this.a[i8].f[i10] = dataInputStream.readShort();
                    this.a[i8].g[i10] = dataInputStream.readShort();
                    this.a[i8].i[i10] = dataInputStream.readByte();
                    if (i8 == 0) {
                        if (i > this.a[i8].f[i10]) {
                            i = this.a[i8].f[i10];
                        }
                        if (i2 > this.a[i8].g[i10]) {
                            i2 = this.a[i8].g[i10];
                        }
                        if (i3 < this.a[i8].f[i10] + this.f338a[this.a[i8].i[i10]].bF) {
                            i3 = this.a[i8].f[i10] + this.f338a[this.a[i8].i[i10]].bF;
                        }
                        if (i4 < this.a[i8].g[i10] + this.f338a[this.a[i8].i[i10]].bD) {
                            i4 = this.a[i8].g[i10] + this.f338a[this.a[i8].i[i10]].bD;
                        }
                        this.cu = i3 - i;
                        this.di = i4 - i2;
                    }
                }
            }
            int i11 = dataInputStream.readShort();
            this.g = new short[i11];
            if (this.bF >= ((ea[2] ^ ic) ^ ic)) {
                short[] sArr = new short[i11];
                int i12 = (ea[1] ^ ic) ^ ic;
                String string = "";
                int i13 = (ea[1] ^ ic) ^ ic;
                for (int i14 = (ea[1] ^ ic) ^ ic; i14 < i11; i14++) {
                    short s = dataInputStream.readShort();
                    string = new StringBuffer().append(string).append((int) s).append(Y.b("D")).toString();
                    this.g[i14] = s;
                    if (s + ((ea[3] ^ ic) ^ ic) >= ((ea[3] ^ ic) ^ ic)) {
                        int i15 = i12;
                        i12++;
                        sArr[i15] = s;
                        i13 = (ea[4] ^ ic) ^ ic;
                    } else {
                        short sJ = (short) C0007ag.j(s + ((ea[3] ^ ic) ^ ic));
                        this.d[sJ] = new short[i12];
                        System.arraycopy(sArr, (ea[1] ^ ic) ^ ic, this.d[sJ], (ea[1] ^ ic) ^ ic, i12);
                        i12 = (ea[1] ^ ic) ^ ic;
                    }
                }
                if (i13 == 0) {
                    this.d[(ea[1] ^ ic) ^ ic] = new short[i12];
                    System.arraycopy(sArr, (ea[1] ^ ic) ^ ic, this.d[(ea[1] ^ ic) ^ ic], (ea[1] ^ ic) ^ ic, i12);
                } else {
                    for (int i16 = (ea[1] ^ ic) ^ ic; i16 < ((ea[0] ^ ic) ^ ic); i16++) {
                        if (this.d[i16] == null) {
                            this.d[i16] = this.d[(ea[5] ^ ic) ^ ic];
                        }
                    }
                }
            } else {
                for (int i17 = (ea[1] ^ ic) ^ ic; i17 < i11; i17++) {
                    this.g[i17] = dataInputStream.readShort();
                }
            }
        } catch (Exception e) {
        }
    }

    public final void c(byte[] bArr) {
        a(new DataInputStream(new ByteArrayInputStream(bArr)));
    }

    public final void x(String str) {
        try {
            b(new DataInputStream(aD.b(str)));
        } catch (Exception e) {
        }
    }

    public void a(DataInputStream dataInputStream, byte b) {
        int i = (ea[1] ^ ic) ^ ic;
        int i2 = (ea[1] ^ ic) ^ ic;
        int i3 = (ea[1] ^ ic) ^ ic;
        int i4 = (ea[1] ^ ic) ^ ic;
        try {
            int i5 = dataInputStream.readByte();
            this.f338a = new bZ[i5];
            for (int i6 = (ea[1] ^ ic) ^ ic; i6 < i5; i6++) {
                this.f338a[i6] = new bZ();
                this.f338a[i6].bC = dataInputStream.readByte();
                if (b == ((ea[4] ^ ic) ^ ic)) {
                    this.f338a[i6].bH = (short) dataInputStream.readUnsignedByte();
                    this.f338a[i6].bB = (short) dataInputStream.readUnsignedByte();
                } else {
                    this.f338a[i6].bH = dataInputStream.readShort();
                    this.f338a[i6].bB = dataInputStream.readShort();
                }
                this.f338a[i6].bF = (short) dataInputStream.readUnsignedByte();
                this.f338a[i6].bD = (short) dataInputStream.readUnsignedByte();
            }
            this.a = new C0040bm[dataInputStream.readShort()];
            for (int i7 = (ea[1] ^ ic) ^ ic; i7 < this.a.length; i7++) {
                this.a[i7] = new C0040bm();
                int i8 = dataInputStream.readByte();
                this.a[i7].f = new short[i8];
                this.a[i7].g = new short[i8];
                this.a[i7].i = new byte[i8];
                for (int i9 = (ea[1] ^ ic) ^ ic; i9 < i8; i9++) {
                    this.a[i7].f[i9] = dataInputStream.readShort();
                    this.a[i7].g[i9] = dataInputStream.readShort();
                    this.a[i7].i[i9] = dataInputStream.readByte();
                    if (i7 == 0) {
                        if (i > this.a[i7].f[i9]) {
                            i = this.a[i7].f[i9];
                        }
                        if (i2 > this.a[i7].g[i9]) {
                            i2 = this.a[i7].g[i9];
                        }
                        if (i3 < this.a[i7].f[i9] + this.f338a[this.a[i7].i[i9]].bF) {
                            i3 = this.a[i7].f[i9] + this.f338a[this.a[i7].i[i9]].bF;
                        }
                        if (i4 < this.a[i7].g[i9] + this.f338a[this.a[i7].i[i9]].bD) {
                            i4 = this.a[i7].g[i9] + this.f338a[this.a[i7].i[i9]].bD;
                        }
                        this.cu = i3 - i;
                        this.di = i4 - i2;
                    }
                }
            }
            this.g = new short[dataInputStream.readShort()];
            for (int i10 = (ea[1] ^ ic) ^ ic; i10 < this.g.length; i10++) {
                this.g[i10] = dataInputStream.readShort();
            }
        } catch (Exception e) {
        }
    }

    private static void hg() {
        ea = new int[10];
        ea[0] = (65 ^ 29) ^ (236 ^ 160);
        ea[1] = (136 ^ 177) & ((165 ^ 156) ^ (-1));
        ea[2] = (((80 ^ 72) + (((148 + 126) - 210) + 112)) - (((78 + 81) - 45) + 14)) + ((78 + 58) - 109) + 102;
        ea[3] = (-15874) & 16373;
        ea[4] = " ".length();
        ea[5] = "  ".length();
        ea[6] = -" ".length();
        ea[7] = (51 ^ 5) ^ (137 ^ 187);
        ea[8] = 19 ^ 20;
        ea[9] = (-((-2441) & 23999)) & (-258) & 574946743;
    }

    public final void y(String str) {
        try {
            a(new DataInputStream(aD.b(str)));
        } catch (Exception e) {
        }
    }

    public final void a(byte[] bArr, byte b) {
        a(new DataInputStream(new ByteArrayInputStream(bArr)), b);
    }

    static {
        hg();
        ic = ea[9];
    }

    public final void c(aA aAVar, int i, int i2, int i3, int i4, int i5) {
        bZ bZVar;
        if (this.a == null || this.a.length == 0) {
            return;
        }
        C0040bm c0040bm = this.a[i];
        for (int i6 = (ea[1] ^ ic) ^ ic; i6 < c0040bm.f.length; i6++) {
            byte b = c0040bm.i[i6];
            int i7 = (ea[1] ^ ic) ^ ic;
            while (true) {
                if (i7 >= this.f338a.length) {
                    bZVar = null;
                    break;
                } else {
                    if (this.f338a[i7].bC == b) {
                        bZVar = this.f338a[i7];
                        break;
                    }
                    i7++;
                }
            }
            bZ bZVar2 = bZVar;
            try {
                if (i4 == ((ea[6] ^ ic) ^ ic)) {
                    aAVar.b(this.K, bZVar2.bH, bZVar2.bB, bZVar2.bF, bZVar2.bD, (ea[1] ^ ic) ^ ic, i2 + c0040bm.f[i6], i3 + c0040bm.g[i6], (ea[1] ^ ic) ^ ic);
                } else if (i4 == 0) {
                    aAVar.b(this.K, bZVar2.bH, bZVar2.bB, bZVar2.bF, bZVar2.bD, (ea[1] ^ ic) ^ ic, i2 + c0040bm.f[i6], (i3 + c0040bm.g[i6]) - ((i5 >= ((ea[7] ^ ic) ^ ic) || i5 <= 0) ? (ea[1] ^ ic) ^ ic : C0073cs.cF), (ea[1] ^ ic) ^ ic);
                } else if (i4 == ((ea[4] ^ ic) ^ ic)) {
                    aAVar.b(this.K, bZVar2.bH, bZVar2.bB, bZVar2.bF, bZVar2.bD, (ea[5] ^ ic) ^ ic, i2 - c0040bm.f[i6], (i3 + c0040bm.g[i6]) - ((i5 >= ((ea[7] ^ ic) ^ ic) || i5 <= 0) ? (ea[1] ^ ic) ^ ic : C0073cs.cF), C0033bf.bH);
                } else if (i4 == ((ea[5] ^ ic) ^ ic)) {
                    aAVar.b(this.K, bZVar2.bH, bZVar2.bB, bZVar2.bF, bZVar2.bD, (ea[8] ^ ic) ^ ic, i2 - c0040bm.f[i6], (i3 + c0040bm.g[i6]) - ((i5 >= ((ea[7] ^ ic) ^ ic) || i5 <= 0) ? (ea[1] ^ ic) ^ ic : C0073cs.cF), C0033bf.cu);
                }
            } catch (Exception e) {
            }
        }
    }
}
