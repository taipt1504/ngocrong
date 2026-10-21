package org.microemu.app.launcher;

import emu.cK968;
import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.List;
import javax.microedition.midlet.MIDlet;
import org.microemu.MIDletEntry;
import org.microemu.app.CommonInterface;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/launcher/Launcher.class */
public class Launcher extends MIDlet implements CommandListener {
    public static /* synthetic */ String midletSuiteName;
    public static /* synthetic */ Vector midletEntries;
    public /* synthetic */ CommonInterface common;
    public /* synthetic */ MIDlet currentMIDlet = null;
    public /* synthetic */ List menuList;
    public static final /* synthetic */ Command CMD_LAUNCH;
    public static final /* synthetic */ String NOMIDLETS;
    private static short[] fD = new short[25];

    public static void addMIDletEntry(MIDletEntry lIlIIllllIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            midletEntries.addElement(lIlIIllllIIlllI);
        }
    }

    public static void setSuiteName(String lIlIIllllIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            midletSuiteName = lIlIIllllIlIIIl;
        }
    }

    static {
        mS_i0(fD);
        NOMIDLETS = mS(0, 12, 43108);
        CMD_LAUNCH = new Command(mS(12, 5, 43675), 8, 0);
        midletSuiteName = null;
        midletEntries = new Vector();
    }

    public String getSuiteName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return midletSuiteName;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Launcher(CommonInterface lIlIIllllIlIllI) {
        this.common = lIlIIllllIlIllI;
    }

    public static void removeMIDletEntries() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            midletEntries.removeAllElements();
        }
    }

    public MIDlet getCurrentMIDlet() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.currentMIDlet;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.midlet.MIDlet
    public void destroyApp(boolean z) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // javax.microedition.midlet.MIDlet
    public void pauseApp() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // javax.microedition.midlet.MIDlet
    public void startApp() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.menuList = new List(mS(((cK968.K[11] + 249) ^ 885) - 790947318, cK968.K[4] ^ 903688174, ((cK968.K[4] + 520) ^ 94) - 903644707), cK968.K[14] - 586648937);
        this.menuList.addCommand(CMD_LAUNCH);
        this.menuList.setCommandListener(this);
        if (midletEntries.size() == 0) {
            this.menuList.append(mS(cK968.K[5] - 1168746791, cK968.K[4] - 903688154, cK968.K[7] ^ 249644313), (Image) null);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            int lIlIIlllIllIlIl = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
            while (lIlIIlllIllIlIl < midletEntries.size()) {
                this.menuList.append(((MIDletEntry) midletEntries.elementAt(lIlIIlllIllIlIl)).getName(), (Image) null);
                lIlIIlllIllIlIl++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        Display.getDisplay(this).setCurrent(this.menuList);
    }

    public MIDletEntry getSelectedMidletEntry() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.menuList == null) {
            return null;
        }
        int lIlIIllllIIIlll = this.menuList.getSelectedIndex();
        if (this.menuList.getString(lIlIIllllIIIlll).equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688170, ((cK968.K[4] + 520) ^ 94) - 903645516))) {
            return null;
        }
        return (MIDletEntry) midletEntries.elementAt(lIlIIllllIIIlll);
    }

    public void setCurrentMIDlet(MIDlet lIlIIllllIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.currentMIDlet = lIlIIllllIIIIII;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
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
    @Override // javax.microedition.lcdui.CommandListener
    public void commandAction(Command lIlIIlllIllIIII, Displayable lIlIIlllIlIllll) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlIIlllIlIllll == this.menuList) {
            if ((lIlIIlllIllIIII == List.SELECT_COMMAND || lIlIIlllIllIIII == CMD_LAUNCH) && getSelectedMidletEntry() != null) {
                this.common.initMIDlet(((cK968.K[11] + 249) ^ 885) - 790947334);
            }
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 11809;
        sArr[1] = 13418;
        sArr[2] = 11753;
        sArr[3] = 92;
        sArr[4] = 23663;
        sArr[5] = -30642;
        sArr[6] = 30275;
        sArr[7] = 25212;
        sArr[8] = 24170;
        sArr[9] = 24795;
        sArr[10] = 19391;
        sArr[11] = -5485;
        sArr[12] = -18437;
        sArr[13] = -30221;
        sArr[14] = -24232;
        sArr[15] = -172;
        sArr[16] = -12689;
        sArr[17] = 21572;
        sArr[18] = 11748;
        sArr[19] = -1975;
        sArr[20] = 5194;
        sArr[21] = 26718;
        sArr[22] = -23011;
        sArr[23] = -1448;
        sArr[24] = 13982;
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
