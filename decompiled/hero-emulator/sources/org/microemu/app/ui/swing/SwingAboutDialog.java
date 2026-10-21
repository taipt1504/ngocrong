package org.microemu.app.ui.swing;

import emu.cK968;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Toolkit;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import org.microemu.app.Main;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/SwingAboutDialog.class */
public class SwingAboutDialog extends SwingDialogPanel {
    public /* synthetic */ JLabel d;
    public /* synthetic */ JLabel c;
    private static short[] fD = new short[71];

    public SwingAboutDialog() throws Throwable {
        setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.ipadx = ((cK968.K[11] + 249) ^ 885) - 790947325;
        gridBagConstraints.ipady = cK968.K[4] ^ 903688172;
        gridBagConstraints.gridx = ((cK968.K[4] + 520) ^ 94) - 903688624;
        gridBagConstraints.gridy = cK968.K[14] - 586648940;
        this.c = new JLabel();
        add(this.c, gridBagConstraints);
        this.c.setIcon(new ImageIcon(Toolkit.getDefaultToolkit().getImage(Main.class.getResource(mS(cK968.K[5] - 1168746791, cK968.K[4] - 903688144, cK968.K[7] ^ 249644127)))));
        gridBagConstraints.gridx = ((cK968.K[12] ^ 401) + 864) ^ 1055414158;
        gridBagConstraints.gridy = ((cK968.K[6] + 244) ^ 242) - 368121914;
        gridBagConstraints.weightx = 1.0d;
        gridBagConstraints.gridwidth = ((cK968.K[6] + 388) ^ 247) - 368122287;
        this.d = new JLabel(Main.TITLE);
        this.d.setFont(new Font(mS((-1518186669) + cK968.K[9], cK968.K[3] ^ 954838598, cK968.K[13] - 570419948), ((cK968.K[2] + 714) ^ 165) - 1318589270, cK968.K[12] ^ 1055413676));
        add(this.d, gridBagConstraints);
        gridBagConstraints.gridy = cK968.K[9] - 1518186690;
        gridBagConstraints.weightx = 0.0d;
        gridBagConstraints.gridwidth = ((cK968.K[9] ^ 808) + 936) ^ 1518188435;
        gridBagConstraints.anchor = ((cK968.K[0] + 194) ^ 441) - 1240755540;
        add(new JLabel(mS((-570463746) + cK968.K[13], cK968.K[6] ^ 368121818, ((cK968.K[15] ^ 262) + 4) ^ 503767948)), gridBagConstraints);
        gridBagConstraints.gridy = ((cK968.K[7] ^ 553) + 602) ^ 249688492;
        gridBagConstraints.weightx = 0.0d;
        gridBagConstraints.gridwidth = ((cK968.K[15] ^ 799) + 720) ^ 503729914;
        gridBagConstraints.anchor = ((cK968.K[10] ^ 391) + 502) ^ 221372076;
        add(new JLabel(Main.ABOUT), gridBagConstraints);
        gridBagConstraints.gridy = ((cK968.K[5] ^ 574) + 734) ^ 1168748020;
        gridBagConstraints.weightx = 0.0d;
        gridBagConstraints.gridwidth = cK968.K[7] ^ 249687421;
        add(new JLabel(mS(((cK968.K[7] + 201) ^ 595) - 249687018, cK968.K[13] - 570463747, ((cK968.K[2] + 110) ^ 745) - 1318548148)), gridBagConstraints);
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -16856;
        sArr[1] = 11360;
        sArr[2] = -10789;
        sArr[3] = -14239;
        sArr[4] = -17306;
        sArr[5] = -18360;
        sArr[6] = 3649;
        sArr[7] = 10882;
        sArr[8] = -10640;
        sArr[9] = -22303;
        sArr[10] = -5163;
        sArr[11] = 6810;
        sArr[12] = -4050;
        sArr[13] = 10789;
        sArr[14] = -30324;
        sArr[15] = 12168;
        sArr[16] = 15931;
        sArr[17] = -23475;
        sArr[18] = -18964;
        sArr[19] = -4015;
        sArr[20] = 13396;
        sArr[21] = 26712;
        sArr[22] = 7653;
        sArr[23] = 21055;
        sArr[24] = 11925;
        sArr[25] = -28416;
        sArr[26] = -11288;
        sArr[27] = -9537;
        sArr[28] = 16447;
        sArr[29] = -28193;
        sArr[30] = -26349;
        sArr[31] = -2257;
        sArr[32] = -29126;
        sArr[33] = -21348;
        sArr[34] = -29127;
        sArr[35] = -12208;
        sArr[36] = 17509;
        sArr[37] = -24515;
        sArr[38] = -16938;
        sArr[39] = 4663;
        sArr[40] = -27007;
        sArr[41] = 4402;
        sArr[42] = -3118;
        sArr[43] = -30169;
        sArr[44] = -8266;
        sArr[45] = 12757;
        sArr[46] = -5752;
        sArr[47] = 1956;
        sArr[48] = -20823;
        sArr[49] = 19555;
        sArr[50] = 9698;
        sArr[51] = -20353;
        sArr[52] = 9342;
        sArr[53] = 28786;
        sArr[54] = -16940;
        sArr[55] = 23215;
        sArr[56] = 26225;
        sArr[57] = 24802;
        sArr[58] = 25690;
        sArr[59] = -32201;
        sArr[60] = -26681;
        sArr[61] = 12736;
        sArr[62] = -7784;
        sArr[63] = -8293;
        sArr[64] = 5818;
        sArr[65] = -13232;
        sArr[66] = -6673;
        sArr[67] = -12179;
        sArr[68] = -29585;
        sArr[69] = 8303;
        sArr[70] = 24004;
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
