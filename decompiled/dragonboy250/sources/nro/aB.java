package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aB.class */
public class aB {
    public static final int ex;
    public static int ey;
    public C0063ci w;
    public static int bP;
    public static int ez;
    public static int cw;
    public C0063ci x;
    private static int[] bA;
    public C0063ci y;

    private static void er() {
        bA = new int[11];
        bA[0] = " ".length();
        bA[1] = 48 ^ 53;
        bA[2] = (206 ^ 149) & ((159 ^ 196) ^ (-1));
        bA[3] = -" ".length();
        bA[4] = 35 ^ 47;
        bA[5] = 11 ^ 6;
        bA[6] = (162 ^ 136) ^ (22 ^ 54);
        bA[7] = "  ".length();
        bA[8] = 33 ^ 101;
        bA[9] = 25 ^ 3;
        bA[10] = (-781) & 574925708;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void dj() {
        if (C0073cs.e[(bA[1] ^ ex) ^ ex] || a(C0073cs.f361a.y)) {
            C0073cs.e[(bA[1] ^ ex) ^ ex] = ((bA[2] ^ ex) ^ ex) == true ? 1 : 0;
            bP = (bA[3] ^ ex) ^ ex;
            C0073cs.aC = (bA[2] ^ ex) ^ ex;
            if (this.y != null) {
                this.y.gW();
            }
        }
        if (C0073cs.e[(bA[4] ^ ex) ^ ex] || a(C0073cs.f361a.x)) {
            C0073cs.e[(bA[4] ^ ex) ^ ex] = ((bA[2] ^ ex) ^ ex) == true ? 1 : 0;
            bP = (bA[3] ^ ex) ^ ex;
            C0073cs.aC = (bA[2] ^ ex) ^ ex;
            if (C0060cf.a().bj) {
                if (C0060cf.a().E != null) {
                    C0060cf.a().E.gW();
                }
            } else if (this.x != null) {
                this.x.gW();
            }
        }
        if (C0073cs.e[(bA[5] ^ ex) ^ ex] || a(C0073cs.f361a.w)) {
            C0073cs.e[(bA[5] ^ ex) ^ ex] = ((bA[2] ^ ex) ^ ex) == true ? 1 : 0;
            bP = (bA[3] ^ ex) ^ ex;
            C0073cs.aC = (bA[2] ^ ex) ^ ex;
            if (C0060cf.a().bj) {
                if (C0060cf.a().t != null) {
                    C0060cf.a().t.gW();
                }
            } else if (this.w != null) {
                this.w.gW();
            }
        }
    }

    public void bZ() {
    }

    public void C(aA aAVar) {
        aAVar.g(-aAVar.l(), -aAVar.p());
        aAVar.e((bA[2] ^ ex) ^ ex, (bA[2] ^ ex) ^ ex, C0073cs.cl, C0073cs.dj + ((bA[0] ^ ex) ^ ex));
        if (C0060cf.a().bj || C0073cs.f344a != null || C0073cs.f350a.aJ) {
            return;
        }
        C0001aa.a(aAVar, this.x, this.y, this.w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(C0063ci c0063ci) {
        if (c0063ci == null) {
            return (bA[2] ^ ex) ^ ex;
        }
        if (c0063ci.dm >= 0 && c0063ci.dn != 0) {
            return c0063ci.E();
        }
        if (C0073cs.f344a != null) {
            if (C0073cs.f344a.o != null && C0073cs.c((C0073cs.cl - cw) >> ((bA[0] ^ ex) ^ ex), (C0073cs.dj - ey) - ((bA[1] ^ ex) ^ ex), cw, ey + ((bA[6] ^ ex) ^ ex))) {
                bP = (bA[0] ^ ex) ^ ex;
                if (c0063ci == C0073cs.f344a.o && C0073cs.bw && C0073cs.aC) {
                    return (bA[0] ^ ex) ^ ex;
                }
            }
            if (C0073cs.f344a.F != null && C0073cs.c((bA[2] ^ ex) ^ ex, (C0073cs.dj - ey) - ((bA[1] ^ ex) ^ ex), cw, ey + ((bA[6] ^ ex) ^ ex))) {
                bP = (bA[2] ^ ex) ^ ex;
                if (c0063ci == C0073cs.f344a.F && C0073cs.bw && C0073cs.aC) {
                    return (bA[0] ^ ex) ^ ex;
                }
            }
            if (C0073cs.f344a.E != null && C0073cs.c(C0073cs.cl - cw, (C0073cs.dj - ey) - ((bA[1] ^ ex) ^ ex), cw, ey + ((bA[6] ^ ex) ^ ex))) {
                bP = (bA[7] ^ ex) ^ ex;
                if ((c0063ci == C0073cs.f344a.E || c0063ci == C0060cf.a().t) && C0073cs.bw && C0073cs.aC) {
                    return (bA[0] ^ ex) ^ ex;
                }
            }
        } else {
            if (c0063ci == C0073cs.f361a.x && C0073cs.c((bA[2] ^ ex) ^ ex, (C0073cs.dj - ey) - ((bA[1] ^ ex) ^ ex), cw, ey + ((bA[6] ^ ex) ^ ex))) {
                bP = (bA[2] ^ ex) ^ ex;
                if (C0073cs.bw && C0073cs.aC) {
                    return (bA[0] ^ ex) ^ ex;
                }
            }
            if (c0063ci == C0073cs.f361a.w && C0073cs.c(C0073cs.cl - cw, (C0073cs.dj - ey) - ((bA[1] ^ ex) ^ ex), cw, ey + ((bA[6] ^ ex) ^ ex))) {
                bP = (bA[7] ^ ex) ^ ex;
                if (C0073cs.bw && C0073cs.aC) {
                    return (bA[0] ^ ex) ^ ex;
                }
            }
            if ((c0063ci == C0073cs.f361a.y || aE.c != null) && C0073cs.c((C0073cs.cl - cw) >> ((bA[0] ^ ex) ^ ex), (C0073cs.dj - ey) - ((bA[1] ^ ex) ^ ex), cw, ey + ((bA[6] ^ ex) ^ ex))) {
                bP = (bA[0] ^ ex) ^ ex;
                if (C0073cs.bw && C0073cs.aC) {
                    return (bA[0] ^ ex) ^ ex;
                }
            }
        }
        return (bA[2] ^ ex) ^ ex;
    }

    public void l(int i) {
    }

    static {
        er();
        cw = bA[8];
        ey = bA[9];
        bP = bA[3];
        ex = bA[10];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cv() {
        C0073cs.cE();
        C0073cs.cu();
        C0073cs.f361a = this;
        C0073cs.f357a.setFullScreenMode((bA[0] ^ ex) ^ ex);
        System.gc();
    }
}
