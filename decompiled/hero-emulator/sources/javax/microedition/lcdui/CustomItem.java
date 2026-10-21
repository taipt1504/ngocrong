package javax.microedition.lcdui;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/CustomItem.class */
public abstract class CustomItem extends Item {
    public /* synthetic */ int height;
    public /* synthetic */ int width;
    public static final /* synthetic */ int KEY_REPEAT = 16;
    public static final /* synthetic */ int TRAVERSE_HORIZONTAL = 1;
    public static final /* synthetic */ int KEY_RELEASE = 8;
    public static final /* synthetic */ int NONE = 0;
    public static final /* synthetic */ int POINTER_RELEASE = 64;
    public static final /* synthetic */ int POINTER_PRESS = 32;
    public static final /* synthetic */ int TRAVERSE_VERTICAL = 2;
    public static final /* synthetic */ int KEY_PRESS = 4;
    public static final /* synthetic */ int POINTER_DRAG = 128;

    public void showNotify() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // javax.microedition.lcdui.Item
    public final void repaint() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.repaint();
        }
    }

    @Override // javax.microedition.lcdui.Item
    public int paint(Graphics llllIIlIIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.width = getPrefContentWidth(((cK968.K[11] + 249) ^ 885) - 790947336);
        this.height = getPrefContentHeight(cK968.K[4] ^ (-903688167));
        super.paintContent(llllIIlIIlIIIl);
        llllIIlIIlIIIl.translate(((cK968.K[4] + 520) ^ 94) - 903688624, super.getHeight());
        paint(llllIIlIIlIIIl, this.width, this.height);
        return this.height;
    }

    public abstract int getPrefContentHeight(int i);

    public abstract void paint(Graphics graphics, int i, int i2);

    public void traverseOut() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public abstract int getMinContentWidth();

    @Override // javax.microedition.lcdui.Item
    public void pointerPressed(int i, int i2) {
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public final int getInteractionModes() {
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
    public void keyPressed(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public void pointerDragged(int i, int i2) {
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public abstract int getMinContentHeight();

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    public boolean traverse(int i, int i2, int i3, int[] iArr) {
        int i4 = cK968.K[0];
        if (((i4 * (i4 + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final void invalidate() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            repaintOwner();
        }
    }

    public void keyReleased(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public CustomItem(String llllIIllIIIIIl) {
        super(llllIIllIIIIIl);
        this.width = ((cK968.K[11] + 249) ^ 885) - 790947335;
        this.height = cK968.K[4] ^ 903688166;
    }

    public void keyRepeated(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // javax.microedition.lcdui.Item
    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return super.getHeight() + this.height;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getGameAction(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Item
    public int traverse(int llllIIlIIIIlIl, int llllIIlIIIIlII, int llllIIlIIIIIll, boolean z) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Font llllIIlIIIIIIl = Font.getDefaultFont();
        if (llllIIlIIIIlIl == ((cK968.K[11] + 249) ^ 885) - 790947334) {
            if (llllIIlIIIIlII <= 0) {
                return cK968.K[4] ^ 1243795481;
            }
            if (llllIIlIIIIlII % llllIIlIIIIIIl.getHeight() != 0) {
                return -(llllIIlIIIIlII % llllIIlIIIIIIl.getHeight());
            }
            int i2 = -llllIIlIIIIIIl.getHeight();
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
            return i2;
        }
        if (llllIIlIIIIlIl != ((cK968.K[4] + 520) ^ 94) - 903688618) {
            return cK968.K[5] - 1168746791;
        }
        if (llllIIlIIIIIll >= getHeight()) {
            return cK968.K[14] - (-1560834707);
        }
        if (getHeight() - llllIIlIIIIIll >= llllIIlIIIIIIl.getHeight()) {
            return llllIIlIIIIIIl.getHeight();
        }
        int height = getHeight() - llllIIlIIIIIll;
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
        return height;
    }

    public abstract int getPrefContentWidth(int i);

    public void hideNotify() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public final void repaint(int i, int i2, int i3, int i4) {
        int i5 = cK968.K[0];
        if (((i5 * (i5 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            repaint();
        }
    }

    public void pointerReleased(int i, int i2) {
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public void sizeChanged(int i, int i2) {
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }
}
