package org.microemu.app.classloader;

import emu.at;
import emu.cK968;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.StringTokenizer;
import org.microemu.app.util.IOUtils;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/classloader/ExtensionsClassLoader.class */
public class ExtensionsClassLoader extends URLClassLoader {
    public /* synthetic */ AccessControlContext a;
    private static short[] fD = new short[6];

    public ExtensionsClassLoader(URL[] llIlllIlIIllIll, ClassLoader llIlllIlIIllIlI) {
        super(llIlllIlIIllIll, llIlllIlIIllIlI);
        this.a = AccessController.getContext();
    }

    @Override // java.net.URLClassLoader
    public void addURL(URL llIlllIlIIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.addURL(llIlllIlIIlIIll);
        }
    }

    static {
        mS_i0(fD);
    }

    public void addClasspath(String llIlllIlIIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        StringTokenizer llIlllIlIIIlIII = new StringTokenizer(llIlllIlIIIlIIl, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903645469));
        while (llIlllIlIIIlIII.hasMoreTokens()) {
            try {
                String strNextToken = llIlllIlIIIlIII.nextToken();
                if (strNextToken.startsWith(mS(cK968.K[14] - 586648939, cK968.K[5] - 1168746786, cK968.K[4] - 903645154))) {
                    addURL(new URL(strNextToken));
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    addURL(new URL(IOUtils.getCanonicalFileURL(new File(strNextToken))));
                }
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (MalformedURLException llIlllIlIIIlIll) {
                throw new Error(llIlllIlIIIlIll);
            }
        }
    }

    @Override // java.lang.ClassLoader
    public URL getResource(String llIlllIIllllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            URL url = (URL) AccessController.doPrivileged(new at(this, llIlllIIllllllI), this.a);
            if (url != null) {
                return url;
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return super.getResource(llIlllIIllllllI);
        } catch (PrivilegedActionException e) {
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -27099;
        sArr[1] = 19545;
        sArr[2] = 5592;
        sArr[3] = 30797;
        sArr[4] = 5222;
        sArr[5] = -6080;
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
