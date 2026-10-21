package org.microemu.app.ui.swing;

import emu.cK968;
import emu.class_aU;
import emu.class_aV;
import emu.class_aW;
import emu.class_aX;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.util.Enumeration;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionListener;
import org.microemu.EmulatorContext;
import org.microemu.app.Config;
import org.microemu.app.util.DeviceEntry;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/SwingSelectDevicePanel.class */
public class SwingSelectDevicePanel extends SwingDialogPanel {
    public /* synthetic */ JButton g;
    public /* synthetic */ DefaultListModel i;
    public /* synthetic */ JScrollPane e;
    public /* synthetic */ JButton h;
    public static /* synthetic */ Class c;
    public /* synthetic */ EmulatorContext d;
    public /* synthetic */ JList j;
    public /* synthetic */ JButton f;
    private static short[] fD = new short[58];
    public /* synthetic */ ActionListener k = new class_aU(this);
    public /* synthetic */ ActionListener l = new class_aV(this);
    public /* synthetic */ ActionListener m = new class_aW(this);
    public /* synthetic */ ListSelectionListener n = new class_aX(this);

    public static JButton e(SwingSelectDevicePanel lIIIIIlllllIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIIIIlllllIIIl.g;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public DeviceEntry getSelectedDeviceEntry() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (DeviceEntry) this.j.getSelectedValue();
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

    public static DefaultListModel b(SwingSelectDevicePanel lIIIIIllllllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIIIIllllllIlI.i;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SwingSelectDevicePanel(EmulatorContext lIIIIlIIIIIllll) {
        this.d = lIIIIlIIIIIllll;
        setLayout(new BorderLayout());
        setBorder(new TitledBorder(new EtchedBorder(), mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688183, ((cK968.K[4] + 520) ^ 94) - 903645165)));
        this.i = new DefaultListModel();
        this.j = new JList(this.i);
        this.j.setSelectionMode(cK968.K[14] - 586648940);
        this.j.addListSelectionListener(this.n);
        this.e = new JScrollPane(this.j);
        add(this.e, mS(cK968.K[5] - 1168746774, cK968.K[4] - 903688160, cK968.K[7] ^ 249644826));
        JPanel lIIIIlIIIIIlllI = new JPanel();
        this.f = new JButton(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414168, ((cK968.K[6] + 244) ^ 242) - 368121908, ((cK968.K[6] + 388) ^ 247) - 368078442));
        this.f.addActionListener(this.k);
        this.g = new JButton(mS((-1518186662) + cK968.K[9], cK968.K[3] ^ 954838599, cK968.K[13] - 570419708));
        this.g.addActionListener(this.l);
        this.h = new JButton(mS(((cK968.K[2] + 714) ^ 165) - 1318589236, cK968.K[12] ^ 1055413676, cK968.K[9] - 1518141918));
        this.h.addActionListener(this.m);
        lIIIIlIIIIIlllI.add(this.f);
        lIIIIlIIIIIlllI.add(this.g);
        lIIIIlIIIIIlllI.add(this.h);
        add(lIIIIlIIIIIlllI, mS(((cK968.K[9] ^ 808) + 936) ^ 1518188454, ((cK968.K[0] + 194) ^ 441) - 1240755552, (-570422679) + cK968.K[13]));
        Enumeration lIIIIlIIIIIllIl = Config.getDeviceEntries().elements();
        while (lIIIIlIIIIIllIl.hasMoreElements()) {
            DeviceEntry deviceEntry = (DeviceEntry) lIIIIlIIIIIllIl.nextElement();
            this.i.addElement(deviceEntry);
            if (deviceEntry.isDefaultDevice()) {
                this.j.setSelectedValue(deviceEntry, cK968.K[6] ^ 368121813);
            }
        }
    }

    public static EmulatorContext a(SwingSelectDevicePanel lIIIIlIIIIIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIIIlIIIIIIIll.d;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static JList c(SwingSelectDevicePanel lIIIIIlllllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIIIIlllllIlll.j;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static JButton d(SwingSelectDevicePanel lIIIIIlllllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIIIIlllllIlII.h;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Class a(String lIIIIIllllllllI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lIIIIIllllllllI);
        } catch (ClassNotFoundException lIIIIIlllllllll) {
            throw new NoClassDefFoundError().initCause(lIIIIIlllllllll);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -31188;
        sArr[1] = 15459;
        sArr[2] = -10764;
        sArr[3] = -22457;
        sArr[4] = -15263;
        sArr[5] = -22439;
        sArr[6] = 11836;
        sArr[7] = 8855;
        sArr[8] = 28277;
        sArr[9] = -14114;
        sArr[10] = -5160;
        sArr[11] = 8863;
        sArr[12] = 43;
        sArr[13] = 554;
        sArr[14] = -11903;
        sArr[15] = 10113;
        sArr[16] = -10690;
        sArr[17] = 31819;
        sArr[18] = 24043;
        sArr[19] = 20542;
        sArr[20] = -19375;
        sArr[21] = 2129;
        sArr[22] = 9766;
        sArr[23] = -13773;
        sArr[24] = -27000;
        sArr[25] = 8435;
        sArr[26] = 25565;
        sArr[27] = -19792;
        sArr[28] = -30668;
        sArr[29] = 29139;
        sArr[30] = 22807;
        sArr[31] = -12493;
        sArr[32] = -20946;
        sArr[33] = 5297;
        sArr[34] = -25040;
        sArr[35] = -18425;
        sArr[36] = 15377;
        sArr[37] = -32691;
        sArr[38] = -18964;
        sArr[39] = -13753;
        sArr[40] = -355;
        sArr[41] = 18759;
        sArr[42] = -31759;
        sArr[43] = 10846;
        sArr[44] = -28706;
        sArr[45] = 8523;
        sArr[46] = -28144;
        sArr[47] = 20524;
        sArr[48] = 10017;
        sArr[49] = -4885;
        sArr[50] = 23914;
        sArr[51] = -16137;
        sArr[52] = 13576;
        sArr[53] = -8113;
        sArr[54] = -6715;
        sArr[55] = 29320;
        sArr[56] = 7758;
        sArr[57] = 30913;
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
