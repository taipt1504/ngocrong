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

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/di.class */
public class di implements CommandListener {
    public static RecordStore a;
    public static DataInputStream c;
    public TextField s;
    public TextField t;
    public static ByteArrayOutputStream b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayInputStream f491b;
    public TextField u;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Command f492a;
    public TextField v;
    public static final int kg;
    private static int[] fM;
    public TextField w;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataOutputStream f493c;
    public TextField x;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static ChoiceGroup f494c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static ChoiceGroup f495a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Form f496a = new Form(Y.b("<\u001d\u0007Ộ\u001cE>Ể\u0018"));

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Command f497b;

    /* JADX WARN: Multi-variable type inference failed */
    public void commandAction(Command command, Displayable displayable) {
        int i;
        if (command == this.f492a) {
            if (f495a.isSelected((fM[2] ^ kg) ^ kg)) {
                i = (fM[2] ^ kg) ^ kg;
            } else {
                i = f495a.isSelected((fM[0] ^ kg) ^ kg) ? (fM[0] ^ kg) ^ kg : (fM[3] ^ kg) ^ kg;
            }
            E.f32A = (byte) i;
            E.aS = Integer.parseInt(this.u.getString().trim());
            E.aB = Integer.parseInt(this.s.getString().trim());
            E.aq = Integer.parseInt(this.w.getString().trim());
            E.f13p = (byte) (f494c.isSelected((fM[2] ^ kg) ^ kg) ? (fM[2] ^ kg) ^ kg : (fM[0] ^ kg) ^ kg);
            E.aQ = Integer.parseInt(this.x.getString().trim());
            E.aH = Integer.parseInt(this.t.getString().trim());
            E.av = Integer.parseInt(this.v.getString().trim());
            try {
                b = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(b);
                f493c = dataOutputStream;
                dataOutputStream.writeByte(E.f32A);
                f493c.writeInt(E.aS);
                f493c.writeInt(E.aB);
                f493c.writeInt(E.aq);
                f493c.writeByte(E.f13p);
                f493c.writeInt(E.aQ);
                f493c.writeInt(E.aH);
                f493c.writeInt(E.av);
                f493c.flush();
                f493c.close();
                b.flush();
                a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:1\u0007\t\u0007"), (fM[0] ^ kg) ^ kg);
                byte[] byteArray = b.toByteArray();
                b.close();
                if (a.getNumRecords() == 0) {
                    a.addRecord(byteArray, (fM[2] ^ kg) ^ kg, byteArray.length);
                } else {
                    a.setRecord((fM[0] ^ kg) ^ kg, byteArray, (fM[2] ^ kg) ^ kg, byteArray.length);
                }
                a.closeRecordStore();
            } catch (Exception e) {
            }
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
            C0075cu.b.e(Y.b("$ǅ\u001bG\u000b\u0085\u001bOŹỂ\u001aG\u001c\r\u0092\u0001\u0000U\r\u0093\u0006\u0002"), (fM[2] ^ kg) ^ kg);
        }
        if (command == this.f497b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean] */
    static {
        iK();
        E.f32A = fM[2];
        E.aS = fM[7];
        E.aB = fM[7];
        E.aq = fM[7];
        E.f13p = fM[0];
        E.aQ = fM[7];
        E.aH = fM[7];
        E.av = fM[0];
        try {
            a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:1\u0007\t\u0007"), (boolean) fM[0]);
            if (a.getNumRecords() != 0) {
                f491b = new ByteArrayInputStream(a.getRecord(fM[0]));
                c = new DataInputStream(f491b);
                E.f32A = c.readByte();
                E.aS = c.readInt();
                E.aB = c.readInt();
                E.aq = c.readInt();
                E.f13p = c.readByte();
                E.aQ = c.readInt();
                E.aH = c.readInt();
                E.av = c.readInt();
            }
            a.closeRecordStore();
        } catch (Exception e) {
        }
        kg = fM[8];
    }

    public di() {
        this.f496a.append(Y.b("⁊U,\u0012\u000e\u0003Rſễ\u0000N4ǘE\"\u0007ẍ"));
        Form form = this.f496a;
        int i = (fM[0] ^ kg) ^ kg;
        String[] strArr = new String[(fM[1] ^ kg) ^ kg];
        strArr[(fM[2] ^ kg) ^ kg] = Y.b("<Ớ\u001a");
        strArr[(fM[0] ^ kg) ^ kg] = Y.b("<\u001d\u000b\bH&\u001aẦH&ế");
        strArr[(fM[3] ^ kg) ^ kg] = Y.b("<\u001d\u000b\bH1\u001aẲ\u0001U)\u000e\t\u000b");
        ChoiceGroup choiceGroup = new ChoiceGroup((String) null, i, strArr, new Image[(fM[1] ^ kg) ^ kg]);
        f495a = choiceGroup;
        form.append(choiceGroup);
        Form form2 = this.f496a;
        TextField textField = new TextField(Y.b("+\u001dầG\u001bẴR'8U\u001dǗH\u0015\u001aẊR"), String.valueOf(E.aS), (fM[4] ^ kg) ^ kg, (fM[3] ^ kg) ^ kg);
        this.u = textField;
        form2.append(textField);
        Form form3 = this.f496a;
        TextField textField2 = new TextField(Y.b("+\u001dầG\u001bẴR$!U\u001dǗH\u0015\u001aẊR"), String.valueOf(E.aB), (fM[4] ^ kg) ^ kg, (fM[3] ^ kg) ^ kg);
        this.s = textField2;
        form3.append(textField2);
        Form form4 = this.f496a;
        TextField textField3 = new TextField(Y.b("*\u0000\b\u0001HŴở\u001aH\u0006\u000f\u0012H=R\u0002\u0001\u0019\u0002\u000e\u001b_"), String.valueOf(E.aq), (fM[4] ^ kg) ^ kg, (fM[3] ^ kg) ^ kg);
        this.w = textField3;
        form4.append(textField3);
        this.f496a.append(Y.b("⁊U,\u0012\u000e\u0003Rſễ\u0000NŷắE&Ẃ"));
        Form form5 = this.f496a;
        int i2 = (fM[0] ^ kg) ^ kg;
        String[] strArr2 = new String[(fM[3] ^ kg) ^ kg];
        strArr2[(fM[2] ^ kg) ^ kg] = Y.b("*Ộ\u001a");
        strArr2[(fM[0] ^ kg) ^ kg] = Y.b("<Ớ\u001a");
        ChoiceGroup choiceGroup2 = new ChoiceGroup((String) null, i2, strArr2, new Image[(fM[3] ^ kg) ^ kg]);
        f494c = choiceGroup2;
        form5.append(choiceGroup2);
        Form form6 = this.f496a;
        TextField textField4 = new TextField(Y.b("+\u001dầG\u001bẴR'8UſẠH\u0011ẟU"), String.valueOf(E.aQ), (fM[4] ^ kg) ^ kg, (fM[3] ^ kg) ^ kg);
        this.x = textField4;
        form6.append(textField4);
        Form form7 = this.f496a;
        TextField textField5 = new TextField(Y.b("+\u001dầG\u001bẴR$!UſẠH\u0011ẟU"), String.valueOf(E.aH), (fM[4] ^ kg) ^ kg, (fM[3] ^ kg) ^ kg);
        this.t = textField5;
        form7.append(textField5);
        Form form8 = this.f496a;
        TextField textField6 = new TextField(Y.b("+\u001dầG\u001bẴR;$UſẠH\u0011ẟU"), String.valueOf(E.av), (fM[3] ^ kg) ^ kg, (fM[3] ^ kg) ^ kg);
        this.v = textField6;
        form8.append(textField6);
        Form form9 = this.f496a;
        Command command = new Command(Y.b("$ǅ\u001b"), (fM[5] ^ kg) ^ kg, (fM[0] ^ kg) ^ kg);
        this.f492a = command;
        form9.addCommand(command);
        Form form10 = this.f496a;
        Command command2 = new Command(Y.b(" Ẓ\u0017"), (fM[6] ^ kg) ^ kg, (fM[0] ^ kg) ^ kg);
        this.f497b = command2;
        form10.addCommand(command2);
        this.f496a.setCommandListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void iJ() {
        f495a.setSelectedIndex(E.f32A, (fM[0] ^ kg) ^ kg);
        f494c.setSelectedIndex(E.f13p, (fM[0] ^ kg) ^ kg);
        Display.getDisplay(hero69.f545a).setCurrent(this.f496a);
    }

    private static void iK() {
        fM = new int[9];
        fM[0] = " ".length();
        fM[1] = "   ".length();
        fM[2] = (92 ^ 14) & ((203 ^ 153) ^ (-1));
        fM[3] = "  ".length();
        fM[4] = (-((-9427) & 16091)) & (-1025) & 8188;
        fM[5] = 154 ^ 158;
        fM[6] = 71 ^ 64;
        fM[7] = (-23575) & 24574;
        fM[8] = (-16687) & 574941614;
    }
}
