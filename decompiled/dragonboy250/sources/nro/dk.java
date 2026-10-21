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

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/dk.class */
public class dk implements CommandListener {
    public static RecordStore a;
    public Command b;
    public static final int ki;
    public static DataOutputStream c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Command f504a;
    public TextField A;
    public TextField B;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Form f505a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataInputStream f506c;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayOutputStream f507b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static ChoiceGroup f508c;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayInputStream f509b;
    private static int[] fO;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static ChoiceGroup f510a;

    public dk() {
        Form form = new Form(Y.b("<\u001d\u0007Ộ\u001cE>Ể\u0018"));
        this.f505a = form;
        form.append(Y.b("⁊U\"Ẫ\u000bEŢẼ"));
        Form form2 = this.f505a;
        int i = (fO[0] ^ ki) ^ ki;
        String[] strArr = new String[(fO[1] ^ ki) ^ ki];
        strArr[(fO[2] ^ ki) ^ ki] = Y.b("*\u0094\u0000GŸẶ");
        strArr[(fO[0] ^ ki) ^ ki] = Y.b(">ẜ\u001aGŸẶ");
        ChoiceGroup choiceGroup = new ChoiceGroup((String) null, i, strArr, new Image[(fO[1] ^ ki) ^ ki]);
        f510a = choiceGroup;
        form2.append(choiceGroup);
        Form form3 = this.f505a;
        TextField textField = new TextField(Y.b("!1N\u000e\u001c\u0000\u001fO\u0005\u0000ế\tH\u0007\u0093\u0001H\u001d\u0001Ố\u000bE\u0004Ẇ\u001cO"), E.s, (fO[3] ^ ki) ^ ki, (fO[2] ^ ki) ^ ki);
        this.A = textField;
        form3.append(textField);
        this.f505a.append(Y.b("⁊U,\u0086\u0006EŢẼH>\u0006\u000e"));
        Form form4 = this.f505a;
        int i2 = (fO[0] ^ ki) ^ ki;
        String[] strArr2 = new String[(fO[1] ^ ki) ^ ki];
        strArr2[(fO[2] ^ ki) ^ ki] = Y.b(" \u0095\u0000\u000fH1\u0000\u000e\u0006\u0012Nŷỏ\u001c");
        strArr2[(fO[0] ^ ki) ^ ki] = Y.b(" \u0095\u0000\u000fH1\u0000\u000e\u0006\u0012N$\u009a\u000bR7H¡N3\u001aẴ\u001c\b");
        ChoiceGroup choiceGroup2 = new ChoiceGroup((String) null, i2, strArr2, new Image[(fO[1] ^ ki) ^ ki]);
        f508c = choiceGroup2;
        form4.append(choiceGroup2);
        Form form5 = this.f505a;
        TextField textField2 = new TextField(Y.b("*\u0094\u0000GŹẶR\u0004\u0000\u001cN\u000f\u0088\u000b\u001aO\u001c\u0007\u000f\t\u000fE\u0011\u009d\u0006U6G\u009cE\u0006\u001dẹ\u001b\t]"), String.valueOf(E.aR), (fO[3] ^ ki) ^ ki, (fO[1] ^ ki) ^ ki);
        this.B = textField2;
        form5.append(textField2);
        Form form6 = this.f505a;
        Command command = new Command(Y.b("$ǅ\u001b"), (fO[4] ^ ki) ^ ki, (fO[0] ^ ki) ^ ki);
        this.f504a = command;
        form6.addCommand(command);
        Form form7 = this.f505a;
        Command command2 = new Command(Y.b(" Ẓ\u0017"), (fO[5] ^ ki) ^ ki, (fO[0] ^ ki) ^ ki);
        this.b = command2;
        form7.addCommand(command2);
        this.f505a.setCommandListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void iN() {
        f510a.setSelectedIndex(E.i, (fO[0] ^ ki) ^ ki);
        f508c.setSelectedIndex(E.l, (fO[0] ^ ki) ^ ki);
        Display.getDisplay(hero69.f545a).setCurrent(this.f505a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean] */
    static {
        iO();
        E.i = fO[2];
        E.s = Y.b("ZG[");
        E.l = fO[2];
        E.aR = fO[6];
        try {
            a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:4\u0006\u0004\u0001\u000b\u0015!\u0011\u0017\u0002"), (boolean) fO[0]);
            if (a.getNumRecords() != 0) {
                f509b = new ByteArrayInputStream(a.getRecord(fO[0]));
                f506c = new DataInputStream(f509b);
                E.i = f506c.readByte();
                E.s = f506c.readUTF();
                E.l = f506c.readByte();
                E.aR = f506c.readInt();
            }
            a.closeRecordStore();
        } catch (Exception e) {
        }
        ki = fO[7];
    }

    private static void iO() {
        fO = new int[8];
        fO[0] = " ".length();
        fO[1] = "  ".length();
        fO[2] = (59 ^ 14) & ((156 ^ 169) ^ (-1));
        fO[3] = (-35) & 5034;
        fO[4] = (((56 + 132) - 173) + 123) ^ (((127 + 34) - 94) + 75);
        fO[5] = (198 ^ 152) ^ (62 ^ 103);
        fO[6] = (75 ^ 98) ^ (116 ^ 91);
        fO[7] = (-4387) & 574929314;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void commandAction(Command command, Displayable displayable) {
        if (command == this.f504a) {
            E.i = (byte) (f510a.isSelected((fO[2] ^ ki) ^ ki) ? (fO[2] ^ ki) ^ ki : (fO[0] ^ ki) ^ ki);
            E.s = this.A.getString().trim();
            E.l = (byte) (f508c.isSelected((fO[2] ^ ki) ^ ki) ? (fO[2] ^ ki) ^ ki : (fO[0] ^ ki) ^ ki);
            E.aR = Integer.parseInt(this.B.getString().trim());
            try {
                f507b = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(f507b);
                c = dataOutputStream;
                dataOutputStream.writeByte(E.i);
                c.writeUTF(E.s);
                c.writeByte(E.l);
                c.writeInt(E.aR);
                c.flush();
                c.close();
                f507b.flush();
                a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:4\u0006\u0004\u0001\u000b\u0015!\u0011\u0017\u0002"), (fO[0] ^ ki) ^ ki);
                byte[] byteArray = f507b.toByteArray();
                f507b.close();
                if (a.getNumRecords() == 0) {
                    a.addRecord(byteArray, (fO[2] ^ ki) ^ ki, byteArray.length);
                } else {
                    a.setRecord((fO[0] ^ ki) ^ ki, byteArray, (fO[2] ^ ki) ^ ki, byteArray.length);
                }
                a.closeRecordStore();
            } catch (Exception e) {
            }
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
            C0075cu.b.e(Y.b("$ǅ\u001bG\u000b\u0085\u001bOŹỂ\u001aG\u001c\r\u0092\u0001\u0000U\r\u0093\u0006\u0002"), (fO[2] ^ ki) ^ ki);
        }
        if (command == this.b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }
}
