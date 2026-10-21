package org.microemu.app.ui.swing;

import emu.cK968;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.jar.Attributes;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.midlet.MIDlet;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.SwingUtilities;
import javax.swing.TransferHandler;
import javax.swing.border.Border;
import javax.swing.filechooser.FileNameExtensionFilter;
import org.microemu.DisplayAccess;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.app.Common;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.classloader.MIDletClassLoader;
import org.microemu.app.util.DeviceEntry;
import org.microemu.app.util.FileRecordStoreManager;
import org.microemu.app.util.MIDletResourceLoader;
import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;
import org.microemu.app.util.SlotEmulatorContext;
import org.microemu.app.util.SlotMicroEmulator;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.DeviceFactory;
import org.microemu.device.InputMethod;
import org.microemu.device.InputMethodEvent;
import org.microemu.device.InputMethodListener;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.impl.ui.CommandManager;
import org.microemu.device.j2se.J2SEButton;
import org.microemu.device.j2se.J2SEDevice;
import org.microemu.device.j2se.J2SEDeviceButtonsHelper;
import org.microemu.device.j2se.J2SEInputMethod;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/EmulatorSlotPanel.class */
public class EmulatorSlotPanel extends JPanel {
    public /* synthetic */ JPanel errorPanel;
    public /* synthetic */ JPanel headerPanel;
    public /* synthetic */ MIDlet currentMidlet;
    public /* synthetic */ JButton btnClose;
    public /* synthetic */ MIDletClassLoader slotClassLoader;
    public /* synthetic */ DisplayAccess displayAccess;
    public /* synthetic */ JButton btnReload;
    public /* synthetic */ JPanel runningPanel;
    public /* synthetic */ JCheckBox chkSyncKey;
    public /* synthetic */ JPanel loadingPanel;
    public static final /* synthetic */ Border FOCUSED_BORDER;
    public /* synthetic */ MIDletContext currentMidletContext;
    public /* synthetic */ File currentJarFile;
    public /* synthetic */ FileRecordStoreManager slotRms;
    public /* synthetic */ JButton btnProxy;
    public /* synthetic */ DeviceImpl slotDevice;
    public /* synthetic */ CardLayout cardLayout;
    public /* synthetic */ JPanel emptyPanel;
    public static final /* synthetic */ Border UNFOCUSED_BORDER;
    public /* synthetic */ JLabel lblTitle;
    public /* synthetic */ JLabel lblError;
    public /* synthetic */ SlotEmulatorContext slotContext;
    public /* synthetic */ JPanel centerContainer;
    public final /* synthetic */ MultiScreenPanel multiScreenPanel;
    public final /* synthetic */ int slotId;
    public /* synthetic */ SwingDisplayComponent slotDisplayComponent;
    private static short[] fD = new short[508];
    public /* synthetic */ State currentState = State.EMPTY;
    public /* synthetic */ boolean isFocused = ((cK968.K[11] + 249) ^ 885) - 790947335;
    public /* synthetic */ String gameTitle = mS(cK968.K[4] ^ 903687882, ((cK968.K[4] + 520) ^ 94) - 903688619, cK968.K[14] - 586615345);

    /* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/EmulatorSlotPanel$State.class */
    public enum State {
        EMPTY,
        LOADING,
        RUNNING,
        ERROR;

        private static short[] fD = new short[24];

        static {
            mS_i0(fD);
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static State[] valuesCustom() {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) == 0) {
                return (State[]) values().clone();
            }
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }

        public static State valueOf(String lIIllIlIIlllIll) {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) == 0) {
                return (State) Enum.valueOf(State.class, lIIllIlIIlllIll);
            }
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }

        private static void mS_i0(short[] sArr) {
            sArr[0] = 1572;
            sArr[1] = -15252;
            sArr[2] = 11741;
            sArr[3] = 18528;
            sArr[4] = 9323;
            sArr[5] = -22522;
            sArr[6] = 13823;
            sArr[7] = 576;
            sArr[8] = 28312;
            sArr[9] = -32503;
            sArr[10] = -17413;
            sArr[11] = 12992;
            sArr[12] = 28665;
            sArr[13] = 20978;
            sArr[14] = -5800;
            sArr[15] = 12106;
            sArr[16] = 30319;
            sArr[17] = -13181;
            sArr[18] = -23010;
            sArr[19] = -12244;
            sArr[20] = 19501;
            sArr[21] = 18479;
            sArr[22] = 1546;
            sArr[23] = -21955;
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

    public FileRecordStoreManager getSlotRms() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.slotRms;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public String getGameTitle() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.gameTitle == null) {
            return "";
        }
        String str = this.gameTitle;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    public void destroyCurrentMidlet() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.currentMidletContext != null) {
            if (this.currentMidletContext.getMIDletAccess() != null) {
                try {
                    if (this.currentMidlet != null && !MIDlet.access$000(this.currentMidlet)) {
                        this.currentMidletContext.getMIDletAccess().destroyApp(((cK968.K[11] + 249) ^ 885) - 790947334);
                    }
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Throwable th) {
                }
            }
            if (this.displayAccess != null) {
                try {
                    this.displayAccess.clean();
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Throwable th2) {
                }
            }
            if (this.slotDisplayComponent != null) {
                this.slotDisplayComponent.setSlotDisplayAccess(null);
                this.slotDisplayComponent.init();
                this.slotDisplayComponent.repaint();
            }
            MIDletBridge.removeMIDletContext(this.currentMidletContext);
            ProxyManager.getInstance().triggerSlotReconnect(this.slotId);
            this.currentMidlet = null;
            this.currentMidletContext = null;
            this.displayAccess = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JPanel createErrorPanel() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        JPanel lllIlIlIIlIIIlI = new JPanel(new GridBagLayout());
        lllIlIlIIlIIIlI.setBackground(new Color(((cK968.K[11] + 249) ^ 885) - 790947307, cK968.K[4] ^ 903688178, ((cK968.K[4] + 520) ^ 94) - 903688602));
        GridBagConstraints lllIlIlIIlIIIIl = new GridBagConstraints();
        lllIlIlIIlIIIIl.gridx = cK968.K[14] - 586648940;
        lllIlIlIIlIIIIl.gridy = cK968.K[5] - 1168746791;
        lllIlIlIIlIIIIl.insets = new Insets(cK968.K[4] - 903688162, cK968.K[7] ^ 249687419, ((cK968.K[12] ^ 401) + 864) ^ 1055414155, ((cK968.K[6] + 244) ^ 242) - 368121908);
        this.lblError = new JLabel(mS(((cK968.K[6] + 388) ^ 247) - 368122287, (-1518186678) + cK968.K[9], cK968.K[3] ^ 954795574), cK968.K[13] - 570463775);
        this.lblError.setFont(new Font(mS(((cK968.K[2] + 714) ^ 165) - 1318589258, cK968.K[12] ^ 1055413688, cK968.K[9] - 1518142960), ((cK968.K[9] ^ 808) + 936) ^ 1518188435, ((cK968.K[0] + 194) ^ 441) - 1240755546));
        this.lblError.setForeground(new Color((-570463520) + cK968.K[13], cK968.K[6] ^ 368121776, ((cK968.K[15] ^ 262) + 4) ^ 503729747));
        lllIlIlIIlIIIlI.add(this.lblError, lllIlIlIIlIIIIl);
        lllIlIlIIlIIIIl.gridy += ((cK968.K[7] ^ 553) + 602) ^ 249688495;
        JPanel jPanel = new JPanel(new FlowLayout(((cK968.K[15] ^ 799) + 720) ^ 503729915, ((cK968.K[10] ^ 391) + 502) ^ 221372091, ((cK968.K[5] ^ 574) + 734) ^ 1168748021));
        jPanel.setOpaque(cK968.K[7] ^ 249687421);
        JButton jButton = new JButton(mS(((cK968.K[7] + 201) ^ 595) - 249687042, cK968.K[13] - 570463768, ((cK968.K[2] + 110) ^ 745) - 1318545339));
        jButton.setFont(new Font(mS(((cK968.K[7] ^ 748) + 697) ^ 249688647, cK968.K[3] ^ 954838599, ((cK968.K[2] + 230) ^ 977) - 1318545164), ((cK968.K[7] + 871) ^ 141) - 249688169, ((cK968.K[10] ^ 984) + 912) ^ 221372963));
        jButton.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.8
            public void actionPerformed(ActionEvent actionEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                }
                if (EmulatorSlotPanel.access$300(EmulatorSlotPanel.this) == null) {
                    EmulatorSlotPanel.this.setState(State.EMPTY);
                    return;
                }
                EmulatorSlotPanel.this.loadGame(EmulatorSlotPanel.access$300(EmulatorSlotPanel.this));
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        });
        JButton jButton2 = new JButton(mS((-1168746765) + cK968.K[5], cK968.K[9] - 1518186687, ((cK968.K[5] ^ 598) + 452) ^ 1168703931));
        jButton2.setFont(new Font(mS(cK968.K[12] ^ 1055413683, cK968.K[9] ^ 1518186693, ((cK968.K[5] ^ 247) + 229) ^ 1168703590), ((cK968.K[14] + 653) ^ 333) - 586649268, ((cK968.K[12] + 434) ^ 403) - 1055413976));
        jButton2.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.9
            public void actionPerformed(ActionEvent actionEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else {
                    EmulatorSlotPanel.this.destroyCurrentMidlet();
                    EmulatorSlotPanel.this.setState(State.EMPTY);
                }
            }
        });
        jPanel.add(jButton);
        jPanel.add(jButton2);
        lllIlIlIIlIIIlI.add(jPanel, lllIlIlIIlIIIIl);
        return lllIlIlIIlIIIlI;
    }

    public void updateProxyStatus() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.btnProxy == null) {
            return;
        }
        String lllIlIIlIllIlII = ProxyManager.getInstance().getAssignedProxyId(mS(((cK968.K[11] + 249) ^ 885) - 790947305, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903644539) + this.slotId);
        ProxyInfo proxyById = ProxyManager.getInstance().getProxyById(lllIlIIlIllIlII);
        if (proxyById == null || !proxyById.isEnabled()) {
            this.btnProxy.setText(mS(cK968.K[13] - 570463740, ((cK968.K[2] + 110) ^ 745) - 1318589310, ((cK968.K[7] ^ 748) + 697) ^ 249651176));
            this.btnProxy.setForeground(new Color(cK968.K[3] ^ 954838763, ((cK968.K[2] + 230) ^ 977) - 1318588720, ((cK968.K[7] + 871) ^ 141) - 249687979));
            this.btnProxy.setToolTipText(mS(((cK968.K[10] ^ 984) + 912) ^ 221372940, (-1168746787) + cK968.K[5], cK968.K[9] - 1518142403) + this.slotId + mS(((cK968.K[5] ^ 598) + 452) ^ 1168747791, cK968.K[12] ^ 1055413656, cK968.K[9] ^ 1518146423));
        } else {
            this.btnProxy.setText(mS(cK968.K[14] - 586648905, cK968.K[5] - 1168746790, cK968.K[4] - 903643716));
            this.btnProxy.setForeground(new Color(cK968.K[7] ^ 249687421, ((cK968.K[12] ^ 401) + 864) ^ 1055414099, ((cK968.K[6] + 244) ^ 242) - 368121794));
            this.btnProxy.setToolTipText(mS(((cK968.K[6] + 388) ^ 247) - 368122251, (-1518186687) + cK968.K[9], cK968.K[3] ^ 954794817) + this.slotId + mS(cK968.K[13] - 570463735, ((cK968.K[2] + 714) ^ 165) - 1318589258, cK968.K[12] ^ 1055456129) + proxyById.getName() + mS(cK968.K[9] - 1518186638, ((cK968.K[9] ^ 808) + 936) ^ 1518188433, ((cK968.K[0] + 194) ^ 441) - 1240710678) + proxyById.getType() + mS((-570463720) + cK968.K[13], cK968.K[6] ^ 368121813, ((cK968.K[15] ^ 262) + 4) ^ 503770801) + proxyById.getHost() + mS(((cK968.K[7] ^ 553) + 602) ^ 249688470, ((cK968.K[15] ^ 799) + 720) ^ 503729915, ((cK968.K[10] ^ 391) + 502) ^ 221347350) + proxyById.getPort() + mS(((cK968.K[5] ^ 574) + 734) ^ 1168747982, cK968.K[7] ^ 249687420, ((cK968.K[7] + 201) ^ 595) - 249645893));
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public static /* synthetic */ File access$300(EmulatorSlotPanel lllIlIIIIlIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIIIlIlIll.currentJarFile;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public SlotEmulatorContext getSlotContext() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.slotContext;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v27, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v30, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v60, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v62, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v75, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v80, types: [boolean, int] */
    public void initUI() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        setLayout(new BorderLayout());
        setBorder(UNFOCUSED_BORDER);
        setBackground(new Color(((cK968.K[11] + 249) ^ 885) - 790947311, cK968.K[4] ^ 903688188, ((cK968.K[4] + 520) ^ 94) - 903688592));
        this.headerPanel = new JPanel(new BorderLayout());
        this.headerPanel.setBackground(new Color(cK968.K[14] - 586648908, cK968.K[5] - 1168746756, cK968.K[4] - 903688123));
        this.headerPanel.setBorder(BorderFactory.createEmptyBorder(cK968.K[7] ^ 249687423, ((cK968.K[12] ^ 401) + 864) ^ 1055414153, ((cK968.K[6] + 244) ^ 242) - 368121912, ((cK968.K[6] + 388) ^ 247) - 368122283));
        this.lblTitle = new JLabel(mS((-1518186655) + cK968.K[9], cK968.K[3] ^ 954838597, cK968.K[13] - 570419487) + this.slotId + mS(((cK968.K[2] + 714) ^ 165) - 1318589175, cK968.K[12] ^ 1055413687, cK968.K[9] - 1518144184));
        this.lblTitle.setFont(new Font(mS(((cK968.K[9] ^ 808) + 936) ^ 1518188446, ((cK968.K[0] + 194) ^ 441) - 1240755551, (-570420044) + cK968.K[13]), cK968.K[6] ^ 368121813, ((cK968.K[15] ^ 262) + 4) ^ 503729724));
        this.lblTitle.setForeground(new Color(((cK968.K[7] ^ 553) + 602) ^ 249688422, ((cK968.K[15] ^ 799) + 720) ^ 503729719, ((cK968.K[10] ^ 391) + 502) ^ 221372010));
        this.headerPanel.add(this.lblTitle, mS(((cK968.K[5] ^ 574) + 734) ^ 1168747934, cK968.K[7] ^ 249687419, ((cK968.K[7] + 201) ^ 595) - 249644278));
        JPanel jPanel = new JPanel(new FlowLayout(cK968.K[13] - 570463773, ((cK968.K[2] + 110) ^ 745) - 1318589309, ((cK968.K[7] ^ 748) + 697) ^ 249688650));
        jPanel.setOpaque(cK968.K[3] ^ 954838593);
        this.chkSyncKey = new JCheckBox(mS(((cK968.K[2] + 230) ^ 977) - 1318588784, ((cK968.K[7] + 871) ^ 141) - 249688165, ((cK968.K[10] ^ 984) + 912) ^ 221338367));
        this.chkSyncKey.setFont(new Font(mS((-1168746778) + cK968.K[5], cK968.K[9] - 1518186685, ((cK968.K[5] ^ 598) + 452) ^ 1168705510), cK968.K[12] ^ 1055413695, cK968.K[9] ^ 1518186697));
        this.chkSyncKey.setForeground(new Color(((cK968.K[5] ^ 247) + 229) ^ 1168747133, ((cK968.K[14] + 653) ^ 333) - 586649063, ((cK968.K[12] + 434) ^ 403) - 1055413772));
        this.chkSyncKey.setOpaque((boolean) (cK968.K[7] - 249687421));
        this.chkSyncKey.setFocusable((boolean) (cK968.K[4] - 903688166));
        this.chkSyncKey.setMargin(new Insets(((cK968.K[8] + 526) ^ 443) - 406611771, ((cK968.K[2] + 374) ^ 28) - 1318589058, ((cK968.K[0] + 905) ^ 804) - 1240755335, ((cK968.K[7] + 448) ^ 742) - 249687513));
        this.chkSyncKey.setToolTipText(mS(cK968.K[6] ^ 368121767, cK968.K[15] ^ 503729963, ((cK968.K[6] ^ 601) + 152) ^ 368159868) + this.slotId);
        this.chkSyncKey.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.1
            public void actionPerformed(ActionEvent actionEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else if (EmulatorSlotPanel.access$000(EmulatorSlotPanel.this) != null) {
                    EmulatorSlotPanel.access$000(EmulatorSlotPanel.this).onSlotSyncChanged();
                }
            }
        });
        this.btnProxy = new JButton(mS((-1055413659) + cK968.K[12], (-586648939) + cK968.K[14], cK968.K[9] ^ 1518148961));
        this.btnProxy.setToolTipText(mS(cK968.K[15] ^ 503730084, ((cK968.K[1] ^ 30) + 292) ^ 740172911, ((cK968.K[4] ^ 742) + 309) ^ 903712802) + this.slotId);
        this.btnProxy.setFont(new Font(mS((-1168746778) + cK968.K[5], (-368121806) + cK968.K[6], cK968.K[5] - 1168703060), ((cK968.K[5] ^ 211) + 1000) ^ 1168747997, cK968.K[1] ^ 740172609));
        this.btnProxy.setMargin(new Insets(cK968.K[11] ^ 790946936, (-1318588708) + cK968.K[2], ((cK968.K[12] + 867) ^ 979) - 1055415025, ((cK968.K[1] ^ 190) + 944) ^ 740173729));
        this.btnProxy.setFocusable(((cK968.K[8] ^ 210) + 669) ^ 406611773);
        this.btnProxy.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.2
            public void actionPerformed(ActionEvent actionEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else {
                    EmulatorSlotPanel.access$200(EmulatorSlotPanel.this, EmulatorSlotPanel.access$100(EmulatorSlotPanel.this));
                }
            }
        });
        this.btnReload = new JButton(mS(((cK968.K[15] + 270) ^ 378) - 503730322, (-1168746790) + cK968.K[5], cK968.K[0] ^ 1240784044));
        this.btnReload.setToolTipText(mS(((cK968.K[12] + 489) ^ 949) - 1055413098, cK968.K[13] ^ 570463757, (-1518141349) + cK968.K[9]));
        this.btnReload.setFont(new Font(mS(((cK968.K[11] + 676) ^ 182) - 790947742, ((cK968.K[1] + 674) ^ 554) - 740173761, ((cK968.K[14] + 175) ^ 988) - 586605300), cK968.K[6] - 368121811, cK968.K[14] - 586648930));
        this.btnReload.setMargin(new Insets(((cK968.K[13] ^ 588) + 511) ^ 570463827, cK968.K[15] ^ 503729969, (-368121811) + cK968.K[6], cK968.K[9] ^ 1518186695));
        this.btnReload.setFocusable((boolean) ((-903688166) + cK968.K[4]));
        this.btnReload.setVisible((boolean) ((-570463775) + cK968.K[13]));
        this.btnReload.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.3
            public void actionPerformed(ActionEvent actionEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else if (EmulatorSlotPanel.access$300(EmulatorSlotPanel.this) != null) {
                    EmulatorSlotPanel.this.loadGame(EmulatorSlotPanel.access$300(EmulatorSlotPanel.this));
                }
            }
        });
        this.btnClose = new JButton(mS(cK968.K[10] ^ 221371898, cK968.K[9] ^ 1518186690, cK968.K[7] ^ 249650952));
        this.btnClose.setToolTipText(mS(cK968.K[5] ^ 1168746908, ((cK968.K[11] ^ 816) + 132) ^ 790947776, ((cK968.K[5] ^ 761) + 817) ^ 1168710769));
        this.btnClose.setFont(new Font(mS(cK968.K[11] - 790946924, cK968.K[8] - 406611052, (-1055369963) + cK968.K[12]), cK968.K[6] ^ 368121813, (-570463764) + cK968.K[13]));
        this.btnClose.setMargin(new Insets(((cK968.K[11] ^ 187) + 807) ^ 790947816, cK968.K[12] - 1055413690, ((cK968.K[11] ^ 453) + 138) ^ 790947399, (-570463771) + cK968.K[13]));
        this.btnClose.setFocusable((boolean) (((cK968.K[13] + 726) ^ 591) - 570464954));
        this.btnClose.setVisible((boolean) (((cK968.K[2] + 620) ^ 883) - 1318588647));
        this.btnClose.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.4
            public void actionPerformed(ActionEvent actionEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else {
                    EmulatorSlotPanel.this.destroyCurrentMidlet();
                    EmulatorSlotPanel.this.setState(State.EMPTY);
                }
            }
        });
        jPanel.add(this.chkSyncKey);
        jPanel.add(this.btnProxy);
        jPanel.add(this.btnReload);
        jPanel.add(this.btnClose);
        this.headerPanel.add(jPanel, mS(cK968.K[8] - 406610858, cK968.K[2] ^ 1318588716, ((cK968.K[8] + 48) ^ 190) - 406564456));
        add(this.headerPanel, mS((-1168746587) + cK968.K[5], ((cK968.K[11] ^ 914) + 634) ^ 790948448, cK968.K[0] - 1240708799));
        this.cardLayout = new CardLayout();
        this.centerContainer = new JPanel(this.cardLayout);
        this.centerContainer.setBackground(new Color(((cK968.K[1] + 985) ^ 675) - 740173171, ((cK968.K[2] ^ 956) + 614) ^ 1318589676, cK968.K[6] ^ 368121800));
        this.emptyPanel = createEmptyPanel();
        this.centerContainer.add(this.emptyPanel, State.EMPTY.name());
        this.loadingPanel = new JPanel(new GridBagLayout());
        this.loadingPanel.setBackground(new Color(cK968.K[13] ^ 570463755, ((cK968.K[5] ^ 689) + 519) ^ 1168747915, (-1240755198) + cK968.K[0]));
        JLabel jLabel = new JLabel(mS(cK968.K[9] - 1518186482, ((cK968.K[2] + 742) ^ 138) - 1318589556, (-1518139614) + cK968.K[9]), ((cK968.K[8] + 772) ^ 387) - 406611701);
        jLabel.setFont(new Font(mS(((cK968.K[10] ^ 8) + 57) ^ 221371788, ((cK968.K[12] + 843) ^ 814) - 1055414817, ((cK968.K[5] + 225) ^ 558) - 1168702803), (-903688165) + cK968.K[4], ((cK968.K[15] ^ 707) + 213) ^ 503729862));
        jLabel.setForeground(new Color(cK968.K[1] - 740172619, cK968.K[6] - 368121632, cK968.K[8] - 406610803));
        this.loadingPanel.add(jLabel);
        this.centerContainer.add(this.loadingPanel, State.LOADING.name());
        this.runningPanel = new JPanel(new BorderLayout());
        this.runningPanel.setBackground(Color.BLACK);
        this.slotDisplayComponent = new SwingDisplayComponent(null);
        this.runningPanel.add(this.slotDisplayComponent, mS(((cK968.K[9] ^ 766) + 227) ^ 1518187337, cK968.K[9] ^ 1518186693, (-570420992) + cK968.K[13]));
        this.centerContainer.add(this.runningPanel, State.RUNNING.name());
        this.errorPanel = createErrorPanel();
        this.centerContainer.add(this.errorPanel, State.ERROR.name());
        add(this.centerContainer, mS((-586648835) + cK968.K[14], (-1168746785) + cK968.K[5], ((cK968.K[10] ^ 166) + 589) ^ 221333292));
        MouseListener mouseListener = new MouseAdapter() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.5
            public void mousePressed(MouseEvent mouseEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else if (EmulatorSlotPanel.access$000(EmulatorSlotPanel.this) != null) {
                    EmulatorSlotPanel.access$000(EmulatorSlotPanel.this).setActiveSlot(EmulatorSlotPanel.this);
                }
            }
        };
        addMouseListener(mouseListener);
        this.headerPanel.addMouseListener(mouseListener);
        this.emptyPanel.addMouseListener(mouseListener);
        this.runningPanel.addMouseListener(mouseListener);
        this.slotDisplayComponent.addMouseListener(mouseListener);
        setupDropTarget();
        setState(State.EMPTY);
        updateProxyStatus();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showProxyPopup(Component component) {
        boolean z;
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        JPopupMenu jPopupMenu = new JPopupMenu();
        JLabel jLabel = new JLabel(mS(((cK968.K[11] + 249) ^ 885) - 790947110, cK968.K[4] ^ 903688182, ((cK968.K[4] + 520) ^ 94) - 903653499) + this.slotId);
        jLabel.setFont(new Font(mS(cK968.K[14] - 586648927, cK968.K[5] - 1168746785, cK968.K[4] - 903644435), cK968.K[7] ^ 249687420, ((cK968.K[12] ^ 401) + 864) ^ 1055414148));
        jLabel.setForeground(new Color(((cK968.K[6] + 244) ^ 242) - 368121914, ((cK968.K[6] + 388) ^ 247) - 368122137, (-1518186436) + cK968.K[9]));
        jPopupMenu.add(jLabel);
        jPopupMenu.addSeparator();
        String assignedProxyId = ProxyManager.getInstance().getAssignedProxyId(mS(cK968.K[3] ^ 954838623, cK968.K[13] - 570463770, ((cK968.K[2] + 714) ^ 165) - 1318545186) + this.slotId);
        String strMS = mS(cK968.K[12] ^ 1055413583, cK968.K[9] - 1518186663, ((cK968.K[9] ^ 808) + 936) ^ 1518156794);
        if (assignedProxyId == null) {
            i = ((cK968.K[0] + 194) ^ 441) - 1240755556;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                z = i;
                throw null;
            }
        } else {
            z = (-570463775) + cK968.K[13];
        }
        z = i;
        JRadioButtonMenuItem jRadioButtonMenuItem = new JRadioButtonMenuItem(strMS, z);
        jRadioButtonMenuItem.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.14
            private static short[] fD = new short[5];

            static {
                mS_i0(fD);
            }

            public void actionPerformed(ActionEvent actionEvent) {
                int i4 = cK968.K[0];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                }
                ProxyManager.getInstance().assignProxy(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903645393) + EmulatorSlotPanel.access$600(EmulatorSlotPanel.this), null);
                Config.saveProxies();
                ProxyManager.getInstance().triggerSlotReconnect(EmulatorSlotPanel.access$600(EmulatorSlotPanel.this));
                EmulatorSlotPanel.this.updateProxyStatus();
            }

            private static void mS_i0(short[] sArr) {
                sArr[0] = -18907;
                sArr[1] = -13205;
                sArr[2] = -10788;
                sArr[3] = 18527;
                sArr[4] = 5227;
            }

            private static String mS(int i4, int i5, int i6) {
                char[] cArr = new char[i5];
                for (int i7 = 0; i7 < i5; i7++) {
                    int i8 = (cK968.K[(i4 + i7) & 15] ^ (i6 + (i7 * 31))) & 65535;
                    int i9 = (fD[i4 + i7] - ((i7 & 7) * 13)) & 65535;
                    cArr[i7] = (char) ((((i9 << 5) | (i9 >>> 11)) & 65535) ^ i8);
                }
                return new String(cArr);
            }
        });
        jPopupMenu.add(jRadioButtonMenuItem);
        jPopupMenu.addSeparator();
        List proxies = ProxyManager.getInstance().getProxies();
        if (proxies != null && !proxies.isEmpty()) {
            int i4 = cK968.K[6] ^ 368121812;
            while (i4 < proxies.size()) {
                final ProxyInfo proxyInfo = (ProxyInfo) proxies.get(i4);
                JRadioButtonMenuItem jRadioButtonMenuItem2 = new JRadioButtonMenuItem(proxyInfo.getName() + mS(((cK968.K[15] ^ 262) + 4) ^ 503729978, ((cK968.K[7] ^ 553) + 602) ^ 249688492, ((cK968.K[15] ^ 799) + 720) ^ 503759229) + proxyInfo.getType() + mS(((cK968.K[10] ^ 391) + 502) ^ 221372042, ((cK968.K[5] ^ 574) + 734) ^ 1168748022, cK968.K[7] ^ 249646587) + proxyInfo.getHost() + mS(((cK968.K[7] + 201) ^ 595) - 249687005, cK968.K[13] - 570463774, ((cK968.K[2] + 110) ^ 745) - 1318548180) + proxyInfo.getPort() + mS(((cK968.K[7] ^ 748) + 697) ^ 249688901, cK968.K[3] ^ 954838592, ((cK968.K[2] + 230) ^ 977) - 1318552097), proxyInfo.getId().equals(assignedProxyId));
                jRadioButtonMenuItem2.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.15
                    private static short[] fD = new short[5];

                    public void actionPerformed(ActionEvent actionEvent) {
                        int i5 = cK968.K[0];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            try {
                                throw null;
                            } catch (Throwable unused2) {
                                throw null;
                            }
                        }
                        ProxyManager.getInstance().assignProxy(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903645393) + EmulatorSlotPanel.access$600(EmulatorSlotPanel.this), proxyInfo.getId());
                        Config.saveProxies();
                        ProxyManager.getInstance().triggerSlotReconnect(EmulatorSlotPanel.access$600(EmulatorSlotPanel.this));
                        EmulatorSlotPanel.this.updateProxyStatus();
                    }

                    static {
                        mS_i0(fD);
                    }

                    private static void mS_i0(short[] sArr) {
                        sArr[0] = -18907;
                        sArr[1] = -13205;
                        sArr[2] = -10788;
                        sArr[3] = 18527;
                        sArr[4] = 5227;
                    }

                    private static String mS(int i5, int i6, int i7) {
                        char[] cArr = new char[i6];
                        for (int i8 = 0; i8 < i6; i8++) {
                            int i9 = (cK968.K[(i5 + i8) & 15] ^ (i7 + (i8 * 31))) & 65535;
                            int i10 = (fD[i5 + i8] - ((i8 & 7) * 13)) & 65535;
                            cArr[i8] = (char) ((((i10 << 5) | (i10 >>> 11)) & 65535) ^ i9);
                        }
                        return new String(cArr);
                    }
                });
                jPopupMenu.add(jRadioButtonMenuItem2);
                i4++;
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            jPopupMenu.addSeparator();
        }
        JMenuItem jMenuItem = new JMenuItem(mS(((cK968.K[7] + 871) ^ 141) - 249687897, ((cK968.K[10] ^ 984) + 912) ^ 221372980, (-1168713539) + cK968.K[5]));
        jMenuItem.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.16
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
            public void actionPerformed(ActionEvent actionEvent) {
                Main main;
                int i6 = cK968.K[0];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                }
                if (EmulatorSlotPanel.access$000(EmulatorSlotPanel.this) != null) {
                    main = EmulatorSlotPanel.access$000(EmulatorSlotPanel.this).getMain();
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    main = null;
                }
                Main llIllIlllIllIIl = main;
                if (llIllIlllIllIIl != null) {
                    if (llIllIlllIllIIl.proxyDialog == null) {
                        llIllIlllIllIIl.proxyDialog = new ProxyDialog(llIllIlllIllIIl);
                    }
                    llIllIlllIllIIl.proxyDialog.setVisible(((cK968.K[11] + 249) ^ 885) - 790947334);
                    llIllIlllIllIIl.proxyDialog.toFront();
                }
            }
        });
        jPopupMenu.add(jMenuItem);
        jPopupMenu.show(component, cK968.K[9] - 1518186691, component.getHeight());
    }

    public static /* synthetic */ DeviceImpl access$902(EmulatorSlotPanel lllIlIIIIIIIllI, DeviceImpl lllIlIIIIIIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIlIIIIIIIllI.slotDevice = lllIlIIIIIIIlIl;
        return lllIlIIIIIIIlIl;
    }

    public static /* synthetic */ int access$600(EmulatorSlotPanel lllIlIIIIIllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIIIIllIIl.slotId;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public SwingDisplayComponent getDisplayComponent() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.slotDisplayComponent;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ JButton access$100(EmulatorSlotPanel lllIlIIIIllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIIIllIlII.btnProxy;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public State getCurrentState() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.currentState;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ DisplayAccess access$1200(EmulatorSlotPanel lllIIlllllIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIIlllllIllII.displayAccess;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ DisplayAccess access$1202(EmulatorSlotPanel lllIIllllllIIIl, DisplayAccess lllIIllllllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIIllllllIIIl.displayAccess = lllIIllllllIIII;
        return lllIIllllllIIII;
    }

    static {
        mS_i0(fD);
        mS_i1(fD);
        FOCUSED_BORDER = BorderFactory.createLineBorder(new Color(0, 150, 255), 3);
        UNFOCUSED_BORDER = BorderFactory.createLineBorder(new Color(50, 53, 62), 1);
    }

    public static /* synthetic */ MIDlet access$1002(EmulatorSlotPanel lllIIllllllllIl, MIDlet lllIIllllllllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIIllllllllIl.currentMidlet = lllIIllllllllII;
        return lllIIllllllllII;
    }

    public int getSlotId() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.slotId;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ void access$200(EmulatorSlotPanel lllIlIIIIllIIII, Component lllIlIIIIlIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            lllIlIIIIllIIII.showProxyPopup(lllIlIIIIlIllll);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v46, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v56, types: [boolean, int] */
    public void setState(State lllIlIIllllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.currentState = lllIlIIllllIlII;
        this.cardLayout.show(this.centerContainer, lllIlIIllllIlII.name());
        if (lllIlIIllllIlII == State.RUNNING) {
            this.btnReload.setVisible((boolean) (((cK968.K[11] + 249) ^ 885) - 790947334));
            this.btnClose.setVisible(cK968.K[4] ^ 903688167);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (lllIlIIllllIlII == State.EMPTY) {
            this.gameTitle = mS(((cK968.K[4] + 520) ^ 94) - 903688324, cK968.K[14] - 586648935, cK968.K[5] - 1168713196);
            this.lblTitle.setText(mS(cK968.K[4] - 903688130, cK968.K[7] ^ 249687417, ((cK968.K[12] ^ 401) + 864) ^ 1055455887) + this.slotId + mS(((cK968.K[6] + 244) ^ 242) - 368121818, ((cK968.K[6] + 388) ^ 247) - 368122278, (-1518144184) + cK968.K[9]));
            this.btnReload.setVisible(cK968.K[3] ^ 954838593);
            this.btnClose.setVisible((boolean) (cK968.K[13] - 570463775));
            if (this.multiScreenPanel != null) {
                this.multiScreenPanel.updateTabTitle(this);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        } else if (lllIlIIllllIlII == State.ERROR) {
            this.btnReload.setVisible((boolean) (((cK968.K[2] + 714) ^ 165) - 1318589270));
            this.btnClose.setVisible(cK968.K[12] ^ 1055413695);
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            this.btnReload.setVisible((boolean) (cK968.K[9] - 1518186691));
            this.btnClose.setVisible(((cK968.K[9] ^ 808) + 936) ^ 1518188435);
        }
        revalidate();
        repaint();
    }

    public File getCurrentJarFile() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.currentJarFile;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void handleKeyTyped(KeyEvent lllIlIIIIllllIl) {
        InputMethod inputMethod;
        J2SEButton lllIlIIIlIIIIII;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.slotDevice == null && this.slotContext == null) {
            return;
        }
        try {
            MIDletBridge.setThreadSlotId(Integer.valueOf(this.slotId));
            if (this.currentMidletContext != null) {
                MIDletBridge.setThreadMIDletContext(this.currentMidletContext);
            }
            if (this.currentMidlet != null) {
                MIDletBridge.setCurrentMIDlet(this.currentMidlet);
            }
            if (this.slotContext != null) {
                DeviceImpl.setThreadEmulatorContext(this.slotContext);
            }
            if (this.slotDevice != null) {
                DeviceFactory.setThreadDevice(this.slotDevice);
            }
            if (this.slotContext != null) {
                inputMethod = this.slotContext.getDeviceInputMethod();
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (this.slotDevice != null) {
                inputMethod = this.slotDevice.getInputMethod();
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                inputMethod = null;
            }
            InputMethod lllIlIIIIllllll = inputMethod;
            if (lllIlIIIIllllll == null || lllIlIIIIllllll.getInputMethodListener() == null) {
                if ((lllIlIIIIllllll instanceof J2SEInputMethod) && (lllIlIIIlIIIIII = ((J2SEInputMethod) lllIlIIIIllllll).getButton(lllIlIIIIllllIl)) != null) {
                    ((J2SEInputMethod) lllIlIIIIllllll).buttonTyped(lllIlIIIlIIIIII);
                }
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
                return;
            }
            char lllIlIIIlIIIIIl = lllIlIIIIllllIl.getKeyChar();
            if (lllIlIIIlIIIIIl < ((cK968.K[11] + 249) ^ 885) - 790947303 || lllIlIIIlIIIIIl == (cK968.K[4] ^ 903729177) || !(lllIlIIIIllllll instanceof J2SEInputMethod)) {
                return;
            }
            ((J2SEInputMethod) lllIlIIIIllllll).clipboardPaste(String.valueOf(lllIlIIIlIIIIIl));
        } catch (Throwable th) {
        }
    }

    public void setFocused(boolean lllIlIIlllIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.isFocused = lllIlIIlllIlIIl;
        if (lllIlIIlllIlIIl) {
            setBorder(FOCUSED_BORDER);
            this.headerPanel.setBackground(new Color(((cK968.K[11] + 249) ^ 885) - 790947311, cK968.K[4] ^ 903688154, ((cK968.K[4] + 520) ^ 94) - 903688524));
            this.lblTitle.setForeground(Color.WHITE);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            setBorder(UNFOCUSED_BORDER);
            this.headerPanel.setBackground(new Color(cK968.K[14] - 586648908, cK968.K[5] - 1168746756, cK968.K[4] - 903688123));
            this.lblTitle.setForeground(new Color(cK968.K[7] ^ 249687477, ((cK968.K[12] ^ 401) + 864) ^ 1055414082, ((cK968.K[6] + 244) ^ 242) - 368121699));
        }
        repaint();
    }

    public static /* synthetic */ FileRecordStoreManager access$502(EmulatorSlotPanel lllIlIIIIIllllI, FileRecordStoreManager lllIlIIIIIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIlIIIIIllllI.slotRms = lllIlIIIIIlllIl;
        return lllIlIIIIIlllIl;
    }

    public static /* synthetic */ JLabel access$1500(EmulatorSlotPanel lllIIllllIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIIllllIlllIl.lblError;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ DeviceImpl access$900(EmulatorSlotPanel lllIlIIIIIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIIIIIIIIl.slotDevice;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    public EmulatorSlotPanel(int lllIlIlIlIIllII, MultiScreenPanel lllIlIlIlIIlIll) {
        this.slotId = lllIlIlIlIIllII;
        this.multiScreenPanel = lllIlIlIlIIlIll;
        initUI();
    }

    public static /* synthetic */ MIDletClassLoader access$402(EmulatorSlotPanel lllIlIIIIlIIlll, MIDletClassLoader lllIlIIIIlIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIlIIIIlIIlll.slotClassLoader = lllIlIIIIlIIllI;
        return lllIlIIIIlIIllI;
    }

    public void setupDropTarget() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            setTransferHandler(new TransferHandler() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.10
                private static short[] fD = new short[8];

                /* JADX WARN: Type inference failed for: r0v41, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r0v48, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
                public boolean importData(TransferHandler.TransferSupport lIIIlIllIlIIII) {
                    int i2 = cK968.K[0];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        try {
                            throw null;
                        } catch (Throwable unused2) {
                            throw null;
                        }
                    }
                    if (!canImport(lIIIlIllIlIIII)) {
                        return ((cK968.K[11] + 249) ^ 885) - 790947335;
                    }
                    try {
                        Object transferData = lIIIlIllIlIIII.getTransferable().getTransferData(DataFlavor.javaFileListFlavor);
                        if (transferData instanceof List) {
                            List list = (List) transferData;
                            if (!list.isEmpty() && (list.get(cK968.K[4] ^ 903688166) instanceof File)) {
                                File file = (File) list.get(((cK968.K[4] + 520) ^ 94) - 903688624);
                                String lIIIlIllIlIllI = file.getName().toLowerCase();
                                if (lIIIlIllIlIllI.endsWith(mS(cK968.K[14] - 586648940, cK968.K[5] - 1168746787, cK968.K[4] - 903644954)) || lIIIlIllIlIllI.endsWith(mS(cK968.K[7] ^ 249687417, ((cK968.K[12] ^ 401) + 864) ^ 1055414155, ((cK968.K[6] + 244) ^ 242) - 368078810))) {
                                    EmulatorSlotPanel.this.loadGame(file);
                                    return ((cK968.K[6] + 388) ^ 247) - 368122286;
                                }
                            }
                        }
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (Exception lIIIlIllIlIIlI) {
                        Logger.error((Throwable) lIIIlIllIlIIlI);
                    }
                    return (-1518186691) + cK968.K[9];
                }

                public boolean canImport(TransferHandler.TransferSupport lIIIlIlllIIIII) {
                    int i2 = cK968.K[0];
                    if (((i2 * (i2 + 1)) & 1) == 0) {
                        return lIIIlIlllIIIII.isDataFlavorSupported(DataFlavor.javaFileListFlavor);
                    }
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                }

                static {
                    mS_i0(fD);
                }

                private static void mS_i0(short[] sArr) {
                    sArr[0] = -14809;
                    sArr[1] = 21611;
                    sArr[2] = 7644;
                    sArr[3] = -12193;
                    sArr[4] = 17469;
                    sArr[5] = -28650;
                    sArr[6] = 24083;
                    sArr[7] = 8788;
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
        }
    }

    public static /* synthetic */ SwingDisplayComponent access$700(EmulatorSlotPanel lllIlIIIIIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIIIIlIIll.slotDisplayComponent;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ FileRecordStoreManager access$500(EmulatorSlotPanel lllIlIIIIIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIIIIlIllI.slotRms;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ MIDletContext access$1102(EmulatorSlotPanel lllIIllllllIlll, MIDletContext lllIIllllllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIIllllllIlll.currentMidletContext = lllIIllllllIllI;
        return lllIIllllllIllI;
    }

    public static /* synthetic */ MIDletClassLoader access$400(EmulatorSlotPanel lllIlIIIIlIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIIIlIIIlI.slotClassLoader;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    public void changeDevice(final DeviceEntry lllIlIIlIllllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (lllIlIIlIllllIl == null) {
                return;
            }
            Thread thread = new Thread(new Runnable() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.13
                private static short[] fD = new short[30];

                @Override // java.lang.Runnable
                public void run() {
                    ClassLoader classLoader;
                    int i2 = cK968.K[0];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        try {
                            throw null;
                        } catch (Throwable unused2) {
                            throw null;
                        }
                    }
                    try {
                        if (EmulatorSlotPanel.access$400(EmulatorSlotPanel.this) != null) {
                            classLoader = EmulatorSlotPanel.access$400(EmulatorSlotPanel.this);
                            int i3 = cK968.K[1];
                            if (((i3 * (i3 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            classLoader = Main.class.getClassLoader();
                        }
                        ClassLoader llllIlIllIIIlI = classLoader;
                        if (lllIlIIlIllllIl.getFileName() != null) {
                            URL[] urlArr = new URL[((cK968.K[11] + 249) ^ 885) - 790947334];
                            urlArr[cK968.K[4] ^ 903688166] = new File(Config.getConfigPath(), lllIlIIlIllllIl.getFileName()).toURI().toURL();
                            llllIlIllIIIlI = Common.createExtensionsClassLoader(urlArr);
                        }
                        if (EmulatorSlotPanel.access$800(EmulatorSlotPanel.this) != null) {
                            EmulatorSlotPanel.access$800(EmulatorSlotPanel.this).getDeviceFontManager().init();
                            EmulatorSlotPanel.access$902(EmulatorSlotPanel.this, DeviceImpl.create(EmulatorSlotPanel.access$800(EmulatorSlotPanel.this), llllIlIllIIIlI, lllIlIIlIllllIl.getDescriptorLocation(), J2SEDevice.class));
                            DeviceFactory.setThreadDevice(EmulatorSlotPanel.access$900(EmulatorSlotPanel.this));
                            if (EmulatorSlotPanel.access$700(EmulatorSlotPanel.this) != null) {
                                EmulatorSlotPanel.access$700(EmulatorSlotPanel.this).setSlotDevice(EmulatorSlotPanel.access$900(EmulatorSlotPanel.this));
                                if (EmulatorSlotPanel.access$1200(EmulatorSlotPanel.this) != null) {
                                    EmulatorSlotPanel.access$1200(EmulatorSlotPanel.this).sizeChanged();
                                }
                                EmulatorSlotPanel.access$700(EmulatorSlotPanel.this).revalidate();
                                EmulatorSlotPanel.access$700(EmulatorSlotPanel.this).repaint();
                            }
                        }
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (Throwable llllIlIllIIIIl) {
                        Logger.error(mS(((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648910, cK968.K[5] - 1168703085) + EmulatorSlotPanel.access$600(EmulatorSlotPanel.this), llllIlIllIIIIl);
                    }
                }

                static {
                    mS_i0(fD);
                }

                private static void mS_i0(short[] sArr) {
                    sArr[0] = 11831;
                    sArr[1] = 1116;
                    sArr[2] = 5623;
                    sArr[3] = -14256;
                    sArr[4] = 5209;
                    sArr[5] = -28589;
                    sArr[6] = 7732;
                    sArr[7] = 12943;
                    sArr[8] = 3709;
                    sArr[9] = -7960;
                    sArr[10] = -17456;
                    sArr[11] = -1433;
                    sArr[12] = -2045;
                    sArr[13] = -21998;
                    sArr[14] = 343;
                    sArr[15] = -10375;
                    sArr[16] = -20986;
                    sArr[17] = -23412;
                    sArr[18] = 19975;
                    sArr[19] = 10304;
                    sArr[20] = 11337;
                    sArr[21] = 4195;
                    sArr[22] = -18908;
                    sArr[23] = -30113;
                    sArr[24] = 5709;
                    sArr[25] = 4342;
                    sArr[26] = -23647;
                    sArr[27] = 14966;
                    sArr[28] = 6162;
                    sArr[29] = 4609;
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
            }, mS(((cK968.K[11] + 249) ^ 885) - 790947030, cK968.K[4] ^ 903688169, ((cK968.K[4] + 520) ^ 94) - 903654398) + this.slotId);
            thread.setDaemon(cK968.K[14] - 586648939);
            thread.start();
        }
    }

    public void notifyDisplaySizeChanged() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.slotDisplayComponent != null) {
            this.slotDisplayComponent.repaint();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    public boolean isSyncKeyEnabled() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.chkSyncKey == null || !this.chkSyncKey.isSelected()) {
            return cK968.K[4] ^ 903688166;
        }
        ?? r0 = ((cK968.K[11] + 249) ^ 885) - 790947334;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return r0;
    }

    public void openFileChooser() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setDialogTitle(mS(((cK968.K[11] + 249) ^ 885) - 790947015, cK968.K[4] ^ 903688130, ((cK968.K[4] + 520) ^ 94) - 903649604) + this.slotId);
        String strMS = mS(cK968.K[14] - 586648584, cK968.K[5] - 1168746763, cK968.K[4] - 903647966);
        String[] strArr = new String[cK968.K[7] ^ 249687423];
        strArr[((cK968.K[12] ^ 401) + 864) ^ 1055414159] = mS(((cK968.K[6] + 244) ^ 242) - 368121530, ((cK968.K[6] + 388) ^ 247) - 368122284, (-1518145930) + cK968.K[9]);
        strArr[cK968.K[3] ^ 954838592] = mS(cK968.K[13] - 570463388, ((cK968.K[2] + 714) ^ 165) - 1318589268, cK968.K[12] ^ 1055442198);
        jFileChooser.setFileFilter(new FileNameExtensionFilter(strMS, strArr));
        File file = new File(System.getProperty(mS(cK968.K[9] - 1518186301, ((cK968.K[9] ^ 808) + 936) ^ 1518188442, ((cK968.K[0] + 194) ^ 441) - 1240718300)), mS((-570463376) + cK968.K[13], cK968.K[6] ^ 368121811, ((cK968.K[15] ^ 262) + 4) ^ 503766151));
        if (file.exists()) {
            jFileChooser.setCurrentDirectory(file);
        }
        if (jFileChooser.showOpenDialog(this) == 0) {
            loadGame(jFileChooser.getSelectedFile());
        }
    }

    public void handleKeyEvent(KeyEvent lllIlIIIlIlIlIl, boolean lllIlIIIlIlIlII) {
        InputMethod inputMethod;
        Command command;
        String lowerCase;
        String lowerCase2;
        String lowerCase3;
        int i;
        ButtonName buttonName;
        int keyCode;
        String strSubstring;
        Transferable lllIlIIIllllIll;
        String lllIlIIIlllllII;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lllIlIIIlIlIlII && (lllIlIIIlIlIlIl.getKeyCode() == ((cK968.K[11] + 249) ^ 885) - 790947243 || lllIlIIIlIlIlIl.getKeyChar() == (cK968.K[4] ^ 903688122))) {
            Main.toggleGlobalSleep();
            return;
        }
        if (this.slotDevice == null && this.displayAccess == null) {
            return;
        }
        try {
            MIDletBridge.setThreadSlotId(Integer.valueOf(this.slotId));
            if (this.currentMidletContext != null) {
                MIDletBridge.setThreadMIDletContext(this.currentMidletContext);
            }
            if (this.currentMidlet != null) {
                MIDletBridge.setCurrentMIDlet(this.currentMidlet);
            }
            if (this.slotContext != null) {
                DeviceImpl.setThreadEmulatorContext(this.slotContext);
            }
            if (this.slotDevice != null) {
                DeviceFactory.setThreadDevice(this.slotDevice);
            }
            if (this.slotContext != null) {
                inputMethod = this.slotContext.getDeviceInputMethod();
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (this.slotDevice != null) {
                inputMethod = this.slotDevice.getInputMethod();
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                inputMethod = null;
            }
            InputMethod lllIlIIIlIllIll = inputMethod;
            if (lllIlIIIlIlIlII && lllIlIIIlIlIlIl.getKeyCode() == ((cK968.K[4] + 520) ^ 94) - 903688538 && (lllIlIIIlIlIlIl.getModifiers() & (cK968.K[14] - 586648938)) != 0 && (lllIlIIIllllIll = Toolkit.getDefaultToolkit().getSystemClipboard().getContents((Object) null)) != null && lllIlIIIllllIll.isDataFlavorSupported(DataFlavor.stringFlavor) && (lllIlIIIlllllII = (String) lllIlIIIllllIll.getTransferData(DataFlavor.stringFlavor)) != null && lllIlIIIlllllII.length() > 0 && (lllIlIIIlIllIll instanceof J2SEInputMethod)) {
                ((J2SEInputMethod) lllIlIIIlIllIll).clipboardPaste(lllIlIIIlllllII);
                return;
            }
            int keyChar = cK968.K[5] - 1168746791;
            if (lllIlIIIlIlIlIl.getKeyChar() >= cK968.K[4] - 903688134 && lllIlIIIlIlIlIl.getKeyChar() != (cK968.K[7] ^ 249631362)) {
                keyChar = lllIlIIIlIlIlIl.getKeyChar();
            }
            if (lllIlIIIlIlIlIl.getKeyCode() >= (((cK968.K[12] ^ 401) + 864) ^ 1055414255) && lllIlIIIlIlIlIl.getKeyCode() <= ((cK968.K[6] + 244) ^ 242) - 368121809) {
                keyChar = ((cK968.K[6] + 388) ^ 247) - 368122287;
            }
            if (lllIlIIIlIlIlIl.getKeyCode() >= (-1518186579) + cK968.K[9] && lllIlIIIlIlIlIl.getKeyCode() <= (cK968.K[3] ^ 954838586)) {
                keyChar = cK968.K[13] - 570463775;
            }
            if (lllIlIIIlIlIlIl.getKeyCode() == ((cK968.K[2] + 714) ^ 165) - 1318589144 || lllIlIIIlIlIlIl.getKeyCode() == (cK968.K[12] ^ 1055413686)) {
                keyChar = cK968.K[9] - 1518186691;
            }
            J2SEButton lllIlIIIlIllIIl = null;
            if (lllIlIIIlIllIll instanceof J2SEInputMethod) {
                lllIlIIIlIllIIl = ((J2SEInputMethod) lllIlIIIlIllIll).getButton(lllIlIIIlIlIlIl);
            }
            if (lllIlIIIlIllIll != null && lllIlIIIlIllIll.getInputMethodListener() != null) {
                InputMethodListener inputMethodListener = lllIlIIIlIllIll.getInputMethodListener();
                if (lllIlIIIlIlIlII) {
                    if (lllIlIIIlIlIlIl.getKeyCode() == (((cK968.K[9] ^ 808) + 936) ^ 1518188443)) {
                        int lllIlIIIlIIllII = inputMethodListener.getCaretPosition();
                        String text = inputMethodListener.getText();
                        if (lllIlIIIlIIllII <= 0 || text == null || text.length() <= 0) {
                            return;
                        }
                        StringBuilder sbAppend = new StringBuilder().append(text.substring(((cK968.K[0] + 194) ^ 441) - 1240755557, lllIlIIIlIIllII - ((-570463774) + cK968.K[13])));
                        if (lllIlIIIlIIllII < text.length()) {
                            strSubstring = text.substring(lllIlIIIlIIllII);
                            int i5 = cK968.K[1];
                            if (((i5 * (i5 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            strSubstring = "";
                        }
                        String string = sbAppend.append(strSubstring).toString();
                        inputMethodListener.inputMethodTextChanged(new InputMethodEvent(cK968.K[6] ^ 368121814, lllIlIIIlIIllII - (((cK968.K[15] ^ 262) + 4) ^ 503729718), string));
                        inputMethodListener.caretPositionChanged(new InputMethodEvent(((cK968.K[7] ^ 553) + 602) ^ 249688495, lllIlIIIlIIllII - (((cK968.K[15] ^ 799) + 720) ^ 503729915), string));
                        return;
                    }
                    if (lllIlIIIlIlIlIl.getKeyCode() == (((cK968.K[10] ^ 391) + 502) ^ 221372098)) {
                        int lllIlIIIlIIllII2 = inputMethodListener.getCaretPosition();
                        String text2 = inputMethodListener.getText();
                        if (text2 == null || lllIlIIIlIIllII2 >= text2.length()) {
                            return;
                        }
                        String str = text2.substring(((cK968.K[5] ^ 574) + 734) ^ 1168748023, lllIlIIIlIIllII2) + text2.substring(lllIlIIIlIIllII2 + (cK968.K[7] ^ 249687420));
                        inputMethodListener.inputMethodTextChanged(new InputMethodEvent(((cK968.K[7] + 201) ^ 595) - 249687059, lllIlIIIlIIllII2, str));
                        inputMethodListener.caretPositionChanged(new InputMethodEvent(cK968.K[13] - 570463774, lllIlIIIlIIllII2, str));
                        return;
                    }
                    if (lllIlIIIlIlIlIl.getKeyCode() == ((cK968.K[2] + 110) ^ 745) - 1318589274) {
                        int lllIlIIIlIIllII3 = inputMethodListener.getCaretPosition();
                        if (lllIlIIIlIIllII3 > 0) {
                            inputMethodListener.caretPositionChanged(new InputMethodEvent(((cK968.K[7] ^ 748) + 697) ^ 249688651, lllIlIIIlIIllII3 - (cK968.K[3] ^ 954838592), inputMethodListener.getText()));
                            return;
                        }
                        return;
                    }
                    if (lllIlIIIlIlIlIl.getKeyCode() == ((cK968.K[2] + 230) ^ 977) - 1318588856) {
                        int lllIlIIIlIIllII4 = inputMethodListener.getCaretPosition();
                        String text3 = inputMethodListener.getText();
                        if (text3 == null || lllIlIIIlIIllII4 >= text3.length()) {
                            return;
                        }
                        inputMethodListener.caretPositionChanged(new InputMethodEvent(((cK968.K[7] + 871) ^ 141) - 249688168, lllIlIIIlIIllII4 + (((cK968.K[10] ^ 984) + 912) ^ 221372969), text3));
                        return;
                    }
                    if (lllIlIIIlIlIlIl.getKeyCode() == (-1168746782) + cK968.K[5]) {
                        if ((lllIlIIIlIlIlIl.getModifiers() & (cK968.K[9] - 1518186690)) != 0) {
                            i = ((cK968.K[5] ^ 598) + 452) ^ 1168747828;
                            int i6 = cK968.K[1];
                            if (((i6 * (i6 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            i = cK968.K[12] ^ 1055413694;
                        }
                        int lllIlIIIlIIllII5 = i;
                        try {
                            if (lllIlIIIlIIllII5 != 0) {
                                buttonName = ButtonName.UP;
                                int i7 = cK968.K[1];
                                if (((i7 * (i7 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                buttonName = ButtonName.DOWN;
                            }
                            J2SEButton button = J2SEDeviceButtonsHelper.getButton(buttonName);
                            if (button != null) {
                                keyCode = button.getKeyCode();
                                int i8 = cK968.K[1];
                                if (((i8 * (i8 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else if (lllIlIIIlIIllII5 != 0) {
                                keyCode = cK968.K[9] ^ 1518186690;
                                int i9 = cK968.K[1];
                                if (((i9 * (i9 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                keyCode = ((cK968.K[5] ^ 247) + 229) ^ 1168747187;
                            }
                            int lllIlIIIlllIIII = keyCode;
                            DisplayAccess lllIlIIIllIllll = this.displayAccess;
                            if (lllIlIIIllIllll != null) {
                                lllIlIIIllIllll.keyPressed(lllIlIIIlllIIII);
                                lllIlIIIllIllll.keyReleased(lllIlIIIlllIIII);
                            }
                            int i10 = cK968.K[1];
                            if (((i10 * (i10 + 1)) & 1) != 0) {
                                throw null;
                            }
                            return;
                        } catch (Throwable th) {
                            return;
                        }
                    }
                }
                if (lllIlIIIlIlIlIl.getKeyCode() != ((cK968.K[14] + 653) ^ 333) - 586649230 && lllIlIIIlIlIlIl.getKeyCode() != ((cK968.K[12] + 434) ^ 403) - 1055413947 && lllIlIIIlIlIlIl.getKeyCode() != cK968.K[7] - 249687411) {
                    return;
                }
            }
            int lllIlIIIlIllIII = cK968.K[4] - 903688166;
            if (lllIlIIIlIllIIl != null && keyChar == 0) {
                lllIlIIIlIllIII = lllIlIIIlIllIIl.getKeyCode();
                int i11 = cK968.K[1];
                if (((i11 * (i11 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (keyChar != 0) {
                lllIlIIIlIllIII = keyChar;
                int i12 = cK968.K[1];
                if (((i12 * (i12 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lllIlIIIlIllIIl != null) {
                lllIlIIIlIllIII = lllIlIIIlIllIIl.getKeyCode();
            }
            DisplayAccess lllIlIIIlIlIlll = this.displayAccess;
            if (lllIlIIIlIlIlll == null && this.currentMidletContext != null && this.currentMidletContext.getMIDletAccess() != null) {
                lllIlIIIlIlIlll = this.currentMidletContext.getMIDletAccess().getDisplayAccess();
                if (lllIlIIIlIlIlll != null) {
                    this.displayAccess = lllIlIIIlIlIlll;
                    if (this.slotDisplayComponent != null) {
                        this.slotDisplayComponent.setSlotDisplayAccess(lllIlIIIlIlIlll);
                    }
                }
            }
            if (lllIlIIIlIllIII != 0 && lllIlIIIlIlIlll != null) {
                if (lllIlIIIlIlIlIl.getKeyCode() == ((cK968.K[8] + 526) ^ 443) - 406611744 && lllIlIIIlIlIlII && this.slotDevice != null) {
                    Enumeration enumerationElements = this.slotDevice.getSoftButtons().elements();
                    SoftButton lllIlIIIllIIlll = null;
                    while (enumerationElements.hasMoreElements()) {
                        SoftButton softButton = (SoftButton) enumerationElements.nextElement();
                        if (softButton.getType() == ((cK968.K[2] + 374) ^ 28) - 1318589057 && softButton.getCommand() != null) {
                            int lllIlIIIllIllII = softButton.getCommand().getCommandType();
                            String label = softButton.getCommand().getLabel();
                            if (label != null) {
                                lowerCase3 = label.toLowerCase();
                                int i13 = cK968.K[1];
                                if (((i13 * (i13 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                lowerCase3 = "";
                            }
                            String lllIlIIIllIlIlI = lowerCase3;
                            if (lllIlIIIllIllII == ((cK968.K[0] + 905) ^ 804) - 1240755332 || lllIlIIIllIllII == ((cK968.K[7] + 448) ^ 742) - 249687513 || lllIlIIIllIllII == (cK968.K[6] ^ 368121811) || lllIlIIIllIllII == (cK968.K[15] ^ 503729971) || lllIlIIIllIlIlI.contains(mS(((cK968.K[6] ^ 601) + 152) ^ 368121779, (-1055413691) + cK968.K[12], (-586611461) + cK968.K[14])) || lllIlIIIllIlIlI.contains(mS(cK968.K[9] ^ 1518186842, cK968.K[15] ^ 503729974, ((cK968.K[1] ^ 30) + 292) ^ 740210607)) || lllIlIIIllIlIlI.contains(mS(((cK968.K[4] ^ 742) + 309) ^ 903688105, (-1168746785) + cK968.K[5], (-368084054) + cK968.K[6])) || lllIlIIIllIlIlI.contains(mS(cK968.K[5] - 1168746373, ((cK968.K[5] ^ 211) + 1000) ^ 1168747992, cK968.K[1] ^ 740210557)) || lllIlIIIllIlIlI.contains(mS(cK968.K[11] ^ 790947295, (-1318588704) + cK968.K[2], ((cK968.K[12] + 867) ^ 979) - 1055376860)) || lllIlIIIllIlIlI.contains(mS(((cK968.K[1] ^ 190) + 944) ^ 740173323, ((cK968.K[8] ^ 210) + 669) ^ 406611768, ((cK968.K[15] + 270) ^ 378) - 503692084)) || lllIlIIIllIlIlI.contains(mS((-1168746356) + cK968.K[5], cK968.K[0] ^ 1240755230, ((cK968.K[12] + 489) ^ 949) - 1055374439))) {
                                lllIlIIIllIIlll = softButton;
                                int i14 = cK968.K[1];
                                if (((i14 * (i14 + 1)) & 1) == 0) {
                                    break;
                                } else {
                                    throw null;
                                }
                            }
                        }
                        int i15 = cK968.K[1];
                        if (((i15 * (i15 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    if (lllIlIIIllIIlll != null) {
                        try {
                            lllIlIIIlIlIlll.commandAction(lllIlIIIllIIlll.getCommand(), lllIlIIIlIlIlll.getCurrent());
                            return;
                        } catch (Throwable th2) {
                        }
                    }
                }
                if (lllIlIIIlIlIlIl.getKeyCode() == (cK968.K[13] ^ 570463765) && lllIlIIIlIlIlII && lllIlIIIlIlIlll.getCurrent() != null && !(lllIlIIIlIlIlll.getCurrent() instanceof Canvas) && this.slotDevice != null) {
                    Enumeration enumerationElements2 = this.slotDevice.getSoftButtons().elements();
                    SoftButton lllIlIIIlIlllIl = null;
                    while (enumerationElements2.hasMoreElements()) {
                        SoftButton softButton2 = (SoftButton) enumerationElements2.nextElement();
                        if (softButton2.getType() == (-1518186690) + cK968.K[9] && softButton2.getCommand() != null) {
                            int lllIlIIIllIIllI = softButton2.getCommand().getCommandType();
                            String label2 = softButton2.getCommand().getLabel();
                            if (label2 != null) {
                                lowerCase2 = label2.toLowerCase();
                                int i16 = cK968.K[1];
                                if (((i16 * (i16 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                lowerCase2 = "";
                            }
                            String lllIlIIIllIIlII = lowerCase2;
                            if (lllIlIIIllIIllI == ((cK968.K[11] + 676) ^ 182) - 790947751 || lllIlIIIllIIlII.contains(mS(((cK968.K[1] + 674) ^ 554) - 740173328, ((cK968.K[14] + 175) ^ 988) - 586649029, cK968.K[6] - 368083131)) || lllIlIIIllIIlII.contains(mS(cK968.K[14] - 586648499, ((cK968.K[13] ^ 588) + 511) ^ 570463830, cK968.K[15] ^ 503752636)) || lllIlIIIllIIlII.contains(mS((-368121367) + cK968.K[6], cK968.K[9] ^ 1518186699, (-903628669) + cK968.K[4])) || lllIlIIIllIIlII.contains(mS((-570463322) + cK968.K[13], cK968.K[10] ^ 221371720, cK968.K[9] ^ 1518164562)) || lllIlIIIllIIlII.contains(mS(cK968.K[7] ^ 249687216, cK968.K[5] ^ 1168746785, ((cK968.K[11] ^ 816) + 132) ^ 790891614)) || lllIlIIIllIIlII.contains(mS(((cK968.K[5] ^ 761) + 817) ^ 1168748252, cK968.K[11] - 790946931, cK968.K[8] - 406550785)) || lllIlIIIllIIlII.contains(mS((-1055413221) + cK968.K[12], cK968.K[6] ^ 368121809, (-570403299) + cK968.K[13]))) {
                                lllIlIIIlIlllIl = softButton2;
                                int i17 = cK968.K[1];
                                if (((i17 * (i17 + 1)) & 1) == 0) {
                                    break;
                                } else {
                                    throw null;
                                }
                            }
                        }
                        int i18 = cK968.K[1];
                        if (((i18 * (i18 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    if (lllIlIIIlIlllIl == null) {
                        Enumeration enumerationElements3 = this.slotDevice.getSoftButtons().elements();
                        while (enumerationElements3.hasMoreElements()) {
                            SoftButton softButton3 = (SoftButton) enumerationElements3.nextElement();
                            if (softButton3.getType() == (((cK968.K[11] ^ 187) + 807) ^ 790947816) && softButton3.getCommand() != null) {
                                int lllIlIIIllIIIlI = softButton3.getCommand().getCommandType();
                                String label3 = softButton3.getCommand().getLabel();
                                if (label3 != null) {
                                    lowerCase = label3.toLowerCase();
                                    int i19 = cK968.K[1];
                                    if (((i19 * (i19 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } else {
                                    lowerCase = "";
                                }
                                String lllIlIIIllIIIII = lowerCase;
                                if (!lllIlIIIllIIIII.contains(mS(cK968.K[12] - 1055413288, ((cK968.K[11] ^ 453) + 138) ^ 790947397, (-570426296) + cK968.K[13])) && !lllIlIIIllIIIII.contains(mS(((cK968.K[13] + 726) ^ 591) - 570464545, ((cK968.K[2] + 620) ^ 883) - 1318588644, cK968.K[8] - 406573212)) && !lllIlIIIllIIIII.contains(mS(cK968.K[2] ^ 1318588596, ((cK968.K[8] + 48) ^ 190) - 406610966, (-1168709033) + cK968.K[5])) && !lllIlIIIllIIIII.contains(mS(((cK968.K[11] ^ 914) + 634) ^ 790948807, cK968.K[0] - 1240755222, ((cK968.K[1] + 985) ^ 675) - 740135249)) && lllIlIIIllIIIlI != (((cK968.K[2] ^ 956) + 614) ^ 1318589689) && lllIlIIIllIIIlI != (cK968.K[6] ^ 368121814) && lllIlIIIllIIIlI != (cK968.K[13] ^ 570463768)) {
                                    lllIlIIIlIlllIl = softButton3;
                                    int i20 = cK968.K[1];
                                    if (((i20 * (i20 + 1)) & 1) == 0) {
                                        break;
                                    } else {
                                        throw null;
                                    }
                                }
                            }
                            int i21 = cK968.K[1];
                            if (((i21 * (i21 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                    if (lllIlIIIlIlllIl != null) {
                        try {
                            lllIlIIIlIlIlll.commandAction(lllIlIIIlIlllIl.getCommand(), lllIlIIIlIlIlll.getCurrent());
                            return;
                        } catch (Throwable th3) {
                        }
                    }
                }
                if ((lllIlIIIlIllIIl instanceof SoftButton) && lllIlIIIlIlIlII && (command = ((SoftButton) lllIlIIIlIllIIl).getCommand()) != null) {
                    try {
                        if (command.equals(CommandManager.CMD_MENU)) {
                            CommandManager.getInstance().commandAction(command);
                            int i22 = cK968.K[1];
                            if (((i22 * (i22 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            lllIlIIIlIlIlll.commandAction(command, lllIlIIIlIlIlll.getCurrent());
                        }
                        int i23 = cK968.K[1];
                        if (((i23 * (i23 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (Throwable th4) {
                    }
                }
                if (lllIlIIIlIlIlII) {
                    lllIlIIIlIlIlll.keyPressed(lllIlIIIlIllIII);
                    int i24 = cK968.K[1];
                    if (((i24 * (i24 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    lllIlIIIlIlIlll.keyReleased(lllIlIIIlIllIII);
                }
            }
            int i25 = cK968.K[1];
            if (((i25 * (i25 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable th5) {
        }
    }

    public static /* synthetic */ SlotEmulatorContext access$800(EmulatorSlotPanel lllIlIIIIIIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIIIIIlIlI.slotContext;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ MultiScreenPanel access$000(EmulatorSlotPanel lllIlIIIIllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIIIIllIlll.multiScreenPanel;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ String access$1302(EmulatorSlotPanel lllIIlllllIlIII, String lllIIlllllIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIIlllllIlIII.gameTitle = lllIIlllllIIlll;
        return lllIIlllllIIlll;
    }

    public boolean isSlotFocused() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.isFocused;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    public void loadGame(final File lllIlIlIIIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lllIlIlIIIIIlII == null || !lllIlIlIIIIIlII.exists()) {
            return;
        }
        this.currentJarFile = lllIlIlIIIIIlII;
        setState(State.LOADING);
        Thread thread = new Thread(new Runnable() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.11
            private static short[] fD = new short[203];

            static {
                mS_i0(fD);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                String string;
                int i2 = cK968.K[0];
                try {
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        try {
                            throw null;
                        } catch (Throwable unused2) {
                            throw null;
                        }
                    }
                    try {
                        EmulatorSlotPanel.this.destroyCurrentMidlet();
                        JarFile jarFile = new JarFile(lllIlIlIIIIIlII);
                        Manifest lIlIIIIlIIlIll = jarFile.getManifest();
                        if (lIlIIIIlIIlIll == null) {
                            throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688130, ((cK968.K[4] + 520) ^ 94) - 903645060));
                        }
                        Attributes lIlIIIIlIIlIlI = lIlIIIIlIIlIll.getMainAttributes();
                        String value = lIlIIIIlIIlIlI.getValue(mS(cK968.K[14] - 586648904, cK968.K[5] - 1168746783, cK968.K[4] - 903643802));
                        String lIlIIIIlIIlIII = lIlIIIIlIIlIlI.getValue(mS(cK968.K[7] ^ 249687377, ((cK968.K[12] ^ 401) + 864) ^ 1055414148, ((cK968.K[6] + 244) ^ 242) - 368076941));
                        if (lIlIIIIlIIlIII == null || lIlIIIIlIIlIII.trim().isEmpty()) {
                            lIlIIIIlIIlIII = lllIlIlIIIIIlII.getName().replace(mS(((cK968.K[6] + 388) ^ 247) - 368122232, (-1518186687) + cK968.K[9], cK968.K[3] ^ 954797822), "");
                        }
                        Map<String, String> lIlIIIIlIIIlll = new HashMap<>();
                        for (Object lIlIIIIlIIlllI : lIlIIIIlIIlIlI.keySet()) {
                            Attributes.Name name = (Attributes.Name) lIlIIIIlIIlllI;
                            lIlIIIIlIIIlll.put(name.toString(), lIlIIIIlIIlIlI.getValue(name));
                            int i3 = cK968.K[1];
                            if (((i3 * (i3 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        jarFile.close();
                        if (value == null) {
                            throw new IOException(mS(cK968.K[13] - 570463716, ((cK968.K[2] + 714) ^ 165) - 1318589219, cK968.K[12] ^ 1055453533));
                        }
                        String[] lIlIIIIlIIIllI = value.split(mS(cK968.K[9] - 1518186580, ((cK968.K[9] ^ 808) + 936) ^ 1518188434, ((cK968.K[0] + 194) ^ 441) - 1240708295));
                        if (lIlIIIIlIIIllI.length < (-570463772) + cK968.K[13]) {
                            throw new IOException(mS(cK968.K[6] ^ 368121764, ((cK968.K[15] ^ 262) + 4) ^ 503729687, ((cK968.K[7] ^ 553) + 602) ^ 249646014) + value);
                        }
                        final String lIlIIIIlIIIlIl = lIlIIIIlIIIllI[((cK968.K[15] ^ 799) + 720) ^ 503729914].trim();
                        String strTrim = lIlIIIIlIIIllI[((cK968.K[10] ^ 391) + 502) ^ 221372095].trim();
                        URL lIlIIIIlIIIIll = lllIlIlIIIIIlII.toURI().toURL();
                        EmulatorSlotPanel.access$402(EmulatorSlotPanel.this, new MIDletClassLoader(Main.class.getClassLoader()));
                        EmulatorSlotPanel.access$400(EmulatorSlotPanel.this).setDelegatingToParent(((cK968.K[5] ^ 574) + 734) ^ 1168748022);
                        EmulatorSlotPanel.access$400(EmulatorSlotPanel.this).addURL(lIlIIIIlIIIIll);
                        MIDletClassLoader mIDletClassLoaderAccess$400 = EmulatorSlotPanel.access$400(EmulatorSlotPanel.this);
                        EmulatorSlotPanel.access$502(EmulatorSlotPanel.this, new FileRecordStoreManager());
                        EmulatorSlotPanel.access$500(EmulatorSlotPanel.this).setSlotId(EmulatorSlotPanel.access$600(EmulatorSlotPanel.this));
                        EmulatorSlotPanel.access$500(EmulatorSlotPanel.this).setSuiteName(lIlIIIIlIIlIII);
                        FileRecordStoreManager fileRecordStoreManagerAccess$500 = EmulatorSlotPanel.access$500(EmulatorSlotPanel.this);
                        EmulatorSlotPanel.access$700(EmulatorSlotPanel.this).init();
                        EmulatorSlotPanel.access$802(EmulatorSlotPanel.this, new SlotEmulatorContext(EmulatorSlotPanel.access$600(EmulatorSlotPanel.this), EmulatorSlotPanel.access$700(EmulatorSlotPanel.this), mIDletClassLoaderAccess$400));
                        DeviceImpl.setThreadEmulatorContext(EmulatorSlotPanel.access$800(EmulatorSlotPanel.this));
                        EmulatorSlotPanel.access$902(EmulatorSlotPanel.this, DeviceImpl.create(EmulatorSlotPanel.access$800(EmulatorSlotPanel.this), Main.class.getClassLoader(), mS(cK968.K[7] ^ 249687533, ((cK968.K[7] + 201) ^ 595) - 249687021, cK968.K[13] - 570414807), J2SEDevice.class));
                        DeviceFactory.setThreadDevice(EmulatorSlotPanel.access$900(EmulatorSlotPanel.this));
                        int width = EmulatorSlotPanel.access$700(EmulatorSlotPanel.this).getWidth();
                        int lIlIIIIIllllll = EmulatorSlotPanel.access$700(EmulatorSlotPanel.this).getHeight();
                        if (width > ((cK968.K[2] + 110) ^ 745) - 1318589261 && lIlIIIIIllllll > (((cK968.K[7] ^ 748) + 697) ^ 249688696)) {
                            DeviceDisplay deviceDisplay = EmulatorSlotPanel.access$900(EmulatorSlotPanel.this).getDeviceDisplay();
                            if ((deviceDisplay instanceof DeviceDisplayImpl) && ((DeviceDisplayImpl) deviceDisplay).isResizable()) {
                                ((DeviceDisplayImpl) deviceDisplay).setDisplayRectangle(new Rectangle(cK968.K[3] ^ 954838593, ((cK968.K[2] + 230) ^ 977) - 1318588895, width, lIlIIIIIllllll));
                            }
                        }
                        EmulatorSlotPanel.access$700(EmulatorSlotPanel.this).setSlotDevice(EmulatorSlotPanel.access$900(EmulatorSlotPanel.this));
                        MIDletContext mIDletContext = new MIDletContext();
                        MIDletBridge.setThreadSlotId(Integer.valueOf(EmulatorSlotPanel.access$600(EmulatorSlotPanel.this)));
                        MIDletBridge.setThreadMIDletContext(mIDletContext);
                        MIDletBridge.setThreadRecordStoreManager(fileRecordStoreManagerAccess$500);
                        MIDletResourceLoader.setThreadClassLoader(mIDletClassLoaderAccess$400);
                        SlotMicroEmulator slotMicroEmulator = new SlotMicroEmulator(fileRecordStoreManagerAccess$500, EmulatorSlotPanel.this);
                        slotMicroEmulator.setAppProperties(lIlIIIIlIIIlll);
                        mIDletContext.setMicroEmulator(slotMicroEmulator);
                        MIDletBridge.setThreadMicroEmulator(slotMicroEmulator);
                        fileRecordStoreManagerAccess$500.init(slotMicroEmulator);
                        MIDlet lIlIIIIIlllIll = (MIDlet) mIDletClassLoaderAccess$400.loadClass(strTrim).newInstance();
                        EmulatorSlotPanel.access$1002(EmulatorSlotPanel.this, lIlIIIIIlllIll);
                        EmulatorSlotPanel.access$1102(EmulatorSlotPanel.this, mIDletContext);
                        if (mIDletContext.getMIDletAccess() != null) {
                            mIDletContext.getMIDletAccess().startApp();
                            EmulatorSlotPanel.access$1202(EmulatorSlotPanel.this, mIDletContext.getMIDletAccess().getDisplayAccess());
                            EmulatorSlotPanel.access$700(EmulatorSlotPanel.this).setSlotDisplayAccess(EmulatorSlotPanel.access$1200(EmulatorSlotPanel.this));
                        }
                        SwingUtilities.invokeLater(new Runnable() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.11.1
                            private static short[] fD = new short[9];

                            static {
                                mS_i0(fD);
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                String name2;
                                int i4 = cK968.K[0];
                                if (((i4 * (i4 + 1)) & 1) != 0) {
                                    try {
                                        throw null;
                                    } catch (Throwable unused3) {
                                        throw null;
                                    }
                                }
                                EmulatorSlotPanel emulatorSlotPanel = EmulatorSlotPanel.this;
                                if (lIlIIIIlIIIlIl.isEmpty()) {
                                    name2 = lllIlIlIIIIIlII.getName();
                                    int i5 = cK968.K[1];
                                    if (((i5 * (i5 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } else {
                                    name2 = lIlIIIIlIIIlIl;
                                }
                                EmulatorSlotPanel.access$1302(emulatorSlotPanel, name2);
                                EmulatorSlotPanel.access$1400(EmulatorSlotPanel.this).setText(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903645412) + EmulatorSlotPanel.access$600(EmulatorSlotPanel.this) + mS(cK968.K[14] - 586648936, cK968.K[5] - 1168746789, cK968.K[4] - 903645100) + EmulatorSlotPanel.access$1300(EmulatorSlotPanel.this));
                                EmulatorSlotPanel.access$1400(EmulatorSlotPanel.this).setToolTipText(EmulatorSlotPanel.access$1300(EmulatorSlotPanel.this) + mS(cK968.K[7] ^ 249687419, ((cK968.K[12] ^ 401) + 864) ^ 1055414157, ((cK968.K[6] + 244) ^ 242) - 368078518) + lllIlIlIIIIIlII.getAbsolutePath() + mS(((cK968.K[6] + 388) ^ 247) - 368122279, (-1518186690) + cK968.K[9], cK968.K[3] ^ 954796026));
                                EmulatorSlotPanel.this.setState(State.RUNNING);
                                EmulatorSlotPanel.this.updateProxyStatus();
                                EmulatorSlotPanel.access$700(EmulatorSlotPanel.this).revalidate();
                                EmulatorSlotPanel.access$700(EmulatorSlotPanel.this).repaint();
                                if (EmulatorSlotPanel.access$000(EmulatorSlotPanel.this) != null) {
                                    EmulatorSlotPanel.access$000(EmulatorSlotPanel.this).setActiveSlot(EmulatorSlotPanel.this);
                                    EmulatorSlotPanel.access$000(EmulatorSlotPanel.this).updateTabTitle(EmulatorSlotPanel.this);
                                }
                            }

                            private static void mS_i0(short[] sArr) {
                                sArr[0] = 5668;
                                sArr[1] = 3179;
                                sArr[2] = 1500;
                                sArr[3] = 16481;
                                sArr[4] = 13375;
                                sArr[5] = -4073;
                                sArr[6] = -31245;
                                sArr[7] = 10801;
                                sArr[8] = -22932;
                            }

                            private static String mS(int i4, int i5, int i6) {
                                char[] cArr = new char[i5];
                                for (int i7 = 0; i7 < i5; i7++) {
                                    int i8 = (cK968.K[(i4 + i7) & 15] ^ (i6 + (i7 * 31))) & 65535;
                                    int i9 = (fD[i4 + i7] - ((i7 & 7) * 13)) & 65535;
                                    cArr[i7] = (char) ((((i9 << 5) | (i9 >>> 11)) & 65535) ^ i8);
                                }
                                return new String(cArr);
                            }
                        });
                        MIDletBridge.setThreadMIDletContext(null);
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (Throwable lIlIIIIIlllIIl) {
                        Logger.error(mS(((cK968.K[7] + 871) ^ 141) - 249687985, ((cK968.K[10] ^ 984) + 912) ^ 221372987, (-1168700582) + cK968.K[5]) + EmulatorSlotPanel.access$600(EmulatorSlotPanel.this), lIlIIIIIlllIIl);
                        if (lIlIIIIIlllIIl.getMessage() != null) {
                            string = lIlIIIIIlllIIl.getMessage();
                            int i5 = cK968.K[1];
                            if (((i5 * (i5 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            string = lIlIIIIIlllIIl.toString();
                        }
                        final String lIlIIIIIllIlIl = string;
                        SwingUtilities.invokeLater(new Runnable() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.11.2
                            private static short[] fD = new short[83];

                            static {
                                mS_i0(fD);
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                int i6 = cK968.K[0];
                                if (((i6 * (i6 + 1)) & 1) != 0) {
                                    try {
                                        throw null;
                                    } catch (Throwable unused3) {
                                        throw null;
                                    }
                                } else {
                                    EmulatorSlotPanel.access$1500(EmulatorSlotPanel.this).setText(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688101, ((cK968.K[4] + 520) ^ 94) - 903644471) + lIlIIIIIllIlIl + mS(cK968.K[14] - 586648873, cK968.K[5] - 1168746775, cK968.K[4] - 903646599));
                                    EmulatorSlotPanel.this.setState(State.ERROR);
                                }
                            }

                            private static void mS_i0(short[] sArr) {
                                sArr[0] = -510;
                                sArr[1] = -9078;
                                sArr[2] = 24073;
                                sArr[3] = -12226;
                                sArr[4] = -945;
                                sArr[5] = 26721;
                                sArr[6] = -8668;
                                sArr[7] = 25181;
                                sArr[8] = 13899;
                                sArr[9] = -5898;
                                sArr[10] = -9314;
                                sArr[11] = -28043;
                                sArr[12] = 4085;
                                sArr[13] = 27138;
                                sArr[14] = -9879;
                                sArr[15] = -12445;
                                sArr[16] = -6640;
                                sArr[17] = 27770;
                                sArr[18] = -8679;
                                sArr[19] = 14380;
                                sArr[20] = 1087;
                                sArr[21] = 24691;
                                sArr[22] = -8686;
                                sArr[23] = -32147;
                                sArr[24] = 3675;
                                sArr[25] = -3832;
                                sArr[26] = -15439;
                                sArr[27] = 8838;
                                sArr[28] = 12293;
                                sArr[29] = 10766;
                                sArr[30] = 4664;
                                sArr[31] = -10156;
                                sArr[32] = -18717;
                                sArr[33] = 13477;
                                sArr[34] = -15066;
                                sArr[35] = 18717;
                                sArr[36] = 32044;
                                sArr[37] = -30450;
                                sArr[38] = -12923;
                                sArr[39] = 6971;
                                sArr[40] = -22945;
                                sArr[41] = -12261;
                                sArr[42] = 31617;
                                sArr[43] = -13612;
                                sArr[44] = -26614;
                                sArr[45] = 6525;
                                sArr[46] = 14920;
                                sArr[47] = -14266;
                                sArr[48] = -26895;
                                sArr[49] = 29847;
                                sArr[50] = 21816;
                                sArr[51] = -5875;
                                sArr[52] = -740;
                                sArr[53] = 24864;
                                sArr[54] = -21133;
                                sArr[55] = 2894;
                                sArr[56] = 32440;
                                sArr[57] = 24617;
                                sArr[58] = -13428;
                                sArr[59] = 17123;
                                sArr[60] = 28519;
                                sArr[61] = -18066;
                                sArr[62] = 19011;
                                sArr[63] = -24525;
                                sArr[64] = 3778;
                                sArr[65] = 3272;
                                sArr[66] = 3397;
                                sArr[67] = 4193;
                                sArr[68] = -17286;
                                sArr[69] = -14216;
                                sArr[70] = 28111;
                                sArr[71] = 17074;
                                sArr[72] = -6536;
                                sArr[73] = -1813;
                                sArr[74] = 21579;
                                sArr[75] = -32200;
                                sArr[76] = -22588;
                                sArr[77] = 10695;
                                sArr[78] = -32356;
                                sArr[79] = -26728;
                                sArr[80] = 11965;
                                sArr[81] = -19321;
                                sArr[82] = 13828;
                            }

                            private static String mS(int i6, int i7, int i8) {
                                char[] cArr = new char[i7];
                                for (int i9 = 0; i9 < i7; i9++) {
                                    int i10 = (cK968.K[(i6 + i9) & 15] ^ (i8 + (i9 * 31))) & 65535;
                                    int i11 = (fD[i6 + i9] - ((i9 & 7) * 13)) & 65535;
                                    cArr[i9] = (char) ((((i11 << 5) | (i11 >>> 11)) & 65535) ^ i10);
                                }
                                return new String(cArr);
                            }
                        });
                        MIDletBridge.setThreadMIDletContext(null);
                        int i6 = cK968.K[1];
                        if (((i6 * (i6 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                } catch (Throwable th) {
                    MIDletBridge.setThreadMIDletContext(null);
                    throw th;
                }
            }

            private static void mS_i0(short[] sArr) {
                sArr[0] = 5683;
                sArr[1] = 15563;
                sArr[2] = -27149;
                sArr[3] = 16462;
                sArr[4] = 9308;
                sArr[5] = 2142;
                sArr[6] = 1593;
                sArr[7] = -15731;
                sArr[8] = -4487;
                sArr[9] = 16620;
                sArr[10] = -19504;
                sArr[11] = -19805;
                sArr[12] = -12249;
                sArr[13] = 557;
                sArr[14] = -30332;
                sArr[15] = -8324;
                sArr[16] = 13825;
                sArr[17] = -4986;
                sArr[18] = -25085;
                sArr[19] = -20422;
                sArr[20] = -17331;
                sArr[21] = -20369;
                sArr[22] = 15912;
                sArr[23] = -9623;
                sArr[24] = -27063;
                sArr[25] = -3845;
                sArr[26] = -1124;
                sArr[27] = 29297;
                sArr[28] = 30708;
                sArr[29] = -15841;
                sArr[30] = 2624;
                sArr[31] = 18288;
                sArr[32] = -18927;
                sArr[33] = 25717;
                sArr[34] = 11559;
                sArr[35] = 12327;
                sArr[36] = 15383;
                sArr[37] = 10285;
                sArr[38] = -10774;
                sArr[39] = -15828;
                sArr[40] = -382;
                sArr[41] = -32469;
                sArr[42] = 23529;
                sArr[43] = 27310;
                sArr[44] = -2094;
                sArr[45] = -11815;
                sArr[46] = 6448;
                sArr[47] = -24543;
                sArr[48] = -18666;
                sArr[49] = -17188;
                sArr[50] = 5465;
                sArr[51] = 18767;
                sArr[52] = 5369;
                sArr[53] = 28889;
                sArr[54] = -27308;
                sArr[55] = 25199;
                sArr[56] = 13875;
                sArr[57] = -1892;
                sArr[58] = 29704;
                sArr[59] = -30202;
                sArr[60] = -22637;
                sArr[61] = 20920;
                sArr[62] = 4457;
                sArr[63] = 28548;
                sArr[64] = 9867;
                sArr[65] = 5251;
                sArr[66] = -14850;
                sArr[67] = -18337;
                sArr[68] = -7074;
                sArr[69] = 20628;
                sArr[70] = 9651;
                sArr[71] = 31456;
                sArr[72] = -4524;
                sArr[73] = -20223;
                sArr[74] = 1079;
                sArr[75] = 4630;
                sArr[76] = -14422;
                sArr[77] = 421;
                sArr[78] = -9864;
                sArr[79] = -10378;
                sArr[80] = 1689;
                sArr[81] = 31859;
                sArr[82] = 22034;
                sArr[83] = 20557;
                sArr[84] = 3151;
                sArr[85] = 14373;
                sArr[86] = -14812;
                sArr[87] = -19874;
                sArr[88] = -29020;
                sArr[89] = -28401;
                sArr[90] = 19465;
                sArr[91] = 23140;
                sArr[92] = -6152;
                sArr[93] = 21013;
                sArr[94] = -3768;
                sArr[95] = 12135;
                sArr[96] = 22122;
                sArr[97] = -29536;
                sArr[98] = -23009;
                sArr[99] = -18371;
                sArr[100] = -5056;
                sArr[101] = -32738;
                sArr[102] = 11795;
                sArr[103] = 25196;
                sArr[104] = 3764;
                sArr[105] = 10533;
                sArr[106] = 1047;
                sArr[107] = 8823;
                sArr[108] = 4102;
                sArr[109] = 16895;
                sArr[110] = -28327;
                sArr[111] = 16316;
                sArr[112] = 20146;
                sArr[113] = 3147;
                sArr[114] = -25230;
                sArr[115] = 24775;
                sArr[116] = -2852;
                sArr[117] = -3872;
                sArr[118] = 9661;
                sArr[119] = -17638;
                sArr[120] = -10502;
                sArr[121] = 18538;
                sArr[122] = 31564;
                sArr[123] = -15583;
                sArr[124] = -18522;
                sArr[125] = -13905;
                sArr[126] = -11772;
                sArr[127] = -12286;
                sArr[128] = 24193;
                sArr[129] = -23288;
                sArr[130] = -4731;
                sArr[131] = -24390;
                sArr[132] = 29903;
                sArr[133] = -28433;
                sArr[134] = 19878;
                sArr[135] = 8935;
                sArr[136] = 5831;
                sArr[137] = -18266;
                sArr[138] = 13082;
                sArr[139] = 25327;
                sArr[140] = 14201;
                sArr[141] = 23019;
                sArr[142] = 8661;
                sArr[143] = 10225;
                sArr[144] = -4455;
                sArr[145] = -2833;
                sArr[146] = 19856;
                sArr[147] = 22709;
                sArr[148] = 31926;
                sArr[149] = 26870;
                sArr[150] = -20725;
                sArr[151] = 29124;
                sArr[152] = -4830;
                sArr[153] = -13420;
                sArr[154] = -26364;
                sArr[155] = -30389;
                sArr[156] = 27869;
                sArr[157] = 758;
                sArr[158] = -25923;
                sArr[159] = -11059;
                sArr[160] = 23914;
                sArr[161] = -224;
                sArr[162] = -8549;
                sArr[163] = -9306;
                sArr[164] = 1957;
                sArr[165] = -29819;
                sArr[166] = -20736;
                sArr[167] = 10707;
                sArr[168] = -15055;
                sArr[169] = 27556;
                sArr[170] = 24852;
                sArr[171] = -16037;
                sArr[172] = -17169;
                sArr[173] = -9496;
                sArr[174] = 4813;
                sArr[175] = -13123;
                sArr[176] = 9594;
                sArr[177] = 12048;
                sArr[178] = 28331;
                sArr[179] = 2964;
                sArr[180] = 26519;
                sArr[181] = -7275;
                sArr[182] = -8464;
                sArr[183] = -32349;
                sArr[184] = -379;
                sArr[185] = -24350;
                sArr[186] = -19610;
                sArr[187] = 15019;
                sArr[188] = 18237;
                sArr[189] = 22876;
                sArr[190] = 16770;
                sArr[191] = 14379;
                sArr[192] = 7882;
                sArr[193] = 5323;
                sArr[194] = 13804;
                sArr[195] = -14074;
                sArr[196] = -23289;
                sArr[197] = -26311;
                sArr[198] = -23206;
                sArr[199] = 6965;
                sArr[200] = 26259;
                sArr[201] = 14398;
                sArr[202] = 31608;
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
        }, mS(((cK968.K[11] + 249) ^ 885) - 790946857, cK968.K[4] ^ 903688173, ((cK968.K[4] + 520) ^ 94) - 903627849) + this.slotId);
        thread.setDaemon(cK968.K[14] - 586648939);
        thread.start();
    }

    public static /* synthetic */ SlotEmulatorContext access$802(EmulatorSlotPanel lllIlIIIIIIllll, SlotEmulatorContext lllIlIIIIIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIlIIIIIIllll.slotContext = lllIlIIIIIIlllI;
        return lllIlIIIIIIlllI;
    }

    public static /* synthetic */ JLabel access$1400(EmulatorSlotPanel lllIIlllllIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIIlllllIIIII.lblTitle;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public DisplayAccess getDisplayAccess() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.displayAccess;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void onMidletDestroyed() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            SwingUtilities.invokeLater(new Runnable() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.12
                @Override // java.lang.Runnable
                public void run() {
                    int i2 = cK968.K[0];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        try {
                            throw null;
                        } catch (Throwable unused2) {
                            throw null;
                        }
                    } else if (EmulatorSlotPanel.access$1600(EmulatorSlotPanel.this) == State.RUNNING || EmulatorSlotPanel.access$1600(EmulatorSlotPanel.this) == State.LOADING) {
                        EmulatorSlotPanel.this.destroyCurrentMidlet();
                        EmulatorSlotPanel.this.setState(State.EMPTY);
                    }
                }
            });
        }
    }

    public void updateNativeDeviceDisplaySize() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.slotDisplayComponent != null) {
            this.slotDisplayComponent.repaint();
        }
    }

    public static /* synthetic */ String access$1300(EmulatorSlotPanel lllIIlllllIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIIlllllIIIll.gameTitle;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ State access$1600(EmulatorSlotPanel lllIIllllIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIIllllIllIlI.currentState;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    public JPanel createEmptyPanel() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        JPanel jPanel = new JPanel(new GridBagLayout()) { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.6
            public void paintComponent(Graphics lIIIlIlIllIIlI) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                }
                super.paintComponent(lIIIlIlIllIIlI);
                Graphics2D graphics2DCreate = lIIIlIlIllIIlI.create();
                graphics2DCreate.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                graphics2DCreate.setColor(new Color(((cK968.K[11] + 249) ^ 885) - 790947300, cK968.K[4] ^ 903688128, ((cK968.K[4] + 520) ^ 94) - 903688576));
                graphics2DCreate.fillRoundRect(cK968.K[14] - 586648932, cK968.K[5] - 1168746783, getWidth() - (cK968.K[4] - 903688150), getHeight() - (cK968.K[7] ^ 249687405), ((cK968.K[12] ^ 401) + 864) ^ 1055414147, ((cK968.K[6] + 244) ^ 242) - 368121902);
                graphics2DCreate.dispose();
            }
        };
        jPanel.setOpaque((boolean) (((cK968.K[11] + 249) ^ 885) - 790947335));
        jPanel.setCursor(Cursor.getPredefinedCursor(cK968.K[4] ^ 903688170));
        GridBagConstraints lllIlIlIIllIIll = new GridBagConstraints();
        lllIlIlIIllIIll.gridx = ((cK968.K[4] + 520) ^ 94) - 903688624;
        lllIlIlIIllIIll.gridy = cK968.K[14] - 586648940;
        lllIlIlIIllIIll.insets = new Insets(cK968.K[5] - 1168746789, cK968.K[4] - 903688162, cK968.K[7] ^ 249687423, ((cK968.K[12] ^ 401) + 864) ^ 1055414155);
        JLabel jLabel = new JLabel(mS(((cK968.K[6] + 244) ^ 242) - 368121425, ((cK968.K[6] + 388) ^ 247) - 368122286, (-1518125699) + cK968.K[9]), cK968.K[3] ^ 954838593);
        jLabel.setFont(new Font(mS(cK968.K[13] - 570463285, ((cK968.K[2] + 714) ^ 165) - 1318589262, cK968.K[12] ^ 1055439427), cK968.K[9] - 1518186690, ((cK968.K[9] ^ 808) + 936) ^ 1518188473));
        jLabel.setForeground(new Color(((cK968.K[0] + 194) ^ 441) - 1240755557, (-570463595) + cK968.K[13], cK968.K[6] ^ 368121636));
        jPanel.add(jLabel, lllIlIlIIllIIll);
        lllIlIlIIllIIll.gridy += ((cK968.K[15] ^ 262) + 4) ^ 503729718;
        JLabel jLabel2 = new JLabel(mS(((cK968.K[7] ^ 553) + 602) ^ 249688157, ((cK968.K[15] ^ 799) + 720) ^ 503729907, ((cK968.K[10] ^ 391) + 502) ^ 221331191), ((cK968.K[5] ^ 574) + 734) ^ 1168748023);
        jLabel2.setFont(new Font(mS(cK968.K[7] ^ 249687408, ((cK968.K[7] + 201) ^ 595) - 249687055, cK968.K[13] - 570420044), ((cK968.K[2] + 110) ^ 745) - 1318589310, ((cK968.K[7] ^ 748) + 697) ^ 249688647));
        jLabel2.setForeground(new Color(cK968.K[3] ^ 954838685, ((cK968.K[2] + 230) ^ 977) - 1318588670, ((cK968.K[7] + 871) ^ 141) - 249687934));
        jPanel.add(jLabel2, lllIlIlIIllIIll);
        lllIlIlIIllIIll.gridy += ((cK968.K[10] ^ 984) + 912) ^ 221372969;
        JLabel jLabel3 = new JLabel(mS((-1168746755) + cK968.K[5], cK968.K[9] - 1518186687, ((cK968.K[5] ^ 598) + 452) ^ 1168703541) + this.slotId, cK968.K[12] ^ 1055413694);
        jLabel3.setFont(new Font(mS(cK968.K[9] ^ 1518186702, ((cK968.K[5] ^ 247) + 229) ^ 1168747187, ((cK968.K[14] + 653) ^ 333) - 586605537), ((cK968.K[12] + 434) ^ 403) - 1055413987, cK968.K[7] - 249687410));
        jLabel3.setForeground(new Color(cK968.K[4] - 903688036, ((cK968.K[8] + 526) ^ 443) - 406611636, ((cK968.K[2] + 374) ^ 28) - 1318588908));
        jPanel.add(jLabel3, lllIlIlIIllIIll);
        jPanel.addMouseListener(new MouseAdapter() { // from class: org.microemu.app.ui.swing.EmulatorSlotPanel.7
            public void mouseClicked(MouseEvent mouseEvent) {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else {
                    EmulatorSlotPanel.this.openFileChooser();
                }
            }
        });
        return jPanel;
    }

    public void setSyncKeyEnabled(boolean lllIlIIllIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (this.chkSyncKey == null || this.chkSyncKey.isSelected() == lllIlIIllIlllll) {
                return;
            }
            this.chkSyncKey.setSelected(lllIlIIllIlllll);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -12767;
        sArr[1] = -7062;
        sArr[2] = -535;
        sArr[3] = -22436;
        sArr[4] = -27537;
        sArr[5] = 4405;
        sArr[6] = -20926;
        sArr[7] = 27259;
        sArr[8] = 30315;
        sArr[9] = -8118;
        sArr[10] = 27584;
        sArr[11] = -19819;
        sArr[12] = 10056;
        sArr[13] = -15900;
        sArr[14] = -1716;
        sArr[15] = 26428;
        sArr[16] = 11873;
        sArr[17] = 19575;
        sArr[18] = 15890;
        sArr[19] = -30674;
        sArr[20] = 27696;
        sArr[21] = 16632;
        sArr[22] = -20987;
        sArr[23] = -30146;
        sArr[24] = 26357;
        sArr[25] = -24268;
        sArr[26] = -3194;
        sArr[27] = 14926;
        sArr[28] = -6174;
        sArr[29] = -26117;
        sArr[30] = 20745;
        sArr[31] = 28453;
        sArr[32] = 13850;
        sArr[33] = 27812;
        sArr[34] = 13858;
        sArr[35] = -26595;
        sArr[36] = -27627;
        sArr[37] = -14289;
        sArr[38] = 17902;
        sArr[39] = 551;
        sArr[40] = 28243;
        sArr[41] = -14076;
        sArr[42] = 9144;
        sArr[43] = 23163;
        sArr[44] = 6159;
        sArr[45] = 10760;
        sArr[46] = 10604;
        sArr[47] = -163;
        sArr[48] = 5658;
        sArr[49] = 11376;
        sArr[50] = 9739;
        sArr[51] = 30774;
        sArr[52] = -21449;
        sArr[53] = 16434;
        sArr[54] = -27183;
        sArr[55] = -9618;
        sArr[56] = 7719;
        sArr[57] = -12159;
        sArr[58] = 29686;
        sArr[59] = 21065;
        sArr[60] = 16330;
        sArr[61] = -30324;
        sArr[62] = 16765;
        sArr[63] = -10341;
        sArr[64] = -10610;
        sArr[65] = -17117;
        sArr[66] = 28079;
        sArr[67] = 20578;
        sArr[68] = -15244;
        sArr[69] = -8055;
        sArr[70] = 28052;
        sArr[71] = -13693;
        sArr[72] = -22953;
        sArr[73] = -28412;
        sArr[74] = 27588;
        sArr[75] = 11013;
        sArr[76] = 26523;
        sArr[77] = -3672;
        sArr[78] = 8591;
        sArr[79] = 3979;
        sArr[80] = 26271;
        sArr[81] = 5257;
        sArr[82] = -10818;
        sArr[83] = -6063;
        sArr[84] = -7070;
        sArr[85] = -12124;
        sArr[86] = -21067;
        sArr[87] = 8850;
        sArr[88] = 7784;
        sArr[89] = -20201;
        sArr[90] = 9172;
        sArr[91] = -15830;
        sArr[92] = 8106;
        sArr[93] = -20045;
        sArr[94] = 10588;
        sArr[95] = -24710;
        sArr[96] = 24145;
        sArr[97] = 3127;
        sArr[98] = -10797;
        sArr[99] = -6038;
        sArr[100] = -25476;
        sArr[101] = -32565;
        sArr[102] = -551;
        sArr[103] = -3398;
        sArr[104] = 26137;
        sArr[105] = -1860;
        sArr[106] = -9251;
        sArr[107] = 21044;
        sArr[108] = -18500;
        sArr[109] = 2499;
        sArr[110] = 8598;
        sArr[111] = -28739;
        sArr[112] = -20815;
        sArr[113] = -31509;
        sArr[114] = -662;
        sArr[115] = 16552;
        sArr[116] = 27751;
        sArr[117] = -3912;
        sArr[118] = 11663;
        sArr[119] = 17136;
        sArr[120] = 10040;
        sArr[121] = 18678;
        sArr[122] = -27763;
        sArr[123] = -7430;
        sArr[124] = 14210;
        sArr[125] = -30327;
        sArr[126] = 27100;
        sArr[127] = -14374;
        sArr[128] = 5885;
        sArr[129] = 3403;
        sArr[130] = 3526;
        sArr[131] = 16529;
        sArr[132] = -2900;
        sArr[133] = 16584;
        sArr[134] = -637;
        sArr[135] = -21822;
        sArr[136] = -18682;
        sArr[137] = 6331;
        sArr[138] = 21339;
        sArr[139] = -17718;
        sArr[140] = -2220;
        sArr[141] = -24205;
        sArr[142] = -26197;
        sArr[143] = 22475;
        sArr[144] = 14032;
        sArr[145] = -792;
        sArr[146] = -2676;
        sArr[147] = -5987;
        sArr[148] = -27468;
        sArr[149] = 10473;
        sArr[150] = -29185;
        sArr[151] = -15636;
        sArr[152] = 5936;
        sArr[153] = -8068;
        sArr[154] = -7395;
        sArr[155] = -9484;
        sArr[156] = 22396;
        sArr[157] = 27011;
        sArr[158] = 12760;
        sArr[159] = -46;
        sArr[160] = -10505;
        sArr[161] = 7961;
        sArr[162] = 30358;
        sArr[163] = -31860;
        sArr[164] = 8102;
        sArr[165] = 13186;
        sArr[166] = -18693;
        sArr[167] = -31773;
        sArr[168] = 16041;
        sArr[169] = -20455;
        sArr[170] = 7088;
        sArr[171] = 23250;
        sArr[172] = 10068;
        sArr[173] = -18058;
        sArr[174] = 26977;
        sArr[175] = 26704;
        sArr[176] = 24307;
        sArr[177] = -2921;
        sArr[178] = -31438;
        sArr[179] = -26565;
        sArr[180] = -4836;
        sArr[181] = -20194;
        sArr[182] = 7545;
        sArr[183] = -25766;
        sArr[184] = -29000;
        sArr[185] = 22569;
        sArr[186] = 4991;
        sArr[187] = -17744;
        sArr[188] = -30909;
        sArr[189] = 26952;
        sArr[190] = -32227;
        sArr[191] = -32741;
        sArr[192] = 9988;
        sArr[193] = -27386;
        sArr[194] = -27261;
        sArr[195] = -28462;
        sArr[196] = -25369;
        sArr[197] = -5879;
        sArr[198] = 15686;
        sArr[199] = -19709;
        sArr[200] = 7820;
        sArr[201] = -30664;
        sArr[202] = 2912;
        sArr[203] = -7497;
        sArr[204] = 24325;
        sArr[205] = 20773;
        sArr[206] = 14814;
        sArr[207] = -12290;
        sArr[208] = 12033;
        sArr[209] = -2899;
        sArr[210] = 27991;
        sArr[211] = 24778;
        sArr[212] = 7397;
        sArr[213] = 12479;
        sArr[214] = -10822;
        sArr[215] = 6824;
        sArr[216] = -6336;
        sArr[217] = -4031;
        sArr[218] = -9413;
        sArr[219] = 6914;
        sArr[220] = 20366;
        sArr[221] = 6573;
        sArr[222] = -11806;
        sArr[223] = 26626;
        sArr[224] = 5895;
        sArr[225] = -2734;
        sArr[226] = -6961;
        sArr[227] = 4437;
        sArr[228] = 13655;
        sArr[229] = -14021;
        sArr[230] = -6860;
        sArr[231] = 23413;
        sArr[232] = -6195;
        sArr[233] = 27092;
        sArr[234] = 8904;
        sArr[235] = -5235;
        sArr[236] = -22753;
        sArr[237] = 4379;
        sArr[238] = 10367;
        sArr[239] = -31109;
        sArr[240] = -6252;
        sArr[241] = -19077;
        sArr[242] = -27397;
        sArr[243] = -17926;
        sArr[244] = 7489;
        sArr[245] = 4451;
        sArr[246] = 9494;
        sArr[247] = -17585;
        sArr[248] = -32745;
        sArr[249] = -28178;
        sArr[250] = 660;
        sArr[251] = 29544;
        sArr[252] = 24297;
        sArr[253] = 20753;
        sArr[254] = 8260;
        sArr[255] = 1624;
        sArr[256] = 16237;
        sArr[257] = -27287;
        sArr[258] = -23290;
        sArr[259] = 31003;
        sArr[260] = -2768;
        sArr[261] = -22160;
        sArr[262] = 1289;
        sArr[263] = -3233;
        sArr[264] = -26700;
        sArr[265] = -5633;
        sArr[266] = 17055;
        sArr[267] = 31606;
        sArr[268] = -12552;
        sArr[269] = -16179;
        sArr[270] = -30687;
        sArr[271] = -18938;
        sArr[272] = 15963;
        sArr[273] = 17688;
        sArr[274] = -9036;
        sArr[275] = -22134;
        sArr[276] = 11725;
        sArr[277] = -20070;
        sArr[278] = 21753;
        sArr[279] = 25560;
        sArr[280] = -24782;
        sArr[281] = -15971;
        sArr[282] = -3317;
        sArr[283] = 2912;
        sArr[284] = 18152;
        sArr[285] = 233;
        sArr[286] = -12092;
        sArr[287] = -24894;
        sArr[288] = 32633;
        sArr[289] = -8941;
        sArr[290] = -27452;
        sArr[291] = -32391;
        sArr[292] = 13715;
        sArr[293] = -11862;
        sArr[294] = -21273;
        sArr[295] = 17320;
        sArr[296] = 16134;
        sArr[297] = 12717;
        sArr[298] = 8925;
        sArr[299] = -3278;
        sArr[300] = -29002;
        sArr[301] = -18250;
        sArr[302] = 8352;
        sArr[303] = 7821;
        sArr[304] = 22450;
        sArr[305] = -10955;
        sArr[306] = -29519;
        sArr[307] = -32392;
        sArr[308] = 15731;
        sArr[309] = 29103;
        sArr[310] = -6960;
        sArr[311] = -21592;
        sArr[312] = -6289;
        sArr[313] = -1616;
        sArr[314] = 748;
        sArr[315] = -27855;
        sArr[316] = -6467;
        sArr[317] = 26815;
        sArr[318] = 16531;
        sArr[319] = -24945;
        sArr[320] = -20575;
        sArr[321] = 17898;
        sArr[322] = 31956;
        sArr[323] = 12766;
        sArr[324] = 30189;
        sArr[325] = 12739;
        sArr[326] = -9022;
        sArr[327] = -23555;
        sArr[328] = -24597;
        sArr[329] = 344;
        sArr[330] = 10815;
        sArr[331] = -13291;
        sArr[332] = -24939;
        sArr[333] = 10429;
        sArr[334] = -28408;
        sArr[335] = 1796;
        sArr[336] = 18355;
        sArr[337] = -10793;
        sArr[338] = -25480;
        sArr[339] = 20939;
        sArr[340] = -27172;
        sArr[341] = -32288;
        sArr[342] = 25781;
        sArr[343] = 5132;
        sArr[344] = 16378;
        sArr[345] = -24213;
        sArr[346] = -9647;
        sArr[347] = 17446;
        sArr[348] = 28324;
        sArr[349] = -16211;
        sArr[350] = 26838;
        sArr[351] = -14604;
        sArr[352] = 6016;
        sArr[353] = 3591;
        sArr[354] = 1160;
        sArr[355] = 16829;
        sArr[356] = 9621;
        sArr[357] = 2480;
        sArr[358] = 9329;
        sArr[359] = -13398;
        sArr[360] = -18430;
        sArr[361] = 27050;
        sArr[362] = 14932;
        sArr[363] = -15320;
        sArr[364] = -12705;
        sArr[365] = 2128;
        sArr[366] = -1869;
        sArr[367] = 28335;
        sArr[368] = -20540;
        sArr[369] = -31184;
        sArr[370] = -11061;
        sArr[371] = -28192;
        sArr[372] = -31351;
        sArr[373] = -11841;
        sArr[374] = 7262;
        sArr[375] = -11335;
        sArr[376] = 22541;
        sArr[377] = -32324;
        sArr[378] = -15772;
        sArr[379] = 13367;
        sArr[380] = 9809;
        sArr[381] = -30272;
        sArr[382] = 12675;
        sArr[383] = -28767;
        sArr[384] = 20378;
        sArr[385] = -27152;
        sArr[386] = 27787;
        sArr[387] = 6644;
        sArr[388] = 1543;
        sArr[389] = 10727;
        sArr[390] = 17457;
        sArr[391] = 13298;
        sArr[392] = -30776;
        sArr[393] = -18127;
        sArr[394] = 23215;
        sArr[395] = -21518;
        sArr[396] = -26998;
        sArr[397] = -32645;
        sArr[398] = 16636;
        sArr[399] = 3822;
        sArr[400] = -30718;
        sArr[401] = -19032;
        sArr[402] = 29753;
        sArr[403] = -13796;
        sArr[404] = 5671;
        sArr[405] = -5601;
        sArr[406] = -9170;
        sArr[407] = 29705;
        sArr[408] = 1883;
        sArr[409] = -5861;
        sArr[410] = -28017;
        sArr[411] = -23654;
        sArr[412] = 7733;
        sArr[413] = 6204;
        sArr[414] = -3825;
        sArr[415] = 28427;
        sArr[416] = 12336;
        sArr[417] = -2566;
        sArr[418] = 31776;
        sArr[419] = 14820;
        sArr[420] = -6663;
        sArr[421] = -26091;
        sArr[422] = -25579;
        sArr[423] = -5170;
        sArr[424] = 16292;
        sArr[425] = 18773;
        sArr[426] = -28037;
        sArr[427] = 9166;
        sArr[428] = 32580;
        sArr[429] = -14217;
        sArr[430] = -5928;
        sArr[431] = -12584;
        sArr[432] = -18453;
        sArr[433] = 17877;
        sArr[434] = -5006;
        sArr[435] = 16844;
        sArr[436] = 28111;
        sArr[437] = 27151;
        sArr[438] = -17244;
        sArr[439] = 23504;
        sArr[440] = 4006;
        sArr[441] = 19137;
        sArr[442] = 441;
        sArr[443] = -26451;
        sArr[444] = -18928;
        sArr[445] = 5104;
        sArr[446] = 27449;
        sArr[447] = 28131;
        sArr[448] = 25676;
        sArr[449] = 30352;
        sArr[450] = -14333;
        sArr[451] = 15130;
        sArr[452] = 16017;
        sArr[453] = 29214;
        sArr[454] = 12281;
        sArr[455] = -30632;
        sArr[456] = -7012;
        sArr[457] = 785;
        sArr[458] = 8689;
        sArr[459] = -1830;
        sArr[460] = -10672;
        sArr[461] = -5148;
        sArr[462] = 27597;
        sArr[463] = 21822;
        sArr[464] = 27747;
        sArr[465] = 9903;
        sArr[466] = -8144;
        sArr[467] = 6698;
        sArr[468] = -25043;
        sArr[469] = 8753;
        sArr[470] = 10;
        sArr[471] = -26517;
        sArr[472] = 21633;
        sArr[473] = -25884;
        sArr[474] = -24168;
        sArr[475] = 8285;
        sArr[476] = 30193;
        sArr[477] = 19466;
        sArr[478] = -15614;
        sArr[479] = -733;
        sArr[480] = -31704;
        sArr[481] = -8546;
        sArr[482] = 16408;
        sArr[483] = 25154;
        sArr[484] = 13915;
        sArr[485] = 6803;
        sArr[486] = 30671;
        sArr[487] = -30680;
        sArr[488] = 5232;
        sArr[489] = 17141;
        sArr[490] = 29079;
        sArr[491] = 8365;
        sArr[492] = 23881;
        sArr[493] = -19624;
        sArr[494] = 13342;
        sArr[495] = 17983;
        sArr[496] = -716;
        sArr[497] = -22790;
        sArr[498] = -8435;
        sArr[499] = -1422;
    }

    private static void mS_i1(short[] sArr) {
        sArr[500] = 16012;
        sArr[501] = 10852;
        sArr[502] = -2081;
        sArr[503] = -10080;
        sArr[504] = -31641;
        sArr[505] = 13019;
        sArr[506] = 29243;
        sArr[507] = -4054;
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
