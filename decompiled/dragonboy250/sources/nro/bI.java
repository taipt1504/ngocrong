package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bI.class */
public final class bI {
    public Image K;
    private static int[] db;
    public int bH;
    public static final int fN;
    public int bB = (db[0] ^ fN) ^ fN;
    public int bF = (db[0] ^ fN) ^ fN;

    public final void a(aA aAVar, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8 = (db[0] ^ fN) ^ fN;
        if (aA.a(this.K) != ((db[2] ^ fN) ^ fN)) {
            aAVar.a(this.K, (db[0] ^ fN) ^ fN, i2 * i5, i5, i6, i, i3, i4, i7);
            if (C0073cs.ih % ((db[1] ^ fN) ^ fN) == 0) {
                this.bB += (db[2] ^ fN) ^ fN;
                this.bF = this.bB;
            }
        }
    }

    public bI(Image image, int i) {
        this.K = image;
        this.bH = i;
    }

    public final void b(aA aAVar, int i, int i2, int i3, int i4) {
        int i5 = (db[0] ^ fN) ^ fN;
        aAVar.a(this.K, (db[0] ^ fN) ^ fN, (db[0] ^ fN) ^ fN, aA.a(this.K), aA.d(this.K), i, i2, i3, i4);
        if (C0073cs.ih % ((db[1] ^ fN) ^ fN) == 0) {
            this.bB += (db[2] ^ fN) ^ fN;
            this.bF = this.bB;
        }
    }

    private static void fQ() {
        db = new int[4];
        db[0] = ((((7 + 142) - 128) + 155) ^ (((136 + 88) - 116) + 59)) & (((((24 + 61) - (-121)) + 7) ^ (((6 + 173) - (-10)) + 5)) ^ (-" ".length()));
        db[1] = (-11285) & 12284;
        db[2] = " ".length();
        db[3] = (-20588) & 574945515;
    }

    static {
        fQ();
        fN = db[3];
    }
}
