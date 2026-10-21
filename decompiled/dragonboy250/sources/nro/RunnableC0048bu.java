package nro;

/* JADX INFO: renamed from: nro.bu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bu.class */
public final class RunnableC0048bu implements Runnable {
    private static int[] cL;
    public C0065ck a;
    public static final int fz;
    public int bC = (cL[0] ^ fz) ^ fz;
    public boolean bj = (cL[0] ^ fz) ^ fz;

    static {
        fy();
        fz = cL[5];
    }

    private static void fy() {
        cL = new int[6];
        cL[0] = (30 ^ 61) & ((163 ^ 128) ^ (-1));
        cL[1] = "  ".length();
        cL[2] = 175 ^ 168;
        cL[3] = 152 ^ 157;
        cL[4] = " ".length();
        cL[5] = (-4114) & 574929041;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC0048bu(C0065ck c0065ck) {
        this.a = c0065ck;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        while (C0065ck.bt && C0073cs.f361a == C0065ck.b) {
            try {
                this.a.f331bB = (cL[1] ^ fz) ^ fz;
                while (this.bC < ((cL[2] ^ fz) ^ fz) && this.a.M != ((cL[3] ^ fz) ^ fz)) {
                    C0065ck.a(this.a, this.bC);
                    this.bC += (cL[4] ^ fz) ^ fz;
                    Thread.sleep(300L);
                }
                if (this.bC == ((cL[2] ^ fz) ^ fz)) {
                    Thread.sleep(800L);
                    C0065ck.a(C0065ck.m215a());
                    Thread.sleep(4000L);
                    if (C0065ck.bs) {
                        this.a.gZ();
                        Thread.yield();
                        return;
                    } else {
                        if (this.a.M == ((cL[3] ^ fz) ^ fz)) {
                            C0065ck.a(C0065ck.m215a());
                            this.bC = (cL[0] ^ fz) ^ fz;
                        }
                        Thread.sleep(1000L);
                    }
                }
                if (this.a.M == ((cL[3] ^ fz) ^ fz) && this.bC == 0 && !this.bj) {
                    this.bj = (cL[4] ^ fz) ^ fz;
                    C0065ck.a(C0065ck.m215a());
                }
            } catch (Exception e) {
                return;
            }
        }
    }
}
