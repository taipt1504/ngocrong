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

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/dd.class */
public class dd implements CommandListener {
    public static ChoiceGroup c;
    public static ChoiceGroup b;
    public Command a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static ChoiceGroup f458a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Command f459b;
    public static ChoiceGroup d;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayInputStream f460b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Form f461a;
    private static int[] fH;
    public static final int kb;
    public TextField j;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataInputStream f462c;
    public static ChoiceGroup e;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataOutputStream f463c;
    public TextField k;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayOutputStream f464b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static RecordStore f465a;
    public TextField l;

    public dd() {
        Form form = new Form(Y.b("<\u001d\u0007Ộ\u001cE>Ể\u0018"));
        this.f461a = form;
        form.append(Y.b("⁊Už\u0086\u0006\rR>\u001d\u0094\u0007"));
        Form form2 = this.f461a;
        int i = (fH[0] ^ kb) ^ kb;
        String[] strArr = new String[(fH[1] ^ kb) ^ kb];
        strArr[(fH[2] ^ kb) ^ kb] = Y.b("+\u001dỏ\u001eH'ẫ");
        strArr[(fH[0] ^ kb) ^ kb] = Y.b(",Ế\r\u000fH&\u001a\u001a\u0011Ặ\u0000");
        strArr[(fH[3] ^ kb) ^ kb] = Y.b(")_");
        ChoiceGroup choiceGroup = new ChoiceGroup((String) null, i, strArr, new Image[(fH[1] ^ kb) ^ kb]);
        f458a = choiceGroup;
        form2.append(choiceGroup);
        this.f461a.append(Y.b("⁊U-\u000fỗEŢẶH!\u008e\tH6\u0093\u001b"));
        Form form3 = this.f461a;
        int i2 = (fH[0] ^ kb) ^ kb;
        String[] strArr2 = new String[(fH[4] ^ kb) ^ kb];
        strArr2[(fH[2] ^ kb) ^ kb] = Y.b("+\u001dầGŹ\u0084\u001c\u0007H\u0004\u001b\u0086\u0001E\u0006\u0007ǘẨ\u0000\u0000");
        strArr2[(fH[0] ^ kb) ^ kb] = Y.b("+\u001dầGŹ\u0084\u001c\u0007H\u0006\u0007\u008d\u001dE\u0003\u001a\u0089\u001c");
        strArr2[(fH[3] ^ kb) ^ kb] = Y.b("Ÿ\u0094\u0000\u000fH\u0014\u0007\u008e\u0001U\u001a\u000f\r\nR\u0019ảU\u001a\u0015\u0085");
        strArr2[(fH[1] ^ kb) ^ kb] = Y.b("Ÿ\u0094\u0000\u000fH\u0014\u0007\u008e\u0001U\u001a\u000f\r\nR\u001b\u0082\u001b");
        strArr2[(fH[5] ^ kb) ^ kb] = Y.b("Ÿ\u0094\u0000\u000fH\u0014\u0007\u008e\u0001U\u0006\u0017H\b\u001b\u0001E\u0018\u000f\u001f");
        strArr2[(fH[6] ^ kb) ^ kb] = Y.b("Ÿ\u0094\u0000\u000fH\u0011ỗ\u001bH\u0016ọG\u0019\u0010\u0093\u0006");
        ChoiceGroup choiceGroup2 = new ChoiceGroup((String) null, i2, strArr2, new Image[(fH[4] ^ kb) ^ kb]);
        c = choiceGroup2;
        form3.append(choiceGroup2);
        this.f461a.append(Y.b("⁊U \u008eH\u0016\u001b\u0085\u001dU\u001f\u0012\u0089\fR\u0004\u0000\u001cN\u0003\u0091\u000b\u0015O\u000b\u001dốGŹẼR\u001b\u0088\u001bN\u0014\u0089\u0011R\\DUZKHP"));
        Form form4 = this.f461a;
        int i3 = (fH[0] ^ kb) ^ kb;
        String[] strArr3 = new String[(fH[3] ^ kb) ^ kb];
        strArr3[(fH[2] ^ kb) ^ kb] = Y.b("*Ộ\u001a");
        strArr3[(fH[0] ^ kb) ^ kb] = Y.b("<Ớ\u001a");
        ChoiceGroup choiceGroup3 = new ChoiceGroup((String) null, i3, strArr3, new Image[(fH[3] ^ kb) ^ kb]);
        e = choiceGroup3;
        form4.append(choiceGroup3);
        Form form5 = this.f461a;
        TextField textField = new TextField(Y.b(" %N\n\u0001\u000b_\u0002\t\rT"), E.w, (fH[7] ^ kb) ^ kb, (fH[2] ^ kb) ^ kb);
        this.j = textField;
        form5.append(textField);
        this.f461a.append(Y.b("⁊U-\u000f\u001d\u001cằ\u0001H>\u0006\u0012H.\u001a\u0006H9\u000f\u0000H4\u0007\u008e\u0001"));
        Form form6 = this.f461a;
        int i4 = (fH[0] ^ kb) ^ kb;
        String[] strArr4 = new String[(fH[3] ^ kb) ^ kb];
        strArr4[(fH[2] ^ kb) ^ kb] = Y.b("*Ộ\u001a");
        strArr4[(fH[0] ^ kb) ^ kb] = Y.b("<Ớ\u001a");
        ChoiceGroup choiceGroup4 = new ChoiceGroup((String) null, i4, strArr4, new Image[(fH[3] ^ kb) ^ kb]);
        b = choiceGroup4;
        form6.append(choiceGroup4);
        Form form7 = this.f461a;
        TextField textField2 = new TextField(Y.b(",\u0014\u0000\u000fH\u0016\u0093\f\u0000U\u0005\u000f\u001d_"), E.v, (fH[7] ^ kb) ^ kb, (fH[2] ^ kb) ^ kb);
        this.l = textField2;
        form7.append(textField2);
        this.f461a.append(Y.b("⁊U-\u000f\u001d\u001cằ\u0001H>\u0006\u0012H.\u001a\u0006H=ố\u0013H4\u0007\u008e\u0001"));
        Form form8 = this.f461a;
        int i5 = (fH[0] ^ kb) ^ kb;
        String[] strArr5 = new String[(fH[3] ^ kb) ^ kb];
        strArr5[(fH[2] ^ kb) ^ kb] = Y.b("*Ộ\u001a");
        strArr5[(fH[0] ^ kb) ^ kb] = Y.b("<Ớ\u001a");
        ChoiceGroup choiceGroup5 = new ChoiceGroup((String) null, i5, strArr5, new Image[(fH[3] ^ kb) ^ kb]);
        d = choiceGroup5;
        form8.append(choiceGroup5);
        Form form9 = this.f461a;
        TextField textField3 = new TextField(Y.b(",\u0014\u0000\u000fH\u0016\u0093\f\u0000U\u0005\u000f\u001d_"), E.p, (fH[7] ^ kb) ^ kb, (fH[2] ^ kb) ^ kb);
        this.k = textField3;
        form9.append(textField3);
        Form form10 = this.f461a;
        Command command = new Command(Y.b("$ǅ\u001b"), (fH[5] ^ kb) ^ kb, (fH[0] ^ kb) ^ kb);
        this.a = command;
        form10.addCommand(command);
        Form form11 = this.f461a;
        Command command2 = new Command(Y.b(" Ẓ\u0017"), (fH[8] ^ kb) ^ kb, (fH[0] ^ kb) ^ kb);
        this.f459b = command2;
        form11.addCommand(command2);
        this.f461a.setCommandListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void iz() {
        f458a.setSelectedIndex(E.f16r, (fH[0] ^ kb) ^ kb);
        c.setSelectedIndex(E.c, (fH[0] ^ kb) ^ kb);
        e.setSelectedIndex(E.as, (fH[0] ^ kb) ^ kb);
        b.setSelectedIndex(E.f22v, (fH[0] ^ kb) ^ kb);
        d.setSelectedIndex(E.f21u, (fH[0] ^ kb) ^ kb);
        Display.getDisplay(hero69.f545a).setCurrent(this.f461a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void commandAction(Command command, Displayable displayable) {
        if (command == this.a) {
            E.f16r = (byte) f458a.getSelectedIndex();
            E.c = (byte) c.getSelectedIndex();
            E.as = (byte) e.getSelectedIndex();
            E.w = this.j.getString().trim();
            E.f22v = (byte) b.getSelectedIndex();
            E.v = this.l.getString().trim();
            E.f21u = (byte) d.getSelectedIndex();
            E.p = this.k.getString().trim();
            try {
                f464b = new ByteArrayOutputStream();
                f463c = new DataOutputStream(f464b);
                f463c.writeByte(E.f16r);
                f463c.writeByte(E.c);
                f463c.writeByte(E.as);
                f463c.writeUTF(E.w);
                f463c.writeByte(E.f22v);
                f463c.writeUTF(E.v);
                f463c.writeByte(E.f21u);
                f463c.writeUTF(E.p);
                f463c.flush();
                byte[] byteArray = f464b.toByteArray();
                f465a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001a\u001c\u001a>\u000b\t\u001c"), (fH[0] ^ kb) ^ kb);
                if (f465a.getNumRecords() == 0) {
                    f465a.addRecord(byteArray, (fH[2] ^ kb) ^ kb, byteArray.length);
                } else {
                    f465a.setRecord((fH[0] ^ kb) ^ kb, byteArray, (fH[2] ^ kb) ^ kb, byteArray.length);
                }
                f463c.close();
                f464b.close();
                f465a.closeRecordStore();
                C0075cu.b.e(Y.b("$ǅ\u001bG\u000b\u0085\u001bOŹỂ\u001aG\u001c\r\u0092\u0001\u0000U\r\u0093\u0006\u0002"), (fH[2] ^ kb) ^ kb);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
        if (command == this.f459b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }

    private static void iA() {
        fH = new int[10];
        fH[0] = " ".length();
        fH[1] = "   ".length();
        fH[2] = (17 ^ 5) & ((157 ^ 137) ^ (-1));
        fH[3] = "  ".length();
        fH[4] = 185 ^ 191;
        fH[5] = (((49 + 139) - 107) + 83) ^ (((1 + 74) - 57) + 142);
        fH[6] = 106 ^ 111;
        fH[7] = (-4108) & 4607;
        fH[8] = 143 ^ 136;
        fH[9] = (-((-8197) & 29278)) & (-33) & 574946041;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean] */
    static {
        iA();
        E.f16r = fH[2];
        E.c = fH[6];
        E.f22v = fH[0];
        E.v = Y.b("ED");
        E.f21u = fH[0];
        E.p = Y.b("ED");
        E.as = fH[0];
        E.w = Y.b("YE^JZUB");
        try {
            f465a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001a\u001c\u001a>\u000b\t\u001c"), (boolean) fH[0]);
            if (f465a.getNumRecords() != 0) {
                f460b = new ByteArrayInputStream(f465a.getRecord(fH[0]));
                f462c = new DataInputStream(f460b);
                E.f16r = f462c.readByte();
                E.c = f462c.readByte();
                E.as = f462c.readByte();
                E.w = f462c.readUTF();
                E.f22v = f462c.readByte();
                if (f462c.available() > 0) {
                    E.v = f462c.readUTF();
                }
                E.f21u = f462c.readByte();
                if (f462c.available() > 0) {
                    E.p = f462c.readUTF();
                }
            }
            f465a.closeRecordStore();
        } catch (Exception e2) {
        }
        kb = fH[9];
    }
}
