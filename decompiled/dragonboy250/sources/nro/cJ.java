package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cJ.class */
public final class cJ {
    public boolean bf;
    public boolean bi;
    private static int[] fk;
    public int bH;
    public static final int jD;
    public long ac;
    public int cJ;
    public short q;
    public int di;
    public String al;
    public int bB;
    public boolean br;
    public long Z;
    public int bV;

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean e(int i) {
        for (int i2 = (fk[0] ^ jD) ^ jD; i2 < C0075cu.f372ac.size(); i2++) {
            if (((cJ) C0075cu.f372ac.elementAt(i2)).q == i) {
                return (fk[4] ^ jD) ^ jD;
            }
        }
        return (fk[0] ^ jD) ^ jD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i, boolean z) {
        this.bB = i / ((fk[2] ^ jD) ^ jD);
        this.bH = i % ((fk[2] ^ jD) ^ jD);
        this.di = i;
        this.cJ = i;
        this.bi = (fk[0] ^ jD) ^ jD;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.ac = jCurrentTimeMillis;
        this.Z = jCurrentTimeMillis;
    }

    public static cJ a(int i) {
        for (int i2 = (fk[0] ^ jD) ^ jD; i2 < C0075cu.f372ac.size(); i2++) {
            cJ cJVar = (cJ) C0075cu.f372ac.elementAt(i2);
            if (cJVar.q == i) {
                return cJVar;
            }
        }
        return null;
    }

    public final void h(aA aAVar, int i, int i2) {
        if (!this.br) {
            String string = new StringBuffer().append(this.bB).append(Y.b("O")).toString();
            if (this.bB <= 0) {
                string = new StringBuffer().append(this.bH).append(Y.b("\u001b")).toString();
            }
            if (this.bB < 0) {
                string = "";
            }
            if (this.bf) {
                string = "";
            }
            C0026az.u.b(aAVar, new StringBuffer().append(this.al).append(Y.b("H")).append(string).toString(), i, i2, (fk[0] ^ jD) ^ jD, C0026az.a);
            return;
        }
        if (C0059ce.m206c() != null) {
            int i3 = (C0073cs.cl / ((fk[6] ^ jD) ^ jD)) - ((fk[7] ^ jD) ^ jD);
            int i4 = C0073cs.dj - ((fk[8] ^ jD) ^ jD);
            aAVar.U((fk[9] ^ jD) ^ jD);
            aAVar.c(i3, i4, (fk[8] ^ jD) ^ jD, (fk[6] ^ jD) ^ jD);
            aAVar.U((fk[10] ^ jD) ^ jD);
            if (this.bV > 0) {
                aAVar.c(i3, i4, (((fk[8] ^ jD) ^ jD) * this.bV) / ((fk[1] ^ jD) ^ jD), (fk[6] ^ jD) ^ jD);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cJ(short s, int i) {
        this.bH = (fk[0] ^ jD) ^ jD;
        this.bV = (fk[1] ^ jD) ^ jD;
        this.q = s;
        this.bB = i / ((fk[2] ^ jD) ^ jD);
        this.bH = i % ((fk[2] ^ jD) ^ jD);
        this.di = i;
        this.cJ = i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.ac = jCurrentTimeMillis;
        this.Z = jCurrentTimeMillis;
        this.br = s == ((fk[3] ^ jD) ^ jD) ? (fk[4] ^ jD) ^ jD : (fk[0] ^ jD) ^ jD;
    }

    private static void hQ() {
        fk = new int[12];
        fk[0] = (79 ^ 16) & ((80 ^ 15) ^ (-1));
        fk[1] = 3 ^ 103;
        fk[2] = (221 ^ 184) ^ (225 ^ 184);
        fk[3] = (229 ^ 161) ^ (230 ^ 172);
        fk[4] = " ".length();
        fk[5] = -" ".length();
        fk[6] = "  ".length();
        fk[7] = (((59 + 105) - 83) + 59) ^ (((101 + 35) - (-4)) + 24);
        fk[8] = (112 ^ 70) ^ (249 ^ 159);
        fk[9] = (-31001) & 8452504;
        fk[10] = (-1) & 16777215;
        fk[11] = (-((-2119) & 8046)) & (-16473) & 574947327;
    }

    static {
        hQ();
        jD = fk[11];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean d(int i) {
        for (int i2 = (fk[0] ^ jD) ^ jD; i2 < C0059ce.f293i.size(); i2++) {
            if (((cJ) C0059ce.f293i.elementAt(i2)).q == i) {
                return (fk[4] ^ jD) ^ jD;
            }
        }
        return (fk[0] ^ jD) ^ jD;
    }

    public cJ() {
        this.bH = (fk[0] ^ jD) ^ jD;
        this.bV = (fk[1] ^ jD) ^ jD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(byte b, String str, int i) {
        if (i == ((fk[5] ^ jD) ^ jD)) {
            this.bf = (fk[4] ^ jD) ^ jD;
        } else {
            this.bf = (fk[0] ^ jD) ^ jD;
        }
        this.bi = (fk[4] ^ jD) ^ jD;
        this.bB = i / ((fk[2] ^ jD) ^ jD);
        this.bH = i % ((fk[2] ^ jD) ^ jD);
        this.q = b;
        this.di = i;
        this.cJ = i;
        this.al = str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.ac = jCurrentTimeMillis;
        this.Z = jCurrentTimeMillis;
        this.br = this.q == ((fk[3] ^ jD) ^ jD) ? (fk[4] ^ jD) ^ jD : (fk[0] ^ jD) ^ jD;
    }

    public static cJ b(int i) {
        for (int i2 = (fk[0] ^ jD) ^ jD; i2 < C0059ce.f293i.size(); i2++) {
            cJ cJVar = (cJ) C0059ce.f293i.elementAt(i2);
            if (cJVar.q == i) {
                return cJVar;
            }
        }
        return null;
    }

    public final void hR() {
        this.Z = System.currentTimeMillis();
        if (this.Z - this.ac >= 1000) {
            this.ac = System.currentTimeMillis();
            this.bH -= (fk[4] ^ jD) ^ jD;
            this.cJ -= (fk[4] ^ jD) ^ jD;
            if (this.bH <= 0) {
                this.bH = (fk[2] ^ jD) ^ jD;
                this.bB -= (fk[4] ^ jD) ^ jD;
            }
            if (this.di > 0) {
                this.bV = (this.cJ * ((fk[1] ^ jD) ^ jD)) / this.di;
            }
        }
        if (this.bB < 0 && !this.bi) {
            C0059ce.f293i.removeElement(this);
        }
        if (this.bB >= 0 || !this.bi || this.bf) {
            return;
        }
        C0075cu.f372ac.removeElement(this);
    }
}
