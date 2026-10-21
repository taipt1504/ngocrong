package nro;

import java.io.DataInputStream;
import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.aj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aj.class */
public final class C0010aj extends aB implements InterfaceC0076cv {
    public int[] bb;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f154do;
    public static int[] bc;
    public static int cu;
    public static C0022av a;
    public static int bD;
    public static int[] bd;
    public static int di;
    public static int[][] g;
    public static boolean bj;
    public int dP;
    public int dO;
    public int bV;
    private static int[] be;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static C0010aj f155a;
    public C0063ci o;
    public int dq;
    public static final int dQ;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void cv() {
        cK.bk = (be[0] ^ dQ) ^ dQ;
        C0073cs.f350a.aJ = (be[0] ^ dQ) ^ dQ;
        C0073cs.dg();
        super.cv();
        bD = C0007ag.e((be[0] ^ dQ) ^ dQ, (be[1] ^ dQ) ^ dQ);
        cu = C0007ag.e((be[0] ^ dQ) ^ dQ, (be[1] ^ dQ) ^ dQ);
        cf();
        C0059ce.aU = (be[0] ^ dQ) ^ dQ;
        if (a != null) {
            a.ag = aM.ek;
        }
        if (C0073cs.cS) {
            this.o = new C0063ci(C0012al.m[C0012al.dq], this, (be[2] ^ dQ) ^ dQ, (Object) null);
            this.o.dm = (be[3] ^ dQ) ^ dQ;
            this.o.dn = (be[1] ^ dQ) ^ dQ;
        }
    }

    @Override // nro.aB
    public final void C(aA aAVar) {
        if (C0059ce.aU) {
            return;
        }
        C0073cs.n(aAVar);
        aAVar.g(-C0075cu.iR, -C0075cu.iW);
        if (!C0073cs.aJ) {
            for (int i = (be[0] ^ dQ) ^ dQ; i < C0050bw.a[bD].size(); i++) {
                C0058cd c0058cd = (C0058cd) C0050bw.a[bD].elementAt(i);
                if (c0058cd.i != ((be[34] ^ dQ) ^ dQ) && c0058cd.ak == ((be[3] ^ dQ) ^ dQ)) {
                    c0058cd.Z(aAVar);
                }
            }
        }
        C0023aw.R(aAVar);
        int i2 = (be[25] ^ dQ) ^ dQ;
        if (C0073cs.cl == ((be[15] ^ dQ) ^ dQ)) {
            i2 = (be[35] ^ dQ) ^ dQ;
        }
        int i3 = g[bD][cu];
        int i4 = bc[bD];
        int i5 = bd[bD];
        aAVar.a(C0023aw.p, this.bV, this.f154do + this.dq, (be[1] ^ dQ) ^ dQ);
        C0003ac c0003ac = C0075cu.f371a[i3];
        C0003ac c0003ac2 = C0075cu.f371a[i4];
        C0003ac c0003ac3 = C0075cu.f371a[i5];
        C0020at.b(aAVar, c0003ac.a[C0059ce.f243b[this.dP][(be[0] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].q, this.bV + C0059ce.f243b[this.dP][(be[0] ^ dQ) ^ dQ][(be[3] ^ dQ) ^ dQ] + c0003ac.a[C0059ce.f243b[this.dP][(be[0] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].M, (this.f154do - C0059ce.f243b[this.dP][(be[0] ^ dQ) ^ dQ][(be[5] ^ dQ) ^ dQ]) + c0003ac.a[C0059ce.f243b[this.dP][(be[0] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].ag + this.dq, (be[0] ^ dQ) ^ dQ, (be[0] ^ dQ) ^ dQ);
        C0020at.b(aAVar, c0003ac2.a[C0059ce.f243b[this.dP][(be[3] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].q, this.bV + C0059ce.f243b[this.dP][(be[3] ^ dQ) ^ dQ][(be[3] ^ dQ) ^ dQ] + c0003ac2.a[C0059ce.f243b[this.dP][(be[3] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].M, (this.f154do - C0059ce.f243b[this.dP][(be[3] ^ dQ) ^ dQ][(be[5] ^ dQ) ^ dQ]) + c0003ac2.a[C0059ce.f243b[this.dP][(be[3] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].ag + this.dq, (be[0] ^ dQ) ^ dQ, (be[0] ^ dQ) ^ dQ);
        C0020at.b(aAVar, c0003ac3.a[C0059ce.f243b[this.dP][(be[5] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].q, this.bV + C0059ce.f243b[this.dP][(be[5] ^ dQ) ^ dQ][(be[3] ^ dQ) ^ dQ] + c0003ac3.a[C0059ce.f243b[this.dP][(be[5] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].M, (this.f154do - C0059ce.f243b[this.dP][(be[5] ^ dQ) ^ dQ][(be[5] ^ dQ) ^ dQ]) + c0003ac3.a[C0059ce.f243b[this.dP][(be[5] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].ag + this.dq, (be[0] ^ dQ) ^ dQ, (be[0] ^ dQ) ^ dQ);
        if (!C0073cs.aJ) {
            for (int i6 = (be[0] ^ dQ) ^ dQ; i6 < C0050bw.a[bD].size(); i6++) {
                C0058cd c0058cd2 = (C0058cd) C0050bw.a[bD].elementAt(i6);
                if (c0058cd2.i != ((be[34] ^ dQ) ^ dQ) && c0058cd2.ak == ((be[1] ^ dQ) ^ dQ)) {
                    c0058cd2.Z(aAVar);
                }
            }
        }
        aAVar.g(-aAVar.l(), -aAVar.p());
        if (C0073cs.cl < ((be[14] ^ dQ) ^ dQ)) {
            C0001aa.b(C0075cu.iQ, C0075cu.f398bL, C0075cu.cz, C0075cu.cO, aAVar);
            C0020at.b(aAVar, c0003ac.a[C0059ce.f243b[(be[0] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].q, (C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) + C0059ce.f243b[(be[0] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ][(be[3] ^ dQ) ^ dQ] + c0003ac.a[C0059ce.f243b[(be[0] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].M, (((C0075cu.f398bL + ((be[25] ^ dQ) ^ dQ)) + (i2 * ((be[1] ^ dQ) ^ dQ))) - C0059ce.f243b[(be[0] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ][(be[5] ^ dQ) ^ dQ]) + c0003ac.a[C0059ce.f243b[(be[0] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].ag + this.dq, (be[0] ^ dQ) ^ dQ, (be[0] ^ dQ) ^ dQ);
            C0020at.b(aAVar, c0003ac2.a[C0059ce.f243b[(be[0] ^ dQ) ^ dQ][(be[3] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].q, (C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) + C0059ce.f243b[(be[0] ^ dQ) ^ dQ][(be[3] ^ dQ) ^ dQ][(be[3] ^ dQ) ^ dQ] + c0003ac2.a[C0059ce.f243b[(be[0] ^ dQ) ^ dQ][(be[3] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].M, (((C0075cu.f398bL + ((be[25] ^ dQ) ^ dQ)) + (i2 * ((be[1] ^ dQ) ^ dQ))) - C0059ce.f243b[(be[0] ^ dQ) ^ dQ][(be[3] ^ dQ) ^ dQ][(be[5] ^ dQ) ^ dQ]) + c0003ac2.a[C0059ce.f243b[(be[0] ^ dQ) ^ dQ][(be[3] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].ag + this.dq, (be[0] ^ dQ) ^ dQ, (be[0] ^ dQ) ^ dQ);
            C0020at.b(aAVar, c0003ac3.a[C0059ce.f243b[(be[0] ^ dQ) ^ dQ][(be[5] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].q, (C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) + C0059ce.f243b[(be[0] ^ dQ) ^ dQ][(be[5] ^ dQ) ^ dQ][(be[3] ^ dQ) ^ dQ] + c0003ac3.a[C0059ce.f243b[(be[0] ^ dQ) ^ dQ][(be[5] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].M, (((C0075cu.f398bL + ((be[25] ^ dQ) ^ dQ)) + (i2 * ((be[1] ^ dQ) ^ dQ))) - C0059ce.f243b[(be[0] ^ dQ) ^ dQ][(be[5] ^ dQ) ^ dQ][(be[5] ^ dQ) ^ dQ]) + c0003ac3.a[C0059ce.f243b[(be[0] ^ dQ) ^ dQ][(be[5] ^ dQ) ^ dQ][(be[0] ^ dQ) ^ dQ]].ag + this.dq, (be[0] ^ dQ) ^ dQ, (be[0] ^ dQ) ^ dQ);
            for (int i7 = (be[0] ^ dQ) ^ dQ; i7 < aM.x.length; i7++) {
                if (di == i7) {
                    aAVar.b(C0075cu.aj, (be[0] ^ dQ) ^ dQ, (be[0] ^ dQ) ^ dQ, (be[36] ^ dQ) ^ dQ, (be[37] ^ dQ) ^ dQ, (be[5] ^ dQ) ^ dQ, C0075cu.iQ + ((be[17] ^ dQ) ^ dQ) + (C0073cs.ih % ((be[38] ^ dQ) ^ dQ) > ((be[1] ^ dQ) ^ dQ) ? (be[3] ^ dQ) ^ dQ : (be[0] ^ dQ) ^ dQ), C0075cu.f398bL + ((be[22] ^ dQ) ^ dQ) + (i7 * i2), C0033bf.cu);
                    aAVar.b(C0075cu.aj, (be[0] ^ dQ) ^ dQ, (be[0] ^ dQ) ^ dQ, (be[36] ^ dQ) ^ dQ, (be[37] ^ dQ) ^ dQ, (be[0] ^ dQ) ^ dQ, ((C0075cu.iQ + C0075cu.cz) - ((be[17] ^ dQ) ^ dQ)) - (C0073cs.ih % ((be[38] ^ dQ) ^ dQ) > ((be[1] ^ dQ) ^ dQ) ? (be[3] ^ dQ) ^ dQ : (be[0] ^ dQ) ^ dQ), C0075cu.f398bL + ((be[22] ^ dQ) ^ dQ) + (i7 * i2), C0033bf.cu);
                }
                C0026az.a.b(aAVar, aM.x[i7], C0075cu.iQ + ((be[35] ^ dQ) ^ dQ), C0075cu.f398bL + ((be[25] ^ dQ) ^ dQ) + (i7 * i2), (be[0] ^ dQ) ^ dQ);
            }
            C0026az.a.b(aAVar, aM.z[bD], C0075cu.iQ + ((be[39] ^ dQ) ^ dQ), C0075cu.f398bL + ((be[25] ^ dQ) ^ dQ) + (i2 * ((be[3] ^ dQ) ^ dQ)), (be[0] ^ dQ) ^ dQ);
            C0026az.a.b(aAVar, aM.m[bD][cu], C0075cu.iQ + ((be[40] ^ dQ) ^ dQ), C0075cu.f398bL + ((be[25] ^ dQ) ^ dQ) + (i2 * ((be[5] ^ dQ) ^ dQ)), (be[0] ^ dQ) ^ dQ);
        } else {
            int i8 = (be[28] ^ dQ) ^ dQ;
            int i9 = (be[19] ^ dQ) ^ dQ;
            if (C0073cs.cl > C0073cs.dj) {
                i8 = (be[16] ^ dQ) ^ dQ;
                i9 = (be[9] ^ dQ) ^ dQ;
            }
            for (int i10 = (be[0] ^ dQ) ^ dQ; i10 < ((be[1] ^ dQ) ^ dQ); i10++) {
                if (i10 != bD) {
                    aAVar.a(C0075cu.aU, ((C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) - ((be[32] ^ dQ) ^ dQ)) + (i10 * ((be[32] ^ dQ) ^ dQ)), i8, (be[1] ^ dQ) ^ dQ);
                } else {
                    if (di == ((be[3] ^ dQ) ^ dQ)) {
                        aAVar.b(C0075cu.aj, (be[0] ^ dQ) ^ dQ, (be[0] ^ dQ) ^ dQ, (be[36] ^ dQ) ^ dQ, (be[37] ^ dQ) ^ dQ, (be[4] ^ dQ) ^ dQ, ((C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) - ((be[32] ^ dQ) ^ dQ)) + (i10 * ((be[32] ^ dQ) ^ dQ)), (i8 - ((be[35] ^ dQ) ^ dQ)) + (C0073cs.ih % ((be[38] ^ dQ) ^ dQ) > ((be[1] ^ dQ) ^ dQ) ? (be[3] ^ dQ) ^ dQ : (be[0] ^ dQ) ^ dQ), C0033bf.cu);
                    }
                    aAVar.a(C0075cu.aw, ((C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) - ((be[32] ^ dQ) ^ dQ)) + (i10 * ((be[32] ^ dQ) ^ dQ)), i8, (be[1] ^ dQ) ^ dQ);
                }
                C0026az.a.b(aAVar, aM.z[i10], ((C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) - ((be[32] ^ dQ) ^ dQ)) + (i10 * ((be[32] ^ dQ) ^ dQ)), i8 - ((be[26] ^ dQ) ^ dQ), (be[5] ^ dQ) ^ dQ);
            }
            for (int i11 = (be[0] ^ dQ) ^ dQ; i11 < ((be[1] ^ dQ) ^ dQ); i11++) {
                if (i11 != cu) {
                    aAVar.a(C0075cu.aU, ((C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) - ((be[32] ^ dQ) ^ dQ)) + (i11 * ((be[32] ^ dQ) ^ dQ)), i8 + i9, (be[1] ^ dQ) ^ dQ);
                } else {
                    if (di == ((be[5] ^ dQ) ^ dQ)) {
                        aAVar.b(C0075cu.aj, (be[0] ^ dQ) ^ dQ, (be[0] ^ dQ) ^ dQ, (be[36] ^ dQ) ^ dQ, (be[37] ^ dQ) ^ dQ, (be[4] ^ dQ) ^ dQ, ((C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) - ((be[32] ^ dQ) ^ dQ)) + (i11 * ((be[32] ^ dQ) ^ dQ)), ((i8 + i9) - ((be[35] ^ dQ) ^ dQ)) + (C0073cs.ih % ((be[38] ^ dQ) ^ dQ) > ((be[1] ^ dQ) ^ dQ) ? (be[3] ^ dQ) ^ dQ : (be[0] ^ dQ) ^ dQ), C0033bf.cu);
                    }
                    aAVar.a(C0075cu.aw, ((C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) - ((be[32] ^ dQ) ^ dQ)) + (i11 * ((be[32] ^ dQ) ^ dQ)), i8 + i9, (be[1] ^ dQ) ^ dQ);
                }
                C0026az.a.b(aAVar, aM.m[bD][i11], ((C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) - ((be[32] ^ dQ) ^ dQ)) + (i11 * ((be[32] ^ dQ) ^ dQ)), (i8 + i9) - ((be[26] ^ dQ) ^ dQ), (be[5] ^ dQ) ^ dQ);
            }
            if (di == 0) {
                aAVar.b(C0075cu.aj, (be[0] ^ dQ) ^ dQ, (be[0] ^ dQ) ^ dQ, (be[36] ^ dQ) ^ dQ, (be[37] ^ dQ) ^ dQ, (be[4] ^ dQ) ^ dQ, C0073cs.cl / ((be[5] ^ dQ) ^ dQ), ((be[35] ^ dQ) ^ dQ) + (C0073cs.ih % ((be[38] ^ dQ) ^ dQ) > ((be[1] ^ dQ) ^ dQ) ? (be[3] ^ dQ) ^ dQ : (be[0] ^ dQ) ^ dQ), C0033bf.cu);
            }
        }
        a.P(aAVar);
        aAVar.e((be[0] ^ dQ) ^ dQ, (be[0] ^ dQ) ^ dQ, C0073cs.cl, C0073cs.dj);
        if (this.o != null) {
            this.o.ae(aAVar);
        }
        super.C(aAVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void bZ() {
        this.dO += (be[3] ^ dQ) ^ dQ;
        if (this.dO > ((be[25] ^ dQ) ^ dQ)) {
            this.dO = (be[0] ^ dQ) ^ dQ;
        }
        if (this.dO % ((be[18] ^ dQ) ^ dQ) < ((be[26] ^ dQ) ^ dQ)) {
            this.dP = (be[0] ^ dQ) ^ dQ;
        } else {
            this.dP = (be[3] ^ dQ) ^ dQ;
        }
        a.eh();
        if (this.o != null && this.o.E()) {
            this.o.gW();
        }
        if (di != 0) {
            a.bs = (be[0] ^ dQ) ^ dQ;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
        switch (i) {
            case 8000:
                if (a.c().equals("")) {
                    C0073cs.l(aM.cl);
                } else if (a.c().length() < ((be[26] ^ dQ) ^ dQ)) {
                    C0073cs.l(aM.aD);
                } else if (a.c().length() <= ((be[18] ^ dQ) ^ dQ)) {
                    cB.Z();
                    C0014an.a().a(a.c(), bD, g[bD][cu]);
                } else {
                    C0073cs.l(aM.ct);
                }
                break;
            case 8001:
                if (!C0073cs.f343a.bd) {
                    C0015ao.a().dZ();
                    C0073cs.f347a.cv();
                } else {
                    C0073cs.a(aM.dm, new C0063ci(aM.fU, this, (be[41] ^ dQ) ^ dQ, (Object) null), new C0063ci(aM.cT, this, (be[42] ^ dQ) ^ dQ, (Object) null));
                }
                break;
            case 10018:
                C0012al.a((be[34] ^ dQ) ^ dQ, (be[3] ^ dQ) ^ dQ);
                C0013am.bj = (be[0] ^ dQ) ^ dQ;
                C0073cs.f351a.cv();
                break;
            case 10019:
                C0015ao.a().dZ();
                C0073cs.dg();
                C0073cs.f347a.cv();
                break;
            case 10020:
                C0073cs.dg();
                break;
        }
    }

    @Override // nro.aB
    public final void l(int i) {
        a.d(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void dj() {
        if (C0073cs.e[(be[5] ^ dQ) ^ dQ]) {
            int i = di - ((be[3] ^ dQ) ^ dQ);
            di = i;
            if (i < 0) {
                di = aM.x.length - ((be[3] ^ dQ) ^ dQ);
            }
        }
        if (C0073cs.e[(be[6] ^ dQ) ^ dQ]) {
            int i2 = di + ((be[3] ^ dQ) ^ dQ);
            di = i2;
            if (i2 >= aM.x.length) {
                di = (be[0] ^ dQ) ^ dQ;
            }
        }
        if (di == 0) {
            if (!C0073cs.cS) {
                this.w = a.v;
            }
            a.eh();
        }
        if (di == ((be[3] ^ dQ) ^ dQ)) {
            if (C0073cs.e[(be[4] ^ dQ) ^ dQ]) {
                int i3 = bD - ((be[3] ^ dQ) ^ dQ);
                bD = i3;
                if (i3 < 0) {
                    bD = aM.z.length - ((be[3] ^ dQ) ^ dQ);
                }
                cf();
            }
            if (C0073cs.e[(be[27] ^ dQ) ^ dQ]) {
                int i4 = bD + ((be[3] ^ dQ) ^ dQ);
                bD = i4;
                if (i4 > aM.z.length - ((be[3] ^ dQ) ^ dQ)) {
                    bD = (be[0] ^ dQ) ^ dQ;
                }
                cf();
            }
            this.w = null;
        }
        if (di == ((be[5] ^ dQ) ^ dQ)) {
            if (C0073cs.e[(be[4] ^ dQ) ^ dQ]) {
                int i5 = cu - ((be[3] ^ dQ) ^ dQ);
                cu = i5;
                if (i5 < 0) {
                    cu = aM.m[(be[0] ^ dQ) ^ dQ].length - ((be[3] ^ dQ) ^ dQ);
                }
            }
            if (C0073cs.e[(be[27] ^ dQ) ^ dQ]) {
                int i6 = cu + ((be[3] ^ dQ) ^ dQ);
                cu = i6;
                if (i6 > aM.m[(be[0] ^ dQ) ^ dQ].length - ((be[3] ^ dQ) ^ dQ)) {
                    cu = (be[0] ^ dQ) ^ dQ;
                }
            }
            this.w = null;
        }
        if (C0073cs.aC) {
            int i7 = (be[28] ^ dQ) ^ dQ;
            int i8 = (be[19] ^ dQ) ^ dQ;
            if (C0073cs.cl > C0073cs.dj) {
                i7 = (be[16] ^ dQ) ^ dQ;
                i8 = (be[11] ^ dQ) ^ dQ;
            }
            if (C0073cs.c((C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) - ((be[29] ^ dQ) ^ dQ), (be[18] ^ dQ) ^ dQ, (be[30] ^ dQ) ^ dQ, (be[31] ^ dQ) ^ dQ)) {
                di = (be[0] ^ dQ) ^ dQ;
                a.bs = (be[3] ^ dQ) ^ dQ;
            }
            if (C0073cs.c((C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) - ((be[29] ^ dQ) ^ dQ), i7 - ((be[25] ^ dQ) ^ dQ), (be[30] ^ dQ) ^ dQ, i8 + ((be[26] ^ dQ) ^ dQ))) {
                di = (be[3] ^ dQ) ^ dQ;
                int i9 = bD;
                int i10 = (C0073cs.dP - ((C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) - ((be[29] ^ dQ) ^ dQ))) / ((be[32] ^ dQ) ^ dQ);
                bD = i10;
                if (i10 < 0) {
                    bD = (be[0] ^ dQ) ^ dQ;
                }
                if (bD > aM.z.length - ((be[3] ^ dQ) ^ dQ)) {
                    bD = aM.z.length - ((be[3] ^ dQ) ^ dQ);
                }
                if (i9 != bD) {
                    cf();
                }
            }
            if (C0073cs.c((C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) - ((be[29] ^ dQ) ^ dQ), (i7 - ((be[25] ^ dQ) ^ dQ)) + i8 + ((be[26] ^ dQ) ^ dQ), (be[30] ^ dQ) ^ dQ, (be[33] ^ dQ) ^ dQ)) {
                di = (be[5] ^ dQ) ^ dQ;
                int i11 = cu;
                int i12 = (C0073cs.dP - ((C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) - ((be[29] ^ dQ) ^ dQ))) / ((be[32] ^ dQ) ^ dQ);
                cu = i12;
                if (i12 < 0) {
                    cu = (be[0] ^ dQ) ^ dQ;
                }
                if (cu > aM.m[(be[0] ^ dQ) ^ dQ].length - ((be[3] ^ dQ) ^ dQ)) {
                    cu = aM.m[(be[0] ^ dQ) ^ dQ].length - ((be[3] ^ dQ) ^ dQ);
                }
                if (i11 != di) {
                    cf();
                }
            }
        }
        super.dj();
        C0073cs.cu();
        C0073cs.cE();
    }

    public static void a(byte[] bArr) {
        for (int i = (be[0] ^ dQ) ^ dQ; i < bArr.length; i++) {
            DataInputStream dataInputStream = new DataInputStream(aD.b(new StringBuffer().append(Y.b("G\u0018\u0017\n\t\u0015]")).append((int) bArr[i]).toString()));
            C0050bw.cO[i] = (char) dataInputStream.read();
            C0050bw.bH[i] = (char) dataInputStream.read();
            C0050bw.m[i] = new int[dataInputStream.available()];
            for (int i2 = (be[0] ^ dQ) ^ dQ; i2 < C0050bw.cO[i] * C0050bw.bH[i]; i2++) {
                C0050bw.m[i][i2] = dataInputStream.read();
            }
            C0050bw.n[i] = new int[C0050bw.m[i].length];
        }
    }

    public void cf() {
        C0023aw.aX = new int[C0050bw.m[bD].length];
        for (int i = (be[0] ^ dQ) ^ dQ; i < C0050bw.m[bD].length; i++) {
            C0023aw.aX[i] = C0050bw.m[bD][i];
        }
        C0023aw.bs = C0050bw.n[bD];
        C0023aw.er = C0050bw.cN[bD];
        C0023aw.eq = C0050bw.bC[bD];
        C0023aw.bD = C0050bw.bC[bD];
        C0023aw.bC = C0050bw.cO[bD];
        C0023aw.bH = C0050bw.bH[bD];
        C0023aw.bD = this.bb[bD] + ((be[3] ^ dQ) ^ dQ);
        C0023aw.dg();
        C0073cs.l(this.bb[bD]);
        C0075cu.l(this.bV, this.f154do);
    }

    public static C0010aj a() {
        if (f155a == null) {
            f155a = new C0010aj();
        }
        return f155a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    static {
        dt();
        bj = be[0];
        int[][] iArr = new int[be[1]][];
        int i = be[0];
        int[] iArr2 = new int[be[1]];
        iArr2[be[0]] = be[43];
        iArr2[be[3]] = be[25];
        iArr2[be[5]] = be[44];
        iArr[i] = iArr2;
        int i2 = be[3];
        int[] iArr3 = new int[be[1]];
        iArr3[be[0]] = be[45];
        iArr3[be[3]] = be[46];
        iArr3[be[5]] = be[47];
        iArr[i2] = iArr3;
        int i3 = be[5];
        int[] iArr4 = new int[be[1]];
        iArr4[be[0]] = be[27];
        iArr4[be[3]] = be[48];
        iArr4[be[5]] = be[49];
        iArr[i3] = iArr4;
        g = iArr;
        int[] iArr5 = new int[be[1]];
        iArr5[be[0]] = be[5];
        iArr5[be[3]] = be[36];
        iArr5[be[5]] = be[6];
        bc = iArr5;
        int[] iArr6 = new int[be[1]];
        iArr6[be[0]] = be[3];
        iArr6[be[3]] = be[21];
        iArr6[be[5]] = be[38];
        bd = iArr6;
        dQ = be[50];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0010aj() {
        int[] iArr = new int[(be[1] ^ dQ) ^ dQ];
        iArr[(be[0] ^ dQ) ^ dQ] = (be[0] ^ dQ) ^ dQ;
        iArr[(be[3] ^ dQ) ^ dQ] = (be[4] ^ dQ) ^ dQ;
        iArr[(be[5] ^ dQ) ^ dQ] = (be[6] ^ dQ) ^ dQ;
        this.bb = iArr;
        this.bV = (be[7] ^ dQ) ^ dQ;
        this.f154do = (be[8] ^ dQ) ^ dQ;
        this.dq = (be[9] ^ dQ) ^ dQ;
        if (C0073cs.f343a == null) {
            C0073cs.f343a = new cK();
        }
        try {
            if (!C0073cs.aJ) {
                byte[] bArr = new byte[(be[1] ^ dQ) ^ dQ];
                bArr[(be[0] ^ dQ) ^ dQ] = ((be[10] ^ dQ) ^ dQ) == true ? 1 : 0;
                bArr[(be[3] ^ dQ) ^ dQ] = ((be[11] ^ dQ) ^ dQ) == true ? 1 : 0;
                bArr[(be[5] ^ dQ) ^ dQ] = ((be[12] ^ dQ) ^ dQ) == true ? 1 : 0;
                if (!C0073cs.aJ) {
                    try {
                        for (int i = (be[0] ^ dQ) ^ dQ; i < bArr.length; i++) {
                            DataInputStream dataInputStream = new DataInputStream(aD.b(new StringBuffer().append(Y.b("G\u0018\u0017\n\t\u0015]\u0002\t\u0005:\u0006\n\t\u0017")).append(bArr[i] == true ? 1 : 0).toString()));
                            short s = dataInputStream.readShort();
                            C0050bw.a[i] = new cT(Y.b("%\u0014\u001e3\r\b\u0002\u0003\t\u0001\u000bI\u001e&\u0007\u001d\u001a<\u001a\u0002\u0005>\u00132H"));
                            for (int i2 = (be[0] ^ dQ) ^ dQ; i2 < s; i2++) {
                                short s2 = dataInputStream.readShort();
                                short s3 = dataInputStream.readShort();
                                short s4 = dataInputStream.readShort();
                                if (C0023aw.a(s2) != null) {
                                    C0058cd c0058cdA = C0023aw.a(s2);
                                    C0058cd c0058cd = new C0058cd();
                                    c0058cd.bC = s2;
                                    c0058cd.i = c0058cdA.i;
                                    c0058cd.cu = c0058cdA.cu;
                                    c0058cd.di = c0058cdA.di;
                                    c0058cd.bF = s3 * C0023aw.U;
                                    c0058cd.bD = s4 * C0023aw.U;
                                    c0058cd.ak = c0058cdA.ak;
                                    C0050bw.a[i].addElement(c0058cd);
                                    if (!C0058cd.c.containsKey(String.valueOf((int) c0058cd.i))) {
                                        try {
                                            C0058cd.c.put(String.valueOf((int) c0058cd.i), bQ.b(new StringBuffer().append(Y.b("G\u0018\u000f\u0017*\u0004\u0011\u0004/\u0007\u0001\u0012\u0006\u0001]")).append((int) c0058cd.i).append(Y.b("F\u0005\u0000\u0000")).toString()));
                                        } catch (Exception e) {
                                            Image imageC = bQ.c(new StringBuffer().append(Y.b("G\u0018\u000f\u0017*\u0004\u0011\u0004/\u0007\u0001\u0012\u0006\u0001]")).append((int) c0058cd.i).append(Y.b("F\u0005\u0000\u0000")).toString());
                                            Image imageCreateRGBImage = imageC;
                                            if (imageC == null) {
                                                int[] iArr2 = new int[(be[3] ^ dQ) ^ dQ];
                                                iArr2[(be[0] ^ dQ) ^ dQ] = (be[13] ^ dQ) ^ dQ;
                                                imageCreateRGBImage = Image.createRGBImage(iArr2, (be[3] ^ dQ) ^ dQ, (be[3] ^ dQ) ^ dQ, (be[3] ^ dQ) ^ dQ);
                                                C0014an.a().c(c0058cd.i);
                                            }
                                            C0058cd.c.put(String.valueOf((int) c0058cd.i), imageCreateRGBImage);
                                        }
                                        C0058cd.J.addElement(String.valueOf((int) c0058cd.i));
                                    }
                                    if (!C0058cd.c(String.valueOf((int) c0058cd.i))) {
                                        C0058cd.K.addElement(String.valueOf((int) c0058cd.i));
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
            byte[] bArr2 = new byte[(be[1] ^ dQ) ^ dQ];
            bArr2[(be[0] ^ dQ) ^ dQ] = ((be[10] ^ dQ) ^ dQ) == true ? 1 : 0;
            bArr2[(be[3] ^ dQ) ^ dQ] = ((be[11] ^ dQ) ^ dQ) == true ? 1 : 0;
            bArr2[(be[5] ^ dQ) ^ dQ] = ((be[12] ^ dQ) ^ dQ) == true ? 1 : 0;
            a(bArr2);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        if (C0073cs.cl <= ((be[14] ^ dQ) ^ dQ)) {
            C0075cu.k((be[15] ^ dQ) ^ dQ, (be[16] ^ dQ) ^ dQ);
            C0075cu.iQ = (C0073cs.cl - ((be[15] ^ dQ) ^ dQ)) / ((be[5] ^ dQ) ^ dQ);
            C0075cu.f398bL = (be[17] ^ dQ) ^ dQ;
            this.f154do += (be[18] ^ dQ) ^ dQ;
            this.dq -= (be[18] ^ dQ) ^ dQ;
        }
        bD = (be[3] ^ dQ) ^ dQ;
        C0022av c0022av = new C0022av();
        a = c0022av;
        c0022av.bB = C0073cs.f343a.i.bB;
        if (C0073cs.cl < ((be[14] ^ dQ) ^ dQ)) {
            a.bB = (be[19] ^ dQ) ^ dQ;
        }
        a.bF = (be[20] ^ dQ) ^ dQ;
        if (C0073cs.cl < ((be[14] ^ dQ) ^ dQ)) {
            a.bC = C0075cu.iQ + ((be[9] ^ dQ) ^ dQ);
            a.bH = C0075cu.f398bL + ((be[21] ^ dQ) ^ dQ);
        } else {
            a.bC = (C0073cs.cl / ((be[5] ^ dQ) ^ dQ)) - (a.bB / ((be[5] ^ dQ) ^ dQ));
            a.bH = (be[22] ^ dQ) ^ dQ;
        }
        if (!C0073cs.cS) {
            a.bs = (be[3] ^ dQ) ^ dQ;
        }
        a.T((be[0] ^ dQ) ^ dQ);
        a.ag = aM.ek;
        if (a.c().equals(Y.b("("))) {
            a.t(C0073cs.f343a.i.c().substring((be[0] ^ dQ) ^ dQ, C0073cs.f343a.i.c().indexOf(Y.b("("))));
        }
        bD = (be[3] ^ dQ) ^ dQ;
        cu = (be[0] ^ dQ) ^ dQ;
        this.y = new C0063ci(aM.aN, this, (be[23] ^ dQ) ^ dQ, (Object) null);
        this.x = new C0063ci(aM.gs, this, (be[24] ^ dQ) ^ dQ, (Object) null);
        if (C0073cs.cS) {
            return;
        }
        this.w = a.v;
    }

    private static void dt() {
        be = new int[51];
        be[0] = (18 ^ 52) & ((63 ^ 25) ^ (-1));
        be[1] = "   ".length();
        be[2] = (-2077) & 12094;
        be[3] = " ".length();
        be[4] = (152 ^ 165) ^ (99 ^ 90);
        be[5] = "  ".length();
        be[6] = 102 ^ 110;
        be[7] = (((84 ^ 46) + (((0 + 71) - (-38)) + 20)) - (((35 + 92) - 30) + 151)) + ((36 + 58) - 80) + 151;
        be[8] = (-((-4449) & 30177)) & (-6177) & 32254;
        be[9] = (163 ^ 165) ^ (41 ^ 2);
        be[10] = (181 ^ 189) ^ (188 ^ 147);
        be[11] = (((98 + 62) - (-3)) + 11) ^ (((29 + 52) - 8) + 61);
        be[12] = (28 ^ 33) ^ (149 ^ 129);
        be[13] = -((-31165) & 2013297084);
        be[14] = ((0 + 169) - 9) + 40;
        be[15] = (((59 ^ 109) + (254 ^ 196)) - (166 ^ 197)) + (235 ^ 184);
        be[16] = 254 ^ 154;
        be[17] = (((100 + 170) - 101) + 12) ^ (((36 + 172) - 83) + 66);
        be[18] = 102 ^ 105;
        be[19] = "   ".length() ^ (249 ^ 198);
        be[20] = (15 ^ 0) ^ (130 ^ 151);
        be[21] = (35 ^ 60) ^ (39 ^ 52);
        be[22] = 70 ^ 101;
        be[23] = (-16421) & 24420;
        be[24] = (-24717) & 32717;
        be[25] = (((53 + 116) - 147) + 109) ^ (((4 + 7) - 3) + 149);
        be[26] = (102 ^ 95) ^ (25 ^ 37);
        be[27] = 64 ^ 70;
        be[28] = 100 ^ 10;
        be[29] = (((123 + 187) - 196) + 91) ^ (((158 + 85) - 65) + 6);
        be[30] = (((((182 + 61) - 153) + 136) + (((77 + 78) - (-13)) + 31)) - ((-25163) & 25563)) + ((195 + 9) - 143) + 149;
        be[31] = 147 ^ 195;
        be[32] = (151 ^ 134) ^ (196 ^ 155);
        be[33] = (90 ^ 43) ^ (186 ^ 138);
        be[34] = -" ".length();
        be[35] = (248 ^ 128) ^ (107 ^ 7);
        be[36] = 139 ^ 134;
        be[37] = (((109 + 9) - 50) + 75) ^ (((148 + 68) - 111) + 54);
        be[38] = 136 ^ 143;
        be[39] = 234 ^ 172;
        be[40] = 110 ^ 89;
        be[41] = (-20693) & 30711;
        be[42] = (-2243) & 12262;
        be[43] = 68 ^ 4;
        be[44] = (((10 + 166) - 139) + 185) ^ (((16 + 95) - (-45)) + 37);
        be[45] = (73 ^ 62) ^ (187 ^ 197);
        be[46] = (113 ^ 10) ^ (96 ^ 6);
        be[47] = (((158 + 99) - 160) + 64) ^ (((8 + 113) - 104) + 112);
        be[48] = 121 ^ 98;
        be[49] = 177 ^ 173;
        be[50] = (-((-24145) & 24410)) & (-22099) & 574947291;
    }
}
