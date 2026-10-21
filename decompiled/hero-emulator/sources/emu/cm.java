package emu;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cm.class */
public final class cm implements cl {
    public /* synthetic */ int v;
    public /* synthetic */ cw i;
    public /* synthetic */ int[] w;
    public /* synthetic */ cw j;
    public /* synthetic */ int s;
    public /* synthetic */ int A;
    public /* synthetic */ int u;
    public /* synthetic */ int b;
    public static final /* synthetic */ byte[] a;
    public /* synthetic */ ci F;
    public /* synthetic */ cp g;
    public /* synthetic */ cp h;
    public /* synthetic */ cs[] e;
    public /* synthetic */ int r;
    public final /* synthetic */ boolean G;
    public /* synthetic */ String f;
    public /* synthetic */ int E;
    public /* synthetic */ ci y;
    public /* synthetic */ ch D;
    public /* synthetic */ cg C;
    public /* synthetic */ boolean k;
    public final /* synthetic */ boolean H;
    public /* synthetic */ short q;
    public /* synthetic */ cg B;
    public /* synthetic */ int x;
    public /* synthetic */ int t;
    public /* synthetic */ int z;
    private static short[] fD = new short[379];
    public /* synthetic */ int c = ((cK968.K[11] + 249) ^ 885) - 790947334;
    public /* synthetic */ ci l = new ci();
    public /* synthetic */ cs[] m = new cs[cK968.K[4] ^ 903687910];
    public /* synthetic */ int n = (int) (0.75d * ((double) this.m.length));
    public /* synthetic */ cs o = new cs();
    public /* synthetic */ cs p = new cs();
    public final /* synthetic */ cs d = new cs();

    public final cs a(long llIIIllIIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.o.a(llIIIllIIllllI);
        cs csVarA = a(this.o);
        cs llIIIllIIlllIl = csVarA;
        if (csVarA == null) {
            this.l.a(((cK968.K[11] + 249) ^ 885) - 790947330).a(llIIIllIIllllI);
            llIIIllIIlllIl = new cs(this.c, this.o);
            b(llIIIllIIlllIl);
            this.c += cK968.K[4] ^ 903688164;
        }
        return llIIIllIIlllIl;
    }

    public final cs b(String llIIIllIllllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.p.a(((cK968.K[11] + 249) ^ 885) - 790947328, llIIIllIllllll, (String) null, (String) null);
        cs csVarA = a(this.p);
        cs llIIIllIlllllI = csVarA;
        if (csVarA == null) {
            this.l.b(cK968.K[4] ^ 903688161, a(llIIIllIllllll));
            int i2 = this.c;
            this.c = i2 + (((cK968.K[4] + 520) ^ 94) - 903688623);
            llIIIllIlllllI = new cs(i2, this.p);
            b(llIIIllIlllllI);
        }
        return llIIIllIlllllI;
    }

    @Override // emu.cl
    public final void visitAttribute(ch llIIlIIIllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            llIIlIIIllIlII.b = this.D;
            this.D = llIIlIIIllIlII;
        }
    }

    @Override // emu.cl
    public final void visitInnerClass(String llIIlIIIlIlIll, String llIIlIIIlIIlIl, String llIIlIIIlIlIIl, int llIIlIIIlIIIll) {
        int iC;
        int iC2;
        int iA;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.F == null) {
            this.F = new ci();
        }
        this.E += ((cK968.K[11] + 249) ^ 885) - 790947334;
        ci ciVar = this.F;
        if (llIIlIIIlIlIll == null) {
            iC = cK968.K[4] ^ 903688166;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            iC = c(llIIlIIIlIlIll);
        }
        ciVar.b(iC);
        ci ciVar2 = this.F;
        if (llIIlIIIlIIlIl == null) {
            iC2 = ((cK968.K[4] + 520) ^ 94) - 903688624;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            iC2 = c(llIIlIIIlIIlIl);
        }
        ciVar2.b(iC2);
        ci ciVar3 = this.F;
        if (llIIlIIIlIlIIl == null) {
            iA = cK968.K[14] - 586648940;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            iA = a(llIIlIIIlIlIIl);
        }
        ciVar3.b(iA);
        this.F.b(llIIlIIIlIIIll);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v32, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [char, int] */
    /* JADX WARN: Type inference failed for: r2v16, types: [char, int] */
    /* JADX WARN: Type inference failed for: r2v31, types: [char, int] */
    public static String b(String str, String str2) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            Class<?> cls = Class.forName(str.replace((char) (((cK968.K[11] + 249) ^ 885) - 790947288), (cK968.K[4] ^ 903688136) == true ? (char) 1 : (char) 0));
            Class<?> cls2 = Class.forName(str2.replace((char) (((cK968.K[4] + 520) ^ 94) - 903688577), (char) (cK968.K[14] - 586648894)));
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
            if (cls.isAssignableFrom(cls2)) {
                return str;
            }
            if (cls2.isAssignableFrom(cls)) {
                return str2;
            }
            if (cls.isInterface() || cls2.isInterface()) {
                return mS(cK968.K[7] ^ 249687421, ((cK968.K[12] ^ 401) + 864) ^ 1055414175, ((cK968.K[6] + 244) ^ 242) - 368078474);
            }
            do {
                Class<? super Object> superclass = cls.getSuperclass();
                cls = superclass;
                if (superclass.isAssignableFrom(cls2)) {
                    return cls.getName().replace((char) (cK968.K[5] - 1168746745), (char) (cK968.K[4] - 903688119));
                }
                i = cK968.K[1];
            } while (((i * (i + 1)) & 1) == 0);
            throw null;
        } catch (Exception e) {
            throw new RuntimeException(e.toString());
        }
    }

    public final int c(String llIIIllIllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return b(llIIIllIllIlll).a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final cs a(Object llIIIlllIlIIIl) {
        String strB;
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIIlllIlIIIl instanceof Integer) {
            int llIIIlllIllIll = ((Integer) llIIIlllIlIIIl).intValue();
            return a(llIIIlllIllIll);
        }
        if (llIIIlllIlIIIl instanceof Byte) {
            return a(((Byte) llIIIlllIlIIIl).intValue());
        }
        if (llIIIlllIlIIIl instanceof Character) {
            char llIIIlllIllIIl = ((Character) llIIIlllIlIIIl).charValue();
            return a((int) llIIIlllIllIIl);
        }
        if (llIIIlllIlIIIl instanceof Short) {
            int llIIIlllIllIII = ((Short) llIIIlllIlIIIl).intValue();
            return a(llIIIlllIllIII);
        }
        if (llIIIlllIlIIIl instanceof Boolean) {
            if (((Boolean) llIIIlllIlIIIl).booleanValue()) {
                i = ((cK968.K[11] + 249) ^ 885) - 790947334;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i = cK968.K[4] ^ 903688166;
            }
            int llIIIlllIlIlll = i;
            return a(llIIIlllIlIlll);
        }
        if (llIIIlllIlIIIl instanceof Float) {
            return a(((Float) llIIIlllIlIIIl).floatValue());
        }
        if (llIIIlllIlIIIl instanceof Long) {
            long llIIIlllIIllIl = ((Long) llIIIlllIlIIIl).longValue();
            return a(llIIIlllIIllIl);
        }
        if (llIIIlllIlIIIl instanceof Double) {
            return a(((Double) llIIIlllIlIIIl).doubleValue());
        }
        if (llIIIlllIlIIIl instanceof String) {
            return e((String) llIIIlllIlIIIl);
        }
        if (!(llIIIlllIlIIIl instanceof cy)) {
            throw new IllegalArgumentException(mS(cK968.K[14] - 586648924, cK968.K[5] - 1168746785, cK968.K[4] - 903644580) + llIIIlllIlIIIl);
        }
        cy llIIIlllIlIIll = (cy) llIIIlllIlIIIl;
        if (llIIIlllIlIIll.a == ((cK968.K[4] + 520) ^ 94) - 903688614) {
            strB = llIIIlllIlIIll.a();
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            strB = llIIIlllIlIIll.b();
        }
        return b(strB);
    }

    public final cs a(double llIIIllIIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.o.a(llIIIllIIlIlIl);
        cs csVarA = a(this.o);
        cs llIIIllIIlIlII = csVarA;
        if (csVarA == null) {
            this.l.a(((cK968.K[11] + 249) ^ 885) - 790947329).a(this.o.d);
            llIIIllIIlIlII = new cs(this.c, this.o);
            b(llIIIllIIlIlII);
            this.c += cK968.K[4] ^ 903688164;
        }
        return llIIIllIIlIlII;
    }

    @Override // emu.cl
    public final co visitField(int llIIlIIIIllIll, String llIIlIIIIllIlI, String llIIlIIIIllIIl, String llIIlIIIIllIII, Object llIIlIIIIlIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new cp(this, llIIlIIIIllIll, llIIlIIIIllIlI, llIIlIIIIllIIl, llIIlIIIIllIII, llIIlIIIIlIlll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final cs a(float llIIIllIlIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.o.a(llIIIllIlIIlll);
        cs csVarA = a(this.o);
        cs llIIIllIlIIllI = csVarA;
        if (csVarA == null) {
            this.l.a(((cK968.K[11] + 249) ^ 885) - 790947331).c(this.o.c);
            int i2 = this.c;
            this.c = i2 + (cK968.K[4] ^ 903688167);
            llIIIllIlIIllI = new cs(i2, this.o);
            b(llIIIllIlIIllI);
        }
        return llIIIllIlIIllI;
    }

    @Override // emu.cl
    public final void visitEnd() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public final byte[] a() throws Throwable {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        do {
            int llIIIllllIlllI = (((cK968.K[11] + 249) ^ 885) - 790947311) + ((cK968.K[4] ^ 903688164) * this.v);
            int llIIIllllIllIl = ((cK968.K[4] + 520) ^ 94) - 903688624;
            cp llIIIlllllIlIl = this.g;
            while (llIIIlllllIlIl != null) {
                llIIIllllIllIl++;
                llIIIllllIlllI += llIIIlllllIlIl.a();
                llIIIlllllIlIl = llIIIlllllIlIl.a;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int llIIIllllIllII = cK968.K[14] - 586648940;
            cw llIIIlllllIlII = this.i;
            while (llIIIlllllIlII != null) {
                llIIIllllIllII++;
                llIIIllllIlllI += llIIIlllllIlII.a();
                llIIIlllllIlII = llIIIlllllIlII.a;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int llIIIllllIlIll = cK968.K[5] - 1168746791;
            if (this.t != 0) {
                llIIIllllIlIll++;
                llIIIllllIlllI += 8;
                a(mS(cK968.K[4] - 903688144, cK968.K[7] ^ 249687412, ((cK968.K[12] ^ 401) + 864) ^ 1055456470));
            }
            if (this.x != 0) {
                llIIIllllIlIll++;
                llIIIllllIlllI += 8;
                a(mS(((cK968.K[6] + 244) ^ 242) - 368121883, ((cK968.K[6] + 388) ^ 247) - 368122277, (-1518142218) + cK968.K[9]));
            }
            if (this.y != null) {
                llIIIllllIlIll++;
                llIIIllllIlllI += this.y.b + (cK968.K[3] ^ 954838597);
                a(mS(cK968.K[13] - 570463734, ((cK968.K[2] + 714) ^ 165) - 1318589251, cK968.K[12] ^ 1055455831));
            }
            if (this.z != 0) {
                llIIIllllIlIll++;
                llIIIllllIlllI += 10;
                a(mS(cK968.K[9] - 1518186630, ((cK968.K[9] ^ 808) + 936) ^ 1518188444, ((cK968.K[0] + 194) ^ 441) - 1240714231));
            }
            if ((this.r & ((-570332703) + cK968.K[13])) != 0) {
                llIIIllllIlIll++;
                llIIIllllIlllI += 6;
                a(mS(cK968.K[6] ^ 368121752, ((cK968.K[15] ^ 262) + 4) ^ 503729725, ((cK968.K[7] ^ 553) + 602) ^ 249647764));
            }
            if ((this.r & (((cK968.K[15] ^ 799) + 720) ^ 503734010)) != 0 && (this.b & (((cK968.K[10] ^ 391) + 502) ^ 221323586)) < (((cK968.K[5] ^ 574) + 734) ^ 1168747974)) {
                llIIIllllIlIll++;
                llIIIllllIlllI += 6;
                a(mS(cK968.K[7] ^ 249687339, ((cK968.K[7] + 201) ^ 595) - 249687052, cK968.K[13] - 570421382));
            }
            if (this.F != null) {
                llIIIllllIlIll++;
                llIIIllllIlllI += (((cK968.K[2] + 110) ^ 745) - 1318589303) + this.F.b;
                a(mS(((cK968.K[7] ^ 748) + 697) ^ 249688597, cK968.K[3] ^ 954838605, ((cK968.K[2] + 230) ^ 977) - 1318546368));
            }
            if (this.B != null) {
                llIIIllllIlIll++;
                llIIIllllIlllI += (((cK968.K[7] + 871) ^ 141) - 249688161) + this.B.b();
                a(mS(((cK968.K[10] ^ 984) + 912) ^ 221372995, (-1168746766) + cK968.K[5], cK968.K[9] - 1518139121));
            }
            if (this.C != null) {
                llIIIllllIlIll++;
                llIIIllllIlllI += (((cK968.K[5] ^ 598) + 452) ^ 1168747837) + this.C.b();
                a(mS(cK968.K[12] ^ 1055413562, cK968.K[9] ^ 1518186712, ((cK968.K[5] ^ 247) + 229) ^ 1168709408));
            }
            if (this.D != null) {
                llIIIllllIlIll += this.D.a();
                llIIIllllIlllI += this.D.a(this, null, ((cK968.K[14] + 653) ^ 333) - 586649268, ((cK968.K[12] + 434) ^ 403) - 1055413988, cK968.K[7] - 249687422);
            }
            ci ciVar = new ci(llIIIllllIlllI + this.l.b);
            ciVar.c(cK968.K[4] - 1792963880).c(this.b);
            ciVar.b(this.c).a(this.l.a, ((cK968.K[8] + 526) ^ 443) - 406611771, this.l.b);
            ciVar.b(this.r).b(this.s).b(this.u);
            ciVar.b(this.v);
            int llIIIllllIIIII = ((cK968.K[2] + 374) ^ 28) - 1318589058;
            while (llIIIllllIIIII < this.v) {
                ciVar.b(this.w[llIIIllllIIIII]);
                llIIIllllIIIII++;
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            ciVar.b(llIIIllllIllIl);
            cp llIIIlllllIIlI = this.g;
            while (llIIIlllllIIlI != null) {
                llIIIlllllIIlI.a(ciVar);
                llIIIlllllIIlI = llIIIlllllIIlI.a;
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            ciVar.b(llIIIllllIllII);
            cw llIIIlllllIIIl = this.i;
            while (llIIIlllllIIIl != null) {
                llIIIlllllIIIl.a(ciVar);
                llIIIlllllIIIl = llIIIlllllIIIl.a;
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            ciVar.b(llIIIllllIlIll);
            if (this.t != 0) {
                ciVar.b(a(mS(((cK968.K[0] + 905) ^ 804) - 1240755313, ((cK968.K[7] + 448) ^ 742) - 249687506, cK968.K[6] ^ 368163981))).c(cK968.K[15] ^ 503729975).b(this.t);
            }
            if (this.x != 0) {
                ciVar.b(a(mS(((cK968.K[6] ^ 601) + 152) ^ 368121402, (-1055413684) + cK968.K[12], (-586604467) + cK968.K[14]))).c(cK968.K[9] ^ 1518186689).b(this.x);
            }
            if (this.y != null) {
                int llIIIlllllIIII = this.y.b - (cK968.K[15] ^ 503729975);
                ciVar.b(a(mS(((cK968.K[1] ^ 30) + 292) ^ 740172880, ((cK968.K[4] ^ 742) + 309) ^ 903687713, (-1168701758) + cK968.K[5]))).c(llIIIlllllIIII);
                ciVar.a(this.y.a, (-368121810) + cK968.K[6], llIIIlllllIIII);
            }
            if (this.z != 0) {
                ciVar.b(a(mS(cK968.K[5] - 1168746730, ((cK968.K[5] ^ 211) + 1000) ^ 1168747987, cK968.K[1] ^ 740196901))).c(cK968.K[11] ^ 790946941);
                ciVar.b(this.z).b(this.A);
            }
            if ((this.r & ((-1318457640) + cK968.K[2])) != 0) {
                ciVar.b(a(mS(((cK968.K[12] + 867) ^ 979) - 1055414950, ((cK968.K[1] ^ 190) + 944) ^ 740173743, ((cK968.K[8] ^ 210) + 669) ^ 406635527))).c(((cK968.K[15] + 270) ^ 378) - 503730489);
            }
            if ((this.r & ((-1168742695) + cK968.K[5])) != 0 && (this.b & (cK968.K[0] ^ 1240765413)) < ((cK968.K[12] + 489) ^ 949) - 1055413217) {
                ciVar.b(a(mS(cK968.K[13] ^ 570463817, (-1518186682) + cK968.K[9], ((cK968.K[11] + 676) ^ 182) - 790905362))).c(((cK968.K[1] + 674) ^ 554) - 740173767);
            }
            if (this.F != null) {
                ciVar.b(a(mS(((cK968.K[14] + 175) ^ 988) - 586648936, cK968.K[6] - 368121800, cK968.K[14] - 586606413)));
                ciVar.c(this.F.b + (((cK968.K[13] ^ 588) + 511) ^ 570463824)).b(this.E);
                ciVar.a(this.F.a, cK968.K[15] ^ 503729973, this.F.b);
            }
            if (this.B != null) {
                ciVar.b(a(mS((-368121705) + cK968.K[6], cK968.K[9] ^ 1518186714, (-903640596) + cK968.K[4])));
                this.B.a(ciVar);
            }
            if (this.C != null) {
                ciVar.b(a(mS((-570463643) + cK968.K[13], cK968.K[10] ^ 221371739, cK968.K[9] ^ 1518144854)));
                this.C.a(ciVar);
            }
            if (this.D != null) {
                this.D.a(this, null, cK968.K[7] ^ 249687421, cK968.K[5] ^ (-1168746792), ((cK968.K[11] ^ 816) + 132) ^ (-790947790), ciVar);
            }
            if (!this.k) {
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
                return ciVar.a;
            }
            cm llIIIllllIlIlI = new cm(((cK968.K[5] ^ 761) + 817) ^ 1168748301);
            new ck(ciVar.a).a(llIIIllllIlIlI, cK968.K[11] - 790946933);
            i = cK968.K[1];
        } while (((i * (i + 1)) & 1) == 0);
        throw null;
    }

    public final cs a(int llIIIllIllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.o.a(llIIIllIllIIII);
        cs csVarA = a(this.o);
        cs llIIIllIlIllll = csVarA;
        if (csVarA == null) {
            this.l.a(((cK968.K[11] + 249) ^ 885) - 790947332).c(llIIIllIllIIII);
            int i2 = this.c;
            this.c = i2 + (cK968.K[4] ^ 903688167);
            llIIIllIlIllll = new cs(i2, this.o);
            b(llIIIllIlIllll);
        }
        return llIIIllIlIllll;
    }

    @Override // emu.cl
    public final void visitSource(String llIIlIIlIlIlll, String llIIlIIlIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIlIIlIlIlll != null) {
            this.x = a(llIIlIIlIlIlll);
        }
        if (llIIlIIlIlIllI != null) {
            this.y = new ci().a(llIIlIIlIlIllI);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // emu.cl
    public final AnnotationVisitor visitAnnotation(String llIIlIIlIIIIII, boolean llIIlIIIllllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        ci llIIlIIIlllllI = new ci();
        llIIlIIIlllllI.b(a(llIIlIIlIIIIII)).b(((cK968.K[11] + 249) ^ 885) - 790947335);
        cg llIIlIIIllllIl = new cg(this, cK968.K[4] ^ 903688167, llIIlIIIlllllI, llIIlIIIlllllI, ((cK968.K[4] + 520) ^ 94) - 903688622);
        if (llIIlIIIllllll) {
            llIIlIIIllllIl.a = this.B;
            this.B = llIIlIIIllllIl;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            llIIlIIIllllIl.a = this.C;
            this.C = llIIlIIIllllIl;
        }
        return llIIlIIIllllIl;
    }

    public cs e(String llIIIllIIIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.p.a(((cK968.K[11] + 249) ^ 885) - 790947327, llIIIllIIIllII, (String) null, (String) null);
        cs csVarA = a(this.p);
        cs llIIIllIIIlIll = csVarA;
        if (csVarA == null) {
            this.l.b(cK968.K[4] ^ 903688174, a(llIIIllIIIllII));
            int i2 = this.c;
            this.c = i2 + (((cK968.K[4] + 520) ^ 94) - 903688623);
            llIIIllIIIlIll = new cs(i2, this.p);
            b(llIIIllIIIlIll);
        }
        return llIIIllIIIlIll;
    }

    public cs b() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.q = (short) (this.q + (((cK968.K[11] + 249) ^ 885) - 790947334));
        cs csVar = new cs(this.q, this.o);
        b(csVar);
        if (this.e == null) {
            this.e = new cs[cK968.K[4] ^ 903688182];
        }
        if (this.q == this.e.length) {
            cs[] llIIIlIllIIIll = new cs[(((cK968.K[4] + 520) ^ 94) - 903688622) * this.e.length];
            System.arraycopy(this.e, cK968.K[14] - 586648940, llIIIlIllIIIll, cK968.K[5] - 1168746791, this.e.length);
            this.e = llIIIlIllIIIll;
        }
        this.e[this.q] = csVar;
        return csVar;
    }

    @Override // emu.cl
    public final void visit(int llIIlIIllIlIII, int llIIlIIllIIlll, String llIIlIIllIIllI, String llIIlIIllIIlIl, String llIIlIIllIIlII, String[] llIIlIIllIIIll) {
        int iC;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.b = llIIlIIllIlIII;
        this.r = llIIlIIllIIlll;
        this.s = c(llIIlIIllIIllI);
        this.f = llIIlIIllIIllI;
        if (llIIlIIllIIlIl != null) {
            this.t = a(llIIlIIllIIlIl);
        }
        if (llIIlIIllIIlII == null) {
            iC = ((cK968.K[11] + 249) ^ 885) - 790947335;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            iC = c(llIIlIIllIIlII);
        }
        this.u = iC;
        if (llIIlIIllIIIll == null || llIIlIIllIIIll.length <= 0) {
            return;
        }
        this.v = llIIlIIllIIIll.length;
        this.w = new int[this.v];
        int llIIlIIllIlIII2 = cK968.K[4] ^ 903688166;
        while (llIIlIIllIlIII2 < this.v) {
            this.w[llIIlIIllIlIII2] = c(llIIlIIllIIIll[llIIlIIllIlIII2]);
            llIIlIIllIlIII2++;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    @Override // emu.cl
    public final void visitOuterClass(String llIIlIIlIIllIl, String llIIlIIlIIllII, String llIIlIIlIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.z = c(llIIlIIlIIllIl);
        if (llIIlIIlIIllII == null || llIIlIIlIIlIll == null) {
            return;
        }
        this.A = a(llIIlIIlIIllII, llIIlIIlIIlIll);
    }

    public final int a(int llIIIlIlIlIlII, int llIIIlIlIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.p.b = ((cK968.K[11] + 249) ^ 885) - 790947320;
        this.p.d = ((long) llIIIlIlIlIlII) | (((long) llIIIlIlIlIIll) << (cK968.K[4] ^ 903688134));
        this.p.h = (((cK968.K[4] + 520) ^ 94) - (-1243795023)) & (llIIIlIlIlIlII + (cK968.K[14] - 586648925) + llIIIlIlIlIIll);
        cs csVarA = a(this.p);
        cs llIIIlIlIlIIlI = csVarA;
        if (csVarA == null) {
            String llIIIlIlIlIlll = this.e[llIIIlIlIlIlII].e;
            String llIIIlIlIlIllI = this.e[llIIIlIlIlIIll].e;
            this.p.c = d(b(llIIIlIlIlIlll, llIIIlIlIlIllI));
            llIIIlIlIlIIlI = new cs(cK968.K[5] - 1168746791, this.p);
            b(llIIIlIlIlIIlI);
        }
        return llIIIlIlIlIIlI.c;
    }

    public void b(cs llIIIlIIlIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.c > this.n) {
            int length = this.m.length;
            int llIIIlIIlIIllI = (length << (((cK968.K[11] + 249) ^ 885) - 790947334)) + (cK968.K[4] ^ 903688167);
            cs[] llIIIlIIlIIlIl = new cs[llIIIlIIlIIllI];
            int llIIIlIIlIIlII = length - 1;
            while (llIIIlIIlIIlII >= 0) {
                cs llIIIlIIlIIlll = this.m[llIIIlIIlIIlII];
                while (llIIIlIIlIIlll != null) {
                    int i2 = llIIIlIIlIIlll.h % llIIIlIIlIIllI;
                    cs llIIIlIIlIlIII = llIIIlIIlIIlll.i;
                    llIIIlIIlIIlll.i = llIIIlIIlIIlIl[i2];
                    llIIIlIIlIIlIl[i2] = llIIIlIIlIIlll;
                    llIIIlIIlIIlll = llIIIlIIlIlIII;
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                llIIIlIIlIIlII--;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            this.m = llIIIlIIlIIlIl;
            this.n = (int) (((double) llIIIlIIlIIllI) * 0.75d);
        }
        int length2 = llIIIlIIlIIIlI.h % this.m.length;
        llIIIlIIlIIIlI.i = this.m[length2];
        this.m[length2] = llIIIlIIlIIIlI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cm(int i) {
        this.G = (i & (((cK968.K[4] + 520) ^ 94) - 903688623)) != 0 ? cK968.K[14] - 586648939 : cK968.K[5] - 1168746791;
        this.H = (i & (cK968.K[4] - 903688164)) != 0 ? cK968.K[7] ^ 249687420 : ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
    }

    @Override // emu.cl
    public final MethodVisitor visitMethod(int llIIlIIIIIlIIl, String llIIlIIIIIlIII, String llIIlIIIIIIlll, String llIIlIIIIIIllI, String[] llIIlIIIIIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new cw(this, llIIlIIIIIlIIl, llIIlIIIIIlIII, llIIlIIIIIIlll, llIIlIIIIIIllI, llIIlIIIIIIlIl, this.G, this.H);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final int a(String llIIIlIllIllIl, int llIIIlIllIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.o.b = ((cK968.K[11] + 249) ^ 885) - 790947321;
        this.o.c = llIIIlIllIllII;
        this.o.e = llIIIlIllIllIl;
        this.o.h = (cK968.K[4] ^ 1243795481) & ((((cK968.K[4] + 520) ^ 94) - 903688610) + llIIIlIllIllIl.hashCode() + llIIIlIllIllII);
        cs csVarA = a(this.o);
        cs llIIIlIllIlIll = csVarA;
        if (csVarA == null) {
            llIIIlIllIlIll = b();
        }
        return llIIIlIllIlIll.a;
    }

    public cs a(cs llIIIlIIllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        cs llIIIlIIllIlIl = this.m[llIIIlIIllIllI.h % this.m.length];
        while (llIIIlIIllIlIl != null && !llIIIlIIllIllI.a(llIIIlIIllIlIl)) {
            llIIIlIIllIlIl = llIIIlIIllIlIl.i;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return llIIIlIIllIlIl;
    }

    public final int a(String llIIIllIIIIIlI, String llIIIllIIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.p.a(((cK968.K[11] + 249) ^ 885) - 790947323, llIIIllIIIIIlI, llIIIllIIIIIIl, (String) null);
        cs csVarA = a(this.p);
        cs llIIIllIIIIIII = csVarA;
        if (csVarA == null) {
            a(cK968.K[4] ^ 903688170, a(llIIIllIIIIIlI), a(llIIIllIIIIIIl));
            int i2 = this.c;
            this.c = i2 + (((cK968.K[4] + 520) ^ 94) - 903688623);
            llIIIllIIIIIII = new cs(i2, this.p);
            b(llIIIllIIIIIII);
        }
        return llIIIllIIIIIII.a;
    }

    public final int a(String llIIIlllIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.o.a(((cK968.K[11] + 249) ^ 885) - 790947334, llIIIlllIIlIII, (String) null, (String) null);
        cs csVarA = a(this.o);
        cs llIIIlllIIIlll = csVarA;
        if (csVarA == null) {
            this.l.a(cK968.K[4] ^ 903688167).a(llIIIlllIIlIII);
            int i2 = this.c;
            this.c = i2 + (((cK968.K[4] + 520) ^ 94) - 903688623);
            llIIIlllIIIlll = new cs(i2, this.o);
            b(llIIIlllIIIlll);
        }
        return llIIIlllIIIlll.a;
    }

    public final int d(String llIIIlIlllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.o.a(((cK968.K[11] + 249) ^ 885) - 790947322, llIIIlIlllIlll, (String) null, (String) null);
        cs csVarA = a(this.o);
        cs llIIIlIlllIllI = csVarA;
        if (csVarA == null) {
            llIIIlIlllIllI = b();
        }
        return llIIIlIlllIllI.a;
    }

    public void a(int llIIIlIIIlIIll, int llIIIlIIIIlllI, int llIIIlIIIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.l.b(llIIIlIIIlIIll, llIIIlIIIIlllI).b(llIIIlIIIlIIIl);
        }
    }

    static {
        mS_i0(fD);
        byte[] llIIIlIIIIlIII = new byte[220];
        String llIIIlIIIIIlll = mS(159, 220, 36815);
        for (int llIIIlIIIIlIIl = 0; llIIIlIIIIlIIl < 220; llIIIlIIIIlIIl++) {
            llIIIlIIIIlIII[llIIIlIIIIlIIl] = (byte) (llIIIlIIIIIlll.charAt(llIIIlIIIIlIIl) - 'A');
        }
        a = llIIIlIIIIlIII;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 1582;
        sArr[1] = 11364;
        sArr[2] = -31265;
        sArr[3] = 26696;
        sArr[4] = 11363;
        sArr[5] = 89;
        sArr[6] = -452;
        sArr[7] = -11625;
        sArr[8] = -4491;
        sArr[9] = 22750;
        sArr[10] = 19417;
        sArr[11] = -3425;
        sArr[12] = -30677;
        sArr[13] = -13782;
        sArr[14] = 27009;
        sArr[15] = 1921;
        sArr[16] = 30257;
        sArr[17] = 23639;
        sArr[18] = 9720;
        sArr[19] = 22604;
        sArr[20] = -5027;
        sArr[21] = -12193;
        sArr[22] = -2586;
        sArr[23] = 25152;
        sArr[24] = 5782;
        sArr[25] = -9985;
        sArr[26] = -23573;
        sArr[27] = -13632;
        sArr[28] = -14308;
        sArr[29] = -1491;
        sArr[30] = -16118;
        sArr[31] = -234;
        sArr[32] = 28186;
        sArr[33] = 19600;
        sArr[34] = 26145;
        sArr[35] = -18380;
        sArr[36] = -17329;
        sArr[37] = -28538;
        sArr[38] = 32292;
        sArr[39] = 541;
        sArr[40] = 15971;
        sArr[41] = -14085;
        sArr[42] = 15222;
        sArr[43] = 23227;
        sArr[44] = 22355;
        sArr[45] = -13980;
        sArr[46] = 27181;
        sArr[47] = -26548;
        sArr[48] = -4288;
        sArr[49] = 17566;
        sArr[50] = -4849;
        sArr[51] = -14061;
        sArr[52] = -4837;
        sArr[53] = 4340;
        sArr[54] = -6793;
        sArr[55] = 6962;
        sArr[56] = 14088;
        sArr[57] = 18443;
        sArr[58] = -29837;
        sArr[59] = 2762;
        sArr[60] = 14182;
        sArr[61] = -24135;
        sArr[62] = 31089;
        sArr[63] = -10351;
        sArr[64] = -4460;
        sArr[65] = 29770;
        sArr[66] = -27173;
        sArr[67] = 174;
        sArr[68] = 31945;
        sArr[69] = 12377;
        sArr[70] = -6731;
        sArr[71] = -7529;
        sArr[72] = 11869;
        sArr[73] = 18630;
        sArr[74] = 29746;
        sArr[75] = -5497;
        sArr[76] = 1974;
        sArr[77] = 6582;
        sArr[78] = 8589;
        sArr[79] = -30835;
        sArr[80] = 20146;
        sArr[81] = -5048;
        sArr[82] = -4637;
        sArr[83] = 12460;
        sArr[84] = -29603;
        sArr[85] = -28555;
        sArr[86] = -2672;
        sArr[87] = -7598;
        sArr[88] = 24104;
        sArr[89] = 2257;
        sArr[90] = -5107;
        sArr[91] = 16978;
        sArr[92] = -12310;
        sArr[93] = 8667;
        sArr[94] = -3748;
        sArr[95] = 8011;
        sArr[96] = 22111;
        sArr[97] = -15291;
        sArr[98] = -29216;
        sArr[99] = 16505;
        sArr[100] = -887;
        sArr[101] = -28470;
        sArr[102] = 28133;
        sArr[103] = -13744;
        sArr[104] = -16858;
        sArr[105] = -26407;
        sArr[106] = 15353;
        sArr[107] = -13585;
        sArr[108] = -10386;
        sArr[109] = 2429;
        sArr[110] = -17952;
        sArr[111] = -26660;
        sArr[112] = -10511;
        sArr[113] = 5403;
        sArr[114] = -21063;
        sArr[115] = 4263;
        sArr[116] = -6984;
        sArr[117] = 12460;
        sArr[118] = -29301;
        sArr[119] = -17690;
        sArr[120] = -26820;
        sArr[121] = 12454;
        sArr[122] = 27535;
        sArr[123] = -21762;
        sArr[124] = -30850;
        sArr[125] = 22893;
        sArr[126] = -28241;
        sArr[127] = -49;
        sArr[128] = 30402;
        sArr[129] = -15032;
        sArr[130] = -4663;
        sArr[131] = 16532;
        sArr[132] = 3217;
        sArr[133] = 12468;
        sArr[134] = 19821;
        sArr[135] = -9554;
        sArr[136] = 22276;
        sArr[137] = -3915;
        sArr[138] = 21353;
        sArr[139] = -3283;
        sArr[140] = -4262;
        sArr[141] = 10579;
        sArr[142] = 29112;
        sArr[143] = 26548;
        sArr[144] = -10545;
        sArr[145] = 3361;
        sArr[146] = 7614;
        sArr[147] = 4325;
        sArr[148] = 5249;
        sArr[149] = 26820;
        sArr[150] = -12963;
        sArr[151] = -32066;
        sArr[152] = 15700;
        sArr[153] = 5061;
        sArr[154] = 22838;
        sArr[155] = 29053;
        sArr[156] = 25773;
        sArr[157] = 27332;
        sArr[158] = 8839;
        sArr[159] = -8699;
        sArr[160] = -20694;
        sArr[161] = 15794;
        sArr[162] = 11313;
        sArr[163] = 23078;
        sArr[164] = 28223;
        sArr[165] = 31261;
        sArr[166] = -4972;
        sArr[167] = -9233;
        sArr[168] = -20557;
        sArr[169] = 14630;
        sArr[170] = 10888;
        sArr[171] = -9249;
        sArr[172] = -4507;
        sArr[173] = -1908;
        sArr[174] = 26943;
        sArr[175] = 18166;
        sArr[176] = 16377;
        sArr[177] = -4687;
        sArr[178] = -15294;
        sArr[179] = -19947;
        sArr[180] = -14800;
        sArr[181] = -11738;
        sArr[182] = 17539;
        sArr[183] = 29692;
        sArr[184] = 1988;
        sArr[185] = -26323;
        sArr[186] = -30057;
        sArr[187] = 31724;
        sArr[188] = 20086;
        sArr[189] = 22647;
        sArr[190] = -14000;
        sArr[191] = -282;
        sArr[192] = -28663;
        sArr[193] = 7585;
        sArr[194] = 3154;
        sArr[195] = 31237;
        sArr[196] = 20000;
        sArr[197] = 23094;
        sArr[198] = -13197;
        sArr[199] = -1076;
        sArr[200] = -28780;
        sArr[201] = 6461;
        sArr[202] = 2663;
        sArr[203] = -1092;
        sArr[204] = -12730;
        sArr[205] = -1945;
        sArr[206] = 26912;
        sArr[207] = 24279;
        sArr[208] = 12252;
        sArr[209] = -16944;
        sArr[210] = -21429;
        sArr[211] = -9740;
        sArr[212] = -4595;
        sArr[213] = -11705;
        sArr[214] = 17514;
        sArr[215] = 29661;
        sArr[216] = 1953;
        sArr[217] = -28340;
        sArr[218] = -30074;
        sArr[219] = 31693;
        sArr[220] = 20055;
        sArr[221] = 22614;
        sArr[222] = -14035;
        sArr[223] = -313;
        sArr[224] = -28692;
        sArr[225] = 7616;
        sArr[226] = 3163;
        sArr[227] = 31204;
        sArr[228] = 19965;
        sArr[229] = 22999;
        sArr[230] = -13094;
        sArr[231] = -1107;
        sArr[232] = -28687;
        sArr[233] = 6492;
        sArr[234] = 2646;
        sArr[235] = -995;
        sArr[236] = -12633;
        sArr[237] = -10042;
        sArr[238] = 26877;
        sArr[239] = 24240;
        sArr[240] = 12219;
        sArr[241] = -16913;
        sArr[242] = -21396;
        sArr[243] = -9741;
        sArr[244] = -4626;
        sArr[245] = -1560;
        sArr[246] = 27849;
        sArr[247] = 23482;
        sArr[248] = 12290;
        sArr[249] = -18069;
        sArr[250] = -21915;
        sArr[251] = 23594;
        sArr[252] = 28344;
        sArr[253] = 30905;
        sArr[254] = -5874;
        sArr[255] = -8544;
        sArr[256] = -20533;
        sArr[257] = 15839;
        sArr[258] = 11388;
        sArr[259] = 23011;
        sArr[260] = 28126;
        sArr[261] = 31224;
        sArr[262] = -4935;
        sArr[263] = -9334;
        sArr[264] = -20526;
        sArr[265] = 14715;
        sArr[266] = 10805;
        sArr[267] = -9222;
        sArr[268] = -4472;
        sArr[269] = -1879;
        sArr[270] = 26846;
        sArr[271] = 24209;
        sArr[272] = 12182;
        sArr[273] = -16882;
        sArr[274] = -21363;
        sArr[275] = -9774;
        sArr[276] = -4653;
        sArr[277] = -1527;
        sArr[278] = 27816;
        sArr[279] = 23451;
        sArr[280] = 12255;
        sArr[281] = -18038;
        sArr[282] = -21948;
        sArr[283] = 23563;
        sArr[284] = 28313;
        sArr[285] = 30872;
        sArr[286] = -5909;
        sArr[287] = -8575;
        sArr[288] = -20570;
        sArr[289] = 15870;
        sArr[290] = 11421;
        sArr[291] = 14786;
        sArr[292] = 28099;
        sArr[293] = 30873;
        sArr[294] = -4584;
        sArr[295] = -9621;
        sArr[296] = -20945;
        sArr[297] = 14490;
        sArr[298] = 11284;
        sArr[299] = -9637;
        sArr[300] = -4119;
        sArr[301] = -1528;
        sArr[302] = 27067;
        sArr[303] = 24434;
        sArr[304] = 11893;
        sArr[305] = -17363;
        sArr[306] = -21074;
        sArr[307] = -10063;
        sArr[308] = -4940;
        sArr[309] = -1902;
        sArr[310] = 28167;
        sArr[311] = 23160;
        sArr[312] = 28224;
        sArr[313] = -1871;
        sArr[314] = -5085;
        sArr[315] = 6760;
        sArr[316] = 12282;
        sArr[317] = 14835;
        sArr[318] = -22068;
        sArr[319] = -24734;
        sArr[320] = -4475;
        sArr[321] = 31773;
        sArr[322] = 28094;
        sArr[323] = 6305;
        sArr[324] = 11428;
        sArr[325] = 14498;
        sArr[326] = -21001;
        sArr[327] = -26040;
        sArr[328] = -31216;
        sArr[329] = 16577;
        sArr[330] = 23539;
        sArr[331] = -9672;
        sArr[332] = -4150;
        sArr[333] = -1565;
        sArr[334] = 27036;
        sArr[335] = 24403;
        sArr[336] = 11864;
        sArr[337] = -29620;
        sArr[338] = -25145;
        sArr[339] = -6000;
        sArr[340] = -9071;
        sArr[341] = -14157;
        sArr[342] = 24046;
        sArr[343] = 27225;
        sArr[344] = 26141;
        sArr[345] = -18224;
        sArr[346] = -27646;
        sArr[347] = 16969;
        sArr[348] = 22491;
        sArr[349] = 31186;
        sArr[350] = -5703;
        sArr[351] = -6333;
        sArr[352] = -27032;
        sArr[353] = 15420;
        sArr[354] = 11735;
        sArr[355] = -10112;
        sArr[356] = -7039;
        sArr[357] = 14531;
        sArr[358] = -21026;
        sArr[359] = -32215;
        sArr[360] = -2451;
        sArr[361] = 30944;
        sArr[362] = 27602;
        sArr[363] = -25959;
        sArr[364] = -20437;
        sArr[365] = -17854;
        sArr[366] = 10633;
        sArr[367] = 7996;
        sArr[368] = 28215;
        sArr[369] = -917;
        sArr[370] = -4632;
        sArr[371] = -26513;
        sArr[372] = -21390;
        sArr[373] = -18348;
        sArr[374] = 11853;
        sArr[375] = 6694;
        sArr[376] = 28286;
        sArr[377] = -1809;
        sArr[378] = -5151;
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
