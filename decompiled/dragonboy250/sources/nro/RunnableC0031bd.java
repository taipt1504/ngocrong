package nro;

/* JADX INFO: renamed from: nro.bd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bd.class */
public final class RunnableC0031bd implements Runnable {
    public static final int fh;
    public final C0015ao c;
    public final String gt;
    private static int[] cu;
    public int bB;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        C0015ao.bd = (cu[0] ^ fh) ^ fh;
        new Thread(new RunnableC0041bn(this)).start();
        this.c.bs = (cu[1] ^ fh) ^ fh;
        this.c.bt = (cu[1] ^ fh) ^ fh;
        try {
            int i = this.bB;
            C0015ao.a(this.c, new aO(this.gt, i));
            C0015ao.a(this.c, C0015ao.m87a(this.c).m50a());
            this.c.f163a = C0015ao.m87a(this.c).a();
            this.c.c = new Thread(C0015ao.a(this.c));
            this.c.c.start();
            this.c.b = new Thread(new bV(this.c));
            this.c.b.start();
            this.c.ae = System.currentTimeMillis();
            C0015ao.a(this.c, new cN(((cu[2] ^ fh) ^ fh) == true ? (byte) 1 : (byte) 0));
            C0007ag.k(Y.b("UHSZUXORUHSZUXORUHSZUXOQH\u0012\u001b\u000eH\b\u0017\u001c\u001b\u0014\t\u0002H\u0006\u001f\u000bHHNJZRR\u001b\u0007U\u001d\u0002\u001a\u0013\u0017\u001d"));
            this.c.bs = (cu[0] ^ fh) ^ fh;
            this.c.f165a.a(this.c.bk);
        } catch (Exception e) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException e2) {
            }
            if (C0015ao.bd || this.c.f165a == null) {
                return;
            }
            this.c.dZ();
        }
    }

    private static void ff() {
        cu = new int[4];
        cu[0] = (248 ^ 165) & ((3 ^ 94) ^ (-1));
        cu[1] = " ".length();
        cu[2] = -((243 ^ 133) ^ (224 ^ 141));
        cu[3] = (-((-11267) & 32346)) & (-41) & 574946047;
    }

    static {
        ff();
        fh = cu[3];
    }

    public RunnableC0031bd(C0015ao c0015ao, String str, int i) {
        this.c = c0015ao;
        this.gt = str;
        this.bB = i;
    }
}
