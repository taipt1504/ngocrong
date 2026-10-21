package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JDialog;
import org.microemu.app.ui.swing.SwingDialogPanel;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aJ.class */
public final class class_aJ implements ActionListener {
    public final /* synthetic */ JButton b;
    public final /* synthetic */ JDialog c;
    public final /* synthetic */ SwingDialogPanel a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v35, types: [boolean, int] */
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
    public final void actionPerformed(ActionEvent llIIllllIIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Object source = llIIllllIIllIll.getSource();
        this.a.b = ((cK968.K[11] + 249) ^ 885) - 790947335;
        if (source != this.a.btOk && source != this.b) {
            this.a.a = cK968.K[4] ^ 903688166;
            this.c.setVisible((boolean) (((cK968.K[4] + 520) ^ 94) - 903688624));
            this.a.hideNotify();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (this.a.check(cK968.K[14] - 586648939)) {
            if (source == this.b) {
                this.a.b = cK968.K[5] - 1168746790;
            }
            this.a.a = cK968.K[4] - 903688165;
            this.c.setVisible(cK968.K[7] ^ 249687421);
            this.a.hideNotify();
        }
    }

    public class_aJ(SwingDialogPanel llIIllllIlIIllI, JButton llIIllllIlIIlIl, JDialog llIIllllIlIIlII) {
        this.a = llIIllllIlIIllI;
        this.b = llIIllllIlIIlIl;
        this.c = llIIllllIlIIlII;
    }
}
