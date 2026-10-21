package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/D.class */
public class D {
    private static int[] R;
    public static final int ap;
    public static boolean N;

    private static void aB() {
        R = new int[6];
        R[0] = -" ".length();
        R[1] = (139 ^ 197) & ((192 ^ 142) ^ (-1));
        R[2] = " ".length();
        R[3] = 92 ^ 58;
        R[4] = "  ".length();
        R[5] = (-((-8594) & 13753)) & (-321) & 574930407;
    }

    public static void c(aA aAVar) {
        aAVar.a.setColor((R[1] ^ ap) ^ ap, (R[1] ^ ap) ^ ap, (R[3] ^ ap) ^ ap);
        byte b = C0023aw.U;
        int i = C0023aw.bC;
        int[] iArr = C0023aw.bs;
        int i2 = C0075cu.dO;
        int i3 = C0075cu.dJ;
        int i4 = C0075cu.dP;
        int i5 = C0075cu.dM;
        for (int i6 = i2; i6 < i3; i6++) {
            int i7 = i6 * b;
            int i8 = i4 * b;
            for (int i9 = i4; i9 < i5; i9++) {
                if ((iArr[(i9 * i) + i6] & ((R[4] ^ ap) ^ ap)) == ((R[4] ^ ap) ^ ap)) {
                    aAVar.a.drawRect(i7, i8, b, b);
                }
                i8 += b;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        aB();
        N = (E.g(Y.b("\u001a\u0010\n\u0012\u000b\u00005\u001d\t\u0005\u0006\u000e\u000b")) || E.g(Y.b("\u0004\u001a\u0019 \u001a\u0004\u0002\u0007\u0001\u0016"))) ? R[2] : R[1];
        ap = R[5];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(aA aAVar) {
        int i = E.aF;
        if (i == ((R[0] ^ ap) ^ ap)) {
            return (R[1] ^ ap) ^ ap;
        }
        aAVar.U(i);
        aAVar.c((R[1] ^ ap) ^ ap, (R[1] ^ ap) ^ ap, C0073cs.cl, C0073cs.dj);
        return (R[2] ^ ap) ^ ap;
    }
}
