package nro;

import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/hero69.class */
public class hero69 extends MIDlet {
    public static C0073cs a;
    public static boolean bo;
    public static String Q;
    public static String N;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static hero69 f545a;
    public static int bD;
    public static int bF;
    public static int bH;
    public static final int ir;
    public static boolean bi;
    private static int[] ew;

    public void pauseApp() {
    }

    public void destroyApp(boolean z) {
    }

    private static void hn() {
        ew = new int[5];
        ew[0] = (159 ^ 129) & ((136 ^ 150) ^ (-1));
        ew[1] = " ".length();
        ew[2] = (-((-4329) & 21755)) & (-897) & 32767;
        ew[3] = (((((22 + 73) - (-57)) + 7) + (((237 + 43) - 209) + 173)) - ((-3585) & 3899)) + ((149 + 80) - 141) + 72;
        ew[4] = (-((-2406) & 7549)) & (-769) & 574930839;
    }

    public hero69() {
        f545a = this;
    }

    static {
        hn();
        Q = Y.b("YD\\IZTAAQA@U[");
        bH = ew[2];
        bD = ew[3];
        ir = ew[4];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startApp() {
        if (bi) {
            return;
        }
        C0073cs c0073cs = new C0073cs();
        a = c0073cs;
        new Thread(c0073cs).start();
        C0015ao.a().a(C0064cj.a());
        C0015ao.b().a(C0064cj.a());
        C0015ao.b().bk = (ew[0] ^ ir) ^ ir;
        C0021au.cE();
        C0021au.Z();
        C0073cs.f361a = new C0021au();
        AbstractRunnableC0046bs.a(f545a);
        bi = (ew[1] ^ ir) ^ ir;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ho() {
        AbstractRunnableC0046bs.bI = (ew[0] ^ ir) ^ ir;
        System.gc();
        notifyDestroyed();
    }
}
