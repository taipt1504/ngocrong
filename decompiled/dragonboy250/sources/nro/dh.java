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

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/dh.class */
public class dh implements CommandListener {
    public Form a;
    public static DataInputStream c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static RecordStore f485a;
    public static ByteArrayOutputStream b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Command f486b;
    private static int[] fL;
    public TextField r;
    public static final int kf;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static ChoiceGroup f487a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Command f488a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayInputStream f489b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataOutputStream f490c;

    public dh() {
        Form form = new Form(Y.b("<\u001d\u0007Ộ\u001cE>Ể\u0018"));
        this.a = form;
        form.append(Y.b("⁊U,\u0006\u000b\u000e5\u001d\u0007\u0000\u0000\u0003"));
        Form form2 = this.a;
        int i = (fL[0] ^ kf) ^ kf;
        String[] strArr = new String[(fL[1] ^ kf) ^ kf];
        strArr[(fL[2] ^ kf) ^ kf] = Y.b("*Ộ\u001a");
        strArr[(fL[0] ^ kf) ^ kf] = Y.b("<Ớ\u001a");
        ChoiceGroup choiceGroup = new ChoiceGroup((String) null, i, strArr, new Image[(fL[1] ^ kf) ^ kf]);
        f487a = choiceGroup;
        form2.append(choiceGroup);
        Form form3 = this.a;
        TextField textField = new TextField(Y.b("Ÿǅẳ\t\u000fE\u0016Ễ\u0006U\u0006\u008b\u0006\rRỌ\u0006\u001dT"), E.t, (fL[3] ^ kf) ^ kf, (fL[2] ^ kf) ^ kf);
        this.r = textField;
        form3.append(textField);
        Form form4 = this.a;
        Command command = new Command(Y.b("$ǅ\u001b"), (fL[4] ^ kf) ^ kf, (fL[0] ^ kf) ^ kf);
        this.f488a = command;
        form4.addCommand(command);
        Form form5 = this.a;
        Command command2 = new Command(Y.b(" Ẓ\u0017"), (fL[5] ^ kf) ^ kf, (fL[0] ^ kf) ^ kf);
        this.f486b = command2;
        form5.addCommand(command2);
        this.a.setCommandListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void iH() {
        f487a.setSelectedIndex(E.e, (fL[0] ^ kf) ^ kf);
        Display.getDisplay(hero69.f545a).setCurrent(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void commandAction(Command command, Displayable displayable) {
        if (command == this.f488a) {
            E.e = (byte) (f487a.isSelected((fL[2] ^ kf) ^ kf) ? (fL[2] ^ kf) ^ kf : (fL[0] ^ kf) ^ kf);
            E.t = this.r.getString().trim();
            try {
                b = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(b);
                f490c = dataOutputStream;
                dataOutputStream.writeByte(E.e);
                f490c.writeUTF(E.t);
                f490c.flush();
                f490c.close();
                b.flush();
                f485a = RecordStore.openRecordStore(Y.b("*21.\u0005\u0004\u0015\n"), (fL[0] ^ kf) ^ kf);
                byte[] byteArray = b.toByteArray();
                b.close();
                if (f485a.getNumRecords() == 0) {
                    f485a.addRecord(byteArray, (fL[2] ^ kf) ^ kf, byteArray.length);
                } else {
                    f485a.setRecord((fL[0] ^ kf) ^ kf, byteArray, (fL[2] ^ kf) ^ kf, byteArray.length);
                }
                f485a.closeRecordStore();
            } catch (Exception e) {
            }
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
            C.az();
            C0075cu.b.e(Y.b("$ǅ\u001bG\u000b\u0085\u001bOŹỂ\u001aG\u001c\r\u0092\u0001\u0000U\r\u0093\u0006\u0002"), (fL[2] ^ kf) ^ kf);
        }
        if (command == this.f486b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }

    private static void iI() {
        fL = new int[7];
        fL[0] = " ".length();
        fL[1] = "  ".length();
        fL[2] = (186 ^ 136) & ((167 ^ 149) ^ (-1));
        fL[3] = (-((-913) & 3059)) & (-9218) & 16363;
        fL[4] = 69 ^ 65;
        fL[5] = 167 ^ 160;
        fL[6] = (-18238) & 574943165;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    static {
        iI();
        E.e = fL[0];
        E.t = "";
        try {
            f485a = RecordStore.openRecordStore(Y.b("*21.\u0005\u0004\u0015\n"), (boolean) fL[0]);
            if (f485a.getNumRecords() != 0) {
                f489b = new ByteArrayInputStream(f485a.getRecord(fL[0]));
                c = new DataInputStream(f489b);
                E.e = c.readByte();
                E.t = c.readUTF();
            }
            f485a.closeRecordStore();
        } catch (Exception e) {
        }
        kf = fL[6];
    }
}
