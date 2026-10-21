package nro;

/* JADX INFO: renamed from: nro.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/z.class */
public class C0103z {
    public static int af;
    private static int[] N;
    public static long e;
    public static boolean H;
    public static long B;
    public static final int ag;
    public static boolean I;
    public static long C;
    public static int ah;
    public static long D;
    public static int ai;
    public static long E;
    public static boolean J;

    static {
        au();
        af = N[0];
        ah = N[0];
        ag = N[3];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ab() {
        if (E.d()) {
            if (System.currentTimeMillis() - B >= 5000) {
                if (af == ((N[0] ^ ag) ^ ag)) {
                    af = C0023aw.f175h;
                    ah = C0023aw.f;
                }
                C0014an.a().dX();
                I = (N[1] ^ ag) ^ ag;
                B = System.currentTimeMillis();
                return;
            }
            return;
        }
        if (C0082e.f537e) {
            return;
        }
        if (af != ((N[0] ^ ag) ^ ag) && C0023aw.f175h != af && !O.al && !RunnableC0092o.B && System.currentTimeMillis() - E > 5000) {
            I = (N[1] ^ ag) ^ ag;
            C0082e.c(af);
            E = System.currentTimeMillis();
        }
        if (!I && !O.ak && !RunnableC0092o.f549C) {
            if (O.al || I || RunnableC0092o.B) {
                return;
            }
            if (af == ((N[0] ^ ag) ^ ag)) {
                af = C0023aw.f175h;
                ah = C0023aw.f;
                E = System.currentTimeMillis();
                return;
            } else {
                if (C0023aw.f175h == af) {
                    ah = C0023aw.f;
                    E = System.currentTimeMillis();
                    return;
                }
                return;
            }
        }
        if (C0023aw.f175h != af) {
            if (C0082e.f537e || System.currentTimeMillis() - B < 2000) {
                return;
            }
            C0082e.c(af);
            B = System.currentTimeMillis();
            return;
        }
        if (System.currentTimeMillis() - B >= 1000) {
            if (C0023aw.f != ah) {
                C0014an.a().G(ah);
            } else {
                I = (N[2] ^ ag) ^ ag;
                O.ak = (N[2] ^ ag) ^ ag;
                O.al = (N[2] ^ ag) ^ ag;
                RunnableC0092o.f549C = (N[2] ^ ag) ^ ag;
            }
            B = System.currentTimeMillis();
        }
    }

    private static void au() {
        N = new int[4];
        N[0] = -" ".length();
        N[1] = " ".length();
        N[2] = (80 ^ 73) & ((46 ^ 55) ^ (-1));
        N[3] = (-1575) & 574926502;
    }
}
