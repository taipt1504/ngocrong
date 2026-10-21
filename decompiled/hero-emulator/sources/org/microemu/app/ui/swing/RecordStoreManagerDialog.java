package org.microemu.app.ui.swing;

import emu.cK968;
import emu.commonExtendedRecordListener;
import emu.logTable;
import emu.recordStoreTypeChangeListener;
import java.awt.BorderLayout;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import org.microemu.app.Common;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/RecordStoreManagerDialog.class */
public class RecordStoreManagerDialog extends JFrame {
    public /* synthetic */ RecordStoreChangePanel e;
    public /* synthetic */ Common a;
    public /* synthetic */ DefaultTableModel f;
    public /* synthetic */ JLabel c;
    public /* synthetic */ ActionListener i;
    public /* synthetic */ SimpleDateFormat b;
    public /* synthetic */ JTable g;
    public static /* synthetic */ Class j;
    public /* synthetic */ JLabel d;
    public /* synthetic */ JScrollPane h;
    private static short[] fD = new short[147];

    public static DefaultTableModel c(RecordStoreManagerDialog llIIlIllIIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llIIlIllIIlllll.f;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static JTable e(RecordStoreManagerDialog llIIlIllIIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llIIlIllIIIlllI.g;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static RecordStoreChangePanel a(RecordStoreManagerDialog llIIlIllIlIllII, RecordStoreChangePanel llIIlIllIlIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        llIIlIllIlIllII.e = llIIlIllIlIlIlI;
        return llIIlIllIlIlIlI;
    }

    public static SimpleDateFormat d(RecordStoreManagerDialog llIIlIllIIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llIIlIllIIlIIll.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecordStoreManagerDialog(Frame llIIlIlllIIlllI, Common llIIlIlllIIllII) throws Throwable {
        Class clsA;
        super(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688178, ((cK968.K[4] + 520) ^ 94) - 903645108));
        this.b = new SimpleDateFormat(mS(cK968.K[14] - 586648920, cK968.K[5] - 1168746781, cK968.K[4] - 903644356));
        this.c = new JLabel();
        this.d = new JLabel();
        this.e = null;
        this.f = new DefaultTableModel();
        this.g = new JTable(this.f);
        this.h = new JScrollPane(this.g);
        this.i = new recordStoreTypeChangeListener(this);
        this.a = llIIlIlllIIllII;
        setIconImage(llIIlIlllIIlllI.getIconImage());
        setFocusableWindowState(cK968.K[7] ^ 249687421);
        setLayout(new BorderLayout());
        refresh();
        JButton llIIlIlllIIlIlI = new JButton(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414161, ((cK968.K[6] + 244) ^ 242) - 368121905, ((cK968.K[6] + 388) ^ 247) - 368077870));
        llIIlIlllIIlIlI.addActionListener(this.i);
        JPanel llIIlIlllIIlIII = new JPanel();
        llIIlIlllIIlIII.setLayout(new GridBagLayout());
        GridBagConstraints llIIlIlllIIIllI = new GridBagConstraints();
        llIIlIlllIIIllI.insets = new Insets((-1518186688) + cK968.K[9], cK968.K[3] ^ 954838594, cK968.K[13] - 570463772, ((cK968.K[2] + 714) ^ 165) - 1318589268);
        llIIlIlllIIIllI.gridx = cK968.K[12] ^ 1055413694;
        llIIlIlllIIIllI.gridy = cK968.K[9] - 1518186691;
        llIIlIlllIIIllI.gridwidth = ((cK968.K[9] ^ 808) + 936) ^ 1518188434;
        llIIlIlllIIIllI.gridheight = ((cK968.K[0] + 194) ^ 441) - 1240755556;
        llIIlIlllIIIllI.fill = (-570463775) + cK968.K[13];
        llIIlIlllIIIllI.weightx = 0.0d;
        llIIlIlllIIIllI.weighty = 0.0d;
        llIIlIlllIIlIII.add(new JLabel(mS(cK968.K[6] ^ 368121843, ((cK968.K[15] ^ 262) + 4) ^ 503729701, ((cK968.K[7] ^ 553) + 602) ^ 249651159)), llIIlIlllIIIllI);
        llIIlIlllIIIllI.gridx = ((cK968.K[15] ^ 799) + 720) ^ 503729915;
        llIIlIlllIIIllI.gridy = ((cK968.K[10] ^ 391) + 502) ^ 221372093;
        llIIlIlllIIIllI.gridwidth = ((cK968.K[5] ^ 574) + 734) ^ 1168748022;
        llIIlIlllIIIllI.gridheight = cK968.K[7] ^ 249687420;
        llIIlIlllIIIllI.fill = ((cK968.K[7] + 201) ^ 595) - 249687059;
        llIIlIlllIIIllI.weightx = 1.0d;
        llIIlIlllIIIllI.weighty = 0.0d;
        llIIlIlllIIlIII.add(this.c, llIIlIlllIIIllI);
        llIIlIlllIIIllI.gridx = cK968.K[13] - 570463773;
        llIIlIlllIIIllI.gridy = ((cK968.K[2] + 110) ^ 745) - 1318589311;
        llIIlIlllIIIllI.gridwidth = ((cK968.K[7] ^ 748) + 697) ^ 249688651;
        llIIlIlllIIIllI.gridheight = cK968.K[3] ^ 954838592;
        llIIlIlllIIIllI.fill = ((cK968.K[2] + 230) ^ 977) - 1318588895;
        llIIlIlllIIIllI.weightx = 0.0d;
        llIIlIlllIIIllI.weighty = 0.0d;
        llIIlIlllIIlIII.add(llIIlIlllIIlIlI, llIIlIlllIIIllI);
        llIIlIlllIIIllI.gridx = ((cK968.K[7] + 871) ^ 141) - 249688169;
        llIIlIlllIIIllI.gridy = ((cK968.K[10] ^ 984) + 912) ^ 221372969;
        llIIlIlllIIIllI.gridwidth = (-1168746790) + cK968.K[5];
        llIIlIlllIIIllI.gridheight = cK968.K[9] - 1518186690;
        llIIlIlllIIIllI.fill = ((cK968.K[5] ^ 598) + 452) ^ 1168747829;
        llIIlIlllIIIllI.weightx = 0.0d;
        llIIlIlllIIIllI.weighty = 0.0d;
        llIIlIlllIIlIII.add(new JLabel(mS(cK968.K[12] ^ 1055413639, cK968.K[9] ^ 1518186696, ((cK968.K[5] ^ 247) + 229) ^ 1168706363)), llIIlIlllIIIllI);
        llIIlIlllIIIllI.gridx = ((cK968.K[14] + 653) ^ 333) - 586649267;
        llIIlIlllIIIllI.gridy = ((cK968.K[12] + 434) ^ 403) - 1055413986;
        llIIlIlllIIIllI.gridwidth = cK968.K[7] - 249687420;
        llIIlIlllIIIllI.gridheight = cK968.K[4] - 903688165;
        llIIlIlllIIIllI.fill = ((cK968.K[8] + 526) ^ 443) - 406611769;
        llIIlIlllIIIllI.weightx = 1.0d;
        llIIlIlllIIIllI.weighty = 0.0d;
        llIIlIlllIIlIII.add(this.d, llIIlIlllIIIllI);
        this.f.addColumn(mS(((cK968.K[2] + 374) ^ 28) - 1318588990, ((cK968.K[0] + 905) ^ 804) - 1240755326, ((cK968.K[7] + 448) ^ 742) - 249645788));
        this.f.addColumn(mS(cK968.K[6] ^ 368121753, cK968.K[15] ^ 503729982, ((cK968.K[6] ^ 601) + 152) ^ 368162135));
        this.f.addColumn(mS((-1055413606) + cK968.K[12], (-586648923) + cK968.K[14], cK968.K[9] ^ 1518147000));
        this.f.addColumn(mS(cK968.K[15] ^ 503730012, ((cK968.K[1] ^ 30) + 292) ^ 740172926, ((cK968.K[4] ^ 742) + 309) ^ 903710983));
        JTable jTable = this.g;
        if (j == null) {
            clsA = a(mS((-1168746679) + cK968.K[5], (-368121796) + cK968.K[6], cK968.K[5] - 1168699207));
            j = clsA;
        } else {
            clsA = j;
        }
        jTable.setDefaultRenderer(clsA, new logTable(this));
        this.g.setShowGrid(((cK968.K[5] ^ 211) + 1000) ^ 1168747996);
        this.h.setAutoscrolls(cK968.K[1] ^ 740172618);
        JTabbedPane llIIlIlllIIIlII = new JTabbedPane();
        llIIlIlllIIIlII.addTab(mS(cK968.K[11] ^ 790947065, (-1318588704) + cK968.K[2], ((cK968.K[12] + 867) ^ 979) - 1055367002), this.h);
        getContentPane().add(llIIlIlllIIlIII, mS(((cK968.K[1] ^ 190) + 944) ^ 740173613, ((cK968.K[8] ^ 210) + 669) ^ 406611768, ((cK968.K[15] + 270) ^ 378) - 503682226));
        getContentPane().add(llIIlIlllIIIlII, mS((-1168746650) + cK968.K[5], cK968.K[0] ^ 1240755228, ((cK968.K[12] + 489) ^ 949) - 1055365055));
    }

    public static RecordStoreChangePanel a(RecordStoreManagerDialog llIIlIllIllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llIIlIllIllIllI.e;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Class a(String llIIlIllIIlIlll) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(llIIlIllIIlIlll);
        } catch (ClassNotFoundException llIIlIllIIllIII) {
            throw new NoClassDefFoundError().initCause(llIIlIllIIllIII);
        }
    }

    public static Common b(RecordStoreManagerDialog llIIlIllIlIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llIIlIllIlIIIlI.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void refresh() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.c.setText(this.a.getRecordStoreManager().getName());
        this.d.setText(this.a.getLauncher().getSuiteName());
        this.a.getRecordStoreManager().setRecordListener(new commonExtendedRecordListener(this));
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -22995;
        sArr[1] = -21418;
        sArr[2] = -29195;
        sArr[3] = -18358;
        sArr[4] = 25699;
        sArr[5] = -24481;
        sArr[6] = 5688;
        sArr[7] = -9574;
        sArr[8] = -27017;
        sArr[9] = -1814;
        sArr[10] = 970;
        sArr[11] = 27297;
        sArr[12] = 30763;
        sArr[13] = -5585;
        sArr[14] = 6531;
        sArr[15] = -18561;
        sArr[16] = -16836;
        sArr[17] = 15494;
        sArr[18] = 15877;
        sArr[19] = -12230;
        sArr[20] = 25636;
        sArr[21] = 28702;
        sArr[22] = 30206;
        sArr[23] = 31322;
        sArr[24] = 3760;
        sArr[25] = 8475;
        sArr[26] = 31749;
        sArr[27] = -29990;
        sArr[28] = 22476;
        sArr[29] = -22048;
        sArr[30] = 28933;
        sArr[31] = -4316;
        sArr[32] = 9768;
        sArr[33] = -9058;
        sArr[34] = -27111;
        sArr[35] = -16318;
        sArr[36] = -25507;
        sArr[37] = -26475;
        sArr[38] = 7628;
        sArr[39] = -19942;
        sArr[40] = 32353;
        sArr[41] = -18166;
        sArr[42] = -13370;
        sArr[43] = -3445;
        sArr[44] = 30743;
        sArr[45] = 25110;
        sArr[46] = 26989;
        sArr[47] = -30975;
        sArr[48] = 11820;
        sArr[49] = -19330;
        sArr[50] = 7707;
        sArr[51] = 24640;
        sArr[52] = -2755;
        sArr[53] = -22247;
        sArr[54] = 30106;
        sArr[55] = -29973;
        sArr[56] = 1715;
        sArr[57] = -3960;
        sArr[58] = -15375;
        sArr[59] = -7608;
        sArr[60] = 4040;
        sArr[61] = -32297;
        sArr[62] = 10684;
        sArr[63] = -24650;
        sArr[64] = -6453;
        sArr[65] = 1037;
        sArr[66] = 17836;
        sArr[67] = -1921;
        sArr[68] = 27754;
        sArr[69] = -32673;
        sArr[70] = 9662;
        sArr[71] = 8857;
        sArr[72] = -10641;
        sArr[73] = 26842;
        sArr[74] = -15294;
        sArr[75] = 25241;
        sArr[76] = -12367;
        sArr[77] = 25001;
        sArr[78] = -3711;
        sArr[79] = -28799;
        sArr[80] = -6492;
        sArr[81] = 21562;
        sArr[82] = 24043;
        sArr[83] = 26784;
        sArr[84] = -13127;
        sArr[85] = -24471;
        sArr[86] = 28070;
        sArr[87] = -32153;
        sArr[88] = -8694;
        sArr[89] = -8010;
        sArr[90] = -11298;
        sArr[91] = 29237;
        sArr[92] = -8267;
        sArr[93] = 27076;
        sArr[94] = -13911;
        sArr[95] = -26717;
        sArr[96] = -4528;
        sArr[97] = -19398;
        sArr[98] = 24025;
        sArr[99] = -24466;
        sArr[100] = 19581;
        sArr[101] = 14515;
        sArr[102] = -14894;
        sArr[103] = -7507;
        sArr[104] = -6629;
        sArr[105] = -22339;
        sArr[106] = -23584;
        sArr[107] = -5579;
        sArr[108] = -30791;
        sArr[109] = -15934;
        sArr[110] = 27031;
        sArr[111] = 22419;
        sArr[112] = -31060;
        sArr[113] = -21277;
        sArr[114] = 1396;
        sArr[115] = -5945;
        sArr[116] = -23328;
        sArr[117] = -32550;
        sArr[118] = 32183;
        sArr[119] = 21272;
        sArr[120] = 28406;
        sArr[121] = -12195;
        sArr[122] = -13494;
        sArr[123] = 29472;
        sArr[124] = 1960;
        sArr[125] = 18857;
        sArr[126] = -5630;
        sArr[127] = -30718;
        sArr[128] = 30398;
        sArr[129] = -25391;
        sArr[130] = -12946;
        sArr[131] = -24365;
        sArr[132] = 9424;
        sArr[133] = -5908;
        sArr[134] = 7597;
        sArr[135] = -9498;
        sArr[136] = -8507;
        sArr[137] = 20589;
        sArr[138] = -17623;
        sArr[139] = 19182;
        sArr[140] = -20614;
        sArr[141] = 31056;
        sArr[142] = -9832;
        sArr[143] = 22456;
        sArr[144] = -2387;
        sArr[145] = 3379;
        sArr[146] = -23122;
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
