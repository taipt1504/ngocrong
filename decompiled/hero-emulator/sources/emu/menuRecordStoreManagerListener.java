package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.EmulatorSlotPanel;
import org.microemu.app.ui.swing.RecordStoreManagerDialog;
import org.microemu.device.impl.Rectangle;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/menuRecordStoreManagerListener.class */
public final class menuRecordStoreManagerListener implements ActionListener {
    public final /* synthetic */ Main instance;
    private static short[] fD = new short[48];

    public menuRecordStoreManagerListener(Main llIIlllIIIIllll) {
        this.instance = llIIlllIIIIllll;
    }

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void actionPerformed(ActionEvent actionEvent) {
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
        if (Main.c(this.instance) == null) {
            try {
                Main.a(this.instance, new RecordStoreManagerDialog(this.instance, this.instance.common));
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                Main.c(this.instance).addWindowListener(new cless_O(this));
                Main.c(this.instance).pack();
                Rectangle window = Config.getWindow(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688180, ((cK968.K[4] + 520) ^ 94) - 903645146), new Rectangle(cK968.K[14] - 586648940, cK968.K[5] - 1168746791, cK968.K[4] - 903687526, cK968.K[7] ^ 249687101));
                Main.c(this.instance).setBounds(window.x, window.y, window.width, window.height);
            } catch (Throwable th) {
                throw new RuntimeException(th);
            }
        }
        if (this.instance.multiScreenPanel != null && this.instance.multiScreenPanel.getActiveSlot() != null) {
            EmulatorSlotPanel activeSlot = this.instance.multiScreenPanel.getActiveSlot();
            String str = mS(((cK968.K[12] ^ 401) + 864) ^ 1055414173, ((cK968.K[6] + 244) ^ 242) - 368121887, ((cK968.K[6] + 388) ^ 247) - 368078228) + activeSlot.getSlotId();
            if (!activeSlot.getGameTitle().isEmpty()) {
                str = str + mS((-1518186646) + cK968.K[9], cK968.K[3] ^ 954838595, cK968.K[13] - 570419192) + activeSlot.getGameTitle() + mS(((cK968.K[2] + 714) ^ 165) - 1318589224, cK968.K[12] ^ 1055413695, cK968.K[9] - 1518142053);
            }
            Main.c(this.instance).setTitle(str);
            if (activeSlot.getSlotRms() != null) {
                activeSlot.getSlotRms().setRecordListener(new commonExtendedRecordListener(Main.c(this.instance)));
            }
        }
        RecordStoreManagerDialog recordStoreManagerDialogC = Main.c(this.instance);
        if (Main.c(this.instance).isVisible()) {
            z = ((cK968.K[0] + 194) ^ 441) - 1240755557;
        } else {
            i = ((cK968.K[9] ^ 808) + 936) ^ 1518188434;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                z = i;
                throw null;
            }
        }
        z = i;
        recordStoreManagerDialogC.setVisible(z);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -2515;
        sArr[1] = -9117;
        sArr[2] = -524;
        sArr[3] = -6073;
        sArr[4] = 13410;
        sArr[5] = -28582;
        sArr[6] = -16842;
        sArr[7] = 12952;
        sArr[8] = -24970;
        sArr[9] = -7969;
        sArr[10] = 19403;
        sArr[11] = -1377;
        sArr[12] = -20440;
        sArr[13] = -15831;
        sArr[14] = 10626;
        sArr[15] = -20606;
        sArr[16] = -12739;
        sArr[17] = -7085;
        sArr[18] = 3563;
        sArr[19] = -4067;
        sArr[20] = -7112;
        sArr[21] = -32688;
        sArr[22] = -29171;
        sArr[23] = 31310;
        sArr[24] = 16018;
        sArr[25] = 8510;
        sArr[26] = 15233;
        sArr[27] = 8790;
        sArr[28] = -4130;
        sArr[29] = 20991;
        sArr[30] = 6458;
        sArr[31] = -18601;
        sArr[32] = -18853;
        sArr[33] = 19665;
        sArr[34] = 5626;
        sArr[35] = 24589;
        sArr[36] = 21544;
        sArr[37] = -6048;
        sArr[38] = -25089;
        sArr[39] = -19872;
        sArr[40] = -16734;
        sArr[41] = -26290;
        sArr[42] = 5009;
        sArr[43] = -13722;
        sArr[44] = -16;
        sArr[45] = -15936;
        sArr[46] = 4389;
        sArr[47] = 5898;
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
