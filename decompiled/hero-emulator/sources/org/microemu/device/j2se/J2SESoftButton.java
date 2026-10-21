package org.microemu.device.j2se;

import emu.cK968;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.image.ImageObserver;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Image;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.Shape;
import org.microemu.device.impl.SoftButton;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/J2SESoftButton.class */
public class J2SESoftButton extends J2SEButton implements SoftButton {
    public /* synthetic */ boolean i;
    public static /* synthetic */ Class m;
    public /* synthetic */ Vector e;
    public /* synthetic */ Image c;
    public /* synthetic */ Image d;
    public static /* synthetic */ int RIGHT;
    public /* synthetic */ Font k;
    public /* synthetic */ int b;
    public /* synthetic */ boolean j;
    public /* synthetic */ Rectangle g;
    public /* synthetic */ int h;
    public static /* synthetic */ int LEFT;
    public /* synthetic */ Command f;
    public static /* synthetic */ Class l;
    private static short[] fD = new short[82];

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [boolean, int] */
    @Override // org.microemu.device.impl.SoftButton
    public boolean preferredCommandType(Command lIIIllIIlllIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Enumeration lIIIllIIlllIIlI = this.e.elements();
        while (lIIIllIIlllIIlI.hasMoreElements()) {
            if (lIIIllIIlllIIll.getCommandType() == ((Integer) lIIIllIIlllIIlI.nextElement()).intValue()) {
                return cK968.K[4] ^ 903688167;
            }
        }
        return ((cK968.K[11] + 249) ^ 885) - 790947335;
    }

    @Override // org.microemu.device.impl.SoftButton
    public Command getCommand() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.f;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.impl.SoftButton
    public void setPaintable(Rectangle lIIIllIlIllIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.g = lIIIllIlIllIIIl;
        }
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5, types: [boolean, int] */
    public J2SESoftButton(int lIIIllIlllIllll, String lIIIllIlllIlllI, Shape lIIIllIlllIllIl, int lIIIllIlllIllII, String lIIIllIlllIlIll, Rectangle lIIIllIlllIlIlI, String lIIIllIlllIlIIl, Vector lIIIllIlllIlIII, Font lIIIllIlllIIlll) {
        Class clsA;
        Class clsA2;
        super(lIIIllIlllIllll, lIIIllIlllIlllI, lIIIllIlllIllIl, lIIIllIlllIllII, lIIIllIlllIlIll, (String) null, new Hashtable(), ((cK968.K[11] + 249) ^ 885) - 790947335);
        this.e = new Vector();
        this.f = null;
        this.b = cK968.K[4] ^ 903688167;
        this.g = lIIIllIlllIlIlI;
        this.i = ((cK968.K[4] + 520) ^ 94) - 903688623;
        this.j = cK968.K[14] - 586648940;
        this.k = lIIIllIlllIIlll;
        if (lIIIllIlllIlIIl != null) {
            try {
                if (l == null) {
                    clsA = a(mS(cK968.K[5] - 1168746791, cK968.K[4] - 903688127, cK968.K[7] ^ 249644824));
                    l = clsA;
                } else {
                    clsA = l;
                }
                this.h = clsA.getField(lIIIllIlllIlIIl).getInt(null);
            } catch (Throwable lIIIllIllllIIll) {
                System.err.println(lIIIllIllllIIll);
            }
        }
        Enumeration lIIIllIlllIIllI = lIIIllIlllIlIII.elements();
        while (lIIIllIlllIIllI.hasMoreElements()) {
            String str = (String) lIIIllIlllIIllI.nextElement();
            try {
                if (m == null) {
                    clsA2 = a(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414184, ((cK968.K[6] + 244) ^ 242) - 368121882, ((cK968.K[6] + 388) ^ 247) - 368081196));
                    m = clsA2;
                } else {
                    clsA2 = m;
                }
                addCommandType(clsA2.getField(str).getInt(null));
            } catch (Exception lIIIllIllllIIlI) {
                System.err.println(mS((-1518186620) + cK968.K[9], cK968.K[3] ^ 954838595, cK968.K[13] - 570422070) + lIIIllIllllIIlI);
            } catch (Throwable lIIIllIllllIIIl) {
                throw new RuntimeException(lIIIllIllllIIIl);
            }
        }
    }

    @Override // org.microemu.device.impl.SoftButton
    public int getType() {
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

    public static Class a(String lIIIllIIllIIlIl) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lIIIllIIllIIlIl);
        } catch (ClassNotFoundException lIIIllIIllIIIll) {
            throw new NoClassDefFoundError().initCause(lIIIllIIllIIIll);
        }
    }

    static {
        mS_i0(fD);
        LEFT = 1;
        RIGHT = 2;
    }

    public void paint(Graphics lIIIllIlIIIIlII) {
        J2SEDeviceDisplay j2SEDeviceDisplay;
        int lIIIllIlIIIllIl;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.i || this.g == null) {
            return;
        }
        java.awt.Shape lIIIllIlIIIIllI = lIIIllIlIIIIlII.getClip();
        lIIIllIlIIIIlII.setClip(this.g.x, this.g.y, this.g.width, this.g.height);
        if (this.b == ((cK968.K[11] + 249) ^ 885) - 790947334) {
            Device device = DeviceFactory.getDevice();
            if (device == null || !(device.getDeviceDisplay() instanceof J2SEDeviceDisplay)) {
                j2SEDeviceDisplay = null;
            } else {
                j2SEDeviceDisplay = (J2SEDeviceDisplay) device.getDeviceDisplay();
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            J2SEDeviceDisplay lIIIllIlIIIIlll = j2SEDeviceDisplay;
            if (lIIIllIlIIIIlll == null || !lIIIllIlIIIIlll.isResizable()) {
                int lIIIllIlIIIlIIl = ((cK968.K[7] ^ 553) + 602) ^ 249688494;
                if (lIIIllIlIIIIlll != null) {
                    if (this.j) {
                        lIIIllIlIIIIlII.setColor(lIIIllIlIIIIlll.b);
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        lIIIllIlIIIIlII.setColor(lIIIllIlIIIIlll.a);
                    }
                }
                lIIIllIlIIIIlII.fillRect(this.g.x, this.g.y, this.g.width, this.g.height);
                synchronized (this) {
                    if (this.f != null) {
                        if (this.k != null && device != null) {
                            lIIIllIlIIIIlII.setFont(((J2SEFont) ((J2SEFontManager) device.getFontManager()).a(this.k)).getFont());
                        }
                        FontMetrics fontMetrics = lIIIllIlIIIIlII.getFontMetrics();
                        if (this.h == RIGHT) {
                            lIIIllIlIIIlIIl = (this.g.width - fontMetrics.stringWidth(this.f.getLabel())) - (((cK968.K[15] ^ 799) + 720) ^ 503729915);
                        }
                        if (lIIIllIlIIIIlll != null) {
                            if (this.j) {
                                lIIIllIlIIIIlII.setColor(lIIIllIlIIIIlll.a);
                                int i4 = cK968.K[1];
                                if (((i4 * (i4 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                lIIIllIlIIIIlII.setColor(lIIIllIlIIIIlll.b);
                            }
                        }
                        lIIIllIlIIIIlII.drawString(this.f.getLabel(), this.g.x + lIIIllIlIIIlIIl, (this.g.y + this.g.height) - fontMetrics.getDescent());
                    }
                }
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                if (this.j) {
                    lIIIllIlIIIIlII.setColor(new Color(cK968.K[4] ^ 903687985, ((cK968.K[4] + 520) ^ 94) - 903688404, cK968.K[14] - 586648710));
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    lIIIllIlIIIIlII.setColor(new Color(cK968.K[5] - 1168746547, cK968.K[4] - 903687921, cK968.K[7] ^ 249687429));
                }
                lIIIllIlIIIIlII.fillRect(this.g.x, this.g.y, this.g.width, this.g.height);
                synchronized (this) {
                    if (this.f != null) {
                        lIIIllIlIIIIlII.setFont(new java.awt.Font(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414214, ((cK968.K[6] + 244) ^ 242) - 368121905, ((cK968.K[6] + 388) ^ 247) - 368080375), (-1518186690) + cK968.K[9], cK968.K[3] ^ 954838605));
                        FontMetrics fontMetrics2 = lIIIllIlIIIIlII.getFontMetrics();
                        int iStringWidth = fontMetrics2.stringWidth(this.f.getLabel());
                        if (this.h == RIGHT) {
                            lIIIllIlIIIllIl = (this.g.width - iStringWidth) - (cK968.K[13] - 570463763);
                            int i7 = cK968.K[1];
                            if (((i7 * (i7 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            lIIIllIlIIIllIl = ((cK968.K[2] + 714) ^ 165) - 1318589259;
                        }
                        int lIIIllIIllllIlI = this.g.y + (((this.g.height + fontMetrics2.getAscent()) - fontMetrics2.getDescent()) / (cK968.K[12] ^ 1055413692));
                        if (this.j) {
                            lIIIllIlIIIIlII.setColor(new Color(cK968.K[9] - 1518186691, ((cK968.K[9] ^ 808) + 936) ^ 1518188533, ((cK968.K[0] + 194) ^ 441) - 1240755353));
                            int i8 = cK968.K[1];
                            if (((i8 * (i8 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            lIIIllIlIIIIlII.setColor(new Color((-570463745) + cK968.K[13], cK968.K[6] ^ 368121847, ((cK968.K[15] ^ 262) + 4) ^ 503729690));
                        }
                        lIIIllIlIIIIlII.drawString(this.f.getLabel(), this.g.x + lIIIllIlIIIllIl, lIIIllIIllllIlI);
                    }
                }
                int i9 = cK968.K[1];
                if (((i9 * (i9 + 1)) & 1) != 0) {
                    throw null;
                }
                int i10 = cK968.K[1];
                if (((i10 * (i10 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int i11 = cK968.K[1];
            if (((i11 * (i11 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (this.b == (((cK968.K[10] ^ 391) + 502) ^ 221372095)) {
            if (this.j) {
                lIIIllIlIIIIlII.drawImage(((J2SEImmutableImage) this.d).getImage(), this.g.x, this.g.y, (ImageObserver) null);
                int i12 = cK968.K[1];
                if (((i12 * (i12 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                lIIIllIlIIIIlII.drawImage(((J2SEImmutableImage) this.c).getImage(), this.g.x, this.g.y, (ImageObserver) null);
            }
        }
        lIIIllIlIIIIlII.setClip(lIIIllIlIIIIllI);
    }

    @Override // org.microemu.device.impl.SoftButton
    public void setCommand(Command lIIIllIlIllllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            this.f = lIIIllIlIllllll;
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v16, types: [boolean, int] */
    public J2SESoftButton(int lIIIllIllIlIIlI, String lIIIllIllIlIIIl, Rectangle lIIIllIllIlIIII, Image lIIIllIllIIllll, Image lIIIllIllIIlllI) {
        super(lIIIllIllIlIIlI, lIIIllIllIlIIIl, (Shape) null, ((cK968.K[11] + 249) ^ 885) - (-1356536313), (String) null, (String) null, (Hashtable) null, cK968.K[4] ^ 903688166);
        this.e = new Vector();
        this.f = null;
        this.b = ((cK968.K[4] + 520) ^ 94) - 903688622;
        this.g = lIIIllIllIlIIII;
        this.c = lIIIllIllIIllll;
        this.d = lIIIllIllIIlllI;
        this.i = cK968.K[14] - 586648939;
        this.j = cK968.K[5] - 1168746791;
    }

    @Override // org.microemu.device.impl.SoftButton
    public void setPressed(boolean lIIIllIlIIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.j = lIIIllIlIIlllll;
        }
    }

    public void addCommandType(int lIIIllIIllIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.e.addElement(Integer.valueOf(lIIIllIIllIlIll));
        }
    }

    @Override // org.microemu.device.impl.SoftButton
    public boolean isVisible() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.i;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.impl.SoftButton
    public boolean isPressed() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.j;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.impl.SoftButton
    public Rectangle getPaintable() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.g;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.impl.SoftButton
    public void setVisible(boolean lIIIllIlIlIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.i = lIIIllIlIlIlIII;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -31184;
        sArr[1] = -5030;
        sArr[2] = 26105;
        sArr[3] = 26700;
        sArr[4] = 21599;
        sArr[5] = 28755;
        sArr[6] = 17971;
        sArr[7] = -30068;
        sArr[8] = 1658;
        sArr[9] = -12053;
        sArr[10] = -19505;
        sArr[11] = -19804;
        sArr[12] = 20518;
        sArr[13] = 6701;
        sArr[14] = -3754;
        sArr[15] = -20618;
        sArr[16] = 13825;
        sArr[17] = -7033;
        sArr[18] = -2552;
        sArr[19] = -6083;
        sArr[20] = -5042;
        sArr[21] = 10352;
        sArr[22] = 17955;
        sArr[23] = -19876;
        sArr[24] = -29112;
        sArr[25] = 10492;
        sArr[26] = -13407;
        sArr[27] = 627;
        sArr[28] = -26635;
        sArr[29] = 8734;
        sArr[30] = 8550;
        sArr[31] = -20634;
        sArr[32] = 24081;
        sArr[33] = 27768;
        sArr[34] = -2536;
        sArr[35] = -18389;
        sArr[36] = -25538;
        sArr[37] = 16510;
        sArr[38] = 11800;
        sArr[39] = -23956;
        sArr[40] = -29134;
        sArr[41] = -24419;
        sArr[42] = 3093;
        sArr[43] = -3493;
        sArr[44] = 30693;
        sArr[45] = 31240;
        sArr[46] = -13891;
        sArr[47] = 28529;
        sArr[48] = -27012;
        sArr[49] = -5074;
        sArr[50] = -21077;
        sArr[51] = -28494;
        sArr[52] = -13139;
        sArr[53] = 12457;
        sArr[54] = 19978;
        sArr[55] = 2683;
        sArr[56] = 30273;
        sArr[57] = -8020;
        sArr[58] = -7130;
        sArr[59] = -21909;
        sArr[60] = -22537;
        sArr[61] = 14840;
        sArr[62] = 18893;
        sArr[63] = -30877;
        sArr[64] = -24949;
        sArr[65] = 27678;
        sArr[66] = 28091;
        sArr[67] = 22690;
        sArr[68] = 3229;
        sArr[69] = 24761;
        sArr[70] = -23046;
        sArr[71] = -21889;
        sArr[72] = 20039;
        sArr[73] = 16537;
        sArr[74] = -19452;
        sArr[75] = 2649;
        sArr[76] = -14411;
        sArr[77] = -15929;
        sArr[78] = -11893;
        sArr[79] = -20569;
        sArr[80] = 5794;
        sArr[81] = -5060;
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
