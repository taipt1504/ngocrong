package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import org.microemu.DisplayAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.EmulatorSlotPanel;
import org.microemu.app.ui.swing.SwingDialogWindow;
import org.microemu.app.util.DeviceEntry;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.DeviceFactory;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/menuSelectDeviceListener.class */
public final class menuSelectDeviceListener implements ActionListener {
    public /* synthetic */ Main a;
    private static short[] fD = new short[297];

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void actionPerformed(ActionEvent actionEvent) {
        DeviceEntry lIlIlIIllIlIIIl;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!SwingDialogWindow.show(this.a, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688182, ((cK968.K[4] + 520) ^ 94) - 903645184), this.a.selectDevicePanel, cK968.K[14] - 586648939) || (lIlIlIIllIlIIIl = this.a.selectDevicePanel.getSelectedDeviceEntry()) == null || lIlIlIIllIlIIIl.equals(Main.q(this.a))) {
            return;
        }
        if (this.a.multiScreenPanel != null && this.a.multiScreenPanel.getActiveSlot() != null) {
            EmulatorSlotPanel activeSlot = this.a.multiScreenPanel.getActiveSlot();
            int lIlIlIIllIlIlII = cK968.K[5] - 1168746791;
            if (activeSlot.getCurrentJarFile() != null) {
                lIlIlIIllIlIlII = JOptionPane.showConfirmDialog(this.a, mS(cK968.K[4] - 903688150, cK968.K[7] ^ 249687333, ((cK968.K[12] ^ 401) + 864) ^ 1055455191) + activeSlot.getSlotId() + mS(((cK968.K[6] + 244) ^ 242) - 368121810, ((cK968.K[6] + 388) ^ 247) - 368122280, (-1518143926) + cK968.K[9]), mS(cK968.K[3] ^ 954838574, cK968.K[13] - 570463767, ((cK968.K[2] + 714) ^ 165) - 1318542132), cK968.K[12] ^ 1055413694);
            }
            if (lIlIlIIllIlIlII == 0) {
                activeSlot.changeDevice(lIlIlIIllIlIIIl);
                return;
            }
            return;
        }
        int lIlIlIIllIlIIII = cK968.K[9] - 1518186690;
        if (MIDletBridge.getCurrentMIDlet() != this.a.common.getLauncher()) {
            lIlIlIIllIlIIII = JOptionPane.showConfirmDialog(this.a, mS(((cK968.K[9] ^ 808) + 936) ^ 1518188516, ((cK968.K[0] + 194) ^ 441) - 1240755388, (-570417377) + cK968.K[13]), mS(cK968.K[6] ^ 368121588, ((cK968.K[15] ^ 262) + 4) ^ 503729726, ((cK968.K[7] ^ 553) + 602) ^ 249656165), ((cK968.K[15] ^ 799) + 720) ^ 503729914, ((cK968.K[10] ^ 391) + 502) ^ 221372094);
        }
        if (this.a.setDevice(this.a.selectDevicePanel.getSelectedDeviceEntry())) {
            if (lIlIlIIllIlIIII == 0) {
                try {
                    this.a.common.initMIDlet(((cK968.K[5] ^ 574) + 734) ^ 1168748022);
                    return;
                } catch (Exception lIlIlIIllIlIIll) {
                    System.err.println(lIlIlIIllIlIIll);
                    return;
                } catch (Throwable lIlIlIIllIlIIlI) {
                    throw new RuntimeException(lIlIlIIllIlIIlI);
                }
            }
            DeviceDisplay lIlIlIIllIIllll = DeviceFactory.getDevice().getDeviceDisplay();
            DisplayAccess lIlIlIIllIIlllI = MIDletBridge.getMIDletAccess().getDisplayAccess();
            if (lIlIlIIllIIlllI != null) {
                lIlIlIIllIIlllI.sizeChanged();
                lIlIlIIllIIllll.repaint(cK968.K[7] ^ 249687421, ((cK968.K[7] + 201) ^ 595) - 249687061, lIlIlIIllIIllll.getFullWidth(), lIlIlIIllIIllll.getFullHeight());
            }
        }
    }

    public menuSelectDeviceListener(Main lIlIlIIllIlllIl) {
        this.a = lIlIlIIllIlllIl;
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -12753;
        sArr[1] = 3172;
        sArr[2] = 21983;
        sArr[3] = 18504;
        sArr[4] = 19553;
        sArr[5] = -16295;
        sArr[6] = -2502;
        sArr[7] = -32105;
        sArr[8] = -395;
        sArr[9] = -28448;
        sArr[10] = 31704;
        sArr[11] = -1377;
        sArr[12] = 43;
        sArr[13] = -28116;
        sArr[14] = 383;
        sArr[15] = -10369;
        sArr[16] = -18848;
        sArr[17] = -23513;
        sArr[18] = -600;
        sArr[19] = 26779;
        sArr[20] = -27476;
        sArr[21] = 10375;
        sArr[22] = -25202;
        sArr[23] = 10940;
        sArr[24] = 5672;
        sArr[25] = -16229;
        sArr[26] = 13311;
        sArr[27] = -5548;
        sArr[28] = 28554;
        sArr[29] = 509;
        sArr[30] = 12744;
        sArr[31] = -2106;
        sArr[32] = -12668;
        sArr[33] = 25621;
        sArr[34] = 28088;
        sArr[35] = -18297;
        sArr[36] = 5276;
        sArr[37] = -32610;
        sArr[38] = -2573;
        sArr[39] = -1313;
        sArr[40] = -27080;
        sArr[41] = -32596;
        sArr[42] = -3056;
        sArr[43] = 19043;
        sArr[44] = 6117;
        sArr[45] = 6638;
        sArr[46] = -1595;
        sArr[47] = 28601;
        sArr[48] = 26178;
        sArr[49] = -7098;
        sArr[50] = 32188;
        sArr[51] = -10116;
        sArr[52] = -25373;
        sArr[53] = -12115;
        sArr[54] = 13798;
        sArr[55] = 23195;
        sArr[56] = 7689;
        sArr[57] = 2236;
        sArr[58] = 23516;
        sArr[59] = -24011;
        sArr[60] = 8124;
        sArr[61] = -22050;
        sArr[62] = 16789;
        sArr[63] = -8283;
        sArr[64] = -27056;
        sArr[65] = 31800;
        sArr[66] = 13779;
        sArr[67] = 10458;
        sArr[68] = -9091;
        sArr[69] = 20671;
        sArr[70] = -6697;
        sArr[71] = -3412;
        sArr[72] = -24849;
        sArr[73] = -28471;
        sArr[74] = -3093;
        sArr[75] = 14914;
        sArr[76] = -28726;
        sArr[77] = 8653;
        sArr[78] = -9820;
        sArr[79] = -12384;
        sArr[80] = -24874;
        sArr[81] = -27547;
        sArr[82] = -2588;
        sArr[83] = 10336;
        sArr[84] = 15617;
        sArr[85] = -6064;
        sArr[86] = 13895;
        sArr[87] = -15734;
        sArr[88] = 22120;
        sArr[89] = 10457;
        sArr[90] = -29841;
        sArr[91] = 658;
        sArr[92] = -26604;
        sArr[93] = -19905;
        sArr[94] = 27169;
        sArr[95] = -6254;
        sArr[96] = -29133;
        sArr[97] = 9301;
        sArr[98] = 3570;
        sArr[99] = 8263;
        sArr[100] = -19363;
        sArr[101] = 10336;
        sArr[102] = -22983;
        sArr[103] = -7528;
        sArr[104] = -486;
        sArr[105] = 8393;
        sArr[106] = 7149;
        sArr[107] = 14918;
        sArr[108] = -12346;
        sArr[109] = -32305;
        sArr[110] = -24158;
        sArr[111] = 30650;
        sArr[112] = -12622;
        sArr[113] = 19700;
        sArr[114] = 17779;
        sArr[115] = -32535;
        sArr[116] = -31494;
        sArr[117] = -18232;
        sArr[118] = 13781;
        sArr[119] = 704;
        sArr[120] = 16023;
        sArr[121] = -4024;
        sArr[122] = -21652;
        sArr[123] = 8897;
        sArr[124] = 30529;
        sArr[125] = 18794;
        sArr[126] = -7629;
        sArr[127] = 8137;
        sArr[128] = 24286;
        sArr[129] = -11068;
        sArr[130] = 28005;
        sArr[131] = -12040;
        sArr[132] = -23285;
        sArr[133] = -28341;
        sArr[134] = -8862;
        sArr[135] = -3375;
        sArr[136] = -2393;
        sArr[137] = -20392;
        sArr[138] = 23422;
        sArr[139] = 15057;
        sArr[140] = 12113;
        sArr[141] = -3750;
        sArr[142] = 25091;
        sArr[143] = -22597;
        sArr[144] = -10578;
        sArr[145] = -4876;
        sArr[146] = 23923;
        sArr[147] = 28905;
        sArr[148] = 29948;
        sArr[149] = 6362;
        sArr[150] = 15829;
        sArr[151] = 12960;
        sArr[152] = -8458;
        sArr[153] = -1945;
        sArr[154] = 31561;
        sArr[155] = 25376;
        sArr[156] = 16290;
        sArr[157] = -26165;
        sArr[158] = -26110;
        sArr[159] = 14250;
        sArr[160] = 32445;
        sArr[161] = 21733;
        sArr[162] = -21120;
        sArr[163] = 6361;
        sArr[164] = 11498;
        sArr[165] = -28438;
        sArr[166] = -571;
        sArr[167] = -11600;
        sArr[168] = -6394;
        sArr[169] = -10119;
        sArr[170] = 21337;
        sArr[171] = -29904;
        sArr[172] = -8268;
        sArr[173] = -28229;
        sArr[174] = 23056;
        sArr[175] = 1946;
        sArr[176] = 24207;
        sArr[177] = 29973;
        sArr[178] = -624;
        sArr[179] = 12489;
        sArr[180] = 15580;
        sArr[181] = 12538;
        sArr[182] = 11702;
        sArr[183] = 14991;
        sArr[184] = 32471;
        sArr[185] = 26758;
        sArr[186] = -3286;
        sArr[187] = -32001;
        sArr[188] = -24701;
        sArr[189] = 12716;
        sArr[190] = 18913;
        sArr[191] = -16491;
        sArr[192] = 32414;
        sArr[193] = -31486;
        sArr[194] = -4705;
        sArr[195] = -26444;
        sArr[196] = -11062;
        sArr[197] = -3828;
        sArr[198] = -603;
        sArr[199] = -1377;
        sArr[200] = -10523;
        sArr[201] = -10090;
        sArr[202] = 23352;
        sArr[203] = -11505;
        sArr[204] = 10131;
        sArr[205] = -18022;
        sArr[206] = -13839;
        sArr[207] = -18555;
        sArr[208] = -6800;
        sArr[209] = 1842;
        sArr[210] = 13999;
        sArr[211] = 29606;
        sArr[212] = 6073;
        sArr[213] = 19357;
        sArr[214] = 32531;
        sArr[215] = 12654;
        sArr[216] = 23860;
        sArr[217] = -29783;
        sArr[218] = -9975;
        sArr[219] = 18781;
        sArr[220] = 7397;
        sArr[221] = 17165;
        sArr[222] = -9534;
        sArr[223] = -11148;
        sArr[224] = 1401;
        sArr[225] = 22307;
        sArr[226] = -8512;
        sArr[227] = 9111;
        sArr[228] = -18512;
        sArr[229] = -13396;
        sArr[230] = 32515;
        sArr[231] = -26244;
        sArr[232] = 23876;
        sArr[233] = 951;
        sArr[234] = 22809;
        sArr[235] = 2414;
        sArr[236] = -27402;
        sArr[237] = 8957;
        sArr[238] = -1328;
        sArr[239] = -27548;
        sArr[240] = 28041;
        sArr[241] = -8365;
        sArr[242] = 24272;
        sArr[243] = -17529;
        sArr[244] = 32672;
        sArr[245] = 5052;
        sArr[246] = 24310;
        sArr[247] = 29004;
        sArr[248] = 13588;
        sArr[249] = -9283;
        sArr[250] = -18200;
        sArr[251] = 12605;
        sArr[252] = -25403;
        sArr[253] = -15640;
        sArr[254] = -9567;
        sArr[255] = 5206;
        sArr[256] = 7514;
        sArr[257] = -24752;
        sArr[258] = -8481;
        sArr[259] = -3211;
        sArr[260] = -2160;
        sArr[261] = -25658;
        sArr[262] = -16668;
        sArr[263] = -20131;
        sArr[264] = 23843;
        sArr[265] = 31690;
        sArr[266] = 30968;
        sArr[267] = -28339;
        sArr[268] = 7381;
        sArr[269] = -19754;
        sArr[270] = 23217;
        sArr[271] = 9287;
        sArr[272] = -19094;
        sArr[273] = 8000;
        sArr[274] = 16113;
        sArr[275] = 7014;
        sArr[276] = 6015;
        sArr[277] = 21335;
        sArr[278] = -2215;
        sArr[279] = 26926;
        sArr[280] = 28018;
        sArr[281] = -11299;
        sArr[282] = -10029;
        sArr[283] = 31132;
        sArr[284] = 17704;
        sArr[285] = -23737;
        sArr[286] = 31358;
        sArr[287] = 27700;
        sArr[288] = 1908;
        sArr[289] = -23269;
        sArr[290] = 9388;
        sArr[291] = -11889;
        sArr[292] = -21094;
        sArr[293] = 16786;
        sArr[294] = -2833;
        sArr[295] = -17456;
        sArr[296] = 30524;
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
