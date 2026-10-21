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

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/dl.class */
public class dl implements CommandListener {
    public static RecordStore a;
    public TextField C;
    public static ChoiceGroup c;
    public TextField D;
    private static int[] fP;
    public static final int kj;
    public static ByteArrayOutputStream b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static ChoiceGroup f511a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Form f512a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataOutputStream f513c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataInputStream f514c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Command f515a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayInputStream f516b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Command f517b;

    private static void iP() {
        fP = new int[8];
        fP[0] = " ".length();
        fP[1] = "   ".length();
        fP[2] = (124 ^ 85) & ((33 ^ 8) ^ (-1));
        fP[3] = "  ".length();
        fP[4] = (-2130) & 7129;
        fP[5] = 134 ^ 130;
        fP[6] = (((77 + 135) - 47) + 15) ^ (((16 + 77) - (-47)) + 39);
        fP[7] = (-18203) & 574943130;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    static {
        iP();
        E.f = fP[2];
        E.m = fP[2];
        E.A = Y.b("_CUVP]I^PLUVQU");
        E.x = Y.b("[A\\\\[QAT[AZ\\[QG");
        try {
            a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:\"\u0006\u000b\u001e'\u0013\r\b"), (boolean) fP[0]);
            if (a.getNumRecords() != 0) {
                f516b = new ByteArrayInputStream(a.getRecord(fP[0]));
                f514c = new DataInputStream(f516b);
                E.f = f514c.readByte();
                E.m = f514c.readByte();
                E.A = f514c.readUTF();
                E.x = f514c.readUTF();
            }
            a.closeRecordStore();
        } catch (Exception e) {
        }
        kj = fP[7];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void iQ() {
        f511a.setSelectedIndex(E.f, (fP[0] ^ kj) ^ kj);
        c.setSelectedIndex(E.m, (fP[0] ^ kj) ^ kj);
        this.D.setString(E.A);
        this.C.setString(E.x);
        Display.getDisplay(hero69.f545a).setCurrent(this.f512a);
    }

    public dl() {
        Form form = new Form(Y.b("<\u001d\u0007Ộ\u001cE>Ể\u0018"));
        this.f512a = form;
        form.append(Y.b("⁊U/\u0012\u001c\nR!\u0000Ể\u001a"));
        Form form2 = this.f512a;
        int i = (fP[0] ^ kj) ^ kj;
        String[] strArr = new String[(fP[1] ^ kj) ^ kj];
        strArr[(fP[2] ^ kj) ^ kj] = Y.b("+\u001dỏ\u001eH'ẫ");
        strArr[(fP[0] ^ kj) ^ kj] = Y.b(",Ế\r\u000fH&\u001a\u001a\u0011Ặ\u0000");
        strArr[(fP[3] ^ kj) ^ kj] = Y.b(")_");
        ChoiceGroup choiceGroup = new ChoiceGroup((String) null, i, strArr, new Image[(fP[1] ^ kj) ^ kj]);
        f511a = choiceGroup;
        form2.append(choiceGroup);
        this.f512a.append(Y.b("⁊U-\u000fỗEŢẶH;\u0006Ố\u001c"));
        Form form3 = this.f512a;
        int i2 = (fP[0] ^ kj) ^ kj;
        String[] strArr2 = new String[(fP[3] ^ kj) ^ kj];
        strArr2[(fP[2] ^ kj) ^ kj] = Y.b("<Ố\u001aG+Ệ");
        strArr2[(fP[0] ^ kj) ^ kj] = Y.b("!1N.\u001c\u0000\u001f");
        ChoiceGroup choiceGroup2 = new ChoiceGroup((String) null, i2, strArr2, new Image[(fP[3] ^ kj) ^ kj]);
        c = choiceGroup2;
        form3.append(choiceGroup2);
        Form form4 = this.f512a;
        TextField textField = new TextField(Y.b("!1N\u000e\u001c\u0000\u001fO\u0006\u001dộ\u0013R"), E.A, (fP[4] ^ kj) ^ kj, (fP[2] ^ kj) ^ kj);
        this.D = textField;
        form4.append(textField);
        Form form5 = this.f512a;
        TextField textField2 = new TextField(Y.b("!1N\u000e\u001c\u0000\u001fO\u0003\u001d\u009a\t\u000fE\u001c\u0007ở\u0001T"), E.x, (fP[4] ^ kj) ^ kj, (fP[2] ^ kj) ^ kj);
        this.C = textField2;
        form5.append(textField2);
        Form form6 = this.f512a;
        Command command = new Command(Y.b("$ǅ\u001b"), (fP[5] ^ kj) ^ kj, (fP[0] ^ kj) ^ kj);
        this.f515a = command;
        form6.addCommand(command);
        Form form7 = this.f512a;
        Command command2 = new Command(Y.b(" Ẓ\u0017"), (fP[6] ^ kj) ^ kj, (fP[0] ^ kj) ^ kj);
        this.f517b = command2;
        form7.addCommand(command2);
        this.f512a.setCommandListener(this);
    }

    public void commandAction(Command command, Displayable displayable) {
        if (command == this.f515a) {
            E.f = (byte) f511a.getSelectedIndex();
            E.m = (byte) c.getSelectedIndex();
            E.A = this.D.getString().trim();
            E.x = this.C.getString().trim();
            iR();
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
            C0075cu.b.e(Y.b("$ǅ\u001bG\u000b\u0085\u001bOŹỂ\u001aG\u001c\r\u0092\u0001\u0000U\r\u0093\u0006\u0002"), (fP[2] ^ kj) ^ kj);
        }
        if (command == this.f517b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void iR() {
        try {
            b = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(b);
            f513c = dataOutputStream;
            dataOutputStream.writeByte(E.f);
            f513c.writeByte(E.m);
            f513c.writeUTF(E.A);
            f513c.writeUTF(E.x);
            f513c.flush();
            f513c.close();
            b.flush();
            a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:\"\u0006\u000b\u001e'\u0013\r\b"), (fP[0] ^ kj) ^ kj);
            byte[] byteArray = b.toByteArray();
            b.close();
            if (a.getNumRecords() == 0) {
                a.addRecord(byteArray, (fP[2] ^ kj) ^ kj, byteArray.length);
            } else {
                a.setRecord((fP[0] ^ kj) ^ kj, byteArray, (fP[2] ^ kj) ^ kj, byteArray.length);
            }
            a.closeRecordStore();
        } catch (Exception e) {
        }
    }
}
