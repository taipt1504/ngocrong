package nro;

import java.io.InputStream;
import java.util.Random;
import java.util.Vector;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aD.class */
public class aD {
    public int[] bC;
    public Random c;
    public Vector f;
    private static int[] bD;
    public static final int eB;

    private static void et() {
        bD = new int[19];
        bD[0] = 103 ^ 111;
        bD[1] = (32 ^ 17) & ((246 ^ 199) ^ (-1));
        bD[2] = (-((-322) & 29669)) & (-2137) & 16743163;
        bD[3] = " ".length();
        bD[4] = (-(120 ^ 80)) & (-1) & 16776999;
        bD[5] = "  ".length();
        bD[6] = (-232) & 65511;
        bD[7] = "   ".length();
        bD[8] = (-1) & 16777215;
        bD[9] = (((150 + 86) - 123) + 85) ^ (((96 + 12) - 102) + 188);
        bD[10] = (((239 ^ 136) + (((115 + 109) - 176) + 133)) - (((21 + 86) - (-69)) + 5)) + ((127 + 115) - 136) + 46;
        bD[11] = (((4 + 74) - (-91)) + 15) ^ (((129 + 169) - 195) + 86);
        bD[12] = (-1) & 65535;
        bD[13] = (199 ^ 178) ^ (222 ^ 173);
        bD[14] = (-((-10773) & 11038)) & (-3073) & 15793657;
        bD[15] = (((138 + 75) - 188) + 146) ^ (((159 + 56) - 143) + 100);
        bD[16] = (-9230) & 12641485;
        bD[17] = (70 ^ 33) ^ (63 ^ 16);
        bD[18] = (-((-2561) & 19311)) & (-1042) & 574942719;
    }

    public static InputStream b(String str) {
        return "".getClass().getResourceAsStream(str);
    }

    public aD(int i, int i2, int i3, int i4) {
        this.c = new Random();
        this.f = new Vector();
        int[] iArr = new int[(bD[0] ^ eB) ^ eB];
        iArr[(bD[1] ^ eB) ^ eB] = (bD[2] ^ eB) ^ eB;
        iArr[(bD[3] ^ eB) ^ eB] = (bD[4] ^ eB) ^ eB;
        iArr[(bD[5] ^ eB) ^ eB] = (bD[6] ^ eB) ^ eB;
        iArr[(bD[7] ^ eB) ^ eB] = (bD[8] ^ eB) ^ eB;
        iArr[(bD[9] ^ eB) ^ eB] = (bD[10] ^ eB) ^ eB;
        iArr[(bD[11] ^ eB) ^ eB] = (bD[12] ^ eB) ^ eB;
        iArr[(bD[13] ^ eB) ^ eB] = (bD[14] ^ eB) ^ eB;
        iArr[(bD[15] ^ eB) ^ eB] = (bD[16] ^ eB) ^ eB;
        this.bC = iArr;
        for (int i5 = (bD[1] ^ eB) ^ eB; i5 < ((bD[17] ^ eB) ^ eB); i5++) {
            this.f.addElement(new aH(i, i2, Math.abs(this.c.nextInt() % ((bD[0] ^ eB) ^ eB)) + ((bD[7] ^ eB) ^ eB), i5 * ((bD[11] ^ eB) ^ eB), this.bC[Math.abs(this.c.nextInt() % this.bC.length)]));
        }
    }

    static {
        et();
        eB = bD[18];
    }

    public aD() {
    }
}
