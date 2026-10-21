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

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cZ.class */
public class cZ implements CommandListener {
    private static int[] fD;
    public Form a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static RecordStore f221a;
    public static ByteArrayInputStream b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static ChoiceGroup f222a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Command f223a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Command f224b;
    public static DataOutputStream c;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayOutputStream f225b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataInputStream f226c;
    public static final int jX;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public TextField f227c;

    public cZ() {
        Form form = new Form(Y.b("<\u001d\u0007Ộ\u001cE>Ể\u0018"));
        this.a = form;
        form.append(Y.b("⁊Už\u0086\u0006\rR,\u0000\u0000\u0017Ấ\u0006E?Ẋ\u000bU:\u000e\u0082\u0010"));
        Form form2 = this.a;
        int i = (fD[0] ^ jX) ^ jX;
        String[] strArr = new String[(fD[1] ^ jX) ^ jX];
        strArr[(fD[2] ^ jX) ^ jX] = Y.b("<\u001d\u000b\bH1\u001aẲ\u0001U)\u000e\t\u000bR'ẻ\u001cN$\u0000\f\u0098\u001a");
        strArr[(fD[0] ^ jX) ^ jX] = Y.b("<\u001d\u000b\bH1\u001aẲ\u0001U)\u000e\t\u000bR;\u0091\fN$\u0000Ậ\u001c\u0007");
        ChoiceGroup choiceGroup = new ChoiceGroup((String) null, i, strArr, new Image[(fD[1] ^ jX) ^ jX]);
        f222a = choiceGroup;
        form2.append(choiceGroup);
        Form form3 = this.a;
        TextField textField = new TextField(Y.b("Ÿ\u0094\u0000\u000fH\u0006\u001a\u001a\u0011Ặ\u0000G\u0005Ẁ\u0011O\u001c\u001c\u0084\u0012H\u0016\u0013\u001aH-N\n\u0001\t\u001e\u0006\u001bO"), String.valueOf(E.L), (fD[3] ^ jX) ^ jX, (fD[1] ^ jX) ^ jX);
        this.f227c = textField;
        form3.append(textField);
        Form form4 = this.a;
        Command command = new Command(Y.b("$ǅ\u001b"), (fD[4] ^ jX) ^ jX, (fD[0] ^ jX) ^ jX);
        this.f223a = command;
        form4.addCommand(command);
        Form form5 = this.a;
        Command command2 = new Command(Y.b(" Ẓ\u0017"), (fD[5] ^ jX) ^ jX, (fD[0] ^ jX) ^ jX);
        this.f224b = command2;
        form5.addCommand(command2);
        this.a.setCommandListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ir() {
        f222a.setSelectedIndex(E.f8o, (fD[0] ^ jX) ^ jX);
        Display.getDisplay(hero69.f545a).setCurrent(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    static {
        is();
        E.f8o = fD[2];
        E.L = 1000L;
        try {
            f221a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001a\u001c\u001a-\u000f\t\u000b\u0015\n.\u001a\r\u0012\u001b"), (boolean) fD[0]);
            if (f221a.getNumRecords() != 0) {
                b = new ByteArrayInputStream(f221a.getRecord(fD[0]));
                f226c = new DataInputStream(b);
                E.f8o = f226c.readByte();
                E.L = f226c.readLong();
            }
            f221a.closeRecordStore();
        } catch (Exception e) {
        }
        jX = fD[6];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void commandAction(Command command, Displayable displayable) {
        if (command == this.f223a) {
            E.f8o = (byte) (f222a.isSelected((fD[2] ^ jX) ^ jX) ? (fD[2] ^ jX) ^ jX : (fD[0] ^ jX) ^ jX);
            E.L = Long.parseLong(this.f227c.getString().trim());
            try {
                f225b = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(f225b);
                c = dataOutputStream;
                dataOutputStream.writeByte(E.f8o);
                c.writeLong(E.L);
                c.flush();
                c.close();
                f225b.flush();
                f221a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001a\u001c\u001a-\u000f\t\u000b\u0015\n.\u001a\r\u0012\u001b"), (fD[0] ^ jX) ^ jX);
                byte[] byteArray = f225b.toByteArray();
                f225b.close();
                if (f221a.getNumRecords() == 0) {
                    f221a.addRecord(byteArray, (fD[2] ^ jX) ^ jX, byteArray.length);
                } else {
                    f221a.setRecord((fD[0] ^ jX) ^ jX, byteArray, (fD[2] ^ jX) ^ jX, byteArray.length);
                }
                f221a.closeRecordStore();
            } catch (Exception e) {
            }
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
            C0075cu.b.e(Y.b("$ǅ\u001bG\u000b\u0085\u001bOŹỂ\u001aG\u001c\r\u0092\u0001\u0000U\r\u0093\u0006\u0002"), (fD[2] ^ jX) ^ jX);
        }
        if (command == this.f224b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }

    private static void is() {
        fD = new int[7];
        fD[0] = " ".length();
        fD[1] = "  ".length();
        fD[2] = ((18 ^ 51) ^ (50 ^ 47)) & (((143 ^ 168) ^ (173 ^ 182)) ^ (-" ".length()));
        fD[3] = (-((-8725) & 9749)) & (-16389) & 22412;
        fD[4] = 184 ^ 188;
        fD[5] = (((13 + 61) - 54) + 156) ^ (((76 + 112) - 45) + 40);
        fD[6] = (-((-10629) & 28143)) & (-273) & 574942714;
    }
}
