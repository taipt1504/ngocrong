package nro;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.at, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/at.class */
public final class C0020at {
    public static bI[] a;
    public static byte[] d;
    public static int[][] h;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static Image[] f170d;
    public static final int en;
    public static cT v;
    public static short e;
    public static int bu;
    public static cT u;
    public static Image y;
    private static int[] bn;

    private static void ef() {
        bn = new int[18];
        bn[0] = (124 ^ 17) ^ (17 ^ 120);
        bn[1] = " ".length() & (" ".length() ^ (-1));
        bn[2] = " ".length();
        bn[3] = "  ".length();
        bn[4] = "   ".length();
        bn[5] = -((-16301) & 2013282220);
        bn[6] = (((35 + 69) - 44) + 70) ^ (((88 + 37) - 106) + 116);
        bn[7] = 123 ^ 47;
        bn[8] = (70 ^ 83) ^ (28 ^ 83);
        bn[9] = (-((-1123) & 11878)) & (-5129) & 16255;
        bn[10] = (-17521) & 17904;
        bn[11] = (-10761) & 11131;
        bn[12] = (-((-16399) & 20111)) & (-28679) & 32767;
        bn[13] = (-17654) & 17909;
        bn[14] = ((9 + 50) - 55) + 123;
        bn[15] = (-19460) & 20459;
        bn[16] = ((4 + 124) - (-62)) + 10;
        bn[17] = (-((-2185) & 20415)) & (-4106) & 574947263;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void cv() {
        System.gc();
        int[] iArr = new int[(bn[2] ^ en) ^ en];
        iArr[(bn[1] ^ en) ^ en] = (bn[5] ^ en) ^ en;
        y = Image.createRGBImage(iArr, (bn[2] ^ en) ^ en, (bn[2] ^ en) ^ en, (bn[2] ^ en) ^ en);
    }

    static {
        ef();
        v = new cT(Y.b("\u001e>\u000b\u001e\u001b"));
        y = null;
        u = new cT("");
        en = bn[17];
    }

    public C0020at() {
        cf();
    }

    public static void a(aA aAVar, int i, int i2, int i3, int i4, int i5) {
        b(aAVar, i, i2, i3, (bn[1] ^ en) ^ en, i5);
    }

    public static void b(aA aAVar, int i, int i2, int i3, int i4, int i5) {
        try {
            if (f170d == null) {
                bI bIVar = a[i];
                if (bIVar == null) {
                    l(i);
                    return;
                } else {
                    aAVar.b(bIVar.K, (bn[1] ^ en) ^ en, (bn[1] ^ en) ^ en, aA.a(bIVar.K), aA.d(bIVar.K), i4, i2, i3, i5);
                    return;
                }
            }
            if (h == null) {
                if (C0073cs.f361a != C0075cu.m227a()) {
                    bI bIVar2 = a[i];
                    if (bIVar2 == null) {
                        l(i);
                        return;
                    } else {
                        bIVar2.b(aAVar, i4, i2, i3, i5);
                        return;
                    }
                }
                return;
            }
            if (i >= h.length || h[i] == null || h[i][(bn[2] ^ en) ^ en] >= ((bn[13] ^ en) ^ en) || h[i][(bn[4] ^ en) ^ en] >= ((bn[13] ^ en) ^ en) || h[i][(bn[3] ^ en) ^ en] >= ((bn[13] ^ en) ^ en) || h[i][(bn[0] ^ en) ^ en] >= ((bn[13] ^ en) ^ en)) {
                bI bIVar3 = a[i];
                if (bIVar3 == null) {
                    l(i);
                    return;
                } else {
                    bIVar3.b(aAVar, i4, i2, i3, i5);
                    return;
                }
            }
            if (h[i][(bn[1] ^ en) ^ en] != ((bn[0] ^ en) ^ en) && f170d[h[i][(bn[1] ^ en) ^ en]] != null) {
                aAVar.b(f170d[h[i][(bn[1] ^ en) ^ en]], h[i][(bn[2] ^ en) ^ en], h[i][(bn[3] ^ en) ^ en], h[i][(bn[4] ^ en) ^ en], h[i][(bn[0] ^ en) ^ en], i4, i2, i3, i5);
                return;
            }
            bI bIVar4 = a[i];
            if (bIVar4 == null) {
                l(i);
            } else {
                bIVar4.b(aAVar, i4, i2, i3, i5);
            }
        } catch (Exception e2) {
        }
    }

    public static void cf() {
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(C0008ah.a(Y.b("&'1\u000e\u0005\u0004\u0015\n"))));
            int i = dataInputStream.readShort();
            h = new int[i][(bn[6] ^ en) ^ en];
            for (int i2 = (bn[1] ^ en) ^ en; i2 < i; i2++) {
                h[i2][(bn[1] ^ en) ^ en] = dataInputStream.readUnsignedByte();
                h[i2][(bn[2] ^ en) ^ en] = dataInputStream.readShort();
                h[i2][(bn[3] ^ en) ^ en] = dataInputStream.readShort();
                h[i2][(bn[4] ^ en) ^ en] = dataInputStream.readShort();
                h[i2][(bn[0] ^ en) ^ en] = dataInputStream.readShort();
                if ((i2 < ((bn[7] ^ en) ^ en) || i2 > ((bn[8] ^ en) ^ en)) && ((i2 < ((bn[9] ^ en) ^ en) || i2 > ((bn[10] ^ en) ^ en)) && ((i2 < ((bn[11] ^ en) ^ en) || i2 > ((bn[12] ^ en) ^ en)) && (h[i2][(bn[2] ^ en) ^ en] >= ((bn[13] ^ en) ^ en) || h[i2][(bn[4] ^ en) ^ en] >= ((bn[13] ^ en) ^ en) || h[i2][(bn[3] ^ en) ^ en] >= ((bn[13] ^ en) ^ en) || h[i2][(bn[0] ^ en) ^ en] >= ((bn[13] ^ en) ^ en))))) {
                    h[i2] = null;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void l(int i) {
        Image imageB = bQ.b(new StringBuffer().append(Y.b("G&\u0003\u0006\u0004\t;\u0002\t\u0012\u000bH;\b\u0013\u0003\u0004")).append(i).append(Y.b("F\u0005\u0000\u0000")).toString());
        if (imageB != null) {
            a[i] = new bI(imageB, i);
            return;
        }
        int i2 = (bn[1] ^ en) ^ en;
        byte[] bArrA = C0008ah.a(new StringBuffer().append(aA.bH).append(Y.b(";\u0018\u000f\u000b\u0004")).append(i).toString());
        if (bArrA != null) {
            if (d == null || bArrA.length % ((bn[14] ^ en) ^ en) == d[i]) {
                try {
                    Image imageCreateImage = Image.createImage(bArrA, (bn[1] ^ en) ^ en, bArrA.length);
                    if (imageCreateImage != null) {
                        a[i] = new bI(imageCreateImage, i);
                        i2 = (bn[2] ^ en) ^ en;
                    }
                } catch (Exception e2) {
                    i2 = (bn[1] ^ en) ^ en;
                }
            } else {
                i2 = (bn[1] ^ en) ^ en;
            }
        }
        if (i2 == 0) {
            a[i] = new bI(y, i);
            C0014an.a().w(i);
        }
    }

    public static void dj() {
        int i = (bn[1] ^ en) ^ en;
        if (C0073cs.ih % ((bn[15] ^ en) ^ en) == 0) {
            for (int i2 = (bn[1] ^ en) ^ en; i2 < a.length; i2++) {
                if (a[i2] != null) {
                    i++;
                    bI bIVar = a[i2];
                    bIVar.bF += (bn[2] ^ en) ^ en;
                    if (bIVar.bF - bIVar.bB > ((bn[2] ^ en) ^ en) && !C0059ce.m206c().i(bIVar.bH)) {
                        a[bIVar.bH] = null;
                    }
                    bu += (bn[2] ^ en) ^ en;
                }
            }
            if (i <= ((bn[16] ^ en) ^ en) || !C0073cs.aJ) {
                return;
            }
            a = new bI[e];
        }
    }

    public static void bZ() {
        new C0020at();
    }

    public static void Z() {
        if (f170d == null) {
            Image[] imageArr = new Image[(bn[0] ^ en) ^ en];
            imageArr[(bn[1] ^ en) ^ en] = bQ.a(Y.b("G\u001c\u0003\u0000G'\u001b\bX[\u001e\t\u000f"));
            imageArr[(bn[2] ^ en) ^ en] = bQ.a(Y.b("G\u001c\u0003\u0000G'\u001b\bY[\u001e\t\u000f"));
            imageArr[(bn[3] ^ en) ^ en] = bQ.a(Y.b("G\u001c\u0003\u0000G'\u001b\bZ[\u001e\t\u000f"));
            imageArr[(bn[4] ^ en) ^ en] = bQ.a(Y.b("G\u001c\u0003\u0000G'\u001b\b[[\u001e\t\u000f"));
            f170d = imageArr;
            System.gc();
        }
    }

    public static void R(int i) {
        if (aA.bH == ((bn[2] ^ en) ^ en)) {
            Image imageB = bQ.b(new StringBuffer().append(Y.b("G&\u0003\u0006\u0004\t;\u0002\t\u0012\u000bH;\b\u0013\u0003\u0004")).append(i).append(Y.b("F\u0005\u0000\u0000")).toString());
            if (imageB != null) {
                a[i] = new bI(imageB, i);
                return;
            }
            a[i] = new bI(y, i);
            if (C0073cs.f361a == C0073cs.f349a) {
                C0014an.a().w(i);
                return;
            } else {
                u.addElement(a[i]);
                return;
            }
        }
        Image imageB2 = bQ.b(new StringBuffer().append(Y.b("G&\u0003\u0006\u0004\t;\u0002\t\u0012\u000bH;\b\u0013\u0003\u0004")).append(i).append(Y.b("F\u0005\u0000\u0000")).toString());
        if (imageB2 != null) {
            a[i] = new bI(imageB2, i);
            return;
        }
        int i2 = (bn[1] ^ en) ^ en;
        byte[] bArrA = C0008ah.a(new StringBuffer().append(aA.bH).append(Y.b(";\u0018\u000f\u000b\u0004")).append(i).toString());
        if (bArrA != null) {
            if (d != null && bArrA.length % ((bn[14] ^ en) ^ en) != d[i]) {
                i2 = (bn[2] ^ en) ^ en;
            }
            if (i2 == 0) {
                Image imageCreateImage = Image.createImage(bArrA, (bn[1] ^ en) ^ en, bArrA.length);
                if (imageCreateImage != null) {
                    a[i] = new bI(imageCreateImage, i);
                } else {
                    i2 = (bn[2] ^ en) ^ en;
                }
            }
        } else {
            i2 = (bn[2] ^ en) ^ en;
        }
        if (i2 != 0) {
            a[i] = new bI(y, i);
            if (C0073cs.f361a == C0073cs.f349a) {
                C0014an.a().w(i);
            } else {
                u.addElement(a[i]);
            }
        }
    }

    public static void a(aA aAVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        try {
            if (f170d == null) {
                bI bIVar = a[i];
                if (bIVar == null) {
                    l(i);
                    return;
                } else {
                    aAVar.b(bIVar.K, (bn[1] ^ en) ^ en, i2 * i5, i5, i6, i7, i3, i4, i8);
                    return;
                }
            }
            if (h == null) {
                if (C0073cs.f361a != C0075cu.m227a()) {
                    bI bIVar2 = a[i];
                    if (bIVar2 == null) {
                        l(i);
                        return;
                    } else {
                        bIVar2.a(aAVar, i7, i2, i3, i4, i5, i6, i8);
                        return;
                    }
                }
                return;
            }
            if (i >= h.length || h[i] == null || h[i][(bn[2] ^ en) ^ en] >= ((bn[13] ^ en) ^ en) || h[i][(bn[4] ^ en) ^ en] >= ((bn[13] ^ en) ^ en) || h[i][(bn[3] ^ en) ^ en] >= ((bn[13] ^ en) ^ en) || h[i][(bn[0] ^ en) ^ en] >= ((bn[13] ^ en) ^ en)) {
                bI bIVar3 = a[i];
                if (bIVar3 == null) {
                    l(i);
                    return;
                } else {
                    bIVar3.a(aAVar, i7, i2, i3, i4, i5, i6, i8);
                    return;
                }
            }
            if (h[i][(bn[1] ^ en) ^ en] != ((bn[0] ^ en) ^ en) && f170d[h[i][(bn[1] ^ en) ^ en]] != null) {
                aAVar.b(f170d[h[i][(bn[1] ^ en) ^ en]], (bn[1] ^ en) ^ en, i2 * i5, i5, i6, i7, i3, i4, i8);
                return;
            }
            bI bIVar4 = a[i];
            if (bIVar4 == null) {
                l(i);
            } else {
                bIVar4.a(aAVar, i7, i2, i3, i4, i5, i6, i8);
            }
        } catch (Exception e2) {
        }
    }
}
