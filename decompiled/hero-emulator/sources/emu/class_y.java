package emu;

import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.TextField;
import org.microemu.device.InputMethodEvent;
import org.microemu.device.InputMethodListener;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_y.class */
public final class class_y implements InputMethodListener {
    public final /* synthetic */ TextField a;

    @Override // org.microemu.device.InputMethodListener
    public final int getConstraints() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getConstraints();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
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
    @Override // org.microemu.device.InputMethodListener
    public final void inputMethodTextChanged(InputMethodEvent lllIIIlIIIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.a.setCaretVisible(((cK968.K[11] + 249) ^ 885) - 790947335);
        this.a.setString(lllIIIlIIIIIlll.getText(), lllIIIlIIIIIlll.getCaret());
        this.a.repaint();
        if (this.a.owner instanceof Form) {
            ((Form) this.a.owner).fireItemStateListener();
        }
    }

    public class_y(TextField lllIIIlIIIlIIll) {
        this.a = lllIIIlIIIlIIll;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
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
    @Override // org.microemu.device.InputMethodListener
    public final void caretPositionChanged(InputMethodEvent lllIIIlIIIIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.a.setCaretPosition(lllIIIlIIIIllIl.getCaret());
        this.a.setCaretVisible(((cK968.K[11] + 249) ^ 885) - 790947334);
        this.a.repaint();
    }

    @Override // org.microemu.device.InputMethodListener
    public final String getText() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getString();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.InputMethodListener
    public final int getCaretPosition() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getCaretPosition();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
