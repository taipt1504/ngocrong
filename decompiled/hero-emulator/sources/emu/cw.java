package emu;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cw.class */
public final class cw implements MethodVisitor {
    public /* synthetic */ cr D;
    public /* synthetic */ int z;
    public /* synthetic */ String c;
    public /* synthetic */ int v;
    public /* synthetic */ int I;
    public /* synthetic */ int h;
    public /* synthetic */ int x;
    public /* synthetic */ int G;
    public /* synthetic */ int u;
    public /* synthetic */ int S;
    public /* synthetic */ boolean L;
    public final /* synthetic */ String k;
    public /* synthetic */ ci l;
    public /* synthetic */ cg[] o;
    public /* synthetic */ cw a;
    public /* synthetic */ ci J;
    public /* synthetic */ int R;
    public /* synthetic */ ci w;
    public /* synthetic */ cg m;
    public /* synthetic */ int M;
    public /* synthetic */ ci s = new ci();
    public /* synthetic */ int t;
    public /* synthetic */ int[] g;
    public /* synthetic */ ct P;
    public final /* synthetic */ int i;
    public /* synthetic */ ch r;
    public /* synthetic */ ci H;
    public /* synthetic */ cr C;
    public /* synthetic */ int B;
    public /* synthetic */ ci F;
    public /* synthetic */ ch K;
    public /* synthetic */ int f;
    public final /* synthetic */ int N;
    public /* synthetic */ ct Q;
    public final /* synthetic */ int j;
    public /* synthetic */ int q;
    public /* synthetic */ cg n;
    public /* synthetic */ int E;
    public /* synthetic */ int d;
    public /* synthetic */ int[] y;
    public /* synthetic */ int e;
    public /* synthetic */ int[] A;
    public /* synthetic */ ct O;
    public /* synthetic */ cg[] p;
    public final /* synthetic */ cm b;
    private static short[] fD = new short[303];

    public void a(int lIllllllllllIII, ct lIlllllllllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        cn lIlllllllllIllI = new cn();
        lIlllllllllIllI.a = lIllllllllllIII;
        lIlllllllllIllI.b = lIlllllllllIlll;
        lIlllllllllIllI.c = this.Q.h;
        this.Q.h = lIlllllllllIllI;
    }

    public static int a(String llIIIIIIIIIIlII) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIIIIIIIIIIIll = ((cK968.K[11] + 249) ^ 885) - 790947334;
        int llIIIIIIIIIIIlI = cK968.K[4] ^ 903688167;
        while (true) {
            int i3 = llIIIIIIIIIIIlI;
            llIIIIIIIIIIIlI++;
            char llIIIIIIIIIIlIl = llIIIIIIIIIIlII.charAt(i3);
            if (llIIIIIIIIIIlIl == ((cK968.K[4] + 520) ^ 94) - 903688583) {
                char llIIIIIIIIIIlIl2 = llIIIIIIIIIIlII.charAt(llIIIIIIIIIIIlI);
                int i4 = llIIIIIIIIIIIll << (cK968.K[3] ^ 954838595);
                if (llIIIIIIIIIIlIl2 == cK968.K[13] - 570463689) {
                    i = ((cK968.K[2] + 714) ^ 165) - 1318589271;
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (llIIIIIIIIIIlIl2 == (cK968.K[12] ^ 1055413754) || llIIIIIIIIIIlIl2 == cK968.K[9] - 1518186617) {
                    i = ((cK968.K[0] + 194) ^ 441) - 1240755555;
                } else {
                    i = ((cK968.K[9] ^ 808) + 936) ^ 1518188434;
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                return i4 | i;
            }
            if (llIIIIIIIIIIlIl != cK968.K[14] - 586648864) {
                if (llIIIIIIIIIIlIl == cK968.K[4] - 903688075) {
                    while (true) {
                        char llIIIIIIIIIIlIl3 = llIIIIIIIIIIlII.charAt(llIIIIIIIIIIIlI);
                        if (llIIIIIIIIIIlIl3 != ((cK968.K[6] + 244) ^ 242) - 368121823) {
                            if (llIIIIIIIIIIlIl3 != ((cK968.K[6] + 388) ^ 247) - 368122219 && llIIIIIIIIIIlIl3 != (-1518186617) + cK968.K[9]) {
                                break;
                            }
                            llIIIIIIIIIIIll--;
                            int i7 = cK968.K[1];
                            if (((i7 * (i7 + 1)) & 1) == 0) {
                                break;
                            }
                            throw null;
                        }
                        llIIIIIIIIIIIlI++;
                        int i8 = cK968.K[1];
                        if (((i8 * (i8 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                } else if (llIIIIIIIIIIlIl == (cK968.K[7] ^ 249687353) || llIIIIIIIIIIlIl == (((cK968.K[12] ^ 401) + 864) ^ 1055414213)) {
                    llIIIIIIIIIIIll += 2;
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    llIIIIIIIIIIIll++;
                    int i10 = cK968.K[1];
                    if (((i10 * (i10 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            } else {
                while (true) {
                    int i11 = llIIIIIIIIIIIlI;
                    llIIIIIIIIIIIlI++;
                    if (llIIIIIIIIIIlII.charAt(i11) == cK968.K[5] - 1168746732) {
                        llIIIIIIIIIIIll++;
                        int i12 = cK968.K[1];
                        if (((i12 * (i12 + 1)) & 1) == 0) {
                            break;
                        }
                        throw null;
                    }
                    int i13 = cK968.K[1];
                    if (((i13 * (i13 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
        }
    }

    static {
        mS_i0(fD);
    }

    public void a(ct llIIIIIllIIIIII, ct[] llIIIIIlIllllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.Q != null) {
            if (this.N == 0) {
                this.Q.f.a(((cK968.K[11] + 249) ^ 885) - 790947164, cK968.K[4] ^ 903688166, (cm) null, (cs) null);
                a(((cK968.K[4] + 520) ^ 94) - 903688624, llIIIIIllIIIIII);
                ct llIIIIIllIIIlII = llIIIIIllIIIIII.a();
                llIIIIIllIIIlII.a |= cK968.K[14] - 586648924;
                int llIIIIIllIIIIll = cK968.K[5] - 1168746791;
                while (llIIIIIllIIIIll < llIIIIIlIllllll.length) {
                    a(cK968.K[4] - 903688166, llIIIIIlIllllll[llIIIIIllIIIIll]);
                    ct llIIIIIllIIIlII2 = llIIIIIlIllllll[llIIIIIllIIIIll].a();
                    llIIIIIllIIIlII2.a |= cK968.K[7] ^ 249687405;
                    llIIIIIllIIIIll++;
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                this.R -= ((cK968.K[12] ^ 401) + 864) ^ 1055414158;
                a(this.R, llIIIIIllIIIIII);
                int llIIIIIllIIIIlI = ((cK968.K[6] + 244) ^ 242) - 368121914;
                while (llIIIIIllIIIIlI < llIIIIIlIllllll.length) {
                    a(this.R, llIIIIIlIllllll[llIIIIIllIIIIlI]);
                    llIIIIIllIIIIlI++;
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
            b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, int] */
    @Override // emu.MethodVisitor
    public final AnnotationVisitor visitParameterAnnotation(int llIIIIlllIIllIl, String llIIIIlllIIllII, boolean llIIIIlllIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        ci llIIIIlllIIlIlI = new ci();
        if (mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688179, ((cK968.K[4] + 520) ^ 94) - 903645345).equals(llIIIIlllIIllII)) {
            this.q = Math.max(this.q, llIIIIlllIIllIl + (cK968.K[14] - 586648939));
            return new cg(this.b, cK968.K[5] - 1168746791, llIIIIlllIIlIlI, (ci) null, cK968.K[4] - 903688166);
        }
        llIIIIlllIIlIlI.b(this.b.a(llIIIIlllIIllII)).b(cK968.K[7] ^ 249687421);
        cg llIIIIlllIIllll = new cg(this.b, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, llIIIIlllIIlIlI, llIIIIlllIIlIlI, ((cK968.K[6] + 244) ^ 242) - 368121912);
        if (llIIIIlllIIlIll) {
            if (this.o == null) {
                this.o = new cg[cy.c(this.k).length];
            }
            llIIIIlllIIllll.a = this.o[llIIIIlllIIllIl];
            this.o[llIIIIlllIIllIl] = llIIIIlllIIllll;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            if (this.p == null) {
                this.p = new cg[cy.c(this.k).length];
            }
            llIIIIlllIIllll.a = this.p[llIIIIlllIIllIl];
            this.p[llIIIIlllIIllIl] = llIIIIlllIIllll;
        }
        return llIIIIlllIIllll;
    }

    @Override // emu.MethodVisitor
    public final void visitIntInsn(int llIIIIllIIlIllI, int llIIIIllIIlIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.Q != null) {
            if (this.N == 0) {
                this.Q.f.a(llIIIIllIIlIllI, llIIIIllIIlIIlI, (cm) null, (cs) null);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (llIIIIllIIlIllI != ((cK968.K[11] + 249) ^ 885) - 790947147) {
                int i3 = this.R + (cK968.K[4] ^ 903688167);
                if (i3 > this.S) {
                    this.S = i3;
                }
                this.R = i3;
            }
        }
        if (llIIIIllIIlIllI != ((cK968.K[4] + 520) ^ 94) - 903688607) {
            this.s.a(llIIIIllIIlIllI, llIIIIllIIlIIlI);
            return;
        }
        this.s.b(llIIIIllIIlIllI, llIIIIllIIlIIlI);
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v77, types: [int] */
    /* JADX WARN: Type inference failed for: r2v93, types: [int] */
    @Override // emu.MethodVisitor
    public final void visitMaxs(int i, int i2) {
        int i3;
        int i4;
        int iA;
        int iA2;
        int i5;
        String strMS;
        int i6 = cK968.K[0];
        if (((i6 * (i6 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.N != 0) {
            if (this.N != cK968.K[4] - 903688165) {
                this.t = i;
                this.u = i2;
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
                return;
            }
            cr crVar = this.C;
            while (crVar != null) {
                ct ctVar = crVar.a;
                ct ctVar2 = crVar.c;
                ct ctVar3 = crVar.b;
                while (ctVar != ctVar3) {
                    cn cnVar = new cn();
                    cnVar.a = ((cK968.K[8] + 526) ^ 443) - (-1740871876);
                    cnVar.b = ctVar2;
                    if ((ctVar.a & (((cK968.K[2] + 374) ^ 28) - 1318588930)) == 0) {
                        cnVar.c = ctVar.h;
                        ctVar.h = cnVar;
                        int i8 = cK968.K[1];
                        if (((i8 * (i8 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        cnVar.c = ctVar.h.c.c;
                        ctVar.h.c.c = cnVar;
                    }
                    ctVar = ctVar.g;
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                crVar = crVar.f;
                int i10 = cK968.K[1];
                if (((i10 * (i10 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            if (this.M > 0) {
                int i11 = ((cK968.K[0] + 905) ^ 804) - 1240755335;
                this.O.a((ct) null, 1L, this.M);
                ct ctVar4 = this.O;
                while (ctVar4 != null) {
                    if ((ctVar4.a & (((cK968.K[7] + 448) ^ 742) - 249687387)) != 0) {
                        ct ctVar5 = ctVar4.h.c.b;
                        if ((ctVar5.a & (cK968.K[6] ^ 368120788)) == 0) {
                            i11++;
                            ctVar5.a((ct) null, ((((long) i11) / 32) << (cK968.K[15] ^ 503729941)) | (1 << (i11 % (((cK968.K[6] ^ 601) + 152) ^ 368121349))), this.M);
                        }
                    }
                    ctVar4 = ctVar4.g;
                    int i12 = cK968.K[1];
                    if (((i12 * (i12 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                ct ctVar6 = this.O;
                while (ctVar6 != null) {
                    if ((ctVar6.a & ((-1055413566) + cK968.K[12])) != 0) {
                        ct ctVar7 = this.O;
                        while (ctVar7 != null) {
                            ctVar7.a &= (-586649965) + cK968.K[14];
                            ctVar7 = ctVar7.g;
                            int i13 = cK968.K[1];
                            if (((i13 * (i13 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        ctVar6.h.c.b.a(ctVar6, 0L, this.M);
                    }
                    ctVar6 = ctVar6.g;
                    int i14 = cK968.K[1];
                    if (((i14 * (i14 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
            int i15 = cK968.K[9] ^ 1518186691;
            ct ctVar8 = this.O;
            while (ctVar8 != null) {
                ct ctVar9 = ctVar8;
                ctVar8 = ctVar8.i;
                int i16 = ctVar9.d;
                int i17 = i16 + ctVar9.e;
                if (i17 > i15) {
                    i15 = i17;
                }
                cn cnVar2 = ctVar9.h;
                if ((ctVar9.a & (cK968.K[15] ^ 503730101)) != 0) {
                    cnVar2 = cnVar2.c;
                }
                while (cnVar2 != null) {
                    ct ctVar10 = cnVar2.b;
                    if ((ctVar10.a & (((cK968.K[1] ^ 30) + 292) ^ 740172913)) == 0) {
                        if (cnVar2.a == (((cK968.K[4] ^ 742) + 309) ^ 1243795914)) {
                            i3 = (-1168746790) + cK968.K[5];
                            int i18 = cK968.K[1];
                            if (((i18 * (i18 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            i3 = i16 + cnVar2.a;
                        }
                        ctVar10.d = i3;
                        ctVar10.a |= (-368121804) + cK968.K[6];
                        ctVar10.i = ctVar8;
                        ctVar8 = ctVar10;
                    }
                    cnVar2 = cnVar2.c;
                    int i19 = cK968.K[1];
                    if (((i19 * (i19 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                int i20 = cK968.K[1];
                if (((i20 * (i20 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            this.t = i15;
            return;
        }
        cr crVar2 = this.C;
        while (crVar2 != null) {
            ct ctVarA = crVar2.a.a();
            ct ctVarA2 = crVar2.c.a();
            ct ctVarA3 = crVar2.b.a();
            if (crVar2.d == null) {
                strMS = mS(((cK968.K[11] + 249) ^ 885) - 790947314, cK968.K[4] ^ 903688181, ((cK968.K[4] + 520) ^ 94) - 903644350);
                int i21 = cK968.K[1];
                if (((i21 * (i21 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                strMS = crVar2.d;
            }
            int iD = (cK968.K[14] - 562531692) | this.b.d(strMS);
            ctVarA2.a |= cK968.K[5] - 1168746775;
            while (ctVarA != ctVarA3) {
                cn cnVar3 = new cn();
                cnVar3.a = iD;
                cnVar3.b = ctVarA2;
                cnVar3.c = ctVarA.h;
                ctVarA.h = cnVar3;
                ctVarA = ctVarA.g;
                int i22 = cK968.K[1];
                if (((i22 * (i22 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            crVar2 = crVar2.f;
            int i23 = cK968.K[1];
            if (((i23 * (i23 + 1)) & 1) != 0) {
                throw null;
            }
        }
        cq cqVar = this.O.f;
        cqVar.a(this.b, this.h, cy.c(this.k), this.u);
        a(cqVar);
        int i24 = cK968.K[4] - 903688166;
        ct ctVar11 = this.O;
        while (ctVar11 != null) {
            ct ctVar12 = ctVar11;
            ctVar11 = ctVar11.i;
            ctVar12.i = null;
            cq cqVar2 = ctVar12.f;
            if ((ctVar12.a & (cK968.K[7] ^ 249687405)) != 0) {
                ctVar12.a |= ((cK968.K[12] ^ 401) + 864) ^ 1055414191;
            }
            ctVar12.a |= ((cK968.K[6] + 244) ^ 242) - 368121850;
            int length = cqVar2.d.length + ctVar12.e;
            if (length > i24) {
                i24 = length;
            }
            cn cnVar4 = ctVar12.h;
            while (cnVar4 != null) {
                ct ctVarA4 = cnVar4.b.a();
                int i25 = cnVar4.a;
                cq cqVar3 = ctVarA4.f;
                cm cmVar = this.b;
                int i26 = ((cK968.K[6] + 388) ^ 247) - 368122287;
                int length2 = cqVar2.c.length;
                int length3 = cqVar2.d.length;
                if (cqVar3.c == null) {
                    cqVar3.c = new int[length2];
                    i26 = (-1518186690) + cK968.K[9];
                }
                int i27 = cK968.K[3] ^ 954838593;
                while (i27 < length2) {
                    if (cqVar2.e == null || i27 >= cqVar2.e.length || (i5 = cqVar2.e[i27]) == 0) {
                        iA2 = cqVar2.c[i27];
                    } else {
                        int i28 = i5 & (cK968.K[13] - 838899231);
                        int i29 = i5 & (((cK968.K[2] + 714) ^ 165) - 1066931031);
                        if (i29 == (cK968.K[12] ^ 1021859262)) {
                            iA2 = i28 + cqVar2.c[i5 & (cK968.K[9] - 1501409476)];
                            int i30 = cK968.K[1];
                            if (((i30 * (i30 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else if (i29 == (((cK968.K[9] ^ 808) + 936) ^ 1501411219)) {
                            iA2 = i28 + cqVar2.d[length3 - (i5 & (((cK968.K[0] + 194) ^ 441) - 1223978342))];
                            int i31 = cK968.K[1];
                            if (((i31 * (i31 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            iA2 = i5;
                            int i32 = cK968.K[1];
                            if (((i32 * (i32 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                    if (cqVar2.h != null) {
                        iA2 = cqVar2.a(cmVar, iA2);
                    }
                    i26 |= cq.a(cmVar, iA2, cqVar3.c, i27) ? 1 : 0;
                    i27++;
                    int i33 = cK968.K[1];
                    if (((i33 * (i33 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                if (i25 > 0) {
                    int i34 = (-570463775) + cK968.K[13];
                    while (i34 < length2) {
                        i26 |= cq.a(cmVar, cqVar2.c[i34], cqVar3.c, i34) ? 1 : 0;
                        i34++;
                        int i35 = cK968.K[1];
                        if (((i35 * (i35 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    if (cqVar3.d == null) {
                        cqVar3.d = new int[cK968.K[6] ^ 368121813];
                        i26 = ((cK968.K[15] ^ 262) + 4) ^ 503729718;
                    }
                    i26 |= cq.a(cmVar, i25, cqVar3.d, ((cK968.K[7] ^ 553) + 602) ^ 249688494) ? 1 : 0;
                    int i36 = cK968.K[1];
                    if (((i36 * (i36 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    int length4 = cqVar2.d.length + cqVar2.b.d;
                    if (cqVar3.d == null) {
                        cqVar3.d = new int[length4 + cqVar2.g];
                        i26 = ((cK968.K[15] ^ 799) + 720) ^ 503729915;
                    }
                    int i37 = ((cK968.K[10] ^ 391) + 502) ^ 221372093;
                    while (i37 < length4) {
                        int iA3 = cqVar2.d[i37];
                        if (cqVar2.h != null) {
                            iA3 = cqVar2.a(cmVar, iA3);
                        }
                        i26 |= cq.a(cmVar, iA3, cqVar3.d, i37) ? 1 : 0;
                        i37++;
                        int i38 = cK968.K[1];
                        if (((i38 * (i38 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    int i39 = ((cK968.K[5] ^ 574) + 734) ^ 1168748023;
                    while (i39 < cqVar2.g) {
                        int i40 = cqVar2.f[i39];
                        int i41 = i40 & (cK968.K[7] ^ (-18748035));
                        int i42 = i40 & (((cK968.K[7] + 201) ^ 595) - (-1971179));
                        if (i42 == cK968.K[13] - 536909343) {
                            iA = i41 + cqVar2.c[i40 & (((cK968.K[2] + 110) ^ 745) - 1301812096)];
                            int i43 = cK968.K[1];
                            if (((i43 * (i43 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else if (i42 == (((cK968.K[7] ^ 748) + 697) ^ 232911434)) {
                            iA = i41 + cqVar2.d[length3 - (i40 & (cK968.K[3] ^ 940986814))];
                            int i44 = cK968.K[1];
                            if (((i44 * (i44 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            iA = i40;
                        }
                        if (cqVar2.h != null) {
                            iA = cqVar2.a(cmVar, iA);
                        }
                        i26 |= cq.a(cmVar, iA, cqVar3.d, length4 + i39) ? 1 : 0;
                        i39++;
                        int i45 = cK968.K[1];
                        if (((i45 * (i45 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
                if (i26 != 0 && ctVarA4.i == null) {
                    ctVarA4.i = ctVar11;
                    ctVar11 = ctVarA4;
                }
                cnVar4 = cnVar4.c;
                int i46 = cK968.K[1];
                if (((i46 * (i46 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int i47 = cK968.K[1];
            if (((i47 * (i47 + 1)) & 1) != 0) {
                throw null;
            }
        }
        this.t = i24;
        ct ctVar13 = this.O;
        while (ctVar13 != null) {
            cq cqVar4 = ctVar13.f;
            if ((ctVar13.a & (((cK968.K[2] + 230) ^ 977) - 1318588863)) != 0) {
                a(cqVar4);
            }
            if ((ctVar13.a & (((cK968.K[7] + 871) ^ 141) - 249688105)) == 0) {
                ct ctVar14 = ctVar13.g;
                int i48 = ctVar13.c;
                if (ctVar14 == null) {
                    i4 = this.s.b;
                    int i49 = cK968.K[1];
                    if (((i49 * (i49 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    i4 = ctVar14.c;
                }
                int i50 = i4 - (((cK968.K[10] ^ 984) + 912) ^ 221372969);
                if (i50 >= i48) {
                    int i51 = i48;
                    while (i51 < i50) {
                        this.s.a[i51] = (-1168746791) + cK968.K[5];
                        i51++;
                        int i52 = cK968.K[1];
                        if (((i52 * (i52 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    this.s.a[i50] = cK968.K[9] - 1518186756;
                    a(i48, ((cK968.K[5] ^ 598) + 452) ^ 1168747829, cK968.K[12] ^ 1055413695);
                    int[] iArr = this.A;
                    int i53 = this.z;
                    this.z = i53 + (cK968.K[9] ^ 1518186690);
                    iArr[i53] = (((cK968.K[5] ^ 247) + 229) ^ 1155115701) | this.b.d(mS(((cK968.K[14] + 653) ^ 333) - 586649247, ((cK968.K[12] + 434) ^ 403) - 1055413968, cK968.K[7] - 249643147));
                    c();
                }
            }
            ctVar13 = ctVar13.g;
            int i54 = cK968.K[1];
            if (((i54 * (i54 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int i55 = cK968.K[1];
        if (((i55 * (i55 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // emu.MethodVisitor
    public final void visitVarInsn(int llIIIIllIIIIlII, int llIIIIllIIIIIll) {
        int llIIIIllIIIIllI;
        int llIIIIllIIIlIII;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.Q != null) {
            if (this.N == 0) {
                this.Q.f.a(llIIIIllIIIIlII, llIIIIllIIIIIll, (cm) null, (cs) null);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (llIIIIllIIIIlII == ((cK968.K[11] + 249) ^ 885) - 790947166) {
                ct llIIIIllIIIlIll = this.Q;
                llIIIIllIIIlIll.a |= cK968.K[4] ^ 903687910;
                this.Q.d = this.R;
                b();
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                int llIIIIllIIIlIlI = this.R + cq.a[llIIIIllIIIIlII];
                if (llIIIIllIIIlIlI > this.S) {
                    this.S = llIIIIllIIIlIlI;
                }
                this.R = llIIIIllIIIlIlI;
            }
        }
        if (this.N != ((cK968.K[4] + 520) ^ 94) - 903688622) {
            if (llIIIIllIIIIlII == cK968.K[14] - 586648918 || llIIIIllIIIIlII == cK968.K[5] - 1168746767 || llIIIIllIIIIlII == cK968.K[4] - 903688111 || llIIIIllIIIIlII == (cK968.K[7] ^ 249687364)) {
                llIIIIllIIIlIII = llIIIIllIIIIIll + (((cK968.K[6] + 244) ^ 242) - 368121912);
            } else {
                llIIIIllIIIlIII = llIIIIllIIIIIll + (((cK968.K[12] ^ 401) + 864) ^ 1055414158);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            if (llIIIIllIIIlIII > this.u) {
                this.u = llIIIIllIIIlIII;
            }
        }
        if (llIIIIllIIIIIll < ((cK968.K[6] + 388) ^ 247) - 368122283 && llIIIIllIIIIlII != (-1518186522) + cK968.K[9]) {
            if (llIIIIllIIIIlII < (cK968.K[3] ^ 954838647)) {
                llIIIIllIIIIllI = (cK968.K[13] - 570463749) + ((llIIIIllIIIIlII - (((cK968.K[2] + 714) ^ 165) - 1318589250)) << (cK968.K[12] ^ 1055413692)) + llIIIIllIIIIIll;
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                llIIIIllIIIIllI = (cK968.K[9] - 1518186632) + ((llIIIIllIIIIlII - (((cK968.K[9] ^ 808) + 936) ^ 1518188453)) << (((cK968.K[0] + 194) ^ 441) - 1240755555)) + llIIIIllIIIIIll;
            }
            this.s.a(llIIIIllIIIIllI);
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (llIIIIllIIIIIll >= (-570463519) + cK968.K[13]) {
            this.s.a(cK968.K[6] ^ 368121616).b(llIIIIllIIIIlII, llIIIIllIIIIIll);
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            this.s.a(llIIIIllIIIIlII, llIIIIllIIIIIll);
        }
        if (llIIIIllIIIIlII < (((cK968.K[15] ^ 262) + 4) ^ 503729665) || this.N != 0 || this.B <= 0) {
            return;
        }
        visitLabel(new ct());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [boolean, int] */
    @Override // emu.MethodVisitor
    public final void visitTableSwitchInsn(int llIIIIIlllIlIll, int llIIIIIlllIlIlI, ct ctVar, ct[] ctVarArr) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIIIIIlllIIlll = this.s.b;
        this.s.a(((cK968.K[11] + 249) ^ 885) - 790947165);
        ci llIIIIIlllIIllI = this.s;
        llIIIIIlllIIllI.b += ((cK968.K[4] ^ 903688162) - (this.s.b % (((cK968.K[4] + 520) ^ 94) - 903688620))) % (cK968.K[14] - 586648936);
        ctVar.a(this.s, llIIIIIlllIIlll, (boolean) (cK968.K[5] - 1168746790));
        this.s.c(llIIIIIlllIlIll).c(llIIIIIlllIlIlI);
        int llIIIIIlllIlIll2 = cK968.K[4] - 903688166;
        while (llIIIIIlllIlIll2 < ctVarArr.length) {
            ctVarArr[llIIIIIlllIlIll2].a(this.s, llIIIIIlllIIlll, cK968.K[7] ^ 249687420);
            llIIIIIlllIlIll2++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        a(ctVar, ctVarArr);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    @Override // emu.MethodVisitor
    public final AnnotationVisitor visitAnnotationDefault() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.l = new ci();
        return new cg(this.b, ((cK968.K[11] + 249) ^ 885) - 790947335, this.l, (ci) null, cK968.K[4] ^ 903688166);
    }

    @Override // emu.MethodVisitor
    public final void visitIincInsn(int llIIIIIlllllIIl, int llIIIIIlllllIII) {
        int llIIIIIlllllIll;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.Q != null && this.N == 0) {
            this.Q.f.a(((cK968.K[11] + 249) ^ 885) - 790947203, llIIIIIlllllIIl, (cm) null, (cs) null);
        }
        if (this.N != (cK968.K[4] ^ 903688164) && (llIIIIIlllllIll = llIIIIIlllllIIl + (((cK968.K[4] + 520) ^ 94) - 903688623)) > this.u) {
            this.u = llIIIIIlllllIll;
        }
        if (llIIIIIlllllIIl > cK968.K[14] - 586648685 || llIIIIIlllllIII > cK968.K[5] - 1168746664 || llIIIIIlllllIII < cK968.K[4] - 903688294) {
            this.s.a(((cK968.K[12] ^ 401) + 864) ^ 1055414091).b(((cK968.K[6] + 244) ^ 242) - 368121782, llIIIIIlllllIIl).b(llIIIIIlllllIII);
            return;
        }
        this.s.a(cK968.K[7] ^ 249687545).a(llIIIIIlllllIIl, llIIIIIlllllIII);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // emu.MethodVisitor
    public final void visitMultiANewArrayInsn(String llIIIIIlIllIlII, int llIIIIIlIllIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        cs csVarB = this.b.b(llIIIIIlIllIlII);
        if (this.Q != null) {
            if (this.N == 0) {
                this.Q.f.a(((cK968.K[11] + 249) ^ 885) - 790947138, llIIIIIlIllIIll, this.b, csVarB);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                this.R += (cK968.K[4] ^ 903688167) - llIIIIIlIllIIll;
            }
        }
        this.s.b(((cK968.K[4] + 520) ^ 94) - 903688427, csVarB.a).a(llIIIIIlIllIIll);
    }

    public void b() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.N == 0) {
            ct lIllllllllIllll = new ct();
            lIllllllllIllll.f = new cq();
            lIllllllllIllll.f.b = lIllllllllIllll;
            lIllllllllIllll.a(this.s.b, this.s.a);
            this.P.g = lIllllllllIllll;
            this.P = lIllllllllIllll;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            this.Q.e = this.S;
        }
        this.Q = null;
    }

    public void a(int lIlllllllIIIlll, int lIlllllllIIIllI, int lIlllllllIIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlllllllIIIlII = lIlllllllIIIllI + (((cK968.K[11] + 249) ^ 885) - 790947332) + lIlllllllIIIlIl;
        if (this.A == null || this.A.length < lIlllllllIIIlII) {
            this.A = new int[lIlllllllIIIlII];
        }
        this.A[cK968.K[4] ^ 903688166] = lIlllllllIIIlll;
        this.A[((cK968.K[4] + 520) ^ 94) - 903688623] = lIlllllllIIIllI;
        this.A[cK968.K[14] - 586648938] = lIlllllllIIIlIl;
        this.z = cK968.K[5] - 1168746788;
    }

    @Override // emu.MethodVisitor
    public final void visitInsn(int llIIIIllIlIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.s.a(llIIIIllIlIIIII);
        if (this.Q != null) {
            if (this.N == 0) {
                this.Q.f.a(llIIIIllIlIIIII, ((cK968.K[11] + 249) ^ 885) - 790947335, (cm) null, (cs) null);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                int llIIIIllIlIIIlI = this.R + cq.a[llIIIIllIlIIIII];
                if (llIIIIllIlIIIlI > this.S) {
                    this.S = llIIIIllIlIIIlI;
                }
                this.R = llIIIIllIlIIIlI;
            }
            if ((llIIIIllIlIIIII < (cK968.K[4] ^ 903688010) || llIIIIllIlIIIII > ((cK968.K[4] + 520) ^ 94) - 903688447) && llIIIIllIlIIIII != cK968.K[14] - 586648749) {
                return;
            }
            b();
        }
    }

    @Override // emu.MethodVisitor
    public final void visitLineNumber(int llIIIIIIllllIIl, ct llIIIIIIllllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.J == null) {
            this.J = new ci();
        }
        this.I += ((cK968.K[11] + 249) ^ 885) - 790947334;
        this.J.b(llIIIIIIllllIII.c);
        this.J.b(llIIIIIIllllIIl);
    }

    @Override // emu.MethodVisitor
    public final void visitTypeInsn(int llIIIIlIlllIllI, String llIIIIlIlllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        cs csVarB = this.b.b(llIIIIlIlllIlIl);
        if (this.Q != null) {
            if (this.N == 0) {
                this.Q.f.a(llIIIIlIlllIllI, this.s.b, this.b, csVarB);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (llIIIIlIlllIllI == ((cK968.K[11] + 249) ^ 885) - 790947148) {
                int llIIIIlIllllIII = this.R + (cK968.K[4] ^ 903688167);
                if (llIIIIlIllllIII > this.S) {
                    this.S = llIIIIlIllllIII;
                }
                this.R = llIIIIlIllllIII;
            }
        }
        this.s.b(llIIIIlIlllIllI, csVarB.a);
    }

    public static void a(byte[] lIlllllIIIlllII, int lIlllllIIIllIll, int lIlllllIIIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            lIlllllIIIlllII[lIlllllIIIllIll] = (byte) (lIlllllIIIllIlI >>> (((cK968.K[11] + 249) ^ 885) - 790947327));
            lIlllllIIIlllII[lIlllllIIIllIll + (cK968.K[4] ^ 903688167)] = (byte) lIlllllIIIllIlI;
        }
    }

    public static int a(int[] lIlllllIIIIllll, int[] lIlllllIIIIlllI, int lIlllllIIIIllIl, int lIlllllIIIIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlllllIIIIlIll = lIlllllIIIIllII - lIlllllIIIIllIl;
        int lIlllllIIIlIIII = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lIlllllIIIlIIII < lIlllllIIIIllll.length) {
            if (lIlllllIIIIllIl < lIlllllIIIIllll[lIlllllIIIlIIII] && lIlllllIIIIllll[lIlllllIIIlIIII] <= lIlllllIIIIllII) {
                lIlllllIIIIlIll += lIlllllIIIIlllI[lIlllllIIIlIIII];
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIlllllIIIIllII < lIlllllIIIIllll[lIlllllIIIlIIII] && lIlllllIIIIllll[lIlllllIIIlIIII] <= lIlllllIIIIllIl) {
                lIlllllIIIIlIll -= lIlllllIIIIlllI[lIlllllIIIlIIII];
            }
            lIlllllIIIlIIII++;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return lIlllllIIIIlIll;
    }

    public static int a(byte[] lIlllllIIlIllll, int lIlllllIIlIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((lIlllllIIlIllll[lIlllllIIlIlllI] & (((cK968.K[11] + 249) ^ 885) - 790947080)) << (cK968.K[4] ^ 903688174)) | (lIlllllIIlIllll[lIlllllIIlIlllI + (((cK968.K[4] + 520) ^ 94) - 903688623)] & (cK968.K[14] - 586648685));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // emu.MethodVisitor
    public final void visitCode() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // emu.MethodVisitor
    public final void visitFrame(int llIIIIllIllIIIl, int llIIIIllIllIIII, Object[] llIIIIllIlIllll, int llIIIIllIlIlllI, Object[] llIIIIllIlIllIl) {
        int llIIIIllIllIIll;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.N != 0) {
            if (llIIIIllIllIIIl == ((cK968.K[11] + 249) ^ 885) - 790947336) {
                a(this.s.b, llIIIIllIllIIII, llIIIIllIlIlllI);
                int llIIIIllIllIlIl = cK968.K[4] ^ 903688166;
                while (llIIIIllIllIlIl < llIIIIllIllIIII) {
                    if (llIIIIllIlIllll[llIIIIllIllIlIl] instanceof String) {
                        int[] iArr = this.A;
                        int i2 = this.z;
                        this.z = i2 + (((cK968.K[4] + 520) ^ 94) - 903688623);
                        iArr[i2] = (cK968.K[14] - 562531692) | this.b.d((String) llIIIIllIlIllll[llIIIIllIllIlIl]);
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (llIIIIllIlIllll[llIIIIllIllIlIl] instanceof Integer) {
                        int[] iArr2 = this.A;
                        int i4 = this.z;
                        this.z = i4 + (cK968.K[5] - 1168746790);
                        iArr2[i4] = ((Integer) llIIIIllIlIllll[llIIIIllIllIlIl]).intValue();
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        int[] iArr3 = this.A;
                        int i6 = this.z;
                        this.z = i6 + (cK968.K[4] - 903688165);
                        iArr3[i6] = (cK968.K[7] ^ 258076029) | this.b.a("", ((ct) llIIIIllIlIllll[llIIIIllIllIlIl]).c);
                    }
                    llIIIIllIllIlIl++;
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                int llIIIIllIllIlIl2 = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
                while (llIIIIllIllIlIl2 < llIIIIllIlIlllI) {
                    if (llIIIIllIlIllIl[llIIIIllIllIlIl2] instanceof String) {
                        int[] iArr4 = this.A;
                        int i8 = this.z;
                        this.z = i8 + (((cK968.K[6] + 244) ^ 242) - 368121913);
                        iArr4[i8] = (((cK968.K[6] + 388) ^ 247) - 344005039) | this.b.d((String) llIIIIllIlIllIl[llIIIIllIllIlIl2]);
                        int i9 = cK968.K[1];
                        if (((i9 * (i9 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (llIIIIllIlIllIl[llIIIIllIllIlIl2] instanceof Integer) {
                        int[] iArr5 = this.A;
                        int i10 = this.z;
                        this.z = i10 + (-1518186690) + cK968.K[9];
                        iArr5[i10] = ((Integer) llIIIIllIlIllIl[llIIIIllIllIlIl2]).intValue();
                        int i11 = cK968.K[1];
                        if (((i11 * (i11 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        int[] iArr6 = this.A;
                        int i12 = this.z;
                        this.z = i12 + (cK968.K[3] ^ 954838592);
                        iArr6[i12] = (cK968.K[13] - 545297951) | this.b.a("", ((ct) llIIIIllIlIllIl[llIIIIllIllIlIl2]).c);
                    }
                    llIIIIllIllIlIl2++;
                    int i13 = cK968.K[1];
                    if (((i13 * (i13 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                c();
                int i14 = cK968.K[1];
                if (((i14 * (i14 + 1)) & 1) != 0) {
                    throw null;
                }
                return;
            }
            if (this.w == null) {
                this.w = new ci();
                llIIIIllIllIIll = this.s.b;
                int i15 = cK968.K[1];
                if (((i15 * (i15 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                llIIIIllIllIIll = (this.s.b - this.x) - (((cK968.K[2] + 714) ^ 165) - 1318589270);
            }
            switch (llIIIIllIllIIIl) {
                case 0:
                    this.w.a(cK968.K[12] ^ 1055413569).b(llIIIIllIllIIll).b(llIIIIllIllIIII);
                    int llIIIIllIllIIIl2 = cK968.K[9] - 1518186691;
                    while (llIIIIllIllIIIl2 < llIIIIllIllIIII) {
                        a(llIIIIllIlIllll[llIIIIllIllIIIl2]);
                        llIIIIllIllIIIl2++;
                        int i16 = cK968.K[1];
                        if (((i16 * (i16 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    this.w.b(llIIIIllIlIlllI);
                    int llIIIIllIllIIIl3 = ((cK968.K[9] ^ 808) + 936) ^ 1518188435;
                    while (llIIIIllIllIIIl3 < llIIIIllIlIlllI) {
                        a(llIIIIllIlIllIl[llIIIIllIllIIIl3]);
                        llIIIIllIllIIIl3++;
                        int i17 = cK968.K[1];
                        if (((i17 * (i17 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    int i18 = cK968.K[1];
                    if (((i18 * (i18 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 1:
                    this.w.a(llIIIIllIllIIII + (((cK968.K[0] + 194) ^ 441) - 1240755306)).b(llIIIIllIllIIll);
                    int llIIIIllIllIIIl4 = (-570463775) + cK968.K[13];
                    while (llIIIIllIllIIIl4 < llIIIIllIllIIII) {
                        a(llIIIIllIlIllll[llIIIIllIllIIIl4]);
                        llIIIIllIllIIIl4++;
                        int i19 = cK968.K[1];
                        if (((i19 * (i19 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    int i20 = cK968.K[1];
                    if (((i20 * (i20 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 2:
                    this.w.a((cK968.K[6] ^ 368121647) - llIIIIllIllIIII).b(llIIIIllIllIIll);
                    int i21 = cK968.K[1];
                    if (((i21 * (i21 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 3:
                    if (llIIIIllIllIIll < (((cK968.K[15] ^ 262) + 4) ^ 503729783)) {
                        this.w.a(llIIIIllIllIIll);
                        int i22 = cK968.K[1];
                        if (((i22 * (i22 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        this.w.a(((cK968.K[7] ^ 553) + 602) ^ 249688405).b(llIIIIllIllIIll);
                        int i23 = cK968.K[1];
                        if (((i23 * (i23 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                case 4:
                    if (llIIIIllIllIIll < (((cK968.K[15] ^ 799) + 720) ^ 503729850)) {
                        this.w.a(llIIIIllIllIIll + (((cK968.K[10] ^ 391) + 502) ^ 221372157));
                        int i24 = cK968.K[1];
                        if (((i24 * (i24 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        this.w.a(((cK968.K[5] ^ 574) + 734) ^ 1168747776).b(llIIIIllIllIIll);
                    }
                    a(llIIIIllIlIllIl[cK968.K[7] ^ 249687421]);
                    break;
            }
            this.x = this.s.b;
            this.v += ((cK968.K[7] + 201) ^ 595) - 249687060;
        }
    }

    @Override // emu.MethodVisitor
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

    @Override // emu.MethodVisitor
    public final void visitLdcInsn(Object llIIIIlIIIIlIlI) {
        int llIIIIlIIIIllII;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        cs llIIIIlIIIIlIIl = this.b.a(llIIIIlIIIIlIlI);
        if (this.Q != null) {
            if (this.N == 0) {
                this.Q.f.a(((cK968.K[11] + 249) ^ 885) - 790947317, cK968.K[4] ^ 903688166, this.b, llIIIIlIIIIlIIl);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                if (llIIIIlIIIIlIIl.b == ((cK968.K[4] + 520) ^ 94) - 903688619 || llIIIIlIIIIlIIl.b == cK968.K[14] - 586648934) {
                    llIIIIlIIIIllII = this.R + (cK968.K[4] - 903688164);
                } else {
                    llIIIIlIIIIllII = this.R + (cK968.K[5] - 1168746790);
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                if (llIIIIlIIIIllII > this.S) {
                    this.S = llIIIIlIIIIllII;
                }
                this.R = llIIIIlIIIIllII;
            }
        }
        int i4 = llIIIIlIIIIlIIl.a;
        if (llIIIIlIIIIlIIl.b == (cK968.K[7] ^ 249687416) || llIIIIlIIIIlIIl.b == (((cK968.K[12] ^ 401) + 864) ^ 1055414153)) {
            this.s.b(cK968.K[3] ^ 954838613, i4);
            return;
        }
        if (i4 >= ((cK968.K[6] + 244) ^ 242) - 368121658) {
            this.s.b(((cK968.K[6] + 388) ^ 247) - 368122268, i4);
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        this.s.a((-1518186673) + cK968.K[9], i4);
        int i6 = cK968.K[1];
        if (((i6 * (i6 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void a(Object lIllllllIIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIllllllIIIlIIl instanceof String) {
            this.w.a(((cK968.K[11] + 249) ^ 885) - 790947328).b(this.b.c((String) lIllllllIIIlIIl));
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (!(lIllllllIIIlIIl instanceof Integer)) {
            this.w.a(cK968.K[4] ^ 903688174).b(((ct) lIllllllIIIlIIl).c);
            return;
        }
        this.w.a(((Integer) lIllllllIIIlIIl).intValue());
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // emu.MethodVisitor
    public final void visitFieldInsn(int llIIIIlIllIIIlI, String llIIIIlIllIIIIl, String llIIIIlIllIIIII, String llIIIIlIlIlllll) {
        int i;
        int llIIIIlIllIIlII;
        int i2;
        int i3;
        int i4;
        int i5 = cK968.K[0];
        if (((i5 * (i5 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        cm cmVar = this.b;
        cmVar.d.a(((cK968.K[11] + 249) ^ 885) - 790947326, llIIIIlIllIIIIl, llIIIIlIllIIIII, llIIIIlIlIlllll);
        cs csVarA = cmVar.a(cmVar.d);
        cs llIIIIlIlIllIll = csVarA;
        if (csVarA == null) {
            cmVar.a(cK968.K[4] ^ 903688175, cmVar.c(llIIIIlIllIIIIl), cmVar.a(llIIIIlIllIIIII, llIIIIlIlIlllll));
            int i6 = cmVar.c;
            cmVar.c = i6 + (((cK968.K[4] + 520) ^ 94) - 903688623);
            llIIIIlIlIllIll = new cs(i6, cmVar.d);
            cmVar.b(llIIIIlIlIllIll);
        }
        if (this.Q != null) {
            if (this.N == 0) {
                this.Q.f.a(llIIIIlIllIIIlI, cK968.K[14] - 586648940, this.b, llIIIIlIlIllIll);
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                char cCharAt = llIIIIlIlIlllll.charAt(cK968.K[5] - 1168746791);
                switch (llIIIIlIllIIIlI) {
                    case 178:
                        int i8 = this.R;
                        if (cCharAt == cK968.K[4] - 903688098 || cCharAt == (cK968.K[7] ^ 249687351)) {
                            i4 = ((cK968.K[6] + 244) ^ 242) - 368121912;
                        } else {
                            i4 = ((cK968.K[12] ^ 401) + 864) ^ 1055414158;
                            int i9 = cK968.K[1];
                            if (((i9 * (i9 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        llIIIIlIllIIlII = i8 + i4;
                        int i10 = cK968.K[1];
                        if (((i10 * (i10 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 179:
                        int i11 = this.R;
                        if (cCharAt == ((cK968.K[6] + 388) ^ 247) - 368122219 || cCharAt == (-1518186617) + cK968.K[9]) {
                            i3 = cK968.K[13] - 570463777;
                        } else {
                            i3 = cK968.K[3] ^ (-954838594);
                            int i12 = cK968.K[1];
                            if (((i12 * (i12 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        llIIIIlIllIIlII = i11 + i3;
                        int i13 = cK968.K[1];
                        if (((i13 * (i13 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 180:
                        int i14 = this.R;
                        if (cCharAt == ((cK968.K[2] + 714) ^ 165) - 1318589203 || cCharAt == (cK968.K[12] ^ 1055413748)) {
                            i2 = ((cK968.K[9] ^ 808) + 936) ^ 1518188434;
                        } else {
                            i2 = cK968.K[9] - 1518186691;
                            int i15 = cK968.K[1];
                            if (((i15 * (i15 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        llIIIIlIllIIlII = i14 + i2;
                        int i16 = cK968.K[1];
                        if (((i16 * (i16 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    default:
                        int i17 = this.R;
                        if (cCharAt == ((cK968.K[0] + 194) ^ 441) - 1240755489 || cCharAt == (-570463701) + cK968.K[13]) {
                            i = ((cK968.K[15] ^ 262) + 4) ^ (-503729718);
                        } else {
                            i = cK968.K[6] ^ (-368121814);
                            int i18 = cK968.K[1];
                            if (((i18 * (i18 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        llIIIIlIllIIlII = i17 + i;
                        break;
                }
                if (llIIIIlIllIIlII > this.S) {
                    this.S = llIIIIlIllIIlII;
                }
                this.R = llIIIIlIllIIlII;
            }
        }
        this.s.b(llIIIIlIllIIIlI, llIIIIlIlIllIll.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [boolean, int] */
    @Override // emu.MethodVisitor
    public final void visitLookupSwitchInsn(ct ctVar, int[] llIIIIIllIlIlII, ct[] ctVarArr) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i2 = this.s.b;
        this.s.a(((cK968.K[11] + 249) ^ 885) - 790947164);
        ci llIIIIIllIlIIIl = this.s;
        llIIIIIllIlIIIl.b += ((cK968.K[4] ^ 903688162) - (this.s.b % (((cK968.K[4] + 520) ^ 94) - 903688620))) % (cK968.K[14] - 586648936);
        ctVar.a(this.s, i2, (boolean) (cK968.K[5] - 1168746790));
        this.s.c(ctVarArr.length);
        int llIIIIIllIIlIlI = cK968.K[4] - 903688166;
        while (llIIIIIllIIlIlI < ctVarArr.length) {
            this.s.c(llIIIIIllIlIlII[llIIIIIllIIlIlI]);
            ctVarArr[llIIIIIllIIlIlI].a(this.s, i2, cK968.K[7] ^ 249687420);
            llIIIIIllIIlIlI++;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        a(ctVar, ctVarArr);
    }

    public static void a(int[] lIlllllIIIIIIIl, int[] lIlllllIIIIIIII, ct lIllllIllllllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if ((lIllllIllllllll.a & (((cK968.K[11] + 249) ^ 885) - 790947331)) == 0) {
            lIllllIllllllll.c = a(lIlllllIIIIIIIl, lIlllllIIIIIIII, cK968.K[4] ^ 903688166, lIllllIllllllll.c);
            lIllllIllllllll.a |= ((cK968.K[4] + 520) ^ 94) - 903688620;
        }
    }

    @Override // emu.MethodVisitor
    public final void visitMethodInsn(int llIIIIlIlIIIIIl, String llIIIIlIIllIlIl, String llIIIIlIIllllll, String llIIIIlIIlllllI) {
        int i;
        int i2;
        int llIIIIlIlIIIIll;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIIIlIlIIIIIl == ((cK968.K[11] + 249) ^ 885) - 790947150) {
            i = cK968.K[4] ^ 903688167;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i = ((cK968.K[4] + 520) ^ 94) - 903688624;
        }
        int i5 = i;
        cm llIIIIlIIlllIll = this.b;
        if (i5 != 0) {
            i2 = cK968.K[14] - 586648929;
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i2 = cK968.K[5] - 1168746781;
        }
        int llIIIIlIIlllIlI = i2;
        llIIIIlIIlllIll.d.a(llIIIIlIIlllIlI, llIIIIlIIllIlIl, llIIIIlIIllllll, llIIIIlIIlllllI);
        cs csVarA = llIIIIlIIlllIll.a(llIIIIlIIlllIll.d);
        cs llIIIIlIIlllIIl = csVarA;
        if (csVarA == null) {
            llIIIIlIIlllIll.a(llIIIIlIIlllIlI, llIIIIlIIlllIll.c(llIIIIlIIllIlIl), llIIIIlIIlllIll.a(llIIIIlIIllllll, llIIIIlIIlllllI));
            int i7 = llIIIIlIIlllIll.c;
            llIIIIlIIlllIll.c = i7 + (cK968.K[4] - 903688165);
            llIIIIlIIlllIIl = new cs(i7, llIIIIlIIlllIll.d);
            llIIIIlIIlllIll.b(llIIIIlIIlllIIl);
        }
        int llIIIIlIIlllIII = llIIIIlIIlllIIl.c;
        if (this.Q != null) {
            if (this.N == 0) {
                this.Q.f.a(llIIIIlIlIIIIIl, cK968.K[7] ^ 249687421, this.b, llIIIIlIIlllIIl);
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                if (llIIIIlIIlllIII == 0) {
                    llIIIIlIIlllIII = a(llIIIIlIIlllllI);
                    llIIIIlIIlllIIl.c = llIIIIlIIlllIII;
                }
                if (llIIIIlIlIIIIIl == (((cK968.K[12] ^ 401) + 864) ^ 1055414071)) {
                    llIIIIlIlIIIIll = (this.R - (llIIIIlIIlllIII >> (((cK968.K[6] + 244) ^ 242) - 368121912))) + (llIIIIlIIlllIII & (((cK968.K[6] + 388) ^ 247) - 368122284)) + (-1518186690) + cK968.K[9];
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    llIIIIlIlIIIIll = (this.R - (llIIIIlIIlllIII >> (cK968.K[3] ^ 954838595))) + (llIIIIlIIlllIII & (cK968.K[13] - 570463772));
                }
                if (llIIIIlIlIIIIll > this.S) {
                    this.S = llIIIIlIlIIIIll;
                }
                this.R = llIIIIlIlIIIIll;
            }
        }
        if (i5 == 0) {
            this.s.b(llIIIIlIlIIIIIl, llIIIIlIIlllIIl.a);
            return;
        }
        if (llIIIIlIIlllIII == 0) {
            llIIIIlIIlllIII = a(llIIIIlIIlllllI);
            llIIIIlIIlllIIl.c = llIIIIlIIlllIII;
        }
        this.s.b(((cK968.K[2] + 714) ^ 165) - 1318589086, llIIIIlIIlllIIl.a).a(llIIIIlIIlllIII >> (cK968.K[12] ^ 1055413692), cK968.K[9] - 1518186691);
        int i10 = cK968.K[1];
        if (((i10 * (i10 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // emu.MethodVisitor
    public final void visitLabel(ct llIIIIlIIIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.L |= llIIIIlIIIlIlIl.a(this.s.b, this.s.a);
        if ((llIIIIlIIIlIlIl.a & (((cK968.K[11] + 249) ^ 885) - 790947334)) == 0) {
            if (this.N != 0) {
                if (this.N == cK968.K[5] - 1168746790) {
                    if (this.Q != null) {
                        this.Q.e = this.S;
                        a(this.R, llIIIIlIIIlIlIl);
                    }
                    this.Q = llIIIIlIIIlIlIl;
                    this.R = cK968.K[4] - 903688166;
                    this.S = cK968.K[7] ^ 249687421;
                    if (this.P != null) {
                        this.P.g = llIIIIlIIIlIlIl;
                    }
                    this.P = llIIIIlIIIlIlIl;
                    return;
                }
                return;
            }
            if (this.Q != null) {
                if (llIIIIlIIIlIlIl.c == this.Q.c) {
                    ct llIIIIlIIIllIII = this.Q;
                    llIIIIlIIIllIII.a |= llIIIIlIIIlIlIl.a & (cK968.K[4] ^ 903688182);
                    llIIIIlIIIlIlIl.f = this.Q.f;
                    return;
                }
                a(((cK968.K[4] + 520) ^ 94) - 903688624, llIIIIlIIIlIlIl);
            }
            this.Q = llIIIIlIIIlIlIl;
            if (llIIIIlIIIlIlIl.f == null) {
                llIIIIlIIIlIlIl.f = new cq();
                llIIIIlIIIlIlIl.f.b = llIIIIlIIIlIlIl;
            }
            if (this.P != null) {
                if (llIIIIlIIIlIlIl.c == this.P.c) {
                    this.P.a |= llIIIIlIIIlIlIl.a & (cK968.K[14] - 586648924);
                    llIIIIlIIIlIlIl.f = this.P.f;
                    this.Q = this.P;
                    return;
                }
                this.P.g = llIIIIlIIIlIlIl;
            }
            this.P = llIIIIlIIIlIlIl;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public void c() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.y != null) {
            if (this.w == null) {
                this.w = new ci();
            }
            d();
            this.v += ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        this.y = this.A;
        this.A = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v101, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v43, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v52, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v68, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v84, types: [char, int] */
    public void a(int i, int i2) {
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i4 = i;
        while (i4 < i2) {
            int i5 = this.A[i4];
            int i6 = i5 & (((cK968.K[11] + 249) ^ 885) - 1059382791);
            if (i6 == 0) {
                int i7 = i5 & (cK968.K[4] ^ 903008281);
                switch (i5 & (((cK968.K[4] + 520) ^ 94) - 636301744)) {
                    case 24117248:
                        this.w.a(cK968.K[14] - 586648933).b(this.b.c(this.b.e[i7].e));
                        int i8 = cK968.K[1];
                        if (((i8 * (i8 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 25165824:
                        this.w.a(cK968.K[5] - 1168746783).b(this.b.e[i7].c);
                        int i9 = cK968.K[1];
                        if (((i9 * (i9 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    default:
                        this.w.a(i7);
                        break;
                }
                int i10 = cK968.K[1];
                if (((i10 * (i10 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                int i11 = i6 >> (cK968.K[4] - 903688138);
                while (true) {
                    int i12 = i11;
                    i11--;
                    if (i12 > 0) {
                        stringBuffer.append((cK968.K[7] ^ 249687334) == true ? (char) 1 : (char) 0);
                        int i13 = cK968.K[1];
                        if (((i13 * (i13 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        if ((i5 & (((cK968.K[12] ^ 401) + 864) ^ 823678863)) != ((cK968.K[6] + 244) ^ 242) - 344004666) {
                            switch (i5 & (cK968.K[13] - 570463760)) {
                                case 1:
                                    stringBuffer.append((char) (((cK968.K[2] + 714) ^ 165) - 1318589198));
                                    int i14 = cK968.K[1];
                                    if (((i14 * (i14 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    break;
                                case 2:
                                    stringBuffer.append((cK968.K[12] ^ 1055413752) == true ? (char) 1 : (char) 0);
                                    int i15 = cK968.K[1];
                                    if (((i15 * (i15 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    break;
                                case 3:
                                    stringBuffer.append((char) (cK968.K[9] - 1518186623));
                                    int i16 = cK968.K[1];
                                    if (((i16 * (i16 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    break;
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                default:
                                    stringBuffer.append((((cK968.K[9] ^ 808) + 936) ^ 1518188505) == true ? (char) 1 : (char) 0);
                                    int i17 = cK968.K[1];
                                    if (((i17 * (i17 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    break;
                                case 9:
                                    stringBuffer.append((char) (((cK968.K[0] + 194) ^ 441) - 1240755467));
                                    int i18 = cK968.K[1];
                                    if (((i18 * (i18 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    break;
                                case 10:
                                    stringBuffer.append((char) ((-570463709) + cK968.K[13]));
                                    int i19 = cK968.K[1];
                                    if (((i19 * (i19 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    break;
                                case 11:
                                    stringBuffer.append((cK968.K[6] ^ 368121751) == true ? (char) 1 : (char) 0);
                                    int i20 = cK968.K[1];
                                    if (((i20 * (i20 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    break;
                                case 12:
                                    stringBuffer.append((((cK968.K[15] ^ 262) + 4) ^ 503729764) == true ? (char) 1 : (char) 0);
                                    break;
                            }
                        } else {
                            stringBuffer.append((char) (((cK968.K[6] + 388) ^ 247) - 368122211));
                            stringBuffer.append(this.b.e[i5 & ((-1517138116) + cK968.K[9])].e);
                            stringBuffer.append((cK968.K[3] ^ 954838650) == true ? (char) 1 : (char) 0);
                            int i21 = cK968.K[1];
                            if (((i21 * (i21 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        this.w.a(((cK968.K[7] ^ 553) + 602) ^ 249688489).b(this.b.c(stringBuffer.toString()));
                    }
                }
            }
            i4++;
            int i22 = cK968.K[1];
            if (((i22 * (i22 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public static short b(byte[] lIlllllIIlIlIIl, int lIlllllIIlIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (short) (((lIlllllIIlIlIIl[lIlllllIIlIlIII] & (((cK968.K[11] + 249) ^ 885) - 790947080)) << (cK968.K[4] ^ 903688174)) | (lIlllllIIlIlIIl[lIlllllIIlIlIII + (((cK968.K[4] + 520) ^ 94) - 903688623)] & (cK968.K[14] - 586648685)));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:43:0x0226  */
    public void d() {
        int lIllllllIlIIIlI;
        int i;
        int i2;
        int i3;
        int i4 = cK968.K[0];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIllllllIlIlIlI = this.A[((cK968.K[11] + 249) ^ 885) - 790947334];
        int i5 = this.A[cK968.K[4] ^ 903688164];
        if ((this.b.b & (((cK968.K[4] + 520) ^ 94) - 903623089)) < cK968.K[14] - 586648890) {
            this.w.b(this.A[cK968.K[5] - 1168746791]).b(lIllllllIlIlIlI);
            a(cK968.K[4] - 903688163, lIllllllIlIlIlI + (cK968.K[7] ^ 249687422));
            this.w.b(i5);
            a(lIllllllIlIlIlI + (((cK968.K[12] ^ 401) + 864) ^ 1055414156), lIllllllIlIlIlI + (((cK968.K[6] + 244) ^ 242) - 368121911) + i5);
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        int lIllllllIlIllll = this.y[((cK968.K[6] + 388) ^ 247) - 368122286];
        int lIllllllIlIlllI = (-1518186436) + cK968.K[9];
        int lIllllllIlIllIl = cK968.K[3] ^ 954838593;
        if (this.v == 0) {
            lIllllllIlIIIlI = this.A[cK968.K[13] - 570463775];
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIllllllIlIIIlI = (this.A[((cK968.K[2] + 714) ^ 165) - 1318589271] - this.y[cK968.K[12] ^ 1055413694]) - (cK968.K[9] - 1518186690);
        }
        if (i5 == 0) {
            int i8 = lIllllllIlIlIlI - lIllllllIlIllll;
            lIllllllIlIllIl = i8;
            switch (i8) {
                case -3:
                case -2:
                case -1:
                    lIllllllIlIlllI = ((cK968.K[9] ^ 808) + 936) ^ 1518188395;
                    lIllllllIlIllll = lIllllllIlIlIlI;
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                    i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 0:
                    if (lIllllllIlIIIlI < ((cK968.K[0] + 194) ^ 441) - 1240755493) {
                        i3 = (-570463775) + cK968.K[13];
                        int i10 = cK968.K[1];
                        if (((i10 * (i10 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        i3 = cK968.K[6] ^ 368121647;
                    }
                    lIllllllIlIlllI = i3;
                    int i11 = cK968.K[1];
                    if (((i11 * (i11 + 1)) & 1) != 0) {
                        throw null;
                    }
                    i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 1:
                case 2:
                case 3:
                    lIllllllIlIlllI = ((cK968.K[15] ^ 262) + 4) ^ 503729867;
                    i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                default:
                    i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
            }
        } else if (lIllllllIlIlIlI == lIllllllIlIllll && i5 == (((cK968.K[7] ^ 553) + 602) ^ 249688495)) {
            if (lIllllllIlIIIlI < (((cK968.K[15] ^ 799) + 720) ^ 503729861)) {
                i = ((cK968.K[10] ^ 391) + 502) ^ 221372157;
                int i12 = cK968.K[1];
                if (((i12 * (i12 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i = ((cK968.K[5] ^ 574) + 734) ^ 1168747776;
            }
            lIllllllIlIlllI = i;
        }
        if (lIllllllIlIlllI != (cK968.K[7] ^ 249687426)) {
            int lIllllllIllIIII = ((cK968.K[7] + 201) ^ 595) - 249687058;
            int lIllllllIllIIIl = cK968.K[13] - 570463775;
            while (lIllllllIllIIIl < lIllllllIlIllll) {
                if (this.A[lIllllllIllIIII] != this.y[lIllllllIllIIII]) {
                    lIllllllIlIlllI = ((cK968.K[2] + 110) ^ 745) - 1318589056;
                    int i13 = cK968.K[1];
                    if (((i13 * (i13 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    lIllllllIllIIII++;
                    lIllllllIllIIIl++;
                    int i14 = cK968.K[1];
                    if (((i14 * (i14 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
        }
        switch (lIllllllIlIlllI) {
            case 0:
                this.w.a(lIllllllIlIIIlI);
                return;
            case 64:
                this.w.a(lIllllllIlIIIlI + (((cK968.K[7] ^ 748) + 697) ^ 249688586));
                a(lIllllllIlIlIlI + (cK968.K[3] ^ 954838594), lIllllllIlIlIlI + (((cK968.K[2] + 230) ^ 977) - 1318588891));
                return;
            case 247:
                this.w.a(((cK968.K[7] + 871) ^ 141) - 249687922).b(lIllllllIlIIIlI);
                a(lIllllllIlIlIlI + (((cK968.K[10] ^ 984) + 912) ^ 221372971), lIllllllIlIlIlI + (-1168746787) + cK968.K[5]);
                return;
            case 248:
                this.w.a(lIllllllIlIllIl + (cK968.K[9] - 1518186440)).b(lIllllllIlIIIlI);
                return;
            case 251:
                this.w.a(((cK968.K[5] ^ 598) + 452) ^ 1168747982).b(lIllllllIlIIIlI);
                return;
            case 252:
                this.w.a(lIllllllIlIllIl + (cK968.K[12] ^ 1055413573)).b(lIllllllIlIIIlI);
                a(lIllllllIlIllll + (cK968.K[9] ^ 1518186688), lIllllllIlIlIlI + (((cK968.K[5] ^ 247) + 229) ^ 1168747190));
                return;
            default:
                this.w.a(((cK968.K[14] + 653) ^ 333) - 586649013).b(lIllllllIlIIIlI).b(lIllllllIlIlIlI);
                a(((cK968.K[12] + 434) ^ 403) - 1055413984, lIllllllIlIlIlI + (cK968.K[7] - 249687418));
                this.w.b(i5);
                a(lIllllllIlIlIlI + (cK968.K[4] - 903688163), lIllllllIlIlIlI + (((cK968.K[8] + 526) ^ 443) - 406611768) + i5);
                return;
        }
    }

    public final void a(ci lIlllllIlllIIll) {
        int i;
        String strMS;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lIlllllIlllIIll.b(this.h).b(this.i).b(this.j);
        if (this.d != 0) {
            lIlllllIlllIIll.a(((ck) null).a, this.d, this.e);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        int lIlllllIlllIlIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        if (this.s.b > 0) {
            lIlllllIlllIlIl++;
        }
        if (this.f > 0) {
            lIlllllIlllIlIl++;
        }
        if ((this.h & (cK968.K[4] ^ 903692262)) != 0 && (this.b.b & (((cK968.K[4] + 520) ^ 94) - 903623089)) < cK968.K[14] - 586648891) {
            lIlllllIlllIlIl++;
        }
        if ((this.h & (cK968.K[5] - 1168615719)) != 0) {
            lIlllllIlllIlIl++;
        }
        if (this.c != null) {
            lIlllllIlllIlIl++;
        }
        if (this.l != null) {
            lIlllllIlllIlIl++;
        }
        if (this.m != null) {
            lIlllllIlllIlIl++;
        }
        if (this.n != null) {
            lIlllllIlllIlIl++;
        }
        if (this.o != null) {
            lIlllllIlllIlIl++;
        }
        if (this.p != null) {
            lIlllllIlllIlIl++;
        }
        if (this.r != null) {
            lIlllllIlllIlIl += this.r.a();
        }
        lIlllllIlllIIll.b(lIlllllIlllIlIl);
        if (this.s.b > 0) {
            int lIlllllIlllIlIl2 = (cK968.K[4] - 903688154) + this.s.b + ((cK968.K[7] ^ 249687413) * this.B);
            if (this.F != null) {
                lIlllllIlllIlIl2 += (((cK968.K[12] ^ 401) + 864) ^ 1055414151) + this.F.b;
            }
            if (this.H != null) {
                lIlllllIlllIlIl2 += (((cK968.K[6] + 244) ^ 242) - 368121906) + this.H.b;
            }
            if (this.J != null) {
                lIlllllIlllIlIl2 += (((cK968.K[6] + 388) ^ 247) - 368122279) + this.J.b;
            }
            if (this.w != null) {
                lIlllllIlllIlIl2 += (-1518186683) + cK968.K[9] + this.w.b;
            }
            if (this.K != null) {
                lIlllllIlllIlIl2 += this.K.a(this.b, this.s.a, this.s.b, this.t, this.u);
            }
            lIlllllIlllIIll.b(this.b.a(mS(cK968.K[3] ^ 954838633, cK968.K[13] - 570463771, ((cK968.K[2] + 714) ^ 165) - 1318544579))).c(lIlllllIlllIlIl2);
            lIlllllIlllIIll.b(this.t).b(this.u);
            lIlllllIlllIIll.c(this.s.b).a(this.s.a, cK968.K[12] ^ 1055413694, this.s.b);
            lIlllllIlllIIll.b(this.B);
            if (this.B > 0) {
                cr lIlllllIlllIlll = this.C;
                while (lIlllllIlllIlll != null) {
                    lIlllllIlllIIll.b(lIlllllIlllIlll.a.c).b(lIlllllIlllIlll.b.c).b(lIlllllIlllIlll.c.c).b(lIlllllIlllIlll.e);
                    lIlllllIlllIlll = lIlllllIlllIlll.f;
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
            int lIlllllIlllIlIl3 = cK968.K[9] - 1518186691;
            if (this.F != null) {
                lIlllllIlllIlIl3++;
            }
            if (this.H != null) {
                lIlllllIlllIlIl3++;
            }
            if (this.J != null) {
                lIlllllIlllIlIl3++;
            }
            if (this.w != null) {
                lIlllllIlllIlIl3++;
            }
            if (this.K != null) {
                lIlllllIlllIlIl3 += this.K.a();
            }
            lIlllllIlllIIll.b(lIlllllIlllIlIl3);
            if (this.F != null) {
                lIlllllIlllIIll.b(this.b.a(mS(((cK968.K[9] ^ 808) + 936) ^ 1518188479, ((cK968.K[0] + 194) ^ 441) - 1240755539, (-570418925) + cK968.K[13])));
                lIlllllIlllIIll.c(this.F.b + (cK968.K[6] ^ 368121814)).b(this.E);
                lIlllllIlllIIll.a(this.F.a, ((cK968.K[15] ^ 262) + 4) ^ 503729719, this.F.b);
            }
            if (this.H != null) {
                lIlllllIlllIIll.b(this.b.a(mS(((cK968.K[7] ^ 553) + 602) ^ 249688464, ((cK968.K[15] ^ 799) + 720) ^ 503729900, ((cK968.K[10] ^ 391) + 502) ^ 221346981)));
                lIlllllIlllIIll.c(this.H.b + (((cK968.K[5] ^ 574) + 734) ^ 1168748021)).b(this.G);
                lIlllllIlllIIll.a(this.H.a, cK968.K[7] ^ 249687421, this.H.b);
            }
            if (this.J != null) {
                lIlllllIlllIIll.b(this.b.a(mS(((cK968.K[7] + 201) ^ 595) - 249686977, cK968.K[13] - 570463760, ((cK968.K[2] + 110) ^ 745) - 1318546878)));
                lIlllllIlllIIll.c(this.J.b + (((cK968.K[7] ^ 748) + 697) ^ 249688648)).b(this.I);
                lIlllllIlllIIll.a(this.J.a, cK968.K[3] ^ 954838593, this.J.b);
            }
            if (this.w != null) {
                if ((this.b.b & (((cK968.K[2] + 230) ^ 977) - 1318523360)) >= ((cK968.K[7] + 871) ^ 141) - 249688119) {
                    i = ((cK968.K[10] ^ 984) + 912) ^ 221372969;
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    i = (-1168746791) + cK968.K[5];
                }
                int i6 = i;
                cm cmVar = this.b;
                if (i6 != 0) {
                    strMS = mS(cK968.K[9] - 1518186592, ((cK968.K[5] ^ 598) + 452) ^ 1168747832, cK968.K[12] ^ 1055453816);
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    strMS = mS(cK968.K[9] ^ 1518186675, ((cK968.K[5] ^ 247) + 229) ^ 1168747197, ((cK968.K[14] + 653) ^ 333) - 586602092);
                }
                lIlllllIlllIIll.b(cmVar.a(strMS));
                lIlllllIlllIIll.c(this.w.b + (((cK968.K[12] + 434) ^ 403) - 1055413985)).b(this.v);
                lIlllllIlllIIll.a(this.w.a, cK968.K[7] - 249687421, this.w.b);
            }
            if (this.K != null) {
                this.K.a(this.b, this.s.a, this.s.b, this.u, this.t, lIlllllIlllIIll);
            }
        }
        if (this.f > 0) {
            lIlllllIlllIIll.b(this.b.a(mS(cK968.K[4] - 903688046, ((cK968.K[8] + 526) ^ 443) - 406611761, ((cK968.K[2] + 374) ^ 28) - 1318541292))).c(((((cK968.K[0] + 905) ^ 804) - 1240755333) * this.f) + (((cK968.K[7] + 448) ^ 742) - 249687513));
            lIlllllIlllIIll.b(this.f);
            int lIlllllIlllIlIl4 = cK968.K[6] ^ 368121812;
            while (lIlllllIlllIlIl4 < this.f) {
                lIlllllIlllIIll.b(this.g[lIlllllIlllIlIl4]);
                lIlllllIlllIlIl4++;
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        if ((this.h & (cK968.K[15] ^ 503734069)) != 0 && (this.b.b & (((cK968.K[6] ^ 601) + 152) ^ 368175578)) < (-1055413645) + cK968.K[12]) {
            lIlllllIlllIIll.b(this.b.a(mS((-586648810) + cK968.K[14], cK968.K[9] ^ 1518186698, cK968.K[15] ^ 503772352))).c(((cK968.K[1] ^ 30) + 292) ^ 740172921);
        }
        if ((this.h & (((cK968.K[4] ^ 742) + 309) ^ 903818805)) != 0) {
            lIlllllIlllIIll.b(this.b.a(mS((-1168746652) + cK968.K[5], (-368121802) + cK968.K[6], cK968.K[5] - 1168698578))).c(((cK968.K[5] ^ 211) + 1000) ^ 1168747996);
        }
        if (this.c != null) {
            lIlllllIlllIIll.b(this.b.a(mS(cK968.K[1] ^ 740172766, cK968.K[11] ^ 790946928, (-1318539892) + cK968.K[2]))).c(((cK968.K[12] + 867) ^ 979) - 1055415024).b(this.b.a(this.c));
        }
        if (this.l != null) {
            lIlllllIlllIIll.b(this.b.a(mS(((cK968.K[1] ^ 190) + 944) ^ 740173627, ((cK968.K[8] ^ 210) + 669) ^ 406611756, ((cK968.K[15] + 270) ^ 378) - 503685280)));
            lIlllllIlllIIll.c(this.l.b);
            lIlllllIlllIIll.a(this.l.a, (-1168746791) + cK968.K[5], this.l.b);
        }
        if (this.m != null) {
            lIlllllIlllIIll.b(this.b.a(mS(cK968.K[0] ^ 1240755381, ((cK968.K[12] + 489) ^ 949) - 1055413241, cK968.K[13] ^ 570435001)));
            this.m.a(lIlllllIlllIIll);
        }
        if (this.n != null) {
            lIlllllIlllIIll.b(this.b.a(mS((-1518186491) + cK968.K[9], ((cK968.K[11] + 676) ^ 182) - 790947728, ((cK968.K[1] + 674) ^ 554) - 740127070)));
            this.n.a(lIlllllIlllIIll);
        }
        if (this.o != null) {
            lIlllllIlllIIll.b(this.b.a(mS(((cK968.K[14] + 175) ^ 988) - 586648804, cK968.K[6] - 368121778, cK968.K[14] - 586613143)));
            cg.a(this.o, this.q, lIlllllIlllIIll);
        }
        if (this.p != null) {
            lIlllllIlllIIll.b(this.b.a(mS(((cK968.K[13] ^ 588) + 511) ^ 570464087, cK968.K[15] ^ 503729937, (-368088815) + cK968.K[6])));
            cg.a(this.p, this.q, lIlllllIlllIIll);
        }
        if (this.r != null) {
            this.r.a(this.b, (byte[]) null, cK968.K[9] ^ 1518186691, (-903688167) + cK968.K[4], (-570463776) + cK968.K[13], lIlllllIlllIIll);
        }
    }

    /* JADX WARN: Type inference failed for: r1v88, types: [boolean, int] */
    public void e() {
        ci ciVar;
        int iB;
        int i;
        int i2;
        int iB2;
        int i3;
        int i4 = cK968.K[0];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        byte[] bArr = this.s.a;
        int[] iArr = new int[((cK968.K[11] + 249) ^ 885) - 790947335];
        int[] iArr2 = new int[cK968.K[4] ^ 903688166];
        boolean[] zArr = new boolean[this.s.b];
        int i5 = ((cK968.K[4] + 520) ^ 94) - 903688621;
        do {
            if (i5 == cK968.K[14] - 586648937) {
                i5 = cK968.K[5] - 1168746789;
            }
            int iC = cK968.K[4] - 903688166;
            while (iC < bArr.length) {
                int i6 = bArr[iC] & (cK968.K[7] ^ 249687426);
                int i7 = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
                switch (cm.a[i6]) {
                    case 0:
                    case 4:
                        iC++;
                        int i8 = cK968.K[1];
                        if (((i8 * (i8 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 1:
                    case 3:
                    case 10:
                        iC += 2;
                        int i9 = cK968.K[1];
                        if (((i9 * (i9 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 2:
                    case 5:
                    case 6:
                    case 11:
                    case 12:
                        iC += 3;
                        int i10 = cK968.K[1];
                        if (((i10 * (i10 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 7:
                        iC += 5;
                        int i11 = cK968.K[1];
                        if (((i11 * (i11 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 8:
                        if (i6 > ((cK968.K[6] + 244) ^ 242) - 368121713) {
                            if (i6 < ((cK968.K[6] + 388) ^ 247) - 368122069) {
                                i3 = i6 - ((-1518186642) + cK968.K[9]);
                                int i12 = cK968.K[1];
                                if (((i12 * (i12 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                i3 = i6 - (cK968.K[3] ^ 954838613);
                            }
                            i6 = i3;
                            iB2 = iC + a(bArr, iC + (cK968.K[13] - 570463774));
                            int i13 = cK968.K[1];
                            if (((i13 * (i13 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            iB2 = iC + b(bArr, iC + (((cK968.K[2] + 714) ^ 165) - 1318589270));
                        }
                        int iA = a(iArr, iArr2, iC, iB2);
                        if ((iA < (cK968.K[12] ^ (-1055402562)) || iA > cK968.K[9] - 1518153924) && !zArr[iC]) {
                            if (i6 == (((cK968.K[9] ^ 808) + 936) ^ 1518188340) || i6 == ((cK968.K[0] + 194) ^ 441) - 1240755389) {
                                i7 = cK968.K[6] ^ 368121814;
                            } else {
                                i7 = (-570463770) + cK968.K[13];
                                int i14 = cK968.K[1];
                                if (((i14 * (i14 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                            zArr[iC] = (((cK968.K[15] ^ 262) + 4) ^ 503729718) == true ? 1 : 0;
                        }
                        iC += 3;
                        int i15 = cK968.K[1];
                        if (((i15 * (i15 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 9:
                        iC += 5;
                        int i16 = cK968.K[1];
                        if (((i16 * (i16 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 13:
                        if (i5 == (((cK968.K[7] ^ 553) + 602) ^ 249688495)) {
                            i7 = -(a(iArr, iArr2, ((cK968.K[15] ^ 799) + 720) ^ 503729914, iC) & (((cK968.K[10] ^ 391) + 502) ^ 221372094));
                            int i17 = cK968.K[1];
                            if (((i17 * (i17 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else if (!zArr[iC]) {
                            i7 = iC & (((cK968.K[5] ^ 574) + 734) ^ 1168748020);
                            zArr[iC] = (cK968.K[7] ^ 249687420) == true ? 1 : 0;
                        }
                        int i18 = (iC + (((cK968.K[7] + 201) ^ 595) - 249687057)) - (iC & (cK968.K[13] - 570463772));
                        iC = i18 + ((((cK968.K[2] + 110) ^ 745) - 1318589307) * ((c(bArr, i18 + (((cK968.K[7] ^ 748) + 697) ^ 249688642)) - c(bArr, i18 + (cK968.K[3] ^ 954838597))) + (((cK968.K[2] + 230) ^ 977) - 1318588894))) + (((cK968.K[7] + 871) ^ 141) - 249688157);
                        int i19 = cK968.K[1];
                        if (((i19 * (i19 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 14:
                        if (i5 == (((cK968.K[10] ^ 984) + 912) ^ 221372969)) {
                            i7 = -(a(iArr, iArr2, (-1168746791) + cK968.K[5], iC) & (cK968.K[9] - 1518186688));
                            int i20 = cK968.K[1];
                            if (((i20 * (i20 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else if (!zArr[iC]) {
                            i7 = iC & (((cK968.K[5] ^ 598) + 452) ^ 1168747830);
                            zArr[iC] = (cK968.K[12] ^ 1055413695) == true ? 1 : 0;
                        }
                        int i21 = (iC + (cK968.K[9] ^ 1518186695)) - (iC & (((cK968.K[5] ^ 247) + 229) ^ 1168747190));
                        iC = i21 + ((((cK968.K[14] + 653) ^ 333) - 586649260) * c(bArr, i21 + (((cK968.K[12] + 434) ^ 403) - 1055413983))) + (cK968.K[7] - 249687413);
                        int i22 = cK968.K[1];
                        if (((i22 * (i22 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 15:
                    default:
                        iC += 4;
                        int i23 = cK968.K[1];
                        if (((i23 * (i23 + 1)) & 1) != 0) {
                            throw null;
                        }
                        break;
                    case 16:
                        if ((bArr[iC + (cK968.K[4] - 903688165)] & (((cK968.K[8] + 526) ^ 443) - 406611516)) != ((cK968.K[2] + 374) ^ 28) - 1318588926) {
                            iC += 4;
                        } else {
                            iC += 6;
                            int i24 = cK968.K[1];
                            if (((i24 * (i24 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        break;
                }
                if (i7 != 0) {
                    int[] iArr3 = new int[iArr.length + (((cK968.K[0] + 905) ^ 804) - 1240755334)];
                    int[] iArr4 = new int[iArr2.length + (((cK968.K[7] + 448) ^ 742) - 249687514)];
                    System.arraycopy(iArr, cK968.K[6] ^ 368121812, iArr3, cK968.K[15] ^ 503729973, iArr.length);
                    System.arraycopy(iArr2, ((cK968.K[6] ^ 601) + 152) ^ 368121381, iArr4, (-1055413694) + cK968.K[12], iArr2.length);
                    iArr3[iArr.length] = iC;
                    iArr4[iArr2.length] = i7;
                    iArr = iArr3;
                    iArr2 = iArr4;
                    if (i7 > 0) {
                        i5 = (-586648937) + cK968.K[14];
                    }
                }
                int i25 = cK968.K[1];
                if (((i25 * (i25 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            if (i5 < (cK968.K[9] ^ 1518186688)) {
                i5--;
            }
        } while (i5 != 0);
        ci ciVar2 = new ci(this.s.b);
        int i26 = cK968.K[15] ^ 503729973;
        while (i26 < this.s.b) {
            int i27 = bArr[i26] & (((cK968.K[1] ^ 30) + 292) ^ 740172934);
            switch (cm.a[i27]) {
                case 0:
                case 4:
                    ciVar2.a(i27);
                    i26++;
                    int i28 = cK968.K[1];
                    if (((i28 * (i28 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 1:
                case 3:
                case 10:
                    ciVar2.a(bArr, i26, ((cK968.K[4] ^ 742) + 309) ^ 903687735);
                    i26 += 2;
                    int i29 = cK968.K[1];
                    if (((i29 * (i29 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 2:
                case 5:
                case 6:
                case 11:
                case 12:
                    ciVar2.a(bArr, i26, (-1168746788) + cK968.K[5]);
                    i26 += 3;
                    int i30 = cK968.K[1];
                    if (((i30 * (i30 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 7:
                    ciVar2.a(bArr, i26, (-368121807) + cK968.K[6]);
                    i26 += 5;
                    int i31 = cK968.K[1];
                    if (((i31 * (i31 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 8:
                    if (i27 > cK968.K[5] - 1168746590) {
                        if (i27 < (((cK968.K[5] ^ 211) + 1000) ^ 1168747782)) {
                            i2 = i27 - (cK968.K[1] ^ 740172666);
                            int i32 = cK968.K[1];
                            if (((i32 * (i32 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            i2 = i27 - (cK968.K[11] ^ 790946925);
                        }
                        i27 = i2;
                        iB = i26 + a(bArr, i26 + (-1318588711) + cK968.K[2]);
                        int i33 = cK968.K[1];
                        if (((i33 * (i33 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        iB = i26 + b(bArr, i26 + (((cK968.K[12] + 867) ^ 979) - 1055415025));
                    }
                    int iA2 = a(iArr, iArr2, i26, iB);
                    if (zArr[i26]) {
                        if (i27 == (((cK968.K[1] ^ 190) + 944) ^ 740173570)) {
                            ciVar2.a(((cK968.K[8] ^ 210) + 669) ^ 406611957);
                            int i34 = cK968.K[1];
                            if (((i34 * (i34 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else if (i27 == ((cK968.K[15] + 270) ^ 378) - 503730321) {
                            ciVar2.a((-1168746590) + cK968.K[5]);
                            int i35 = cK968.K[1];
                            if (((i35 * (i35 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            if (i27 <= (cK968.K[0] ^ 1240755388)) {
                                i = ((i27 + (((cK968.K[12] + 489) ^ 949) - 1055413265)) ^ (cK968.K[13] ^ 570463774)) - ((-1518186690) + cK968.K[9]);
                                int i36 = cK968.K[1];
                                if (((i36 * (i36 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                i = i27 ^ (((cK968.K[11] + 676) ^ 182) - 790947754);
                            }
                            ciVar2.a(i);
                            ciVar2.b(((cK968.K[1] + 674) ^ 554) - 740173759);
                            ciVar2.a(((cK968.K[14] + 175) ^ 988) - 586648831);
                            iA2 -= 3;
                        }
                        ciVar2.c(iA2);
                        int i37 = cK968.K[1];
                        if (((i37 * (i37 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        ciVar2.a(i27);
                        ciVar2.b(iA2);
                    }
                    i26 += 3;
                    int i38 = cK968.K[1];
                    if (((i38 * (i38 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 9:
                    int iA3 = a(iArr, iArr2, i26, i26 + c(bArr, i26 + (cK968.K[6] - 368121811)));
                    ciVar2.a(i27);
                    ciVar2.c(iA3);
                    i26 += 5;
                    int i39 = cK968.K[1];
                    if (((i39 * (i39 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 13:
                    int i40 = i26;
                    int i41 = (i26 + (cK968.K[14] - 586648936)) - (i26 & (((cK968.K[13] ^ 588) + 511) ^ 570463825));
                    ciVar2.a(cK968.K[15] ^ 503730079);
                    ciVar2.b += (((-368121808) + cK968.K[6]) - (ciVar2.b % (cK968.K[9] ^ 1518186695))) % ((-903688162) + cK968.K[4]);
                    int i42 = i41 + 4;
                    ciVar2.c(a(iArr, iArr2, i40, i40 + c(bArr, i41)));
                    int iC2 = c(bArr, i42);
                    int i43 = i42 + 4;
                    ciVar2.c(iC2);
                    int iC3 = (c(bArr, i43) - iC2) + (-570463774) + cK968.K[13];
                    i26 = i43 + 4;
                    ciVar2.c(c(bArr, i26 - (cK968.K[10] ^ 221371716)));
                    while (iC3 > 0) {
                        int iC4 = i40 + c(bArr, i26);
                        i26 += 4;
                        ciVar2.c(a(iArr, iArr2, i40, iC4));
                        iC3--;
                        int i44 = cK968.K[1];
                        if (((i44 * (i44 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    int i45 = cK968.K[1];
                    if (((i45 * (i45 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 14:
                    int i46 = i26;
                    int i47 = (i26 + (cK968.K[9] ^ 1518186695)) - (i26 & (cK968.K[7] ^ 249687422));
                    ciVar2.a(cK968.K[5] ^ 1168746892);
                    ciVar2.b += ((((cK968.K[11] ^ 816) + 132) ^ 790947785) - (ciVar2.b % (((cK968.K[5] ^ 761) + 817) ^ 1168748299))) % (cK968.K[11] - 790946933);
                    int i48 = i47 + 4;
                    ciVar2.c(a(iArr, iArr2, i46, i46 + c(bArr, i47)));
                    int iC5 = c(bArr, i48);
                    i26 = i48 + 4;
                    ciVar2.c(iC5);
                    while (iC5 > 0) {
                        ciVar2.c(c(bArr, i26));
                        int i49 = i26 + 4;
                        int iC6 = i46 + c(bArr, i49);
                        i26 = i49 + 4;
                        ciVar2.c(a(iArr, iArr2, i46, iC6));
                        iC5--;
                        int i50 = cK968.K[1];
                        if (((i50 * (i50 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    int i51 = cK968.K[1];
                    if (((i51 * (i51 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 15:
                default:
                    ciVar2.a(bArr, i26, cK968.K[8] - 406611054);
                    i26 += 4;
                    int i52 = cK968.K[1];
                    if (((i52 * (i52 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 16:
                    if ((bArr[i26 + (-1055413693) + cK968.K[12]] & (cK968.K[6] ^ 368121643)) != (-570463643) + cK968.K[13]) {
                        ciVar2.a(bArr, i26, cK968.K[12] - 1055413690);
                        i26 += 4;
                        int i53 = cK968.K[1];
                        if (((i53 * (i53 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        ciVar2.a(bArr, i26, ((cK968.K[11] ^ 187) + 807) ^ 790947823);
                        i26 += 6;
                        int i54 = cK968.K[1];
                        if (((i54 * (i54 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    break;
            }
        }
        if (this.v > 0) {
            if (this.N == 0) {
                this.v = ((cK968.K[11] ^ 453) + 138) ^ 790947398;
                this.w = null;
                this.y = null;
                this.A = null;
                cq cqVar = new cq();
                cqVar.b = this.O;
                cqVar.a(this.b, this.h, cy.c(this.k), this.u);
                a(cqVar);
                ct ctVar = this.O;
                while (ctVar != null) {
                    int i55 = ctVar.c - ((-570463772) + cK968.K[13]);
                    if ((ctVar.a & (((cK968.K[13] + 726) ^ 591) - 570464922)) != 0 || (i55 >= 0 && zArr[i55])) {
                        a(iArr, iArr2, ctVar);
                        a(ctVar.f);
                    }
                    ctVar = ctVar.g;
                    int i56 = cK968.K[1];
                    if (((i56 * (i56 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                int i57 = cK968.K[1];
                if (((i57 * (i57 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                this.b.k = ((cK968.K[2] + 620) ^ 883) - 1318588646;
            }
        }
        cr crVar = this.C;
        while (crVar != null) {
            a(iArr, iArr2, crVar.a);
            a(iArr, iArr2, crVar.b);
            a(iArr, iArr2, crVar.c);
            crVar = crVar.f;
            int i58 = cK968.K[1];
            if (((i58 * (i58 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int i59 = cK968.K[8] - 406611058;
        while (i59 < (cK968.K[2] ^ 1318588714)) {
            if (i59 == 0) {
                ciVar = this.F;
                int i60 = cK968.K[1];
                if (((i60 * (i60 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                ciVar = this.H;
            }
            ci ciVar3 = ciVar;
            if (ciVar != null) {
                byte[] bArr2 = ciVar3.a;
                int i61 = ((cK968.K[8] + 48) ^ 190) - 406610972;
                while (i61 < ciVar3.b) {
                    int iA4 = a(bArr2, i61);
                    int iA5 = a(iArr, iArr2, (-1168746791) + cK968.K[5], iA4);
                    a(bArr2, i61, iA5);
                    a(bArr2, i61 + (((cK968.K[1] + 985) ^ 675) - 740173189), a(iArr, iArr2, cK968.K[0] - 1240755226, iA4 + a(bArr2, i61 + (((cK968.K[11] ^ 914) + 634) ^ 790948455))) - iA5);
                    i61 += 10;
                    int i62 = cK968.K[1];
                    if (((i62 * (i62 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
            i59++;
            int i63 = cK968.K[1];
            if (((i63 * (i63 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (this.J != null) {
            byte[] bArr3 = this.J.a;
            int i64 = ((cK968.K[2] ^ 956) + 614) ^ 1318589690;
            while (i64 < this.J.b) {
                a(bArr3, i64, a(iArr, iArr2, cK968.K[6] ^ 368121812, a(bArr3, i64)));
                i64 += 4;
                int i65 = cK968.K[1];
                if (((i65 * (i65 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        this.s = ciVar2;
    }

    @Override // emu.MethodVisitor
    public final void visitTryCatchBlock(ct llIIIIIlIlIIllI, ct llIIIIIlIlIIlIl, ct llIIIIIlIlIIlII, String llIIIIIlIlIIIll) {
        int iC;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.B += ((cK968.K[11] + 249) ^ 885) - 790947334;
        cr crVar = new cr();
        crVar.a = llIIIIIlIlIIllI;
        crVar.b = llIIIIIlIlIIlIl;
        crVar.c = llIIIIIlIlIIlII;
        crVar.d = llIIIIIlIlIIIll;
        if (llIIIIIlIlIIIll != null) {
            iC = this.b.c(llIIIIIlIlIIIll);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            iC = cK968.K[4] ^ 903688166;
        }
        crVar.e = iC;
        if (this.D == null) {
            this.C = crVar;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            this.D.f = crVar;
        }
        this.D = crVar;
    }

    public cw(cm llIIIIllllllIlI, int llIIIIllllllIIl, String llIIIIllllllIII, String llIIIIlllllIlll, String llIIIIlllllIllI, String[] llIIIIlllllIlIl, boolean llIIIIlllllIlII, boolean llIIIIlllllIIll) {
        if (llIIIIllllllIlI.i == null) {
            llIIIIllllllIlI.i = this;
        } else {
            llIIIIllllllIlI.j.a = this;
        }
        llIIIIllllllIlI.j = this;
        this.b = llIIIIllllllIlI;
        this.h = llIIIIllllllIIl;
        this.i = llIIIIllllllIlI.a(llIIIIllllllIII);
        this.j = llIIIIllllllIlI.a(llIIIIlllllIlll);
        this.k = llIIIIlllllIlll;
        this.c = llIIIIlllllIllI;
        if (llIIIIlllllIlIl != null && llIIIIlllllIlIl.length > 0) {
            this.f = llIIIIlllllIlIl.length;
            this.g = new int[this.f];
            for (int llIIIIllllllllI = ((cK968.K[11] + 249) ^ 885) - 790947335; llIIIIllllllllI < this.f; llIIIIllllllllI++) {
                this.g[llIIIIllllllllI] = llIIIIllllllIlI.c(llIIIIlllllIlIl[llIIIIllllllllI]);
            }
        }
        this.N = llIIIIlllllIIll ? cK968.K[4] ^ 903688166 : llIIIIlllllIlII ? ((cK968.K[4] + 520) ^ 94) - 903688623 : cK968.K[14] - 586648938;
        if (llIIIIlllllIlII || llIIIIlllllIIll) {
            if (llIIIIlllllIIll && mS(cK968.K[5] - 1168746494, cK968.K[4] - 903688160, cK968.K[7] ^ 249654946).equals(llIIIIllllllIII)) {
                this.h |= ((cK968.K[12] ^ 401) + 864) ^ 1055676303;
            }
            int llIIIIlllllllII = a(this.k) >> (((cK968.K[6] + 244) ^ 242) - 368121912);
            this.u = (llIIIIllllllIIl & (((cK968.K[6] + 388) ^ 247) - 368122279)) != 0 ? llIIIIlllllllII - 1 : llIIIIlllllllII;
            this.O = new ct();
            this.O.a |= (-1518186683) + cK968.K[9];
            visitLabel(this.O);
        }
    }

    @Override // emu.MethodVisitor
    public final void visitLocalVariable(String llIIIIIlIIIllIl, String llIIIIIlIIIllII, String llIIIIIlIIIlIll, ct llIIIIIlIIIlIlI, ct llIIIIIlIIIlIIl, int llIIIIIlIIIlIII) {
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
        if (llIIIIIlIIIlIll != null) {
            if (this.H == null) {
                this.H = new ci();
            }
            this.G += ((cK968.K[11] + 249) ^ 885) - 790947334;
            this.H.b(llIIIIIlIIIlIlI.c).b(llIIIIIlIIIlIIl.c - llIIIIIlIIIlIlI.c).b(this.b.a(llIIIIIlIIIllIl)).b(this.b.a(llIIIIIlIIIlIll)).b(llIIIIIlIIIlIII);
        }
        if (this.F == null) {
            this.F = new ci();
        }
        this.E += cK968.K[4] ^ 903688167;
        this.F.b(llIIIIIlIIIlIlI.c).b(llIIIIIlIIIlIIl.c - llIIIIIlIIIlIlI.c).b(this.b.a(llIIIIIlIIIllIl)).b(this.b.a(llIIIIIlIIIllII)).b(llIIIIIlIIIlIII);
        if (this.N != ((cK968.K[4] + 520) ^ 94) - 903688622) {
            int llIIIIIlIIlIIIl = llIIIIIlIIIllII.charAt(cK968.K[14] - 586648940);
            if (llIIIIIlIIlIIIl == cK968.K[5] - 1168746717 || llIIIIIlIIlIIIl == cK968.K[4] - 903688098) {
                i = ((cK968.K[12] ^ 401) + 864) ^ 1055414157;
            } else {
                i = cK968.K[7] ^ 249687420;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int llIIIIIlIIlIIII = i;
            if (llIIIIIlIIlIIIl == ((cK968.K[6] + 244) ^ 242) - 368121840 || llIIIIIlIIlIIIl == ((cK968.K[6] + 388) ^ 247) - 368122219) {
                i2 = cK968.K[3] ^ 954838595;
            } else {
                i2 = (-1518186690) + cK968.K[9];
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int llIIIIIlIIIllll = llIIIIIlIIIlIII + i2;
            int llIIIIIlIIlIIIl2 = llIIIIIlIIIlIII + llIIIIIlIIlIIII;
            if (llIIIIIlIIIllll > this.u) {
                this.u = llIIIIIlIIlIIIl2;
            }
        }
    }

    public static int c(byte[] lIlllllIIlIIIll, int lIlllllIIlIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((lIlllllIIlIIIll[lIlllllIIlIIIlI] & (((cK968.K[11] + 249) ^ 885) - 790947080)) << (cK968.K[4] ^ 903688190)) | ((lIlllllIIlIIIll[lIlllllIIlIIIlI + (((cK968.K[4] + 520) ^ 94) - 903688623)] & (cK968.K[14] - 586648685)) << (cK968.K[5] - 1168746775)) | ((lIlllllIIlIIIll[lIlllllIIlIIIlI + (cK968.K[4] - 903688164)] & (cK968.K[7] ^ 249687426)) << (((cK968.K[12] ^ 401) + 864) ^ 1055414151)) | (lIlllllIIlIIIll[lIlllllIIlIIIlI + (((cK968.K[6] + 244) ^ 242) - 368121911)] & (((cK968.K[6] + 388) ^ 247) - 368122032));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // emu.MethodVisitor
    public final void visitAttribute(ch llIIIIlllIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            llIIIIlllIIIIII.b = this.r;
            this.r = llIIIIlllIIIIII;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // emu.MethodVisitor
    public final AnnotationVisitor visitAnnotation(String llIIIIlllIllllI, boolean llIIIIlllIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        ci ciVar = new ci();
        ciVar.b(this.b.a(llIIIIlllIllllI)).b(((cK968.K[11] + 249) ^ 885) - 790947335);
        cg llIIIIlllIllIll = new cg(this.b, cK968.K[4] ^ 903688167, ciVar, ciVar, ((cK968.K[4] + 520) ^ 94) - 903688622);
        if (llIIIIlllIlllIl) {
            llIIIIlllIllIll.a = this.m;
            this.m = llIIIIlllIllIll;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            llIIIIlllIllIll.a = this.n;
            this.n = llIIIIlllIllIll;
        }
        return llIIIIlllIllIll;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [boolean, int] */
    @Override // emu.MethodVisitor
    public final void visitJumpInsn(int llIIIIlIIIlllll, ct ctVar) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        ct llIIIIlIIlIIIIl = null;
        if (this.Q != null) {
            if (this.N == 0) {
                this.Q.f.a(llIIIIlIIIlllll, ((cK968.K[11] + 249) ^ 885) - 790947335, (cm) null, (cs) null);
                ct llIIIIlIIlIIllI = ctVar.a();
                llIIIIlIIlIIllI.a |= cK968.K[4] ^ 903688182;
                a(((cK968.K[4] + 520) ^ 94) - 903688624, ctVar);
                if (llIIIIlIIIlllll != cK968.K[14] - 586648773) {
                    llIIIIlIIlIIIIl = new ct();
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            } else if (llIIIIlIIIlllll == cK968.K[5] - 1168746623) {
                if ((ctVar.a & (cK968.K[4] - 903687654)) == 0) {
                    ctVar.a |= cK968.K[7] ^ 249687933;
                    this.M += ((cK968.K[12] ^ 401) + 864) ^ 1055414158;
                }
                ct llIIIIlIIlIIlIl = this.Q;
                llIIIIlIIlIIlIl.a |= ((cK968.K[6] + 244) ^ 242) - 368121786;
                a(this.R + (((cK968.K[6] + 388) ^ 247) - 368122286), ctVar);
                llIIIIlIIlIIIIl = new ct();
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                this.R += cq.a[llIIIIlIIIlllll];
                a(this.R, ctVar);
            }
        }
        if ((ctVar.a & ((-1518186689) + cK968.K[9])) == 0 || ctVar.c - this.s.b >= (cK968.K[3] ^ (-954847679))) {
            this.s.a(llIIIIlIIIlllll);
            ctVar.a(this.s, this.s.b - (((cK968.K[7] + 201) ^ 595) - 249687060), (boolean) (cK968.K[13] - 570463775));
        } else {
            if (llIIIIlIIIlllll == cK968.K[13] - 570463608) {
                this.s.a(((cK968.K[2] + 714) ^ 165) - 1318589071);
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (llIIIIlIIIlllll == (cK968.K[12] ^ 1055413526)) {
                this.s.a(cK968.K[9] - 1518186490);
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                if (llIIIIlIIlIIIIl != null) {
                    llIIIIlIIlIIIIl.a |= ((cK968.K[9] ^ 808) + 936) ^ 1518188419;
                }
                ci ciVar = this.s;
                if (llIIIIlIIIlllll <= ((cK968.K[0] + 194) ^ 441) - 1240755391) {
                    i = ((llIIIIlIIIlllll + ((-570463774) + cK968.K[13])) ^ (cK968.K[6] ^ 368121813)) - (((cK968.K[15] ^ 262) + 4) ^ 503729718);
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    i = llIIIIlIIIlllll ^ (((cK968.K[7] ^ 553) + 602) ^ 249688495);
                }
                ciVar.a(i);
                this.s.b(((cK968.K[15] ^ 799) + 720) ^ 503729906);
                this.s.a(((cK968.K[10] ^ 391) + 502) ^ 221372021);
            }
            ctVar.a(this.s, this.s.b - (((cK968.K[5] ^ 574) + 734) ^ 1168748022), cK968.K[7] ^ 249687420);
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (this.Q != null) {
            if (llIIIIlIIlIIIIl != null) {
                visitLabel(llIIIIlIIlIIIIl);
            }
            if (llIIIIlIIIlllll == ((cK968.K[2] + 110) ^ 745) - 1318589144) {
                b();
            }
        }
    }

    public final int a() {
        int iB;
        int iB2;
        int i;
        String strMS;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.d != 0) {
            return (((cK968.K[11] + 249) ^ 885) - 790947329) + this.e;
        }
        if (this.L) {
            e();
        }
        int lIllllllIIIIIII = cK968.K[4] ^ 903688174;
        if (this.s.b > 0) {
            this.b.a(mS(((cK968.K[4] + 520) ^ 94) - 903688584, cK968.K[14] - 586648936, cK968.K[5] - 1168702099));
            lIllllllIIIIIII = (cK968.K[4] - 903688140) + this.s.b + ((cK968.K[7] ^ 249687413) * this.B);
            if (this.F != null) {
                this.b.a(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414179, ((cK968.K[6] + 244) ^ 242) - 368121896, ((cK968.K[6] + 388) ^ 247) - 368077437));
                lIllllllIIIIIII += (-1518186683) + cK968.K[9] + this.F.b;
            }
            if (this.H != null) {
                this.b.a(mS(cK968.K[3] ^ 954838655, cK968.K[13] - 570463753, ((cK968.K[2] + 714) ^ 165) - 1318547775));
                lIllllllIIIIIII += (cK968.K[12] ^ 1055413686) + this.H.b;
            }
            if (this.J != null) {
                this.b.a(mS(cK968.K[9] - 1518186607, ((cK968.K[9] ^ 808) + 936) ^ 1518188444, ((cK968.K[0] + 194) ^ 441) - 1240713124));
                lIllllllIIIIIII += (-570463767) + cK968.K[13] + this.J.b;
            }
            if (this.w != null) {
                if ((this.b.b & (cK968.K[6] ^ 368175147)) >= (((cK968.K[15] ^ 262) + 4) ^ 503729669)) {
                    i = ((cK968.K[7] ^ 553) + 602) ^ 249688495;
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    i = ((cK968.K[15] ^ 799) + 720) ^ 503729914;
                }
                int i4 = i;
                cm cmVar = this.b;
                if (i4 != 0) {
                    strMS = mS(((cK968.K[10] ^ 391) + 502) ^ 221372126, ((cK968.K[5] ^ 574) + 734) ^ 1168748026, cK968.K[7] ^ 249645755);
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    strMS = mS(((cK968.K[7] + 201) ^ 595) - 249686949, cK968.K[13] - 570463767, ((cK968.K[2] + 110) ^ 745) - 1318542135);
                }
                cmVar.a(strMS);
                lIllllllIIIIIII += (((cK968.K[7] ^ 748) + 697) ^ 249688642) + this.w.b;
            }
            if (this.K != null) {
                lIllllllIIIIIII += this.K.a(this.b, this.s.a, this.s.b, this.t, this.u);
            }
        }
        if (this.f > 0) {
            this.b.a(mS(cK968.K[3] ^ 954838585, ((cK968.K[2] + 230) ^ 977) - 1318588885, ((cK968.K[7] + 871) ^ 141) - 249640403));
            lIllllllIIIIIII += (((cK968.K[10] ^ 984) + 912) ^ 221372960) + (((-1168746789) + cK968.K[5]) * this.f);
        }
        if ((this.h & (cK968.K[9] - 1518182595)) != 0 && (this.b.b & (((cK968.K[5] ^ 598) + 452) ^ 1168724682)) < (cK968.K[12] ^ 1055413647)) {
            this.b.a(mS(cK968.K[9] ^ 1518186561, ((cK968.K[5] ^ 247) + 229) ^ 1168747196, ((cK968.K[14] + 653) ^ 333) - 586601151));
            lIllllllIIIIIII += 6;
        }
        if ((this.h & (((cK968.K[12] + 434) ^ 403) - 1055282915)) != 0) {
            this.b.a(mS(cK968.K[7] - 249687282, cK968.K[4] - 903688156, ((cK968.K[8] + 526) ^ 443) - 406563558));
            lIllllllIIIIIII += 6;
        }
        if (this.c != null) {
            this.b.a(mS(((cK968.K[2] + 374) ^ 28) - 1318588909, ((cK968.K[0] + 905) ^ 804) - 1240755326, ((cK968.K[7] + 448) ^ 742) - 249638695));
            this.b.a(this.c);
            lIllllllIIIIIII += 8;
        }
        if (this.l != null) {
            this.b.a(mS(cK968.K[6] ^ 368121674, cK968.K[15] ^ 503729956, ((cK968.K[6] ^ 601) + 152) ^ 368158396));
            lIllllllIIIIIII += (-1055413688) + cK968.K[12] + this.l.b;
        }
        if (this.m != null) {
            this.b.a(mS((-586648765) + cK968.K[14], cK968.K[9] ^ 1518186714, cK968.K[15] ^ 503774355));
            lIllllllIIIIIII += (((cK968.K[1] ^ 30) + 292) ^ 740172913) + this.m.b();
        }
        if (this.n != null) {
            this.b.a(mS(((cK968.K[4] ^ 742) + 309) ^ 903687933, (-1168746764) + cK968.K[5], (-368075115) + cK968.K[6]));
            lIllllllIIIIIII += (cK968.K[5] - 1168746783) + this.n.b();
        }
        if (this.o != null) {
            this.b.a(mS(((cK968.K[5] ^ 211) + 1000) ^ 1168747839, cK968.K[1] ^ 740172649, cK968.K[11] ^ 790917036));
            lIllllllIIIIIII += (-1318588705) + cK968.K[2] + ((((cK968.K[12] + 867) ^ 979) - 1055415024) * (this.o.length - this.q));
            int lIllllllIIIIIlI = this.o.length - (((cK968.K[1] ^ 190) + 944) ^ 740173732);
            while (lIllllllIIIIIlI >= this.q) {
                int i6 = lIllllllIIIIIII;
                if (this.o[lIllllllIIIIIlI] == null) {
                    iB2 = ((cK968.K[8] ^ 210) + 669) ^ 406611773;
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    iB2 = this.o[lIllllllIIIIIlI].b();
                }
                lIllllllIIIIIII = i6 + iB2;
                lIllllllIIIIIlI--;
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        if (this.p != null) {
            this.b.a(mS(((cK968.K[15] + 270) ^ 378) - 503730228, (-1168746755) + cK968.K[5], cK968.K[0] ^ 1240788223));
            lIllllllIIIIIII += (((cK968.K[12] + 489) ^ 949) - 1055413259) + ((cK968.K[13] ^ 570463773) * (this.p.length - this.q));
            int lIllllllIIIIIIl = this.p.length - ((-1518186690) + cK968.K[9]);
            while (lIllllllIIIIIIl >= this.q) {
                int i9 = lIllllllIIIIIII;
                if (this.p[lIllllllIIIIIIl] == null) {
                    iB = ((cK968.K[11] + 676) ^ 182) - 790947755;
                    int i10 = cK968.K[1];
                    if (((i10 * (i10 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    iB = this.p[lIllllllIIIIIIl].b();
                }
                lIllllllIIIIIII = i9 + iB;
                lIllllllIIIIIIl--;
                int i11 = cK968.K[1];
                if (((i11 * (i11 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        if (this.r != null) {
            lIllllllIIIIIII += this.r.a(this.b, (byte[]) null, ((cK968.K[1] + 674) ^ 554) - 740173767, ((cK968.K[14] + 175) ^ 988) - 586649032, cK968.K[6] - 368121813);
        }
        return lIllllllIIIIIII;
    }

    public void a(cq lIlllllllIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlllllllIlllII = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int lIlllllllIlIIll = cK968.K[4] ^ 903688166;
        int lIlllllllIllIlI = ((cK968.K[4] + 520) ^ 94) - 903688624;
        int[] lIlllllllIllIIl = lIlllllllIlllIl.c;
        int[] lIlllllllIllIII = lIlllllllIlllIl.d;
        int lIlllllllIlIlll = cK968.K[14] - 586648940;
        while (lIlllllllIlIlll < lIlllllllIllIIl.length) {
            int i2 = lIlllllllIllIIl[lIlllllllIlIlll];
            if (i2 == cK968.K[5] - 1151969575) {
                lIlllllllIlllII++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                lIlllllllIlIIll += lIlllllllIlllII + (cK968.K[4] - 903688165);
                lIlllllllIlllII = cK968.K[7] ^ 249687421;
            }
            if (i2 == (((cK968.K[12] ^ 401) + 864) ^ 1072191371) || i2 == ((cK968.K[6] + 244) ^ 242) - 351344695) {
                lIlllllllIlIlll++;
            }
            lIlllllllIlIlll++;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int lIlllllllIlIlll2 = ((cK968.K[6] + 388) ^ 247) - 368122287;
        while (lIlllllllIlIlll2 < lIlllllllIllIII.length) {
            int i5 = lIlllllllIllIII[lIlllllllIlIlll2];
            lIlllllllIllIlI++;
            if (i5 == (-1501409471) + cK968.K[9] || i5 == (cK968.K[3] ^ 971615810)) {
                lIlllllllIlIlll2++;
            }
            lIlllllllIlIlll2++;
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        }
        a(lIlllllllIlllIl.b.c, lIlllllllIlIIll, lIlllllllIllIlI);
        int lIlllllllIlIlll3 = cK968.K[13] - 570463775;
        while (lIlllllllIlIIll > 0) {
            int i7 = lIlllllllIllIIl[lIlllllllIlIlll3];
            int[] iArr = this.A;
            int i8 = this.z;
            this.z = i8 + (((cK968.K[2] + 714) ^ 165) - 1318589270);
            iArr[i8] = i7;
            if (i7 == (cK968.K[12] ^ 1072190906) || i7 == cK968.K[9] - 1501409472) {
                lIlllllllIlIlll3++;
            }
            lIlllllllIlIlll3++;
            lIlllllllIlIIll--;
            int i9 = cK968.K[1];
            if (((i9 * (i9 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int lIlllllllIlIlll4 = ((cK968.K[9] ^ 808) + 936) ^ 1518188435;
        while (lIlllllllIlIlll4 < lIlllllllIllIII.length) {
            int i10 = lIlllllllIllIII[lIlllllllIlIlll4];
            int[] iArr2 = this.A;
            int i11 = this.z;
            this.z = i11 + (((cK968.K[0] + 194) ^ 441) - 1240755556);
            iArr2[i11] = i10;
            if (i10 == (-553686555) + cK968.K[13] || i10 == (cK968.K[6] ^ 351344599)) {
                lIlllllllIlIlll4++;
            }
            lIlllllllIlIlll4++;
            int i12 = cK968.K[1];
            if (((i12 * (i12 + 1)) & 1) != 0) {
                throw null;
            }
        }
        c();
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -12758;
        sArr[1] = 31837;
        sArr[2] = 9690;
        sArr[3] = -10143;
        sArr[4] = 25700;
        sArr[5] = 4166;
        sArr[6] = -29119;
        sArr[7] = -23934;
        sArr[8] = -8592;
        sArr[9] = 4321;
        sArr[10] = 21459;
        sArr[11] = 29337;
        sArr[12] = 10286;
        sArr[13] = -26073;
        sArr[14] = -13940;
        sArr[15] = -4216;
        sArr[16] = 1588;
        sArr[17] = 3150;
        sArr[18] = -6675;
        sArr[19] = -4014;
        sArr[20] = 13401;
        sArr[21] = -2003;
        sArr[22] = 9698;
        sArr[23] = -9701;
        sArr[24] = -6543;
        sArr[25] = 4384;
        sArr[26] = 3014;
        sArr[27] = -23909;
        sArr[28] = -8165;
        sArr[29] = -28196;
        sArr[30] = 20775;
        sArr[31] = 20260;
        sArr[32] = -20936;
        sArr[33] = -866;
        sArr[34] = 5695;
        sArr[35] = -28590;
        sArr[36] = 9317;
        sArr[37] = 14397;
        sArr[38] = -12846;
        sArr[39] = -15829;
        sArr[40] = 11861;
        sArr[41] = -1795;
        sArr[42] = -19527;
        sArr[43] = 27262;
        sArr[44] = 2006;
        sArr[45] = 2518;
        sArr[46] = -1747;
        sArr[47] = -8403;
        sArr[48] = -14766;
        sArr[49] = -31577;
        sArr[50] = 11843;
        sArr[51] = -16052;
        sArr[52] = 11517;
        sArr[53] = 30933;
        sArr[54] = -2728;
        sArr[55] = -19693;
        sArr[56] = -28967;
        sArr[57] = -28605;
        sArr[58] = 11196;
        sArr[59] = -15613;
        sArr[60] = -30937;
        sArr[61] = -9914;
        sArr[62] = -16007;
        sArr[63] = 28536;
        sArr[64] = 32395;
        sArr[65] = -975;
        sArr[66] = -31278;
        sArr[67] = 8358;
        sArr[68] = -21320;
        sArr[69] = 8376;
        sArr[70] = 28069;
        sArr[71] = -25986;
        sArr[72] = -2476;
        sArr[73] = 4293;
        sArr[74] = 19497;
        sArr[75] = 12925;
        sArr[76] = 28670;
        sArr[77] = 12807;
        sArr[78] = 2376;
        sArr[79] = 14183;
        sArr[80] = -4517;
        sArr[81] = 25697;
        sArr[82] = 1506;
        sArr[83] = 14485;
        sArr[84] = 23635;
        sArr[85] = 28786;
        sArr[86] = 11692;
        sArr[87] = 12927;
        sArr[88] = 3652;
        sArr[89] = 20728;
        sArr[90] = -19416;
        sArr[91] = 2671;
        sArr[92] = 6043;
        sArr[93] = -22126;
        sArr[94] = 31096;
        sArr[95] = 5993;
        sArr[96] = 28302;
        sArr[97] = -25500;
        sArr[98] = -2561;
        sArr[99] = -24498;
        sArr[100] = -17328;
        sArr[101] = 4132;
        sArr[102] = -23005;
        sArr[103] = -23970;
        sArr[104] = -2397;
        sArr[105] = 4367;
        sArr[106] = 31752;
        sArr[107] = -26012;
        sArr[108] = 6133;
        sArr[109] = 2574;
        sArr[110] = -9913;
        sArr[111] = 22375;
        sArr[112] = 3744;
        sArr[113] = -15129;
        sArr[114] = 32104;
        sArr[115] = 14555;
        sArr[116] = 19694;
        sArr[117] = 18637;
        sArr[118] = -16957;
        sArr[119] = 25340;
        sArr[120] = 3829;
        sArr[121] = 28765;
        sArr[122] = -17575;
        sArr[123] = 31518;
        sArr[124] = -6230;
        sArr[125] = -11861;
        sArr[126] = -22016;
        sArr[127] = -20484;
        sArr[128] = -10561;
        sArr[129] = -21295;
        sArr[130] = 30036;
        sArr[131] = 24734;
        sArr[132] = -9033;
        sArr[133] = 2255;
        sArr[134] = 28050;
        sArr[135] = 17101;
        sArr[136] = 20243;
        sArr[137] = 8382;
        sArr[138] = 29454;
        sArr[139] = 17091;
        sArr[140] = 32602;
        sArr[141] = -7823;
        sArr[142] = 25012;
        sArr[143] = 4048;
        sArr[144] = 20165;
        sArr[145] = 11583;
        sArr[146] = -27202;
        sArr[147] = 18587;
        sArr[148] = 29860;
        sArr[149] = 190;
        sArr[150] = 30040;
        sArr[151] = 17081;
        sArr[152] = 28415;
        sArr[153] = -28496;
        sArr[154] = -9388;
        sArr[155] = 4905;
        sArr[156] = 4013;
        sArr[157] = -20146;
        sArr[158] = -24083;
        sArr[159] = 8204;
        sArr[160] = 7935;
        sArr[161] = -27451;
        sArr[162] = 19766;
        sArr[163] = -24263;
        sArr[164] = 3396;
        sArr[165] = -7908;
        sArr[166] = 21809;
        sArr[167] = 6898;
        sArr[168] = -12599;
        sArr[169] = 16433;
        sArr[170] = 23469;
        sArr[171] = -23822;
        sArr[172] = 1930;
        sArr[173] = -13957;
        sArr[174] = -30212;
        sArr[175] = 4070;
        sArr[176] = 22282;
        sArr[177] = 3232;
        sArr[178] = -687;
        sArr[179] = 20740;
        sArr[180] = 21791;
        sArr[181] = 4407;
        sArr[182] = -4742;
        sArr[183] = 21196;
        sArr[184] = -6510;
        sArr[185] = -20419;
        sArr[186] = -13451;
        sArr[187] = 31420;
        sArr[188] = 5960;
        sArr[189] = 12646;
        sArr[190] = -21986;
        sArr[191] = 28630;
        sArr[192] = 1755;
        sArr[193] = 23761;
        sArr[194] = -10932;
        sArr[195] = 14581;
        sArr[196] = -2802;
        sArr[197] = -16058;
        sArr[198] = -21143;
        sArr[199] = 732;
        sArr[200] = 20114;
        sArr[201] = -4034;
        sArr[202] = 19318;
        sArr[203] = 23229;
        sArr[204] = -26803;
        sArr[205] = -20148;
        sArr[206] = 21023;
        sArr[207] = -2020;
        sArr[208] = -20776;
        sArr[209] = -4942;
        sArr[210] = -2736;
        sArr[211] = 24819;
        sArr[212] = -27402;
        sArr[213] = -14026;
        sArr[214] = 7627;
        sArr[215] = 4868;
        sArr[216] = 22243;
        sArr[217] = -22445;
        sArr[218] = -13497;
        sArr[219] = 780;
        sArr[220] = -100;
        sArr[221] = 20917;
        sArr[222] = 23022;
        sArr[223] = 30734;
        sArr[224] = 9897;
        sArr[225] = -21281;
        sArr[226] = -23200;
        sArr[227] = 12590;
        sArr[228] = 15664;
        sArr[229] = -11964;
        sArr[230] = -27389;
        sArr[231] = 11070;
        sArr[232] = 32644;
        sArr[233] = 18991;
        sArr[234] = -15640;
        sArr[235] = -5306;
        sArr[236] = 3798;
        sArr[237] = -5899;
        sArr[238] = 8232;
        sArr[239] = -31164;
        sArr[240] = -16567;
        sArr[241] = -6718;
        sArr[242] = 32066;
        sArr[243] = -20193;
        sArr[244] = 7456;
        sArr[245] = 18772;
        sArr[246] = -25357;
        sArr[247] = 17230;
        sArr[248] = -16492;
        sArr[249] = 29252;
        sArr[250] = -1289;
        sArr[251] = 21333;
        sArr[252] = 26341;
        sArr[253] = 22750;
        sArr[254] = 4151;
        sArr[255] = 28215;
        sArr[256] = -18598;
        sArr[257] = -21072;
        sArr[258] = -29359;
        sArr[259] = -12020;
        sArr[260] = 3343;
        sArr[261] = -32436;
        sArr[262] = 11458;
        sArr[263] = -31877;
        sArr[264] = 10065;
        sArr[265] = 22978;
        sArr[266] = 27430;
        sArr[267] = 7034;
        sArr[268] = 20221;
        sArr[269] = 24765;
        sArr[270] = 12404;
        sArr[271] = 16004;
        sArr[272] = -24679;
        sArr[273] = -8897;
        sArr[274] = -27430;
        sArr[275] = -11853;
        sArr[276] = -21052;
        sArr[277] = 4445;
        sArr[278] = 3255;
        sArr[279] = -7286;
        sArr[280] = 3936;
        sArr[281] = -1581;
        sArr[282] = -21709;
        sArr[283] = 5002;
        sArr[284] = -20722;
        sArr[285] = 173;
        sArr[286] = 2179;
        sArr[287] = -31116;
        sArr[288] = -2199;
        sArr[289] = 28015;
        sArr[290] = -23318;
        sArr[291] = 14755;
        sArr[292] = -23116;
        sArr[293] = 22892;
        sArr[294] = -857;
        sArr[295] = -31910;
        sArr[296] = 7984;
        sArr[297] = 409;
        sArr[298] = -17661;
        sArr[299] = 21274;
        sArr[300] = 24246;
        sArr[301] = -32571;
        sArr[302] = 16522;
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
