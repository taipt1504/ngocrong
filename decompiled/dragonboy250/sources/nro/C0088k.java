package nro;

/* JADX INFO: renamed from: nro.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/k.class */
public class C0088k {
    private static int[] y;
    public static boolean q;
    public static long m;
    public static boolean r;
    public static boolean s;
    public static final int F;

    public static void J() {
        try {
            if (C0023aw.f175h == ((y[3] ^ F) ^ F) || C0023aw.f175h == ((y[4] ^ F) ^ F) || C0023aw.f175h == ((y[5] ^ F) ^ F)) {
                cW cWVar = null;
                for (int i = (y[2] ^ F) ^ F; i < C0075cu.ab.size(); i++) {
                    Object objElementAt = C0075cu.ab.elementAt(i);
                    if (objElementAt instanceof cW) {
                        cW cWVar2 = (cW) objElementAt;
                        if (cWVar2.f210a != null && cWVar2.f210a.f39a != null && cWVar2.f210a.f39a.toLowerCase().indexOf(Y.b("\u001aǅǏ\t\u000f")) != ((y[1] ^ F) ^ F)) {
                            cWVar = cWVar2;
                            break;
                        }
                    }
                }
                if (C0059ce.m206c().f265b == null) {
                    if (C0073cs.ih % ((y[6] ^ F) ^ F) != 0 || cWVar == null) {
                        return;
                    }
                    C0014an.a().F(cWVar.f210a.bC);
                    return;
                }
                int i2 = (y[2] ^ F) ^ F;
                for (int i3 = (y[2] ^ F) ^ F; i3 < C0059ce.m206c().f265b.length; i3++) {
                    if (C0059ce.m206c().f265b[i3] != null && C0059ce.m206c().f265b[i3].a.aJ == ((y[7] ^ F) ^ F)) {
                        i2 += C0059ce.m206c().f265b[i3].jw;
                    }
                }
                int i4 = (y[2] ^ F) ^ F;
                for (int i5 = (y[2] ^ F) ^ F; i5 < C0059ce.m206c().f233a.length; i5++) {
                    if (C0059ce.m206c().f233a[i5] != null && C0059ce.m206c().f233a[i5].a.aJ == ((y[7] ^ F) ^ F)) {
                        i4 += C0059ce.m206c().f233a[i5].jw;
                    }
                }
                if (i2 < ((y[8] ^ F) ^ F) && C0073cs.ih % ((y[6] ^ F) ^ F) == 0) {
                    for (int i6 = (y[2] ^ F) ^ F; i6 < C0059ce.m206c().f233a.length; i6++) {
                        if (C0059ce.m206c().f233a[i6] != null && C0059ce.m206c().f233a[i6].a.aJ == ((y[7] ^ F) ^ F)) {
                            C0014an.a().c(((y[0] ^ F) ^ F) == true ? (byte) 1 : (byte) 0, (byte) i6);
                            break;
                        }
                    }
                }
                cL cLVar = C0075cu.m227a().f396a;
                if (cLVar != null && cLVar.bH > 0 && i4 < ((y[9] ^ F) ^ F) && C0073cs.ih % ((y[6] ^ F) ^ F) == 0) {
                    C0059ce.m206c().c = cLVar;
                    C0014an.a().F(((cW) cLVar).f210a.bC);
                    C0014an.a().a(((cW) cLVar).f210a.bC, (y[2] ^ F) ^ F, (y[2] ^ F) ^ F);
                    C0014an.a().a((short) ((cW) cLVar).f210a.bC, ((y[2] ^ F) ^ F) == true ? (byte) 1 : (byte) 0);
                }
            }
        } catch (Exception e) {
        }
    }

    private static void K() {
        y = new int[11];
        y[0] = " ".length();
        y[1] = -" ".length();
        y[2] = ((((26 + 149) - 130) + 135) ^ (((108 + 72) - 146) + 98)) & (((113 ^ 59) ^ (203 ^ 177)) ^ (-" ".length()));
        y[3] = (((68 + 13) - 1) + 100) ^ (((132 + 58) - 177) + 148);
        y[4] = (171 ^ 145) ^ (155 ^ 183);
        y[5] = (77 ^ 90) ^ ((190 ^ 154) & ((172 ^ 136) ^ (-1)));
        y[6] = (57 ^ 4) ^ (48 ^ 105);
        y[7] = 115 ^ 117;
        y[8] = 185 ^ 167;
        y[9] = 120 ^ 108;
        y[10] = (-17987) & 574942914;
    }

    public static void L() {
        try {
            if (System.currentTimeMillis() - m >= 301000) {
                C0014an.a().a((y[0] ^ F) ^ F, (String) null, (y[1] ^ F) ^ F);
                m = System.currentTimeMillis();
            }
        } catch (Exception e) {
        }
    }

    static {
        K();
        F = y[10];
    }

    public static void M() {
        for (int i = (y[2] ^ F) ^ F; i < C0062ch.S.size(); i++) {
            C0062ch c0062ch = (C0062ch) C0062ch.S.elementAt(i);
            if (c0062ch.dm != 0 && c0062ch.gv != C0059ce.m206c().f304gu && c0062ch.hU != c0062ch.dm) {
                C0014an.a().J(c0062ch.hS);
                return;
            }
        }
    }
}
