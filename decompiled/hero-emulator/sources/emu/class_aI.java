package emu;

import java.awt.Component;
import java.util.Timer;
import java.util.TimerTask;
import org.microemu.device.j2se.J2SEButton;
import org.microemu.device.j2se.J2SEInputMethod;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aI.class */
public final class class_aI extends TimerTask {
    public static /* synthetic */ class_aI d;
    public /* synthetic */ Timer a;
    public /* synthetic */ J2SEInputMethod c;
    public /* synthetic */ J2SEButton b;

    public static void a(Component component, J2SEButton lIIlllIIIIIlIII, J2SEInputMethod lIIlllIIIIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (d != null) {
            d.cancel();
        }
        class_aI class_ai = new class_aI();
        d = class_ai;
        class_ai.b = lIIlllIIIIIlIII;
        d.c = lIIlllIIIIIIlll;
        d.a = new Timer();
        d.a.scheduleAtFixedRate(d, 500L, 100L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [char, int] */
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
    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.c != null) {
            try {
                this.c.buttonPressed(this.b, ((cK968.K[11] + 249) ^ 885) - 790947335);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (Throwable lIIlllIIIIIIIlI) {
                throw new RuntimeException(lIIlllIIIIIIIlI);
            }
        }
    }

    public static void a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (d != null) {
            d.c = null;
            if (d.a != null) {
                d.a.cancel();
            }
            d.cancel();
            d = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [char, int] */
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
    public static void b() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (d == null || d.c == null) {
                return;
            }
            d.c.buttonReleased(d.b, ((cK968.K[11] + 249) ^ 885) - 790947335);
            a();
        }
    }
}
