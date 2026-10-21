package org.microemu.app;

import emu.aa;
import emu.ab;
import emu.ac;
import emu.ae;
import emu.ag;
import emu.ah;
import emu.ai;
import emu.aj;
import emu.ak;
import emu.al;
import emu.am;
import emu.ao;
import emu.ap;
import emu.aq;
import emu.cK968;
import emu.cless_Loser;
import emu.cless_S;
import emu.menuAboutListener;
import emu.menuLogConsoleListener;
import emu.menuMemoryManagerListener;
import emu.menuOpenMIDletFileListener;
import emu.menuProxyListener;
import emu.menuRecordStoreManagerListener;
import emu.menuScaledDisplayListener;
import emu.menuSelectDeviceListener;
import java.awt.AWTEvent;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.AWTEventListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Vector;
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.KeyStroke;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import org.microemu.EmulatorContext;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.capture.AnimatedGifEncoder;
import org.microemu.app.launcher.Launcher;
import org.microemu.app.ui.Message;
import org.microemu.app.ui.ResponseInterfaceListener;
import org.microemu.app.ui.StatusBarListener;
import org.microemu.app.ui.swing.DropTransferHandler;
import org.microemu.app.ui.swing.EmulatorSlotPanel;
import org.microemu.app.ui.swing.JMRUMenu;
import org.microemu.app.ui.swing.MIDletUrlPanel;
import org.microemu.app.ui.swing.MemoryDialog;
import org.microemu.app.ui.swing.MultiScreenPanel;
import org.microemu.app.ui.swing.ProxyDialog;
import org.microemu.app.ui.swing.RecordStoreManagerDialog;
import org.microemu.app.ui.swing.ResizeDeviceDisplayDialog;
import org.microemu.app.ui.swing.SleepGlassPane;
import org.microemu.app.ui.swing.SwingDeviceComponent;
import org.microemu.app.ui.swing.SwingDisplayComponent;
import org.microemu.app.ui.swing.SwingErrorMessageDialogPanel;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;
import org.microemu.app.ui.swing.SwingSelectDevicePanel;
import org.microemu.app.util.DeviceEntry;
import org.microemu.app.util.MemoryManager;
import org.microemu.app.util.SafeSecurityManager;
import org.microemu.app.util.SingleInstanceManager;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.j2se.J2SEDevice;
import org.microemu.log.Logger;
import org.microemu.log.QueueAppender;
import org.microemu.util.JadMidletEntry;
import org.microemu.util.JadProperties;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/Main.class */
public class Main extends JFrame {
    public /* synthetic */ JRadioButtonMenuItem itemTabbed;
    public /* synthetic */ JCheckBoxMenuItem[] p;
    public static /* synthetic */ Main instance;
    public /* synthetic */ ActionListener K;
    public /* synthetic */ ComponentListener P;
    public /* synthetic */ ActionListener L;
    public static final /* synthetic */ String ABOUT;
    public /* synthetic */ JCheckBoxMenuItem n;
    public /* synthetic */ ActionListener E;
    public /* synthetic */ SleepGlassPane sleepGlassPane;
    public /* synthetic */ ActionListener I;
    public /* synthetic */ boolean isSleeping;
    public /* synthetic */ MultiScreenPanel multiScreenPanel;
    public /* synthetic */ JFileChooser b;
    public /* synthetic */ ActionListener H;
    public /* synthetic */ JMenuItem f;
    public /* synthetic */ JFileChooser d;
    public /* synthetic */ ResizeDeviceDisplayDialog y;
    public /* synthetic */ QueueAppender t;
    public /* synthetic */ SwingDeviceComponent q;
    public /* synthetic */ JMenuItem i;
    public /* synthetic */ ActionListener F;
    public /* synthetic */ ActionListener D;
    public /* synthetic */ ActionListener G;
    public /* synthetic */ JCheckBoxMenuItem m;
    public /* synthetic */ JRadioButtonMenuItem itemGrid;
    public /* synthetic */ MIDletUrlPanel a;
    public /* synthetic */ ActionListener B;
    public /* synthetic */ EmulatorContext emulatorContext;
    public /* synthetic */ JCheckBoxMenuItem itemSyncAll;
    public static final /* synthetic */ String TITLE;
    public /* synthetic */ WindowAdapter Q;
    public /* synthetic */ AnimatedGifEncoder v;
    public /* synthetic */ JCheckBoxMenuItem k;
    public /* synthetic */ JCheckBoxMenuItem l;
    public /* synthetic */ ActionListener M;
    public /* synthetic */ ActionListener J;
    public /* synthetic */ JFileChooser c;
    public /* synthetic */ DeviceEntry u;
    public /* synthetic */ RecordStoreManagerDialog s;
    public /* synthetic */ SwingSelectDevicePanel selectDevicePanel;
    public /* synthetic */ JMenuItem h;
    public /* synthetic */ ActionListener A;
    public /* synthetic */ JButton x;
    public /* synthetic */ MemoryDialog memoryDialog;
    public /* synthetic */ ProxyDialog proxyDialog;
    public /* synthetic */ JMenuItem e;
    public /* synthetic */ SwingLogConsoleDialog r;
    public /* synthetic */ JLabel lblCpuRam;
    public /* synthetic */ StatusBarListener N;
    public /* synthetic */ JMenuItem j;
    public /* synthetic */ ActionListener z;
    public /* synthetic */ JFrame o;
    public /* synthetic */ Timer autoSleepTimer;
    public /* synthetic */ JMenuItem g;
    public /* synthetic */ JLabel w;
    public /* synthetic */ ActionListener C;
    public /* synthetic */ long lastActivityTime;
    public /* synthetic */ ResponseInterfaceListener O;
    public /* synthetic */ Common common;
    private static short[] fD = new short[873];

    public static JFrame p(Main lllIlIIllIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIllIIIlI.o;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ boolean access$000(Main lllIIllIlIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIIllIlIllII.isSleeping;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static String int2str(int[] lllIllIIIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lllIllIIIlIIII = lllIllIIIlIIIl.length - (((cK968.K[11] + 249) ^ 885) - 790947334);
        int lllIllIIIIllll = cK968.K[4] ^ 903688166;
        StringBuffer lllIllIIIIlllI = new StringBuffer();
        int lllIllIIIlIIlI = ((cK968.K[4] + 520) ^ 94) - 903688624;
        while (lllIllIIIlIIlI < lllIllIIIlIIII) {
            lllIllIIIIllll += lllIllIIIlIIIl[lllIllIIIlIIlI];
            lllIllIIIIlllI.append((char) (lllIllIIIlIIIl[lllIllIIIlIIlI] - lllIllIIIlIIII));
            lllIllIIIlIIlI++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if ((lllIllIIIIllll - lllIllIIIlIIIl[lllIllIIIlIIII]) % lllIllIIIlIIII != 0) {
            return null;
        }
        String string = lllIllIIIIlllI.toString();
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
        return string;
    }

    public void updateSyncAllMenu(boolean lllIlIIIlIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (this.itemSyncAll == null || this.itemSyncAll.isSelected() == lllIlIIIlIllIl) {
                return;
            }
            this.itemSyncAll.setSelected(lllIlIIIlIllIl);
        }
    }

    public static SwingLogConsoleDialog a(Main lllIlIIllIllIl, SwingLogConsoleDialog lllIlIIllIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIlIIllIllIl.r = lllIlIIllIllII;
        return lllIlIIllIllII;
    }

    public static AnimatedGifEncoder a(Main lllIlIlIIIlllI, AnimatedGifEncoder lllIlIlIIIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIlIlIIIlllI.v = lllIlIlIIIllIl;
        return lllIlIlIIIllIl;
    }

    public static ResizeDeviceDisplayDialog a(Main lllIlIIIlllIlI, ResizeDeviceDisplayDialog lllIlIIIlllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIlIIIlllIlI.y = lllIlIIIlllIIl;
        return lllIlIIIlllIIl;
    }

    public static /* synthetic */ long access$100(Main lllIIllIlIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIIllIlIlIIl.lastActivityTime;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void updateActiveTitle() {
        String strTrim;
        String strTrim2;
        String name;
        String strTrim3;
        Displayable lllIIllllIllll;
        String strTrim4;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.common == null || this.common.jad == null) {
            if (getTitle().equals(TITLE)) {
                return;
            }
            setTitle(TITLE);
            return;
        }
        JadProperties jadProperties = this.common.jad;
        if (jadProperties.getMainAttributes() == null || jadProperties.getMainAttributes().isEmpty()) {
            if (getTitle().equals(TITLE)) {
                return;
            }
            setTitle(TITLE);
            return;
        }
        String suiteName = jadProperties.getSuiteName();
        if (suiteName == null && jadProperties.getJarURL() == null) {
            if (getTitle().equals(TITLE)) {
                return;
            }
            setTitle(TITLE);
            return;
        }
        Vector lllIIlllIlIIlI = jadProperties.getMidletEntries();
        Vector lllIIlllIlIIIl = jadProperties.getChildrenMidletEntries();
        String lllIIlllIlIIII = null;
        if (!lllIIlllIlIIlI.isEmpty()) {
            JadMidletEntry lllIIlllllIlll = (JadMidletEntry) lllIIlllIlIIlI.get(((cK968.K[11] + 249) ^ 885) - 790947335);
            if (lllIIlllllIlll.getName() != null && !lllIIlllllIlll.getName().trim().isEmpty()) {
                lllIIlllIlIIII = lllIIlllllIlll.getName().trim();
            }
        }
        if (lllIIlllIlIIII == null || lllIIlllIlIIII.isEmpty()) {
            if (suiteName == null || suiteName.trim().isEmpty()) {
                strTrim = TITLE;
            } else {
                strTrim = suiteName.trim();
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            lllIIlllIlIIII = strTrim;
        }
        if (lllIIlllIlIIIl.isEmpty()) {
            if (lllIIlllIlIIlI.size() == (((cK968.K[5] ^ 574) + 734) ^ 1168748022)) {
                JadMidletEntry lllIIllllIIIII = (JadMidletEntry) lllIIlllIlIIlI.get(cK968.K[7] ^ 249687421);
                String lllIIlllIlllll = lllIIllllIIIII.getName();
                if (lllIIlllIlllll != null && !lllIIlllIlllll.trim().isEmpty()) {
                    strTrim3 = lllIIlllIlllll.trim();
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (suiteName != null) {
                    strTrim3 = suiteName.trim();
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    strTrim3 = TITLE;
                }
                String lllIIlllIIIlIl = strTrim3;
                if (getTitle().equals(lllIIlllIIIlIl)) {
                    return;
                }
                setTitle(lllIIlllIIIlIl);
                return;
            }
            MIDlet lllIIlllIIllll = MIDletBridge.getCurrentMIDlet();
            if (lllIIlllIIllll != null && !(lllIIlllIIllll instanceof Launcher)) {
                String lllIIlllIlIllI = lllIIlllIIllll.getClass().getName();
                int lllIIlllIllIll = ((cK968.K[7] + 201) ^ 595) - 249687061;
                while (lllIIlllIllIll < lllIIlllIlIIlI.size()) {
                    JadMidletEntry jadMidletEntry = (JadMidletEntry) lllIIlllIlIIlI.get(lllIIlllIllIll);
                    if (lllIIlllIlIllI.equals(jadMidletEntry.getClassName()) && (name = jadMidletEntry.getName()) != null && !name.trim().isEmpty()) {
                        if (getTitle().equals(name.trim())) {
                            return;
                        }
                        setTitle(name.trim());
                        return;
                    } else {
                        lllIIlllIllIll++;
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
                int lllIIlllIlIlll = cK968.K[13] - 570463774;
                while (lllIIlllIlIlll <= ((cK968.K[2] + 110) ^ 745) - 1318589291) {
                    String lllIIlllIllIII = MIDletBridge.getAppProperty(mS(((cK968.K[7] ^ 748) + 697) ^ 249688682, cK968.K[3] ^ 954838598, ((cK968.K[2] + 230) ^ 977) - 1318544442) + lllIIlllIlIlll);
                    if (lllIIlllIllIII != null && lllIIlllIllIII.indexOf(mS(((cK968.K[7] + 871) ^ 141) - 249688130, ((cK968.K[10] ^ 984) + 912) ^ 221372969, (-1168702449) + cK968.K[5])) != cK968.K[9] - 1518186692) {
                        String strTrim5 = lllIIlllIllIII.substring(((cK968.K[5] ^ 598) + 452) ^ 1168747829, lllIIlllIllIII.indexOf(mS(cK968.K[12] ^ 1055413657, cK968.K[9] ^ 1518186690, ((cK968.K[5] ^ 247) + 229) ^ 1168705411))).trim();
                        if (lllIIlllIlIllI.equals(lllIIlllIllIII.substring(lllIIlllIllIII.lastIndexOf(mS(((cK968.K[14] + 653) ^ 333) - 586649229, ((cK968.K[12] + 434) ^ 403) - 1055413986, cK968.K[7] - 249643079)) + (cK968.K[4] - 903688165)).trim()) && !strTrim5.isEmpty()) {
                            if (getTitle().equals(strTrim5)) {
                                return;
                            }
                            setTitle(strTrim5);
                            return;
                        }
                    }
                    lllIIlllIlIlll++;
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
            if (suiteName == null || suiteName.trim().isEmpty()) {
                strTrim2 = TITLE;
            } else {
                strTrim2 = suiteName.trim();
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            String lllIIlllIIlllI = strTrim2;
            if (getTitle().equals(lllIIlllIIlllI)) {
                return;
            }
            setTitle(lllIIlllIIlllI);
            return;
        }
        if (lllIIlllIlIIIl.size() == (cK968.K[4] ^ 903688167)) {
            JadMidletEntry lllIIlllllIllI = (JadMidletEntry) lllIIlllIlIIIl.get(((cK968.K[4] + 520) ^ 94) - 903688624);
            String name2 = lllIIlllllIllI.getName();
            if (name2 == null || name2.trim().isEmpty()) {
                strTrim4 = lllIIlllIlIIII;
            } else {
                strTrim4 = name2.trim();
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            String lllIIlllIIIlIl2 = strTrim4;
            if (getTitle().equals(lllIIlllIIIlIl2)) {
                return;
            }
            setTitle(lllIIlllIIIlIl2);
            return;
        }
        int lllIIllllIIIlI = cK968.K[14] - 586648941;
        int lllIIllllIIIIl = cK968.K[5] - 1168746791;
        try {
            MIDletAccess lllIIllllIlllI = MIDletBridge.getMIDletAccess();
            if (lllIIllllIlllI != null && lllIIllllIlllI.getDisplayAccess() != null && (lllIIllllIllll = lllIIllllIlllI.getDisplayAccess().getCurrent()) != null) {
                String name3 = lllIIllllIllll.getClass().getName();
                int lllIIlllllIIIl = cK968.K[4] - 903688166;
                while (lllIIlllllIIIl < lllIIlllIlIIIl.size()) {
                    int packageMatchScore = getPackageMatchScore(name3, ((JadMidletEntry) lllIIlllIlIIIl.get(lllIIlllllIIIl)).getClassName());
                    if (packageMatchScore > lllIIllllIIIIl) {
                        lllIIllllIIIIl = packageMatchScore;
                        lllIIllllIIIlI = lllIIlllllIIIl;
                    }
                    lllIIlllllIIIl++;
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
            int i10 = cK968.K[1];
            if (((i10 * (i10 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable th) {
        }
        if (lllIIllllIIIIl <= 0) {
            try {
                Iterator<Map.Entry<Thread, StackTraceElement[]>> it = Thread.getAllStackTraces().entrySet().iterator();
                while (it.hasNext()) {
                    StackTraceElement[] value = it.next().getValue();
                    if (value == null) {
                        int i11 = cK968.K[1];
                        if (((i11 * (i11 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        int lllIIllllIlIIl = cK968.K[7] ^ 249687421;
                        while (lllIIllllIlIIl < value.length) {
                            String className = value[lllIIllllIlIIl].getClassName();
                            if (!className.startsWith(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414159, ((cK968.K[6] + 244) ^ 242) - 368121909, ((cK968.K[6] + 388) ^ 247) - 368079056)) && !className.startsWith(mS((-1518186686) + cK968.K[9], cK968.K[3] ^ 954838599, cK968.K[13] - 570420340)) && !className.startsWith(mS(((cK968.K[2] + 714) ^ 165) - 1318589260, cK968.K[12] ^ 1055413690, cK968.K[9] - 1518143328)) && !className.startsWith(mS(((cK968.K[9] ^ 808) + 936) ^ 1518188444, ((cK968.K[0] + 194) ^ 441) - 1240755544, (-570419837) + cK968.K[13]))) {
                                if (className.startsWith(mS(cK968.K[6] ^ 368121800, ((cK968.K[15] ^ 262) + 4) ^ 503729715, ((cK968.K[7] ^ 553) + 602) ^ 249650550))) {
                                    int i12 = cK968.K[1];
                                    if (((i12 * (i12 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } else {
                                    int lllIIllllIlIll = ((cK968.K[15] ^ 799) + 720) ^ 503729914;
                                    while (lllIIllllIlIll < lllIIlllIlIIIl.size()) {
                                        int lllIIllIllllIl = getPackageMatchScore(className, ((JadMidletEntry) lllIIlllIlIIIl.get(lllIIllllIlIll)).getClassName());
                                        if (lllIIllIllllIl > lllIIllllIIIIl) {
                                            lllIIllllIIIIl = lllIIllIllllIl;
                                            lllIIllllIIIlI = lllIIllllIlIll;
                                        }
                                        lllIIllllIlIll++;
                                        int i13 = cK968.K[1];
                                        if (((i13 * (i13 + 1)) & 1) != 0) {
                                            throw null;
                                        }
                                    }
                                }
                            }
                            lllIIllllIlIIl++;
                            int i14 = cK968.K[1];
                            if (((i14 * (i14 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        int i15 = cK968.K[1];
                        if (((i15 * (i15 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
                int i16 = cK968.K[1];
                if (((i16 * (i16 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (Throwable th2) {
            }
        }
        if (lllIIllllIIIlI != (((cK968.K[10] ^ 391) + 502) ^ (-221372094)) && lllIIllllIIIIl > 0) {
            JadMidletEntry lllIIllllIIlII = (JadMidletEntry) lllIIlllIlIIIl.get(lllIIllllIIIlI);
            String lllIIllllIIIll = lllIIllllIIlII.getName();
            if (lllIIllllIIIll != null && !lllIIllllIIIll.trim().isEmpty()) {
                if (getTitle().equals(lllIIllllIIIll.trim())) {
                    return;
                }
                setTitle(lllIIllllIIIll.trim());
                return;
            }
        }
        if (getTitle().equals(lllIIlllIlIIII)) {
            return;
        }
        setTitle(lllIIlllIlIIII);
    }

    public static QueueAppender n(Main lllIlIIllIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIllIlIII.t;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static JFileChooser b(Main lllIlIlIIlllIl, JFileChooser lllIlIlIIlllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIlIlIIlllIl.b = lllIlIlIIlllII;
        return lllIlIlIIlllII;
    }

    public static JFileChooser f(Main lllIlIlIIllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIlIIllIII.d;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void toggleSleepMode() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.isSleeping) {
            enterSleepMode();
            return;
        }
        wakeUpFromSleep();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public static JCheckBoxMenuItem l(Main lllIlIIlllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIlllIlII.m;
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
        int[] iArr = cK968.K;
        TITLE = int2str(new int[]{85, 82, 95, 92, 45, 82, 122, 130, 121, 110, 129, 124, 127, 5});
        ABOUT = int2str(new int[]{94, 128, 117, 122, 119, 122, 118, 117, 49, 115, 138, 75, 49, 89, 86, 99, 96, 2});
        instance = null;
    }

    public static RecordStoreManagerDialog c(Main lllIlIlIlIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIlIlIllIl.s;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void recordUserActivity() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.lastActivityTime = System.currentTimeMillis();
            Displayable.timeClick = this.lastActivityTime;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void syncViewModeMenu(boolean z) {
        boolean z2;
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.itemTabbed == null || this.itemGrid == null) {
            return;
        }
        this.itemTabbed.setSelected(z);
        JRadioButtonMenuItem jRadioButtonMenuItem = this.itemGrid;
        if (z) {
            z2 = cK968.K[4] ^ 903688166;
        } else {
            i = ((cK968.K[11] + 249) ^ 885) - 790947334;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                z2 = i;
                throw null;
            }
        }
        z2 = i;
        jRadioButtonMenuItem.setSelected(z2);
    }

    public boolean isSleeping() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.isSleeping;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static JFileChooser a(Main lllIlIlIllIIlI, JFileChooser lllIlIlIllIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIlIlIllIIlI.c = lllIlIlIllIIIl;
        return lllIlIlIllIIIl;
    }

    public static JMenuItem u(Main lllIlIIlIIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIlIIllIl.f;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static ActionListener y(Main lllIlIIlIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIlIIIIIl.K;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static MIDletUrlPanel d(Main lllIlIlIlIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIlIlIlIlI.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static JCheckBoxMenuItem o(Main lllIlIIllIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIllIIlIl.l;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static JCheckBoxMenuItem k(Main lllIlIIlllllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIlllllIl.n;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static JMenuItem t(Main lllIlIIlIlIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIlIlIIII.e;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static JMenuItem w(Main lllIlIIlIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIlIIIlll.h;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void updateTitleStatus(double lllIlIIIlIIlII, long lllIlIIIlIIIll, long lllIlIIIlIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        StringBuilder sbAppend = new StringBuilder().append(mS(((cK968.K[11] + 249) ^ 885) - 790947295, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903643913));
        Locale locale = Locale.US;
        String strMS = mS(cK968.K[14] - 586648895, cK968.K[5] - 1168746785, cK968.K[4] - 903643507);
        Object[] objArr = new Object[cK968.K[7] ^ 249687420];
        objArr[((cK968.K[12] ^ 401) + 864) ^ 1055414159] = Double.valueOf(lllIlIIIlIIlII);
        String string = sbAppend.append(String.format(locale, strMS, objArr)).append(mS(((cK968.K[6] + 244) ^ 242) - 368121863, ((cK968.K[6] + 388) ^ 247) - 368122278, (-1518145593) + cK968.K[9])).append(lllIlIIIlIIIll).append(mS(cK968.K[3] ^ 954838653, cK968.K[13] - 570463770, ((cK968.K[2] + 714) ^ 165) - 1318547916)).append(lllIlIIIlIIIlI).append(mS(cK968.K[12] ^ 1055413759, cK968.K[9] - 1518186689, ((cK968.K[9] ^ 808) + 936) ^ 1518147224)).toString();
        if (this.lblCpuRam != null) {
            this.lblCpuRam.setText(string);
        }
        if (this.sleepGlassPane != null && this.isSleeping) {
            this.sleepGlassPane.updateCpuRam(string);
        }
        updateActiveTitle();
    }

    public static void toggleGlobalSleep() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (instance != null) {
            instance.toggleSleepMode();
        }
    }

    public SwingDisplayComponent getActiveDisplayComponent() {
        SwingDisplayComponent displayComponent;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (this.multiScreenPanel == null || this.multiScreenPanel.getActiveSlot() == null || (displayComponent = this.multiScreenPanel.getActiveSlot().getDisplayComponent()) == null) ? (SwingDisplayComponent) this.emulatorContext.getDisplayComponent() : displayComponent;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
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
    public void enterSleepMode() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.isSleeping) {
            return;
        }
        this.isSleeping = ((cK968.K[11] + 249) ^ 885) - 790947334;
        if (this.sleepGlassPane == null) {
            this.sleepGlassPane = new SleepGlassPane(this);
            setGlassPane(this.sleepGlassPane);
        }
        if (this.lblCpuRam != null) {
            this.sleepGlassPane.updateCpuRam(this.lblCpuRam.getText());
        }
        this.sleepGlassPane.setVisible(cK968.K[4] ^ 903688167);
        this.sleepGlassPane.requestFocusInWindow();
        this.sleepGlassPane.repaint();
    }

    public static JFileChooser b(Main lllIlIlIllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIlIllIllI.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Component createContents(Container container) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.q = new SwingDeviceComponent();
        this.multiScreenPanel = new MultiScreenPanel(this);
        return this.multiScreenPanel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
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
    public void wakeUpFromSleep() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.isSleeping) {
            this.isSleeping = ((cK968.K[11] + 249) ^ 885) - 790947335;
            this.lastActivityTime = System.currentTimeMillis();
            Displayable.timeClick = this.lastActivityTime;
            if (this.sleepGlassPane != null) {
                this.sleepGlassPane.setVisible(cK968.K[4] ^ 903688166);
            }
            if (this.multiScreenPanel != null) {
                this.multiScreenPanel.requestFocusInWindow();
                this.multiScreenPanel.repaint();
            }
            repaint();
        }
    }

    public static JMenuItem h(Main lllIlIlIIIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIlIIIIllI.i;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v57, types: [boolean, int] */
    public boolean setDevice(DeviceEntry lllIlIlllllIIl) {
        Rectangle lllIllIIIIIIIl;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        DeviceFactory.getDevice();
        try {
            ClassLoader lllIllIIIIIIII = getClass().getClassLoader();
            if (lllIlIlllllIIl.getFileName() != null) {
                URL[] lllIllIIIIIIlI = new URL[((cK968.K[11] + 249) ^ 885) - 790947334];
                lllIllIIIIIIlI[cK968.K[4] ^ 903688166] = new File(Config.getConfigPath(), lllIlIlllllIIl.getFileName()).toURI().toURL();
                lllIllIIIIIIII = Common.createExtensionsClassLoader(lllIllIIIIIIlI);
            }
            this.emulatorContext.getDeviceFontManager().init();
            DeviceImpl lllIlIllllllll = DeviceImpl.create(this.emulatorContext, lllIllIIIIIIII, lllIlIlllllIIl.getDescriptorLocation(), J2SEDevice.class);
            this.u = lllIlIlllllIIl;
            DeviceDisplayImpl deviceDisplayImpl = (DeviceDisplayImpl) lllIlIllllllll.getDeviceDisplay();
            if (deviceDisplayImpl.isResizable() && (lllIllIIIIIIIl = Config.getDeviceEntryDisplaySize(lllIlIlllllIIl)) != null) {
                deviceDisplayImpl.setDisplayRectangle(lllIllIIIIIIIl);
            }
            this.common.setDevice(lllIlIllllllll);
            updateDevice();
            return ((cK968.K[4] + 520) ^ 94) - 903688623;
        } catch (MalformedURLException lllIlIllllllIl) {
            Message.error(mS(cK968.K[14] - 586648873, cK968.K[5] - 1168746770, cK968.K[4] - 903646248), mS(cK968.K[7] ^ 249687333, ((cK968.K[12] ^ 401) + 864) ^ 1055414168, ((cK968.K[6] + 244) ^ 242) - 368079181) + Message.getCauseMessage(lllIlIllllllIl), lllIlIllllllIl);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return ((cK968.K[7] ^ 553) + 602) ^ 249688494;
        } catch (IOException lllIlIllllllII) {
            Message.error(mS(((cK968.K[6] + 388) ^ 247) - 368122220, (-1518186670) + cK968.K[9], cK968.K[3] ^ 954797567), mS(cK968.K[13] - 570463687, ((cK968.K[2] + 714) ^ 165) - 1318589248, cK968.K[12] ^ 1055454035) + Message.getCauseMessage(lllIlIllllllII), lllIlIllllllII);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
            return ((cK968.K[7] ^ 553) + 602) ^ 249688494;
        } catch (Throwable lllIlIlllllIll) {
            Message.error(mS(cK968.K[9] - 1518186624, ((cK968.K[9] ^ 808) + 936) ^ 1518188422, ((cK968.K[0] + 194) ^ 441) - 1240713639), mS((-570463687) + cK968.K[13], cK968.K[6] ^ 368121795, ((cK968.K[15] ^ 262) + 4) ^ 503769306) + Message.getCauseMessage(lllIlIlllllIll), lllIlIlllllIll);
            return ((cK968.K[7] ^ 553) + 602) ^ 249688494;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v243 */
    /* JADX WARN: Type inference failed for: r0v290 */
    /* JADX WARN: Type inference failed for: r0v291 */
    /* JADX WARN: Type inference failed for: r0v292 */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.awt.Frame, org.microemu.app.Main] */
    /* JADX WARN: Type inference failed for: r1v106, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v119, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v127, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v137, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v146, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v195, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v207, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v221, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v236, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v250, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r32v0, types: [boolean] */
    public Main(DeviceEntry deviceEntry) throws Throwable {
        this.isSleeping = ((cK968.K[11] + 249) ^ 885) - 790947335;
        this.lastActivityTime = System.currentTimeMillis();
        instance = this;
        this.selectDevicePanel = null;
        this.a = null;
        this.c = null;
        this.d = null;
        this.lblCpuRam = new JLabel(mS(cK968.K[4] ^ 903688073, ((cK968.K[4] + 520) ^ 94) - 903688597, cK968.K[14] - 586601184));
        this.lblCpuRam.setFont(new Font(mS(cK968.K[5] - 1168746653, cK968.K[4] - 903688160, cK968.K[7] ^ 249647513), ((cK968.K[12] ^ 401) + 864) ^ 1055414159, ((cK968.K[6] + 244) ^ 242) - 368121903));
        this.w = new JLabel("");
        this.x = new JButton(mS(((cK968.K[6] + 388) ^ 247) - 368122143, (-1518186685) + cK968.K[9], cK968.K[3] ^ 954798979));
        this.y = null;
        this.emulatorContext = new cless_Loser(this);
        this.z = new menuOpenMIDletFileListener(this);
        this.A = new aj(this);
        this.B = new ak(this);
        this.C = new al(this);
        this.D = new am(this);
        this.E = new ao(this);
        this.F = new ap(this);
        this.G = new aq(this);
        this.H = new menuRecordStoreManagerListener(this);
        this.I = new menuLogConsoleListener(this);
        this.J = new menuAboutListener(this);
        this.K = new cless_S(this);
        this.L = new menuSelectDeviceListener(this);
        this.M = new menuScaledDisplayListener(this);
        this.N = new aa(this);
        this.O = new ab(this);
        this.P = new ac(this);
        this.Q = new ae(this);
        this.t = new QueueAppender(cK968.K[13] - 570462751);
        Logger.addAppender(this.t);
        JMenuBar jMenuBar = new JMenuBar();
        JMenu jMenu = new JMenu(mS(((cK968.K[2] + 714) ^ 165) - 1318589121, cK968.K[12] ^ 1055413690, cK968.K[9] - 1518138185));
        this.e = new JMenuItem(mS(((cK968.K[9] ^ 808) + 936) ^ 1518188297, ((cK968.K[0] + 194) ^ 441) - 1240755538, (-570414836) + cK968.K[13]));
        this.e.addActionListener(this.z);
        jMenu.add(this.e);
        this.f = new JMenuItem(mS(cK968.K[6] ^ 368121721, ((cK968.K[15] ^ 262) + 4) ^ 503729701, ((cK968.K[7] ^ 553) + 602) ^ 249643897));
        this.f.addActionListener(this.A);
        jMenu.add(this.f);
        JMenuItem jMenuItem = new JMenuItem(mS(((cK968.K[15] ^ 799) + 720) ^ 503729733, ((cK968.K[10] ^ 391) + 502) ^ 221372081, ((cK968.K[5] ^ 574) + 734) ^ 1168709896));
        jMenuItem.setAccelerator(KeyStroke.getKeyStroke(cK968.K[7] ^ 249687338, ((cK968.K[7] + 201) ^ 595) - 249687059));
        jMenuItem.addActionListener(this.B);
        jMenu.add(jMenuItem);
        jMenu.addSeparator();
        JMRUMenu jMRUMenu = new JMRUMenu(mS(cK968.K[13] - 570463572, ((cK968.K[2] + 110) ^ 745) - 1318589294, ((cK968.K[7] ^ 748) + 697) ^ 249644112));
        jMRUMenu.addActionListener(new ag(this));
        Config.getUrlsMRU().setListener(jMRUMenu);
        jMenu.add(jMRUMenu);
        jMenu.addSeparator();
        this.h = new JMenuItem(mS(cK968.K[3] ^ 954838685, ((cK968.K[2] + 230) ^ 977) - 1318588880, ((cK968.K[7] + 871) ^ 141) - 249653248));
        this.h.addActionListener(this.C);
        jMenu.add(this.h);
        jMenu.addSeparator();
        JMenuItem jMenuItem2 = new JMenuItem(mS(((cK968.K[10] ^ 984) + 912) ^ 221373123, (-1168746787) + cK968.K[5], cK968.K[9] - 1518151168));
        jMenuItem2.setAccelerator(KeyStroke.getKeyStroke(((cK968.K[5] ^ 598) + 452) ^ 1168747876, cK968.K[12] ^ 1055413692));
        jMenuItem2.addActionListener(this.K);
        jMenu.add(jMenuItem2);
        JMenu jMenu2 = new JMenu(mS(cK968.K[9] ^ 1518186540, ((cK968.K[5] ^ 247) + 229) ^ 1168747186, ((cK968.K[14] + 653) ^ 333) - 586613540));
        this.g = new JMenuItem(mS(((cK968.K[12] + 434) ^ 403) - 1055413741, cK968.K[7] - 249687405, cK968.K[4] - 903652264));
        this.g.addActionListener(this.L);
        jMenu2.add(this.g);
        JMenu jMenu3 = new JMenu(mS(((cK968.K[8] + 526) ^ 443) - 406611509, ((cK968.K[2] + 374) ^ 28) - 1318589044, ((cK968.K[0] + 905) ^ 804) - 1240718879));
        jMenu2.add(jMenu3);
        this.p = new JCheckBoxMenuItem[((cK968.K[7] + 448) ^ 742) - 249687512];
        for (int i = cK968.K[6] ^ 368121812; i < this.p.length; i++) {
            this.p[i] = new JCheckBoxMenuItem(mS(cK968.K[15] ^ 503729697, ((cK968.K[6] ^ 601) + 152) ^ 368121383, (-1055380788) + cK968.K[12]) + (i + (-586648938) + cK968.K[14]));
            this.p[i].setActionCommand("" + (i + (cK968.K[9] ^ 1518186689)));
            this.p[i].addActionListener(this.M);
            jMenu3.add(this.p[i]);
        }
        this.i = new JMenuItem(mS(cK968.K[15] ^ 503729699, ((cK968.K[1] ^ 30) + 292) ^ 740172910, ((cK968.K[4] ^ 742) + 309) ^ 903720790));
        this.i.addActionListener(this.D);
        jMenu2.add(this.i);
        this.j = new JMenuItem(mS((-1168746490) + cK968.K[5], (-368121800) + cK968.K[6], cK968.K[5] - 1168712770));
        this.j.setEnabled((boolean) (((cK968.K[5] ^ 211) + 1000) ^ 1168747996));
        this.j.addActionListener(this.E);
        jMenu2.add(this.j);
        this.n = new JCheckBoxMenuItem(mS(cK968.K[1] ^ 740172402, cK968.K[11] ^ 790946932, (-1318554228) + cK968.K[2]));
        this.n.addActionListener(this.G);
        this.k = new JCheckBoxMenuItem(mS(((cK968.K[12] + 867) ^ 979) - 1055414700, ((cK968.K[1] ^ 190) + 944) ^ 740173744, ((cK968.K[8] ^ 210) + 669) ^ 406650640));
        this.k.setState((boolean) (((cK968.K[15] + 270) ^ 378) - 503730488));
        this.k.addActionListener(this.F);
        jMenu2.add(this.k);
        this.m = new JCheckBoxMenuItem(mS((-1168746444) + cK968.K[5], cK968.K[0] ^ 1240755214, ((cK968.K[12] + 489) ^ 949) - 1055373551));
        this.m.setState((boolean) (cK968.K[13] ^ 570463775));
        this.m.addActionListener(this.H);
        jMenu2.add(this.m);
        this.l = new JCheckBoxMenuItem(mS((-1518186324) + cK968.K[9], ((cK968.K[11] + 676) ^ 182) - 790947744, ((cK968.K[1] + 674) ^ 554) - 740133483));
        this.l.setState((boolean) (((cK968.K[14] + 175) ^ 988) - 586649031));
        this.l.addActionListener(this.I);
        jMenu2.add(this.l);
        jMenu2.addSeparator();
        JCheckBoxMenuItem jCheckBoxMenuItem = new JCheckBoxMenuItem(mS(cK968.K[6] - 368121434, cK968.K[14] - 586648923, ((cK968.K[13] ^ 588) + 511) ^ 570427703));
        jCheckBoxMenuItem.setState((boolean) (cK968.K[15] ^ 503729973));
        jCheckBoxMenuItem.addActionListener(new ah(this));
        jMenu2.add(jCheckBoxMenuItem);
        JMenu jMenu4 = new JMenu(mS((-368121417) + cK968.K[6], cK968.K[9] ^ 1518186695, (-903650819) + cK968.K[4]));
        JMenuItem jMenuItem3 = new JMenuItem(mS((-570463376) + cK968.K[13], cK968.K[10] ^ 221371717, cK968.K[9] ^ 1518150217));
        jMenuItem3.addActionListener(this.J);
        jMenu4.add(jMenuItem3);
        JMenuItem jMenuItem4 = new JMenuItem(mS(cK968.K[7] ^ 249687273, cK968.K[5] ^ 1168746786, ((cK968.K[11] ^ 816) + 132) ^ 790918542));
        jMenuItem4.addActionListener(new menuProxyListener(this));
        jMenu4.add(jMenuItem4);
        jMenu4.add(this.n);
        JMenuItem jMenuItem5 = new JMenuItem(mS(((cK968.K[5] ^ 761) + 817) ^ 1168748182, cK968.K[11] - 790946923, cK968.K[8] - 406573003));
        jMenuItem5.addActionListener(new menuMemoryManagerListener(this));
        jMenu4.add(jMenuItem5);
        jMenu4.addSeparator();
        JMenu jMenu5 = new JMenu(mS((-1055413271) + cK968.K[12], cK968.K[6] ^ 368121797, (-570425145) + cK968.K[13]));
        this.itemGrid = new JRadioButtonMenuItem(mS(((cK968.K[11] ^ 187) + 807) ^ 790947409, cK968.K[12] - 1055413656, ((cK968.K[11] ^ 453) + 138) ^ 790891692));
        this.itemTabbed = new JRadioButtonMenuItem(mS((-570463297) + cK968.K[13], ((cK968.K[13] + 726) ^ 591) - 570464925, ((cK968.K[2] + 620) ^ 883) - 1318527274));
        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(this.itemGrid);
        buttonGroup.add(this.itemTabbed);
        jMenu5.add(this.itemGrid);
        jMenu5.add(this.itemTabbed);
        MenuListener menuListener = new MenuListener() { // from class: org.microemu.app.Main.1
            private static short[] fD = new short[6];

            static {
                mS_i0(fD);
            }

            public void menuCanceled(MenuEvent menuEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v14 */
            /* JADX WARN: Type inference failed for: r0v33 */
            /* JADX WARN: Type inference failed for: r0v34 */
            /* JADX WARN: Type inference failed for: r0v35 */
            /* JADX WARN: Type inference failed for: r1v17, types: [boolean] */
            /* JADX WARN: Type inference failed for: r1v37 */
            /* JADX WARN: Type inference failed for: r1v38 */
            /* JADX WARN: Type inference failed for: r8v0, types: [boolean] */
            public void menuSelected(MenuEvent menuEvent) {
                ?? EqualsIgnoreCase;
                ?? r1;
                int i2;
                int i3;
                int i4;
                int i5 = cK968.K[0];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                }
                if (Main.this.multiScreenPanel == null) {
                    EqualsIgnoreCase = mS(((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648934, cK968.K[5] - 1168703541).equalsIgnoreCase(Config.getTabViewMode());
                } else if (Main.this.multiScreenPanel.getViewMode() == MultiScreenPanel.ViewMode.TABBED) {
                    i4 = ((cK968.K[11] + 249) ^ 885) - 790947334;
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        EqualsIgnoreCase = i4;
                        throw null;
                    }
                } else {
                    i3 = cK968.K[4] ^ 903688166;
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        EqualsIgnoreCase = i3;
                        throw null;
                    }
                }
                EqualsIgnoreCase = i3;
                EqualsIgnoreCase = i4;
                ?? r8 = EqualsIgnoreCase;
                Main.this.itemTabbed.setSelected((boolean) r8);
                JRadioButtonMenuItem jRadioButtonMenuItem = Main.this.itemGrid;
                if (r8 == 0) {
                    i2 = cK968.K[4] - 903688165;
                    int i8 = cK968.K[1];
                    if (((i8 * (i8 + 1)) & 1) != 0) {
                        r1 = i2;
                        throw null;
                    }
                } else {
                    r1 = cK968.K[7] ^ 249687421;
                }
                r1 = i2;
                jRadioButtonMenuItem.setSelected((boolean) r1);
            }

            public void menuDeselected(MenuEvent menuEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                }
            }

            private static void mS_i0(short[] sArr) {
                sArr[0] = -6619;
                sArr[1] = -9123;
                sArr[2] = -10788;
                sArr[3] = 24673;
                sArr[4] = 27754;
                sArr[5] = 28744;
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
        };
        jMenu5.addMenuListener(menuListener);
        jMenu4.addMenuListener(menuListener);
        this.itemGrid.addActionListener(new ActionListener() { // from class: org.microemu.app.Main.2
            public void actionPerformed(ActionEvent actionEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                } else if (Main.this.multiScreenPanel != null) {
                    Main.this.multiScreenPanel.setViewMode(MultiScreenPanel.ViewMode.GRID);
                }
            }
        });
        this.itemTabbed.addActionListener(new ActionListener() { // from class: org.microemu.app.Main.3
            public void actionPerformed(ActionEvent actionEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                } else if (Main.this.multiScreenPanel != null) {
                    Main.this.multiScreenPanel.setViewMode(MultiScreenPanel.ViewMode.TABBED);
                }
            }
        });
        jMenu4.add(jMenu5);
        this.itemSyncAll = new JCheckBoxMenuItem(mS(cK968.K[8] - 406610551, cK968.K[2] ^ 1318588710, ((cK968.K[8] + 48) ^ 190) - 406552907));
        this.itemSyncAll.setToolTipText(mS((-1168746270) + cK968.K[5], ((cK968.K[11] ^ 914) + 634) ^ 790948437, cK968.K[0] - 1240696253));
        this.itemSyncAll.addActionListener(new ActionListener() { // from class: org.microemu.app.Main.4
            public void actionPerformed(ActionEvent actionEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                } else if (Main.this.multiScreenPanel != null) {
                    Main.this.multiScreenPanel.setSyncAll(Main.this.itemSyncAll.isSelected());
                }
            }
        });
        jMenu4.add(this.itemSyncAll);
        jMenuBar.add(jMenu);
        jMenuBar.add(jMenu2);
        jMenuBar.add(jMenu4);
        jMenuBar.add(Box.createHorizontalGlue());
        JPanel jPanel = new JPanel(new FlowLayout(((cK968.K[1] + 985) ^ 675) - 740173189, ((cK968.K[2] ^ 956) + 614) ^ 1318589694, cK968.K[6] ^ 368121813));
        jPanel.setOpaque((boolean) (cK968.K[13] ^ 570463775));
        JButton jButton = new JButton(mS(((cK968.K[5] ^ 689) + 519) ^ 1168748452, (-1240755225) + cK968.K[0], cK968.K[9] - 1518122483));
        jButton.setToolTipText(mS(((cK968.K[2] + 742) ^ 138) - 1318589002, (-1518186639) + cK968.K[9], ((cK968.K[8] + 772) ^ 387) - 406546487));
        jButton.setFocusable((boolean) (((cK968.K[10] ^ 8) + 57) ^ 221371777));
        jButton.setFont(new Font(mS(((cK968.K[12] + 843) ^ 814) - 1055414201, ((cK968.K[5] + 225) ^ 558) - 1168746519, (-903625827) + cK968.K[4]), ((cK968.K[15] ^ 707) + 213) ^ 503729866, cK968.K[1] - 740172607));
        jButton.setForeground(new Color(cK968.K[6] - 368121602, cK968.K[8] - 406611018, ((cK968.K[9] ^ 766) + 227) ^ 1518187272));
        jButton.setPreferredSize(new Dimension(cK968.K[9] ^ 1518186717, (-570463753) + cK968.K[13]));
        jButton.setMargin(new Insets((-586648940) + cK968.K[14], (-1168746791) + cK968.K[5], ((cK968.K[10] ^ 166) + 589) ^ 221372467, cK968.K[1] - 740172619));
        jButton.setCursor(new Cursor(cK968.K[14] ^ 586648928));
        jButton.addActionListener(new ActionListener() { // from class: org.microemu.app.Main.5
            public void actionPerformed(ActionEvent actionEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                } else if (Main.this.multiScreenPanel != null) {
                    Main.this.multiScreenPanel.closeAllGames();
                }
            }
        });
        final JButton jButton2 = new JButton(mS(cK968.K[9] - 1518186054, cK968.K[9] ^ 1518186690, (-1318526084) + cK968.K[2]));
        jButton2.setToolTipText(mS(cK968.K[15] ^ 503729483, ((cK968.K[9] ^ 56) + 877) ^ 1518187632, (-406548212) + cK968.K[8]));
        jButton2.setFocusable((boolean) (cK968.K[1] ^ 740172619));
        jButton2.setFont(new Font(mS(cK968.K[7] - 249686799, ((cK968.K[2] + 979) ^ 834) - 1318590378, (-790884598) + cK968.K[11]), cK968.K[10] - 221371712, (-1168746778) + cK968.K[5]));
        jButton2.setPreferredSize(new Dimension(((cK968.K[8] + 209) ^ 95) - 406611198, cK968.K[8] - 406611036));
        jButton2.setMargin(new Insets(cK968.K[2] ^ 1318588712, ((cK968.K[11] + 194) ^ 96) - 790947163, cK968.K[7] ^ 249687421, ((cK968.K[5] + 135) ^ 754) - 1168747356));
        jButton2.setCursor(new Cursor(((cK968.K[12] ^ 712) + 409) ^ 1055414531));
        jButton2.addActionListener(new ActionListener() { // from class: org.microemu.app.Main.6
            public void actionPerformed(ActionEvent actionEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                } else if (Main.this.multiScreenPanel != null) {
                    Main.this.multiScreenPanel.showTabListMenu(jButton2, ((cK968.K[11] + 249) ^ 885) - 790947335, jButton2.getHeight());
                }
            }
        });
        JButton jButton3 = new JButton(mS(((cK968.K[4] ^ 380) + 542) ^ 903688750, cK968.K[9] ^ 1518186690, ((cK968.K[8] + 392) ^ 986) - 406548191));
        jButton3.setToolTipText(mS(((cK968.K[4] + 653) ^ 202) - 903688226, cK968.K[11] - 790946925, ((cK968.K[6] + 361) ^ 319) - 368070603));
        jButton3.setFocusable((boolean) (cK968.K[4] - 903688166));
        jButton3.setFont(new Font(mS((-249687283) + cK968.K[7], cK968.K[6] ^ 368121810, cK968.K[9] - 1518138335), ((cK968.K[2] ^ 609) + 498) ^ 1318589754, ((cK968.K[8] ^ 600) + 747) ^ 406612251));
        jButton3.setPreferredSize(new Dimension(cK968.K[10] - 221371682, (-1168746769) + cK968.K[5]));
        jButton3.setMargin(new Insets(((cK968.K[10] ^ 481) + 66) ^ 221371619, (-503729973) + cK968.K[15], ((cK968.K[8] + 466) ^ 149) - 406611665, cK968.K[4] - 903688166));
        jButton3.setCursor(new Cursor(((cK968.K[10] ^ 717) + 402) ^ 221372691));
        jButton3.addActionListener(new ActionListener() { // from class: org.microemu.app.Main.7
            public void actionPerformed(ActionEvent actionEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                } else if (Main.this.multiScreenPanel != null) {
                    Main.this.multiScreenPanel.addNewTab();
                }
            }
        });
        JButton jButton4 = new JButton(mS(cK968.K[9] - 1518186016, ((cK968.K[11] ^ 714) + 722) ^ 790948228, ((cK968.K[11] ^ 17) + 604) ^ 790900710));
        jButton4.setToolTipText(mS((-406610382) + cK968.K[8], ((cK968.K[1] + 151) ^ 971) - 740171800, cK968.K[10] ^ 221321015));
        jButton4.setFocusable((boolean) (((cK968.K[13] ^ 820) + 234) ^ 570463765));
        jButton4.setFont(new Font(mS(((cK968.K[5] ^ 722) + 958) ^ 1168748345, (-1055413688) + cK968.K[12], cK968.K[4] ^ 903713538), ((cK968.K[8] ^ 726) + 52) ^ 406611673, cK968.K[15] ^ 503729979));
        jButton4.setPreferredSize(new Dimension(((cK968.K[15] + 339) ^ 343) - 503730625, ((cK968.K[13] ^ 183) + 231) ^ 570464153));
        jButton4.setMargin(new Insets(cK968.K[5] ^ 1168746791, cK968.K[13] ^ 570463775, (-368121812) + cK968.K[6], (-1518186691) + cK968.K[9]));
        jButton4.setCursor(new Cursor(((cK968.K[14] ^ 311) + 387) ^ 586649042));
        jButton4.addActionListener(new ActionListener() { // from class: org.microemu.app.Main.8
            public void actionPerformed(ActionEvent actionEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                } else if (Main.this.multiScreenPanel != null) {
                    Main.this.multiScreenPanel.removeActiveTab();
                }
            }
        });
        jPanel.add(jButton);
        jPanel.add(jButton2);
        jPanel.add(jButton3);
        jPanel.add(jButton4);
        jMenuBar.add(jPanel);
        setJMenuBar(jMenuBar);
        setTitle(TITLE);
        setIconImage(Toolkit.getDefaultToolkit().getImage(Main.class.getResource(mS(cK968.K[9] - 1518185998, cK968.K[2] ^ 1318588734, cK968.K[6] ^ 368171679))));
        addWindowListener(this.Q);
        Config.loadConfig(deviceEntry, this.emulatorContext);
        MemoryManager.getInstance().start(this);
        Logger.setLocationEnabled(Config.isLogConsoleLocationEnabled());
        Rectangle window = Config.getWindow(mS((-1240754511) + cK968.K[0], cK968.K[6] - 368121808, cK968.K[1] - 740119592), new Rectangle(cK968.K[1] - 740172519, ((cK968.K[14] ^ 612) + 549) ^ 586649929, ((cK968.K[9] + 589) ^ 558) - 1518185790, cK968.K[1] - 740171919));
        if (window.width <= cK968.K[6] - 368121612 || window.height <= (((cK968.K[8] ^ 45) + 650) ^ 406611489)) {
            setLocation(window.x, window.y);
            setSize(cK968.K[9] - 1518185667, ((cK968.K[14] ^ 517) + 171) ^ 586650280);
        } else {
            setBounds(window.x, window.y, window.width, window.height);
        }
        getContentPane().add(createContents(getContentPane()), mS((-1318587993) + cK968.K[2], ((cK968.K[15] ^ 957) + 544) ^ 503729838, ((cK968.K[1] + 778) ^ 646) - 740123638));
        syncViewModeMenu(this.multiScreenPanel != null ? this.multiScreenPanel.getViewMode() == MultiScreenPanel.ViewMode.TABBED ? ((cK968.K[10] + 573) ^ 425) - 221372115 : ((cK968.K[0] + 283) ^ 90) - 1240755567 : mS(((cK968.K[6] ^ 44) + 534) ^ 368122075, cK968.K[8] ^ 406611060, ((cK968.K[13] + 799) ^ 683) - 570415578).equalsIgnoreCase(Config.getTabViewMode()));
        this.selectDevicePanel = new SwingSelectDevicePanel(this.emulatorContext);
        this.common = new Common(this.emulatorContext);
        this.common.setStatusBarListener(this.N);
        this.common.setResponseInterfaceListener(this.O);
        this.common.loadImplementationsFromConfig();
        this.x.addActionListener(new ai(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new BorderLayout(((cK968.K[8] ^ 504) + 630) ^ 406611976, (-1318588712) + cK968.K[2]));
        jPanel2.setBorder(BorderFactory.createEmptyBorder(((cK968.K[2] + 974) ^ 376) - 1318589836, ((cK968.K[11] + 823) ^ 263) - 790947505, cK968.K[6] - 368121810, cK968.K[14] ^ 586648938));
        jPanel2.add(this.lblCpuRam, mS(cK968.K[14] - 586648209, ((cK968.K[2] + 400) ^ 923) - 1318588703, ((cK968.K[2] + 795) ^ 392) - 1318540376));
        jPanel2.add(this.w, mS(((cK968.K[4] + 447) ^ 960) - 903688086, ((cK968.K[14] + 908) ^ 928) - 586650450, ((cK968.K[14] ^ 789) + 579) ^ 586633313));
        jPanel2.add(this.x, mS(cK968.K[7] ^ 249687970, (-903688162) + cK968.K[4], cK968.K[2] - 1318539041));
        getContentPane().add(jPanel2, mS(((cK968.K[10] ^ 222) + 36) ^ 221372193, (-221371707) + cK968.K[10], ((cK968.K[9] ^ 699) + 268) ^ 1518170154));
        Message.addListener(new SwingErrorMessageDialogPanel(this));
        this.q.setTransferHandler(new DropTransferHandler());
        initSleepController();
    }

    public static SwingLogConsoleDialog m(Main lllIlIIlllIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIlllIIIl.r;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void clearLogs() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.t != null) {
            this.t.clear();
        }
        if (this.r != null) {
            this.r.clearLog();
        }
    }

    public static ResizeDeviceDisplayDialog z(Main lllIlIIIlllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIIlllllI.y;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static JCheckBoxMenuItem j(Main lllIlIlIIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIlIIIIIII.k;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static JMenuItem v(Main lllIlIIlIIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIlIIlIlI.g;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static DeviceEntry q(Main lllIlIIlIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIlIlllll.u;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void updateTitleMemory(long lllIIllIllIIll, long lllIIllIllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String lllIIllIllIlIl = mS(((cK968.K[11] + 249) ^ 885) - 790946591, cK968.K[4] ^ 903688160, ((cK968.K[4] + 520) ^ 94) - 903638582) + lllIIllIllIIll + mS(cK968.K[14] - 586648880, cK968.K[5] - 1168746786, cK968.K[4] - 903646811) + lllIIllIllIllI + mS(cK968.K[7] ^ 249687356, ((cK968.K[12] ^ 401) + 864) ^ 1055414157, ((cK968.K[6] + 244) ^ 242) - 368080687);
        if (this.lblCpuRam != null) {
            this.lblCpuRam.setText(lllIIllIllIlIl);
        }
        if (this.sleepGlassPane == null || !this.isSleeping) {
            return;
        }
        this.sleepGlassPane.updateCpuRam(lllIIllIllIlIl);
    }

    public static JLabel s(Main lllIlIIlIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIlIlIIll.w;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static JMenuItem i(Main lllIlIlIIIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIlIIIIIll.j;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static JFileChooser e(Main lllIlIlIlIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIlIlIIIIl.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static JFileChooser c(Main lllIlIlIIlIlII, JFileChooser lllIlIlIIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIlIlIIlIlII.d = lllIlIlIIlIIll;
        return lllIlIlIIlIIll;
    }

    public static RecordStoreManagerDialog a(Main lllIlIIllllIIl, RecordStoreManagerDialog lllIlIIllllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIlIIllllIIl.s = lllIlIIllllIII;
        return lllIlIIllllIII;
    }

    public Main() throws Throwable {
        this((DeviceEntry) null);
    }

    public static Main getInstance() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return instance;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static MIDletUrlPanel a(Main lllIlIlIlIIllI, MIDletUrlPanel lllIlIlIlIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIlIlIlIIllI.a = lllIlIlIlIIlIl;
        return lllIlIlIlIIlIl;
    }

    public static void updateGlobalActivity() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (instance != null) {
            instance.recordUserActivity();
        }
    }

    public static JFrame a(Main lllIlIIlIllIII, JFrame lllIlIIlIlIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIlIIlIllIII.o = lllIlIIlIlIlll;
        return lllIlIIlIlIlll;
    }

    public static JCheckBoxMenuItem[] r(Main lllIlIIlIlllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIlIlllII.p;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static AnimatedGifEncoder g(Main lllIlIlIIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIlIIIlIIl.v;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public void updateDevice() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.q.init();
        setResizable(((cK968.K[11] + 249) ^ 885) - 790947334);
        if (getWidth() <= (cK968.K[4] ^ 903687982) || getHeight() <= ((cK968.K[4] + 520) ^ 94) - 903688424) {
            Rectangle window = Config.getWindow(mS(cK968.K[14] - 586648225, cK968.K[5] - 1168746787, cK968.K[4] - 903635139), new Rectangle(cK968.K[7] ^ 249687321, ((cK968.K[12] ^ 401) + 864) ^ 1055414251, ((cK968.K[6] + 244) ^ 242) - 368120890, ((cK968.K[6] + 388) ^ 247) - 368121587));
            if (window.width <= (-1518186491) + cK968.K[9] || window.height <= (cK968.K[3] ^ 954838665)) {
                setSize(cK968.K[13] - 570462751, ((cK968.K[2] + 714) ^ 165) - 1318588571);
                setLocationRelativeTo(null);
            } else {
                setBounds(window.x, window.y, window.width, window.height);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        if (this.multiScreenPanel != null) {
            this.multiScreenPanel.requestFocusInWindow();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v55, types: [boolean, int] */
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
    public static void main(String[] lllIlIllIIIIll) throws Throwable {
        Rectangle deviceEntryDisplaySize;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            System.setSecurityManager(new SafeSecurityManager());
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable lllIlIllIIlIll) {
            Logger.error(mS(((cK968.K[11] + 249) ^ 885) - 790946585, cK968.K[4] ^ 903688184, ((cK968.K[4] + 520) ^ 94) - 903637904), lllIlIllIIlIll);
        }
        ArrayList lllIlIllIIIIlI = new ArrayList();
        StringBuffer lllIlIllIIIIIl = new StringBuffer();
        int lllIlIllIIlIlI = cK968.K[14] - 586648940;
        while (lllIlIllIIlIlI < lllIlIllIIIIll.length) {
            lllIlIllIIIIlI.add(lllIlIllIIIIll[lllIlIllIIlIlI]);
            if (lllIlIllIIIIIl.length() != 0) {
                lllIlIllIIIIIl.append(mS(cK968.K[5] - 1168746011, cK968.K[4] - 903688164, cK968.K[7] ^ 249640223));
            }
            lllIlIllIIIIIl.append(mS(((cK968.K[12] ^ 401) + 864) ^ 1055413377, ((cK968.K[6] + 244) ^ 242) - 368121913, ((cK968.K[6] + 388) ^ 247) - 368066582)).append(lllIlIllIIIIll[lllIlIllIIlIlI]).append(mS((-1518185908) + cK968.K[9], cK968.K[3] ^ 954838592, cK968.K[13] - 570408033));
            lllIlIllIIlIlI++;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (lllIlIllIIIIlI.contains(mS(((cK968.K[2] + 714) ^ 165) - 1318588487, cK968.K[12] ^ 1055413684, cK968.K[9] - 1518130741))) {
            Headless.main(lllIlIllIIIIll);
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (!SingleInstanceManager.checkSingleInstance(lllIlIllIIIIll)) {
            SafeSecurityManager.setAllowExit(((cK968.K[9] ^ 808) + 936) ^ 1518188434);
            System.exit(((cK968.K[0] + 194) ^ 441) - 1240755557);
            return;
        }
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Exception lllIlIllIIlIIl) {
            Logger.error((Throwable) lllIlIllIIlIIl);
        }
        Main main = new Main();
        SingleInstanceManager.setActivationListener(new SingleInstanceManager.ActivationListener() { // from class: org.microemu.app.Main.11
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v13, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r1v16, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r1v19, types: [boolean, int] */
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
            @Override // org.microemu.app.util.SingleInstanceManager.ActivationListener
            public void onActivate(String[] lIlllIIIIIllIIl) {
                int i6 = cK968.K[0];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                }
                if (Main.this.getExtendedState() == ((cK968.K[11] + 249) ^ 885) - 790947334) {
                    Main.this.setExtendedState(cK968.K[4] ^ 903688166);
                }
                Main.this.setVisible(((cK968.K[4] + 520) ^ 94) - 903688623);
                Main.this.setAlwaysOnTop(cK968.K[14] - 586648939);
                Main.this.toFront();
                Main.this.requestFocus();
                Main.this.setAlwaysOnTop(cK968.K[5] - 1168746791);
                if (lIlllIIIIIllIIl == null || lIlllIIIIIllIIl.length <= 0) {
                    return;
                }
                int lIlllIIIIIllIll = cK968.K[4] - 903688166;
                while (lIlllIIIIIllIll < lIlllIIIIIllIIl.length) {
                    if (Common.isMIDletUrlExtension(lIlllIIIIIllIIl[lIlllIIIIIllIll])) {
                        File file = new File(lIlllIIIIIllIIl[lIlllIIIIIllIll]);
                        if (file.exists() && Main.this.multiScreenPanel != null) {
                            EmulatorSlotPanel lIlllIIIIIlllIl = null;
                            for (EmulatorSlotPanel lIlllIIIIIlllll : Main.this.multiScreenPanel.getAllSlots()) {
                                if (lIlllIIIIIlllll.getCurrentState() == EmulatorSlotPanel.State.EMPTY) {
                                    lIlllIIIIIlllIl = lIlllIIIIIlllll;
                                    int i7 = cK968.K[1];
                                    if (((i7 * (i7 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    break;
                                }
                                int i8 = cK968.K[1];
                                if (((i8 * (i8 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                            if (lIlllIIIIIlllIl == null) {
                                Main.this.multiScreenPanel.addNewTab();
                                List<EmulatorSlotPanel> lIlllIIIIIllllI = Main.this.multiScreenPanel.getAllSlots();
                                lIlllIIIIIlllIl = lIlllIIIIIllllI.get(lIlllIIIIIllllI.size() - (cK968.K[7] ^ 249687420));
                            }
                            Main.this.multiScreenPanel.setActiveSlot(lIlllIIIIIlllIl);
                            lIlllIIIIIlllIl.loadGame(file);
                            int i9 = cK968.K[1];
                            if (((i9 * (i9 + 1)) & 1) != 0) {
                                throw null;
                            }
                            return;
                        }
                    }
                    lIlllIIIIIllIll++;
                    int i10 = cK968.K[1];
                    if (((i10 * (i10 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
        });
        if (lllIlIllIIIIll.length > 0) {
            Logger.debug(mS((-570462981) + cK968.K[13], cK968.K[6] ^ 368121821, ((cK968.K[15] ^ 262) + 4) ^ 503748058), lllIlIllIIIIIl.toString());
        }
        if (main.common.initParams(lllIlIllIIIIlI, main.selectDevicePanel.getSelectedDeviceEntry(), J2SEDevice.class)) {
            main.u = main.selectDevicePanel.getSelectedDeviceEntry();
            DeviceDisplayImpl deviceDisplayImpl = (DeviceDisplayImpl) DeviceFactory.getDevice().getDeviceDisplay();
            if (deviceDisplayImpl.isResizable() && (deviceEntryDisplaySize = Config.getDeviceEntryDisplaySize(main.u)) != null) {
                deviceDisplayImpl.setDisplayRectangle(deviceEntryDisplaySize);
            }
        }
        main.updateDevice();
        main.validate();
        main.setVisible(((cK968.K[7] ^ 553) + 602) ^ 249688495);
        if (Config.isWindowOnStart(mS(((cK968.K[15] ^ 799) + 720) ^ 503729625, ((cK968.K[10] ^ 391) + 502) ^ 221372087, ((cK968.K[5] ^ 574) + 734) ^ 1168732602))) {
            main.I.actionPerformed((ActionEvent) null);
            main.l.setSelected(cK968.K[7] ^ 249687420);
        }
        if (Config.isWindowOnStart(mS(((cK968.K[7] + 201) ^ 595) - 249686248, cK968.K[13] - 570463757, ((cK968.K[2] + 110) ^ 745) - 1318532392))) {
            main.H.actionPerformed((ActionEvent) null);
            main.m.setSelected(((cK968.K[7] ^ 748) + 697) ^ 249688651);
        }
        Displayable.enableAutoSleep = Config.isAutoSleepEnabled();
        main.n.setSelected(Displayable.enableAutoSleep);
        try {
            lllIlIllIIIIlI.iterator().next();
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (NoSuchElementException e) {
        }
        if (lllIlIllIIIIll.length > 0) {
            int lllIlIllIIIlIl = cK968.K[3] ^ 954838593;
            while (lllIlIllIIIlIl < lllIlIllIIIIll.length) {
                if (Common.isMIDletUrlExtension(lllIlIllIIIIll[lllIlIllIIIlIl])) {
                    File lllIlIllIIIllI = new File(lllIlIllIIIIll[lllIlIllIIIlIl]);
                    if (lllIlIllIIIllI.exists() && main.multiScreenPanel != null) {
                        main.multiScreenPanel.getSlot(((cK968.K[2] + 230) ^ 977) - 1318588894).loadGame(lllIlIllIIIllI);
                        int i7 = cK968.K[1];
                        if (((i7 * (i7 + 1)) & 1) == 0) {
                            break;
                        } else {
                            throw null;
                        }
                    }
                }
                lllIlIllIIIlIl++;
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        main.addComponentListener(main.P);
        main.O.stateChanged(((cK968.K[7] + 871) ^ 141) - 249688168);
    }

    public int getPackageMatchScore(String lllIlIIIIlIIIl, String lllIlIIIIlIIII) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lllIlIIIIlIIIl == null || lllIlIIIIlIIII == null) {
            return ((cK968.K[11] + 249) ^ 885) - 790947336;
        }
        if (lllIlIIIIlIIIl.equals(lllIlIIIIlIIII)) {
            return cK968.K[4] ^ 903678198;
        }
        int lllIlIIIIIllll = lllIlIIIIlIIII.lastIndexOf(((cK968.K[4] + 520) ^ 94) - 903688578);
        if (lllIlIIIIIllll != cK968.K[14] - 586648941) {
            String lllIlIIIIlIlII = lllIlIIIIlIIII.substring(cK968.K[5] - 1168746791, lllIlIIIIIllll + (cK968.K[4] - 903688165));
            if (lllIlIIIIlIIIl.startsWith(lllIlIIIIlIlII)) {
                return lllIlIIIIlIlII.length() * (cK968.K[7] ^ 249687415);
            }
            int lllIlIIIIlIIll = lllIlIIIIIllll;
            do {
                int iLastIndexOf = lllIlIIIIlIIII.lastIndexOf(((cK968.K[12] ^ 401) + 864) ^ 1055414177, lllIlIIIIlIIll - (((cK968.K[6] + 244) ^ 242) - 368121913));
                lllIlIIIIlIIll = iLastIndexOf;
                if (iLastIndexOf != ((cK968.K[6] + 388) ^ 247) - 368122288) {
                    String lllIlIIIIlIlIl = lllIlIIIIlIIII.substring((-1518186691) + cK968.K[9], lllIlIIIIlIIll + (cK968.K[3] ^ 954838592));
                    if (lllIlIIIIlIIIl.startsWith(lllIlIIIIlIlIl)) {
                        return lllIlIIIIlIlIl.length();
                    }
                    i = cK968.K[1];
                }
            } while (((i * (i + 1)) & 1) == 0);
            throw null;
        }
        return cK968.K[13] - 570463776;
    }

    public static StatusBarListener x(Main lllIlIIlIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIlIIIlII.N;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static SwingDeviceComponent a(Main lllIlIlIlllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIlIlllIIl.q;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void initSleepController() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.sleepGlassPane = new SleepGlassPane(this);
        setGlassPane(this.sleepGlassPane);
        try {
            Toolkit.getDefaultToolkit().addAWTEventListener(new AWTEventListener() { // from class: org.microemu.app.Main.9
                public void eventDispatched(AWTEvent lIIlIllIIIlllI) {
                    int i2 = cK968.K[0];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        try {
                            throw null;
                        } catch (Throwable unused2) {
                            throw null;
                        }
                    }
                    if (!(lIIlIllIIIlllI instanceof KeyEvent)) {
                        if (lIIlIllIIIlllI instanceof MouseEvent) {
                            MouseEvent lIIlIllIIlIIII = (MouseEvent) lIIlIllIIIlllI;
                            if (lIIlIllIIlIIII.getID() == cK968.K[14] - 586648439) {
                                if (!Main.access$000(Main.this)) {
                                    Main.this.recordUserActivity();
                                    return;
                                } else {
                                    Main.this.wakeUpFromSleep();
                                    lIIlIllIIlIIII.consume();
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    KeyEvent lIIlIllIIlIIIl = (KeyEvent) lIIlIllIIIlllI;
                    if (lIIlIllIIlIIIl.getID() == ((cK968.K[11] + 249) ^ 885) - 790946934) {
                        if (lIIlIllIIlIIIl.getKeyCode() == (cK968.K[4] ^ 903688122) || lIIlIllIIlIIIl.getKeyChar() == ((cK968.K[4] + 520) ^ 94) - 903688532) {
                            Main.this.toggleSleepMode();
                            lIIlIllIIlIIIl.consume();
                            return;
                        } else {
                            if (Main.access$000(Main.this)) {
                                Main.this.wakeUpFromSleep();
                                lIIlIllIIlIIIl.consume();
                                return;
                            }
                            Main.this.recordUserActivity();
                        }
                    }
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }, 24L);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable lllIlIlllIIlII) {
            Logger.error(mS(((cK968.K[11] + 249) ^ 885) - 790946504, cK968.K[4] ^ 903688140, ((cK968.K[4] + 520) ^ 94) - 903634423), lllIlIlllIIlII);
        }
        this.autoSleepTimer = new Timer(cK968.K[14] - 586647940, new ActionListener() { // from class: org.microemu.app.Main.10
            public void actionPerformed(ActionEvent actionEvent) {
                int i3 = cK968.K[0];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else {
                    if (!Displayable.enableAutoSleep || Main.access$000(Main.this) || System.currentTimeMillis() - Main.access$100(Main.this) < 300000) {
                        return;
                    }
                    Main.this.enterSleepMode();
                }
            }
        });
        this.autoSleepTimer.start();
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 32293;
        sArr[1] = -23445;
        sArr[2] = 7644;
        sArr[3] = -8097;
        sArr[4] = -25496;
        sArr[5] = 12295;
        sArr[6] = -512;
        sArr[7] = 4673;
        sArr[8] = -8553;
        sArr[9] = -7928;
        sArr[10] = 17402;
        sArr[11] = 19051;
        sArr[12] = 20463;
        sArr[13] = -32232;
        sArr[14] = 4427;
        sArr[15] = -14553;
        sArr[16] = 20042;
        sArr[17] = 25696;
        sArr[18] = -12802;
        sArr[19] = -28603;
        sArr[20] = -27554;
        sArr[21] = -16266;
        sArr[22] = -4551;
        sArr[23] = 16908;
        sArr[24] = 30290;
        sArr[25] = -20227;
        sArr[26] = 5045;
        sArr[27] = 2686;
        sArr[28] = 8136;
        sArr[29] = 10721;
        sArr[30] = 31002;
        sArr[31] = 30520;
        sArr[32] = -27121;
        sArr[33] = 13443;
        sArr[34] = 32254;
        sArr[35] = 30760;
        sArr[36] = 5185;
        sArr[37] = -26503;
        sArr[38] = 13851;
        sArr[39] = 14851;
        sArr[40] = -18860;
        sArr[41] = -22273;
        sArr[42] = -31815;
        sArr[43] = 14977;
        sArr[44] = -4087;
        sArr[45] = 18882;
        sArr[46] = -32469;
        sArr[47] = -20697;
        sArr[48] = 26172;
        sArr[49] = 3232;
        sArr[50] = 7729;
        sArr[51] = 22647;
        sArr[52] = -25466;
        sArr[53] = 30824;
        sArr[54] = -8734;
        sArr[55] = -3435;
        sArr[56] = -18839;
        sArr[57] = -18212;
        sArr[58] = -13253;
        sArr[59] = -9682;
        sArr[60] = -14429;
        sArr[61] = -17972;
        sArr[62] = 10622;
        sArr[63] = -26722;
        sArr[64] = -4443;
        sArr[65] = 27664;
        sArr[66] = 1423;
        sArr[67] = -12179;
        sArr[68] = 19567;
        sArr[69] = 18543;
        sArr[70] = 1476;
        sArr[71] = -21891;
        sArr[72] = 24129;
        sArr[73] = -16140;
        sArr[74] = 11304;
        sArr[75] = 20997;
        sArr[76] = 22421;
        sArr[77] = -1618;
        sArr[78] = -20121;
        sArr[79] = 20359;
        sArr[80] = 26250;
        sArr[81] = -9090;
        sArr[82] = 7681;
        sArr[83] = 20572;
        sArr[84] = -5025;
        sArr[85] = 4223;
        sArr[86] = -6732;
        sArr[87] = -28019;
        sArr[88] = -10730;
        sArr[89] = -5942;
        sArr[90] = -13334;
        sArr[91] = -7615;
        sArr[92] = 12233;
        sArr[93] = -17970;
        sArr[94] = 16803;
        sArr[95] = 3999;
        sArr[96] = -10660;
        sArr[97] = 29798;
        sArr[98] = -539;
        sArr[99] = 20570;
        sArr[100] = 19571;
        sArr[101] = 79;
        sArr[102] = 24137;
        sArr[103] = 14984;
        sArr[104] = 22118;
        sArr[105] = 18639;
        sArr[106] = -27717;
        sArr[107] = 656;
        sArr[108] = 6168;
        sArr[109] = 23099;
        sArr[110] = -9868;
        sArr[111] = -10321;
        sArr[112] = 3780;
        sArr[113] = -23320;
        sArr[114] = -8826;
        sArr[115] = 18655;
        sArr[116] = -29464;
        sArr[117] = 30944;
        sArr[118] = 3519;
        sArr[119] = -7498;
        sArr[120] = -28916;
        sArr[121] = -6027;
        sArr[122] = 2907;
        sArr[123] = -29963;
        sArr[124] = 10128;
        sArr[125] = 417;
        sArr[126] = 2534;
        sArr[127] = -24677;
        sArr[128] = 3730;
        sArr[129] = 3352;
        sArr[130] = -6764;
        sArr[131] = -10037;
        sArr[132] = -29481;
        sArr[133] = -3857;
        sArr[134] = 3504;
        sArr[135] = -13695;
        sArr[136] = 26330;
        sArr[137] = -26493;
        sArr[138] = -31985;
        sArr[139] = -9515;
        sArr[140] = -22687;
        sArr[141] = -30336;
        sArr[142] = 2487;
        sArr[143] = 24530;
        sArr[144] = 22156;
        sArr[145] = 32003;
        sArr[146] = -8812;
        sArr[147] = -18264;
        sArr[148] = 5313;
        sArr[149] = -1799;
        sArr[150] = 17751;
        sArr[151] = 27281;
        sArr[152] = 14055;
        sArr[153] = -30574;
        sArr[154] = 8977;
        sArr[155] = 6887;
        sArr[156] = -26769;
        sArr[157] = -13962;
        sArr[158] = 22987;
        sArr[159] = -2106;
        sArr[160] = -18709;
        sArr[161] = 24435;
        sArr[162] = 16011;
        sArr[163] = 13184;
        sArr[164] = -24679;
        sArr[165] = 15219;
        sArr[166] = 28396;
        sArr[167] = 20910;
        sArr[168] = 7540;
        sArr[169] = -11299;
        sArr[170] = -22301;
        sArr[171] = 26936;
        sArr[172] = 19648;
        sArr[173] = 14628;
        sArr[174] = 21004;
        sArr[175] = 12284;
        sArr[176] = 1825;
        sArr[177] = -15179;
        sArr[178] = -17071;
        sArr[179] = -14022;
        sArr[180] = -27333;
        sArr[181] = 8404;
        sArr[182] = -721;
        sArr[183] = 8930;
        sArr[184] = -2390;
        sArr[185] = -6054;
        sArr[186] = -15476;
        sArr[187] = -7469;
        sArr[188] = -14492;
        sArr[189] = -20201;
        sArr[190] = 8666;
        sArr[191] = 20444;
        sArr[192] = 18136;
        sArr[193] = -13110;
        sArr[194] = 15687;
        sArr[195] = -1778;
        sArr[196] = -6893;
        sArr[197] = -26316;
        sArr[198] = 11629;
        sArr[199] = 29382;
        sArr[200] = 18077;
        sArr[201] = -26546;
        sArr[202] = 898;
        sArr[203] = -30063;
        sArr[204] = 5932;
        sArr[205] = 8475;
        sArr[206] = -3582;
        sArr[207] = 28674;
        sArr[208] = -8425;
        sArr[209] = -773;
        sArr[210] = -19049;
        sArr[211] = -12088;
        sArr[212] = -25391;
        sArr[213] = -9974;
        sArr[214] = -2771;
        sArr[215] = 15112;
        sArr[216] = 26334;
        sArr[217] = 2183;
        sArr[218] = 11183;
        sArr[219] = -5406;
        sArr[220] = 9964;
        sArr[221] = -20220;
        sArr[222] = -6073;
        sArr[223] = -18845;
        sArr[224] = -166;
        sArr[225] = 19858;
        sArr[226] = 9489;
        sArr[227] = -30314;
        sArr[228] = 15669;
        sArr[229] = -32492;
        sArr[230] = 29963;
        sArr[231] = 2892;
        sArr[232] = 4000;
        sArr[233] = -30199;
        sArr[234] = -21751;
        sArr[235] = -1161;
        sArr[236] = 9990;
        sArr[237] = -18171;
        sArr[238] = -16296;
        sArr[239] = 22055;
        sArr[240] = 12107;
        sArr[241] = -29343;
        sArr[242] = 25852;
        sArr[243] = 4421;
        sArr[244] = 7518;
        sArr[245] = -3722;
        sArr[246] = -13091;
        sArr[247] = 11031;
        sArr[248] = 5981;
        sArr[249] = -5624;
        sArr[250] = -13632;
        sArr[251] = -23673;
        sArr[252] = 14105;
        sArr[253] = 24886;
        sArr[254] = -2047;
        sArr[255] = -18915;
        sArr[256] = 16162;
        sArr[257] = -8804;
        sArr[258] = -741;
        sArr[259] = -3746;
        sArr[260] = -15009;
        sArr[261] = 12691;
        sArr[262] = 31951;
        sArr[263] = -13527;
        sArr[264] = -20625;
        sArr[265] = 21018;
        sArr[266] = 2770;
        sArr[267] = -3175;
        sArr[268] = -6365;
        sArr[269] = -11996;
        sArr[270] = 10259;
        sArr[271] = -12786;
        sArr[272] = -22727;
        sArr[273] = -10869;
        sArr[274] = -21208;
        sArr[275] = 6479;
        sArr[276] = -23176;
        sArr[277] = 29018;
        sArr[278] = 9399;
        sArr[279] = 23409;
        sArr[280] = -26809;
        sArr[281] = -30286;
        sArr[282] = 23323;
        sArr[283] = 15214;
        sArr[284] = 1804;
        sArr[285] = 4349;
        sArr[286] = 14458;
        sArr[287] = -8586;
        sArr[288] = -18543;
        sArr[289] = 3379;
        sArr[290] = -11056;
        sArr[291] = -18011;
        sArr[292] = 15794;
        sArr[293] = -7762;
        sArr[294] = 15525;
        sArr[295] = 17279;
        sArr[296] = 22359;
        sArr[297] = -22080;
        sArr[298] = 2857;
        sArr[299] = -13442;
        sArr[300] = -4390;
        sArr[301] = 18581;
        sArr[302] = -8115;
        sArr[303] = -12691;
        sArr[304] = 18288;
        sArr[305] = 21860;
        sArr[306] = 23783;
        sArr[307] = -1621;
        sArr[308] = 17836;
        sArr[309] = 29028;
        sArr[310] = -4961;
        sArr[311] = -23694;
        sArr[312] = 28472;
        sArr[313] = -24143;
        sArr[314] = -9492;
        sArr[315] = -23557;
        sArr[316] = 32443;
        sArr[317] = -3915;
        sArr[318] = -12056;
        sArr[319] = -8559;
        sArr[320] = 8122;
        sArr[321] = -18992;
        sArr[322] = 7363;
        sArr[323] = 10600;
        sArr[324] = 17763;
        sArr[325] = 16947;
        sArr[326] = -23427;
        sArr[327] = -15432;
        sArr[328] = -4100;
        sArr[329] = 10600;
        sArr[330] = 25184;
        sArr[331] = 11303;
        sArr[332] = -12615;
        sArr[333] = -18219;
        sArr[334] = 24737;
        sArr[335] = 11965;
        sArr[336] = 30658;
        sArr[337] = 13820;
        sArr[338] = -9093;
        sArr[339] = 20992;
        sArr[340] = -12802;
        sArr[341] = -15904;
        sArr[342] = 21613;
        sArr[343] = 5062;
        sArr[344] = 26636;
        sArr[345] = 20861;
        sArr[346] = 21105;
        sArr[347] = 17400;
        sArr[348] = -12671;
        sArr[349] = -6014;
        sArr[350] = 6363;
        sArr[351] = -14630;
        sArr[352] = 2047;
        sArr[353] = -18925;
        sArr[354] = 15535;
        sArr[355] = 29073;
        sArr[356] = -25174;
        sArr[357] = 25026;
        sArr[358] = 19589;
        sArr[359] = 21442;
        sArr[360] = 20485;
        sArr[361] = -17999;
        sArr[362] = -11671;
        sArr[363] = 23496;
        sArr[364] = 24148;
        sArr[365] = 22643;
        sArr[366] = 28842;
        sArr[367] = 11921;
        sArr[368] = 30613;
        sArr[369] = -18929;
        sArr[370] = -29556;
        sArr[371] = -11821;
        sArr[372] = -2604;
        sArr[373] = -1528;
        sArr[374] = -27481;
        sArr[375] = 13210;
        sArr[376] = 28640;
        sArr[377] = -24181;
        sArr[378] = 16915;
        sArr[379] = -27671;
        sArr[380] = 18029;
        sArr[381] = 28788;
        sArr[382] = 16587;
        sArr[383] = -20551;
        sArr[384] = 14001;
        sArr[385] = -11149;
        sArr[386] = -10872;
        sArr[387] = 30847;
        sArr[388] = -13166;
        sArr[389] = -24458;
        sArr[390] = 7663;
        sArr[391] = 8880;
        sArr[392] = -29066;
        sArr[393] = -32537;
        sArr[394] = 13283;
        sArr[395] = -27730;
        sArr[396] = -12724;
        sArr[397] = 24637;
        sArr[398] = 6434;
        sArr[399] = -2321;
        sArr[400] = -28669;
        sArr[401] = 26025;
        sArr[402] = -11196;
        sArr[403] = -26083;
        sArr[404] = -21009;
        sArr[405] = -17946;
        sArr[406] = -11197;
        sArr[407] = 11300;
        sArr[408] = -22551;
        sArr[409] = -22239;
        sArr[410] = -26020;
        sArr[411] = -1141;
        sArr[412] = -22995;
        sArr[413] = -8116;
        sArr[414] = 4355;
        sArr[415] = 20259;
        sArr[416] = -10200;
        sArr[417] = -19019;
        sArr[418] = 31967;
        sArr[419] = -7689;
        sArr[420] = -23046;
        sArr[421] = -24018;
        sArr[422] = -21190;
        sArr[423] = -31778;
        sArr[424] = -2139;
        sArr[425] = 8675;
        sArr[426] = -19846;
        sArr[427] = -9267;
        sArr[428] = -16813;
        sArr[429] = -20388;
        sArr[430] = -32645;
        sArr[431] = 11972;
        sArr[432] = 16363;
        sArr[433] = 7667;
        sArr[434] = -9102;
        sArr[435] = -32390;
        sArr[436] = -514;
        sArr[437] = 23005;
        sArr[438] = 5331;
        sArr[439] = 19374;
        sArr[440] = -23434;
        sArr[441] = -11552;
        sArr[442] = -26273;
        sArr[443] = -18271;
        sArr[444] = -14805;
        sArr[445] = -27602;
        sArr[446] = 898;
        sArr[447] = -641;
        sArr[448] = -9015;
        sArr[449] = 9862;
        sArr[450] = 18435;
        sArr[451] = 21047;
        sArr[452] = -31150;
        sArr[453] = -29923;
        sArr[454] = 18473;
        sArr[455] = -28568;
        sArr[456] = 27824;
        sArr[457] = 29423;
        sArr[458] = -15971;
        sArr[459] = 26736;
        sArr[460] = 23910;
        sArr[461] = 21531;
        sArr[462] = 25426;
        sArr[463] = -23182;
        sArr[464] = 5129;
        sArr[465] = -22909;
        sArr[466] = -14318;
        sArr[467] = -1495;
        sArr[468] = 17984;
        sArr[469] = 14970;
        sArr[470] = -14309;
        sArr[471] = -16264;
        sArr[472] = -15276;
        sArr[473] = 4863;
        sArr[474] = 8623;
        sArr[475] = -32640;
        sArr[476] = -31224;
        sArr[477] = -25589;
        sArr[478] = -21740;
        sArr[479] = 17919;
        sArr[480] = 31798;
        sArr[481] = -18752;
        sArr[482] = -28867;
        sArr[483] = 27444;
        sArr[484] = -12467;
        sArr[485] = -31959;
        sArr[486] = 32568;
        sArr[487] = 2299;
        sArr[488] = 3263;
        sArr[489] = 10803;
        sArr[490] = -32364;
        sArr[491] = 22763;
        sArr[492] = -29323;
        sArr[493] = -13416;
        sArr[494] = -13340;
        sArr[495] = -6655;
        sArr[496] = -6906;
        sArr[497] = 3762;
        sArr[498] = -20657;
        sArr[499] = 4696;
    }

    private static void mS_i1(short[] sArr) {
        sArr[500] = 32573;
        sArr[501] = 13113;
        sArr[502] = -28886;
        sArr[503] = 26892;
        sArr[504] = -31535;
        sArr[505] = 6724;
        sArr[506] = 16806;
        sArr[507] = -16323;
        sArr[508] = -4775;
        sArr[509] = -3131;
        sArr[510] = 11160;
        sArr[511] = -14954;
        sArr[512] = -23367;
        sArr[513] = -12482;
        sArr[514] = 6128;
        sArr[515] = -7569;
        sArr[516] = 24226;
        sArr[517] = -23932;
        sArr[518] = -26683;
        sArr[519] = -10114;
        sArr[520] = -21194;
        sArr[521] = 29372;
        sArr[522] = 31036;
        sArr[523] = 24622;
        sArr[524] = 7618;
        sArr[525] = 13243;
        sArr[526] = -19552;
        sArr[527] = -8699;
        sArr[528] = 25779;
        sArr[529] = 22051;
        sArr[530] = -24642;
        sArr[531] = -28061;
        sArr[532] = -10648;
        sArr[533] = -19798;
        sArr[534] = 14275;
        sArr[535] = 22827;
        sArr[536] = -6978;
        sArr[537] = -11577;
        sArr[538] = 8631;
        sArr[539] = -26498;
        sArr[540] = -8686;
        sArr[541] = -19413;
        sArr[542] = -31888;
        sArr[543] = -25212;
        sArr[544] = -891;
        sArr[545] = 30289;
        sArr[546] = -6194;
        sArr[547] = 21079;
        sArr[548] = 20060;
        sArr[549] = 23096;
        sArr[550] = -22479;
        sArr[551] = 2165;
        sArr[552] = 9419;
        sArr[553] = -29996;
        sArr[554] = -7738;
        sArr[555] = -20339;
        sArr[556] = 3379;
        sArr[557] = -27622;
        sArr[558] = -23683;
        sArr[559] = 3451;
        sArr[560] = 32040;
        sArr[561] = -2494;
        sArr[562] = -35;
        sArr[563] = -26040;
        sArr[564] = -16825;
        sArr[565] = -19895;
        sArr[566] = -30685;
        sArr[567] = -26491;
        sArr[568] = -2917;
        sArr[569] = 11112;
        sArr[570] = 28951;
        sArr[571] = -18209;
        sArr[572] = 25971;
        sArr[573] = 7026;
        sArr[574] = -19513;
        sArr[575] = 5569;
        sArr[576] = 21734;
        sArr[577] = -4288;
        sArr[578] = -30857;
        sArr[579] = -7524;
        sArr[580] = -26981;
        sArr[581] = 1393;
        sArr[582] = 6270;
        sArr[583] = -14421;
        sArr[584] = 4975;
        sArr[585] = 32220;
        sArr[586] = 28186;
        sArr[587] = -22735;
        sArr[588] = -21821;
        sArr[589] = -21278;
        sArr[590] = 23701;
        sArr[591] = -13647;
        sArr[592] = -27720;
        sArr[593] = -5767;
        sArr[594] = 30855;
        sArr[595] = 21900;
        sArr[596] = 10637;
        sArr[597] = 9599;
        sArr[598] = -22304;
        sArr[599] = -22597;
        sArr[600] = -25581;
        sArr[601] = 11761;
        sArr[602] = -2305;
        sArr[603] = 26436;
        sArr[604] = -23854;
        sArr[605] = 11384;
        sArr[606] = -19290;
        sArr[607] = 2724;
        sArr[608] = 5067;
        sArr[609] = -28323;
        sArr[610] = -3948;
        sArr[611] = -6791;
        sArr[612] = -3712;
        sArr[613] = -10884;
        sArr[614] = 28881;
        sArr[615] = 26508;
        sArr[616] = -19632;
        sArr[617] = -2559;
        sArr[618] = -456;
        sArr[619] = -10478;
        sArr[620] = -21854;
        sArr[621] = -4931;
        sArr[622] = -7179;
        sArr[623] = -27148;
        sArr[624] = -6889;
        sArr[625] = 9901;
        sArr[626] = -26807;
        sArr[627] = -1260;
        sArr[628] = 30506;
        sArr[629] = -27836;
        sArr[630] = 32540;
        sArr[631] = -24358;
        sArr[632] = -27489;
        sArr[633] = -19894;
        sArr[634] = -22142;
        sArr[635] = 201;
        sArr[636] = 15701;
        sArr[637] = 23076;
        sArr[638] = -19518;
        sArr[639] = 19939;
        sArr[640] = 17640;
        sArr[641] = -14626;
        sArr[642] = -26789;
        sArr[643] = 23298;
        sArr[644] = -233;
        sArr[645] = -25773;
        sArr[646] = 22286;
        sArr[647] = 16619;
        sArr[648] = -27473;
        sArr[649] = -21780;
        sArr[650] = 12690;
        sArr[651] = 16603;
        sArr[652] = 28005;
        sArr[653] = -25510;
        sArr[654] = 5073;
        sArr[655] = -8749;
        sArr[656] = -17164;
        sArr[657] = 7886;
        sArr[658] = 5995;
        sArr[659] = -7439;
        sArr[660] = 32523;
        sArr[661] = 4835;
        sArr[662] = -2299;
        sArr[663] = -3800;
        sArr[664] = 25967;
        sArr[665] = -7204;
        sArr[666] = -14124;
        sArr[667] = 20891;
        sArr[668] = -15062;
        sArr[669] = 31554;
        sArr[670] = -3461;
        sArr[671] = -11215;
        sArr[672] = -13002;
        sArr[673] = -4159;
        sArr[674] = 28397;
        sArr[675] = 29498;
        sArr[676] = 20270;
        sArr[677] = 4903;
        sArr[678] = 1794;
        sArr[679] = 18787;
        sArr[680] = -21078;
        sArr[681] = -31714;
        sArr[682] = -26370;
        sArr[683] = 18899;
        sArr[684] = 1278;
        sArr[685] = -32004;
        sArr[686] = 31311;
        sArr[687] = -2997;
        sArr[688] = -29326;
        sArr[689] = 6074;
        sArr[690] = 20281;
        sArr[691] = 9281;
        sArr[692] = 32543;
        sArr[693] = 6946;
        sArr[694] = -28957;
        sArr[695] = 12574;
        sArr[696] = -4748;
        sArr[697] = 23581;
        sArr[698] = 22727;
        sArr[699] = -22114;
        sArr[700] = -12998;
        sArr[701] = 29377;
        sArr[702] = 2600;
        sArr[703] = -29656;
        sArr[704] = -17091;
        sArr[705] = 4000;
        sArr[706] = -12481;
        sArr[707] = -21676;
        sArr[708] = -12449;
        sArr[709] = -25805;
        sArr[710] = 1748;
        sArr[711] = 20779;
        sArr[712] = -10877;
        sArr[713] = -11220;
        sArr[714] = -30504;
        sArr[715] = -18087;
        sArr[716] = -4895;
        sArr[717] = -17694;
        sArr[718] = 4667;
        sArr[719] = 23677;
        sArr[720] = 7537;
        sArr[721] = -2261;
        sArr[722] = 13994;
        sArr[723] = -5201;
        sArr[724] = 26552;
        sArr[725] = 17222;
        sArr[726] = 32447;
        sArr[727] = 12672;
        sArr[728] = 17752;
        sArr[729] = -29751;
        sArr[730] = -28357;
        sArr[731] = -5846;
        sArr[732] = 19631;
        sArr[733] = -5416;
        sArr[734] = 17037;
        sArr[735] = -17301;
        sArr[736] = -4737;
        sArr[737] = -4315;
        sArr[738] = -14656;
        sArr[739] = -7315;
        sArr[740] = 10095;
        sArr[741] = -3217;
        sArr[742] = 24260;
        sArr[743] = -1667;
        sArr[744] = 1338;
        sArr[745] = -1115;
        sArr[746] = -14065;
        sArr[747] = -3738;
        sArr[748] = -27417;
        sArr[749] = 21202;
        sArr[750] = 31320;
        sArr[751] = 23640;
        sArr[752] = 21867;
        sArr[753] = -14511;
        sArr[754] = -8462;
        sArr[755] = 29573;
        sArr[756] = -6250;
        sArr[757] = 27608;
        sArr[758] = 20101;
        sArr[759] = -3746;
        sArr[760] = 9522;
        sArr[761] = 11238;
        sArr[762] = -22263;
        sArr[763] = 24926;
        sArr[764] = 19678;
        sArr[765] = -5400;
        sArr[766] = -13784;
        sArr[767] = -13240;
        sArr[768] = 3387;
        sArr[769] = -22655;
        sArr[770] = 28418;
        sArr[771] = -3211;
        sArr[772] = -20600;
        sArr[773] = 7015;
        sArr[774] = -4363;
        sArr[775] = -24274;
        sArr[776] = -21116;
        sArr[777] = 3061;
        sArr[778] = 2265;
        sArr[779] = 16814;
        sArr[780] = -31633;
        sArr[781] = -3454;
        sArr[782] = 29349;
        sArr[783] = -19274;
        sArr[784] = -12875;
        sArr[785] = 24539;
        sArr[786] = 26230;
        sArr[787] = 31693;
        sArr[788] = 28632;
        sArr[789] = 21460;
        sArr[790] = -31051;
        sArr[791] = -1522;
        sArr[792] = 15868;
        sArr[793] = -21659;
        sArr[794] = 24630;
        sArr[795] = 14797;
        sArr[796] = -27543;
        sArr[797] = 632;
        sArr[798] = 17087;
        sArr[799] = -15137;
        sArr[800] = -25132;
        sArr[801] = -12198;
        sArr[802] = -2451;
        sArr[803] = 915;
        sArr[804] = 12204;
        sArr[805] = 23496;
        sArr[806] = -4480;
        sArr[807] = -9790;
        sArr[808] = -23032;
        sArr[809] = -17477;
        sArr[810] = 18523;
        sArr[811] = -32310;
        sArr[812] = -942;
        sArr[813] = -11711;
        sArr[814] = -1368;
        sArr[815] = 7336;
        sArr[816] = 3517;
        sArr[817] = 22563;
        sArr[818] = -2370;
        sArr[819] = 7126;
        sArr[820] = 6112;
        sArr[821] = 15280;
        sArr[822] = 18003;
        sArr[823] = -22098;
        sArr[824] = -25085;
        sArr[825] = 19375;
        sArr[826] = 8279;
        sArr[827] = -30610;
        sArr[828] = -29174;
        sArr[829] = -5199;
        sArr[830] = -15496;
        sArr[831] = 31974;
        sArr[832] = 7690;
        sArr[833] = -26720;
        sArr[834] = -31151;
        sArr[835] = -9212;
        sArr[836] = 14367;
        sArr[837] = -23495;
        sArr[838] = 15988;
        sArr[839] = 16845;
        sArr[840] = 13715;
        sArr[841] = 25402;
        sArr[842] = 30823;
        sArr[843] = 6588;
        sArr[844] = 13382;
        sArr[845] = -30105;
        sArr[846] = -31969;
        sArr[847] = -13097;
        sArr[848] = -6694;
        sArr[849] = -14384;
        sArr[850] = 5730;
        sArr[851] = 27636;
        sArr[852] = -28657;
        sArr[853] = -31673;
        sArr[854] = -24988;
        sArr[855] = -28195;
        sArr[856] = -16989;
        sArr[857] = 29517;
        sArr[858] = -3965;
        sArr[859] = 4556;
        sArr[860] = 27736;
        sArr[861] = -19881;
        sArr[862] = -19668;
        sArr[863] = -826;
        sArr[864] = 30187;
        sArr[865] = -12351;
        sArr[866] = -8612;
        sArr[867] = 9189;
        sArr[868] = -26624;
        sArr[869] = -13354;
        sArr[870] = 20185;
        sArr[871] = 16812;
        sArr[872] = 15858;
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
