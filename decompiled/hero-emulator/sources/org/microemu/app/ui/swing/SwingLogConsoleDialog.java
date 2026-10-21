package org.microemu.app.ui.swing;

import emu.cK968;
import emu.class_aQ;
import emu.class_aR;
import emu.class_aS;
import emu.class_aT;
import emu.menuClear;
import emu.menuRecordLocation;
import java.awt.Font;
import java.awt.Frame;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import org.microemu.app.ui.swing.logconsole.LogTextArea;
import org.microemu.app.util.RuntimeDetect;
import org.microemu.log.Logger;
import org.microemu.log.LoggerAppender;
import org.microemu.log.LoggingEvent;
import org.microemu.log.QueueAppender;
import org.microemu.log.StdOutAppender;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/SwingLogConsoleDialog.class */
public class SwingLogConsoleDialog extends JFrame implements LoggerAppender {
    public /* synthetic */ Vector c;
    public /* synthetic */ boolean a;
    public /* synthetic */ LogTextArea b;
    private static short[] fD = new short[150];

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    public void setVisible(boolean z) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.setVisible(z);
        this.a = ((cK968.K[11] + 249) ^ 885) - 790947334;
        if (this.a) {
            SwingUtilities.invokeLater(new class_aT(this, (cK968.K[4] ^ 903688166) == true ? (byte) 1 : (byte) 0));
        }
    }

    public static LogTextArea b(SwingLogConsoleDialog lllIllllIIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIllllIIIIlll.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void clearLog() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this.c) {
            this.c.clear();
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        if (this.b != null) {
            SwingUtilities.invokeLater(new Runnable() { // from class: org.microemu.app.ui.swing.SwingLogConsoleDialog.1
                @Override // java.lang.Runnable
                public void run() {
                    int i3 = cK968.K[0];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        try {
                            throw null;
                        } catch (Throwable unused2) {
                            throw null;
                        }
                    } else {
                        SwingLogConsoleDialog.access$000(SwingLogConsoleDialog.this).setText("");
                    }
                }
            });
        }
    }

    @Override // org.microemu.log.LoggerAppender
    public void append(LoggingEvent loggingEvent) {
        String str;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        StringBuffer stringBuffer = new StringBuffer(new SimpleDateFormat(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903645497)).format(new Date(loggingEvent.getEventTime())));
        if (loggingEvent.getLevel() == cK968.K[14] - 586648936) {
            stringBuffer.append(mS(cK968.K[5] - 1168746778, cK968.K[4] - 903688160, cK968.K[7] ^ 249644974));
        }
        stringBuffer.append(loggingEvent.getMessage());
        if (loggingEvent.hasData()) {
            stringBuffer.append(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414172, ((cK968.K[6] + 244) ^ 242) - 368121912, ((cK968.K[6] + 388) ^ 247) - 368078666)).append(loggingEvent.getFormatedData()).append(mS((-1518186670) + cK968.K[9], cK968.K[3] ^ 954838592, cK968.K[13] - 570419843));
        }
        StackTraceElement location = loggingEvent.getLocation();
        if (location == null) {
            str = "";
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            str = location.getClassName() + mS(((cK968.K[2] + 714) ^ 165) - 1318589249, cK968.K[12] ^ 1055413695, cK968.K[9] - 1518142722) + location.getMethodName() + mS(((cK968.K[9] ^ 808) + 936) ^ 1518188420, ((cK968.K[0] + 194) ^ 441) - 1240755556, (-570419769) + cK968.K[13]) + location.getFileName() + mS(cK968.K[6] ^ 368121804, ((cK968.K[15] ^ 262) + 4) ^ 503729718, ((cK968.K[7] ^ 553) + 602) ^ 249649829) + location.getLineNumber() + mS(((cK968.K[15] ^ 799) + 720) ^ 503729891, ((cK968.K[10] ^ 391) + 502) ^ 221372092, ((cK968.K[5] ^ 574) + 734) ^ 1168705223);
        }
        String str2 = str;
        if (str.length() > 0) {
            stringBuffer.append(mS(cK968.K[7] ^ 249687399, ((cK968.K[7] + 201) ^ 595) - 249687057, cK968.K[13] - 570419601));
        }
        stringBuffer.append(str2);
        if (loggingEvent.getThrowable() != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            PrintStream printStream = new PrintStream(byteArrayOutputStream);
            loggingEvent.getThrowable().printStackTrace(printStream);
            printStream.flush();
            stringBuffer.append(byteArrayOutputStream.toString());
        }
        stringBuffer.append(mS(((cK968.K[2] + 110) ^ 745) - 1318589281, ((cK968.K[7] ^ 748) + 697) ^ 249688651, cK968.K[3] ^ 954794664));
        String string = stringBuffer.toString();
        int i3 = ((cK968.K[2] + 230) ^ 977) - 1318588895;
        synchronized (this.c) {
            if (this.c.isEmpty()) {
                i3 = ((cK968.K[7] + 871) ^ 141) - 249688168;
            }
            this.c.addElement(string);
        }
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
        if (i3 == 0 || !this.a) {
            return;
        }
        SwingUtilities.invokeLater(new class_aT(this, (((cK968.K[10] ^ 984) + 912) ^ 221372968) == true ? (byte) 1 : (byte) 0));
    }

    public static /* synthetic */ LogTextArea access$000(SwingLogConsoleDialog lllIlllIlllllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlllIlllllIl.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Vector a(SwingLogConsoleDialog lllIllllIIIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIllllIIIlIlI.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v36, types: [boolean, int] */
    public SwingLogConsoleDialog(Frame lllIlllllIIIlIl, QueueAppender lllIlllllIIIlII) {
        super(mS(((cK968.K[11] + 249) ^ 885) - 790947304, cK968.K[4] ^ 903688173, ((cK968.K[4] + 520) ^ 94) - 903644132));
        this.c = new Vector();
        setIconImage(lllIlllllIIIlIl.getIconImage());
        JMenuBar jMenuBar = new JMenuBar();
        JMenu jMenu = new JMenu(mS(cK968.K[14] - 586648898, cK968.K[5] - 1168746788, cK968.K[4] - 903643419));
        JMenuItem jMenuItem = new JMenuItem(mS(cK968.K[7] ^ 249687376, ((cK968.K[12] ^ 401) + 864) ^ 1055414154, ((cK968.K[6] + 244) ^ 242) - 368077274));
        jMenuItem.addActionListener(new menuClear(this));
        jMenu.add(jMenuItem);
        jMenu.addSeparator();
        JCheckBoxMenuItem lllIlllllIIIIII = new JCheckBoxMenuItem(mS(((cK968.K[6] + 388) ^ 247) - 368122237, (-1518186671) + cK968.K[9], cK968.K[3] ^ 954797687));
        lllIlllllIIIIII.setState(Logger.isLocationEnabled());
        lllIlllllIIIIII.addActionListener(new menuRecordLocation(this, lllIlllllIIIIII));
        jMenu.add(lllIlllllIIIIII);
        JCheckBoxMenuItem lllIlllllIIIIII2 = new JCheckBoxMenuItem(mS(cK968.K[13] - 570463705, ((cK968.K[2] + 714) ^ 165) - 1318589247, cK968.K[12] ^ 1055454936));
        lllIlllllIIIIII2.setState(StdOutAppender.enabled);
        lllIlllllIIIIII2.addActionListener(new class_aQ(this, lllIlllllIIIIII2));
        jMenu.add(lllIlllllIIIIII2);
        jMenuBar.add(jMenu);
        if (RuntimeDetect.isJava15()) {
            JMenu jMenu2 = new JMenu(mS(cK968.K[9] - 1518186597, ((cK968.K[9] ^ 808) + 936) ^ 1518188436, ((cK968.K[0] + 194) ^ 441) - 1240712906));
            JMenuItem jMenuItem2 = new JMenuItem(mS((-570463674) + cK968.K[13], cK968.K[6] ^ 368121793, ((cK968.K[15] ^ 262) + 4) ^ 503772831));
            jMenuItem2.addActionListener(new class_aR(this));
            jMenu2.add(jMenuItem2);
            JMenuItem jMenuItem3 = new JMenuItem(mS(((cK968.K[7] ^ 553) + 602) ^ 249688532, ((cK968.K[15] ^ 799) + 720) ^ 503729896, ((cK968.K[10] ^ 391) + 502) ^ 221340869));
            jMenuItem3.addActionListener(new class_aS(this));
            jMenu2.add(jMenuItem3);
            jMenuBar.add(jMenu2);
        }
        setJMenuBar(jMenuBar);
        this.b = new LogTextArea(((cK968.K[5] ^ 574) + 734) ^ 1168748003, cK968.K[7] ^ 249687381, ((cK968.K[7] + 201) ^ 595) - 249686061);
        Font lllIllllIllllll = new Font(mS(cK968.K[13] - 570463635, ((cK968.K[2] + 110) ^ 745) - 1318589301, ((cK968.K[7] ^ 748) + 697) ^ 249646640), cK968.K[3] ^ 954838593, ((cK968.K[2] + 230) ^ 977) - 1318588883);
        this.b.setFont(lllIllllIllllll);
        JScrollPane lllIllllIlllllI = new JScrollPane(this.b);
        lllIllllIlllllI.setAutoscrolls((boolean) (((cK968.K[7] + 871) ^ 141) - 249688169));
        getContentPane().add(lllIllllIlllllI);
        Logger.addAppender(this);
        Logger.removeAppender(lllIlllllIIIlII);
        while (true) {
            LoggingEvent lllIllllIllllIl = lllIlllllIIIlII.poll();
            if (lllIllllIllllIl == null) {
                return;
            } else {
                append(lllIllllIllllIl);
            }
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 11809;
        sArr[1] = -21399;
        sArr[2] = 15847;
        sArr[3] = -16290;
        sArr[4] = -15249;
        sArr[5] = 30785;
        sArr[6] = -18878;
        sArr[7] = -3459;
        sArr[8] = -24983;
        sArr[9] = -3883;
        sArr[10] = -3137;
        sArr[11] = 12950;
        sArr[12] = -20457;
        sArr[13] = 18916;
        sArr[14] = 24908;
        sArr[15] = -18628;
        sArr[16] = 11873;
        sArr[17] = -19337;
        sArr[18] = -6636;
        sArr[19] = 8224;
        sArr[20] = -13258;
        sArr[21] = 12311;
        sArr[22] = -8735;
        sArr[23] = -26059;
        sArr[24] = 7802;
        sArr[25] = -12066;
        sArr[26] = 9102;
        sArr[27] = -5549;
        sArr[28] = -26652;
        sArr[29] = -24067;
        sArr[30] = 30988;
        sArr[31] = -20715;
        sArr[32] = -2535;
        sArr[33] = 13443;
        sArr[34] = 3616;
        sArr[35] = 20535;
        sArr[36] = 29776;
        sArr[37] = 30860;
        sArr[38] = 5667;
        sArr[39] = -19938;
        sArr[40] = -4508;
        sArr[41] = 8471;
        sArr[42] = 15262;
        sArr[43] = -7580;
        sArr[44] = -30736;
        sArr[45] = -7743;
        sArr[46] = -1752;
        sArr[47] = 30504;
        sArr[48] = 13885;
        sArr[49] = 11427;
        sArr[50] = 28042;
        sArr[51] = -8064;
        sArr[52] = -4967;
        sArr[53] = 6261;
        sArr[54] = 13806;
        sArr[55] = -3409;
        sArr[56] = 15989;
        sArr[57] = 30952;
        sArr[58] = 3040;
        sArr[59] = 12855;
        sArr[60] = -18497;
        sArr[61] = -24092;
        sArr[62] = 20889;
        sArr[63] = -24651;
        sArr[64] = -28998;
        sArr[65] = 27748;
        sArr[66] = -10853;
        sArr[67] = 26736;
        sArr[68] = 27785;
        sArr[69] = 20613;
        sArr[70] = 11687;
        sArr[71] = 21121;
        sArr[72] = -425;
        sArr[73] = -24382;
        sArr[74] = 15402;
        sArr[75] = -15805;
        sArr[76] = 22493;
        sArr[77] = 31213;
        sArr[78] = -28344;
        sArr[79] = -8346;
        sArr[80] = -27039;
        sArr[81] = -29597;
        sArr[82] = -6688;
        sArr[83] = -8041;
        sArr[84] = -862;
        sArr[85] = 4286;
        sArr[86] = 13719;
        sArr[87] = 16974;
        sArr[88] = 20006;
        sArr[89] = 10447;
        sArr[90] = 13307;
        sArr[91] = -15792;
        sArr[92] = -8212;
        sArr[93] = 8669;
        sArr[94] = 6493;
        sArr[95] = 16220;
        sArr[96] = -29073;
        sArr[97] = -19371;
        sArr[98] = -2586;
        sArr[99] = -26487;
        sArr[100] = 1172;
        sArr[101] = -10098;
        sArr[102] = -8824;
        sArr[103] = 19145;
        sArr[104] = -26865;
        sArr[105] = 12416;
        sArr[106] = 15204;
        sArr[107] = -1224;
        sArr[108] = 22461;
        sArr[109] = -28290;
        sArr[110] = 6578;
        sArr[111] = 24528;
        sArr[112] = -24877;
        sArr[113] = -15107;
        sArr[114] = -25190;
        sArr[115] = -16143;
        sArr[116] = -31478;
        sArr[117] = -30562;
        sArr[118] = -31371;
        sArr[119] = 8920;
        sArr[120] = 24350;
        sArr[121] = -28527;
        sArr[122] = 25403;
        sArr[123] = 13057;
        sArr[124] = -10347;
        sArr[125] = 31116;
        sArr[126] = -13837;
        sArr[127] = 6115;
        sArr[128] = 26377;
        sArr[129] = 32030;
        sArr[130] = -21167;
        sArr[131] = -3910;
        sArr[132] = 17597;
        sArr[133] = -3909;
        sArr[134] = -17002;
        sArr[135] = -19765;
        sArr[136] = -2289;
        sArr[137] = 6338;
        sArr[138] = 8970;
        sArr[139] = -9519;
        sArr[140] = 20300;
        sArr[141] = 18788;
        sArr[142] = -11865;
        sArr[143] = 28611;
        sArr[144] = -328;
        sArr[145] = 30002;
        sArr[146] = -4687;
        sArr[147] = -30474;
        sArr[148] = -29545;
        sArr[149] = -28493;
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
