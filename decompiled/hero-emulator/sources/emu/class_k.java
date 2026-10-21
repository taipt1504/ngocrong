package emu;

import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import org.microemu.device.ui.EventDispatcher;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_k.class */
public final class class_k implements Runnable {
    public final /* synthetic */ Display a;
    public /* synthetic */ Displayable b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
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
            EventDispatcher eventDispatcherAccess$100 = Display.access$100(this.a);
            EventDispatcher eventDispatcherAccess$101 = Display.access$100(this.a);
            eventDispatcherAccess$101.getClass();
            eventDispatcherAccess$100.put((EventDispatcher.Event) new EventDispatcher.HideNotifyEvent(eventDispatcherAccess$101, new class_l(this)));
        }
        if (this.b instanceof Alert) {
            this.a.setCurrent((Alert) this.b, Display.access$000(this.a));
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        this.b.showNotify(this.a);
        Display.access$002(this.a, this.b);
        this.a.setScrollUp(((cK968.K[11] + 249) ^ 885) - 790947335);
        this.a.setScrollDown(cK968.K[4] ^ 903688166);
        this.b.repaint();
    }

    public class_k(Display lIIIIIIlIllIllI, Displayable lIIIIIIlIllIlIl) {
        this.a = lIIIIIIlIllIllI;
        this.b = lIIIIIIlIllIlIl;
    }
}
