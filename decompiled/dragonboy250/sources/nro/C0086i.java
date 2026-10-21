package nro;

import java.util.Vector;

/* JADX INFO: renamed from: nro.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/i.class */
public class C0086i {
    public static long e;
    public static long f;
    public static long g;
    public static cT a;
    public static int u;
    public static long h;
    public static boolean n;
    public static int v;
    public static cT b;
    public static long i;
    private static int[] w;

    /* JADX INFO: renamed from: w, reason: collision with other field name */
    public static final int f546w;
    public static int x;
    public static long j;
    public static long k;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Vector f547a;
    public static final int y;
    public static long l;
    public static int z;
    public static boolean o;
    public static int A;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static Vector f548b;
    public static int B;

    public static cO c() {
        int iA;
        cO cOVar = null;
        int i2 = (w[4] ^ f546w) ^ f546w;
        for (int i3 = (w[0] ^ f546w) ^ f546w; i3 < C0075cu.f380ae.size(); i3++) {
            cO cOVar2 = (cO) C0075cu.f380ae.elementAt(i3);
            if (cOVar2.jL != 0 && cOVar2.jL != ((w[1] ^ f546w) ^ f546w) && cOVar2.bt > 0 && !cOVar2.dW && (((E.c == 0 && !cOVar2.mo45s()) || ((E.c == ((w[1] ^ f546w) ^ f546w) && cOVar2.mo45s()) || ((E.c == ((w[5] ^ f546w) ^ f546w) && !cOVar2.mo45s() && a.contains(new Integer(cOVar2.bi))) || ((E.c == ((w[6] ^ f546w) ^ f546w) && b.contains(cOVar2.a().S)) || E.c == ((w[7] ^ f546w) ^ f546w))))) && i2 > (iA = C0007ag.a(cOVar2.dS, cOVar2.dY, C0059ce.m206c().gV, C0059ce.m206c().gq)))) {
                i2 = iA;
                cOVar = cOVar2;
            }
        }
        return cOVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(String str, boolean z2) {
        try {
            String[] strArrB = cV.b(str, Y.b("S"));
            if (strArrB == null || strArrB.length == 0) {
                C0075cu.b.e(Y.b(",\u0014\u0000\u000fH\u0016\u0093\f\u0000U\u0005\u000f\u001dE\u0006\u001dẹ\u001b\tF"), (w[0] ^ f546w) ^ f546w);
                return;
            }
            Vector vector = new Vector();
            int i2 = (w[0] ^ f546w) ^ f546w;
            for (int i3 = (w[0] ^ f546w) ^ f546w; i3 < strArrB.length; i3++) {
                String strTrim = strArrB[i3].trim();
                if (strTrim.equals(Y.b("ED"))) {
                    i2 = (w[1] ^ f546w) ^ f546w;
                } else if (strTrim.length() > 0) {
                    vector.addElement(strTrim);
                }
            }
            int iE = (w[2] ^ f546w) ^ f546w;
            if (vector.size() > 0) {
                int i4 = z2 ? v : x;
                if (i4 >= vector.size()) {
                    i4 = (w[0] ^ f546w) ^ f546w;
                }
                iE = Integer.parseInt((String) vector.elementAt(i4));
                int i5 = i4 + 1;
                if (i5 >= vector.size()) {
                    i5 = (w[0] ^ f546w) ^ f546w;
                }
                if (z2) {
                    v = i5;
                } else {
                    x = i5;
                }
            } else if (i2 != 0) {
                iE = C0007ag.e((w[0] ^ f546w) ^ f546w, C0075cu.m227a().br.length);
            }
            if (iE != ((w[2] ^ f546w) ^ f546w)) {
                C0093p.D = (w[0] ^ f546w) ^ f546w;
                C0093p.f(iE);
            }
            A = (w[0] ^ f546w) ^ f546w;
            j = System.currentTimeMillis();
            i = System.currentTimeMillis() + 2500;
        } catch (Exception e2) {
            C0075cu.b.e(Y.b("$Ả\u0007GŹẮ\u001c\u0007H\u0011ỏ\t\u000fE\u0019\u0007\u001dT"), (w[0] ^ f546w) ^ f546w);
            if (z2) {
                v = (w[0] ^ f546w) ^ f546w;
            } else {
                x = (w[0] ^ f546w) ^ f546w;
            }
        }
    }

    public static int a(C0059ce c0059ce) {
        return (int) Math.sqrt(((C0059ce.m206c().gV - c0059ce.gV) * (C0059ce.m206c().gV - c0059ce.gV)) + ((C0059ce.m206c().gq - c0059ce.gq) * (C0059ce.m206c().gq - c0059ce.gq)));
    }

    public static int a(cO cOVar) {
        return (int) Math.sqrt(((C0059ce.m206c().gV - cOVar.dS) * (C0059ce.m206c().gV - cOVar.dS)) + ((C0059ce.m206c().gq - cOVar.dY) * (C0059ce.m206c().gq - cOVar.dY)));
    }

    public static cO d() {
        int iIndexOf;
        int iA;
        cO cOVar = null;
        int i2 = (w[4] ^ f546w) ^ f546w;
        for (int i3 = (w[0] ^ f546w) ^ f546w; i3 < C0075cu.f380ae.size(); i3++) {
            cO cOVar2 = (cO) C0075cu.f380ae.elementAt(i3);
            if (cOVar2.jL != 0 && cOVar2.jL != ((w[1] ^ f546w) ^ f546w) && cOVar2.bt > 0 && !cOVar2.dW) {
                int i4 = (w[0] ^ f546w) ^ f546w;
                if (E.aM == ((w[2] ^ f546w) ^ f546w)) {
                    boolean zMo45s = cOVar2.mo45s();
                    switch (E.c) {
                        case 0:
                            if (!zMo45s) {
                                i4 = (w[1] ^ f546w) ^ f546w;
                            }
                            break;
                        case 1:
                            if (zMo45s) {
                                i4 = (w[1] ^ f546w) ^ f546w;
                            }
                            break;
                        case 2:
                            if (a.contains(new Integer(cOVar2.bi)) && (!zMo45s || E.as != 0)) {
                                i4 = (w[1] ^ f546w) ^ f546w;
                            }
                            break;
                        case 3:
                            if (b.contains(cOVar2.a().S) && (!zMo45s || E.as != 0)) {
                                i4 = (w[1] ^ f546w) ^ f546w;
                            }
                            break;
                        case 4:
                            String str = E.w;
                            if (str != null && (iIndexOf = str.indexOf((w[8] ^ f546w) ^ f546w)) != ((w[2] ^ f546w) ^ f546w)) {
                                String strTrim = str.substring((w[0] ^ f546w) ^ f546w, iIndexOf).trim();
                                String strTrim2 = str.substring(iIndexOf + ((w[1] ^ f546w) ^ f546w)).trim();
                                if (strTrim2.indexOf((w[8] ^ f546w) ^ f546w) == ((w[2] ^ f546w) ^ f546w) && strTrim.length() > 0 && strTrim2.length() > 0) {
                                    try {
                                        long j2 = Long.parseLong(strTrim);
                                        long j3 = Long.parseLong(strTrim2);
                                        if (cOVar2.bt >= j2 && cOVar2.bt <= j3 && (!zMo45s || E.as != 0)) {
                                            i4 = (w[1] ^ f546w) ^ f546w;
                                        }
                                    } catch (NumberFormatException e2) {
                                    }
                                }
                            }
                            break;
                        case 5:
                            i4 = (w[1] ^ f546w) ^ f546w;
                            break;
                    }
                } else if (C0007ag.a(cOVar2.dS, cOVar2.dY, E.az, E.aw) <= E.aM) {
                    i4 = (w[1] ^ f546w) ^ f546w;
                }
                if (i4 != 0 && i2 > (iA = a(cOVar2))) {
                    i2 = iA;
                    cOVar = cOVar2;
                }
            }
        }
        return cOVar;
    }

    public static void d(int i2) {
        if (f548b.size() > 0 && C0059ce.m206c().N.size() <= 0) {
            C0075cu.b.e(Y.b("Ÿ\u0014\u0000\u0000H\u0011ố\u0006H\u0011ẁG\u0004\fẵ\u001aH\u0006\u0005\u000e\u0004\t^O\u001e\u0000\u0007G\u0004\u0097\u001c\bHŤẍ\u000eFK\\"), (w[0] ^ f546w) ^ f546w);
            return;
        }
        D();
        C0016ap c0016ap = (C0073cs.cS ? C0075cu.c : C0075cu.f382d)[i2];
        int i3 = (w[2] ^ f546w) ^ f546w;
        for (int i4 = (w[0] ^ f546w) ^ f546w; i4 < f547a.size(); i4++) {
            C0016ap c0016ap2 = (C0016ap) f547a.elementAt(i4);
            if (c0016ap2 != null && c0016ap2.a.S == c0016ap.a.S) {
                i3 = i4;
                break;
            }
        }
        if (i3 != ((w[2] ^ f546w) ^ f546w)) {
            f547a.setElementAt(null, i3);
            C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096N\u001f\u009b\u0004R")).append(c0016ap.a.b).append(Y.b("H\u001e\u0006Ẩ\u0001E\u0016\u000e\u0006\u001dN\u0014\u0089\u0006\u001aO\t\u0000\u001a\bH\u0016\u0019\u0006\u0004\u0019")).toString(), (w[0] ^ f546w) ^ f546w);
            H();
            return;
        }
        int i5 = (w[2] ^ f546w) ^ f546w;
        for (int i6 = (w[0] ^ f546w) ^ f546w; i6 < f547a.size(); i6++) {
            if (f547a.elementAt(i6) == null) {
                i5 = i6;
                break;
            }
        }
        if (i5 != ((w[2] ^ f546w) ^ f546w)) {
            f547a.setElementAt(c0016ap, i5);
            C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096N\u0013\u0000\u008f\u001fO")).append(c0016ap.a.b).append(Y.b("H\u0003\u008e\bH\u0001\u0013\u0001\u0000U\u001d\u0086\u000b\rR\u000e\u001d\u0001\u0001G\u001b\u000e\u001b\u0003\u0004UF4\u0004\n\u0006O")).append(i5 + ((w[1] ^ f546w) ^ f546w)).append(Y.b("A")).toString(), (w[0] ^ f546w) ^ f546w);
        } else if (f547a.size() >= ((w[3] ^ f546w) ^ f546w)) {
            C0075cu.b.e(Y.b(",\u0014\u0000\u000fH\u0016\u0093\f\u0000U\u000f\u0012\u001c\nR\u001c\u0003\u001c\u0002\u000bHŴ\u0091OŹỒ\u0017GYUR\u001c\u0004\u001a\u001aF"), (w[0] ^ f546w) ^ f546w);
            return;
        } else {
            f547a.addElement(c0016ap);
            C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096N\u0013\u0000\u008f\u001fO")).append(c0016ap.a.b).append(Y.b("H\u0003\u008e\bH\u0001\u0013\u0001\u0000U\u001d\u0086\u000b\rR\u000e\u001d\u0001\u0001G\u001b\u000e\u001b\u0003\u0004UF4\u0004\n\u0006O")).append(f547a.size()).append(Y.b("A")).toString(), (w[0] ^ f546w) ^ f546w);
        }
        H();
    }

    public static void D() {
        if (f548b.size() <= 0 || C0059ce.m206c().N.size() <= 0) {
            return;
        }
        f547a.removeAllElements();
        for (int i2 = (w[0] ^ f546w) ^ f546w; i2 < f548b.size(); i2++) {
            int iIntValue = ((Integer) f548b.elementAt(i2)).intValue();
            if (iIntValue == ((w[2] ^ f546w) ^ f546w)) {
                f547a.addElement(null);
            } else {
                f547a.addElement(C0089l.a(iIntValue));
            }
        }
        f548b.removeAllElements();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void E() {
        try {
            D();
            int i2 = (w[0] ^ f546w) ^ f546w;
            for (int i3 = (w[0] ^ f546w) ^ f546w; i3 < f547a.size(); i3++) {
                if (f547a.elementAt(i3) != null) {
                    i2 = (w[1] ^ f546w) ^ f546w;
                    break;
                }
            }
            if (i2 == 0) {
                o = (w[0] ^ f546w) ^ f546w;
                C0075cu.b.e(Y.b("+\u001dǞ\u0006H\u0006\u0081O\u001b\u001e\u0007\u000b\u0004E\u0006\u001d\u0007\u001b\tG\f\u0004\u001c\u0007H\u0006\u008f\u0004\u0000E&\u008f\u0006U=\u0086\u001c"), (w[0] ^ f546w) ^ f546w);
                return;
            }
            if (C0089l.c() || C0059ce.m206c().bN || C0085h.m || C0075cu.bV || C0059ce.m206c().hw == ((w[9] ^ f546w) ^ f546w) || C0059ce.m206c().aN <= 0 || C0059ce.m206c().f247bV || C0059ce.m206c().cD || C0059ce.m206c().w() || C0059ce.m206c().hw == ((w[5] ^ f546w) ^ f546w) || C0059ce.m206c().hw == ((w[3] ^ f546w) ^ f546w) || C0059ce.m206c().hw == ((w[7] ^ f546w) ^ f546w)) {
                return;
            }
            if (E.f22v == 0) {
                cO cOVar = C0059ce.m206c().f242e;
                if (cOVar == null) {
                    j = System.currentTimeMillis();
                    B = (w[2] ^ f546w) ^ f546w;
                } else if (cOVar.bi != B || cOVar.bt < f) {
                    B = cOVar.bi;
                    f = cOVar.bt;
                    j = System.currentTimeMillis();
                } else if (System.currentTimeMillis() - j > 5000) {
                    a(E.v, (w[0] ^ f546w) ^ f546w);
                    B = (w[2] ^ f546w) ^ f546w;
                    return;
                }
            }
            if (System.currentTimeMillis() < i) {
                return;
            }
            cO cOVarD = d();
            if (cOVarD == null) {
                C0059ce.m206c().f242e = null;
                if (!C0093p.D && E.f21u == 0 && System.currentTimeMillis() - l > 1000) {
                    a(E.p, (w[1] ^ f546w) ^ f546w);
                    l = System.currentTimeMillis();
                    return;
                }
                return;
            }
            l = System.currentTimeMillis();
            C0059ce.m206c().f242e = cOVarD;
            int i4 = cOVarD.dS;
            int i5 = cOVarD.dY;
            int iA = E.a(i4);
            if (E.f16r == ((w[5] ^ f546w) ^ f546w)) {
                Q.c(cOVarD);
                i = System.currentTimeMillis() + 200;
            } else if (cOVarD.a().ag == ((w[7] ^ f546w) ^ f546w)) {
                int iAbs = Math.abs(C0059ce.m206c().gV - i4);
                int iAbs2 = Math.abs(C0059ce.m206c().gq - i5);
                if (iAbs > ((w[10] ^ f546w) ^ f546w)) {
                    if (E.f16r == 0) {
                        C0059ce.m206c().f232a = new cR(i4, iA);
                        return;
                    } else {
                        if (E.f16r == ((w[1] ^ f546w) ^ f546w)) {
                            E.a(i4, iA);
                            i = System.currentTimeMillis() + 200;
                            return;
                        }
                        return;
                    }
                }
                if (iAbs2 > ((w[11] ^ f546w) ^ f546w)) {
                    E.a(i4, i5);
                    C0059ce.m206c().hw = (w[1] ^ f546w) ^ f546w;
                    i = System.currentTimeMillis() + 200;
                    return;
                }
            } else if (E.f16r == 0) {
                C0059ce.m206c().f232a = new cR(i4, i5);
            } else if (E.f16r == ((w[1] ^ f546w) ^ f546w)) {
                E.a(i4, iA);
                i = System.currentTimeMillis() + 200;
            }
            C0016ap c0016ap = null;
            C0016ap[] c0016apArr = C0073cs.cS ? C0075cu.c : C0075cu.f382d;
            if (f547a.isEmpty() && f548b.isEmpty() && n) {
                for (int i6 = (w[0] ^ f546w) ^ f546w; i6 < ((w[3] ^ f546w) ^ f546w); i6++) {
                    f547a.addElement(null);
                }
                f547a.setElementAt(c0016apArr[(w[0] ^ f546w) ^ f546w], (w[0] ^ f546w) ^ f546w);
            }
            int size = f547a.size();
            for (int i7 = (w[0] ^ f546w) ^ f546w; i7 < size; i7++) {
                int i8 = ((u + ((w[1] ^ f546w) ^ f546w)) + i7) % size;
                C0016ap c0016ap2 = (C0016ap) f547a.elementAt(i8);
                if (c0016ap2 != null) {
                    C0016ap c0016ap3 = null;
                    for (int i9 = (w[0] ^ f546w) ^ f546w; i9 < c0016apArr.length; i9++) {
                        if (c0016apArr[i9] != null && c0016apArr[i9].a.S == c0016ap2.a.S) {
                            c0016ap3 = c0016apArr[i9];
                            break;
                        }
                    }
                    if (c0016ap3 != null && System.currentTimeMillis() - c0016ap3.af >= c0016ap3.eh + ((w[12] ^ f546w) ^ f546w)) {
                        if (C0059ce.m206c().aF >= (c0016ap3.a.ek == ((w[5] ^ f546w) ^ f546w) ? 1L : c0016ap3.a.ek != ((w[1] ^ f546w) ^ f546w) ? c0016ap3.ee : (((long) c0016ap3.ee) * C0059ce.m206c().aE) / 100) && (z == ((w[2] ^ f546w) ^ f546w) || z == c0016ap3.a.S || System.currentTimeMillis() - g >= 1000)) {
                            c0016ap = c0016ap3;
                            u = i8;
                            break;
                        }
                    }
                }
            }
            if (c0016ap != null) {
                if (z != c0016ap.a.S) {
                    z = c0016ap.a.S;
                    g = System.currentTimeMillis();
                }
                if (c0016ap != C0059ce.m206c().f258d) {
                    C0075cu.m227a().a(c0016ap, (w[1] ^ f546w) ^ f546w);
                }
                if (c0016ap.a.S == ((w[13] ^ f546w) ^ f546w)) {
                    cT cTVar = new cT(Y.b("\u0005\f-\u000f\t\u0017"));
                    cTVar.addElement(C0059ce.m206c());
                    C0014an.a().a(new cT(""), cTVar, (w[5] ^ f546w) ^ f546w);
                    a(c0016ap);
                } else if (c0016ap.a.em == ((w[1] ^ f546w) ^ f546w) && C0059ce.m206c().f242e != null && a(C0059ce.m206c().f242e) <= c0016ap.di + ((w[10] ^ f546w) ^ f546w)) {
                    cT cTVar2 = new cT(Y.b("\u001e8\u0001\u0005"));
                    cTVar2.addElement(C0059ce.m206c().f242e);
                    C0014an.a().a(cTVar2, new cT((String) null), (w[2] ^ f546w) ^ f546w);
                    a(c0016ap);
                } else if (c0016ap.a.em == ((w[6] ^ f546w) ^ f546w)) {
                    C0075cu.m227a().d(c0016ap);
                    a(c0016ap);
                    C0089l.e((w[14] ^ f546w) ^ f546w);
                }
            }
        } catch (Exception e2) {
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m265a(cO cOVar) {
        if (a.contains(new Integer(cOVar.bi))) {
            a.removeElement(new Integer(cOVar.bi));
            C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096N\u001f\u009b\u0004R\u001e\u001d\u0094\u0007GặE\u0004ẤH\u0001\u001c\u008aH")).append(cOVar.bi).append(Y.b("H\u001e\u0006Ẩ\u0001E\u0016\u000e\u0006\u001dN\u0014\u0089\u0006\u001aO\u001c\u0095\u0000G\u001b\u0084\u0006")).toString(), (w[0] ^ f546w) ^ f546w);
        } else {
            a.addElement(new Integer(cOVar.bi));
            C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096N\u0013\u0000\u008f\u001fO\u0019\u0000\u008f\u000eHẺR\u0019ảU\u001a\u0015\u0085E")).append(cOVar.bi).append(Y.b("H\u0003\u008e\bH\u0001\u0013\u0001\u0000U\u001d\u0086\u000b\rR\u001b\u0088\u001bN\u0014\u0089\u0011")).toString(), (w[0] ^ f546w) ^ f546w);
        }
    }

    private static void F() {
        w = new int[16];
        w[0] = (12 ^ 51) & ((147 ^ 172) ^ (-1));
        w[1] = " ".length();
        w[2] = -" ".length();
        w[3] = (((1 + 1) - (-46)) + 93) ^ (((76 + 13) - 46) + 92);
        w[4] = (-((-8451) & 14787)) & (-16433) & 32767;
        w[5] = "  ".length();
        w[6] = "   ".length();
        w[7] = 146 ^ 150;
        w[8] = (11 ^ 103) ^ (1 ^ 64);
        w[9] = (((128 + 87) - 58) + 11) ^ (((136 + 101) - 190) + 119);
        w[10] = (84 ^ 124) ^ (144 ^ 136);
        w[11] = (57 ^ 114) ^ (48 ^ 83);
        w[12] = 227 ^ 162;
        w[13] = (((151 + 140) - 150) + 11) ^ (((22 + 42) - (-85)) + 10);
        w[14] = (-((-17163) & 28431)) & (-4114) & 16381;
        w[15] = (-16909) & 574941836;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void G() {
        try {
            String strD = C0008ah.d(Y.b("\u0004\u001c\u001d\u0013;\u000e\u001b\u0003\u0004\u0006/\u0012\u001c\n"));
            f548b.removeAllElements();
            if (strD == null || strD.equals("")) {
                for (int i2 = (w[0] ^ f546w) ^ f546w; i2 < ((w[3] ^ f546w) ^ f546w); i2++) {
                    f548b.addElement(new Integer((w[2] ^ f546w) ^ f546w));
                }
                n = (w[1] ^ f546w) ^ f546w;
                return;
            }
            String[] strArrB = cV.b(strD, Y.b("S"));
            for (int i3 = (w[0] ^ f546w) ^ f546w; i3 < ((w[3] ^ f546w) ^ f546w); i3++) {
                int i4 = (w[2] ^ f546w) ^ f546w;
                if (i3 < strArrB.length) {
                    try {
                        i4 = Integer.parseInt(strArrB[i3]);
                    } catch (Exception e2) {
                    }
                }
                f548b.addElement(new Integer(i4));
            }
            n = (w[1] ^ f546w) ^ f546w;
        } catch (Exception e3) {
        }
    }

    public static void b(cO cOVar) {
        if (b.contains(cOVar.a().S)) {
            b.removeElement(cOVar.a().S);
            C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096N\u001f\u009b\u0004R")).append(cOVar.a().S).append(Y.b("H\u001e\u0006Ẩ\u0001E\u0016\u000e\u0006\u001dN\u0014\u0089\u0006\u001aO\u001c\u0095\u0000G\u001b\u0084\u0006")).toString(), (w[0] ^ f546w) ^ f546w);
        } else {
            b.addElement(cOVar.a().S);
            C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096N\u0013\u0000\u008f\u001fO")).append(cOVar.a().S).append(Y.b("H\u0003\u008e\bH\u0001\u0013\u0001\u0000U\u001d\u0086\u000b\rR\u001b\u0088\u001bN\u0014\u0089\u0011")).toString(), (w[0] ^ f546w) ^ f546w);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    static {
        F();
        y = w[6];
        f548b = new Vector();
        n = w[0];
        z = w[2];
        u = w[2];
        B = w[2];
        k = 0L;
        A = w[0];
        j = 0L;
        h = 0L;
        f = 0L;
        B = w[2];
        x = w[0];
        f547a = new Vector();
        a = new cT(Y.b("\u0005\u001a\f.,"));
        b = new cT(Y.b("\u0005\u001a\f))(7"));
        v = w[0];
        l = System.currentTimeMillis();
        f546w = w[15];
    }

    public static void H() {
        if (f548b.size() <= 0 || C0059ce.m206c().N.size() > 0) {
            D();
            try {
                String string = "";
                for (int i2 = (w[0] ^ f546w) ^ f546w; i2 < ((w[3] ^ f546w) ^ f546w); i2++) {
                    if (i2 < f547a.size()) {
                        C0016ap c0016ap = (C0016ap) f547a.elementAt(i2);
                        string = new StringBuffer().append(string).append(c0016ap != null ? c0016ap.a.S : (w[2] ^ f546w) ^ f546w).append(Y.b("S")).toString();
                    } else {
                        string = new StringBuffer().append(string).append(Y.b("EDU")).toString();
                    }
                }
                C0008ah.b(Y.b("\u0004\u001c\u001d\u0013;\u000e\u001b\u0003\u0004\u0006/\u0012\u001c\n"), string);
            } catch (Exception e2) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(C0016ap c0016ap) {
        c0016ap.bu = (w[1] ^ f546w) ^ f546w;
        c0016ap.af = System.currentTimeMillis();
    }
}
