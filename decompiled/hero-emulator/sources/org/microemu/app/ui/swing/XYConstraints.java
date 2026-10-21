package org.microemu.app.ui.swing;

import emu.cK968;
import java.awt.Rectangle;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/XYConstraints.class */
public class XYConstraints implements Cloneable {
    public /* synthetic */ int d;
    public /* synthetic */ int a;
    public /* synthetic */ int b;
    public /* synthetic */ int c;
    private static short[] fD = new short[16];

    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getX() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setY(int lIllIIIIllIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b = lIllIIIIllIIIIl;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v27, types: [boolean, int] */
    public boolean equals(Object lIllIIIIlIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!(lIllIIIIlIIIlII instanceof XYConstraints)) {
            return ((cK968.K[4] + 520) ^ 94) - 903688624;
        }
        XYConstraints lIllIIIIlIIIllI = (XYConstraints) lIllIIIIlIIIlII;
        if (lIllIIIIlIIIllI.a != this.a || lIllIIIIlIIIllI.b != this.b || lIllIIIIlIIIllI.c != this.c || lIllIIIIlIIIllI.d != this.d) {
            return cK968.K[4] ^ 903688166;
        }
        ?? r0 = ((cK968.K[11] + 249) ^ 885) - 790947334;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return r0;
    }

    public int hashCode() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((this.a ^ (this.b * (((cK968.K[11] + 249) ^ 885) - 790947298))) ^ (this.c * (cK968.K[4] ^ 903688141))) ^ (this.d * (((cK968.K[4] + 520) ^ 94) - 903688577));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public XYConstraints(Rectangle lIllIIIIlllIIll) {
        this.a = lIllIIIIlllIIll.x;
        this.b = lIllIIIIlllIIll.y;
        this.c = lIllIIIIlllIIll.width;
        this.d = lIllIIIIlllIIll.height;
    }

    public String toString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688168, ((cK968.K[4] + 520) ^ 94) - 903645222) + this.a + mS(cK968.K[14] - 586648926, cK968.K[5] - 1168746790, cK968.K[4] - 903644493) + this.b + mS(cK968.K[7] ^ 249687411, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368078241) + this.c + mS(((cK968.K[6] + 388) ^ 247) - 368122273, (-1518186690) + cK968.K[9], cK968.K[3] ^ 954795224) + this.d + mS(cK968.K[13] - 570463760, ((cK968.K[2] + 714) ^ 165) - 1318589270, cK968.K[12] ^ 1055457024);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setHeight(int lIllIIIIlIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.d = lIllIIIIlIIllll;
        }
    }

    public void setX(int lIllIIIIllIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a = lIllIIIIllIlIlI;
        }
    }

    public int getY() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Object clone() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new XYConstraints(this.a, this.b, this.c, this.d);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
    }

    public void setWidth(int lIllIIIIlIllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c = lIllIIIIlIllIII;
        }
    }

    public int getWidth() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public XYConstraints(int lIllIIIIlllllll, int lIllIIIIllllllI, int lIllIIIIlllllIl, int lIllIIIIlllllII) {
        this.a = lIllIIIIlllllll;
        this.b = lIllIIIIllllllI;
        this.c = lIllIIIIlllllIl;
        this.d = lIllIIIIlllllII;
    }

    public XYConstraints() {
        this(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648940);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 17966;
        sArr[1] = -9118;
        sArr[2] = 7647;
        sArr[3] = 18533;
        sArr[4] = 29792;
        sArr[5] = -30628;
        sArr[6] = 9789;
        sArr[7] = 25238;
        sArr[8] = -29068;
        sArr[9] = 22749;
        sArr[10] = 29657;
        sArr[11] = -28003;
        sArr[12] = -24531;
        sArr[13] = -13781;
        sArr[14] = -14018;
        sArr[15] = -18642;
    }

    private static String mS(int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = (cK968.K[(i + i4) & 15] ^ (i3 + (i4 * 31))) & 65535;
            int i6 = (fD[i + i4] - ((i4 & 7) * 13)) & 65535;
            cArr[i4] = (char) ((((i6 << 5) | (i6 >>> 11)) & 65535) ^ i5);
        }
        return new String(cArr);
    }
}
