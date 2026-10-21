package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/K.class */
public class K {
    private static int[] Z;
    public int bg;
    public double a;
    public static final int bh;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public K f37a;
    public int bi;
    public double b;

    static {
        bl();
        bh = Z[3];
    }

    public int hashCode() {
        return (this.bg * ((Z[2] ^ bh) ^ bh)) + this.bi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(Object obj) {
        if (!(obj instanceof K)) {
            return (Z[1] ^ bh) ^ bh;
        }
        K k = (K) obj;
        return (this.bg == k.bg && this.bi == k.bi) ? (Z[0] ^ bh) ^ bh : (Z[1] ^ bh) ^ bh;
    }

    public double a() {
        return this.b + this.a;
    }

    public K(int i, int i2) {
        this.bg = i;
        this.bi = i2;
    }

    private static void bl() {
        Z = new int[4];
        Z[0] = " ".length();
        Z[1] = ((188 ^ 148) ^ (55 ^ 33)) & (((86 ^ 50) ^ (15 ^ 85)) ^ (-" ".length()));
        Z[2] = (-((-1041) & 17631)) & (-34) & 26623;
        Z[3] = (-((-11271) & 32358)) & (-1) & 574946015;
    }
}
