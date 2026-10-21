package emu;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/ct.class */
public class ct {
    public /* synthetic */ cq f;
    public /* synthetic */ int e;
    public /* synthetic */ cn h;
    public /* synthetic */ ct g;
    public /* synthetic */ ct i;
    public /* synthetic */ int b;
    public /* synthetic */ int j;
    public /* synthetic */ int[] k;
    public /* synthetic */ int d;
    public /* synthetic */ int c;
    public /* synthetic */ int a;
    private static short[] fD = new short[1];

    public final void a(ct lIlIllllllIlIII, long lIlIllllllIIlll, int lIlIllllllIIllI) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlIllllllIlIII != null) {
            if ((this.a & (((cK968.K[11] + 249) ^ 885) - 790946311)) != 0) {
                return;
            }
            this.a |= cK968.K[4] ^ 903687142;
            if ((this.a & (((cK968.K[4] + 520) ^ 94) - 903688368)) != 0) {
                int lIlIllllllIllII = cK968.K[14] - 586648940;
                while (true) {
                    if (lIlIllllllIllII >= this.k.length) {
                        i = cK968.K[5] - 1168746791;
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) == 0) {
                            break;
                        } else {
                            throw null;
                        }
                    }
                    if ((this.k[lIlIllllllIllII] & lIlIllllllIlIII.k[lIlIllllllIllII]) != 0) {
                        i = cK968.K[4] - 903688165;
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) == 0) {
                            break;
                        } else {
                            throw null;
                        }
                    }
                    lIlIllllllIllII++;
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                if (i == 0) {
                    cn cnVar = new cn();
                    cnVar.a = this.d;
                    cnVar.b = lIlIllllllIlIII.h.b;
                    cnVar.c = this.h;
                    this.h = cnVar;
                }
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        } else {
            if ((this.a & (cK968.K[7] ^ 249686397)) != 0 && (this.k[(int) (lIlIllllllIIlll >>> (((cK968.K[12] ^ 401) + 864) ^ 1055414191))] & ((int) lIlIllllllIIlll)) != 0) {
                return;
            }
            if ((this.a & (((cK968.K[6] + 244) ^ 242) - 368120890)) == 0) {
                this.a |= ((cK968.K[6] + 388) ^ 247) - 368121263;
                this.k = new int[((lIlIllllllIIllI - ((-1518186690) + cK968.K[9])) / (cK968.K[3] ^ 954838625)) + (cK968.K[13] - 570463774)];
            }
            int[] iArr = this.k;
            int i7 = (int) (lIlIllllllIIlll >>> (((cK968.K[2] + 714) ^ 165) - 1318589239));
            iArr[i7] = iArr[i7] | ((int) lIlIllllllIIlll);
        }
        cn lIlIllllllIIlIl = this.h;
        while (lIlIllllllIIlIl != null) {
            if ((this.a & (cK968.K[12] ^ 1055413566)) == 0 || lIlIllllllIIlIl != this.h.c) {
                lIlIllllllIIlIl.b.a(lIlIllllllIlIII, lIlIllllllIIlll, lIlIllllllIIllI);
            }
            lIlIllllllIIlIl = lIlIllllllIIlIl.c;
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public String toString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903645469) + System.identityHashCode(this);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final void a(ci lIllIIIIIlIlIII, int lIllIIIIIlIIlll, boolean lIllIIIIIlIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if ((this.a & (((cK968.K[11] + 249) ^ 885) - 790947333)) != 0) {
            if (!lIllIIIIIlIIllI) {
                lIllIIIIIlIlIII.b(this.c - lIllIIIIIlIIlll);
                return;
            }
            lIllIIIIIlIlIII.c(this.c - lIllIIIIIlIIlll);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (lIllIIIIIlIIllI) {
            a((cK968.K[4] ^ (-903688167)) - lIllIIIIIlIIlll, lIllIIIIIlIlIII.b);
            lIllIIIIIlIlIII.c(((cK968.K[4] + 520) ^ 94) - 903688625);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        a(lIllIIIIIlIIlll, lIllIIIIIlIlIII.b);
        lIllIIIIIlIlIII.b(cK968.K[14] - 586648941);
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public final ct a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.f != null) {
            return this.f.b;
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return this;
    }

    public void a(int lIllIIIIIIllIll, int lIllIIIIIIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.k == null) {
            this.k = new int[((cK968.K[11] + 249) ^ 885) - 790947329];
        }
        if (this.j >= this.k.length) {
            int[] iArr = new int[this.k.length + (cK968.K[4] ^ 903688160)];
            System.arraycopy(this.k, ((cK968.K[4] + 520) ^ 94) - 903688624, iArr, cK968.K[14] - 586648940, this.k.length);
            this.k = iArr;
        }
        int[] iArr2 = this.k;
        int i2 = this.j;
        this.j = i2 + (cK968.K[5] - 1168746790);
        iArr2[i2] = lIllIIIIIIllIll;
        int[] iArr3 = this.k;
        int i3 = this.j;
        this.j = i3 + (cK968.K[4] - 903688165);
        iArr3[i3] = lIllIIIIIIllIlI;
    }

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(int lIllIIIIIIIlIIl, byte[] lIllIIIIIIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i2 = ((cK968.K[11] + 249) ^ 885) - 790947335;
        this.a |= cK968.K[4] ^ 903688164;
        this.c = lIllIIIIIIIlIIl;
        int lIllIIIIIIIIllI = ((cK968.K[4] + 520) ^ 94) - 903688624;
        while (lIllIIIIIIIIllI < this.j) {
            int i3 = lIllIIIIIIIIllI;
            int lIllIIIIIIIIllI2 = lIllIIIIIIIIllI + 1;
            int lIllIIIIIIIllII = this.k[i3];
            lIllIIIIIIIIllI = lIllIIIIIIIIllI2 + 1;
            int i4 = this.k[lIllIIIIIIIIllI2];
            if (lIllIIIIIIIllII >= 0) {
                int lIllIIIIIIIllII2 = lIllIIIIIIIlIIl - lIllIIIIIIIllII;
                if (lIllIIIIIIIllII2 < cK968.K[14] - 586681708 || lIllIIIIIIIllII2 > cK968.K[5] - 1168714024) {
                    int lIllIIIIIIIllIl = lIllIIIIIIIlIII[i4 - (cK968.K[4] - 903688165)] & (cK968.K[7] ^ 249687426);
                    if (lIllIIIIIIIllIl <= (((cK968.K[12] ^ 401) + 864) ^ 1055414055)) {
                        lIllIIIIIIIlIII[i4 - (((cK968.K[6] + 244) ^ 242) - 368121913)] = (byte) (lIllIIIIIIIllIl + (((cK968.K[6] + 388) ^ 247) - 368122238));
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        lIllIIIIIIIlIII[i4 - ((-1518186690) + cK968.K[9])] = (byte) (lIllIIIIIIIllIl + (cK968.K[3] ^ 954838613));
                    }
                    i2 = cK968.K[13] - 570463774;
                }
                lIllIIIIIIIlIII[i4] = (byte) (lIllIIIIIIIllII2 >>> (((cK968.K[2] + 714) ^ 165) - 1318589263));
                lIllIIIIIIIlIII[i4 + 1] = (byte) lIllIIIIIIIllII2;
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                int lIllIIIIIIIllII3 = lIllIIIIIIIlIIl + lIllIIIIIIIllII + (cK968.K[12] ^ 1055413695);
                int lIllIIIIIIIlIll = i4 + 1;
                lIllIIIIIIIlIII[i4] = (byte) (lIllIIIIIIIllII3 >>> (cK968.K[9] - 1518186667));
                int lIllIIIIIIIlIll2 = lIllIIIIIIIlIll + 1;
                lIllIIIIIIIlIII[lIllIIIIIIIlIll] = (byte) (lIllIIIIIIIllII3 >>> (((cK968.K[9] ^ 808) + 936) ^ 1518188419));
                lIllIIIIIIIlIII[lIllIIIIIIIlIll2] = (byte) (lIllIIIIIIIllII3 >>> (((cK968.K[0] + 194) ^ 441) - 1240755549));
                lIllIIIIIIIlIII[lIllIIIIIIIlIll2 + 1] = (byte) lIllIIIIIIIllII3;
            }
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return i2;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 11814;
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
