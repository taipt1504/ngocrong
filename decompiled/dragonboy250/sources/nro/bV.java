package nro;

import java.io.IOException;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bV.class */
public final class bV implements Runnable {

    /* JADX INFO: renamed from: do, reason: not valid java name */
    private static int[] f185do;
    public C0015ao c;
    public static final int ga;

    @Override // java.lang.Runnable
    public final void run() {
        cN cNVar;
        while (this.c.i()) {
            try {
                byte bA = this.c.f163a.readByte();
                if (this.c.bf) {
                    bA = C0015ao.a(this.c, bA);
                }
                if (bA == ((f185do[0] ^ ga) ^ ga) || bA == ((f185do[1] ^ ga) ^ ga) || bA == ((f185do[2] ^ ga) ^ ga) || bA == ((f185do[3] ^ ga) ^ ga) || bA == ((f185do[4] ^ ga) ^ ga) || bA == ((f185do[5] ^ ga) ^ ga) || bA == ((f185do[6] ^ ga) ^ ga) || bA == ((f185do[7] ^ ga) ^ ga)) {
                    int iA = ((((C0015ao.a(this.c, this.c.f163a.readByte()) + ((f185do[15] ^ ga) ^ ga)) << ((f185do[9] ^ ga) ^ ga)) + (C0015ao.a(this.c, this.c.f163a.readByte()) + ((f185do[15] ^ ga) ^ ga))) << ((f185do[9] ^ ga) ^ ga)) + C0015ao.a(this.c, this.c.f163a.readByte()) + ((f185do[15] ^ ga) ^ ga);
                    byte[] bArr = new byte[iA];
                    int i = (f185do[10] ^ ga) ^ ga;
                    int i2 = (f185do[10] ^ ga) ^ ga;
                    while (i != ((f185do[11] ^ ga) ^ ga) && i2 < iA) {
                        int i3 = this.c.f163a.read(bArr, i2, iA - i2);
                        i = i3;
                        if (i3 > 0) {
                            i2 += i;
                            this.c.bu += i2 + ((f185do[12] ^ ga) ^ ga);
                            int i4 = C0015ao.a().bu + C0015ao.a().cJ;
                            this.c.f167ae = new StringBuffer().append(i4 / ((f185do[13] ^ ga) ^ ga)).append(Y.b("F")).append((i4 % ((f185do[13] ^ ga) ^ ga)) / ((f185do[14] ^ ga) ^ ga)).append(Y.b("#\u0017")).toString();
                        }
                    }
                    if (this.c.bf) {
                        for (int i5 = (f185do[10] ^ ga) ^ ga; i5 < bArr.length; i5++) {
                            bArr[i5] = C0015ao.a(this.c, bArr[i5]);
                        }
                    }
                    cNVar = new cN(bA, bArr);
                } else {
                    int iA2 = this.c.bf ? ((C0015ao.a(this.c, this.c.f163a.readByte()) & ((f185do[8] ^ ga) ^ ga)) << ((f185do[9] ^ ga) ^ ga)) | (C0015ao.a(this.c, this.c.f163a.readByte()) & ((f185do[8] ^ ga) ^ ga)) : this.c.f163a.readUnsignedShort();
                    byte[] bArr2 = new byte[iA2];
                    int i6 = (f185do[10] ^ ga) ^ ga;
                    int i7 = (f185do[10] ^ ga) ^ ga;
                    while (i6 != ((f185do[11] ^ ga) ^ ga) && i7 < iA2) {
                        int i8 = this.c.f163a.read(bArr2, i7, iA2 - i7);
                        i6 = i8;
                        if (i8 > 0) {
                            i7 += i6;
                            this.c.bu += i7 + ((f185do[12] ^ ga) ^ ga);
                            int i9 = C0015ao.a().bu + C0015ao.a().cJ;
                            this.c.f167ae = new StringBuffer().append(i9 / ((f185do[13] ^ ga) ^ ga)).append(Y.b("F")).append((i9 % ((f185do[13] ^ ga) ^ ga)) / ((f185do[14] ^ ga) ^ ga)).append(Y.b("#\u0017")).toString();
                        }
                    }
                    if (this.c.bf) {
                        for (int i10 = (f185do[10] ^ ga) ^ ga; i10 < bArr2.length; i10++) {
                            bArr2[i10] = C0015ao.a(this.c, bArr2[i10]);
                        }
                    }
                    cNVar = new cN(bA, bArr2);
                }
                cN cNVar2 = cNVar;
                if (cNVar == null) {
                    break;
                }
                try {
                    if (cNVar2.L == ((f185do[16] ^ ga) ^ ga)) {
                        b(cNVar2);
                    } else {
                        this.c.f165a.b(cNVar2);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Exception e2) {
            }
        }
        if (this.c.bt) {
            if (this.c.f165a != null) {
                if (System.currentTimeMillis() - this.c.ae > 500) {
                    this.c.f165a.d(this.c.bk);
                } else {
                    this.c.f165a.b(this.c.bk);
                }
            }
            if (C0015ao.m87a(this.c) != null) {
                C0015ao.m88a(this.c);
            }
        }
    }

    public bV(C0015ao c0015ao) {
        this.c = c0015ao;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(cN cNVar) throws IOException {
        int i = cNVar.b().readByte();
        this.c.h = new byte[i];
        for (int i2 = (f185do[10] ^ ga) ^ ga; i2 < i; i2++) {
            this.c.h[i2] = cNVar.b().readByte();
        }
        for (int i3 = (f185do[10] ^ ga) ^ ga; i3 < this.c.h.length - ((f185do[17] ^ ga) ^ ga); i3++) {
            byte[] bArr = this.c.h;
            int i4 = i3 + ((f185do[17] ^ ga) ^ ga);
            bArr[i4] = (byte) (bArr[i4] ^ this.c.h[i3]);
        }
        this.c.bf = (f185do[17] ^ ga) ^ ga;
        hero69.N = cNVar.b().readUTF();
        hero69.bF = cNVar.b().readInt();
        hero69.bo = cNVar.b().readByte() != 0 ? (f185do[17] ^ ga) ^ ga : (f185do[10] ^ ga) ^ ga;
        System.out.println(new StringBuffer().append(Y.b("UHSZVE\u0015\n\u001c>\u000b\u001eH")).append(this.c.bf).append(Y.b("H\u0016\u0001G\u0006\u0000\u0011\u001bHGN\u000e\u001bE")).append(hero69.bo).toString());
        if (this.c.bk && hero69.bo) {
            C0073cs.bZ();
        }
    }

    static {
        gd();
        ga = f185do[18];
    }

    private static void gd() {
        f185do = new int[19];
        f185do[0] = -((111 ^ 66) ^ (46 ^ 35));
        f185do[1] = -(255 ^ 189);
        f185do[2] = 37 ^ 46;
        f185do[3] = -((((98 + 28) - 58) + 166) ^ (((22 + 20) - (-51)) + 76));
        f185do[4] = -((((97 + 72) - 76) + 158) ^ (((133 + 84) - 71) + 31));
        f185do[5] = -(77 ^ 26);
        f185do[6] = (56 ^ 29) ^ (9 ^ 110);
        f185do[7] = 50 ^ 62;
        f185do[8] = ((125 + 89) - 142) + 183;
        f185do[9] = " ".length() ^ (20 ^ 29);
        f185do[10] = ((207 ^ 140) ^ (194 ^ 156)) & (((((15 + 47) - (-1)) + 105) ^ (((39 + 0) - (-83)) + 59)) ^ (-" ".length()));
        f185do[11] = -" ".length();
        f185do[12] = (((49 + 100) - 48) + 78) ^ (((172 + 149) - 227) + 88);
        f185do[13] = (-((-1369) & 28539)) & (-4305) & 32498;
        f185do[14] = 74 ^ 44;
        f185do[15] = ((37 + 114) - 121) + 98;
        f185do[16] = -(90 ^ 65);
        f185do[17] = " ".length();
        f185do[18] = (-((-22730) & 24575)) & (-16451) & 574943223;
    }
}
