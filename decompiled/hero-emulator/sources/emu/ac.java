package emu;

import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.Iterator;
import java.util.Timer;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.EmulatorSlotPanel;
import org.microemu.app.ui.swing.SwingDisplayComponent;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.Rectangle;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/ac.class */
public final class ac extends ComponentAdapter {
    public /* synthetic */ int b = ((cK968.K[11] + 249) ^ 885) - 790947335;
    public /* synthetic */ Timer a;
    public final /* synthetic */ Main c;
    private static short[] fD = new short[11];

    static {
        mS_i0(fD);
    }

    public final void componentResized(ComponentEvent componentEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.c.multiScreenPanel != null) {
            this.c.multiScreenPanel.revalidate();
            this.c.multiScreenPanel.repaint();
            Iterator<EmulatorSlotPanel> it = this.c.multiScreenPanel.getAllSlots().iterator();
            while (it.hasNext()) {
                it.next().notifyDisplaySizeChanged();
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            return;
        }
        this.b += ((cK968.K[11] + 249) ^ 885) - 790947334;
        DeviceDisplayImpl lIlIlllIIlIIIll = (DeviceDisplayImpl) DeviceFactory.getDevice().getDeviceDisplay();
        if (lIlIlllIIlIIIll.isResizable()) {
            lIlIlllIIlIIIll.setDisplayRectangle(new Rectangle(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688624, Main.a(this.c).getWidth(), Main.a(this.c).getHeight()));
            ((SwingDisplayComponent) Main.a(this.c).getDisplayComponent()).init();
            MIDletAccess mIDletAccess = MIDletBridge.getMIDletAccess();
            if (mIDletAccess != null) {
                DisplayAccess lIlIlllIIlIIlll = mIDletAccess.getDisplayAccess();
                if (lIlIlllIIlIIlll != null) {
                    lIlIlllIIlIIlll.sizeChanged();
                    lIlIlllIIlIIIll.repaint(cK968.K[14] - 586648940, cK968.K[5] - 1168746791, lIlIlllIIlIIIll.getFullWidth(), lIlIlllIIlIIIll.getFullHeight());
                }
                Main.a(this.c).revalidate();
                Main.x(this.c).statusBarChanged(mS(cK968.K[4] - 903688166, cK968.K[7] ^ 249687415, ((cK968.K[12] ^ 401) + 864) ^ 1055457201) + lIlIlllIIlIIIll.getFullWidth() + mS(((cK968.K[6] + 244) ^ 242) - 368121904, ((cK968.K[6] + 388) ^ 247) - 368122286, (-1518143422) + cK968.K[9]) + lIlIlllIIlIIIll.getFullHeight());
                synchronized (Main.x(this.c)) {
                    if (this.a == null) {
                        this.a = new Timer();
                    }
                    this.a.schedule(new class_adD(this, this.b), 2000L);
                }
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
    }

    public ac(Main lIlIlllIIllIIIl) {
        this.c = lIlIlllIIllIIIl;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 22051;
        sArr[1] = -25496;
        sArr[2] = 7651;
        sArr[3] = -12194;
        sArr[4] = 31853;
        sArr[5] = -18355;
        sArr[6] = -18872;
        sArr[7] = 31355;
        sArr[8] = -2453;
        sArr[9] = -20262;
        sArr[10] = -5215;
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
