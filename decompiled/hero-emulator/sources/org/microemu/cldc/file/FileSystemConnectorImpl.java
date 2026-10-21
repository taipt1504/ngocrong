package org.microemu.cldc.file;

import emu.bn;
import emu.cK968;
import java.io.IOException;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.List;
import java.util.Vector;
import org.microemu.microedition.ImplementationUnloadable;
import org.microemu.microedition.io.ConnectorAdapter;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/file/FileSystemConnectorImpl.class */
public class FileSystemConnectorImpl extends ConnectorAdapter implements ImplementationUnloadable {
    public static final /* synthetic */ String PROTOCOL;
    public /* synthetic */ String c;
    private static short[] fD = new short[24];
    public /* synthetic */ AccessControlContext b = AccessController.getContext();
    public /* synthetic */ List a = new Vector();

    @Override // org.microemu.microedition.io.ConnectorAdapter, org.microemu.microedition.io.ConnectorDelegate
    public javax.microedition.io.Connection open(String llIlIIIlIIlIllI, int i, boolean z) throws IOException {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!llIlIIIlIIlIllI.startsWith(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688161, ((cK968.K[4] + 520) ^ 94) - 903645611))) {
            throw new IOException(mS(cK968.K[14] - 586648933, cK968.K[5] - 1168746774, cK968.K[4] - 903644448) + llIlIIIlIIlIllI);
        }
        javax.microedition.io.Connection connection = (javax.microedition.io.Connection) a(new bn(this, llIlIIIlIIlIllI), this.b);
        this.a.add(connection);
        return connection;
    }

    static {
        mS_i0(fD);
        PROTOCOL = mS(0, 7, 43013);
    }

    public FileSystemConnectorImpl(String llIlIIIlIIllllI) {
        this.c = llIlIIIlIIllllI;
    }

    public static String a(FileSystemConnectorImpl llIlIIIlIIIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llIlIIIlIIIIIll.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.microedition.ImplementationUnloadable
    public void unregisterImplementation() throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            FileSystem.unregisterImplementation(this);
        }
    }

    public static Object a(PrivilegedExceptionAction llIlIIIlIIIllII, AccessControlContext llIlIIIlIIIlIll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return AccessController.doPrivileged(llIlIIIlIIIllII, llIlIIIlIIIlIll);
        } catch (PrivilegedActionException llIlIIIlIIIllIl) {
            if (llIlIIIlIIIllIl.getCause() instanceof IOException) {
                throw ((IOException) llIlIIIlIIIllIl.getCause());
            }
            throw new IOException(llIlIIIlIIIllIl.toString());
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -12765;
        sArr[1] = 13413;
        sArr[2] = 15842;
        sArr[3] = 12377;
        sArr[4] = -5010;
        sArr[5] = 16462;
        sArr[6] = 9800;
        sArr[7] = -28097;
        sArr[8] = -12668;
        sArr[9] = -30473;
        sArr[10] = 5079;
        sArr[11] = -17746;
        sArr[12] = -18378;
        sArr[13] = -9667;
        sArr[14] = -26223;
        sArr[15] = -8410;
        sArr[16] = -20918;
        sArr[17] = -15264;
        sArr[18] = 15889;
        sArr[19] = -24508;
        sArr[20] = -7073;
        sArr[21] = -32649;
        sArr[22] = 32308;
        sArr[23] = 23055;
    }

    private static String mS(int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = (cK968.K[(i + i4) & 15] ^ (i3 + (i4 * 31))) & 65535;
            int i6 = (fD[i + i4] - ((i4 & 7) * 13)) & 65535;
            cArr[i4] = (char) ((((i6 << 5) | (i6 >>> 11)) & 65535) ^ i5);
        }
        return new String(cArr);
    }
}
