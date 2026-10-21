package javax.microedition.lcdui;

import emu.cK968;
import emu.class_w;
import java.util.Vector;
import org.microemu.device.DeviceFactory;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/Item.class */
public abstract class Item {
    public static final /* synthetic */ int LAYOUT_EXPAND;
    public static final /* synthetic */ int LAYOUT_RIGHT;
    public /* synthetic */ int prefHeight;
    public /* synthetic */ int prefWidth;
    public static final /* synthetic */ int LAYOUT_TOP;
    public static final /* synthetic */ int LAYOUT_BOTTOM;
    public static final /* synthetic */ int LAYOUT_NEWLINE_AFTER;
    public /* synthetic */ Command defaultCommand;
    public static final /* synthetic */ int OUTOFITEM;
    public static final /* synthetic */ int LAYOUT_VSHRINK;
    public static final /* synthetic */ int LAYOUT_LEFT;
    public /* synthetic */ class_w labelComponent;
    public static final /* synthetic */ int LAYOUT_NEWLINE_BEFORE;
    public static final /* synthetic */ int BUTTON;
    public static final /* synthetic */ int LAYOUT_DEFAULT;
    public static final /* synthetic */ int LAYOUT_VEXPAND;
    public static final /* synthetic */ int LAYOUT_VCENTER;
    public static final /* synthetic */ int HYPERLINK;
    public /* synthetic */ ItemCommandListener commandListener;
    public static final /* synthetic */ int PLAIN;
    public static final /* synthetic */ int LAYOUT_CENTER;
    public static final /* synthetic */ int LAYOUT_SHRINK;
    public /* synthetic */ int layout;
    public static final /* synthetic */ int LAYOUT_2;
    private static short[] fD = new short[34];
    public /* synthetic */ Screen owner = null;
    public /* synthetic */ boolean focus = ((cK968.K[11] + 249) ^ 885) - 790947335;
    public /* synthetic */ Vector commands = new Vector();

    public void setFocus(boolean lllllllllIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.focus = lllllllllIIlI;
        }
    }

    public int getMaximumHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.owner == null) {
            return DeviceFactory.getDevice().getDeviceDisplay().getHeight() * (cK968.K[4] ^ 903688172);
        }
        int height = this.owner.getHeight() * (((cK968.K[11] + 249) ^ 885) - 790947325);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return height;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [boolean, int] */
    public boolean select() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.defaultCommand == null || this.commandListener == null) {
            return cK968.K[4] ^ 903688166;
        }
        this.commandListener.commandAction(this.defaultCommand, this);
        return ((cK968.K[11] + 249) ^ 885) - 790947334;
    }

    public void setLayout(int lIIIIIIIIlllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (((lIIIIIIIIlllII & (((cK968.K[11] + 249) ^ 885) - 790946311)) != 0 && (lIIIIIIIIlllII & (cK968.K[4] ^ 903686118)) != 0) || ((lIIIIIIIIlllII & (((cK968.K[4] + 520) ^ 94) - 903684528)) != 0 && (lIIIIIIIIlllII & (cK968.K[14] - 586640748)) != 0)) {
            throw new IllegalArgumentException(mS(cK968.K[5] - 1168746791, cK968.K[4] - 903688132, cK968.K[7] ^ 249644923));
        }
        this.layout = lIIIIIIIIlllII;
        repaint();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public ItemCommandListener getItemCommandListener() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.commandListener;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void repaintOwner() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Screen owner = getOwner();
        if (owner != null) {
            owner.repaint();
        }
    }

    public abstract int paint(Graphics graphics);

    public int getMaximumWidth() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.owner == null) {
            return DeviceFactory.getDevice().getDeviceDisplay().getWidth() - (cK968.K[4] ^ 903688165);
        }
        int width = this.owner.getWidth() - (((cK968.K[11] + 249) ^ 885) - 790947332);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return width;
    }

    public void notifyStateChanged() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Screen lIIIIIIllIlIII = getOwner();
        if (lIIIIIIllIlIII == null || !(lIIIIIIllIlIII instanceof Form)) {
            return;
        }
        ((Form) lIIIIIIllIlIII).fireItemStateListener(this);
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    public Item(String lIIIIlIlIIllIl) {
        this.labelComponent = new class_w(lIIIIlIlIIllIl);
    }

    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.labelComponent.b();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public String getLabel() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.labelComponent.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setLabel(String lIIIIIIIlIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.labelComponent.a(lIIIIIIIlIIIlI);
            repaint();
        }
    }

    public int getLayout() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.layout;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void repaint() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.owner != null) {
            this.owner.repaint();
        }
    }

    public int getPreferredWidth() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIIIIIllllIlI = this.prefWidth;
        int lIIIIIIllllIIl = getMinimumWidth();
        int lIIIIIIllllIII = getMaximumWidth();
        if (lIIIIIIllllIlI == ((cK968.K[11] + 249) ^ 885) - 790947336) {
            return lIIIIIIllllIII;
        }
        if (lIIIIIIllllIlI < lIIIIIIllllIIl) {
            lIIIIIIllllIlI = lIIIIIIllllIIl;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (lIIIIIIllllIlI > lIIIIIIllllIII) {
            lIIIIIIllllIlI = lIIIIIIllllIII;
        }
        return lIIIIIIllllIlI;
    }

    public void setItemCommandListener(ItemCommandListener lIIIIIIIlIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.commandListener = lIIIIIIIlIlIII;
        }
    }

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

    public boolean hasFocus() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.focus;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getPreferredHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIIIIlIIlIlll = this.prefHeight;
        int lIIIIIlIIlIllI = getMinimumHeight();
        int maximumHeight = getMaximumHeight();
        if (lIIIIIlIIlIlll == ((cK968.K[11] + 249) ^ 885) - 790947336) {
            return lIIIIIlIIlIllI;
        }
        if (lIIIIIlIIlIlll < lIIIIIlIIlIllI) {
            lIIIIIlIIlIlll = lIIIIIlIIlIllI;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (lIIIIIlIIlIlll > maximumHeight) {
            lIIIIIlIIlIlll = maximumHeight;
        }
        return lIIIIIlIIlIlll;
    }

    public int getMinimumHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.labelComponent == null) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        int iB = this.labelComponent.b();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return iB;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    public boolean isFocusable() {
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

    static {
        mS_i0(fD);
        PLAIN = 0;
        BUTTON = 2;
        LAYOUT_2 = 16384;
        LAYOUT_NEWLINE_AFTER = 512;
        LAYOUT_VSHRINK = 4096;
        LAYOUT_CENTER = 3;
        LAYOUT_LEFT = 1;
        LAYOUT_EXPAND = 2048;
        LAYOUT_TOP = 16;
        LAYOUT_RIGHT = 2;
        LAYOUT_NEWLINE_BEFORE = 256;
        LAYOUT_SHRINK = 1024;
        LAYOUT_VEXPAND = 8192;
        LAYOUT_BOTTOM = 32;
        OUTOFITEM = Integer.MAX_VALUE;
        LAYOUT_DEFAULT = 0;
        LAYOUT_VCENTER = 48;
        HYPERLINK = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    public void setOwner(Screen llllllllIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.owner = llllllllIlIIl;
        if (llllllllIlIIl == null) {
            setFocus(((cK968.K[11] + 249) ^ 885) - 790947335);
        }
    }

    public int traverse(int i, int i2, int i3, boolean z) {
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

    public int getMinimumWidth() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getMaximumWidth();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void removeCommand(Command lIIIIIIlIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.commands.removeElement(lIIIIIIlIlIIll);
        if (this.defaultCommand == lIIIIIIlIlIIll) {
            this.defaultCommand = null;
        }
        repaintOwner();
    }

    public Screen getOwner() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.owner;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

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

    public void setDefaultCommand(Command lIIIIIIIlIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.defaultCommand = lIIIIIIIlIlllI;
        if (lIIIIIIIlIlllI == null) {
            repaintOwner();
            return;
        }
        if (this.commands.contains(lIIIIIIIlIlllI)) {
            addCommand(lIIIIIIIlIlllI);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        repaintOwner();
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void setPreferredSize(int lIIIIIIIIlIlIl, int lIIIIIIIIlIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIIIIIIIlIlIl < ((cK968.K[11] + 249) ^ 885) - 790947336 || lIIIIIIIIlIlII < (cK968.K[4] ^ (-903688167))) {
            throw new IllegalArgumentException();
        }
        this.prefWidth = lIIIIIIIIlIlIl;
        this.prefHeight = lIIIIIIIIlIlII;
        repaint();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void paintContent(Graphics llllllllllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.labelComponent.a(llllllllllllI);
        }
    }

    public void addCommand(Command lIIIIlIIllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIIIlIIllIlII == null) {
            throw new NullPointerException();
        }
        if (this.commands.contains(lIIIIlIIllIlII)) {
            return;
        }
        int lIIIIlIIllIIIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int lIIIIlIIllIlll = cK968.K[4] ^ 903688166;
        while (lIIIIlIIllIlll < this.commands.size()) {
            if (lIIIIlIIllIlII.getPriority() < ((Command) this.commands.elementAt(lIIIIlIIllIlll)).getPriority()) {
                this.commands.insertElementAt(lIIIIlIIllIlII, lIIIIlIIllIlll);
                lIIIIlIIllIIIl = ((cK968.K[4] + 520) ^ 94) - 903688623;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) == 0) {
                    break;
                } else {
                    throw null;
                }
            }
            lIIIIlIIllIlll++;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (lIIIIlIIllIIIl == 0) {
            this.commands.addElement(lIIIIlIIllIlII);
        }
        repaintOwner();
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -2510;
        sArr[1] = 31829;
        sArr[2] = 17906;
        sArr[3] = 4167;
        sArr[4] = 15452;
        sArr[5] = 18528;
        sArr[6] = -12743;
        sArr[7] = 665;
        sArr[8] = 11895;
        sArr[9] = -32534;
        sArr[10] = -5174;
        sArr[11] = -19807;
        sArr[12] = 28713;
        sArr[13] = 18992;
        sArr[14] = -11901;
        sArr[15] = 6017;
        sArr[16] = 7740;
        sArr[17] = -15226;
        sArr[18] = -6653;
        sArr[19] = -4038;
        sArr[20] = -21421;
        sArr[21] = 30831;
        sArr[22] = 24102;
        sArr[23] = 14953;
        sArr[24] = 17991;
        sArr[25] = 28924;
        sArr[26] = -7270;
        sArr[27] = -5519;
        sArr[28] = -14343;
        sArr[29] = -1504;
        sArr[30] = 14675;
        sArr[31] = -8337;
        sArr[32] = -12788;
        sArr[33] = -5002;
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
