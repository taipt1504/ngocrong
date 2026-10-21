package nro;

/* JADX INFO: renamed from: nro.ap, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/ap.class */
public final class C0016ap {
    public int ee;
    public static final int ef;
    public C0019as a;
    private static int[] bk;
    public short f;
    public short g;
    public int cJ;
    public long af;
    public int eg;
    public int eh;
    public long Z;
    public short h;
    public int di;
    public String ac;
    public boolean bu = (bk[0] ^ ef) ^ ef;

    static {
        eb();
        ef = bk[4];
    }

    public final String b() {
        if (this.eh % ((bk[1] ^ ef) ^ ef) == 0) {
            return String.valueOf(this.eh / ((bk[1] ^ ef) ^ ef));
        }
        int i = this.eh % ((bk[1] ^ ef) ^ ef);
        return new StringBuffer().append(this.eh / ((bk[1] ^ ef) ^ ef)).append(Y.b("F")).append(i % ((bk[2] ^ ef) ^ ef) == 0 ? i / ((bk[2] ^ ef) ^ ef) : i / ((bk[3] ^ ef) ^ ef)).toString();
    }

    public final String e(long j) {
        return new StringBuffer().append(j / 1000).append(Y.b("F")).append((j % 1000) / 100).toString();
    }

    private static void eb() {
        bk = new int[5];
        bk[0] = ((198 ^ 169) ^ (224 ^ 176)) & (((((84 + 114) - 118) + 93) ^ (((111 + 17) - 103) + 121)) ^ (-" ".length()));
        bk[1] = (-9234) & 10233;
        bk[2] = (29 ^ 85) ^ (176 ^ 156);
        bk[3] = 32 ^ 42;
        bk[4] = (-((-2050) & 19069)) & (-1029) & 574942975;
    }
}
