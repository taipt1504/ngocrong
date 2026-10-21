package emu;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cy.class */
public final class cy {
    public final /* synthetic */ char[] k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ int a;
    public static /* synthetic */ cy b = new cy(0);
    public static /* synthetic */ cy c = new cy(1);
    public static /* synthetic */ cy d = new cy(2);
    public static /* synthetic */ cy e = new cy(3);
    public static /* synthetic */ cy f = new cy(4);
    public static /* synthetic */ cy g = new cy(5);
    public static /* synthetic */ cy h = new cy(6);
    public static /* synthetic */ cy i = new cy(7);
    public static /* synthetic */ cy j = new cy(8);

    public cy(int lllIIIIlllllIII) {
        this(lllIIIIlllllIII, (char[]) null, ((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688167);
    }

    public static cy a(char[] lllIIIIllIIIlll, int lllIIIIllIIIllI) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        switch (lllIIIIllIIIlll[lllIIIIllIIIllI]) {
            case 'B':
                return e;
            case 'C':
                return d;
            case 'D':
                return j;
            case 'E':
            case 'G':
            case 'H':
            case 'K':
            case 'L':
            case 'M':
            case 'N':
            case 'O':
            case 'P':
            case 'Q':
            case 'R':
            case 'T':
            case 'U':
            case 'W':
            case 'X':
            case 'Y':
            default:
                int lllIIIIllIIlIII = ((cK968.K[11] + 249) ^ 885) - 790947334;
                while (lllIIIIllIIIlll[lllIIIIllIIIllI + lllIIIIllIIlIII] != (cK968.K[4] ^ 903688157)) {
                    lllIIIIllIIlIII++;
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                return new cy(((cK968.K[4] + 520) ^ 94) - 903688614, lllIIIIllIIIlll, lllIIIIllIIIllI + (cK968.K[14] - 586648939), lllIIIIllIIlIII - (cK968.K[5] - 1168746790));
            case 'F':
                return h;
            case 'I':
                return g;
            case 'J':
                return i;
            case 'S':
                return f;
            case 'V':
                return b;
            case 'Z':
                return c;
            case '[':
                int lllIIIIllIIIlIl = cK968.K[4] - 903688165;
                while (lllIIIIllIIIlll[lllIIIIllIIIllI + lllIIIIllIIIlIl] == (cK968.K[7] ^ 249687334)) {
                    lllIIIIllIIIlIl++;
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                if (lllIIIIllIIIlll[lllIIIIllIIIllI + lllIIIIllIIIlIl] == (((cK968.K[12] ^ 401) + 864) ^ 1055414211)) {
                    lllIIIIllIIIlIl++;
                    while (lllIIIIllIIIlll[lllIIIIllIIIllI + lllIIIIllIIIlIl] != ((cK968.K[6] + 244) ^ 242) - 368121855) {
                        lllIIIIllIIIlIl++;
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
                return new cy(((cK968.K[6] + 388) ^ 247) - 368122278, lllIIIIllIIIlll, lllIIIIllIIIllI, lllIIIIllIIIlIl + (-1518186690) + cK968.K[9]);
        }
    }

    public static cy[] c(String lllIIIIllIlIlIl) {
        int i2;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        char[] lllIIIIllIlIlII = lllIIIIllIlIlIl.toCharArray();
        int lllIIIIllIlIIll = ((cK968.K[11] + 249) ^ 885) - 790947334;
        int lllIIIIllIlIIlI = cK968.K[4] ^ 903688166;
        while (true) {
            int i4 = lllIIIIllIlIIll;
            lllIIIIllIlIIll++;
            char c2 = lllIIIIllIlIlII[i4];
            if (c2 == ((cK968.K[4] + 520) ^ 94) - 903688583) {
                cy[] cyVarArr = new cy[lllIIIIllIlIIlI];
                int lllIIIIllIlIIll2 = cK968.K[7] ^ 249687420;
                int lllIIIIllIlIIlI2 = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
                while (lllIIIIllIlIlII[lllIIIIllIlIIll2] != ((cK968.K[6] + 244) ^ 242) - 368121873) {
                    cyVarArr[lllIIIIllIlIIlI2] = a(lllIIIIllIlIlII, lllIIIIllIlIIll2);
                    int i5 = lllIIIIllIlIIll2;
                    int i6 = cyVarArr[lllIIIIllIlIIlI2].m;
                    if (cyVarArr[lllIIIIllIlIIlI2].a == ((cK968.K[6] + 388) ^ 247) - 368122277) {
                        i2 = (-1518186689) + cK968.K[9];
                        int i7 = cK968.K[1];
                        if (((i7 * (i7 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        i2 = cK968.K[3] ^ 954838593;
                    }
                    lllIIIIllIlIIll2 = i5 + i6 + i2;
                    lllIIIIllIlIIlI2++;
                    int i8 = cK968.K[1];
                    if (((i8 * (i8 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                return cyVarArr;
            }
            if (c2 == cK968.K[14] - 586648864) {
                while (true) {
                    int i9 = lllIIIIllIlIIll;
                    lllIIIIllIlIIll++;
                    if (lllIIIIllIlIlII[i9] == cK968.K[5] - 1168746732) {
                        lllIIIIllIlIIlI++;
                        int i10 = cK968.K[1];
                        if (((i10 * (i10 + 1)) & 1) == 0) {
                            break;
                        }
                        throw null;
                    }
                    int i11 = cK968.K[1];
                    if (((i11 * (i11 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            } else if (c2 != cK968.K[4] - 903688075) {
                lllIIIIllIlIIlI++;
                int i12 = cK968.K[1];
                if (((i12 * (i12 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                continue;
            }
        }
    }

    public static cy b(String lllIIIIlllIIIIl) {
        int i2;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        char[] lllIIIIlllIIIII = lllIIIIlllIIIIl.toCharArray();
        if (lllIIIIlllIIIII[((cK968.K[11] + 249) ^ 885) - 790947335] == (cK968.K[4] ^ 903688125)) {
            i2 = ((cK968.K[4] + 520) ^ 94) - 903688615;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i2 = cK968.K[14] - 586648930;
        }
        return new cy(i2, lllIIIIlllIIIII, cK968.K[5] - 1168746791, lllIIIIlllIIIII.length);
    }

    public final int hashCode() {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lllIIIIlIIllIIl = (((cK968.K[11] + 249) ^ 885) - 790947322) * this.a;
        if (this.a == (cK968.K[4] ^ 903688172) || this.a == ((cK968.K[4] + 520) ^ 94) - 903688615) {
            int i3 = this.l;
            int lllIIIIlIIllIll = i3;
            int i4 = i3 + this.m;
            while (lllIIIIlIIllIll < i4) {
                lllIIIIlIIllIIl = (cK968.K[14] - 586648923) * (lllIIIIlIIllIIl + this.k[lllIIIIlIIllIll]);
                lllIIIIlIIllIll++;
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        return lllIIIIlIIllIIl;
    }

    public final String a() {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return new String(this.k, this.l, this.m);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final String b() {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        a(stringBuffer);
        return stringBuffer.toString();
    }

    public cy(int lllIIIIlllIllll, char[] lllIIIIlllIlllI, int lllIIIIlllIllIl, int lllIIIIlllIllII) {
        this.a = lllIIIIlllIllll;
        this.k = lllIIIIlllIlllI;
        this.l = lllIIIIlllIllIl;
        this.m = lllIIIIlllIllII;
    }

    public static cy a(String lllIIIIlllIIlIl) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return a(lllIIIIlllIIlIl.toCharArray(), ((cK968.K[11] + 249) ^ 885) - 790947335);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final String toString() {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return b();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v47, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v55, types: [boolean, int] */
    public final boolean equals(Object lllIIIIlIlIIlll) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this == lllIIIIlIlIIlll) {
            return ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        if (!(lllIIIIlIlIIlll instanceof cy)) {
            return cK968.K[4] ^ 903688166;
        }
        cy cyVar = (cy) lllIIIIlIlIIlll;
        if (this.a != cyVar.a) {
            return ((cK968.K[4] + 520) ^ 94) - 903688624;
        }
        if (this.a == cK968.K[14] - 586648930 || this.a == cK968.K[5] - 1168746782) {
            if (this.m != cyVar.m) {
                return cK968.K[4] - 903688166;
            }
            int lllIIIIlIlIlIll = this.l;
            int lllIIIIlIlIlIlI = cyVar.l;
            int lllIIIIlIlIllII = lllIIIIlIlIlIll + this.m;
            while (lllIIIIlIlIlIll < lllIIIIlIlIllII) {
                if (this.k[lllIIIIlIlIlIll] != cyVar.k[lllIIIIlIlIlIlI]) {
                    return cK968.K[7] ^ 249687421;
                }
                lllIIIIlIlIlIll++;
                lllIIIIlIlIlIlI++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        return ((cK968.K[12] ^ 401) + 864) ^ 1055414158;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v19, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v30, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v33, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v36, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v41, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v49, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [char, int] */
    public void a(StringBuffer stringBuffer) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        switch (this.a) {
            case 0:
                stringBuffer.append((char) (((cK968.K[11] + 249) ^ 885) - 790947249));
                return;
            case 1:
                stringBuffer.append((cK968.K[4] ^ 903688124) == true ? (char) 1 : (char) 0);
                return;
            case 2:
                stringBuffer.append((char) (((cK968.K[4] + 520) ^ 94) - 903688557));
                return;
            case 3:
                stringBuffer.append((char) (cK968.K[14] - 586648874));
                return;
            case 4:
                stringBuffer.append((char) (cK968.K[5] - 1168746708));
                return;
            case 5:
                stringBuffer.append((char) (cK968.K[4] - 903688093));
                return;
            case 6:
                stringBuffer.append((cK968.K[7] ^ 249687355) == true ? (char) 1 : (char) 0);
                return;
            case 7:
                stringBuffer.append((((cK968.K[12] ^ 401) + 864) ^ 1055414213) == true ? (char) 1 : (char) 0);
                return;
            case 8:
                stringBuffer.append((char) (((cK968.K[6] + 244) ^ 242) - 368121846));
                return;
            case 9:
                stringBuffer.append(this.k, this.l, this.m);
                return;
            default:
                stringBuffer.append((char) (((cK968.K[6] + 388) ^ 247) - 368122211));
                stringBuffer.append(this.k, this.l, this.m);
                stringBuffer.append((char) ((-1518186632) + cK968.K[9]));
                return;
        }
    }
}
