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

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cY.class */
public class cY implements CommandListener {
    public static ChoiceGroup a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public TextField f211a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Form f212a = new Form(Y.b("<\u001d\u0007Ộ\u001cE>Ể\u0018"));
    public TextField b;
    public static DataOutputStream c;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayInputStream f213b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Command f214a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ChoiceGroup f215b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static ChoiceGroup f216c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataInputStream f217c;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Command f218b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static RecordStore f219a;
    private static int[] fC;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayOutputStream f220b;
    public static final int jW;

    /* JADX WARN: Multi-variable type inference failed */
    public final void ip() {
        f216c.setSelectedIndex(E.f28z, (fC[0] ^ jW) ^ jW);
        f215b.setSelectedIndex(E.h, (fC[0] ^ jW) ^ jW);
        a.setSelectedIndex(E.n, (fC[0] ^ jW) ^ jW);
        Display.getDisplay(hero69.f545a).setCurrent(this.f212a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    static {
        iq();
        E.f28z = fC[0];
        E.n = fC[2];
        E.h = fC[2];
        E.y = Y.b("\u001b\u0000\u001e\u0002\u001aE\u0010\u001d\u0007\u0019\u0017");
        E.aL = fC[0];
        try {
            f219a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001b\u001c\u0014\r\f*\n\u0001\u001c"), (boolean) fC[0]);
            if (f219a.getNumRecords() != 0) {
                f213b = new ByteArrayInputStream(f219a.getRecord(fC[0]));
                f217c = new DataInputStream(f213b);
                E.f28z = f217c.readByte();
                E.h = f217c.readByte();
                E.n = f217c.readByte();
                E.y = f217c.readUTF();
                E.aL = f217c.readInt();
            }
            f219a.closeRecordStore();
        } catch (Exception e) {
        }
        jW = fC[8];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void commandAction(Command command, Displayable displayable) {
        int i;
        if (command == this.f214a) {
            E.f28z = (byte) (f216c.isSelected((fC[2] ^ jW) ^ jW) ? (fC[2] ^ jW) ^ jW : (fC[0] ^ jW) ^ jW);
            if (f215b.isSelected((fC[2] ^ jW) ^ jW)) {
                i = (fC[2] ^ jW) ^ jW;
            } else {
                i = f215b.isSelected((fC[0] ^ jW) ^ jW) ? (fC[0] ^ jW) ^ jW : (fC[1] ^ jW) ^ jW;
            }
            E.h = (byte) i;
            E.n = (byte) (a.isSelected((fC[2] ^ jW) ^ jW) ? (fC[2] ^ jW) ^ jW : (fC[0] ^ jW) ^ jW);
            E.y = this.b.getString().trim();
            E.aL = Integer.parseInt(this.f211a.getString().trim());
            try {
                f220b = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(f220b);
                c = dataOutputStream;
                dataOutputStream.writeByte(E.f28z);
                c.writeByte(E.h);
                c.writeByte(E.n);
                c.writeUTF(E.y);
                c.writeInt(E.aL);
                c.flush();
                c.close();
                f220b.flush();
                f219a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001b\u001c\u0014\r\f*\n\u0001\u001c"), (fC[0] ^ jW) ^ jW);
                byte[] byteArray = f220b.toByteArray();
                f220b.close();
                if (f219a.getNumRecords() == 0) {
                    f219a.addRecord(byteArray, (fC[2] ^ jW) ^ jW, byteArray.length);
                } else {
                    f219a.setRecord((fC[0] ^ jW) ^ jW, byteArray, (fC[2] ^ jW) ^ jW, byteArray.length);
                }
                f219a.closeRecordStore();
            } catch (Exception e) {
            }
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
            C0075cu.b.e(Y.b("$ǅ\u001bG\u000b\u0085\u001bOŹỂ\u001aG\u001c\r\u0092\u0001\u0000U\r\u0093\u0006\u0002"), (fC[2] ^ jW) ^ jW);
        }
        if (command == this.f218b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }

    private static void iq() {
        fC = new int[9];
        fC[0] = " ".length();
        fC[1] = "  ".length();
        fC[2] = (133 ^ 158) & ((34 ^ 57) ^ (-1));
        fC[3] = "   ".length();
        fC[4] = (-((-773) & 20325)) & (-8196) & 32747;
        fC[5] = (-1539) & 2038;
        fC[6] = (177 ^ 173) ^ (222 ^ 198);
        fC[7] = 166 ^ 161;
        fC[8] = (-21097) & 574946024;
    }

    public cY() {
        this.f212a.append(Y.b("⁊U\"Ẫ\u000bE&\u0007\u009c\u001b\tG*\u0084\u001dO*\u001a\u001d\u0014"));
        Form form = this.f212a;
        int i = (fC[0] ^ jW) ^ jW;
        String[] strArr = new String[(fC[1] ^ jW) ^ jW];
        strArr[(fC[2] ^ jW) ^ jW] = Y.b("*Ộ\u001a");
        strArr[(fC[0] ^ jW) ^ jW] = Y.b("<Ớ\u001a");
        ChoiceGroup choiceGroup = new ChoiceGroup((String) null, i, strArr, new Image[(fC[1] ^ jW) ^ jW]);
        f216c = choiceGroup;
        form.append(choiceGroup);
        this.f212a.append(Y.b("⁊U-\u000f\u001d\u001cằ\u0001H>\u0006\u0012H1\u009e\u0002H7\u0001\u0014\u001b"));
        Form form2 = this.f212a;
        int i2 = (fC[0] ^ jW) ^ jW;
        String[] strArr2 = new String[(fC[3] ^ jW) ^ jW];
        strArr2[(fC[2] ^ jW) ^ jW] = Y.b("<ẞN3\u001a\u008f\u001cO0\u0000ế\t\u000f");
        strArr2[(fC[0] ^ jW) ^ jW] = Y.b("<ẞN#ǘẾ\u001bO$\u009f\u0000");
        strArr2[(fC[1] ^ jW) ^ jW] = Y.b("&\u0012ễ\u0012H+\u001a\u0006\u0082\u001b");
        ChoiceGroup choiceGroup2 = new ChoiceGroup((String) null, i2, strArr2, new Image[(fC[3] ^ jW) ^ jW]);
        f215b = choiceGroup2;
        form2.append(choiceGroup2);
        this.f212a.append(Y.b("⁊U:Ể\u0006E1\u009b\u0006\u0012N%\u0007\u0016\u0001"));
        Form form3 = this.f212a;
        int i3 = (fC[0] ^ jW) ^ jW;
        String[] strArr3 = new String[(fC[1] ^ jW) ^ jW];
        strArr3[(fC[2] ^ jW) ^ jW] = Y.b("<Ố\u001aG+Ệ");
        strArr3[(fC[0] ^ jW) ^ jW] = Y.b("<\u001d\u000b\bH1\u0098\u0001H\u0003\u008eG 5");
        ChoiceGroup choiceGroup3 = new ChoiceGroup((String) null, i3, strArr3, new Image[(fC[1] ^ jW) ^ jW]);
        a = choiceGroup3;
        form3.append(choiceGroup3);
        Form form4 = this.f212a;
        TextField textField = new TextField(Y.b("<\u009f\u0000G\n\n\u0001\u001cR"), E.y, (fC[4] ^ jW) ^ jW, (fC[2] ^ jW) ^ jW);
        this.b = textField;
        form4.append(textField);
        Form form5 = this.f212a;
        TextField textField2 = new TextField(Y.b(" %N\u0005\u0007\u0016\u0001U"), String.valueOf(E.aL), (fC[5] ^ jW) ^ jW, (fC[1] ^ jW) ^ jW);
        this.f211a = textField2;
        form5.append(textField2);
        Form form6 = this.f212a;
        Command command = new Command(Y.b("$ǅ\u001b"), (fC[6] ^ jW) ^ jW, (fC[0] ^ jW) ^ jW);
        this.f214a = command;
        form6.addCommand(command);
        Form form7 = this.f212a;
        Command command2 = new Command(Y.b(" Ẓ\u0017"), (fC[7] ^ jW) ^ jW, (fC[0] ^ jW) ^ jW);
        this.f218b = command2;
        form7.addCommand(command2);
        this.f212a.setCommandListener(this);
    }
}
