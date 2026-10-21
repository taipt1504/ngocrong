package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/W.class */
public class W {
    public static boolean u;
    public static long n;
    public static int bx;
    public static final int by;
    public static int I;
    public static int bz;
    public static int ak;
    public static boolean ar;
    private static int[] al;

    public static cO e() {
        int iA;
        cO cOVar = null;
        int i = (al[8] ^ by) ^ by;
        for (int i2 = (al[0] ^ by) ^ by; i2 < C0075cu.f380ae.size(); i2++) {
            cO cOVar2 = (cO) C0075cu.f380ae.elementAt(i2);
            if (cOVar2 != null && cOVar2.jL != 0 && cOVar2.jL != ((al[1] ^ by) ^ by) && cOVar2.bt > 0 && !cOVar2.dW && i > (iA = C0007ag.a(cOVar2.f205do, cOVar2.dq, C0059ce.m206c().gV, C0059ce.m206c().gq))) {
                i = iA;
                cOVar = cOVar2;
            }
        }
        return cOVar;
    }

    public static void ab() {
        cO cOVarE;
        try {
            if (!ar || c()) {
                return;
            }
            if (E.d()) {
                C0014an.a().dX();
                e((al[2] ^ by) ^ by);
                return;
            }
            if (bx == ((al[3] ^ by) ^ by)) {
                return;
            }
            if (C0023aw.f175h != ak) {
                ak = C0023aw.f175h;
                bz = (al[3] ^ by) ^ by;
            }
            if (!m25f()) {
                bz = (al[3] ^ by) ^ by;
                C0059ce c0059ceA = C0075cu.a(bx);
                if (c0059ceA == null) {
                    j(bx);
                } else if (C0059ce.m206c().f254m == null || C0059ce.m206c().f254m.hf != bx) {
                    C0059ce.m206c().f254m = c0059ceA;
                }
                e((al[2] ^ by) ^ by);
                return;
            }
            if (bz == ((al[3] ^ by) ^ by) && (cOVarE = e()) != null) {
                bz = cOVarE.bi;
            }
            if (bz != ((al[3] ^ by) ^ by)) {
                cO cOVarA = a(bz);
                if (cOVarA == null || cOVarA.jL == 0 || cOVarA.jL == ((al[1] ^ by) ^ by) || cOVarA.bt <= 0) {
                    e((al[2] ^ by) ^ by);
                } else if (C0007ag.a(cOVarA.f205do, cOVarA.dq, C0059ce.m206c().gV, C0059ce.m206c().gq) <= ((al[4] ^ by) ^ by)) {
                    e((al[6] ^ by) ^ by);
                } else {
                    E.a(cOVarA.f205do, cOVarA.dq);
                    e((al[5] ^ by) ^ by);
                }
            }
        } catch (Exception e) {
        }
    }

    private static void bJ() {
        al = new int[15];
        al[0] = (1 ^ 28) & ((107 ^ 118) ^ (-1));
        al[1] = " ".length();
        al[2] = (-6) & 1005;
        al[3] = -" ".length();
        al[4] = 184 ^ 132;
        al[5] = (-14345) & 16344;
        al[6] = (-14345) & 14844;
        al[7] = -(210 ^ 182);
        al[8] = (-20657) & 30655;
        al[9] = (23 ^ 119) ^ (72 ^ 45);
        al[10] = 64 ^ 68;
        al[11] = (-((-1221) & 31975)) & (-514) & 32767;
        al[12] = (-((-17732) & 25943)) & (-4161) & 16371;
        al[13] = (-((-281) & 13663)) & (-16386) & 32767;
        al[14] = (-17683) & 574942610;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(int i) {
        u = (al[1] ^ by) ^ by;
        n = System.currentTimeMillis();
        I = i;
    }

    public static int f() {
        cE[] cEVarArr = C0059ce.m206c().f233a;
        if (cEVarArr == null) {
            return (al[3] ^ by) ^ by;
        }
        for (int i = (al[0] ^ by) ^ by; i < cEVarArr.length; i++) {
            if (cEVarArr[i] != null && cEVarArr[i].a != null && cEVarArr[i].a.b.indexOf(Y.b("1\u0014\u001c\u0003\u001a\u0004\u0006")) != ((al[3] ^ by) ^ by)) {
                return i;
            }
        }
        return (al[3] ^ by) ^ by;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    public static boolean m25f() {
        for (int i = (al[0] ^ by) ^ by; i < C0075cu.Z.size(); i++) {
            C0059ce c0059ce = (C0059ce) C0075cu.Z.elementAt(i);
            if (c0059ce != null && c0059ce.hf != C0059ce.m206c().hf && c0059ce.hf != bx && (c0059ce.hf > 0 || c0059ce.hf < ((al[7] ^ by) ^ by))) {
                return (al[1] ^ by) ^ by;
            }
        }
        return (al[0] ^ by) ^ by;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c() {
        if (u && System.currentTimeMillis() - n >= I) {
            u = (al[0] ^ by) ^ by;
        }
        return u;
    }

    public static cO a(int i) {
        for (int i2 = (al[0] ^ by) ^ by; i2 < C0075cu.f380ae.size(); i2++) {
            cO cOVar = (cO) C0075cu.f380ae.elementAt(i2);
            if (cOVar != null && cOVar.bi == i) {
                return cOVar;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void bK() {
        C0059ce c0059ce = C0059ce.m206c().f254m;
        if (c0059ce == null) {
            C0075cu.b.e(Y.b(" \u0096\u0017G\u001c\u0017ẽO\u001e\u0095\u0001G\u0006\u0002ǂẲ\u0001"), (al[0] ^ by) ^ by);
            return;
        }
        bx = c0059ce.hf;
        ar = (al[1] ^ by) ^ by;
        C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096N\f\u0000\u0096\u0013O!1TG")).append(bx).toString(), (al[0] ^ by) ^ by);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void j(int i) {
        cE cEVar = C0059ce.m206c().f279c[(al[9] ^ by) ^ by];
        if (((cEVar == null || cEVar.a.b.indexOf(Y.b("1\u0014\u001c\u0003\u001a\u0004\u0006")) == ((al[3] ^ by) ^ by)) ? (al[0] ^ by) ^ by : (al[1] ^ by) ^ by) != 0) {
            C0075cu.b.e(new StringBuffer().append(Y.b("<\u0010\u0002\u0002\u0018\n\u0000\u001bH\u0001ẵ\u000eH,6UH")).append(i).toString(), (al[0] ^ by) ^ by);
            C0014an.a().L(i);
            e((al[13] ^ by) ^ by);
            return;
        }
        int iF = f();
        if (iF != ((al[3] ^ by) ^ by)) {
            C0075cu.b.e(Y.b("Ÿ\u0014\u0000\u0000H\bễ\fH,\u000f\u0015\f\u0017\u0013\u001bF[@"), (al[0] ^ by) ^ by);
            C0014an.a().c(((al[10] ^ by) ^ by) == true ? (byte) 1 : (byte) 0, (byte) iF);
            e((al[11] ^ by) ^ by);
        } else {
            ar = (al[0] ^ by) ^ by;
            C0075cu.b.e(Y.b("#\u001d\u009a\t\u000fE\u0011\u009cH,\u000f\u0015\f\u0017\u0013\u001b"), (al[0] ^ by) ^ by);
            e((al[12] ^ by) ^ by);
        }
    }

    static {
        bJ();
        bx = al[3];
        bz = al[3];
        ak = al[3];
        by = al[14];
    }
}
