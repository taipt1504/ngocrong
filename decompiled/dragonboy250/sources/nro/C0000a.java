package nro;

import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: renamed from: nro.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/a.class */
public class C0000a {
    private static int[] a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final int f40a;

    public static cT a(K k, int i, int i2) {
        cT cTVar = new cT(Y.b("\u0018\u0014\u001a\u000f"));
        K k2 = k;
        while (true) {
            K k3 = k2;
            if (k3 == null) {
                break;
            }
            cTVar.addElement(new cR((k3.bg * ((a[0] ^ f40a) ^ f40a)) + ((a[10] ^ f40a) ^ f40a), ((k3.bi + ((a[1] ^ f40a) ^ f40a)) * ((a[0] ^ f40a) ^ f40a)) - ((a[7] ^ f40a) ^ f40a)));
            k2 = k3.f37a;
        }
        cT cTVar2 = new cT(Y.b("\u0018\u0014\u001a\u000f"));
        for (int size = cTVar.size() - ((a[1] ^ f40a) ^ f40a); size >= 0; size--) {
            cTVar2.addElement(cTVar.elementAt(size));
        }
        if (cTVar2.size() > 0) {
            cTVar2.removeElementAt(cTVar2.size() - ((a[1] ^ f40a) ^ f40a));
        }
        cTVar2.addElement(new cR(i, i2));
        return cTVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(int i, int i2) {
        if (i < 0 || i >= C0023aw.bC || i2 < ((a[1] ^ f40a) ^ f40a) || i2 >= C0023aw.bH) {
            return (a[2] ^ f40a) ^ f40a;
        }
        int i3 = (i2 * ((a[0] ^ f40a) ^ f40a)) + ((a[10] ^ f40a) ^ f40a);
        int i4 = ((i2 - ((a[1] ^ f40a) ^ f40a)) * ((a[0] ^ f40a) ^ f40a)) + ((a[10] ^ f40a) ^ f40a);
        int i5 = (i * ((a[0] ^ f40a) ^ f40a)) + ((a[11] ^ f40a) ^ f40a);
        int i6 = (i * ((a[0] ^ f40a) ^ f40a)) + ((a[10] ^ f40a) ^ f40a);
        int i7 = (i * ((a[0] ^ f40a) ^ f40a)) + ((a[12] ^ f40a) ^ f40a);
        return (b(i5, i3) || b(i6, i3) || b(i7, i3) || b(i5, i4) || b(i6, i4) || b(i7, i4)) ? (a[2] ^ f40a) ^ f40a : (a[1] ^ f40a) ^ f40a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(int i, int i2, int i3, int i4) {
        int i5 = i / ((a[0] ^ f40a) ^ f40a);
        int i6 = (i2 - ((a[1] ^ f40a) ^ f40a)) / ((a[0] ^ f40a) ^ f40a);
        int i7 = i3 / ((a[0] ^ f40a) ^ f40a);
        int i8 = (i4 - ((a[1] ^ f40a) ^ f40a)) / ((a[0] ^ f40a) ^ f40a);
        int iAbs = Math.abs(i7 - i5);
        int iAbs2 = Math.abs(i8 - i6);
        int i9 = i5 < i7 ? (a[1] ^ f40a) ^ f40a : (a[6] ^ f40a) ^ f40a;
        int i10 = i6 < i8 ? (a[1] ^ f40a) ^ f40a : (a[6] ^ f40a) ^ f40a;
        int i11 = iAbs - iAbs2;
        int i12 = i5;
        int i13 = i6;
        while (a(i12, i13)) {
            if (i12 == i7 && i13 == i8) {
                return (a[1] ^ f40a) ^ f40a;
            }
            int i14 = ((a[7] ^ f40a) ^ f40a) * i11;
            if (i14 > (-iAbs2)) {
                i11 -= iAbs2;
                i12 += i9;
            }
            if (i14 < iAbs) {
                i11 += iAbs;
                i13 += i10;
            }
        }
        return (a[2] ^ f40a) ^ f40a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static double m30a(int i, int i2, int i3, int i4) {
        return Math.sqrt(((i - i3) * (i - i3)) + ((i2 - i4) * (i2 - i4)));
    }

    private static void a() {
        a = new int[14];
        a[0] = 161 ^ 185;
        a[1] = " ".length();
        a[2] = (85 ^ 103) & ((245 ^ 199) ^ (-1));
        a[3] = (163 ^ 171) ^ (22 ^ 27);
        a[4] = (-4167) & 14166;
        a[5] = (-14337) & 15836;
        a[6] = -" ".length();
        a[7] = "  ".length();
        a[8] = 15 ^ 11;
        a[9] = 33 ^ 41;
        a[10] = (142 ^ 149) ^ (63 ^ 40);
        a[11] = 123 ^ 125;
        a[12] = 138 ^ 152;
        a[13] = (-17956) & 574942883;
    }

    static {
        a();
        f40a = a[13];
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static cT m31a(int i, int i2, int i3, int i4) {
        int i5 = i / ((a[0] ^ f40a) ^ f40a);
        int i6 = (i2 - ((a[1] ^ f40a) ^ f40a)) / ((a[0] ^ f40a) ^ f40a);
        int i7 = i3 / ((a[0] ^ f40a) ^ f40a);
        int i8 = (i4 - ((a[1] ^ f40a) ^ f40a)) / ((a[0] ^ f40a) ^ f40a);
        if (!a(i7, i8)) {
            int i9 = (a[2] ^ f40a) ^ f40a;
            for (int i10 = (a[1] ^ f40a) ^ f40a; i10 <= ((a[3] ^ f40a) ^ f40a); i10++) {
                for (int i11 = -i10; i11 <= i10; i11++) {
                    for (int i12 = -i10; i12 <= i10; i12++) {
                        if ((Math.abs(i11) == i10 || Math.abs(i12) == i10) && a(i7 + i11, i8 + i12)) {
                            i7 += i11;
                            i8 += i12;
                            i9 = (a[1] ^ f40a) ^ f40a;
                            break;
                        }
                    }
                    if (i9 != 0) {
                        break;
                    }
                }
                if (i9 != 0) {
                    break;
                }
            }
        }
        if (i5 == i7 && i6 == i8) {
            cT cTVar = new cT(Y.b("\u0018\u0014\u001a\u000f"));
            cTVar.addElement(new cR(i3, i4));
            return cTVar;
        }
        Vector vector = new Vector();
        Hashtable hashtable = new Hashtable();
        K k = new K(i5, i6);
        k.b = 0.0d;
        k.a = m30a(i5, i6, i7, i8);
        vector.addElement(k);
        hashtable.put(new Integer((i5 * ((a[4] ^ f40a) ^ f40a)) + i6), k);
        int i13 = (a[2] ^ f40a) ^ f40a;
        while (!vector.isEmpty() && i13 < ((a[5] ^ f40a) ^ f40a)) {
            i13++;
            int i14 = (a[2] ^ f40a) ^ f40a;
            K k2 = (K) vector.elementAt((a[2] ^ f40a) ^ f40a);
            for (int i15 = (a[1] ^ f40a) ^ f40a; i15 < vector.size(); i15++) {
                K k3 = (K) vector.elementAt(i15);
                if (k3.a() < k2.a()) {
                    k2 = k3;
                    i14 = i15;
                }
            }
            vector.removeElementAt(i14);
            if (k2.bg == i7 && k2.bi == i8) {
                return a(k2, i3, i4);
            }
            int i16 = (a[6] ^ f40a) ^ f40a;
            while (i16 <= ((a[1] ^ f40a) ^ f40a)) {
                int i17 = (a[6] ^ f40a) ^ f40a;
                while (i17 <= ((a[1] ^ f40a) ^ f40a)) {
                    if (i16 != 0 || i17 != 0) {
                        int i18 = k2.bg + i16;
                        int i19 = k2.bi + i17;
                        if (a(i18, i19) && (i16 == 0 || i17 == 0 || (a(k2.bg + i16, k2.bi) && a(k2.bg, k2.bi + i17)))) {
                            Integer num = new Integer((i18 * ((a[4] ^ f40a) ^ f40a)) + i19);
                            K k4 = (K) hashtable.get(num);
                            double d = k2.b + ((i16 == 0 || i17 == 0) ? 1.0d : 1.414d);
                            if (k4 == null) {
                                K k5 = new K(i18, i19);
                                k5.b = d;
                                k5.a = m30a(i18, i19, i7, i8);
                                k5.f37a = k2;
                                hashtable.put(num, k5);
                                vector.addElement(k5);
                            } else if (d < k4.b) {
                                k4.b = d;
                                k4.f37a = k2;
                            }
                        }
                    }
                    i17++;
                }
                i16++;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean b(int i, int i2) {
        return (C0023aw.a(i, i2, (a[7] ^ f40a) ^ f40a) || C0023aw.a(i, i2, (a[8] ^ f40a) ^ f40a) || C0023aw.a(i, i2, (a[9] ^ f40a) ^ f40a)) ? (a[1] ^ f40a) ^ f40a : (a[2] ^ f40a) ^ f40a;
    }
}
