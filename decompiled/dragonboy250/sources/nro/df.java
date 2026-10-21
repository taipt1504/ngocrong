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

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/df.class */
public class df implements CommandListener {
    public TextField o;
    public static RecordStore a;
    private static int[] fJ;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static ChoiceGroup f473a;
    public Command b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Form f474a;
    public static ChoiceGroup c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Command f475a;
    public static final int kd;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayInputStream f476b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayOutputStream f477b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataInputStream f478c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataOutputStream f479c;
    public TextField n;

    /* JADX WARN: Multi-variable type inference failed */
    public final void iD() {
        f473a.setSelectedIndex(E.f18s, (fJ[0] ^ kd) ^ kd);
        c.setSelectedIndex(E.f24x, (fJ[0] ^ kd) ^ kd);
        Display.getDisplay(hero69.f545a).setCurrent(this.f474a);
    }

    public df() {
        Form form = new Form(Y.b("<\u001d\u0007Ộ\u001cE>Ể\u0018"));
        this.f474a = form;
        form.append(Y.b("⁊U:\u0086\u0001E&Ỏ\u0007U Ť\u0006\u0002R#ǘẖ\u0000\u0000"));
        Form form2 = this.f474a;
        int i = (fJ[0] ^ kd) ^ kd;
        String[] strArr = new String[(fJ[1] ^ kd) ^ kd];
        strArr[(fJ[2] ^ kd) ^ kd] = Y.b("<\u001d\u000b\bH1\u001aẲ\u0001U)\u000e\t\u000bR'ẻ\u001cN$\u0000\f\u0098\u001a");
        strArr[(fJ[0] ^ kd) ^ kd] = Y.b("<\u001d\u000b\bH@:?DUK*8");
        ChoiceGroup choiceGroup = new ChoiceGroup((String) null, i, strArr, new Image[(fJ[1] ^ kd) ^ kd]);
        f473a = choiceGroup;
        form2.append(choiceGroup);
        Form form3 = this.f474a;
        TextField textField = new TextField(Y.b("M=>KH@??H\u0001\u008f\u000eH\u0011ồ\u0000H\u001bŭ\t\u000fE\u001eǟẋ\u001b\t]"), String.valueOf(E.aP), (fJ[3] ^ kd) ^ kd, (fJ[1] ^ kd) ^ kd);
        this.n = textField;
        form3.append(textField);
        this.f474a.append(Y.b("⁊U:ẖH-ạ\u0006H&\u0007\t\u0000E<\u000e\u0005\u0010\u0005"));
        Form form4 = this.f474a;
        int i2 = (fJ[0] ^ kd) ^ kd;
        String[] strArr2 = new String[(fJ[1] ^ kd) ^ kd];
        strArr2[(fJ[2] ^ kd) ^ kd] = Y.b("<\u001d\u000b\bH1\u001aẲ\u0001U)\u000e\t\u000bR'ẻ\u001cN$\u0000\f\u0098\u001a");
        strArr2[(fJ[0] ^ kd) ^ kd] = Y.b("<\u001d\u000b\bH@:?DUK*8");
        ChoiceGroup choiceGroup2 = new ChoiceGroup((String) null, i2, strArr2, new Image[(fJ[1] ^ kd) ^ kd]);
        c = choiceGroup2;
        form4.append(choiceGroup2);
        Form form5 = this.f474a;
        TextField textField2 = new TextField(Y.b("M=>KH@??H\u0001ẟG\u0000Ặ\u001bO\u001b\u001c\u0000\u000fH+\u0013\u0002\r\u001eT"), String.valueOf(E.ar), (fJ[3] ^ kd) ^ kd, (fJ[1] ^ kd) ^ kd);
        this.o = textField2;
        form5.append(textField2);
        Form form6 = this.f474a;
        Command command = new Command(Y.b("$ǅ\u001b"), (fJ[4] ^ kd) ^ kd, (fJ[0] ^ kd) ^ kd);
        this.f475a = command;
        form6.addCommand(command);
        Form form7 = this.f474a;
        Command command2 = new Command(Y.b(" Ẓ\u0017"), (fJ[5] ^ kd) ^ kd, (fJ[0] ^ kd) ^ kd);
        this.b = command2;
        form7.addCommand(command2);
        this.f474a.setCommandListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void commandAction(Command command, Displayable displayable) {
        if (command == this.f475a) {
            E.f18s = (byte) (f473a.isSelected((fJ[2] ^ kd) ^ kd) ? (fJ[2] ^ kd) ^ kd : (fJ[0] ^ kd) ^ kd);
            E.aP = Integer.parseInt(this.n.getString().trim());
            E.f24x = (byte) (c.isSelected((fJ[2] ^ kd) ^ kd) ? (fJ[2] ^ kd) ^ kd : (fJ[0] ^ kd) ^ kd);
            E.ar = Integer.parseInt(this.o.getString().trim());
            try {
                f477b = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(f477b);
                f479c = dataOutputStream;
                dataOutputStream.writeByte(E.f18s);
                f479c.writeInt(E.aP);
                f479c.writeByte(E.f24x);
                f479c.writeInt(E.ar);
                f479c.flush();
                f479c.close();
                f477b.flush();
                a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001a\u001c\u001a=\f\u0001\t\u001e"), (fJ[0] ^ kd) ^ kd);
                byte[] byteArray = f477b.toByteArray();
                f477b.close();
                if (a.getNumRecords() == 0) {
                    a.addRecord(byteArray, (fJ[2] ^ kd) ^ kd, byteArray.length);
                } else {
                    a.setRecord((fJ[0] ^ kd) ^ kd, byteArray, (fJ[2] ^ kd) ^ kd, byteArray.length);
                }
                a.closeRecordStore();
            } catch (Exception e) {
            }
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
            C0075cu.b.e(Y.b("$ǅ\u001bG\u000b\u0085\u001bOŹỂ\u001aG\u001c\r\u0092\u0001\u0000U\r\u0093\u0006\u0002"), (fJ[2] ^ kd) ^ kd);
        }
        if (command == this.b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    static {
        iE();
        E.f18s = fJ[2];
        E.aP = fJ[6];
        E.ar = fJ[6];
        E.f24x = fJ[2];
        try {
            a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001a\u001c\u001a=\f\u0001\t\u001e"), (boolean) fJ[0]);
            if (a.getNumRecords() != 0) {
                f476b = new ByteArrayInputStream(a.getRecord(fJ[0]));
                f478c = new DataInputStream(f476b);
                E.f18s = f478c.readByte();
                E.aP = f478c.readInt();
                E.f24x = f478c.readByte();
                E.ar = f478c.readInt();
            }
            a.closeRecordStore();
        } catch (Exception e) {
        }
        kd = fJ[7];
    }

    private static void iE() {
        fJ = new int[8];
        fJ[0] = " ".length();
        fJ[1] = "  ".length();
        fJ[2] = (93 ^ 84) & ((96 ^ 105) ^ (-1));
        fJ[3] = (-17511) & 22510;
        fJ[4] = 78 ^ 74;
        fJ[5] = (((98 + 65) - 160) + 161) ^ (((139 + 14) - 123) + 133);
        fJ[6] = 124 ^ 78;
        fJ[7] = (-4961) & 574929888;
    }
}
