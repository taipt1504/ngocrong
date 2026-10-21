package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/P.class */
public class P {
    private static int[] ae;
    public static cT c;
    public static final int bn;

    public static void f(String str) {
        if (str.toLowerCase().trim().startsWith(Y.b("\n\u001a\u001d\u0014"))) {
            String[] strArrA = a(str);
            String str2 = strArrA[(ae[1] ^ bn) ^ bn];
            if (E.f28z == 0) {
                if (C0094q.a(str2)) {
                    b(strArrA);
                }
            } else if (E.f28z == ((ae[6] ^ bn) ^ bn)) {
                b(strArrA);
            }
        }
    }

    public static void b(String[] strArr) {
        if (c.size() >= ((ae[7] ^ bn) ^ bn)) {
            c.removeElementAt((ae[1] ^ bn) ^ bn);
        }
        c.addElement(new C0094q(strArr[(ae[1] ^ bn) ^ bn], strArr[(ae[6] ^ bn) ^ bn], System.currentTimeMillis()));
    }

    public static void g(String str) {
        String[] strArrA = a(str);
        c.addElement(new C0094q(strArrA[(ae[1] ^ bn) ^ bn], strArrA[(ae[6] ^ bn) ^ bn], System.currentTimeMillis()));
    }

    public static String b(long j) {
        long j2 = j / 1000;
        long j3 = j2 / 3600;
        long j4 = (j2 % 3660) / 60;
        long j5 = (j2 % 3600) % 60;
        String strB = Y.b("X");
        String string = j3 > 0 ? new StringBuffer().append(j3).append(Y.b("R")).toString() : "";
        String string2 = j4 > 0 ? new StringBuffer().append(j4).append(Y.b("R")).toString() : "";
        if (j5 > 0) {
            strB = new StringBuffer().append(j5).append(Y.b("\u001b")).toString();
        }
        return new StringBuffer().append(string).append(string2).append(strB).toString();
    }

    public static void g(aA aAVar) {
        for (int i = (ae[1] ^ bn) ^ bn; i < c.size(); i++) {
            C0094q c0094q = (C0094q) c.elementAt(i);
            if (C0023aw.al.equalsIgnoreCase(c0094q.c.trim())) {
                C0026az.e.b(aAVar, new StringBuffer().append(String.valueOf(c0094q.b)).append(Y.b("HXN")).append(c0094q.c).append(Y.b("HXN")).append(b(System.currentTimeMillis() - c0094q.v)).append(Y.b("H\u0001\u001cǗẳ\u0006")).toString(), C0073cs.cl - ((ae[5] ^ bn) ^ bn), (i * ((ae[3] ^ bn) ^ bn)) + ((ae[4] ^ bn) ^ bn), (ae[6] ^ bn) ^ bn, C0026az.A);
            } else {
                C0026az.N.b(aAVar, new StringBuffer().append(String.valueOf(c0094q.b)).append(Y.b("HXN")).append(c0094q.c).append(Y.b("HXN")).append(b(System.currentTimeMillis() - c0094q.v)).append(Y.b("H\u0001\u001cǗẳ\u0006")).toString(), C0073cs.cl - ((ae[5] ^ bn) ^ bn), (i * ((ae[3] ^ bn) ^ bn)) + ((ae[4] ^ bn) ^ bn), (ae[6] ^ bn) ^ bn, C0026az.A);
            }
        }
        for (int i2 = (ae[1] ^ bn) ^ bn; i2 < C0075cu.Z.size(); i2++) {
            C0059ce c0059ce = (C0059ce) C0075cu.Z.elementAt(i2);
            if (c0059ce != null && c0059ce.al == ((ae[7] ^ bn) ^ bn) && c0059ce.hw != ((ae[8] ^ bn) ^ bn)) {
                aAVar.a.setColor((ae[9] ^ bn) ^ bn, (ae[1] ^ bn) ^ bn, (ae[1] ^ bn) ^ bn);
                aAVar.a.drawLine(C0059ce.m206c().gV - C0075cu.iR, C0059ce.m206c().gq - C0075cu.iW, c0059ce.gV - C0075cu.iR, c0059ce.gq - C0075cu.iW);
            }
        }
    }

    private static void bw() {
        ae = new int[12];
        ae[0] = -" ".length();
        ae[1] = ((((168 + 215) - 344) + 216) ^ (((24 + 62) - (-64)) + 21)) & (((23 ^ 110) ^ (95 ^ 114)) ^ (-" ".length()));
        ae[2] = ((146 + 120) - 192) + 76;
        ae[3] = (225 ^ 162) ^ (124 ^ 53);
        ae[4] = 5 ^ 55;
        ae[5] = "  ".length();
        ae[6] = " ".length();
        ae[7] = 145 ^ 148;
        ae[8] = (((101 + 31) - 38) + 35) ^ (((61 + 40) - 10) + 52);
        ae[9] = ((27 + 90) - (-85)) + 53;
        ae[10] = "   ".length();
        ae[11] = (-((-29834) & 30139)) & (-21505) & 574946737;
    }

    public static String[] a(String str) {
        String[] strArr;
        if (str.toLowerCase().startsWith(Y.b("\u0005\u0000\u0000\u0004\u001d\tR\u000b\u0001"))) {
            String[] strArr2 = new String[(ae[10] ^ bn) ^ bn];
            strArr2[(ae[1] ^ bn) ^ bn] = Y.b("\n\u001a\u001d\u0014H");
            strArr2[(ae[6] ^ bn) ^ bn] = Y.b("H\u0018\u001b\t\u000b\u0010\u001eO\f\u001cN");
            strArr2[(ae[5] ^ bn) ^ bn] = Y.b("\u001c\u0011\u000f");
            strArr = strArr2;
        } else if (str.toLowerCase().startsWith(Y.b("\t\u0005\u001e\u0002\t\u0017"))) {
            String[] strArr3 = new String[(ae[10] ^ bn) ^ bn];
            strArr3[(ae[1] ^ bn) ^ bn] = Y.b("\n\u001a\u001d\u0014H");
            strArr3[(ae[6] ^ bn) ^ bn] = Y.b("H\u0014\u001e\u0017\r\u0004\u0000O\t\u0001N");
            strArr3[(ae[5] ^ bn) ^ bn] = Y.b("\u001c\u0011\u000f");
            strArr = strArr3;
        } else {
            String[] strArr4 = new String[(ae[10] ^ bn) ^ bn];
            strArr4[(ae[1] ^ bn) ^ bn] = Y.b("\n\u001a\u001d\u0014H");
            strArr4[(ae[6] ^ bn) ^ bn] = Y.b("H\u0003ẅ\u0006H\u001d\u0007Ị\u001cU\u0006\u000eắ\u000bR\u001bỉ\u001cN");
            strArr4[(ae[5] ^ bn) ^ bn] = Y.b("\u001c\u0011\u000f");
            strArr = strArr4;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(strArr[(ae[5] ^ bn) ^ bn]);
        String string = stringBuffer.toString();
        int iIndexOf = string.toLowerCase().indexOf(strArr[(ae[1] ^ bn) ^ bn]);
        int iIndexOf2 = string.toLowerCase().indexOf(strArr[(ae[6] ^ bn) ^ bn]);
        String[] strArr5 = new String[(ae[5] ^ bn) ^ bn];
        strArr5[(ae[1] ^ bn) ^ bn] = string.substring(strArr[(ae[1] ^ bn) ^ bn].length() + iIndexOf, iIndexOf2);
        strArr5[(ae[6] ^ bn) ^ bn] = string.substring(strArr[(ae[6] ^ bn) ^ bn].length() + iIndexOf2, string.toLowerCase().indexOf(strArr[(ae[5] ^ bn) ^ bn]));
        return strArr5;
    }

    static {
        bw();
        c = new cT(Y.b("$\u001c\u001d\u0013*\n\u0001\u001c"));
        bn = ae[11];
    }

    public static void h(String str) {
        if (str.toLowerCase().trim().startsWith(Y.b("\n\u001a\u001d\u0014"))) {
            if (c.size() < ((ae[7] ^ bn) ^ bn)) {
                g(str);
            } else {
                c.removeElementAt((ae[1] ^ bn) ^ bn);
                g(str);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void bx() {
        for (int i = (ae[1] ^ bn) ^ bn; i < c.size(); i++) {
            int i2 = C0073cs.cl - ((ae[2] ^ bn) ^ bn);
            int i3 = (i * ((ae[3] ^ bn) ^ bn)) + ((ae[4] ^ bn) ^ bn);
            int i4 = (ae[2] ^ bn) ^ bn;
            int i5 = (ae[3] ^ bn) ^ bn;
            if (C0073cs.c(i2, i3, (ae[2] ^ bn) ^ bn, (ae[3] ^ bn) ^ bn) && C0073cs.aC && C0073cs.bw) {
                C0073cs.cR = (ae[1] ^ bn) ^ bn;
                C0094q c0094q = (C0094q) c.elementAt(i);
                int iB = b(c0094q.c);
                if (iB != ((ae[0] ^ bn) ^ bn)) {
                    C0075cu.b.e(new StringBuffer().append(Y.b("0\u0018\u000f\u0017HŴọ\u0001RU")).append(c0094q.c).toString(), (ae[1] ^ bn) ^ bn);
                    C0082e.c(iB);
                } else {
                    C0075cu.b.e(Y.b("#\u001d\u009a\t\u000fE\u0006\u0083\u0005U\u001a\u000fọ\u001cR&,U#\u0006\u0018D"), (ae[1] ^ bn) ^ bn);
                }
                C0059ce.m206c().f232a = null;
                C0073cs.cC();
                return;
            }
        }
    }

    public static int b(String str) {
        if (str == null || str.equals("")) {
            return (ae[0] ^ bn) ^ bn;
        }
        String strTrim = str.toLowerCase().trim();
        for (int i = (ae[1] ^ bn) ^ bn; i < C0023aw.h.length; i++) {
            String lowerCase = C0023aw.h[i].toLowerCase();
            if (lowerCase.equals(strTrim) || lowerCase.indexOf(strTrim) != ((ae[0] ^ bn) ^ bn)) {
                return i;
            }
        }
        return (ae[0] ^ bn) ^ bn;
    }
}
