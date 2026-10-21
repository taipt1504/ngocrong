package org.microemu.app.ui.swing;

import emu.cK968;
import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.UUID;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import org.microemu.app.util.ProxyInfo;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/ProxyEditDialog.class */
public class ProxyEditDialog extends JDialog {
    public /* synthetic */ JPasswordField passField;
    public /* synthetic */ JTextField userField;
    public /* synthetic */ JTextField nameField;
    public /* synthetic */ JTextField portField;
    public /* synthetic */ ProxyInfo proxyInfo;
    public /* synthetic */ JComboBox typeCombo;
    public /* synthetic */ JCheckBox enabledCheck;
    public /* synthetic */ JTextField hostField;
    public /* synthetic */ boolean saved;
    private static short[] fD = new short[196];

    public static /* synthetic */ JTextField access$400(ProxyEditDialog llllIIlIIIlIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llllIIlIIIlIlll.hostField;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ JCheckBox access$800(ProxyEditDialog llllIIlIIIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llllIIlIIIIlIll.enabledCheck;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
    }

    public static /* synthetic */ JTextField access$600(ProxyEditDialog llllIIlIIIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llllIIlIIIlIIIl.userField;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public ProxyInfo getProxyInfo() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.proxyInfo;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ JTextField access$500(ProxyEditDialog llllIIlIIIlIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llllIIlIIIlIlII.portField;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ ProxyInfo access$100(ProxyEditDialog llllIIlIIlIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llllIIlIIlIIllI.proxyInfo;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public boolean isSaved() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.saved;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v36, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v47, types: [boolean, int] */
    public boolean validateFields() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688188, ((cK968.K[4] + 520) ^ 94) - 903645250), mS(cK968.K[14] - 586648914, cK968.K[5] - 1168746780, cK968.K[4] - 903644115), cK968.K[7] ^ 249687423);
            return ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
        }
        if (this.hostField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, mS(((cK968.K[6] + 244) ^ 242) - 368121877, ((cK968.K[6] + 388) ^ 247) - 368122262, (-1518141711) + cK968.K[9]), mS(cK968.K[3] ^ 954838619, cK968.K[13] - 570463764, ((cK968.K[2] + 714) ^ 165) - 1318545220), cK968.K[12] ^ 1055413692);
            return cK968.K[9] - 1518186691;
        }
        String llllIIlIIllIlII = this.portField.getText().trim();
        if (llllIIlIIllIlII.isEmpty()) {
            JOptionPane.showMessageDialog(this, mS(((cK968.K[9] ^ 808) + 936) ^ 1518188461, ((cK968.K[0] + 194) ^ 441) - 1240755537, (-570422061) + cK968.K[13]), mS(cK968.K[6] ^ 368121806, ((cK968.K[15] ^ 262) + 4) ^ 503729724, ((cK968.K[7] ^ 553) + 602) ^ 249650621), ((cK968.K[15] ^ 799) + 720) ^ 503729912);
            return ((cK968.K[10] ^ 391) + 502) ^ 221372093;
        }
        try {
            Integer.parseInt(llllIIlIIllIlII);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return ((cK968.K[7] + 871) ^ 141) - 249688168;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, mS(((cK968.K[5] ^ 574) + 734) ^ 1168747941, cK968.K[7] ^ 249687403, ((cK968.K[7] + 201) ^ 595) - 249644569), mS(cK968.K[13] - 570463749, ((cK968.K[2] + 110) ^ 745) - 1318589300, ((cK968.K[7] ^ 748) + 697) ^ 249650777), cK968.K[3] ^ 954838595);
            return ((cK968.K[2] + 230) ^ 977) - 1318588895;
        }
    }

    public static /* synthetic */ ProxyInfo access$102(ProxyEditDialog llllIIlIIlIIIlI, ProxyInfo llllIIlIIlIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        llllIIlIIlIIIlI.proxyInfo = llllIIlIIlIIIIl;
        return llllIIlIIlIIIIl;
    }

    public static /* synthetic */ JTextField access$200(ProxyEditDialog llllIIlIIIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llllIIlIIIlllIl.nameField;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ JPasswordField access$700(ProxyEditDialog llllIIlIIIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llllIIlIIIIlllI.passField;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ boolean access$000(ProxyEditDialog llllIIlIIlIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llllIIlIIlIlIIl.validateFields();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ JComboBox access$300(ProxyEditDialog llllIIlIIIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llllIIlIIIllIlI.typeCombo;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v58, types: [boolean, int] */
    public ProxyEditDialog(JDialog jDialog, ProxyInfo proxyInfo) {
        super(jDialog, proxyInfo == null ? mS(((cK968.K[11] + 249) ^ 885) - 790947231, cK968.K[4] ^ 903688175, ((cK968.K[4] + 520) ^ 94) - 903645821) : mS(cK968.K[14] - 586648827, cK968.K[5] - 1168746781, cK968.K[4] - 903640659), cK968.K[7] ^ 249687420);
        this.saved = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
        this.proxyInfo = proxyInfo;
        try {
            setResizable(((cK968.K[6] + 244) ^ 242) - 368121914);
        } catch (Throwable th) {
        }
        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout());
        setSize(((cK968.K[6] + 388) ^ 247) - 368121987, (-1518186371) + cK968.K[9]);
        setLocationRelativeTo(jDialog);
        JPanel jPanel = new JPanel(new GridLayout(cK968.K[3] ^ 954838598, cK968.K[13] - 570463773, ((cK968.K[2] + 714) ^ 165) - 1318589266, cK968.K[12] ^ 1055413691));
        jPanel.add(new JLabel(mS(cK968.K[9] - 1518186568, ((cK968.K[9] ^ 808) + 936) ^ 1518188437, ((cK968.K[0] + 194) ^ 441) - 1240707756)));
        this.nameField = new JTextField(proxyInfo != null ? proxyInfo.getName() : "");
        jPanel.add(this.nameField);
        jPanel.add(new JLabel(mS((-570463646) + cK968.K[13], cK968.K[6] ^ 368121810, ((cK968.K[15] ^ 262) + 4) ^ 503772576)));
        this.typeCombo = new JComboBox(ProxyInfo.Type.valuesCustom());
        if (proxyInfo != null) {
            this.typeCombo.setSelectedItem(proxyInfo.getType());
        }
        jPanel.add(this.typeCombo);
        jPanel.add(new JLabel(mS(((cK968.K[7] ^ 553) + 602) ^ 249688361, ((cK968.K[15] ^ 799) + 720) ^ 503729905, ((cK968.K[10] ^ 391) + 502) ^ 221340265)));
        this.hostField = new JTextField(proxyInfo != null ? proxyInfo.getHost() : "");
        jPanel.add(this.hostField);
        jPanel.add(new JLabel(mS(((cK968.K[5] ^ 574) + 734) ^ 1168747877, cK968.K[7] ^ 249687419, ((cK968.K[7] + 201) ^ 595) - 249638665)));
        this.portField = new JTextField(proxyInfo != null ? String.valueOf(proxyInfo.getPort()) : mS(cK968.K[13] - 570463623, ((cK968.K[2] + 110) ^ 745) - 1318589307, ((cK968.K[7] ^ 748) + 697) ^ 249646222));
        jPanel.add(this.portField);
        jPanel.add(new JLabel(mS(cK968.K[3] ^ 954838749, ((cK968.K[2] + 230) ^ 977) - 1318588889, ((cK968.K[7] + 871) ^ 141) - 249639403)));
        this.userField = new JTextField(proxyInfo != null ? proxyInfo.getUsername() : "");
        jPanel.add(this.userField);
        jPanel.add(new JLabel(mS(((cK968.K[10] ^ 984) + 912) ^ 221373066, (-1168746785) + cK968.K[5], cK968.K[9] - 1518137703)));
        this.passField = new JPasswordField(proxyInfo != null ? proxyInfo.getPassword() : "");
        jPanel.add(this.passField);
        jPanel.add(new JLabel(mS(((cK968.K[5] ^ 598) + 452) ^ 1168747933, cK968.K[12] ^ 1055413687, cK968.K[9] ^ 1518141616)));
        this.enabledCheck = new JCheckBox("", (proxyInfo == null || proxyInfo.isEnabled()) ? ((cK968.K[5] ^ 247) + 229) ^ 1168747188 : ((cK968.K[14] + 653) ^ 333) - 586649268);
        jPanel.add(this.enabledCheck);
        contentPane.add(jPanel, mS(((cK968.K[12] + 434) ^ 403) - 1055413810, cK968.K[7] - 249687415, cK968.K[4] - 903642463));
        JPanel jPanel2 = new JPanel();
        JButton jButton = new JButton(mS(((cK968.K[8] + 526) ^ 443) - 406611588, ((cK968.K[2] + 374) ^ 28) - 1318589056, ((cK968.K[0] + 905) ^ 804) - 1240709742));
        jButton.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.ProxyEditDialog.1
            /* JADX WARN: Type inference failed for: r1v39, types: [boolean, int] */
            public void actionPerformed(ActionEvent actionEvent) {
                int i = cK968.K[0];
                if (((i * (i + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                }
                if (ProxyEditDialog.access$000(ProxyEditDialog.this)) {
                    if (ProxyEditDialog.access$100(ProxyEditDialog.this) == null) {
                        ProxyEditDialog.access$102(ProxyEditDialog.this, new ProxyInfo());
                        ProxyEditDialog.access$100(ProxyEditDialog.this).setId(UUID.randomUUID().toString());
                    }
                    ProxyEditDialog.access$100(ProxyEditDialog.this).setName(ProxyEditDialog.access$200(ProxyEditDialog.this).getText().trim());
                    ProxyEditDialog.access$100(ProxyEditDialog.this).setType((ProxyInfo.Type) ProxyEditDialog.access$300(ProxyEditDialog.this).getSelectedItem());
                    ProxyEditDialog.access$100(ProxyEditDialog.this).setHost(ProxyEditDialog.access$400(ProxyEditDialog.this).getText().trim());
                    ProxyEditDialog.access$100(ProxyEditDialog.this).setPort(Integer.parseInt(ProxyEditDialog.access$500(ProxyEditDialog.this).getText().trim()));
                    ProxyEditDialog.access$100(ProxyEditDialog.this).setUsername(ProxyEditDialog.access$600(ProxyEditDialog.this).getText().trim());
                    ProxyEditDialog.access$100(ProxyEditDialog.this).setPassword(new String(ProxyEditDialog.access$700(ProxyEditDialog.this).getPassword()));
                    ProxyEditDialog.access$100(ProxyEditDialog.this).setEnabled(ProxyEditDialog.access$800(ProxyEditDialog.this).isSelected());
                    ProxyEditDialog.access$902(ProxyEditDialog.this, ((cK968.K[11] + 249) ^ 885) - 790947334);
                    ProxyEditDialog.this.dispose();
                }
            }
        });
        JButton jButton2 = new JButton(mS(((cK968.K[7] + 448) ^ 742) - 249687330, cK968.K[6] ^ 368121810, cK968.K[15] ^ 503774362));
        jButton2.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.ProxyEditDialog.2
            public void actionPerformed(ActionEvent actionEvent) {
                int i = cK968.K[0];
                if (((i * (i + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                } else {
                    ProxyEditDialog.this.dispose();
                }
            }
        });
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        contentPane.add(jPanel2, mS(((cK968.K[6] ^ 601) + 152) ^ 368121498, (-1055413689) + cK968.K[12], (-586602994) + cK968.K[14]));
    }

    public static /* synthetic */ boolean access$902(ProxyEditDialog llllIIlIIIIIlll, boolean llllIIlIIIIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        llllIIlIIIIIlll.saved = llllIIlIIIIIllI;
        return llllIIlIIIIIllI;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 9769;
        sArr[1] = 21602;
        sArr[2] = 3553;
        sArr[3] = 22630;
        sArr[4] = -921;
        sArr[5] = 22619;
        sArr[6] = -6596;
        sArr[7] = -1387;
        sArr[8] = -10637;
        sArr[9] = -28450;
        sArr[10] = 3030;
        sArr[11] = 17053;
        sArr[12] = -6097;
        sArr[13] = -1492;
        sArr[14] = 24961;
        sArr[15] = -10371;
        sArr[16] = -18887;
        sArr[17] = -13233;
        sArr[18] = 26096;
        sArr[19] = 6227;
        sArr[20] = -7084;
        sArr[21] = -32683;
        sArr[22] = 28203;
        sArr[23] = 14948;
        sArr[24] = 3650;
        sArr[25] = -16143;
        sArr[26] = -11384;
        sArr[27] = 10830;
        sArr[28] = -26;
        sArr[29] = -11785;
        sArr[30] = -18112;
        sArr[31] = -8354;
        sArr[32] = -27054;
        sArr[33] = -21287;
        sArr[34] = -29214;
        sArr[35] = 8229;
        sArr[36] = -5072;
        sArr[37] = 6198;
        sArr[38] = 24016;
        sArr[39] = 21041;
        sArr[40] = 5831;
        sArr[41] = 56;
        sArr[42] = 21420;
        sArr[43] = -17681;
        sArr[44] = -18555;
        sArr[45] = -5834;
        sArr[46] = -26117;
        sArr[47] = -10217;
        sArr[48] = 3858;
        sArr[49] = 7366;
        sArr[50] = 30017;
        sArr[51] = 14662;
        sArr[52] = 23884;
        sArr[53] = 24775;
        sArr[54] = 9536;
        sArr[55] = 23297;
        sArr[56] = -24871;
        sArr[57] = 22602;
        sArr[58] = -19526;
        sArr[59] = -17663;
        sArr[60] = 22426;
        sArr[61] = 26917;
        sArr[62] = 29054;
        sArr[63] = 18287;
        sArr[64] = 32404;
        sArr[65] = 11306;
        sArr[66] = -21051;
        sArr[67] = 18606;
        sArr[68] = 21681;
        sArr[69] = 18607;
        sArr[70] = -31326;
        sArr[71] = 597;
        sArr[72] = -485;
        sArr[73] = -20274;
        sArr[74] = 13308;
        sArr[75] = -5563;
        sArr[76] = -10281;
        sArr[77] = 25071;
        sArr[78] = 2383;
        sArr[79] = 14175;
        sArr[80] = 30308;
        sArr[81] = -11175;
        sArr[82] = 9636;
        sArr[83] = -22450;
        sArr[84] = 29799;
        sArr[85] = 20639;
        sArr[86] = 26048;
        sArr[87] = 15005;
        sArr[88] = -29085;
        sArr[89] = 10510;
        sArr[90] = 990;
        sArr[91] = 21031;
        sArr[92] = 30641;
        sArr[93] = 22960;
        sArr[94] = -7803;
        sArr[95] = -8313;
        sArr[96] = -22870;
        sArr[97] = 17538;
        sArr[98] = -29259;
        sArr[99] = 14398;
        sArr[100] = 29783;
        sArr[101] = 22575;
        sArr[102] = 30258;
        sArr[103] = -23953;
        sArr[104] = 1560;
        sArr[105] = -22324;
        sArr[106] = -21524;
        sArr[107] = 19013;
        sArr[108] = 4038;
        sArr[109] = 6606;
        sArr[110] = 29093;
        sArr[111] = 3989;
        sArr[112] = 17954;
        sArr[113] = -4908;
        sArr[114] = -2732;
        sArr[115] = -14119;
        sArr[116] = 5338;
        sArr[117] = 16588;
        sArr[118] = 21934;
        sArr[119] = 4872;
        sArr[120] = -28850;
        sArr[121] = -32687;
        sArr[122] = -25783;
        sArr[123] = 759;
        sArr[124] = 18310;
        sArr[125] = 18814;
        sArr[126] = -17961;
        sArr[127] = 12247;
        sArr[128] = -22788;
        sArr[129] = -6969;
        sArr[130] = 21859;
        sArr[131] = 26825;
        sArr[132] = 5322;
        sArr[133] = -30498;
        sArr[134] = -6753;
        sArr[135] = 19084;
        sArr[136] = 20179;
        sArr[137] = -3961;
        sArr[138] = 4903;
        sArr[139] = -5378;
        sArr[140] = -28792;
        sArr[141] = -13909;
        sArr[142] = 16863;
        sArr[143] = 20373;
        sArr[144] = -14693;
        sArr[145] = -8955;
        sArr[146] = 9568;
        sArr[147] = -12122;
        sArr[148] = 7344;
        sArr[149] = -7992;
        sArr[150] = 17797;
        sArr[151] = 712;
        sArr[152] = 30420;
        sArr[153] = -32643;
        sArr[154] = -11475;
        sArr[155] = 17154;
        sArr[156] = 1887;
        sArr[157] = -18093;
        sArr[158] = 6583;
        sArr[159] = 24499;
        sArr[160] = -26936;
        sArr[161] = 17700;
        sArr[162] = -23182;
        sArr[163] = 20632;
        sArr[164] = -4966;
        sArr[165] = 26846;
        sArr[166] = -649;
        sArr[167] = -32042;
        sArr[168] = 3745;
        sArr[169] = -24563;
        sArr[170] = -1146;
        sArr[171] = 17101;
        sArr[172] = -24739;
        sArr[173] = -5764;
        sArr[174] = 8751;
        sArr[175] = -4021;
        sArr[176] = 24298;
        sArr[177] = 31884;
        sArr[178] = 23852;
        sArr[179] = 20737;
        sArr[180] = -19182;
        sArr[181] = 2310;
        sArr[182] = 9573;
        sArr[183] = 23289;
        sArr[184] = 3773;
        sArr[185] = 30745;
        sArr[186] = 31620;
        sArr[187] = -11559;
        sArr[188] = -28875;
        sArr[189] = -30394;
        sArr[190] = 21003;
        sArr[191] = -6176;
        sArr[192] = 26380;
        sArr[193] = 13470;
        sArr[194] = 23867;
        sArr[195] = -1758;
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
