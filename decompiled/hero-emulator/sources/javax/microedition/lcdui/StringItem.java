package javax.microedition.lcdui;

import emu.cK968;
import emu.class_w;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/StringItem.class */
public class StringItem extends Item {
    public /* synthetic */ class_w stringComponent;

    public Font getFont() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return Font.getDefaultFont();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getAppearanceMode() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Item
    public int traverse(int lllIlIllIlIll, int lllIlIllIlIlI, int lllIlIllIlIIl, boolean z) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Font lllIlIllIIlll = Font.getDefaultFont();
        if (lllIlIllIlIll == ((cK968.K[11] + 249) ^ 885) - 790947334) {
            if (lllIlIllIlIlI <= 0) {
                return cK968.K[4] ^ 1243795481;
            }
            if (lllIlIllIlIlI % lllIlIllIIlll.getHeight() != 0) {
                return -(lllIlIllIlIlI % lllIlIllIIlll.getHeight());
            }
            int i2 = -lllIlIllIIlll.getHeight();
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
            return i2;
        }
        if (lllIlIllIlIll != ((cK968.K[4] + 520) ^ 94) - 903688618) {
            return cK968.K[5] - 1168746791;
        }
        if (lllIlIllIlIIl >= getHeight()) {
            return cK968.K[14] - (-1560834707);
        }
        if (getHeight() - lllIlIllIlIIl >= lllIlIllIIlll.getHeight()) {
            return lllIlIllIIlll.getHeight();
        }
        int height = getHeight() - lllIlIllIlIIl;
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
        return height;
    }

    public StringItem(String lllIllIIllIIl, String lllIllIIllIII) {
        this(lllIllIIllIIl, lllIllIIllIII, ((cK968.K[11] + 249) ^ 885) - 790947335);
    }

    public void setText(String lllIlIlllllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.stringComponent.a(lllIlIlllllIl);
            repaint();
        }
    }

    @Override // javax.microedition.lcdui.Item
    public void setPreferredSize(int i, int i2) {
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public void setFont(Font font) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public String getText() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.stringComponent.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public StringItem(String lllIllIIlIIII, String lllIllIIIllll, int lllIllIIIlllI) {
        super(lllIllIIlIIII);
        this.stringComponent = new class_w(lllIllIIIllll);
    }

    @Override // javax.microedition.lcdui.Item
    public int paint(Graphics lllIlIlllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.paintContent(lllIlIlllIlII);
        lllIlIlllIlII.translate(((cK968.K[11] + 249) ^ 885) - 790947335, super.getHeight());
        this.stringComponent.a(lllIlIlllIlII);
        lllIlIlllIlII.translate(cK968.K[4] ^ 903688166, -super.getHeight());
        return getHeight();
    }

    @Override // javax.microedition.lcdui.Item
    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return super.getHeight() + this.stringComponent.b();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
