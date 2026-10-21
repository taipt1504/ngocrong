package emu;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/ck.class */
public final class ck {
    public final /* synthetic */ int d;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ String[] c;
    public final /* synthetic */ byte[] a;
    public /* synthetic */ int e;
    private static short[] fD = new short[369];

    static {
        mS_i0(fD);
    }

    public String a(int lIIIIlIlIlllIII, int lIIIIlIlIllIlll, char[] lIIIIlIlIllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIIIlIlIllIlll2 = lIIIIlIlIllIlll + lIIIIlIlIlllIII;
        byte[] lIIIIlIlIllIlIl = this.a;
        int lIIIIlIlIllIlII = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lIIIIlIlIlllIII < lIIIIlIlIllIlll2) {
            int i2 = lIIIIlIlIlllIII;
            lIIIIlIlIlllIII++;
            int i3 = lIIIIlIlIllIlIl[i2] & (cK968.K[4] ^ 903687961);
            switch (i3 >> (((cK968.K[4] + 520) ^ 94) - 903688620)) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    int i4 = lIIIIlIlIllIlII;
                    lIIIIlIlIllIlII++;
                    lIIIIlIlIllIllI[i4] = (char) i3;
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 8:
                case 9:
                case 10:
                case 11:
                default:
                    int lIIIIlIlIlllIII2 = lIIIIlIlIlllIII + 1;
                    byte lIIIIlIlIllllIl = lIIIIlIlIllIlIl[lIIIIlIlIlllIII];
                    lIIIIlIlIlllIII = lIIIIlIlIlllIII2 + 1;
                    byte lIIIIlIlIllllII = lIIIIlIlIllIlIl[lIIIIlIlIlllIII2];
                    int i6 = lIIIIlIlIllIlII;
                    lIIIIlIlIllIlII++;
                    lIIIIlIlIllIllI[i6] = (char) (((i3 & (cK968.K[14] - 586648925)) << (cK968.K[5] - 1168746779)) | ((lIIIIlIlIllllIl & (cK968.K[4] - 903688103)) << (cK968.K[7] ^ 249687419)) | (lIIIIlIlIllllII & (((cK968.K[12] ^ 401) + 864) ^ 1055414192)));
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 12:
                case 13:
                    lIIIIlIlIlllIII++;
                    byte lIIIIlIlIlllIlI = lIIIIlIlIllIlIl[lIIIIlIlIlllIII];
                    int i8 = lIIIIlIlIllIlII;
                    lIIIIlIlIllIlII++;
                    lIIIIlIlIllIllI[i8] = (char) (((i3 & (((cK968.K[6] + 244) ^ 242) - 368121883)) << (((cK968.K[6] + 388) ^ 247) - 368122281)) | (lIIIIlIlIlllIlI & ((-1518186628) + cK968.K[9])));
                    break;
            }
            int i9 = cK968.K[1];
            if (((i9 * (i9 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return new String(lIIIIlIlIllIllI, cK968.K[3] ^ 954838593, lIIIIlIlIllIlII);
    }

    public static ct a(int lIIIIllIIIllIll, ct[] lIIIIllIIIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIIIllIIIllIlI[lIIIIllIIIllIll] == null) {
            lIIIIllIIIllIlI[lIIIIllIIIllIll] = new ct();
        }
        return lIIIIllIIIllIlI[lIIIIllIIIllIll];
    }

    public ck(InputStream lIIIlIIlIIlIIII) throws IOException {
        this(a(lIIIlIIlIIlIIII));
    }

    public int c(int lIIIIlIlllIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        byte[] bArr = this.a;
        return ((bArr[lIIIIlIlllIllII] & (((cK968.K[11] + 249) ^ 885) - 790947080)) << (cK968.K[4] ^ 903688190)) | ((bArr[lIIIIlIlllIllII + (((cK968.K[4] + 520) ^ 94) - 903688623)] & (cK968.K[14] - 586648685)) << (cK968.K[5] - 1168746775)) | ((bArr[lIIIIlIlllIllII + (cK968.K[4] - 903688164)] & (cK968.K[7] ^ 249687426)) << (((cK968.K[12] ^ 401) + 864) ^ 1055414151)) | (bArr[lIIIIlIlllIllII + (((cK968.K[6] + 244) ^ 242) - 368121911)] & (((cK968.K[6] + 388) ^ 247) - 368122032));
    }

    public static byte[] a(InputStream lIIIlIIlIIIIIll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIIlIIlIIIIIll == null) {
            throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688169, ((cK968.K[4] + 520) ^ 94) - 903645203));
        }
        byte[] lIIIlIIlIIIIllI = new byte[lIIIlIIlIIIIIll.available()];
        int lIIIlIIlIIIIIII = cK968.K[14] - 586648940;
        while (true) {
            int lIIIlIIlIIIIlII = lIIIlIIlIIIIIll.read(lIIIlIIlIIIIllI, lIIIlIIlIIIIIII, lIIIlIIlIIIIllI.length - lIIIlIIlIIIIIII);
            if (lIIIlIIlIIIIlII == cK968.K[5] - 1168746792) {
                if (lIIIlIIlIIIIIII < lIIIlIIlIIIIllI.length) {
                    byte[] lIIIlIIlIIIIlll = new byte[lIIIlIIlIIIIIII];
                    System.arraycopy(lIIIlIIlIIIIllI, ((cK968.K[6] + 244) ^ 242) - 368121914, lIIIlIIlIIIIlll, ((cK968.K[6] + 388) ^ 247) - 368122287, lIIIlIIlIIIIIII);
                    lIIIlIIlIIIIllI = lIIIlIIlIIIIlll;
                }
                return lIIIlIIlIIIIllI;
            }
            int i2 = lIIIlIIlIIIIIII + lIIIlIIlIIIIlII;
            lIIIlIIlIIIIIII = i2;
            if (i2 == lIIIlIIlIIIIllI.length) {
                byte[] bArr = new byte[lIIIlIIlIIIIllI.length + (cK968.K[4] - 903687166)];
                System.arraycopy(lIIIlIIlIIIIllI, cK968.K[7] ^ 249687421, bArr, ((cK968.K[12] ^ 401) + 864) ^ 1055414159, lIIIlIIlIIIIIII);
                lIIIlIIlIIIIllI = bArr;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
    }

    public final void a(cl lIIIlIIIllllIIl, int lIIIlIIIllllIII) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            a(lIIIlIIIllllIIl, new ch[((cK968.K[11] + 249) ^ 885) - 790947335], lIIIlIIIllllIII);
        }
    }

    public long d(int lIIIIlIlllIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        long lIIIIlIlllIIIII = c(lIIIIlIlllIIIlI);
        return (lIIIIlIlllIIIII << (cK968.K[4] ^ 903688134)) | (((long) c(lIIIIlIlllIIIlI + (((cK968.K[11] + 249) ^ 885) - 790947331))) & 4294967295L);
    }

    public short b(int lIIIIlIllllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        byte[] bArr = this.a;
        return (short) (((bArr[lIIIIlIllllIlIl] & (((cK968.K[11] + 249) ^ 885) - 790947080)) << (cK968.K[4] ^ 903688174)) | (bArr[lIIIIlIllllIlIl + (((cK968.K[4] + 520) ^ 94) - 903688623)] & (cK968.K[14] - 586648685)));
    }

    public int a(int lIIIIlIlllllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        byte[] bArr = this.a;
        return ((bArr[lIIIIlIlllllllI] & (((cK968.K[11] + 249) ^ 885) - 790947080)) << (cK968.K[4] ^ 903688174)) | (bArr[lIIIIlIlllllllI + (((cK968.K[4] + 520) ^ 94) - 903688623)] & (cK968.K[14] - 586648685));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v18, types: [boolean, int] */
    public void a(int lIIIIlllIIIIlIl, String lIIIIlllIIIIlII, char[] lIIIIlllIIIIIll, boolean lIIIIlllIIIIIlI, MethodVisitor methodVisitor) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIIIlllIIIIlIl2 = lIIIIlllIIIIlIl + 1;
        int i2 = this.a[lIIIIlllIIIIlIl] & (((cK968.K[11] + 249) ^ 885) - 790947080);
        int length = cy.c(lIIIIlllIIIIlII).length - i2;
        int lIIIIllIllllllI = cK968.K[4] ^ 903688166;
        while (lIIIIllIllllllI < length) {
            AnnotationVisitor lIIIIlllIIIlIIl = methodVisitor.visitParameterAnnotation(lIIIIllIllllllI, mS(((cK968.K[4] + 520) ^ 94) - 903688609, cK968.K[14] - 586648919, cK968.K[5] - 1168702957), cK968.K[4] - 903688166);
            if (lIIIIlllIIIlIIl != null) {
                lIIIIlllIIIlIIl.a();
            }
            lIIIIllIllllllI++;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        while (lIIIIllIllllllI < i2 + length) {
            int lIIIIlllIIIIlll = a(lIIIIlllIIIIlIl2);
            lIIIIlllIIIIlIl2 += 2;
            while (lIIIIlllIIIIlll > 0) {
                lIIIIlllIIIIlIl2 = a(lIIIIlllIIIIlIl2 + (cK968.K[7] ^ 249687423), lIIIIlllIIIIIll, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, methodVisitor.visitParameterAnnotation(lIIIIllIllllllI, a(lIIIIlllIIIIlIl2, lIIIIlllIIIIIll), lIIIIlllIIIIIlI));
                lIIIIlllIIIIlll--;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            lIIIIllIllllllI++;
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:1043:0x1e5f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1134:? A[LOOP:27: B:602:0x1c6d->B:1134:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v300, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v350, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v398, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v149, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v154, types: [boolean, int] */
    public void a(cl clVar, ch[] chVarArr, int i) throws Throwable {
        String strA;
        int i2;
        int i3;
        int i4;
        String[] strArr;
        int i5;
        int iA;
        int i6;
        int i7;
        int i8;
        boolean z;
        int i9;
        Object objC;
        int i10;
        boolean z2;
        int i11;
        String strB;
        String strB2;
        String strA2;
        int i12;
        boolean z3;
        int i13;
        int i14 = cK968.K[0];
        if (((i14 * (i14 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        byte[] bArr = this.a;
        char[] cArr = new char[this.d];
        int i15 = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int i16 = cK968.K[4] ^ 903688166;
        ch chVar = null;
        int i17 = this.e;
        int iA2 = a(i17);
        String strB3 = b(i17 + (((cK968.K[4] + 520) ^ 94) - 903688622), cArr);
        int i18 = this.b[a(i17 + (cK968.K[14] - 586648936))];
        if (i18 == 0) {
            strA = null;
            int i19 = cK968.K[1];
            if (((i19 * (i19 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            strA = a(i18, cArr);
        }
        String str = strA;
        String[] strArr2 = new String[a(i17 + (cK968.K[5] - 1168746785))];
        int i20 = cK968.K[4] - 903688166;
        int i21 = i17 + 8;
        int i22 = cK968.K[7] ^ 249687421;
        while (i22 < strArr2.length) {
            strArr2[i22] = b(i21, cArr);
            i21 += 2;
            i22++;
            int i23 = cK968.K[1];
            if (((i23 * (i23 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if ((i & (((cK968.K[12] ^ 401) + 864) ^ 1055414158)) != 0) {
            i2 = ((cK968.K[6] + 244) ^ 242) - 368121913;
            int i24 = cK968.K[1];
            if (((i24 * (i24 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i2 = ((cK968.K[6] + 388) ^ 247) - 368122287;
        }
        int i25 = i2;
        if ((i & ((-1518186689) + cK968.K[9])) != 0) {
            i3 = cK968.K[3] ^ 954838592;
            int i26 = cK968.K[1];
            if (((i26 * (i26 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i3 = cK968.K[13] - 570463775;
        }
        int i27 = i3;
        if ((i & (((cK968.K[2] + 714) ^ 165) - 1318589263)) != 0) {
            i4 = cK968.K[12] ^ 1055413695;
            int i28 = cK968.K[1];
            if (((i28 * (i28 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i4 = cK968.K[9] - 1518186691;
        }
        int i29 = i4;
        int iA3 = a(i21);
        int iC = i21 + (((cK968.K[9] ^ 808) + 936) ^ 1518188433);
        while (iA3 > 0) {
            int iA4 = a(iC + (((cK968.K[0] + 194) ^ 441) - 1240755551));
            iC += 8;
            while (iA4 > 0) {
                iC += (-570463769) + cK968.K[13] + c(iC + (cK968.K[6] ^ 368121814));
                iA4--;
                int i30 = cK968.K[1];
                if (((i30 * (i30 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            iA3--;
            int i31 = cK968.K[1];
            if (((i31 * (i31 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int iA5 = a(iC);
        int iC2 = iC + 2;
        while (iA5 > 0) {
            int iA6 = a(iC2 + (((cK968.K[15] ^ 262) + 4) ^ 503729713));
            iC2 += 8;
            while (iA6 > 0) {
                iC2 += (((cK968.K[7] ^ 553) + 602) ^ 249688488) + c(iC2 + (((cK968.K[15] ^ 799) + 720) ^ 503729912));
                iA6--;
                int i32 = cK968.K[1];
                if (((i32 * (i32 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            iA5--;
            int i33 = cK968.K[1];
            if (((i33 * (i33 + 1)) & 1) != 0) {
                throw null;
            }
        }
        String strA3 = null;
        String strA4 = null;
        String strA5 = null;
        String strB4 = null;
        String strA6 = null;
        String strA7 = null;
        int iA7 = a(iC2);
        int iC3 = iC2 + 2;
        while (iA7 > 0) {
            String strA8 = a(iC3, cArr);
            if (mS(((cK968.K[10] ^ 391) + 502) ^ 221372057, ((cK968.K[5] ^ 574) + 734) ^ 1168748029, cK968.K[7] ^ 249643023).equals(strA8)) {
                strA4 = a(iC3 + (((cK968.K[7] + 201) ^ 595) - 249687055), cArr);
                int i34 = cK968.K[1];
                if (((i34 * (i34 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (mS(cK968.K[13] - 570463729, ((cK968.K[2] + 110) ^ 745) - 1318589299, ((cK968.K[7] ^ 748) + 697) ^ 249650496).equals(strA8)) {
                i20 = iC3 + (cK968.K[3] ^ 954838599);
                int i35 = cK968.K[1];
                if (((i35 * (i35 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (mS(((cK968.K[2] + 230) ^ 977) - 1318588837, ((cK968.K[7] + 871) ^ 141) - 249688154, ((cK968.K[10] ^ 984) + 912) ^ 221332439).equals(strA8)) {
                strB4 = b(iC3 + (-1168746785) + cK968.K[5], cArr);
                int iA8 = a(iC3 + (cK968.K[9] - 1518186683));
                if (iA8 != 0) {
                    strA6 = a(this.b[iA8], cArr);
                    strA7 = a(this.b[iA8] + (((cK968.K[5] ^ 598) + 452) ^ 1168747831), cArr);
                    int i36 = cK968.K[1];
                    if (((i36 * (i36 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            } else if (mS(cK968.K[12] ^ 1055413751, cK968.K[9] ^ 1518186698, ((cK968.K[5] ^ 247) + 229) ^ 1168705805).equals(strA8)) {
                strA3 = a(iC3 + (((cK968.K[14] + 653) ^ 333) - 586649262), cArr);
                int i37 = cK968.K[1];
                if (((i37 * (i37 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (mS(((cK968.K[12] + 434) ^ 403) - 1055413905, cK968.K[7] - 249687396, cK968.K[4] - 903645873).equals(strA8)) {
                i15 = iC3 + (((cK968.K[8] + 526) ^ 443) - 406611765);
                int i38 = cK968.K[1];
                if (((i38 * (i38 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (mS(((cK968.K[2] + 374) ^ 28) - 1318588951, ((cK968.K[0] + 905) ^ 804) - 1240755325, ((cK968.K[7] + 448) ^ 742) - 249640230).equals(strA8)) {
                iA2 |= cK968.K[6] ^ 368252884;
                int i39 = cK968.K[1];
                if (((i39 * (i39 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (mS(cK968.K[15] ^ 503729984, ((cK968.K[6] ^ 601) + 152) ^ 368121388, (-1055366314) + cK968.K[12]).equals(strA8)) {
                iA2 |= (-586644844) + cK968.K[14];
                int i40 = cK968.K[1];
                if (((i40 * (i40 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (mS(cK968.K[9] ^ 1518186685, cK968.K[15] ^ 503729953, ((cK968.K[1] ^ 30) + 292) ^ 740204363).equals(strA8)) {
                int iC4 = c(iC3 + (((cK968.K[4] ^ 742) + 309) ^ 903687735));
                strA5 = a(iC3 + (-1168746785) + cK968.K[5], iC4, new char[iC4]);
                int i41 = cK968.K[1];
                if (((i41 * (i41 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (mS((-368121666) + cK968.K[6], cK968.K[5] - 1168746764, ((cK968.K[5] ^ 211) + 1000) ^ 1168708167).equals(strA8)) {
                i16 = iC3 + (cK968.K[1] ^ 740172621);
                int i42 = cK968.K[1];
                if (((i42 * (i42 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                ch chVarA = a(chVarArr, strA8, iC3 + (cK968.K[11] ^ 790946943), c(iC3 + (-1318588710) + cK968.K[2]), cArr, ((cK968.K[12] + 867) ^ 979) - 1055415027, (ct[]) null);
                if (chVarA != null) {
                    chVarA.b = chVar;
                    chVar = chVarA;
                }
            }
            iC3 += (((cK968.K[1] ^ 190) + 944) ^ 740173731) + c(iC3 + (((cK968.K[8] ^ 210) + 669) ^ 406611775));
            iA7--;
            int i43 = cK968.K[1];
            if (((i43 * (i43 + 1)) & 1) != 0) {
                throw null;
            }
        }
        clVar.visit(c(((cK968.K[15] + 270) ^ 378) - 503730485), iA2, strB3, strA3, str, strArr2);
        if (i27 == 0 && (strA4 != null || strA5 != null)) {
            clVar.visitSource(strA4, strA5);
        }
        if (strB4 != null) {
            clVar.visitOuterClass(strB4, strA6, strA7);
        }
        int i44 = (-1168746790) + cK968.K[5];
        while (i44 >= 0) {
            if (i44 == 0) {
                i12 = i16;
                int i45 = cK968.K[1];
                if (((i45 * (i45 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i12 = i15;
            }
            int i46 = i12;
            if (i12 != 0) {
                int iA9 = a(i46);
                int iA10 = i46 + 2;
                while (iA9 > 0) {
                    int i47 = iA10 + (cK968.K[0] ^ 1240755224);
                    ?? r3 = ((cK968.K[12] + 489) ^ 949) - 1055413265;
                    String strA9 = a(iA10, cArr);
                    if (i44 != 0) {
                        i13 = cK968.K[13] ^ 570463774;
                        int i48 = cK968.K[1];
                        if (((i48 * (i48 + 1)) & 1) != 0) {
                            z3 = i13;
                            throw null;
                        }
                    } else {
                        z3 = (-1518186691) + cK968.K[9];
                    }
                    z3 = i13;
                    iA10 = a(i47, cArr, (boolean) r3, clVar.visitAnnotation(strA9, z3));
                    iA9--;
                    int i49 = cK968.K[1];
                    if (((i49 * (i49 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
            i44--;
            int i50 = cK968.K[1];
            if (((i50 * (i50 + 1)) & 1) != 0) {
                throw null;
            }
        }
        while (chVar != null) {
            ch chVar2 = chVar.b;
            chVar.b = null;
            clVar.visitAttribute(chVar);
            chVar = chVar2;
            int i51 = cK968.K[1];
            if (((i51 * (i51 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (i20 != 0) {
            int iA11 = a(i20);
            int i52 = i20 + 2;
            while (iA11 > 0) {
                if (a(i52) == 0) {
                    strB = null;
                    int i53 = cK968.K[1];
                    if (((i53 * (i53 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    strB = b(i52, cArr);
                }
                if (a(i52 + (((cK968.K[11] + 676) ^ 182) - 790947753)) == 0) {
                    strB2 = null;
                    int i54 = cK968.K[1];
                    if (((i54 * (i54 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    strB2 = b(i52 + (((cK968.K[1] + 674) ^ 554) - 740173765), cArr);
                }
                if (a(i52 + (((cK968.K[14] + 175) ^ 988) - 586649027)) == 0) {
                    strA2 = null;
                    int i55 = cK968.K[1];
                    if (((i55 * (i55 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    strA2 = a(i52 + (cK968.K[6] - 368121808), cArr);
                }
                clVar.visitInnerClass(strB, strB2, strA2, a(i52 + (cK968.K[14] - 586648934)));
                i52 += 8;
                iA11--;
                int i56 = cK968.K[1];
                if (((i56 * (i56 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        int iA12 = a(i21);
        int iC5 = i21 + 2;
        while (iA12 > 0) {
            int iA13 = a(iC5);
            String strA10 = a(iC5 + (((cK968.K[13] ^ 588) + 511) ^ 570463824), cArr);
            String strA11 = a(iC5 + (cK968.K[15] ^ 503729969), cArr);
            int iA14 = (-368121812) + cK968.K[6];
            String strA12 = null;
            int i57 = cK968.K[9] ^ 1518186691;
            int i58 = (-903688166) + cK968.K[4];
            ch chVar3 = null;
            int iA15 = a(iC5 + (-570463769) + cK968.K[13]);
            iC5 += 8;
            while (iA15 > 0) {
                String strA13 = a(iC5, cArr);
                if (mS(cK968.K[10] ^ 221371885, cK968.K[9] ^ 1518186702, cK968.K[7] ^ 249650181).equals(strA13)) {
                    iA14 = a(iC5 + (cK968.K[5] ^ 1168746785));
                    int i59 = cK968.K[1];
                    if (((i59 * (i59 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (mS(((cK968.K[11] ^ 816) + 132) ^ 790947716, ((cK968.K[5] ^ 761) + 817) ^ 1168748294, cK968.K[11] - 790905025).equals(strA13)) {
                    strA12 = a(iC5 + (cK968.K[8] - 406611052), cArr);
                    int i60 = cK968.K[1];
                    if (((i60 * (i60 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (mS((-1055413587) + cK968.K[12], cK968.K[6] ^ 368121822, (-570416490) + cK968.K[13]).equals(strA13)) {
                    iA13 |= ((cK968.K[11] ^ 187) + 807) ^ 791078889;
                    int i61 = cK968.K[1];
                    if (((i61 * (i61 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (mS(cK968.K[12] - 1055413577, ((cK968.K[11] ^ 453) + 138) ^ 790947407, (-570416395) + cK968.K[13]).equals(strA13)) {
                    iA13 |= ((cK968.K[13] + 726) ^ 591) - 570460858;
                    int i62 = cK968.K[1];
                    if (((i62 * (i62 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (mS(((cK968.K[2] + 620) ^ 883) - 1318588565, cK968.K[8] - 406611033, cK968.K[2] ^ 1318630429).equals(strA13)) {
                    i57 = iC5 + (((cK968.K[8] + 48) ^ 190) - 406610966);
                    int i63 = cK968.K[1];
                    if (((i63 * (i63 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (mS((-1168746645) + cK968.K[5], ((cK968.K[11] ^ 914) + 634) ^ 790948478, cK968.K[0] - 1240706175).equals(strA13)) {
                    i58 = iC5 + (((cK968.K[1] + 985) ^ 675) - 740173185);
                    int i64 = cK968.K[1];
                    if (((i64 * (i64 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    ch chVarA2 = a(chVarArr, strA13, iC5 + (((cK968.K[2] ^ 956) + 614) ^ 1318589692), c(iC5 + (cK968.K[6] ^ 368121814)), cArr, cK968.K[13] ^ (-570463776), (ct[]) null);
                    if (chVarA2 != null) {
                        chVarA2.b = chVar3;
                        chVar3 = chVarA2;
                    }
                }
                iC5 += (((cK968.K[5] ^ 689) + 519) ^ 1168747931) + c(iC5 + (-1240755224) + cK968.K[0]);
                iA15--;
                int i65 = cK968.K[1];
                if (((i65 * (i65 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int i66 = iA13;
            String str2 = strA12;
            if (iA14 == 0) {
                objC = null;
                int i67 = cK968.K[1];
                if (((i67 * (i67 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                objC = c(iA14, cArr);
            }
            co coVarVisitField = clVar.visitField(i66, strA10, strA11, str2, objC);
            if (coVarVisitField != null) {
                int i68 = cK968.K[9] - 1518186690;
                while (i68 >= 0) {
                    if (i68 == 0) {
                        i10 = i58;
                        int i69 = cK968.K[1];
                        if (((i69 * (i69 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        i10 = i57;
                    }
                    int i70 = i10;
                    if (i10 != 0) {
                        int iA16 = a(i70);
                        int iA17 = i70 + 2;
                        while (iA16 > 0) {
                            int i71 = iA17 + (((cK968.K[2] + 742) ^ 138) - 1318589570);
                            ?? r4 = (-1518186690) + cK968.K[9];
                            String strA14 = a(iA17, cArr);
                            if (i68 != 0) {
                                i11 = ((cK968.K[8] + 772) ^ 387) - 406611700;
                                int i72 = cK968.K[1];
                                if (((i72 * (i72 + 1)) & 1) != 0) {
                                    z2 = i11;
                                    throw null;
                                }
                            } else {
                                z2 = ((cK968.K[10] ^ 8) + 57) ^ 221371777;
                            }
                            z2 = i11;
                            iA17 = a(i71, cArr, (boolean) r4, coVarVisitField.a(strA14, z2));
                            iA16--;
                            int i73 = cK968.K[1];
                            if (((i73 * (i73 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                    i68--;
                    int i74 = cK968.K[1];
                    if (((i74 * (i74 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                while (chVar3 != null) {
                    ch chVar4 = chVar3.b;
                    chVar3.b = null;
                    coVarVisitField.a(chVar3);
                    chVar3 = chVar4;
                    int i75 = cK968.K[1];
                    if (((i75 * (i75 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
            iA12--;
            int i76 = cK968.K[1];
            if (((i76 * (i76 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int iA18 = a(iC5);
        int i77 = iC5 + 2;
        while (iA18 > 0) {
            int iA19 = a(i77);
            String strA15 = a(i77 + (((cK968.K[12] + 843) ^ 814) - 1055414821), cArr);
            String strA16 = a(i77 + (((cK968.K[5] + 225) ^ 558) - 1168746530), cArr);
            String strA17 = null;
            int i78 = (-903688166) + cK968.K[4];
            int i79 = ((cK968.K[15] ^ 707) + 213) ^ 503729867;
            int i80 = cK968.K[1] - 740172619;
            int i81 = cK968.K[6] - 368121812;
            int i82 = cK968.K[8] - 406611058;
            ch chVar5 = null;
            int i83 = ((cK968.K[9] ^ 766) + 227) ^ 1518187296;
            int i84 = cK968.K[9] ^ 1518186691;
            int iA20 = a(i77 + (-570463769) + cK968.K[13]);
            i77 += 8;
            while (iA20 > 0) {
                String strA18 = a(i77, cArr);
                int iC6 = c(i77 + (-586648938) + cK968.K[14]);
                int i85 = i77 + 6;
                if (mS((-1168746605) + cK968.K[5], ((cK968.K[10] ^ 166) + 589) ^ 221372471, cK968.K[1] - 740126621).equals(strA18)) {
                    if (i25 == 0) {
                        i83 = i85;
                        int i86 = cK968.K[1];
                        if (((i86 * (i86 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                } else if (mS(cK968.K[14] ^ 586649042, cK968.K[9] - 1518186681, cK968.K[9] ^ 1518142583).equals(strA18)) {
                    i84 = i85;
                    int i87 = cK968.K[1];
                    if (((i87 * (i87 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (mS((-1318588639) + cK968.K[2], cK968.K[15] ^ 503729980, ((cK968.K[9] ^ 56) + 877) ^ 1518147536).equals(strA18)) {
                    strA17 = a(i85, cArr);
                    int i88 = cK968.K[1];
                    if (((i88 * (i88 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (mS((-406610951) + cK968.K[8], cK968.K[1] ^ 740172609, cK968.K[7] - 249640136).equals(strA18)) {
                    iA19 |= ((cK968.K[2] + 979) ^ 834) - 1318459321;
                    int i89 = cK968.K[1];
                    if (((i89 * (i89 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (mS((-790946855) + cK968.K[11], cK968.K[10] - 221371687, (-1168704498) + cK968.K[5]).equals(strA18)) {
                    i78 = i85;
                    int i90 = cK968.K[1];
                    if (((i90 * (i90 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (mS(((cK968.K[8] + 209) ^ 95) - 406611028, cK968.K[8] - 406611041, cK968.K[2] ^ 1318627203).equals(strA18)) {
                    i80 = i85;
                    int i91 = cK968.K[1];
                    if (((i91 * (i91 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (mS(((cK968.K[11] + 194) ^ 96) - 790947046, cK968.K[7] ^ 249687412, ((cK968.K[5] + 135) ^ 754) - 1168699976).equals(strA18)) {
                    iA19 |= ((cK968.K[12] ^ 712) + 409) ^ 1055410447;
                    int i92 = cK968.K[1];
                    if (((i92 * (i92 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (mS(((cK968.K[4] ^ 380) + 542) ^ 903688234, cK968.K[9] ^ 1518186712, ((cK968.K[8] + 392) ^ 986) - 406562437).equals(strA18)) {
                    i79 = i85;
                    int i93 = cK968.K[1];
                    if (((i93 * (i93 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (mS(((cK968.K[4] + 653) ^ 202) - 903688672, cK968.K[11] - 790946903, ((cK968.K[6] + 361) ^ 319) - 368086687).equals(strA18)) {
                    i81 = i85;
                    int i94 = cK968.K[1];
                    if (((i94 * (i94 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (mS(cK968.K[4] - 903687915, (-249687385) + cK968.K[7], cK968.K[6] ^ 368155047).equals(strA18)) {
                    i82 = i85;
                    int i95 = cK968.K[1];
                    if (((i95 * (i95 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    ch chVarA3 = a(chVarArr, strA18, i85, iC6, cArr, cK968.K[9] - 1518186692, (ct[]) null);
                    if (chVarA3 != null) {
                        chVarA3.b = chVar5;
                        chVar5 = chVarA3;
                    }
                }
                i77 = i85 + iC6;
                iA20--;
                int i96 = cK968.K[1];
                if (((i96 * (i96 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            if (i84 == 0) {
                strArr = null;
                int i97 = cK968.K[1];
                if (((i97 * (i97 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                strArr = new String[a(i84)];
                int i98 = i84 + 2;
                int i99 = ((cK968.K[2] ^ 609) + 498) ^ 1318589755;
                while (i99 < strArr.length) {
                    strArr[i99] = b(i98, cArr);
                    i98 += 2;
                    i99++;
                    int i100 = cK968.K[1];
                    if (((i100 * (i100 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
            MethodVisitor methodVisitorVisitMethod = clVar.visitMethod(iA19, strA15, strA16, strA17, strArr);
            if (methodVisitorVisitMethod != null) {
                if (i80 != 0) {
                    AnnotationVisitor annotationVisitorVisitAnnotationDefault = methodVisitorVisitMethod.visitAnnotationDefault();
                    a(i80, cArr, (String) null, annotationVisitorVisitAnnotationDefault);
                    if (annotationVisitorVisitAnnotationDefault != null) {
                        annotationVisitorVisitAnnotationDefault.a();
                    }
                }
                int i101 = ((cK968.K[8] ^ 600) + 747) ^ 406612244;
                while (i101 >= 0) {
                    if (i101 == 0) {
                        i8 = i79;
                        int i102 = cK968.K[1];
                        if (((i102 * (i102 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        i8 = i78;
                    }
                    int i103 = i8;
                    if (i8 != 0) {
                        int iA21 = a(i103);
                        int iA22 = i103 + 2;
                        while (iA21 > 0) {
                            int i104 = iA22 + (cK968.K[10] - 221371710);
                            ?? r5 = (-1168746790) + cK968.K[5];
                            String strA19 = a(iA22, cArr);
                            if (i101 != 0) {
                                i9 = ((cK968.K[10] ^ 481) + 66) ^ 221371618;
                                int i105 = cK968.K[1];
                                if (((i105 * (i105 + 1)) & 1) != 0) {
                                    z = i9;
                                    throw null;
                                }
                            } else {
                                z = (-503729973) + cK968.K[15];
                            }
                            z = i9;
                            iA22 = a(i104, cArr, (boolean) r5, methodVisitorVisitMethod.visitAnnotation(strA19, z));
                            iA21--;
                            int i106 = cK968.K[1];
                            if (((i106 * (i106 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                    i101--;
                    int i107 = cK968.K[1];
                    if (((i107 * (i107 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                if (i81 != 0) {
                    a(i81, strA16, cArr, (boolean) (((cK968.K[8] + 466) ^ 149) - 406611664), methodVisitorVisitMethod);
                }
                if (i82 != 0) {
                    a(i82, strA16, cArr, (boolean) (cK968.K[4] - 903688166), methodVisitorVisitMethod);
                }
                while (chVar5 != null) {
                    ch chVar6 = chVar5.b;
                    chVar5.b = null;
                    methodVisitorVisitMethod.visitAttribute(chVar5);
                    chVar5 = chVar6;
                    int i108 = cK968.K[1];
                    if (((i108 * (i108 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
            if (methodVisitorVisitMethod != null && i83 != 0) {
                int iA23 = a(i83);
                int iA24 = a(i83 + (((cK968.K[10] ^ 717) + 402) ^ 221372701));
                int iC7 = c(i83 + (cK968.K[9] - 1518186687));
                int i109 = i83 + 8;
                int i110 = i109 + iC7;
                methodVisitorVisitMethod.visitCode();
                ct[] ctVarArr = new ct[iC7 + (((cK968.K[11] ^ 714) + 722) ^ 790948231)];
                a(iC7 + (((cK968.K[11] ^ 17) + 604) ^ 790947525), ctVarArr);
                while (i109 < i110) {
                    int i111 = i109 - i109;
                    switch (cm.a[bArr[i109] & ((-406610803) + cK968.K[8])]) {
                        case 0:
                        case 4:
                            i109++;
                            int i112 = cK968.K[1];
                            if (((i112 * (i112 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 1:
                        case 3:
                        case 10:
                            i109 += 2;
                            int i113 = cK968.K[1];
                            if (((i113 * (i113 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 2:
                        case 5:
                        case 6:
                        case 11:
                        case 12:
                            i109 += 3;
                            int i114 = cK968.K[1];
                            if (((i114 * (i114 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 7:
                            i109 += 5;
                            int i115 = cK968.K[1];
                            if (((i115 * (i115 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 8:
                            a(i111 + b(i109 + (((cK968.K[1] + 151) ^ 971) - 740171816)), ctVarArr);
                            i109 += 3;
                            int i116 = cK968.K[1];
                            if (((i116 * (i116 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 9:
                            a(i111 + c(i109 + (cK968.K[10] ^ 221371713)), ctVarArr);
                            i109 += 5;
                            int i117 = cK968.K[1];
                            if (((i117 * (i117 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 13:
                            int i118 = (i109 + (((cK968.K[13] ^ 820) + 234) ^ 570463761)) - (i111 & (((cK968.K[5] ^ 722) + 958) ^ 1168748464));
                            a(i111 + c(i118), ctVarArr);
                            int iC8 = (c(i118 + ((-1055413686) + cK968.K[12])) - c(i118 + (cK968.K[4] ^ 903688162))) + (((cK968.K[8] ^ 726) + 52) ^ 406611673);
                            i109 = i118 + 12;
                            while (iC8 > 0) {
                                a(i111 + c(i109), ctVarArr);
                                i109 += 4;
                                iC8--;
                                int i119 = cK968.K[1];
                                if (((i119 * (i119 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                            int i120 = cK968.K[1];
                            if (((i120 * (i120 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 14:
                            int i121 = (i109 + (cK968.K[15] ^ 503729969)) - (i111 & (((cK968.K[15] + 339) ^ 343) - 503730652));
                            a(i111 + c(i121), ctVarArr);
                            int iC9 = c(i121 + (((cK968.K[13] ^ 183) + 231) ^ 570464139));
                            i109 = i121 + 8;
                            while (iC9 > 0) {
                                a(i111 + c(i109 + (cK968.K[5] ^ 1168746787)), ctVarArr);
                                i109 += 8;
                                iC9--;
                                int i122 = cK968.K[1];
                                if (((i122 * (i122 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                            int i123 = cK968.K[1];
                            if (((i123 * (i123 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 15:
                        default:
                            i109 += 4;
                            int i124 = cK968.K[1];
                            if (((i124 * (i124 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 16:
                            if ((bArr[i109 + (cK968.K[13] ^ 570463774)] & ((-368121557) + cK968.K[6])) != (-1518186559) + cK968.K[9]) {
                                i109 += 4;
                                int i125 = cK968.K[1];
                                if (((i125 * (i125 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                i109 += 6;
                                int i126 = cK968.K[1];
                                if (((i126 * (i126 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                            break;
                    }
                }
                int iA25 = a(i109);
                int i127 = i109 + 2;
                while (iA25 > 0) {
                    ct ctVarA = a(a(i127), ctVarArr);
                    ct ctVarA2 = a(a(i127 + (((cK968.K[14] ^ 311) + 387) ^ 586649052)), ctVarArr);
                    ct ctVarA3 = a(a(i127 + (cK968.K[9] - 1518186687)), ctVarArr);
                    int iA26 = a(i127 + (cK968.K[2] ^ 1318588718));
                    if (iA26 == 0) {
                        methodVisitorVisitMethod.visitTryCatchBlock(ctVarA, ctVarA2, ctVarA3, (String) null);
                        int i128 = cK968.K[1];
                        if (((i128 * (i128 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        methodVisitorVisitMethod.visitTryCatchBlock(ctVarA, ctVarA2, ctVarA3, a(this.b[iA26], cArr));
                    }
                    i127 += 8;
                    iA25--;
                    int i129 = cK968.K[1];
                    if (((i129 * (i129 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                int i130 = cK968.K[6] ^ 368121812;
                int i131 = (-1240755226) + cK968.K[0];
                int iA27 = cK968.K[6] - 368121812;
                int iA28 = cK968.K[1] - 740172619;
                int i132 = cK968.K[1] - 740172619;
                int i133 = ((cK968.K[14] ^ 612) + 549) ^ 586649901;
                int i134 = ((cK968.K[9] + 589) ^ 558) - 1518186814;
                int i135 = cK968.K[1] - 740172619;
                int i136 = cK968.K[6] - 368121812;
                Object[] objArr = null;
                Object[] objArr2 = null;
                int i137 = ((cK968.K[8] ^ 45) + 650) ^ 406611688;
                int iA29 = a(i127);
                int iC10 = i127 + 2;
                while (iA29 > 0) {
                    String strA20 = a(iC10, cArr);
                    if (mS(cK968.K[9] - 1518186404, ((cK968.K[14] ^ 517) + 171) ^ 586649606, (-1318555351) + cK968.K[2]).equals(strA20)) {
                        if (i27 == 0) {
                            i130 = iC10 + (((cK968.K[15] ^ 957) + 544) ^ 503729838);
                            int iA30 = a(iC10 + (((cK968.K[1] + 778) ^ 646) - 740173005));
                            int i138 = iC10 + (((cK968.K[10] + 573) ^ 425) - 221372108);
                            while (iA30 > 0) {
                                int iA31 = a(i138);
                                if (ctVarArr[iA31] == null) {
                                    a(iA31, ctVarArr).a |= ((cK968.K[0] + 283) ^ 90) - 1240755566;
                                }
                                int iA32 = iA31 + a(i138 + (((cK968.K[6] ^ 44) + 534) ^ 368122380));
                                if (ctVarArr[iA32] == null) {
                                    a(iA32, ctVarArr).a |= cK968.K[8] ^ 406611059;
                                }
                                i138 += 10;
                                iA30--;
                                int i139 = cK968.K[1];
                                if (((i139 * (i139 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                        }
                    } else if (mS(((cK968.K[13] + 799) ^ 683) - 570464868, ((cK968.K[8] ^ 504) + 630) ^ 406611990, (-1318554609) + cK968.K[2]).equals(strA20)) {
                        i131 = iC10 + (((cK968.K[2] + 974) ^ 376) - 1318589832);
                        int i140 = cK968.K[1];
                        if (((i140 * (i140 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (mS(((cK968.K[11] + 823) ^ 263) - 790947184, cK968.K[6] - 368121797, cK968.K[14] ^ 586618252).equals(strA20)) {
                        if (i27 == 0) {
                            int iA33 = a(iC10 + (cK968.K[14] - 586648934));
                            int i141 = iC10 + (((cK968.K[2] + 400) ^ 923) - 1318588699);
                            while (iA33 > 0) {
                                int iA34 = a(i141);
                                if (ctVarArr[iA34] == null) {
                                    a(iA34, ctVarArr).a |= ((cK968.K[2] + 795) ^ 392) - 1318589898;
                                }
                                ctVarArr[iA34].b = a(i141 + (((cK968.K[4] + 447) ^ 960) - 903688803));
                                i141 += 4;
                                iA33--;
                                int i142 = cK968.K[1];
                                if (((i142 * (i142 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                        }
                    } else if (mS(((cK968.K[14] + 908) ^ 928) - 586650114, ((cK968.K[14] ^ 789) + 579) ^ 586649777, cK968.K[7] ^ 249657240).equals(strA20)) {
                        if ((i & ((-903688162) + cK968.K[4])) == 0) {
                            iA27 = iC10 + (cK968.K[2] - 1318588704);
                            iA28 = a(iC10 + (((cK968.K[10] ^ 222) + 36) ^ 221371844));
                            int i143 = cK968.K[1];
                            if (((i143 * (i143 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    } else if (mS((-221371357) + cK968.K[10], ((cK968.K[9] ^ 699) + 268) ^ 1518187404, ((cK968.K[11] ^ 188) + 101) ^ 790920781).equals(strA20) && (i & ((-406611054) + cK968.K[8])) == 0) {
                        iA27 = iC10 + (((cK968.K[11] + 112) ^ 733) - 790947372);
                        iA28 = a(iC10 + (((cK968.K[3] + 424) ^ 72) - 954838939));
                        i137 = (-1518186691) + cK968.K[9];
                    }
                    iC10 += (((cK968.K[14] ^ 187) + 432) ^ 586649473) + c(iC10 + (cK968.K[15] ^ 503729975));
                    iA29--;
                    int i144 = cK968.K[1];
                    if (((i144 * (i144 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                if (iA27 != 0) {
                    objArr = new Object[iA24];
                    objArr2 = new Object[iA23];
                    if (i29 != 0) {
                        int i145 = cK968.K[2] ^ 1318588712;
                        if ((iA19 & ((-1168746783) + cK968.K[5])) == 0) {
                            if (mS(cK968.K[13] - 570463412, ((cK968.K[10] ^ 57) + 669) ^ 221372432, ((cK968.K[3] + 796) ^ 588) - 954799784).equals(strA15)) {
                                i145++;
                                objArr[cK968.K[10] - 221371712] = Opcodes.g;
                                int i146 = cK968.K[1];
                                if (((i146 * (i146 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                i145++;
                                objArr[((cK968.K[5] + 282) ^ 21) - 1168747092] = b(this.e + (-368121810) + cK968.K[6], cArr);
                            }
                        }
                        int i147 = ((cK968.K[10] + 50) ^ 826) - 221371975;
                        while (true) {
                            int i148 = i147;
                            int i149 = i147;
                            i147++;
                            switch (strA16.charAt(i149)) {
                                case 'B':
                                case 'C':
                                case 'I':
                                case 'S':
                                case 'Z':
                                    int i150 = i145;
                                    i145++;
                                    objArr[i150] = Opcodes.b;
                                    int i151 = cK968.K[1];
                                    if (((i151 * (i151 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    i7 = cK968.K[1];
                                    if (((i7 * (i7 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    break;
                                case 'D':
                                    int i152 = i145;
                                    i145++;
                                    objArr[i152] = Opcodes.d;
                                    int i153 = cK968.K[1];
                                    if (((i153 * (i153 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    i7 = cK968.K[1];
                                    if (((i7 * (i7 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    break;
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
                                case 'V':
                                case 'W':
                                case 'X':
                                case 'Y':
                                default:
                                    i134 = i145;
                                    int i154 = cK968.K[1];
                                    if (((i154 * (i154 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    break;
                                case 'F':
                                    int i155 = i145;
                                    i145++;
                                    objArr[i155] = Opcodes.c;
                                    int i156 = cK968.K[1];
                                    if (((i156 * (i156 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    i7 = cK968.K[1];
                                    if (((i7 * (i7 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    break;
                                case 'J':
                                    int i157 = i145;
                                    i145++;
                                    objArr[i157] = Opcodes.e;
                                    int i158 = cK968.K[1];
                                    if (((i158 * (i158 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    i7 = cK968.K[1];
                                    if (((i7 * (i7 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    break;
                                case 'L':
                                    while (strA16.charAt(i147) != (((cK968.K[9] ^ 472) + 551) ^ 1518187385)) {
                                        i147++;
                                        int i159 = cK968.K[1];
                                        if (((i159 * (i159 + 1)) & 1) != 0) {
                                            throw null;
                                        }
                                    }
                                    int i160 = i145;
                                    i145++;
                                    int i161 = i147;
                                    i147++;
                                    objArr[i160] = strA16.substring(i148 + (-790946936) + cK968.K[11], i161);
                                    int i162 = cK968.K[1];
                                    if (((i162 * (i162 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    i7 = cK968.K[1];
                                    if (((i7 * (i7 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    break;
                                case '[':
                                    while (strA16.charAt(i147) == (cK968.K[10] ^ 221371675)) {
                                        i147++;
                                        int i163 = cK968.K[1];
                                        if (((i163 * (i163 + 1)) & 1) != 0) {
                                            throw null;
                                        }
                                    }
                                    if (strA16.charAt(i147) == (((cK968.K[3] ^ 346) + 619) ^ 954839498)) {
                                        i147++;
                                        while (strA16.charAt(i147) != (-954838534) + cK968.K[3]) {
                                            i147++;
                                            int i164 = cK968.K[1];
                                            if (((i164 * (i164 + 1)) & 1) != 0) {
                                                throw null;
                                            }
                                        }
                                    }
                                    int i165 = i145;
                                    i145++;
                                    i147++;
                                    objArr[i165] = strA16.substring(i148, i147);
                                    i7 = cK968.K[1];
                                    if (((i7 * (i7 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    break;
                            }
                        }
                    }
                    i133 = ((cK968.K[7] ^ 305) + 556) ^ (-249687673);
                }
                int i166 = i109;
                while (i166 < i110) {
                    int i167 = i166 - i109;
                    ct ctVar = ctVarArr[i167];
                    if (ctVar != null) {
                        methodVisitorVisitMethod.visitLabel(ctVar);
                        if (i27 == 0 && ctVar.b > 0) {
                            methodVisitorVisitMethod.visitLineNumber(ctVar.b, ctVar);
                        }
                    }
                    while (objArr != null && (i133 == i167 || i133 == ((cK968.K[9] + 791) ^ 989) - 1518186504)) {
                        if (i137 == 0 || i29 != 0) {
                            methodVisitorVisitMethod.visitFrame(((cK968.K[6] ^ 249) + 981) ^ (-368122627), i134, objArr, i136, objArr2);
                        } else if (i133 != ((cK968.K[2] + 629) ^ 789) - 1318588553) {
                            methodVisitorVisitMethod.visitFrame(i132, i135, objArr, i136, objArr2);
                            int i168 = cK968.K[1];
                            if (((i168 * (i168 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        if (iA28 > 0) {
                            if (i137 != 0) {
                                int i169 = iA27;
                                iA27++;
                                i5 = bArr[i169] & (cK968.K[4] - 903687911);
                                int i170 = cK968.K[1];
                                if (((i170 * (i170 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                i5 = ((cK968.K[14] ^ 779) + 550) ^ 586649714;
                                i133 = ((cK968.K[6] ^ 157) + 317) ^ (-368121991);
                            }
                            i135 = (-586648940) + cK968.K[14];
                            if (i5 < cK968.K[7] - 249687357) {
                                iA = i5;
                                i132 = cK968.K[5] - 1168746788;
                                i136 = ((cK968.K[6] ^ 213) + 484) ^ 368122085;
                                int i171 = cK968.K[1];
                                if (((i171 * (i171 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else if (i5 < (cK968.K[0] ^ 1240755354)) {
                                iA = i5 - ((-503729909) + cK968.K[15]);
                                iA27 = a(objArr2, cK968.K[6] ^ 368121812, iA27, cArr, ctVarArr);
                                i132 = (-1318588708) + cK968.K[2];
                                i136 = cK968.K[0] ^ 1240755227;
                                int i172 = cK968.K[1];
                                if (((i172 * (i172 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                iA = a(iA27);
                                iA27 += 2;
                                if (i5 == cK968.K[9] - 1518186444) {
                                    iA27 = a(objArr2, cK968.K[4] ^ 903688166, iA27, cArr, ctVarArr);
                                    i132 = ((cK968.K[3] ^ 686) + 537) ^ 954838796;
                                    i136 = (-406611057) + cK968.K[8];
                                    int i173 = cK968.K[1];
                                    if (((i173 * (i173 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } else if (i5 >= (-1240754978) + cK968.K[0] && i5 < (((cK968.K[10] ^ 581) + 170) ^ 221372244)) {
                                    i132 = (-503729971) + cK968.K[15];
                                    i135 = (cK968.K[13] - 570463524) - i5;
                                    i134 -= i135;
                                    i136 = ((cK968.K[1] ^ 368) + 483) ^ 740172830;
                                    int i174 = cK968.K[1];
                                    if (((i174 * (i174 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } else if (i5 == (-790946686) + cK968.K[11]) {
                                    i132 = (-1518186688) + cK968.K[9];
                                    i136 = (-406611058) + cK968.K[8];
                                    int i175 = cK968.K[1];
                                    if (((i175 * (i175 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } else if (i5 < (cK968.K[5] ^ 1168746968)) {
                                    if (i29 != 0) {
                                        i6 = i134;
                                        int i176 = cK968.K[1];
                                        if (((i176 * (i176 + 1)) & 1) != 0) {
                                            throw null;
                                        }
                                    } else {
                                        i6 = cK968.K[12] - 1055413694;
                                    }
                                    int i177 = i6;
                                    int i178 = i5 - (((cK968.K[10] + 661) ^ 442) - 221371764);
                                    while (i178 > 0) {
                                        int i179 = i177;
                                        i177++;
                                        iA27 = a(objArr, i179, iA27, cArr, ctVarArr);
                                        i178--;
                                        int i180 = cK968.K[1];
                                        if (((i180 * (i180 + 1)) & 1) != 0) {
                                            throw null;
                                        }
                                    }
                                    i132 = ((cK968.K[9] ^ 227) + 656) ^ 1518187185;
                                    i135 = i5 - (cK968.K[15] ^ 503730126);
                                    i134 += i135;
                                    i136 = ((cK968.K[13] ^ 698) + 854) ^ 570464251;
                                    int i181 = cK968.K[1];
                                    if (((i181 * (i181 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } else {
                                    i132 = ((cK968.K[9] + 556) ^ 72) - 1518187175;
                                    int iA35 = a(iA27);
                                    i134 = iA35;
                                    i135 = iA35;
                                    int i182 = iA35;
                                    int iA36 = iA27 + 2;
                                    int i183 = (-1240755226) + cK968.K[0];
                                    while (i182 > 0) {
                                        int i184 = i183;
                                        i183++;
                                        iA36 = a(objArr, i184, iA36, cArr, ctVarArr);
                                        i182--;
                                        int i185 = cK968.K[1];
                                        if (((i185 * (i185 + 1)) & 1) != 0) {
                                            throw null;
                                        }
                                    }
                                    int iA37 = a(iA36);
                                    i136 = iA37;
                                    int i186 = iA37;
                                    iA27 = iA36 + 2;
                                    int i187 = (-790946937) + cK968.K[11];
                                    while (i186 > 0) {
                                        int i188 = i187;
                                        i187++;
                                        iA27 = a(objArr2, i188, iA27, cArr, ctVarArr);
                                        i186--;
                                        int i189 = cK968.K[1];
                                        if (((i189 * (i189 + 1)) & 1) != 0) {
                                            throw null;
                                        }
                                    }
                                }
                            }
                            int i190 = i133 + iA + (((cK968.K[13] + 221) ^ 210) - 570463789);
                            i133 = i190;
                            a(i190, ctVarArr);
                            iA28--;
                            int i191 = cK968.K[1];
                            if (((i191 * (i191 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            objArr = null;
                            int i192 = cK968.K[1];
                            if (((i192 * (i192 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                    int i193 = bArr[i166] & (((cK968.K[12] + 242) ^ 1) - 1055413682);
                    switch (cm.a[i193]) {
                        case 0:
                            methodVisitorVisitMethod.visitInsn(i193);
                            i166++;
                            int i194 = cK968.K[1];
                            if (((i194 * (i194 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 1:
                            methodVisitorVisitMethod.visitIntInsn(i193, bArr[i166 + (-790946936) + cK968.K[11]]);
                            i166 += 2;
                            int i195 = cK968.K[1];
                            if (((i195 * (i195 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 2:
                            methodVisitorVisitMethod.visitIntInsn(i193, b(i166 + (cK968.K[0] - 1240755225)));
                            i166 += 3;
                            int i196 = cK968.K[1];
                            if (((i196 * (i196 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 3:
                            methodVisitorVisitMethod.visitVarInsn(i193, bArr[i166 + (cK968.K[10] ^ 221371713)] & (((cK968.K[13] + 481) ^ 740) - 570464741));
                            i166 += 2;
                            int i197 = cK968.K[1];
                            if (((i197 * (i197 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 4:
                            if (i193 > cK968.K[8] - 406611004) {
                                int i198 = i193 - 59;
                                methodVisitorVisitMethod.visitVarInsn((cK968.K[13] ^ 570463785) + (i198 >> (((cK968.K[6] + 392) ^ 486) - 368122040)), i198 & (cK968.K[15] - 503729970));
                                int i199 = cK968.K[1];
                                if (((i199 * (i199 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                int i200 = i193 - 26;
                                methodVisitorVisitMethod.visitVarInsn((((cK968.K[1] + 254) ^ 372) - 740173096) + (i200 >> (((cK968.K[5] ^ 647) + 51) ^ 1168747473)), i200 & (cK968.K[12] ^ 1055413693));
                            }
                            i166++;
                            int i201 = cK968.K[1];
                            if (((i201 * (i201 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 5:
                            methodVisitorVisitMethod.visitTypeInsn(i193, b(i166 + (cK968.K[7] - 249687420), cArr));
                            i166 += 3;
                            int i202 = cK968.K[1];
                            if (((i202 * (i202 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 6:
                        case 7:
                            int i203 = this.b[a(i166 + (((cK968.K[12] ^ 930) + 907) ^ 1055414694))];
                            String strB5 = b(i203, cArr);
                            int i204 = this.b[a(i203 + (-249687419) + cK968.K[7])];
                            String strA21 = a(i204, cArr);
                            String strA22 = a(i204 + (cK968.K[4] - 903688164), cArr);
                            if (i193 < (((cK968.K[11] ^ 504) + 100) ^ 790947155)) {
                                methodVisitorVisitMethod.visitFieldInsn(i193, strB5, strA21, strA22);
                                int i205 = cK968.K[1];
                                if (((i205 * (i205 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                methodVisitorVisitMethod.visitMethodInsn(i193, strB5, strA21, strA22);
                            }
                            if (i193 != cK968.K[5] - 1168746606) {
                                i166 += 3;
                                int i206 = cK968.K[1];
                                if (((i206 * (i206 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                i166 += 5;
                                int i207 = cK968.K[1];
                                if (((i207 * (i207 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                            break;
                        case 8:
                            methodVisitorVisitMethod.visitJumpInsn(i193, ctVarArr[i167 + b(i166 + (((cK968.K[5] + 757) ^ 586) - 1168748117))]);
                            i166 += 3;
                            int i208 = cK968.K[1];
                            if (((i208 * (i208 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 9:
                            methodVisitorVisitMethod.visitJumpInsn(i193 - (((cK968.K[11] ^ 723) + 493) ^ 790948022), ctVarArr[i167 + c(i166 + (((cK968.K[4] + 393) ^ 83) - 903688507))]);
                            i166 += 5;
                            int i209 = cK968.K[1];
                            if (((i209 * (i209 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 10:
                            methodVisitorVisitMethod.visitLdcInsn(c(bArr[i166 + (((cK968.K[6] + 479) ^ 122) - 368122312)] & (((cK968.K[5] ^ 446) + 218) ^ 1168746892), cArr));
                            i166 += 2;
                            int i210 = cK968.K[1];
                            if (((i210 * (i210 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 11:
                            methodVisitorVisitMethod.visitLdcInsn(c(a(i166 + (-790946936) + cK968.K[11]), cArr));
                            i166 += 3;
                            int i211 = cK968.K[1];
                            if (((i211 * (i211 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 12:
                            methodVisitorVisitMethod.visitIincInsn(bArr[i166 + (((cK968.K[2] ^ 834) + 112) ^ 1318589147)] & ((-790946682) + cK968.K[11]), bArr[i166 + (-954838591) + cK968.K[3]]);
                            i166 += 3;
                            int i212 = cK968.K[1];
                            if (((i212 * (i212 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 13:
                            int i213 = (i166 + (cK968.K[6] ^ 368121808)) - (i167 & (cK968.K[3] - 954838590));
                            int iC11 = i167 + c(i213);
                            int iC12 = c(i213 + (((cK968.K[4] + 344) ^ 828) - 903688702));
                            int iC13 = c(i213 + (cK968.K[7] ^ 249687413));
                            i166 = i213 + 12;
                            ct[] ctVarArr2 = new ct[(iC13 - iC12) + (cK968.K[15] ^ 503729972)];
                            int i214 = (-1318588712) + cK968.K[2];
                            while (i214 < ctVarArr2.length) {
                                ctVarArr2[i214] = ctVarArr[i167 + c(i166)];
                                i166 += 4;
                                i214++;
                                int i215 = cK968.K[1];
                                if (((i215 * (i215 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                            methodVisitorVisitMethod.visitTableSwitchInsn(iC12, iC13, ctVarArr[iC11], ctVarArr2);
                            int i216 = cK968.K[1];
                            if (((i216 * (i216 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 14:
                            int i217 = (i166 + (cK968.K[7] ^ 249687417)) - (i167 & (((cK968.K[5] ^ 697) + 339) ^ 1168747762));
                            int iC14 = i167 + c(i217);
                            int iC15 = c(i217 + (((cK968.K[5] + 902) ^ 646) - 1168748071));
                            i166 = i217 + 8;
                            int[] iArr = new int[iC15];
                            ct[] ctVarArr3 = new ct[iC15];
                            int i218 = (-503729973) + cK968.K[15];
                            while (i218 < iArr.length) {
                                iArr[i218] = c(i166);
                                ctVarArr3[i218] = ctVarArr[i167 + c(i166 + (cK968.K[11] - 790946933))];
                                i166 += 8;
                                i218++;
                                int i219 = cK968.K[1];
                                if (((i219 * (i219 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                            methodVisitorVisitMethod.visitLookupSwitchInsn(ctVarArr[iC14], iArr, ctVarArr3);
                            int i220 = cK968.K[1];
                            if (((i220 * (i220 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 15:
                        default:
                            methodVisitorVisitMethod.visitMultiANewArrayInsn(b(i166 + (cK968.K[3] ^ 954838592), cArr), bArr[i166 + (((cK968.K[3] + 146) ^ 445) - 954838891)] & (((cK968.K[5] ^ 611) + 430) ^ 1168747533));
                            i166 += 4;
                            int i221 = cK968.K[1];
                            if (((i221 * (i221 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 16:
                            int i222 = bArr[i166 + (((cK968.K[10] + 470) ^ 383) - 221372008)] & (((cK968.K[14] + 519) ^ 496) - 586648964);
                            if (i222 != (((cK968.K[5] ^ 583) + 724) ^ 1168748208)) {
                                methodVisitorVisitMethod.visitVarInsn(i222, a(i166 + (cK968.K[0] ^ 1240755224)));
                                i166 += 4;
                                int i223 = cK968.K[1];
                                if (((i223 * (i223 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                methodVisitorVisitMethod.visitIincInsn(a(i166 + (cK968.K[1] - 740172617)), b(i166 + (cK968.K[12] ^ 1055413690)));
                                i166 += 6;
                                int i224 = cK968.K[1];
                                if (((i224 * (i224 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                            break;
                    }
                }
                ct ctVar2 = ctVarArr[i110 - i109];
                if (ctVar2 != null) {
                    methodVisitorVisitMethod.visitLabel(ctVar2);
                }
                if (i27 == 0 && i130 != 0) {
                    int[] iArr2 = null;
                    if (i131 != 0) {
                        int iA38 = a(i131) * (cK968.K[9] ^ 1518186688);
                        int i225 = i131 + (cK968.K[5] ^ 1168746789);
                        iArr2 = new int[iA38];
                        while (iA38 > 0) {
                            int i226 = iA38 - 1;
                            iArr2[i226] = i225 + (-1168746785) + cK968.K[5];
                            int i227 = i226 - 1;
                            iArr2[i227] = a(i225 + (-1318588704) + cK968.K[2]);
                            iA38 = i227 - 1;
                            iArr2[iA38] = a(i225);
                            i225 += 10;
                            int i228 = cK968.K[1];
                            if (((i228 * (i228 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                    int iA39 = a(i130);
                    int i229 = i130 + (cK968.K[8] - 406611056);
                    while (iA39 > 0) {
                        int iA40 = a(i229);
                        int iA41 = a(i229 + (((cK968.K[10] + 163) ^ 565) - 221372372));
                        int iA42 = a(i229 + (((cK968.K[13] ^ 77) + 410) ^ 570464228));
                        String strA23 = null;
                        if (iArr2 != null) {
                            int i230 = ((cK968.K[11] + 821) ^ 228) - 790947658;
                            while (i230 < iArr2.length) {
                                if (iArr2[i230] == iA40 && iArr2[i230 + (cK968.K[15] - 503729972)] == iA42) {
                                    strA23 = a(iArr2[i230 + (-406611056) + cK968.K[8]], cArr);
                                    int i231 = cK968.K[1];
                                    if (((i231 * (i231 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } else {
                                    i230 += 3;
                                    int i232 = cK968.K[1];
                                    if (((i232 * (i232 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                }
                            }
                        }
                        methodVisitorVisitMethod.visitLocalVariable(a(i229 + (cK968.K[9] - 1518186687), cArr), a(i229 + (((cK968.K[14] + 717) ^ 781) - 586650414), cArr), strA23, ctVarArr[iA40], ctVarArr[iA40 + iA41], iA42);
                        i229 += 10;
                        iA39--;
                        int i233 = cK968.K[1];
                        if (((i233 * (i233 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
                methodVisitorVisitMethod.visitMaxs(iA23, iA24);
                int i234 = cK968.K[1];
                if (((i234 * (i234 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            if (methodVisitorVisitMethod != null) {
                methodVisitorVisitMethod.visitEnd();
            }
            iA18--;
            int i235 = cK968.K[1];
            if (((i235 * (i235 + 1)) & 1) != 0) {
                throw null;
            }
        }
        clVar.visitEnd();
    }

    public int a(Object[] lIIIIllIIlIlIII, int lIIIIllIIlIIlll, int lIIIIllIIlIIllI, char[] lIIIIllIIlIIlIl, ct[] lIIIIllIIlIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIIIllIIlIIllI2 = lIIIIllIIlIIllI + 1;
        switch (this.a[lIIIIllIIlIIllI] & (((cK968.K[11] + 249) ^ 885) - 790947080)) {
            case 0:
                lIIIIllIIlIlIII[lIIIIllIIlIIlll] = Opcodes.a;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 1:
                lIIIIllIIlIlIII[lIIIIllIIlIIlll] = Opcodes.b;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 2:
                lIIIIllIIlIlIII[lIIIIllIIlIIlll] = Opcodes.c;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 3:
                lIIIIllIIlIlIII[lIIIIllIIlIIlll] = Opcodes.d;
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 4:
                lIIIIllIIlIlIII[lIIIIllIIlIIlll] = Opcodes.e;
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 5:
                lIIIIllIIlIlIII[lIIIIllIIlIIlll] = Opcodes.f;
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 6:
                lIIIIllIIlIlIII[lIIIIllIIlIIlll] = Opcodes.g;
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 7:
                lIIIIllIIlIlIII[lIIIIllIIlIIlll] = b(lIIIIllIIlIIllI2, lIIIIllIIlIIlIl);
                lIIIIllIIlIIllI2 += 2;
                int i9 = cK968.K[1];
                if (((i9 * (i9 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            default:
                lIIIIllIIlIlIII[lIIIIllIIlIIlll] = a(a(lIIIIllIIlIIllI2), lIIIIllIIlIIlII);
                lIIIIllIIlIIllI2 += 2;
                break;
        }
        return lIIIIllIIlIIllI2;
    }

    public int a(int lIIIIllIllIlIll, char[] lIIIIllIllIlIlI, boolean lIIIIllIllIlIIl, AnnotationVisitor lIIIIllIllIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIIIllIllIIlll = a(lIIIIllIllIlIll);
        int lIIIIllIllIlIll2 = lIIIIllIllIlIll + 2;
        if (lIIIIllIllIlIIl) {
            while (lIIIIllIllIIlll > 0) {
                lIIIIllIllIlIll2 = a(lIIIIllIllIlIll2 + (((cK968.K[11] + 249) ^ 885) - 790947333), lIIIIllIllIlIlI, a(lIIIIllIllIlIll2, lIIIIllIllIlIlI), lIIIIllIllIlIII);
                lIIIIllIllIIlll--;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        } else {
            while (lIIIIllIllIIlll > 0) {
                lIIIIllIllIlIll2 = a(lIIIIllIllIlIll2, lIIIIllIllIlIlI, (String) null, lIIIIllIllIlIII);
                lIIIIllIllIIlll--;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        if (lIIIIllIllIlIII != null) {
            lIIIIllIllIlIII.a();
        }
        return lIIIIllIllIlIll2;
    }

    public ch a(ch[] lIIIIllIIIIllll, String lIIIIllIIIIIllI, int lIIIIllIIIIllIl, int lIIIIllIIIIllII, char[] cArr, int i, ct[] ctVarArr) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIIIllIIIlIIIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lIIIIllIIIlIIIl < lIIIIllIIIIllll.length) {
            if (lIIIIllIIIIllll[lIIIIllIIIlIIIl].a.equals(lIIIIllIIIIIllI)) {
                return lIIIIllIIIIllll[lIIIIllIIIlIIIl].a(this, lIIIIllIIIIllIl, lIIIIllIIIIllII);
            }
            lIIIIllIIIlIIIl++;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return new ch(lIIIIllIIIIIllI).a(this, lIIIIllIIIIllIl, lIIIIllIIIIllII);
    }

    public ck(byte[] lIIIlIIlIlIlllI) {
        this(lIIIlIIlIlIlllI, ((cK968.K[11] + 249) ^ 885) - 790947335);
    }

    public String b(int lIIIIlIlIIllIIl, char[] lIIIIlIlIIlIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return a(this.b[a(lIIIIlIlIIllIIl)], lIIIIlIlIIlIlll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [boolean[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v0, types: [emu.ck] */
    /* JADX WARN: Type inference failed for: r14v0, types: [emu.AnnotationVisitor] */
    /* JADX WARN: Type inference failed for: r2v111 */
    /* JADX WARN: Type inference failed for: r2v112 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r3v41, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v55, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v77, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v82, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v89, types: [boolean, int] */
    public int a(int i, char[] cArr, String str, AnnotationVisitor annotationVisitor) {
        ?? r2;
        int i2;
        Boolean bool;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (annotationVisitor == 0) {
            switch (this.a[i] & (((cK968.K[11] + 249) ^ 885) - 790947080)) {
                case 64:
                    return a(i + (cK968.K[4] ^ 903688165), cArr, ((cK968.K[4] + 520) ^ 94) - 903688623, (AnnotationVisitor) null);
                case 91:
                    return a(i + (cK968.K[14] - 586648939), cArr, cK968.K[5] - 1168746791, (AnnotationVisitor) null);
                case 101:
                    return i + (cK968.K[4] - 903688161);
                default:
                    return i + (cK968.K[7] ^ 249687422);
            }
        }
        int iA = i + 1;
        switch (this.a[i] & (((cK968.K[12] ^ 401) + 864) ^ 1055414128)) {
            case 64:
                iA = a(iA + (((cK968.K[6] + 244) ^ 242) - 368121912), cArr, ((cK968.K[6] + 388) ^ 247) - 368122286, annotationVisitor.a(str, a(iA, cArr)));
            case 65:
            case 69:
            case 71:
            case 72:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 97:
            case 98:
            case 100:
            case 102:
            case 103:
            case 104:
            case 105:
            case 106:
            case 107:
            case 108:
            case 109:
            case 110:
            case 111:
            case 112:
            case 113:
            case 114:
            default:
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
                return iA;
            case 66:
                annotationVisitor.a(str, new Byte((byte) c(this.b[a(iA)])));
                iA += 2;
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
                return iA;
            case 67:
                annotationVisitor.a(str, new Character((char) c(this.b[a(iA)])));
                iA += 2;
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
                return iA;
            case 68:
            case 70:
            case 73:
            case 74:
                annotationVisitor.a(str, c(a(iA), cArr));
                iA += 2;
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
                return iA;
            case 83:
                annotationVisitor.a(str, new Short((short) c(this.b[a(iA)])));
                iA += 2;
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
                return iA;
            case 90:
                if (c(this.b[a(iA)]) == 0) {
                    bool = Boolean.FALSE;
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    bool = Boolean.TRUE;
                }
                annotationVisitor.a(str, bool);
                iA += 2;
                int i10 = cK968.K[1];
                if (((i10 * (i10 + 1)) & 1) != 0) {
                    throw null;
                }
                return iA;
            case 91:
                int iA2 = a(iA);
                int i11 = iA + 2;
                if (iA2 == 0) {
                    return a(i11 - ((-1518186689) + cK968.K[9]), cArr, cK968.K[3] ^ 954838593, annotationVisitor.a(str));
                }
                int i12 = i11 + 1;
                switch (this.a[i11] & (cK968.K[13] - 570463520)) {
                    case 66:
                        byte[] bArr = new byte[iA2];
                        int i13 = ((cK968.K[2] + 714) ^ 165) - 1318589271;
                        while (i13 < iA2) {
                            bArr[i13] = (byte) c(this.b[a(i12)]);
                            i12 += 3;
                            i13++;
                            int i14 = cK968.K[1];
                            if (((i14 * (i14 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        annotationVisitor.a(str, bArr);
                        return i12 - 1;
                    case 67:
                        char[] cArr2 = new char[iA2];
                        int i15 = cK968.K[12] ^ 1055413694;
                        while (i15 < iA2) {
                            cArr2[i15] = (char) c(this.b[a(i12)]);
                            i12 += 3;
                            i15++;
                            int i16 = cK968.K[1];
                            if (((i16 * (i16 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        annotationVisitor.a(str, cArr2);
                        return i12 - 1;
                    case 68:
                        double[] dArr = new double[iA2];
                        int i17 = cK968.K[9] - 1518186691;
                        while (i17 < iA2) {
                            dArr[i17] = Double.longBitsToDouble(d(this.b[a(i12)]));
                            i12 += 3;
                            i17++;
                            int i18 = cK968.K[1];
                            if (((i18 * (i18 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        annotationVisitor.a(str, dArr);
                        return i12 - 1;
                    case 69:
                    case 71:
                    case 72:
                    case 75:
                    case 76:
                    case 77:
                    case 78:
                    case 79:
                    case 80:
                    case 81:
                    case 82:
                    case 84:
                    case 85:
                    case 86:
                    case 87:
                    case 88:
                    case 89:
                    default:
                        return a(i12 - (((cK968.K[9] ^ 808) + 936) ^ 1518188432), cArr, ((cK968.K[0] + 194) ^ 441) - 1240755557, annotationVisitor.a(str));
                    case 70:
                        float[] fArr = new float[iA2];
                        int i19 = (-570463775) + cK968.K[13];
                        while (i19 < iA2) {
                            fArr[i19] = Float.intBitsToFloat(c(this.b[a(i12)]));
                            i12 += 3;
                            i19++;
                            int i20 = cK968.K[1];
                            if (((i20 * (i20 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        annotationVisitor.a(str, fArr);
                        return i12 - 1;
                    case 73:
                        int[] iArr = new int[iA2];
                        int i21 = cK968.K[6] ^ 368121812;
                        while (i21 < iA2) {
                            iArr[i21] = c(this.b[a(i12)]);
                            i12 += 3;
                            i21++;
                            int i22 = cK968.K[1];
                            if (((i22 * (i22 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        annotationVisitor.a(str, iArr);
                        return i12 - 1;
                    case 74:
                        long[] jArr = new long[iA2];
                        int i23 = ((cK968.K[15] ^ 262) + 4) ^ 503729719;
                        while (i23 < iA2) {
                            jArr[i23] = d(this.b[a(i12)]);
                            i12 += 3;
                            i23++;
                            int i24 = cK968.K[1];
                            if (((i24 * (i24 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        annotationVisitor.a(str, jArr);
                        return i12 - 1;
                    case 83:
                        short[] sArr = new short[iA2];
                        int i25 = ((cK968.K[7] ^ 553) + 602) ^ 249688494;
                        while (i25 < iA2) {
                            sArr[i25] = (short) c(this.b[a(i12)]);
                            i12 += 3;
                            i25++;
                            int i26 = cK968.K[1];
                            if (((i26 * (i26 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        annotationVisitor.a(str, sArr);
                        return i12 - 1;
                    case 90:
                        ?? r0 = new boolean[iA2];
                        int i27 = ((cK968.K[15] ^ 799) + 720) ^ 503729914;
                        while (i27 < iA2) {
                            int i28 = i27;
                            if (c(this.b[a(i12)]) != 0) {
                                i2 = ((cK968.K[10] ^ 391) + 502) ^ 221372092;
                                int i29 = cK968.K[1];
                                if (((i29 * (i29 + 1)) & 1) != 0) {
                                    r2 = i2;
                                    throw null;
                                }
                            } else {
                                r2 = ((cK968.K[5] ^ 574) + 734) ^ 1168748023;
                            }
                            r2 = i2;
                            r0[i28] = r2;
                            i12 += 3;
                            i27++;
                            int i30 = cK968.K[1];
                            if (((i30 * (i30 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        annotationVisitor.a(str, r0);
                        return i12 - 1;
                }
            case 99:
                annotationVisitor.a(str, cy.a(a(iA, cArr)));
                iA += 2;
                int i31 = cK968.K[1];
                if (((i31 * (i31 + 1)) & 1) != 0) {
                    throw null;
                }
                return iA;
            case 101:
                annotationVisitor.a(str, a(iA, cArr), a(iA + (cK968.K[7] ^ 249687423), cArr));
                iA += 4;
                int i32 = cK968.K[1];
                if (((i32 * (i32 + 1)) & 1) != 0) {
                    throw null;
                }
                return iA;
            case 115:
                annotationVisitor.a(str, a(iA, cArr));
                iA += 2;
                return iA;
        }
    }

    public String a(int lIIIIlIllIIllll, char[] lIIIIlIllIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIIIlIllIIllIl = a(lIIIIlIllIIllll);
        String str = this.c[lIIIIlIllIIllIl];
        if (str != null) {
            return str;
        }
        int i2 = this.b[lIIIIlIllIIllIl];
        String[] strArr = this.c;
        String strA = a(i2 + (((cK968.K[11] + 249) ^ 885) - 790947333), a(i2), lIIIIlIllIIlllI);
        strArr[lIIIIlIllIIllIl] = strA;
        return strA;
    }

    public ck(byte[] lIIIlIIlIIllllI, int lIIIlIIlIIllIII) {
        int lIIIlIIlIlIIlII;
        this.a = lIIIlIIlIIllllI;
        this.b = new int[a(((cK968.K[11] + 249) ^ 885) - 790947327)];
        int lIIIlIIlIIllIII2 = this.b.length;
        this.c = new String[lIIIlIIlIIllIII2];
        int lIIIlIIlIIlllII = cK968.K[4] ^ 903688166;
        int lIIIlIIlIIlIllI = ((cK968.K[4] + 520) ^ 94) - 903688614;
        int lIIIlIIlIlIIIII = cK968.K[14] - 586648939;
        while (lIIIlIIlIlIIIII < lIIIlIIlIIllIII2) {
            this.b[lIIIlIIlIlIIIII] = lIIIlIIlIIlIllI + (cK968.K[5] - 1168746790);
            switch (lIIIlIIlIIllllI[lIIIlIIlIIlIllI]) {
                case 1:
                    int iA = (cK968.K[4] - 903688163) + a(lIIIlIIlIIlIllI + (cK968.K[7] ^ 249687420));
                    lIIIlIIlIlIIlII = iA;
                    if (iA > lIIIlIIlIIlllII) {
                        lIIIlIIlIIlllII = lIIIlIIlIlIIlII;
                    }
                    break;
                case 2:
                case 7:
                case 8:
                default:
                    lIIIlIIlIlIIlII = ((cK968.K[12] ^ 401) + 864) ^ 1055414156;
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 11:
                case 12:
                    lIIIlIIlIlIIlII = ((cK968.K[6] + 244) ^ 242) - 368121909;
                    break;
                case 5:
                case 6:
                    lIIIlIIlIlIIlII = ((cK968.K[6] + 388) ^ 247) - 368122278;
                    lIIIlIIlIlIIIII++;
                    break;
            }
            lIIIlIIlIIlIllI += lIIIlIIlIlIIlII;
            lIIIlIIlIlIIIII++;
        }
        this.d = lIIIlIIlIIlllII;
        this.e = lIIIlIIlIIlIllI;
    }

    public Object c(int lIIIIlIIllllIII, char[] lIIIIlIIlllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIIIlIIllllIII2 = this.b[lIIIIlIIllllIII];
        switch (this.a[lIIIIlIIllllIII2 - (((cK968.K[11] + 249) ^ 885) - 790947334)]) {
            case 3:
                return new Integer(c(lIIIIlIIllllIII2));
            case 4:
                return new Float(Float.intBitsToFloat(c(lIIIIlIIllllIII2)));
            case 5:
                return new Long(d(lIIIIlIIllllIII2));
            case 6:
                return new Double(Double.longBitsToDouble(d(lIIIIlIIllllIII2)));
            case 7:
                return cy.b(a(lIIIIlIIllllIII2, lIIIIlIIlllIllI));
            default:
                return a(lIIIIlIIllllIII2, lIIIIlIIlllIllI);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 9774;
        sArr[1] = -9119;
        sArr[2] = -27170;
        sArr[3] = 16485;
        sArr[4] = 25696;
        sArr[5] = -1958;
        sArr[6] = 28221;
        sArr[7] = 8854;
        sArr[8] = -24972;
        sArr[9] = -18209;
        sArr[10] = -21543;
        sArr[11] = 8862;
        sArr[12] = -10198;
        sArr[13] = 2603;
        sArr[14] = 14720;
        sArr[15] = 7970;
        sArr[16] = 20038;
        sArr[17] = -27556;
        sArr[18] = 19965;
        sArr[19] = -20384;
        sArr[20] = -7071;
        sArr[21] = -1949;
        sArr[22] = 13880;
        sArr[23] = 2569;
        sArr[24] = 9807;
        sArr[25] = -7938;
        sArr[26] = -7245;
        sArr[27] = 29305;
        sArr[28] = -4087;
        sArr[29] = 14882;
        sArr[30] = 31067;
        sArr[31] = -10477;
        sArr[32] = 15894;
        sArr[33] = 21644;
        sArr[34] = 26125;
        sArr[35] = -8110;
        sArr[36] = 15382;
        sArr[37] = -14285;
        sArr[38] = -29206;
        sArr[39] = 557;
        sArr[40] = -381;
        sArr[41] = 22838;
        sArr[42] = 21479;
        sArr[43] = -9555;
        sArr[44] = -14371;
        sArr[45] = -26156;
        sArr[46] = 30993;
        sArr[47] = -26864;
        sArr[48] = -6605;
        sArr[49] = 19593;
        sArr[50] = -6614;
        sArr[51] = 14414;
        sArr[52] = 29776;
        sArr[53] = 10384;
        sArr[54] = 11581;
        sArr[55] = 31478;
        sArr[56] = -16708;
        sArr[57] = 30766;
        sArr[58] = -11289;
        sArr[59] = 19005;
        sArr[60] = 2009;
        sArr[61] = 31176;
        sArr[62] = -15953;
        sArr[63] = -6225;
        sArr[64] = 22212;
        sArr[65] = -5014;
        sArr[66] = -14947;
        sArr[67] = -12171;
        sArr[68] = -19329;
        sArr[69] = 14455;
        sArr[70] = 32218;
        sArr[71] = 693;
        sArr[72] = 16011;
        sArr[73] = 16537;
        sArr[74] = -3068;
        sArr[75] = 16985;
        sArr[76] = 12213;
        sArr[77] = 20934;
        sArr[78] = 22923;
        sArr[79] = -26713;
        sArr[80] = -12638;
        sArr[81] = -3012;
        sArr[82] = 32162;
        sArr[83] = 104;
        sArr[84] = -9103;
        sArr[85] = 2189;
        sArr[86] = 26052;
        sArr[87] = 647;
        sArr[88] = -14755;
        sArr[89] = -9969;
        sArr[90] = 9176;
        sArr[91] = 12831;
        sArr[92] = -6217;
        sArr[93] = -18002;
        sArr[94] = 18833;
        sArr[95] = -14451;
        sArr[96] = -6493;
        sArr[97] = 7292;
        sArr[98] = 7603;
        sArr[99] = 20568;
        sArr[100] = -29599;
        sArr[101] = 8349;
        sArr[102] = 3508;
        sArr[103] = -23913;
        sArr[104] = 5740;
        sArr[105] = -26347;
        sArr[106] = 29609;
        sArr[107] = 17124;
        sArr[108] = 32629;
        sArr[109] = -7794;
        sArr[110] = 25031;
        sArr[111] = 4071;
        sArr[112] = 20202;
        sArr[113] = 11552;
        sArr[114] = -27231;
        sArr[115] = 18620;
        sArr[116] = 29887;
        sArr[117] = 131;
        sArr[118] = -2687;
        sArr[119] = 2748;
        sArr[120] = -16622;
        sArr[121] = -10115;
        sArr[122] = 21349;
        sArr[123] = 6972;
        sArr[124] = -10308;
        sArr[125] = -32413;
        sArr[126] = 27056;
        sArr[127] = 24493;
        sArr[128] = -302;
        sArr[129] = -19220;
        sArr[130] = 11659;
        sArr[131] = 18672;
        sArr[132] = 29936;
        sArr[133] = 18693;
        sArr[134] = -6820;
        sArr[135] = 2711;
        sArr[136] = -4387;
        sArr[137] = 2183;
        sArr[138] = -3264;
        sArr[139] = 17159;
        sArr[140] = -105;
        sArr[141] = -28234;
        sArr[142] = -5759;
        sArr[143] = -4195;
        sArr[144] = -20830;
        sArr[145] = -10983;
        sArr[146] = 3447;
        sArr[147] = 28825;
        sArr[148] = -29540;
        sArr[149] = 22748;
        sArr[150] = 22257;
        sArr[151] = 12714;
        sArr[152] = 5488;
        sArr[153] = -3102;
        sArr[154] = -5907;
        sArr[155] = -5838;
        sArr[156] = 13506;
        sArr[157] = -7461;
        sArr[158] = 21140;
        sArr[159] = -13132;
        sArr[160] = -8777;
        sArr[161] = 5997;
        sArr[162] = 5767;
        sArr[163] = 11145;
        sArr[164] = 3980;
        sArr[165] = 876;
        sArr[166] = 16097;
        sArr[167] = -11846;
        sArr[168] = 7552;
        sArr[169] = 29681;
        sArr[170] = 24829;
        sArr[171] = -22206;
        sArr[172] = 25810;
        sArr[173] = 8505;
        sArr[174] = -24079;
        sArr[175] = 28689;
        sArr[176] = -6380;
        sArr[177] = 23754;
        sArr[178] = -10917;
        sArr[179] = -5842;
        sArr[180] = 7497;
        sArr[181] = 2264;
        sArr[182] = -10954;
        sArr[183] = -1257;
        sArr[184] = 22237;
        sArr[185] = 20550;
        sArr[186] = 27509;
        sArr[187] = -9525;
        sArr[188] = -18613;
        sArr[189] = -30406;
        sArr[190] = -5684;
        sArr[191] = -2071;
        sArr[192] = 24286;
        sArr[193] = -808;
        sArr[194] = 17751;
        sArr[195] = -12004;
        sArr[196] = 3365;
        sArr[197] = 10561;
        sArr[198] = -19184;
        sArr[199] = 10963;
        sArr[200] = -14700;
        sArr[201] = 14400;
        sArr[202] = 15224;
        sArr[203] = -3393;
        sArr[204] = 28491;
        sArr[205] = -16054;
        sArr[206] = -5599;
        sArr[207] = -14303;
        sArr[208] = -18722;
        sArr[209] = 15540;
        sArr[210] = 27982;
        sArr[211] = 8408;
        sArr[212] = -784;
        sArr[213] = -16180;
        sArr[214] = -6707;
        sArr[215] = 27398;
        sArr[216] = -4380;
        sArr[217] = -28209;
        sArr[218] = -17742;
        sArr[219] = -19577;
        sArr[220] = 22279;
        sArr[221] = 18737;
        sArr[222] = -1944;
        sArr[223] = 28280;
        sArr[224] = -30834;
        sArr[225] = -12981;
        sArr[226] = 3302;
        sArr[227] = -30401;
        sArr[228] = -6832;
        sArr[229] = -7856;
        sArr[230] = 15659;
        sArr[231] = -15489;
        sArr[232] = 16340;
        sArr[233] = 4575;
        sArr[234] = -25921;
        sArr[235] = 11158;
        sArr[236] = 24346;
        sArr[237] = 8481;
        sArr[238] = 14456;
        sArr[239] = 22120;
        sArr[240] = -16546;
        sArr[241] = 30075;
        sArr[242] = 25846;
        sArr[243] = 14639;
        sArr[244] = -10944;
        sArr[245] = 2400;
        sArr[246] = 13595;
        sArr[247] = -29874;
        sArr[248] = -12380;
        sArr[249] = 29167;
        sArr[250] = -30065;
        sArr[251] = -15534;
        sArr[252] = -12569;
        sArr[253] = 224;
        sArr[254] = 16453;
        sArr[255] = -25023;
        sArr[256] = -12452;
        sArr[257] = 7598;
        sArr[258] = 27980;
        sArr[259] = 8458;
        sArr[260] = -10995;
        sArr[261] = 14673;
        sArr[262] = 31978;
        sArr[263] = -25781;
        sArr[264] = -18463;
        sArr[265] = 20818;
        sArr[266] = 2758;
        sArr[267] = 21410;
        sArr[268] = -4553;
        sArr[269] = 24656;
        sArr[270] = 26901;
        sArr[271] = 16176;
        sArr[272] = 4133;
        sArr[273] = 5599;
        sArr[274] = -29602;
        sArr[275] = 16891;
        sArr[276] = -4605;
        sArr[277] = -32288;
        sArr[278] = 5207;
        sArr[279] = 11290;
        sArr[280] = -30736;
        sArr[281] = -18077;
        sArr[282] = 723;
        sArr[283] = 7090;
        sArr[284] = 7754;
        sArr[285] = 65;
        sArr[286] = 31012;
        sArr[287] = 18025;
        sArr[288] = 12157;
        sArr[289] = 15655;
        sArr[290] = 15558;
        sArr[291] = 411;
        sArr[292] = -6741;
        sArr[293] = 27040;
        sArr[294] = 25855;
        sArr[295] = -5262;
        sArr[296] = -8376;
        sArr[297] = 12723;
        sArr[298] = 21275;
        sArr[299] = -13454;
        sArr[300] = 30449;
        sArr[301] = -5919;
        sArr[302] = 24740;
        sArr[303] = -14760;
        sArr[304] = -179;
        sArr[305] = -31439;
        sArr[306] = -29523;
        sArr[307] = -18060;
        sArr[308] = -25225;
        sArr[309] = -15973;
        sArr[310] = -31533;
        sArr[311] = 27541;
        sArr[312] = -30869;
        sArr[313] = 10676;
        sArr[314] = 31464;
        sArr[315] = -19667;
        sArr[316] = -2367;
        sArr[317] = -30534;
        sArr[318] = -28512;
        sArr[319] = 11931;
        sArr[320] = 6070;
        sArr[321] = 19744;
        sArr[322] = -11074;
        sArr[323] = 10596;
        sArr[324] = 1383;
        sArr[325] = 16811;
        sArr[326] = -25404;
        sArr[327] = -29778;
        sArr[328] = 10228;
        sArr[329] = -26265;
        sArr[330] = -15801;
        sArr[331] = 23583;
        sArr[332] = -31066;
        sArr[333] = 16589;
        sArr[334] = -18176;
        sArr[335] = 18100;
        sArr[336] = -71;
        sArr[337] = 19938;
        sArr[338] = -7038;
        sArr[339] = -17961;
        sArr[340] = -12816;
        sArr[341] = -32276;
        sArr[342] = 5227;
        sArr[343] = 27581;
        sArr[344] = -30701;
        sArr[345] = 4486;
        sArr[346] = 21094;
        sArr[347] = -23490;
        sArr[348] = 1728;
        sArr[349] = -30519;
        sArr[350] = 10423;
        sArr[351] = 18098;
        sArr[352] = 8093;
        sArr[353] = -4577;
        sArr[354] = -23396;
        sArr[355] = -22101;
        sArr[356] = -23123;
        sArr[357] = 6577;
        sArr[358] = -25462;
        sArr[359] = -21525;
        sArr[360] = -4094;
        sArr[361] = 6578;
        sArr[362] = -32154;
        sArr[363] = 25537;
        sArr[364] = -425;
        sArr[365] = -20368;
        sArr[366] = 6325;
        sArr[367] = 9937;
        sArr[368] = 1994;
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
