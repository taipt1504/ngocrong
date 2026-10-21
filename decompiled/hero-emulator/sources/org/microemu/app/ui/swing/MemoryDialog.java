package org.microemu.app.ui.swing;

import emu.cK968;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.util.MemoryManager;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/MemoryDialog.class */
public class MemoryDialog extends JDialog implements MemoryManager.MemoryListener {
    public /* synthetic */ SimpleDateFormat dateFormat;
    public /* synthetic */ JLabel lblCurrentCpu;
    public /* synthetic */ JCheckBox chkAutoClean;
    public /* synthetic */ Main main;
    public /* synthetic */ JTextField txtThreshold;
    public /* synthetic */ JLabel lblLastClean;
    public /* synthetic */ JLabel lblCurrentRam;
    public /* synthetic */ JTextField txtInterval;
    private static short[] fD = new short[513];

    public void loadValues() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        MemoryManager lIIIIlIIllllIlI = MemoryManager.getInstance();
        this.chkAutoClean.setSelected(lIIIIlIIllllIlI.isAutoClean());
        this.txtThreshold.setText(String.valueOf(lIIIIlIIllllIlI.getThresholdMB()));
        this.txtInterval.setText(String.valueOf(lIIIIlIIllllIlI.getIntervalMs()));
        updateMemoryDisplay();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void saveValues() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            int lIIIIlIIllIlllI = Integer.parseInt(this.txtThreshold.getText().trim());
            if (lIIIIlIIllIlllI < 0) {
                throw new NumberFormatException();
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            try {
                long j = Long.parseLong(this.txtInterval.getText().trim());
                if (j < 0) {
                    throw new NumberFormatException();
                }
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                MemoryManager lIIIIlIIllIIlll = MemoryManager.getInstance();
                lIIIIlIIllIIlll.setAutoClean(this.chkAutoClean.isSelected());
                lIIIIlIIllIIlll.setThresholdMB(lIIIIlIIllIlllI);
                lIIIIlIIllIIlll.setIntervalMs(j);
                Config.saveMemoryConfig();
                lIIIIlIIllIIlll.removeListener(this);
                setVisible(cK968.K[12] ^ 1055413694);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, mS(((cK968.K[12] ^ 401) + 864) ^ 1055414214, ((cK968.K[6] + 244) ^ 242) - 368121849, ((cK968.K[6] + 388) ^ 247) - 368079311), mS((-1518186631) + cK968.K[9], cK968.K[3] ^ 954838604, cK968.K[13] - 570422524), ((cK968.K[2] + 714) ^ 165) - 1318589271);
                this.txtInterval.requestFocus();
            }
        } catch (NumberFormatException e2) {
            JOptionPane.showMessageDialog(this, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688154, ((cK968.K[4] + 520) ^ 94) - 903644348), mS(cK968.K[14] - 586648880, cK968.K[5] - 1168746778, cK968.K[4] - 903646915), cK968.K[7] ^ 249687421);
            this.txtThreshold.requestFocus();
        }
    }

    public void updateMemoryDisplay() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Runtime lIIIIlIIlIllIll = Runtime.getRuntime();
        double processCpu = MemoryManager.getInstance().getProcessCpu();
        long lIIIIlIIlIllIIl = (lIIIIlIIlIllIll.totalMemory() - lIIIIlIIlIllIll.freeMemory()) / 1048576;
        long lIIIIlIIlIlIIlI = lIIIIlIIlIllIll.totalMemory() / 1048576;
        long lIIIIlIIlIlIlll = lIIIIlIIlIllIll.maxMemory() / 1048576;
        onMemoryUpdate(processCpu, lIIIIlIIlIllIIl, lIIIIlIIlIlIIlI, lIIIIlIIlIlIlll);
    }

    public void setVisible(boolean lIIIIlIIIlllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIIIlIIIlllIll) {
            loadValues();
            MemoryManager.getInstance().addListener(this);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            MemoryManager.getInstance().removeListener(this);
        }
        super.setVisible(lIIIIlIIIlllIll);
    }

    public void initComponents() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        JPanel lIIIIlIlIIllIll = new JPanel(new BorderLayout(((cK968.K[11] + 249) ^ 885) - 790947325, cK968.K[4] ^ 903688172));
        lIIIIlIlIIllIll.setBorder(BorderFactory.createEmptyBorder(((cK968.K[4] + 520) ^ 94) - 903688612, cK968.K[14] - 586648926, cK968.K[5] - 1168746779, cK968.K[4] - 903688152));
        JPanel lIIIIlIlIIllIII = new JPanel(new GridBagLayout());
        lIIIIlIlIIllIII.setBorder(BorderFactory.createTitledBorder(mS(cK968.K[7] ^ 249687543, ((cK968.K[12] ^ 401) + 864) ^ 1055414168, ((cK968.K[6] + 244) ^ 242) - 368073491)));
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.insets = new Insets(((cK968.K[6] + 388) ^ 247) - 368122281, (-1518186683) + cK968.K[9], cK968.K[3] ^ 954838599, cK968.K[13] - 570463767);
        gridBagConstraints.fill = ((cK968.K[2] + 714) ^ 165) - 1318589269;
        this.chkAutoClean = new JCheckBox(mS(cK968.K[12] ^ 1055413535, cK968.K[9] - 1518186665, ((cK968.K[9] ^ 808) + 936) ^ 1518143008));
        gridBagConstraints.gridx = ((cK968.K[0] + 194) ^ 441) - 1240755557;
        gridBagConstraints.gridy = (-570463775) + cK968.K[13];
        gridBagConstraints.gridwidth = cK968.K[6] ^ 368121814;
        gridBagConstraints.anchor = ((cK968.K[15] ^ 262) + 4) ^ 503729702;
        lIIIIlIlIIllIII.add(this.chkAutoClean, gridBagConstraints);
        gridBagConstraints.gridx = ((cK968.K[7] ^ 553) + 602) ^ 249688494;
        gridBagConstraints.gridy = ((cK968.K[15] ^ 799) + 720) ^ 503729915;
        gridBagConstraints.gridwidth = ((cK968.K[10] ^ 391) + 502) ^ 221372092;
        gridBagConstraints.weightx = 0.0d;
        lIIIIlIlIIllIII.add(new JLabel(mS(((cK968.K[5] ^ 574) + 734) ^ 1168747852, cK968.K[7] ^ 249687388, ((cK968.K[7] + 201) ^ 595) - 249640475)), gridBagConstraints);
        this.txtThreshold = new JTextField(cK968.K[13] - 570463765);
        gridBagConstraints.gridx = ((cK968.K[2] + 110) ^ 745) - 1318589310;
        gridBagConstraints.gridy = ((cK968.K[7] ^ 748) + 697) ^ 249688651;
        gridBagConstraints.weightx = 1.0d;
        lIIIIlIlIIllIII.add(this.txtThreshold, gridBagConstraints);
        gridBagConstraints.gridx = cK968.K[3] ^ 954838593;
        gridBagConstraints.gridy = ((cK968.K[2] + 230) ^ 977) - 1318588893;
        gridBagConstraints.weightx = 0.0d;
        lIIIIlIlIIllIII.add(new JLabel(mS(((cK968.K[7] + 871) ^ 141) - 249687949, ((cK968.K[10] ^ 984) + 912) ^ 221372983, (-1168711310) + cK968.K[5])), gridBagConstraints);
        this.txtInterval = new JTextField(cK968.K[9] - 1518186681);
        gridBagConstraints.gridx = ((cK968.K[5] ^ 598) + 452) ^ 1168747828;
        gridBagConstraints.gridy = cK968.K[12] ^ 1055413692;
        gridBagConstraints.weightx = 1.0d;
        lIIIIlIlIIllIII.add(this.txtInterval, gridBagConstraints);
        JPanel lIIIIlIlIIlIlII = new JPanel(new GridBagLayout());
        lIIIIlIlIIlIlII.setBorder(BorderFactory.createTitledBorder(mS(cK968.K[9] ^ 1518186552, ((cK968.K[5] ^ 247) + 229) ^ 1168747176, ((cK968.K[14] + 653) ^ 333) - 586612678)));
        GridBagConstraints lIIIIlIlIIlIIlI = new GridBagConstraints();
        lIIIIlIlIIlIIlI.insets = new Insets(((cK968.K[12] + 434) ^ 403) - 1055413982, cK968.K[7] - 249687413, cK968.K[4] - 903688161, ((cK968.K[8] + 526) ^ 443) - 406611763);
        lIIIIlIlIIlIIlI.anchor = ((cK968.K[2] + 374) ^ 28) - 1318589041;
        lIIIIlIlIIlIIlI.fill = ((cK968.K[0] + 905) ^ 804) - 1240755333;
        lIIIIlIlIIlIIlI.weightx = 1.0d;
        this.lblCurrentCpu = new JLabel(mS(((cK968.K[7] + 448) ^ 742) - 249687235, cK968.K[6] ^ 368121799, cK968.K[15] ^ 503762516));
        lIIIIlIlIIlIIlI.gridx = ((cK968.K[6] ^ 601) + 152) ^ 368121381;
        lIIIIlIlIIlIIlI.gridy = (-1055413694) + cK968.K[12];
        lIIIIlIlIIlIlII.add(this.lblCurrentCpu, lIIIIlIlIIlIIlI);
        this.lblCurrentRam = new JLabel(mS((-586648641) + cK968.K[14], cK968.K[9] ^ 1518186712, cK968.K[15] ^ 503761549));
        lIIIIlIlIIlIIlI.gridx = ((cK968.K[1] ^ 30) + 292) ^ 740172921;
        lIIIIlIlIIlIIlI.gridy = ((cK968.K[4] ^ 742) + 309) ^ 903687732;
        lIIIIlIlIIlIlII.add(this.lblCurrentRam, lIIIIlIlIIlIIlI);
        this.lblLastClean = new JLabel(mS((-1168746465) + cK968.K[5], (-368121780) + cK968.K[6], cK968.K[5] - 1168707369));
        lIIIIlIlIIlIIlI.gridx = ((cK968.K[5] ^ 211) + 1000) ^ 1168747996;
        lIIIIlIlIIlIIlI.gridy = cK968.K[1] ^ 740172617;
        lIIIIlIlIIlIlII.add(this.lblLastClean, lIIIIlIlIIlIIlI);
        JPanel lIIIIlIlIIlIIIl = new JPanel(new BorderLayout(cK968.K[11] ^ 790946937, (-1318588704) + cK968.K[2]));
        lIIIIlIlIIlIIIl.add(lIIIIlIlIIllIII, mS(((cK968.K[12] + 867) ^ 979) - 1055414668, ((cK968.K[1] ^ 190) + 944) ^ 740173728, ((cK968.K[8] ^ 210) + 669) ^ 406649760));
        lIIIIlIlIIlIIIl.add(lIIIIlIlIIlIlII, mS(((cK968.K[15] + 270) ^ 378) - 503730126, (-1168746785) + cK968.K[5], cK968.K[0] ^ 1240789107));
        lIIIIlIlIIllIll.add(lIIIIlIlIIlIIIl, mS(((cK968.K[12] + 489) ^ 949) - 1055412903, cK968.K[13] ^ 570463769, (-1518146650) + cK968.K[9]));
        JPanel lIIIIlIlIIlIIII = new JPanel(new FlowLayout(((cK968.K[11] + 676) ^ 182) - 790947753, ((cK968.K[1] + 674) ^ 554) - 740173759, ((cK968.K[14] + 175) ^ 988) - 586649027));
        JButton jButton = new JButton(mS(cK968.K[6] - 368121443, cK968.K[14] - 586648928, ((cK968.K[13] ^ 588) + 511) ^ 570427627));
        jButton.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.MemoryDialog.2
            private static short[] fD = new short[111];

            public void actionPerformed(ActionEvent actionEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                }
                long jCleanMemory = MemoryManager.getInstance().cleanMemory();
                MemoryDialog.access$100(MemoryDialog.this).setText(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688180, ((cK968.K[4] + 520) ^ 94) - 903645146) + MemoryDialog.access$000(MemoryDialog.this).format(new Date()) + mS(cK968.K[14] - 586648922, cK968.K[5] - 1168746774, cK968.K[4] - 903644297) + jCleanMemory + mS(cK968.K[7] ^ 249687390, ((cK968.K[12] ^ 401) + 864) ^ 1055414155, ((cK968.K[6] + 244) ^ 242) - 368077407));
                JOptionPane.showMessageDialog(MemoryDialog.this, mS(((cK968.K[6] + 388) ^ 247) - 368122248, (-1518186637) + cK968.K[9], cK968.K[3] ^ 954797924) + jCleanMemory + mS(cK968.K[13] - 570463682, ((cK968.K[2] + 714) ^ 165) - 1318589262, cK968.K[12] ^ 1055453986), mS(cK968.K[9] - 1518186589, ((cK968.K[9] ^ 808) + 936) ^ 1518188442, ((cK968.K[0] + 194) ^ 441) - 1240712572), (-570463774) + cK968.K[13]);
            }

            static {
                mS_i0(fD);
            }

            private static void mS_i0(short[] sArr) {
                sArr[0] = 1580;
                sArr[1] = -13139;
                sArr[2] = -27148;
                sArr[3] = -28599;
                sArr[4] = -31646;
                sArr[5] = -9939;
                sArr[6] = 22071;
                sArr[7] = -28006;
                sArr[8] = -8586;
                sArr[9] = 18481;
                sArr[10] = 5067;
                sArr[11] = -27998;
                sArr[12] = -10200;
                sArr[13] = -3543;
                sArr[14] = 2576;
                sArr[15] = 14210;
                sArr[16] = 13887;
                sArr[17] = 29777;
                sArr[18] = -21038;
                sArr[19] = -22475;
                sArr[20] = 27717;
                sArr[21] = -4038;
                sArr[22] = 28181;
                sArr[23] = 4728;
                sArr[24] = 26254;
                sArr[25] = -20371;
                sArr[26] = -7285;
                sArr[27] = 27214;
                sArr[28] = -4124;
                sArr[29] = 10749;
                sArr[30] = 28990;
                sArr[31] = 24414;
                sArr[32] = -27047;
                sArr[33] = 11469;
                sArr[34] = -8736;
                sArr[35] = -12259;
                sArr[36] = -29665;
                sArr[37] = -8107;
                sArr[38] = 11765;
                sArr[39] = 17002;
                sArr[40] = -20933;
                sArr[41] = 166;
                sArr[42] = 21516;
                sArr[43] = -17823;
                sArr[44] = -2075;
                sArr[45] = 29195;
                sArr[46] = -28224;
                sArr[47] = -6294;
                sArr[48] = 30335;
                sArr[49] = -31703;
                sArr[50] = -6720;
                sArr[51] = -32615;
                sArr[52] = -2900;
                sArr[53] = -24406;
                sArr[54] = 32186;
                sArr[55] = 12912;
                sArr[56] = 13896;
                sArr[57] = -24391;
                sArr[58] = 23339;
                sArr[59] = -15760;
                sArr[60] = 30706;
                sArr[61] = -28165;
                sArr[62] = -9763;
                sArr[63] = -14504;
                sArr[64] = -14769;
                sArr[65] = 17493;
                sArr[66] = -12925;
                sArr[67] = 16523;
                sArr[68] = -15206;
                sArr[69] = 182;
                sArr[70] = -27149;
                sArr[71] = 576;
                sArr[72] = 11802;
                sArr[73] = 2249;
                sArr[74] = 5095;
                sArr[75] = -24000;
                sArr[76] = -28732;
                sArr[77] = 14828;
                sArr[78] = -26209;
                sArr[79] = 5974;
                sArr[80] = 3679;
                sArr[81] = -13246;
                sArr[82] = -29323;
                sArr[83] = -30602;
                sArr[84] = -2933;
                sArr[85] = 205;
                sArr[86] = 21990;
                sArr[87] = -9637;
                sArr[88] = 17957;
                sArr[89] = -18218;
                sArr[90] = 17400;
                sArr[91] = 16973;
                sArr[92] = -30765;
                sArr[93] = 6533;
                sArr[94] = -11927;
                sArr[95] = 28519;
                sArr[96] = 7805;
                sArr[97] = -9132;
                sArr[98] = -10765;
                sArr[99] = -20328;
                sArr[100] = 7329;
                sArr[101] = -6028;
                sArr[102] = 19843;
                sArr[103] = -5579;
                sArr[104] = 3711;
                sArr[105] = 22766;
                sArr[106] = 5086;
                sArr[107] = -5465;
                sArr[108] = 57;
                sArr[109] = -7604;
                sArr[110] = 4399;
            }

            private static String mS(int i2, int i3, int i4) {
                char[] cArr = new char[i3];
                for (int i5 = 0; i5 < i3; i5++) {
                    int i6 = (cK968.K[(i2 + i5) & 15] ^ (i4 + (i5 * 31))) & 65535;
                    int i7 = (fD[i2 + i5] - ((i5 & 7) * 13)) & 65535;
                    cArr[i5] = (char) ((((i7 << 5) | (i7 >>> 11)) & 65535) ^ i6);
                }
                return new String(cArr);
            }
        });
        lIIIIlIlIIlIIII.add(jButton);
        JButton lIIIIlIlIIIlllI = new JButton(mS(cK968.K[15] ^ 503729736, (-368121799) + cK968.K[6], cK968.K[9] ^ 1518149707));
        lIIIIlIlIIIlllI.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.MemoryDialog.3
            public void actionPerformed(ActionEvent actionEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else {
                    MemoryDialog.access$200(MemoryDialog.this);
                }
            }
        });
        lIIIIlIlIIlIIII.add(lIIIIlIlIIIlllI);
        JButton lIIIIlIlIIIllIl = new JButton(mS((-903687772) + cK968.K[4], (-570463771) + cK968.K[13], cK968.K[10] ^ 221334782));
        lIIIIlIlIIIllIl.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.MemoryDialog.4
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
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
            public void actionPerformed(ActionEvent actionEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else {
                    MemoryManager.getInstance().removeListener(MemoryDialog.this);
                    MemoryDialog.this.setVisible(((cK968.K[11] + 249) ^ 885) - 790947335);
                }
            }
        });
        lIIIIlIlIIlIIII.add(lIIIIlIlIIIllIl);
        lIIIIlIlIIllIll.add(lIIIIlIlIIlIIII, mS(cK968.K[9] ^ 1518186829, cK968.K[7] ^ 249687416, cK968.K[5] ^ 1168717890));
        setContentPane(lIIIIlIlIIllIll);
    }

    @Override // org.microemu.app.util.MemoryManager.MemoryListener
    public void onMemoryUpdate(double lIIIIlIIlIIlIIl, long lIIIIlIIlIIlIII, long lIIIIlIIlIIIlll, long lIIIIlIIlIIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        JLabel jLabel = this.lblCurrentCpu;
        StringBuilder sbAppend = new StringBuilder().append(mS(((cK968.K[11] + 249) ^ 885) - 790946932, cK968.K[4] ^ 903688169, ((cK968.K[4] + 520) ^ 94) - 903650772));
        Locale locale = Locale.US;
        String strMS = mS(cK968.K[14] - 586648522, cK968.K[5] - 1168746785, cK968.K[4] - 903650186);
        Object[] objArr = new Object[cK968.K[7] ^ 249687420];
        objArr[((cK968.K[12] ^ 401) + 864) ^ 1055414159] = Double.valueOf(lIIIIlIIlIIlIIl);
        jLabel.setText(sbAppend.append(String.format(locale, strMS, objArr)).toString());
        this.lblCurrentRam.setText(mS(((cK968.K[6] + 244) ^ 242) - 368121490, ((cK968.K[6] + 388) ^ 247) - 368122271, (-1518148043) + cK968.K[9]) + lIIIIlIIlIIlIII + mS(cK968.K[3] ^ 954839033, cK968.K[13] - 570463759, ((cK968.K[2] + 714) ^ 165) - 1318529807) + lIIIIlIIlIIIlll + mS(cK968.K[12] ^ 1055413366, cK968.K[9] - 1518186678, ((cK968.K[9] ^ 808) + 936) ^ 1518165452) + lIIIIlIIlIIIllI + mS(((cK968.K[0] + 194) ^ 441) - 1240755088, (-570463771) + cK968.K[13], cK968.K[6] ^ 368180033));
        long lIIIIlIIlIIIlIl = MemoryManager.getInstance().getLastCleanTime();
        if (lIIIIlIIlIIIlIl > 0) {
            this.lblLastClean.setText(mS(((cK968.K[15] ^ 262) + 4) ^ 503730158, ((cK968.K[7] ^ 553) + 602) ^ 249688508, ((cK968.K[15] ^ 799) + 720) ^ 503751625) + this.dateFormat.format(new Date(lIIIIlIIlIIIlIl)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [boolean, int] */
    public MemoryDialog(Main lIIIIlIllIllIIl) {
        super(lIIIIlIllIllIIl, mS(((cK968.K[11] + 249) ^ 885) - 790946844, cK968.K[4] ^ 903688168, ((cK968.K[4] + 520) ^ 94) - 903631151), (boolean) (cK968.K[14] - 586648940));
        this.dateFormat = new SimpleDateFormat(mS(cK968.K[5] - 1168746286, cK968.K[4] - 903688158, cK968.K[7] ^ 249629800));
        this.main = lIIIIlIllIllIIl;
        initComponents();
        loadValues();
        MemoryManager.getInstance().addListener(this);
        addWindowListener(new WindowAdapter() { // from class: org.microemu.app.ui.swing.MemoryDialog.1
            public void windowClosing(WindowEvent windowEvent) {
                int i = cK968.K[0];
                if (((i * (i + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                } else {
                    MemoryManager.getInstance().removeListener(MemoryDialog.this);
                }
            }
        });
        pack();
        setResizable(((cK968.K[12] ^ 401) + 864) ^ 1055414159);
        setLocationRelativeTo(lIIIIlIllIllIIl);
    }

    public static /* synthetic */ void access$200(MemoryDialog lIIIIlIIIllIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            lIIIIlIIIllIIIl.saveValues();
        }
    }

    public static /* synthetic */ JLabel access$100(MemoryDialog lIIIIlIIIllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIIIlIIIllIlII.lblLastClean;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ SimpleDateFormat access$000(MemoryDialog lIIIIlIIIllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIIIlIIIllIlll.dateFormat;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
        mS_i1(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 1541;
        sArr[1] = -898;
        sArr[2] = 22023;
        sArr[3] = -30442;
        sArr[4] = -15285;
        sArr[5] = 30823;
        sArr[6] = -10720;
        sArr[7] = -15774;
        sArr[8] = -8626;
        sArr[9] = 18689;
        sArr[10] = -11341;
        sArr[11] = -32137;
        sArr[12] = -2029;
        sArr[13] = -22009;
        sArr[14] = 16746;
        sArr[15] = -12439;
        sArr[16] = -2538;
        sArr[17] = -15250;
        sArr[18] = 5645;
        sArr[19] = 6436;
        sArr[20] = 31803;
        sArr[21] = -16268;
        sArr[22] = 13839;
        sArr[23] = 620;
        sArr[24] = 30300;
        sArr[25] = 22791;
        sArr[26] = 23478;
        sArr[27] = 714;
        sArr[28] = 18272;
        sArr[29] = 31089;
        sArr[30] = 31290;
        sArr[31] = -12198;
        sArr[32] = 9953;
        sArr[33] = -19285;
        sArr[34] = -10982;
        sArr[35] = -9953;
        sArr[36] = -2774;
        sArr[37] = -7930;
        sArr[38] = -23169;
        sArr[39] = -17600;
        sArr[40] = -2388;
        sArr[41] = 20507;
        sArr[42] = 15251;
        sArr[43] = -32038;
        sArr[44] = -2190;
        sArr[45] = -20127;
        sArr[46] = 4682;
        sArr[47] = -4236;
        sArr[48] = 30453;
        sArr[49] = 17561;
        sArr[50] = -10966;
        sArr[51] = 273;
        sArr[52] = -17119;
        sArr[53] = -10138;
        sArr[54] = 21874;
        sArr[55] = -23729;
        sArr[56] = 3659;
        sArr[57] = 24616;
        sArr[58] = -25714;
        sArr[59] = 2729;
        sArr[60] = -28762;
        sArr[61] = 20825;
        sArr[62] = 8573;
        sArr[63] = -20581;
        sArr[64] = 24227;
        sArr[65] = -5035;
        sArr[66] = -14912;
        sArr[67] = 26841;
        sArr[68] = -5010;
        sArr[69] = -30616;
        sArr[70] = 9673;
        sArr[71] = 4789;
        sArr[72] = -31128;
        sArr[73] = 16571;
        sArr[74] = -17437;
        sArr[75] = 17018;
        sArr[76] = 1856;
        sArr[77] = 27173;
        sArr[78] = -32404;
        sArr[79] = 32650;
        sArr[80] = -16767;
        sArr[81] = -9121;
        sArr[82] = 5445;
        sArr[83] = -4013;
        sArr[84] = -25506;
        sArr[85] = -24524;
        sArr[86] = 30263;
        sArr[87] = 29298;
        sArr[88] = 28360;
        sArr[89] = -26423;
        sArr[90] = 15281;
        sArr[91] = -11638;
        sArr[92] = 2086;
        sArr[93] = -11753;
        sArr[94] = 14714;
        sArr[95] = 32636;
        sArr[96] = -8559;
        sArr[97] = 1209;
        sArr[98] = 13802;
        sArr[99] = 14405;
        sArr[100] = 31820;
        sArr[101] = 6216;
        sArr[102] = -16859;
        sArr[103] = 25218;
        sArr[104] = 5859;
        sArr[105] = 6361;
        sArr[106] = -29756;
        sArr[107] = 665;
        sArr[108] = -18443;
        sArr[109] = -11770;
        sArr[110] = -5809;
        sArr[111] = 3943;
        sArr[112] = 7776;
        sArr[113] = -15236;
        sArr[114] = -16903;
        sArr[115] = 6188;
        sArr[116] = -5061;
        sArr[117] = -24489;
        sArr[118] = 15894;
        sArr[119] = 27221;
        sArr[120] = 30375;
        sArr[121] = -26390;
        sArr[122] = 15250;
        sArr[123] = -13719;
        sArr[124] = -8187;
        sArr[125] = -3736;
        sArr[126] = -18085;
        sArr[127] = -167;
        sArr[128] = 7792;
        sArr[129] = 7278;
        sArr[130] = -2556;
        sArr[131] = 8461;
        sArr[132] = 7213;
        sArr[133] = -18329;
        sArr[134] = -14990;
        sArr[135] = 23137;
        sArr[136] = -10567;
        sArr[137] = 4346;
        sArr[138] = 8961;
        sArr[139] = -1317;
        sArr[140] = -26785;
        sArr[141] = -9852;
        sArr[142] = -3646;
        sArr[143] = 1955;
        sArr[144] = 32474;
        sArr[145] = 23878;
        sArr[146] = -25222;
        sArr[147] = -28542;
        sArr[148] = -21336;
        sArr[149] = -10014;
        sArr[150] = 23933;
        sArr[151] = -3412;
        sArr[152] = -8412;
        sArr[153] = -10037;
        sArr[154] = 6929;
        sArr[155] = -3526;
        sArr[156] = 24432;
        sArr[157] = -11926;
        sArr[158] = 12693;
        sArr[159] = 20424;
        sArr[160] = 26347;
        sArr[161] = -11115;
        sArr[162] = -16897;
        sArr[163] = 8472;
        sArr[164] = -19179;
        sArr[165] = -7921;
        sArr[166] = 24092;
        sArr[167] = -31929;
        sArr[168] = 32538;
        sArr[169] = -30491;
        sArr[170] = 9100;
        sArr[171] = -17711;
        sArr[172] = -18597;
        sArr[173] = -7842;
        sArr[174] = 14664;
        sArr[175] = -2001;
        sArr[176] = -2216;
        sArr[177] = 25732;
        sArr[178] = -25105;
        sArr[179] = -32504;
        sArr[180] = 13573;
        sArr[181] = -12002;
        sArr[182] = -25046;
        sArr[183] = 790;
        sArr[184] = 1758;
        sArr[185] = -32735;
        sArr[186] = 3014;
        sArr[187] = 27278;
        sArr[188] = 1835;
        sArr[189] = -18138;
        sArr[190] = -11947;
        sArr[191] = 28669;
        sArr[192] = 18200;
        sArr[193] = -772;
        sArr[194] = -12905;
        sArr[195] = 20531;
        sArr[196] = -17197;
        sArr[197] = -14067;
        sArr[198] = -25298;
        sArr[199] = 16986;
        sArr[200] = -289;
        sArr[201] = 14471;
        sArr[202] = 29617;
        sArr[203] = -28002;
        sArr[204] = 16252;
        sArr[205] = -18038;
        sArr[206] = 6607;
        sArr[207] = -2068;
        sArr[208] = -4377;
        sArr[209] = 7468;
        sArr[210] = 23977;
        sArr[211] = -26444;
        sArr[212] = 15555;
        sArr[213] = -12133;
        sArr[214] = 23965;
        sArr[215] = -17706;
        sArr[216] = 1630;
        sArr[217] = 22679;
        sArr[218] = -27775;
        sArr[219] = -13588;
        sArr[220] = 26363;
        sArr[221] = 30963;
        sArr[222] = -24488;
        sArr[223] = 1794;
        sArr[224] = 3951;
        sArr[225] = -14975;
        sArr[226] = -8928;
        sArr[227] = 14725;
        sArr[228] = -736;
        sArr[229] = 20975;
        sArr[230] = -27395;
        sArr[231] = -25764;
        sArr[232] = -14476;
        sArr[233] = 12837;
        sArr[234] = 21209;
        sArr[235] = -5218;
        sArr[236] = -16696;
        sArr[237] = -1823;
        sArr[238] = 12328;
        sArr[239] = 1604;
        sArr[240] = -24771;
        sArr[241] = 32179;
        sArr[242] = -8912;
        sArr[243] = 6515;
        sArr[244] = -10990;
        sArr[245] = 14642;
        sArr[246] = -790;
        sArr[247] = 25623;
        sArr[248] = -8317;
        sArr[249] = -19912;
        sArr[250] = 2792;
        sArr[251] = 6998;
        sArr[252] = -8477;
        sArr[253] = 14568;
        sArr[254] = 18489;
        sArr[255] = -14795;
        sArr[256] = -24738;
        sArr[257] = -16974;
        sArr[258] = 13647;
        sArr[259] = 18702;
        sArr[260] = 7691;
        sArr[261] = -17947;
        sArr[262] = -17310;
        sArr[263] = -19425;
        sArr[264] = -24601;
        sArr[265] = 26958;
        sArr[266] = -15673;
        sArr[267] = -27738;
        sArr[268] = -10698;
        sArr[269] = 18521;
        sArr[270] = -14072;
        sArr[271] = 32550;
        sArr[272] = 24617;
        sArr[273] = -23122;
        sArr[274] = -928;
        sArr[275] = 6655;
        sArr[276] = -8704;
        sArr[277] = 4425;
        sArr[278] = 19539;
        sArr[279] = 17454;
        sArr[280] = -30934;
        sArr[281] = -26219;
        sArr[282] = 21246;
        sArr[283] = 15190;
        sArr[284] = -26913;
        sArr[285] = 4349;
        sArr[286] = -14138;
        sArr[287] = 18118;
        sArr[288] = 8051;
        sArr[289] = -17129;
        sArr[290] = 13492;
        sArr[291] = -13941;
        sArr[292] = -23138;
        sArr[293] = 18848;
        sArr[294] = 15605;
        sArr[295] = -1074;
        sArr[296] = 28472;
        sArr[297] = 6569;
        sArr[298] = 21265;
        sArr[299] = 19212;
        sArr[300] = 26254;
        sArr[301] = 16567;
        sArr[302] = 18560;
        sArr[303] = 3709;
        sArr[304] = -14437;
        sArr[305] = -14984;
        sArr[306] = -17127;
        sArr[307] = -20156;
        sArr[308] = 19797;
        sArr[309] = 27031;
        sArr[310] = 1192;
        sArr[311] = -1147;
        sArr[312] = -2213;
        sArr[313] = -26102;
        sArr[314] = 19250;
        sArr[315] = 2838;
        sArr[316] = -14691;
        sArr[317] = -18266;
        sArr[318] = 28751;
        sArr[319] = -29075;
        sArr[320] = 28514;
        sArr[321] = 22010;
        sArr[322] = 1321;
        sArr[323] = 31030;
        sArr[324] = -17080;
        sArr[325] = -18136;
        sArr[326] = 13427;
        sArr[327] = 15195;
        sArr[328] = 2059;
        sArr[329] = -16004;
        sArr[330] = -3474;
        sArr[331] = 27458;
        sArr[332] = 18121;
        sArr[333] = 16578;
        sArr[334] = -5953;
        sArr[335] = 15969;
        sArr[336] = 2004;
        sArr[337] = -14872;
        sArr[338] = -23419;
        sArr[339] = -15890;
        sArr[340] = -25179;
        sArr[341] = -7697;
        sArr[342] = 1120;
        sArr[343] = -31849;
        sArr[344] = -4134;
        sArr[345] = 398;
        sArr[346] = -11720;
        sArr[347] = -29691;
        sArr[348] = -18793;
        sArr[349] = 24752;
        sArr[350] = 4239;
        sArr[351] = 3699;
        sArr[352] = -4188;
        sArr[353] = 17944;
        sArr[354] = 5269;
        sArr[355] = 18910;
        sArr[356] = 3506;
        sArr[357] = -19966;
        sArr[358] = 15448;
        sArr[359] = 29594;
        sArr[360] = -8224;
        sArr[361] = 27017;
        sArr[362] = -30155;
        sArr[363] = -25662;
        sArr[364] = -25001;
        sArr[365] = -20368;
        sArr[366] = -3915;
        sArr[367] = -20783;
        sArr[368] = 26572;
        sArr[369] = -18963;
        sArr[370] = -4970;
        sArr[371] = -15968;
        sArr[372] = -31315;
        sArr[373] = -19993;
        sArr[374] = -13070;
        sArr[375] = -3103;
        sArr[376] = 2105;
        sArr[377] = -7816;
        sArr[378] = -17884;
        sArr[379] = -17415;
        sArr[380] = 20437;
        sArr[381] = -10186;
        sArr[382] = -10000;
        sArr[383] = 14102;
        sArr[384] = 13;
        sArr[385] = 19911;
        sArr[386] = 23618;
        sArr[387] = 4684;
        sArr[388] = -16814;
        sArr[389] = 14788;
        sArr[390] = 31806;
        sArr[391] = 13099;
        sArr[392] = 4053;
        sArr[393] = -16066;
        sArr[394] = 29295;
        sArr[395] = -17481;
        sArr[396] = 26171;
        sArr[397] = 6218;
        sArr[398] = -12062;
        sArr[399] = -2301;
        sArr[400] = 26632;
        sArr[401] = -4674;
        sArr[402] = 3129;
        sArr[403] = -3602;
        sArr[404] = 28143;
        sArr[405] = 16901;
        sArr[406] = 27717;
        sArr[407] = -23563;
        sArr[408] = 10180;
        sArr[409] = -9873;
        sArr[410] = -27993;
        sArr[411] = 27524;
        sArr[412] = 19990;
        sArr[413] = -24519;
        sArr[414] = -26392;
        sArr[415] = 5892;
        sArr[416] = -32757;
        sArr[417] = 11781;
        sArr[418] = -29654;
        sArr[419] = -24099;
        sArr[420] = 28148;
        sArr[421] = -15850;
        sArr[422] = 19533;
        sArr[423] = 31758;
        sArr[424] = 6038;
        sArr[425] = -30391;
        sArr[426] = -17813;
        sArr[427] = -7230;
        sArr[428] = 22091;
        sArr[429] = -6075;
        sArr[430] = -1757;
        sArr[431] = 22303;
        sArr[432] = 28636;
        sArr[433] = 9704;
        sArr[434] = 5221;
        sArr[435] = -22050;
        sArr[436] = 9715;
        sArr[437] = 22991;
        sArr[438] = 9416;
        sArr[439] = -23545;
        sArr[440] = -11168;
        sArr[441] = 19156;
        sArr[442] = 8646;
        sArr[443] = -8050;
        sArr[444] = -20962;
        sArr[445] = -7113;
        sArr[446] = 27503;
        sArr[447] = -29152;
        sArr[448] = 21545;
        sArr[449] = -22946;
        sArr[450] = 14299;
        sArr[451] = -23964;
        sArr[452] = -8599;
        sArr[453] = 16965;
        sArr[454] = -22466;
        sArr[455] = 8341;
        sArr[456] = 27760;
        sArr[457] = -32028;
        sArr[458] = -1578;
        sArr[459] = 10398;
        sArr[460] = 28206;
        sArr[461] = -29658;
        sArr[462] = 9235;
        sArr[463] = 9598;
        sArr[464] = 27707;
        sArr[465] = 26198;
        sArr[466] = -6160;
        sArr[467] = 31317;
        sArr[468] = -20908;
        sArr[469] = -28116;
        sArr[470] = 28646;
        sArr[471] = 24617;
        sArr[472] = 19564;
        sArr[473] = -7443;
        sArr[474] = -22142;
        sArr[475] = 12389;
        sArr[476] = 30183;
        sArr[477] = -23534;
        sArr[478] = 31796;
        sArr[479] = -19101;
        sArr[480] = -19348;
        sArr[481] = 15976;
        sArr[482] = 12059;
        sArr[483] = 12828;
        sArr[484] = 30257;
        sArr[485] = 29299;
        sArr[486] = -10228;
        sArr[487] = -5833;
        sArr[488] = 5299;
        sArr[489] = -11522;
        sArr[490] = 4510;
        sArr[491] = 18469;
        sArr[492] = 23992;
        sArr[493] = 7002;
        sArr[494] = -7275;
        sArr[495] = 17843;
        sArr[496] = 21676;
        sArr[497] = 28258;
        sArr[498] = -26659;
        sArr[499] = -11654;
    }

    private static void mS_i1(short[] sArr) {
        sArr[500] = 16018;
        sArr[501] = -32161;
        sArr[502] = 26586;
        sArr[503] = 155;
        sArr[504] = -4858;
        sArr[505] = -3444;
        sArr[506] = -7698;
        sArr[507] = -32702;
        sArr[508] = 3532;
        sArr[509] = 7155;
        sArr[510] = 13224;
        sArr[511] = 19906;
        sArr[512] = 15559;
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
