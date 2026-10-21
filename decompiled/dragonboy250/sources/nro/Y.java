package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/Y.class */
public class Y {
    private static int[] an;

    static {
        bQ();
    }

    private static void bQ() {
        an = new int[16];
        an[0] = (91 ^ 75) ^ (167 ^ 191);
        an[1] = ((43 ^ 126) ^ "   ".length()) & (((((214 + 69) - 113) + 57) ^ (((45 + 100) - 75) + 111)) ^ (-" ".length()));
        an[2] = (((121 + 197) - 191) + 98) ^ (((27 + 25) - (-32)) + 53);
        an[3] = " ".length();
        an[4] = (((204 + 43) - 153) + 111) ^ (((13 + 31) - (-2)) + 138);
        an[5] = "  ".length();
        an[6] = 42 ^ 68;
        an[7] = "   ".length();
        an[8] = 250 ^ 157;
        an[9] = 137 ^ 141;
        an[10] = (204 ^ 181) ^ (13 ^ 113);
        an[11] = ((187 ^ 157) & ((152 ^ 190) ^ (-1))) ^ (50 ^ 87);
        an[12] = 129 ^ 135;
        an[13] = 104 ^ 26;
        an[14] = (((67 + 64) - 43) + 48) ^ (((132 + 12) - 1) + 0);
        an[15] = 170 ^ 197;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String b(String str) {
        char[] cArr = new char[an[0]];
        cArr[an[1]] = an[2];
        cArr[an[3]] = an[4];
        cArr[an[5]] = an[6];
        cArr[an[7]] = an[8];
        cArr[an[9]] = an[2];
        cArr[an[10]] = an[11];
        cArr[an[12]] = an[13];
        cArr[an[14]] = an[15];
        char[] cArr2 = new char[str.length()];
        for (int i = an[1]; i < str.length(); i++) {
            cArr2[i] = str.charAt(i) ^ cArr[i % cArr.length] ? (char) 1 : (char) 0;
        }
        return new String(cArr2);
    }
}
