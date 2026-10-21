package javax.microedition.lcdui;

import emu.cK968;
import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.CommandUI;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/Command.class */
public class Command {
    public /* synthetic */ Command itemCommand;
    public /* synthetic */ Item focusedItem;
    public /* synthetic */ CommandUI ui;
    public /* synthetic */ String label;
    public /* synthetic */ int priority;
    public /* synthetic */ Command originalCommand;
    public /* synthetic */ int commandType;
    public static final /* synthetic */ int HELP = 5;
    public static final /* synthetic */ int STOP = 6;
    public static final /* synthetic */ int OK = 4;
    public static final /* synthetic */ int BACK = 2;
    public static final /* synthetic */ int CANCEL = 3;
    public static final /* synthetic */ int SCREEN = 1;
    public static final /* synthetic */ int EXIT = 7;
    public static final /* synthetic */ int ITEM = 8;

    public String getLabel() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.label;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [boolean, int] */
    public boolean isRegularCommand() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.originalCommand != null) {
            return cK968.K[4] ^ 903688166;
        }
        ?? r0 = ((cK968.K[11] + 249) ^ 885) - 790947334;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return r0;
    }

    public int getPriority() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.priority;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Command getItemCommand(Item lIlIlllIllIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!isRegularCommand()) {
            throw new IllegalStateException();
        }
        if (lIlIlllIllIIlII == null) {
            throw new NullPointerException();
        }
        if (this.itemCommand == null) {
            this.itemCommand = new Command(getLabel(), ((cK968.K[11] + 249) ^ 885) - 790947327, getPriority());
            this.itemCommand.originalCommand = this;
        }
        this.itemCommand.focusedItem = lIlIlllIllIIlII;
        return this.itemCommand;
    }

    public Command(String lIlIllllIIlIIII, int lIlIllllIIIllll, int lIlIllllIIIlllI) {
        this.label = lIlIllllIIlIIII;
        this.commandType = lIlIllllIIIllll;
        this.priority = lIlIllllIIIlllI;
        this.ui = DeviceFactory.getDevice().getUIFactory().createCommandUI(this);
    }

    public Item getFocusedItem() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (isRegularCommand()) {
            throw new IllegalStateException();
        }
        return this.focusedItem;
    }

    public Command getOriginalCommand() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (isRegularCommand()) {
            throw new IllegalStateException();
        }
        return this.originalCommand;
    }

    public int getCommandType() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.commandType;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public String getLongLabel() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.label;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setImage(Image lIlIlllIllIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.ui.setImage(lIlIlllIllIllIl);
        }
    }

    public Command(String lIlIllllIIIIlII, String lIlIllllIIIIIll, int lIlIlllIllllllI, int lIlIllllIIIIIIl) {
        this(lIlIllllIIIIlII, lIlIlllIllllllI, lIlIllllIIIIIIl);
    }
}
