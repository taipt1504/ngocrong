package org.microemu.app.ui.swing;

import emu.cK968;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import org.microemu.app.Main;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/SleepGlassPane.class */
public class SleepGlassPane extends JPanel {
    public final /* synthetic */ Main mainFrame;
    public final /* synthetic */ JLabel lblCpuRam;
    public final /* synthetic */ JLabel lblMessage;
    public final /* synthetic */ JLabel lblSubText;
    private static short[] fD = new short[122];

    public void updateCpuRam(String llllllIlIlIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (this.lblCpuRam == null || llllllIlIlIllll == null) {
                return;
            }
            this.lblCpuRam.setText(llllllIlIlIllll);
        }
    }

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    public SleepGlassPane(final Main llllllIlIlllIIl) {
        this.mainFrame = llllllIlIlllIIl;
        setOpaque(((cK968.K[11] + 249) ^ 885) - 790947334);
        setBackground(Color.BLACK);
        setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = cK968.K[4] ^ 903688166;
        gridBagConstraints.gridy = ((cK968.K[4] + 520) ^ 94) - 903688624;
        gridBagConstraints.insets = new Insets(cK968.K[14] - 586648932, cK968.K[5] - 1168746783, cK968.K[4] - 903688158, cK968.K[7] ^ 249687413);
        gridBagConstraints.anchor = ((cK968.K[12] ^ 401) + 864) ^ 1055414149;
        this.lblMessage = new JLabel(mS(((cK968.K[6] + 244) ^ 242) - 368121914, ((cK968.K[6] + 388) ^ 247) - 368122240, (-1518142662) + cK968.K[9]), cK968.K[3] ^ 954838593);
        this.lblMessage.setFont(new Font(mS(cK968.K[13] - 570463728, ((cK968.K[2] + 714) ^ 165) - 1318589265, cK968.K[12] ^ 1055455747), cK968.K[9] - 1518186690, ((cK968.K[9] ^ 808) + 936) ^ 1518188418));
        this.lblMessage.setForeground(new Color(((cK968.K[0] + 194) ^ 441) - 1240755327, (-570463540) + cK968.K[13], cK968.K[6] ^ 368121633));
        add(this.lblMessage, gridBagConstraints);
        gridBagConstraints.gridy = ((cK968.K[15] ^ 262) + 4) ^ 503729718;
        gridBagConstraints.insets = new Insets(((cK968.K[7] ^ 553) + 602) ^ 249688484, ((cK968.K[15] ^ 799) + 720) ^ 503729906, ((cK968.K[10] ^ 391) + 502) ^ 221372089, ((cK968.K[5] ^ 574) + 734) ^ 1168748031);
        this.lblCpuRam = new JLabel(mS(cK968.K[7] ^ 249687368, ((cK968.K[7] + 201) ^ 595) - 249687034, cK968.K[13] - 570422517), ((cK968.K[2] + 110) ^ 745) - 1318589311);
        this.lblCpuRam.setFont(new Font(mS(((cK968.K[7] ^ 748) + 697) ^ 249688677, cK968.K[3] ^ 954838599, ((cK968.K[2] + 230) ^ 977) - 1318543906), ((cK968.K[7] + 871) ^ 141) - 249688168, ((cK968.K[10] ^ 984) + 912) ^ 221372966));
        this.lblCpuRam.setForeground(new Color((-1168746791) + cK968.K[5], cK968.K[9] - 1518186471, ((cK968.K[5] ^ 598) + 452) ^ 1168747959));
        add(this.lblCpuRam, gridBagConstraints);
        gridBagConstraints.gridy = cK968.K[12] ^ 1055413692;
        gridBagConstraints.insets = new Insets(cK968.K[9] ^ 1518186695, ((cK968.K[5] ^ 247) + 229) ^ 1168747197, ((cK968.K[14] + 653) ^ 333) - 586649260, ((cK968.K[12] + 434) ^ 403) - 1055413979);
        this.lblSubText = new JLabel(mS(cK968.K[7] - 249687341, cK968.K[4] - 903688124, ((cK968.K[8] + 526) ^ 443) - 406569229), ((cK968.K[2] + 374) ^ 28) - 1318589058);
        this.lblSubText.setFont(new Font(mS(((cK968.K[0] + 905) ^ 804) - 1240755288, ((cK968.K[7] + 448) ^ 742) - 249687509, cK968.K[6] ^ 368162921), cK968.K[15] ^ 503729973, ((cK968.K[6] ^ 601) + 152) ^ 368121385));
        this.lblSubText.setForeground(new Color((-1055413564) + cK968.K[12], (-586648805) + cK968.K[14], cK968.K[9] ^ 1518186581));
        add(this.lblSubText, gridBagConstraints);
        setFocusable(cK968.K[15] ^ 503729972);
        MouseAdapter llllllIlIllIlll = new MouseAdapter() { // from class: org.microemu.app.ui.swing.SleepGlassPane.1
            public void mousePressed(MouseEvent mouseEvent) {
                int i = cK968.K[0];
                if (((i * (i + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                } else {
                    llllllIlIlllIIl.wakeUpFromSleep();
                }
            }
        };
        addMouseListener(llllllIlIllIlll);
        addMouseMotionListener(llllllIlIllIlll);
        addKeyListener(new KeyAdapter() { // from class: org.microemu.app.ui.swing.SleepGlassPane.2
            public void keyPressed(KeyEvent keyEvent) {
                int i = cK968.K[0];
                if (((i * (i + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                } else {
                    llllllIlIlllIIl.wakeUpFromSleep();
                }
            }
        });
    }

    public void paintComponent(Graphics llllllIlIlIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        llllllIlIlIlIIl.setColor(Color.BLACK);
        llllllIlIlIlIIl.fillRect(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166, getWidth(), getHeight());
        super.paintComponent(llllllIlIlIlIIl);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 7882;
        sArr[1] = -13178;
        sArr[2] = -25085;
        sArr[3] = 22586;
        sArr[4] = -17325;
        sArr[5] = -28565;
        sArr[6] = 30246;
        sArr[7] = 23143;
        sArr[8] = 11847;
        sArr[9] = -28632;
        sArr[10] = 15258;
        sArr[11] = 23151;
        sArr[12] = 10233;
        sArr[13] = 6684;
        sArr[14] = 6485;
        sArr[15] = -24721;
        sArr[16] = -14836;
        sArr[17] = -31572;
        sArr[18] = 1557;
        sArr[19] = 22568;
        sArr[20] = 25667;
        sArr[21] = 6271;
        sArr[22] = -10730;
        sArr[23] = -15751;
        sArr[24] = -6569;
        sArr[25] = 14604;
        sArr[26] = 938;
        sArr[27] = -25983;
        sArr[28] = 22537;
        sArr[29] = 12667;
        sArr[30] = 14690;
        sArr[31] = 24416;
        sArr[32] = -18922;
        sArr[33] = -23392;
        sArr[34] = -25310;
        sArr[35] = 30999;
        sArr[36] = 27954;
        sArr[37] = 125;
        sArr[38] = 7561;
        sArr[39] = 15176;
        sArr[40] = 13904;
        sArr[41] = -4081;
        sArr[42] = -25731;
        sArr[43] = 25296;
        sArr[44] = 30552;
        sArr[45] = 4473;
        sArr[46] = 12850;
        sArr[47] = -6394;
        sArr[48] = 15914;
        sArr[49] = -15232;
        sArr[50] = -4815;
        sArr[51] = -22236;
        sArr[52] = -705;
        sArr[53] = 28738;
        sArr[54] = 28099;
        sArr[55] = 636;
        sArr[56] = 32341;
        sArr[57] = 10430;
        sArr[58] = -21466;
        sArr[59] = -25989;
        sArr[60] = 28695;
        sArr[61] = -15968;
        sArr[62] = 27013;
        sArr[63] = 20355;
        sArr[64] = 11929;
        sArr[65] = -5056;
        sArr[66] = -31265;
        sArr[67] = -8012;
        sArr[68] = 27845;
        sArr[69] = 14416;
        sArr[70] = 28083;
        sArr[71] = -21878;
        sArr[72] = 18017;
        sArr[73] = -18228;
        sArr[74] = -21449;
        sArr[75] = 4746;
        sArr[76] = 28686;
        sArr[77] = -5743;
        sArr[78] = -32427;
        sArr[79] = 16243;
        sArr[80] = -16813;
        sArr[81] = 29752;
        sArr[82] = -8855;
        sArr[83] = 20590;
        sArr[84] = -5002;
        sArr[85] = -18230;
        sArr[86] = -6698;
        sArr[87] = 29355;
        sArr[88] = -4583;
        sArr[89] = -14250;
        sArr[90] = -31764;
        sArr[91] = -11707;
        sArr[92] = -16441;
        sArr[93] = -17970;
        sArr[94] = 23024;
        sArr[95] = 16288;
        sArr[96] = 9761;
        sArr[97] = -15259;
        sArr[98] = -16931;
        sArr[99] = -24487;
        sArr[100] = -9108;
        sArr[101] = -4018;
        sArr[102] = 1609;
        sArr[103] = -11652;
        sArr[104] = 16028;
        sArr[105] = -16167;
        sArr[106] = -25667;
        sArr[107] = 21136;
        sArr[108] = -4067;
        sArr[109] = 31295;
        sArr[110] = -28300;
        sArr[111] = -4208;
        sArr[112] = -22991;
        sArr[113] = 29781;
        sArr[114] = 24050;
        sArr[115] = 22779;
        sArr[116] = -15268;
        sArr[117] = 28766;
        sArr[118] = 28206;
        sArr[119] = 6949;
        sArr[120] = -10632;
        sArr[121] = 2281;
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
