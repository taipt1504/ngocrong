package javax.microedition.lcdui;

import emu.cK968;
import emu.class_f;
import emu.class_v;
import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.AlertUI;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/Alert.class */
public class Alert extends Screen {
    public static final /* synthetic */ Command DISMISS_COMMAND;
    public /* synthetic */ class_v alertContent;
    public /* synthetic */ Gauge indicator;
    public static /* synthetic */ CommandListener defaultListener;
    public static final /* synthetic */ int FOREVER;
    public /* synthetic */ AlertType type;
    public /* synthetic */ int time;
    public static /* synthetic */ Displayable nextDisplayable;
    private static short[] fD = new short[89];

    public void setString(String llIlIIllIIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.ui.getClass().getName().equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688139, ((cK968.K[4] + 520) ^ 94) - 903644633))) {
            ((AlertUI) this.ui).setString(llIlIIllIIlllIl);
        }
        if (this.alertContent == null) {
            this.alertContent = new class_v((String) null, (Image) null, llIlIIllIIlllIl);
        }
        this.alertContent.a(llIlIIllIIlllIl);
        repaint();
    }

    public int getDefaultTimeout() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947337;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void addCommand(Command llIlIIlllIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (llIlIIlllIlIIIl != DISMISS_COMMAND) {
            super.addCommand(llIlIIlllIlIIIl);
            super.removeCommand(DISMISS_COMMAND);
        }
    }

    public Gauge getIndicator() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.indicator;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setTimeout(int llIlIIllIIlIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIlIIllIIlIlll != ((cK968.K[11] + 249) ^ 885) - 790947337 && llIlIIllIIlIlll <= 0) {
            throw new IllegalArgumentException();
        }
        if (llIlIIllIIlIlll != (cK968.K[4] ^ (-903688168)) && getCommands().size() > ((cK968.K[4] + 520) ^ 94) - 903688623) {
            llIlIIllIIlIlll = cK968.K[14] - 586648942;
        }
        this.time = llIlIIllIIlIlll;
    }

    @Override // javax.microedition.lcdui.Displayable
    public void setCommandListener(CommandListener llIlIIllIllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIlIIllIllIlIl == null) {
            llIlIIllIllIlIl = defaultListener;
        }
        super.setCommandListener(llIlIIllIllIlIl);
    }

    public int getContentHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.alertContent.getHeight();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void removeCommand(Command llIlIIlllIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (llIlIIlllIIlIll != DISMISS_COMMAND) {
            super.removeCommand(llIlIIlllIIlIll);
            if (getCommands().size() == 0) {
                super.addCommand(DISMISS_COMMAND);
            }
        }
    }

    @Override // javax.microedition.lcdui.Screen
    public int paintContent(Graphics llIlIIllIIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.alertContent.paint(llIlIIllIIIlllI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setType(AlertType llIlIIllIlllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.type = llIlIIllIlllIll;
            repaint();
        }
    }

    public String getString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.alertContent.d.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public AlertType getType() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.type;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setIndicator(Gauge llIlIIllIlIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIlIIllIlIIIll == null) {
            if (this.indicator != null) {
                this.indicator.setOwner((Screen) null);
            }
            this.indicator = null;
            repaint();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (llIlIIllIlIIIll.getLayout() != 0 || llIlIIllIlIIIll.getLabel() != null || llIlIIllIlIIIll.prefHeight != ((cK968.K[11] + 249) ^ 885) - 790947336 || llIlIIllIlIIIll.prefWidth != (cK968.K[4] ^ (-903688167)) || llIlIIllIlIIIll.commandListener != null || llIlIIllIlIIIll.isInteractive() || llIlIIllIlIIIll.getOwner() != null || !llIlIIllIlIIIll.commands.isEmpty()) {
            throw new IllegalArgumentException(mS(((cK968.K[4] + 520) ^ 94) - 903688579, cK968.K[14] - 586648898, cK968.K[5] - 1168705544));
        }
        llIlIIllIlIIIll.setOwner(this);
        this.indicator = llIlIIllIlIIIll;
        repaint();
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public Image getImage() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.alertContent.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setImage(Image llIlIIllIlIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.alertContent == null) {
            this.alertContent = new class_v((String) null, llIlIIllIlIllII, (String) null);
        }
        if (llIlIIllIlIllII != null && llIlIIllIlIllII.isMutable()) {
            llIlIIllIlIllII = Image.createImage(llIlIIllIlIllII);
        }
        this.alertContent.a(llIlIIllIlIllII);
        repaint();
    }

    static {
        mS_i0(fD);
        FOREVER = -2;
        DISMISS_COMMAND = new Command(mS(87, 2, 42041), 4, 0);
        defaultListener = new class_f();
    }

    @Override // javax.microedition.lcdui.Screen
    public int traverse(int llIlIIllIIIIIlI, int llIlIIllIIIIIIl, int llIlIIllIIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Font llIlIIlIlllllll = Font.getDefaultFont();
        if (llIlIIllIIIIIlI == ((cK968.K[11] + 249) ^ 885) - 790947334 && llIlIIllIIIIIIl != 0) {
            return -llIlIIlIlllllll.getHeight();
        }
        if (llIlIIllIIIIIlI != (cK968.K[4] ^ 903688160) || llIlIIllIIIIIII >= getContentHeight()) {
            return ((cK968.K[4] + 520) ^ 94) - 903688624;
        }
        int height = llIlIIlIlllllll.getHeight();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return height;
    }

    public Alert(String llIlIIllllIIllI) {
        this(llIlIIllllIIllI, (String) null, (Image) null, (AlertType) null);
    }

    public int getTimeout() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.time;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Alert(String llIlIIlllIlllIl, String llIlIIlllIlIlll, Image llIlIIlllIllIll, AlertType llIlIIlllIllIlI) {
        super(llIlIIlllIlllIl);
        super.setUI(DeviceFactory.getDevice().getUIFactory().createAlertUI(this));
        setTimeout(getDefaultTimeout());
        setString(llIlIIlllIlIlll);
        setImage(llIlIIlllIllIll);
        setType(llIlIIlllIllIlI);
        super.addCommand(DISMISS_COMMAND);
        super.setCommandListener(defaultListener);
    }

    @Override // javax.microedition.lcdui.Screen, javax.microedition.lcdui.Displayable
    public void showNotify() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.showNotify();
            this.viewPortY = ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 5693;
        sArr[1] = 31827;
        sArr[2] = -10748;
        sArr[3] = -10183;
        sArr[4] = -15278;
        sArr[5] = -8086;
        sArr[6] = 13863;
        sArr[7] = -1432;
        sArr[8] = -27066;
        sArr[9] = 16623;
        sArr[10] = 923;
        sArr[11] = 624;
        sArr[12] = -8198;
        sArr[13] = -24039;
        sArr[14] = 22866;
        sArr[15] = -12430;
        sArr[16] = 32269;
        sArr[17] = 5251;
        sArr[18] = 9748;
        sArr[19] = 2087;
        sArr[20] = 23616;
        sArr[21] = 2170;
        sArr[22] = -31209;
        sArr[23] = 23160;
        sArr[24] = 9813;
        sArr[25] = -3840;
        sArr[26] = -15432;
        sArr[27] = 23169;
        sArr[28] = -30709;
        sArr[29] = 25098;
        sArr[30] = -9889;
        sArr[31] = 26466;
        sArr[32] = 7710;
        sArr[33] = -13196;
        sArr[34] = 32271;
        sArr[35] = -12008;
        sArr[36] = -6863;
        sArr[37] = -30455;
        sArr[38] = 9613;
        sArr[39] = 2887;
        sArr[40] = -14683;
        sArr[41] = -2032;
        sArr[42] = -13432;
        sArr[43] = 720;
        sArr[44] = -6310;
        sArr[45] = -24134;
        sArr[46] = -11922;
        sArr[47] = 3978;
        sArr[48] = -20849;
        sArr[49] = -31669;
        sArr[50] = -21048;
        sArr[51] = -14131;
        sArr[52] = 23758;
        sArr[53] = -18342;
        sArr[54] = 15801;
        sArr[55] = 17042;
        sArr[56] = 11866;
        sArr[57] = -30523;
        sArr[58] = -7107;
        sArr[59] = 12932;
        sArr[60] = 4116;
        sArr[61] = 8619;
        sArr[62] = 4480;
        sArr[63] = -4230;
        sArr[64] = -8545;
        sArr[65] = -21447;
        sArr[66] = 26070;
        sArr[67] = 20669;
        sArr[68] = 23742;
        sArr[69] = 104;
        sArr[70] = -25175;
        sArr[71] = -7580;
        sArr[72] = -27094;
        sArr[73] = 10453;
        sArr[74] = 13325;
        sArr[75] = -15790;
        sArr[76] = 22500;
        sArr[77] = 31124;
        sArr[78] = -28337;
        sArr[79] = 20333;
        sArr[80] = 18032;
        sArr[81] = -31644;
        sArr[82] = -25112;
        sArr[83] = -24406;
        sArr[84] = -9043;
        sArr[85] = 4197;
        sArr[86] = -19046;
        sArr[87] = 23112;
        sArr[88] = 3600;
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
