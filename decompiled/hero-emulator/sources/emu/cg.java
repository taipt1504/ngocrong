package emu;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cg.class */
public final class cg implements AnnotationVisitor {
    public final /* synthetic */ cm b;
    public final /* synthetic */ int g;
    public final /* synthetic */ ci e;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ci f;
    public /* synthetic */ cg h;
    public /* synthetic */ int c;
    public /* synthetic */ cg a;
    private static short[] fD = new short[9];

    @Override // emu.AnnotationVisitor
    public final void a(String llIllllllIIlll, Object llIllllllIIllI) {
        int i;
        int i2;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.c += ((cK968.K[11] + 249) ^ 885) - 790947334;
        if (this.d) {
            this.e.b(this.b.a(llIllllllIIlll));
        }
        if (llIllllllIIllI instanceof String) {
            this.e.b(cK968.K[4] ^ 903688085, this.b.a((String) llIllllllIIllI));
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (llIllllllIIllI instanceof Byte) {
            this.e.b(((cK968.K[4] + 520) ^ 94) - 903688558, this.b.a((Byte) llIllllllIIllI).a);
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (llIllllllIIllI instanceof Boolean) {
            if (((Boolean) llIllllllIIllI).booleanValue()) {
                i2 = cK968.K[14] - 586648939;
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i2 = cK968.K[5] - 1168746791;
            }
            int llIllllllllIlI = i2;
            this.e.b(cK968.K[4] - 903688076, this.b.a(llIllllllllIlI).a);
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (llIllllllIIllI instanceof Character) {
            this.e.b(cK968.K[7] ^ 249687358, this.b.a((Character) llIllllllIIllI).a);
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (llIllllllIIllI instanceof Short) {
            this.e.b(((cK968.K[12] ^ 401) + 864) ^ 1055414236, this.b.a((Short) llIllllllIIllI).a);
            int i9 = cK968.K[1];
            if (((i9 * (i9 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (llIllllllIIllI instanceof cy) {
            this.e.b(((cK968.K[6] + 244) ^ 242) - 368121815, this.b.a(((cy) llIllllllIIllI).b()));
            int i10 = cK968.K[1];
            if (((i10 * (i10 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (llIllllllIIllI instanceof byte[]) {
            byte[] bArr = (byte[]) llIllllllIIllI;
            this.e.b(((cK968.K[6] + 388) ^ 247) - 368122196, bArr.length);
            int llIllllllllIII = (-1518186691) + cK968.K[9];
            while (llIllllllllIII < bArr.length) {
                this.e.b(cK968.K[3] ^ 954838531, this.b.a((int) bArr[llIllllllllIII]).a);
                llIllllllllIII++;
                int i11 = cK968.K[1];
                if (((i11 * (i11 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int i12 = cK968.K[1];
            if (((i12 * (i12 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (llIllllllIIllI instanceof boolean[]) {
            boolean[] llIlllllllIlll = (boolean[]) llIllllllIIllI;
            this.e.b(cK968.K[13] - 570463684, llIlllllllIlll.length);
            int llIlllllllIllI = ((cK968.K[2] + 714) ^ 165) - 1318589271;
            while (llIlllllllIllI < llIlllllllIlll.length) {
                ci ciVar = this.e;
                int i13 = cK968.K[12] ^ 1055413732;
                cm cmVar = this.b;
                if (llIlllllllIlll[llIlllllllIllI]) {
                    i = cK968.K[9] - 1518186690;
                    int i14 = cK968.K[1];
                    if (((i14 * (i14 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    i = ((cK968.K[9] ^ 808) + 936) ^ 1518188435;
                }
                ciVar.b(i13, cmVar.a(i).a);
                llIlllllllIllI++;
                int i15 = cK968.K[1];
                if (((i15 * (i15 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int i16 = cK968.K[1];
            if (((i16 * (i16 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (llIllllllIIllI instanceof short[]) {
            short[] sArr = (short[]) llIllllllIIllI;
            this.e.b(((cK968.K[0] + 194) ^ 441) - 1240755466, sArr.length);
            int llIlllllllIlII = (-570463775) + cK968.K[13];
            while (llIlllllllIlII < sArr.length) {
                this.e.b(cK968.K[6] ^ 368121735, this.b.a((int) sArr[llIlllllllIlII]).a);
                llIlllllllIlII++;
                int i17 = cK968.K[1];
                if (((i17 * (i17 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int i18 = cK968.K[1];
            if (((i18 * (i18 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (llIllllllIIllI instanceof char[]) {
            char[] cArr = (char[]) llIllllllIIllI;
            this.e.b(((cK968.K[15] ^ 262) + 4) ^ 503729772, cArr.length);
            int llIlllllllIIlI = ((cK968.K[7] ^ 553) + 602) ^ 249688494;
            while (llIlllllllIIlI < cArr.length) {
                this.e.b(((cK968.K[15] ^ 799) + 720) ^ 503729849, this.b.a((int) cArr[llIlllllllIIlI]).a);
                llIlllllllIIlI++;
                int i19 = cK968.K[1];
                if (((i19 * (i19 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int i20 = cK968.K[1];
            if (((i20 * (i20 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (llIllllllIIllI instanceof int[]) {
            int[] iArr = (int[]) llIllllllIIllI;
            this.e.b(((cK968.K[10] ^ 391) + 502) ^ 221372134, iArr.length);
            int llIlllllllIIII = ((cK968.K[5] ^ 574) + 734) ^ 1168748023;
            while (llIlllllllIIII < iArr.length) {
                this.e.b(cK968.K[7] ^ 249687348, this.b.a(iArr[llIlllllllIIII]).a);
                llIlllllllIIII++;
                int i21 = cK968.K[1];
                if (((i21 * (i21 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int i22 = cK968.K[1];
            if (((i22 * (i22 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (llIllllllIIllI instanceof long[]) {
            long[] jArr = (long[]) llIllllllIIllI;
            this.e.b(((cK968.K[7] + 201) ^ 595) - 249686970, jArr.length);
            int llIllllllIlllI = cK968.K[13] - 570463775;
            while (llIllllllIlllI < jArr.length) {
                this.e.b(((cK968.K[2] + 110) ^ 745) - 1318589237, this.b.a(jArr[llIllllllIlllI]).a);
                llIllllllIlllI++;
                int i23 = cK968.K[1];
                if (((i23 * (i23 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int i24 = cK968.K[1];
            if (((i24 * (i24 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (llIllllllIIllI instanceof float[]) {
            float[] fArr = (float[]) llIllllllIIllI;
            this.e.b(((cK968.K[7] ^ 748) + 697) ^ 249688593, fArr.length);
            int llIllllllIllII = cK968.K[3] ^ 954838593;
            while (llIllllllIllII < fArr.length) {
                this.e.b(((cK968.K[2] + 230) ^ 977) - 1318588825, this.b.a(fArr[llIllllllIllII]).a);
                llIllllllIllII++;
                int i25 = cK968.K[1];
                if (((i25 * (i25 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int i26 = cK968.K[1];
            if (((i26 * (i26 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (!(llIllllllIIllI instanceof double[])) {
            cs csVarA = this.b.a(llIllllllIIllI);
            this.e.b(mS(((cK968.K[7] + 871) ^ 141) - 249688169, ((cK968.K[10] ^ 984) + 912) ^ 221372961, (-1168703740) + cK968.K[5]).charAt(csVarA.b), csVarA.a);
            int i27 = cK968.K[1];
            if (((i27 * (i27 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        double[] dArr = (double[]) llIllllllIIllI;
        this.e.b(cK968.K[9] - 1518186600, dArr.length);
        int llIllllllIlIIl = ((cK968.K[5] ^ 598) + 452) ^ 1168747829;
        while (llIllllllIlIIl < dArr.length) {
            this.e.b(cK968.K[12] ^ 1055413754, this.b.a(dArr[llIllllllIlIIl]).a);
            llIllllllIlIIl++;
            int i28 = cK968.K[1];
            if (((i28 * (i28 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    static {
        mS_i0(fD);
    }

    public cg(cm lllIIIIIIIlIlI, boolean lllIIIIIIIlIIl, ci lllIIIIIIIlIII, ci lllIIIIIIIIlll, int lllIIIIIIIIllI) {
        this.b = lllIIIIIIIlIlI;
        this.d = lllIIIIIIIlIIl;
        this.e = lllIIIIIIIlIII;
        this.f = lllIIIIIIIIlll;
        this.g = lllIIIIIIIIllI;
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [boolean, int] */
    @Override // emu.AnnotationVisitor
    public final AnnotationVisitor a(String llIlllllIlIIII, String llIlllllIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.c += ((cK968.K[11] + 249) ^ 885) - 790947334;
        if (this.d) {
            this.e.b(this.b.a(llIlllllIlIIII));
        }
        this.e.b(cK968.K[4] ^ 903688102, this.b.a(llIlllllIIllll)).b(((cK968.K[4] + 520) ^ 94) - 903688624);
        return new cg(this.b, cK968.K[14] - 586648939, this.e, this.e, this.e.b - (cK968.K[5] - 1168746789));
    }

    @Override // emu.AnnotationVisitor
    public final void a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.f != null) {
            byte[] llIlllllIIIIll = this.f.a;
            llIlllllIIIIll[this.g] = (byte) (this.c >>> (((cK968.K[11] + 249) ^ 885) - 790947327));
            llIlllllIIIIll[this.g + (cK968.K[4] ^ 903688167)] = (byte) this.c;
        }
    }

    public final int b() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIllllIlllIlI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        cg llIllllIllllII = this;
        while (llIllllIllllII != null) {
            llIllllIlllIlI += llIllllIllllII.e.b;
            llIllllIllllII = llIllllIllllII.a;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return llIllllIlllIlI;
    }

    public final void a(ci llIllllIlIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIllllIlIlllI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int llIllllIlIllIl = cK968.K[4] ^ 903688164;
        cg llIllllIlIllII = this;
        cg llIllllIlIlIll = null;
        while (llIllllIlIllII != null) {
            llIllllIlIlllI++;
            llIllllIlIllIl += llIllllIlIllII.e.b;
            llIllllIlIllII.a();
            llIllllIlIllII.h = llIllllIlIlIll;
            llIllllIlIlIll = llIllllIlIllII;
            llIllllIlIllII = llIllllIlIllII.a;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        llIllllIlIllll.c(llIllllIlIllIl);
        llIllllIlIllll.b(llIllllIlIlllI);
        cg llIllllIlIllII2 = llIllllIlIlIll;
        while (llIllllIlIllII2 != null) {
            llIllllIlIllll.a(llIllllIlIllII2.e.a, ((cK968.K[4] + 520) ^ 94) - 903688624, llIllllIlIllII2.e.b);
            llIllllIlIllII2 = llIllllIlIllII2.h;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public static void a(cg[] llIllllIIllIIl, int llIllllIIllIII, ci llIllllIIlIlll) {
        int iB;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIllllIIlIllI = (((cK968.K[11] + 249) ^ 885) - 790947334) + ((cK968.K[4] ^ 903688164) * (llIllllIIllIIl.length - llIllllIIllIII));
        int llIllllIIlIlIl = llIllllIIllIII;
        while (llIllllIIlIlIl < llIllllIIllIIl.length) {
            int i2 = llIllllIIlIllI;
            if (llIllllIIllIIl[llIllllIIlIlIl] == null) {
                iB = ((cK968.K[4] + 520) ^ 94) - 903688624;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                iB = llIllllIIllIIl[llIllllIIlIlIl].b();
            }
            llIllllIIlIllI = i2 + iB;
            llIllllIIlIlIl++;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        llIllllIIlIlll.c(llIllllIIlIllI).a(llIllllIIllIIl.length - llIllllIIllIII);
        int llIllllIIlIlIl2 = llIllllIIllIII;
        while (llIllllIIlIlIl2 < llIllllIIllIIl.length) {
            cg llIllllIIlllII = llIllllIIllIIl[llIllllIIlIlIl2];
            cg llIllllIIllIll = null;
            int llIllllIIllIlI = cK968.K[14] - 586648940;
            while (llIllllIIlllII != null) {
                llIllllIIllIlI++;
                llIllllIIlllII.a();
                llIllllIIlllII.h = llIllllIIllIll;
                llIllllIIllIll = llIllllIIlllII;
                llIllllIIlllII = llIllllIIlllII.a;
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            llIllllIIlIlll.b(llIllllIIllIlI);
            cg llIllllIIlllII2 = llIllllIIllIll;
            while (llIllllIIlllII2 != null) {
                llIllllIIlIlll.a(llIllllIIlllII2.e.a, cK968.K[5] - 1168746791, llIllllIIlllII2.e.b);
                llIllllIIlllII2 = llIllllIIlllII2.h;
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            llIllllIIlIlIl2++;
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v10, types: [boolean, int] */
    @Override // emu.AnnotationVisitor
    public final AnnotationVisitor a(String llIlllllIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.c += ((cK968.K[11] + 249) ^ 885) - 790947334;
        if (this.d) {
            this.e.b(this.b.a(llIlllllIIlIII));
        }
        this.e.b(cK968.K[4] ^ 903688125, ((cK968.K[4] + 520) ^ 94) - 903688624);
        return new cg(this.b, cK968.K[14] - 586648940, this.e, this.e, this.e.b - (cK968.K[5] - 1168746789));
    }

    @Override // emu.AnnotationVisitor
    public final void a(String llIlllllIllIll, String llIlllllIllIlI, String llIlllllIllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.c += ((cK968.K[11] + 249) ^ 885) - 790947334;
        if (this.d) {
            this.e.b(this.b.a(llIlllllIllIll));
        }
        this.e.b(cK968.K[4] ^ 903688067, this.b.a(llIlllllIllIlI)).b(this.b.a(llIlllllIllIIl));
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -480;
        sArr[1] = -27544;
        sArr[2] = 32229;
        sArr[3] = 91;
        sArr[4] = 15468;
        sArr[5] = 22606;
        sArr[6] = -20919;
        sArr[7] = -11652;
        sArr[8] = 5736;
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
