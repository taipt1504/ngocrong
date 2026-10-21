package org.microemu.device.impl;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/impl/Polygon.class */
public class Polygon extends Shape {
    public /* synthetic */ int npoints;
    public /* synthetic */ int[] xpoints;
    public /* synthetic */ Rectangle a;
    public /* synthetic */ int[] ypoints;

    public void addPoint(int llllllIlIlIll, int llllllIlIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.npoints > 0) {
            int[] llllllIlIlllI = this.xpoints;
            int[] iArr = this.ypoints;
            this.xpoints = new int[this.npoints + (((cK968.K[11] + 249) ^ 885) - 790947334)];
            System.arraycopy(llllllIlIlllI, cK968.K[4] ^ 903688166, this.xpoints, ((cK968.K[4] + 520) ^ 94) - 903688624, this.npoints);
            this.ypoints = new int[this.npoints + (cK968.K[14] - 586648939)];
            System.arraycopy(iArr, cK968.K[5] - 1168746791, this.ypoints, cK968.K[4] - 903688166, this.npoints);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            this.xpoints = new int[cK968.K[7] ^ 249687420];
            this.ypoints = new int[((cK968.K[12] ^ 401) + 864) ^ 1055414158];
        }
        this.npoints += ((cK968.K[6] + 244) ^ 242) - 368121913;
        this.xpoints[this.npoints - (((cK968.K[6] + 388) ^ 247) - 368122286)] = llllllIlIlIll;
        this.ypoints[this.npoints - ((-1518186690) + cK968.K[9])] = llllllIlIlIlI;
        this.a.add(llllllIlIlIll, llllllIlIlIlI);
    }

    public Polygon(Polygon llllllIllIllI) {
        this(llllllIllIllI.xpoints, llllllIllIllI.ypoints, llllllIllIllI.npoints);
    }

    @Override // org.microemu.device.impl.Shape
    public Rectangle getBounds() {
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

    public Polygon() {
        this.a = new Rectangle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v49, types: [boolean, int] */
    @Override // org.microemu.device.impl.Shape
    public boolean contains(int llllllIIlIlll, int llllllIIlIIll) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!getBounds().contains(llllllIIlIlll, llllllIIlIIll)) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        int i3 = cK968.K[4] ^ 903688166;
        int llllllIIllIIl = ((cK968.K[4] + 520) ^ 94) - 903688624;
        int llllllIIllIll = this.npoints - (cK968.K[14] - 586648939);
        while (llllllIIllIIl < this.npoints) {
            if (((this.ypoints[llllllIIllIIl] <= llllllIIlIIll && llllllIIlIIll < this.ypoints[llllllIIllIll]) || (this.ypoints[llllllIIllIll] <= llllllIIlIIll && llllllIIlIIll < this.ypoints[llllllIIllIIl])) && llllllIIlIlll < ((((double) (this.xpoints[llllllIIllIll] - this.xpoints[llllllIIllIIl])) * ((double) (llllllIIlIIll - this.ypoints[llllllIIllIIl]))) / ((double) (this.ypoints[llllllIIllIll] - this.ypoints[llllllIIllIIl]))) + ((double) this.xpoints[llllllIIllIIl])) {
                if (i3 == 0) {
                    i = cK968.K[5] - 1168746790;
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    i = cK968.K[4] - 903688166;
                }
                i3 = i;
            }
            int i5 = llllllIIllIIl;
            llllllIIllIIl++;
            llllllIIllIll = i5;
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return i3;
    }

    public Polygon(int[] lllllllIIIIIl, int[] lllllllIIIIII, int llllllIllllll) {
        this.a = new Rectangle();
        this.xpoints = new int[llllllIllllll];
        this.ypoints = new int[llllllIllllll];
        this.npoints = llllllIllllll;
        System.arraycopy(lllllllIIIIIl, ((cK968.K[11] + 249) ^ 885) - 790947335, this.xpoints, cK968.K[4] ^ 903688166, llllllIllllll);
        System.arraycopy(lllllllIIIIII, ((cK968.K[4] + 520) ^ 94) - 903688624, this.ypoints, cK968.K[14] - 586648940, llllllIllllll);
        for (int lllllllIIIIll = cK968.K[5] - 1168746791; lllllllIIIIll < llllllIllllll; lllllllIIIIll++) {
            this.a.add(lllllllIIIIIl[lllllllIIIIll], lllllllIIIIII[lllllllIIIIll]);
        }
    }
}
