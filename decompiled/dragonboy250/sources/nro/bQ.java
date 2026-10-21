package nro;

import javax.microedition.io.ConnectionNotFoundException;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bQ.class */
public final class bQ {
    public static final int fV;
    public static boolean bj;
    public static byte ai;
    public static boolean aJ;
    public static byte aj;
    public static int bB;
    public static String P;
    public static byte aa;
    private static int[] dj;
    public static boolean bh;
    public static Image e;

    public static Image a(String str) {
        String string = new StringBuffer().append(Y.b("G\r")).append(aA.bH).append(str).toString();
        C0007ag.k(new StringBuffer().append(Y.b("\u0018\u0014\u001a\u000fH\t\u001d\u000e\fU\u001c\n\u001bXR")).append(str).toString());
        Image imageA = aX.a(str);
        Image imageCreateImage = imageA;
        if (imageA == null) {
            String[] strArrA = C0007ag.a(C0007ag.a(string, Y.b("F"), (dj[0] ^ fV) ^ fV)[(dj[0] ^ fV) ^ fV], Y.b("G"), (dj[0] ^ fV) ^ fV);
            byte[] bArrA = C0008ah.a(new StringBuffer().append(Y.b("\u0010")).append(aA.bH).append(strArrA[strArrA.length - ((dj[3] ^ fV) ^ fV)]).toString());
            if (bArrA != null) {
                imageCreateImage = Image.createImage(bArrA, (dj[0] ^ fV) ^ fV, bArrA.length);
            }
        }
        return imageCreateImage;
    }

    public static void C(aA aAVar) {
        for (int i = (dj[0] ^ fV) ^ fV; i < ((dj[1] ^ fV) ^ fV); i++) {
            if (C0075cu.eR[i] != ((dj[8] ^ fV) ^ fV) && C0073cs.m224e(C0075cu.eP[i], C0075cu.eH[i])) {
                if (C0075cu.eD[i] == 0) {
                    C0026az.k.a(aAVar, C0075cu.f412ac[i], C0075cu.eP[i], C0075cu.eH[i], (dj[4] ^ fV) ^ fV);
                } else if (C0075cu.eD[i] == ((dj[3] ^ fV) ^ fV)) {
                    C0026az.G.a(aAVar, C0075cu.f412ac[i], C0075cu.eP[i], C0075cu.eH[i], (dj[4] ^ fV) ^ fV);
                } else if (C0075cu.eD[i] == ((dj[4] ^ fV) ^ fV)) {
                    C0026az.x.a(aAVar, C0075cu.f412ac[i], C0075cu.eP[i], C0075cu.eH[i], (dj[4] ^ fV) ^ fV);
                } else if (C0075cu.eD[i] == ((dj[9] ^ fV) ^ fV)) {
                    C0026az.G.a(aAVar, C0075cu.f412ac[i], C0075cu.eP[i], C0075cu.eH[i], (dj[4] ^ fV) ^ fV, C0026az.x);
                } else if (C0075cu.eD[i] == ((dj[10] ^ fV) ^ fV)) {
                    C0026az.l.a(aAVar, C0075cu.f412ac[i], C0075cu.eP[i], C0075cu.eH[i], (dj[4] ^ fV) ^ fV, C0026az.a);
                } else if (C0075cu.eD[i] == ((dj[11] ^ fV) ^ fV)) {
                    C0026az.d.a(aAVar, C0075cu.f412ac[i], C0075cu.eP[i], C0075cu.eH[i], (dj[4] ^ fV) ^ fV, C0026az.A);
                } else if (C0075cu.eD[i] == ((dj[1] ^ fV) ^ fV)) {
                    C0026az.h.a(aAVar, C0075cu.f412ac[i], C0075cu.eP[i], C0075cu.eH[i], (dj[4] ^ fV) ^ fV);
                } else if (C0075cu.eD[i] == ((dj[12] ^ fV) ^ fV)) {
                    C0026az.G.a(aAVar, C0075cu.f412ac[i], C0075cu.eP[i], C0075cu.eH[i], (dj[4] ^ fV) ^ fV, C0026az.k);
                } else if (C0075cu.eD[i] == ((dj[13] ^ fV) ^ fV)) {
                    C0026az.u.a(aAVar, C0075cu.f412ac[i], C0075cu.eP[i], C0075cu.eH[i], (dj[4] ^ fV) ^ fV, C0026az.a);
                } else if (C0075cu.eD[i] == ((dj[14] ^ fV) ^ fV)) {
                    C0026az.e.a(aAVar, C0075cu.f412ac[i], C0075cu.eP[i], C0075cu.eH[i], (dj[4] ^ fV) ^ fV, C0026az.a);
                } else if (C0075cu.eD[i] == ((dj[5] ^ fV) ^ fV)) {
                    C0026az.m.a(aAVar, C0075cu.f412ac[i], C0075cu.eP[i], C0075cu.eH[i], (dj[4] ^ fV) ^ fV, C0026az.a);
                }
            }
        }
    }

    public static void bZ() {
        while (C0064cj.bj) {
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
    }

    public static int a(Image image) {
        return bB == ((dj[1] ^ fV) ^ fV) ? image.getWidth() : image.getWidth();
    }

    public static void a(aA aAVar, int i, int i2, int i3) {
        int iA = (i3 / aA.a(e)) + ((dj[3] ^ fV) ^ fV);
        for (int i4 = (dj[0] ^ fV) ^ fV; i4 < iA; i4++) {
            aAVar.a(e, i + (i4 * aA.a(e)), i2, (dj[0] ^ fV) ^ fV);
        }
    }

    public static void Z() {
        ai = ((dj[0] ^ fV) ^ fV) == true ? (byte) 1 : (byte) 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(boolean z) {
        C0015ao.a().dY();
        C0015ao.b().dY();
        if (C0064cj.aJ) {
            C0073cs.f357a.hl();
            C0073cs.a(aM.fl, (dj[7] ^ fV) ^ fV, (Object) null);
            return;
        }
        if (C0073cs.f361a != C0073cs.f347a) {
            C0073cs.a(new StringBuffer().append(aM.ff).append(Y.b("H.\\:")).toString(), (dj[6] ^ fV) ^ fV, (Object) null);
        } else {
            C0073cs.dg();
        }
        C0059ce.aU = (dj[0] ^ fV) ^ fV;
        if (z) {
            C0012al.dS = (dj[0] ^ fV) ^ fV;
        }
        C0073cs.f357a.hl();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static C0072cr m119a(String str) {
        C0072cr c0072cr = null;
        aW aWVarA = C0080cz.a(str, C0080cz.b);
        if (aWVarA.K != null) {
            int height = aWVarA.K.getHeight() / aWVarA.aa;
            int i = height;
            if (height <= 0) {
                i = (dj[3] ^ fV) ^ fV;
            }
            c0072cr = new C0072cr(aWVarA.K, aWVarA.K.getWidth(), i);
        }
        return c0072cr;
    }

    public static void p(String str) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean] */
    static {
        fY();
        aJ = dj[0];
        bj = dj[0];
        e = b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u0005\u0004\u0004\u0011\u0004F\u0005\u0000\u0000"));
        bB = dj[3];
        aa = dj[0];
        ai = dj[0];
        aj = dj[1];
        bh = dj[0];
        fV = dj[15];
    }

    public static long a() {
        return System.currentTimeMillis();
    }

    public static String d(long j) {
        String strB;
        int length;
        String string = new StringBuffer().append("").append(j).toString();
        int i = (dj[0] ^ fV) ^ fV;
        if (j < 0) {
            try {
                i = (dj[3] ^ fV) ^ fV;
                j = -j;
                string = new StringBuffer().append("").append(j).toString();
            } catch (Exception e2) {
            }
        }
        if (j >= 1000000000) {
            strB = Y.b("\n");
            length = new StringBuffer().append("").append(j / 1000000000).toString().length();
        } else if (j >= 1000000) {
            strB = Y.b("\u0005");
            length = new StringBuffer().append("").append(j / 1000000).toString().length();
        } else {
            if (j < 1000) {
                return i != 0 ? new StringBuffer().append(Y.b("E")).append(string).toString() : string;
            }
            strB = Y.b("\u0003");
            length = new StringBuffer().append("").append(j / 1000).toString().length();
        }
        int i2 = Integer.parseInt(string.substring(length, (dj[4] ^ fV) ^ fV));
        if (i2 == 0) {
            string = new StringBuffer().append(string.substring((dj[0] ^ fV) ^ fV, length)).append(strB).toString();
        } else {
            string = i2 % ((dj[5] ^ fV) ^ fV) == 0 ? new StringBuffer().append(string.substring((dj[0] ^ fV) ^ fV, length)).append(Y.b("D")).append(string.substring(length, (dj[3] ^ fV) ^ fV)).append(strB).toString() : new StringBuffer().append(string.substring((dj[0] ^ fV) ^ fV, length)).append(Y.b("D")).append(string.substring(length, (dj[4] ^ fV) ^ fV)).append(strB).toString();
        }
        return i != 0 ? new StringBuffer().append(Y.b("E")).append(string).toString() : string;
    }

    public static Image b(String str) {
        Image imageA = null;
        try {
            imageA = aX.a(str);
        } catch (Exception e2) {
        }
        return imageA;
    }

    public static void cv() {
        try {
            hero69.f545a.platformRequest(C0012al.ac);
        } catch (ConnectionNotFoundException e2) {
            e2.printStackTrace();
        }
    }

    public static Image c(String str) {
        Image imageCreateImage = null;
        try {
            imageCreateImage = Image.createImage(new StringBuffer().append(Y.b("G\r")).append(aA.bH).append(str).toString());
        } catch (Exception e2) {
        }
        return imageCreateImage;
    }

    private static void fY() {
        dj = new int[16];
        dj[0] = (88 ^ 58) & ((64 ^ 34) ^ (-1));
        dj[1] = (89 ^ 62) ^ (68 ^ 38);
        dj[2] = (-((-24947) & 31095)) & (-17428) & 24575;
        dj[3] = " ".length();
        dj[4] = "  ".length();
        dj[5] = 153 ^ 147;
        dj[6] = (-((-31393) & 32425)) & (-16386) & 26301;
        dj[7] = (-((-6215) & 23631)) & (-65) & 26365;
        dj[8] = -" ".length();
        dj[9] = "   ".length();
        dj[10] = (108 ^ 112) ^ (180 ^ 160);
        dj[11] = (221 ^ 148) ^ (62 ^ 115);
        dj[12] = (161 ^ 140) ^ (182 ^ 157);
        dj[13] = 34 ^ 37;
        dj[14] = 95 ^ 86;
        dj[15] = (-((-10377) & 28587)) & (-4125) & 574947262;
    }

    public static String a(long j, int i, boolean z, boolean z2) {
        long jCurrentTimeMillis = ((j + ((long) (i * ((dj[2] ^ fV) ^ fV)))) - System.currentTimeMillis()) / 1000;
        return jCurrentTimeMillis <= 0 ? "" : String.valueOf(jCurrentTimeMillis);
    }

    public static int d(Image image) {
        return bB == ((dj[1] ^ fV) ^ fV) ? image.getHeight() : image.getWidth();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(boolean z) {
        if (C0073cs.f361a.equals(C0021au.a)) {
            C0073cs.a(new StringBuffer().append(aM.ff).append(Y.b("H._:")).toString(), (dj[6] ^ fV) ^ fV, (Object) null);
            return;
        }
        C0015ao.a().dY();
        C0015ao.b().dY();
        C0012al.bk = (dj[0] ^ fV) ^ fV;
        if (C0064cj.aJ) {
            C0073cs.a(aM.ff, (dj[7] ^ fV) ^ fV, (Object) null);
            return;
        }
        cK.bk = (dj[0] ^ fV) ^ fV;
        cK.ag = C0012al.m[C0012al.dq];
        if (C0073cs.f361a != C0073cs.f347a) {
            C0007ag.k(Y.b("UHSZUXORUHSYHWR\u0019\u0088\u001aN(\u0006\u0006\u001d\u0001\u0006\u0010\r\u0013.\u0004\u001b\u0003"));
        } else {
            C0073cs.dg();
            C0012al.bm = (dj[3] ^ fV) ^ fV;
            C0073cs.f347a.cv();
        }
        C0059ce.aU = (dj[0] ^ fV) ^ fV;
        if (z) {
            C0012al.dS = (dj[0] ^ fV) ^ fV;
        }
    }
}
