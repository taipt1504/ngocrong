package emu;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/ci.class */
public final class ci {
    public /* synthetic */ byte[] a;
    public /* synthetic */ int b;

    public final ci b(int lllllIlIlllII, int lllllIlIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i2 = this.b;
        if (i2 + (((cK968.K[11] + 249) ^ 885) - 790947332) > this.a.length) {
            d(cK968.K[4] ^ 903688165);
        }
        byte[] bArr = this.a;
        int lllllIlIllIlI = i2 + 1;
        bArr[i2] = (byte) lllllIlIlllII;
        int lllllIlIllIlI2 = lllllIlIllIlI + 1;
        bArr[lllllIlIllIlI] = (byte) (lllllIlIllIll >>> (((cK968.K[4] + 520) ^ 94) - 903688616));
        bArr[lllllIlIllIlI2] = (byte) lllllIlIllIll;
        this.b = lllllIlIllIlI2 + 1;
        return this;
    }

    public final ci a(int llllllIIIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lllllIllllllI = this.b;
        if (lllllIllllllI + (((cK968.K[11] + 249) ^ 885) - 790947334) > this.a.length) {
            d(cK968.K[4] ^ 903688167);
        }
        this.a[lllllIllllllI] = (byte) llllllIIIIIlI;
        this.b = lllllIllllllI + 1;
        return this;
    }

    public final ci a(byte[] lllllIIIllIII, int lllllIIIlIlll, int lllllIIIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.b + lllllIIIlIllI > this.a.length) {
            d(lllllIIIlIllI);
        }
        if (lllllIIIllIII != null) {
            System.arraycopy(lllllIIIllIII, lllllIIIlIlll, this.a, this.b, lllllIIIlIllI);
        }
        this.b += lllllIIIlIllI;
        return this;
    }

    public final ci a(int lllllIlllIlll, int lllllIlllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i2 = this.b;
        if (i2 + (((cK968.K[11] + 249) ^ 885) - 790947333) > this.a.length) {
            d(cK968.K[4] ^ 903688164);
        }
        byte[] lllllIlllIlII = this.a;
        int lllllIlllIlIl = i2 + 1;
        lllllIlllIlII[i2] = (byte) lllllIlllIlll;
        lllllIlllIlII[lllllIlllIlIl] = (byte) lllllIlllIllI;
        this.b = lllllIlllIlIl + 1;
        return this;
    }

    public final ci c(int lllllIlIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i2 = this.b;
        if (i2 + (((cK968.K[11] + 249) ^ 885) - 790947331) > this.a.length) {
            d(cK968.K[4] ^ 903688162);
        }
        byte[] lllllIlIIllII = this.a;
        int lllllIlIIllIl = i2 + 1;
        lllllIlIIllII[i2] = (byte) (lllllIlIIlllI >>> (((cK968.K[4] + 520) ^ 94) - 903688600));
        int lllllIlIIllIl2 = lllllIlIIllIl + 1;
        lllllIlIIllII[lllllIlIIllIl] = (byte) (lllllIlIIlllI >>> (cK968.K[14] - 586648924));
        int lllllIlIIllIl3 = lllllIlIIllIl2 + 1;
        lllllIlIIllII[lllllIlIIllIl2] = (byte) (lllllIlIIlllI >>> (cK968.K[5] - 1168746783));
        lllllIlIIllII[lllllIlIIllIl3] = (byte) lllllIlIIlllI;
        this.b = lllllIlIIllIl3 + 1;
        return this;
    }

    public void d(int lllllIIIIllII) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lllllIIIIlIll = (((cK968.K[11] + 249) ^ 885) - 790947333) * this.a.length;
        int lllllIIIIllII2 = lllllIIIIllII + this.b;
        if (lllllIIIIlIll > lllllIIIIllII2) {
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                i = lllllIIIIlIll;
                throw null;
            }
        } else {
            i = lllllIIIIllII2;
        }
        i = lllllIIIIlIll;
        byte[] lllllIIIIlIlI = new byte[i];
        System.arraycopy(this.a, cK968.K[4] ^ 903688166, lllllIIIIlIlI, ((cK968.K[4] + 520) ^ 94) - 903688624, this.b);
        this.a = lllllIIIIlIlI;
    }

    public final ci b(int lllllIllIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i2 = this.b;
        if (i2 + (((cK968.K[11] + 249) ^ 885) - 790947333) > this.a.length) {
            d(cK968.K[4] ^ 903688164);
        }
        byte[] lllllIllIIlll = this.a;
        int lllllIllIlIII = i2 + 1;
        lllllIllIIlll[i2] = (byte) (lllllIllIlIIl >>> (((cK968.K[4] + 520) ^ 94) - 903688616));
        lllllIllIIlll[lllllIllIlIII] = (byte) lllllIllIlIIl;
        this.b = lllllIllIlIII + 1;
        return this;
    }

    public final ci a(String lllllIIlIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lllllIIlIlIIl = lllllIIlIlIlI.length();
        if (this.b + (((cK968.K[11] + 249) ^ 885) - 790947333) + lllllIIlIlIIl > this.a.length) {
            d(lllllIIlIlIIl + (cK968.K[4] ^ 903688164));
        }
        int lllllIIlIlIII = this.b;
        byte[] bArr = this.a;
        byte[] lllllIIlIIlll = bArr;
        int lllllIIlIlIII2 = lllllIIlIlIII + 1;
        bArr[lllllIIlIlIII] = (byte) (lllllIIlIlIIl >>> (((cK968.K[4] + 520) ^ 94) - 903688616));
        int lllllIIlIlIII3 = lllllIIlIlIII2 + 1;
        lllllIIlIIlll[lllllIIlIlIII2] = (byte) lllllIIlIlIIl;
        int lllllIIlIllII = cK968.K[14] - 586648940;
        while (lllllIIlIllII < lllllIIlIlIIl) {
            char lllllIIlIllIl = lllllIIlIlIlI.charAt(lllllIIlIllII);
            if (lllllIIlIllIl <= 0 || lllllIIlIllIl > cK968.K[5] - 1168746664) {
                int lllllIIlIllll = lllllIIlIllII;
                int lllllIIlIlllI = lllllIIlIllII;
                while (lllllIIlIlllI < lllllIIlIlIIl) {
                    char lllllIIlIllIl2 = lllllIIlIlIlI.charAt(lllllIIlIlllI);
                    if (lllllIIlIllIl2 > 0 && lllllIIlIllIl2 <= cK968.K[4] - 903688039) {
                        lllllIIlIllll++;
                        int i2 = cK968.K[1];
                        if (((i2 * (i2 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (lllllIIlIllIl2 > (cK968.K[7] ^ 249686658)) {
                        lllllIIlIllll += 3;
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        lllllIIlIllll += 2;
                    }
                    lllllIIlIlllI++;
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                lllllIIlIIlll[this.b] = (byte) (lllllIIlIllll >>> (((cK968.K[12] ^ 401) + 864) ^ 1055414151));
                lllllIIlIIlll[this.b + (((cK968.K[6] + 244) ^ 242) - 368121913)] = (byte) lllllIIlIllll;
                if (this.b + (((cK968.K[6] + 388) ^ 247) - 368122285) + lllllIIlIllll > lllllIIlIIlll.length) {
                    this.b = lllllIIlIlIII3;
                    d(lllllIIlIllll + (-1518186689) + cK968.K[9]);
                    lllllIIlIIlll = this.a;
                }
                int lllllIIlIlllI2 = lllllIIlIllII;
                while (lllllIIlIlllI2 < lllllIIlIlIIl) {
                    char lllllIIlIllIl3 = lllllIIlIlIlI.charAt(lllllIIlIlllI2);
                    if (lllllIIlIllIl3 > 0 && lllllIIlIllIl3 <= (cK968.K[3] ^ 954838590)) {
                        int i5 = lllllIIlIlIII3;
                        lllllIIlIlIII3++;
                        lllllIIlIIlll[i5] = (byte) lllllIIlIllIl3;
                        int i6 = cK968.K[1];
                        if (((i6 * (i6 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (lllllIIlIllIl3 > cK968.K[13] - 570461728) {
                        int i7 = lllllIIlIlIII3;
                        int lllllIIlIlIII4 = lllllIIlIlIII3 + 1;
                        lllllIIlIIlll[i7] = (byte) ((((cK968.K[2] + 714) ^ 165) - 1318589047) | ((lllllIIlIllIl3 >> (cK968.K[12] ^ 1055413682)) & (cK968.K[9] - 1518186676)));
                        int lllllIIlIlIII5 = lllllIIlIlIII4 + 1;
                        lllllIIlIIlll[lllllIIlIlIII4] = (byte) ((((cK968.K[9] ^ 808) + 936) ^ 1518188307) | ((lllllIIlIllIl3 >> (((cK968.K[0] + 194) ^ 441) - 1240755551)) & ((-570463712) + cK968.K[13])));
                        lllllIIlIlIII3 = lllllIIlIlIII5 + 1;
                        lllllIIlIIlll[lllllIIlIlIII5] = (byte) ((cK968.K[6] ^ 368121684) | (lllllIIlIllIl3 & (((cK968.K[15] ^ 262) + 4) ^ 503729672)));
                        int i8 = cK968.K[1];
                        if (((i8 * (i8 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        int i9 = lllllIIlIlIII3;
                        int lllllIIlIlIII6 = lllllIIlIlIII3 + 1;
                        lllllIIlIIlll[i9] = (byte) ((((cK968.K[7] ^ 553) + 602) ^ 249688430) | ((lllllIIlIllIl3 >> (((cK968.K[15] ^ 799) + 720) ^ 503729916)) & (((cK968.K[10] ^ 391) + 502) ^ 221372066)));
                        lllllIIlIlIII3 = lllllIIlIlIII6 + 1;
                        lllllIIlIIlll[lllllIIlIlIII6] = (byte) ((((cK968.K[5] ^ 574) + 734) ^ 1168747895) | (lllllIIlIllIl3 & (cK968.K[7] ^ 249687362)));
                    }
                    lllllIIlIlllI2++;
                    int i10 = cK968.K[1];
                    if (((i10 * (i10 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                int i11 = cK968.K[1];
                if (((i11 * (i11 + 1)) & 1) == 0) {
                    break;
                }
                throw null;
            }
            int i12 = lllllIIlIlIII3;
            lllllIIlIlIII3++;
            lllllIIlIIlll[i12] = (byte) lllllIIlIllIl;
            lllllIIlIllII++;
            int i13 = cK968.K[1];
            if (((i13 * (i13 + 1)) & 1) != 0) {
                throw null;
            }
        }
        this.b = lllllIIlIlIII3;
        return this;
    }

    public ci() {
        this.a = new byte[((cK968.K[11] + 249) ^ 885) - 790947271];
    }

    public ci(int llllllIIIlIIl) {
        this.a = new byte[llllllIIIlIIl];
    }

    public final ci a(long lllllIlIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i2 = this.b;
        if (i2 + (((cK968.K[11] + 249) ^ 885) - 790947327) > this.a.length) {
            d(cK968.K[4] ^ 903688174);
        }
        byte[] bArr = this.a;
        int lllllIIlllllI = (int) (lllllIlIIIIIl >>> (((cK968.K[4] + 520) ^ 94) - 903688592));
        int lllllIlIIIIII = i2 + 1;
        bArr[i2] = (byte) (lllllIIlllllI >>> (cK968.K[14] - 586648916));
        int lllllIlIIIIII2 = lllllIlIIIIII + 1;
        bArr[lllllIlIIIIII] = (byte) (lllllIIlllllI >>> (cK968.K[5] - 1168746775));
        int lllllIlIIIIII3 = lllllIlIIIIII2 + 1;
        bArr[lllllIlIIIIII2] = (byte) (lllllIIlllllI >>> (cK968.K[4] - 903688158));
        int lllllIlIIIIII4 = lllllIlIIIIII3 + 1;
        bArr[lllllIlIIIIII3] = (byte) lllllIIlllllI;
        int lllllIIlllllI2 = (int) lllllIlIIIIIl;
        int lllllIlIIIIII5 = lllllIlIIIIII4 + 1;
        bArr[lllllIlIIIIII4] = (byte) (lllllIIlllllI2 >>> (cK968.K[7] ^ 249687397));
        int lllllIlIIIIII6 = lllllIlIIIIII5 + 1;
        bArr[lllllIlIIIIII5] = (byte) (lllllIIlllllI2 >>> (((cK968.K[12] ^ 401) + 864) ^ 1055414175));
        int lllllIlIIIIII7 = lllllIlIIIIII6 + 1;
        bArr[lllllIlIIIIII6] = (byte) (lllllIIlllllI2 >>> (((cK968.K[6] + 244) ^ 242) - 368121906));
        bArr[lllllIlIIIIII7] = (byte) lllllIIlllllI2;
        this.b = lllllIlIIIIII7 + 1;
        return this;
    }
}
