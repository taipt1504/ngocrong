package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.JFileChooser;
import org.microemu.app.Common;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.ExtensionFileFilter;
import org.microemu.app.util.IOUtils;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/menuOpenMIDletFileListener.class */
public final class menuOpenMIDletFileListener implements ActionListener {
    public /* synthetic */ Main a;
    private static short[] fD = new short[55];

    static {
        mS_i0(fD);
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (Main.b(this.a) == null) {
            ExtensionFileFilter lIlIIlllllIIlll = new ExtensionFileFilter(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688170, ((cK968.K[4] + 520) ^ 94) - 903645516));
            lIlIIlllllIIlll.addExtension(mS(cK968.K[14] - 586648928, cK968.K[5] - 1168746788, cK968.K[4] - 903644785));
            lIlIIlllllIIlll.addExtension(mS(cK968.K[7] ^ 249687410, ((cK968.K[12] ^ 401) + 864) ^ 1055414156, ((cK968.K[6] + 244) ^ 242) - 368078166));
            Main.a(this.a, new JFileChooser());
            Main.b(this.a).setFileFilter(lIlIIlllllIIlll);
            Main.b(this.a).setDialogTitle(mS(((cK968.K[6] + 388) ^ 247) - 368122269, (-1518186672) + cK968.K[9], cK968.K[3] ^ 954794690));
            Main.b(this.a).setCurrentDirectory(new File(Config.getRecentDirectory(mS(cK968.K[13] - 570463738, ((cK968.K[2] + 714) ^ 165) - 1318589253, cK968.K[12] ^ 1055456145))));
        }
        if (Main.b(this.a).showOpenDialog(this.a) == 0) {
            Config.setRecentDirectory(mS(cK968.K[9] - 1518186654, ((cK968.K[9] ^ 808) + 936) ^ 1518188417, ((cK968.K[0] + 194) ^ 441) - 1240710966), Main.b(this.a).getCurrentDirectory().getAbsolutePath());
            if (this.a.multiScreenPanel != null) {
                this.a.multiScreenPanel.loadGameToActive(Main.b(this.a).getSelectedFile());
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                Common.openMIDletUrlAsync(IOUtils.getCanonicalFileURL(Main.b(this.a).getSelectedFile()));
            }
            if (Main.c(this.a) != null) {
                Main.c(this.a).refresh();
            }
        }
    }

    public menuOpenMIDletFileListener(Main lIlIIlllllIllII) {
        this.a = lIlIIlllllIllII;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -25055;
        sArr[1] = 3177;
        sArr[2] = 30184;
        sArr[3] = 24670;
        sArr[4] = 7279;
        sArr[5] = 24654;
        sArr[6] = 22085;
        sArr[7] = 12924;
        sArr[8] = 15978;
        sArr[9] = -24357;
        sArr[10] = -1089;
        sArr[11] = -25964;
        sArr[12] = 4069;
        sArr[13] = 21004;
        sArr[14] = -9921;
        sArr[15] = -8403;
        sArr[16] = -14776;
        sArr[17] = -9126;
        sArr[18] = 9711;
        sArr[19] = -26591;
        sArr[20] = 5172;
        sArr[21] = 18516;
        sArr[22] = 24076;
        sArr[23] = 29250;
        sArr[24] = 13974;
        sArr[25] = -9911;
        sArr[26] = -17534;
        sArr[27] = 12889;
        sArr[28] = -24611;
        sArr[29] = 14854;
        sArr[30] = -5830;
        sArr[31] = 22347;
        sArr[32] = 7776;
        sArr[33] = -11066;
        sArr[34] = -20997;
        sArr[35] = -6124;
        sArr[36] = -13275;
        sArr[37] = -12229;
        sArr[38] = -548;
        sArr[39] = -26059;
        sArr[40] = -8581;
        sArr[41] = 12580;
        sArr[42] = -3104;
        sArr[43] = -11612;
        sArr[44] = -16335;
        sArr[45] = -7734;
        sArr[46] = 28960;
        sArr[47] = -12517;
        sArr[48] = 26182;
        sArr[49] = 27800;
        sArr[50] = 20021;
        sArr[51] = -24484;
        sArr[52] = 19799;
        sArr[53] = 20682;
        sArr[54] = -25271;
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
