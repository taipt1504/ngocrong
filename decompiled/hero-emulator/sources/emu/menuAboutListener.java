package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.SwingAboutDialog;
import org.microemu.app.ui.swing.SwingDialogWindow;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/menuAboutListener.class */
public final class menuAboutListener implements ActionListener {
    public /* synthetic */ Main a;
    private static short[] fD = new short[5];

    static {
        mS_i0(fD);
    }

    public menuAboutListener(Main llIllIlIlIlIlll) {
        this.a = llIllIlIlIlIlll;
    }

    /* JADX WARN: Type inference failed for: r3v10, types: [boolean, int] */
    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            SwingDialogWindow.show(this.a, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903645393), new SwingAboutDialog(), cK968.K[14] - 586648940);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable llIllIlIlIlIIlI) {
            throw new RuntimeException(llIllIlIlIlIIlI);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 9764;
        sArr[1] = -17301;
        sArr[2] = -10788;
        sArr[3] = 16479;
        sArr[4] = 19562;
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
