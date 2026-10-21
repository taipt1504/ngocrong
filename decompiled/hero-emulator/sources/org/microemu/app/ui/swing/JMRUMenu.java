package org.microemu.app.ui.swing;

import emu.az;
import emu.cK968;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import org.microemu.app.util.MRUListListener;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/JMRUMenu.class */
public class JMRUMenu extends JMenu implements MRUListListener {
    public static /* synthetic */ Class a;
    private static short[] fD = new short[29];

    /* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/JMRUMenu$MRUActionEvent.class */
    public class MRUActionEvent extends ActionEvent {
        public /* synthetic */ Object a;

        public Object getSourceMRU() {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) == 0) {
                return this.a;
            }
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }

        public MRUActionEvent(Object llIllIIllIIllIl, ActionEvent llIllIIllIIllII) {
            super(llIllIIllIIllII.getSource(), llIllIIllIIllII.getID(), llIllIIllIIllII.getActionCommand(), llIllIIllIIllII.getWhen(), llIllIIllIIllII.getModifiers());
            this.a = llIllIIllIIllIl;
        }
    }

    static {
        mS_i0(fD);
    }

    @Override // org.microemu.app.util.MRUListListener
    public void listItemChanged(Object llIlIllIIIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String string = llIlIllIIIIIIIl.toString();
        int llIlIllIIIIIIll = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (llIlIllIIIIIIll < getItemCount()) {
            if (getItem(llIlIllIIIIIIll).getText().equals(string)) {
                remove(llIlIllIIIIIIll);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) == 0) {
                    break;
                } else {
                    throw null;
                }
            }
            llIlIllIIIIIIll++;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        insert(new JMenuItem(new az(this, string, llIlIllIIIIIIIl)), cK968.K[4] ^ 903688166);
    }

    public void fireActionPerformed(ActionEvent llIlIlIllllIIII) {
        Class clsA;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Object[] listenerList = this.listenerList.getListenerList();
        int llIlIlIllllIIlI = listenerList.length - (((cK968.K[11] + 249) ^ 885) - 790947333);
        while (llIlIlIllllIIlI >= 0) {
            try {
                Object obj = listenerList[llIlIlIllllIIlI];
                if (a == null) {
                    clsA = a(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688595, cK968.K[14] - 586605253));
                    a = clsA;
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    clsA = a;
                }
                if (obj == clsA) {
                    ((ActionListener) listenerList[llIlIlIllllIIlI + (cK968.K[5] - 1168746790)]).actionPerformed(llIlIlIllllIIII);
                }
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                llIlIlIllllIIlI -= 2;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (Throwable llIlIlIllllIIll) {
                throw new RuntimeException(llIlIlIllllIIll);
            }
        }
    }

    public JMRUMenu(String llIlIllIIIIlIll) {
        super(llIlIllIIIIlIll);
    }

    public static Class a(String llIlIlIlllIIllI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(llIlIlIlllIIllI);
        } catch (ClassNotFoundException llIlIlIlllIIlll) {
            throw new NoClassDefFoundError().initCause(llIlIlIlllIIlll);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -16842;
        sArr[1] = 25692;
        sArr[2] = -8713;
        sArr[3] = 8272;
        sArr[4] = 23643;
        sArr[5] = 8273;
        sArr[6] = 5684;
        sArr[7] = 19087;
        sArr[8] = 7806;
        sArr[9] = -16155;
        sArr[10] = 23505;
        sArr[11] = 678;
        sArr[12] = 24578;
        sArr[13] = -30189;
        sArr[14] = -9898;
        sArr[15] = 26483;
        sArr[16] = 30215;
        sArr[17] = 19593;
        sArr[18] = -23034;
        sArr[19] = -12227;
        sArr[20] = -9144;
        sArr[21] = -14237;
        sArr[22] = 26149;
        sArr[23] = -3490;
        sArr[24] = 20044;
        sArr[25] = 16629;
        sArr[26] = 7073;
        sArr[27] = -32138;
        sArr[28] = 16402;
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
