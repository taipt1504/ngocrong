package org.microemu.app.util;

import emu.cK968;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.util.Hashtable;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/ResURLStreamHandler.class */
public class ResURLStreamHandler extends URLStreamHandler {
    public /* synthetic */ Hashtable a;

    @Override // java.net.URLStreamHandler
    public URLConnection openConnection(URL llIlIIlIlllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new ResURLConnection(llIlIIlIlllIIII, this.a);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public ResURLStreamHandler(Hashtable llIlIIlIlllIllI) {
        this.a = llIlIIlIlllIllI;
    }
}
