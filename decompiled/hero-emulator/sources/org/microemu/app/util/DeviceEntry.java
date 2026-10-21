package org.microemu.app.util;

import emu.cK968;
import emu.class_b;
import emu.class_d;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import org.microemu.EmulatorContext;
import org.microemu.app.Common;
import org.microemu.app.Config;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/DeviceEntry.class */
public class DeviceEntry {
    public /* synthetic */ String c;
    public /* synthetic */ boolean d;
    public /* synthetic */ boolean e;
    public /* synthetic */ String b;
    public /* synthetic */ EmulatorContext g;
    public /* synthetic */ String a;
    public /* synthetic */ String f;
    private static short[] fD = new short[10];

    /* JADX WARN: Type inference failed for: r5v4, types: [boolean, int] */
    public DeviceEntry(String llIlIIlIIIIIIll, String llIlIIlIIIIIIlI, String llIlIIlIIIIIIIl, boolean llIlIIlIIIIIIII) {
        this(llIlIIlIIIIIIll, llIlIIlIIIIIIlI, llIlIIlIIIIIIIl, llIlIIlIIIIIIII, (boolean) (((cK968.K[11] + 249) ^ 885) - 790947334));
    }

    static {
        mS_i0(fD);
    }

    public String getName() {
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

    /* JADX WARN: Type inference failed for: r5v4, types: [boolean, int] */
    public DeviceEntry(String llIlIIIlllIIIIl, String llIlIIIlllIIIII, boolean llIlIIIllIlllll, String llIlIIIllIllllI, EmulatorContext llIlIIIllIlllIl) {
        this(llIlIIIlllIIIIl, llIlIIIlllIIIII, (String) null, llIlIIIllIlllll, (boolean) (((cK968.K[11] + 249) ^ 885) - 790947334));
        this.f = llIlIIIllIllllI;
        this.g = llIlIIIllIlllIl;
    }

    public void setDefaultDevice(boolean llIlIIIlIlIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.d = llIlIIIlIlIllIl;
        }
    }

    public DeviceEntry(String llIlIIIllllIIll, String llIlIIIllllIIlI, String llIlIIIllllIIIl, boolean llIlIIIllllIIII, boolean llIlIIIlllIllll) {
        this.a = llIlIIIllllIIll;
        this.b = llIlIIIllllIIlI;
        this.c = llIlIIIllllIIIl;
        this.d = llIlIIIllllIIII;
        this.e = llIlIIIlllIllll;
    }

    public String getFileName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public String toString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.d) {
            return this.a;
        }
        String str = this.a + mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688172, ((cK968.K[4] + 520) ^ 94) - 903645554);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return str;
    }

    public boolean canRemove() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.e;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public boolean isDefaultDevice() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v32, types: [boolean, int] */
    public String getDescriptorLocation() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.c == null) {
            URL[] urlArr = new URL[((cK968.K[11] + 249) ^ 885) - 790947334];
            try {
                urlArr[cK968.K[4] ^ 903688166] = new File(Config.getConfigPath(), this.b).toURI().toURL();
                ClassLoader llIlIIIllIIlllI = Common.createExtensionsClassLoader(urlArr);
                class_d llIlIIIllIIllIl = (class_d) Class.forName(this.f, ((cK968.K[4] + 520) ^ 94) - 903688623, llIlIIIllIIlllI).newInstance();
                class_b llIlIIIllIIllII = new class_b(this.g);
                llIlIIIllIIllIl.a(llIlIIIllIIllII);
                this.c = llIlIIIllIIllIl.getDescriptorLocation();
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (IOException llIlIIIllIIIlll) {
                throw new RuntimeException(llIlIIIllIIIlll);
            } catch (ClassNotFoundException llIlIIIllIIlIlI) {
                Logger.error((Throwable) llIlIIIllIIlIlI);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (IllegalAccessException llIlIIIllIIlIII) {
                Logger.error((Throwable) llIlIIIllIIlIII);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (InstantiationException llIlIIIllIIlIIl) {
                Logger.error((Throwable) llIlIIIllIIlIIl);
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (MalformedURLException llIlIIIllIIlIll) {
                Logger.error((Throwable) llIlIIIllIIlIll);
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        return this.c;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [boolean, int] */
    public boolean equals(DeviceEntry llIlIIIlIlIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llIlIIIlIlIIlll == null ? ((cK968.K[11] + 249) ^ 885) - 790947335 : llIlIIIlIlIIlll.getDescriptorLocation().equals(getDescriptorLocation());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setFileName(String llIlIIIlIlllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b = llIlIIIlIlllIIl;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 9760;
        sArr[1] = -2970;
        sArr[2] = -31261;
        sArr[3] = -1956;
        sArr[4] = -11155;
        sArr[5] = -1971;
        sArr[6] = -12728;
        sArr[7] = 12923;
        sArr[8] = -31127;
        sArr[9] = -1830;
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
