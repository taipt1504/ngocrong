package javax.microedition.lcdui;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/ImageItem.class */
public class ImageItem extends Item {
    public /* synthetic */ int appearanceMode;
    public /* synthetic */ Image img;
    public /* synthetic */ String altText;
    public static final /* synthetic */ int LAYOUT_CENTER = 3;
    public static final /* synthetic */ int LAYOUT_NEWLINE_BEFORE = 256;
    public static final /* synthetic */ int LAYOUT_NEWLINE_AFTER = 512;
    public static final /* synthetic */ int LAYOUT_LEFT = 1;
    public static final /* synthetic */ int LAYOUT_DEFAULT = 0;
    public static final /* synthetic */ int LAYOUT_RIGHT = 2;

    public ImageItem(String lIIlIlIllIIllI, Image lIIlIlIllIIlIl, int lIIlIlIllIIlII, String lIIlIlIllIIIll) {
        this(lIIlIlIllIIllI, lIIlIlIllIIlIl, lIIlIlIllIIlII, lIIlIlIllIIIll, ((cK968.K[11] + 249) ^ 885) - 790947335);
    }

    @Override // javax.microedition.lcdui.Item
    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.img != null) {
            return super.getHeight() + this.img.getHeight();
        }
        int height = super.getHeight();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return height;
    }

    @Override // javax.microedition.lcdui.Item
    public int traverse(int lIIlIlIIIllllI, int lIIlIlIIIlllIl, int lIIlIlIIIlllII, boolean z) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Font lIIlIlIIIllIlI = Font.getDefaultFont();
        if (lIIlIlIIIllllI == ((cK968.K[11] + 249) ^ 885) - 790947334) {
            if (lIIlIlIIIlllIl <= 0) {
                return cK968.K[4] ^ 1243795481;
            }
            if (lIIlIlIIIlllIl % lIIlIlIIIllIlI.getHeight() != 0) {
                return -(lIIlIlIIIlllIl % lIIlIlIIIllIlI.getHeight());
            }
            int i2 = -lIIlIlIIIllIlI.getHeight();
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
            return i2;
        }
        if (lIIlIlIIIllllI != ((cK968.K[4] + 520) ^ 94) - 903688618) {
            return cK968.K[5] - 1168746791;
        }
        if (lIIlIlIIIlllII >= getHeight()) {
            return cK968.K[14] - (-1560834707);
        }
        if (getHeight() - lIIlIlIIIlllII >= lIIlIlIIIllIlI.getHeight()) {
            return lIIlIlIIIllIlI.getHeight();
        }
        int height = getHeight() - lIIlIlIIIlllII;
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
        return height;
    }

    public Image getImage() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.img;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setAltText(String lIIlIlIIllllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.altText = lIIlIlIIllllII;
        }
    }

    public ImageItem(String lIIlIlIlIlIllI, Image lIIlIlIlIlIlIl, int lIIlIlIlIIlllI, String lIIlIlIlIlIIll, int lIIlIlIlIIllII) {
        super(lIIlIlIlIlIllI);
        setLayout(lIIlIlIlIIlllI);
        if (lIIlIlIlIIllII != 0 && lIIlIlIlIIllII != ((cK968.K[11] + 249) ^ 885) - 790947334 && lIIlIlIlIIllII != (cK968.K[4] ^ 903688164)) {
            throw new IllegalArgumentException();
        }
        setImage(lIIlIlIlIlIlIl);
        this.altText = lIIlIlIlIlIIll;
        this.appearanceMode = lIIlIlIlIIllII;
    }

    public int getAppearanceMode() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.appearanceMode;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Item
    public int paint(Graphics lIIlIlIIlIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.paintContent(lIIlIlIIlIIlll);
        if (this.img != null) {
            lIIlIlIIlIIlll.translate(((cK968.K[11] + 249) ^ 885) - 790947335, super.getHeight());
            if (this.layout == 0 || this.layout == (cK968.K[4] ^ 903688167)) {
                lIIlIlIIlIIlll.drawImage(this.img, cK968.K[13] - 570463775, ((cK968.K[2] + 714) ^ 165) - 1318589271, cK968.K[12] ^ 1055413674);
            } else if (this.layout == ((cK968.K[4] + 520) ^ 94) - 903688622) {
                lIIlIlIIlIIlll.drawImage(this.img, this.owner.getWidth(), cK968.K[14] - 586648940, cK968.K[5] - 1168746767);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (this.layout == cK968.K[4] - 903688163) {
                lIIlIlIIlIIlll.drawImage(this.img, this.owner.getWidth() / (cK968.K[7] ^ 249687423), ((cK968.K[12] ^ 401) + 864) ^ 1055414159, ((cK968.K[6] + 244) ^ 242) - 368121897);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                lIIlIlIIlIIlll.drawImage(this.img, ((cK968.K[6] + 388) ^ 247) - 368122287, (-1518186691) + cK968.K[9], cK968.K[3] ^ 954838613);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            lIIlIlIIlIIlll.translate(cK968.K[9] - 1518186691, -super.getHeight());
        }
        return getHeight();
    }

    public void setImage(Image lIIlIlIIllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIlIlIIllIllI != null && lIIlIlIIllIllI.isMutable()) {
            lIIlIlIIllIllI = Image.createImage(lIIlIlIIllIllI);
        }
        this.img = lIIlIlIIllIllI;
        repaint();
    }

    @Override // javax.microedition.lcdui.Item
    public void setLayout(int lIIlIlIIllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.setLayout(lIIlIlIIllIIII);
        }
    }

    public String getAltText() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.altText;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Item
    public int getLayout() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return super.getLayout();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
