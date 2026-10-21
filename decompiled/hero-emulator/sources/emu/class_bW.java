package emu;

import java.security.PrivilegedExceptionAction;
import org.microemu.microedition.ImplFactory;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bW.class */
public final class class_bW implements PrivilegedExceptionAction {
    public final /* synthetic */ Class a;

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() throws IllegalAccessException, InstantiationException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.newInstance();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public class_bW(ImplFactory llllllllIIIIlIl, Class llllllllIIIIlII) {
        this.a = llllllllIIIIlII;
    }
}
