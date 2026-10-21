package nro;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.TextField;
import javax.microedition.rms.RecordStore;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/dg.class */
public class dg implements CommandListener {
    private static int[] fK;
    public Command b;
    public TextField p;
    public static DataInputStream c;
    public TextField q;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static DataOutputStream f480c;
    public static final int ke;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayInputStream f481b;
    public Form a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static RecordStore f482a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static ByteArrayOutputStream f483b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Command f484a;

    private static void iF() {
        fK = new int[8];
        fK[0] = (-((-899) & 10147)) & (-2130) & 16377;
        fK[1] = "  ".length();
        fK[2] = 180 ^ 176;
        fK[3] = " ".length();
        fK[4] = (210 ^ 151) ^ (49 ^ 115);
        fK[5] = ((17 ^ 75) ^ (127 ^ 116)) & (((190 ^ 151) ^ (46 ^ 86)) ^ (-" ".length()));
        fK[6] = (57 ^ 14) ^ (61 ^ 54);
        fK[7] = (-((-24585) & 24861)) & (-4194) & 574929397;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void commandAction(Command command, Displayable displayable) {
        if (command == this.f484a) {
            E.aE = Integer.parseInt(this.p.getString().trim());
            E.ax = Integer.parseInt(this.q.getString().trim());
            try {
                f483b = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(f483b);
                f480c = dataOutputStream;
                dataOutputStream.writeInt(E.aE);
                f480c.writeByte(E.ax);
                f480c.flush();
                f480c.close();
                f483b.flush();
                f482a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001a\u001c\u001a:#$1"), (fK[3] ^ ke) ^ ke);
                byte[] byteArray = f483b.toByteArray();
                f483b.close();
                if (f482a.getNumRecords() == 0) {
                    f482a.addRecord(byteArray, (fK[5] ^ ke) ^ ke, byteArray.length);
                } else {
                    f482a.setRecord((fK[3] ^ ke) ^ ke, byteArray, (fK[5] ^ ke) ^ ke, byteArray.length);
                }
                f482a.closeRecordStore();
            } catch (Exception e) {
            }
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
            C0075cu.b.e(Y.b("$ǅ\u001bG\u000b\u0085\u001bOŹỂ\u001aG\u001c\r\u0092\u0001\u0000U\r\u0093\u0006\u0002"), (fK[5] ^ ke) ^ ke);
        }
        if (command == this.b) {
            Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
        }
    }

    public final void iG() {
        Display.getDisplay(hero69.f545a).setCurrent(this.a);
    }

    public dg() {
        Form form = new Form(Y.b("<\u001d\u0007Ộ\u001cE>Ể\u0018"));
        this.a = form;
        form.append(Y.b("⁊U/\u0012\u001c\nR;,9:"));
        Form form2 = this.a;
        TextField textField = new TextField(Y.b(";ẤN\u0017\u0000\u009f\u0006"), String.valueOf(E.aE), (fK[0] ^ ke) ^ ke, (fK[1] ^ ke) ^ ke);
        this.p = textField;
        form2.append(textField);
        Form form3 = this.a;
        TextField textField2 = new TextField(Y.b(";ẤN\u000bỏ\u000bH"), String.valueOf(E.ax), (fK[0] ^ ke) ^ ke, (fK[1] ^ ke) ^ ke);
        this.q = textField2;
        form3.append(textField2);
        Form form4 = this.a;
        Command command = new Command(Y.b("$ǅ\u001b"), (fK[2] ^ ke) ^ ke, (fK[3] ^ ke) ^ ke);
        this.f484a = command;
        form4.addCommand(command);
        Form form5 = this.a;
        Command command2 = new Command(Y.b(" Ẓ\u0017"), (fK[4] ^ ke) ^ ke, (fK[3] ^ ke) ^ ke);
        this.b = command2;
        form5.addCommand(command2);
        this.a.setCommandListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    static {
        iF();
        E.aE = fK[6];
        E.ax = fK[3];
        try {
            f482a = RecordStore.openRecordStore(Y.b(";\u0010\u001a\u0012\u0018:3\u001a\u001c\u001a:#$1"), (boolean) fK[3]);
            if (f482a.getNumRecords() != 0) {
                f481b = new ByteArrayInputStream(f482a.getRecord(fK[3]));
                c = new DataInputStream(f481b);
                E.aE = c.readInt();
                E.ax = c.readInt();
            }
            f482a.closeRecordStore();
        } catch (Exception e) {
        }
        ke = fK[7];
    }
}
