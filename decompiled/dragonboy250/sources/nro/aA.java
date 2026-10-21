package nro;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aA.class */
public final class aA {
    public static final int ew;
    private static int[] bz;
    public static int bH;
    public Graphics a;

    public final void U(int i) {
        this.a.setColor(i);
    }

    public static int a(Image image) {
        return image.getWidth() / bH;
    }

    public static int b(Image image) {
        return image == null ? (bz[0] ^ ew) ^ ew : image.getHeight() / bH;
    }

    public final int l() {
        return this.a.getTranslateX() / bH;
    }

    private static void eq() {
        bz = new int[8];
        bz[0] = ((((131 + 12) - 61) + 130) ^ (((29 + 84) - 102) + 119)) & (((162 ^ 193) ^ (4 ^ 49)) ^ (-" ".length()));
        bz[1] = (-((-16518) & 32391)) & (-16531) & 32763;
        bz[2] = " ".length();
        bz[3] = 128 ^ 144;
        bz[4] = ((195 + 229) - 196) + 27;
        bz[5] = (173 ^ 170) ^ (14 ^ 1);
        bz[6] = -((-((-9569) & 15871)) & (-514) & 16784031);
        bz[7] = (-4931) & 574929858;
    }

    public static int c(Image image) {
        return image.getWidth();
    }

    public static int d(Image image) {
        return image.getHeight() / bH;
    }

    public final void b(int i, int i2, int i3, int i4, int i5) {
        int i6 = i * bH;
        int i7 = i2 * bH;
        int i8 = i3 * bH;
        int i9 = i4 * bH;
        this.a.setColor(i5);
        this.a.fillRect(i6, i7, i8, i9);
    }

    public final int m() {
        return this.a.getClipWidth();
    }

    public final void c(int i, int i2, int i3, int i4) {
        this.a.fillRect(i * bH, i2 * bH, i3 * bH, i4 * bH);
    }

    public final int n() {
        return this.a.getClipX();
    }

    public final void d(int i, int i2, int i3, int i4) {
        this.a.drawLine(i * bH, i2 * bH, i3 * bH, i4 * bH);
    }

    public final void a(Image image, float f, float f2, int i) {
        if (image != null) {
            this.a.drawImage(image, (int) (f * bH), (int) (f2 * bH), i);
        }
    }

    public final int o() {
        return this.a.getClipHeight();
    }

    public final void a(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a.fillArc(i * bH, i2 * bH, i3 * bH, i4 * bH, (bz[0] ^ ew) ^ ew, (bz[1] ^ ew) ^ ew);
    }

    public final void e(int i, int i2, int i3, int i4) {
        this.a.setClip(i * bH, i2 * bH, i3 * bH, i4 * bH);
    }

    public static int e(Image image) {
        return image.getHeight();
    }

    public final void f(int i, int i2, int i3, int i4) {
        c(i, i2, i3, i4);
    }

    public final void a(Image image, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (image != null) {
            b(image, (bz[0] ^ ew) ^ ew, i2, i3, i4, i5, i6, i7, i8);
        }
    }

    public final void g(int i, int i2) {
        this.a.translate(i * bH, i2 * bH);
    }

    public final int p() {
        return this.a.getTranslateY() / bH;
    }

    public final int q() {
        return this.a.getClipY();
    }

    public final void g(int i, int i2, int i3, int i4) {
        c(i, i2, (bz[2] ^ ew) ^ ew, i4);
        c(i + i3, i2, (bz[2] ^ ew) ^ ew, i4);
        c(i, i2, i3, (bz[2] ^ ew) ^ ew);
        c(i, i2 + i4, i3 + ((bz[2] ^ ew) ^ ew), (bz[2] ^ ew) ^ ew);
    }

    public final void b(Image image, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (image != null) {
            int i9 = i6 * bH;
            int i10 = i7 * bH;
            this.a.drawRegion(image, i * bH, i2 * bH, i3 * bH, i4 * bH, i5, i9, i10, i8);
        }
    }

    public final void b(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a.drawArc(i * bH, i2 * bH, i3 * bH, i4 * bH, i5 * bH, i6 * bH);
    }

    public final void a(Image image, int i, int i2, int i3) {
        if (image != null) {
            this.a.drawImage(image, i * bH, i2 * bH, i3);
        }
    }

    public static int a(float f, int i, int i2) {
        C0007ag.k(Y.b("\n\u0019\u000b\t\fE\u0011\u0000\u0004\u001a\u001c"));
        float f2 = (i2 >> ((bz[3] ^ ew) ^ ew)) & ((bz[4] ^ ew) ^ ew);
        float f3 = f2 * 0.4f;
        float f4 = ((i2 >> ((bz[5] ^ ew) ^ ew)) & ((bz[4] ^ ew) ^ ew)) * 0.4f;
        float f5 = (i2 & ((bz[4] ^ ew) ^ ew)) * 0.4f;
        if (f3 > 255.0f) {
            f3 = 255.0f;
        }
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f4 > 255.0f) {
            f4 = 255.0f;
        }
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 > 255.0f) {
            f5 = 255.0f;
        }
        return ((bz[6] ^ ew) ^ ew) | (((int) f3) << ((bz[3] ^ ew) ^ ew)) | (((int) f4) << ((bz[5] ^ ew) ^ ew)) | (((int) f5) & ((bz[4] ^ ew) ^ ew));
    }

    static {
        eq();
        bH = bz[2];
        ew = bz[7];
    }

    public final void a(Image image, int i, int i2, int i3, int i4) {
        for (int i5 = (bz[0] ^ ew) ^ ew; i5 < (i3 / a(image)) + ((bz[2] ^ ew) ^ ew); i5++) {
            for (int i6 = (bz[0] ^ ew) ^ ew; i6 < (i4 / d(image)) + ((bz[2] ^ ew) ^ ew); i6++) {
                this.a.drawImage(image, ((bz[0] ^ ew) ^ ew) + (i5 * a(image)), ((bz[0] ^ ew) ^ ew) + (i6 * d(image)), (bz[0] ^ ew) ^ ew);
            }
        }
    }

    public final void V(int i) {
        this.a.setStrokeStyle(i);
    }

    public static int f(Image image) {
        return image == null ? (bz[0] ^ ew) ^ ew : image.getWidth() / bH;
    }
}
