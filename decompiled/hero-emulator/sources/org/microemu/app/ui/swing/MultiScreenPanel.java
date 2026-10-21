package org.microemu.app.ui.swing;

import emu.cK968;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.KeyEventDispatcher;
import java.awt.KeyboardFocusManager;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.MenuSelectionManager;
import javax.swing.SwingUtilities;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.text.JTextComponent;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.ui.Message;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/MultiScreenPanel.class */
public class MultiScreenPanel extends JPanel implements KeyListener {
    public final /* synthetic */ Main mainFrame;
    public static final /* synthetic */ int TOTAL_SLOTS;
    public /* synthetic */ JTabbedPane tabbedPane;
    private static short[] fD = new short[360];
    public final /* synthetic */ List<EmulatorSlotPanel> slots = new ArrayList();
    public /* synthetic */ EmulatorSlotPanel activeSlot = null;
    public /* synthetic */ ViewMode currentViewMode = ViewMode.GRID;
    public /* synthetic */ boolean isUpdatingTabs = ((cK968.K[11] + 249) ^ 885) - 790947335;

    /* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/MultiScreenPanel$TabStateIcon.class */
    private static class TabStateIcon implements Icon {
        public final /* synthetic */ boolean bold;
        public final /* synthetic */ Color color;
        public final /* synthetic */ String text;
        private static short[] fD = new short[8];

        public void paintIcon(Component component, Graphics llllllllIllllIl, int llllllllIllllII, int llllllllIlllIll) {
            int i;
            int i2 = cK968.K[0];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                try {
                    throw null;
                } catch (Throwable unused) {
                    throw null;
                }
            }
            Graphics2D llllllllIlllIlI = llllllllIllllIl.create();
            llllllllIlllIlI.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            String strMS = mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688174, ((cK968.K[4] + 520) ^ 94) - 903645592);
            if (this.bold) {
                i = cK968.K[14] - 586648939;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i = cK968.K[5] - 1168746791;
            }
            llllllllIlllIlI.setFont(new Font(strMS, i, cK968.K[4] - 903688154));
            llllllllIlllIlI.setColor(this.color);
            FontMetrics llllllllIlllIIl = llllllllIlllIlI.getFontMetrics();
            int llllllllIlllIII = llllllllIlllIll + ((getIconHeight() - llllllllIlllIIl.getHeight()) / (cK968.K[7] ^ 249687423)) + llllllllIlllIIl.getAscent();
            llllllllIlllIlI.drawString(this.text, llllllllIllllII, llllllllIlllIII);
            llllllllIlllIlI.dispose();
        }

        public int getIconHeight() {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) == 0) {
                return ((cK968.K[11] + 249) ^ 885) - 790947319;
            }
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }

        public int getIconWidth() {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) == 0) {
                return ((cK968.K[11] + 249) ^ 885) - 790947317;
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

        public TabStateIcon(String lllllllllIlIllI, Color lllllllllIlIIll, boolean lllllllllIlIIlI) {
            this.text = lllllllllIlIllI;
            this.color = lllllllllIlIIll;
            this.bold = lllllllllIlIIlI;
        }

        private static void mS_i0(short[] sArr) {
            sArr[0] = -29150;
            sArr[1] = -13211;
            sArr[2] = -12830;
            sArr[3] = -10151;
            sArr[4] = -17300;
            sArr[5] = -24498;
            sArr[6] = -25016;
            sArr[7] = 10889;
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

    /* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/MultiScreenPanel$ViewMode.class */
    public enum ViewMode {
        GRID,
        TABBED;

        private static short[] fD = new short[10];

        public static ViewMode valueOf(String lIIlllIlIIlllI) {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) == 0) {
                return (ViewMode) Enum.valueOf(ViewMode.class, lIIlllIlIIlllI);
            }
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static ViewMode[] valuesCustom() {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) == 0) {
                return (ViewMode[]) values().clone();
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

        private static void mS_i0(short[] sArr) {
            sArr[0] = -29148;
            sArr[1] = -27540;
            sArr[2] = 24029;
            sArr[3] = 24672;
            sArr[4] = -23503;
            sArr[5] = 6163;
            sArr[6] = -27124;
            sArr[7] = -7603;
            sArr[8] = -20827;
            sArr[9] = 12566;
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

    /* JADX WARN: Multi-variable type inference failed */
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
    public void initUI() {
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
        setBackground(new Color(((cK968.K[11] + 249) ^ 885) - 790947317, cK968.K[4] ^ 903688178, ((cK968.K[4] + 520) ^ 94) - 903688598));
        setBorder(BorderFactory.createEmptyBorder(cK968.K[14] - 586648936, cK968.K[5] - 1168746787, cK968.K[4] - 903688162, cK968.K[7] ^ 249687417));
        setFocusable(((cK968.K[12] ^ 401) + 864) ^ 1055414158);
        KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(new KeyEventDispatcher() { // from class: org.microemu.app.ui.swing.MultiScreenPanel.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v13, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r0v53, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r0v70, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r0v81, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r0v86, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r2v18, types: [boolean, int] */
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
            public boolean dispatchKeyEvent(KeyEvent lIIIIIIIIIIlllI) {
                int i3 = cK968.K[0];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                }
                Main activeWindow = KeyboardFocusManager.getCurrentKeyboardFocusManager().getActiveWindow();
                if (MultiScreenPanel.access$000(MultiScreenPanel.this) == null || activeWindow != MultiScreenPanel.access$000(MultiScreenPanel.this)) {
                    return ((cK968.K[11] + 249) ^ 885) - 790947335;
                }
                if (lIIIIIIIIIIlllI.getID() == (cK968.K[4] ^ 903687799) && (lIIIIIIIIIIlllI.getKeyCode() == ((cK968.K[4] + 520) ^ 94) - 903688532 || lIIIIIIIIIIlllI.getKeyChar() == cK968.K[14] - 586648848)) {
                    Main.toggleGlobalSleep();
                    return cK968.K[5] - 1168746790;
                }
                if (MultiScreenPanel.access$000(MultiScreenPanel.this).isSleeping()) {
                    return cK968.K[4] - 903688166;
                }
                if (MenuSelectionManager.defaultManager().getSelectedPath().length > 0) {
                    return cK968.K[7] ^ 249687421;
                }
                Component lIIIIIIIIIIllII = KeyboardFocusManager.getCurrentKeyboardFocusManager().getFocusOwner();
                if (lIIIIIIIIIIllII instanceof JTextComponent) {
                    return ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
                }
                if (lIIIIIIIIIIlllI.isAltDown()) {
                    return ((cK968.K[6] + 244) ^ 242) - 368121914;
                }
                if (lIIIIIIIIIIlllI.isControlDown() && (lIIIIIIIIIIlllI.getKeyCode() == ((cK968.K[6] + 388) ^ 247) - 368122206 || lIIIIIIIIIIlllI.getKeyCode() == (-1518186604) + cK968.K[9])) {
                    return cK968.K[3] ^ 954838593;
                }
                int lIIIIIIIIIIlIll = lIIIIIIIIIIlllI.getID();
                if (lIIIIIIIIIIlIll == cK968.K[13] - 570463374) {
                    MultiScreenPanel.this.dispatchGlobalKeyEvent(lIIIIIIIIIIlllI, ((cK968.K[2] + 714) ^ 165) - 1318589270);
                    return cK968.K[12] ^ 1055413695;
                }
                if (lIIIIIIIIIIlIll == cK968.K[9] - 1518186289) {
                    MultiScreenPanel.this.dispatchGlobalKeyEvent(lIIIIIIIIIIlllI, ((cK968.K[9] ^ 808) + 936) ^ 1518188435);
                    return ((cK968.K[0] + 194) ^ 441) - 1240755556;
                }
                if (lIIIIIIIIIIlIll != (-570463375) + cK968.K[13]) {
                    return ((cK968.K[15] ^ 262) + 4) ^ 503729719;
                }
                MultiScreenPanel.this.dispatchGlobalKeyTyped(lIIIIIIIIIIlllI);
                return cK968.K[6] ^ 368121813;
            }
        });
        if (mS(((cK968.K[6] + 244) ^ 242) - 368121914, ((cK968.K[6] + 388) ^ 247) - 368122283, (-1518143479) + cK968.K[9]).equalsIgnoreCase(Config.getTabViewMode())) {
            this.currentViewMode = ViewMode.GRID;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            this.currentViewMode = ViewMode.TABBED;
        }
        int tabCount = Config.getTabCount();
        if (tabCount < (cK968.K[3] ^ 954838592)) {
            tabCount = cK968.K[13] - 570463774;
        }
        int i4 = ((cK968.K[2] + 714) ^ 165) - 1318589270;
        while (i4 <= tabCount) {
            this.slots.add(new EmulatorSlotPanel(i4, this));
            i4++;
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (!this.slots.isEmpty()) {
            this.activeSlot = this.slots.get(cK968.K[12] ^ 1055413694);
        }
        refreshLayout();
        if (this.activeSlot != null) {
            setActiveSlot(this.activeSlot);
        }
        if (this.mainFrame != null) {
            Main main = this.mainFrame;
            if (this.currentViewMode == ViewMode.TABBED) {
                i = cK968.K[9] - 1518186690;
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    z = i;
                    throw null;
                }
            } else {
                z = ((cK968.K[9] ^ 808) + 936) ^ 1518188435;
            }
            z = i;
            main.syncViewModeMenu(z);
        }
    }

    public List<EmulatorSlotPanel> getAllSlots() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new ArrayList(this.slots);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void dispatchGlobalKeyTyped(KeyEvent lllIIlIlIllIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.activeSlot == null || !this.activeSlot.isSyncKeyEnabled()) {
            if (this.activeSlot == null || this.activeSlot.getCurrentState() != EmulatorSlotPanel.State.RUNNING) {
                return;
            }
            this.activeSlot.handleKeyTyped(lllIIlIlIllIIIl);
            return;
        }
        for (EmulatorSlotPanel lllIIlIlIllIIll : this.slots) {
            if (lllIIlIlIllIIll.isSyncKeyEnabled() && lllIIlIlIllIIll.getCurrentState() == EmulatorSlotPanel.State.RUNNING) {
                lllIIlIlIllIIll.handleKeyTyped(lllIIlIlIllIIIl);
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public String getTabTitle(EmulatorSlotPanel lllIIlllIIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String lllIIlllIIllIIl = mS(((cK968.K[11] + 249) ^ 885) - 790947331, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903645520) + lllIIlllIIllIlI.getSlotId();
        String lllIIlllIIllIII = lllIIlllIIllIlI.getGameTitle();
        if (lllIIlllIIllIII != null && !lllIIlllIIllIII.trim().isEmpty() && !lllIIlllIIllIII.trim().equalsIgnoreCase(mS(cK968.K[14] - 586648932, cK968.K[5] - 1168746786, cK968.K[4] - 903644895))) {
            lllIIlllIIllIIl = lllIIlllIIllIIl + mS(cK968.K[7] ^ 249687408, ((cK968.K[12] ^ 401) + 864) ^ 1055414157, ((cK968.K[6] + 244) ^ 242) - 368078259) + lllIIlllIIllIII + mS(((cK968.K[6] + 388) ^ 247) - 368122272, (-1518186690) + cK968.K[9], cK968.K[3] ^ 954795263);
        }
        return lllIIlllIIllIIl;
    }

    public ViewMode getViewMode() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.currentViewMode;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
        TOTAL_SLOTS = 10;
    }

    public Main getMain() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.mainFrame;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public EmulatorSlotPanel getActiveSlot() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.activeSlot;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ List access$300(MultiScreenPanel lllIIlIlIIlllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIIlIlIIlllII.slots;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void rebuildGrid() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.tabbedPane != null) {
            this.tabbedPane.removeAll();
        }
        removeAll();
        int[] gridDimensions = getGridDimensions(this.slots.size());
        setLayout(new GridLayout(gridDimensions[((cK968.K[11] + 249) ^ 885) - 790947335], gridDimensions[cK968.K[4] ^ 903688167], ((cK968.K[4] + 520) ^ 94) - 903688620, cK968.K[14] - 586648936));
        for (EmulatorSlotPanel lllIIlllIlIlllI : this.slots) {
            add(lllIIlllIlIlllI);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        revalidate();
        repaint();
    }

    public void refreshLayout() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.currentViewMode == ViewMode.TABBED) {
            rebuildTabbed();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            rebuildGrid();
        }
        Iterator<EmulatorSlotPanel> it = this.slots.iterator();
        while (it.hasNext()) {
            it.next().notifyDisplaySizeChanged();
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public void updateTabTitle(EmulatorSlotPanel lllIIlllIIIllll) {
        int iIndexOf;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (this.currentViewMode != ViewMode.TABBED || this.tabbedPane == null || (iIndexOf = this.slots.indexOf(lllIIlllIIIllll)) < 0 || iIndexOf >= this.tabbedPane.getTabCount()) {
                return;
            }
            this.tabbedPane.setTitleAt(iIndexOf, getTabTitle(lllIIlllIIIllll));
        }
    }

    /* JADX WARN: Type inference failed for: r5v110, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v59, types: [boolean, int] */
    public void showTabListMenu(Component lllIIllIllIllII, int lllIIllIllIlIll, int lllIIllIllIlIlI) {
        int width;
        int i;
        String lllIIllIlllIIll;
        TabStateIcon tabStateIcon;
        int i2;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.slots == null || this.slots.isEmpty() || lllIIllIllIllII == null || !lllIIllIllIllII.isShowing()) {
            return;
        }
        final JPopupMenu lllIIllIllIlIIl = new JPopupMenu();
        lllIIllIllIlIIl.setBackground(Color.WHITE);
        lllIIllIllIlIIl.setBorder(BorderFactory.createLineBorder(new Color(((cK968.K[11] + 249) ^ 885) - 790947155, cK968.K[4] ^ 903688031, ((cK968.K[4] + 520) ^ 94) - 903688424), cK968.K[14] - 586648939));
        JLabel jLabel = new JLabel(mS(cK968.K[5] - 1168746775, cK968.K[4] - 903688149, cK968.K[7] ^ 249644654) + this.slots.size() + mS(((cK968.K[12] ^ 401) + 864) ^ 1055414190, ((cK968.K[6] + 244) ^ 242) - 368121911, ((cK968.K[6] + 388) ^ 247) - 368078129));
        jLabel.setFont(new Font(mS((-1518186655) + cK968.K[9], cK968.K[3] ^ 954838601, cK968.K[13] - 570419411), ((cK968.K[2] + 714) ^ 165) - 1318589270, cK968.K[12] ^ 1055413682));
        jLabel.setForeground(new Color(cK968.K[9] - 1518186631, ((cK968.K[9] ^ 808) + 936) ^ 1518188463, ((cK968.K[0] + 194) ^ 441) - 1240755497));
        lllIIllIllIlIIl.add(jLabel);
        lllIIllIllIlIIl.addSeparator();
        JPanel lllIIllIllIIlll = new JPanel();
        lllIIllIllIIlll.setLayout(new BoxLayout(lllIIllIllIIlll, (-570463774) + cK968.K[13]));
        lllIIllIllIIlll.setBackground(Color.WHITE);
        int lllIIllIlllIIII = cK968.K[6] ^ 368121812;
        while (lllIIllIlllIIII < this.slots.size()) {
            final EmulatorSlotPanel lllIIllIlllIlIl = this.slots.get(lllIIllIlllIIII);
            if (lllIIllIlllIlIl == this.activeSlot) {
                i = ((cK968.K[15] ^ 262) + 4) ^ 503729718;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i = ((cK968.K[7] ^ 553) + 602) ^ 249688494;
            }
            int i5 = i;
            String str = mS(((cK968.K[15] ^ 799) + 720) ^ 503729918, ((cK968.K[10] ^ 391) + 502) ^ 221372089, ((cK968.K[5] ^ 574) + 734) ^ 1168704919) + lllIIllIlllIlIl.getSlotId();
            String lllIIllIlllIIlI = lllIIllIlllIlIl.getGameTitle();
            if (lllIIllIlllIIlI == null || lllIIllIlllIIlI.trim().isEmpty() || lllIIllIlllIIlI.trim().equalsIgnoreCase(mS(cK968.K[7] ^ 249687413, ((cK968.K[7] + 201) ^ 595) - 249687056, cK968.K[13] - 570420504))) {
                lllIIllIlllIIll = str + mS(((cK968.K[2] + 230) ^ 977) - 1318588849, ((cK968.K[7] + 871) ^ 141) - 249688160, ((cK968.K[10] ^ 984) + 912) ^ 221335033);
            } else {
                lllIIllIlllIIll = str + mS(((cK968.K[2] + 110) ^ 745) - 1318589267, ((cK968.K[7] ^ 748) + 697) ^ 249688648, cK968.K[3] ^ 954794051) + lllIIllIlllIIlI;
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            JMenuItem jMenuItem = new JMenuItem(lllIIllIlllIIll);
            if (i5 != 0) {
                tabStateIcon = new TabStateIcon(mS((-1168746736) + cK968.K[5], cK968.K[9] - 1518186688, ((cK968.K[5] ^ 598) + 452) ^ 1168706969), new Color(cK968.K[12] ^ 1055413694, cK968.K[9] ^ 1518186661, ((cK968.K[5] ^ 247) + 229) ^ 1168747129), ((cK968.K[14] + 653) ^ 333) - 586649267);
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                tabStateIcon = new TabStateIcon(mS(((cK968.K[12] + 434) ^ 403) - 1055413929, cK968.K[7] - 249687417, cK968.K[4] - 903647160), new Color(((cK968.K[8] + 526) ^ 443) - 406611661, ((cK968.K[2] + 374) ^ 28) - 1318588943, ((cK968.K[0] + 905) ^ 804) - 1240755210), ((cK968.K[7] + 448) ^ 742) - 249687515);
            }
            jMenuItem.setIcon(tabStateIcon);
            String strMS = mS(cK968.K[6] ^ 368121840, cK968.K[15] ^ 503729981, ((cK968.K[6] ^ 601) + 152) ^ 368163689);
            if (i5 != 0) {
                i2 = (-1055413693) + cK968.K[12];
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i2 = (-586648940) + cK968.K[14];
            }
            jMenuItem.setFont(new Font(strMS, i2, cK968.K[9] ^ 1518186703));
            jMenuItem.setBackground(Color.WHITE);
            if (i5 != 0) {
                jMenuItem.setForeground(new Color(cK968.K[15] ^ 503729973, ((cK968.K[1] ^ 30) + 292) ^ 740172831, ((cK968.K[4] ^ 742) + 309) ^ 903687929));
                int i9 = cK968.K[1];
                if (((i9 * (i9 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                jMenuItem.setForeground(new Color((-1168746771) + cK968.K[5], (-368121792) + cK968.K[6], cK968.K[5] - 1168746771));
            }
            jMenuItem.setBorder(BorderFactory.createEmptyBorder(((cK968.K[5] ^ 211) + 1000) ^ 1168747993, cK968.K[1] ^ 740172623, cK968.K[11] ^ 790946940, (-1318588700) + cK968.K[2]));
            jMenuItem.setCursor(new Cursor(((cK968.K[12] + 867) ^ 979) - 1055415014));
            jMenuItem.addActionListener(new ActionListener() { // from class: org.microemu.app.ui.swing.MultiScreenPanel.3
                /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
                public void actionPerformed(ActionEvent actionEvent) {
                    int i10 = cK968.K[0];
                    if (((i10 * (i10 + 1)) & 1) != 0) {
                        try {
                            throw null;
                        } catch (Throwable unused2) {
                            throw null;
                        }
                    } else {
                        lllIIllIllIlIIl.setVisible((boolean) (((cK968.K[11] + 249) ^ 885) - 790947335));
                        MultiScreenPanel.this.setActiveSlot(lllIIllIlllIlIl);
                    }
                }
            });
            lllIIllIllIIlll.add(jMenuItem);
            lllIIllIlllIIII++;
            int i10 = cK968.K[1];
            if (((i10 * (i10 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (this.slots.size() > (((cK968.K[1] ^ 190) + 944) ^ 740173738)) {
            JScrollPane lllIIllIllIllll = new JScrollPane(lllIIllIllIIlll);
            lllIIllIllIllll.setBorder(BorderFactory.createEmptyBorder());
            lllIIllIllIllll.getViewport().setBackground(Color.WHITE);
            lllIIllIllIllll.setPreferredSize(new Dimension(((cK968.K[8] ^ 210) + 669) ^ 406611513, ((cK968.K[15] + 270) ^ 378) - 503730109));
            lllIIllIllIllll.getVerticalScrollBar().setUnitIncrement((-1168746775) + cK968.K[5]);
            lllIIllIllIlIIl.add(lllIIllIllIllll);
            int i11 = cK968.K[1];
            if (((i11 * (i11 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            Component[] components = lllIIllIllIIlll.getComponents();
            int lllIIllIlIlllII = components.length;
            int i12 = cK968.K[0] ^ 1240755226;
            while (i12 < lllIIllIlIlllII) {
                Component lllIIllIllIlllI = components[i12];
                lllIIllIllIlIIl.add(lllIIllIllIlllI);
                i12++;
                int i13 = cK968.K[1];
                if (((i13 * (i13 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        Dimension lllIIllIllIIllI = lllIIllIllIlIIl.getPreferredSize();
        if (lllIIllIllIllII != null) {
            width = lllIIllIllIllII.getWidth();
            int i14 = cK968.K[1];
            if (((i14 * (i14 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            width = ((cK968.K[12] + 489) ^ 949) - 1055413266;
        }
        int lllIIllIlIlllII2 = Math.min(lllIIllIllIlIll, width - lllIIllIllIIllI.width);
        lllIIllIllIlIIl.show(lllIIllIllIllII, lllIIllIlIlllII2, lllIIllIllIlIlI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    public void loadGameUrlToActive(final String lllIIlIlllIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (lllIIlIlllIlIII == null || lllIIlIlllIlIII.trim().isEmpty()) {
                return;
            }
            Thread thread = new Thread(new Runnable() { // from class: org.microemu.app.ui.swing.MultiScreenPanel.5
                private static short[] fD = new short[51];

                @Override // java.lang.Runnable
                public void run() {
                    int i2 = cK968.K[0];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        try {
                            throw null;
                        } catch (Throwable unused2) {
                            throw null;
                        }
                    }
                    try {
                        File llllIlllIIlII = null;
                        String llllIlllIIIll = lllIIlIlllIlIII.trim();
                        if (!llllIlllIIIll.startsWith(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688160, ((cK968.K[4] + 520) ^ 94) - 903645374))) {
                            if (!new File(llllIlllIIIll).exists()) {
                                if (llllIlllIIIll.startsWith(mS(cK968.K[5] - 1168746785, cK968.K[4] - 903688159, cK968.K[7] ^ 249644190)) || llllIlllIIIll.startsWith(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414146, ((cK968.K[6] + 244) ^ 242) - 368121906, ((cK968.K[6] + 388) ^ 247) - 368078518))) {
                                    URL url = new URL(llllIlllIIIll);
                                    llllIlllIIlII = File.createTempFile(mS((-1518186670) + cK968.K[9], cK968.K[3] ^ 954838598, cK968.K[13] - 570419985), mS(((cK968.K[2] + 714) ^ 165) - 1318589243, cK968.K[12] ^ 1055413690, cK968.K[9] - 1518142443));
                                    llllIlllIIlII.deleteOnExit();
                                    InputStream llllIlllIlIIl = url.openStream();
                                    FileOutputStream llllIlllIlIII = new FileOutputStream(llllIlllIIlII);
                                    byte[] llllIlllIIlll = new byte[((cK968.K[9] ^ 808) + 936) ^ 1518180243];
                                    while (true) {
                                        int i3 = llllIlllIlIIl.read(llllIlllIIlll);
                                        if (i3 == ((cK968.K[0] + 194) ^ 441) - 1240755558) {
                                            llllIlllIlIIl.close();
                                            llllIlllIlIII.close();
                                            break;
                                        } else {
                                            llllIlllIlIII.write(llllIlllIIlll, (-570463775) + cK968.K[13], i3);
                                            int i4 = cK968.K[1];
                                            if (((i4 * (i4 + 1)) & 1) != 0) {
                                                throw null;
                                            }
                                        }
                                    }
                                }
                            } else {
                                llllIlllIIlII = new File(llllIlllIIIll);
                                int i5 = cK968.K[1];
                                if (((i5 * (i5 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                        } else {
                            try {
                                llllIlllIIlII = new File(new URI(llllIlllIIIll));
                                int i6 = cK968.K[1];
                                if (((i6 * (i6 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } catch (Exception e) {
                                llllIlllIIlII = new File(llllIlllIIIll.substring(cK968.K[14] - 586648934));
                                int i7 = cK968.K[1];
                                if (((i7 * (i7 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                        }
                        if (llllIlllIIlII != null && llllIlllIIlII.exists()) {
                            final File llllIlllIIlIl = llllIlllIIlII;
                            SwingUtilities.invokeLater(new Runnable() { // from class: org.microemu.app.ui.swing.MultiScreenPanel.5.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    int i8 = cK968.K[0];
                                    if (((i8 * (i8 + 1)) & 1) != 0) {
                                        try {
                                            throw null;
                                        } catch (Throwable unused3) {
                                            throw null;
                                        }
                                    } else {
                                        MultiScreenPanel.this.loadGameToActive(llllIlllIIlIl);
                                    }
                                }
                            });
                        }
                        int i8 = cK968.K[1];
                        if (((i8 * (i8 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (Throwable llllIlllIIIlI) {
                        Message.error(mS(cK968.K[6] ^ 368121844, ((cK968.K[15] ^ 262) + 4) ^ 503729700, ((cK968.K[7] ^ 553) + 602) ^ 249650983) + lllIIlIlllIlIII, llllIlllIIIlI);
                    }
                }

                static {
                    mS_i0(fD);
                }

                private static void mS_i0(short[] sArr) {
                    sArr[0] = 30244;
                    sArr[1] = -25506;
                    sArr[2] = -23075;
                    sArr[3] = 22626;
                    sArr[4] = -27543;
                    sArr[5] = 10309;
                    sArr[6] = -526;
                    sArr[7] = 23109;
                    sArr[8] = 16011;
                    sArr[9] = -26370;
                    sArr[10] = 11245;
                    sArr[11] = 17074;
                    sArr[12] = 26694;
                    sArr[13] = 29156;
                    sArr[14] = 317;
                    sArr[15] = -18627;
                    sArr[16] = -6560;
                    sArr[17] = 27766;
                    sArr[18] = 13845;
                    sArr[19] = -6020;
                    sArr[20] = -9093;
                    sArr[21] = 8210;
                    sArr[22] = -6671;
                    sArr[23] = 6730;
                    sArr[24] = -22880;
                    sArr[25] = 26893;
                    sArr[26] = 11253;
                    sArr[27] = -7478;
                    sArr[28] = 18378;
                    sArr[29] = 4577;
                    sArr[30] = -9958;
                    sArr[31] = -26822;
                    sArr[32] = -18922;
                    sArr[33] = -29575;
                    sArr[34] = -4586;
                    sArr[35] = 16429;
                    sArr[36] = -29640;
                    sArr[37] = 6258;
                    sArr[38] = -8683;
                    sArr[39] = -32146;
                    sArr[40] = -27044;
                    sArr[41] = 14597;
                    sArr[42] = -19538;
                    sArr[43] = 19077;
                    sArr[44] = 10245;
                    sArr[45] = 6514;
                    sArr[46] = 4662;
                    sArr[47] = -4012;
                    sArr[48] = 32481;
                    sArr[49] = 19628;
                    sArr[50] = -729;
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
            }, mS(((cK968.K[11] + 249) ^ 885) - 790947273, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903647299));
            thread.setDaemon(cK968.K[14] - 586648939);
            thread.start();
        }
    }

    public void keyPressed(KeyEvent keyEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    public void rebuildTabbed() {
        int lllIIlllIlIIIll;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        removeAll();
        setLayout(new BorderLayout());
        if (this.tabbedPane == null) {
            this.tabbedPane = new JTabbedPane(((cK968.K[11] + 249) ^ 885) - 790947334, cK968.K[4] ^ 903688167);
            this.tabbedPane.setFocusable((boolean) (((cK968.K[4] + 520) ^ 94) - 903688624));
            this.tabbedPane.setFont(new Font(mS(cK968.K[14] - 586648865, cK968.K[5] - 1168746785, cK968.K[4] - 903646237), cK968.K[7] ^ 249687420, ((cK968.K[12] ^ 401) + 864) ^ 1055414147));
            this.tabbedPane.addChangeListener(new ChangeListener() { // from class: org.microemu.app.ui.swing.MultiScreenPanel.2
                public void stateChanged(ChangeEvent changeEvent) {
                    int lIlllIIIIllIll;
                    int i2 = cK968.K[0];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        try {
                            throw null;
                        } catch (Throwable unused2) {
                            throw null;
                        }
                    } else if (!MultiScreenPanel.access$100(MultiScreenPanel.this) && (lIlllIIIIllIll = MultiScreenPanel.access$200(MultiScreenPanel.this).getSelectedIndex()) >= 0 && lIlllIIIIllIll < MultiScreenPanel.access$300(MultiScreenPanel.this).size()) {
                        MultiScreenPanel.this.setActiveSlot((EmulatorSlotPanel) MultiScreenPanel.access$300(MultiScreenPanel.this).get(lIlllIIIIllIll));
                    }
                }
            });
        }
        this.isUpdatingTabs = ((cK968.K[6] + 244) ^ 242) - 368121913;
        this.tabbedPane.removeAll();
        for (EmulatorSlotPanel lllIIlllIlIIlII : this.slots) {
            this.tabbedPane.addTab(getTabTitle(lllIIlllIlIIlII), lllIIlllIlIIlII);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (this.activeSlot != null && (lllIIlllIlIIIll = this.slots.indexOf(this.activeSlot)) >= 0 && lllIIlllIlIIIll < this.tabbedPane.getTabCount()) {
            this.tabbedPane.setSelectedIndex(lllIIlllIlIIIll);
        }
        this.isUpdatingTabs = ((cK968.K[6] + 388) ^ 247) - 368122287;
        add(this.tabbedPane, mS((-1518186610) + cK968.K[9], cK968.K[3] ^ 954838599, cK968.K[13] - 570421624));
        revalidate();
        repaint();
    }

    public void keyReleased(KeyEvent keyEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v19, types: [boolean, int] */
    public void setActiveSlot(EmulatorSlotPanel lllIIllIIIllllI) {
        int lllIIllIIlIIIII;
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.activeSlot = lllIIllIIIllllI;
        for (EmulatorSlotPanel emulatorSlotPanel : this.slots) {
            if (emulatorSlotPanel == lllIIllIIIllllI) {
                i = ((cK968.K[11] + 249) ^ 885) - 790947334;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i = cK968.K[4] ^ 903688166;
            }
            emulatorSlotPanel.setFocused(i);
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (this.currentViewMode == ViewMode.TABBED && this.tabbedPane != null && !this.isUpdatingTabs && (lllIIllIIlIIIII = this.slots.indexOf(lllIIllIIIllllI)) >= 0 && lllIIllIIlIIIII < this.tabbedPane.getTabCount() && this.tabbedPane.getSelectedIndex() != lllIIllIIlIIIII) {
            this.isUpdatingTabs = ((cK968.K[4] + 520) ^ 94) - 903688623;
            this.tabbedPane.setSelectedIndex(lllIIllIIlIIIII);
            this.isUpdatingTabs = cK968.K[14] - 586648940;
        }
        if (this.mainFrame != null) {
            this.mainFrame.updateActiveTitle();
        }
        requestFocusInWindow();
    }

    public void loadGameToActive(File lllIIlIllllIlll) {
        EmulatorSlotPanel emulatorSlotPanel;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lllIIlIllllIlll == null || !lllIIlIllllIlll.exists()) {
            return;
        }
        if (this.activeSlot != null) {
            emulatorSlotPanel = this.activeSlot;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (this.slots.isEmpty()) {
            emulatorSlotPanel = null;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            emulatorSlotPanel = this.slots.get(((cK968.K[11] + 249) ^ 885) - 790947335);
        }
        EmulatorSlotPanel lllIIlIllllIllI = emulatorSlotPanel;
        if (lllIIlIllllIllI != null) {
            lllIIlIllllIllI.loadGame(lllIIlIllllIlll);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public void setViewMode(ViewMode viewMode) {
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
        if (viewMode == null) {
            viewMode = ViewMode.GRID;
        }
        if (this.currentViewMode == viewMode) {
            return;
        }
        this.currentViewMode = viewMode;
        Config.setTabViewMode(viewMode.name());
        refreshLayout();
        if (this.activeSlot != null) {
            setActiveSlot(this.activeSlot);
        }
        if (this.mainFrame != null) {
            Main main = this.mainFrame;
            if (this.currentViewMode == ViewMode.TABBED) {
                i = ((cK968.K[11] + 249) ^ 885) - 790947334;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    z = i;
                    throw null;
                }
            } else {
                z = cK968.K[4] ^ 903688166;
            }
            z = i;
            main.syncViewModeMenu(z);
        }
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    public MultiScreenPanel(Main lllIIllllIlIlIl) {
        this.mainFrame = lllIIllllIlIlIl;
        initUI();
    }

    public EmulatorSlotPanel getSlot(int lllIIllIIIIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        for (EmulatorSlotPanel lllIIllIIIIlllI : this.slots) {
            if (lllIIllIIIIlllI.getSlotId() == lllIIllIIIIllII) {
                return lllIIllIIIIlllI;
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (this.slots.isEmpty()) {
            return null;
        }
        return this.slots.get(((cK968.K[11] + 249) ^ 885) - 790947335);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20, types: [boolean, int] */
    public void addNewTab() {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i3 = ((cK968.K[11] + 249) ^ 885) - 790947334;
        do {
            int i4 = cK968.K[4] ^ 903688166;
            Iterator<EmulatorSlotPanel> it = this.slots.iterator();
            while (it.hasNext()) {
                if (it.next().getSlotId() == i3) {
                    i4 = ((cK968.K[4] + 520) ^ 94) - 903688623;
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) == 0) {
                        break;
                    } else {
                        throw null;
                    }
                }
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            if (i4 == 0) {
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
                EmulatorSlotPanel emulatorSlotPanel = new EmulatorSlotPanel(i3, this);
                if (isSyncAllEnabled()) {
                    emulatorSlotPanel.setSyncKeyEnabled(cK968.K[14] - 586648939);
                }
                this.slots.add(emulatorSlotPanel);
                Collections.sort(this.slots, new Comparator<EmulatorSlotPanel>() { // from class: org.microemu.app.ui.swing.MultiScreenPanel.4
                    @Override // java.util.Comparator
                    public /* bridge */ /* synthetic */ int compare(EmulatorSlotPanel emulatorSlotPanel2, EmulatorSlotPanel emulatorSlotPanel3) {
                        int i8 = cK968.K[0];
                        if (((i8 * (i8 + 1)) & 1) == 0) {
                            return compare2(emulatorSlotPanel2, emulatorSlotPanel3);
                        }
                        try {
                            throw null;
                        } catch (Throwable unused2) {
                            throw null;
                        }
                    }

                    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
                    public int compare2(EmulatorSlotPanel lIIIlIIIlIlllI, EmulatorSlotPanel lIIIlIIIlIllIl) {
                        int i8 = cK968.K[0];
                        if (((i8 * (i8 + 1)) & 1) == 0) {
                            return lIIIlIIIlIlllI.getSlotId() - lIIIlIIIlIllIl.getSlotId();
                        }
                        try {
                            throw null;
                        } catch (Throwable unused2) {
                            throw null;
                        }
                    }
                });
                refreshLayout();
                setActiveSlot(emulatorSlotPanel);
                Config.setTabCount(this.slots.size());
                return;
            }
            i3++;
            i = cK968.K[1];
        } while (((i * (i + 1)) & 1) == 0);
        throw null;
    }

    public void dispatchGlobalKeyEvent(KeyEvent lllIIlIlIlllllI, boolean lllIIlIlIllllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.activeSlot == null || !this.activeSlot.isSyncKeyEnabled()) {
            if (this.activeSlot == null || this.activeSlot.getCurrentState() != EmulatorSlotPanel.State.RUNNING) {
                return;
            }
            this.activeSlot.handleKeyEvent(lllIIlIlIlllllI, lllIIlIlIllllIl);
            return;
        }
        for (EmulatorSlotPanel emulatorSlotPanel : this.slots) {
            if (emulatorSlotPanel.isSyncKeyEnabled() && emulatorSlotPanel.getCurrentState() == EmulatorSlotPanel.State.RUNNING) {
                emulatorSlotPanel.handleKeyEvent(lllIIlIlIlllllI, lllIIlIlIllllIl);
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public EmulatorSlotPanel getSlotPanel(int lllIIllIIIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getSlot(lllIIllIIIIIlII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static int[] getGridDimensions(int lllIIllllIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lllIIllllIIIIII <= ((cK968.K[11] + 249) ^ 885) - 790947334) {
            int[] iArr = new int[cK968.K[4] ^ 903688164];
            iArr[((cK968.K[4] + 520) ^ 94) - 903688624] = cK968.K[14] - 586648939;
            iArr[cK968.K[5] - 1168746790] = cK968.K[4] - 903688165;
            return iArr;
        }
        if (lllIIllllIIIIII == (cK968.K[7] ^ 249687423)) {
            int[] iArr2 = new int[((cK968.K[12] ^ 401) + 864) ^ 1055414157];
            iArr2[((cK968.K[6] + 244) ^ 242) - 368121914] = ((cK968.K[6] + 388) ^ 247) - 368122286;
            iArr2[(-1518186690) + cK968.K[9]] = cK968.K[3] ^ 954838595;
            return iArr2;
        }
        if (lllIIllllIIIIII == cK968.K[13] - 570463772) {
            int[] iArr3 = new int[((cK968.K[2] + 714) ^ 165) - 1318589269];
            iArr3[cK968.K[12] ^ 1055413694] = cK968.K[9] - 1518186690;
            iArr3[((cK968.K[9] ^ 808) + 936) ^ 1518188434] = ((cK968.K[0] + 194) ^ 441) - 1240755554;
            return iArr3;
        }
        if (lllIIllllIIIIII == (-570463771) + cK968.K[13]) {
            int[] iArr4 = new int[cK968.K[6] ^ 368121814];
            iArr4[((cK968.K[15] ^ 262) + 4) ^ 503729719] = ((cK968.K[7] ^ 553) + 602) ^ 249688492;
            iArr4[((cK968.K[15] ^ 799) + 720) ^ 503729915] = ((cK968.K[10] ^ 391) + 502) ^ 221372095;
            return iArr4;
        }
        if (lllIIllllIIIIII <= (((cK968.K[5] ^ 574) + 734) ^ 1168748017)) {
            int[] iArr5 = new int[cK968.K[7] ^ 249687423];
            iArr5[((cK968.K[7] + 201) ^ 595) - 249687061] = cK968.K[13] - 570463773;
            iArr5[((cK968.K[2] + 110) ^ 745) - 1318589310] = ((cK968.K[7] ^ 748) + 697) ^ 249688649;
            return iArr5;
        }
        if (lllIIllllIIIIII <= (cK968.K[3] ^ 954838601)) {
            int[] iArr6 = new int[((cK968.K[2] + 230) ^ 977) - 1318588893];
            iArr6[((cK968.K[7] + 871) ^ 141) - 249688169] = ((cK968.K[10] ^ 984) + 912) ^ 221372970;
            iArr6[(-1168746790) + cK968.K[5]] = cK968.K[9] - 1518186687;
            return iArr6;
        }
        if (lllIIllllIIIIII <= (((cK968.K[5] ^ 598) + 452) ^ 1168747839)) {
            int[] iArr7 = new int[cK968.K[12] ^ 1055413692];
            iArr7[cK968.K[9] ^ 1518186691] = ((cK968.K[5] ^ 247) + 229) ^ 1168747191;
            iArr7[((cK968.K[14] + 653) ^ 333) - 586649267] = ((cK968.K[12] + 434) ^ 403) - 1055413982;
            return iArr7;
        }
        if (lllIIllllIIIIII <= cK968.K[7] - 249687409) {
            int[] iArr8 = new int[cK968.K[4] - 903688164];
            iArr8[((cK968.K[8] + 526) ^ 443) - 406611771] = ((cK968.K[2] + 374) ^ 28) - 1318589055;
            iArr8[((cK968.K[0] + 905) ^ 804) - 1240755334] = ((cK968.K[7] + 448) ^ 742) - 249687511;
            return iArr8;
        }
        if (lllIIllllIIIIII <= (cK968.K[6] ^ 368121819)) {
            int[] iArr9 = new int[cK968.K[15] ^ 503729975];
            iArr9[((cK968.K[6] ^ 601) + 152) ^ 368121381] = (-1055413691) + cK968.K[12];
            iArr9[(-586648939) + cK968.K[14]] = cK968.K[9] ^ 1518186694;
            return iArr9;
        }
        if (lllIIllllIIIIII <= (cK968.K[15] ^ 503729959)) {
            int[] iArr10 = new int[((cK968.K[1] ^ 30) + 292) ^ 740172923];
            iArr10[((cK968.K[4] ^ 742) + 309) ^ 903687733] = (-1168746788) + cK968.K[5];
            iArr10[(-368121811) + cK968.K[6]] = cK968.K[5] - 1168746785;
            return iArr10;
        }
        if (lllIIllllIIIIII <= (((cK968.K[5] ^ 211) + 1000) ^ 1168747976)) {
            int[] iArr11 = new int[cK968.K[1] ^ 740172617];
            iArr11[cK968.K[11] ^ 790946937] = (-1318588708) + cK968.K[2];
            iArr11[((cK968.K[12] + 867) ^ 979) - 1055415025] = ((cK968.K[1] ^ 190) + 944) ^ 740173728;
            return iArr11;
        }
        if (lllIIllllIIIIII <= (((cK968.K[8] ^ 210) + 669) ^ 406611749)) {
            int[] iArr12 = new int[((cK968.K[15] + 270) ^ 378) - 503730487];
            iArr12[(-1168746791) + cK968.K[5]] = cK968.K[0] ^ 1240755230;
            iArr12[((cK968.K[12] + 489) ^ 949) - 1055413265] = cK968.K[13] ^ 570463769;
            return iArr12;
        }
        if (lllIIllllIIIIII <= (-1518186663) + cK968.K[9]) {
            int[] iArr13 = new int[((cK968.K[11] + 676) ^ 182) - 790947753];
            iArr13[((cK968.K[1] + 674) ^ 554) - 740173767] = ((cK968.K[14] + 175) ^ 988) - 586649027;
            iArr13[cK968.K[6] - 368121811] = cK968.K[14] - 586648933;
            return iArr13;
        }
        if (lllIIllllIIIIII <= (((cK968.K[13] ^ 588) + 511) ^ 570463858)) {
            int[] iArr14 = new int[cK968.K[15] ^ 503729975];
            iArr14[(-368121812) + cK968.K[6]] = cK968.K[9] ^ 1518186695;
            iArr14[(-903688165) + cK968.K[4]] = (-570463767) + cK968.K[13];
            return iArr14;
        }
        int lllIIlllIllllll = (int) Math.ceil(Math.sqrt(((double) lllIIllllIIIIII) * 1.6d));
        int iCeil = (int) Math.ceil(((double) lllIIllllIIIIII) / ((double) lllIIlllIllllll));
        int[] iArr15 = new int[cK968.K[10] ^ 221371714];
        iArr15[cK968.K[9] ^ 1518186691] = iCeil;
        iArr15[cK968.K[7] ^ 249687420] = lllIIlllIllllll;
        return iArr15;
    }

    public int getSlotCount() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.slots.size();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v23, types: [boolean, int] */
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
    public void onSlotSyncChanged() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.slots.isEmpty()) {
            if (this.mainFrame != null) {
                this.mainFrame.updateSyncAllMenu(((cK968.K[11] + 249) ^ 885) - 790947335);
                return;
            }
            return;
        }
        float lllIIlIllIlIIII = cK968.K[4] ^ 903688167;
        Iterator<EmulatorSlotPanel> it = this.slots.iterator();
        while (it.hasNext()) {
            if (!it.next().isSyncKeyEnabled()) {
                lllIIlIllIlIIII = ((cK968.K[4] + 520) ^ 94) - 1.6480244E-6f;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) == 0) {
                    break;
                } else {
                    throw null;
                }
            }
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (this.mainFrame != null) {
            this.mainFrame.updateSyncAllMenu(lllIIlIllIlIIII);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public void closeAllGames() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            closeAllGames(((cK968.K[11] + 249) ^ 885) - 790947334);
        }
    }

    public void keyTyped(KeyEvent keyEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public static /* synthetic */ boolean access$100(MultiScreenPanel lllIIlIlIlIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIIlIlIlIIIlI.isUpdatingTabs;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ Main access$000(MultiScreenPanel lllIIlIlIlIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIIlIlIlIIlIl.mainFrame;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ JTabbedPane access$200(MultiScreenPanel lllIIlIlIIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIIlIlIIlllll.tabbedPane;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setSyncAll(boolean lllIIlIllIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Iterator<EmulatorSlotPanel> it = this.slots.iterator();
        while (it.hasNext()) {
            it.next().setSyncKeyEnabled(lllIIlIllIlllIl);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (this.mainFrame != null) {
            this.mainFrame.updateSyncAllMenu(lllIIlIllIlllIl);
        }
    }

    public void loadGameToActiveOrFirstEmpty(File lllIIlIlllIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            loadGameToActive(lllIIlIlllIllll);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v34, types: [boolean, int] */
    public boolean isSyncAllEnabled() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.slots.isEmpty()) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        for (EmulatorSlotPanel lllIIlIllIIlIlI : this.slots) {
            if (!lllIIlIllIIlIlI.isSyncKeyEnabled()) {
                return cK968.K[4] ^ 903688166;
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return ((cK968.K[4] + 520) ^ 94) - 903688623;
    }

    public void closeAllGames(boolean lllIIllIIlIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.slots == null || this.slots.isEmpty()) {
            return;
        }
        int lllIIllIIlIllIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        for (EmulatorSlotPanel lllIIllIIllIIll : this.slots) {
            if (lllIIllIIllIIll.getCurrentState() == EmulatorSlotPanel.State.RUNNING || lllIIllIIllIIll.getCurrentState() == EmulatorSlotPanel.State.LOADING || lllIIllIIllIIll.getCurrentState() == EmulatorSlotPanel.State.ERROR) {
                lllIIllIIlIllIl++;
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (lllIIllIIlIllIl == 0) {
            if (lllIIllIIlIlllI) {
                JOptionPane.showMessageDialog(this, mS(cK968.K[4] ^ 903688113, ((cK968.K[4] + 520) ^ 94) - 903688591, cK968.K[14] - 586606054), mS(cK968.K[5] - 1168746671, cK968.K[4] - 903688157, cK968.K[7] ^ 249649150), ((cK968.K[12] ^ 401) + 864) ^ 1055414158);
                return;
            }
            return;
        }
        if (!lllIIllIIlIlllI || JOptionPane.showConfirmDialog(this, mS(((cK968.K[6] + 244) ^ 242) - 368121785, ((cK968.K[6] + 388) ^ 247) - 368122227, (-1518137642) + cK968.K[9]) + lllIIllIIlIllIl + mS(cK968.K[3] ^ 954838780, cK968.K[13] - 570463764, ((cK968.K[2] + 714) ^ 165) - 1318543029), mS(cK968.K[12] ^ 1055413622, cK968.K[9] - 1518186666, ((cK968.K[9] ^ 808) + 936) ^ 1518141904), ((cK968.K[0] + 194) ^ 441) - 1240755557, (-570463773) + cK968.K[13]) == 0) {
            for (EmulatorSlotPanel lllIIllIIllIIIl : this.slots) {
                if (lllIIllIIllIIIl.getCurrentState() == EmulatorSlotPanel.State.RUNNING || lllIIllIIllIIIl.getCurrentState() == EmulatorSlotPanel.State.LOADING || lllIIllIIllIIIl.getCurrentState() == EmulatorSlotPanel.State.ERROR) {
                    lllIIllIIllIIIl.destroyCurrentMidlet();
                    lllIIllIIllIIIl.setState(EmulatorSlotPanel.State.EMPTY);
                }
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            if (this.currentViewMode == ViewMode.TABBED && this.tabbedPane != null) {
                Iterator<EmulatorSlotPanel> it = this.slots.iterator();
                while (it.hasNext()) {
                    updateTabTitle(it.next());
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
            refreshLayout();
        }
    }

    public void removeActiveTab() {
        EmulatorSlotPanel emulatorSlotPanel;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.slots.size() <= ((cK968.K[11] + 249) ^ 885) - 790947334) {
            JOptionPane.showMessageDialog(this, mS(cK968.K[4] ^ 903687943, ((cK968.K[4] + 520) ^ 94) - 903688569, cK968.K[14] - 586613074), mS(cK968.K[5] - 1168746671, cK968.K[4] - 903688157, cK968.K[7] ^ 249649150), ((cK968.K[12] ^ 401) + 864) ^ 1055414157);
            return;
        }
        if (this.activeSlot != null) {
            emulatorSlotPanel = this.activeSlot;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            emulatorSlotPanel = this.slots.get(this.slots.size() - (((cK968.K[6] + 244) ^ 242) - 368121913));
        }
        EmulatorSlotPanel lllIIllIlIIIIIl = emulatorSlotPanel;
        if (lllIIllIlIIIIIl.getCurrentState() != EmulatorSlotPanel.State.RUNNING || JOptionPane.showConfirmDialog(this, mS(((cK968.K[6] + 388) ^ 247) - 368122283, (-1518186687) + cK968.K[9], cK968.K[3] ^ 954795553) + lllIIllIlIIIIIl.getSlotId() + mS(cK968.K[13] - 570463495, ((cK968.K[2] + 714) ^ 165) - 1318589254, cK968.K[12] ^ 1055446149) + lllIIllIlIIIIIl.getGameTitle() + mS(cK968.K[9] - 1518186394, ((cK968.K[9] ^ 808) + 936) ^ 1518188477, ((cK968.K[0] + 194) ^ 441) - 1240721038), mS((-570463432) + cK968.K[13], cK968.K[6] ^ 368121797, ((cK968.K[15] ^ 262) + 4) ^ 503764065), ((cK968.K[7] ^ 553) + 602) ^ 249688494, ((cK968.K[15] ^ 799) + 720) ^ 503729913) == 0) {
            int lllIIllIlIIIIII = this.slots.indexOf(lllIIllIlIIIIIl);
            lllIIllIlIIIIIl.destroyCurrentMidlet();
            this.slots.remove(lllIIllIlIIIIIl);
            if (this.tabbedPane != null) {
                this.tabbedPane.remove(lllIIllIlIIIIIl);
            }
            remove(lllIIllIlIIIIIl);
            if (this.slots.isEmpty()) {
                this.activeSlot = null;
            } else {
                setActiveSlot(this.slots.get(Math.max(((cK968.K[10] ^ 391) + 502) ^ 221372093, Math.min(lllIIllIlIIIIII, this.slots.size() - (((cK968.K[5] ^ 574) + 734) ^ 1168748022)))));
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            refreshLayout();
            Config.setTabCount(this.slots.size());
            onSlotSyncChanged();
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -29148;
        sArr[1] = -27540;
        sArr[2] = 24029;
        sArr[3] = 24672;
        sArr[4] = -27586;
        sArr[5] = -14314;
        sArr[6] = 17939;
        sArr[7] = 598;
        sArr[8] = 3689;
        sArr[9] = -18215;
        sArr[10] = -23696;
        sArr[11] = -25966;
        sArr[12] = -10218;
        sArr[13] = -15899;
        sArr[14] = 4428;
        sArr[15] = 5933;
        sArr[16] = 20025;
        sArr[17] = -13233;
        sArr[18] = -4629;
        sArr[19] = -32686;
        sArr[20] = 15445;
        sArr[21] = 2135;
        sArr[22] = -12753;
        sArr[23] = 4753;
        sArr[24] = -14779;
        sArr[25] = 20722;
        sArr[26] = 2980;
        sArr[27] = -30104;
        sArr[28] = 28671;
        sArr[29] = -15848;
        sArr[30] = 22877;
        sArr[31] = -28806;
        sArr[32] = -29175;
        sArr[33] = -7048;
        sArr[34] = -20999;
        sArr[35] = -6096;
        sArr[36] = -13289;
        sArr[37] = 18478;
        sArr[38] = -12821;
        sArr[39] = -9684;
        sArr[40] = -382;
        sArr[41] = 8489;
        sArr[42] = -25626;
        sArr[43] = -21845;
        sArr[44] = 14300;
        sArr[45] = -3635;
        sArr[46] = 14612;
        sArr[47] = 12052;
        sArr[48] = 30460;
        sArr[49] = -29504;
        sArr[50] = -17092;
        sArr[51] = -8120;
        sArr[52] = 7494;
        sArr[53] = 20778;
        sArr[54] = 1338;
        sArr[55] = 21100;
        sArr[56] = 3636;
        sArr[57] = -24419;
        sArr[58] = -21527;
        sArr[59] = -24019;
        sArr[60] = -26679;
        sArr[61] = 18909;
        sArr[62] = 26978;
        sArr[63] = -18557;
        sArr[64] = -31096;
        sArr[65] = 11326;
        sArr[66] = -23112;
        sArr[67] = -10078;
        sArr[68] = 27835;
        sArr[69] = -22348;
        sArr[70] = -12882;
        sArr[71] = 23177;
        sArr[72] = -22961;
        sArr[73] = 186;
        sArr[74] = 11314;
        sArr[75] = 8767;
        sArr[76] = -16450;
        sArr[77] = -32339;
        sArr[78] = 10608;
        sArr[79] = -4212;
        sArr[80] = -383;
        sArr[81] = 31805;
        sArr[82] = 23993;
        sArr[83] = 20592;
        sArr[84] = -19333;
        sArr[85] = 2199;
        sArr[86] = 9688;
        sArr[87] = -26027;
        sArr[88] = -2518;
        sArr[89] = 104;
        sArr[90] = 27645;
        sArr[91] = -9578;
        sArr[92] = -22480;
        sArr[93] = -17857;
        sArr[94] = 14729;
        sArr[95] = 12089;
        sArr[96] = 1588;
        sArr[97] = -17288;
        sArr[98] = -31245;
        sArr[99] = 16486;
        sArr[100] = -905;
        sArr[101] = -16303;
        sArr[102] = 5714;
        sArr[103] = 12835;
        sArr[104] = 5753;
        sArr[105] = -18204;
        sArr[106] = -5170;
        sArr[107] = 23199;
        sArr[108] = 2111;
        sArr[109] = 31278;
        sArr[110] = -28276;
        sArr[111] = -10455;
        sArr[112] = -12732;
        sArr[113] = 1126;
        sArr[114] = 7685;
        sArr[115] = 16474;
        sArr[116] = 15461;
        sArr[117] = 28979;
        sArr[118] = 22082;
        sArr[119] = -21967;
        sArr[120] = 12021;
        sArr[121] = 18525;
        sArr[122] = -21675;
        sArr[123] = -17634;
        sArr[124] = 14253;
        sArr[125] = 2474;
        sArr[126] = -26113;
        sArr[127] = 18431;
        sArr[128] = 30392;
        sArr[129] = -31516;
        sArr[130] = -29298;
        sArr[131] = -16215;
        sArr[132] = -31576;
        sArr[133] = -29826;
        sArr[134] = -24839;
        sArr[135] = 29110;
        sArr[136] = 7550;
        sArr[137] = -11391;
        sArr[138] = -2009;
        sArr[139] = -22208;
        sArr[140] = -31534;
        sArr[141] = -29969;
        sArr[142] = 17058;
        sArr[143] = -29484;
        sArr[144] = -2621;
        sArr[145] = 5911;
        sArr[146] = 28308;
        sArr[147] = -25703;
        sArr[148] = -28755;
        sArr[149] = 25486;
        sArr[150] = -30993;
        sArr[151] = 31167;
        sArr[152] = 7570;
        sArr[153] = 25489;
        sArr[154] = 14601;
        sArr[155] = 12625;
        sArr[156] = 29919;
        sArr[157] = 21208;
        sArr[158] = -30031;
        sArr[159] = 1201;
        sArr[160] = 17876;
        sArr[161] = -26880;
        sArr[162] = 9891;
        sArr[163] = -25676;
        sArr[164] = 10121;
        sArr[165] = -27765;
        sArr[166] = 7902;
        sArr[167] = 27149;
        sArr[168] = 1371;
        sArr[169] = -21594;
        sArr[170] = -30502;
        sArr[171] = -9953;
        sArr[172] = -21329;
        sArr[173] = -27958;
        sArr[174] = -30068;
        sArr[175] = -863;
        sArr[176] = -2652;
        sArr[177] = 12082;
        sArr[178] = 1713;
        sArr[179] = 11126;
        sArr[180] = 18297;
        sArr[181] = 7111;
        sArr[182] = 20174;
        sArr[183] = -3671;
        sArr[184] = 9581;
        sArr[185] = -31818;
        sArr[186] = 20710;
        sArr[187] = 16686;
        sArr[188] = 1216;
        sArr[189] = -5868;
        sArr[190] = -13860;
        sArr[191] = -22537;
        sArr[192] = 16107;
        sArr[193] = -21273;
        sArr[194] = -2716;
        sArr[195] = -22231;
        sArr[196] = 19758;
        sArr[197] = -26394;
        sArr[198] = 21789;
        sArr[199] = -11554;
        sArr[200] = 20115;
        sArr[201] = 63;
        sArr[202] = 4983;
        sArr[203] = -13634;
        sArr[204] = 32591;
        sArr[205] = 18758;
        sArr[206] = -7817;
        sArr[207] = 16413;
        sArr[208] = 3800;
        sArr[209] = 1205;
        sArr[210] = 5455;
        sArr[211] = -18188;
        sArr[212] = -19211;
        sArr[213] = -30409;
        sArr[214] = -21168;
        sArr[215] = 25273;
        sArr[216] = -20767;
        sArr[217] = -30638;
        sArr[218] = -27836;
        sArr[219] = 21049;
        sArr[220] = -28771;
        sArr[221] = -20042;
        sArr[222] = 509;
        sArr[223] = -22515;
        sArr[224] = -22870;
        sArr[225] = -10888;
        sArr[226] = -13064;
        sArr[227] = 26929;
        sArr[228] = -698;
        sArr[229] = -20126;
        sArr[230] = 3355;
        sArr[231] = -5284;
        sArr[232] = 20386;
        sArr[233] = -28392;
        sArr[234] = -30065;
        sArr[235] = -29852;
        sArr[236] = 5864;
        sArr[237] = -32493;
        sArr[238] = 2120;
        sArr[239] = 28259;
        sArr[240] = -30873;
        sArr[241] = 7529;
        sArr[242] = 3334;
        sArr[243] = 20765;
        sArr[244] = -23242;
        sArr[245] = -32257;
        sArr[246] = -15095;
        sArr[247] = -13462;
        sArr[248] = -26702;
        sArr[249] = -15879;
        sArr[250] = 31389;
        sArr[251] = -3212;
        sArr[252] = 1789;
        sArr[253] = 2302;
        sArr[254] = -28586;
        sArr[255] = 30527;
        sArr[256] = 32632;
        sArr[257] = -29340;
        sArr[258] = -21481;
        sArr[259] = 25098;
        sArr[260] = 17957;
        sArr[261] = -30209;
        sArr[262] = -21382;
        sArr[263] = -9157;
        sArr[264] = 28669;
        sArr[265] = -30464;
        sArr[266] = -7566;
        sArr[267] = -5181;
        sArr[268] = -29107;
        sArr[269] = -1940;
        sArr[270] = 18725;
        sArr[271] = -6577;
        sArr[272] = 12360;
        sArr[273] = 3476;
        sArr[274] = -31707;
        sArr[275] = 18940;
        sArr[276] = -20970;
        sArr[277] = 525;
        sArr[278] = -25494;
        sArr[279] = -17331;
        sArr[280] = 20267;
        sArr[281] = 16785;
        sArr[282] = -15620;
        sArr[283] = 31571;
        sArr[284] = 30423;
        sArr[285] = 18688;
        sArr[286] = -12107;
        sArr[287] = 20165;
        sArr[288] = 18308;
        sArr[289] = 1304;
        sArr[290] = -13131;
        sArr[291] = -20084;
        sArr[292] = 17821;
        sArr[293] = 8605;
        sArr[294] = -6920;
        sArr[295] = -29747;
        sArr[296] = -28869;
        sArr[297] = -5711;
        sArr[298] = -15639;
        sArr[299] = 25396;
        sArr[300] = 18109;
        sArr[301] = 26803;
        sArr[302] = -32620;
        sArr[303] = 9874;
        sArr[304] = 20409;
        sArr[305] = -17117;
        sArr[306] = 13508;
        sArr[307] = 31051;
        sArr[308] = 5476;
        sArr[309] = 6706;
        sArr[310] = -4801;
        sArr[311] = -23684;
        sArr[312] = -16448;
        sArr[313] = -30269;
        sArr[314] = -17816;
        sArr[315] = -27774;
        sArr[316] = -10484;
        sArr[317] = 26918;
        sArr[318] = -6040;
        sArr[319] = -10620;
        sArr[320] = -4215;
        sArr[321] = -23210;
        sArr[322] = 1233;
        sArr[323] = -7852;
        sArr[324] = -10923;
        sArr[325] = 8527;
        sArr[326] = -4820;
        sArr[327] = 11145;
        sArr[328] = 22481;
        sArr[329] = 465;
        sArr[330] = -17716;
        sArr[331] = 29585;
        sArr[332] = 22299;
        sArr[333] = 4382;
        sArr[334] = -3977;
        sArr[335] = -4497;
        sArr[336] = 22424;
        sArr[337] = 32068;
        sArr[338] = 29921;
        sArr[339] = -16060;
        sArr[340] = 9539;
        sArr[341] = 22879;
        sArr[342] = 3358;
        sArr[343] = -25669;
        sArr[344] = 14340;
        sArr[345] = -24213;
        sArr[346] = -26011;
        sArr[347] = 11306;
        sArr[348] = 16058;
        sArr[349] = 4331;
        sArr[350] = 26892;
        sArr[351] = -8542;
        sArr[352] = 14272;
        sArr[353] = -23077;
        sArr[354] = 27774;
        sArr[355] = 25059;
        sArr[356] = 32226;
        sArr[357] = -9735;
        sArr[358] = -27465;
        sArr[359] = -13430;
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
