package org.microemu.app.ui.swing;

import emu.cK968;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.net.Authenticator;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.ListCellRenderer;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeCellRenderer;
import javax.swing.tree.TreePath;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;
import org.microemu.util.JadMidletEntry;
import org.microemu.util.JadProperties;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/ProxyDialog.class */
public class ProxyDialog extends JDialog {
    public /* synthetic */ ProxyInfo selectedProxy;
    public /* synthetic */ JList proxyList;
    public /* synthetic */ DefaultListModel proxyListModel;
    public /* synthetic */ DefaultTreeModel midletTreeModel;
    public /* synthetic */ JTree midletTree;
    public /* synthetic */ Main main;
    private static short[] fD = new short[423];

    /* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/ProxyDialog$CheckBoxNode.class */
    public static class CheckBoxNode {
        public /* synthetic */ String id;
        public /* synthetic */ String text;
        public /* synthetic */ boolean selected;

        public boolean isSelected() {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) == 0) {
                return this.selected;
            }
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }

        public String getText() {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) == 0) {
                return this.text;
            }
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }

        public void setSelected(boolean lIllIIlIllIlIIl) {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) != 0) {
                try {
                    throw null;
                } catch (Throwable unused) {
                    throw null;
                }
            } else {
                this.selected = lIllIIlIllIlIIl;
            }
        }

        public String toString() {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) == 0) {
                return this.text;
            }
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }

        public CheckBoxNode(String lIllIIlIlllllII, String lIllIIlIllllIll, boolean lIllIIlIllllIlI) {
            this.text = lIllIIlIlllllII;
            this.id = lIllIIlIllllIll;
            this.selected = lIllIIlIllllIlI;
        }

        public String getId() {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) == 0) {
                return this.id;
            }
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/ProxyDialog$CheckBoxNodeRenderer.class */
    private static class CheckBoxNodeRenderer extends JCheckBox implements TreeCellRenderer {
        private static short[] fD = new short[48];

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
        public CheckBoxNodeRenderer() {
            setOpaque(((cK968.K[11] + 249) ^ 885) - 790947334);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
        public Component getTreeCellRendererComponent(JTree llIIlIlIIIIlIll, Object llIIlIlIIIIlIlI, boolean llIIlIlIIIIlIIl, boolean z, boolean z2, int i, boolean z3) {
            int i2 = cK968.K[0];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                try {
                    throw null;
                } catch (Throwable unused) {
                    throw null;
                }
            }
            DefaultMutableTreeNode llIIlIlIIIIIlII = (DefaultMutableTreeNode) llIIlIlIIIIlIlI;
            Object userObject = llIIlIlIIIIIlII.getUserObject();
            if (userObject instanceof CheckBoxNode) {
                CheckBoxNode llIIlIlIIIIllIl = (CheckBoxNode) userObject;
                setText(llIIlIlIIIIllIl.getText());
                setSelected(llIIlIlIIIIllIl.isSelected());
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                setText(llIIlIlIIIIlIlI.toString());
                setSelected(((cK968.K[11] + 249) ^ 885) - 790947335);
            }
            if (llIIlIlIIIIlIIl) {
                setBackground(UIManager.getColor(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688600, cK968.K[14] - 586605604)));
                setForeground(UIManager.getColor(mS(cK968.K[5] - 1168746767, cK968.K[4] - 903688142, cK968.K[7] ^ 249643197)));
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                setBackground(llIIlIlIIIIlIll.getBackground());
                setForeground(llIIlIlIIIIlIll.getForeground());
            }
            return this;
        }

        static {
            mS_i0(fD);
        }

        private static void mS_i0(short[] sArr) {
            sArr[0] = 13864;
            sArr[1] = -2977;
            sArr[2] = 24032;
            sArr[3] = 2147;
            sArr[4] = 25700;
            sArr[5] = -18362;
            sArr[6] = -25029;
            sArr[7] = -32108;
            sArr[8] = -16782;
            sArr[9] = -1820;
            sArr[10] = 21460;
            sArr[11] = 27291;
            sArr[12] = 28719;
            sArr[13] = 21030;
            sArr[14] = -24180;
            sArr[15] = 28541;
            sArr[16] = 3642;
            sArr[17] = -17328;
            sArr[18] = -12821;
            sArr[19] = 12372;
            sArr[20] = -5035;
            sArr[21] = 2133;
            sArr[22] = 17968;
            sArr[23] = 16995;
            sArr[24] = 13903;
            sArr[25] = 28920;
            sArr[26] = -9312;
            sArr[27] = 2679;
            sArr[28] = 26641;
            sArr[29] = -17918;
            sArr[30] = -26263;
            sArr[31] = 1897;
            sArr[32] = 15894;
            sArr[33] = -900;
            sArr[34] = 22039;
            sArr[35] = -6096;
            sArr[36] = -5063;
            sArr[37] = -12175;
            sArr[38] = 1557;
            sArr[39] = 6767;
            sArr[40] = -31139;
            sArr[41] = 18696;
            sArr[42] = 19376;
            sArr[43] = 12999;
            sArr[44] = -4253;
            sArr[45] = 2418;
            sArr[46] = 16953;
            sArr[47] = -14247;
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

    /* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/ProxyDialog$ProxyListRenderer.class */
    private static class ProxyListRenderer extends JPanel implements ListCellRenderer {
        public /* synthetic */ JCheckBox checkBox = new JCheckBox();
        public /* synthetic */ JLabel label = new JLabel();
        private static short[] fD = new short[10];

        public ProxyListRenderer() {
            setLayout(new BorderLayout());
            add(this.checkBox, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903645412));
            add(this.label, mS(cK968.K[14] - 586648936, cK968.K[5] - 1168746785, cK968.K[4] - 903644768));
        }

        public Component getListCellRendererComponent(JList lllIlllllIllIll, Object lllIlllllIllIlI, int i, boolean lllIlllllIllIII, boolean z) {
            int i2 = cK968.K[0];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                try {
                    throw null;
                } catch (Throwable unused) {
                    throw null;
                }
            }
            ProxyInfo proxyInfo = (ProxyInfo) lllIlllllIllIlI;
            this.checkBox.setSelected(proxyInfo.isEnabled());
            this.label.setText(proxyInfo.toString());
            if (lllIlllllIllIII) {
                setBackground(lllIlllllIllIll.getSelectionBackground());
                setForeground(lllIlllllIllIll.getSelectionForeground());
                this.checkBox.setBackground(lllIlllllIllIll.getSelectionBackground());
                this.label.setForeground(lllIlllllIllIll.getSelectionForeground());
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                setBackground(lllIlllllIllIll.getBackground());
                setForeground(lllIlllllIllIll.getForeground());
                this.checkBox.setBackground(lllIlllllIllIll.getBackground());
                this.label.setForeground(lllIlllllIllIll.getForeground());
            }
            return this;
        }

        static {
            mS_i0(fD);
        }

        private static void mS_i0(short[] sArr) {
            sArr[0] = 3620;
            sArr[1] = 11371;
            sArr[2] = -29220;
            sArr[3] = -8097;
            sArr[4] = 7217;
            sArr[5] = 14356;
            sArr[6] = -2547;
            sArr[7] = 21070;
            sArr[8] = -20828;
            sArr[9] = -32491;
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

    public static /* synthetic */ ProxyInfo access$200(ProxyDialog lIIllllIIllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIllllIIllIllI.selectedProxy;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ DefaultListModel access$100(ProxyDialog lIIllllIlIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIllllIlIllIlI.proxyListModel;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    public void editProxy() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.selectedProxy == null) {
            JOptionPane.showMessageDialog(this, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688184, ((cK968.K[4] + 520) ^ 94) - 903644918));
            return;
        }
        ProxyEditDialog proxyEditDialog = new ProxyEditDialog(this, this.selectedProxy);
        proxyEditDialog.setVisible(cK968.K[14] - 586648939);
        if (proxyEditDialog.isSaved()) {
            ProxyManager.getInstance().updateProxy(proxyEditDialog.getProxyInfo());
            Config.saveProxies();
            refreshProxies();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void importProxies() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        JFileChooser lIIllllIlllIIIl = new JFileChooser();
        lIIllllIlllIIIl.setDialogTitle(mS(((cK968.K[11] + 249) ^ 885) - 790947305, cK968.K[4] ^ 903688187, ((cK968.K[4] + 520) ^ 94) - 903643827));
        if (lIIllllIlllIIIl.showOpenDialog(this) != 0) {
            return;
        }
        File lIIllllIlllIlIl = lIIllllIlllIIIl.getSelectedFile();
        int lIIllllIlllIlII = cK968.K[14] - 586648940;
        BufferedReader lIIllllIlllIIll = null;
        try {
            try {
                BufferedReader lIIllllIlllIIll2 = new BufferedReader(new FileReader(lIIllllIlllIlIl));
                List proxies = ProxyManager.getInstance().getProxies();
                while (true) {
                    String line = lIIllllIlllIIll2.readLine();
                    if (line == null) {
                        Config.saveProxies();
                        refreshProxies();
                        JOptionPane.showMessageDialog(this, mS(((cK968.K[15] ^ 262) + 4) ^ 503729780, ((cK968.K[7] ^ 553) + 602) ^ 249688504, ((cK968.K[15] ^ 799) + 720) ^ 503770411) + lIIllllIlllIlII + mS(((cK968.K[10] ^ 391) + 502) ^ 221372132, ((cK968.K[5] ^ 574) + 734) ^ 1168748026, cK968.K[7] ^ 249645097));
                        if (lIIllllIlllIIll2 != null) {
                            try {
                                lIIllllIlllIIll2.close();
                                int i2 = cK968.K[1];
                                if (((i2 * (i2 + 1)) & 1) != 0) {
                                    throw null;
                                }
                                return;
                            } catch (Exception e) {
                                int i3 = cK968.K[1];
                                if (((i3 * (i3 + 1)) & 1) != 0) {
                                    throw null;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    String strTrim = line.trim();
                    if (strTrim.isEmpty()) {
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        String[] lIIllllIllllIIl = strTrim.split(mS(cK968.K[5] - 1168746732, cK968.K[4] - 903688165, cK968.K[7] ^ 249646439));
                        if (lIIllllIllllIIl.length >= (((cK968.K[12] ^ 401) + 864) ^ 1055414157)) {
                            String strTrim2 = lIIllllIllllIIl[((cK968.K[6] + 244) ^ 242) - 368121914].trim();
                            int lIIllllIlllllII = Integer.parseInt(lIIllllIllllIIl[((cK968.K[6] + 388) ^ 247) - 368122286].trim());
                            int i5 = (-1518186691) + cK968.K[9];
                            int lIIlllllIIIIIII = cK968.K[3] ^ 954838593;
                            while (lIIlllllIIIIIII < proxies.size()) {
                                ProxyInfo lIIlllllIIIIIlI = (ProxyInfo) proxies.get(lIIlllllIIIIIII);
                                if (lIIlllllIIIIIlI.getHost().equalsIgnoreCase(strTrim2) && lIIlllllIIIIIlI.getPort() == lIIllllIlllllII) {
                                    i5 = cK968.K[13] - 570463774;
                                    int i6 = cK968.K[1];
                                    if (((i6 * (i6 + 1)) & 1) == 0) {
                                        break;
                                    } else {
                                        throw null;
                                    }
                                }
                                lIIlllllIIIIIII++;
                                int i7 = cK968.K[1];
                                if (((i7 * (i7 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                            if (i5 != 0) {
                                int i8 = cK968.K[1];
                                if (((i8 * (i8 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                ProxyInfo proxyInfo = new ProxyInfo();
                                proxyInfo.setId(UUID.randomUUID().toString());
                                proxyInfo.setHost(strTrim2);
                                proxyInfo.setPort(lIIllllIlllllII);
                                if (lIIllllIllllIIl.length >= ((cK968.K[2] + 714) ^ 165) - 1318589267) {
                                    proxyInfo.setUsername(lIIllllIllllIIl[cK968.K[12] ^ 1055413692].trim());
                                    proxyInfo.setPassword(lIIllllIllllIIl[cK968.K[9] - 1518186688].trim());
                                }
                                proxyInfo.setName(mS(((cK968.K[9] ^ 808) + 936) ^ 1518188463, ((cK968.K[0] + 194) ^ 441) - 1240755550, (-570422382) + cK968.K[13]) + proxyInfo.getHost());
                                proxyInfo.setType(ProxyInfo.Type.HTTP);
                                proxyInfo.setEnabled(cK968.K[6] ^ 368121813);
                                ProxyManager.getInstance().addProxy(proxyInfo);
                                lIIllllIlllIlII++;
                            }
                        }
                        int i9 = cK968.K[1];
                        if (((i9 * (i9 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        lIIllllIlllIIll.close();
                        int i10 = cK968.K[1];
                        if (((i10 * (i10 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (Exception e2) {
                    }
                }
                throw th;
            }
        } catch (Exception lIIllllIlllIllI) {
            JOptionPane.showMessageDialog(this, mS(((cK968.K[7] + 201) ^ 595) - 249686959, cK968.K[13] - 570463768, ((cK968.K[2] + 110) ^ 745) - 1318546364) + lIIllllIlllIllI.getMessage());
            if (0 != 0) {
                try {
                    lIIllllIlllIIll.close();
                    int i11 = cK968.K[1];
                    if (((i11 * (i11 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Exception e3) {
                    int i12 = cK968.K[1];
                    if (((i12 * (i12 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v9, types: [boolean, int] */
    public void refreshMidlets() {
        List<EmulatorSlotPanel> allSlots;
        int i;
        String strMS;
        JadProperties jadProperties;
        String suiteName;
        Vector childrenMidletEntries;
        String strMS2;
        boolean z;
        int i2;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode) this.midletTreeModel.getRoot();
        defaultMutableTreeNode.removeAllChildren();
        if (this.selectedProxy == null) {
            this.midletTreeModel.reload();
            return;
        }
        if (this.main == null || this.main.multiScreenPanel == null) {
            allSlots = Collections.EMPTY_LIST;
        } else {
            allSlots = this.main.multiScreenPanel.getAllSlots();
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        List<EmulatorSlotPanel> list = allSlots;
        if (this.selectedProxy == null || list.isEmpty()) {
            i = cK968.K[4] ^ 903688166;
        } else {
            i = ((cK968.K[11] + 249) ^ 885) - 790947334;
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int i6 = i;
        int i7 = ((cK968.K[4] + 520) ^ 94) - 903688624;
        while (i7 < list.size()) {
            String assignedProxyId = ProxyManager.getInstance().getAssignedProxyId(mS(cK968.K[14] - 586648831, cK968.K[5] - 1168746786, cK968.K[4] - 903640902) + list.get(i7).getSlotId());
            if (this.selectedProxy == null || !this.selectedProxy.getId().equals(assignedProxyId)) {
                i6 = cK968.K[7] ^ 249687421;
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) == 0) {
                    break;
                } else {
                    throw null;
                }
            }
            i7++;
            int i9 = cK968.K[1];
            if (((i9 * (i9 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (list.isEmpty()) {
            strMS = mS(((cK968.K[12] ^ 401) + 864) ^ 1055414269, ((cK968.K[6] + 244) ^ 242) - 368121900, ((cK968.K[6] + 388) ^ 247) - 368074923);
            int i10 = cK968.K[1];
            if (((i10 * (i10 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            strMS = mS((-1518186563) + cK968.K[9], cK968.K[3] ^ 954838609, cK968.K[13] - 570415855) + list.size() + mS(((cK968.K[2] + 714) ^ 165) - 1318589127, cK968.K[12] ^ 1055413691, cK968.K[9] - 1518138132);
        }
        DefaultMutableTreeNode defaultMutableTreeNode2 = new DefaultMutableTreeNode(new CheckBoxNode(strMS, mS(((cK968.K[9] ^ 808) + 936) ^ 1518188294, ((cK968.K[0] + 194) ^ 441) - 1240755549, (-570414974) + cK968.K[13]), i6));
        defaultMutableTreeNode.add(defaultMutableTreeNode2);
        int i11 = cK968.K[6] ^ 368121812;
        while (i11 < list.size()) {
            EmulatorSlotPanel emulatorSlotPanel = list.get(i11);
            int slotId = emulatorSlotPanel.getSlotId();
            String str = mS(((cK968.K[15] ^ 262) + 4) ^ 503729754, ((cK968.K[7] ^ 553) + 602) ^ 249688491, ((cK968.K[15] ^ 799) + 720) ^ 503772762) + slotId;
            String assignedProxyId2 = ProxyManager.getInstance().getAssignedProxyId(str);
            ProxyInfo proxyById = ProxyManager.getInstance().getProxyById(assignedProxyId2);
            if (proxyById != null) {
                strMS2 = mS(((cK968.K[10] ^ 391) + 502) ^ 221371936, ((cK968.K[5] ^ 574) + 734) ^ 1168748030, cK968.K[7] ^ 249647777) + proxyById.getName() + mS(((cK968.K[7] + 201) ^ 595) - 249686895, cK968.K[13] - 570463774, ((cK968.K[2] + 110) ^ 745) - 1318544110);
                int i12 = cK968.K[1];
                if (((i12 * (i12 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                strMS2 = mS(((cK968.K[7] ^ 748) + 697) ^ 249688813, cK968.K[3] ^ 954838619, ((cK968.K[2] + 230) ^ 977) - 1318543182);
            }
            String str2 = strMS2;
            String str3 = mS(((cK968.K[7] + 871) ^ 141) - 249687976, ((cK968.K[10] ^ 984) + 912) ^ 221372972, (-1168700534) + cK968.K[5]) + slotId + str2;
            if (emulatorSlotPanel.getCurrentJarFile() != null) {
                str3 = mS(cK968.K[9] - 1518186498, ((cK968.K[5] ^ 598) + 452) ^ 1168747825, cK968.K[12] ^ 1055449359) + slotId + mS(cK968.K[9] ^ 1518186502, ((cK968.K[5] ^ 247) + 229) ^ 1168747191, ((cK968.K[14] + 653) ^ 333) - 586603157) + emulatorSlotPanel.getCurrentJarFile().getName() + mS(((cK968.K[12] + 434) ^ 403) - 1055413788, cK968.K[7] - 249687420, cK968.K[4] - 903642000) + str2;
            }
            String str4 = str3;
            if (this.selectedProxy == null || !this.selectedProxy.getId().equals(assignedProxyId2)) {
                z = ((cK968.K[2] + 374) ^ 28) - 1318589058;
            } else {
                i2 = ((cK968.K[8] + 526) ^ 443) - 406611770;
                int i13 = cK968.K[1];
                if (((i13 * (i13 + 1)) & 1) != 0) {
                    z = i2;
                    throw null;
                }
            }
            z = i2;
            defaultMutableTreeNode2.add(new DefaultMutableTreeNode(new CheckBoxNode(str4, str, z)));
            i11++;
            int i14 = cK968.K[1];
            if (((i14 * (i14 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (this.main != null && this.main.common != null && this.main.common.jad != null && (suiteName = (jadProperties = this.main.common.jad).getSuiteName()) != null && (childrenMidletEntries = jadProperties.getChildrenMidletEntries()) != null && !childrenMidletEntries.isEmpty()) {
            DefaultMutableTreeNode defaultMutableTreeNode3 = new DefaultMutableTreeNode(new CheckBoxNode(mS(((cK968.K[0] + 905) ^ 804) - 1240755135, ((cK968.K[7] + 448) ^ 742) - 249687501, cK968.K[6] ^ 368157350) + suiteName, suiteName, cK968.K[15] ^ 503729973));
            defaultMutableTreeNode.add(defaultMutableTreeNode3);
            int i15 = ((cK968.K[6] ^ 601) + 152) ^ 368121381;
            while (i15 < childrenMidletEntries.size()) {
                JadMidletEntry jadMidletEntry = (JadMidletEntry) childrenMidletEntries.get(i15);
                String str5 = suiteName + mS((-1055413480) + cK968.K[12], (-586648939) + cK968.K[14], cK968.K[9] ^ 1518143298) + jadMidletEntry.getName();
                defaultMutableTreeNode3.add(new DefaultMutableTreeNode(new CheckBoxNode(jadMidletEntry.getName() + mS(cK968.K[15] ^ 503730146, ((cK968.K[1] ^ 30) + 292) ^ 740172927, ((cK968.K[4] ^ 742) + 309) ^ 903715120), str5, (-1168746791) + cK968.K[5])));
                ProxyManager.getInstance().registerMidletClass(jadMidletEntry.getClassName(), str5);
                i15++;
                int i16 = cK968.K[1];
                if (((i16 * (i16 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        this.midletTreeModel.reload();
        expandAll();
        updateMidletSelection();
    }

    public static /* synthetic */ JList access$000(ProxyDialog lIIllllIlIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIllllIlIlllIl.proxyList;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void refreshProxies() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.proxyListModel.clear();
        List proxies = ProxyManager.getInstance().getProxies();
        int lIlIIIIIIlIllIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lIlIIIIIIlIllIl < proxies.size()) {
            this.proxyListModel.addElement(proxies.get(lIlIIIIIIlIllIl));
            lIlIIIIIIlIllIl++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    public void addProxy() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        ProxyEditDialog proxyEditDialog = new ProxyEditDialog(this, null);
        proxyEditDialog.setVisible(((cK968.K[11] + 249) ^ 885) - 790947334);
        if (proxyEditDialog.isSaved()) {
            ProxyManager.getInstance().addProxy(proxyEditDialog.getProxyInfo());
            Config.saveProxies();
            refreshProxies();
        }
    }

    public void recursiveSetSelected(DefaultMutableTreeNode lIlIIIIIIllIllI, boolean lIlIIIIIIllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlIIIIIIllIllI.getUserObject() instanceof CheckBoxNode) {
            CheckBoxNode lIlIIIIIIlllIIl = (CheckBoxNode) lIlIIIIIIllIllI.getUserObject();
            lIlIIIIIIlllIIl.setSelected(lIlIIIIIIllIlIl);
            handleAssignmentChange(lIlIIIIIIlllIIl);
        }
        int lIlIIIIIIlllIII = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lIlIIIIIIlllIII < lIlIIIIIIllIllI.getChildCount()) {
            recursiveSetSelected((DefaultMutableTreeNode) lIlIIIIIIllIllI.getChildAt(lIlIIIIIIlllIII), lIlIIIIIIllIlIl);
            lIlIIIIIIlllIII++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public static /* synthetic */ ProxyInfo access$202(ProxyDialog lIIllllIlIlIllI, ProxyInfo lIIllllIlIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lIIllllIlIlIllI.selectedProxy = lIIllllIlIlIlIl;
        return lIIllllIlIlIlIl;
    }

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JPanel createMidletPanel() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setBorder(BorderFactory.createTitledBorder(mS(((cK968.K[11] + 249) ^ 885) - 790947114, cK968.K[4] ^ 903688176, ((cK968.K[4] + 520) ^ 94) - 903653533)));
        this.midletTree = new JTree(new DefaultMutableTreeNode(mS(cK968.K[14] - 586648697, cK968.K[5] - 1168746787, cK968.K[4] - 903652347)));
        try {
            this.midletTree.setRootVisible(cK968.K[7] ^ 249687421);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable th) {
        }
        this.midletTree.setCellRenderer(new CheckBoxNodeRenderer());
        this.midletTree.addMouseListener(new MouseAdapter() { // from class: org.microemu.app.ui.swing.ProxyDialog.9
            /* JADX WARN: Multi-variable type inference failed */
            public void mouseClicked(MouseEvent llIllllIIIIlIll) {
                int i3;
                TreePath llIllllIIIlIIII;
                Rectangle pathBounds;
                int i4 = cK968.K[0];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                }
                int x = llIllllIIIIlIll.getX();
                int llIllllIIIIlIIl = llIllllIIIIlIll.getY();
                int llIllllIIIIlIII = ProxyDialog.access$800(ProxyDialog.this).getRowForLocation(x, llIllllIIIIlIIl);
                if (llIllllIIIIlIII == ((cK968.K[11] + 249) ^ 885) - 790947336 && (llIllllIIIlIIII = ProxyDialog.access$800(ProxyDialog.this).getClosestPathForLocation(x, llIllllIIIIlIIl)) != null && (pathBounds = ProxyDialog.access$800(ProxyDialog.this).getPathBounds(llIllllIIIlIIII)) != null && llIllllIIIIlIIl >= pathBounds.y && llIllllIIIIlIIl <= pathBounds.y + pathBounds.height) {
                    llIllllIIIIlIII = ProxyDialog.access$800(ProxyDialog.this).getRowForPath(llIllllIIIlIIII);
                }
                TreePath llIllllIIIIIlll = ProxyDialog.access$800(ProxyDialog.this).getPathForRow(llIllllIIIIlIII);
                if (llIllllIIIIIlll != null) {
                    DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode) llIllllIIIIIlll.getLastPathComponent();
                    if (defaultMutableTreeNode.getUserObject() instanceof CheckBoxNode) {
                        if (((CheckBoxNode) defaultMutableTreeNode.getUserObject()).isSelected()) {
                            i3 = ((cK968.K[4] + 520) ^ 94) - 903688624;
                        } else {
                            i3 = cK968.K[4] ^ 903688167;
                            int i5 = cK968.K[1];
                            if (((i5 * (i5 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        ProxyDialog.access$900(ProxyDialog.this, defaultMutableTreeNode, i3);
                        ProxyDialog.this.refreshMidlets();
                    }
                }
            }
        });
        this.midletTreeModel = this.midletTree.getModel();
        jPanel.add(new JScrollPane(this.midletTree), mS(((cK968.K[12] ^ 401) + 864) ^ 1055414136, ((cK968.K[6] + 244) ^ 242) - 368121908, ((cK968.K[6] + 388) ^ 247) - 368086282));
        return jPanel;
    }

    public JPanel createProxyPanel() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        JPanel lIlIIIIIlIllllI = new JPanel(new BorderLayout());
        lIlIIIIIlIllllI.setBorder(BorderFactory.createTitledBorder(mS(((cK968.K[11] + 249) ^ 885) - 790947082, cK968.K[4] ^ 903688161, ((cK968.K[4] + 520) ^ 94) - 903652378)));
        this.proxyListModel = new DefaultListModel();
        this.proxyList = new JList(this.proxyListModel);
        try {
            this.proxyList.setSelectionMode(cK968.K[14] - 586648938);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable th) {
        }
        this.proxyList.setCellRenderer(new ProxyListRenderer());
        this.proxyList.addMouseListener(new MouseAdapter() { // from class: org.microemu.app.ui.swing.ProxyDialog.2
            /* JADX WARN: Multi-variable type inference failed */
            public void mouseClicked(MouseEvent mouseEvent) {
                boolean z;
                int i3;
                int i4 = cK968.K[0];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                }
                int iLocationToIndex = ProxyDialog.access$000(ProxyDialog.this).locationToIndex(mouseEvent.getPoint());
                if (iLocationToIndex != ((cK968.K[11] + 249) ^ 885) - 790947336) {
                    ProxyInfo proxyInfo = (ProxyInfo) ProxyDialog.access$100(ProxyDialog.this).getElementAt(iLocationToIndex);
                    if (mouseEvent.getX() < (cK968.K[4] ^ 903688191)) {
                        if (proxyInfo.isEnabled()) {
                            z = cK968.K[14] - 586648940;
                        } else {
                            i3 = ((cK968.K[4] + 520) ^ 94) - 903688623;
                            int i5 = cK968.K[1];
                            if (((i5 * (i5 + 1)) & 1) != 0) {
                                z = i3;
                                throw null;
                            }
                        }
                        z = i3;
                        proxyInfo.setEnabled(z);
                        ProxyDialog.access$000(ProxyDialog.this).repaint();
                        Config.saveProxies();
                        ProxyManager.getInstance().triggerGlobalReconnect();
                    }
                }
            }
        });
        this.proxyList.addListSelectionListener(new ListSelectionListener() { // from class: org.microemu.app.ui.swing.ProxyDialog.3
            public void valueChanged(ListSelectionEvent lIllllIlllIIIII) {
                int i3 = cK968.K[0];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else {
                    if (lIllllIlllIIIII.getValueIsAdjusting()) {
                        return;
                    }
                    ProxyDialog.access$202(ProxyDialog.this, (ProxyInfo) ProxyDialog.access$000(ProxyDialog.this).getSelectedValue());
                    ProxyDialog.this.refreshMidlets();
                }
            }
        });
        lIlIIIIIlIllllI.add(new JScrollPane(this.proxyList), mS(cK968.K[5] - 1168746544, cK968.K[4] - 903688160, cK968.K[7] ^ 249651672));
        JPanel lIlIIIIIlIlllIl = new JPanel(new GridLayout(((cK968.K[12] ^ 401) + 864) ^ 1055414156, ((cK968.K[6] + 244) ^ 242) - 368121913, ((cK968.K[6] + 388) ^ 247) - 368122285, (-1518186689) + cK968.K[9]));
        JPanel jPanel = new JPanel(new GridLayout(cK968.K[3] ^ 954838592, cK968.K[13] - 570463773, ((cK968.K[2] + 714) ^ 165) - 1318589269, cK968.K[12] ^ 1055413692));
        JButton jButton = new JButton(mS(cK968.K[9] - 1518186431, ((cK968.K[9] ^ 808) + 936) ^ 1518188432, ((cK968.K[0] + 194) ^ 441) - 1240719384));
        jButton.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.ProxyDialog.4
            public void actionPerformed(ActionEvent actionEvent) {
                int i3 = cK968.K[0];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else {
                    ProxyDialog.access$300(ProxyDialog.this);
                }
            }
        });
        JButton jButton2 = new JButton(mS((-570463512) + cK968.K[13], cK968.K[6] ^ 368121808, ((cK968.K[15] ^ 262) + 4) ^ 503759096));
        jButton2.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.ProxyDialog.5
            public void actionPerformed(ActionEvent actionEvent) {
                int i3 = cK968.K[0];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else {
                    ProxyDialog.access$400(ProxyDialog.this);
                }
            }
        });
        jPanel.add(jButton);
        jPanel.add(jButton2);
        JPanel jPanel2 = new JPanel(new GridLayout(((cK968.K[7] ^ 553) + 602) ^ 249688495, ((cK968.K[15] ^ 799) + 720) ^ 503729912, ((cK968.K[10] ^ 391) + 502) ^ 221372095, ((cK968.K[5] ^ 574) + 734) ^ 1168748021));
        JButton jButton3 = new JButton(mS(cK968.K[7] ^ 249687158, ((cK968.K[7] + 201) ^ 595) - 249687055, cK968.K[13] - 570427030));
        jButton3.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.ProxyDialog.6
            public void actionPerformed(ActionEvent actionEvent) {
                int i3 = cK968.K[0];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else {
                    ProxyDialog.access$500(ProxyDialog.this);
                }
            }
        });
        JButton lIlIIIIIlIlIlll = new JButton(mS(((cK968.K[2] + 110) ^ 745) - 1318589038, ((cK968.K[7] ^ 748) + 697) ^ 249688655, cK968.K[3] ^ 954802453));
        lIlIIIIIlIlIlll.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.ProxyDialog.7
            public void actionPerformed(ActionEvent actionEvent) {
                int i3 = cK968.K[0];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else {
                    ProxyDialog.access$600(ProxyDialog.this);
                }
            }
        });
        jPanel2.add(jButton3);
        jPanel2.add(lIlIIIIIlIlIlll);
        JButton lIlIIIIIlIlIllI = new JButton(mS(((cK968.K[2] + 230) ^ 977) - 1318588617, ((cK968.K[7] + 871) ^ 141) - 249688151, ((cK968.K[10] ^ 984) + 912) ^ 221340460));
        lIlIIIIIlIlIllI.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.ProxyDialog.8
            public void actionPerformed(ActionEvent actionEvent) {
                int i3 = cK968.K[0];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else {
                    ProxyDialog.access$700(ProxyDialog.this);
                }
            }
        });
        lIlIIIIIlIlllIl.add(jPanel);
        lIlIIIIIlIlllIl.add(jPanel2);
        lIlIIIIIlIlllIl.add(lIlIIIIIlIlIllI);
        lIlIIIIIlIllllI.add(lIlIIIIIlIlllIl, mS((-1168746495) + cK968.K[5], cK968.K[9] - 1518186686, ((cK968.K[5] ^ 598) + 452) ^ 1168715410));
        return lIlIIIIIlIllllI;
    }

    public static /* synthetic */ void access$400(ProxyDialog lIIllllIlIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            lIIllllIlIIlllI.editProxy();
        }
    }

    public void updateMidletSelection() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        clearTreeSelection((DefaultMutableTreeNode) this.midletTreeModel.getRoot());
        if (this.selectedProxy != null) {
            updateTreeSelection((DefaultMutableTreeNode) this.midletTreeModel.getRoot());
        }
        this.midletTree.repaint();
    }

    public void expandAll() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlIIIIIlIIIIIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lIlIIIIIlIIIIIl < this.midletTree.getRowCount()) {
            this.midletTree.expandRow(lIlIIIIIlIIIIIl);
            lIlIIIIIlIIIIIl++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public void setVisible(boolean lIlIIIIIIlIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlIIIIIIlIIlII) {
            refreshProxies();
            refreshMidlets();
        }
        super.setVisible(lIlIIIIIIlIIlII);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v9, types: [boolean, int] */
    public ProxyDialog(Main lIlIIIIIlllIlII) {
        super(lIlIIIIIlllIlII, mS(((cK968.K[11] + 249) ^ 885) - 790947034, cK968.K[4] ^ 903688182, ((cK968.K[4] + 520) ^ 94) - 903654783), (boolean) (cK968.K[14] - 586648940));
        this.main = lIlIIIIIlllIlII;
        try {
            setResizable(cK968.K[5] - 1168746791);
        } catch (Throwable th) {
        }
        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout());
        setSize(cK968.K[4] - 903687366, cK968.K[7] ^ 249687177);
        setLocationRelativeTo(lIlIIIIIlllIlII);
        JPanel jPanel = new JPanel(new GridLayout(((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368121912, ((cK968.K[6] + 388) ^ 247) - 368122277, (-1518186691) + cK968.K[9]));
        jPanel.add(createProxyPanel());
        jPanel.add(createMidletPanel());
        contentPane.add(jPanel, mS(cK968.K[3] ^ 954838710, cK968.K[13] - 570463769, ((cK968.K[2] + 714) ^ 165) - 1318553266));
        JPanel lIlIIIIIlllIIIl = new JPanel(new FlowLayout(cK968.K[12] ^ 1055413692));
        JButton jButton = new JButton(mS(cK968.K[9] - 1518186374, ((cK968.K[9] ^ 808) + 936) ^ 1518188438, ((cK968.K[0] + 194) ^ 441) - 1240721077));
        jButton.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.ProxyDialog.1
            public void actionPerformed(ActionEvent actionEvent) {
                int i = cK968.K[0];
                if (((i * (i + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                } else {
                    ProxyDialog.this.dispose();
                }
            }
        });
        lIlIIIIIlllIIIl.add(jButton);
        contentPane.add(lIlIIIIIlllIIIl, mS((-570463479) + cK968.K[13], cK968.K[6] ^ 368121809, ((cK968.K[15] ^ 262) + 4) ^ 503762320));
        refreshProxies();
        refreshMidlets();
    }

    public static /* synthetic */ void access$500(ProxyDialog lIIllllIlIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            lIIllllIlIIlIll.deleteProxy();
        }
    }

    public static /* synthetic */ void access$700(ProxyDialog lIIllllIlIIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            lIIllllIlIIIlIl.importProxies();
        }
    }

    public void deleteProxy() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Object[] lIIlllllIIlllll = this.proxyList.getSelectedValues();
        if (lIIlllllIIlllll == null || lIIlllllIIlllll.length == 0) {
            JOptionPane.showMessageDialog(this, mS(((cK968.K[11] + 249) ^ 885) - 790947013, cK968.K[4] ^ 903688138, ((cK968.K[4] + 520) ^ 94) - 903649378));
            return;
        }
        if (JOptionPane.showConfirmDialog(this, mS(cK968.K[14] - 586648574, cK968.K[5] - 1168746784, cK968.K[4] - 903647739) + lIIlllllIIlllll.length + mS(cK968.K[7] ^ 249687048, ((cK968.K[12] ^ 401) + 864) ^ 1055414147, ((cK968.K[6] + 244) ^ 242) - 368081389), mS(((cK968.K[6] + 388) ^ 247) - 368121902, (-1518186684) + cK968.K[9], cK968.K[3] ^ 954810091), cK968.K[13] - 570463775) == 0) {
            int lIIlllllIlIIIIl = ((cK968.K[2] + 714) ^ 165) - 1318589271;
            while (lIIlllllIlIIIIl < lIIlllllIIlllll.length) {
                ProxyInfo lIIlllllIlIIIlI = (ProxyInfo) lIIlllllIIlllll[lIIlllllIlIIIIl];
                ProxyManager.getInstance().removeProxy(lIIlllllIlIIIlI.getId());
                lIIlllllIlIIIIl++;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            Config.saveProxies();
            this.selectedProxy = null;
            refreshProxies();
            refreshMidlets();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateTreeSelection(DefaultMutableTreeNode defaultMutableTreeNode) {
        boolean z;
        int i;
        List<EmulatorSlotPanel> allSlots;
        int i2;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (defaultMutableTreeNode.getUserObject() instanceof CheckBoxNode) {
            CheckBoxNode checkBoxNode = (CheckBoxNode) defaultMutableTreeNode.getUserObject();
            if (mS(((cK968.K[11] + 249) ^ 885) - 790947186, cK968.K[4] ^ 903688174, ((cK968.K[4] + 520) ^ 94) - 903639823).equals(checkBoxNode.getId())) {
                if (this.main == null || this.main.multiScreenPanel == null) {
                    allSlots = Collections.EMPTY_LIST;
                } else {
                    allSlots = this.main.multiScreenPanel.getAllSlots();
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                List<EmulatorSlotPanel> list = allSlots;
                if (this.selectedProxy == null || list.isEmpty()) {
                    i2 = cK968.K[5] - 1168746791;
                } else {
                    i2 = cK968.K[14] - 586648939;
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                int i6 = i2;
                int i7 = cK968.K[4] - 903688166;
                while (i7 < list.size()) {
                    String assignedProxyId = ProxyManager.getInstance().getAssignedProxyId(mS(cK968.K[7] ^ 249687312, ((cK968.K[12] ^ 401) + 864) ^ 1055414154, ((cK968.K[6] + 244) ^ 242) - 368074650) + list.get(i7).getSlotId());
                    if (this.selectedProxy == null || !this.selectedProxy.getId().equals(assignedProxyId)) {
                        i6 = ((cK968.K[6] + 388) ^ 247) - 368122287;
                        int i8 = cK968.K[1];
                        if (((i8 * (i8 + 1)) & 1) == 0) {
                            break;
                        } else {
                            throw null;
                        }
                    }
                    i7++;
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                checkBoxNode.setSelected(i6);
                int i10 = cK968.K[1];
                if (((i10 * (i10 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                String assignedProxyId2 = ProxyManager.getInstance().getAssignedProxyId(checkBoxNode.getId());
                if (this.selectedProxy == null || !this.selectedProxy.getId().equals(assignedProxyId2)) {
                    z = cK968.K[3] ^ 954838593;
                } else {
                    i = (-1518186690) + cK968.K[9];
                    int i11 = cK968.K[1];
                    if (((i11 * (i11 + 1)) & 1) != 0) {
                        z = i;
                        throw null;
                    }
                }
                z = i;
                checkBoxNode.setSelected(z);
            }
        }
        int i12 = cK968.K[13] - 570463775;
        while (i12 < defaultMutableTreeNode.getChildCount()) {
            updateTreeSelection((DefaultMutableTreeNode) defaultMutableTreeNode.getChildAt(i12));
            i12++;
            int i13 = cK968.K[1];
            if (((i13 * (i13 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public static /* synthetic */ void access$600(ProxyDialog lIIllllIlIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            lIIllllIlIIlIII.checkConnection();
        }
    }

    public void handleAssignmentChange(CheckBoxNode lIIlllllIlllIII) {
        EmulatorSlotPanel slotPanel;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.selectedProxy == null || lIIlllllIlllIII == null || mS(((cK968.K[11] + 249) ^ 885) - 790947186, cK968.K[4] ^ 903688174, ((cK968.K[4] + 520) ^ 94) - 903639823).equals(lIIlllllIlllIII.getId())) {
            return;
        }
        if (lIIlllllIlllIII.isSelected()) {
            ProxyManager.getInstance().assignProxy(lIIlllllIlllIII.getId(), this.selectedProxy.getId());
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            String lIIlllllIllllII = ProxyManager.getInstance().getAssignedProxyId(lIIlllllIlllIII.getId());
            if (this.selectedProxy.getId().equals(lIIlllllIllllII)) {
                ProxyManager.getInstance().assignProxy(lIIlllllIlllIII.getId(), null);
            }
        }
        Config.saveProxies();
        if (lIIlllllIlllIII.getId() == null || !lIIlllllIlllIII.getId().startsWith(mS(cK968.K[14] - 586648831, cK968.K[5] - 1168746786, cK968.K[4] - 903640902))) {
            return;
        }
        try {
            int lIIlllllIlllIlI = Integer.parseInt(lIIlllllIlllIII.getId().substring(cK968.K[7] ^ 249687416));
            ProxyManager.getInstance().triggerSlotReconnect(lIIlllllIlllIlI);
            if (this.main != null && this.main.multiScreenPanel != null && (slotPanel = this.main.multiScreenPanel.getSlotPanel(lIIlllllIlllIlI)) != null) {
                slotPanel.updateProxyStatus();
            }
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Exception e) {
        }
    }

    public static /* synthetic */ JTree access$800(ProxyDialog lIIllllIlIIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIllllIlIIIIlI.midletTree;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19, types: [boolean, int] */
    public void clearTreeSelection(DefaultMutableTreeNode lIIllllllIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIllllllIllllI.getUserObject() instanceof CheckBoxNode) {
            ((CheckBoxNode) lIIllllllIllllI.getUserObject()).setSelected(((cK968.K[11] + 249) ^ 885) - 790947335);
        }
        int lIIlllllllIIIII = cK968.K[4] ^ 903688166;
        while (lIIlllllllIIIII < lIIllllllIllllI.getChildCount()) {
            clearTreeSelection((DefaultMutableTreeNode) lIIllllllIllllI.getChildAt(lIIlllllllIIIII));
            lIIlllllllIIIII++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public static /* synthetic */ void access$900(ProxyDialog lIIllllIIllllIl, DefaultMutableTreeNode lIIllllIIllllII, boolean lIIllllIIlllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            lIIllllIIllllIl.recursiveSetSelected(lIIllllIIllllII, lIIllllIIlllIII);
        }
    }

    public void checkConnection() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.selectedProxy == null) {
            JOptionPane.showMessageDialog(this, mS(((cK968.K[11] + 249) ^ 885) - 790946943, cK968.K[4] ^ 903688185, ((cK968.K[4] + 520) ^ 94) - 903651131));
        } else {
            new Thread(new Runnable() { // from class: org.microemu.app.ui.swing.ProxyDialog.10
                private static short[] fD = new short[21];

                @Override // java.lang.Runnable
                public void run() {
                    Proxy lIllIIlllIIIlll;
                    int i2 = cK968.K[0];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        try {
                            throw null;
                        } catch (Throwable unused2) {
                            throw null;
                        }
                    }
                    try {
                        final ProxyInfo proxyInfoAccess$200 = ProxyDialog.access$200(ProxyDialog.this);
                        if (proxyInfoAccess$200.getType() == ProxyInfo.Type.SOCKS5) {
                            lIllIIlllIIIlll = new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(proxyInfoAccess$200.getHost(), proxyInfoAccess$200.getPort()));
                            int i3 = cK968.K[1];
                            if (((i3 * (i3 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            lIllIIlllIIIlll = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(proxyInfoAccess$200.getHost(), proxyInfoAccess$200.getPort()));
                        }
                        if (proxyInfoAccess$200.getUsername() != null && !proxyInfoAccess$200.getUsername().isEmpty()) {
                            Authenticator.setDefault(new Authenticator() { // from class: org.microemu.app.ui.swing.ProxyDialog.10.1
                                @Override // java.net.Authenticator
                                public PasswordAuthentication getPasswordAuthentication() {
                                    int i4 = cK968.K[0];
                                    if (((i4 * (i4 + 1)) & 1) == 0) {
                                        return new PasswordAuthentication(proxyInfoAccess$200.getUsername(), proxyInfoAccess$200.getPassword().toCharArray());
                                    }
                                    try {
                                        throw null;
                                    } catch (Throwable unused3) {
                                        throw null;
                                    }
                                }
                            });
                        }
                        URL lIllIIlllIIIllI = new URL(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688179, ((cK968.K[4] + 520) ^ 94) - 903645345));
                        HttpURLConnection httpURLConnection = (HttpURLConnection) lIllIIlllIIIllI.openConnection(lIllIIlllIIIlll);
                        httpURLConnection.setConnectTimeout(cK968.K[14] - 586643940);
                        httpURLConnection.connect();
                        final int responseCode = httpURLConnection.getResponseCode();
                        SwingUtilities.invokeLater(new Runnable() { // from class: org.microemu.app.ui.swing.ProxyDialog.10.2
                            private static short[] fD = new short[38];

                            @Override // java.lang.Runnable
                            public void run() {
                                int i4 = cK968.K[0];
                                if (((i4 * (i4 + 1)) & 1) != 0) {
                                    try {
                                        throw null;
                                    } catch (Throwable unused3) {
                                        throw null;
                                    }
                                } else {
                                    JOptionPane.showMessageDialog(ProxyDialog.this, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688128, ((cK968.K[4] + 520) ^ 94) - 903645022) + responseCode);
                                }
                            }

                            static {
                                mS_i0(fD);
                            }

                            private static void mS_i0(short[] sArr) {
                                sArr[0] = 24112;
                                sArr[1] = -21417;
                                sArr[2] = -18952;
                                sArr[3] = 75;
                                sArr[4] = 27742;
                                sArr[5] = 18526;
                                sArr[6] = 26163;
                                sArr[7] = -1396;
                                sArr[8] = -16774;
                                sArr[9] = 8427;
                                sArr[10] = 17361;
                                sArr[11] = 27300;
                                sArr[12] = 28708;
                                sArr[13] = -13779;
                                sArr[14] = 22870;
                                sArr[15] = -24714;
                                sArr[16] = 24065;
                                sArr[17] = -13177;
                                sArr[18] = 30216;
                                sArr[19] = 22588;
                                sArr[20] = -23475;
                                sArr[21] = -10129;
                                sArr[22] = 17958;
                                sArr[23] = -23972;
                                sArr[24] = 28233;
                                sArr[25] = 18684;
                                sArr[26] = 17308;
                                sArr[27] = 2675;
                                sArr[28] = 14327;
                                sArr[29] = -13794;
                                sArr[30] = -5803;
                                sArr[31] = 14179;
                                sArr[32] = 24082;
                                sArr[33] = -21384;
                                sArr[34] = -6637;
                                sArr[35] = 22572;
                                sArr[36] = -27585;
                                sArr[37] = 20607;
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
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (Exception lIllIIlllIIIIII) {
                        SwingUtilities.invokeLater(new Runnable() { // from class: org.microemu.app.ui.swing.ProxyDialog.10.3
                            private static short[] fD = new short[19];

                            static {
                                mS_i0(fD);
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                int i5 = cK968.K[0];
                                if (((i5 * (i5 + 1)) & 1) != 0) {
                                    try {
                                        throw null;
                                    } catch (Throwable unused3) {
                                        throw null;
                                    }
                                } else {
                                    JOptionPane.showMessageDialog(ProxyDialog.this, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688181, ((cK968.K[4] + 520) ^ 94) - 903645127) + lIllIIlllIIIIII.getMessage());
                                }
                            }

                            private static void mS_i0(short[] sArr) {
                                sArr[0] = -31187;
                                sArr[1] = 25686;
                                sArr[2] = 3573;
                                sArr[3] = 18506;
                                sArr[4] = 13411;
                                sArr[5] = 95;
                                sArr[6] = 7734;
                                sArr[7] = -19815;
                                sArr[8] = -6537;
                                sArr[9] = 26858;
                                sArr[10] = -1075;
                                sArr[11] = 2720;
                                sArr[12] = 6184;
                                sArr[13] = 21033;
                                sArr[14] = -9854;
                                sArr[15] = 22402;
                                sArr[16] = 15933;
                                sArr[17] = 19537;
                                sArr[18] = -510;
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
                    }
                }

                static {
                    mS_i0(fD);
                }

                private static void mS_i0(short[] sArr) {
                    sArr[0] = -4565;
                    sArr[1] = -29603;
                    sArr[2] = -29222;
                    sArr[3] = -6047;
                    sArr[4] = -17306;
                    sArr[5] = 4166;
                    sArr[6] = -27073;
                    sArr[7] = 4738;
                    sArr[8] = 5744;
                    sArr[9] = -28447;
                    sArr[10] = 23507;
                    sArr[11] = -11622;
                    sArr[12] = -26578;
                    sArr[13] = -28121;
                    sArr[14] = 20876;
                    sArr[15] = -12408;
                    sArr[16] = 1588;
                    sArr[17] = -9136;
                    sArr[18] = -18963;
                    sArr[19] = -28590;
                    sArr[20] = -31653;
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
            }).start();
        }
    }

    public static /* synthetic */ void access$300(ProxyDialog lIIllllIlIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            lIIllllIlIlIIIl.addProxy();
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -31177;
        sArr[1] = -2980;
        sArr[2] = -21001;
        sArr[3] = -18352;
        sArr[4] = 7257;
        sArr[5] = -18351;
        sArr[6] = 1586;
        sArr[7] = -5489;
        sArr[8] = 11901;
        sArr[9] = -3864;
        sArr[10] = -21552;
        sArr[11] = -21913;
        sArr[12] = 10243;
        sArr[13] = -28140;
        sArr[14] = 2393;
        sArr[15] = -2185;
        sArr[16] = 1542;
        sArr[17] = -31604;
        sArr[18] = 32263;
        sArr[19] = -4032;
        sArr[20] = -13239;
        sArr[21] = 4195;
        sArr[22] = 9764;
        sArr[23] = -30113;
        sArr[24] = -31153;
        sArr[25] = 14584;
        sArr[26] = 9120;
        sArr[27] = 31350;
        sArr[28] = -22510;
        sArr[29] = 25089;
        sArr[30] = 4382;
        sArr[31] = 26383;
        sArr[32] = 28212;
        sArr[33] = -23414;
        sArr[34] = -27099;
        sArr[35] = 26702;
        sArr[36] = -29615;
        sArr[37] = 2192;
        sArr[38] = -25150;
        sArr[39] = 13045;
        sArr[40] = -12613;
        sArr[41] = 16430;
        sArr[42] = -29796;
        sArr[43] = 10982;
        sArr[44] = -14471;
        sArr[45] = 4496;
        sArr[46] = -22033;
        sArr[47] = -12291;
        sArr[48] = -16635;
        sArr[49] = 17594;
        sArr[50] = 27957;
        sArr[51] = 24894;
        sArr[52] = 3393;
        sArr[53] = 18721;
        sArr[54] = -720;
        sArr[55] = 27397;
        sArr[56] = 20171;
        sArr[57] = -22466;
        sArr[58] = 17324;
        sArr[59] = -13790;
        sArr[60] = 14242;
        sArr[61] = 4554;
        sArr[62] = -26239;
        sArr[63] = -22639;
        sArr[64] = 11942;
        sArr[65] = -25524;
        sArr[66] = 7657;
        sArr[67] = 6254;
        sArr[68] = 7280;
        sArr[69] = 22660;
        sArr[70] = -12861;
        sArr[71] = -21890;
        sArr[72] = 28228;
        sArr[73] = -10001;
        sArr[74] = 25639;
        sArr[75] = 10758;
        sArr[76] = -10346;
        sArr[77] = -24139;
        sArr[78] = -26264;
        sArr[79] = -30842;
        sArr[80] = -16759;
        sArr[81] = 11395;
        sArr[82] = -10750;
        sArr[83] = 30815;
        sArr[84] = -23456;
        sArr[85] = 24703;
        sArr[86] = 32180;
        sArr[87] = 8845;
        sArr[88] = 30289;
        sArr[89] = -18259;
        sArr[90] = -5169;
        sArr[91] = 29222;
        sArr[92] = -14422;
        sArr[93] = 31187;
        sArr[94] = -26232;
        sArr[95] = 20376;
        sArr[96] = -14675;
        sArr[97] = -981;
        sArr[98] = 21958;
        sArr[99] = 28767;
        sArr[100] = -7056;
        sArr[101] = 2226;
        sArr[102] = -27262;
        sArr[103] = 27236;
        sArr[104] = 3706;
        sArr[105] = 24811;
        sArr[106] = 27612;
        sArr[107] = -5471;
        sArr[108] = 8253;
        sArr[109] = 24950;
        sArr[110] = -1606;
        sArr[111] = 10198;
        sArr[112] = -24885;
        sArr[113] = 17668;
        sArr[114] = -15037;
        sArr[115] = 14427;
        sArr[116] = -31536;
        sArr[117] = 12458;
        sArr[118] = -16987;
        sArr[119] = 2707;
        sArr[120] = 26429;
        sArr[121] = -5978;
        sArr[122] = -5342;
        sArr[123] = 2813;
        sArr[124] = 10135;
        sArr[125] = -28281;
        sArr[126] = -22033;
        sArr[127] = 2031;
        sArr[128] = -2373;
        sArr[129] = 3138;
        sArr[130] = -27285;
        sArr[131] = 24790;
        sArr[132] = 19669;
        sArr[133] = 30883;
        sArr[134] = -2642;
        sArr[135] = -17693;
        sArr[136] = -8507;
        sArr[137] = 14452;
        sArr[138] = 13090;
        sArr[139] = 17132;
        sArr[140] = -8321;
        sArr[141] = -3690;
        sArr[142] = 29147;
        sArr[143] = -6165;
        sArr[144] = -20852;
        sArr[145] = -29437;
        sArr[146] = 9599;
        sArr[147] = 30888;
        sArr[148] = 9411;
        sArr[149] = 14526;
        sArr[150] = -15017;
        sArr[151] = 29369;
        sArr[152] = -24835;
        sArr[153] = 20656;
        sArr[154] = -5294;
        sArr[155] = 809;
        sArr[156] = -16465;
        sArr[157] = 6479;
        sArr[158] = 24995;
        sArr[159] = -875;
        sArr[160] = -29303;
        sArr[161] = -6321;
        sArr[162] = 16074;
        sArr[163] = 29635;
        sArr[164] = 20438;
        sArr[165] = -25778;
        sArr[166] = -15048;
        sArr[167] = 25342;
        sArr[168] = -12607;
        sArr[169] = -16340;
        sArr[170] = -7259;
        sArr[171] = 10880;
        sArr[172] = -28808;
        sArr[173] = -24199;
        sArr[174] = -28082;
        sArr[175] = -20506;
        sArr[176] = 28181;
        sArr[177] = -7007;
        sArr[178] = 30014;
        sArr[179] = 22791;
        sArr[180] = 5408;
        sArr[181] = 31031;
        sArr[182] = -2695;
        sArr[183] = 17096;
        sArr[184] = -6510;
        sArr[185] = -10182;
        sArr[186] = -3212;
        sArr[187] = -23878;
        sArr[188] = -30905;
        sArr[189] = 22888;
        sArr[190] = 29213;
        sArr[191] = -20527;
        sArr[192] = -293;
        sArr[193] = 29885;
        sArr[194] = -12999;
        sArr[195] = 24816;
        sArr[196] = 17661;
        sArr[197] = -16152;
        sArr[198] = 5419;
        sArr[199] = 4808;
        sArr[200] = 26250;
        sArr[201] = -18378;
        sArr[202] = -17570;
        sArr[203] = -17739;
        sArr[204] = -24779;
        sArr[205] = 22852;
        sArr[206] = 553;
        sArr[207] = 28708;
        sArr[208] = 11984;
        sArr[209] = 23738;
        sArr[210] = -23207;
        sArr[211] = 6382;
        sArr[212] = -11011;
        sArr[213] = 4401;
        sArr[214] = -19197;
        sArr[215] = -15662;
        sArr[216] = -2392;
        sArr[217] = 6232;
        sArr[218] = 27513;
        sArr[219] = -19760;
        sArr[220] = -16558;
        sArr[221] = 22778;
        sArr[222] = -1998;
        sArr[223] = 22090;
        sArr[224] = 22353;
        sArr[225] = -23160;
        sArr[226] = -23288;
        sArr[227] = 6541;
        sArr[228] = -27250;
        sArr[229] = -22246;
        sArr[230] = -2821;
        sArr[231] = -17580;
        sArr[232] = -26726;
        sArr[233] = 23045;
        sArr[234] = 13055;
        sArr[235] = 17348;
        sArr[236] = -29080;
        sArr[237] = -28437;
        sArr[238] = 18494;
        sArr[239] = -22980;
        sArr[240] = 30560;
        sArr[241] = -21130;
        sArr[242] = -23273;
        sArr[243] = -16081;
        sArr[244] = 7465;
        sArr[245] = 2373;
        sArr[246] = 17670;
        sArr[247] = -9460;
        sArr[248] = -24749;
        sArr[249] = 29180;
        sArr[250] = -19800;
        sArr[251] = -5251;
        sArr[252] = 26373;
        sArr[253] = -14114;
        sArr[254] = 22546;
        sArr[255] = 30254;
        sArr[256] = -28877;
        sArr[257] = -31331;
        sArr[258] = -6852;
        sArr[259] = 4433;
        sArr[260] = 21783;
        sArr[261] = 31022;
        sArr[262] = -8981;
        sArr[263] = -17633;
        sArr[264] = -14492;
        sArr[265] = 14871;
        sArr[266] = -15689;
        sArr[267] = -23715;
        sArr[268] = -24864;
        sArr[269] = -24345;
        sArr[270] = 30782;
        sArr[271] = 10030;
        sArr[272] = -8157;
        sArr[273] = -6814;
        sArr[274] = -25346;
        sArr[275] = -20185;
        sArr[276] = -23256;
        sArr[277] = -7832;
        sArr[278] = -13132;
        sArr[279] = -25746;
        sArr[280] = 1860;
        sArr[281] = 27061;
        sArr[282] = -27879;
        sArr[283] = -27795;
        sArr[284] = 1775;
        sArr[285] = 28951;
        sArr[286] = -14233;
        sArr[287] = -4489;
        sArr[288] = -22644;
        sArr[289] = -27344;
        sArr[290] = -15153;
        sArr[291] = -15960;
        sArr[292] = 9655;
        sArr[293] = 20919;
        sArr[294] = -23382;
        sArr[295] = 15231;
        sArr[296] = 14140;
        sArr[297] = 20904;
        sArr[298] = -31984;
        sArr[299] = 19239;
        sArr[300] = -20797;
        sArr[301] = -3949;
        sArr[302] = 28759;
        sArr[303] = -20877;
        sArr[304] = 26478;
        sArr[305] = -656;
        sArr[306] = 9455;
        sArr[307] = 14757;
        sArr[308] = 28079;
        sArr[309] = 355;
        sArr[310] = -4956;
        sArr[311] = -5283;
        sArr[312] = -28877;
        sArr[313] = 23004;
        sArr[314] = 2824;
        sArr[315] = -23715;
        sArr[316] = 18169;
        sArr[317] = 24711;
        sArr[318] = 30827;
        sArr[319] = -22937;
        sArr[320] = 10114;
        sArr[321] = 5460;
        sArr[322] = -19391;
        sArr[323] = 455;
        sArr[324] = 32202;
        sArr[325] = 27054;
        sArr[326] = 27815;
        sArr[327] = -29720;
        sArr[328] = -10176;
        sArr[329] = -18001;
        sArr[330] = 6715;
        sArr[331] = -31744;
        sArr[332] = -364;
        sArr[333] = -1907;
        sArr[334] = -12046;
        sArr[335] = -22800;
        sArr[336] = -20471;
        sArr[337] = -10724;
        sArr[338] = -25517;
        sArr[339] = -7754;
        sArr[340] = -21055;
        sArr[341] = 29117;
        sArr[342] = 29846;
        sArr[343] = 19447;
        sArr[344] = 12365;
        sArr[345] = 12736;
        sArr[346] = -26104;
        sArr[347] = 25549;
        sArr[348] = -10649;
        sArr[349] = -3970;
        sArr[350] = -30527;
        sArr[351] = -6435;
        sArr[352] = 8146;
        sArr[353] = 3660;
        sArr[354] = -21405;
        sArr[355] = 24998;
        sArr[356] = -2639;
        sArr[357] = 6605;
        sArr[358] = -2938;
        sArr[359] = -31801;
        sArr[360] = 29;
        sArr[361] = 16848;
        sArr[362] = 6680;
        sArr[363] = 17375;
        sArr[364] = -393;
        sArr[365] = -28564;
        sArr[366] = 6278;
        sArr[367] = -10601;
        sArr[368] = -84;
        sArr[369] = 13842;
        sArr[370] = -9043;
        sArr[371] = 4550;
        sArr[372] = 7641;
        sArr[373] = 20922;
        sArr[374] = 17499;
        sArr[375] = 9142;
        sArr[376] = -16388;
        sArr[377] = -28249;
        sArr[378] = -30113;
        sArr[379] = -19416;
        sArr[380] = -29006;
        sArr[381] = -1975;
        sArr[382] = -10080;
        sArr[383] = -354;
        sArr[384] = 16323;
        sArr[385] = 5533;
        sArr[386] = 29721;
        sArr[387] = 14864;
        sArr[388] = 15899;
        sArr[389] = 16887;
        sArr[390] = 7288;
        sArr[391] = -23503;
        sArr[392] = -16462;
        sArr[393] = -9954;
        sArr[394] = -19818;
        sArr[395] = 21469;
        sArr[396] = -6547;
        sArr[397] = 20588;
        sArr[398] = 6465;
        sArr[399] = 18235;
        sArr[400] = -26632;
        sArr[401] = 23954;
        sArr[402] = 13361;
        sArr[403] = 16918;
        sArr[404] = -8681;
        sArr[405] = 31273;
        sArr[406] = -27542;
        sArr[407] = -9181;
        sArr[408] = 16259;
        sArr[409] = -22226;
        sArr[410] = 25190;
        sArr[411] = 7085;
        sArr[412] = 13885;
        sArr[413] = -1958;
        sArr[414] = 14606;
        sArr[415] = 10030;
        sArr[416] = 16331;
        sArr[417] = -23105;
        sArr[418] = -9152;
        sArr[419] = -3581;
        sArr[420] = -6650;
        sArr[421] = -24026;
        sArr[422] = 27741;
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
