package org.microemu.app.ui.swing;

import emu.cK968;
import emu.class_aL;
import emu.class_aM;
import emu.mouseWheelListener;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelListener;
import java.awt.image.ImageObserver;
import java.util.Enumeration;
import javax.swing.JComponent;
import org.microemu.DisplayAccess;
import org.microemu.DisplayComponent;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.Device;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.DeviceFactory;
import org.microemu.device.MutableImage;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.j2se.J2SEButton;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEMutableImage;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/SwingDisplayComponent.class */
public class SwingDisplayComponent extends JComponent implements DisplayComponent {
    public /* synthetic */ DisplayAccess slotDisplayAccess;
    public /* synthetic */ Graphics d;
    public /* synthetic */ SwingDeviceComponent b;
    public /* synthetic */ Device slotDevice;
    public /* synthetic */ SoftButton e;
    public /* synthetic */ boolean a;
    public /* synthetic */ MouseWheelListener j;
    public /* synthetic */ MouseMotionListener i;
    public /* synthetic */ MouseAdapter h;
    public /* synthetic */ J2SEMutableImage c;
    public /* synthetic */ DisplayRepaintListener f;
    public /* synthetic */ Point g;

    public static SwingDeviceComponent a(SwingDisplayComponent lIIIllllIIlIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIIllllIIlIIII.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void paintComponent(Graphics lIIlIIIIIIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIlIIIIIIIlIII = getWidth();
        int height = getHeight();
        if (lIIlIIIIIIIlIII <= 0 || height <= 0) {
            return;
        }
        lIIlIIIIIIIlIIl.setColor(new Color(((cK968.K[11] + 249) ^ 885) - 790947317, cK968.K[4] ^ 903688178, ((cK968.K[4] + 520) ^ 94) - 903688598));
        lIIlIIIIIIIlIIl.fillRect(cK968.K[14] - 586648940, cK968.K[5] - 1168746791, lIIlIIIIIIIlIII, height);
        if (this.c != null) {
            synchronized (this.c) {
                int lIIlIIIIIIIllII = this.c.getWidth();
                int lIIlIIIIIIIIIII = this.c.getHeight();
                if (lIIlIIIIIIIllII > 0 && lIIlIIIIIIIIIII > 0) {
                    Rectangle lIIlIIIIIIIlllI = getDrawBounds(lIIlIIIIIIIlIII, height, lIIlIIIIIIIllII, lIIlIIIIIIIIIII);
                    Graphics2D graphics2D = (Graphics2D) lIIlIIIIIIIlIIl;
                    graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
                    graphics2D.drawImage(this.c.getImage(), lIIlIIIIIIIlllI.x, lIIlIIIIIIIlllI.y, lIIlIIIIIIIlllI.width, lIIlIIIIIIIlllI.height, (ImageObserver) null);
                }
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public DisplayAccess getSlotDisplayAccess() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.slotDisplayAccess;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Point d(SwingDisplayComponent lIIIlllIllIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIIlllIllIlllI.g;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static SoftButton a(SwingDisplayComponent lIIIllllIIIIllI, SoftButton lIIIllllIIIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lIIIllllIIIIllI.e = lIIIllllIIIIlIl;
        return lIIIllllIIIIlIl;
    }

    public MouseMotionListener getMouseMotionListener() {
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

    public Dimension getPreferredSize() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Device device = DeviceFactory.getDevice();
        if (device != null) {
            return new Dimension(device.getDeviceDisplay().getFullWidth(), device.getDeviceDisplay().getFullHeight());
        }
        Dimension dimension = new Dimension(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return dimension;
    }

    public SwingDisplayComponent() {
        this((SwingDeviceComponent) null);
    }

    public MouseAdapter getMouseListener() {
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

    public MutableImage getScaledDisplayImage(int lIIIllllIIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.c.scale(lIIIllllIIlllIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setSlotDevice(Device lIIlIIIIllllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.slotDevice = lIIlIIIIllllIlI;
        }
    }

    @Override // org.microemu.DisplayComponent
    public void removeDisplayRepaintListener(DisplayRepaintListener lIIlIIIIllIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.f == lIIlIIIIllIIlII) {
            this.f = null;
        }
    }

    public static J2SEButton a(SwingDisplayComponent swingDisplayComponent, ButtonName lIIIlllIllllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Enumeration enumerationElements = DeviceFactory.getDevice().getButtons().elements();
        while (enumerationElements.hasMoreElements()) {
            J2SEButton lIIIlllIlllIlll = (J2SEButton) enumerationElements.nextElement();
            if (lIIIlllIlllIlll.getFunctionalName() == lIIIlllIllllIlI) {
                return lIIIlllIlllIlll;
            }
        }
        return null;
    }

    public static Rectangle getDrawBounds(int lIIlIIIIlIIlllI, int lIIlIIIIlIIllIl, int lIIlIIIIlIIllII, int lIIlIIIIlIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIlIIIIlIIlllI <= 0 || lIIlIIIIlIIllIl <= 0 || lIIlIIIIlIIllII <= 0 || lIIlIIIIlIIlIll <= 0) {
            return new Rectangle(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166, Math.max(((cK968.K[4] + 520) ^ 94) - 903688623, lIIlIIIIlIIlllI), Math.max(cK968.K[14] - 586648939, lIIlIIIIlIIllIl));
        }
        double dMin = Math.min(((double) lIIlIIIIlIIlllI) / ((double) lIIlIIIIlIIllII), ((double) lIIlIIIIlIIllIl) / ((double) lIIlIIIIlIIlIll));
        int lIIlIIIIlIIlIIl = (int) Math.round(((double) lIIlIIIIlIIllII) * dMin);
        int lIIlIIIIlIIlIII = (int) Math.round(((double) lIIlIIIIlIIlIll) * dMin);
        if (lIIlIIIIlIIlIIl <= 0) {
            lIIlIIIIlIIlIIl = cK968.K[5] - 1168746790;
        }
        if (lIIlIIIIlIIlIII <= 0) {
            lIIlIIIIlIIlIII = cK968.K[4] - 903688165;
        }
        return new Rectangle((lIIlIIIIlIIlllI - lIIlIIIIlIIlIIl) / (cK968.K[7] ^ 249687423), (lIIlIIIIlIIllIl - lIIlIIIIlIIlIII) / (((cK968.K[12] ^ 401) + 864) ^ 1055414157), lIIlIIIIlIIlIIl, lIIlIIIIlIIlIII);
    }

    public static Point a(SwingDisplayComponent lIIIllllIIIllII, Point lIIIllllIIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lIIIllllIIIllII.g = lIIIllllIIIlIll;
        return lIIIllllIIIlIll;
    }

    public static Point a(DeviceDisplay lIIIllllIlIIlll, Point lIIIllllIlIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIIllllIlIIlll.isFullScreenMode()) {
            return lIIIllllIlIIlIl;
        }
        org.microemu.device.impl.Rectangle displayPaintable = ((J2SEDeviceDisplay) lIIIllllIlIIlll).getDisplayPaintable();
        return new Point(lIIIllllIlIIlIl.x - displayPaintable.x, lIIIllllIlIIlIl.y - displayPaintable.y);
    }

    public static SoftButton b(SwingDisplayComponent lIIIllllIIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIIllllIIIIIIl.e;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setSlotDisplayAccess(DisplayAccess lIIlIIIlIIIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.slotDisplayAccess = lIIlIIIlIIIIIll;
        }
    }

    @Override // org.microemu.DisplayComponent
    public MutableImage getDisplayImage() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void init() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            this.c = null;
            this.e = null;
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public Point translateToGameCoords(int lIIlIIIIIlIllll, int lIIlIIIIIlIlllI) {
        int width;
        int height;
        int iRound;
        int iRound2;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int width2 = getWidth();
        int lIIlIIIIIlIllII = getHeight();
        if (this.c != null) {
            width = this.c.getWidth();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            width = width2;
        }
        int lIIlIIIIIlIlIll = width;
        if (this.c != null) {
            height = this.c.getHeight();
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            height = lIIlIIIIIlIllII;
        }
        int lIIlIIIIIlIlIlI = height;
        if (width2 <= 0 || lIIlIIIIIlIllII <= 0 || lIIlIIIIIlIlIll <= 0 || lIIlIIIIIlIlIlI <= 0) {
            return new Point(lIIlIIIIIlIllll, lIIlIIIIIlIlllI);
        }
        Rectangle drawBounds = getDrawBounds(width2, lIIlIIIIIlIllII, lIIlIIIIIlIlIll, lIIlIIIIIlIlIlI);
        int lIIlIIIIIlIlIII = lIIlIIIIIlIllll - drawBounds.x;
        int i4 = lIIlIIIIIlIlllI - drawBounds.y;
        if (drawBounds.width <= 0 || lIIlIIIIIlIlIll <= 0) {
            iRound = lIIlIIIIIlIlIII;
        } else {
            iRound = (int) Math.round((((double) lIIlIIIIIlIlIII) * ((double) lIIlIIIIIlIlIll)) / ((double) drawBounds.width));
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int lIIlIIIIIlIIllI = iRound;
        if (drawBounds.height <= 0 || lIIlIIIIIlIlIlI <= 0) {
            iRound2 = i4;
        } else {
            iRound2 = (int) Math.round((((double) i4) * ((double) lIIlIIIIIlIlIlI)) / ((double) drawBounds.height));
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int lIIlIIIIIlIIlIl = iRound2;
        if (lIIlIIIIIlIIllI < 0) {
            lIIlIIIIIlIIllI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        if (lIIlIIIIIlIIllI >= lIIlIIIIIlIlIll) {
            lIIlIIIIIlIIllI = lIIlIIIIIlIlIll - (cK968.K[4] ^ 903688167);
        }
        if (lIIlIIIIIlIIlIl < 0) {
            lIIlIIIIIlIIlIl = ((cK968.K[4] + 520) ^ 94) - 903688624;
        }
        if (lIIlIIIIIlIIlIl >= lIIlIIIIIlIlIlI) {
            lIIlIIIIIlIIlIl = lIIlIIIIIlIlIlI - (cK968.K[14] - 586648939);
        }
        return new Point(lIIlIIIIIlIIllI, lIIlIIIIIlIIlIl);
    }

    public MouseWheelListener getMouseWheelListener() {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    public SwingDisplayComponent(SwingDeviceComponent lIIlIIIlIIIlIIl) {
        this.c = null;
        this.a = ((cK968.K[11] + 249) ^ 885) - 790947335;
        this.g = new Point();
        this.h = new class_aL(this);
        this.i = new class_aM(this);
        this.j = new mouseWheelListener(this);
        this.slotDisplayAccess = null;
        this.slotDevice = null;
        this.b = lIIlIIIlIIIlIIl;
        setFocusable(cK968.K[4] ^ 903688166);
        addMouseListener(this.h);
        addMouseMotionListener(this.i);
        addMouseWheelListener(this.j);
    }

    @Override // org.microemu.DisplayComponent
    public void repaintRequest(int lIIIlllllIIIIll, int lIIIlllllIIllIl, int lIIIlllllIIlIll, int lIIIlllllIIlIIl) {
        boolean lIIIlllllIlIlll;
        MIDletAccess lIIIlllllIllIII;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        DisplayAccess lIIIlllllIIIlll = this.slotDisplayAccess;
        if (lIIIlllllIIIlll == null && (lIIIlllllIllIII = MIDletBridge.getMIDletAccess()) != null) {
            lIIIlllllIIIlll = lIIIlllllIllIII.getDisplayAccess();
        }
        if (lIIIlllllIIIlll == null || lIIIlllllIIIlll.getCurrent() == null) {
            return;
        }
        Device lIIIlllllIlIIIl = this.slotDevice;
        if (lIIIlllllIlIIIl == null) {
            lIIIlllllIlIIIl = DeviceFactory.getDevice();
        }
        if (lIIIlllllIlIIIl != null) {
            J2SEDeviceDisplay lIIIlllllIlIIll = (J2SEDeviceDisplay) lIIIlllllIlIIIl.getDeviceDisplay();
            synchronized (this) {
                if (this.c == null) {
                    this.c = new J2SEMutableImage(lIIIlllllIlIIIl.getDeviceDisplay().getFullWidth(), lIIIlllllIlIIIl.getDeviceDisplay().getFullHeight());
                    this.d = this.c.getImage().getGraphics();
                }
                synchronized (this.c) {
                    Device lIIIlllllIlIlIl = DeviceFactory.getDevice();
                    try {
                        DeviceFactory.setThreadDevice(lIIIlllllIlIIIl);
                        lIIIlllllIlIIll.paintDisplayable(this.d, lIIIlllllIIIIll, lIIIlllllIIllIl, lIIIlllllIIlIll, lIIIlllllIIlIIl);
                        int i2 = ((cK968.K[11] + 249) ^ 885) - 790947335;
                        if (this.slotDisplayAccess != null) {
                            lIIIlllllIlIlll = this.slotDisplayAccess.isFullScreenMode();
                            int i3 = cK968.K[1];
                            if (((i3 * (i3 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            lIIIlllllIlIlll = lIIIlllllIlIIll.isFullScreenMode();
                        }
                        if (!lIIIlllllIlIlll) {
                            lIIIlllllIlIIll.paintControls(this.d);
                        }
                        DeviceFactory.setThreadDevice(lIIIlllllIlIlIl);
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (Throwable th) {
                        DeviceFactory.setThreadDevice(lIIIlllllIlIlIl);
                        throw th;
                    }
                }
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
                J2SEMutableImage lIIIlllllIlIlII = this.c;
                if (this.f != null) {
                    this.f.repaintInvoked(lIIIlllllIlIlII);
                }
            }
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
            repaint();
        }
    }

    @Override // org.microemu.DisplayComponent
    public void addDisplayRepaintListener(DisplayRepaintListener lIIlIIIIllIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.f = lIIlIIIIllIlIlI;
        }
    }

    public Device getSlotDevice() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.slotDevice;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void switchShowMouseCoordinates() {
        boolean z;
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.a) {
            z = cK968.K[4] ^ 903688166;
        } else {
            i = ((cK968.K[11] + 249) ^ 885) - 790947334;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                z = i;
                throw null;
            }
        }
        z = i;
        this.a = z;
        repaint();
    }

    public static boolean c(SwingDisplayComponent lIIIlllIlllIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIIlllIlllIIIl.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
