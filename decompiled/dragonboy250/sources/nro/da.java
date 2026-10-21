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

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/da.class */
public class da implements CommandListener {
    public Command b;
    public TextField d;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayInputStream f437b;
    public Command a;
    public TextField e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Form f438a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static RecordStore f439a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayOutputStream f440b;
    private static int[] fE;
    public static DataOutputStream c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataInputStream f441c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static ChoiceGroup f442a;
    public static final int jY;

    /* JADX WARN: Multi-variable type inference failed */
    public void commandAction(Command command, Displayable displayable) {
        if (command == this.a) {
            E.g = (byte) (f442a.isSelected((fE[2] ^ jY) ^ jY) ? (fE[2] ^ jY) ^ jY : (fE[0] ^ jY) ^ jY);
            E.r = this.e.getString().trim();
            E.aC = Integer.parseInt(this.d.getString().trim());
            try {
                f440b = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(f440b);
                c = dataOutputStream;
                dataOutputStream.writeByte(E.g);
                c.writeUTF(E.r);
                c.writeInt(E.aC);
                c.flush();
                c.close();
                f440b.flush();
                f439a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001a\u001c\u001a-\u000f\t\u0011"), (fE[0] ^ jY) ^ jY);
                byte[] byteArray = f440b.toByteArray();
                f440b.close();
                if (f439a.getNumRecords() == 0) {
                    f439a.addRecord(byteArray, (fE[2] ^ jY) ^ jY, byteArray.length);
                } else {
                    f439a.setRecord((fE[0] ^ jY) ^ jY, byteArray, (fE[2] ^ jY) ^ jY, byteArray.length);
                }
                f439a.closeRecordStore();
            } catch (Exception e) {
            }
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
            C0075cu.b.e(Y.b("$ǅ\u001bG\u000b\u0085\u001bOŹỂ\u001aG\u001c\r\u0092\u0001\u0000U\r\u0093\u0006\u0002"), (fE[2] ^ jY) ^ jY);
        }
        if (command == this.b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void it() {
        f442a.setSelectedIndex(E.g, (fE[0] ^ jY) ^ jY);
        Display.getDisplay(hero69.f545a).setCurrent(this.f438a);
    }

    public da() {
        Form form = new Form(Y.b("<\u001d\u0007Ộ\u001cE>Ể\u0018"));
        this.f438a = form;
        form.append(Y.b("⁊U/\u0012\u001c\nR,\u0000\u0014\u001a"));
        Form form2 = this.f438a;
        int i = (fE[0] ^ jY) ^ jY;
        String[] strArr = new String[(fE[1] ^ jY) ^ jY];
        strArr[(fE[2] ^ jY) ^ jY] = Y.b("+\u001d\u000f\u0013H&\u0086\u0001\u000fU-Ế\u0006\u0002");
        strArr[(fE[0] ^ jY) ^ jY] = Y.b("+\u001d\u000f\u0013H1\u001aỐH2\u0007Ẽ\u0001");
        ChoiceGroup choiceGroup = new ChoiceGroup((String) null, i, strArr, new Image[(fE[1] ^ jY) ^ jY]);
        f442a = choiceGroup;
        form2.append(choiceGroup);
        Form form3 = this.f438a;
        TextField textField = new TextField(Y.b("&Ậ\u0007G\f\u0010\u001c\bR"), E.r, (fE[3] ^ jY) ^ jY, (fE[2] ^ jY) ^ jY);
        this.e = textField;
        form3.append(textField);
        Form form4 = this.f438a;
        TextField textField2 = new TextField(Y.b("+\u001d\u000f\u0013H\u0016\u0013\u001aH-N\n\u0001\t\u001e\u0006\u001bO"), String.valueOf(E.aC), (fE[4] ^ jY) ^ jY, (fE[1] ^ jY) ^ jY);
        this.d = textField2;
        form4.append(textField2);
        Form form5 = this.f438a;
        Command command = new Command(Y.b("$ǅ\u001b"), (fE[5] ^ jY) ^ jY, (fE[0] ^ jY) ^ jY);
        this.a = command;
        form5.addCommand(command);
        Form form6 = this.f438a;
        Command command2 = new Command(Y.b(" Ẓ\u0017"), (fE[6] ^ jY) ^ jY, (fE[0] ^ jY) ^ jY);
        this.b = command2;
        form6.addCommand(command2);
        this.f438a.setCommandListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    static {
        iu();
        E.g = fE[2];
        E.r = Y.b("%\u001a\nG\n\u001cR'\u0091\u001b\tG \u0000\u0000\u0000");
        E.aC = fE[7];
        try {
            f439a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001a\u001c\u001a-\u000f\t\u0011"), (boolean) fE[0]);
            if (f439a.getNumRecords() != 0) {
                f437b = new ByteArrayInputStream(f439a.getRecord(fE[0]));
                f441c = new DataInputStream(f437b);
                E.g = f441c.readByte();
                E.r = f441c.readUTF();
                E.aC = f441c.readInt();
            }
            f439a.closeRecordStore();
        } catch (Exception e) {
        }
        jY = fE[8];
    }

    private static void iu() {
        fE = new int[9];
        fE[0] = " ".length();
        fE[1] = "  ".length();
        fE[2] = (2 ^ 9) & ((145 ^ 154) ^ (-1));
        fE[3] = (-24696) & 29695;
        fE[4] = (-3593) & 4092;
        fE[5] = 107 ^ 111;
        fE[6] = (((75 + 130) - 125) + 87) ^ (((84 + 39) - 120) + 157);
        fE[7] = (-18563) & 24562;
        fE[8] = (-((-10881) & 11197)) & (-4161) & 574929404;
    }
}
