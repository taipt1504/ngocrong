package emu;

import java.security.PrivilegedExceptionAction;
import javax.microedition.io.Connection;
import javax.microedition.io.ConnectionNotFoundException;
import org.microemu.microedition.io.ConnectorImpl;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bZ.class */
public final class class_bZ implements PrivilegedExceptionAction {
    public final /* synthetic */ ConnectorImpl d;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int b;
    public final /* synthetic */ String a;

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() throws ConnectionNotFoundException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            if (ConnectorImpl.debugConnectionInvocations || ConnectorImpl.a(this.d)) {
                return ConnectorImpl.a(this.d, this.a, this.b, this.c, ConnectorImpl.a(this.d));
            }
            Connection connectionA = ConnectorImpl.a(this.d, this.a, this.b, this.c);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return connectionA;
        } catch (Throwable llIIIllllllIlII) {
            throw new RuntimeException(llIIIllllllIlII);
        }
    }

    public class_bZ(ConnectorImpl llIIIllllllllll, String llIIIlllllllllI, int llIIIllllllllIl, boolean llIIIllllllllII) {
        this.d = llIIIllllllllll;
        this.a = llIIIlllllllllI;
        this.b = llIIIllllllllIl;
        this.c = llIIIllllllllII;
    }
}
