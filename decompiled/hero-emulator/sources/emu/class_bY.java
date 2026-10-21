package emu;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.PrivilegedExceptionAction;
import org.microemu.microedition.io.ConnectionInvocationHandler;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bY.class */
public final class class_bY implements PrivilegedExceptionAction {
    public final /* synthetic */ ConnectionInvocationHandler c;
    public final /* synthetic */ Method a;
    public final /* synthetic */ Object[] b;

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() throws IllegalAccessException, InvocationTargetException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.invoke(ConnectionInvocationHandler.a(this.c), this.b);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public class_bY(ConnectionInvocationHandler lIlIIllIlIIlllI, Method lIlIIllIlIIllIl, Object[] lIlIIllIlIIllII) {
        this.c = lIlIIllIlIIlllI;
        this.a = lIlIIllIlIIllIl;
        this.b = lIlIIllIlIIllII;
    }
}
