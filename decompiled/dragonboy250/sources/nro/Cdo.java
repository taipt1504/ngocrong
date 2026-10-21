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
import javax.microedition.rms.RecordStore;

/* JADX INFO: renamed from: nro.do, reason: invalid class name */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/do.class */
public class Cdo implements CommandListener {
    private static int[] fS;
    public static ByteArrayOutputStream b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayInputStream f530b;
    public static final int km;
    public Command a;
    public static DataInputStream c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static RecordStore f531a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Form f532a = new Form(Y.b("<\u001d\u0007Ộ\u001cE>Ể\u0018"));

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Command f533b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataOutputStream f534c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static ChoiceGroup f535a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static ChoiceGroup f536c;

    public Cdo() {
        this.f532a.append(Y.b("⁊U6\n\t\u0015"));
        Form form = this.f532a;
        int i = (fS[0] ^ km) ^ km;
        String[] strArr = new String[(fS[1] ^ km) ^ km];
        strArr[(fS[2] ^ km) ^ km] = Y.b("+\u001dỏ\u001eH'ẫ");
        strArr[(fS[0] ^ km) ^ km] = Y.b(",Ế\r\u000fH&\u001a\u001a\u0011Ặ\u0000");
        strArr[(fS[3] ^ km) ^ km] = Y.b(")_");
        ChoiceGroup choiceGroup = new ChoiceGroup((String) null, i, strArr, new Image[(fS[1] ^ km) ^ km]);
        f535a = choiceGroup;
        form.append(choiceGroup);
        this.f532a.append(Y.b("⁊U*\u009e\u0006\u0002R,\t\u0005\u001d\u0012\u0004\u0000R!\u0000\u0014\u0000\u000f"));
        Form form2 = this.f532a;
        int i2 = (fS[0] ^ km) ^ km;
        String[] strArr2 = new String[(fS[3] ^ km) ^ km];
        strArr2[(fS[2] ^ km) ^ km] = Y.b("*Ộ\u001a");
        strArr2[(fS[0] ^ km) ^ km] = Y.b("<Ớ\u001a");
        ChoiceGroup choiceGroup2 = new ChoiceGroup((String) null, i2, strArr2, new Image[(fS[3] ^ km) ^ km]);
        f536c = choiceGroup2;
        form2.append(choiceGroup2);
        Form form3 = this.f532a;
        Command command = new Command(Y.b("$ǅ\u001b"), (fS[4] ^ km) ^ km, (fS[0] ^ km) ^ km);
        this.a = command;
        form3.addCommand(command);
        Form form4 = this.f532a;
        Command command2 = new Command(Y.b(" Ẓ\u0017"), (fS[5] ^ km) ^ km, (fS[0] ^ km) ^ km);
        this.f533b = command2;
        form4.addCommand(command2);
        this.f532a.setCommandListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void commandAction(Command command, Displayable displayable) {
        if (command == this.a) {
            E.k = (byte) f535a.getSelectedIndex();
            E.d = (byte) f536c.getSelectedIndex();
            try {
                b = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(b);
                f534c = dataOutputStream;
                dataOutputStream.writeByte(E.k);
                f534c.writeByte(E.d);
                f534c.flush();
                f534c.close();
                b.flush();
                f531a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:*\u0002\t\u0005"), (fS[0] ^ km) ^ km);
                byte[] byteArray = b.toByteArray();
                b.close();
                if (f531a.getNumRecords() == 0) {
                    f531a.addRecord(byteArray, (fS[2] ^ km) ^ km, byteArray.length);
                } else {
                    f531a.setRecord((fS[0] ^ km) ^ km, byteArray, (fS[2] ^ km) ^ km, byteArray.length);
                }
                f531a.closeRecordStore();
            } catch (Exception e) {
            }
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
            C0075cu.b.e(Y.b("$ǅ\u001bG\u000b\u0085\u001bOŹỂ\u001aG\u001c\r\u0092\u0001\u0000U\r\u0093\u0006\u0002"), (fS[2] ^ km) ^ km);
        }
        if (command == this.f533b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    static {
        iX();
        E.k = fS[2];
        E.d = fS[0];
        try {
            f531a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:*\u0002\t\u0005"), (boolean) fS[0]);
            if (f531a.getNumRecords() != 0) {
                f530b = new ByteArrayInputStream(f531a.getRecord(fS[0]));
                c = new DataInputStream(f530b);
                E.k = c.readByte();
                E.d = c.readByte();
            }
            f531a.closeRecordStore();
        } catch (Exception e) {
        }
        km = fS[6];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void iW() {
        f535a.setSelectedIndex(E.k, (fS[0] ^ km) ^ km);
        f536c.setSelectedIndex(E.d, (fS[0] ^ km) ^ km);
        Display.getDisplay(hero69.f545a).setCurrent(this.f532a);
    }

    private static void iX() {
        fS = new int[7];
        fS[0] = " ".length();
        fS[1] = "   ".length();
        fS[2] = ((139 ^ 189) ^ (80 ^ 91)) & (((23 ^ 110) ^ (48 ^ 116)) ^ (-" ".length()));
        fS[3] = "  ".length();
        fS[4] = 7 ^ 3;
        fS[5] = (((127 + 59) - 104) + 113) ^ (((26 + 2) - (-70)) + 98);
        fS[6] = (-17747) & 574942674;
    }
}
