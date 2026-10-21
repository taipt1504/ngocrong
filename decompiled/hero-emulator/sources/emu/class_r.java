package emu;

import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Gauge;
import javax.microedition.lcdui.Item;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_r.class */
public final class class_r implements Runnable {
    public /* synthetic */ Display a;

    public class_r(Display llIIIIllIllIIl, byte llIIIIllIllIII) {
        this(llIIIIllIllIIl);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (Display.access$000(this.a) != null) {
            if (Display.access$000(this.a) instanceof Alert) {
                Gauge gauge = ((Alert) Display.access$000(this.a)).indicator;
                if (gauge != null && gauge.hasIndefiniteRange() && gauge.getValue() == ((cK968.K[11] + 249) ^ 885) - 790947333) {
                    gauge.updateIndefiniteFrame();
                    return;
                }
                return;
            }
            if (Display.access$000(this.a) instanceof Form) {
                Item[] itemArr = ((Form) Display.access$000(this.a)).items;
                int llIIIIlllIIlII = cK968.K[4] ^ 903688166;
                while (llIIIIlllIIlII < itemArr.length) {
                    Item llIIIIlllIIllI = itemArr[llIIIIlllIIlII];
                    if (llIIIIlllIIllI != null && (llIIIIlllIIllI instanceof Gauge)) {
                        Gauge llIIIIlllIIlIl = (Gauge) llIIIIlllIIllI;
                        if (llIIIIlllIIlIl.hasIndefiniteRange() && llIIIIlllIIlIl.getValue() == ((cK968.K[4] + 520) ^ 94) - 903688622) {
                            llIIIIlllIIlIl.updateIndefiniteFrame();
                        }
                    }
                    llIIIIlllIIlII++;
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
        }
    }

    public class_r(Display llIIIIlllIllll) {
        this.a = llIIIIlllIllll;
    }
}
