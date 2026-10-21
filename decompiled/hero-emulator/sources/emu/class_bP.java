package emu;

import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.List;
import javax.microedition.lcdui.TextBox;
import org.microemu.device.impl.ui.CommandImplUI;
import org.microemu.device.j2se.J2SEDevice;
import org.microemu.device.j2se.ui.J2SEAlertUI;
import org.microemu.device.j2se.ui.J2SECanvasUI;
import org.microemu.device.j2se.ui.J2SEFormUI;
import org.microemu.device.j2se.ui.J2SEListUI;
import org.microemu.device.j2se.ui.J2SETextBoxUI;
import org.microemu.device.ui.AlertUI;
import org.microemu.device.ui.CanvasUI;
import org.microemu.device.ui.CommandUI;
import org.microemu.device.ui.EventDispatcher;
import org.microemu.device.ui.FormUI;
import org.microemu.device.ui.ListUI;
import org.microemu.device.ui.TextBoxUI;
import org.microemu.device.ui.UIFactory;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bP.class */
public final class class_bP implements UIFactory {
    private static short[] fD = new short[12];

    static {
        mS_i0(fD);
    }

    @Override // org.microemu.device.ui.UIFactory
    public final CanvasUI createCanvasUI(Canvas llIllIllIIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new J2SECanvasUI(llIllIllIIlIIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.ui.UIFactory
    public final AlertUI createAlertUI(Alert llIllIllIIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new J2SEAlertUI(llIllIllIIlIlIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public class_bP(J2SEDevice llIllIllIlIIIIl) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    @Override // org.microemu.device.ui.UIFactory
    public final EventDispatcher createEventDispatcher(Display display) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        EventDispatcher llIllIllIIllIll = new EventDispatcher();
        Thread thread = new Thread(llIllIllIIllIll, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688170, ((cK968.K[4] + 520) ^ 94) - 903645516));
        thread.setDaemon(cK968.K[14] - 586648939);
        thread.start();
        return llIllIllIIllIll;
    }

    @Override // org.microemu.device.ui.UIFactory
    public final TextBoxUI createTextBoxUI(TextBox llIllIllIIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new J2SETextBoxUI(llIllIllIIIIIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.ui.UIFactory
    public final ListUI createListUI(List llIllIllIIIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new J2SEListUI(llIllIllIIIIlIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.ui.UIFactory
    public final CommandUI createCommandUI(Command llIllIllIIIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new CommandImplUI(llIllIllIIIllIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.ui.UIFactory
    public final FormUI createFormUI(Form llIllIllIIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new J2SEFormUI(llIllIllIIIlIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -8672;
        sArr[1] = -2966;
        sArr[2] = 32233;
        sArr[3] = 28766;
        sArr[4] = -27537;
        sArr[5] = -22448;
        sArr[6] = -2493;
        sArr[7] = 17020;
        sArr[8] = -6550;
        sArr[9] = -5925;
        sArr[10] = -9281;
        sArr[11] = 8852;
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
