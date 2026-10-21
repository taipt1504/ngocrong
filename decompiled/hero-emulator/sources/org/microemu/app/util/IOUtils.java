package org.microemu.app.util;

import emu.cK968;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Writer;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/IOUtils.class */
public class IOUtils {
    private static short[] fD = new short[11];

    public static void closeQuietly(OutputStream llIIlIllIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIlIllIIlllI != null) {
            try {
                llIIlIllIIlllI.close();
            } catch (IOException e) {
                return;
            }
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
    }

    public static void closeQuietly(Writer llIIlIllIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIlIllIIlIIl != null) {
            try {
                llIIlIllIIlIIl.close();
            } catch (IOException e) {
                return;
            }
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public static void copyFile(File llIIlIlllIllll, File llIIlIlllIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        FileInputStream llIIlIlllIllIl = null;
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(llIIlIlllIllll);
                llIIlIlllIllIl = fileInputStream;
                copyToFile(fileInputStream, llIIlIlllIlllI);
                closeQuietly(llIIlIlllIllIl);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (Throwable th) {
                closeQuietly(llIIlIlllIllIl);
                throw th;
            }
        } catch (FileNotFoundException llIIlIllllIIII) {
            throw new RuntimeException(llIIlIllllIIII);
        }
    }

    public static void closeQuietly(InputStream llIIlIllIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIlIllIlIIll != null) {
            try {
                llIIlIllIlIIll.close();
            } catch (IOException e) {
                return;
            }
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    public static String getCanonicalFileURL(File file) {
        ?? Replace;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String path = file.getAbsoluteFile().getPath();
        if (File.separatorChar != ((cK968.K[11] + 249) ^ 885) - 790947288) {
            Replace = path;
            Replace = path.replace(File.separatorChar, (cK968.K[4] ^ 903688137) == true ? (char) 1 : (char) 0);
        }
        Replace = path;
        boolean zStartsWith = (Replace == true ? 1 : 0).startsWith(mS(((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648938, cK968.K[5] - 1168703617));
        ?? r8 = Replace;
        if (!zStartsWith) {
            if ((Replace == true ? 1 : 0).startsWith(mS(cK968.K[4] - 903688164, cK968.K[7] ^ 249687420, ((cK968.K[12] ^ 401) + 864) ^ 1055457106))) {
                r8 = mS(((cK968.K[6] + 244) ^ 242) - 368121914, ((cK968.K[6] + 388) ^ 247) - 368122285, (-1518143517) + cK968.K[9]) + (Replace == true ? 1 : 0);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                r8 = mS(cK968.K[3] ^ 954838594, cK968.K[13] - 570463772, ((cK968.K[2] + 714) ^ 165) - 1318546223) + (Replace == true ? 1 : 0);
            }
        }
        return mS(cK968.K[12] ^ 1055413688, cK968.K[9] - 1518186686, ((cK968.K[9] ^ 808) + 936) ^ 1518149166) + r8;
    }

    public static String getCanonicalFileClassLoaderURL(File llIIlIlllllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String llIIlIlllllIII = getCanonicalFileURL(llIIlIlllllIIl);
        if (llIIlIlllllIIl.isDirectory() && !llIIlIlllllIII.endsWith(mS(((cK968.K[11] + 249) ^ 885) - 790947333, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903645395))) {
            llIIlIlllllIII = llIIlIlllllIII + mS(cK968.K[14] - 586648938, cK968.K[5] - 1168746790, cK968.K[4] - 903644937);
        }
        return llIIlIlllllIII;
    }

    public static void copyToFile(InputStream llIIlIllIllllI, File llIIlIllIlllIl) throws FileNotFoundException {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        FileOutputStream llIIlIllIlllII = null;
        try {
            try {
                llIIlIllIlllII = new FileOutputStream(llIIlIllIlllIl);
                byte[] bArr = new byte[((cK968.K[11] + 249) ^ 885) - 790946311];
                do {
                    int i3 = llIIlIllIllllI.read(bArr);
                    if (i3 == (cK968.K[4] ^ (-903688167))) {
                        closeQuietly(llIIlIllIlllII);
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                        return;
                    }
                    llIIlIllIlllII.write(bArr, ((cK968.K[4] + 520) ^ 94) - 903688624, i3);
                    i = cK968.K[1];
                } while (((i * (i + 1)) & 1) == 0);
                throw null;
            } catch (IOException llIIlIllIlllll) {
                throw new RuntimeException(llIIlIllIlllll);
            }
        } catch (Throwable th) {
            closeQuietly(llIIlIllIlllII);
            throw th;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -25052;
        sArr[1] = 3178;
        sArr[2] = -10802;
        sArr[3] = 12338;
        sArr[4] = 29769;
        sArr[5] = 28709;
        sArr[6] = 32240;
        sArr[7] = 16947;
        sArr[8] = 11913;
        sArr[9] = -7940;
        sArr[10] = 7150;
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
