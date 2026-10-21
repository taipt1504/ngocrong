package javax.microedition.lcdui;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/Gauge.class */
public class Gauge extends Item {
    public /* synthetic */ boolean interactive;
    public /* synthetic */ int prefWidth;
    public /* synthetic */ int indefiniteFrame;
    public /* synthetic */ int maxValue;
    public /* synthetic */ int value;
    public /* synthetic */ int prefHeight;
    public static final /* synthetic */ int CONTINUOUS_RUNNING = 2;
    public static final /* synthetic */ int INDEFINITE = -1;
    public static final /* synthetic */ int CONTINUOUS_IDLE = 0;
    public static final /* synthetic */ int INCREMENTAL_UPDATING = 3;
    public static final /* synthetic */ int IDEFINITE_FRAMES = 4;
    public static final /* synthetic */ int INCREMENTAL_IDLE = 1;
    public static /* synthetic */ int HEIGHT = 15;
    public static /* synthetic */ int PAINT_TIMEOUT = 500;

    @Override // javax.microedition.lcdui.Item
    public void setItemCommandListener(ItemCommandListener llIIlllllllllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.owner == null || !(this.owner instanceof Alert)) {
            super.setItemCommandListener(llIIlllllllllII);
        }
    }

    @Override // javax.microedition.lcdui.Item
    public void setLabel(String llIlIIIIIIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.owner == null || !(this.owner instanceof Alert)) {
            super.setLabel(llIlIIIIIIIlllI);
        }
    }

    @Override // javax.microedition.lcdui.Item
    public void setPreferredSize(int llIlIIIIIIllllI, int llIlIIIIIIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Screen llIlIIIIIIlllII = getOwner();
        if (llIlIIIIIIlllII == null || !(llIlIIIIIIlllII instanceof Alert)) {
            super.setPreferredSize(llIlIIIIIIllllI, llIlIIIIIIlllIl);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    public boolean hasIndefiniteRange() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (isInteractive() || getMaxValue() != ((cK968.K[11] + 249) ^ 885) - 790947336) {
            return ((cK968.K[4] + 520) ^ 94) - 903688624;
        }
        boolean z = cK968.K[4] ^ 903688167;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return z;
    }

    public void updateIndefiniteFrame() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (hasIndefiniteRange()) {
            if (getValue() == ((cK968.K[11] + 249) ^ 885) - 790947333 || getValue() == (cK968.K[4] ^ 903688165)) {
                if (this.indefiniteFrame + (((cK968.K[4] + 520) ^ 94) - 903688623) < cK968.K[14] - 586648936) {
                    this.indefiniteFrame += cK968.K[5] - 1168746790;
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    this.indefiniteFrame = cK968.K[4] - 903688166;
                }
                repaint();
            }
        }
    }

    @Override // javax.microedition.lcdui.Item
    public void setDefaultCommand(Command llIlIIIIIIIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.owner == null || !(this.owner instanceof Alert)) {
            super.setDefaultCommand(llIlIIIIIIIIIlI);
        }
    }

    public int getValue() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.value;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Item
    public void addCommand(Command llIlIIIIIIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.owner == null || !(this.owner instanceof Alert)) {
            super.addCommand(llIlIIIIIIIlIII);
        }
    }

    public void setValue(int llIlIIIIllIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!hasIndefiniteRange()) {
            if (llIlIIIIllIIlIl < 0) {
                llIlIIIIllIIlIl = cK968.K[4] - 903688166;
            }
            if (llIlIIIIllIIlIl > this.maxValue) {
                llIlIIIIllIIlIl = this.maxValue;
            }
            this.value = llIlIIIIllIIlIl;
            repaint();
            return;
        }
        if (llIlIIIIllIIlIl != 0 && llIlIIIIllIIlIl != ((cK968.K[11] + 249) ^ 885) - 790947333 && llIlIIIIllIIlIl != (cK968.K[4] ^ 903688167) && llIlIIIIllIIlIl != ((cK968.K[4] + 520) ^ 94) - 903688621) {
            throw new IllegalArgumentException();
        }
        if (llIlIIIIllIIlIl == cK968.K[14] - 586648937 && this.value == cK968.K[5] - 1168746788) {
            updateIndefiniteFrame();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        this.value = llIlIIIIllIIlIl;
        repaint();
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Item
    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return super.getHeight() + HEIGHT;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Gauge(String llIlIIIIlllIIIl, boolean llIlIIIIlllIIII, int llIlIIIIllIllll, int llIlIIIIllIlllI) {
        super(llIlIIIIlllIIIl);
        this.interactive = llIlIIIIlllIIII;
        setMaxValue(llIlIIIIllIllll);
        setValue(llIlIIIIllIlllI);
    }

    public void setMaxValue(int llIlIIIIlIlllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIlIIIIlIlllII > 0) {
            this.maxValue = llIlIIIIlIlllII;
            setValue(getValue());
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (isInteractive()) {
            throw new IllegalArgumentException();
        }
        if (llIlIIIIlIlllII != ((cK968.K[11] + 249) ^ 885) - 790947336) {
            throw new IllegalArgumentException();
        }
        if (this.maxValue != (cK968.K[4] ^ (-903688167))) {
            this.maxValue = ((cK968.K[4] + 520) ^ 94) - 903688625;
            this.value = cK968.K[14] - 586648939;
            repaint();
        }
    }

    @Override // javax.microedition.lcdui.Item
    public void keyPressed(int llIlIIIIlIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (Display.getGameAction(llIlIIIIlIIIlII) != ((cK968.K[11] + 249) ^ 885) - 790947333 || this.value <= 0) {
            if (Display.getGameAction(llIlIIIIlIIIlII) != ((cK968.K[4] + 520) ^ 94) - 903688619 || this.value >= this.maxValue) {
                return;
            }
            this.value += cK968.K[14] - 586648939;
            repaint();
            return;
        }
        this.value -= cK968.K[4] ^ 903688167;
        repaint();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Item
    public void setLayout(int llIlIIIIIIlIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.owner == null || !(this.owner instanceof Alert)) {
            super.setLayout(llIlIIIIIIlIlII);
        }
    }

    public int getMaxValue() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.maxValue;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public boolean isInteractive() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.interactive;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Item
    public int traverse(int llIlIIIIIlIlIll, int llIlIIIIIlIlIlI, int llIlIIIIIlIlIIl, boolean z) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIlIIIIIlIlIll == ((cK968.K[11] + 249) ^ 885) - 790947334) {
            if (llIlIIIIIlIlIlI <= 0) {
                return cK968.K[4] ^ 1243795481;
            }
            int i2 = -llIlIIIIIlIlIlI;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
            return i2;
        }
        if (llIlIIIIIlIlIll != ((cK968.K[4] + 520) ^ 94) - 903688618) {
            return cK968.K[5] - 1168746791;
        }
        if (getHeight() <= llIlIIIIIlIlIIl) {
            return cK968.K[14] - (-1560834707);
        }
        int height = getHeight() - llIlIIIIIlIlIIl;
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
        return height;
    }

    @Override // javax.microedition.lcdui.Item
    public int paint(Graphics llIlIIIIIllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.paintContent(llIlIIIIIllIlll);
        llIlIIIIIllIlll.translate(((cK968.K[11] + 249) ^ 885) - 790947335, super.getHeight());
        if (hasFocus()) {
            llIlIIIIIllIlll.drawRect(cK968.K[4] ^ 903688164, ((cK968.K[4] + 520) ^ 94) - 903688622, this.owner.getWidth() - (cK968.K[14] - 586648935), HEIGHT - (cK968.K[5] - 1168746786));
        }
        if (!hasIndefiniteRange()) {
            llIlIIIIIllIlll.fillRect(((cK968.K[5] ^ 574) + 734) ^ 1168748019, cK968.K[7] ^ 249687417, ((this.owner.getWidth() - (((cK968.K[10] ^ 391) + 502) ^ 221372085)) * this.value) / this.maxValue, HEIGHT - (((cK968.K[7] + 201) ^ 595) - 249687053));
        } else if (getValue() == 0 || getValue() == cK968.K[4] - 903688165) {
            llIlIIIIIllIlll.drawRect(((cK968.K[15] ^ 262) + 4) ^ 503729715, ((cK968.K[7] ^ 553) + 602) ^ 249688490, this.owner.getWidth() - (cK968.K[6] ^ 368121821), HEIGHT - (((cK968.K[15] ^ 799) + 720) ^ 503729907));
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            int width = ((this.owner.getWidth() - (cK968.K[7] ^ 249687413)) << (((cK968.K[12] ^ 401) + 864) ^ 1055414158)) / (((cK968.K[6] + 244) ^ 242) - 368121910);
            int llIlIIIIIlllIlI = width;
            int llIlIIIIIllllII = (width >>> (((cK968.K[6] + 388) ^ 247) - 368122286)) * this.indefiniteFrame;
            int llIlIIIIIlllIll = (-1518186691) + cK968.K[9];
            if (llIlIIIIIllllII + llIlIIIIIlllIlI > this.owner.getWidth() - (cK968.K[3] ^ 954838601)) {
                llIlIIIIIlllIll = (llIlIIIIIllllII + llIlIIIIIlllIlI) - (this.owner.getWidth() - (cK968.K[13] - 570463767));
                llIlIIIIIlllIlI -= llIlIIIIIlllIll;
            }
            llIlIIIIIllIlll.fillRect(llIlIIIIIllllII + (((cK968.K[2] + 714) ^ 165) - 1318589267), cK968.K[12] ^ 1055413690, llIlIIIIIlllIlI, HEIGHT - (cK968.K[9] - 1518186683));
            if (llIlIIIIIlllIll != 0) {
                llIlIIIIIllIlll.fillRect(((cK968.K[9] ^ 808) + 936) ^ 1518188439, ((cK968.K[0] + 194) ^ 441) - 1240755553, llIlIIIIIlllIll, HEIGHT - ((-570463767) + cK968.K[13]));
            }
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        llIlIIIIIllIlll.translate(cK968.K[13] - 570463775, -super.getHeight());
        return getHeight();
    }

    @Override // javax.microedition.lcdui.Item
    public boolean isFocusable() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.interactive;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
