package emu;

import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.List;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_h.class */
public final class class_h implements CommandListener {
    public final /* synthetic */ ChoiceGroup a;

    public class_h(ChoiceGroup lIlIlllIlIIIIll) {
        this.a = lIlIlllIlIIIIll;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // javax.microedition.lcdui.CommandListener
    public final void commandAction(Command command, Displayable lIlIlllIIlllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        List lIlIlllIIlllIIl = (List) lIlIlllIIlllIlI;
        this.a.setSelectedIndex(lIlIlllIIlllIIl.getSelectedIndex(), ((cK968.K[11] + 249) ^ 885) - 790947334);
        try {
            this.a.getOwner().currentDisplay.setCurrent(this.a.getOwner());
            ((Form) this.a.getOwner()).fireItemStateListener();
            this.a.repaint();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (NullPointerException e) {
        }
    }
}
