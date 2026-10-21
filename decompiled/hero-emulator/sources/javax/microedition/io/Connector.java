package javax.microedition.io;

import emu.cK968;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import org.microemu.microedition.ImplFactory;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/io/Connector.class */
public class Connector {
    public static final /* synthetic */ int WRITE = 2;
    public static final /* synthetic */ int READ_WRITE = 3;
    public static final /* synthetic */ int READ = 1;

    public static Connection open(String llllIIIIIIIIlll, int llllIIIIIIIIllI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ImplFactory.getCGFImplementation(llllIIIIIIIIlll).open(llllIIIIIIIIlll, llllIIIIIIIIllI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Connection open(String llllIIIIIIIIIII, int lllIlllllllllll, boolean lllIllllllllllI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ImplFactory.getCGFImplementation(llllIIIIIIIIIII).open(llllIIIIIIIIIII, lllIlllllllllll, lllIllllllllllI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Connection open(String llllIIIIIIIlIll) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ImplFactory.getCGFImplementation(llllIIIIIIIlIll).open(llllIIIIIIIlIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static DataOutputStream openDataOutputStream(String lllIlllllllIllI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ImplFactory.getCGFImplementation(lllIlllllllIllI).openDataOutputStream(lllIlllllllIllI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static OutputStream openOutputStream(String lllIlllllllIIII) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ImplFactory.getCGFImplementation(lllIlllllllIIII).openOutputStream(lllIlllllllIIII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static InputStream openInputStream(String lllIlllllllIIll) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ImplFactory.getCGFImplementation(lllIlllllllIIll).openInputStream(lllIlllllllIIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static DataInputStream openDataInputStream(String lllIllllllllIIl) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ImplFactory.getCGFImplementation(lllIllllllllIIl).openDataInputStream(lllIllllllllIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
