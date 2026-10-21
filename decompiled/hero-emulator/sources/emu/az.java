package emu;

import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import org.microemu.app.ui.swing.JMRUMenu;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/az.class */
public final class az extends AbstractAction {
    public final /* synthetic */ Object b;
    public /* synthetic */ Object a;
    public final /* synthetic */ JMRUMenu c;

    public az(JMRUMenu llllIlIllIIllIl, String llllIlIllIIllII, Object llllIlIllIIlIll) {
        super(llllIlIllIIllII);
        this.c = llllIlIllIIllIl;
        this.b = llllIlIllIIlIll;
        this.a = this.b;
    }

    public final void actionPerformed(ActionEvent llllIlIllIIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c.fireActionPerformed(new JMRUMenu.MRUActionEvent(this.a, llllIlIllIIIIll));
        }
    }
}
