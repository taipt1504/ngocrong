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

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/dc.class */
public class dc implements CommandListener {
    public static ByteArrayOutputStream b;
    public static ChoiceGroup c;
    public TextField f;
    public TextField g;
    public static RecordStore a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Command f451b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataInputStream f452c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static ChoiceGroup f453a;
    public TextField h;
    public static final int ka;
    public TextField i;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayInputStream f454b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataOutputStream f455c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Command f456a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Form f457a;
    private static int[] fG;

    public dc() {
        Form form = new Form(Y.b("<\u001d\u0007Ộ\u001cE>Ể\u0018"));
        this.f457a = form;
        form.append(Y.b("⁊U/\u0012\u001c\nR \u0006X!\u0001\u000e"));
        Form form2 = this.f457a;
        int i = (fG[0] ^ ka) ^ ka;
        String[] strArr = new String[(fG[1] ^ ka) ^ ka];
        strArr[(fG[2] ^ ka) ^ ka] = Y.b("*Ộ\u001a");
        strArr[(fG[0] ^ ka) ^ ka] = Y.b("<Ớ\u001a");
        ChoiceGroup choiceGroup = new ChoiceGroup((String) null, i, strArr, new Image[(fG[1] ^ ka) ^ ka]);
        f453a = choiceGroup;
        form2.append(choiceGroup);
        this.f457a.append(Y.b("⁊U-\u000fỗEŢẶH:\b\u0001"));
        Form form3 = this.f457a;
        int i2 = (fG[0] ^ ka) ^ ka;
        String[] strArr2 = new String[(fG[1] ^ ka) ^ ka];
        strArr2[(fG[2] ^ ka) ^ ka] = Y.b("<\u001d\u000b\bH1\u001aẲ\u0001U)\u000e\t\u000b");
        strArr2[(fG[0] ^ ka) ^ ka] = Y.b("<\u001d\u000b\bH1\u001a\u009b\u0006\u0012N%\u0089\nR-ị\u001aN3\u001a\u0089");
        ChoiceGroup choiceGroup2 = new ChoiceGroup((String) null, i2, strArr2, new Image[(fG[1] ^ ka) ^ ka]);
        c = choiceGroup2;
        form3.append(choiceGroup2);
        Form form4 = this.f457a;
        TextField textField = new TextField(Y.b("/\u001cẳG\u0007\u0003\u0014U"), String.valueOf(E.ay), (fG[1] ^ ka) ^ ka, (fG[1] ^ ka) ^ ka);
        this.f = textField;
        form4.append(textField);
        Form form5 = this.f457a;
        TextField textField2 = new TextField(Y.b("8\u001d\u0094\u0013H\n\u0014\tR"), String.valueOf(E.aK), (fG[1] ^ ka) ^ ka, (fG[1] ^ ka) ^ ka);
        this.i = textField2;
        form5.append(textField2);
        Form form6 = this.f457a;
        TextField textField3 = new TextField(Y.b("/\u001cẳG\u0007\u000b"), String.valueOf(E.aG), (fG[1] ^ ka) ^ ka, (fG[1] ^ ka) ^ ka);
        this.h = textField3;
        form6.append(textField3);
        Form form7 = this.f457a;
        TextField textField4 = new TextField(Y.b("8\u001d\u0094\u0013H\n\u001cU"), String.valueOf(E.aA), (fG[1] ^ ka) ^ ka, (fG[1] ^ ka) ^ ka);
        this.g = textField4;
        form7.append(textField4);
        Form form8 = this.f457a;
        Command command = new Command(Y.b("$ǅ\u001b"), (fG[3] ^ ka) ^ ka, (fG[0] ^ ka) ^ ka);
        this.f456a = command;
        form8.addCommand(command);
        Form form9 = this.f457a;
        Command command2 = new Command(Y.b(" Ẓ\u0017"), (fG[4] ^ ka) ^ ka, (fG[0] ^ ka) ^ ka);
        this.f451b = command2;
        form9.addCommand(command2);
        this.f457a.setCommandListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ix() {
        f453a.setSelectedIndex(E.f15q, (fG[0] ^ ka) ^ ka);
        c.setSelectedIndex(E.f33B, (fG[0] ^ ka) ^ ka);
        Display.getDisplay(hero69.f545a).setCurrent(this.f457a);
    }

    private static void iy() {
        fG = new int[8];
        fG[0] = " ".length();
        fG[1] = "  ".length();
        fG[2] = (21 ^ 26) & ((3 ^ 12) ^ (-1));
        fG[3] = (((12 + 20) - (-100)) + 27) ^ (((86 + 27) - 92) + 134);
        fG[4] = 138 ^ 141;
        fG[5] = "   ".length();
        fG[6] = 79 ^ 81;
        fG[7] = (-((-159) & 18174)) & (-1) & 574942943;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void commandAction(Command command, Displayable displayable) {
        if (command == this.f456a) {
            E.f15q = (byte) (f453a.isSelected((fG[2] ^ ka) ^ ka) ? (fG[2] ^ ka) ^ ka : (fG[0] ^ ka) ^ ka);
            E.f33B = (byte) (c.isSelected((fG[2] ^ ka) ^ ka) ? (fG[2] ^ ka) ^ ka : (fG[0] ^ ka) ^ ka);
            E.ay = Integer.parseInt(this.f.getString().trim());
            E.aK = Integer.parseInt(this.i.getString().trim());
            E.aG = Integer.parseInt(this.h.getString().trim());
            E.aA = Integer.parseInt(this.g.getString().trim());
            try {
                b = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(b);
                f455c = dataOutputStream;
                dataOutputStream.writeByte(E.f15q);
                f455c.writeByte(E.f33B);
                f455c.writeInt(E.ay);
                f455c.writeInt(E.aK);
                f455c.writeInt(E.aG);
                f455c.writeInt(E.aA);
                f455c.flush();
                f455c.close();
                b.flush();
                a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001a\u001c\u001a!\t'\u0003\u0014"), (fG[0] ^ ka) ^ ka);
                byte[] byteArray = b.toByteArray();
                b.close();
                if (a.getNumRecords() == 0) {
                    a.addRecord(byteArray, (fG[2] ^ ka) ^ ka, byteArray.length);
                } else {
                    a.setRecord((fG[0] ^ ka) ^ ka, byteArray, (fG[2] ^ ka) ^ ka, byteArray.length);
                }
                a.closeRecordStore();
            } catch (Exception e) {
            }
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
            C0075cu.b.e(Y.b("$ǅ\u001bG\u000b\u0085\u001bOŹỂ\u001aG\u001c\r\u0092\u0001\u0000U\r\u0093\u0006\u0002"), (fG[2] ^ ka) ^ ka);
        }
        if (command == this.f451b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean] */
    static {
        iy();
        E.f15q = fG[0];
        E.f33B = fG[2];
        E.ay = fG[5];
        E.aK = fG[2];
        E.aG = fG[5];
        E.aA = fG[6];
        try {
            a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001a\u001c\u001a!\t'\u0003\u0014"), (boolean) fG[0]);
            if (a.getNumRecords() != 0) {
                f454b = new ByteArrayInputStream(a.getRecord(fG[0]));
                f452c = new DataInputStream(f454b);
                E.f15q = f452c.readByte();
                E.f33B = f452c.readByte();
                E.ay = f452c.readInt();
                E.aK = f452c.readInt();
                E.aG = f452c.readInt();
                E.aA = f452c.readInt();
            }
            a.closeRecordStore();
        } catch (Exception e) {
        }
        ka = fG[7];
    }
}
