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

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/de.class */
public class de implements CommandListener {
    public TextField m;
    public Command b;
    public Form a;
    public static DataInputStream c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static ChoiceGroup f466c;
    public TextField n;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static ChoiceGroup f467a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayInputStream f468b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Command f469a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static RecordStore f470a;
    private static int[] fI;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayOutputStream f471b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataOutputStream f472c;
    public static final int kc;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    static {
        iB();
        E.f20t = fI[2];
        E.aO = fI[7];
        E.aN = fI[8];
        E.aI = fI[0];
        try {
            f470a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001a\u001c\u001a>\b\u001a\u0004\u0006\u000e"), (boolean) fI[0]);
            if (f470a.getNumRecords() != 0) {
                f468b = new ByteArrayInputStream(f470a.getRecord(fI[0]));
                c = new DataInputStream(f468b);
                E.f20t = c.readByte();
                E.aO = c.readInt();
                E.aN = c.readInt();
                E.aI = c.readByte();
            }
            f470a.closeRecordStore();
        } catch (Exception e) {
        }
        kc = fI[9];
    }

    private static void iB() {
        fI = new int[10];
        fI[0] = " ".length();
        fI[1] = "  ".length();
        fI[2] = (105 ^ 48) & ((127 ^ 38) ^ (-1));
        fI[3] = (-((-682) & 25327)) & (-3121) & 32765;
        fI[4] = 116 ^ 112;
        fI[5] = "   ".length();
        fI[6] = (143 ^ 151) ^ (102 ^ 121);
        fI[7] = 7 ^ 53;
        fI[8] = (-((-7893) & 8156)) & (-97) & 15359;
        fI[9] = (-((-11914) & 32719)) & (-1081) & 574946813;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void iC() {
        f467a.setSelectedIndex(E.f20t, (fI[0] ^ kc) ^ kc);
        f466c.setSelectedIndex(E.aI, (fI[0] ^ kc) ^ kc);
        Display.getDisplay(hero69.f545a).setCurrent(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void commandAction(Command command, Displayable displayable) {
        int i;
        if (command == this.f469a) {
            E.f20t = (byte) (f467a.isSelected((fI[2] ^ kc) ^ kc) ? (fI[2] ^ kc) ^ kc : (fI[0] ^ kc) ^ kc);
            E.aO = Integer.parseInt(this.n.getString().trim());
            E.aN = Integer.parseInt(this.m.getString().trim());
            if (f466c.isSelected((fI[2] ^ kc) ^ kc)) {
                i = (fI[2] ^ kc) ^ kc;
            } else if (f466c.isSelected((fI[0] ^ kc) ^ kc)) {
                i = (fI[0] ^ kc) ^ kc;
            } else {
                i = f466c.isSelected((fI[1] ^ kc) ^ kc) ? (fI[1] ^ kc) ^ kc : (fI[5] ^ kc) ^ kc;
            }
            E.aI = (byte) i;
            try {
                f471b = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(f471b);
                f472c = dataOutputStream;
                dataOutputStream.writeByte(E.f20t);
                f472c.writeInt(E.aO);
                f472c.writeInt(E.aN);
                f472c.writeByte(E.aI);
                f472c.flush();
                f472c.close();
                f471b.flush();
                f470a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001a\u001c\u001a>\b\u001a\u0004\u0006\u000e"), (fI[0] ^ kc) ^ kc);
                byte[] byteArray = f471b.toByteArray();
                f471b.close();
                if (f470a.getNumRecords() == 0) {
                    f470a.addRecord(byteArray, (fI[2] ^ kc) ^ kc, byteArray.length);
                } else {
                    f470a.setRecord((fI[0] ^ kc) ^ kc, byteArray, (fI[2] ^ kc) ^ kc, byteArray.length);
                }
                f470a.closeRecordStore();
            } catch (Exception e) {
            }
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
            C0075cu.b.e(Y.b("$ǅ\u001bG\u000b\u0085\u001bOŹỂ\u001aG\u001c\r\u0092\u0001\u0000U\r\u0093\u0006\u0002"), (fI[2] ^ kc) ^ kc);
        }
        if (command == this.b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }

    public de() {
        Form form = new Form(Y.b("<\u001d\u0007Ộ\u001cE>Ể\u0018"));
        this.a = form;
        form.append(Y.b("⁊U/\u0012\u001c\nR?\u0007\u0007\u000f\u0013\t"));
        Form form2 = this.a;
        int i = (fI[0] ^ kc) ^ kc;
        String[] strArr = new String[(fI[1] ^ kc) ^ kc];
        strArr[(fI[2] ^ kc) ^ kc] = Y.b("<\u001d\u000b\bH@:?DUK*8");
        strArr[(fI[0] ^ kc) ^ kc] = Y.b("<\u001d\u000b\bH1\u001aẲ\u0001U)\u000e\t\u000b");
        ChoiceGroup choiceGroup = new ChoiceGroup((String) null, i, strArr, new Image[(fI[1] ^ kc) ^ kc]);
        f467a = choiceGroup;
        form2.append(choiceGroup);
        Form form3 = this.a;
        TextField textField = new TextField(Y.b("M=>KH@??R"), String.valueOf(E.aO), (fI[3] ^ kc) ^ kc, (fI[1] ^ kc) ^ kc);
        this.n = textField;
        form3.append(textField);
        Form form4 = this.a;
        TextField textField2 = new TextField(Y.b(",\u008c\u0000\u0000H5\u001d\u001d\t\u0001\u000fG\u001b\u0004\u0007O0U\u0003\u000e\u0004\t\u001b\u001cR"), String.valueOf(E.aN), (fI[3] ^ kc) ^ kc, (fI[1] ^ kc) ^ kc);
        this.m = textField2;
        form4.append(textField2);
        this.a.append(Y.b("⁊U:\u0086\u000b\rR'ẋ\u0005N3\u0000ẦRſắU=ỚW"));
        Form form5 = this.a;
        int i2 = (fI[0] ^ kc) ^ kc;
        String[] strArr2 = new String[(fI[4] ^ kc) ^ kc];
        strArr2[(fI[2] ^ kc) ^ kc] = Y.b("Ÿ\u001cN3\u0000\u0000\u001d");
        strArr2[(fI[0] ^ kc) ^ kc] = Y.b("*Ỗ\u0001G>Ả");
        strArr2[(fI[1] ^ kc) ^ kc] = Y.b("<Ố\u0000G+\u0091\u001c\b");
        strArr2[(fI[5] ^ kc) ^ kc] = Y.b(">ẴN)\u0000\u0085");
        ChoiceGroup choiceGroup2 = new ChoiceGroup((String) null, i2, strArr2, new Image[(fI[4] ^ kc) ^ kc]);
        f466c = choiceGroup2;
        form5.append(choiceGroup2);
        Form form6 = this.a;
        Command command = new Command(Y.b("$ǅ\u001b"), (fI[4] ^ kc) ^ kc, (fI[0] ^ kc) ^ kc);
        this.f469a = command;
        form6.addCommand(command);
        Form form7 = this.a;
        Command command2 = new Command(Y.b(" Ẓ\u0017"), (fI[6] ^ kc) ^ kc, (fI[0] ^ kc) ^ kc);
        this.b = command2;
        form7.addCommand(command2);
        this.a.setCommandListener(this);
    }
}
