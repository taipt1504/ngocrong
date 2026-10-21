package org.microemu.app.ui.swing;

import emu.cK968;
import emu.class_aG;
import emu.class_aH;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.image.ImageObserver;
import java.io.IOException;
import javax.swing.JPanel;
import javax.swing.UIManager;
import org.microemu.DisplayComponent;
import org.microemu.MIDletBridge;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.Polygon;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.Shape;
import org.microemu.device.j2se.J2SEButton;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEImmutableImage;
import org.microemu.device.j2se.J2SEInputMethod;
import org.microemu.device.j2se.J2SEMutableImage;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/SwingDeviceComponent.class */
public class SwingDeviceComponent extends JPanel implements KeyListener {
    public /* synthetic */ J2SEButton b;
    public /* synthetic */ int j;
    public /* synthetic */ Graphics g;
    public /* synthetic */ J2SEButton a;
    public /* synthetic */ int i;
    public /* synthetic */ J2SEButton c;
    public /* synthetic */ Image f;
    private static short[] fD = new short[4];
    public /* synthetic */ SwingDisplayComponent d = new SwingDisplayComponent(this);
    public /* synthetic */ boolean e = ((cK968.K[11] + 249) ^ 885) - 790947335;
    public /* synthetic */ boolean h = cK968.K[4] ^ 903688166;
    public /* synthetic */ MouseAdapter k = new class_aG(this);
    public /* synthetic */ MouseMotionListener l = new class_aH(this);

    public MouseMotionListener getDefaultMouseMotionListener() {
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

    public static int b(SwingDeviceComponent lllllIlIIIIlIlI, int lllllIlIIIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllllIlIIIIlIlI.j = lllllIlIIIIlIIl;
        return lllllIlIIIIlIIl;
    }

    public void a(Rectangle lllllIllllIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            repaint(lllllIllllIIIll.x, lllllIllllIIIll.y, lllllIllllIIIll.width, lllllIllllIIIll.height);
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
        this.d.init();
        remove(this.d);
        Rectangle lllllIllllIlIIl = ((J2SEDeviceDisplay) DeviceFactory.getDevice().getDeviceDisplay()).getDisplayRectangle();
        add(this.d, new XYConstraints(lllllIllllIlIIl.x, lllllIllllIlIIl.y, ((cK968.K[11] + 249) ^ 885) - 790947336, cK968.K[4] ^ (-903688167)));
        revalidate();
    }

    public static int d(SwingDeviceComponent lllllIIlllllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllllIIlllllIII.j;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void paintComponent(Graphics lllllIlIlllIlll) {
        Shape lllllIlIllllIll;
        Shape shape;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.g == null || this.f.getWidth((ImageObserver) null) != getSize().width || this.f.getHeight((ImageObserver) null) != getSize().height) {
            this.f = new J2SEMutableImage(getSize().width, getSize().height).getImage();
            this.g = this.f.getGraphics();
        }
        Dimension size = getSize();
        this.g.setColor(UIManager.getColor(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903645412)));
        try {
            this.g.fillRect(cK968.K[14] - 586648940, cK968.K[5] - 1168746791, size.width, size.height);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (NullPointerException e) {
        }
        Device lllllIlIlllIlIl = DeviceFactory.getDevice();
        if (lllllIlIlllIlIl == null) {
            lllllIlIlllIlll.drawRect(cK968.K[4] - 903688166, cK968.K[7] ^ 249687421, getWidth() - (((cK968.K[12] ^ 401) + 864) ^ 1055414158), getHeight() - (((cK968.K[6] + 244) ^ 242) - 368121913));
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (((DeviceDisplayImpl) lllllIlIlllIlIl.getDeviceDisplay()).isResizable()) {
            return;
        }
        this.g.drawImage(((J2SEImmutableImage) lllllIlIlllIlIl.getNormalImage()).getImage(), ((cK968.K[6] + 388) ^ 247) - 368122287, (-1518186691) + cK968.K[9], this);
        if (this.a != null) {
            Shape shape2 = this.a.getShape();
            if (shape2 != null) {
                a(this.g, ((J2SEImmutableImage) lllllIlIlllIlIl.getNormalImage()).getImage(), shape2);
            }
            this.a = null;
        }
        if (this.b != null && (shape = this.b.getShape()) != null) {
            a(this.g, ((J2SEImmutableImage) lllllIlIlllIlIl.getOverImage()).getImage(), shape);
        }
        if (this.c != null && (lllllIlIllllIll = this.c.getShape()) != null) {
            a(this.g, ((J2SEImmutableImage) lllllIlIlllIlIl.getPressedImage()).getImage(), lllllIlIllllIll);
        }
        lllllIlIlllIlll.drawImage(this.f, cK968.K[3] ^ 954838593, cK968.K[13] - 570463775, (ImageObserver) null);
    }

    public static boolean a(SwingDeviceComponent lllllIlIIIlIllI, boolean lllllIlIIIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllllIlIIIlIllI.e = lllllIlIIIlIlIl;
        return lllllIlIIIlIlIl;
    }

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    public static boolean a(SwingDeviceComponent swingDeviceComponent) {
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

    public DisplayComponent getDisplayComponent() {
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

    public void keyPressed(KeyEvent keyEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (MIDletBridge.getCurrentMIDlet() != null) {
            J2SEInputMethod j2SEInputMethod = (J2SEInputMethod) DeviceFactory.getDevice().getInputMethod();
            if (keyEvent.getKeyCode() == ((cK968.K[11] + 249) ^ 885) - 790947249 && (keyEvent.getModifiers() & (cK968.K[4] ^ 903688164)) != 0) {
                Transferable contents = Toolkit.getDefaultToolkit().getSystemClipboard().getContents((Object) null);
                if (contents != null) {
                    try {
                        Object transferData = contents.getTransferData(DataFlavor.stringFlavor);
                        if (transferData instanceof String) {
                            j2SEInputMethod.clipboardPaste((String) transferData);
                            return;
                        }
                        return;
                    } catch (UnsupportedFlavorException e) {
                        Logger.error((Throwable) e);
                        return;
                    } catch (IOException e2) {
                        Logger.error((Throwable) e2);
                    }
                }
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
                return;
            }
            switch (keyEvent.getKeyCode()) {
                case 0:
                    if (keyEvent.getKeyChar() == 0) {
                        return;
                    }
                    break;
                case 16:
                case 17:
                case 18:
                    return;
            }
            int keyChar = ((cK968.K[4] + 520) ^ 94) - 903688624;
            if (keyEvent.getKeyChar() >= cK968.K[14] - 586648908 && keyEvent.getKeyChar() != cK968.K[5] - 1168681256) {
                keyChar = keyEvent.getKeyChar();
            }
            try {
                J2SEButton button = j2SEInputMethod.getButton(keyEvent);
                if (button != null) {
                    this.c = button;
                    if (keyEvent.getKeyCode() >= cK968.K[4] - 903688070 && keyEvent.getKeyCode() <= (cK968.K[7] ^ 249687316)) {
                        keyChar = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
                    }
                    if (keyEvent.getKeyCode() >= ((cK968.K[6] + 244) ^ 242) - 368121802 && keyEvent.getKeyCode() <= ((cK968.K[6] + 388) ^ 247) - 368122164) {
                        keyChar = (-1518186691) + cK968.K[9];
                    }
                    Shape shape = button.getShape();
                    if (shape != null) {
                        a(shape.getBounds());
                    }
                }
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                try {
                    j2SEInputMethod.buttonPressed(button, keyChar == true ? (char) 1 : (char) 0);
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
            } catch (Throwable th2) {
                throw new RuntimeException(th2);
            }
        }
    }

    public static int c(SwingDeviceComponent lllllIIlllllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllllIIlllllIll.i;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static boolean b(SwingDeviceComponent lllllIIlllllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllllIIlllllllI.e;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    public SwingDeviceComponent() {
        setLayout(new XYLayout());
        addMouseListener(this.k);
        addMouseMotionListener(this.l);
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
        if (device == null) {
            return new Dimension(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166);
        }
        DeviceDisplayImpl lllllIlIIlIllIl = (DeviceDisplayImpl) DeviceFactory.getDevice().getDeviceDisplay();
        if (lllllIlIIlIllIl.isResizable()) {
            return new Dimension(lllllIlIIlIllIl.getFullWidth(), lllllIlIIlIllIl.getFullHeight());
        }
        javax.microedition.lcdui.Image lllllIlIIlIllll = device.getNormalImage();
        return new Dimension(lllllIlIIlIllll.getWidth(), lllllIlIIlIllll.getHeight());
    }

    public static void a(SwingDeviceComponent lllllIlIIIIIlII, Rectangle lllllIlIIIIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            lllllIlIIIIIlII.a(lllllIlIIIIIIll);
        }
    }

    public MouseListener getDefaultMouseListener() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.k;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void a(Graphics lllllIlIlIllIII, Image lllllIlIlIlIllI, Shape lllllIlIlIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        java.awt.Shape lllllIlIlIlIlII = lllllIlIlIllIII.getClip();
        if (lllllIlIlIlIlIl instanceof Polygon) {
            lllllIlIlIllIII.setClip(new java.awt.Polygon(((Polygon) lllllIlIlIlIlIl).xpoints, ((Polygon) lllllIlIlIlIlIl).ypoints, ((Polygon) lllllIlIlIlIlIl).npoints));
        }
        Rectangle lllllIlIlIlIIll = lllllIlIlIlIlIl.getBounds();
        lllllIlIlIllIII.drawImage(lllllIlIlIlIllI, lllllIlIlIlIIll.x, lllllIlIlIlIIll.y, lllllIlIlIlIIll.x + lllllIlIlIlIIll.width, lllllIlIlIlIIll.y + lllllIlIlIlIIll.height, lllllIlIlIlIIll.x, lllllIlIlIlIIll.y, lllllIlIlIlIIll.x + lllllIlIlIlIIll.width, lllllIlIlIlIIll.y + lllllIlIlIlIIll.height, (ImageObserver) null);
        lllllIlIlIllIII.setClip(lllllIlIlIlIlII);
    }

    public void keyReleased(KeyEvent keyEvent) {
        Shape shape;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (MIDletBridge.getCurrentMIDlet() != null) {
            switch (keyEvent.getKeyCode()) {
                case 0:
                    if (keyEvent.getKeyChar() == 0) {
                        return;
                    }
                    break;
                case 16:
                case 17:
                case 18:
                    return;
            }
            J2SEInputMethod j2SEInputMethod = (J2SEInputMethod) DeviceFactory.getDevice().getInputMethod();
            int keyChar = ((cK968.K[11] + 249) ^ 885) - 790947335;
            if (keyEvent.getKeyChar() >= (cK968.K[4] ^ 903688134) && keyEvent.getKeyChar() != ((cK968.K[4] + 520) ^ 94) - 903623089) {
                keyChar = keyEvent.getKeyChar();
            }
            if (keyEvent.getKeyCode() >= cK968.K[14] - 586648844 && keyEvent.getKeyCode() <= cK968.K[5] - 1168746686) {
                keyChar = cK968.K[4] - 903688166;
            }
            if (keyEvent.getKeyCode() >= (cK968.K[7] ^ 249687309) && keyEvent.getKeyCode() <= (((cK968.K[12] ^ 401) + 864) ^ 1055414260)) {
                keyChar = ((cK968.K[6] + 244) ^ 242) - 368121914;
            }
            try {
                j2SEInputMethod.buttonReleased(j2SEInputMethod.getButton(keyEvent), keyChar == true ? (char) 1 : (char) 0);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
                this.a = this.c;
                this.c = null;
                if (this.a == null || (shape = this.a.getShape()) == null) {
                    return;
                }
                a(shape.getBounds());
            } catch (Throwable th) {
                throw new RuntimeException(th);
            }
        }
    }

    public void switchShowMouseCoordinates() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.d != null) {
            this.d.switchShowMouseCoordinates();
        }
    }

    public static int a(SwingDeviceComponent lllllIlIIIlIIII, int lllllIlIIIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllllIlIIIlIIII.i = lllllIlIIIIllll;
        return lllllIlIIIIllll;
    }

    public void keyTyped(KeyEvent lllllIlllIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (MIDletBridge.getCurrentMIDlet() != null) {
            try {
                J2SEInputMethod j2SEInputMethod = (J2SEInputMethod) DeviceFactory.getDevice().getInputMethod();
                J2SEButton lllllIlllIllIII = j2SEInputMethod.getButton(lllllIlllIlIlIl);
                if (lllllIlllIllIII != null) {
                    j2SEInputMethod.buttonTyped(lllllIlllIllIII);
                }
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (Throwable lllllIlllIlIlll) {
                throw new RuntimeException(lllllIlllIlIlll);
            }
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 5669;
        sArr[1] = 11371;
        sArr[2] = -10788;
        sArr[3] = -8097;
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
