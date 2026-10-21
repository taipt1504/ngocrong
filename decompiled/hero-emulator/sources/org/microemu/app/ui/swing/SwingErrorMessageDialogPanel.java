package org.microemu.app.ui.swing;

import emu.cK968;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.io.PrintWriter;
import java.io.StringWriter;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.UIManager;
import org.microemu.app.ui.MessageListener;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/SwingErrorMessageDialogPanel.class */
public class SwingErrorMessageDialogPanel extends SwingDialogPanel implements MessageListener {
    public /* synthetic */ JLabel e;
    public /* synthetic */ JTextArea f;
    public /* synthetic */ Frame c;
    public /* synthetic */ JScrollPane g;
    public /* synthetic */ JLabel d;
    private static short[] fD = new short[68];

    /* JADX WARN: Multi-variable type inference failed */
    public SwingErrorMessageDialogPanel(Frame lIIllllIIIIIIII) {
        this.c = lIIllllIIIIIIII;
        setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.ipadx = ((cK968.K[11] + 249) ^ 885) - 790947325;
        gridBagConstraints.ipady = cK968.K[4] ^ 903688172;
        gridBagConstraints.gridx = ((cK968.K[4] + 520) ^ 94) - 903688624;
        gridBagConstraints.gridy = cK968.K[14] - 586648940;
        this.d = new JLabel();
        add(this.d, gridBagConstraints);
        gridBagConstraints.gridx = cK968.K[5] - 1168746790;
        gridBagConstraints.gridy = cK968.K[4] - 903688166;
        gridBagConstraints.weightx = 1.0d;
        this.e = new JLabel();
        add(this.e, gridBagConstraints);
        this.f = new JTextArea();
        this.f.setEditable(cK968.K[7] ^ 249687421);
        this.g = new JScrollPane(this.f);
        this.g.setPreferredSize(new Dimension(((cK968.K[12] ^ 401) + 864) ^ 1055414133, ((cK968.K[6] + 244) ^ 242) - 368121664));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.microemu.app.ui.MessageListener
    public void showMessage(int lIIlllIllllIIIl, String lIIlllIllllIIII, String lIIlllIlllIllll, Throwable lIIlllIlllIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        switch (lIIlllIllllIIIl) {
            case 0:
                this.d.setIcon(UIManager.getIcon(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688178, ((cK968.K[4] + 520) ^ 94) - 903645108)));
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 2:
                this.d.setIcon(UIManager.getIcon(mS(cK968.K[14] - 586648920, cK968.K[5] - 1168746769, cK968.K[4] - 903644128)));
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            default:
                this.d.setIcon(UIManager.getIcon(mS(cK968.K[7] ^ 249687383, ((cK968.K[12] ^ 401) + 864) ^ 1055414165, ((cK968.K[6] + 244) ^ 242) - 368080826)));
                break;
        }
        this.e.setText(lIIlllIlllIllll);
        if (lIIlllIlllIlllI != null) {
            StringWriter lIIlllIllllIlII = new StringWriter();
            lIIlllIlllIlllI.printStackTrace(new PrintWriter(lIIlllIllllIlII));
            this.f.setText(lIIlllIllllIlII.toString());
            this.f.setCaretPosition(((cK968.K[6] + 388) ^ 247) - 368122287);
            GridBagConstraints lIIlllIllllIIll = new GridBagConstraints();
            lIIlllIllllIIll.fill = (-1518186690) + cK968.K[9];
            lIIlllIllllIIll.gridx = cK968.K[3] ^ 954838593;
            lIIlllIllllIIll.gridy = cK968.K[13] - 570463774;
            lIIlllIllllIIll.gridwidth = ((cK968.K[2] + 714) ^ 165) - 1318589269;
            lIIlllIllllIIll.weightx = 1.0d;
            lIIlllIllllIIll.weighty = 1.0d;
            add(this.g, lIIlllIllllIIll);
        }
        SwingDialogWindow.show(this.c, lIIlllIllllIIII, this, cK968.K[12] ^ 1055413694);
        if (lIIlllIlllIlllI != null) {
            remove(this.g);
        }
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 20013;
        sArr[1] = 1110;
        sArr[2] = 13813;
        sArr[3] = -30646;
        sArr[4] = -29597;
        sArr[5] = -4001;
        sArr[6] = -27081;
        sArr[7] = 19097;
        sArr[8] = 18039;
        sArr[9] = -22294;
        sArr[10] = -7220;
        sArr[11] = 27297;
        sArr[12] = -6103;
        sArr[13] = 4656;
        sArr[14] = 27011;
        sArr[15] = 22399;
        sArr[16] = -451;
        sArr[17] = 7302;
        sArr[18] = 28165;
        sArr[19] = 12346;
        sArr[20] = 31773;
        sArr[21] = -28616;
        sArr[22] = 9721;
        sArr[23] = -17870;
        sArr[24] = -392;
        sArr[25] = 24865;
        sArr[26] = -31780;
        sArr[27] = 15009;
        sArr[28] = 30665;
        sArr[29] = 14824;
        sArr[30] = -3811;
        sArr[31] = -12489;
        sArr[32] = 3644;
        sArr[33] = 1206;
        sArr[34] = -2507;
        sArr[35] = -1926;
        sArr[36] = -3053;
        sArr[37] = -22457;
        sArr[38] = 19943;
        sArr[39] = 27201;
        sArr[40] = 32391;
        sArr[41] = -7886;
        sArr[42] = 31724;
        sArr[43] = -19919;
        sArr[44] = -22587;
        sArr[45] = 23004;
        sArr[46] = -1629;
        sArr[47] = 1971;
        sArr[48] = -31047;
        sArr[49] = -25490;
        sArr[50] = -2687;
        sArr[51] = -26486;
        sArr[52] = -2931;
        sArr[53] = -10133;
        sArr[54] = 30182;
        sArr[55] = 17081;
        sArr[56] = 32383;
        sArr[57] = 242;
        sArr[58] = -5126;
        sArr[59] = -17855;
        sArr[60] = 10197;
        sArr[61] = -9780;
        sArr[62] = 31155;
        sArr[63] = -30813;
        sArr[64] = -12599;
        sArr[65] = 3166;
        sArr[66] = 32145;
        sArr[67] = 16506;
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
