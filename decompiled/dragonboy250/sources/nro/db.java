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

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/db.class */
public class db implements CommandListener {
    public Form a;
    public Command b;
    public static ChoiceGroup c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static ChoiceGroup f443a;
    public static final int jZ;
    private static int[] fF;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayInputStream f444b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayOutputStream f445b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataInputStream f446c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static RecordStore f447a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Command f448a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ChoiceGroup f449b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataOutputStream f450c;

    /* JADX WARN: Multi-variable type inference failed */
    public void commandAction(Command command, Displayable displayable) {
        if (command == this.f448a) {
            E.f26y = (byte) f443a.getSelectedIndex();
            E.f23w = (byte) c.getSelectedIndex();
            E.b = (byte) f449b.getSelectedIndex();
            try {
                f445b = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(f445b);
                f450c = dataOutputStream;
                dataOutputStream.writeByte(E.f26y);
                f450c.writeByte(E.f23w);
                f450c.writeByte(E.b);
                f450c.flush();
                f450c.close();
                f445b.flush();
                f447a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001a\u001c\u001a%\u0006\u0001\n\u0019\n\u0006"), (fF[0] ^ jZ) ^ jZ);
                byte[] byteArray = f445b.toByteArray();
                f445b.close();
                if (f447a.getNumRecords() == 0) {
                    f447a.addRecord(byteArray, (fF[2] ^ jZ) ^ jZ, byteArray.length);
                } else {
                    f447a.setRecord((fF[0] ^ jZ) ^ jZ, byteArray, (fF[2] ^ jZ) ^ jZ, byteArray.length);
                }
                f447a.closeRecordStore();
            } catch (Exception e) {
            }
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
            C0075cu.b.e(Y.b("$ǅ\u001bG\u000b\u0085\u001bOŹỂ\u001aG\u001c\r\u0092\u0001\u0000U\r\u0093\u0006\u0002"), (fF[2] ^ jZ) ^ jZ);
        }
        if (command == this.b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void iv() {
        f443a.setSelectedIndex(E.f26y, (fF[0] ^ jZ) ^ jZ);
        c.setSelectedIndex(E.f23w, (fF[0] ^ jZ) ^ jZ);
        f449b.setSelectedIndex(E.b, (fF[0] ^ jZ) ^ jZ);
        Display.getDisplay(hero69.f545a).setCurrent(this.a);
    }

    private static void iw() {
        fF = new int[7];
        fF[0] = " ".length();
        fF[1] = "  ".length();
        fF[2] = (213 ^ 140) & ((40 ^ 113) ^ (-1));
        fF[3] = "   ".length();
        fF[4] = (237 ^ 132) ^ (246 ^ 155);
        fF[5] = (164 ^ 184) ^ (106 ^ 113);
        fF[6] = (-((-19843) & 24515)) & (-17676) & 574947275;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean] */
    static {
        iw();
        E.f26y = fF[2];
        E.f23w = fF[2];
        E.b = fF[2];
        try {
            f447a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001a\u001c\u001a%\u0006\u0001\n\u0019\n\u0006"), (boolean) fF[0]);
            if (f447a.getNumRecords() != 0) {
                f444b = new ByteArrayInputStream(f447a.getRecord(fF[0]));
                f446c = new DataInputStream(f444b);
                E.f26y = f446c.readByte();
                E.f23w = f446c.readByte();
                E.b = f446c.readByte();
            }
            f447a.closeRecordStore();
        } catch (Exception e) {
        }
        jZ = fF[6];
    }

    public db() {
        Form form = new Form(Y.b("<\u001d\u0007Ộ\u001cE>Ể\u0018"));
        this.a = form;
        form.append(Y.b("⁊U/\u0012\u001c\nR$\t\u001c\u0001\f\r\u000b"));
        Form form2 = this.a;
        int i = (fF[0] ^ jZ) ^ jZ;
        String[] strArr = new String[(fF[1] ^ jZ) ^ jZ];
        strArr[(fF[2] ^ jZ) ^ jZ] = Y.b("&\u001dọ\u001eH)\u0098\u0001H-\u001bẶ\u0006\u0002");
        strArr[(fF[0] ^ jZ) ^ jZ] = Y.b(",\u001cN$\u0000\u0010\u000bẬ\u0006UžỘ\u0006E#\u001a\u0089\u001c");
        ChoiceGroup choiceGroup = new ChoiceGroup((String) null, i, strArr, new Image[(fF[1] ^ jZ) ^ jZ]);
        f443a = choiceGroup;
        form2.append(choiceGroup);
        this.a.append(Y.b("⁊U*\u000eH&\u001a\u001a\u0011Ặ\u0000GŸỚ\u001c"));
        Form form3 = this.a;
        int i2 = (fF[0] ^ jZ) ^ jZ;
        String[] strArr2 = new String[(fF[1] ^ jZ) ^ jZ];
        strArr2[(fF[2] ^ jZ) ^ jZ] = Y.b("<Ố\u001aG+ỆR>\u001d\u0094\u0007");
        strArr2[(fF[0] ^ jZ) ^ jZ] = Y.b("9\u0000\u008f\u000eH&\u001aẦHťấ\t\u0000");
        ChoiceGroup choiceGroup2 = new ChoiceGroup((String) null, i2, strArr2, new Image[(fF[1] ^ jZ) ^ jZ]);
        c = choiceGroup2;
        form3.append(choiceGroup2);
        this.a.append(Y.b("⁊U%\u000eẫ\u0010R+\u0001U-\u000f\u001d\u001cằ\u0001"));
        Form form4 = this.a;
        int i3 = (fF[0] ^ jZ) ^ jZ;
        String[] strArr3 = new String[(fF[3] ^ jZ) ^ jZ];
        strArr3[(fF[2] ^ jZ) ^ jZ] = Y.b("+\u001dỏ\u001eH'ẫ");
        strArr3[(fF[0] ^ jZ) ^ jZ] = Y.b(",Ế\r\u000fH&\u001a\u001a\u0011Ặ\u0000");
        strArr3[(fF[1] ^ jZ) ^ jZ] = Y.b(")_");
        ChoiceGroup choiceGroup3 = new ChoiceGroup((String) null, i3, strArr3, new Image[(fF[3] ^ jZ) ^ jZ]);
        f449b = choiceGroup3;
        form4.append(choiceGroup3);
        Form form5 = this.a;
        Command command = new Command(Y.b("$ǅ\u001b"), (fF[4] ^ jZ) ^ jZ, (fF[0] ^ jZ) ^ jZ);
        this.f448a = command;
        form5.addCommand(command);
        Form form6 = this.a;
        Command command2 = new Command(Y.b(" Ẓ\u0017"), (fF[5] ^ jZ) ^ jZ, (fF[0] ^ jZ) ^ jZ);
        this.b = command2;
        form6.addCommand(command2);
        this.a.setCommandListener(this);
    }
}
