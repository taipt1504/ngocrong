package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cF.class */
public final class cF implements InterfaceC0078cx {
    public int dI;
    public static Image p;
    public static Image m;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f198do;
    public int jx;
    public int dJ;
    public static Image ba;
    public int dP;
    public cI a;
    public int dq;
    public static final int jy;
    public int bV;
    public int bu;
    public int cJ;
    public int bH;
    public int[] bI;

    /* JADX INFO: renamed from: ba, reason: collision with other field name */
    public int[] f199ba;
    public byte ah;
    public int dm;
    public int di;
    public static Image r;
    private static int[] fe;
    public int bC;
    public int[] ff;
    public int[] fg;
    public int dO;
    public int jz;
    public int dN;

    static {
        hL();
        ba = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0014\u0003\t\u0007\u000bI\u0018\u000b\u0015"));
        p = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u001b\u001b\r\u0018\u000f\u0012\u001a\u0004CA\u0018\u001b\t"));
        r = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u001b\u001b\r\u0018\u000f\u0012\u001a\u0004@A\u0018\u001b\t"));
        m = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u001b\u001b\r\u0018\u000f\u0012\u001a\u0004AA\u0018\u001b\t"));
        jy = fe[26];
    }

    @Override // nro.InterfaceC0078cx
    public final int s() {
        return (fe[15] ^ jy) ^ jy;
    }

    @Override // nro.InterfaceC0078cx
    /* JADX INFO: renamed from: u */
    public final int mo200u() {
        return this.bH;
    }

    @Override // nro.InterfaceC0078cx
    public final void cj() {
    }

    private static void hL() {
        fe = new int[27];
        fe[0] = "  ".length();
        fe[1] = 2 ^ 7;
        fe[2] = " ".length();
        fe[3] = (101 ^ 98) ^ (((121 + 114) - 155) + 47);
        fe[4] = (112 ^ 47) & ((19 ^ 76) ^ (-1));
        fe[5] = (-((-24577) & 31749)) & (-515) & 8046;
        fe[6] = 146 ^ 150;
        fe[7] = -(206 ^ 194);
        fe[8] = (17 ^ 62) ^ (156 ^ 191);
        fe[9] = 140 ^ 164;
        fe[10] = (103 ^ 10) ^ (166 ^ 193);
        fe[11] = 229 ^ 151;
        fe[12] = (((91 + 21) - 77) + 114) ^ (((26 + 20) - (-37)) + 56);
        fe[13] = "   ".length();
        fe[14] = (((33 + 107) - 50) + 38) ^ (((47 + 110) - 118) + 122);
        fe[15] = 147 ^ 135;
        fe[16] = (10 ^ 28) ^ (186 ^ 161);
        fe[17] = 133 ^ 157;
        fe[18] = (146 ^ 133) ^ (30 ^ 0);
        fe[19] = 9 ^ 15;
        fe[20] = 14 ^ 31;
        fe[21] = 48 ^ 38;
        fe[22] = (-23194) & 24217;
        fe[23] = (123 ^ 54) ^ (105 ^ 126);
        fe[24] = (((((46 + 57) - 101) + 133) + (52 ^ 109)) - (126 ^ 0)) + (146 ^ 192);
        fe[25] = (-26674) & 26943;
        fe[26] = (-27) & 574924954;
    }

    public cF(short s, short s2, int i, int i2, int i3, int i4) {
        this.jz = s;
        this.a = C0051bx.a(s2);
        this.bC = i3;
        this.bH = i2;
        this.di = i3;
        this.cJ = i4;
        this.bu = (i3 - i) >> ((fe[0] ^ jy) ^ jy);
        this.dm = (fe[1] ^ jy) ^ jy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean j() {
        return this.a.aJ == ((fe[21] ^ jy) ^ jy) ? (fe[2] ^ jy) ^ jy : (fe[4] ^ jy) ^ jy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.InterfaceC0078cx
    public final boolean p() {
        return (fe[4] ^ jy) ^ jy;
    }

    public cF(int i, short s, short s2, int i2, int i3, short s3) {
        this.jz = s;
        this.a = C0051bx.a(s2);
        this.di = i2;
        this.bC = i2;
        this.cJ = i3;
        this.bH = i3;
        this.ah = ((fe[2] ^ jy) ^ jy) == true ? (byte) 1 : (byte) 0;
        this.jx = i;
        if (j()) {
            this.bV = s3;
            this.f198do = this.bC;
            this.dq = this.bH;
            this.dJ = (fe[3] ^ jy) ^ jy;
            this.dO = (fe[4] ^ jy) ^ jy;
            if (C0073cs.aJ) {
                return;
            }
            this.dP = ((fe[5] ^ jy) ^ jy) / this.dJ;
            this.fg = new int[this.dJ];
            this.bI = new int[this.dJ];
            this.f199ba = new int[this.dJ];
            this.ff = new int[this.dJ];
            bZ();
        }
    }

    public void bZ() {
        if (C0073cs.aJ) {
            return;
        }
        for (int i = (fe[4] ^ jy) ^ jy; i < this.bI.length; i++) {
            this.bI[i] = C0007ag.j((this.bV * C0007ag.e(this.dO)) / ((fe[22] ^ jy) ^ jy));
            this.fg[i] = C0007ag.j((this.bV * C0007ag.i(this.dO)) / ((fe[22] ^ jy) ^ jy));
            if (this.dO < ((fe[23] ^ jy) ^ jy)) {
                this.f199ba[i] = this.f198do + this.fg[i];
                this.ff[i] = this.dq - this.bI[i];
            } else if (this.dO >= ((fe[23] ^ jy) ^ jy) && this.dO < ((fe[24] ^ jy) ^ jy)) {
                this.f199ba[i] = this.f198do - this.fg[i];
                this.ff[i] = this.dq - this.bI[i];
            } else if (this.dO < ((fe[24] ^ jy) ^ jy) || this.dO >= ((fe[25] ^ jy) ^ jy)) {
                this.f199ba[i] = this.f198do + this.fg[i];
                this.ff[i] = this.dq + this.bI[i];
            } else {
                this.f199ba[i] = this.f198do - this.fg[i];
                this.ff[i] = this.dq + this.bI[i];
            }
            this.dO += this.dP;
        }
    }

    public final void aj(aA aAVar) {
        if (!j()) {
            if (j()) {
                return;
            }
            if (C0073cs.ih % ((fe[6] ^ jy) ^ jy) == 0) {
                aAVar.a(ba, this.bC, this.bH + this.ah + ((fe[16] ^ jy) ^ jy), (fe[14] ^ jy) ^ jy);
            }
            if (this.ah <= 0) {
                C0020at.b(aAVar, this.a.N, this.bC, this.bH + this.ah + ((fe[13] ^ jy) ^ jy), (fe[4] ^ jy) ^ jy, (fe[14] ^ jy) ^ jy);
            } else {
                C0020at.b(aAVar, this.a.N, this.bC, this.bH + ((fe[13] ^ jy) ^ jy), (fe[4] ^ jy) ^ jy, (fe[14] ^ jy) ^ jy);
            }
            if (C0059ce.m206c().f294a == null || !C0059ce.m206c().f294a.equals(this) || this.ah == ((fe[0] ^ jy) ^ jy)) {
                return;
            }
            aAVar.b(cO.bc, (fe[4] ^ jy) ^ jy, (fe[17] ^ jy) ^ jy, (fe[18] ^ jy) ^ jy, (fe[19] ^ jy) ^ jy, (fe[4] ^ jy) ^ jy, this.bC, this.bH - ((fe[20] ^ jy) ^ jy), (fe[13] ^ jy) ^ jy);
            return;
        }
        aAVar.a(C0023aw.p, this.bC + ((fe[13] ^ jy) ^ jy), this.bH, (fe[13] ^ jy) ^ jy);
        if (this.ah <= 0) {
            if (this.dN < ((fe[10] ^ jy) ^ jy)) {
                aAVar.a(p, this.bC, this.bH + this.ah + ((fe[13] ^ jy) ^ jy), (fe[14] ^ jy) ^ jy);
            } else {
                aAVar.a(r, this.bC, this.bH + this.ah + ((fe[13] ^ jy) ^ jy), (fe[14] ^ jy) ^ jy);
            }
        } else if (this.dN < ((fe[10] ^ jy) ^ jy)) {
            aAVar.a(p, this.bC, this.bH + ((fe[13] ^ jy) ^ jy), (fe[14] ^ jy) ^ jy);
        } else {
            aAVar.a(r, this.bC, this.bH + ((fe[13] ^ jy) ^ jy), (fe[14] ^ jy) ^ jy);
        }
        if (C0073cs.aJ || !j()) {
            return;
        }
        for (int i = (fe[4] ^ jy) ^ jy; i < this.bI.length; i++) {
            if (this.dI == i) {
                if (this.dN <= ((fe[15] ^ jy) ^ jy)) {
                    aAVar.a(m, this.f199ba[i], this.ff[i] + ((fe[13] ^ jy) ^ jy), (fe[14] ^ jy) ^ jy);
                } else {
                    C0020at.b(aAVar, this.a.N, this.f199ba[i], this.ff[i] + ((fe[13] ^ jy) ^ jy), (fe[4] ^ jy) ^ jy, (fe[14] ^ jy) ^ jy);
                }
            }
        }
    }

    @Override // nro.InterfaceC0078cx
    /* JADX INFO: renamed from: t */
    public final int mo203t() {
        return this.bC;
    }

    public final void p(int i, int i2) {
        this.di = i;
        this.cJ = i2;
        this.bu = (i - this.bC) >> ((fe[0] ^ jy) ^ jy);
        this.dm = (i2 - this.bH) >> ((fe[0] ^ jy) ^ jy);
        this.ah = ((fe[0] ^ jy) ^ jy) == true ? (byte) 1 : (byte) 0;
    }

    @Override // nro.InterfaceC0078cx
    /* JADX INFO: renamed from: r */
    public final int mo44r() {
        return (fe[15] ^ jy) ^ jy;
    }

    public final void hM() {
        if (this.ah == ((fe[0] ^ jy) ^ jy) && this.bC == this.di && this.bH == this.cJ) {
            C0075cu.ad.removeElement(this);
            if (C0059ce.m206c().f294a == null || !C0059ce.m206c().f294a.equals(this)) {
                return;
            }
            C0059ce.m206c().f294a = null;
            return;
        }
        if (this.ah > 0) {
            if (this.bu == 0) {
                this.bC = this.di;
            }
            if (this.dm == 0) {
                this.bH = this.cJ;
            }
            if (this.bC != this.di) {
                this.bC += this.bu;
                if ((this.bu > 0 && this.bC > this.di) || (this.bu < 0 && this.bC < this.di)) {
                    this.bC = this.di;
                }
            }
            if (this.bH != this.cJ) {
                this.bH += this.dm;
                if ((this.dm > 0 && this.bH > this.cJ) || (this.dm < 0 && this.bH < this.cJ)) {
                    this.bH = this.cJ;
                }
            }
        } else {
            this.ah = (byte) (this.ah - ((fe[6] ^ jy) ^ jy));
            if (this.ah < ((fe[7] ^ jy) ^ jy)) {
                this.bH -= (fe[8] ^ jy) ^ jy;
                this.ah = ((fe[2] ^ jy) ^ jy) == true ? (byte) 1 : (byte) 0;
            }
        }
        if (j()) {
            this.dI += (fe[2] ^ jy) ^ jy;
            this.dN += (fe[2] ^ jy) ^ jy;
            if (this.dN >= ((fe[9] ^ jy) ^ jy)) {
                this.dN = (fe[4] ^ jy) ^ jy;
            }
            if (this.dI >= this.dJ) {
                this.dI = (fe[4] ^ jy) ^ jy;
            }
            if (this.dI % ((fe[10] ^ jy) ^ jy) != 0 || C0073cs.aJ) {
                return;
            }
            C0011ak.b((fe[11] ^ jy) ^ jy, this.bC - ((fe[1] ^ jy) ^ jy), this.bH - ((fe[12] ^ jy) ^ jy), (fe[2] ^ jy) ^ jy);
        }
    }
}
