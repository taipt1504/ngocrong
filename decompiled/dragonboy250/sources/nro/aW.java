package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aW.class */
public final class aW {
    public long ab;
    public int bB;
    private static int[] ce;
    public Image K;
    public static final int eY;
    public byte aa;

    public aW() {
        this.ab = -1L;
        this.bB = (ce[0] ^ eY) ^ eY;
        this.aa = ((ce[1] ^ eY) ^ eY) == true ? (byte) 1 : (byte) 0;
        bQ.a();
    }

    public aW(Image image, byte b) {
        this.ab = -1L;
        this.bB = (ce[0] ^ eY) ^ eY;
        this.aa = ((ce[1] ^ eY) ^ eY) == true ? (byte) 1 : (byte) 0;
        bQ.a();
        this.K = image;
        this.ab = 0L;
        this.aa = b;
    }

    static {
        eS();
        eY = ce[2];
    }

    private static void eS() {
        ce = new int[3];
        ce[0] = ((61 ^ 79) ^ (209 ^ 179)) & (((((21 + 27) - 23) + 113) ^ (((148 + 103) - 215) + 118)) ^ (-" ".length()));
        ce[1] = " ".length();
        ce[2] = (-((-2213) & 7597)) & (-17010) & 574947321;
    }
}
