package org.microemu.cldc.file;

import emu.bo;
import emu.bp;
import emu.bq;
import emu.br;
import emu.bs;
import emu.bu;
import emu.bw;
import emu.bx;
import emu.by;
import emu.bz;
import emu.cK968;
import emu.class_bA;
import emu.class_bB;
import emu.class_bC;
import emu.class_bD;
import emu.class_bE;
import emu.class_bF;
import emu.class_bG;
import emu.class_bH;
import emu.class_bI;
import emu.class_bJ;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.Enumeration;
import java.util.Vector;
import javax.microedition.io.file.ConnectionClosedException;
import javax.microedition.io.file.FileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/file/FileSystemFileConnection.class */
public class FileSystemFileConnection implements FileConnection {
    public /* synthetic */ OutputStream k;
    public /* synthetic */ InputStream j;
    public /* synthetic */ boolean g;
    public /* synthetic */ String a;
    public /* synthetic */ FileSystemConnectorImpl i;
    public static /* synthetic */ boolean m;
    public /* synthetic */ File e;
    public /* synthetic */ boolean f;
    public /* synthetic */ Throwable h = null;
    public /* synthetic */ String d;
    public /* synthetic */ File b;
    public /* synthetic */ AccessControlContext l;
    public /* synthetic */ String c;
    private static short[] fD = new short[379];

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [char, int] */
    @Override // javax.microedition.io.file.FileConnection
    public String getName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        if (this.f) {
            return "";
        }
        if (!this.g) {
            return this.e.getName();
        }
        String str = this.e.getName() + ((char) (((cK968.K[11] + 249) ^ 885) - 790947288));
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return str;
    }

    @Override // javax.microedition.io.file.FileConnection
    public void create() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            b();
            a(new class_bD(this));
        }
    }

    @Override // javax.microedition.io.file.FileConnection
    public Enumeration list(String lIIlIIlIIIllII, boolean lIIlIIlIIIlIll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        return (Enumeration) a(new br(this, lIIlIIlIIIllII, lIIlIIlIIIlIll));
    }

    public static File getRoot(String lIIlIIllllIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            if (lIIlIIllllIIlI != null) {
                File file = new File(lIIlIIllllIIlI);
                if (file.isDirectory()) {
                    return file;
                }
                throw new RuntimeException(mS(cK968.K[9] - 1518186625, ((cK968.K[9] ^ 808) + 936) ^ 1518188424, ((cK968.K[0] + 194) ^ 441) - 1240713818) + file.getAbsolutePath());
            }
            File lIIlIIllllIlIl = new File(System.getProperty(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688175, ((cK968.K[4] + 520) ^ 94) - 903645573)) + mS(cK968.K[14] - 586648931, cK968.K[5] - 1168746765, cK968.K[4] - 903644203));
            if (!lIIlIIllllIlIl.exists()) {
                if (!lIIlIIllllIlIl.mkdirs()) {
                    throw new RuntimeException(mS(cK968.K[7] ^ 249687390, ((cK968.K[12] ^ 401) + 864) ^ 1055414162, ((cK968.K[6] + 244) ^ 242) - 368076932) + lIIlIIllllIlIl.getAbsolutePath());
                }
                File lIIlIIllllIllI = new File(lIIlIIllllIlIl, mS(((cK968.K[6] + 388) ^ 247) - 368122223, (-1518186690) + cK968.K[9], cK968.K[3] ^ 954797970));
                if (!lIIlIIllllIllI.exists()) {
                    lIIlIIllllIllI.mkdirs();
                }
                File lIIlIIllllIllI2 = new File(lIIlIIllllIlIl, mS(cK968.K[13] - 570463710, ((cK968.K[2] + 714) ^ 165) - 1318589270, cK968.K[12] ^ 1055454278));
                if (!lIIlIIllllIllI2.exists()) {
                    lIIlIIllllIllI2.mkdirs();
                }
            }
            return lIIlIIllllIlIl;
        } catch (SecurityException lIIlIIllllIIll) {
            System.out.println(mS((-570463682) + cK968.K[13], cK968.K[6] ^ 368121804, ((cK968.K[15] ^ 262) + 4) ^ 503769486) + lIIlIIllllIIll);
            return null;
        }
    }

    public void b() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.e == null) {
            if (this.h != null) {
                this.h.printStackTrace();
            }
            throw new ConnectionClosedException(mS(((cK968.K[11] + 249) ^ 885) - 790947218, cK968.K[4] ^ 903688191, ((cK968.K[4] + 520) ^ 94) - 903640940));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v44, types: [char, int] */
    @Override // javax.microedition.io.file.FileConnection
    public String getPath() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        if (this.f) {
            return mS(((cK968.K[11] + 249) ^ 885) - 790947193, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903640471) + this.d + ((char) (cK968.K[14] - 586648893));
        }
        int lIIlIIlIlIIllI = this.d.lastIndexOf(cK968.K[5] - 1168746744);
        if (lIIlIIlIlIIllI != cK968.K[4] - 903688167) {
            return mS(((cK968.K[6] + 388) ^ 247) - 368122145, (-1518186690) + cK968.K[9], cK968.K[3] ^ 954798680) + this.d.substring(cK968.K[13] - 570463775, lIIlIIlIlIIllI + (((cK968.K[2] + 714) ^ 165) - 1318589270));
        }
        String strMS = mS(cK968.K[7] ^ 249687539, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368073761);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return strMS;
    }

    @Override // javax.microedition.io.file.FileConnection
    public void truncate(long lIIlIIIIllIlII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            b();
            a(new class_bA(this, lIIlIIIIllIlII));
        }
    }

    public static long a(File lIIlIIIIIIlIII, boolean lIIlIIIIIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return b(lIIlIIIIIIlIII, lIIlIIIIIIIlll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.io.file.FileConnection
    public void delete() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            b();
            a(new class_bE(this));
        }
    }

    @Override // javax.microedition.io.file.FileConnection
    public boolean canWrite() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        return a(new class_bC(this));
    }

    @Override // javax.microedition.io.file.FileConnection
    public boolean canRead() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        return a(new class_bB(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    @Override // javax.microedition.io.file.FileConnection
    public OutputStream openOutputStream(long lIIlIIIllIllII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        a();
        if (this.k != null) {
            throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790947192, cK968.K[4] ^ 903688189, ((cK968.K[4] + 520) ^ 94) - 903639940));
        }
        truncate(lIIlIIIllIllII);
        return a((boolean) (cK968.K[14] - 586648939));
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    public long a(String lIIlIIIlIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (m) {
            throw new SecurityException(mS(((cK968.K[11] + 249) ^ 885) - 790947165, cK968.K[4] ^ 903688135, ((cK968.K[4] + 520) ^ 94) - 903642667));
        }
        try {
            return ((Long) a(new by(this, this.e.getClass().getMethod(lIIlIIIlIIIlll, new Class[cK968.K[14] - 586648940])))).longValue();
        } catch (IOException lIIlIIIlIIlIIl) {
            throw new RuntimeException(lIIlIIIlIIlIIl);
        } catch (NoSuchMethodException e) {
            m = cK968.K[5] - 1168746790;
            throw new SecurityException(mS(cK968.K[4] - 903687996, cK968.K[7] ^ 249687388, ((cK968.K[12] ^ 401) + 864) ^ 1055450122));
        }
    }

    public static File b(FileSystemFileConnection lIIlIIIIIllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIlIIIIIllIII.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    @Override // javax.microedition.io.file.FileConnection, javax.microedition.io.OutputConnection
    public OutputStream openOutputStream() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return a((boolean) (((cK968.K[11] + 249) ^ 885) - 790947335));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.io.file.FileConnection
    public void rename(String lIIlIIIllIIlII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        if (lIIlIIIllIIlII.indexOf(((cK968.K[11] + 249) ^ 885) - 790947288) != (cK968.K[4] ^ (-903688167))) {
            throw new IllegalArgumentException(mS(((cK968.K[4] + 520) ^ 94) - 903688421, cK968.K[14] - 586648907, cK968.K[5] - 1168699869) + lIIlIIIllIIlII);
        }
        a(new bw(this, lIIlIIIllIIlII));
        this.d = getPath() + lIIlIIIllIIlII;
    }

    public static boolean a(class_bJ lIIlIIlllllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((Boolean) AccessController.doPrivileged(lIIlIIlllllIll)).booleanValue();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.io.Connection
    public void close() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.e != null) {
            if (this.i != null) {
                this.i.a.remove(this);
            }
            this.h = new Throwable();
            this.h.fillInStackTrace();
            this.e = null;
        }
    }

    public static File d(FileSystemFileConnection lIIlIIIIIIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIlIIIIIIllII.e;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [char, int] */
    @Override // javax.microedition.io.file.FileConnection
    public String getURL() {
        String strMS;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        StringBuilder sbAppend = new StringBuilder().append(mS(((cK968.K[11] + 249) ^ 885) - 790947099, cK968.K[4] ^ 903688161, ((cK968.K[4] + 520) ^ 94) - 903653263)).append(this.c).append((char) (cK968.K[14] - 586648893)).append(this.d);
        if (this.g) {
            strMS = mS(cK968.K[5] - 1168746649, cK968.K[4] - 903688165, cK968.K[7] ^ 249647460);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            strMS = "";
        }
        return sbAppend.append(strMS).toString();
    }

    @Override // javax.microedition.io.file.FileConnection, javax.microedition.io.OutputConnection
    public DataOutputStream openDataOutputStream() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new DataOutputStream(openOutputStream());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static File b(FileSystemFileConnection lIIlIIIIIlllIl, File lIIlIIIIIlllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lIIlIIIIIlllIl.e = lIIlIIIIIlllII;
        return lIIlIIIIIlllII;
    }

    public Object a(PrivilegedExceptionAction lIIlIIllllllll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return FileSystemConnectorImpl.a(lIIlIIllllllll, this.l);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static boolean a(FileSystemFileConnection lIIlIIIIIlIIIl, boolean lIIlIIIIIlIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lIIlIIIIIlIIIl.g = lIIlIIIIIlIIII;
        return lIIlIIIIIlIIII;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long b(File lIIlIIlIlllIll, boolean lIIlIIlIlllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        long lIIlIIlIlllIIl = 0;
        File[] lIIlIIlIlllIII = lIIlIIlIlllIll.listFiles();
        if (lIIlIIlIlllIII == null) {
            return 0L;
        }
        int lIIlIIlIllllII = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lIIlIIlIllllII < lIIlIIlIlllIII.length) {
            File lIIlIIlIllllIl = lIIlIIlIlllIII[lIIlIIlIllllII];
            if (lIIlIIlIlllIlI && lIIlIIlIllllIl.isDirectory()) {
                lIIlIIlIlllIIl += b(lIIlIIlIllllIl, cK968.K[4] ^ 903688167);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                lIIlIIlIlllIIl += lIIlIIlIllllIl.length();
            }
            lIIlIIlIllllII++;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return lIIlIIlIlllIIl;
    }

    @Override // javax.microedition.io.file.FileConnection
    public boolean exists() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        return a(new class_bG(this));
    }

    @Override // javax.microedition.io.file.FileConnection
    public void mkdir() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            b();
            a(new bq(this));
        }
    }

    public void a() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.g) {
            throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790947092, cK968.K[4] ^ 903688132, ((cK968.K[4] + 520) ^ 94) - 903652491));
        }
    }

    @Override // javax.microedition.io.file.FileConnection
    public long directorySize(boolean lIIlIIllIIIllI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        return ((Long) a(new class_bF(this, lIIlIIllIIIllI))).longValue();
    }

    @Override // javax.microedition.io.file.FileConnection
    public long totalSize() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        if (this.b != null) {
            return a(mS(((cK968.K[11] + 249) ^ 885) - 790947058, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903655472));
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return -1L;
    }

    public static InputStream a(FileSystemFileConnection lIIIlllllIllIl, InputStream inputStream) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lIIIlllllIllIl.j = null;
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [char, int] */
    public static Enumeration a(String lIIlIIlllIIlIl, String lIIlIIlllIIlII) {
        File[] lIIlIIlllIIIll;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIlIIlllIIlII != null) {
            File[] fileArr = new File[((cK968.K[11] + 249) ^ 885) - 790947334];
            lIIlIIlllIIIll = fileArr;
            fileArr[cK968.K[4] ^ 903688166] = getRoot(lIIlIIlllIIlIl + lIIlIIlllIIlII);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            File[] fileArrListFiles = getRoot(lIIlIIlllIIlIl).listFiles();
            lIIlIIlllIIIll = fileArrListFiles;
            if (fileArrListFiles == null) {
                return new Vector().elements();
            }
        }
        Vector lIIlIIlllIIIlI = new Vector();
        int lIIlIIlllIIllI = ((cK968.K[4] + 520) ^ 94) - 903688624;
        while (lIIlIIlllIIllI < lIIlIIlllIIIll.length) {
            File file = lIIlIIlllIIIll[lIIlIIlllIIllI];
            if (!file.isHidden() && file.isDirectory()) {
                lIIlIIlllIIIlI.add(file.getName() + ((char) (cK968.K[14] - 586648893)));
            }
            lIIlIIlllIIllI++;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return lIIlIIlllIIIlI.elements();
    }

    @Override // javax.microedition.io.file.FileConnection
    public boolean isDirectory() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        return this.g;
    }

    public static OutputStream a(FileSystemFileConnection lIIIlllllIlIIl, OutputStream outputStream) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lIIIlllllIlIIl.k = null;
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    public void a(String lIIlIIIlIlIlII, Boolean lIIlIIIlIlIIll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (m) {
            throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790947165, cK968.K[4] ^ 903688135, ((cK968.K[4] + 520) ^ 94) - 903642667));
        }
        try {
            Class<?> cls = this.e.getClass();
            Class<?>[] clsArr = new Class[cK968.K[14] - 586648939];
            clsArr[cK968.K[5] - 1168746791] = Boolean.TYPE;
            Method lIIlIIIlIlIlll = cls.getMethod(lIIlIIIlIlIlII, clsArr);
            a(new bx(this, lIIlIIIlIlIlll, lIIlIIIlIlIIll));
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (NoSuchMethodException e) {
            m = cK968.K[4] - 903688165;
            throw new IOException(mS(cK968.K[7] ^ 249687511, ((cK968.K[12] ^ 401) + 864) ^ 1055414190, ((cK968.K[6] + 244) ^ 242) - 368075957));
        }
    }

    @Override // javax.microedition.io.file.FileConnection, javax.microedition.io.InputConnection
    public DataInputStream openDataInputStream() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new DataInputStream(openInputStream());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [char, int] */
    public static Enumeration a(FileSystemFileConnection lIIIlllllllIIl, String str, boolean lIIIllllllIlII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!lIIIlllllllIIl.e.isDirectory()) {
            throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790947045, cK968.K[4] ^ 903688182, ((cK968.K[4] + 520) ^ 94) - 903654934) + lIIIlllllllIIl.e.getAbsolutePath());
        }
        File[] fileArrListFiles = lIIIlllllllIIl.e.listFiles((FilenameFilter) null);
        if (fileArrListFiles == null) {
            return new Vector().elements();
        }
        Vector lIIIlllllllIll = new Vector();
        int lIIIllllllllII = cK968.K[14] - 586648940;
        while (lIIIllllllllII < fileArrListFiles.length) {
            File lIIIllllllllIl = fileArrListFiles[lIIIllllllllII];
            if (lIIIllllllIlII || !lIIIllllllllIl.isHidden()) {
                if (lIIIllllllllIl.isDirectory()) {
                    lIIIlllllllIll.add(lIIIllllllllIl.getName() + ((char) (cK968.K[5] - 1168746744)));
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    lIIIlllllllIll.add(lIIIllllllllIl.getName());
                }
            }
            lIIIllllllllII++;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return lIIIlllllllIll.elements();
    }

    @Override // javax.microedition.io.file.FileConnection
    public long fileSize() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        return ((Long) a(new class_bH(this))).longValue();
    }

    @Override // javax.microedition.io.file.FileConnection
    public void setFileConnection(String str) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            b();
        }
    }

    public static String a(FileSystemFileConnection lIIlIIIIlIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIlIIIIlIIIIl.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.io.file.FileConnection, javax.microedition.io.InputConnection
    public InputStream openInputStream() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        a();
        if (this.j != null) {
            throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790947029, cK968.K[4] ^ 903688188, ((cK968.K[4] + 520) ^ 94) - 903654152));
        }
        this.j = (InputStream) a(new bs(this));
        return this.j;
    }

    @Override // javax.microedition.io.file.FileConnection
    public long usedSize() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return fileSize();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public OutputStream a(boolean lIIlIIIlllIlIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        a();
        if (this.k != null) {
            throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790947192, cK968.K[4] ^ 903688189, ((cK968.K[4] + 520) ^ 94) - 903639940));
        }
        this.k = (OutputStream) a(new bu(this, lIIlIIIlllIlIl));
        return this.k;
    }

    @Override // javax.microedition.io.file.FileConnection
    public void setWritable(boolean lIIlIIIIlllIlI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        if (lIIlIIIIlllIlI) {
            a(mS(((cK968.K[11] + 249) ^ 885) - 790947003, cK968.K[4] ^ 903688173, ((cK968.K[4] + 520) ^ 94) - 903649635), Boolean.valueOf(lIIlIIIIlllIlI));
            return;
        }
        a(new bz(this));
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // javax.microedition.io.file.FileConnection
    public void setReadable(boolean lIIlIIIlIIIIII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            b();
            a(mS(((cK968.K[11] + 249) ^ 885) - 790946992, cK968.K[4] ^ 903688173, ((cK968.K[4] + 520) ^ 94) - 903648972), Boolean.valueOf(lIIlIIIlIIIIII));
        }
    }

    @Override // javax.microedition.io.file.FileConnection
    public void setHidden(boolean z) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            b();
        }
    }

    public static String c(FileSystemFileConnection lIIlIIIIIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIlIIIIIlIlIl.d;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.io.file.FileConnection
    public boolean isHidden() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        return a(new class_bI(this));
    }

    public static File a(FileSystemFileConnection lIIlIIIIlIIllI, File lIIlIIIIlIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lIIlIIIIlIIllI.b = lIIlIIIIlIIlIl;
        return lIIlIIIIlIIlIl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    @Override // javax.microedition.io.file.FileConnection
    public Enumeration list() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return list((String) null, ((cK968.K[11] + 249) ^ 885) - 790947335);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FileSystemFileConnection(String str, String str2, FileSystemConnectorImpl fileSystemConnectorImpl) throws IOException {
        int iIndexOf = str2.indexOf(((cK968.K[11] + 249) ^ 885) - 790947288);
        if (iIndexOf == (cK968.K[4] ^ (-903688167))) {
            throw new IOException(mS(((cK968.K[4] + 520) ^ 94) - 903688270, cK968.K[14] - 586648927, cK968.K[5] - 1168706694) + str2);
        }
        this.a = str;
        this.i = fileSystemConnectorImpl;
        this.c = str2.substring(cK968.K[4] - 903688166, iIndexOf);
        this.d = str2.substring(iIndexOf + (cK968.K[7] ^ 249687420));
        if (this.d.length() == 0) {
            throw new IOException(mS(((cK968.K[12] ^ 401) + 864) ^ 1055413997, ((cK968.K[6] + 244) ^ 242) - 368121901, ((cK968.K[6] + 388) ^ 247) - 368082190) + str2);
        }
        int iIndexOf2 = this.d.indexOf((-1518186644) + cK968.K[9]);
        this.f = (iIndexOf2 == (cK968.K[3] ^ (-954838594)) || iIndexOf2 == this.d.length() - (cK968.K[13] - 570463774)) ? ((cK968.K[2] + 714) ^ 165) - 1318589270 : cK968.K[12] ^ 1055413694;
        if (this.d.charAt(this.d.length() - (cK968.K[9] - 1518186690)) == (((cK968.K[9] ^ 808) + 936) ^ 1518188476)) {
            this.d = this.d.substring(((cK968.K[0] + 194) ^ 441) - 1240755557, this.d.length() - ((-570463774) + cK968.K[13]));
        }
        this.l = AccessController.getContext();
        AccessController.doPrivileged(new bo(this), this.l);
    }

    @Override // javax.microedition.io.file.FileConnection
    public long lastModified() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        return ((Long) AccessController.doPrivileged(new bp(this), this.l)).longValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [boolean, int] */
    @Override // javax.microedition.io.file.FileConnection
    public boolean isOpen() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.e == null) {
            return cK968.K[4] ^ 903688166;
        }
        ?? r0 = ((cK968.K[11] + 249) ^ 885) - 790947334;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return r0;
    }

    @Override // javax.microedition.io.file.FileConnection
    public long availableSize() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b();
        if (this.b != null) {
            return a(mS(((cK968.K[11] + 249) ^ 885) - 790946968, cK968.K[4] ^ 903688170, ((cK968.K[4] + 520) ^ 94) - 903648321));
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return -1L;
    }

    static {
        mS_i0(fD);
        m = false;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 9762;
        sArr[1] = -27544;
        sArr[2] = 9699;
        sArr[3] = -10148;
        sArr[4] = 31855;
        sArr[5] = 18509;
        sArr[6] = -2488;
        sArr[7] = -23941;
        sArr[8] = -22935;
        sArr[9] = -18214;
        sArr[10] = -23614;
        sArr[11] = 27289;
        sArr[12] = 32757;
        sArr[13] = 23046;
        sArr[14] = 16715;
        sArr[15] = 32615;
        sArr[16] = 24162;
        sArr[17] = -21380;
        sArr[18] = 32249;
        sArr[19] = -8144;
        sArr[20] = -17349;
        sArr[21] = -8105;
        sArr[22] = -20968;
        sArr[23] = 4689;
        sArr[24] = -29015;
        sArr[25] = 28904;
        sArr[26] = 7060;
        sArr[27] = -7575;
        sArr[28] = -24571;
        sArr[29] = 23030;
        sArr[30] = -26277;
        sArr[31] = 8023;
        sArr[32] = 22130;
        sArr[33] = 27756;
        sArr[34] = 15881;
        sArr[35] = -24563;
        sArr[36] = -27633;
        sArr[37] = -6065;
        sArr[38] = 1382;
        sArr[39] = -9443;
        sArr[40] = 7905;
        sArr[41] = -32684;
        sArr[42] = -5176;
        sArr[43] = -27995;
        sArr[44] = -26827;
        sArr[45] = 14670;
        sArr[46] = 4615;
        sArr[47] = 37;
        sArr[48] = -20694;
        sArr[49] = 21728;
        sArr[50] = 7521;
        sArr[51] = 4348;
        sArr[52] = -31489;
        sArr[53] = -12065;
        sArr[54] = 9556;
        sArr[55] = 23341;
        sArr[56] = -18701;
        sArr[57] = 28772;
        sArr[58] = -1069;
        sArr[59] = -21836;
        sArr[60] = 26440;
        sArr[61] = 24895;
        sArr[62] = 6694;
        sArr[63] = -32748;
        sArr[64] = 22125;
        sArr[65] = -19434;
        sArr[66] = 1427;
        sArr[67] = 20597;
        sArr[68] = 3200;
        sArr[69] = 16506;
        sArr[70] = 15829;
        sArr[71] = -9544;
        sArr[72] = -29044;
        sArr[73] = 28917;
        sArr[74] = 27593;
        sArr[75] = -1522;
        sArr[76] = -88;
        sArr[77] = -13897;
        sArr[78] = -11905;
        sArr[79] = 16287;
        sArr[80] = 5780;
        sArr[81] = 9370;
        sArr[82] = 21933;
        sArr[83] = 16486;
        sArr[84] = 23663;
        sArr[85] = -12153;
        sArr[86] = 30154;
        sArr[87] = 23175;
        sArr[88] = -20901;
        sArr[89] = -16122;
        sArr[90] = -7226;
        sArr[91] = -1507;
        sArr[92] = 32695;
        sArr[93] = 10639;
        sArr[94] = -22173;
        sArr[95] = 26463;
        sArr[96] = 5706;
        sArr[97] = -29556;
        sArr[98] = 17929;
        sArr[99] = -28546;
        sArr[100] = -21357;
        sArr[101] = -22513;
        sArr[102] = 15880;
        sArr[103] = -17847;
        sArr[104] = 32399;
        sArr[105] = -5888;
        sArr[106] = 25570;
        sArr[107] = 15033;
        sArr[108] = 16445;
        sArr[109] = -26114;
        sArr[110] = -20173;
        sArr[111] = -6319;
        sArr[112] = -22950;
        sArr[113] = 3196;
        sArr[114] = 3609;
        sArr[115] = 14448;
        sArr[116] = 9349;
        sArr[117] = 153;
        sArr[118] = -14981;
        sArr[119] = -29994;
        sArr[120] = -4324;
        sArr[121] = 12423;
        sArr[122] = -7296;
        sArr[123] = -25787;
        sArr[124] = 22481;
        sArr[125] = 24938;
        sArr[126] = -13889;
        sArr[127] = 32701;
        sArr[128] = 5862;
        sArr[129] = -776;
        sArr[130] = 28053;
        sArr[131] = -28420;
        sArr[132] = -27401;
        sArr[133] = -18261;
        sArr[134] = -2708;
        sArr[135] = 31395;
        sArr[136] = 1771;
        sArr[137] = -1900;
        sArr[138] = 848;
        sArr[139] = 8981;
        sArr[140] = -18527;
        sArr[141] = -18086;
        sArr[142] = -11894;
        sArr[143] = -18550;
        sArr[144] = 9886;
        sArr[145] = -21244;
        sArr[146] = -29275;
        sArr[147] = -8008;
        sArr[148] = -21301;
        sArr[149] = -28406;
        sArr[150] = 11680;
        sArr[151] = 23185;
        sArr[152] = -22809;
        sArr[153] = 152;
        sArr[154] = 25404;
        sArr[155] = -13549;
        sArr[156] = 1940;
        sArr[157] = 27035;
        sArr[158] = 6642;
        sArr[159] = 25722;
        sArr[160] = 1391;
        sArr[161] = -20683;
        sArr[162] = 18096;
        sArr[163] = -13397;
        sArr[164] = -2118;
        sArr[165] = 2970;
        sArr[166] = 10005;
        sArr[167] = 14688;
        sArr[168] = 9526;
        sArr[169] = -21591;
        sArr[170] = 23412;
        sArr[171] = -27958;
        sArr[172] = 20298;
        sArr[173] = -5803;
        sArr[174] = -3588;
        sArr[175] = 2076;
        sArr[176] = -20720;
        sArr[177] = 11542;
        sArr[178] = -10967;
        sArr[179] = 30946;
        sArr[180] = 19699;
        sArr[181] = -16109;
        sArr[182] = 19790;
        sArr[183] = 11011;
        sArr[184] = 22231;
        sArr[185] = -10102;
        sArr[186] = -21696;
        sArr[187] = 15002;
        sArr[188] = 26397;
        sArr[189] = -9916;
        sArr[190] = -7685;
        sArr[191] = 12297;
        sArr[192] = 7968;
        sArr[193] = 1286;
        sArr[194] = -17095;
        sArr[195] = -3886;
        sArr[196] = 9443;
        sArr[197] = 4387;
        sArr[198] = -25282;
        sArr[199] = -21741;
        sArr[200] = 20201;
        sArr[201] = 10392;
        sArr[202] = -25776;
        sArr[203] = -5477;
        sArr[204] = -18654;
        sArr[205] = -11991;
        sArr[206] = 29180;
        sArr[207] = -24582;
        sArr[208] = -6371;
        sArr[209] = 1319;
        sArr[210] = 11686;
        sArr[211] = -18253;
        sArr[212] = 13516;
        sArr[213] = 28840;
        sArr[214] = 11680;
        sArr[215] = -32031;
        sArr[216] = 32549;
        sArr[217] = 30864;
        sArr[218] = -11396;
        sArr[219] = -17687;
        sArr[220] = 32625;
        sArr[221] = 14740;
        sArr[222] = 16843;
        sArr[223] = -24597;
        sArr[224] = 22254;
        sArr[225] = -6876;
        sArr[226] = -27211;
        sArr[227] = -22368;
        sArr[228] = -2885;
        sArr[229] = -24397;
        sArr[230] = -10864;
        sArr[231] = 15089;
        sArr[232] = -18633;
        sArr[233] = 160;
        sArr[234] = 11148;
        sArr[235] = -25861;
        sArr[236] = -12545;
        sArr[237] = -20242;
        sArr[238] = -1964;
        sArr[239] = 30288;
        sArr[240] = -4247;
        sArr[241] = -14961;
        sArr[242] = -6868;
        sArr[243] = -30439;
        sArr[244] = 25891;
        sArr[245] = 10555;
        sArr[246] = -23304;
        sArr[247] = -31943;
        sArr[248] = -16497;
        sArr[249] = -7625;
        sArr[250] = 21217;
        sArr[251] = 23376;
        sArr[252] = 5866;
        sArr[253] = 22747;
        sArr[254] = 12354;
        sArr[255] = 20034;
        sArr[256] = 26455;
        sArr[257] = -6725;
        sArr[258] = 27991;
        sArr[259] = 265;
        sArr[260] = 1298;
        sArr[261] = -30390;
        sArr[262] = 15597;
        sArr[263] = 2888;
        sArr[264] = 6048;
        sArr[265] = 6729;
        sArr[266] = 753;
        sArr[267] = -23646;
        sArr[268] = -18884;
        sArr[269] = -6069;
        sArr[270] = -24302;
        sArr[271] = -12494;
        sArr[272] = -28633;
        sArr[273] = -14867;
        sArr[274] = 3176;
        sArr[275] = -19975;
        sArr[276] = -8702;
        sArr[277] = 326;
        sArr[278] = 29886;
        sArr[279] = -17537;
        sArr[280] = -8362;
        sArr[281] = -32322;
        sArr[282] = 31546;
        sArr[283] = 4991;
        sArr[284] = 24343;
        sArr[285] = -24415;
        sArr[286] = 22665;
        sArr[287] = 5769;
        sArr[288] = 26524;
        sArr[289] = -10942;
        sArr[290] = -7017;
        sArr[291] = -18055;
        sArr[292] = 21884;
        sArr[293] = -32386;
        sArr[294] = 7377;
        sArr[295] = 17292;
        sArr[296] = 5968;
        sArr[297] = -13823;
        sArr[298] = 717;
        sArr[299] = 27410;
        sArr[300] = 28322;
        sArr[301] = 8379;
        sArr[302] = 26740;
        sArr[303] = 22164;
        sArr[304] = 32663;
        sArr[305] = 1419;
        sArr[306] = 19646;
        sArr[307] = 16724;
        sArr[308] = -31387;
        sArr[309] = -18023;
        sArr[310] = 9400;
        sArr[311] = 27540;
        sArr[312] = 10089;
        sArr[313] = -32236;
        sArr[314] = 10964;
        sArr[315] = 15146;
        sArr[316] = 28330;
        sArr[317] = 4277;
        sArr[318] = -30628;
        sArr[319] = 5756;
        sArr[320] = -26769;
        sArr[321] = -16971;
        sArr[322] = -29490;
        sArr[323] = -28351;
        sArr[324] = 19796;
        sArr[325] = -28362;
        sArr[326] = 32041;
        sArr[327] = -3230;
        sArr[328] = 12216;
        sArr[329] = -7639;
        sArr[330] = -21851;
        sArr[331] = -27782;
        sArr[332] = 1644;
        sArr[333] = -20355;
        sArr[334] = -26426;
        sArr[335] = 18149;
        sArr[336] = 4057;
        sArr[337] = 22047;
        sArr[338] = -9072;
        sArr[339] = 12819;
        sArr[340] = 3510;
        sArr[341] = 31118;
        sArr[342] = -27509;
        sArr[343] = 21439;
        sArr[344] = -22523;
        sArr[345] = -22154;
        sArr[346] = -26023;
        sArr[347] = -7121;
        sArr[348] = 1718;
        sArr[349] = 10429;
        sArr[350] = -32496;
        sArr[351] = 24228;
        sArr[352] = 28617;
        sArr[353] = -23021;
        sArr[354] = 1134;
        sArr[355] = 31140;
        sArr[356] = 32180;
        sArr[357] = -15916;
        sArr[358] = 11401;
        sArr[359] = 17346;
        sArr[360] = 28696;
        sArr[361] = -13881;
        sArr[362] = 18949;
        sArr[363] = 986;
        sArr[364] = -4518;
        sArr[365] = 2179;
        sArr[366] = -14130;
        sArr[367] = -4463;
        sArr[368] = -28772;
        sArr[369] = -27122;
        sArr[370] = 5260;
        sArr[371] = -15918;
        sArr[372] = 19917;
        sArr[373] = 23049;
        sArr[374] = 31913;
        sArr[375] = 21403;
        sArr[376] = -20511;
        sArr[377] = 10634;
        sArr[378] = 2630;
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
