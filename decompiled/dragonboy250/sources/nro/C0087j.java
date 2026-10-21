package nro;

/* JADX INFO: renamed from: nro.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/j.class */
public class C0087j extends Thread {
    public static boolean p;
    public static final int C;
    private static int[] x;
    public static int D;
    public int E;

    static {
        I();
        C = x[7];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(String str) {
        if (p) {
            if (str.toLowerCase().endsWith(Y.b("\u001cẤ\u0007GŹ\u0004")) || str.toLowerCase().startsWith(Y.b("\nỔ\u0000G\u000b\rẻO\u000b\u0086")) || str.toLowerCase().startsWith(Y.b("\nỔ\u0000G\u000bỂ\u001cO\u001c\u001d\u0084\n")) || str.startsWith(Y.b(">\u0000\u0007G\u0004\u0097\u001c\bH\u0018ằG\u000f\fẩ\u0006H\u001dỏ\tH\u0016ẛ\fH\u0018ỏ\t\u0000"))) {
                p = (x[0] ^ C) ^ C;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (p) {
            try {
                long j = 0;
                switch (D) {
                    case 0:
                        j = C0059ce.m206c().hA;
                        break;
                    case 1:
                        j = C0059ce.m206c().hr;
                        break;
                    case 2:
                        j = C0059ce.m206c().hH;
                        break;
                    case 3:
                        j = C0059ce.m206c().hn;
                        break;
                }
                long j2 = (D == 0 || D == ((x[1] ^ C) ^ C)) ? 1000L : C0059ce.m206c().r;
                long j3 = C0059ce.m206c().aC;
                long j4 = 0;
                if (D == ((x[2] ^ C) ^ C)) {
                    j4 = (j * 1000) + 50000;
                } else if (D == ((x[3] ^ C) ^ C)) {
                    j4 = j * j2;
                } else if (D == ((x[1] ^ C) ^ C) || D == 0) {
                    j4 = j + j2;
                }
                if (j3 < j4) {
                    p = (x[0] ^ C) ^ C;
                    C0075cu.b.e(Y.b("#\u001d\u009a\t\u000fEţẈH\u0001\u0007Ầ\u0005E\u001cŬ\u0006\u0012"), (x[0] ^ C) ^ C);
                    p = (x[0] ^ C) ^ C;
                    D = (x[6] ^ C) ^ C;
                    this.E = (x[6] ^ C) ^ C;
                    C0075cu.b.e(Y.b("0\u001a\u0000\u0000"), (x[0] ^ C) ^ C);
                }
                if (D == 0 || D == ((x[1] ^ C) ^ C)) {
                    if (j3 > j && j3 < (10 * ((2 * (j + j2)) + 180)) / 2) {
                        this.E = (x[1] ^ C) ^ C;
                    }
                    if (j3 > (10 * ((2 * (j + j2)) + 180)) / 2 && j3 < (100 * ((2 * (j + j2)) + 1980)) / 2) {
                        this.E = (x[4] ^ C) ^ C;
                    }
                    if (j3 > (100 * ((2 * (j + j2)) + 1980)) / 2) {
                        this.E = (x[5] ^ C) ^ C;
                    }
                } else if (D == ((x[3] ^ C) ^ C)) {
                    if (j3 > j && j3 < ((10 * ((2 * j) + 9)) / 2) * j2) {
                        this.E = (x[1] ^ C) ^ C;
                    }
                    if (j3 > ((10 * ((2 * j) + 9)) / 2) * j2 && j3 < ((100 * ((2 * j) + 99)) / 2) * j2) {
                        this.E = (x[4] ^ C) ^ C;
                    }
                    if (j3 > ((100 * ((2 * j) + 99)) / 2) * j2) {
                        this.E = (x[5] ^ C) ^ C;
                    }
                } else if (D == ((x[2] ^ C) ^ C)) {
                    this.E = (x[1] ^ C) ^ C;
                }
                C0014an.a().f(D, this.E);
                Thread.sleep(500L);
            } catch (Exception e) {
            }
        }
        p = (x[0] ^ C) ^ C;
        D = (x[6] ^ C) ^ C;
        this.E = (x[6] ^ C) ^ C;
        C0075cu.b.e(Y.b("0\u001a\u0000\u0000"), (x[0] ^ C) ^ C);
    }

    private static void I() {
        x = new int[8];
        x[0] = ((16 ^ 24) ^ (95 ^ 53)) & (((237 ^ 140) ^ "   ".length()) ^ (-" ".length()));
        x[1] = " ".length();
        x[2] = "   ".length();
        x[3] = "  ".length();
        x[4] = (79 ^ 100) ^ (88 ^ 121);
        x[5] = 119 ^ 19;
        x[6] = -" ".length();
        x[7] = (-((-11010) & 32607)) & (-769) & 574947293;
    }
}
