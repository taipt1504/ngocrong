package nro;

/* JADX INFO: renamed from: nro.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/l.class */
public class C0089l {
    public static long n;
    public static int G;
    public static int H;
    public static long o;
    public static C0016ap a;
    public static boolean t;
    public static boolean u;
    private static int[] z;
    public static int I;
    public static C0016ap b;
    public static boolean v;
    public static final int J;
    public static long p;
    public static C0016ap c;

    public static C0016ap a(int i) {
        for (int i2 = (z[1] ^ J) ^ J; i2 < C0059ce.m206c().N.size(); i2++) {
            C0016ap c0016ap = (C0016ap) C0059ce.m206c().N.elementAt(i2);
            if (c0016ap != null && c0016ap.a.S == i) {
                return (C0016ap) C0059ce.m206c().N.elementAt(i2);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(int i) {
        u = (z[0] ^ J) ^ J;
        n = System.currentTimeMillis();
        I = i;
    }

    public static int a(C0016ap c0016ap) {
        return (int) ((((long) c0016ap.eh) - System.currentTimeMillis()) + c0016ap.af);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m269a(C0016ap c0016ap) {
        if (c0016ap.a.ek == ((z[6] ^ J) ^ J)) {
            return (z[0] ^ J) ^ J;
        }
        if (c0016ap.a.ek != ((z[0] ^ J) ^ J)) {
            return C0059ce.m206c().aF >= ((long) c0016ap.ee) ? (z[0] ^ J) ^ J : (z[1] ^ J) ^ J;
        }
        return C0059ce.m206c().aF >= (((long) c0016ap.ee) * C0059ce.m206c().aE) / 100 ? (z[0] ^ J) ^ J : (z[1] ^ J) ^ J;
    }

    static {
        N();
        G = z[12];
        H = z[12];
        J = z[13];
    }

    private static void N() {
        z = new int[14];
        z[0] = " ".length();
        z[1] = (104 ^ 77) & ((91 ^ 126) ^ (-1));
        z[2] = (156 ^ 186) ^ (145 ^ 162);
        z[3] = -(229 ^ 129);
        z[4] = -" ".length();
        z[5] = "   ".length();
        z[6] = "  ".length();
        z[7] = 76 ^ 72;
        z[8] = (245 ^ 139) ^ (86 ^ 24);
        z[9] = ((192 + 12) - 99) + 145;
        z[10] = 2 ^ 10;
        z[11] = (-30723) & 31722;
        z[12] = (-21506) & 24505;
        z[13] = (-((-2229) & 6903)) & (-17429) & 574947030;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void O() {
        if (a == null || System.currentTimeMillis() < o) {
            return;
        }
        C0075cu.m227a().a(a, (z[0] ^ J) ^ J);
        a = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(C0016ap c0016ap) {
        if (C0059ce.m206c().f258d == c0016ap) {
            C0075cu.m227a().a(c0016ap, (z[0] ^ J) ^ J);
        } else {
            C0075cu.m227a().a(c0016ap, (z[0] ^ J) ^ J);
            C0075cu.m227a().a(c0016ap, (z[0] ^ J) ^ J);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c() {
        if (((!u || System.currentTimeMillis() - n < ((long) I)) ? (z[1] ^ J) ^ J : (z[0] ^ J) ^ J) != 0) {
            u = (z[1] ^ J) ^ J;
        }
        return u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void P() {
        if (b == null || System.currentTimeMillis() < p) {
            return;
        }
        C0075cu.m227a().a(b, (z[0] ^ J) ^ J);
        b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Q() {
        try {
            O();
            C0086i.D();
            if (!t || C0086i.o || c() || C0059ce.m206c().bN || C0059ce.m206c().f247bV || C0059ce.m206c().cD || C0059ce.m206c().cH || C0059ce.m206c().hD != 0 || C0059ce.m206c().bR || C0059ce.m206c().cz || E.d() || C0023aw.f175h == C0059ce.m206c().ht + ((z[2] ^ J) ^ J)) {
                return;
            }
            int i = (z[1] ^ J) ^ J;
            for (int i2 = (z[1] ^ J) ^ J; i2 < C0086i.f547a.size(); i2++) {
                if (C0086i.f547a.elementAt(i2) != null) {
                    i = (z[0] ^ J) ^ J;
                    break;
                }
            }
            if (i == 0) {
                t = (z[1] ^ J) ^ J;
                C0075cu.b.e(Y.b("+\u001dǞ\u0006H\u0006\u0081O\u001b\u001e\u0007\u000b\u0004E\u0006\u001d\u0007\u001b\tG\f\u0004\u001c\u0007H\u0006\u008f\u0004\u0000E3\u001a\u001c\u001aN4\u0003\f\u001e\u0003"), (z[1] ^ J) ^ J);
                return;
            }
            int size = C0086i.f547a.size();
            for (int i3 = (z[1] ^ J) ^ J; i3 < size; i3++) {
                int i4 = ((C0086i.u + ((z[0] ^ J) ^ J)) + i3) % size;
                C0016ap c0016ap = (C0016ap) C0086i.f547a.elementAt(i4);
                if (c0016ap != null && ((a(c0016ap) <= ((z[3] ^ J) ^ J) || c0016ap.af == 0) && m269a(c0016ap) && (C0086i.z == ((z[4] ^ J) ^ J) || C0086i.z == c0016ap.a.S || System.currentTimeMillis() - C0086i.g >= 1000))) {
                    if (c0016ap.a.em == ((z[5] ^ J) ^ J)) {
                        if (C0086i.z != c0016ap.a.S) {
                            C0086i.z = c0016ap.a.S;
                            C0086i.g = System.currentTimeMillis();
                        }
                        C0086i.u = i4;
                        C0016ap c0016ap2 = C0059ce.m206c().f258d;
                        b(c0016ap);
                        C0086i.a(c0016ap);
                        if (c0016ap2 == null || c0016ap2 == c0016ap) {
                            return;
                        }
                        a = c0016ap2;
                        o = System.currentTimeMillis() + ((long) G);
                        return;
                    }
                    if (c0016ap.a.em == ((z[0] ^ J) ^ J) || c0016ap.a.em == ((z[6] ^ J) ^ J) || c0016ap.a.em == ((z[7] ^ J) ^ J)) {
                        cO cOVar = C0059ce.m206c().f242e;
                        C0059ce c0059ce = C0059ce.m206c().f254m;
                        int i5 = (z[1] ^ J) ^ J;
                        if (cOVar != null && C0086i.a(cOVar) <= c0016ap.di + ((z[8] ^ J) ^ J)) {
                            i5 = (z[0] ^ J) ^ J;
                        } else if (c0059ce != null && C0086i.a(c0059ce) <= c0016ap.di + ((z[8] ^ J) ^ J)) {
                            i5 = (z[0] ^ J) ^ J;
                        }
                        if (i5 != 0) {
                            if (C0086i.z != c0016ap.a.S) {
                                C0086i.z = c0016ap.a.S;
                                C0086i.g = System.currentTimeMillis();
                            }
                            C0086i.u = i4;
                            if (C0059ce.m206c().f258d != c0016ap) {
                                if (c == null) {
                                    c = C0059ce.m206c().f258d;
                                }
                                C0075cu.m227a().a(c0016ap, (z[0] ^ J) ^ J);
                                e((z[9] ^ J) ^ J);
                                return;
                            }
                            if (cOVar != null) {
                                cT cTVar = new cT(Y.b("\u001e8\u0001\u0005"));
                                cTVar.addElement(cOVar);
                                C0014an.a().a(cTVar, new cT(Y.b("\u001e6\u0006\u0006\u001a")), (z[4] ^ J) ^ J);
                            } else {
                                cT cTVar2 = new cT(Y.b("\u001e6\u0006\u0006\u001a"));
                                cTVar2.addElement(c0059ce);
                                C0014an.a().a(new cT(Y.b("\u001e8\u0001\u0005")), cTVar2, (z[0] ^ J) ^ J);
                            }
                            C0086i.a(c0016ap);
                            if (c != null && c != c0016ap) {
                                C0075cu.m227a().a(c, (z[0] ^ J) ^ J);
                            }
                            c = null;
                            return;
                        }
                    }
                }
            }
        } catch (Exception e) {
        }
    }

    public static void R() {
        try {
            P();
            if (!v || c() || E.d() || C0086i.o || C0023aw.f175h == C0059ce.m206c().ht + ((z[2] ^ J) ^ J)) {
                return;
            }
            for (int i = (z[1] ^ J) ^ J; i < C0075cu.c.length; i++) {
                C0016ap c0016ap = C0075cu.c[i];
                if (c0016ap != null && c0016ap.a.S == ((z[10] ^ J) ^ J)) {
                    int i2 = (z[1] ^ J) ^ J;
                    if (E.f18s == 0 && (a(c0016ap) <= 0 || c0016ap.af == 0)) {
                        i2 = (z[0] ^ J) ^ J;
                    } else if (E.f18s == ((z[0] ^ J) ^ J) && ((C0059ce.m206c().aN <= (C0059ce.m206c().ar * ((long) E.aP)) / 100 || C0059ce.m206c().aF <= (C0059ce.m206c().aE * ((long) E.aP)) / 100) && (a(c0016ap) <= 0 || c0016ap.af == 0))) {
                        i2 = (z[0] ^ J) ^ J;
                    }
                    if (i2 != 0) {
                        C0016ap c0016ap2 = C0059ce.m206c().f258d;
                        b(c0016ap);
                        if (E.f18s == 0) {
                            c0016ap.af = System.currentTimeMillis();
                        } else {
                            e((z[11] ^ J) ^ J);
                        }
                        if (c0016ap2 == null || c0016ap2 == c0016ap) {
                            return;
                        }
                        b = c0016ap2;
                        p = System.currentTimeMillis() + ((long) H);
                        return;
                    }
                }
            }
        } catch (Exception e) {
        }
    }
}
