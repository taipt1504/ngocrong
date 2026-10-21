package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.capture.AnimatedGifEncoder;
import org.microemu.app.ui.swing.ExtensionFileFilter;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/am.class */
public final class am implements ActionListener {
    public final /* synthetic */ Main a;
    private static short[] fD = new short[88];

    static {
        mS_i0(fD);
    }

    public am(Main llIIIlIIIIIIII) {
        this.a = llIIIlIIIIIIII;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v29, types: [boolean, int] */
    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (Main.f(this.a) == null) {
            ExtensionFileFilter extensionFileFilter = new ExtensionFileFilter(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688175, ((cK968.K[4] + 520) ^ 94) - 903645573));
            extensionFileFilter.addExtension(mS(cK968.K[14] - 586648931, cK968.K[5] - 1168746788, cK968.K[4] - 903644896));
            Main.c(this.a, new JFileChooser());
            Main.f(this.a).setFileFilter(extensionFileFilter);
            Main.f(this.a).setDialogTitle(mS(cK968.K[7] ^ 249687409, ((cK968.K[12] ^ 401) + 864) ^ 1055414169, ((cK968.K[6] + 244) ^ 242) - 368077916));
            Main.f(this.a).setCurrentDirectory(new File(Config.getRecentDirectory(mS(((cK968.K[6] + 388) ^ 247) - 368122253, (-1518186669) + cK968.K[9], cK968.K[3] ^ 954794061))));
        }
        if (Main.f(this.a).showSaveDialog(this.a) == 0) {
            Config.setRecentDirectory(mS(cK968.K[13] - 570463741, ((cK968.K[2] + 714) ^ 165) - 1318589249, cK968.K[12] ^ 1055456178), Main.f(this.a).getCurrentDirectory().getAbsolutePath());
            String name = Main.f(this.a).getSelectedFile().getName();
            String llIIIIlllllIIl = name;
            if (!name.toLowerCase().endsWith(mS(cK968.K[9] - 1518186635, ((cK968.K[9] ^ 808) + 936) ^ 1518188439, ((cK968.K[0] + 194) ^ 441) - 1240714369)) && llIIIIlllllIIl.indexOf((-570463729) + cK968.K[13]) == (cK968.K[6] ^ (-368121813))) {
                llIIIIlllllIIl = llIIIIlllllIIl + mS(((cK968.K[15] ^ 262) + 4) ^ 503729679, ((cK968.K[7] ^ 553) + 602) ^ 249688490, ((cK968.K[15] ^ 799) + 720) ^ 503770654);
            }
            File file = new File(Main.f(this.a).getSelectedFile().getParentFile(), llIIIIlllllIIl);
            if (file.exists() && JOptionPane.showConfirmDialog(this.a, mS(((cK968.K[10] ^ 391) + 502) ^ 221372033, ((cK968.K[5] ^ 574) + 734) ^ 1168748005, cK968.K[7] ^ 249647103) + file + mS(((cK968.K[7] + 201) ^ 595) - 249686983, cK968.K[13] - 570463774, ((cK968.K[2] + 110) ^ 745) - 1318547366), mS(((cK968.K[7] ^ 748) + 697) ^ 249688581, cK968.K[3] ^ 954838600, ((cK968.K[2] + 230) ^ 977) - 1318546761), ((cK968.K[7] + 871) ^ 141) - 249688169, ((cK968.K[10] ^ 984) + 912) ^ 221372971) == (-1168746790) + cK968.K[5]) {
                return;
            }
            Main.a(this.a, new AnimatedGifEncoder());
            Main.g(this.a).start(file.getAbsolutePath());
            Main.h(this.a).setEnabled((boolean) (cK968.K[9] - 1518186691));
            Main.i(this.a).setEnabled(((cK968.K[5] ^ 598) + 452) ^ 1168747828);
            this.a.getActiveDisplayComponent().addDisplayRepaintListener(new an(this));
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -18909;
        sArr[1] = 17511;
        sArr[2] = 15842;
        sArr[3] = 18526;
        sArr[4] = 15469;
        sArr[5] = 16461;
        sArr[6] = -4536;
        sArr[7] = -7557;
        sArr[8] = 5737;
        sArr[9] = 4301;
        sArr[10] = 25517;
        sArr[11] = -9596;
        sArr[12] = 8177;
        sArr[13] = 6649;
        sArr[14] = 290;
        sArr[15] = -10430;
        sArr[16] = -20939;
        sArr[17] = 1211;
        sArr[18] = -20932;
        sArr[19] = -20367;
        sArr[20] = 9242;
        sArr[21] = -6086;
        sArr[22] = 1521;
        sArr[23] = 18983;
        sArr[24] = 20095;
        sArr[25] = -24272;
        sArr[26] = -31787;
        sArr[27] = -32089;
        sArr[28] = -12352;
        sArr[29] = -3607;
        sArr[30] = 10546;
        sArr[31] = -30928;
        sArr[32] = -2489;
        sArr[33] = 25769;
        sArr[34] = -18950;
        sArr[35] = 30733;
        sArr[36] = 31784;
        sArr[37] = 22624;
        sArr[38] = -27139;
        sArr[39] = 29278;
        sArr[40] = -16731;
        sArr[41] = 14669;
        sArr[42] = -23663;
        sArr[43] = 29286;
        sArr[44] = 20462;
        sArr[45] = 25071;
        sArr[46] = 18760;
        sArr[47] = 30536;
        sArr[48] = 28268;
        sArr[49] = 9410;
        sArr[50] = -29195;
        sArr[51] = -14082;
        sArr[52] = 17687;
        sArr[53] = -30481;
        sArr[54] = -2702;
        sArr[55] = -25811;
        sArr[56] = -14811;
        sArr[57] = 14490;
        sArr[58] = 23546;
        sArr[59] = -3503;
        sArr[60] = -24645;
        sArr[61] = 16819;
        sArr[62] = 18840;
        sArr[63] = -14445;
        sArr[64] = -18776;
        sArr[65] = -958;
        sArr[66] = -31263;
        sArr[67] = -1850;
        sArr[68] = -7067;
        sArr[69] = 20579;
        sArr[70] = 9658;
        sArr[71] = 31389;
        sArr[72] = 9841;
        sArr[73] = -32538;
        sArr[74] = -5098;
        sArr[75] = 12893;
        sArr[76] = 20365;
        sArr[77] = -24158;
        sArr[78] = 20852;
        sArr[79] = -26785;
        sArr[80] = -10669;
        sArr[81] = -11175;
        sArr[82] = 17876;
        sArr[83] = 14477;
        sArr[84] = -2922;
        sArr[85] = -16210;
        sArr[86] = -21007;
        sArr[87] = 25158;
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
