package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import org.microemu.MIDletBridge;
import org.microemu.app.Config;
import org.microemu.app.Main;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/aq.class */
public final class aq implements ActionListener {
    public /* synthetic */ Main a;

    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        boolean lIIlIllIIllllI = Main.k(this.a).getState();
        Displayable.enableAutoSleep = lIIlIllIIllllI;
        Config.setAutoSleepEnabled(lIIlIllIIllllI);
        if (lIIlIllIIllllI) {
            if (this.a != null) {
                this.a.recordUserActivity();
            }
            Displayable.timeClick = System.currentTimeMillis();
            return;
        }
        if (this.a != null && this.a.isSleeping()) {
            this.a.wakeUpFromSleep();
        }
        if (MIDletBridge.getCurrentMIDlet() != null) {
            Displayable lIIlIllIlIIIIl = Display.getDisplay(MIDletBridge.getCurrentMIDlet()).getCurrent();
            if (lIIlIllIlIIIIl instanceof class_a) {
                ((class_a) lIIlIllIlIIIIl).keyPressed(((cK968.K[11] + 249) ^ 885) - 790947243);
            }
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public aq(Main lIIlIllIlIIlll) {
        this.a = lIIlIllIlIIlll;
    }
}
