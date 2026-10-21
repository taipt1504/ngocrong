package nro;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.au, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/au.class */
public final class C0021au extends aB {
    public static int bD;
    public static int bB;
    public boolean bt = (bo[0] ^ eo) ^ eo;
    private static int[] bo;
    public static String ah;
    public static Image z;
    public static C0021au a;
    public static int cu;
    public static final int eo;
    public static final byte T;

    private static void eg() {
        bo = new int[11];
        bo[0] = (5 ^ 88) & ((158 ^ 195) ^ (-1));
        bo[1] = " ".length();
        bo[2] = (((136 + 33) - 28) + 6) ^ (((121 + 75) - 105) + 50);
        bo[3] = -" ".length();
        bo[4] = ((145 + 52) - 193) + 146;
        bo[5] = "  ".length();
        bo[6] = "   ".length();
        bo[7] = (((154 + 82) - 235) + 157) ^ (((98 + 54) - 143) + 125);
        bo[8] = (((18 + 39) - (-65)) + 107) ^ (((50 + 39) - 42) + 82);
        bo[9] = 106 ^ 98;
        bo[10] = (-((-8197) & 26397)) & (-3) & 574943130;
    }

    public static void cE() {
        z = bQ.b(Y.b("G\u0012\u000f\n\r\t\u001d\b\u0007[\u001e\t\u000f"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void cf() {
        C0007ag.j(new StringBuffer().append(Y.b("VKPYV\t\u001d\u000e\f<>]HE\u0001\u0019\u001b\u0010\u0002\u0002\u000b\u0011RRUU")).append(C0008ah.c(C0012al.Y)).toString());
        C0012al.a(C0008ah.c(C0012al.Y), (bo[0] ^ eo) ^ eo);
        if (C0012al.dq == ((bo[3] ^ eo) ^ eo)) {
            C0007ag.j(Y.b("VKP\u000b\u0007\u0004\u0016&8ONG\u001b\u0013\u0001\n\u0004\u0010\r\u0013HXOOED"));
            byte b = C0012al.M;
            int i = (bo[1] ^ eo) ^ eo;
            C0012al.a(C0012al.M, (bo[1] ^ eo) ^ eo);
        }
        C0012al.cP();
    }

    public static String f(String str) {
        InputStream inputStream = null;
        try {
            try {
                InputStream resourceAsStream = Runtime.getRuntime().getClass().getResourceAsStream(str);
                if (resourceAsStream == null) {
                    String strB = Y.b("-\u0007\u001c\b\u001a_R&\u0005\u0014\t\u0002H\u000b\u001d\u001bH\u0013\u0001\u0012\u0006\u0001S");
                    if (resourceAsStream != null) {
                        try {
                            resourceAsStream.close();
                        } catch (Exception e) {
                        }
                    }
                    return strB;
                }
                Image imageCreateImage = Image.createImage(resourceAsStream);
                int width = imageCreateImage.getWidth();
                int height = imageCreateImage.getHeight();
                int[] iArr = new int[width * height];
                imageCreateImage.getRGB(iArr, (bo[0] ^ eo) ^ eo, width, (bo[0] ^ eo) ^ eo, (bo[0] ^ eo) ^ eo, width, height);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int i = (bo[0] ^ eo) ^ eo;
                int i2 = (bo[0] ^ eo) ^ eo;
                for (int i3 = (bo[0] ^ eo) ^ eo; i3 < iArr.length; i3++) {
                    i2 = (byte) ((i2 << ((bo[1] ^ eo) ^ eo)) | (iArr[i3] & ((bo[1] ^ eo) ^ eo)));
                    i++;
                    if (i == ((bo[9] ^ eo) ^ eo)) {
                        if (i2 == 0) {
                            break;
                        }
                        byteArrayOutputStream.write(i2);
                        i = (bo[0] ^ eo) ^ eo;
                        i2 = (bo[0] ^ eo) ^ eo;
                    }
                }
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                String str2 = new String(byteArray, (bo[0] ^ eo) ^ eo, byteArray.length, Y.b("=!(JP"));
                if (resourceAsStream != null) {
                    try {
                        resourceAsStream.close();
                    } catch (Exception e2) {
                    }
                }
                return str2;
            } catch (Exception e3) {
                String strB2 = Y.b("-\u0007\u001c\b\u001aE\u0016\n\u000b\u001a\n\u000e\u0006\u0002S");
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (Exception e4) {
                        return strB2;
                    }
                }
                return strB2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (Exception e5) {
                    throw th;
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        eg();
        T = bo[0];
        bD = bo[3];
        cu = bo[3];
        z = bQ.b(Y.b("G\u0012\u000f\n\r\t\u001d\b\u0007[\u001e\t\u000f"));
        eo = bo[10];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0021au() {
        a = this;
    }

    @Override // nro.aB
    public final void C(aA aAVar) {
        if (z != null && bB < ((bo[2] ^ eo) ^ eo)) {
            aAVar.U((bo[0] ^ eo) ^ eo);
            aAVar.c((bo[0] ^ eo) ^ eo, (bo[0] ^ eo) ^ eo, C0073cs.cl, C0073cs.dj);
            aAVar.a(z, C0073cs.cl / ((bo[5] ^ eo) ^ eo), C0073cs.dj / ((bo[5] ^ eo) ^ eo), (bo[6] ^ eo) ^ eo);
        }
        if (bD != ((bo[3] ^ eo) ^ eo)) {
            aAVar.U((bo[0] ^ eo) ^ eo);
            aAVar.c((bo[0] ^ eo) ^ eo, (bo[0] ^ eo) ^ eo, C0073cs.cl, C0073cs.dj);
            aAVar.a(cK.bb, C0073cs.cl / ((bo[5] ^ eo) ^ eo), (C0073cs.dj / ((bo[5] ^ eo) ^ eo)) - ((bo[7] ^ eo) ^ eo), C0033bf.bB);
            C0073cs.a(C0073cs.df, (C0073cs.dj / ((bo[5] ^ eo) ^ eo)) + ((bo[7] ^ eo) ^ eo), aAVar);
            C0026az.u.b(aAVar, new StringBuffer().append(aM.bK).append((bD * ((bo[8] ^ eo) ^ eo)) / cu).append(Y.b("M")).toString(), C0073cs.cl / ((bo[5] ^ eo) ^ eo), C0073cs.dj / ((bo[5] ^ eo) ^ eo), (bo[5] ^ eo) ^ eo);
            return;
        }
        if (bB >= ((bo[2] ^ eo) ^ eo)) {
            aAVar.U((bo[0] ^ eo) ^ eo);
            aAVar.c((bo[0] ^ eo) ^ eo, (bo[0] ^ eo) ^ eo, C0073cs.cl, C0073cs.dj);
            C0073cs.a(C0073cs.df, C0073cs.dA, aAVar);
            C0012al.A(aAVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void bZ() {
        int i = bB + ((bo[1] ^ eo) ^ eo);
        bB = i;
        if (i == ((bo[2] ^ eo) ^ eo) && !this.bt) {
            this.bt = (bo[1] ^ eo) ^ eo;
            if (C0008ah.c(Y.b("\u001b\u0010\u001c\u0011\r\u0017\u0011\u0007\t\u0001")) != ((bo[3] ^ eo) ^ eo)) {
                C0075cu.dy = C0008ah.c(Y.b("\u001b\u0010\u001c\u0011\r\u0017\u0011\u0007\t\u0001")) == 0 ? (bo[1] ^ eo) ^ eo : (bo[0] ^ eo) ^ eo;
            }
            if (C0008ah.c(Y.b("\u0001\u0006>\u000b\t\u001c!\u0000\u001d\u001b\n")) != ((bo[3] ^ eo) ^ eo)) {
                C0073cs.aQ = C0008ah.c(Y.b("\u0001\u0006>\u000b\t\u001c!\u0000\u001d\u001b\n")) == ((bo[1] ^ eo) ^ eo) ? (bo[1] ^ eo) ^ eo : (bo[0] ^ eo) ^ eo;
            }
            if (C0073cs.aQ) {
                aY.a();
            }
            aY.a();
            aY.cu();
            C0012al.cE();
        }
        if (bB >= ((bo[4] ^ eo) ^ eo)) {
            if (C0015ao.a().i()) {
                C0012al.bm = (bo[1] ^ eo) ^ eo;
            } else {
                bQ.b((bo[1] ^ eo) ^ eo);
                if (C0073cs.f347a == null) {
                    C0073cs.f347a = new C0012al();
                }
            }
            C0073cs.f347a.cv();
            System.gc();
        }
        C0012al.cf();
    }

    public static void Z() {
        bB = (bo[0] ^ eo) ^ eo;
    }
}
