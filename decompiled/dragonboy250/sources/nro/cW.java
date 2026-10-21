package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cW.class */
public class cW extends C0059ce {
    public long ac;
    public int bC;
    public int[] fz;
    public static Z[] a;
    public static int bB;
    public static final int jU;
    public boolean dd;
    public int eI;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Z f210a;
    public int bH;
    public int bF;
    public static boolean dH;
    public long ak;
    private static int[] fA;

    private static void in() {
        fA = new int[44];
        fA[0] = " ".length();
        fA[1] = -" ".length();
        fA[2] = (90 ^ 93) ^ (87 ^ 71);
        fA[3] = (73 ^ 13) ^ (63 ^ 81);
        fA[4] = (((211 + 129) - 307) + 206) ^ (((66 + 174) - 238) + 192);
        fA[5] = (50 ^ 24) ^ (156 ^ 133);
        fA[6] = (188 ^ 181) & ((23 ^ 30) ^ (-1));
        fA[7] = (122 ^ 56) ^ (24 ^ 93);
        fA[8] = 72 ^ 65;
        fA[9] = "  ".length();
        fA[10] = "   ".length();
        fA[11] = (((104 + 65) - 108) + 93) ^ (((104 + 98) - 165) + 107);
        fA[12] = (((25 + 39) - (-61)) + 43) ^ (((143 + 154) - 142) + 17);
        fA[13] = (96 ^ 20) ^ (229 ^ 148);
        fA[14] = 95 ^ 84;
        fA[15] = (16 ^ 13) ^ (94 ^ 69);
        fA[16] = (120 ^ 31) ^ (207 ^ 145);
        fA[17] = (101 ^ 89) ^ "  ".length();
        fA[18] = (116 ^ 19) ^ (76 ^ 73);
        fA[19] = 107 ^ 100;
        fA[20] = (124 ^ 71) ^ (136 ^ 129);
        fA[21] = (-((-8973) & 15167)) & (-1) & 6459;
        fA[22] = 30 ^ 63;
        fA[23] = (232 ^ 154) ^ (233 ^ 167);
        fA[24] = (-17605) & 18149;
        fA[25] = 121 ^ 106;
        fA[26] = (187 ^ 131) ^ (188 ^ 156);
        fA[27] = 173 ^ 130;
        fA[28] = (132 ^ 128) ^ (44 ^ 52);
        fA[29] = 53 ^ 28;
        fA[30] = -((80 ^ 52) ^ (42 ^ 66));
        fA[31] = 122 ^ 114;
        fA[32] = (36 ^ 123) ^ (181 ^ 171);
        fA[33] = -((255 ^ 182) ^ (215 ^ 172));
        fA[34] = (((53 + 126) - 64) + 56) ^ (((37 + 7) - (-59)) + 82);
        fA[35] = -((((58 + 127) - 109) + 56) ^ (((89 + 96) - 72) + 16));
        fA[36] = -((210 ^ 174) ^ (95 ^ 121));
        fA[37] = 212 ^ 176;
        fA[38] = 116 ^ 26;
        fA[39] = 20 ^ 4;
        fA[40] = 168 ^ 188;
        fA[41] = (248 ^ 172) ^ (29 ^ 56);
        fA[42] = (33 ^ 36) ^ (3 ^ 46);
        fA[43] = (-((-19599) & 20479)) & (-9) & 574925816;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cW(int i, int i2, int i3, int i4, int i5, int i6) {
        this.cI = (fA[0] ^ jU) ^ jU;
        this.cR = i6;
        C0007ag.k(new StringBuffer().append(Y.b("\u0006\u0005\rG\t\u0013\u0013\u001b\t\u0007SG")).append(this.cR).toString());
        this.gV = i3;
        this.gq = i4;
        this.gt = i3;
        this.gk = i4;
        this.hw = i2;
        if (i != ((fA[1] ^ jU) ^ jU)) {
            this.f210a = a[i5];
        }
        if (i5 == ((fA[2] ^ jU) ^ jU) || i5 == ((fA[3] ^ jU) ^ jU)) {
            this.eL = (fA[4] ^ jU) ^ jU;
        }
        if (i5 == ((fA[5] ^ jU) ^ jU)) {
            this.cI = (fA[6] ^ jU) ^ jU;
            this.bC = i2;
            C0007ag.k(new StringBuffer().append(Y.b("\f\u0000\u000f/\t\u0010RRH")).append(i2).toString());
        }
        if (this.f210a != null) {
            if (this.f210a.f39a == null) {
                this.f210a.f39a = "";
            }
            this.f210a.f39a = C0007ag.c(this.f210a.f39a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.C0059ce
    public void C(aA aAVar) {
        if (C0059ce.aU || this.dd || !t() || this.hw == ((fA[19] ^ jU) ^ jU)) {
            return;
        }
        if (this.al != 0) {
            super.C(aAVar);
            return;
        }
        if (this.f210a != null) {
            if (this.f210a.bC != ((fA[12] ^ jU) ^ jU) && this.f210a.bC != ((fA[5] ^ jU) ^ jU) && this.f210a.bC != ((fA[20] ^ jU) ^ jU)) {
                aAVar.a(C0023aw.p, this.gV, this.gq, (fA[10] ^ jU) ^ jU);
            }
            if (this.f210a.bC == ((fA[10] ^ jU) ^ jU)) {
                C0020at.b(aAVar, (fA[21] ^ jU) ^ jU, this.gV, this.gq, (fA[6] ^ jU) ^ jU, (fA[22] ^ jU) ^ jU);
                if (C0059ce.m206c().c != null && C0059ce.m206c().c.equals(this) && aE.c == null) {
                    aAVar.b(cO.bc, (fA[6] ^ jU) ^ jU, (fA[6] ^ jU) ^ jU, (fA[8] ^ jU) ^ jU, (fA[15] ^ jU) ^ jU, (fA[6] ^ jU) ^ jU, this.gV, (this.gq - this.eL) + ((fA[12] ^ jU) ^ jU), (fA[22] ^ jU) ^ jU);
                }
                this.bH = (fA[23] ^ jU) ^ jU;
            } else if (this.f210a.bC != ((fA[12] ^ jU) ^ jU)) {
                if (this.f210a.bC == ((fA[20] ^ jU) ^ jU) || this.f210a.bC == ((fA[5] ^ jU) ^ jU)) {
                    if (this.fz != null) {
                        if (this.f210a.bC == ((fA[20] ^ jU) ^ jU) && dH) {
                            bB += (fA[0] ^ jU) ^ jU;
                            if (C0073cs.ih % ((fA[10] ^ jU) ^ jU) == 0) {
                                C0068cn.a(new C0069co((fA[25] ^ jU) ^ jU, this.gV + C0007ag.e((fA[33] ^ jU) ^ jU, (fA[20] ^ jU) ^ jU), this.gq, (fA[9] ^ jU) ^ jU, (fA[0] ^ jU) ^ jU, (fA[1] ^ jU) ^ jU));
                            }
                            if (C0073cs.ih % ((fA[19] ^ jU) ^ jU) == 0) {
                                C0068cn.a(new C0069co((fA[34] ^ jU) ^ jU, this.gV + C0007ag.e((fA[35] ^ jU) ^ jU, (fA[13] ^ jU) ^ jU), this.gq + C0007ag.e((fA[36] ^ jU) ^ jU, (fA[6] ^ jU) ^ jU), (fA[9] ^ jU) ^ jU, (fA[0] ^ jU) ^ jU, (fA[1] ^ jU) ^ jU));
                            }
                            if (bB == ((fA[37] ^ jU) ^ jU)) {
                                C0075cu.m227a().o(this.gV, this.gq);
                            }
                            if (bB == ((fA[38] ^ jU) ^ jU)) {
                                dH = (fA[6] ^ jU) ^ jU;
                                this.f210a.bC = (fA[12] ^ jU) ^ jU;
                            }
                        }
                        int iD = (fA[6] ^ jU) ^ jU;
                        if (C0020at.a[this.fz[this.bC]] != null && C0020at.a[this.fz[this.bC]].K != null) {
                            iD = aA.d(C0020at.a[this.fz[this.bC]].K);
                        }
                        C0020at.b(aAVar, this.fz[this.bC], this.gV + C0007ag.e((fA[1] ^ jU) ^ jU, (fA[0] ^ jU) ^ jU), this.gq, (fA[6] ^ jU) ^ jU, (fA[22] ^ jU) ^ jU);
                        if (C0059ce.m206c().c == null || !C0059ce.m206c().c.equals(this)) {
                            C0026az.u.b(aAVar, cV.d(this.bF), this.gV, (((((this.gq - this.eL) - ((fA[31] ^ jU) ^ jU)) - C0026az.f177F.k()) - ((fA[40] ^ jU) ^ jU)) - iD) + ((fA[39] ^ jU) ^ jU), (fA[9] ^ jU) ^ jU, C0026az.a);
                        } else {
                            if (aE.c == null) {
                                aAVar.b(cO.bc, (fA[6] ^ jU) ^ jU, (fA[6] ^ jU) ^ jU, (fA[8] ^ jU) ^ jU, (fA[15] ^ jU) ^ jU, (fA[6] ^ jU) ^ jU, this.gV, (((this.gq - this.eL) - ((fA[8] ^ jU) ^ jU)) + ((fA[39] ^ jU) ^ jU)) - iD, (fA[22] ^ jU) ^ jU);
                            }
                            C0026az.u.b(aAVar, cV.d(this.bF), this.gV, (((((this.gq - this.eL) - ((fA[39] ^ jU) ^ jU)) - C0026az.f177F.k()) - ((fA[40] ^ jU) ^ jU)) - iD) + ((fA[39] ^ jU) ^ jU), (fA[9] ^ jU) ^ jU, C0026az.a);
                        }
                    }
                } else if (this.f210a.bC == ((fA[15] ^ jU) ^ jU)) {
                    C0020at.b(aAVar, (fA[24] ^ jU) ^ jU, this.gV, this.gq + ((fA[13] ^ jU) ^ jU), (fA[6] ^ jU) ^ jU, (fA[22] ^ jU) ^ jU);
                    if (C0059ce.m206c().c != null && C0059ce.m206c().c.equals(this) && aE.c == null) {
                        aAVar.b(cO.bc, (fA[6] ^ jU) ^ jU, (fA[6] ^ jU) ^ jU, (fA[8] ^ jU) ^ jU, (fA[15] ^ jU) ^ jU, (fA[6] ^ jU) ^ jU, this.gV, (this.gq - this.eL) - ((fA[8] ^ jU) ^ jU), (fA[22] ^ jU) ^ jU);
                    }
                    C0026az.u.b(aAVar, String.valueOf(C0023aw.f), this.gV, ((this.gq - this.eL) + ((fA[25] ^ jU) ^ jU)) - C0026az.f177F.k(), (fA[9] ^ jU) ^ jU);
                } else {
                    int i = this.f210a.bB;
                    int i2 = this.f210a.bD;
                    int i3 = this.f210a.bF;
                    C0003ac c0003ac = C0075cu.f371a[i];
                    C0003ac c0003ac2 = C0075cu.f371a[i2];
                    C0003ac c0003ac3 = C0075cu.f371a[i3];
                    if (((C0059ce) this).f275bU == ((fA[0] ^ jU) ^ jU)) {
                        C0020at.b(aAVar, c0003ac.a[C0059ce.f243b[this.gE][(fA[6] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].q, this.gV + C0059ce.f243b[this.gE][(fA[6] ^ jU) ^ jU][(fA[0] ^ jU) ^ jU] + c0003ac.a[C0059ce.f243b[this.gE][(fA[6] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].M, (this.gq - C0059ce.f243b[this.gE][(fA[6] ^ jU) ^ jU][(fA[9] ^ jU) ^ jU]) + c0003ac.a[C0059ce.f243b[this.gE][(fA[6] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].ag, (fA[6] ^ jU) ^ jU, (fA[6] ^ jU) ^ jU);
                        C0020at.b(aAVar, c0003ac2.a[C0059ce.f243b[this.gE][(fA[0] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].q, this.gV + C0059ce.f243b[this.gE][(fA[0] ^ jU) ^ jU][(fA[0] ^ jU) ^ jU] + c0003ac2.a[C0059ce.f243b[this.gE][(fA[0] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].M, (this.gq - C0059ce.f243b[this.gE][(fA[0] ^ jU) ^ jU][(fA[9] ^ jU) ^ jU]) + c0003ac2.a[C0059ce.f243b[this.gE][(fA[0] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].ag, (fA[6] ^ jU) ^ jU, (fA[6] ^ jU) ^ jU);
                        C0020at.b(aAVar, c0003ac3.a[C0059ce.f243b[this.gE][(fA[9] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].q, this.gV + C0059ce.f243b[this.gE][(fA[9] ^ jU) ^ jU][(fA[0] ^ jU) ^ jU] + c0003ac3.a[C0059ce.f243b[this.gE][(fA[9] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].M, (this.gq - C0059ce.f243b[this.gE][(fA[9] ^ jU) ^ jU][(fA[9] ^ jU) ^ jU]) + c0003ac3.a[C0059ce.f243b[this.gE][(fA[9] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].ag, (fA[6] ^ jU) ^ jU, (fA[6] ^ jU) ^ jU);
                    } else {
                        C0020at.b(aAVar, c0003ac.a[C0059ce.f243b[this.gE][(fA[6] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].q, (this.gV - C0059ce.f243b[this.gE][(fA[6] ^ jU) ^ jU][(fA[0] ^ jU) ^ jU]) - c0003ac.a[C0059ce.f243b[this.gE][(fA[6] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].M, (this.gq - C0059ce.f243b[this.gE][(fA[6] ^ jU) ^ jU][(fA[9] ^ jU) ^ jU]) + c0003ac.a[C0059ce.f243b[this.gE][(fA[6] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].ag, (fA[9] ^ jU) ^ jU, (fA[26] ^ jU) ^ jU);
                        C0020at.b(aAVar, c0003ac2.a[C0059ce.f243b[this.gE][(fA[0] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].q, (this.gV - C0059ce.f243b[this.gE][(fA[0] ^ jU) ^ jU][(fA[0] ^ jU) ^ jU]) - c0003ac2.a[C0059ce.f243b[this.gE][(fA[0] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].M, (this.gq - C0059ce.f243b[this.gE][(fA[0] ^ jU) ^ jU][(fA[9] ^ jU) ^ jU]) + c0003ac2.a[C0059ce.f243b[this.gE][(fA[0] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].ag, (fA[9] ^ jU) ^ jU, (fA[26] ^ jU) ^ jU);
                        C0020at.b(aAVar, c0003ac3.a[C0059ce.f243b[this.gE][(fA[9] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].q, (this.gV - C0059ce.f243b[this.gE][(fA[9] ^ jU) ^ jU][(fA[0] ^ jU) ^ jU]) - c0003ac3.a[C0059ce.f243b[this.gE][(fA[9] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].M, (this.gq - C0059ce.f243b[this.gE][(fA[9] ^ jU) ^ jU][(fA[9] ^ jU) ^ jU]) + c0003ac3.a[C0059ce.f243b[this.gE][(fA[9] ^ jU) ^ jU][(fA[6] ^ jU) ^ jU]].ag, (fA[9] ^ jU) ^ jU, (fA[26] ^ jU) ^ jU);
                    }
                    if (C0023aw.f175h != ((fA[5] ^ jU) ^ jU)) {
                        int i4 = (fA[19] ^ jU) ^ jU;
                        if (this.f210a.bC == ((fA[27] ^ jU) ^ jU)) {
                            i4 = (fA[27] ^ jU) ^ jU;
                        }
                        if (C0059ce.m206c().c != null && C0059ce.m206c().c.equals(this) && aE.c == null) {
                            int i5 = (fA[6] ^ jU) ^ jU;
                            int i6 = (fA[6] ^ jU) ^ jU;
                            if (C0059ce.m206c().c.f210a.bC == ((fA[28] ^ jU) ^ jU) || C0059ce.m206c().c.f210a.bC == ((fA[29] ^ jU) ^ jU)) {
                                i5 = (fA[10] ^ jU) ^ jU;
                                i6 = (fA[30] ^ jU) ^ jU;
                            }
                            aAVar.b(cO.bc, (fA[6] ^ jU) ^ jU, (fA[6] ^ jU) ^ jU, (fA[8] ^ jU) ^ jU, (fA[15] ^ jU) ^ jU, (fA[6] ^ jU) ^ jU, this.gV + i5, ((this.gq - this.eL) - (i4 - ((fA[31] ^ jU) ^ jU))) + i6, (fA[22] ^ jU) ^ jU);
                        }
                    }
                    this.bH = (fA[32] ^ jU) ^ jU;
                }
            }
            if (this.gJ < 0 || ((C0059ce) this).f266d == null || this.al != 0) {
                return;
            }
            C0020at.b(aAVar, ((C0059ce) this).f266d.a[this.gJ].bB, this.gV + ((C0059ce) this).f266d.a[this.gJ].bC, (this.gq + ((C0059ce) this).f266d.a[this.gJ].bH) - this.bH, (fA[6] ^ jU) ^ jU, (fA[10] ^ jU) ^ jU);
            if (C0073cs.ih % ((fA[9] ^ jU) ^ jU) == 0) {
                this.gJ += (fA[0] ^ jU) ^ jU;
                if (this.gJ >= ((C0059ce) this).f266d.a.length) {
                    this.gJ = (fA[6] ^ jU) ^ jU;
                }
            }
        }
    }

    @Override // nro.C0059ce
    public final void s(aA aAVar) {
        if (C0059ce.aU || this.dd || !t() || this.hw == ((fA[19] ^ jU) ^ jU) || this.f210a == null) {
            return;
        }
        if (this.f210a.bC == ((fA[10] ^ jU) ^ jU)) {
            if (C0059ce.m206c().c == null || !C0059ce.m206c().c.equals(this)) {
                C0026az.N.b(aAVar, this.f210a.f39a, this.gV, ((this.gq - this.eL) - ((fA[10] ^ jU) ^ jU)) - C0026az.f177F.k(), (fA[9] ^ jU) ^ jU, C0026az.A);
            } else {
                C0026az.N.b(aAVar, this.f210a.f39a, this.gV, ((this.gq - this.eL) - C0026az.f177F.k()) - ((fA[13] ^ jU) ^ jU), (fA[9] ^ jU) ^ jU, C0026az.A);
            }
            this.bH = (fA[23] ^ jU) ^ jU;
            return;
        }
        if (this.f210a.bC != ((fA[12] ^ jU) ^ jU)) {
            if (this.f210a.bC == ((fA[20] ^ jU) ^ jU) || this.f210a.bC == ((fA[5] ^ jU) ^ jU)) {
                if (this.fz != null) {
                    int iD = (fA[6] ^ jU) ^ jU;
                    if (C0020at.a[this.fz[this.bC]] != null && C0020at.a[this.fz[this.bC]].K != null) {
                        iD = aA.d(C0020at.a[this.fz[this.bC]].K);
                    }
                    if (C0059ce.m206c().c == null || !C0059ce.m206c().c.equals(this)) {
                        C0026az.N.b(aAVar, this.f210a.f39a, this.gV, ((((this.gq - this.eL) - ((fA[31] ^ jU) ^ jU)) - C0026az.f177F.k()) - iD) + ((fA[39] ^ jU) ^ jU), (fA[9] ^ jU) ^ jU, C0026az.A);
                        return;
                    } else {
                        C0026az.N.b(aAVar, this.f210a.f39a, this.gV, ((this.gq - this.eL) - C0026az.f177F.k()) - iD, (fA[9] ^ jU) ^ jU, C0026az.A);
                        return;
                    }
                }
                return;
            }
            if (this.f210a.bC == ((fA[15] ^ jU) ^ jU)) {
                if (C0059ce.m206c().c == null || !C0059ce.m206c().c.equals(this)) {
                    C0026az.N.b(aAVar, this.f210a.f39a, this.gV, ((this.gq - this.eL) - ((fA[31] ^ jU) ^ jU)) - C0026az.f177F.k(), (fA[9] ^ jU) ^ jU, C0026az.A);
                    return;
                } else {
                    C0026az.N.b(aAVar, this.f210a.f39a, this.gV, ((this.gq - this.eL) - C0026az.f177F.k()) - ((fA[39] ^ jU) ^ jU), (fA[9] ^ jU) ^ jU, C0026az.A);
                    return;
                }
            }
            if (C0023aw.f175h != ((fA[5] ^ jU) ^ jU)) {
                int i = (fA[19] ^ jU) ^ jU;
                if (this.f210a.bC == ((fA[27] ^ jU) ^ jU)) {
                    i = (fA[27] ^ jU) ^ jU;
                }
                if (C0059ce.m206c().c == null || !C0059ce.m206c().c.equals(this)) {
                    int i2 = (fA[31] ^ jU) ^ jU;
                    if (this.f210a.bC == ((fA[27] ^ jU) ^ jU)) {
                        i2 = (fA[42] ^ jU) ^ jU;
                    }
                    if (C0023aw.f175h != ((fA[41] ^ jU) ^ jU)) {
                        int i3 = (fA[6] ^ jU) ^ jU;
                        int i4 = (fA[6] ^ jU) ^ jU;
                        if (this.f210a.bC == ((fA[28] ^ jU) ^ jU) || this.f210a.bC == ((fA[29] ^ jU) ^ jU)) {
                            i3 = (fA[10] ^ jU) ^ jU;
                            i4 = (fA[30] ^ jU) ^ jU;
                        }
                        C0026az.N.b(aAVar, this.f210a.f39a, this.gV + i3, (((this.gq - this.eL) - i2) - C0026az.f177F.k()) + i4, (fA[9] ^ jU) ^ jU, C0026az.A);
                    }
                } else if (C0023aw.f175h != ((fA[41] ^ jU) ^ jU)) {
                    int i5 = (fA[6] ^ jU) ^ jU;
                    int i6 = (fA[6] ^ jU) ^ jU;
                    if (C0059ce.m206c().c.f210a.bC == ((fA[28] ^ jU) ^ jU) || C0059ce.m206c().c.f210a.bC == ((fA[29] ^ jU) ^ jU)) {
                        i5 = (fA[10] ^ jU) ^ jU;
                        i6 = (fA[30] ^ jU) ^ jU;
                    }
                    C0026az.N.b(aAVar, this.f210a.f39a, this.gV + i5, (((this.gq - this.eL) - C0026az.f177F.k()) - i) + i6, (fA[9] ^ jU) ^ jU, C0026az.A);
                }
            }
            this.bH = (fA[32] ^ jU) ^ jU;
        }
    }

    public static void cV() {
        for (int i = (fA[6] ^ jU) ^ jU; i < C0075cu.ab.size(); i++) {
            cW cWVar = (cW) C0075cu.ab.elementAt(i);
            ((C0059ce) cWVar).f266d = null;
            cWVar.gJ = (fA[1] ^ jU) ^ jU;
        }
    }

    @Override // nro.C0059ce
    public void Z() {
        if (this.f210a.bC == ((fA[5] ^ jU) ^ jU)) {
            this.ak = System.currentTimeMillis();
            if (this.ak - this.ac >= 1000) {
                this.bF -= (fA[0] ^ jU) ^ jU;
                this.ac = this.ak;
                if (this.bF < 0) {
                    this.bF = (fA[6] ^ jU) ^ jU;
                }
            }
        }
        if (this.cI) {
            gJ();
        }
        if (((C0059ce) this).f266d == null) {
            byte[] bArr = new byte[(fA[7] ^ jU) ^ jU];
            bArr[(fA[6] ^ jU) ^ jU] = ((fA[1] ^ jU) ^ jU) == true ? 1 : 0;
            bArr[(fA[0] ^ jU) ^ jU] = ((fA[8] ^ jU) ^ jU) == true ? 1 : 0;
            bArr[(fA[9] ^ jU) ^ jU] = ((fA[8] ^ jU) ^ jU) == true ? 1 : 0;
            bArr[(fA[10] ^ jU) ^ jU] = ((fA[11] ^ jU) ^ jU) == true ? 1 : 0;
            bArr[(fA[12] ^ jU) ^ jU] = ((fA[11] ^ jU) ^ jU) == true ? 1 : 0;
            bArr[(fA[13] ^ jU) ^ jU] = ((fA[14] ^ jU) ^ jU) == true ? 1 : 0;
            bArr[(fA[15] ^ jU) ^ jU] = ((fA[14] ^ jU) ^ jU) == true ? 1 : 0;
            if (C0059ce.m206c().ea < ((fA[8] ^ jU) ^ jU) || C0059ce.m206c().ea > ((fA[11] ^ jU) ^ jU) || C0059ce.m206c().f240a.bC <= 0 || bArr[C0059ce.m206c().f240a.bC] != this.f210a.bC) {
                C0075cu.m227a();
                byte bC = C0075cu.c();
                if (C0059ce.m206c().f287a == null && bC == this.f210a.bC) {
                    this.gJ = (fA[6] ^ jU) ^ jU;
                } else if (C0059ce.m206c().f287a != null && bC == this.f210a.bC) {
                    int i = C0059ce.m206c().f287a.bC + ((fA[0] ^ jU) ^ jU);
                    int length = C0059ce.m206c().f287a.aa.length;
                    ((C0059ce) this).f266d = C0075cu.f364a[(fA[18] ^ jU) ^ jU];
                    this.gJ = (fA[6] ^ jU) ^ jU;
                }
            } else {
                if (C0059ce.m206c().f287a == null) {
                    ((C0059ce) this).f266d = C0075cu.f364a[(fA[16] ^ jU) ^ jU];
                } else if (C0059ce.m206c().f287a != null && C0059ce.m206c().f287a.bC + ((fA[0] ^ jU) ^ jU) == C0059ce.m206c().f287a.aa.length) {
                    ((C0059ce) this).f266d = C0075cu.f364a[(fA[17] ^ jU) ^ jU];
                }
                this.gJ = (fA[6] ^ jU) ^ jU;
            }
        }
        super.Z();
        if (C0023aw.f175h == ((fA[5] ^ jU) ^ jU)) {
            if (this.gV > C0059ce.m206c().gV) {
                ((C0059ce) this).f275bU = (fA[1] ^ jU) ^ jU;
            } else {
                ((C0059ce) this).f275bU = (fA[0] ^ jU) ^ jU;
            }
            if (this.f210a.bC % ((fA[9] ^ jU) ^ jU) == 0) {
                if (this.gE == ((fA[0] ^ jU) ^ jU)) {
                    this.gE = (fA[6] ^ jU) ^ jU;
                } else {
                    this.gE = (fA[0] ^ jU) ^ jU;
                }
            }
        }
    }

    static {
        in();
        int[] iArr = new int[fA[12]];
        iArr[fA[6]] = fA[0];
        iArr[fA[0]] = fA[1];
        iArr[fA[9]] = fA[0];
        iArr[fA[10]] = fA[1];
        int[] iArr2 = new int[fA[12]];
        iArr2[fA[6]] = fA[0];
        iArr2[fA[0]] = fA[1];
        iArr2[fA[9]] = fA[1];
        iArr2[fA[10]] = fA[0];
        jU = fA[43];
    }

    public final void c(byte b, int i) {
        this.bC = b;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.ak = jCurrentTimeMillis;
        this.ac = jCurrentTimeMillis;
        this.bF = i;
        C0007ag.k(new StringBuffer().append(Y.b("\u0001\u001bN\u0015\tE\u0001\n\u000b\u001a\u0000\u0003UE")).append(this.bF).toString());
    }

    @Override // nro.C0059ce
    public final void cP() {
        this.hw = (fA[19] ^ jU) ^ jU;
        C0059ce.e = null;
    }
}
