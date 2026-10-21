package emu;

import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import javax.swing.ImageIcon;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JLabel;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.j2se.J2SEMutableImage;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/menuScaledDisplayListener.class */
public final class menuScaledDisplayListener implements ActionListener {
    public final /* synthetic */ Main a;
    public /* synthetic */ DisplayRepaintListener b;
    private static short[] fD = new short[20];

    static {
        mS_i0(fD);
    }

    public static MouseWheelEvent a(menuScaledDisplayListener menuscaleddisplaylistener, MouseWheelEvent lIllllIlIlIIIII, int lIllllIlIIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new MouseWheelEvent(lIllllIlIlIIIII.getComponent(), lIllllIlIlIIIII.getID(), lIllllIlIlIIIII.getWhen(), lIllllIlIlIIIII.getModifiers(), lIllllIlIlIIIII.getX() / lIllllIlIIlllll, lIllllIlIlIIIII.getY() / lIllllIlIIlllll, lIllllIlIlIIIII.getClickCount(), lIllllIlIlIIIII.isPopupTrigger(), lIllllIlIlIIIII.getScrollType(), lIllllIlIlIIIII.getScrollAmount(), lIllllIlIlIIIII.getWheelRotation());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public menuScaledDisplayListener(Main lIllllIllIllIlI) {
        this.a = lIllllIllIllIlI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v31, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v52, types: [boolean, int] */
    public final void actionPerformed(ActionEvent lIllllIllIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        JCheckBoxMenuItem lIllllIllIIlIII = (JCheckBoxMenuItem) lIllllIllIIlIIl.getSource();
        if (!lIllllIllIIlIII.isSelected()) {
            this.a.getActiveDisplayComponent().removeDisplayRepaintListener(this.b);
            Main.p(this.a).dispose();
            return;
        }
        int lIllllIllIIllll = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lIllllIllIIllll < Main.r(this.a).length) {
            if (Main.r(this.a)[lIllllIllIIllll] != lIllllIllIIlIIl.getSource()) {
                Main.r(this.a)[lIllllIllIIllll].setSelected(cK968.K[4] ^ 903688166);
            }
            lIllllIllIIllll++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int i3 = Integer.parseInt(lIllllIllIIlIIl.getActionCommand());
        if (Main.p(this.a) != null) {
            this.a.getActiveDisplayComponent().removeDisplayRepaintListener(this.b);
            Main.p(this.a).dispose();
        }
        String lIllllIllIIlllI = "";
        if (this.a.multiScreenPanel != null && this.a.multiScreenPanel.getActiveSlot() != null) {
            lIllllIllIIlllI = mS(((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648933, cK968.K[5] - 1168703778) + this.a.multiScreenPanel.getActiveSlot().getSlotId();
        }
        Main.a(this.a, new JFrame(this.a.getTitle() + lIllllIllIIlllI));
        Main.p(this.a).setContentPane(new JLabel(new ImageIcon()));
        this.b = new cless_V(this, i3);
        Main.p(this.a).addWindowListener(new cless_W(this, lIllllIllIIlIII));
        Main.p(this.a).getContentPane().addMouseListener(new scaledDisplayFrame(this, i3));
        Main.p(this.a).getContentPane().addMouseMotionListener(new scaledDisplayFrame2(this, i3));
        Main.p(this.a).getContentPane().addMouseWheelListener(new scaledDisplayFrame3(this, i3));
        Main.p(this.a).addKeyListener(new KeyAdapter() { // from class: emu.menuScaledDisplayListener.1
            public void keyReleased(KeyEvent lIllIllIIllIll) {
                int i4 = cK968.K[0];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else if (menuScaledDisplayListener.this.a.multiScreenPanel != null) {
                    menuScaledDisplayListener.this.a.multiScreenPanel.keyReleased(lIllIllIIllIll);
                }
            }

            public void keyPressed(KeyEvent lIllIllIlIIIIl) {
                int i4 = cK968.K[0];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else if (menuScaledDisplayListener.this.a.multiScreenPanel != null) {
                    menuScaledDisplayListener.this.a.multiScreenPanel.keyPressed(lIllIllIlIIIIl);
                }
            }

            public void keyTyped(KeyEvent lIllIllIIlIlIl) {
                int i4 = cK968.K[0];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                } else if (menuScaledDisplayListener.this.a.multiScreenPanel != null) {
                    menuScaledDisplayListener.this.a.multiScreenPanel.keyTyped(lIllIllIIlIlIl);
                }
            }
        });
        a(i3, Main.p(this.a));
        this.a.getActiveDisplayComponent().addDisplayRepaintListener(this.b);
        Main.p(this.a).setIconImage(this.a.getIconImage());
        Main.p(this.a).setResizable((boolean) (cK968.K[4] - 903688166));
        Point location = this.a.getLocation();
        Rectangle window = Config.getWindow(mS(cK968.K[7] ^ 249687418, ((cK968.K[12] ^ 401) + 864) ^ 1055414146, ((cK968.K[6] + 244) ^ 242) - 368078528), new Rectangle(location.x + this.a.getSize().width, location.y, ((cK968.K[6] + 388) ^ 247) - 368122287, (-1518186691) + cK968.K[9]));
        Main.p(this.a).setLocation(window.x, window.y);
        Config.setWindow(mS(cK968.K[3] ^ 954838598, cK968.K[13] - 570463762, ((cK968.K[2] + 714) ^ 165) - 1318545885), new Rectangle(Main.p(this.a).getX(), Main.p(this.a).getY(), cK968.K[12] ^ 1055413694, cK968.K[9] - 1518186691), ((cK968.K[9] ^ 808) + 936) ^ 1518188435);
        Main.p(this.a).pack();
        Main.p(this.a).setVisible((boolean) (((cK968.K[0] + 194) ^ 441) - 1240755556));
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void a(int lIllllIlIlllIlI, JFrame lIllllIlIlllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        J2SEMutableImage lIllllIlIlllIII = (J2SEMutableImage) this.a.getActiveDisplayComponent().getScaledDisplayImage(lIllllIlIlllIlI);
        lIllllIlIlllIIl.getContentPane().getIcon().setImage(lIllllIlIlllIII.getImage());
        lIllllIlIlllIIl.getContentPane().repaint();
    }

    public static MouseEvent a(menuScaledDisplayListener menuscaleddisplaylistener, MouseEvent lIllllIlIlIIlll, int lIllllIlIlIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new MouseEvent(lIllllIlIlIIlll.getComponent(), lIllllIlIlIIlll.getID(), lIllllIlIlIIlll.getWhen(), lIllllIlIlIIlll.getModifiers(), lIllllIlIlIIlll.getX() / lIllllIlIlIIllI, lIllllIlIlIIlll.getY() / lIllllIlIlIIllI, lIllllIlIlIIlll.getClickCount(), lIllllIlIlIIlll.isPopupTrigger(), lIllllIlIlIIlll.getButton());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void a(menuScaledDisplayListener lIllllIlIllIIII, int lIllllIlIlIllll, JFrame lIllllIlIlIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            lIllllIlIllIIII.a(lIllllIlIlIllll, lIllllIlIlIlllI);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -479;
        sArr[1] = 5223;
        sArr[2] = 24036;
        sArr[3] = -18342;
        sArr[4] = 13420;
        sArr[5] = 10320;
        sArr[6] = 24136;
        sArr[7] = -24029;
        sArr[8] = 18041;
        sArr[9] = -12062;
        sArr[10] = -9266;
        sArr[11] = 21155;
        sArr[12] = -32705;
        sArr[13] = 31281;
        sArr[14] = -20075;
        sArr[15] = -22743;
        sArr[16] = -8636;
        sArr[17] = -17306;
        sArr[18] = 13827;
        sArr[19] = -20390;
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
