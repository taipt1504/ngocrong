package emu;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/LZWEncoder.class */
public class LZWEncoder {
    public /* synthetic */ int g;
    public /* synthetic */ int b;
    public /* synthetic */ byte[] w;
    public /* synthetic */ int p;
    public /* synthetic */ int q;
    public /* synthetic */ int a;
    public /* synthetic */ int f;
    public /* synthetic */ int r;
    public /* synthetic */ int d;
    public /* synthetic */ int i;
    public /* synthetic */ int e;
    public /* synthetic */ int[] u;
    public /* synthetic */ byte[] c;
    public /* synthetic */ int v;
    public /* synthetic */ int h = ((cK968.K[11] + 249) ^ 885) - 790947323;
    public /* synthetic */ int j = cK968.K[4] ^ 903692262;
    public /* synthetic */ int[] k = new int[((cK968.K[4] + 520) ^ 94) - 903683621];
    public /* synthetic */ int[] l = new int[cK968.K[14] - 586643937];
    public /* synthetic */ int m = cK968.K[5] - 1168741788;
    public /* synthetic */ int n = cK968.K[4] - 903688166;
    public /* synthetic */ boolean o = cK968.K[7] ^ 249687421;
    public /* synthetic */ int s = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
    public /* synthetic */ int t = ((cK968.K[6] + 244) ^ 242) - 368121914;

    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    public void a(int llIIlIIllIIlIII, OutputStream llIIlIIllIIIlll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.p = llIIlIIllIIlIII;
        this.o = ((cK968.K[11] + 249) ^ 885) - 790947335;
        this.g = this.p;
        this.i = ((cK968.K[4] ^ 903688167) << this.g) - (((cK968.K[4] + 520) ^ 94) - 903688623);
        this.q = (cK968.K[14] - 586648939) << (llIIlIIllIIlIII - (cK968.K[5] - 1168746790));
        this.r = this.q + (cK968.K[4] - 903688165);
        this.n = this.q + (cK968.K[7] ^ 249687423);
        this.v = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
        int llIIlIIllIIIlIl = a();
        int llIIlIIllIIIlII = ((cK968.K[6] + 244) ^ 242) - 368121914;
        int llIIlIIllIIlIII2 = this.m;
        while (llIIlIIllIIlIII2 < ((cK968.K[6] + 388) ^ 247) - 368056751) {
            llIIlIIllIIIlII++;
            llIIlIIllIIlIII2 <<= (-1518186690) + cK968.K[9];
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int llIIlIIllIIIlII2 = (cK968.K[3] ^ 954838601) - llIIlIIllIIIlII;
        int i3 = this.m;
        a(i3);
        b(this.q, llIIlIIllIIIlll);
        while (true) {
            int iA = a();
            if (iA == cK968.K[13] - 570463776) {
                b(llIIlIIllIIIlIl, llIIlIIllIIIlll);
                b(this.r, llIIlIIllIIIlll);
                return;
            }
            int i4 = (iA << this.h) + llIIlIIllIIIlIl;
            int llIIlIIllIIIllI = (iA << llIIlIIllIIIlII2) ^ llIIlIIllIIIlIl;
            if (this.k[llIIlIIllIIIllI] == i4) {
                llIIlIIllIIIlIl = this.l[llIIlIIllIIIllI];
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                if (this.k[llIIlIIllIIIllI] >= 0) {
                    int llIIlIIllIIlIll = i3 - llIIlIIllIIIllI;
                    if (llIIlIIllIIIllI == 0) {
                        llIIlIIllIIlIll = ((cK968.K[2] + 714) ^ 165) - 1318589270;
                    }
                    while (true) {
                        int i6 = llIIlIIllIIIllI - llIIlIIllIIlIll;
                        llIIlIIllIIIllI = i6;
                        if (i6 < 0) {
                            llIIlIIllIIIllI += i3;
                        }
                        if (this.k[llIIlIIllIIIllI] == i4) {
                            llIIlIIllIIIlIl = this.l[llIIlIIllIIIllI];
                            int i7 = cK968.K[1];
                            if (((i7 * (i7 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else if (this.k[llIIlIIllIIIllI] < 0) {
                        }
                    }
                }
                b(llIIlIIllIIIlIl, llIIlIIllIIIlll);
                llIIlIIllIIIlIl = iA;
                if (this.n < this.j) {
                    int i8 = this.n;
                    this.n = i8 + (cK968.K[12] ^ 1055413695);
                    this.l[llIIlIIllIIIllI] = i8;
                    this.k[llIIlIIllIIIllI] = i4;
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    a(llIIlIIllIIIlll);
                    int i10 = cK968.K[1];
                    if (((i10 * (i10 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(OutputStream llIIlIIlllIIIII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        a(this.m);
        this.n = this.q + (((cK968.K[11] + 249) ^ 885) - 790947333);
        this.o = cK968.K[4] ^ 903688167;
        b(this.q, llIIlIIlllIIIII);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LZWEncoder(int llIIlIIllllIlIl, int llIIlIIlllIllll, byte[] llIIlIIllllIIll, int llIIlIIlllIllIl) {
        int[] iArr = new int[((cK968.K[6] + 388) ^ 247) - 368122270];
        iArr[(-1518186691) + cK968.K[9]] = cK968.K[3] ^ 954838593;
        iArr[cK968.K[13] - 570463774] = ((cK968.K[2] + 714) ^ 165) - 1318589270;
        iArr[cK968.K[12] ^ 1055413692] = cK968.K[9] - 1518186688;
        iArr[((cK968.K[9] ^ 808) + 936) ^ 1518188432] = ((cK968.K[0] + 194) ^ 441) - 1240755550;
        iArr[(-570463771) + cK968.K[13]] = cK968.K[6] ^ 368121819;
        iArr[((cK968.K[15] ^ 262) + 4) ^ 503729714] = ((cK968.K[7] ^ 553) + 602) ^ 249688497;
        iArr[((cK968.K[15] ^ 799) + 720) ^ 503729916] = ((cK968.K[10] ^ 391) + 502) ^ 221372034;
        iArr[((cK968.K[5] ^ 574) + 734) ^ 1168748016] = cK968.K[7] ^ 249687298;
        iArr[((cK968.K[7] + 201) ^ 595) - 249687053] = cK968.K[13] - 570463520;
        iArr[((cK968.K[2] + 110) ^ 745) - 1318589302] = ((cK968.K[7] ^ 748) + 697) ^ 249689013;
        iArr[cK968.K[3] ^ 954838603] = ((cK968.K[2] + 230) ^ 977) - 1318587872;
        iArr[((cK968.K[7] + 871) ^ 141) - 249688158] = ((cK968.K[10] ^ 984) + 912) ^ 221373911;
        iArr[(-1168746779) + cK968.K[5]] = cK968.K[9] - 1518182596;
        iArr[((cK968.K[5] ^ 598) + 452) ^ 1168747832] = cK968.K[12] ^ 1055410753;
        iArr[cK968.K[9] ^ 1518186701] = ((cK968.K[5] ^ 247) + 229) ^ 1168741706;
        iArr[((cK968.K[14] + 653) ^ 333) - 586649253] = ((cK968.K[12] + 434) ^ 403) - 1055381220;
        iArr[cK968.K[7] - 249687405] = cK968.K[4] - 903622631;
        this.u = iArr;
        this.w = new byte[((cK968.K[8] + 526) ^ 443) - 406611515];
        this.a = llIIlIIllllIlIl;
        this.b = llIIlIIlllIllll;
        this.c = llIIlIIllllIIll;
        this.d = Math.max(((cK968.K[2] + 374) ^ 28) - 1318589056, llIIlIIlllIllIl);
    }

    public void c(OutputStream llIIlIIlIllIIII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.v > 0) {
            llIIlIIlIllIIII.write(this.v);
            llIIlIIlIllIIII.write(this.w, ((cK968.K[11] + 249) ^ 885) - 790947335, this.v);
            this.v = cK968.K[4] ^ 903688166;
        }
    }

    public void a(byte llIIlIIlllIlIII, OutputStream llIIlIIlllIIlll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        byte[] bArr = this.w;
        int i2 = this.v;
        this.v = i2 + (((cK968.K[11] + 249) ^ 885) - 790947334);
        bArr[i2] = llIIlIIlllIlIII;
        if (this.v >= (cK968.K[4] ^ 903687960)) {
            c(llIIlIIlllIIlll);
        }
    }

    /* JADX WARN: Type inference failed for: r1v46, types: [boolean, int] */
    public void b(int llIIlIIlIlIIIII, OutputStream llIIlIIlIlIIIlI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.s &= this.u[this.t];
        if (this.t > 0) {
            this.s |= llIIlIIlIlIIIII << this.t;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            this.s = llIIlIIlIlIIIII;
        }
        this.t += this.g;
        while (this.t >= ((cK968.K[11] + 249) ^ 885) - 790947327) {
            a((byte) this.s, llIIlIIlIlIIIlI);
            this.s >>= cK968.K[4] ^ 903688174;
            this.t -= ((cK968.K[4] + 520) ^ 94) - 903688616;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (this.n > this.i || this.o) {
            if (this.o) {
                int i4 = this.p;
                this.g = i4;
                this.i = ((cK968.K[14] - 586648939) << i4) - (cK968.K[5] - 1168746790);
                this.o = cK968.K[4] - 903688166;
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                this.g += cK968.K[7] ^ 249687420;
                if (this.g == this.h) {
                    this.i = this.j;
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    this.i = ((((cK968.K[12] ^ 401) + 864) ^ 1055414158) << this.g) - (((cK968.K[6] + 244) ^ 242) - 368121913);
                }
            }
        }
        if (llIIlIIlIlIIIII == this.r) {
            while (this.t > 0) {
                a((byte) this.s, llIIlIIlIlIIIlI);
                this.s >>= ((cK968.K[6] + 388) ^ 247) - 368122279;
                this.t -= (-1518186683) + cK968.K[9];
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            c(llIIlIIlIlIIIlI);
        }
    }

    public void b(OutputStream llIIlIIlIllIllI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        llIIlIIlIllIllI.write(this.d);
        this.e = this.a * this.b;
        this.f = ((cK968.K[11] + 249) ^ 885) - 790947335;
        a(this.d + (cK968.K[4] ^ 903688167), llIIlIIlIllIllI);
        llIIlIIlIllIllI.write(((cK968.K[4] + 520) ^ 94) - 903688624);
    }

    public int a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.e == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947336;
        }
        this.e -= cK968.K[4] ^ 903688167;
        byte[] bArr = this.c;
        int i2 = this.f;
        this.f = i2 + (((cK968.K[4] + 520) ^ 94) - 903688623);
        return bArr[i2] & (cK968.K[14] - 586648685);
    }

    public void a(int llIIlIIllIllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIIlIIllIllIlI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (llIIlIIllIllIlI < llIIlIIllIllIII) {
            this.k[llIIlIIllIllIlI] = cK968.K[4] ^ (-903688167);
            llIIlIIllIllIlI++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }
}
