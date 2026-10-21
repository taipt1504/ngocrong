package nro;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.TextField;
import javax.microedition.rms.RecordStore;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/dn.class */
public class dn implements CommandListener {
    public static ByteArrayInputStream b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Command f524b;
    private static int[] fR;
    public TextField I;
    public Command a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayOutputStream f525b;
    public Command c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataInputStream f526c;
    public static final int kl;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataOutputStream f528c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static RecordStore f529a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Form f527a = new Form(Y.b("<\u001d\u0084\nH6\u0017\u001d\u001e\u0010\u001c"));
    public TextField K = new TextField(Y.b("&4#\"R"), "", (fR[0] ^ kl) ^ kl, (fR[1] ^ kl) ^ kl);
    public TextField L = new TextField(Y.b("!%T"), "", (fR[2] ^ kl) ^ kl, (fR[1] ^ kl) ^ kl);
    public TextField J = new TextField(Y.b("8:<3R"), "", (fR[3] ^ kl) ^ kl, (fR[4] ^ kl) ^ kl);

    public final void iU() {
        Display.getDisplay(hero69.f545a).setCurrent(this.f527a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    static {
        iV();
        E.o = Y.b(">ĜN\u0013\u001aẀR^R\u0011\u001c\u0006\u000f\n\u001c^F\u0001\u000b\u0006\u0005\n\u0010\u0006F\u0016\u0001\nRTF[\\@TWRUH_DEBW");
        try {
            f529a = RecordStore.openRecordStore(Y.b("$\u001c\u001d\u001376\u0017\u001d\u001e\u0010\u001c"), (boolean) fR[6]);
            if (f529a.getNumRecords() != 0) {
                b = new ByteArrayInputStream(f529a.getRecord(fR[6]));
                f526c = new DataInputStream(b);
                E.o = f526c.readUTF();
            }
            f529a.closeRecordStore();
        } catch (Exception e) {
        }
        kl = fR[9];
    }

    public void commandAction(Command command, Displayable displayable) {
        if (command == this.a) {
            String strTrim = this.K.getString().trim();
            String strTrim2 = this.L.getString().trim();
            String strTrim3 = this.J.getString().trim();
            if (strTrim.length() > 0 && strTrim2.length() > 0 && strTrim3.length() > 0) {
                Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
                new cX(strTrim, strTrim2, strTrim3).start();
            }
        }
        if (command == this.f524b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }

    private static void iV() {
        fR = new int[10];
        fR[0] = 183 ^ 133;
        fR[1] = ((199 ^ 128) ^ (70 ^ 63)) & (((152 ^ 194) ^ (69 ^ 33)) ^ (-" ".length()));
        fR[2] = (163 ^ 133) ^ (202 ^ 136);
        fR[3] = (220 ^ 133) ^ (26 ^ 73);
        fR[4] = "  ".length();
        fR[5] = (((129 + 92) - 171) + 109) ^ (((104 + 81) - 116) + 86);
        fR[6] = " ".length();
        fR[7] = -" ".length();
        fR[8] = 104 ^ 68;
        fR[9] = (-5202) & 574930129;
    }

    public static int a(String str, String str2) {
        int i = (fR[7] ^ kl) ^ kl;
        int i2 = (fR[1] ^ kl) ^ kl;
        while (true) {
            int iIndexOf = str.indexOf(str2, i2);
            if (iIndexOf == ((fR[7] ^ kl) ^ kl)) {
                return i;
            }
            i = iIndexOf;
            i2 = iIndexOf + ((fR[6] ^ kl) ^ kl);
        }
    }

    public static String g(String str) {
        int i;
        if (str == null || str.length() == 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i2 = (fR[1] ^ kl) ^ kl;
        while (true) {
            i = i2;
            int iIndexOf = str.indexOf((fR[8] ^ kl) ^ kl, i);
            if (iIndexOf == ((fR[7] ^ kl) ^ kl)) {
                break;
            }
            String strTrim = str.substring(i, iIndexOf).trim();
            if (strTrim.length() > 0) {
                if (stringBuffer.length() > 0) {
                    stringBuffer.append(Y.b("D"));
                }
                stringBuffer.append(strTrim);
                if (!strTrim.endsWith(Y.b("RETWRU"))) {
                    stringBuffer.append(Y.b("RETWRU"));
                }
            }
            i2 = iIndexOf + ((fR[6] ^ kl) ^ kl);
        }
        String strTrim2 = str.substring(i).trim();
        if (strTrim2.length() > 0) {
            if (stringBuffer.length() > 0) {
                stringBuffer.append(Y.b("D"));
            }
            stringBuffer.append(strTrim2);
            if (!strTrim2.endsWith(Y.b("RETWRU"))) {
                stringBuffer.append(Y.b("RETWRU"));
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m250a(String str, String str2) {
        String strB = Y.b("DEBW");
        int iA = a(str, strB);
        if (iA == ((fR[7] ^ kl) ^ kl)) {
            return new StringBuffer().append(str).append(Y.b("D")).append(str2).toString();
        }
        return new StringBuffer().append(str.substring((fR[1] ^ kl) ^ kl, iA)).append(Y.b("D")).append(str2).append(strB).toString();
    }

    public static String b(String str, String str2) {
        if (str == null || str2 == null || str2.length() == 0) {
            return str;
        }
        String strB = Y.b("DEBW");
        int iA = a(str, strB);
        String strG = g(str2);
        if (iA == ((fR[7] ^ kl) ^ kl)) {
            return new StringBuffer().append(str).append(Y.b("D")).append(strG).toString();
        }
        String strSubstring = str.substring((fR[1] ^ kl) ^ kl, iA);
        return new StringBuffer().append(strSubstring).append((strSubstring.endsWith(Y.b("D")) || strG.startsWith(Y.b("D"))) ? "" : Y.b("D")).append(strG).append(strB).toString();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static int m251b(String str, String str2) {
        int i = (fR[7] ^ kl) ^ kl;
        int i2 = (fR[1] ^ kl) ^ kl;
        while (true) {
            int iIndexOf = str.indexOf(str2, i2);
            if (iIndexOf == ((fR[7] ^ kl) ^ kl)) {
                return i;
            }
            i = iIndexOf;
            i2 = iIndexOf + ((fR[6] ^ kl) ^ kl);
        }
    }

    public dn() {
        this.f527a.append(this.K);
        this.f527a.append(this.L);
        this.f527a.append(this.J);
        Form form = this.f527a;
        Command command = new Command(Y.b("<\u001d\u0084\n"), (fR[5] ^ kl) ^ kl, (fR[6] ^ kl) ^ kl);
        this.a = command;
        form.addCommand(command);
        Form form2 = this.f527a;
        Command command2 = new Command(Y.b("<\u001d\u0001\u0086\u001c"), (fR[4] ^ kl) ^ kl, (fR[6] ^ kl) ^ kl);
        this.f524b = command2;
        form2.addCommand(command2);
        this.f527a.setCommandListener(this);
    }
}
