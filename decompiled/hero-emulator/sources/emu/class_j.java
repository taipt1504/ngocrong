package emu;

import java.util.Calendar;
import java.util.Date;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.DateField;
import javax.microedition.lcdui.Displayable;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_j.class */
public final class class_j implements CommandListener {
    public final /* synthetic */ DateField a;

    public class_j(DateField llllIlIlIllllIl) {
        this.a = llllIlIlIllllIl;
    }

    @Override // javax.microedition.lcdui.CommandListener
    public final void commandAction(Command llllIlIlIlIllll, Displayable llllIlIlIlIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llllIlIlIlIllll == DateField.backCommand) {
            this.a.getOwner().currentDisplay.setCurrent(this.a.owner);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (llllIlIlIlIllll == DateField.saveCommand) {
            Calendar llllIlIlIllIIlI = Calendar.getInstance();
            Calendar llllIlIlIllIIIl = Calendar.getInstance();
            llllIlIlIllIIIl.setTime(new Date(0L));
            if (llllIlIlIlIlllI == this.a.dateCanvas) {
                class_i class_iVar = this.a.dateCanvas;
                class_iVar.a.set(((cK968.K[11] + 249) ^ 885) - 790947334, class_iVar.d);
                class_iVar.a.set(cK968.K[4] ^ 903688164, class_iVar.b);
                class_iVar.a.set(((cK968.K[4] + 520) ^ 94) - 903688619, class_iVar.c);
                llllIlIlIllIIlI.setTime(class_iVar.a.getTime());
                llllIlIlIllIIIl.set(cK968.K[14] - 586648935, llllIlIlIllIIlI.get(cK968.K[5] - 1168746786));
                llllIlIlIllIIIl.set(cK968.K[4] - 903688164, llllIlIlIllIIlI.get(cK968.K[7] ^ 249687423));
                llllIlIlIllIIIl.set(((cK968.K[12] ^ 401) + 864) ^ 1055414158, llllIlIlIllIIlI.get(((cK968.K[6] + 244) ^ 242) - 368121913));
                this.a.date = llllIlIlIllIIIl.getTime();
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                classz llllIlIlIllIIll = this.a.timeCanvas;
                llllIlIlIllIIll.a.set(((cK968.K[6] + 388) ^ 247) - 368122276, llllIlIlIllIIll.c);
                llllIlIlIllIIll.a.set((-1518186679) + cK968.K[9], llllIlIlIllIIll.b);
                llllIlIlIllIIlI.setTime(llllIlIlIllIIll.a.getTime());
                llllIlIlIllIIIl.set(cK968.K[3] ^ 954838602, llllIlIlIllIIlI.get(cK968.K[13] - 570463764));
                llllIlIlIllIIIl.set(((cK968.K[2] + 714) ^ 165) - 1318589259, llllIlIlIllIIlI.get(cK968.K[12] ^ 1055413682));
                this.a.time = llllIlIlIllIIIl.getTime();
            }
            this.a.updateDateTimeString();
            this.a.getOwner().currentDisplay.setCurrent(this.a.owner);
        }
    }
}
