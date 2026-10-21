package org.microemu.app.classloader;

import emu.cK968;
import emu.ck;
import emu.cm;
import java.io.InputStream;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/classloader/ClassPreprocessor.class */
public class ClassPreprocessor {
    public static byte[] instrument(InputStream lIllllIllllIIll, InstrumentationConfig lIllllIllllIIlI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        ck lIllllIllllIIIl = new ck(lIllllIllllIIll);
        cm cmVar = new cm(((cK968.K[11] + 249) ^ 885) - 790947335);
        lIllllIllllIIIl.a(new ChangeCallsClassVisitor(cmVar, lIllllIllllIIlI), cK968.K[4] ^ 903688166);
        return cmVar.a();
    }
}
