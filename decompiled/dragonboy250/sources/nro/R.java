package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/R.class */
public class R {
    private static int[] ag;
    public static final int br;

    public static String a(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = (ag[0] ^ br) ^ br; i < str.length(); i++) {
            stringBuffer.append((char) (str.charAt(i) - ((i + (i % ((ag[1] ^ br) ^ br))) % ((ag[2] ^ br) ^ br))));
        }
        return stringBuffer.toString();
    }

    static {
        bz();
        br = ag[3];
    }

    private static void bz() {
        ag = new int[4];
        ag[0] = (174 ^ 136) & ((92 ^ 122) ^ (-1));
        ag[1] = (((20 + 174) - 182) + 180) ^ (((53 + 143) - 141) + 144);
        ag[2] = 116 ^ 125;
        ag[3] = (-((-10827) & 32639)) & (-4) & 574946743;
    }
}
