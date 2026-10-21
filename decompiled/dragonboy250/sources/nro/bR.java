package nro;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.TextBox;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bR.class */
public final class bR implements CommandListener {
    public final TextBox a;
    public C0022av i;
    private static int[] dk;
    public static final int fW;

    /* JADX WARN: Multi-variable type inference failed */
    public final void commandAction(Command command, Displayable displayable) {
        int i = (dk[0] ^ fW) ^ fW;
        if (command.getLabel().equals(aM.dQ)) {
            this.i.t(this.a.getString());
            if (!this.a.getString().equals("")) {
                i = (dk[1] ^ fW) ^ fW;
            }
        }
        AbstractRunnableC0046bs.a(hero69.f545a);
        C0073cs.f357a.setFullScreenMode((dk[1] ^ fW) ^ fW);
        this.i.bh = (dk[1] ^ fW) ^ fW;
        if (i == 0) {
            C0098u.Z();
        }
    }

    static {
        fZ();
        fW = dk[2];
    }

    private static void fZ() {
        dk = new int[3];
        dk[0] = ((222 ^ 158) ^ (47 ^ 125)) & (((29 ^ 112) ^ (((49 + 34) - 69) + 113)) ^ (-" ".length()));
        dk[1] = " ".length();
        dk[2] = (-1649) & 574926576;
    }

    public bR(C0022av c0022av, TextBox textBox) {
        this.i = c0022av;
        this.a = textBox;
    }
}
