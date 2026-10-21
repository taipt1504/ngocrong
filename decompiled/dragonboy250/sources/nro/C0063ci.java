package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.ci, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/ci.class */
public final class C0063ci {
    public boolean br;
    public static final int hV;
    public Image e;
    public String M;
    public static Image h;
    public Object a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public InterfaceC0076cv f324a;
    public static Image g;
    public Image y;
    public static Image f;
    public int bV;
    public static Image p;
    public String[] Y;
    public static Image c;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f325do;
    public int bD;
    public boolean bx;
    public Image H;
    private static int[] dM;
    public static Image o;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f326a;
    public boolean aJ;
    public boolean bT;
    public int dm;
    public int dn;
    public boolean bd;

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d(int i, int i2) {
        this.bd = (dM[0] ^ hV) ^ hV;
        if (C0073cs.c(this.dm, this.dn - i2, this.bV, this.f325do)) {
            if (C0073cs.bg) {
                this.bd = (dM[1] ^ hV) ^ hV;
            }
            if (C0073cs.aC) {
                return (dM[1] ^ hV) ^ hV;
            }
        }
        return (dM[0] ^ hV) ^ hV;
    }

    static {
        gX();
        o = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u0005\u001c\u000bB\u0003\r\u0013\u001aI\u0018\u000b\u0015"));
        c = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u0005\u001c\u000bB\u0002\u0001\u0011@\u0017\u0006\u0002"));
        g = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u0005\u001c\u000bB\u001d\u0001\u0012\u0006\u0013F\u0015\u001c\b"));
        h = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u0005\u001c\u000bC\u0003\r\u0013\u001aI\u0018\u000b\u0015"));
        f = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u0005\u001c\u000bC\u0002\u0001\u0011@\u0017\u0006\u0002"));
        p = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u0005\u001c\u000bC\u001d\u0001\u0012\u0006\u0013F\u0015\u001c\b"));
        hV = dM[11];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0063ci(String str, int i, int i2, int i3) {
        this.aJ = (dM[0] ^ hV) ^ hV;
        this.br = (dM[1] ^ hV) ^ hV;
        this.dm = (dM[0] ^ hV) ^ hV;
        this.dn = (dM[0] ^ hV) ^ hV;
        this.bV = aB.cw;
        this.f325do = aB.ey;
        this.bd = (dM[0] ^ hV) ^ hV;
        this.M = "";
        this.f326a = str;
        this.bD = (dM[0] ^ hV) ^ hV;
        this.dm = i2;
        this.dn = i3;
    }

    public final void gV() {
        this.bV = (dM[2] ^ hV) ^ hV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0063ci(String str, int i) {
        this.aJ = (dM[0] ^ hV) ^ hV;
        this.br = (dM[1] ^ hV) ^ hV;
        this.dm = (dM[0] ^ hV) ^ hV;
        this.dn = (dM[0] ^ hV) ^ hV;
        this.bV = aB.cw;
        this.f325do = aB.ey;
        this.bd = (dM[0] ^ hV) ^ hV;
        this.M = "";
        this.f326a = str;
        this.bD = i;
    }

    public static void a(Image image, Image image2, Image image3, int i, int i2, int i3, aA aAVar) {
        for (int i4 = (dM[5] ^ hV) ^ hV; i4 <= i3 - ((dM[9] ^ hV) ^ hV); i4 += 10) {
            aAVar.a(image2, i + i4, i2, (dM[0] ^ hV) ^ hV);
        }
        int i5 = i3 % ((dM[5] ^ hV) ^ hV);
        if (i5 > 0) {
            aAVar.b(image2, (dM[0] ^ hV) ^ hV, (dM[0] ^ hV) ^ hV, i5, (dM[10] ^ hV) ^ hV, (dM[0] ^ hV) ^ hV, ((i + i3) - ((dM[5] ^ hV) ^ hV)) - i5, i2, (dM[0] ^ hV) ^ hV);
        }
        aAVar.a(image, i, i2, (dM[0] ^ hV) ^ hV);
        aAVar.a(image3, (i + i3) - ((dM[5] ^ hV) ^ hV), i2, (dM[0] ^ hV) ^ hV);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0063ci(String str, InterfaceC0076cv interfaceC0076cv, int i, Object obj, int i2, int i3) {
        this.aJ = (dM[0] ^ hV) ^ hV;
        this.br = (dM[1] ^ hV) ^ hV;
        this.dm = (dM[0] ^ hV) ^ hV;
        this.dn = (dM[0] ^ hV) ^ hV;
        this.bV = aB.cw;
        this.f325do = aB.ey;
        this.bd = (dM[0] ^ hV) ^ hV;
        this.M = "";
        this.f326a = str;
        this.bD = i;
        this.f324a = interfaceC0076cv;
        this.a = null;
        this.dm = i2;
        this.dn = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0063ci(String str, int i, Object obj) {
        this.aJ = (dM[0] ^ hV) ^ hV;
        this.br = (dM[1] ^ hV) ^ hV;
        this.dm = (dM[0] ^ hV) ^ hV;
        this.dn = (dM[0] ^ hV) ^ hV;
        this.bV = aB.cw;
        this.f325do = aB.ey;
        this.bd = (dM[0] ^ hV) ^ hV;
        this.M = "";
        this.f326a = str;
        this.bD = i;
        this.a = obj;
    }

    public final void ae(aA aAVar) {
        if (this.H != null) {
            aAVar.a(this.H, this.dm, this.dn, (dM[0] ^ hV) ^ hV);
            if (this.bd) {
                if (this.y != null) {
                    aAVar.a(this.y, this.dm, this.dn, (dM[0] ^ hV) ^ hV);
                } else if (this.bx) {
                    aAVar.a(cF.ba, this.dm + ((dM[3] ^ hV) ^ hV), this.dn + ((dM[3] ^ hV) ^ hV), (dM[4] ^ hV) ^ hV);
                } else {
                    aAVar.a(cF.ba, this.dm - (this.H.equals(C0075cu.ak) ? (dM[5] ^ hV) ^ hV : (dM[0] ^ hV) ^ hV), this.dn, (dM[0] ^ hV) ^ hV);
                }
            }
            if (this.f326a == "" || this.f326a == null) {
                return;
            }
            if (this.bd) {
                C0026az.t.b(aAVar, this.f326a, this.dm + (aA.a(this.H) / ((dM[6] ^ hV) ^ hV)), (this.dn + (aA.d(this.H) / ((dM[6] ^ hV) ^ hV))) - ((dM[7] ^ hV) ^ hV), (dM[6] ^ hV) ^ hV);
                return;
            } else {
                C0026az.a.b(aAVar, this.f326a, this.dm + (aA.a(this.H) / ((dM[6] ^ hV) ^ hV)), (this.dn + (aA.d(this.H) / ((dM[6] ^ hV) ^ hV))) - ((dM[7] ^ hV) ^ hV), (dM[6] ^ hV) ^ hV);
                return;
            }
        }
        if (this.f326a != "") {
            if (this.bd) {
                a(h, f, p, this.dm, this.dn, this.bV, aAVar);
            } else {
                a(o, c, g, this.dm, this.dn, this.bV, aAVar);
            }
        }
        int width = (dM[0] ^ hV) ^ hV;
        int i = this.dm + (this.bV / ((dM[6] ^ hV) ^ hV));
        if (this.e != null) {
            width = this.e.getWidth();
            i = this.dm + width;
            if (this.bd) {
                aAVar.a(this.e, this.dm, this.dn + ((dM[1] ^ hV) ^ hV), (dM[0] ^ hV) ^ hV);
            } else {
                aAVar.a(this.e, this.dm, this.dn, (dM[0] ^ hV) ^ hV);
            }
        }
        if (this.bd) {
            C0026az.t.b(aAVar, this.f326a, i, this.dn + ((dM[8] ^ hV) ^ hV), width == 0 ? (dM[6] ^ hV) ^ hV : (dM[0] ^ hV) ^ hV);
        } else {
            C0026az.a.b(aAVar, this.f326a, i, this.dn + ((dM[8] ^ hV) ^ hV), width == 0 ? (dM[6] ^ hV) ^ hV : (dM[0] ^ hV) ^ hV);
        }
    }

    public final void gW() {
        C0073cs.cC();
        if (this.br && ((this.f326a != null && !this.f326a.equals("") && !this.f326a.equals(aM.cr)) || this.H != null)) {
            aY.a();
        }
        if (this.bD > 0) {
            if (this.f324a != null) {
                this.f324a.a(this.bD, this.a);
            } else {
                C0075cu.m227a().b(this.bD, this.a);
            }
        }
    }

    private static void gX() {
        dM = new int[12];
        dM[0] = (145 ^ 130) & ((70 ^ 85) ^ (-1));
        dM[1] = " ".length();
        dM[2] = (((170 ^ 142) + (51 ^ 75)) - (((50 + 38) - 83) + 144)) + ((71 + 111) - 175) + 146;
        dM[3] = (89 ^ 119) ^ (144 ^ 182);
        dM[4] = "   ".length();
        dM[5] = 181 ^ 191;
        dM[6] = "  ".length();
        dM[7] = 11 ^ 14;
        dM[8] = (((123 + 121) - 240) + 194) ^ (((13 + 166) - (-14)) + 0);
        dM[9] = (41 ^ 45) ^ (48 ^ 32);
        dM[10] = (155 ^ 193) ^ (228 ^ 166);
        dM[11] = (-17991) & 574942918;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean E() {
        this.bd = (dM[0] ^ hV) ^ hV;
        if (C0073cs.c(this.dm, this.dn, this.bV, this.f325do)) {
            if (C0073cs.bg) {
                this.bd = (dM[1] ^ hV) ^ hV;
            }
            if (C0073cs.aC) {
                return (dM[1] ^ hV) ^ hV;
            }
        }
        return (dM[0] ^ hV) ^ hV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0063ci(String str, InterfaceC0076cv interfaceC0076cv, int i, Object obj) {
        this.aJ = (dM[0] ^ hV) ^ hV;
        this.br = (dM[1] ^ hV) ^ hV;
        this.dm = (dM[0] ^ hV) ^ hV;
        this.dn = (dM[0] ^ hV) ^ hV;
        this.bV = aB.cw;
        this.f325do = aB.ey;
        this.bd = (dM[0] ^ hV) ^ hV;
        this.M = "";
        this.f326a = str;
        this.bD = i;
        this.f324a = interfaceC0076cv;
        this.a = obj;
    }
}
