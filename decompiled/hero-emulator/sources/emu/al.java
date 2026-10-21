package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Iterator;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.classloader.MIDletClassLoader;
import org.microemu.app.ui.Message;
import org.microemu.app.ui.swing.ExtensionFileFilter;
import org.microemu.app.util.AppletProducer;
import org.microemu.app.util.DeviceEntry;
import org.microemu.app.util.IOUtils;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.log.Logger;
import org.microemu.util.JadMidletEntry;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/al.class */
public final class al implements ActionListener {
    public /* synthetic */ Main a;
    private static short[] fD = new short[263];

    public al(Main llllIIIIlIIIll) {
        this.a = llllIIIIlIIIll;
    }

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    public boolean a(File lllIlllllIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lllIlllllIlIIl.exists() && JOptionPane.showConfirmDialog(this.a, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688180, ((cK968.K[4] + 520) ^ 94) - 903645146) + lllIlllllIlIIl + mS(cK968.K[14] - 586648922, cK968.K[5] - 1168746790, cK968.K[4] - 903644601), mS(cK968.K[7] ^ 249687406, ((cK968.K[12] ^ 401) + 864) ^ 1055414150, ((cK968.K[6] + 244) ^ 242) - 368077904), ((cK968.K[6] + 388) ^ 247) - 368122287, (-1518186688) + cK968.K[9]) == (cK968.K[3] ^ 954838592)) {
            return ((cK968.K[2] + 714) ^ 165) - 1318589271;
        }
        ?? r0 = cK968.K[13] - 570463774;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return r0;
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
        if (Main.e(this.a) == null) {
            ExtensionFileFilter llllIIIIIlIIII = new ExtensionFileFilter(mS(((cK968.K[11] + 249) ^ 885) - 790947307, cK968.K[4] ^ 903688172, ((cK968.K[4] + 520) ^ 94) - 903644518));
            llllIIIIIlIIII.addExtension(mS(cK968.K[14] - 586648902, cK968.K[5] - 1168746787, cK968.K[4] - 903643804));
            Main.b(this.a, new JFileChooser());
            Main.e(this.a).setFileFilter(llllIIIIIlIIII);
            Main.e(this.a).setDialogTitle(mS(cK968.K[7] ^ 249687383, ((cK968.K[12] ^ 401) + 864) ^ 1055414144, ((cK968.K[6] + 244) ^ 242) - 368076939));
            Main.e(this.a).setCurrentDirectory(new File(Config.getRecentDirectory(mS(((cK968.K[6] + 388) ^ 247) - 368122230, (-1518186666) + cK968.K[9], cK968.K[3] ^ 954797273))));
        }
        if (Main.e(this.a).showSaveDialog(this.a) == 0) {
            Config.setRecentDirectory(mS(cK968.K[13] - 570463718, ((cK968.K[2] + 714) ^ 165) - 1318589246, cK968.K[12] ^ 1055455014), Main.e(this.a).getCurrentDirectory().getAbsolutePath());
            File parentFile = Main.e(this.a).getSelectedFile().getParentFile();
            String name = Main.e(this.a).getSelectedFile().getName();
            String llllIIIIIIlIll = name;
            if (!name.toLowerCase().endsWith(mS(cK968.K[9] - 1518186609, ((cK968.K[9] ^ 808) + 936) ^ 1518188438, ((cK968.K[0] + 194) ^ 441) - 1240713388)) && llllIIIIIIlIll.indexOf((-570463729) + cK968.K[13]) == (cK968.K[6] ^ (-368121813))) {
                llllIIIIIIlIll = llllIIIIIIlIll + mS(((cK968.K[15] ^ 262) + 4) ^ 503729765, ((cK968.K[7] ^ 553) + 602) ^ 249688491, ((cK968.K[15] ^ 799) + 720) ^ 503769667);
            }
            String classResourceName = MIDletClassLoader.getClassResourceName(getClass().getName());
            String llllIIIIIIlIIl = getClass().getClassLoader().getResource(classResourceName).getPath();
            int llllIIIIIIlIII = llllIIIIIIlIIl.indexOf(((cK968.K[10] ^ 391) + 502) ^ 221372039);
            File llllIIIIIIIlll = new File(new File(llllIIIIIIlIIl.substring(llllIIIIIIlIII + (((cK968.K[5] ^ 574) + 734) ^ 1168748022), llllIIIIIIlIIl.length() - classResourceName.length())).getParent(), mS(cK968.K[7] ^ 249687338, ((cK968.K[7] + 201) ^ 595) - 249687058, cK968.K[13] - 570421715));
            File file = new File(llllIIIIIIIlll, mS(((cK968.K[2] + 110) ^ 745) - 1318589221, ((cK968.K[7] ^ 748) + 697) ^ 249688656, cK968.K[3] ^ 954796081));
            File llllIIIIIIIlll2 = file;
            if (!file.exists()) {
                llllIIIIIIIlll2 = null;
            }
            if (llllIIIIIIIlll2 == null) {
                ExtensionFileFilter llllIIIIIIllll = new ExtensionFileFilter(mS(((cK968.K[2] + 230) ^ 977) - 1318588779, ((cK968.K[7] + 871) ^ 141) - 249688157, ((cK968.K[10] ^ 984) + 912) ^ 221338368));
                llllIIIIIIllll.addExtension(mS((-1168746663) + cK968.K[5], cK968.K[9] - 1518186688, ((cK968.K[5] ^ 598) + 452) ^ 1168709388));
                JFileChooser jFileChooser = new JFileChooser();
                jFileChooser.setFileFilter(llllIIIIIIllll);
                jFileChooser.setDialogTitle(mS(cK968.K[12] ^ 1055413565, cK968.K[9] ^ 1518186729, ((cK968.K[5] ^ 247) + 229) ^ 1168708664));
                jFileChooser.setCurrentDirectory(new File(Config.getRecentDirectory(mS(((cK968.K[14] + 653) ^ 333) - 586649095, ((cK968.K[12] + 434) ^ 403) - 1055413963, cK968.K[7] - 249641780))));
                if (jFileChooser.showOpenDialog(this.a) != 0) {
                    return;
                }
                Config.setRecentDirectory(mS(cK968.K[4] - 903687993, ((cK968.K[8] + 526) ^ 443) - 406611747, ((cK968.K[2] + 374) ^ 28) - 1318543417), jFileChooser.getCurrentDirectory().getAbsolutePath());
                llllIIIIIIIlll2 = jFileChooser.getSelectedFile();
            }
            Iterator llllIIIIIIIllI = this.a.common.jad.getMidletEntries().iterator();
            if (!llllIIIIIIIllI.hasNext()) {
                Message.error(mS(((cK968.K[0] + 905) ^ 804) - 1240755138, ((cK968.K[7] + 448) ^ 742) - 249687488, cK968.K[6] ^ 368156974));
                return;
            }
            JadMidletEntry jadMidletEntry = (JadMidletEntry) llllIIIIIIIllI.next();
            String llllIIIIIIIlII = this.a.common.jad.getJarURL();
            DeviceEntry selectedDeviceEntry = this.a.selectDevicePanel.getSelectedDeviceEntry();
            DeviceEntry llllIIIIIIIIll = selectedDeviceEntry;
            if (selectedDeviceEntry != null && llllIIIIIIIIll.getDescriptorLocation().equals(mS(cK968.K[15] ^ 503730133, ((cK968.K[6] ^ 601) + 152) ^ 368121347, (-1055377932) + cK968.K[12]))) {
                llllIIIIIIIIll = null;
            }
            File file2 = new File(parentFile, llllIIIIIIlIll);
            if (a(file2)) {
                File llllIIIIIIIIIl = new File(parentFile, mS((-586648850) + cK968.K[14], cK968.K[9] ^ 1518186713, cK968.K[15] ^ 503769413));
                if (a(llllIIIIIIIIIl)) {
                    File llllIIIIIIIIII = new File(parentFile, llllIIIIIIIlII.substring(llllIIIIIIIlII.lastIndexOf(mS(((cK968.K[1] ^ 30) + 292) ^ 740173183, ((cK968.K[4] ^ 742) + 309) ^ 903687732, (-1168710582) + cK968.K[5])) + (-368121811) + cK968.K[6]));
                    if (a(llllIIIIIIIIII)) {
                        File lllIllllllllll = null;
                        if (llllIIIIIIIIll != null && llllIIIIIIIIll.getFileName() != null) {
                            lllIllllllllll = new File(parentFile, llllIIIIIIIIll.getFileName());
                            if (!a(lllIllllllllll)) {
                                return;
                            }
                        }
                        try {
                            AppletProducer.createHtml(file2, (DeviceImpl) DeviceFactory.getDevice(), jadMidletEntry.getClassName(), llllIIIIIIIIII, llllIIIIIIIIIl, lllIllllllllll);
                            AppletProducer.createMidlet(new URL(llllIIIIIIIlII), llllIIIIIIIIII);
                            IOUtils.copyFile(llllIIIIIIIlll2, llllIIIIIIIIIl);
                            if (llllIIIIIIIIll == null || llllIIIIIIIIll.getFileName() == null) {
                                return;
                            }
                            IOUtils.copyFile(new File(Config.getConfigPath(), llllIIIIIIIIll.getFileName()), lllIllllllllll);
                        } catch (IOException llllIIIIIIllIl) {
                            Logger.error((Throwable) llllIIIIIIllIl);
                        }
                    }
                }
            }
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 7724;
        sArr[1] = 17507;
        sArr[2] = -12812;
        sArr[3] = 71;
        sArr[4] = 13410;
        sArr[5] = -1958;
        sArr[6] = 1591;
        sArr[7] = -17768;
        sArr[8] = -6540;
        sArr[9] = -12065;
        sArr[10] = 9163;
        sArr[11] = -17760;
        sArr[12] = -22486;
        sArr[13] = -32215;
        sArr[14] = 27010;
        sArr[15] = -2174;
        sArr[16] = -12739;
        sArr[17] = -23471;
        sArr[18] = -10791;
        sArr[19] = -12241;
        sArr[20] = -11223;
        sArr[21] = 20549;
        sArr[22] = 1542;
        sArr[23] = 31295;
        sArr[24] = -2427;
        sArr[25] = 16686;
        sArr[26] = 27626;
        sArr[27] = 8773;
        sArr[28] = -6195;
        sArr[29] = 4574;
        sArr[30] = 18727;
        sArr[31] = -2235;
        sArr[32] = -6597;
        sArr[33] = 17599;
        sArr[34] = 11824;
        sArr[35] = 28787;
        sArr[36] = 3094;
        sArr[37] = -22482;
        sArr[38] = -18985;
        sArr[39] = 528;
        sArr[40] = -16794;
        sArr[41] = 16655;
        sArr[42] = -7275;
        sArr[43] = -19861;
        sArr[44] = 12267;
        sArr[45] = -20134;
        sArr[46] = 14879;
        sArr[47] = -12231;
        sArr[48] = -6354;
        sArr[49] = -29448;
        sArr[50] = 32013;
        sArr[51] = -32509;
        sArr[52] = 13589;
        sArr[53] = 2281;
        sArr[54] = -12950;
        sArr[55] = -29919;
        sArr[56] = -4361;
        sArr[57] = 18577;
        sArr[58] = -27639;
        sArr[59] = 25168;
        sArr[60] = 30688;
        sArr[61] = 10719;
        sArr[62] = 22962;
        sArr[63] = -22609;
        sArr[64] = 22227;
        sArr[65] = 27653;
        sArr[66] = 5540;
        sArr[67] = 18568;
        sArr[68] = 9354;
        sArr[69] = -14178;
        sArr[70] = 17886;
        sArr[71] = -28008;
        sArr[72] = -12706;
        sArr[73] = 30880;
        sArr[74] = 29657;
        sArr[75] = 27168;
        sArr[76] = -2128;
        sArr[77] = -15921;
        sArr[78] = -9854;
        sArr[79] = -14434;
        sArr[80] = 20131;
        sArr[81] = -27595;
        sArr[82] = -595;
        sArr[83] = -30620;
        sArr[84] = 11381;
        sArr[85] = -8055;
        sArr[86] = 28104;
        sArr[87] = -5558;
        sArr[88] = -31216;
        sArr[89] = 22715;
        sArr[90] = -5158;
        sArr[91] = -1503;
        sArr[92] = -24651;
        sArr[93] = 428;
        sArr[94] = 31123;
        sArr[95] = -8317;
        sArr[96] = -4440;
        sArr[97] = -17282;
        sArr[98] = 28083;
        sArr[99] = 24666;
        sArr[100] = 3163;
        sArr[101] = -24421;
        sArr[102] = -29258;
        sArr[103] = 27241;
        sArr[104] = -20817;
        sArr[105] = 31008;
        sArr[106] = 2986;
        sArr[107] = -19856;
        sArr[108] = -30716;
        sArr[109] = 29213;
        sArr[110] = -22174;
        sArr[111] = -10370;
        sArr[112] = 30327;
        sArr[113] = -15189;
        sArr[114] = -29248;
        sArr[115] = 8263;
        sArr[116] = 9396;
        sArr[117] = 2190;
        sArr[118] = 1425;
        sArr[119] = -15667;
        sArr[120] = 14113;
        sArr[121] = 2188;
        sArr[122] = 2932;
        sArr[123] = -25781;
        sArr[124] = -129;
        sArr[125] = 14703;
        sArr[126] = -17964;
        sArr[127] = -8240;
        sArr[128] = 20146;
        sArr[129] = -27432;
        sArr[130] = 28019;
        sArr[131] = -1916;
        sArr[132] = 31894;
        sArr[133] = 214;
        sArr[134] = -8847;
        sArr[135] = -17724;
        sArr[136] = 30490;
        sArr[137] = 8395;
        sArr[138] = 23406;
        sArr[139] = -21796;
        sArr[140] = -12448;
        sArr[141] = 29031;
        sArr[142] = 2494;
        sArr[143] = -29521;
        sArr[144] = -16989;
        sArr[145] = 3942;
        sArr[146] = -10525;
        sArr[147] = -5262;
        sArr[148] = 30597;
        sArr[149] = -25751;
        sArr[150] = -6430;
        sArr[151] = 8609;
        sArr[152] = 23913;
        sArr[153] = 9178;
        sArr[154] = 12606;
        sArr[155] = 299;
        sArr[156] = 31919;
        sArr[157] = -15656;
        sArr[158] = -3445;
        sArr[159] = 29865;
        sArr[160] = 23988;
        sArr[161] = -18602;
        sArr[162] = 14069;
        sArr[163] = -7326;
        sArr[164] = 24437;
        sArr[165] = 31609;
        sArr[166] = -20782;
        sArr[167] = -22093;
        sArr[168] = -4743;
        sArr[169] = 3050;
        sArr[170] = 16716;
        sArr[171] = -28359;
        sArr[172] = -23363;
        sArr[173] = 8481;
        sArr[174] = 2568;
        sArr[175] = -28664;
        sArr[176] = -12515;
        sArr[177] = 1219;
        sArr[178] = -15010;
        sArr[179] = 6454;
        sArr[180] = -23232;
        sArr[181] = -20272;
        sArr[182] = -15053;
        sArr[183] = 15117;
        sArr[184] = -14621;
        sArr[185] = -24499;
        sArr[186] = -5192;
        sArr[187] = -31987;
        sArr[188] = 1898;
        sArr[189] = 30994;
        sArr[190] = 12759;
        sArr[191] = 16371;
        sArr[192] = 32494;
        sArr[193] = 21744;
        sArr[194] = -25235;
        sArr[195] = 292;
        sArr[196] = 27951;
        sArr[197] = -32516;
        sArr[198] = 9489;
        sArr[199] = 2794;
        sArr[200] = 20161;
        sArr[201] = -32654;
        sArr[202] = 2966;
        sArr[203] = 27373;
        sArr[204] = -2196;
        sArr[205] = -16116;
        sArr[206] = -24139;
        sArr[207] = -28715;
        sArr[208] = -31032;
        sArr[209] = 11532;
        sArr[210] = 28047;
        sArr[211] = 24834;
        sArr[212] = -2795;
        sArr[213] = 26767;
        sArr[214] = -25214;
        sArr[215] = -11589;
        sArr[216] = -20721;
        sArr[217] = 130;
        sArr[218] = 23398;
        sArr[219] = 19259;
        sArr[220] = 32699;
        sArr[221] = -24196;
        sArr[222] = 16837;
        sArr[223] = 14277;
        sArr[224] = 16190;
        sArr[225] = 17748;
        sArr[226] = -785;
        sArr[227] = 2362;
        sArr[228] = 11601;
        sArr[229] = 6505;
        sArr[230] = -8916;
        sArr[231] = 9063;
        sArr[232] = -16571;
        sArr[233] = 31216;
        sArr[234] = 10920;
        sArr[235] = 23407;
        sArr[236] = -16647;
        sArr[237] = -3814;
        sArr[238] = 26705;
        sArr[239] = 1649;
        sArr[240] = -28914;
        sArr[241] = 19844;
        sArr[242] = 27903;
        sArr[243] = -30397;
        sArr[244] = -6848;
        sArr[245] = -1668;
        sArr[246] = 29981;
        sArr[247] = 15222;
        sArr[248] = -4268;
        sArr[249] = -19971;
        sArr[250] = 25273;
        sArr[251] = 2940;
        sArr[252] = 26378;
        sArr[253] = 30987;
        sArr[254] = 28768;
        sArr[255] = 32348;
        sArr[256] = 24351;
        sArr[257] = -655;
        sArr[258] = -19184;
        sArr[259] = -20171;
        sArr[260] = 11824;
        sArr[261] = 12812;
        sArr[262] = 21716;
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
