package nro;

import java.util.Vector;

/* JADX INFO: renamed from: nro.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/t.class */
public class C0097t {
    public static int U;
    private static int[] H;
    public static final int V;
    public static boolean E;
    public static int W;
    public static int X;
    public static Vector c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    static {
        aj();
        E = H[0];
        X = H[0];
        U = H[26];
        W = H[0];
        c = new Vector();
        V = H[30];
    }

    public static void g(int i) {
        int size = c.size();
        if (size == 0) {
            return;
        }
        W += i;
        if (W < 0) {
            W = size - ((H[22] ^ V) ^ V);
        }
        if (W >= size) {
            W = (H[0] ^ V) ^ V;
        }
        if (W < X) {
            X = W;
        } else if (W >= X + (U / ((H[10] ^ V) ^ V))) {
            X = W - (U / ((H[10] ^ V) ^ V));
        }
        if (X < 0) {
            X = (H[0] ^ V) ^ V;
        }
        if (X > size - ((H[22] ^ V) ^ V)) {
            X = size - ((H[22] ^ V) ^ V);
        }
    }

    public static String[] a(String str, String str2) {
        Vector vector = new Vector();
        int iIndexOf = str.indexOf(str2);
        while (true) {
            int i = iIndexOf;
            if (i < 0) {
                break;
            }
            vector.addElement(str.substring((H[0] ^ V) ^ V, i));
            str = str.substring(i + str2.length());
            iIndexOf = str.indexOf(str2);
        }
        vector.addElement(str);
        String[] strArr = new String[vector.size()];
        for (int i2 = (H[0] ^ V) ^ V; i2 < vector.size(); i2++) {
            strArr[i2] = (String) vector.elementAt(i2);
        }
        return strArr;
    }

    private static void aj() {
        H = new int[31];
        H[0] = (138 ^ 129) & ((127 ^ 116) ^ (-1));
        H[1] = 166 ^ 154;
        H[2] = 37 ^ 40;
        H[3] = (((103 + 78) - 161) + 112) ^ (((92 + 64) - 118) + 126);
        H[4] = 84 ^ 64;
        H[5] = 85 ^ 19;
        H[6] = (143 ^ 162) ^ (193 ^ 196);
        H[7] = 102 ^ 105;
        H[8] = 123 ^ 101;
        H[9] = (-1) & 16777215;
        H[10] = "  ".length();
        H[11] = (((174 + 121) - 124) + 30) ^ (((91 + 46) - 127) + 120);
        H[12] = 148 ^ 129;
        H[13] = (((153 + 2) - (-73)) + 5) ^ (((102 + 78) - 41) + 42);
        H[14] = 157 ^ 132;
        H[15] = (((109 + 112) - 45) + 49) ^ (((172 + 162) - 309) + 165);
        H[16] = (-8363) & 16720042;
        H[17] = (49 ^ 100) ^ (18 ^ 81);
        H[18] = (177 ^ 162) ^ (78 ^ 89);
        H[19] = 135 ^ 155;
        H[20] = (((67 + 172) - 54) + 5) ^ (((50 + 118) - 42) + 14);
        H[21] = -" ".length();
        H[22] = " ".length();
        H[23] = 68 ^ 124;
        H[24] = -"  ".length();
        H[25] = 11 ^ 62;
        H[26] = 70 ^ 76;
        H[27] = -(106 ^ 111);
        H[28] = (255 ^ 137) ^ (202 ^ 140);
        H[29] = -(14 ^ 9);
        H[30] = (-((-21) & 16959)) & (-1110) & 574942975;
    }

    public static void a(String[] strArr) {
        for (int i = (H[0] ^ V) ^ V; i < strArr.length - ((H[22] ^ V) ^ V); i++) {
            for (int i2 = i + ((H[22] ^ V) ^ V); i2 < strArr.length; i2++) {
                if (strArr[i].toLowerCase().compareTo(strArr[i2].toLowerCase()) > 0) {
                    String str = strArr[i];
                    strArr[i] = strArr[i2];
                    strArr[i2] = str;
                }
            }
        }
    }

    public static void a(aA aAVar) {
        if (E) {
            int i = C0073cs.cl;
            int i2 = (H[4] ^ V) ^ V;
            int i3 = (H[5] ^ V) ^ V;
            int i4 = i - ((H[6] ^ V) ^ V);
            int length = (H[0] ^ V) ^ V;
            for (int i5 = X; i5 < c.size(); i5++) {
                C0100w c0100w = (C0100w) c.elementAt(i5);
                if (length + c0100w.a.length > U) {
                    length = U;
                    break;
                }
                length += c0100w.a.length;
            }
            int i6 = (length * ((H[7] ^ V) ^ V)) + ((H[8] ^ V) ^ V);
            aAVar.a.setColor((H[0] ^ V) ^ V);
            aAVar.a.fillRect((H[4] ^ V) ^ V, (H[5] ^ V) ^ V, i4, i6);
            aAVar.a.setColor((H[9] ^ V) ^ V);
            aAVar.a.drawRect((H[4] ^ V) ^ V, (H[5] ^ V) ^ V, i4, i6);
            C0026az.e.b(aAVar, Y.b("+\u001d\u000f\u0013H&\u001d\u0002\u0005\u0014\u0000\u0003"), ((H[4] ^ V) ^ V) + (i4 / ((H[10] ^ V) ^ V)), (H[11] ^ V) ^ V, (H[10] ^ V) ^ V, C0026az.A);
            aAVar.a.setClip((H[12] ^ V) ^ V, (H[13] ^ V) ^ V, i4 - ((H[10] ^ V) ^ V), i6 - ((H[14] ^ V) ^ V));
            int i7 = (H[15] ^ V) ^ V;
            int i8 = (H[0] ^ V) ^ V;
            for (int i9 = X; i9 < c.size(); i9++) {
                C0100w c0100w2 = (C0100w) c.elementAt(i9);
                for (int i10 = (H[0] ^ V) ^ V; i10 < c0100w2.a.length && i8 < U; i10++) {
                    int i11 = ((H[15] ^ V) ^ V) + (i8 * ((H[7] ^ V) ^ V));
                    if (i9 == W) {
                        aAVar.a.setColor((H[16] ^ V) ^ V);
                        aAVar.a.fillRect((H[17] ^ V) ^ V, i11 - ((H[10] ^ V) ^ V), i4 - ((H[18] ^ V) ^ V), (H[7] ^ V) ^ V);
                    }
                    C0026az.N.b(aAVar, c0100w2.a[i10], (H[19] ^ V) ^ V, i11, (H[0] ^ V) ^ V, C0026az.A);
                    i8++;
                }
                if (i8 >= U) {
                    break;
                }
            }
            aAVar.a.setClip((H[0] ^ V) ^ V, (H[0] ^ V) ^ V, i, C0073cs.dj);
        }
    }

    public static Vector a(String str, int i) {
        String str2;
        Vector vector = new Vector();
        if (C0026az.N.d(str) <= i) {
            vector.addElement(str);
            return vector;
        }
        String[] strArrA = a(str, Y.b("H"));
        String str3 = "";
        for (int i2 = (H[0] ^ V) ^ V; i2 < strArrA.length; i2++) {
            String string = new StringBuffer().append(str3).append(str3.equals("") ? "" : Y.b("H")).append(strArrA[i2]).toString();
            if (C0026az.N.d(string) <= i) {
                str2 = string;
            } else {
                vector.addElement(str3);
                str2 = strArrA[i2];
            }
            str3 = str2;
        }
        vector.addElement(str3);
        return vector;
    }

    public static void c(String str) {
        c.removeAllElements();
        String[] strArrA = a(str, Y.b("b"));
        a(strArrA);
        int i = C0073cs.cl - ((H[1] ^ V) ^ V);
        for (int i2 = (H[0] ^ V) ^ V; i2 < strArrA.length; i2++) {
            String strTrim = strArrA[i2].replace(((H[2] ^ V) ^ V) == true ? (char) 1 : (char) 0, ((H[3] ^ V) ^ V) == true ? (char) 1 : (char) 0).trim();
            if (strTrim.length() > 0) {
                Vector vectorA = a(strTrim, i);
                String[] strArr = new String[vectorA.size()];
                for (int i3 = (H[0] ^ V) ^ V; i3 < vectorA.size(); i3++) {
                    strArr[i3] = (String) vectorA.elementAt(i3);
                }
                c.addElement(new C0100w(strTrim, strArr));
            }
        }
        ak();
    }

    public static void ak() {
        W = (H[0] ^ V) ^ V;
        X = (H[0] ^ V) ^ V;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean b(int i) {
        if (!E) {
            return (H[0] ^ V) ^ V;
        }
        if (i == ((H[20] ^ V) ^ V) || i == ((H[21] ^ V) ^ V)) {
            g((H[21] ^ V) ^ V);
            return (H[22] ^ V) ^ V;
        }
        if (i == ((H[23] ^ V) ^ V) || i == ((H[24] ^ V) ^ V)) {
            g((H[22] ^ V) ^ V);
            return (H[22] ^ V) ^ V;
        }
        if (i == ((H[25] ^ V) ^ V) || i == ((H[26] ^ V) ^ V) || i == ((H[27] ^ V) ^ V)) {
            if (W < c.size()) {
                d(((C0100w) c.elementAt(W)).n);
                E = (H[0] ^ V) ^ V;
            }
            return (H[22] ^ V) ^ V;
        }
        if (i != ((H[28] ^ V) ^ V) && i != ((H[29] ^ V) ^ V)) {
            return (H[22] ^ V) ^ V;
        }
        E = (H[0] ^ V) ^ V;
        return (H[22] ^ V) ^ V;
    }

    public static void d(String str) {
        try {
            int iIndexOf = str.indexOf(Y.b("R"));
            String strTrim = iIndexOf != ((H[21] ^ V) ^ V) ? str.substring((H[0] ^ V) ^ V, iIndexOf).trim() : str.trim();
            if (!strTrim.startsWith(Y.b("E")) && !b(strTrim)) {
                if (strTrim.length() > 0) {
                    E.a().d(strTrim);
                }
            } else if (b(strTrim)) {
                C0075cu.b.e(Y.b("$Ẳ\u0000\u000fH\u0006ổ\u0001H\u0006ếG\u001c\r\u0013\u0016H-O"), (H[0] ^ V) ^ V);
            }
        } catch (Exception e) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean b(String str) {
        return (str == null || str.indexOf(Y.b("0")) == ((H[21] ^ V) ^ V)) ? (H[0] ^ V) ^ V : (H[22] ^ V) ^ V;
    }
}
