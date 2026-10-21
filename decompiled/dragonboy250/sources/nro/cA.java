package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cA.class */
public final class cA implements InterfaceC0076cv {
    public int dm;
    public int bD;
    private static int[] eZ;
    public String[] v;
    public int cu;
    public int bu;
    public static Image s;
    public int bV;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f193do;
    public static final int jr;
    public int dn;
    public cC a;
    public int dP;
    public int di;
    public int cJ;

    /* JADX INFO: renamed from: s, reason: collision with other field name */
    public cT f194s = new cT(Y.b("\u0001\u001b\b\b?\u0004\u001b\u001b<\u001a=\u000f\u0007\u0012"));
    public int bB = (eZ[0] ^ jr) ^ jr;
    public boolean bd = (eZ[1] ^ jr) ^ jr;

    static {
        hB();
        s = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0015\u0000\u000b\u001b\u0006\b\u0006K\u0002\u0001\u000f"));
        jr = eZ[35];
    }

    private static void hB() {
        eZ = new int[36];
        eZ[0] = (((139 + 66) - 139) + 174) ^ (((106 + 34) - (-3)) + 5);
        eZ[1] = ((((156 + 98) - 160) + 74) ^ (((128 + 101) - 205) + 113)) & (((31 ^ 15) ^ (101 ^ 84)) ^ (-" ".length()));
        eZ[2] = " ".length();
        eZ[3] = (((104 + 171) - 162) + 67) ^ (((187 + 3) - 87) + 87);
        eZ[4] = (-" ".length()) & (-1) & 16777215;
        eZ[5] = (((113 + 97) - 160) + 112) ^ (((166 + 50) - 117) + 82);
        eZ[6] = "  ".length();
        eZ[7] = 45 ^ 34;
        eZ[8] = (((53 + 168) - 190) + 148) ^ (((138 + 41) - 90) + 97);
        eZ[9] = (66 ^ 93) ^ (212 ^ 195);
        eZ[10] = "   ".length();
        eZ[11] = -((((123 + 35) - 144) + 150) ^ (((121 + 111) - 151) + 90));
        eZ[12] = 31 ^ 11;
        eZ[13] = (121 ^ 16) ^ (99 ^ 27);
        eZ[14] = -" ".length();
        eZ[15] = 118 ^ 114;
        eZ[16] = 62 ^ 50;
        eZ[17] = (((102 + 90) - 109) + 47) ^ (((30 + 46) - (-43)) + 39);
        eZ[18] = (94 ^ 27) ^ (7 ^ 91);
        eZ[19] = (191 ^ 159) ^ (237 ^ 195);
        eZ[20] = (-7593) & 4472761;
        eZ[21] = (-21761) & 65518;
        eZ[22] = 11 ^ 14;
        eZ[23] = 83 ^ 67;
        eZ[24] = "   ".length() ^ (32 ^ 91);
        eZ[25] = ((40 + 83) - 49) + 54;
        eZ[26] = (((48 + 116) - 58) + 50) ^ (((106 + 50) - 84) + 83);
        eZ[27] = (((42 + 168) - 121) + 86) ^ (((41 + 165) - 132) + 103);
        eZ[28] = (((51 + 128) - 157) + 174) ^ (((1 + 71) - 49) + 107);
        eZ[29] = (-40) & 10000039;
        eZ[30] = (-26690) & 26989;
        eZ[31] = (-((-17333) & 28599)) & (-20482) & 32747;
        eZ[32] = 40 ^ 26;
        eZ[33] = (((186 ^ 190) + (((10 + 11) - (-10)) + 108)) - (-"  ".length())) + (187 ^ 177);
        eZ[34] = (((136 + 152) - 153) + 30) ^ (((75 + 94) - 73) + 38);
        eZ[35] = (-17965) & 574942892;
    }

    public final void hC() {
        if (this.f194s.size() == 0 || this.a.cu != 0) {
            return;
        }
        this.bD += (eZ[2] ^ jr) ^ jr;
        if (this.bD >= this.a.bH) {
            this.bD = (eZ[1] ^ jr) ^ jr;
            this.f194s.removeElementAt((eZ[1] ^ jr) ^ jr);
            if (this.f194s.size() == 0) {
                return;
            }
            this.a = (cC) this.f194s.firstElement();
            hD();
        }
    }

    public final void hD() {
        int length;
        this.bB = (eZ[0] ^ jr) ^ jr;
        if (C0073cs.cl == ((eZ[25] ^ jr) ^ jr)) {
            this.bB = (eZ[25] ^ jr) ^ jr;
        }
        if (this.a.h != null) {
            String[] strArr = new String[(eZ[2] ^ jr) ^ jr];
            strArr[(eZ[1] ^ jr) ^ jr] = this.a.Q;
            this.v = strArr;
            length = aA.bH == ((eZ[2] ^ jr) ^ jr) ? this.v.length : C0026az.y.a(this.a.Q, (eZ[24] ^ jr) ^ jr).length;
        } else {
            this.v = C0026az.f177F.a(this.a.Q, this.bB - ((eZ[3] ^ jr) ^ jr));
            length = this.v.length;
        }
        this.dn = (eZ[26] ^ jr) ^ jr;
        this.di = (this.bV - (this.bB / ((eZ[6] ^ jr) ^ jr))) - ((eZ[2] ^ jr) ^ jr);
        this.cJ = (((this.f193do - ((eZ[7] ^ jr) ^ jr)) + this.dn) - (length * ((eZ[16] ^ jr) ^ jr))) - ((eZ[7] ^ jr) ^ jr);
        this.bu = this.bB + ((eZ[6] ^ jr) ^ jr) + (this.a.h != null ? (eZ[27] ^ jr) ^ jr : (eZ[1] ^ jr) ^ jr);
        this.dm = ((length + ((eZ[2] ^ jr) ^ jr)) * ((eZ[16] ^ jr) ^ jr)) + ((eZ[2] ^ jr) ^ jr) + (this.a.h != null ? (eZ[22] ^ jr) ^ jr : (eZ[1] ^ jr) ^ jr);
    }

    public final void a(String str, int i, C0059ce c0059ce, boolean z) {
        this.dP = i;
        if (this.f194s.size() > ((eZ[3] ^ jr) ^ jr)) {
            this.f194s.removeElementAt((eZ[1] ^ jr) ^ jr);
        }
        if (this.f194s.size() > 0) {
            str.equals(((cC) this.f194s.lastElement()).Q);
        }
        cC cCVar = new cC(str);
        if (this.dP == 0) {
            cCVar.bH = str.length();
        }
        if (cCVar.bH < ((eZ[28] ^ jr) ^ jr)) {
            cCVar.bH = (eZ[28] ^ jr) ^ jr;
        }
        if (this.dP == ((eZ[2] ^ jr) ^ jr)) {
            cCVar.bH = (eZ[29] ^ jr) ^ jr;
        }
        if (this.dP == ((eZ[10] ^ jr) ^ jr)) {
            cCVar.bH = (eZ[30] ^ jr) ^ jr;
            cCVar.X = bQ.a();
            cCVar.cu = str.length();
            if (cCVar.cu < ((eZ[7] ^ jr) ^ jr)) {
                cCVar.cu = (eZ[7] ^ jr) ^ jr;
            }
            if (cCVar.cu > ((eZ[0] ^ jr) ^ jr)) {
                cCVar.cu = (eZ[0] ^ jr) ^ jr;
            }
            cCVar.di = cCVar.cu;
        }
        if (c0059ce != null) {
            cCVar.h = c0059ce;
            cCVar.bt = z;
            C0073cs.f345a.b(cCVar);
            if (C0073cs.cS && C0073cs.f345a.aF) {
                C0075cu.f381a.n = new C0063ci(aM.bH, this, (eZ[31] ^ jr) ^ jr, cCVar);
            }
        }
        if ((c0059ce != null && C0073cs.f345a.aF) || c0059ce == null) {
            this.f194s.addElement(cCVar);
        }
        if (this.f194s.size() == ((eZ[2] ^ jr) ^ jr)) {
            this.a = (cC) this.f194s.firstElement();
            hD();
        }
        if (!C0073cs.cS || c0059ce == null || !C0073cs.f345a.aF || C0073cs.cl - ((eZ[32] ^ jr) ^ jr) <= ((eZ[33] ^ jr) ^ jr) + this.bu) {
            return;
        }
        C0075cu.f381a.n.dm = (C0073cs.cl - this.bu) - ((eZ[32] ^ jr) ^ jr);
        C0075cu.f381a.n.dn = (eZ[34] ^ jr) ^ jr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x04c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0333  */
    /* JADX WARN: Code duplicated, block: B:56:0x039e  */
    /* JADX WARN: Code duplicated, block: B:58:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:59:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:62:0x0412  */
    /* JADX WARN: Code duplicated, block: B:63:0x0422  */
    /* JADX WARN: Code duplicated, block: B:66:0x047b  */
    /* JADX WARN: Code duplicated, block: B:70:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x0518  */
    /* JADX WARN: Code duplicated, block: B:74:0x0522  */
    /* JADX WARN: Code duplicated, block: B:75:0x0528  */
    /* JADX WARN: Code duplicated, block: B:77:0x056f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0579  */
    /* JADX WARN: Code duplicated, block: B:80:0x057f  */
    /* JADX WARN: Code duplicated, block: B:84:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:86:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:87:0x061b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0677  */
    /* JADX WARN: Code duplicated, block: B:91:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:94:0x0703 A[LOOP:1: B:92:0x06fb->B:94:0x0703, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(aA aAVar, int i, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        C0026az c0026az;
        String[] strArrA;
        int i9;
        C0026az c0026az2;
        if (this.f194s.size() != 0) {
            aAVar.g(i, i2);
            if (this.v != null && this.v.length != 0 && this.dP != ((eZ[2] ^ jr) ^ jr)) {
                int i10 = aA.bH == ((eZ[2] ^ jr) ^ jr) ? (eZ[1] ^ jr) ^ jr : (eZ[3] ^ jr) ^ jr;
                if (this.a.h == null) {
                    C0005ae.a(aAVar, this.di, this.cJ, this.bu, this.dm, (eZ[4] ^ jr) ^ jr, (eZ[1] ^ jr) ^ jr);
                } else {
                    bQ.a(aAVar, this.di - ((eZ[5] ^ jr) ^ jr), this.cJ - (i10 / ((eZ[6] ^ jr) ^ jr)), this.bu + ((eZ[7] ^ jr) ^ jr));
                }
                if (this.a.h == null) {
                    aAVar.b(s, (eZ[1] ^ jr) ^ jr, (eZ[1] ^ jr) ^ jr, (eZ[8] ^ jr) ^ jr, (eZ[9] ^ jr) ^ jr, i3 == ((eZ[2] ^ jr) ^ jr) ? (eZ[1] ^ jr) ^ jr : (eZ[6] ^ jr) ^ jr, (this.bV - ((eZ[10] ^ jr) ^ jr)) + (i3 == ((eZ[2] ^ jr) ^ jr) ? (eZ[11] ^ jr) ^ jr : (eZ[12] ^ jr) ^ jr), (this.f193do - ((eZ[12] ^ jr) ^ jr)) + this.dn + ((eZ[6] ^ jr) ^ jr), (eZ[13] ^ jr) ^ jr);
                }
                int i11 = (eZ[14] ^ jr) ^ jr;
                for (int i12 = (eZ[1] ^ jr) ^ jr; i12 < this.v.length; i12++) {
                    C0026az c0026az3 = C0026az.f177F;
                    String str = this.v[i12];
                    if (this.v[i12].startsWith(Y.b("\u0014"))) {
                        String[] strArrA2 = C0007ag.a(this.v[i12], Y.b("\u0014"), (eZ[1] ^ jr) ^ jr);
                        if (strArrA2.length == ((eZ[10] ^ jr) ^ jr)) {
                            str = strArrA2[(eZ[6] ^ jr) ^ jr];
                        }
                        if (strArrA2.length == ((eZ[15] ^ jr) ^ jr)) {
                            str = strArrA2[(eZ[10] ^ jr) ^ jr];
                            Integer.parseInt(strArrA2[(eZ[6] ^ jr) ^ jr]);
                        }
                        int i13 = Integer.parseInt(strArrA2[(eZ[2] ^ jr) ^ jr]);
                        i4 = i13;
                        i11 = i13;
                    } else {
                        i4 = i11;
                    }
                    switch (i4) {
                        case -1:
                            c0026az3 = C0026az.f177F;
                            if (this.a.h == null) {
                                c0026az3.b(aAVar, str, this.bV, ((((this.f193do - ((eZ[7] ^ jr) ^ jr)) + this.dn) + (i12 * ((eZ[16] ^ jr) ^ jr))) - (this.v.length * ((eZ[16] ^ jr) ^ jr))) - ((eZ[8] ^ jr) ^ jr), (eZ[6] ^ jr) ^ jr);
                            } else {
                                int i14 = this.di - ((eZ[5] ^ jr) ^ jr);
                                int i15 = this.cJ - (i10 / ((eZ[6] ^ jr) ^ jr));
                                if (bQ.bB == ((eZ[2] ^ jr) ^ jr)) {
                                    i5 = this.bu + ((eZ[17] ^ jr) ^ jr);
                                } else {
                                    i5 = this.bu + ((eZ[18] ^ jr) ^ jr);
                                }
                                int i16 = i5;
                                int i17 = this.dm;
                                if (C0073cs.cS) {
                                    i6 = (eZ[1] ^ jr) ^ jr;
                                } else {
                                    i6 = (eZ[19] ^ jr) ^ jr;
                                }
                                int i18 = i17 + i6 + i10;
                                aAVar.U((eZ[20] ^ jr) ^ jr);
                                aAVar.c(i14, i15 + i18, i16, (eZ[6] ^ jr) ^ jr);
                                i7 = (this.a.cu * i16) / this.a.di;
                                i8 = i7;
                                if (i7 < 0) {
                                    i8 = (eZ[1] ^ jr) ^ jr;
                                }
                                aAVar.U((eZ[21] ^ jr) ^ jr);
                                aAVar.c(i14, i15 + i18, i8, (eZ[6] ^ jr) ^ jr);
                                if (this.a.cu == 0) {
                                    return;
                                }
                                this.a.h.c(aAVar, this.di + ((eZ[22] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)), (eZ[1] ^ jr) ^ jr);
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    if (this.a.bt) {
                                        c0026az2 = C0026az.C;
                                    } else {
                                        c0026az2 = C0026az.o;
                                    }
                                    c0026az2.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ + ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                } else {
                                    if (this.a.bt) {
                                        c0026az = C0026az.C;
                                    } else {
                                        c0026az = C0026az.o;
                                    }
                                    c0026az.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                }
                                if (!C0073cs.cS) {
                                    if (C0022av.bo) {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tH<RžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    } else {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tHFRžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    }
                                }
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    aF.a(aAVar, str, this.di + ((eZ[19] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)) + ((eZ[6] ^ jr) ^ jr), this.bu - ((eZ[23] ^ jr) ^ jr), this.dm, C0026az.y);
                                } else {
                                    strArrA = C0026az.y.a(str, (eZ[24] ^ jr) ^ jr);
                                    for (i9 = (eZ[1] ^ jr) ^ jr; i9 < strArrA.length; i9++) {
                                        C0026az.y.b(aAVar, strArrA[i9], this.di + ((eZ[16] ^ jr) ^ jr), ((this.cJ + ((eZ[16] ^ jr) ^ jr)) + (i9 * ((eZ[16] ^ jr) ^ jr))) - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                    }
                                    C0073cs.C(aAVar);
                                }
                            }
                            break;
                        case 0:
                            c0026az3 = C0026az.a;
                            if (this.a.h == null) {
                                c0026az3.b(aAVar, str, this.bV, ((((this.f193do - ((eZ[7] ^ jr) ^ jr)) + this.dn) + (i12 * ((eZ[16] ^ jr) ^ jr))) - (this.v.length * ((eZ[16] ^ jr) ^ jr))) - ((eZ[8] ^ jr) ^ jr), (eZ[6] ^ jr) ^ jr);
                            } else {
                                int i19 = this.di - ((eZ[5] ^ jr) ^ jr);
                                int i110 = this.cJ - (i10 / ((eZ[6] ^ jr) ^ jr));
                                if (bQ.bB == ((eZ[2] ^ jr) ^ jr)) {
                                    i5 = this.bu + ((eZ[17] ^ jr) ^ jr);
                                } else {
                                    i5 = this.bu + ((eZ[18] ^ jr) ^ jr);
                                }
                                int i111 = i5;
                                int i112 = this.dm;
                                if (C0073cs.cS) {
                                    i6 = (eZ[1] ^ jr) ^ jr;
                                } else {
                                    i6 = (eZ[19] ^ jr) ^ jr;
                                }
                                int i113 = i112 + i6 + i10;
                                aAVar.U((eZ[20] ^ jr) ^ jr);
                                aAVar.c(i19, i110 + i113, i111, (eZ[6] ^ jr) ^ jr);
                                i7 = (this.a.cu * i111) / this.a.di;
                                i8 = i7;
                                if (i7 < 0) {
                                    i8 = (eZ[1] ^ jr) ^ jr;
                                }
                                aAVar.U((eZ[21] ^ jr) ^ jr);
                                aAVar.c(i19, i110 + i113, i8, (eZ[6] ^ jr) ^ jr);
                                if (this.a.cu == 0) {
                                    return;
                                }
                                this.a.h.c(aAVar, this.di + ((eZ[22] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)), (eZ[1] ^ jr) ^ jr);
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    if (this.a.bt) {
                                        c0026az2 = C0026az.C;
                                    } else {
                                        c0026az2 = C0026az.o;
                                    }
                                    c0026az2.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ + ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                } else {
                                    if (this.a.bt) {
                                        c0026az = C0026az.C;
                                    } else {
                                        c0026az = C0026az.o;
                                    }
                                    c0026az.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                }
                                if (!C0073cs.cS) {
                                    if (C0022av.bo) {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tHFRžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    } else {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tH<RžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    }
                                }
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    aF.a(aAVar, str, this.di + ((eZ[19] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)) + ((eZ[6] ^ jr) ^ jr), this.bu - ((eZ[23] ^ jr) ^ jr), this.dm, C0026az.y);
                                } else {
                                    strArrA = C0026az.y.a(str, (eZ[24] ^ jr) ^ jr);
                                    while (i9 < strArrA.length) {
                                        C0026az.y.b(aAVar, strArrA[i9], this.di + ((eZ[16] ^ jr) ^ jr), ((this.cJ + ((eZ[16] ^ jr) ^ jr)) + (i9 * ((eZ[16] ^ jr) ^ jr))) - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                    }
                                    C0073cs.C(aAVar);
                                }
                            }
                            break;
                        case 1:
                            c0026az3 = C0026az.q;
                            if (this.a.h == null) {
                                c0026az3.b(aAVar, str, this.bV, ((((this.f193do - ((eZ[7] ^ jr) ^ jr)) + this.dn) + (i12 * ((eZ[16] ^ jr) ^ jr))) - (this.v.length * ((eZ[16] ^ jr) ^ jr))) - ((eZ[8] ^ jr) ^ jr), (eZ[6] ^ jr) ^ jr);
                            } else {
                                int i114 = this.di - ((eZ[5] ^ jr) ^ jr);
                                int i115 = this.cJ - (i10 / ((eZ[6] ^ jr) ^ jr));
                                if (bQ.bB == ((eZ[2] ^ jr) ^ jr)) {
                                    i5 = this.bu + ((eZ[17] ^ jr) ^ jr);
                                } else {
                                    i5 = this.bu + ((eZ[18] ^ jr) ^ jr);
                                }
                                int i116 = i5;
                                int i117 = this.dm;
                                if (C0073cs.cS) {
                                    i6 = (eZ[1] ^ jr) ^ jr;
                                } else {
                                    i6 = (eZ[19] ^ jr) ^ jr;
                                }
                                int i118 = i117 + i6 + i10;
                                aAVar.U((eZ[20] ^ jr) ^ jr);
                                aAVar.c(i114, i115 + i118, i116, (eZ[6] ^ jr) ^ jr);
                                i7 = (this.a.cu * i116) / this.a.di;
                                i8 = i7;
                                if (i7 < 0) {
                                    i8 = (eZ[1] ^ jr) ^ jr;
                                }
                                aAVar.U((eZ[21] ^ jr) ^ jr);
                                aAVar.c(i114, i115 + i118, i8, (eZ[6] ^ jr) ^ jr);
                                if (this.a.cu == 0) {
                                    return;
                                }
                                this.a.h.c(aAVar, this.di + ((eZ[22] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)), (eZ[1] ^ jr) ^ jr);
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    if (this.a.bt) {
                                        c0026az2 = C0026az.C;
                                    } else {
                                        c0026az2 = C0026az.o;
                                    }
                                    c0026az2.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ + ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                } else {
                                    if (this.a.bt) {
                                        c0026az = C0026az.C;
                                    } else {
                                        c0026az = C0026az.o;
                                    }
                                    c0026az.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                }
                                if (!C0073cs.cS) {
                                    if (C0022av.bo) {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tHFRžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    } else {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tH<RžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    }
                                }
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    aF.a(aAVar, str, this.di + ((eZ[19] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)) + ((eZ[6] ^ jr) ^ jr), this.bu - ((eZ[23] ^ jr) ^ jr), this.dm, C0026az.y);
                                } else {
                                    strArrA = C0026az.y.a(str, (eZ[24] ^ jr) ^ jr);
                                    while (i9 < strArrA.length) {
                                        C0026az.y.b(aAVar, strArrA[i9], this.di + ((eZ[16] ^ jr) ^ jr), ((this.cJ + ((eZ[16] ^ jr) ^ jr)) + (i9 * ((eZ[16] ^ jr) ^ jr))) - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                    }
                                    C0073cs.C(aAVar);
                                }
                            }
                            break;
                        case 2:
                            c0026az3 = C0026az.E;
                            if (this.a.h == null) {
                                c0026az3.b(aAVar, str, this.bV, ((((this.f193do - ((eZ[7] ^ jr) ^ jr)) + this.dn) + (i12 * ((eZ[16] ^ jr) ^ jr))) - (this.v.length * ((eZ[16] ^ jr) ^ jr))) - ((eZ[8] ^ jr) ^ jr), (eZ[6] ^ jr) ^ jr);
                            } else {
                                int i119 = this.di - ((eZ[5] ^ jr) ^ jr);
                                int i1110 = this.cJ - (i10 / ((eZ[6] ^ jr) ^ jr));
                                if (bQ.bB == ((eZ[2] ^ jr) ^ jr)) {
                                    i5 = this.bu + ((eZ[17] ^ jr) ^ jr);
                                } else {
                                    i5 = this.bu + ((eZ[18] ^ jr) ^ jr);
                                }
                                int i1111 = i5;
                                int i1112 = this.dm;
                                if (C0073cs.cS) {
                                    i6 = (eZ[1] ^ jr) ^ jr;
                                } else {
                                    i6 = (eZ[19] ^ jr) ^ jr;
                                }
                                int i1113 = i1112 + i6 + i10;
                                aAVar.U((eZ[20] ^ jr) ^ jr);
                                aAVar.c(i119, i1110 + i1113, i1111, (eZ[6] ^ jr) ^ jr);
                                i7 = (this.a.cu * i1111) / this.a.di;
                                i8 = i7;
                                if (i7 < 0) {
                                    i8 = (eZ[1] ^ jr) ^ jr;
                                }
                                aAVar.U((eZ[21] ^ jr) ^ jr);
                                aAVar.c(i119, i1110 + i1113, i8, (eZ[6] ^ jr) ^ jr);
                                if (this.a.cu == 0) {
                                    return;
                                }
                                this.a.h.c(aAVar, this.di + ((eZ[22] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)), (eZ[1] ^ jr) ^ jr);
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    if (this.a.bt) {
                                        c0026az2 = C0026az.C;
                                    } else {
                                        c0026az2 = C0026az.o;
                                    }
                                    c0026az2.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ + ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                } else {
                                    if (this.a.bt) {
                                        c0026az = C0026az.C;
                                    } else {
                                        c0026az = C0026az.o;
                                    }
                                    c0026az.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                }
                                if (!C0073cs.cS) {
                                    if (C0022av.bo) {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tHFRžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    } else {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tH<RžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    }
                                }
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    aF.a(aAVar, str, this.di + ((eZ[19] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)) + ((eZ[6] ^ jr) ^ jr), this.bu - ((eZ[23] ^ jr) ^ jr), this.dm, C0026az.y);
                                } else {
                                    strArrA = C0026az.y.a(str, (eZ[24] ^ jr) ^ jr);
                                    while (i9 < strArrA.length) {
                                        C0026az.y.b(aAVar, strArrA[i9], this.di + ((eZ[16] ^ jr) ^ jr), ((this.cJ + ((eZ[16] ^ jr) ^ jr)) + (i9 * ((eZ[16] ^ jr) ^ jr))) - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                    }
                                    C0073cs.C(aAVar);
                                }
                            }
                            break;
                        case 3:
                            c0026az3 = C0026az.e;
                            if (this.a.h == null) {
                                c0026az3.b(aAVar, str, this.bV, ((((this.f193do - ((eZ[7] ^ jr) ^ jr)) + this.dn) + (i12 * ((eZ[16] ^ jr) ^ jr))) - (this.v.length * ((eZ[16] ^ jr) ^ jr))) - ((eZ[8] ^ jr) ^ jr), (eZ[6] ^ jr) ^ jr);
                            } else {
                                int i1114 = this.di - ((eZ[5] ^ jr) ^ jr);
                                int i1115 = this.cJ - (i10 / ((eZ[6] ^ jr) ^ jr));
                                if (bQ.bB == ((eZ[2] ^ jr) ^ jr)) {
                                    i5 = this.bu + ((eZ[17] ^ jr) ^ jr);
                                } else {
                                    i5 = this.bu + ((eZ[18] ^ jr) ^ jr);
                                }
                                int i1116 = i5;
                                int i1117 = this.dm;
                                if (C0073cs.cS) {
                                    i6 = (eZ[1] ^ jr) ^ jr;
                                } else {
                                    i6 = (eZ[19] ^ jr) ^ jr;
                                }
                                int i1118 = i1117 + i6 + i10;
                                aAVar.U((eZ[20] ^ jr) ^ jr);
                                aAVar.c(i1114, i1115 + i1118, i1116, (eZ[6] ^ jr) ^ jr);
                                i7 = (this.a.cu * i1116) / this.a.di;
                                i8 = i7;
                                if (i7 < 0) {
                                    i8 = (eZ[1] ^ jr) ^ jr;
                                }
                                aAVar.U((eZ[21] ^ jr) ^ jr);
                                aAVar.c(i1114, i1115 + i1118, i8, (eZ[6] ^ jr) ^ jr);
                                if (this.a.cu == 0) {
                                    return;
                                }
                                this.a.h.c(aAVar, this.di + ((eZ[22] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)), (eZ[1] ^ jr) ^ jr);
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    if (this.a.bt) {
                                        c0026az2 = C0026az.C;
                                    } else {
                                        c0026az2 = C0026az.o;
                                    }
                                    c0026az2.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ + ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                } else {
                                    if (this.a.bt) {
                                        c0026az = C0026az.C;
                                    } else {
                                        c0026az = C0026az.o;
                                    }
                                    c0026az.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                }
                                if (!C0073cs.cS) {
                                    if (C0022av.bo) {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tHFRžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    } else {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tH<RžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    }
                                }
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    aF.a(aAVar, str, this.di + ((eZ[19] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)) + ((eZ[6] ^ jr) ^ jr), this.bu - ((eZ[23] ^ jr) ^ jr), this.dm, C0026az.y);
                                } else {
                                    strArrA = C0026az.y.a(str, (eZ[24] ^ jr) ^ jr);
                                    while (i9 < strArrA.length) {
                                        C0026az.y.b(aAVar, strArrA[i9], this.di + ((eZ[16] ^ jr) ^ jr), ((this.cJ + ((eZ[16] ^ jr) ^ jr)) + (i9 * ((eZ[16] ^ jr) ^ jr))) - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                    }
                                    C0073cs.C(aAVar);
                                }
                            }
                            break;
                        case 4:
                            c0026az3 = C0026az.l;
                            if (this.a.h == null) {
                                c0026az3.b(aAVar, str, this.bV, ((((this.f193do - ((eZ[7] ^ jr) ^ jr)) + this.dn) + (i12 * ((eZ[16] ^ jr) ^ jr))) - (this.v.length * ((eZ[16] ^ jr) ^ jr))) - ((eZ[8] ^ jr) ^ jr), (eZ[6] ^ jr) ^ jr);
                            } else {
                                int i1119 = this.di - ((eZ[5] ^ jr) ^ jr);
                                int i11110 = this.cJ - (i10 / ((eZ[6] ^ jr) ^ jr));
                                if (bQ.bB == ((eZ[2] ^ jr) ^ jr)) {
                                    i5 = this.bu + ((eZ[17] ^ jr) ^ jr);
                                } else {
                                    i5 = this.bu + ((eZ[18] ^ jr) ^ jr);
                                }
                                int i11111 = i5;
                                int i11112 = this.dm;
                                if (C0073cs.cS) {
                                    i6 = (eZ[1] ^ jr) ^ jr;
                                } else {
                                    i6 = (eZ[19] ^ jr) ^ jr;
                                }
                                int i11113 = i11112 + i6 + i10;
                                aAVar.U((eZ[20] ^ jr) ^ jr);
                                aAVar.c(i1119, i11110 + i11113, i11111, (eZ[6] ^ jr) ^ jr);
                                i7 = (this.a.cu * i11111) / this.a.di;
                                i8 = i7;
                                if (i7 < 0) {
                                    i8 = (eZ[1] ^ jr) ^ jr;
                                }
                                aAVar.U((eZ[21] ^ jr) ^ jr);
                                aAVar.c(i1119, i11110 + i11113, i8, (eZ[6] ^ jr) ^ jr);
                                if (this.a.cu == 0) {
                                    return;
                                }
                                this.a.h.c(aAVar, this.di + ((eZ[22] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)), (eZ[1] ^ jr) ^ jr);
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    if (this.a.bt) {
                                        c0026az2 = C0026az.C;
                                    } else {
                                        c0026az2 = C0026az.o;
                                    }
                                    c0026az2.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ + ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                } else {
                                    if (this.a.bt) {
                                        c0026az = C0026az.C;
                                    } else {
                                        c0026az = C0026az.o;
                                    }
                                    c0026az.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                }
                                if (!C0073cs.cS) {
                                    if (C0022av.bo) {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tHFRžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    } else {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tH<RžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    }
                                }
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    aF.a(aAVar, str, this.di + ((eZ[19] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)) + ((eZ[6] ^ jr) ^ jr), this.bu - ((eZ[23] ^ jr) ^ jr), this.dm, C0026az.y);
                                } else {
                                    strArrA = C0026az.y.a(str, (eZ[24] ^ jr) ^ jr);
                                    while (i9 < strArrA.length) {
                                        C0026az.y.b(aAVar, strArrA[i9], this.di + ((eZ[16] ^ jr) ^ jr), ((this.cJ + ((eZ[16] ^ jr) ^ jr)) + (i9 * ((eZ[16] ^ jr) ^ jr))) - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                    }
                                    C0073cs.C(aAVar);
                                }
                            }
                            break;
                        case 5:
                            c0026az3 = C0026az.L;
                            if (this.a.h == null) {
                                c0026az3.b(aAVar, str, this.bV, ((((this.f193do - ((eZ[7] ^ jr) ^ jr)) + this.dn) + (i12 * ((eZ[16] ^ jr) ^ jr))) - (this.v.length * ((eZ[16] ^ jr) ^ jr))) - ((eZ[8] ^ jr) ^ jr), (eZ[6] ^ jr) ^ jr);
                            } else {
                                int i11114 = this.di - ((eZ[5] ^ jr) ^ jr);
                                int i11115 = this.cJ - (i10 / ((eZ[6] ^ jr) ^ jr));
                                if (bQ.bB == ((eZ[2] ^ jr) ^ jr)) {
                                    i5 = this.bu + ((eZ[17] ^ jr) ^ jr);
                                } else {
                                    i5 = this.bu + ((eZ[18] ^ jr) ^ jr);
                                }
                                int i11116 = i5;
                                int i11117 = this.dm;
                                if (C0073cs.cS) {
                                    i6 = (eZ[1] ^ jr) ^ jr;
                                } else {
                                    i6 = (eZ[19] ^ jr) ^ jr;
                                }
                                int i11118 = i11117 + i6 + i10;
                                aAVar.U((eZ[20] ^ jr) ^ jr);
                                aAVar.c(i11114, i11115 + i11118, i11116, (eZ[6] ^ jr) ^ jr);
                                i7 = (this.a.cu * i11116) / this.a.di;
                                i8 = i7;
                                if (i7 < 0) {
                                    i8 = (eZ[1] ^ jr) ^ jr;
                                }
                                aAVar.U((eZ[21] ^ jr) ^ jr);
                                aAVar.c(i11114, i11115 + i11118, i8, (eZ[6] ^ jr) ^ jr);
                                if (this.a.cu == 0) {
                                    return;
                                }
                                this.a.h.c(aAVar, this.di + ((eZ[22] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)), (eZ[1] ^ jr) ^ jr);
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    if (this.a.bt) {
                                        c0026az2 = C0026az.C;
                                    } else {
                                        c0026az2 = C0026az.o;
                                    }
                                    c0026az2.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ + ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                } else {
                                    if (this.a.bt) {
                                        c0026az = C0026az.C;
                                    } else {
                                        c0026az = C0026az.o;
                                    }
                                    c0026az.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                }
                                if (!C0073cs.cS) {
                                    if (C0022av.bo) {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tHFRžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    } else {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tH<RžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    }
                                }
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    aF.a(aAVar, str, this.di + ((eZ[19] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)) + ((eZ[6] ^ jr) ^ jr), this.bu - ((eZ[23] ^ jr) ^ jr), this.dm, C0026az.y);
                                } else {
                                    strArrA = C0026az.y.a(str, (eZ[24] ^ jr) ^ jr);
                                    while (i9 < strArrA.length) {
                                        C0026az.y.b(aAVar, strArrA[i9], this.di + ((eZ[16] ^ jr) ^ jr), ((this.cJ + ((eZ[16] ^ jr) ^ jr)) + (i9 * ((eZ[16] ^ jr) ^ jr))) - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                    }
                                    C0073cs.C(aAVar);
                                }
                            }
                            break;
                        case 6:
                        default:
                            if (this.a.h == null) {
                                c0026az3.b(aAVar, str, this.bV, ((((this.f193do - ((eZ[7] ^ jr) ^ jr)) + this.dn) + (i12 * ((eZ[16] ^ jr) ^ jr))) - (this.v.length * ((eZ[16] ^ jr) ^ jr))) - ((eZ[8] ^ jr) ^ jr), (eZ[6] ^ jr) ^ jr);
                            } else {
                                int i11119 = this.di - ((eZ[5] ^ jr) ^ jr);
                                int i111110 = this.cJ - (i10 / ((eZ[6] ^ jr) ^ jr));
                                if (bQ.bB == ((eZ[2] ^ jr) ^ jr)) {
                                    i5 = this.bu + ((eZ[17] ^ jr) ^ jr);
                                } else {
                                    i5 = this.bu + ((eZ[18] ^ jr) ^ jr);
                                }
                                int i111111 = i5;
                                int i111112 = this.dm;
                                if (C0073cs.cS) {
                                    i6 = (eZ[1] ^ jr) ^ jr;
                                } else {
                                    i6 = (eZ[19] ^ jr) ^ jr;
                                }
                                int i111113 = i111112 + i6 + i10;
                                aAVar.U((eZ[20] ^ jr) ^ jr);
                                aAVar.c(i11119, i111110 + i111113, i111111, (eZ[6] ^ jr) ^ jr);
                                i7 = (this.a.cu * i111111) / this.a.di;
                                i8 = i7;
                                if (i7 < 0) {
                                    i8 = (eZ[1] ^ jr) ^ jr;
                                }
                                aAVar.U((eZ[21] ^ jr) ^ jr);
                                aAVar.c(i11119, i111110 + i111113, i8, (eZ[6] ^ jr) ^ jr);
                                if (this.a.cu == 0) {
                                    return;
                                }
                                this.a.h.c(aAVar, this.di + ((eZ[22] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)), (eZ[1] ^ jr) ^ jr);
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    if (this.a.bt) {
                                        c0026az2 = C0026az.C;
                                    } else {
                                        c0026az2 = C0026az.o;
                                    }
                                    c0026az2.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ + ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                } else {
                                    if (this.a.bt) {
                                        c0026az = C0026az.C;
                                    } else {
                                        c0026az = C0026az.o;
                                    }
                                    c0026az.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                }
                                if (!C0073cs.cS) {
                                    if (C0022av.bo) {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tHFRžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    } else {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tH<RžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    }
                                }
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    aF.a(aAVar, str, this.di + ((eZ[19] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)) + ((eZ[6] ^ jr) ^ jr), this.bu - ((eZ[23] ^ jr) ^ jr), this.dm, C0026az.y);
                                } else {
                                    strArrA = C0026az.y.a(str, (eZ[24] ^ jr) ^ jr);
                                    while (i9 < strArrA.length) {
                                        C0026az.y.b(aAVar, strArrA[i9], this.di + ((eZ[16] ^ jr) ^ jr), ((this.cJ + ((eZ[16] ^ jr) ^ jr)) + (i9 * ((eZ[16] ^ jr) ^ jr))) - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                    }
                                    C0073cs.C(aAVar);
                                }
                            }
                            break;
                        case 7:
                            c0026az3 = C0026az.B;
                            if (this.a.h == null) {
                                c0026az3.b(aAVar, str, this.bV, ((((this.f193do - ((eZ[7] ^ jr) ^ jr)) + this.dn) + (i12 * ((eZ[16] ^ jr) ^ jr))) - (this.v.length * ((eZ[16] ^ jr) ^ jr))) - ((eZ[8] ^ jr) ^ jr), (eZ[6] ^ jr) ^ jr);
                            } else {
                                int i111114 = this.di - ((eZ[5] ^ jr) ^ jr);
                                int i111115 = this.cJ - (i10 / ((eZ[6] ^ jr) ^ jr));
                                if (bQ.bB == ((eZ[2] ^ jr) ^ jr)) {
                                    i5 = this.bu + ((eZ[17] ^ jr) ^ jr);
                                } else {
                                    i5 = this.bu + ((eZ[18] ^ jr) ^ jr);
                                }
                                int i111116 = i5;
                                int i111117 = this.dm;
                                if (C0073cs.cS) {
                                    i6 = (eZ[1] ^ jr) ^ jr;
                                } else {
                                    i6 = (eZ[19] ^ jr) ^ jr;
                                }
                                int i111118 = i111117 + i6 + i10;
                                aAVar.U((eZ[20] ^ jr) ^ jr);
                                aAVar.c(i111114, i111115 + i111118, i111116, (eZ[6] ^ jr) ^ jr);
                                i7 = (this.a.cu * i111116) / this.a.di;
                                i8 = i7;
                                if (i7 < 0) {
                                    i8 = (eZ[1] ^ jr) ^ jr;
                                }
                                aAVar.U((eZ[21] ^ jr) ^ jr);
                                aAVar.c(i111114, i111115 + i111118, i8, (eZ[6] ^ jr) ^ jr);
                                if (this.a.cu == 0) {
                                    return;
                                }
                                this.a.h.c(aAVar, this.di + ((eZ[22] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)), (eZ[1] ^ jr) ^ jr);
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    if (this.a.bt) {
                                        c0026az2 = C0026az.C;
                                    } else {
                                        c0026az2 = C0026az.o;
                                    }
                                    c0026az2.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ + ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                } else {
                                    if (this.a.bt) {
                                        c0026az = C0026az.C;
                                    } else {
                                        c0026az = C0026az.o;
                                    }
                                    c0026az.b(aAVar, this.a.h.f304gu, this.di + ((eZ[16] ^ jr) ^ jr), this.cJ - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                }
                                if (!C0073cs.cS) {
                                    if (C0022av.bo) {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tHFRžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    } else {
                                        C0026az.D.b(aAVar, Y.b("&\u001dị\tH<RžẫU\r\u000f\t\u0011"), this.di + (this.bu / ((eZ[6] ^ jr) ^ jr)) + ((eZ[3] ^ jr) ^ jr), this.cJ + this.dm, (eZ[6] ^ jr) ^ jr);
                                    }
                                }
                                if (aA.bH == ((eZ[2] ^ jr) ^ jr)) {
                                    aF.a(aAVar, str, this.di + ((eZ[19] ^ jr) ^ jr), this.cJ + (this.dm / ((eZ[6] ^ jr) ^ jr)) + ((eZ[6] ^ jr) ^ jr), this.bu - ((eZ[23] ^ jr) ^ jr), this.dm, C0026az.y);
                                } else {
                                    strArrA = C0026az.y.a(str, (eZ[24] ^ jr) ^ jr);
                                    while (i9 < strArrA.length) {
                                        C0026az.y.b(aAVar, strArrA[i9], this.di + ((eZ[16] ^ jr) ^ jr), ((this.cJ + ((eZ[16] ^ jr) ^ jr)) + (i9 * ((eZ[16] ^ jr) ^ jr))) - ((eZ[10] ^ jr) ^ jr), (eZ[1] ^ jr) ^ jr);
                                    }
                                    C0073cs.C(aAVar);
                                }
                            }
                            break;
                    }
                }
            }
            aAVar.g(-i, -i2);
        }
    }

    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
        if (i == ((eZ[31] ^ jr) ^ jr)) {
            C0060cf c0060cfA = C0060cf.a();
            C0075cu.m227a();
            c0060cfA.w(aM.cA);
        }
    }

    public final void hE() {
        this.v = null;
        this.f194s.removeAllElements();
    }
}
