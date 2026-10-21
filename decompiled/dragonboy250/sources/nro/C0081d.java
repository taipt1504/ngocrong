package nro;

/* JADX INFO: renamed from: nro.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/d.class */
public class C0081d {
    public static int d;
    public static final int e;
    public static int f;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static int[] f435d;
    public static boolean c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static boolean f436d;
    public static int g;
    public static int h;

    /* JADX WARN: Multi-variable type inference failed */
    public static void g() {
        if (C0073cs.f343a == null) {
            C0073cs.f343a = new cK();
        }
        C0073cs.cf();
        C0015ao.a().dZ();
        C0015ao.b().dY();
        C0015ao.a().dY();
        C0059ce.ca = (f435d[0] ^ e) ^ e;
        C0059ce.aU = (f435d[0] ^ e) ^ e;
        cK.bk = (f435d[0] ^ e) ^ e;
        C0012al.aC = (f435d[0] ^ e) ^ e;
        cK.g = ((f435d[0] ^ e) ^ e) == true ? (short) 1 : (short) 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean b() {
        if (h == C0023aw.f175h && f == C0023aw.f) {
            return (f435d[0] ^ e) ^ e;
        }
        h = C0023aw.f175h;
        f = C0023aw.f;
        return (f435d[1] ^ e) ^ e;
    }

    public static void h() {
        if (C0073cs.f343a == null) {
            C0073cs.f343a = new cK();
        }
        C0073cs.f343a.cv();
        C0073cs.f343a.hT();
    }

    private static void i() {
        f435d = new int[4];
        f435d[0] = (67 ^ 25) & ((96 ^ 58) ^ (-1));
        f435d[1] = " ".length();
        f435d[2] = (-(195 ^ 198)) & (-642) & 30645;
        f435d[3] = (-856) & 574925783;
    }

    static {
        i();
        g = f435d[2];
        e = f435d[3];
    }
}
