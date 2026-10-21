package org.microemu.device.impl.ui;

import emu.cK968;
import emu.class_bM;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.List;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.ui.CommandUI;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/impl/ui/CommandManager.class */
public class CommandManager {
    public static /* synthetic */ CommandManager c;
    public static final /* synthetic */ Command a;
    public /* synthetic */ List d = null;
    public /* synthetic */ CommandListener g = new class_bM(this);
    public /* synthetic */ Displayable f;
    public /* synthetic */ Vector e;
    public static final /* synthetic */ Command CMD_MENU;
    public static /* synthetic */ Map slotManagers;
    public static final /* synthetic */ Command b;
    private static short[] fD = new short[14];

    public static Displayable c(CommandManager llIIlIIIIIIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llIIlIIIIIIlIlI.f;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static CommandManager getInstance() {
        CommandManager commandManager;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Integer threadSlotId = MIDletBridge.getThreadSlotId();
        if (threadSlotId == null) {
            return c;
        }
        synchronized (slotManagers) {
            CommandManager llIIlIIIlIlIlll = (CommandManager) slotManagers.get(threadSlotId);
            if (llIIlIIIlIlIlll == null) {
                llIIlIIIlIlIlll = new CommandManager();
                slotManagers.put(threadSlotId, llIIlIIIlIlIlll);
            }
            commandManager = llIIlIIIlIlIlll;
        }
        return commandManager;
    }

    public void commandAction(Command command) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.d == null) {
            b();
        }
        this.f = MIDletBridge.getMIDletAccess().getDisplayAccess().getCurrent();
        MIDletBridge.getMIDletAccess().getDisplayAccess().setCurrent(this.d);
    }

    public static void b(CommandManager llIIlIIIIIIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            llIIlIIIIIIllIl.b();
        }
    }

    static {
        mS_i0(fD);
        CMD_MENU = new Command(mS(0, 4, 43212), 7, 0);
        a = new Command(mS(4, 4, 43104), 2, 0);
        b = new Command(mS(8, 6, 43290), 4, 0);
        c = new CommandManager();
        slotManagers = new HashMap();
    }

    public static List a(CommandManager llIIlIIIIIlIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llIIlIIIIIlIIII.d;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Command a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Vector d(CommandManager llIIlIIIIIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llIIlIIIIIIIlll.e;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void a(Vector llIIlIIIIIllllI, Vector llIIlIIIIIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIIlIIIIIlllII = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (llIIlIIIIIlllII < llIIlIIIIIlllIl.size()) {
            Enumeration llIIlIIIIlIIlII = llIIlIIIIIllllI.elements();
            while (llIIlIIIIlIIlII.hasMoreElements()) {
                SoftButton softButton = (SoftButton) llIIlIIIIlIIlII.nextElement();
                if (softButton.getType() == (cK968.K[4] ^ 903688167) && softButton.getCommand() == null && softButton.preferredCommandType((Command) llIIlIIIIIlllIl.elementAt(llIIlIIIIIlllII))) {
                    softButton.setCommand((Command) llIIlIIIIIlllIl.elementAt(llIIlIIIIIlllII));
                    llIIlIIIIIlllIl.removeElementAt(llIIlIIIIIlllII);
                    llIIlIIIIIlllII--;
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) == 0) {
                        break;
                    } else {
                        throw null;
                    }
                }
            }
            llIIlIIIIIlllII++;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int llIIlIIIIIlllII2 = ((cK968.K[4] + 520) ^ 94) - 903688624;
        while (llIIlIIIIIlllII2 < llIIlIIIIIlllIl.size()) {
            Enumeration llIIlIIIIlIIIlI = llIIlIIIIIllllI.elements();
            while (llIIlIIIIlIIIlI.hasMoreElements()) {
                SoftButton llIIlIIIIlIIIll = (SoftButton) llIIlIIIIlIIIlI.nextElement();
                if (llIIlIIIIlIIIll.getType() == cK968.K[14] - 586648939 && llIIlIIIIlIIIll.getCommand() == null) {
                    llIIlIIIIlIIIll.setCommand((Command) llIIlIIIIIlllIl.elementAt(llIIlIIIIIlllII2));
                    llIIlIIIIIlllIl.removeElementAt(llIIlIIIIIlllII2);
                    llIIlIIIIIlllII2--;
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) == 0) {
                        break;
                    } else {
                        throw null;
                    }
                }
            }
            llIIlIIIIIlllII2++;
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        }
        Enumeration enumerationElements = llIIlIIIIIllllI.elements();
        while (enumerationElements.hasMoreElements()) {
            SoftButton llIIlIIIIlIIIII = (SoftButton) enumerationElements.nextElement();
            if (llIIlIIIIlIIIII.getType() == cK968.K[5] - 1168746790 && llIIlIIIIlIIIII.getPaintable() == null && llIIlIIIIlIIIII.getCommand() != null) {
                Enumeration enumerationElements2 = llIIlIIIIIllllI.elements();
                while (enumerationElements2.hasMoreElements()) {
                    SoftButton softButton2 = (SoftButton) enumerationElements2.nextElement();
                    if (softButton2.getType() == cK968.K[4] - 903688165 && softButton2.getPaintable() != null && softButton2.getCommand() == null) {
                        softButton2.setCommand(llIIlIIIIlIIIII.getCommand());
                        int i6 = cK968.K[1];
                        if (((i6 * (i6 + 1)) & 1) == 0) {
                            break;
                        } else {
                            throw null;
                        }
                    }
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
    }

    public void updateCommands(Vector llIIlIIIIllllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.d == null) {
            b();
        }
        Vector softButtons = DeviceFactory.getDevice().getSoftButtons();
        int llIIlIIIIlllIlI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        Enumeration enumerationElements = softButtons.elements();
        while (enumerationElements.hasMoreElements()) {
            SoftButton llIIlIIIlIIIIll = (SoftButton) enumerationElements.nextElement();
            if (llIIlIIIlIIIIll.getType() == (cK968.K[4] ^ 903688167)) {
                llIIlIIIlIIIIll.setCommand((Command) null);
                llIIlIIIIlllIlI++;
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (llIIlIIIIllllII != null) {
            Vector llIIlIIIIllllll = new Vector();
            int llIIlIIIIlllllI = ((cK968.K[4] + 520) ^ 94) - 903688624;
            while (llIIlIIIIlllllI < llIIlIIIIllllII.size()) {
                llIIlIIIIllllll.addElement(null);
                llIIlIIIIlllllI++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            Enumeration enumerationElements2 = llIIlIIIIllllII.elements();
            while (enumerationElements2.hasMoreElements()) {
                Command llIIlIIIlIIIIII = ((CommandUI) enumerationElements2.nextElement()).getCommand();
                int llIIlIIIlIIIIIl = cK968.K[14] - 586648940;
                while (llIIlIIIlIIIIIl < llIIlIIIIllllll.size()) {
                    if (llIIlIIIIllllll.elementAt(llIIlIIIlIIIIIl) == null) {
                        llIIlIIIIllllll.setElementAt(llIIlIIIlIIIIII, llIIlIIIlIIIIIl);
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) == 0) {
                            break;
                        } else {
                            throw null;
                        }
                    }
                    if (llIIlIIIlIIIIII.getPriority() < ((Command) llIIlIIIIllllll.elementAt(llIIlIIIlIIIIIl)).getPriority()) {
                        int llIIlIIIlIIIIlI = llIIlIIIIllllll.size() - (cK968.K[5] - 1168746790);
                        while (llIIlIIIlIIIIlI > llIIlIIIlIIIIIl) {
                            if (llIIlIIIIllllll.elementAt(llIIlIIIlIIIIlI - (cK968.K[4] - 903688165)) != null) {
                                llIIlIIIIllllll.setElementAt(llIIlIIIIllllll.elementAt(llIIlIIIlIIIIlI - (cK968.K[7] ^ 249687420)), llIIlIIIlIIIIlI);
                            }
                            llIIlIIIlIIIIlI--;
                            int i5 = cK968.K[1];
                            if (((i5 * (i5 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                    llIIlIIIlIIIIIl++;
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            if (llIIlIIIIllllll.size() <= llIIlIIIIlllIlI) {
                a(softButtons, llIIlIIIIllllll);
                return;
            }
            llIIlIIIIllllll.insertElementAt(CMD_MENU, ((cK968.K[12] ^ 401) + 864) ^ 1055414159);
            a(softButtons, llIIlIIIIllllll);
            while (this.d.size() > 0) {
                this.d.delete(((cK968.K[6] + 244) ^ 242) - 368121914);
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int llIIlIIIIlllllI2 = ((cK968.K[6] + 388) ^ 247) - 368122287;
            while (llIIlIIIIlllllI2 < llIIlIIIIllllll.size()) {
                this.e = llIIlIIIIllllll;
                this.d.append(((Command) llIIlIIIIllllll.elementAt(llIIlIIIIlllllI2)).getLabel(), (Image) null);
                llIIlIIIIlllllI2++;
                int i9 = cK968.K[1];
                if (((i9 * (i9 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
    }

    public void b() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.d = new List(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903645412), cK968.K[14] - 586648937);
        this.d.addCommand(a);
        this.d.addCommand(b);
        this.d.setCommandListener(this.g);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -8668;
        sArr[1] = 11371;
        sArr[2] = 26076;
        sArr[3] = -6049;
        sArr[4] = 9278;
        sArr[5] = -14314;
        sArr[6] = 19987;
        sArr[7] = 23124;
        sArr[8] = -8599;
        sArr[9] = -1831;
        sArr[10] = -23619;
        sArr[11] = 23186;
        sArr[12] = 24598;
        sArr[13] = -3521;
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
