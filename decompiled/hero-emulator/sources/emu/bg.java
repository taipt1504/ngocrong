package emu;

import java.security.PrivilegedExceptionAction;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bg.class */
public final class bg implements PrivilegedExceptionAction {
    public final /* synthetic */ String a;

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return System.getProperty(this.a);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public bg(String lllllllllIlIIIl) {
        this.a = lllllllllIlIIIl;
    }
}
