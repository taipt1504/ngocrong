package emu;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cq.class */
public final class cq {
    public /* synthetic */ int[] c;
    public static final /* synthetic */ int[] a;
    public /* synthetic */ int i;
    public /* synthetic */ int g;
    public /* synthetic */ ct b;
    public /* synthetic */ int[] h;
    public /* synthetic */ int[] d;
    public /* synthetic */ int[] f;
    public /* synthetic */ int[] e;
    private static short[] fD = new short[301];

    public void a(String lllIIIllllIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        char lllIIIllllIIlll = lllIIIllllIlIII.charAt(((cK968.K[11] + 249) ^ 885) - 790947335);
        if (lllIIIllllIIlll == (cK968.K[4] ^ 903688142)) {
            c((cw.a(lllIIIllllIlIII) >> (((cK968.K[4] + 520) ^ 94) - 903688622)) - (cK968.K[14] - 586648939));
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (lllIIIllllIIlll == cK968.K[5] - 1168746717 || lllIIIllllIIlll == cK968.K[4] - 903688098) {
            c(((cK968.K[12] ^ 401) + 864) ^ 1055414157);
            return;
        }
        c(cK968.K[7] ^ 249687420);
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void b(int lllIIlIIIlIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.f == null) {
            this.f = new int[((cK968.K[11] + 249) ^ 885) - 790947325];
        }
        int length = this.f.length;
        if (this.g >= length) {
            int[] iArr = new int[Math.max(this.g + (cK968.K[4] ^ 903688167), (((cK968.K[4] + 520) ^ 94) - 903688622) * length)];
            System.arraycopy(this.f, cK968.K[14] - 586648940, iArr, cK968.K[5] - 1168746791, length);
            this.f = iArr;
        }
        int[] iArr2 = this.f;
        int i2 = this.g;
        this.g = i2 + (cK968.K[4] - 903688165);
        iArr2[i2] = lllIIlIIIlIIIlI;
        int lllIIlIIIlIIIII = this.b.d + this.g;
        if (lllIIlIIIlIIIII > this.b.e) {
            this.b.e = lllIIlIIIlIIIII;
        }
    }

    static {
        mS_i0(fD);
        int[] lllIIIlIlllIIll = new int[202];
        String strMS = mS(0, 202, 42622);
        for (int lllIIIlIlllIlII = 0; lllIIIlIlllIlII < 202; lllIIIlIlllIlII++) {
            lllIIIlIlllIIll[lllIIIlIlllIlII] = strMS.charAt(lllIIIlIlllIlII) - 'E';
        }
        a = lllIIIlIlllIIll;
    }

    public void a(cm lllIIlIIIIlIllI, String lllIIlIIIIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lllIIlIIIIlIlII = b(lllIIlIIIIlIllI, lllIIlIIIIlIlIl);
        if (lllIIlIIIIlIlII != 0) {
            b(lllIIlIIIIlIlII);
            if (lllIIlIIIIlIlII == ((cK968.K[11] + 249) ^ 885) - 774170115 || lllIIlIIIIlIlII == (cK968.K[4] ^ 886910949)) {
                b(((cK968.K[4] + 520) ^ 94) - 886911408);
            }
        }
    }

    public int a(int lllIIlIIIlllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.e == null || lllIIlIIIlllIll >= this.e.length) {
            return (cK968.K[4] ^ 937242598) | lllIIlIIIlllIll;
        }
        int i2 = this.e[lllIIlIIIlllIll];
        int lllIIlIIIllllIl = i2;
        if (i2 == 0) {
            int[] iArr = this.e;
            int i3 = (((cK968.K[11] + 249) ^ 885) - 757392903) | lllIIlIIIlllIll;
            iArr[lllIIlIIIlllIll] = i3;
            lllIIlIIIllllIl = i3;
        }
        return lllIIlIIIllllIl;
    }

    public int a(cm lllIIIlllIlIlII, int lllIIIlllIIllll) {
        int lllIIIlllIlIIlI;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lllIIIlllIIllll == ((cK968.K[11] + 249) ^ 885) - 774170113) {
            lllIIIlllIlIIlI = (cK968.K[4] ^ 883765222) | lllIIIlllIlIlII.d(lllIIIlllIlIlII.f);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            if ((lllIIIlllIIllll & (((cK968.K[4] + 520) ^ 94) - 904737200)) != cK968.K[14] - 561483116) {
                return lllIIIlllIIllll;
            }
            lllIIIlllIlIIlI = (cK968.K[4] - 879570918) | lllIIIlllIlIlII.d(lllIIIlllIlIlII.e[lllIIIlllIIllll & (cK968.K[5] - 1167698216)].e);
        }
        int lllIIIlllIlIllI = cK968.K[7] ^ 249687421;
        while (lllIIIlllIlIllI < this.i) {
            int i3 = this.h[lllIIIlllIlIllI];
            int lllIIIlllIllIIl = i3;
            int lllIIIlllIllIII = i3 & (((cK968.K[12] ^ 401) + 864) ^ (-823634033));
            int lllIIIlllIIlIlI = lllIIIlllIllIIl & (((cK968.K[6] + 244) ^ 242) - 116463674);
            if (lllIIIlllIIlIlI == ((cK968.K[6] + 388) ^ 247) - 334567855) {
                lllIIIlllIllIIl = lllIIIlllIllIII + this.c[lllIIIlllIllIIl & ((-1501409476) + cK968.K[9])];
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lllIIIlllIIlIlI == (cK968.K[3] ^ 1005170241)) {
                lllIIIlllIllIIl = lllIIIlllIllIII + this.d[this.d.length - (lllIIIlllIllIIl & (cK968.K[13] - 553686560))];
            }
            if (lllIIIlllIIllll == lllIIIlllIllIIl) {
                return lllIIIlllIlIIlI;
            }
            lllIIIlllIlIllI++;
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return lllIIIlllIIllll;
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
        if (this.g <= 0) {
            int i2 = cK968.K[4] ^ 920465382;
            ct ctVar = this.b;
            int i3 = ctVar.d - (((cK968.K[4] + 520) ^ 94) - 903688623);
            ctVar.d = i3;
            return i2 | (-i3);
        }
        int[] iArr = this.f;
        int i4 = this.g - (((cK968.K[11] + 249) ^ 885) - 790947334);
        this.g = i4;
        int i5 = iArr[i4];
        int i6 = cK968.K[1];
        if (((i6 * (i6 + 1)) & 1) != 0) {
            throw null;
        }
        return i5;
    }

    public final void a(cm lllIIIlllIIIIII, int lllIIIllIllllll, cy[] lllIIIllIlllllI, int lllIIIllIllllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.c = new int[lllIIIllIllllIl];
        this.d = new int[((cK968.K[11] + 249) ^ 885) - 790947335];
        int lllIIIllIllllII = cK968.K[4] ^ 903688166;
        if ((lllIIIllIllllll & (((cK968.K[4] + 520) ^ 94) - 903688616)) == 0) {
            if ((lllIIIllIllllll & (cK968.K[14] - 586386796)) == 0) {
                lllIIIllIllllII++;
                this.c[cK968.K[5] - 1168746791] = (cK968.K[4] - 879570918) | lllIIIlllIIIIII.d(lllIIIlllIIIIII.f);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                lllIIIllIllllII++;
                this.c[cK968.K[7] ^ 249687421] = ((cK968.K[12] ^ 401) + 864) ^ 1072191369;
            }
        }
        int lllIIIllIlllIIl = ((cK968.K[6] + 244) ^ 242) - 368121914;
        while (lllIIIllIlllIIl < lllIIIllIlllllI.length) {
            int iB = b(lllIIIlllIIIIII, lllIIIllIlllllI[lllIIIllIlllIIl].b());
            int i3 = lllIIIllIllllII;
            lllIIIllIllllII++;
            this.c[i3] = iB;
            if (iB == ((cK968.K[6] + 388) ^ 247) - 351345067 || iB == (-1501409472) + cK968.K[9]) {
                lllIIIllIllllII++;
                this.c[lllIIIllIllllII] = cK968.K[3] ^ 971615809;
            }
            lllIIIllIlllIIl++;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        while (lllIIIllIllllII < lllIIIllIllllIl) {
            int i5 = lllIIIllIllllII;
            lllIIIllIllllII++;
            this.c[i5] = cK968.K[13] - 553686559;
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public void c(int lllIIIlllllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.g < lllIIIlllllIIII) {
            this.b.d -= lllIIIlllllIIII - this.g;
            this.g = ((cK968.K[11] + 249) ^ 885) - 790947335;
        } else {
            this.g -= lllIIIlllllIIII;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public static int b(cm lllIIlIIIIIIIII, String lllIIIlllllllll) {
        int iIndexOf;
        int lllIIlIIIIIIIIl;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lllIIIlllllllll.charAt(((cK968.K[11] + 249) ^ 885) - 790947335) == (cK968.K[4] ^ 903688142)) {
            iIndexOf = lllIIIlllllllll.indexOf(((cK968.K[4] + 520) ^ 94) - 903688583) + (cK968.K[14] - 586648939);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            iIndexOf = cK968.K[5] - 1168746791;
        }
        int lllIIIllllllllI = iIndexOf;
        switch (lllIIIlllllllll.charAt(lllIIIllllllllI)) {
            case 'B':
            case 'C':
            case 'I':
            case 'S':
            case 'Z':
                return cK968.K[4] - 886910949;
            case 'D':
                return cK968.K[7] ^ 266464638;
            case 'E':
            case 'G':
            case 'H':
            case 'K':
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
                int lllIIlIIIIIIIlI = lllIIIllllllllI + (((cK968.K[12] ^ 401) + 864) ^ 1055414158);
                while (lllIIIlllllllll.charAt(lllIIlIIIIIIIlI) == ((cK968.K[6] + 244) ^ 242) - 368121823) {
                    lllIIlIIIIIIIlI++;
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                switch (lllIIIlllllllll.charAt(lllIIlIIIIIIIlI)) {
                    case 'B':
                        lllIIlIIIIIIIIl = ((cK968.K[6] + 388) ^ 247) - 351345061;
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 'C':
                        lllIIlIIIIIIIIl = (-1501409464) + cK968.K[9];
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 'D':
                        lllIIlIIIIIIIIl = cK968.K[3] ^ 971615810;
                        int i6 = cK968.K[1];
                        if (((i6 * (i6 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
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
                    case 'V':
                    case 'W':
                    case 'X':
                    case 'Y':
                    default:
                        lllIIlIIIIIIIIl = (cK968.K[12] ^ 1066948030) | lllIIlIIIIIIIII.d(lllIIIlllllllll.substring(lllIIlIIIIIIIlI + (cK968.K[13] - 570463774), lllIIIlllllllll.length() - (((cK968.K[2] + 714) ^ 165) - 1318589270)));
                        int i7 = cK968.K[1];
                        if (((i7 * (i7 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 'F':
                        lllIIlIIIIIIIIl = cK968.K[9] - 1501409473;
                        int i8 = cK968.K[1];
                        if (((i8 * (i8 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 'I':
                        lllIIlIIIIIIIIl = ((cK968.K[9] ^ 808) + 936) ^ 1534965650;
                        int i9 = cK968.K[1];
                        if (((i9 * (i9 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 'J':
                        lllIIlIIIIIIIIl = ((cK968.K[0] + 194) ^ 441) - 1223978337;
                        int i10 = cK968.K[1];
                        if (((i10 * (i10 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 'S':
                        lllIIlIIIIIIIIl = (-553686547) + cK968.K[13];
                        int i11 = cK968.K[1];
                        if (((i11 * (i11 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 'Z':
                        lllIIlIIIIIIIIl = cK968.K[6] ^ 351344605;
                        break;
                }
                return ((lllIIlIIIIIIIlI - lllIIIllllllllI) << (((cK968.K[15] ^ 262) + 4) ^ 503729707)) | lllIIlIIIIIIIIl;
            case 'F':
                return ((cK968.K[7] ^ 553) + 602) ^ 266465708;
            case 'J':
                return ((cK968.K[15] ^ 799) + 720) ^ 520507134;
            case 'L':
                return (cK968.K[7] ^ 261221757) | lllIIlIIIIIIIII.d(lllIIIlllllllll.substring(lllIIIllllllllI + (((cK968.K[10] ^ 391) + 502) ^ 221372092), lllIIIlllllllll.length() - (((cK968.K[5] ^ 574) + 734) ^ 1168748022)));
            case 'V':
                return ((cK968.K[7] + 201) ^ 595) - 249687061;
        }
    }

    public void a(int lllIIlIIIllIIII, int lllIIlIIIlIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.e == null) {
            this.e = new int[((cK968.K[11] + 249) ^ 885) - 790947325];
        }
        int length = this.e.length;
        if (lllIIlIIIllIIII >= length) {
            int[] lllIIlIIIllIIlI = new int[Math.max(lllIIlIIIllIIII + (cK968.K[4] ^ 903688167), (((cK968.K[4] + 520) ^ 94) - 903688622) * length)];
            System.arraycopy(this.e, cK968.K[14] - 586648940, lllIIlIIIllIIlI, cK968.K[5] - 1168746791, length);
            this.e = lllIIlIIIllIIlI;
        }
        this.e[lllIIlIIIllIIII] = lllIIlIIIlIllll;
    }

    public final void a(int lllIIIllIIllIll, int lllIIIllIIllIlI, cm lllIIIllIIllIIl, cs lllIIIllIIllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        switch (lllIIIllIIllIll) {
            case 0:
            case 116:
            case 117:
            case 118:
            case 119:
            case 145:
            case 146:
            case 147:
            case 167:
            case 177:
                return;
            case 1:
                b(((cK968.K[11] + 249) ^ 885) - 774170114);
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 16:
            case 17:
            case 21:
                b(cK968.K[4] ^ 886910951);
                return;
            case 9:
            case 10:
            case 22:
                b(((cK968.K[4] + 520) ^ 94) - 886911404);
                b(cK968.K[14] - 569871724);
                return;
            case 11:
            case 12:
            case 13:
            case 23:
                b(cK968.K[5] - 1151969573);
                return;
            case 14:
            case 15:
            case 24:
                b(cK968.K[4] - 886910947);
                b(cK968.K[7] ^ 266464637);
                return;
            case 18:
                switch (lllIIIllIIllIII.b) {
                    case 3:
                        b(((cK968.K[12] ^ 401) + 864) ^ 1072191374);
                        return;
                    case 4:
                        b(((cK968.K[6] + 244) ^ 242) - 351344696);
                        return;
                    case 5:
                        b(((cK968.K[6] + 388) ^ 247) - 351345067);
                        b((-1501409475) + cK968.K[9]);
                        return;
                    case 6:
                        b(cK968.K[3] ^ 971615810);
                        b(cK968.K[13] - 553686559);
                        return;
                    case 7:
                        b((((cK968.K[2] + 714) ^ 165) - 1294472023) | lllIIIllIIllIIl.d(mS(cK968.K[12] ^ 1055413620, cK968.K[9] - 1518186676, ((cK968.K[9] ^ 808) + 936) ^ 1518141788)));
                        return;
                    default:
                        b((((cK968.K[0] + 194) ^ 441) - 1216638309) | lllIIIllIIllIIl.d(mS((-570463558) + cK968.K[13], cK968.K[6] ^ 368121796, ((cK968.K[15] ^ 262) + 4) ^ 503760442)));
                        return;
                }
            case 19:
            case 20:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 186:
            case 196:
            case 197:
            default:
                c(lllIIIllIIllIlI);
                a(lllIIIllIIllIIl, lllIIIllIIllIII.e);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
                return;
            case 25:
                b(a(lllIIIllIIllIlI));
                return;
            case 46:
            case 51:
            case 52:
            case 53:
                c(((cK968.K[7] ^ 553) + 602) ^ 249688492);
                b(((cK968.K[15] ^ 799) + 720) ^ 520507131);
                return;
            case 47:
            case 143:
                c(((cK968.K[10] ^ 391) + 502) ^ 221372095);
                b(((cK968.K[5] ^ 574) + 734) ^ 1151970803);
                b(cK968.K[7] ^ 266464637);
                return;
            case 48:
                c(((cK968.K[7] + 201) ^ 595) - 249687059);
                b(cK968.K[13] - 553686557);
                return;
            case 49:
            case 138:
                c(((cK968.K[2] + 110) ^ 745) - 1318589309);
                b(((cK968.K[7] ^ 748) + 697) ^ 266465865);
                b(cK968.K[3] ^ 971615809);
                return;
            case 50:
                c(((cK968.K[2] + 230) ^ 977) - 1318588894);
                int lllIIIllIlIlIll = a();
                b(lllIIIllIlIlIll + (((cK968.K[7] + 871) ^ 141) - 518123625));
                return;
            case 54:
            case 56:
            case 58:
                int lllIIIllIlIlIlI = a();
                a(lllIIIllIIllIlI, lllIIIllIlIlIlI);
                if (lllIIIllIIllIlI > 0) {
                    int lllIIIllIIllIll2 = a(lllIIIllIIllIlI - (((cK968.K[10] ^ 984) + 912) ^ 221372969));
                    if (lllIIIllIIllIll2 == (-1151969571) + cK968.K[5] || lllIIIllIIllIll2 == cK968.K[9] - 1501409472) {
                        a(lllIIIllIIllIlI - (((cK968.K[5] ^ 598) + 452) ^ 1168747828), cK968.K[12] ^ 1072190910);
                        return;
                    }
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                    return;
                }
                return;
            case 55:
            case 57:
                c(cK968.K[9] ^ 1518186690);
                int lllIIIllIlIlIIl = a();
                a(lllIIIllIIllIlI, lllIIIllIlIlIIl);
                a(lllIIIllIIllIlI + (((cK968.K[5] ^ 247) + 229) ^ 1168747188), ((cK968.K[14] + 653) ^ 333) - 569872052);
                if (lllIIIllIIllIlI > 0) {
                    int lllIIIllIIllIll3 = a(lllIIIllIIllIlI - (((cK968.K[12] + 434) ^ 403) - 1055413986));
                    if (lllIIIllIIllIll3 == cK968.K[7] - 232910201 || lllIIIllIIllIll3 == cK968.K[4] - 886910947) {
                        a(lllIIIllIIllIlI - (((cK968.K[8] + 526) ^ 443) - 406611770), ((cK968.K[2] + 374) ^ 28) - 1301811842);
                        return;
                    }
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                    return;
                }
                return;
            case 79:
            case 81:
            case 83:
            case 84:
            case 85:
            case 86:
                c(((cK968.K[0] + 905) ^ 804) - 1240755332);
                return;
            case 80:
            case 82:
                c(((cK968.K[7] + 448) ^ 742) - 249687511);
                return;
            case 87:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 170:
            case 171:
            case 172:
            case 174:
            case 176:
            case 191:
            case 194:
            case 195:
            case 198:
            case 199:
                c(cK968.K[6] ^ 368121813);
                return;
            case 88:
            case 159:
            case 160:
            case 161:
            case 162:
            case 163:
            case 164:
            case 165:
            case 166:
            case 173:
            case 175:
                c(cK968.K[15] ^ 503729975);
                return;
            case 89:
                int lllIIIllIlIlIII = a();
                b(lllIIIllIlIlIII);
                b(lllIIIllIlIlIII);
                return;
            case 90:
                int lllIIIllIlIIlll = a();
                int lllIIIllIIllIll4 = a();
                b(lllIIIllIlIIlll);
                b(lllIIIllIIllIll4);
                b(lllIIIllIlIIlll);
                return;
            case 91:
                int lllIIIllIlIIllI = a();
                int lllIIIllIIllIll5 = a();
                int iA = a();
                b(lllIIIllIlIIllI);
                b(iA);
                b(lllIIIllIIllIll5);
                b(lllIIIllIlIIllI);
                return;
            case 92:
                int lllIIIllIlIIlIl = a();
                int lllIIIllIIllIll6 = a();
                b(lllIIIllIIllIll6);
                b(lllIIIllIlIIlIl);
                b(lllIIIllIIllIll6);
                b(lllIIIllIlIIlIl);
                return;
            case 93:
                int lllIIIllIlIIlII = a();
                int lllIIIllIIllIll7 = a();
                int iA2 = a();
                b(lllIIIllIIllIll7);
                b(lllIIIllIlIIlII);
                b(iA2);
                b(lllIIIllIIllIll7);
                b(lllIIIllIlIIlII);
                return;
            case 94:
                int iA3 = a();
                int lllIIIllIIllIll8 = a();
                int iA4 = a();
                int lllIIIllIlIIIlI = a();
                b(lllIIIllIIllIll8);
                b(iA3);
                b(lllIIIllIlIIIlI);
                b(iA4);
                b(lllIIIllIIllIll8);
                b(iA3);
                return;
            case 95:
                int lllIIIllIlIIIIl = a();
                int lllIIIllIIllIll9 = a();
                b(lllIIIllIlIIIIl);
                b(lllIIIllIIllIll9);
                return;
            case 96:
            case 100:
            case 104:
            case 108:
            case 112:
            case 120:
            case 122:
            case 124:
            case 126:
            case 128:
            case 130:
            case 136:
            case 142:
            case 149:
            case 150:
                c(((cK968.K[6] ^ 601) + 152) ^ 368121383);
                b((-1038636477) + cK968.K[12]);
                return;
            case 97:
            case 101:
            case 105:
            case 109:
            case 113:
            case 127:
            case 129:
            case 131:
                c((-586648936) + cK968.K[14]);
                b(cK968.K[9] ^ 1534963911);
                b(cK968.K[15] ^ 520507189);
                return;
            case 98:
            case 102:
            case 106:
            case 110:
            case 114:
            case 137:
            case 144:
                c(((cK968.K[1] ^ 30) + 292) ^ 740172923);
                b(((cK968.K[4] ^ 742) + 309) ^ 886910519);
                return;
            case 99:
            case 103:
            case 107:
            case 111:
            case 115:
                c((-1168746787) + cK968.K[5]);
                b((-351344593) + cK968.K[6]);
                b(cK968.K[5] - 1151969575);
                return;
            case 121:
            case 123:
            case 125:
                c(((cK968.K[5] ^ 211) + 1000) ^ 1168747999);
                b(cK968.K[1] ^ 756949839);
                b(cK968.K[11] ^ 774169721);
                return;
            case 132:
                a(lllIIIllIIllIlI, (-1301811495) + cK968.K[2]);
                return;
            case 133:
            case 140:
                c(((cK968.K[12] + 867) ^ 979) - 1055415025);
                b(((cK968.K[1] ^ 190) + 944) ^ 756950945);
                b(((cK968.K[8] ^ 210) + 669) ^ 423388989);
                return;
            case 134:
                c(((cK968.K[15] + 270) ^ 378) - 503730488);
                b((-1151969573) + cK968.K[5]);
                return;
            case 135:
            case 141:
                c(cK968.K[0] ^ 1240755227);
                b(((cK968.K[12] + 489) ^ 949) - 1038636047);
                b(cK968.K[13] ^ 587240991);
                return;
            case 139:
            case 190:
            case 193:
                c((-1518186690) + cK968.K[9]);
                b(((cK968.K[11] + 676) ^ 182) - 774170538);
                return;
            case 148:
            case 151:
            case 152:
                c(((cK968.K[1] + 674) ^ 554) - 740173763);
                b(((cK968.K[14] + 175) ^ 988) - 569871814);
                return;
            case 168:
            case 169:
                throw new RuntimeException(mS(cK968.K[6] - 368121579, cK968.K[14] - 586648889, ((cK968.K[13] ^ 588) + 511) ^ 570432420));
            case 178:
                a(lllIIIllIIllIIl, lllIIIllIIllIII.g);
                return;
            case 179:
                a(lllIIIllIIllIII.g);
                return;
            case 180:
                c(cK968.K[15] ^ 503729972);
                a(lllIIIllIIllIIl, lllIIIllIIllIII.g);
                return;
            case 181:
                a(lllIIIllIIllIII.g);
                a();
                return;
            case 182:
            case 183:
            case 184:
            case 185:
                a(lllIIIllIIllIII.g);
                if (lllIIIllIIllIll != (-368121628) + cK968.K[6]) {
                    int lllIIIllIIlllll = a();
                    if (lllIIIllIIllIll == (cK968.K[9] ^ 1518186612) && lllIIIllIIllIII.f.charAt((-903688166) + cK968.K[4]) == (-570463715) + cK968.K[13]) {
                        if (this.h == null) {
                            this.h = new int[cK968.K[10] ^ 221371714];
                        }
                        int lllIIIllIIlllll2 = this.h.length;
                        if (this.i >= lllIIIllIIlllll2) {
                            int[] iArr = new int[Math.max(this.i + (cK968.K[9] ^ 1518186690), (cK968.K[7] ^ 249687423) * lllIIIllIIlllll2)];
                            System.arraycopy(this.h, cK968.K[5] ^ 1168746791, iArr, ((cK968.K[11] ^ 816) + 132) ^ 790947789, lllIIIllIIlllll2);
                            this.h = iArr;
                        }
                        int[] iArr2 = this.h;
                        int i5 = this.i;
                        this.i = i5 + (((cK968.K[5] ^ 761) + 817) ^ 1168748302);
                        iArr2[i5] = lllIIIllIIlllll;
                    }
                }
                a(lllIIIllIIllIIl, lllIIIllIIllIII.g);
                return;
            case 187:
                b((cK968.K[11] - 765781113) | lllIIIllIIllIIl.a(lllIIIllIIllIII.e, lllIIIllIIllIlI));
                return;
            case 188:
                a();
                switch (lllIIIllIIllIlI) {
                    case 4:
                        b(cK968.K[8] - 121398377);
                        return;
                    case 5:
                        b((-770201011) + cK968.K[12]);
                        return;
                    case 6:
                        b(cK968.K[6] ^ 82909142);
                        return;
                    case 7:
                        b((-285251100) + cK968.K[13]);
                        return;
                    case 8:
                        b(((cK968.K[11] ^ 187) + 807) ^ 1042606051);
                        return;
                    case 9:
                        b(cK968.K[12] - 770201010);
                        return;
                    case 10:
                        b(((cK968.K[11] ^ 453) + 138) ^ 1042605639);
                        return;
                    default:
                        b((-285251099) + cK968.K[13]);
                        return;
                }
            case 189:
                String lllIIIllIIllllI = lllIIIllIIllIII.e;
                a();
                if (lllIIIllIIllllI.charAt(((cK968.K[13] + 726) ^ 591) - 570464954) == ((cK968.K[2] + 620) ^ 883) - 1318588556) {
                    a(lllIIIllIIllIIl, mS(cK968.K[8] - 406610774, cK968.K[2] ^ 1318588713, ((cK968.K[8] + 48) ^ 190) - 406577789) + lllIIIllIIllllI);
                    return;
                } else {
                    b(((-876194087) + cK968.K[5]) | lllIIIllIIllIIl.d(lllIIIllIIllllI));
                    return;
                }
            case 192:
                String lllIIIllIIlllIl = lllIIIllIIllIII.e;
                a();
                if (lllIIIllIIlllIl.charAt(((cK968.K[11] ^ 914) + 634) ^ 790948453) == cK968.K[0] - 1240755135) {
                    a(lllIIIllIIllIIl, lllIIIllIIlllIl);
                    return;
                } else {
                    b((((cK968.K[1] + 985) ^ 675) - 716055943) | lllIIIllIIllIIl.d(lllIIIllIIlllIl));
                    return;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v103, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v108, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v57, types: [boolean, int] */
    public static boolean a(cm lllIIIllIIIIIlI, int lllIIIllIIIIIIl, int[] lllIIIllIIIIIII, int lllIIIlIlllllll) {
        int lllIIIlIllllIII;
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lllIIIlIllllIIl = lllIIIllIIIIIII[lllIIIlIlllllll];
        if (lllIIIlIllllIIl == lllIIIllIIIIIIl) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        if ((lllIIIllIIIIIIl & (cK968.K[4] ^ 975360025)) == ((cK968.K[4] + 520) ^ 94) - 886911403) {
            if (lllIIIlIllllIIl == cK968.K[14] - 569871719) {
                return cK968.K[5] - 1168746791;
            }
            lllIIIllIIIIIIl = cK968.K[4] - 886910945;
        }
        if (lllIIIlIllllIIl == 0) {
            lllIIIllIIIIIII[lllIIIlIlllllll] = lllIIIllIIIIIIl;
            return cK968.K[7] ^ 249687420;
        }
        if ((lllIIIlIllllIIl & (((cK968.K[12] ^ 401) + 864) ^ 823678863)) == ((cK968.K[6] + 244) ^ 242) - 344004666 || (lllIIIlIllllIIl & (((cK968.K[6] + 388) ^ 247) - 636557743)) != 0) {
            if (lllIIIllIIIIIIl == (((cK968.K[9] ^ 808) + 936) ^ 1534965654)) {
                return ((cK968.K[0] + 194) ^ 441) - 1240755557;
            }
            if ((lllIIIllIIIIIIl & ((-571512351) + cK968.K[13])) == (lllIIIlIllllIIl & (cK968.K[6] ^ (-369027116)))) {
                if ((lllIIIlIllllIIl & (((cK968.K[15] ^ 262) + 4) ^ 301354551)) == (((cK968.K[7] ^ 553) + 602) ^ 261222830)) {
                    lllIIIlIllllIII = (lllIIIllIIIIIIl & (((cK968.K[15] ^ 799) + 720) ^ (-301576454))) | (((cK968.K[10] ^ 391) + 502) ^ 205643453) | lllIIIllIIIIIlI.a(lllIIIllIIIIIIl & (((cK968.K[5] ^ 574) + 734) ^ 1168527880), lllIIIlIllllIIl & (cK968.K[7] ^ 250483330));
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    lllIIIlIllllIII = (((cK968.K[7] + 201) ^ 595) - 225569813) | lllIIIllIIIIIlI.d(mS(cK968.K[13] - 570463490, ((cK968.K[2] + 110) ^ 745) - 1318589295, ((cK968.K[7] ^ 748) + 697) ^ 249655467));
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            } else if ((lllIIIllIIIIIIl & (cK968.K[3] ^ 924429889)) == ((cK968.K[2] + 230) ^ 977) - 1294471647 || (lllIIIllIIIIIIl & (((cK968.K[7] + 871) ^ 141) - 518123625)) != 0) {
                lllIIIlIllllIII = ((-1144629543) + cK968.K[5]) | lllIIIllIIIIIlI.d(mS(cK968.K[9] - 1518186406, ((cK968.K[5] ^ 598) + 452) ^ 1168747813, cK968.K[12] ^ 1055446879));
            } else {
                lllIIIlIllllIII = ((cK968.K[10] ^ 984) + 912) ^ 204595752;
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        } else if (lllIIIlIllllIIl == (-1501409470) + cK968.K[9]) {
            if ((lllIIIllIIIIIIl & (cK968.K[3] ^ 924429889)) == cK968.K[13] - 546346527 || (lllIIIllIIIIIIl & (((cK968.K[2] + 714) ^ 165) - 1587024727)) != 0) {
                i = lllIIIllIIIIIIl;
            } else {
                i = cK968.K[12] ^ 1072190910;
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            lllIIIlIllllIII = i;
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lllIIIlIllllIII = cK968.K[9] - 1501409475;
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (lllIIIlIllllIIl == lllIIIlIllllIII) {
            return ((cK968.K[5] ^ 247) + 229) ^ 1168747189;
        }
        lllIIIllIIIIIII[lllIIIlIlllllll] = lllIIIlIllllIII;
        return cK968.K[9] ^ 1518186690;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 3665;
        sArr[1] = -31687;
        sArr[2] = -27176;
        sArr[3] = -8083;
        sArr[4] = -11138;
        sArr[5] = -16204;
        sArr[6] = 21971;
        sArr[7] = 25262;
        sArr[8] = 5658;
        sArr[9] = -30523;
        sArr[10] = -25617;
        sArr[11] = 25158;
        sArr[12] = 22468;
        sArr[13] = 16947;
        sArr[14] = -9866;
        sArr[15] = -4204;
        sArr[16] = -27103;
        sArr[17] = 1129;
        sArr[18] = 5608;
        sArr[19] = 30813;
        sArr[20] = 19566;
        sArr[21] = 16452;
        sArr[22] = -8637;
        sArr[23] = -7554;
        sArr[24] = -24982;
        sArr[25] = 213;
        sArr[26] = 3007;
        sArr[27] = -1386;
        sArr[28] = -12268;
        sArr[29] = -9693;
        sArr[30] = 18822;
        sArr[31] = 32645;
        sArr[32] = 3632;
        sArr[33] = -25512;
        sArr[34] = -29191;
        sArr[35] = -1972;
        sArr[36] = -13217;
        sArr[37] = -10147;
        sArr[38] = 20018;
        sArr[39] = 31371;
        sArr[40] = 3707;
        sArr[41] = -26388;
        sArr[42] = -29746;
        sArr[43] = 31395;
        sArr[44] = 20517;
        sArr[45] = 23086;
        sArr[46] = -16041;
        sArr[47] = -139;
        sArr[48] = -31232;
        sArr[49] = 7304;
        sArr[50] = 1545;
        sArr[51] = 28732;
        sArr[52] = 17487;
        sArr[53] = 20589;
        sArr[54] = -14814;
        sArr[55] = -13733;
        sArr[56] = -31157;
        sArr[57] = 10492;
        sArr[58] = 926;
        sArr[59] = -1421;
        sArr[60] = -12299;
        sArr[61] = -9698;
        sArr[62] = 18791;
        sArr[63] = 32614;
        sArr[64] = 3603;
        sArr[65] = -25481;
        sArr[66] = -29166;
        sArr[67] = -2005;
        sArr[68] = -13252;
        sArr[69] = -10114;
        sArr[70] = 19993;
        sArr[71] = 31340;
        sArr[72] = 3672;
        sArr[73] = -26357;
        sArr[74] = -29779;
        sArr[75] = 31364;
        sArr[76] = 20486;
        sArr[77] = 23053;
        sArr[78] = -13980;
        sArr[79] = -14250;
        sArr[80] = -20765;
        sArr[81] = 9383;
        sArr[82] = 11554;
        sArr[83] = 16667;
        sArr[84] = 29996;
        sArr[85] = 24846;
        sArr[86] = -2679;
        sArr[87] = -3268;
        sArr[88] = -16728;
        sArr[89] = 27;
        sArr[90] = 4989;
        sArr[91] = -7468;
        sArr[92] = -8362;
        sArr[93] = -13955;
        sArr[94] = 23092;
        sArr[95] = -32689;
        sArr[96] = 1778;
        sArr[97] = -21354;
        sArr[98] = -31437;
        sArr[99] = -14070;
        sArr[100] = -15075;
        sArr[101] = -5857;
        sArr[102] = 17784;
        sArr[103] = 19289;
        sArr[104] = 1721;
        sArr[105] = -22486;
        sArr[106] = -31860;
        sArr[107] = 19169;
        sArr[108] = 18279;
        sArr[109] = 26992;
        sArr[110] = -15803;
        sArr[111] = -12225;
        sArr[112] = -31038;
        sArr[113] = 11462;
        sArr[114] = 1347;
        sArr[115] = 18682;
        sArr[116] = 19725;
        sArr[117] = 22831;
        sArr[118] = -12952;
        sArr[119] = -1239;
        sArr[120] = -31095;
        sArr[121] = 4154;
        sArr[122] = 860;
        sArr[123] = -3407;
        sArr[124] = -14537;
        sArr[125] = -11936;
        sArr[126] = 16917;
        sArr[127] = 20528;
        sArr[128] = 1741;
        sArr[129] = -21323;
        sArr[130] = -31404;
        sArr[131] = -14103;
        sArr[132] = -13054;
        sArr[133] = -16064;
        sArr[134] = 19799;
        sArr[135] = 25402;
        sArr[136] = 1686;
        sArr[137] = -28599;
        sArr[138] = -29845;
        sArr[139] = 31426;
        sArr[140] = 22344;
        sArr[141] = 16719;
        sArr[142] = -15838;
        sArr[143] = 32;
        sArr[144] = -31011;
        sArr[145] = 7397;
        sArr[146] = 3428;
        sArr[147] = 30937;
        sArr[148] = 29938;
        sArr[149] = 20688;
        sArr[150] = -14905;
        sArr[151] = -15606;
        sArr[152] = -18714;
        sArr[153] = 4185;
        sArr[154] = 827;
        sArr[155] = -3310;
        sArr[156] = -14440;
        sArr[157] = -11841;
        sArr[158] = 16882;
        sArr[159] = 20497;
        sArr[160] = 16044;
        sArr[161] = -21276;
        sArr[162] = -17035;
        sArr[163] = -14136;
        sArr[164] = -797;
        sArr[165] = -5927;
        sArr[166] = 32182;
        sArr[167] = 31511;
        sArr[168] = 5879;
        sArr[169] = -26528;
        sArr[170] = -31926;
        sArr[171] = 29471;
        sArr[172] = 18345;
        sArr[173] = 27050;
        sArr[174] = -15869;
        sArr[175] = -12287;
        sArr[176] = -31044;
        sArr[177] = 7380;
        sArr[178] = 3461;
        sArr[179] = 30904;
        sArr[180] = 19667;
        sArr[181] = 22761;
        sArr[182] = -12890;
        sArr[183] = -1305;
        sArr[184] = -28985;
        sArr[185] = 6256;
        sArr[186] = 2842;
        sArr[187] = -7441;
        sArr[188] = -12423;
        sArr[189] = -9830;
        sArr[190] = 18899;
        sArr[191] = 32754;
        sArr[192] = 3727;
        sArr[193] = -25341;
        sArr[194] = -31362;
        sArr[195] = -3929;
        sArr[196] = -13120;
        sArr[197] = -9990;
        sArr[198] = 17821;
        sArr[199] = 29432;
        sArr[200] = 3796;
        sArr[201] = -26497;
        sArr[202] = 11103;
        sArr[203] = -19804;
        sArr[204] = 12080;
        sArr[205] = -28367;
        sArr[206] = 16900;
        sArr[207] = -24574;
        sArr[208] = -26835;
        sArr[209] = 27903;
        sArr[210] = 17716;
        sArr[211] = 16601;
        sArr[212] = 1239;
        sArr[213] = 30898;
        sArr[214] = -19021;
        sArr[215] = 25324;
        sArr[216] = 1842;
        sArr[217] = 8645;
        sArr[218] = 27317;
        sArr[219] = 9084;
        sArr[220] = -20716;
        sArr[221] = -14039;
        sArr[222] = 16494;
        sArr[223] = -24950;
        sArr[224] = -26753;
        sArr[225] = 19793;
        sArr[226] = 7374;
        sArr[227] = -30380;
        sArr[228] = -31394;
        sArr[229] = -24262;
        sArr[230] = -4815;
        sArr[231] = 25459;
        sArr[232] = 24521;
        sArr[233] = -1557;
        sArr[234] = 12965;
        sArr[235] = -1174;
        sArr[236] = 5893;
        sArr[237] = -1803;
        sArr[238] = -16290;
        sArr[239] = -29092;
        sArr[240] = -20622;
        sArr[241] = 9582;
        sArr[242] = -17153;
        sArr[243] = 16674;
        sArr[244] = 27947;
        sArr[245] = 6501;
        sArr[246] = -27390;
        sArr[247] = 2915;
        sArr[248] = -20553;
        sArr[249] = -19974;
        sArr[250] = -32138;
        sArr[251] = 27579;
        sArr[252] = 28243;
        sArr[253] = -28572;
        sArr[254] = -1747;
        sArr[255] = 3917;
        sArr[256] = 2113;
        sArr[257] = -29281;
        sArr[258] = -21476;
        sArr[259] = 21011;
        sArr[260] = -23012;
        sArr[261] = 18932;
        sArr[262] = 11383;
        sArr[263] = 11316;
        sArr[264] = 14344;
        sArr[265] = -12021;
        sArr[266] = -15757;
        sArr[267] = -5174;
        sArr[268] = -14746;
        sArr[269] = -14251;
        sArr[270] = -16068;
        sArr[271] = 7997;
        sArr[272] = 16465;
        sArr[273] = 9615;
        sArr[274] = 17450;
        sArr[275] = 16899;
        sArr[276] = -2548;
        sArr[277] = 27142;
        sArr[278] = -27545;
        sArr[279] = 11330;
        sArr[280] = 4120;
        sArr[281] = 24859;
        sArr[282] = 21123;
        sArr[283] = -25702;
        sArr[284] = -10589;
        sArr[285] = -24412;
        sArr[286] = 26749;
        sArr[287] = -6532;
        sArr[288] = 12193;
        sArr[289] = -13003;
        sArr[290] = -15150;
        sArr[291] = -9797;
        sArr[292] = -27204;
        sArr[293] = -13996;
        sArr[294] = 7341;
        sArr[295] = 11107;
        sArr[296] = 14120;
        sArr[297] = -7717;
        sArr[298] = -29941;
        sArr[299] = 19282;
        sArr[300] = -14618;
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
