package nro;

import java.util.Calendar;

/* JADX INFO: renamed from: nro.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/f.class */
public class C0083f {
    private static int[] s;
    public static final int k;

    static {
        u();
        k = s[11];
    }

    public static void s() {
        int i;
        if (E.f15q == ((s[4] ^ k) ^ k) || !C0081d.f436d) {
            return;
        }
        if (E.f33B == ((s[4] ^ k) ^ k)) {
            if (E.M == -1 || System.currentTimeMillis() < E.M) {
                return;
            }
            E.M = -1L;
            C0081d.g();
            return;
        }
        if (E.f33B == 0) {
            Calendar calendarA = L.a();
            int i2 = (calendarA.get((s[6] ^ k) ^ k) * ((s[7] ^ k) ^ k)) + calendarA.get((s[8] ^ k) ^ k);
            int i3 = (E.ay * ((s[7] ^ k) ^ k)) + E.aK;
            int i4 = (E.aG * ((s[7] ^ k) ^ k)) + E.aA;
            if (i3 > i4) {
                i = (i2 >= i3 || i2 < i4) ? (s[4] ^ k) ^ k : (s[0] ^ k) ^ k;
            } else {
                i = (i2 < i3 || i2 >= i4) ? (s[0] ^ k) ^ k : (s[4] ^ k) ^ k;
            }
            if (i != 0) {
                C0081d.g();
            }
        }
    }

    public static int a(String str) {
        String string = "";
        for (int i = (s[0] ^ k) ^ k; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= ((s[1] ^ k) ^ k) && cCharAt <= ((s[2] ^ k) ^ k)) {
                string = new StringBuffer().append(string).append(cCharAt).toString();
            }
        }
        try {
            if (!string.equals("")) {
                return Integer.parseInt(string);
            }
        } catch (Exception e) {
        }
        return (s[3] ^ k) ^ k;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m260a(String str) {
        if (C0007ag.a(str, Y.b("\nỖ\u0001G\u001c\u0017\u009e")) && C0007ag.a(str, Y.b("\u0018\u001d\u0094\u0013"))) {
            int iA = a(str);
            C0075cu.b.e(String.valueOf(iA), (s[0] ^ k) ^ k);
            if (iA != ((s[3] ^ k) ^ k) && E.f33B == ((s[4] ^ k) ^ k) && E.f15q == 0) {
                if (iA <= ((s[5] ^ k) ^ k)) {
                    E.M = System.currentTimeMillis() + 1000;
                } else {
                    E.M = System.currentTimeMillis() + (((long) (iA - ((s[5] ^ k) ^ k))) * 60 * 1000);
                }
            }
        }
    }

    public static void t() {
        int i;
        if (C0073cs.f361a == C0073cs.f347a) {
            int i2 = (s[0] ^ k) ^ k;
            if (E.f15q == ((s[4] ^ k) ^ k)) {
                i2 = (s[4] ^ k) ^ k;
            } else if (E.f15q == 0) {
                Calendar calendarA = L.a();
                int i3 = (calendarA.get((s[6] ^ k) ^ k) * ((s[7] ^ k) ^ k)) + calendarA.get((s[8] ^ k) ^ k);
                int i4 = (E.ay * ((s[7] ^ k) ^ k)) + E.aK;
                int i5 = (E.aG * ((s[7] ^ k) ^ k)) + E.aA;
                if (i4 > i5) {
                    i = (i3 >= i4 || i3 < i5) ? (s[4] ^ k) ^ k : (s[0] ^ k) ^ k;
                } else {
                    i = (i3 < i4 || i3 >= i5) ? (s[0] ^ k) ^ k : (s[4] ^ k) ^ k;
                }
                if (i == 0) {
                    i2 = (s[4] ^ k) ^ k;
                }
            }
            if (i2 != 0) {
                C0081d.d += (s[4] ^ k) ^ k;
                if (C0081d.d >= C0081d.g / ((s[9] ^ k) ^ k)) {
                    C0073cs.f347a.a((s[10] ^ k) ^ k, (Object) null);
                    C0081d.d = (s[0] ^ k) ^ k;
                }
            }
        }
    }

    private static void u() {
        s = new int[12];
        s[0] = ((((117 + 77) - 50) + 23) ^ (((118 + 171) - 140) + 28)) & (((((105 + 148) - 125) + 60) ^ (((112 + 96) - 180) + 142)) ^ (-" ".length()));
        s[1] = 17 ^ 33;
        s[2] = (43 ^ 93) ^ (98 ^ 45);
        s[3] = -" ".length();
        s[4] = " ".length();
        s[5] = (9 ^ 121) ^ (109 ^ 23);
        s[6] = 30 ^ 21;
        s[7] = (239 ^ 160) ^ (19 ^ 96);
        s[8] = (((72 + 15) - (-108)) + 10) ^ (((55 + 142) - 66) + 62);
        s[9] = (((61 + 53) - (-22)) + 24) ^ (((133 + 115) - 164) + 96);
        s[10] = "   ".length();
        s[11] = (-((-11403) & 28318)) & (-1133) & 574942975;
    }
}
