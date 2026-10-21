package emu;

import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import org.microemu.app.Common;
import org.microemu.app.ui.swing.SwingDeviceComponent;
import org.microemu.device.j2se.J2SEDeviceButtonsHelper;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aH.class */
public final class class_aH implements MouseMotionListener {
    public final /* synthetic */ SwingDeviceComponent a;
    private static short[] fD = new short[3];

    public final void mouseDragged(MouseEvent llIllIlIllIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            mouseMoved(llIllIlIllIllII);
        }
    }

    public final void mouseMoved(MouseEvent llIllIlIllIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (SwingDeviceComponent.a(this.a)) {
            StringBuffer stringBuffer = new StringBuffer();
            if (SwingDeviceComponent.b(this.a)) {
                int llIllIlIlIlllII = llIllIlIllIIIII.getX() - SwingDeviceComponent.c(this.a);
                stringBuffer.append(SwingDeviceComponent.c(this.a)).append(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903645469)).append(SwingDeviceComponent.d(this.a)).append(mS(cK968.K[14] - 586648939, cK968.K[5] - 1168746790, cK968.K[4] - 903644974)).append(llIllIlIlIlllII).append(mS(cK968.K[7] ^ 249687423, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368078685)).append(llIllIlIllIIIII.getY() - SwingDeviceComponent.d(this.a));
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                stringBuffer.append(llIllIlIllIIIII.getX()).append(mS(((cK968.K[6] + 388) ^ 247) - 368122287, (-1518186690) + cK968.K[9], cK968.K[3] ^ 954795730)).append(llIllIlIllIIIII.getY());
            }
            Common.setStatusBar(stringBuffer.toString());
        }
        if (SwingDeviceComponent.b(this.a) && this.a.c == null) {
            return;
        }
        this.a.a = this.a.b;
        this.a.b = J2SEDeviceButtonsHelper.getSkinButton(llIllIlIllIIIII);
        if (this.a.b != this.a.a) {
            if (this.a.a != null) {
                class_aI.b();
                this.a.c = null;
                SwingDeviceComponent.a(this.a, this.a.a.getShape().getBounds());
            }
            if (this.a.b != null) {
                SwingDeviceComponent.a(this.a, this.a.b.getShape().getBounds());
                return;
            }
            return;
        }
        if (this.a.b == null) {
            class_aI.b();
            this.a.c = null;
            if (this.a.a != null) {
                SwingDeviceComponent.a(this.a, this.a.a.getShape().getBounds());
            }
        }
    }

    public class_aH(SwingDeviceComponent llIllIlIlllIIlI) {
        this.a = llIllIlIlllIIlI;
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 11813;
        sArr[1] = -25506;
        sArr[2] = 28108;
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
