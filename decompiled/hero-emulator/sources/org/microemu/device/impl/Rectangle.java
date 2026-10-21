package org.microemu.device.impl;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/impl/Rectangle.class */
public class Rectangle extends Shape {
    public /* synthetic */ int x;
    public /* synthetic */ int y;
    public /* synthetic */ boolean a;
    public /* synthetic */ int width;
    public /* synthetic */ int height;
    private static short[] fD = new short[3];

    @Override // org.microemu.device.impl.Shape
    public Rectangle getBounds() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    public Rectangle(Rectangle lllIlIIIIIllI) {
        this.x = lllIlIIIIIllI.x;
        this.y = lllIlIIIIIllI.y;
        this.width = lllIlIIIIIllI.width;
        this.height = lllIlIIIIIllI.height;
        this.a = ((cK968.K[11] + 249) ^ 885) - 790947335;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [boolean, int] */
    @Override // org.microemu.device.impl.Shape
    public boolean contains(int lllIIllllIllI, int lllIIllllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lllIIllllIllI < this.x || lllIIllllIllI >= this.x + this.width || lllIIllllIlIl < this.y || lllIIllllIlIl >= this.y + this.height) {
            return cK968.K[4] ^ 903688166;
        }
        ?? r0 = ((cK968.K[11] + 249) ^ 885) - 790947334;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return r0;
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public Rectangle(int lllIlIIIlIIlI, int lllIlIIIlIIIl, int lllIlIIIlIIII, int lllIlIIIIllll) {
        this.x = lllIlIIIlIIlI;
        this.y = lllIlIIIlIIIl;
        this.width = lllIlIIIlIIII;
        this.height = lllIlIIIIllll;
        this.a = ((cK968.K[11] + 249) ^ 885) - 790947334;
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    public void add(int lllIIllllllII, int lllIIlllllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.a) {
            this.x = lllIIllllllII;
            this.y = lllIIlllllllI;
            this.a = ((cK968.K[11] + 249) ^ 885) - 790947334;
            return;
        }
        if (lllIIllllllII < this.x) {
            this.width += this.x - lllIIllllllII;
            this.x = lllIIllllllII;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (lllIIllllllII > this.x + this.width) {
            this.width = lllIIllllllII - this.x;
        }
        if (lllIIlllllllI < this.y) {
            this.height += this.y - lllIIlllllllI;
            this.y = lllIIlllllllI;
        } else if (lllIIlllllllI > this.y + this.height) {
            this.height = lllIIlllllllI - this.y;
        }
    }

    static {
        mS_i0(fD);
    }

    public String toString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        StringBuffer lllIIlllIlIll = new StringBuffer();
        lllIIlllIlIll.append(this.x).append(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903645469)).append(this.y).append(mS(cK968.K[14] - 586648939, cK968.K[5] - 1168746790, cK968.K[4] - 903644974)).append(this.width).append(mS(cK968.K[7] ^ 249687423, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368078685)).append(this.height);
        return lllIIlllIlIll.toString();
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    public Rectangle() {
        this.a = ((cK968.K[11] + 249) ^ 885) - 790947335;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 11813;
        sArr[1] = -25506;
        sArr[2] = 28108;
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
