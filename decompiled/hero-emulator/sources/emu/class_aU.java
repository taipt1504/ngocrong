package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import javax.swing.JFileChooser;
import org.microemu.EmulatorContext;
import org.microemu.app.Common;
import org.microemu.app.Config;
import org.microemu.app.ui.Message;
import org.microemu.app.ui.swing.ExtensionFileFilter;
import org.microemu.app.ui.swing.SwingSelectDevicePanel;
import org.microemu.app.util.DeviceEntry;
import org.microemu.app.util.IOUtils;
import org.microemu.device.Device;
import org.microemu.device.impl.DeviceImpl;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aU.class */
public final class class_aU implements ActionListener {
    public final /* synthetic */ SwingSelectDevicePanel b;
    public /* synthetic */ JFileChooser a = null;
    private static short[] fD = new short[262];

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean, int] */
    public final void actionPerformed(ActionEvent actionEvent) {
        Class clsA;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.a == null) {
            this.a = new JFileChooser();
            ExtensionFileFilter extensionFileFilter = new ExtensionFileFilter(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688187, ((cK968.K[4] + 520) ^ 94) - 903644937));
            extensionFileFilter.addExtension(mS(cK968.K[14] - 586648911, cK968.K[5] - 1168746788, cK968.K[4] - 903643900));
            extensionFileFilter.addExtension(mS(cK968.K[7] ^ 249687389, ((cK968.K[12] ^ 401) + 864) ^ 1055414156, ((cK968.K[6] + 244) ^ 242) - 368077793));
            this.a.setFileFilter(extensionFileFilter);
        }
        if (this.a.showOpenDialog(this.b) == 0) {
            URL[] lIIIIIIIlllIIII = new URL[((cK968.K[6] + 388) ^ 247) - 368122286];
            ArrayList<String> arrayList = new ArrayList();
            JarFile jarFile = null;
            int i2 = (-1518186691) + cK968.K[9];
            try {
                try {
                    int i3 = cK968.K[3] ^ 954838592;
                    JarFile jarFile2 = new JarFile(this.a.getSelectedFile());
                    Manifest manifest = jarFile2.getManifest();
                    String lIIIIIIIlllIIIl = manifest != null ? manifest.getMainAttributes().getValue(mS(cK968.K[13] - 570463740, ((cK968.K[2] + 714) ^ 165) - 1318589260, cK968.K[12] ^ 1055455454)) : null;
                    Enumeration<JarEntry> enumerationEntries = jarFile2.entries();
                    while (enumerationEntries.hasMoreElements()) {
                        String name = enumerationEntries.nextElement().getName();
                        if ((name.toLowerCase().endsWith(mS(cK968.K[9] - 1518186645, ((cK968.K[9] ^ 808) + 936) ^ 1518188439, ((cK968.K[0] + 194) ^ 441) - 1240710899)) || name.toLowerCase().endsWith(mS((-570463725) + cK968.K[13], cK968.K[6] ^ 368121822, ((cK968.K[15] ^ 262) + 4) ^ 503767375))) && !name.toLowerCase().startsWith(mS(((cK968.K[7] ^ 553) + 602) ^ 249688466, ((cK968.K[15] ^ 799) + 720) ^ 503729906, ((cK968.K[10] ^ 391) + 502) ^ 221347705))) {
                            arrayList.add(name);
                        }
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    lIIIIIIIlllIIII[((cK968.K[5] ^ 574) + 734) ^ 1168748023] = this.a.getSelectedFile().toURL();
                    if ((cK968.K[7] ^ 249687421) != 0 && jarFile2 != null) {
                        try {
                            jarFile2.close();
                            int i5 = cK968.K[1];
                            if (((i5 * (i5 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } catch (IOException e) {
                            int i6 = cK968.K[1];
                            if (((i6 * (i6 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                    try {
                        jarFile2.close();
                        int i7 = cK968.K[1];
                        if (((i7 * (i7 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (IOException e2) {
                    }
                    if (arrayList.size() == 0) {
                        Message.error(mS(((cK968.K[10] ^ 984) + 912) ^ 221373042, (-1168746751) + cK968.K[5], cK968.K[9] - 1518143817) + this.a.getSelectedFile().getName());
                        int i8 = cK968.K[1];
                        if (((i8 * (i8 + 1)) & 1) != 0) {
                            throw null;
                        }
                        return;
                    }
                    if (arrayList.size() > (((cK968.K[5] ^ 598) + 452) ^ 1168747828)) {
                        lIIIIIIIlllIIIl = null;
                    }
                    ClassLoader classLoaderCreateExtensionsClassLoader = Common.createExtensionsClassLoader(lIIIIIIIlllIIII);
                    HashMap map = new HashMap();
                    for (String lIIIIIIIlllllIl : arrayList) {
                        try {
                            EmulatorContext emulatorContextA = SwingSelectDevicePanel.a(this.b);
                            if (SwingSelectDevicePanel.c == null) {
                                clsA = SwingSelectDevicePanel.a(mS(cK968.K[12] ^ 1055413564, cK968.K[9] ^ 1518186720, ((cK968.K[5] ^ 247) + 229) ^ 1168709462));
                                SwingSelectDevicePanel.c = clsA;
                                int i9 = cK968.K[1];
                                if (((i9 * (i9 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                clsA = SwingSelectDevicePanel.c;
                            }
                            map.put(lIIIIIIIlllllIl, DeviceImpl.create(emulatorContextA, classLoaderCreateExtensionsClassLoader, lIIIIIIIlllllIl, clsA));
                            int i10 = cK968.K[1];
                            if (((i10 * (i10 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } catch (IOException lIIIIIIIlllllll) {
                            Message.error(mS(((cK968.K[14] + 653) ^ 333) - 586649103, ((cK968.K[12] + 434) ^ 403) - 1055413957, cK968.K[7] - 249641706) + Message.getCauseMessage(lIIIIIIIlllllll), lIIIIIIIlllllll);
                            return;
                        } catch (Throwable lIIIIIIIllllllI) {
                            throw new RuntimeException(lIIIIIIIllllllI);
                        }
                    }
                    Enumeration lIIIIIIIlllIIlI = SwingSelectDevicePanel.b(this.b).elements();
                    while (lIIIIIIIlllIIlI.hasMoreElements()) {
                        DeviceEntry lIIIIIIIlllllII = (DeviceEntry) lIIIIIIIlllIIlI.nextElement();
                        if (map.containsKey(lIIIIIIIlllllII.getDescriptorLocation())) {
                            map.remove(lIIIIIIIlllllII.getDescriptorLocation());
                            int i11 = cK968.K[1];
                            if (((i11 * (i11 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                    if (map.size() == 0) {
                        Message.info(mS(cK968.K[4] - 903687971, ((cK968.K[8] + 526) ^ 443) - 406611743, ((cK968.K[2] + 374) ^ 28) - 1318542271));
                        int i12 = cK968.K[1];
                        if (((i12 * (i12 + 1)) & 1) != 0) {
                            throw null;
                        }
                        return;
                    }
                    try {
                        File file = new File(Config.getConfigPath(), this.a.getSelectedFile().getName());
                        File lIIIIIIIllllIIl = file;
                        if (file.exists()) {
                            lIIIIIIIllllIIl = File.createTempFile(mS(((cK968.K[0] + 905) ^ 804) - 1240755112, ((cK968.K[7] + 448) ^ 742) - 249687509, cK968.K[6] ^ 368156665), mS(cK968.K[15] ^ 503730128, ((cK968.K[6] ^ 601) + 152) ^ 368121377, (-1055378393) + cK968.K[12]), Config.getConfigPath());
                        }
                        IOUtils.copyFile(this.a.getSelectedFile(), lIIIIIIIllllIIl);
                        DeviceEntry lIIIIIIIlllIlll = null;
                        for (String lIIIIIIIllllIlI : map.keySet()) {
                            Device lIIIIIIIllllIll = (Device) map.get(lIIIIIIIllllIlI);
                            if (lIIIIIIIlllIIIl != null) {
                                lIIIIIIIlllIlll = new DeviceEntry(lIIIIIIIlllIIIl, lIIIIIIIllllIIl.getName(), lIIIIIIIllllIlI, (-586648940) + cK968.K[14]);
                                int i13 = cK968.K[1];
                                if (((i13 * (i13 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                lIIIIIIIlllIlll = new DeviceEntry(lIIIIIIIllllIll.getName(), lIIIIIIIllllIIl.getName(), lIIIIIIIllllIlI, cK968.K[9] ^ 1518186691);
                            }
                            SwingSelectDevicePanel.b(this.b).addElement(lIIIIIIIlllIlll);
                            Config.addDeviceEntry(lIIIIIIIlllIlll);
                            int i14 = cK968.K[1];
                            if (((i14 * (i14 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        SwingSelectDevicePanel.c(this.b).setSelectedValue(lIIIIIIIlllIlll, cK968.K[15] ^ 503729972);
                        int i15 = cK968.K[1];
                        if (((i15 * (i15 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (IOException lIIIIIIIlllIllI) {
                        Message.error(mS(((cK968.K[1] ^ 30) + 292) ^ 740172944, ((cK968.K[4] ^ 742) + 309) ^ 903687720, (-1168711123) + cK968.K[5]) + Message.getCauseMessage(lIIIIIIIlllIllI), lIIIIIIIlllIllI);
                    }
                } catch (IOException lIIIIIIlIIIIIII) {
                    Message.error(mS(((cK968.K[7] + 201) ^ 595) - 249686993, cK968.K[13] - 570463755, ((cK968.K[2] + 110) ^ 745) - 1318547375) + this.a.getSelectedFile().getName() + mS(((cK968.K[7] ^ 748) + 697) ^ 249688594, cK968.K[3] ^ 954838595, ((cK968.K[2] + 230) ^ 977) - 1318546817) + Message.getCauseMessage(lIIIIIIlIIIIIII), lIIIIIIlIIIIIII);
                    if (((cK968.K[7] + 871) ^ 141) - 249688169 != 0 && 0 != 0) {
                        try {
                            jarFile.close();
                            int i16 = cK968.K[1];
                            if (((i16 * (i16 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } catch (IOException e3) {
                            int i17 = cK968.K[1];
                            if (((i17 * (i17 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                    if (0 != 0) {
                        try {
                            jarFile.close();
                        } catch (IOException e4) {
                        }
                    }
                }
            } catch (Throwable th) {
                if (i2 != 0 && 0 != 0) {
                    try {
                        jarFile.close();
                        int i18 = cK968.K[1];
                        if (((i18 * (i18 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (IOException e5) {
                    }
                }
                throw th;
            }
        }
    }

    public class_aU(SwingSelectDevicePanel lIIIIIIlIIlIllI) {
        this.b = lIIIIIIlIIlIllI;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -12745;
        sArr[1] = 17500;
        sArr[2] = -8713;
        sArr[3] = 24656;
        sArr[4] = 13401;
        sArr[5] = 81;
        sArr[6] = -20942;
        sArr[7] = 27279;
        sArr[8] = -388;
        sArr[9] = -28443;
        sArr[10] = -9263;
        sArr[11] = 25254;
        sArr[12] = 20482;
        sArr[13] = 531;
        sArr[14] = -22186;
        sArr[15] = 12150;
        sArr[16] = 15877;
        sArr[17] = -25461;
        sArr[18] = -16890;
        sArr[19] = -24515;
        sArr[20] = 15432;
        sArr[21] = -14238;
        sArr[22] = 11811;
        sArr[23] = 14940;
        sArr[24] = -25010;
        sArr[25] = -18187;
        sArr[26] = 9121;
        sArr[27] = 10870;
        sArr[28] = -6128;
        sArr[29] = -1580;
        sArr[30] = 8461;
        sArr[31] = 32557;
        sArr[32] = -12799;
        sArr[33] = -11129;
        sArr[34] = 32264;
        sArr[35] = 10267;
        sArr[36] = -7132;
        sArr[37] = 30784;
        sArr[38] = 1527;
        sArr[39] = 4666;
        sArr[40] = 26256;
        sArr[41] = -24251;
        sArr[42] = -17420;
        sArr[43] = 594;
        sArr[44] = 10218;
        sArr[45] = 25057;
        sArr[46] = -32487;
        sArr[47] = -6373;
        sArr[48] = 15920;
        sArr[49] = 17558;
        sArr[50] = -23055;
        sArr[51] = -26598;
        sArr[52] = 13339;
        sArr[53] = -10149;
        sArr[54] = 7670;
        sArr[55] = 23337;
        sArr[56] = 30449;
        sArr[57] = 12386;
        sArr[58] = 17258;
        sArr[59] = 4785;
        sArr[60] = -16480;
        sArr[61] = -13879;
        sArr[62] = -11886;
        sArr[63] = -20590;
        sArr[64] = -16729;
        sArr[65] = -5044;
        sArr[66] = -14873;
        sArr[67] = -12096;
        sArr[68] = -25501;
        sArr[69] = -12190;
        sArr[70] = 17847;
        sArr[71] = -1424;
        sArr[72] = 26166;
        sArr[73] = 16613;
        sArr[74] = -15333;
        sArr[75] = -21920;
        sArr[76] = -16504;
        sArr[77] = -7775;
        sArr[78] = 6490;
        sArr[79] = -2182;
        sArr[80] = -12675;
        sArr[81] = 17521;
        sArr[82] = 26100;
        sArr[83] = 18615;
        sArr[84] = 21586;
        sArr[85] = -6031;
        sArr[86] = -31318;
        sArr[87] = 641;
        sArr[88] = 1536;
        sArr[89] = -3919;
        sArr[90] = -13357;
        sArr[91] = 2601;
        sArr[92] = 18349;
        sArr[93] = 12724;
        sArr[94] = -22133;
        sArr[95] = -22661;
        sArr[96] = 30318;
        sArr[97] = -2890;
        sArr[98] = -25143;
        sArr[99] = -4030;
        sArr[100] = -27565;
        sArr[101] = 16437;
        sArr[102] = -8658;
        sArr[103] = -3487;
        sArr[104] = 16055;
        sArr[105] = 16680;
        sArr[106] = 29602;
        sArr[107] = -21895;
        sArr[108] = 2045;
        sArr[109] = -30172;
        sArr[110] = 18779;
        sArr[111] = -20629;
        sArr[112] = -2434;
        sArr[113] = -15194;
        sArr[114] = -14887;
        sArr[115] = 30770;
        sArr[116] = 1091;
        sArr[117] = -30650;
        sArr[118] = 13855;
        sArr[119] = 10880;
        sArr[120] = 30408;
        sArr[121] = -30409;
        sArr[122] = -23629;
        sArr[123] = 646;
        sArr[124] = 2060;
        sArr[125] = 2581;
        sArr[126] = -20118;
        sArr[127] = 12134;
        sArr[128] = -22961;
        sArr[129] = -15147;
        sArr[130] = 9573;
        sArr[131] = -30578;
        sArr[132] = 1191;
        sArr[133] = 18657;
        sArr[134] = 13699;
        sArr[135] = 21212;
        sArr[136] = 26402;
        sArr[137] = 26827;
        sArr[138] = -23777;
        sArr[139] = 13028;
        sArr[140] = 22384;
        sArr[141] = -28303;
        sArr[142] = -22076;
        sArr[143] = 16322;
        sArr[144] = 22253;
        sArr[145] = 19775;
        sArr[146] = -27276;
        sArr[147] = -32613;
        sArr[148] = -26730;
        sArr[149] = -13456;
        sArr[150] = -28941;
        sArr[151] = 2474;
        sArr[152] = 25970;
        sArr[153] = 21467;
        sArr[154] = 10477;
        sArr[155] = -14029;
        sArr[156] = 11454;
        sArr[157] = 8930;
        sArr[158] = 29335;
        sArr[159] = -17231;
        sArr[160] = -10819;
        sArr[161] = -12433;
        sArr[162] = 5764;
        sArr[163] = 907;
        sArr[164] = 6022;
        sArr[165] = -30497;
        sArr[166] = -23243;
        sArr[167] = -3304;
        sArr[168] = 28382;
        sArr[169] = -4015;
        sArr[170] = 29619;
        sArr[171] = 8968;
        sArr[172] = -24688;
        sArr[173] = 12591;
        sArr[174] = -22014;
        sArr[175] = -20482;
        sArr[176] = -6365;
        sArr[177] = 23789;
        sArr[178] = 30058;
        sArr[179] = 289;
        sArr[180] = 15674;
        sArr[181] = -28434;
        sArr[182] = -731;
        sArr[183] = -1304;
        sArr[184] = -16722;
        sArr[185] = -8108;
        sArr[186] = 29570;
        sArr[187] = -19753;
        sArr[188] = 28511;
        sArr[189] = 4376;
        sArr[190] = -1583;
        sArr[191] = 2033;
        sArr[192] = 16116;
        sArr[193] = -31512;
        sArr[194] = -2695;
        sArr[195] = 12486;
        sArr[196] = 3288;
        sArr[197] = -32500;
        sArr[198] = -4821;
        sArr[199] = 2821;
        sArr[200] = 20187;
        sArr[201] = -3958;
        sArr[202] = 25520;
        sArr[203] = -32099;
        sArr[204] = 24349;
        sArr[205] = 294;
        sArr[206] = -5681;
        sArr[207] = 30703;
        sArr[208] = 20194;
        sArr[209] = -2778;
        sArr[210] = -4695;
        sArr[211] = -3916;
        sArr[212] = 13511;
        sArr[213] = -26457;
        sArr[214] = 11676;
        sArr[215] = -19755;
        sArr[216] = 12075;
        sArr[217] = 28826;
        sArr[218] = 27520;
        sArr[219] = -19731;
        sArr[220] = -30867;
        sArr[221] = -26218;
        sArr[222] = 479;
        sArr[223] = -6597;
        sArr[224] = -24786;
        sArr[225] = -19084;
        sArr[226] = 23797;
        sArr[227] = 22888;
        sArr[228] = 23931;
        sArr[229] = 24839;
        sArr[230] = -11014;
        sArr[231] = -1197;
        sArr[232] = 6041;
        sArr[233] = -28194;
        sArr[234] = 2751;
        sArr[235] = -13418;
        sArr[236] = 1818;
        sArr[237] = -5855;
        sArr[238] = 6262;
        sArr[239] = -10648;
        sArr[240] = -24739;
        sArr[241] = 7547;
        sArr[242] = 21750;
        sArr[243] = 10543;
        sArr[244] = 17728;
        sArr[245] = 31074;
        sArr[246] = -17125;
        sArr[247] = -3250;
        sArr[248] = 4004;
        sArr[249] = 29167;
        sArr[250] = 655;
        sArr[251] = -3226;
        sArr[252] = -280;
        sArr[253] = 30993;
        sArr[254] = 2119;
        sArr[255] = 9827;
        sArr[256] = 3950;
        sArr[257] = -2712;
        sArr[258] = -763;
        sArr[259] = -3812;
        sArr[260] = -25295;
        sArr[261] = -1679;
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
