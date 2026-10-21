package org.microemu.device.j2se;

import emu.cK968;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.MediaTracker;
import java.awt.Shape;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.awt.image.FilteredImageSource;
import java.awt.image.ImageFilter;
import java.awt.image.ImageObserver;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import org.microemu.DisplayAccess;
import org.microemu.EmulatorContext;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.ui.swing.SwingDisplayComponent;
import org.microemu.app.util.IOUtils;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.MutableImage;
import org.microemu.device.impl.Button;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.PositionedImage;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.impl.ui.CommandManager;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/J2SEDeviceDisplay.class */
public class J2SEDeviceDisplay implements DeviceDisplayImpl {
    public /* synthetic */ PositionedImage k;
    public /* synthetic */ PositionedImage i;
    public /* synthetic */ Color a;
    public /* synthetic */ Rectangle e;
    public /* synthetic */ EmulatorContext c;
    public /* synthetic */ Color b;
    public /* synthetic */ int h;
    public static final /* synthetic */ int SOFT_BAR_HEIGHT;
    public /* synthetic */ boolean l;
    public /* synthetic */ PositionedImage j;
    public /* synthetic */ int g;
    public /* synthetic */ Rectangle d;
    public /* synthetic */ boolean f;
    private static short[] fD = new short[70];

    public void paintDisplayable(Graphics llIllIllIlIIIl, int llIllIllIlIIII, int llIllIllIIllll, int llIllIllIIlllI, int llIllIllIIllIl) {
        Displayable current;
        MIDletAccess mIDletAccess;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        DisplayAccess llIllIllIIllII = null;
        if (this.c != null && (this.c.getDisplayComponent() instanceof SwingDisplayComponent)) {
            llIllIllIIllII = ((SwingDisplayComponent) this.c.getDisplayComponent()).getSlotDisplayAccess();
        }
        if (llIllIllIIllII == null && (mIDletAccess = MIDletBridge.getMIDletAccess()) != null) {
            llIllIllIIllII = mIDletAccess.getDisplayAccess();
        }
        if (llIllIllIIllII == null || (current = llIllIllIIllII.getCurrent()) == null) {
            return;
        }
        llIllIllIlIIIl.setColor(this.b);
        Shape llIllIllIlIlIl = llIllIllIlIIIl.getClip();
        if (!(current instanceof Canvas) || ((Canvas) current).getWidth() != this.d.width || ((Canvas) current).getHeight() != this.d.height) {
            llIllIllIlIIIl.translate(this.e.x, this.e.y);
        }
        llIllIllIlIIIl.setClip(llIllIllIlIIII, llIllIllIIllll, llIllIllIIlllI, llIllIllIIllIl);
        Font llIllIllIlIlII = llIllIllIlIIIl.getFont();
        llIllIllIIllII.paint(new J2SEDisplayGraphics((Graphics2D) llIllIllIlIIIl, getDisplayImage()));
        llIllIllIlIIIl.setFont(llIllIllIlIlII);
        if (!(current instanceof Canvas) || ((Canvas) current).getWidth() != this.d.width || ((Canvas) current).getHeight() != this.d.height) {
            llIllIllIlIIIl.translate(-this.e.x, -this.e.y);
        }
        llIllIllIlIIIl.setClip(llIllIllIlIlIl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v19, types: [boolean, int] */
    @Override // org.microemu.device.DeviceDisplay
    public Image createImage(Image llIllIIIlllIll, int llIllIIIlllIlI, int llIllIIIlllIIl, int llIllIIIlllIII, int llIllIIIllIlll, int llIllIIIllIllI) {
        int llIllIIIlllIIl2;
        int llIllIIIllllIl;
        int llIllIIIlllIlI2;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIllIIIlllIll == null) {
            throw new NullPointerException();
        }
        if (llIllIIIlllIlI + llIllIIIlllIII > llIllIIIlllIll.getWidth() || llIllIIIlllIIl + llIllIIIllIlll > llIllIIIlllIll.getHeight() || llIllIIIlllIII <= 0 || llIllIIIllIlll <= 0 || llIllIIIlllIlI < 0 || llIllIIIlllIIl < 0) {
            throw new IllegalArgumentException(mS(((cK968.K[2] + 110) ^ 745) - 1318589298, ((cK968.K[7] ^ 748) + 697) ^ 249688667, cK968.K[3] ^ 954795493));
        }
        int[] iArr = new int[llIllIIIllIlll * llIllIIIlllIII];
        int[] iArr2 = new int[llIllIIIllIlll * llIllIIIlllIII];
        if (llIllIIIlllIll instanceof J2SEImmutableImage) {
            ((J2SEImmutableImage) llIllIIIlllIll).getRGB(iArr, ((cK968.K[11] + 249) ^ 885) - 790947335, llIllIIIlllIII, llIllIIIlllIlI, llIllIIIlllIIl, llIllIIIlllIII, llIllIIIllIlll);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            ((J2SEMutableImage) llIllIIIlllIll).getRGB(iArr, cK968.K[4] ^ 903688166, llIllIIIlllIII, llIllIIIlllIlI, llIllIIIlllIIl, llIllIIIlllIII, llIllIIIllIlll);
        }
        switch (llIllIIIllIllI) {
            case 0:
                llIllIIIlllIIl2 = ((cK968.K[4] + 520) ^ 94) - 903688624;
                llIllIIIllllIl = cK968.K[14] - 586648939;
                llIllIIIlllIlI2 = cK968.K[5] - 1168746791;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 1:
                llIllIIIlllIIl2 = (llIllIIIllIlll - (cK968.K[4] - 903688165)) * llIllIIIlllIII;
                llIllIIIllllIl = cK968.K[7] ^ 249687420;
                llIllIIIlllIlI2 = -(llIllIIIlllIII << (((cK968.K[12] ^ 401) + 864) ^ 1055414158));
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 2:
                llIllIIIlllIIl2 = llIllIIIlllIII - (((cK968.K[6] + 244) ^ 242) - 368121913);
                llIllIIIllllIl = ((cK968.K[6] + 388) ^ 247) - 368122288;
                llIllIIIlllIlI2 = llIllIIIlllIII << ((-1518186690) + cK968.K[9]);
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 3:
                llIllIIIlllIIl2 = (llIllIIIllIlll * llIllIIIlllIII) - (cK968.K[3] ^ 954838592);
                llIllIIIllllIl = cK968.K[13] - 570463776;
                llIllIIIlllIlI2 = ((cK968.K[2] + 714) ^ 165) - 1318589271;
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 4:
                llIllIIIlllIIl2 = cK968.K[12] ^ 1055413694;
                llIllIIIllllIl = llIllIIIlllIII;
                llIllIIIlllIlI2 = (-(llIllIIIllIlll * llIllIIIlllIII)) + (cK968.K[9] - 1518186690);
                llIllIIIlllIII = llIllIIIllIlll;
                llIllIIIllIlll = llIllIIIllllIl;
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 5:
                llIllIIIlllIIl2 = (llIllIIIllIlll - (((cK968.K[9] ^ 808) + 936) ^ 1518188434)) * llIllIIIlllIII;
                llIllIIIllllIl = -llIllIIIlllIII;
                llIllIIIlllIlI2 = (llIllIIIllIlll * llIllIIIlllIII) + (((cK968.K[0] + 194) ^ 441) - 1240755556);
                llIllIIIlllIII = llIllIIIllIlll;
                llIllIIIllIlll = llIllIIIlllIII;
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 6:
                llIllIIIlllIIl2 = llIllIIIlllIII - ((-570463774) + cK968.K[13]);
                llIllIIIllllIl = llIllIIIlllIII;
                llIllIIIlllIlI2 = (-(llIllIIIllIlll * llIllIIIlllIII)) - (cK968.K[6] ^ 368121813);
                llIllIIIlllIII = llIllIIIllIlll;
                llIllIIIllIlll = llIllIIIllllIl;
                int i9 = cK968.K[1];
                if (((i9 * (i9 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 7:
                llIllIIIlllIIl2 = (llIllIIIllIlll * llIllIIIlllIII) - (((cK968.K[15] ^ 262) + 4) ^ 503729718);
                llIllIIIllllIl = -llIllIIIlllIII;
                llIllIIIlllIlI2 = llIllIIIlllIIl2;
                llIllIIIlllIII = llIllIIIllIlll;
                llIllIIIllIlll = llIllIIIlllIII;
                int i10 = cK968.K[1];
                if (((i10 * (i10 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            default:
                throw new IllegalArgumentException(mS(((cK968.K[7] ^ 553) + 602) ^ 249688494, ((cK968.K[15] ^ 799) + 720) ^ 503729911, ((cK968.K[10] ^ 391) + 502) ^ 221345482));
        }
        int llIllIIIllIllI2 = ((cK968.K[5] ^ 574) + 734) ^ 1168748023;
        int llIllIIlIIIIII = cK968.K[7] ^ 249687421;
        while (llIllIIIllIllI2 < llIllIIIllIlll) {
            int llIllIIlIIIIIl = ((cK968.K[7] + 201) ^ 595) - 249687061;
            while (llIllIIlIIIIIl < llIllIIIlllIII) {
                iArr2[llIllIIlIIIIII] = iArr[llIllIIIlllIIl2];
                llIllIIlIIIIIl++;
                llIllIIIlllIIl2 += llIllIIIllllIl;
                llIllIIlIIIIII++;
                int i11 = cK968.K[1];
                if (((i11 * (i11 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            llIllIIIllIllI2++;
            llIllIIIlllIIl2 += llIllIIIlllIlI2;
            int i12 = cK968.K[1];
            if (((i12 * (i12 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return createRGBImage(iArr2, llIllIIIlllIII, llIllIIIllIlll, cK968.K[13] - 570463774);
    }

    static {
        mS_i0(fD);
        SOFT_BAR_HEIGHT = 26;
    }

    @Override // org.microemu.device.DeviceDisplay
    public int getFullHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d.height;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Rectangle getDisplayPaintable() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.e;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.DeviceDisplay
    public int numAlphaLevels() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.h;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.impl.DeviceDisplayImpl
    public void setForegroundColor(org.microemu.device.impl.Color llIlIlllllllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b = new Color(llIlIlllllllll.getRGB());
        }
    }

    @Override // org.microemu.device.impl.DeviceDisplayImpl
    public void setMode123Image(PositionedImage llIlIllllIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.i = llIlIllllIIlll;
        }
    }

    public org.microemu.device.impl.Color getForegroundColor() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new org.microemu.device.impl.Color(this.b.getRGB());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.impl.DeviceDisplayImpl
    public void setResizable(boolean llIllIlIIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.l = llIllIlIIlIllI;
        }
    }

    @Override // org.microemu.device.impl.DeviceDisplayImpl
    public void setNumAlphaLevels(int llIllIIIIlIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.h = llIllIIIIlIlll;
        }
    }

    public void paintControls(Graphics llIllIlllIllll) {
        MIDletAccess llIllIlllllIll;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Device llIllIlllIlllI = null;
        if (this.c != null && (this.c.getDisplayComponent() instanceof SwingDisplayComponent)) {
            llIllIlllIlllI = ((SwingDisplayComponent) this.c.getDisplayComponent()).getSlotDevice();
        }
        if (llIllIlllIlllI == null) {
            llIllIlllIlllI = DeviceFactory.getDevice();
        }
        if (llIllIlllIlllI == null) {
            return;
        }
        if (!isResizable()) {
            llIllIlllIllll.setColor(this.a);
            llIllIlllIllll.fillRect(cK968.K[13] - 570463775, ((cK968.K[2] + 714) ^ 165) - 1318589271, this.d.width, this.e.y);
            llIllIlllIllll.fillRect(cK968.K[12] ^ 1055413694, this.e.y, this.e.x, this.e.height);
            llIllIlllIllll.fillRect(this.e.x + this.e.width, this.e.y, (this.d.width - this.e.x) - this.e.width, this.e.height);
            llIllIlllIllll.fillRect(cK968.K[9] - 1518186691, this.e.y + this.e.height, this.d.width, (this.d.height - this.e.y) - this.e.height);
            llIllIlllIllll.setColor(this.b);
            Enumeration llIllIlllIllIl = llIllIlllIlllI.getSoftButtons().elements();
            while (llIllIlllIllIl.hasMoreElements()) {
                ((J2SESoftButton) llIllIlllIllIl.nextElement()).paint(llIllIlllIllll);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int llIllIlllIllII = llIllIlllIlllI.getInputMethod().getInputMode();
            if (llIllIlllIllII == (((cK968.K[9] ^ 808) + 936) ^ 1518188434)) {
                llIllIlllIllll.drawImage(((J2SEImmutableImage) this.i.getImage()).getImage(), this.i.getRectangle().x, this.i.getRectangle().y, (ImageObserver) null);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                return;
            }
            if (llIllIlllIllII != ((cK968.K[0] + 194) ^ 441) - 1240755555) {
                if (llIllIlllIllII == (-570463772) + cK968.K[13]) {
                    llIllIlllIllll.drawImage(((J2SEImmutableImage) this.k.getImage()).getImage(), this.k.getRectangle().x, this.k.getRectangle().y, (ImageObserver) null);
                    return;
                }
                return;
            } else {
                llIllIlllIllll.drawImage(((J2SEImmutableImage) this.j.getImage()).getImage(), this.j.getRectangle().x, this.j.getRectangle().y, (ImageObserver) null);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
                return;
            }
        }
        if (this.d == null || this.e == null || this.d.height <= this.e.height) {
            return;
        }
        int llIllIllllIlIl = this.e.height;
        int llIllIllllIlII = this.d.height - this.e.height;
        int llIllIllllIIll = this.d.width;
        updateSoftButtonBounds();
        llIllIlllIllll.setColor(new Color(((cK968.K[11] + 249) ^ 885) - 790947091, cK968.K[4] ^ 903687955, ((cK968.K[4] + 520) ^ 94) - 903688376));
        llIllIlllIllll.fillRect(cK968.K[14] - 586648940, llIllIllllIlIl, llIllIllllIIll, llIllIllllIlII);
        llIllIlllIllll.setColor(new Color(cK968.K[5] - 1168746576, cK968.K[4] - 903687948, cK968.K[7] ^ 249687453));
        llIllIlllIllll.drawLine(((cK968.K[12] ^ 401) + 864) ^ 1055414159, llIllIllllIlIl, llIllIllllIIll, llIllIllllIlIl);
        DisplayAccess llIllIllllIIlI = null;
        if (this.c != null && (this.c.getDisplayComponent() instanceof SwingDisplayComponent)) {
            llIllIllllIIlI = ((SwingDisplayComponent) this.c.getDisplayComponent()).getSlotDisplayAccess();
        }
        if (llIllIllllIIlI == null && (llIllIlllllIll = MIDletBridge.getMIDletAccess()) != null) {
            llIllIllllIIlI = llIllIlllllIll.getDisplayAccess();
        }
        if (llIllIllllIIlI != null && llIllIllllIIlI.getCurrent() != null) {
            Displayable llIllIlllllIIl = llIllIllllIIlI.getCurrent();
            int i5 = ((cK968.K[6] + 244) ^ 242) - 368121914;
            Enumeration enumerationElements = llIllIlllIlllI.getSoftButtons().elements();
            while (enumerationElements.hasMoreElements()) {
                SoftButton softButton = (SoftButton) enumerationElements.nextElement();
                if (softButton.getType() == ((cK968.K[6] + 388) ^ 247) - 368122286 && softButton.getCommand() != null) {
                    i5 = (-1518186690) + cK968.K[9];
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) == 0) {
                        break;
                    } else {
                        throw null;
                    }
                }
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            if (i5 == 0 && llIllIlllllIIl.ui != null && llIllIlllllIIl.ui.getCommandsUI() != null && llIllIlllllIIl.ui.getCommandsUI().size() > 0) {
                CommandManager.getInstance().updateCommands(llIllIlllllIIl.ui.getCommandsUI());
            }
        }
        Enumeration llIllIllllIIIl = llIllIlllIlllI.getSoftButtons().elements();
        while (llIllIllllIIIl.hasMoreElements()) {
            SoftButton llIllIllllIllI = (SoftButton) llIllIllllIIIl.nextElement();
            if (llIllIllllIllI.getType() == (cK968.K[3] ^ 954838592)) {
                ((J2SESoftButton) llIllIllllIllI).paint(llIllIlllIllll);
            }
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    @Override // org.microemu.device.DeviceDisplay
    public Image createRGBImage(int[] llIllIIllIIIlI, int llIllIIllIIIIl, int llIllIIllIIIII, boolean llIllIIlIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIllIIllIIIlI == null) {
            throw new NullPointerException();
        }
        if (llIllIIllIIIIl <= 0 || llIllIIllIIIII <= 0) {
            throw new IllegalArgumentException();
        }
        BufferedImage llIllIIllIIlIl = new BufferedImage(llIllIIllIIIIl, llIllIIllIIIII, ((cK968.K[11] + 249) ^ 885) - 790947333);
        if (!llIllIIlIlllll) {
            int llIllIIllIlIII = llIllIIllIIIlI.length;
            int[] iArr = new int[llIllIIllIlIII];
            int llIllIIllIlIIl = cK968.K[4] ^ 903688166;
            while (llIllIIllIlIIl < llIllIIllIlIII) {
                iArr[llIllIIllIlIIl] = llIllIIllIIIlI[llIllIIllIlIIl] | (((cK968.K[4] + 520) ^ 94) - 920465840);
                llIllIIllIlIIl++;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            llIllIIllIIIlI = iArr;
        }
        llIllIIllIIlIl.setRGB(cK968.K[14] - 586648940, cK968.K[5] - 1168746791, llIllIIllIIIIl, llIllIIllIIIII, llIllIIllIIIlI, cK968.K[4] - 903688166, llIllIIllIIIIl);
        Object llIllIIllIIlII = null;
        if (isColor()) {
            if (this.a.getRed() != (cK968.K[7] ^ 249687426) || this.a.getGreen() != (((cK968.K[12] ^ 401) + 864) ^ 1055414128) || this.a.getBlue() != ((cK968.K[6] + 244) ^ 242) - 368121659 || this.b.getRed() != 0 || this.b.getGreen() != 0 || this.b.getBlue() != 0) {
                llIllIIllIIlII = new RGBImageFilter();
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        } else if (numColors() == ((cK968.K[6] + 388) ^ 247) - 368122285) {
            llIllIIllIIlII = new BWImageFilter();
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            llIllIIllIIlII = new GrayImageFilter();
        }
        if (llIllIIllIIlII == null) {
            return new J2SEImmutableImage((java.awt.Image) llIllIIllIIlIl);
        }
        return new J2SEImmutableImage(Toolkit.getDefaultToolkit().createImage(new FilteredImageSource(llIllIIllIIlIl.getSource(), (ImageFilter) llIllIIllIIlII)));
    }

    public org.microemu.device.impl.Color getBackgroundColor() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new org.microemu.device.impl.Color(this.a.getRGB());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.DeviceDisplay
    public int getFullWidth() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d.width;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.DeviceDisplay
    public MutableImage getDisplayImage() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.c.getDisplayComponent().getDisplayImage();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void updateSoftButtonBounds() {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.d == null) {
            return;
        }
        int llIlllIIIlIlIl = this.d.width;
        int llIlllIIIIllIl = this.d.height;
        if (this.e == null || llIlllIIIIllIl <= this.e.height) {
            i = ((cK968.K[11] + 249) ^ 885) - 790947309;
        } else {
            i = llIlllIIIIllIl - this.e.height;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int llIlllIIIlIIll = i;
        int llIlllIIIlIIlI = llIlllIIIIllIl - llIlllIIIlIIll;
        int llIlllIIIlIIIl = llIlllIIIlIlIl / (cK968.K[4] ^ 903688164);
        Device llIlllIIIlIIII = null;
        if (this.c != null && (this.c.getDisplayComponent() instanceof SwingDisplayComponent)) {
            llIlllIIIlIIII = ((SwingDisplayComponent) this.c.getDisplayComponent()).getSlotDevice();
        }
        if (llIlllIIIlIIII == null) {
            llIlllIIIlIIII = DeviceFactory.getDevice();
        }
        if (llIlllIIIlIIII == null || llIlllIIIlIIII.getSoftButtons() == null) {
            return;
        }
        Enumeration llIlllIIIlIlll = llIlllIIIlIIII.getSoftButtons().elements();
        while (llIlllIIIlIlll.hasMoreElements()) {
            SoftButton softButton = (SoftButton) llIlllIIIlIlll.nextElement();
            if (softButton.getType() == ((cK968.K[4] + 520) ^ 94) - 903688623) {
                if (mS(cK968.K[14] - 586648910, cK968.K[5] - 1168746786, cK968.K[4] - 903644081).equalsIgnoreCase(softButton.getName())) {
                    softButton.setPaintable(new Rectangle(cK968.K[7] ^ 249687421, llIlllIIIlIIlI, llIlllIIIlIIIl, llIlllIIIlIIll));
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (mS(((cK968.K[12] ^ 401) + 864) ^ 1055414188, ((cK968.K[6] + 244) ^ 242) - 368121909, ((cK968.K[6] + 388) ^ 247) - 368077761).equalsIgnoreCase(softButton.getName())) {
                    softButton.setPaintable(new Rectangle(llIlllIIIlIIIl, llIlllIIIlIIlI, llIlllIIIlIlIl - llIlllIIIlIIIl, llIlllIIIlIIll));
                }
            }
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    @Override // org.microemu.device.DeviceDisplay
    public void repaint(int llIllIlIlllIll, int llIllIlIlllIlI, int llIllIlIlllIIl, int llIllIlIlllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.getDisplayComponent().repaintRequest(llIllIlIlllIll, llIllIlIlllIlI, llIllIlIlllIIl, llIllIlIlllIII);
        }
    }

    @Override // org.microemu.device.DeviceDisplay
    public Image createImage(InputStream llIllIIlllIlIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIllIIlllIlIl == null) {
            throw new IOException();
        }
        return a(llIllIIlllIlIl);
    }

    @Override // org.microemu.device.impl.DeviceDisplayImpl
    public void setNumColors(int llIllIIIIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.g = llIllIIIIIllll;
        }
    }

    @Override // org.microemu.device.DeviceDisplay
    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.e.height;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.DeviceDisplay
    public int getWidth() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.e.width;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.impl.DeviceDisplayImpl
    public void setModeAbcUpperImage(PositionedImage llIlIlllIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.j = llIlIlllIllIll;
        }
    }

    @Override // org.microemu.device.impl.DeviceDisplayImpl
    public SoftButton createSoftButton(int llIlIlIlllIlIl, String llIlIlIlllIlII, org.microemu.device.impl.Shape llIlIlIlllIIll, int llIlIlIlllIIlI, String llIlIlIlllIIIl, Rectangle llIlIlIlllIIII, String llIlIlIllIllll, Vector llIlIlIllIlllI, javax.microedition.lcdui.Font llIlIlIllIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new J2SESoftButton(llIlIlIlllIlIl, llIlIlIlllIlII, llIlIlIlllIIll, llIlIlIlllIIlI, llIlIlIlllIIIl, llIlIlIlllIIII, llIlIlIllIllll, llIlIlIllIlllI, llIlIlIllIllIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.impl.DeviceDisplayImpl
    public void setBackgroundColor(org.microemu.device.impl.Color llIllIIIIIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a = new Color(llIllIIIIIIlIl.getRGB());
        }
    }

    @Override // org.microemu.device.DeviceDisplay
    public Image createImage(int llIllIlIIIIllI, int llIllIlIIIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIllIlIIIIllI <= 0 || llIllIlIIIIlIl <= 0) {
            throw new IllegalArgumentException();
        }
        return new J2SEMutableImage(llIllIlIIIIllI, llIllIlIIIIlIl);
    }

    @Override // org.microemu.device.impl.DeviceDisplayImpl
    public void setDisplayRectangle(Rectangle llIlIlllllIlll) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.d = llIlIlllllIlll;
        if (!isResizable() || llIlIlllllIlll == null) {
            return;
        }
        if (llIlIlllllIlll.height > ((cK968.K[11] + 249) ^ 885) - 790947259) {
            i = llIlIlllllIlll.height - (cK968.K[4] ^ 903688188);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i = llIlIlllllIlll.height;
        }
        int llIlIlllllIlII = i;
        this.e = new Rectangle(((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648940, llIlIlllllIlll.width, llIlIlllllIlII);
        updateSoftButtonBounds();
    }

    @Override // org.microemu.device.DeviceDisplay
    public Image createImage(byte[] llIllIIIlIIIll, int llIllIIIlIIIlI, int llIllIIIlIIIIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return a(new ByteArrayInputStream(llIllIIIlIIIll, llIllIIIlIIIlI, llIllIIIlIIIIl));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.impl.DeviceDisplayImpl
    public void setIsColor(boolean llIllIIIIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.f = llIllIIIIIlIll;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [boolean, int] */
    @Override // org.microemu.device.DeviceDisplay
    public boolean isFullScreenMode() {
        DisplayAccess llIlllIIlIlllI;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.c != null && (this.c.getDisplayComponent() instanceof SwingDisplayComponent) && (llIlllIIlIlllI = ((SwingDisplayComponent) this.c.getDisplayComponent()).getSlotDisplayAccess()) != null) {
            return llIlllIIlIlllI.isFullScreenMode();
        }
        MIDletAccess mIDletAccess = MIDletBridge.getMIDletAccess();
        if (mIDletAccess == null) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        DisplayAccess displayAccess = mIDletAccess.getDisplayAccess();
        if (displayAccess != null) {
            return displayAccess.isFullScreenMode();
        }
        boolean z = cK968.K[4] ^ 903688166;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return z;
    }

    @Override // org.microemu.device.DeviceDisplay
    public void setScrollDown(boolean llIllIlIlIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Enumeration enumerationElements = DeviceFactory.getDevice().getSoftButtons().elements();
        while (enumerationElements.hasMoreElements()) {
            SoftButton llIllIlIlIllll = (SoftButton) enumerationElements.nextElement();
            if (llIllIlIlIllll.getType() == ((cK968.K[11] + 249) ^ 885) - 790947333 && llIllIlIlIllll.getName().equals(mS(cK968.K[4] ^ 903688142, ((cK968.K[4] + 520) ^ 94) - 903688620, cK968.K[14] - 586604248))) {
                llIllIlIlIllll.setVisible(llIllIlIlIllIl);
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    @Override // org.microemu.device.impl.DeviceDisplayImpl
    public boolean isResizable() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.l;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Rectangle getDisplayRectangle() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Image a(String llIlIllIllllIl) throws IOException {
        InputStream resourceAsStream;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        InputStream llIlIllIllllII = null;
        if (this.c != null) {
            llIlIllIllllII = this.c.getResourceAsStream(llIlIllIllllIl);
        }
        if (llIlIllIllllII == null) {
            MIDlet currentMIDlet = MIDletBridge.getCurrentMIDlet();
            Object llIlIlllIIIIlI = currentMIDlet;
            if (currentMIDlet == null) {
                llIlIlllIIIIlI = getClass();
            }
            if (llIlIlllIIIIlI instanceof Class) {
                resourceAsStream = ((Class) llIlIlllIIIIlI).getResourceAsStream(llIlIllIllllIl);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                resourceAsStream = llIlIlllIIIIlI.getClass().getResourceAsStream(llIlIllIllllIl);
            }
            llIlIllIllllII = resourceAsStream;
        }
        if (llIlIllIllllII == null) {
            throw new IOException(llIlIllIllllIl + mS(((cK968.K[11] + 249) ^ 885) - 790947291, cK968.K[4] ^ 903688190, ((cK968.K[4] + 520) ^ 94) - 903647500));
        }
        try {
            Image llIlIllIllllll = a(llIlIllIllllII);
            IOUtils.closeQuietly(llIlIllIllllII);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
            return llIlIllIllllll;
        } catch (Throwable th) {
            IOUtils.closeQuietly(llIlIllIllllII);
            throw th;
        }
    }

    @Override // org.microemu.device.impl.DeviceDisplayImpl
    public Image createSystemImage(URL llIlIlllIlIIll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        java.awt.Image imageCreateImage = Toolkit.getDefaultToolkit().createImage(llIlIlllIlIIll);
        MediaTracker llIlIlllIlIIIl = new MediaTracker(new java.awt.Canvas());
        llIlIlllIlIIIl.addImage(imageCreateImage, ((cK968.K[11] + 249) ^ 885) - 790947335);
        try {
            llIlIlllIlIIIl.waitForID(cK968.K[4] ^ 903688166);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (InterruptedException e) {
        }
        if (llIlIlllIlIIIl.isErrorID(((cK968.K[4] + 520) ^ 94) - 903688624)) {
            throw new IOException();
        }
        return new J2SEImmutableImage(imageCreateImage);
    }

    public Image a(InputStream llIlIllIlIlIII) throws IOException {
        java.awt.Image llIlIllIlIIlII;
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        byte[] bArr = new byte[((cK968.K[11] + 249) ^ 885) - 790946311];
        ByteArrayOutputStream llIlIllIlIIllI = new ByteArrayOutputStream();
        do {
            int i3 = llIlIllIlIlIII.read(bArr);
            if (i3 == (cK968.K[4] ^ (-903688167))) {
                java.awt.Image imageCreateImage = Toolkit.getDefaultToolkit().createImage(llIlIllIlIIllI.toByteArray());
                Object llIlIllIlIIIll = null;
                if (isColor()) {
                    if (this.a.getRed() != cK968.K[14] - 586648685 || this.a.getGreen() != cK968.K[5] - 1168746536 || this.a.getBlue() != cK968.K[4] - 903687911 || this.b.getRed() != 0 || this.b.getGreen() != 0 || this.b.getBlue() != 0) {
                        llIlIllIlIIIll = new RGBImageFilter();
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                } else if (numColors() == (cK968.K[7] ^ 249687423)) {
                    llIlIllIlIIIll = new BWImageFilter();
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    llIlIllIlIIIll = new GrayImageFilter();
                }
                if (llIlIllIlIIIll != null) {
                    FilteredImageSource llIlIllIlIlIlI = new FilteredImageSource(imageCreateImage.getSource(), (ImageFilter) llIlIllIlIIIll);
                    llIlIllIlIIlII = Toolkit.getDefaultToolkit().createImage(llIlIllIlIlIlI);
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    llIlIllIlIIlII = imageCreateImage;
                }
                MediaTracker llIlIllIlIIIlI = new MediaTracker(new java.awt.Canvas());
                llIlIllIlIIIlI.addImage(llIlIllIlIIlII, ((cK968.K[12] ^ 401) + 864) ^ 1055414159);
                try {
                    llIlIllIlIIIlI.waitForID(((cK968.K[6] + 244) ^ 242) - 368121914);
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (InterruptedException e) {
                }
                if (llIlIllIlIIIlI.isErrorID(((cK968.K[6] + 388) ^ 247) - 368122287)) {
                    throw new IOException();
                }
                return new J2SEImmutableImage(llIlIllIlIIlII);
            }
            llIlIllIlIIllI.write(bArr, ((cK968.K[4] + 520) ^ 94) - 903688624, i3);
            i = cK968.K[1];
        } while (((i * (i + 1)) & 1) == 0);
        throw null;
    }

    @Override // org.microemu.device.impl.DeviceDisplayImpl
    public SoftButton createSoftButton(int llIlIlIlIlllIl, String llIlIlIlIlllII, Rectangle llIlIlIlIllIll, Image llIlIlIlIllIlI, Image llIlIlIlIllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new J2SESoftButton(llIlIlIlIlllIl, llIlIlIlIlllII, llIlIlIlIllIll, llIlIlIlIllIlI, llIlIlIlIllIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.DeviceDisplay
    public void setScrollUp(boolean llIllIlIlIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Enumeration llIllIlIlIIIlI = DeviceFactory.getDevice().getSoftButtons().elements();
        while (llIllIlIlIIIlI.hasMoreElements()) {
            SoftButton llIllIlIlIIlIl = (SoftButton) llIllIlIlIIIlI.nextElement();
            if (llIllIlIlIIlIl.getType() == ((cK968.K[11] + 249) ^ 885) - 790947333 && llIllIlIlIIlIl.getName().equals(mS(cK968.K[4] ^ 903688098, ((cK968.K[4] + 520) ^ 94) - 903688622, cK968.K[14] - 586607602))) {
                llIllIlIlIIlIl.setVisible(llIllIlIlIIIll);
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    @Override // org.microemu.device.DeviceDisplay
    public boolean isColor() {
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

    @Override // org.microemu.device.impl.DeviceDisplayImpl
    public void setModeAbcLowerImage(PositionedImage llIlIllllIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.k = llIlIllllIIIIl;
        }
    }

    @Override // org.microemu.device.DeviceDisplay
    public int numColors() {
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

    public J2SEDeviceDisplay(EmulatorContext llIlllIlIIIllI) {
        this.c = llIlllIlIIIllI;
    }

    @Override // org.microemu.device.DeviceDisplay
    public Image createImage(String llIllIIlllllll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return a(llIllIIlllllll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.impl.DeviceDisplayImpl
    public void setDisplayPaintable(Rectangle llIlIllllIlllI) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!isResizable() || this.d == null) {
            this.e = llIlIllllIlllI;
            return;
        }
        if (this.d.height > ((cK968.K[11] + 249) ^ 885) - 790947259) {
            i = this.d.height - (cK968.K[4] ^ 903688188);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i = this.d.height;
        }
        int llIlIlllllIIII = i;
        this.e = new Rectangle(((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648940, this.d.width, llIlIlllllIIII);
        updateSoftButtonBounds();
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // org.microemu.device.DeviceDisplay
    public Image createImage(Image llIllIIllllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!llIllIIllllIlI.isMutable()) {
            return llIllIIllllIlI;
        }
        J2SEImmutableImage j2SEImmutableImage = new J2SEImmutableImage((J2SEMutableImage) llIllIIllllIlI);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return j2SEImmutableImage;
    }

    @Override // org.microemu.device.impl.DeviceDisplayImpl
    public Button createButton(int llIlIllIIIllll, String llIlIllIIIlllI, org.microemu.device.impl.Shape llIlIllIIIllIl, int llIlIllIIIllII, String llIlIllIIIlIll, String llIlIllIIIlIlI, Hashtable llIlIllIIIlIIl, boolean llIlIllIIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new J2SEButton(llIlIllIIIllll, llIlIllIIIlllI, llIlIllIIIllIl, llIlIllIIIllII, llIlIllIIIlIll, llIlIllIIIlIlI, llIlIllIIIlIIl, llIlIllIIIlIII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 32289;
        sArr[1] = -7062;
        sArr[2] = -12823;
        sArr[3] = -22436;
        sArr[4] = 3183;
        sArr[5] = 14403;
        sArr[6] = 9794;
        sArr[7] = 6781;
        sArr[8] = 30315;
        sArr[9] = 22742;
        sArr[10] = 5054;
        sArr[11] = 14997;
        sArr[12] = -14315;
        sArr[13] = -11793;
        sArr[14] = -5821;
        sArr[15] = -26817;
        sArr[16] = -10710;
        sArr[17] = 23726;
        sArr[18] = -14804;
        sArr[19] = 20577;
        sArr[20] = 31866;
        sArr[21] = -10196;
        sArr[22] = 1509;
        sArr[23] = 2600;
        sArr[24] = 24172;
        sArr[25] = -28384;
        sArr[26] = -11327;
        sArr[27] = 29336;
        sArr[28] = 26656;
        sArr[29] = 29151;
        sArr[30] = 20744;
        sArr[31] = 30502;
        sArr[32] = 32283;
        sArr[33] = 27811;
        sArr[34] = 17953;
        sArr[35] = -8161;
        sArr[36] = 9242;
        sArr[37] = 26708;
        sArr[38] = 24053;
        sArr[39] = 10829;
        sArr[40] = 5716;
        sArr[41] = -1795;
        sArr[42] = 11193;
        sArr[43] = 12926;
        sArr[44] = -10327;
        sArr[45] = -1598;
        sArr[46] = 2441;
        sArr[47] = 3993;
        sArr[48] = -18786;
        sArr[49] = -31663;
        sArr[50] = -18992;
        sArr[51] = -28459;
        sArr[52] = -21392;
        sArr[53] = 16468;
        sArr[54] = 30155;
        sArr[55] = 2702;
        sArr[56] = 15972;
        sArr[57] = 2261;
        sArr[58] = -15289;
        sArr[59] = 29326;
        sArr[60] = 32698;
        sArr[61] = 25009;
        sArr[62] = -15976;
        sArr[63] = 24468;
        sArr[64] = -337;
        sArr[65] = 21569;
        sArr[66] = 5598;
        sArr[67] = 4291;
        sArr[68] = 19575;
        sArr[69] = 28755;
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
