package org.microemu.app.ui.swing;

import emu.cK968;
import java.io.File;
import java.util.Hashtable;
import javax.swing.filechooser.FileFilter;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/ExtensionFileFilter.class */
public class ExtensionFileFilter extends FileFilter {
    public /* synthetic */ Hashtable b = new Hashtable();
    public /* synthetic */ String a;

    public void addExtension(String llllllllIIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b.put(llllllllIIIlllI.toLowerCase(), this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v32, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    public boolean accept(File llllllllIIlIlll) {
        String lowerCase;
        String name;
        int iLastIndexOf;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llllllllIIlIlll != null) {
            if (llllllllIIlIlll.isDirectory()) {
                return ((cK968.K[11] + 249) ^ 885) - 790947334;
            }
            if (llllllllIIlIlll == null || (iLastIndexOf = (name = llllllllIIlIlll.getName()).lastIndexOf(cK968.K[4] ^ 903688136)) <= 0 || iLastIndexOf >= name.length() - (((cK968.K[4] + 520) ^ 94) - 903688623)) {
                lowerCase = null;
            } else {
                lowerCase = name.substring(iLastIndexOf + (cK968.K[14] - 586648939)).toLowerCase();
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            String llllllllIIllIIl = lowerCase;
            if (llllllllIIllIIl != null && this.b.get(llllllllIIllIIl) != null) {
                return cK968.K[5] - 1168746790;
            }
        }
        return cK968.K[4] - 903688166;
    }

    public String getDescription() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public ExtensionFileFilter(String llllllllIlIIlII) {
        this.a = llllllllIlIIlII;
    }
}
