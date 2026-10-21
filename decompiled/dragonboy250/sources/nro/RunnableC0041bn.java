package nro;

/* JADX INFO: renamed from: nro.bn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bn.class */
public final class RunnableC0041bn implements Runnable {
    private static int[] cF;
    public static final int ft;
    public RunnableC0031bd a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            Thread.sleep(20000L);
        } catch (InterruptedException e) {
        }
        if (this.a.c.bs) {
            try {
                C0015ao.m87a(this.a.c).eE();
            } catch (Exception e2) {
            }
            C0015ao.bd = (cF[0] ^ ft) ^ ft;
            this.a.c.bs = (cF[1] ^ ft) ^ ft;
            this.a.c.bt = (cF[1] ^ ft) ^ ft;
            this.a.c.f165a.b(this.a.c.bk);
        }
    }

    public RunnableC0041bn(RunnableC0031bd runnableC0031bd) {
        this.a = runnableC0031bd;
    }

    private static void fs() {
        cF = new int[3];
        cF[0] = " ".length();
        cF[1] = ((((1 + 9) - (-169)) + 50) ^ (((58 + 92) - 107) + 89)) & (((226 ^ 164) ^ (63 ^ 24)) ^ (-" ".length()));
        cF[2] = (-22095) & 574947022;
    }

    static {
        fs();
        ft = cF[2];
    }
}
