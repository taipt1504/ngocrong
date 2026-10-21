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

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/dm.class */
public class dm implements CommandListener {
    public static ChoiceGroup a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Command f518a;
    public TextField E;
    public TextField F;
    public static DataOutputStream c;
    public static ByteArrayOutputStream b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Command f519b;
    public TextField G;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static RecordStore f520a;
    public TextField H;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Form f521a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataInputStream f522c;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayInputStream f523b;
    private static int[] fQ;
    public static final int kk;

    private static void iS() {
        fQ = new int[8];
        fQ[0] = " ".length();
        fQ[1] = "   ".length();
        fQ[2] = (66 ^ 114) & ((102 ^ 86) ^ (-1));
        fQ[3] = "  ".length();
        fQ[4] = (-(68 ^ 124)) & (-25665) & 30719;
        fQ[5] = (((138 + 103) - 135) + 51) ^ (((18 + 84) - (-41)) + 10);
        fQ[6] = 75 ^ 76;
        fQ[7] = (-((-129) & 5079)) & (-1) & 574929878;
    }

    public dm() {
        Form form = new Form(Y.b("<\u001d\u0007Ộ\u001cE>Ể\u0018"));
        this.f521a = form;
        form.append(Y.b("H⁗N7\u001a\n\n\u0016"));
        Form form2 = this.f521a;
        int i = (fQ[0] ^ kk) ^ kk;
        String[] strArr = new String[(fQ[1] ^ kk) ^ kk];
        strArr[(fQ[2] ^ kk) ^ kk] = Y.b("<Ớ\u001a");
        strArr[(fQ[0] ^ kk) ^ kk] = Y.b(" !:7");
        strArr[(fQ[3] ^ kk) ^ kk] = Y.b(";:-,]");
        ChoiceGroup choiceGroup = new ChoiceGroup((String) null, i, strArr, new Image[(fQ[1] ^ kk) ^ kk]);
        a = choiceGroup;
        form2.append(choiceGroup);
        Form form3 = this.f521a;
        TextField textField = new TextField(Y.b("!%T"), E.z, (fQ[4] ^ kk) ^ kk, (fQ[2] ^ kk) ^ kk);
        this.G = textField;
        form3.append(textField);
        Form form4 = this.f521a;
        TextField textField2 = new TextField(Y.b("8:<3R"), String.valueOf(E.aJ), (fQ[4] ^ kk) ^ kk, (fQ[2] ^ kk) ^ kk);
        this.E = textField2;
        form4.append(textField2);
        Form form5 = this.f521a;
        TextField textField3 = new TextField(Y.b("=&+5R"), E.u, (fQ[4] ^ kk) ^ kk, (fQ[2] ^ kk) ^ kk);
        this.H = textField3;
        form5.append(textField3);
        Form form6 = this.f521a;
        TextField textField4 = new TextField(Y.b("84=4?* +R"), E.C, (fQ[4] ^ kk) ^ kk, (fQ[2] ^ kk) ^ kk);
        this.F = textField4;
        form6.append(textField4);
        Form form7 = this.f521a;
        Command command = new Command(Y.b("$ǅ\u001b"), (fQ[5] ^ kk) ^ kk, (fQ[0] ^ kk) ^ kk);
        this.f518a = command;
        form7.addCommand(command);
        Form form8 = this.f521a;
        Command command2 = new Command(Y.b(" Ẓ\u0017"), (fQ[6] ^ kk) ^ kk, (fQ[0] ^ kk) ^ kk);
        this.f519b = command2;
        form8.addCommand(command2);
        this.f521a.setCommandListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void iT() {
        a.setSelectedIndex(E.j, (fQ[0] ^ kk) ^ kk);
        Display.getDisplay(hero69.f545a).setCurrent(this.f521a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void commandAction(Command command, Displayable displayable) {
        int i;
        if (command == this.f518a) {
            if (a.isSelected((fQ[2] ^ kk) ^ kk)) {
                i = (fQ[2] ^ kk) ^ kk;
            } else {
                i = a.isSelected((fQ[0] ^ kk) ^ kk) ? (fQ[0] ^ kk) ^ kk : (fQ[3] ^ kk) ^ kk;
            }
            E.j = (byte) i;
            E.z = this.G.getString().trim();
            E.aJ = Integer.parseInt(this.E.getString().trim());
            E.u = this.H.getString().trim();
            E.C = this.F.getString().trim();
            try {
                b = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(b);
                c = dataOutputStream;
                dataOutputStream.writeByte(E.j);
                c.writeUTF(E.z);
                c.writeInt(E.aJ);
                c.writeUTF(E.u);
                c.writeUTF(E.C);
                c.flush();
                c.close();
                b.flush();
                f520a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:\"\u001d\u0007\r\u0017"), (fQ[0] ^ kk) ^ kk);
                byte[] byteArray = b.toByteArray();
                b.close();
                if (f520a.getNumRecords() == 0) {
                    f520a.addRecord(byteArray, (fQ[2] ^ kk) ^ kk, byteArray.length);
                } else {
                    f520a.setRecord((fQ[0] ^ kk) ^ kk, byteArray, (fQ[2] ^ kk) ^ kk, byteArray.length);
                }
                f520a.closeRecordStore();
            } catch (Exception e) {
            }
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
        if (command == this.f519b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    static {
        iS();
        E.j = fQ[2];
        E.z = "";
        E.aJ = fQ[2];
        E.u = "";
        E.C = "";
        try {
            f520a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:\"\u001d\u0007\r\u0017"), (boolean) fQ[0]);
            if (f520a.getNumRecords() != 0) {
                f523b = new ByteArrayInputStream(f520a.getRecord(fQ[0]));
                f522c = new DataInputStream(f523b);
                E.j = f522c.readByte();
                E.z = f522c.readUTF();
                E.aJ = f522c.readInt();
                E.u = f522c.readUTF();
                E.C = f522c.readUTF();
            }
            f520a.closeRecordStore();
        } catch (Exception e) {
        }
        kk = fQ[7];
    }
}
