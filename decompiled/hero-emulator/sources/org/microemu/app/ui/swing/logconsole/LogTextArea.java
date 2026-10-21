package org.microemu.app.ui.swing.logconsole;

import emu.cK968;
import javax.swing.JTextArea;
import javax.swing.JViewport;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/logconsole/LogTextArea.class */
public class LogTextArea extends JTextArea {
    public /* synthetic */ LogTextCaret a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public LogTextArea(int llIlllIIIIlIIII, int llIlllIIIIIlIll, int llIlllIIIIIlllI) {
        super(llIlllIIIIlIIII, llIlllIIIIIlIll);
        this.a = new LogTextCaret();
        setCaret(this.a);
        setEditable(((cK968.K[11] + 249) ^ 885) - 790947335);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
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
    public void setText(String llIlllIIIIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.setText(llIlllIIIIIIlll);
            this.a.setVisibilityAdjustment(((cK968.K[11] + 249) ^ 885) - 790947334);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public void append(String llIllIlllllllll) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.append(llIllIlllllllll);
        JViewport llIllIllllllllI = getParent();
        if (Math.abs(llIllIllllllllI.getViewPosition().getY() - ((double) (getHeight() - llIllIllllllllI.getHeight()))) < 100.0d) {
            i = ((cK968.K[11] + 249) ^ 885) - 790947334;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i = cK968.K[4] ^ 903688166;
        }
        boolean z = i;
        this.a.setVisibilityAdjustment(z);
        if (z != 0) {
            setCaretPosition(getText().length());
        }
    }
}
