package nro;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextField;
import javax.microedition.rms.RecordStore;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/dj.class */
public class dj implements CommandListener {
    public TextField y;
    public static ByteArrayOutputStream b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Command f498b;
    public static DataInputStream c;
    public Command a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayInputStream f499b;
    private static int[] fN;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static ChoiceGroup f500a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static RecordStore f501a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Form f502a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataOutputStream f503c;
    public static final int kh;
    public TextField z;

    private static void iL() {
        fN = new int[7];
        fN[0] = " ".length();
        fN[1] = "  ".length();
        fN[2] = " ".length() & (" ".length() ^ (-" ".length()));
        fN[3] = (-2167) & 7166;
        fN[4] = (((60 + 23) - 2) + 106) ^ (((158 + 180) - 225) + 78);
        fN[5] = 60 ^ 59;
        fN[6] = (-((-15621) & 32637)) & (-5381) & 574947324;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void iM() {
        f500a.setSelectedIndex(E.a, (fN[0] ^ kh) ^ kh);
        Display.getDisplay(hero69.f545a).setCurrent(this.f502a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    static {
        iL();
        E.a = fN[0];
        E.B = Y.b("\u0000\u0001\u001a\u0017\u001b_]@\u0006\u0007\u0001J\u000b\n\u001c\u001b\u001a\u001a\u0002\u000b\r\u0017_\u000b\r\u0013\u000f\u0012\u0004\u0011_\u001d\u001c\u0011\fI\u000e\f\u0000\n\n\u0014\u001d\u0002\u0001\n\\\f\u0007\u0018");
        E.q = "";
        try {
            f501a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:1\u0000\u0006\u0001\u001c\b\u0004\t\u0017\u001d"), (boolean) fN[0]);
            if (f501a.getNumRecords() != 0) {
                f499b = new ByteArrayInputStream(f501a.getRecord(fN[0]));
                c = new DataInputStream(f499b);
                E.a = c.readByte();
                E.B = c.readUTF();
                E.q = c.readUTF();
            }
            f501a.closeRecordStore();
        } catch (Exception e) {
        }
        kh = fN[6];
    }

    public dj() {
        Form form = new Form(Y.b("<\u001d\u0007Ộ\u001cE>Ể\u0018"));
        this.f502a = form;
        form.append(Y.b("⁊Už\u000eẩ\u0010R$\u0000\u001cậ\tH1ẙO0\u0014"));
        Form form2 = this.f502a;
        int i = (fN[0] ^ kh) ^ kh;
        String[] strArr = new String[(fN[1] ^ kh) ^ kh];
        strArr[(fN[2] ^ kh) ^ kh] = Y.b("*Ộ\u001a");
        strArr[(fN[0] ^ kh) ^ kh] = Y.b("<Ớ\u001a");
        ChoiceGroup choiceGroup = new ChoiceGroup((String) null, i, strArr, new Image[(fN[1] ^ kh) ^ kh]);
        f500a = choiceGroup;
        form2.append(choiceGroup);
        Form form3 = this.f502a;
        TextField textField = new TextField(Y.b(".<<\"*$!*H <+R"), E.B, (fN[3] ^ kh) ^ kh, (fN[2] ^ kh) ^ kh);
        this.z = textField;
        form3.append(textField);
        Form form4 = this.f502a;
        TextField textField2 = new TextField(Y.b("=\u0006\u000b\u0015!!H"), E.q, (fN[3] ^ kh) ^ kh, (fN[2] ^ kh) ^ kh);
        this.y = textField2;
        form4.append(textField2);
        Form form5 = this.f502a;
        Command command = new Command(Y.b("$ǅ\u001b"), (fN[4] ^ kh) ^ kh, (fN[0] ^ kh) ^ kh);
        this.a = command;
        form5.addCommand(command);
        Form form6 = this.f502a;
        Command command2 = new Command(Y.b(" Ẓ\u0017"), (fN[5] ^ kh) ^ kh, (fN[0] ^ kh) ^ kh);
        this.f498b = command2;
        form6.addCommand(command2);
        this.f502a.setCommandListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void commandAction(Command command, Displayable displayable) {
        if (command == this.a) {
            E.a = (byte) (f500a.isSelected((fN[2] ^ kh) ^ kh) ? (fN[2] ^ kh) ^ kh : (fN[0] ^ kh) ^ kh);
            E.B = this.z.getString().trim();
            E.q = this.y.getString().trim();
            try {
                b = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(b);
                f503c = dataOutputStream;
                dataOutputStream.writeByte(E.a);
                f503c.writeUTF(E.B);
                f503c.writeUTF(E.q);
                f503c.flush();
                f503c.close();
                b.flush();
                f501a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:1\u0000\u0006\u0001\u001c\b\u0004\t\u0017\u001d"), (fN[0] ^ kh) ^ kh);
                byte[] byteArray = b.toByteArray();
                b.close();
                if (f501a.getNumRecords() == 0) {
                    f501a.addRecord(byteArray, (fN[2] ^ kh) ^ kh, byteArray.length);
                } else {
                    f501a.setRecord((fN[0] ^ kh) ^ kh, byteArray, (fN[2] ^ kh) ^ kh, byteArray.length);
                }
                f501a.closeRecordStore();
            } catch (Exception e) {
            }
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
            C0075cu.b.e(Y.b("$ǅ\u001bG\u000b\u0085\u001bOŹỂ\u001aG\u001c\r\u0092\u0001\u0000U\r\u0093\u0006\u0002"), (fN[2] ^ kh) ^ kh);
        }
        if (command == this.f498b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }
}
