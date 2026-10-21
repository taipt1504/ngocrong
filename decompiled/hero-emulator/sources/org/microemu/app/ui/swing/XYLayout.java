package org.microemu.app.ui.swing;

import emu.cK968;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.LayoutManager2;
import java.awt.Rectangle;
import java.util.Hashtable;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/XYLayout.class */
public class XYLayout implements LayoutManager2 {
    public /* synthetic */ Hashtable c = new Hashtable();
    public /* synthetic */ int b;
    public static /* synthetic */ XYConstraints d;
    public /* synthetic */ int a;
    private static short[] fD = new short[24];

    public Dimension maximumLayoutSize(Container container) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new Dimension(((cK968.K[11] + 249) ^ 885) - (-1356536312), cK968.K[4] ^ 1243795481);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Dimension a(Container llIlIlllIllllIl, boolean llIlIlllIllllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Dimension llIlIlllIlllIll = new Dimension(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166);
        if (this.a <= 0 || this.b <= 0) {
            int componentCount = llIlIlllIllllIl.getComponentCount();
            int llIlIllllIIIIII = ((cK968.K[4] + 520) ^ 94) - 903688624;
            while (llIlIllllIIIIII < componentCount) {
                Component llIlIllllIIIIIl = llIlIlllIllllIl.getComponent(llIlIllllIIIIII);
                if (llIlIllllIIIIIl.isVisible()) {
                    Rectangle rectangleA = a(llIlIllllIIIIIl, llIlIlllIllllII);
                    llIlIlllIlllIll.width = Math.max(llIlIlllIlllIll.width, rectangleA.x + rectangleA.width);
                    llIlIlllIlllIll.height = Math.max(llIlIlllIlllIll.height, rectangleA.y + rectangleA.height);
                }
                llIlIllllIIIIII++;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        if (this.a > 0) {
            llIlIlllIlllIll.width = this.a;
        }
        if (this.b > 0) {
            llIlIlllIlllIll.height = this.b;
        }
        Insets insets = llIlIlllIllllIl.getInsets();
        llIlIlllIlllIll.width += insets.left + insets.right;
        llIlIlllIlllIll.height += insets.top + insets.bottom;
        return llIlIlllIlllIll;
    }

    public void invalidateLayout(Container container) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    static {
        mS_i0(fD);
        d = new XYConstraints();
    }

    public void removeLayoutComponent(Component llIllIIIIIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.remove(llIllIIIIIlIIIl);
        }
    }

    public int getWidth() {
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

    public XYLayout(int llIllIIIIlIlllI, int llIllIIIIllIIII) {
        this.a = llIllIIIIlIlllI;
        this.b = llIllIIIIllIIII;
    }

    public Rectangle a(Component llIlIllllIlIlII, boolean llIlIllllIlIIll) {
        Dimension minimumSize;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XYConstraints xYConstraints = (XYConstraints) this.c.get(llIlIllllIlIlII);
        XYConstraints llIlIllllIlIIlI = xYConstraints;
        if (xYConstraints == null) {
            llIlIllllIlIIlI = d;
        }
        Rectangle rectangle = new Rectangle(llIlIllllIlIIlI.a, llIlIllllIlIIlI.b, llIlIllllIlIIlI.c, llIlIllllIlIIlI.d);
        if (rectangle.width <= 0 || rectangle.height <= 0) {
            if (llIlIllllIlIIll) {
                minimumSize = llIlIllllIlIlII.getPreferredSize();
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                minimumSize = llIlIllllIlIlII.getMinimumSize();
            }
            Dimension llIlIllllIlIllI = minimumSize;
            if (rectangle.width <= 0) {
                rectangle.width = llIlIllllIlIllI.width;
            }
            if (rectangle.height <= 0) {
                rectangle.height = llIlIllllIlIllI.height;
            }
        }
        return rectangle;
    }

    public int getHeight() {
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

    /* JADX WARN: Multi-variable type inference failed */
    public void layoutContainer(Container llIlIllllllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Insets insets = llIlIllllllIlll.getInsets();
        int componentCount = llIlIllllllIlll.getComponentCount();
        int llIlIlllllllIIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (llIlIlllllllIIl < componentCount) {
            Component component = llIlIllllllIlll.getComponent(llIlIlllllllIIl);
            if (component.isVisible()) {
                Rectangle llIlIlllllllIll = a(component, cK968.K[4] ^ 903688167);
                component.setBounds(insets.left + llIlIlllllllIll.x, insets.top + llIlIlllllllIll.y, llIlIlllllllIll.width, llIlIlllllllIll.height);
            }
            llIlIlllllllIIl++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public void addLayoutComponent(Component llIlIlllllIlIIl, Object llIlIlllllIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (llIlIlllllIlIII instanceof XYConstraints) {
            this.c.put(llIlIlllllIlIIl, llIlIlllllIlIII);
        }
    }

    public void setHeight(int llIllIIIIIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b = llIllIIIIIlllIl;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    public Dimension preferredLayoutSize(Container llIllIIIIIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return a(llIllIIIIIIlIll, (boolean) (((cK968.K[11] + 249) ^ 885) - 790947334));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public String toString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688169, ((cK968.K[4] + 520) ^ 94) - 903645203) + this.a + mS(cK968.K[14] - 586648925, cK968.K[5] - 1168746783, cK968.K[4] - 903644579) + this.b + mS(cK968.K[7] ^ 249687402, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368077908);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void addLayoutComponent(String str, Component component) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public float getLayoutAlignmentX(Container container) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return 0.5f;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public XYLayout() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    public Dimension minimumLayoutSize(Container llIllIIIIIIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return a(llIllIIIIIIIlIl, (boolean) (((cK968.K[11] + 249) ^ 885) - 790947335));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setWidth(int llIllIIIIlIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a = llIllIIIIlIIllI;
        }
    }

    public float getLayoutAlignmentY(Container container) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return 0.5f;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -466;
        sArr[1] = 29794;
        sArr[2] = -545;
        sArr[3] = -12187;
        sArr[4] = 13408;
        sArr[5] = -32676;
        sArr[6] = -18883;
        sArr[7] = -1386;
        sArr[8] = -6539;
        sArr[9] = 221;
        sArr[10] = -11303;
        sArr[11] = 31390;
        sArr[12] = -8150;
        sArr[13] = 14891;
        sArr[14] = -3714;
        sArr[15] = -10454;
        sArr[16] = -31171;
        sArr[17] = 31847;
        sArr[18] = 3590;
        sArr[19] = -14248;
        sArr[20] = -31637;
        sArr[21] = 28779;
        sArr[22] = -20926;
        sArr[23] = 12854;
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
