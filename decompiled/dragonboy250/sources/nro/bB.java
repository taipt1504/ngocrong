package nro;

import java.util.Random;
import java.util.Vector;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bB.class */
public final class bB {
    public static int cu;
    public static int bB;
    public static Random b;
    public static float c;
    private static int[] cU;
    public static int[] bw;
    public static long ai;
    public static int bu;
    public static int cJ;
    public static boolean aC;
    public static int bF;
    public static final int fG;
    public static Vector g;
    public static int bD;
    public static int[] bb;
    public static long al;
    public static int di;

    /* JADX WARN: Multi-variable type inference failed */
    public static void C(aA aAVar) {
        if (aC) {
            bw[(cU[0] ^ fG) ^ fG] = bw[(cU[1] ^ fG) ^ fG];
            bb[(cU[0] ^ fG) ^ fG] = bb[(cU[1] ^ fG) ^ fG];
            bw[(cU[1] ^ fG) ^ fG] = bw[(cU[2] ^ fG) ^ fG];
            bb[(cU[1] ^ fG) ^ fG] = bb[(cU[2] ^ fG) ^ fG];
            bw[(cU[2] ^ fG) ^ fG] = bF;
            bb[(cU[2] ^ fG) ^ fG] = bB;
            bB = ((int) (Math.cos((((double) bD) * 3.141592653589793d) / 180.0d) * ((double) bu) * ((double) cJ))) + cu;
            bF = (int) (((((double) bu) * Math.sin((((double) bD) * 3.141592653589793d) / 180.0d)) * ((double) cJ)) - ((double) (((0.0f * cJ) * cJ) / 2.0f)));
            if (System.currentTimeMillis() - ai >= al) {
                cJ += (cU[1] ^ fG) ^ fG;
                ai = System.currentTimeMillis();
            }
        }
        if (cJ > ((cU[3] ^ fG) ^ fG) && aC) {
            aC = (cU[2] ^ fG) ^ fG;
            g.removeAllElements();
            g.addElement(new aD(C0007ag.e((cU[4] ^ fG) ^ fG, C0073cs.cl - ((cU[4] ^ fG) ^ fG)), C0007ag.e(C0073cs.dj - ((cU[5] ^ fG) ^ fG), C0073cs.dj), (cU[6] ^ fG) ^ fG, (cU[7] ^ fG) ^ fG));
        }
        aAVar.U((cU[2] ^ fG) ^ fG);
        aAVar.c((cU[2] ^ fG) ^ fG, (cU[2] ^ fG) ^ fG, (cU[2] ^ fG) ^ fG, (cU[2] ^ fG) ^ fG);
        aAVar.U((cU[8] ^ fG) ^ fG);
        for (int i = (cU[2] ^ fG) ^ fG; i < g.size(); i++) {
            aD aDVar = (aD) g.elementAt(i);
            for (int i2 = (cU[2] ^ fG) ^ fG; i2 < aDVar.f.size(); i2++) {
                aH aHVar = (aH) aDVar.f.elementAt(i2);
                if (aHVar.cu < ((cU[9] ^ fG) ^ fG)) {
                    aDVar.f.removeElementAt(i2);
                }
                aH.a(aAVar, aHVar.bC - aHVar.bD, aHVar.bH - aHVar.cu, aHVar.dm);
                for (int i3 = (cU[2] ^ fG) ^ fG; i3 < ((cU[0] ^ fG) ^ fG); i3++) {
                    aH.a(aAVar, aHVar.bC - aHVar.bJ[i3], aHVar.bH - aHVar.bL[i3], aHVar.dm);
                }
                if (aHVar.bd && System.currentTimeMillis() - aHVar.ae >= aHVar.aj) {
                    aHVar.bu += (cU[1] ^ fG) ^ fG;
                    aHVar.ae = System.currentTimeMillis();
                    aHVar.bJ[(cU[1] ^ fG) ^ fG] = aHVar.bJ[(cU[2] ^ fG) ^ fG];
                    aHVar.bL[(cU[1] ^ fG) ^ fG] = aHVar.bL[(cU[2] ^ fG) ^ fG];
                    aHVar.bJ[(cU[2] ^ fG) ^ fG] = aHVar.bD;
                    aHVar.bL[(cU[2] ^ fG) ^ fG] = aHVar.cu;
                    aHVar.bD = ((int) (Math.cos((((double) aHVar.cJ) * 3.141592653589793d) / 180.0d) * ((double) aHVar.bB) * ((double) aHVar.bu))) + aHVar.bF;
                    aHVar.cu = ((int) (((((double) aHVar.bB) * Math.sin((((double) aHVar.cJ) * 3.141592653589793d) / 180.0d)) * ((double) aHVar.bu)) - ((double) (((aHVar.a * aHVar.bu) * aHVar.bu) / 2.0f)))) + aHVar.di;
                }
            }
        }
        if (aC) {
            return;
        }
        int i4 = -(Math.abs(b.nextInt() % ((cU[10] ^ fG) ^ fG)) + ((cU[6] ^ fG) ^ fG));
        if (i4 == ((cU[11] ^ fG) ^ fG) && !aC) {
            cu = (cU[2] ^ fG) ^ fG;
            bD = (cU[12] ^ fG) ^ fG;
            aC = (cU[1] ^ fG) ^ fG;
            Z();
            return;
        }
        if (i4 == ((cU[13] ^ fG) ^ fG) && !aC) {
            bD = (cU[14] ^ fG) ^ fG;
            cu = (cU[2] ^ fG) ^ fG;
            aC = (cU[1] ^ fG) ^ fG;
            Z();
            return;
        }
        if (i4 != ((cU[15] ^ fG) ^ fG) || aC) {
            return;
        }
        bD = (cU[16] ^ fG) ^ fG;
        cu = (cU[2] ^ fG) ^ fG;
        aC = (cU[1] ^ fG) ^ fG;
        Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean] */
    static {
        fH();
        b = new Random();
        g = new Vector();
        bb = new int[cU[10]];
        bw = new int[cU[10]];
        aC = cU[2];
        ai = 0L;
        al = 150L;
        fG = cU[18];
    }

    private static void fH() {
        cU = new int[19];
        cU[0] = "  ".length();
        cU[1] = " ".length();
        cU[2] = ("  ".length() ^ (183 ^ 150)) & (((((157 + 103) - 238) + 165) ^ (((6 + 137) - 15) + 24)) ^ (-" ".length()));
        cU[3] = (93 ^ 60) ^ (16 ^ 81);
        cU[4] = 20 ^ 38;
        cU[5] = 242 ^ 150;
        cU[6] = 27 ^ 30;
        cU[7] = 200 ^ 128;
        cU[8] = (-577) & 16712256;
        cU[9] = -((((2 ^ 23) + (((137 + 82) - 198) + 142)) - (80 ^ 33)) + ((112 + 52) - 118) + 83);
        cU[10] = "   ".length();
        cU[11] = -((211 ^ 154) ^ (46 ^ 98));
        cU[12] = (157 ^ 145) ^ (87 ^ 11);
        cU[13] = -(14 ^ 9);
        cU[14] = (74 ^ 56) ^ (52 ^ 122);
        cU[15] = -((233 ^ 155) ^ (241 ^ 133));
        cU[16] = 191 ^ 199;
        cU[17] = 154 ^ 138;
        cU[18] = (-((-10409) & 15358)) & (-16425) & 574946301;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Z() {
        di = (cU[2] ^ fG) ^ fG;
        bu = (cU[17] ^ fG) ^ fG;
        cJ = (cU[2] ^ fG) ^ fG;
        c = 0.0f;
        for (int i = (cU[2] ^ fG) ^ fG; i < ((cU[10] ^ fG) ^ fG); i++) {
            bw[i] = (cU[2] ^ fG) ^ fG;
            bb[i] = cu;
        }
        aC = (cU[1] ^ fG) ^ fG;
    }
}
