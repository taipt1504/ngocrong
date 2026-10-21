package nro;

/* JADX INFO: renamed from: nro.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/u.class */
public class C0098u {
    public static String d;
    public static String e;
    public static String f;
    public static String g;
    public static String h;
    public static final int Y;
    public static String i;
    public static String j;
    public static String k;
    public static String l;
    private static int[] I;
    public static String m;

    static {
        al();
        j = Y.b("<Ấ\rGŹẼR\f\u0000Ổ\u0017");
        m = Y.b("<Ấ\rGŹẼR\b\t\u0018\u000b");
        l = Y.b("%\u0095\u001bG\u0006Ấ\u001cO\n\u0014\r\f\u000f\u0017\u001d\u001a\u0006\u0011");
        i = Y.b(";ẜ\rG\u0005Ễ\u001c\u0007HŤẩG\u001cẈ");
        k = Y.b(",\u0010\u0002\u0006\u0011E\n\u0002\t\u0005");
        h = Y.b(",\u0010\u0002\u0006\u0011E\u001e\u0000\u000f\u001c\u0000");
        d = Y.b(",\u0014\u0000\u000fH\u0016\u0093\f\u0000U\u0007\u0013\r\b");
        f = Y.b("#\u001d\u0001Ễ\u0006\u0002R\f\u0089\u0016\u0006G\u0006\rễ\u001b");
        g = Y.b("#\u001d\u0001Ễ\u0006\u0002R\f\u0089\u0016\u0006G\u001c\u0085\u001cO\u001b\u0094\u001a");
        e = Y.b("<\u001dẇG\u001cẔRǟ\u001dU\u001a\u000e\u0082\u000bRGYX_WA_");
        Y = I[5];
    }

    private static void al() {
        I = new int[6];
        I[0] = ((47 ^ 85) ^ (45 ^ 71)) & (((202 ^ 173) ^ (43 ^ 92)) ^ (-" ".length()));
        I[1] = " ".length();
        I[2] = 200 ^ 194;
        I[3] = -" ".length();
        I[4] = (-1) & 16777215;
        I[5] = (-5211) & 574930138;
    }

    public static void Z() {
        C0060cf c0060cfA = C0060cf.a();
        if (c0060cfA.dz != null) {
            if (c0060cfA.dz.equals(f) || c0060cfA.dz.equals(g) || c0060cfA.dz.equals(i) || c0060cfA.dz.equals(j) || c0060cfA.dz.equals(m) || c0060cfA.dz.equals(l) || c0060cfA.dz.equals(k) || c0060cfA.dz.equals(h) || c0060cfA.dz.equals(d) || c0060cfA.dz.equals(e)) {
                am();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(String str, String str2, int i2) {
        C0060cf.a().t.f326a = Y.b("Ÿ\u0086\u0000\u0000");
        C0060cf.a().dz = str;
        C0060cf.a().i.ag = str2;
        C0060cf.a().i.t("");
        C0060cf.a().P = "";
        if (C0073cs.f344a == null) {
            C0060cf.a().bj = (I[1] ^ Y) ^ Y;
            C0060cf.a().i.T(i2);
            if (C0073cs.cS) {
                C0060cf.a().i.ek();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c(String str) {
        String str2 = C0060cf.a().dz;
        if (str2 == null) {
            return (I[0] ^ Y) ^ Y;
        }
        if (((str2.equals(e) || str2.equals(f) || str2.equals(g) || str2.equals(h) || str2.equals(j) || str2.equals(k) || str2.equals(m) || str2.equals(l) || str2.equals(i) || str2.equals(d)) ? (I[1] ^ Y) ^ Y : (I[0] ^ Y) ^ Y) == 0) {
            return (I[0] ^ Y) ^ Y;
        }
        try {
            if (str2.equals(e)) {
                try {
                    int i2 = Integer.parseInt(str);
                    int i3 = Integer.parseInt(C0060cf.a().P);
                    if (i2 < ((I[1] ^ Y) ^ Y) || i2 > ((I[2] ^ Y) ^ Y)) {
                        C0075cu.b.e(Y.b(";\u0019\u0001\u0013H\u0004\u0007\u001b\u0007U\u001aẌHT_^X"), (I[0] ^ Y) ^ Y);
                    } else {
                        C0016ap c0016apA = C0089l.a(i3);
                        if (c0016apA != null) {
                            if (C0086i.f547a.size() < ((I[2] ^ Y) ^ Y)) {
                                while (C0086i.f547a.size() < ((I[2] ^ Y) ^ Y)) {
                                    C0086i.f547a.addElement(null);
                                }
                            }
                            for (int i4 = (I[0] ^ Y) ^ Y; i4 < C0086i.f547a.size(); i4++) {
                                C0016ap c0016ap = (C0016ap) C0086i.f547a.elementAt(i4);
                                if (c0016ap != null && c0016ap.a.S == i3) {
                                    C0086i.f547a.setElementAt(null, i4);
                                }
                            }
                            C0086i.f547a.setElementAt(c0016apA, i2 - ((I[1] ^ Y) ^ Y));
                            C0086i.H();
                            C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096NŶở\u0011R")).append(c0016apA.a.b).append(Y.b("H\u0003\u008e\bH\u0016\u001e\u0000\u001cU\u000f\u0012\u001c\nR")).append(i2).toString(), (I[0] ^ Y) ^ Y);
                        }
                    }
                } catch (Exception e2) {
                    C0075cu.b.e(Y.b(">\u0000\u0007G\u0004\u0097\u001c\bH\u001b\u0006Ị\u0018E\u0001ẾH\u0001ẅGYHC_"), (I[0] ^ Y) ^ Y);
                }
            } else if (str2.equals(f)) {
                try {
                    int i5 = Integer.parseInt(str);
                    if (str.length() == 0) {
                        E.aD = (I[3] ^ Y) ^ Y;
                    } else if (i5 > 0) {
                        E.aD = i5;
                    } else {
                        C0075cu.b.e(Y.b("#\u001d\u009a\t\u000fE\u0006\u0007ẫUſỐ\u001cE\u0015\u0006\u0089U\u001a\u0015ảENRHE"), (I[0] ^ Y) ^ Y);
                    }
                    C0075cu.b.e(new StringBuffer().append(Y.b("#\u001d\u0001Ễ\u0006\u0002R\f\u0089\u0016\u0006G\u0006\rễ\u001bRU")).append(String.valueOf(E.aD)).toString(), (I[0] ^ Y) ^ Y);
                    C0008ah.b(Y.b(",\u001c\u001d\u0013\t\u000b\u0011\n)\u0000\u001a\b8\f\u0011\u0004"), String.valueOf(E.aD));
                } catch (Exception e3) {
                    C0075cu.b.e(Y.b(">\u0000\u0007G\u0004\u0097\u001c\bH\u001b\u0006Ị\u0018E\u0001Ế"), (I[0] ^ Y) ^ Y);
                }
            } else if (str2.equals(g)) {
                try {
                    int i6 = Integer.parseInt(str);
                    if (str.length() == 0) {
                        E.aM = (I[3] ^ Y) ^ Y;
                    } else if (i6 > 0) {
                        E.aM = i6;
                    } else {
                        C0075cu.b.e(Y.b("#\u001d\u009a\t\u000fE\u0006\u0007ẫUſỐ\u001cE\u0015\u0006\u0089U\u001a\u0015ảENRHE"), (I[0] ^ Y) ^ Y);
                    }
                    E.az = C0059ce.m206c().gV;
                    E.aw = C0059ce.m206c().gq;
                    C0075cu.b.e(new StringBuffer().append(Y.b("#\u001d\u0001Ễ\u0006\u0002R\f\u0089\u0016\u0006G\u001c\u0085\u001cO\u001b\u0094\u001a]H")).append(String.valueOf(E.aM)).append(Y.b("H\u0001ỏ\u000eHM")).append(E.az).append(Y.b("D")).append(E.aw).append(Y.b("A")).toString(), (I[0] ^ Y) ^ Y);
                    C0008ah.b(Y.b(":\u0014\u0000\u0000\r1\u0013\u0001;\u0014\u001a"), String.valueOf(E.aM));
                } catch (Exception e4) {
                    C0075cu.b.e(Y.b(">\u0000\u0007G\u0004\u0097\u001c\bH\u001b\u0006Ị\u0018E\u0001Ế"), (I[0] ^ Y) ^ Y);
                }
            } else if (str2.equals(h)) {
                try {
                    C0081d.g = Integer.parseInt(str);
                    C0075cu.b.e(new StringBuffer().append(Y.b(",\u0010\u0002\u0006\u0011E\u001e\u0000\u000f\u001c\u0000]H")).append(C0081d.g).append(Y.b("\u0005\u0006")).toString(), (I[0] ^ Y) ^ Y);
                    C0008ah.b(Y.b(",\u0010\u0002\u0006\u0011)\u001d\b\u0001\u001b"), String.valueOf(C0081d.g));
                } catch (Exception e5) {
                    C0075cu.b.e(Y.b(">\u0000\u0007G\u0004\u0097\u001c\bH\u001b\u0006Ị\u0018E\u0001Ế"), (I[0] ^ Y) ^ Y);
                }
            } else if (str2.equals(j)) {
                try {
                    E.au = Integer.parseInt(str);
                    C0075cu.b.e(new StringBuffer().append(Y.b("<Ấ\rGŹẼR\f\u0000Ổ\u0017]H")).append(E.au).toString(), (I[0] ^ Y) ^ Y);
                    C0008ah.b(Y.b(";\u0005\u000b\u0002\f&\u001a\u000e\u001a"), String.valueOf(E.au));
                } catch (Exception e6) {
                    C0075cu.b.e(Y.b(">\u0000\u0007G\u0004\u0097\u001c\bH\u001b\u0006Ị\u0018E\u0001Ế"), (I[0] ^ Y) ^ Y);
                }
            } else if (str2.equals(k)) {
                try {
                    E.I = Long.parseLong(str);
                    C0075cu.b.e(new StringBuffer().append(Y.b(",\u0010\u0002\u0006\u0011E\n\u0002\t\u0005TG")).append(E.I).append(Y.b("\u0005\u0006")).toString(), (I[0] ^ Y) ^ Y);
                    C0008ah.b(Y.b(",\u0010\u0002\u0006\u0011=\u001f\u000e\u0018"), String.valueOf(E.I));
                } catch (Exception e7) {
                    C0075cu.b.e(Y.b(">\u0000\u0007G\u0004\u0097\u001c\bH\u001b\u0006Ị\u0018E\u0001Ế"), (I[0] ^ Y) ^ Y);
                }
            } else if (str2.equals(m)) {
                try {
                    long j2 = Long.parseLong(str);
                    if (j2 < 0 || j2 > 100) {
                        C0075cu.b.e(Y.b("<Ấ\rGŹẼR\b\t\u0018\u000bG\u001cẎR_HŤố\tHTB_"), (I[0] ^ Y) ^ Y);
                    } else {
                        E.N = 100 - j2;
                        C0075cu.b.e(new StringBuffer().append(Y.b("<Ấ\rGŹẼR\b\t\u0018\u000b]H")).append(j2).toString(), (I[0] ^ Y) ^ Y);
                        C0008ah.b(Y.b(";\u0005\u000b\u0002\f\"\u0013\u0002\r"), String.valueOf(E.N));
                    }
                } catch (Exception e8) {
                    C0075cu.b.e(Y.b(">\u0000\u0007G\u0004\u0097\u001c\bH\u001b\u0006Ị\u0018E\u0001Ế"), (I[0] ^ Y) ^ Y);
                }
            } else if (str2.equals(l)) {
                try {
                    int i7 = Integer.parseInt(str);
                    if (i7 < ((I[3] ^ Y) ^ Y) || i7 > ((I[4] ^ Y) ^ Y)) {
                        C0075cu.b.e(Y.b("%\u0095\u001bG\u0006Ấ\u001cO\u001cẞNJYEţỐ\u0006U_Q_RE]Y@"), (I[0] ^ Y) ^ Y);
                    } else {
                        E.aF = i7;
                        C0008ah.b(Y.b("+\u001a\u0002\b\u001a'5"), String.valueOf(E.aF));
                    }
                } catch (Exception e9) {
                    C0075cu.b.e(Y.b(">\u0000\u0007G\u0004\u0097\u001c\bH\u001b\u0006Ị\u0018E\u0001Ế"), (I[0] ^ Y) ^ Y);
                }
            } else if (str2.equals(i)) {
                try {
                    E.H = Long.parseLong(str);
                    C0008ah.b(Y.b("8\u001a\u0019\u0002\u001a5\u0017\u001b"), String.valueOf(E.H));
                    E.a().d(Y.b("\u0007\u0000\u001a"));
                } catch (Exception e10) {
                    C0075cu.b.e(Y.b(">\u0000\u0007G\u0004\u0097\u001c\bH\u001b\u0006Ị\u0018E\u0001Ế"), (I[0] ^ Y) ^ Y);
                }
            } else if (str2.equals(d)) {
                X.H = str;
                C0075cu.b.e(new StringBuffer().append(Y.b(",\u0014\u0000\u000fH\u0016\u0093\f\u0000U\u0007\u0013\r\bHO")).append(X.H).toString(), (I[0] ^ Y) ^ Y);
                C0008ah.b(Y.b("!\u0001\u000b\n+\n\u001c\t\u0001\u0012"), X.H);
            }
        } catch (Exception e11) {
        }
        am();
        return (I[1] ^ Y) ^ Y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void am() {
        C0060cf c0060cfA = C0060cf.a();
        c0060cfA.dz = new StringBuffer().append(aM.bH).append(Y.b("H")).toString();
        c0060cfA.i.ag = aM.bH;
        c0060cfA.P = "";
        c0060cfA.i.t("");
        c0060cfA.i.bh = (I[0] ^ Y) ^ Y;
        c0060cfA.i.T((I[0] ^ Y) ^ Y);
        c0060cfA.bj = (I[0] ^ Y) ^ Y;
    }
}
