package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.ResizeDeviceDisplayDialog;
import org.microemu.app.ui.swing.SwingDialogWindow;
import org.microemu.app.ui.swing.SwingDisplayComponent;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.Rectangle;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/ai.class */
public final class ai implements ActionListener {
    public /* synthetic */ Main a;
    private static short[] fD = new short[17];

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Type inference failed for: r3v9, types: [boolean, int] */
    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (Main.z(this.a) == null) {
            Main.a(this.a, new ResizeDeviceDisplayDialog());
        }
        DeviceDisplayImpl deviceDisplayImpl = (DeviceDisplayImpl) DeviceFactory.getDevice().getDeviceDisplay();
        Main.z(this.a).setDeviceDisplaySize(deviceDisplayImpl.getFullWidth(), deviceDisplayImpl.getFullHeight());
        if (SwingDialogWindow.show(this.a, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688183, ((cK968.K[4] + 520) ^ 94) - 903645165), Main.z(this.a), cK968.K[14] - 586648939)) {
            deviceDisplayImpl.setDisplayRectangle(new Rectangle(cK968.K[5] - 1168746791, cK968.K[4] - 903688166, Main.z(this.a).getDeviceDisplayWidth(), Main.z(this.a).getDeviceDisplayHeight()));
            ((SwingDisplayComponent) Main.a(this.a).getDisplayComponent()).init();
            MIDletAccess llllIlIllIllIll = MIDletBridge.getMIDletAccess();
            if (llllIlIllIllIll == null) {
                return;
            }
            DisplayAccess displayAccess = llllIlIllIllIll.getDisplayAccess();
            if (displayAccess != null) {
                displayAccess.sizeChanged();
                deviceDisplayImpl.repaint(cK968.K[7] ^ 249687421, ((cK968.K[12] ^ 401) + 864) ^ 1055414159, deviceDisplayImpl.getFullWidth(), deviceDisplayImpl.getFullHeight());
            }
            this.a.pack();
        }
    }

    public ai(Main llllIlIlllIIIlI) {
        this.a = llllIlIlllIIIlI;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -6612;
        sArr[1] = 15459;
        sArr[2] = -4620;
        sArr[3] = 8263;
        sArr[4] = 23649;
        sArr[5] = -14245;
        sArr[6] = 15932;
        sArr[7] = 8855;
        sArr[8] = -2443;
        sArr[9] = -14114;
        sArr[10] = 21464;
        sArr[11] = 17055;
        sArr[12] = -24533;
        sArr[13] = 25130;
        sArr[14] = -18049;
        sArr[15] = 32639;
        sArr[16] = 15932;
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
