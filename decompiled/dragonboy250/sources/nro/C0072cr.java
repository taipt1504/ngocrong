package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.cr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cr.class */
public final class C0072cr {
    public Image Y;
    public int bC;
    public int bH;

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public static final int f342if;
    public int bB;
    private static int[] eg;

    public final void a(int i, int i2, int i3, int i4, int i5, aA aAVar) {
        try {
            if (this.Y != null) {
                if (i > this.bB) {
                    i = this.bB;
                }
                aAVar.b(this.Y, (eg[0] ^ f342if) ^ f342if, i * this.bH, this.bC, this.bH, i4, i2, i3, i5);
            }
        } catch (Exception e) {
        }
    }

    public C0072cr(Image image, int i, int i2) {
        if (image != null) {
            this.Y = image;
            this.bC = i;
            this.bH = i2;
            this.bB = image.getHeight() / i2;
            if (this.bB <= 0) {
                this.bB = (eg[1] ^ f342if) ^ f342if;
            }
        }
    }

    static {
        hj();
        f342if = eg[3];
    }

    public C0072cr(int i) {
        Image imageA = C0071cq.a(i);
        if (imageA != null) {
            this.Y = imageA;
            this.bC = C0071cq.d[i][(eg[0] ^ f342if) ^ f342if];
            this.bH = C0071cq.d[i][(eg[1] ^ f342if) ^ f342if] / C0071cq.d[i][(eg[2] ^ f342if) ^ f342if];
            this.bB = C0071cq.d[i][(eg[2] ^ f342if) ^ f342if];
        }
    }

    private static void hj() {
        eg = new int[4];
        eg[0] = ((167 ^ 132) ^ (192 ^ 197)) & (((246 ^ 194) ^ (35 ^ 49)) ^ (-" ".length()));
        eg[1] = " ".length();
        eg[2] = "  ".length();
        eg[3] = (-((-1697) & 2033)) & (-5156) & 574930419;
    }
}
