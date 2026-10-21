package nro;

/* JADX INFO: renamed from: nro.be, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/be.class */
public final class C0032be {
    public int bu;
    public int cJ;
    public int di = (cv[0] ^ fi) ^ fi;
    public int bC;
    public String W;
    public String al;
    public int bB;
    public short f;
    public int bF;
    public short p;
    public int bH;
    public static final int fi;
    public int bD;
    private static int[] cv;
    public long ai;
    public int cu;

    public final void d(int i, int i2, int i3) {
        this.bC = i;
        this.cJ = i2;
        this.bu = i3;
    }

    public C0032be(int i, short s, String str, String str2, int i2, short s2) {
        new cT(Y.b("\u001e\u0010\r.\u0006\u0003\u001dO\u000b\u001d\u0007\u0002\u0006\u0011\u0000\u001a\u0007\u001b\t"));
        this.bC = i;
        this.p = s;
        this.W = str;
        this.al = str2;
        this.f = s2;
        this.ai = C0073cs.ab;
        this.bH = i2;
        if (this.bH <= 0) {
            this.bH = (cv[0] ^ fi) ^ fi;
        }
        this.bB = (cv[1] ^ fi) ^ fi;
        this.bF = (cv[1] ^ fi) ^ fi;
        this.bD = (cv[2] ^ fi) ^ fi;
        this.cu = (cv[3] ^ fi) ^ fi;
    }

    static {
        fg();
        fi = cv[4];
    }

    private static void fg() {
        cv = new int[5];
        cv[0] = " ".length();
        cv[1] = ((16 ^ 124) ^ (118 ^ 1)) & (((((48 + 106) - 105) + 97) ^ (((125 + 82) - 109) + 39)) ^ (-" ".length()));
        cv[2] = (31 ^ 17) ^ (114 ^ 120);
        cv[3] = (226 ^ 137) ^ (6 ^ 107);
        cv[4] = (-((-2450) & 24575)) & (-257) & 574947309;
    }
}
