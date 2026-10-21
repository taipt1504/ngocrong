package org.microemu.app.ui.swing;

import emu.cK968;
import emu.class_aJ;
import emu.class_aK;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Frame;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/SwingDialogWindow.class */
public class SwingDialogWindow {
    private static short[] fD = new short[11];

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    public static boolean show(Frame lllIIIlllIlIlI, String lllIIIlllIlIIl, SwingDialogPanel lllIIIlllIlIII, boolean lllIIIlllIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        JDialog lllIIIlllIIllI = new JDialog(lllIIIlllIlIlI, lllIIIlllIlIIl, (boolean) (((cK968.K[11] + 249) ^ 885) - 790947334));
        lllIIIlllIIllI.getContentPane().setLayout(new BorderLayout());
        lllIIIlllIIllI.getContentPane().add(lllIIIlllIlIII, mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688618, cK968.K[14] - 586605690));
        JPanel jPanel = new JPanel();
        jPanel.add(lllIIIlllIlIII.btOk);
        if (lllIIIlllIIlll) {
            jPanel.add(lllIIIlllIlIII.btCancel);
        }
        JButton extraButton = lllIIIlllIlIII.getExtraButton();
        if (extraButton != null) {
            jPanel.add(extraButton);
        }
        lllIIIlllIIllI.getContentPane().add(jPanel, mS(cK968.K[5] - 1168746785, cK968.K[4] - 903688161, cK968.K[7] ^ 249644224));
        lllIIIlllIIllI.pack();
        Dimension lllIIIlllIIIll = lllIIIlllIIllI.getSize();
        int width = lllIIIlllIlIlI.getLocation().x + ((lllIIIlllIlIlI.getWidth() - lllIIIlllIIIll.width) / (((cK968.K[12] ^ 401) + 864) ^ 1055414157));
        int lllIIIlllIIIlI = width;
        if (width < 0) {
            lllIIIlllIIIlI = ((cK968.K[6] + 244) ^ 242) - 368121914;
        }
        int height = lllIIIlllIlIlI.getLocation().y + ((lllIIIlllIlIlI.getHeight() - lllIIIlllIIIll.height) / (((cK968.K[6] + 388) ^ 247) - 368122285));
        int lllIIIlllIIIIl = height;
        if (height < 0) {
            lllIIIlllIIIIl = (-1518186691) + cK968.K[9];
        }
        lllIIIlllIIllI.setLocation(lllIIIlllIIIlI, lllIIIlllIIIIl);
        class_aJ lllIIIlllIIIII = new class_aJ(lllIIIlllIlIII, extraButton, lllIIIlllIIllI);
        class_aK lllIIIllIlllll = new class_aK(lllIIIlllIlIII);
        lllIIIlllIIllI.addWindowListener(lllIIIllIlllll);
        lllIIIlllIlIII.btOk.addActionListener(lllIIIlllIIIII);
        lllIIIlllIlIII.btCancel.addActionListener(lllIIIlllIIIII);
        if (extraButton != null) {
            extraButton.addActionListener(lllIIIlllIIIII);
        }
        lllIIIlllIlIII.showNotify();
        lllIIIlllIIllI.setVisible(cK968.K[3] ^ 954838592);
        lllIIIlllIlIII.btOk.removeActionListener(lllIIIlllIIIII);
        lllIIIlllIlIII.btCancel.removeActionListener(lllIIIlllIIIII);
        if (extraButton != null) {
            extraButton.removeActionListener(lllIIIlllIIIII);
        }
        return lllIIIlllIlIII.a;
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 24101;
        sArr[1] = -930;
        sArr[2] = -18979;
        sArr[3] = -12190;
        sArr[4] = 27755;
        sArr[5] = -16313;
        sArr[6] = -10767;
        sArr[7] = 29235;
        sArr[8] = -6519;
        sArr[9] = 26876;
        sArr[10] = -29716;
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
