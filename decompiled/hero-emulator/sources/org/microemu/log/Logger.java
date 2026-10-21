package org.microemu.log;

import emu.cK968;
import java.io.File;
import java.io.FileWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import org.microemu.app.util.IOUtils;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/log/Logger.class */
public class Logger {
    public static final /* synthetic */ Set b;
    public static /* synthetic */ List f;
    public static /* synthetic */ Class g;
    public static final /* synthetic */ String a;
    public static final /* synthetic */ Set c;
    public static /* synthetic */ boolean e;
    public static /* synthetic */ boolean d;
    private static short[] fD = new short[257];

    public static void debug(String lIIllIIIIllIlII, String lIIllIIIIllIIll, String lIIllIIIIllIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isDebugEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947334, lIIllIIIIllIlII, (Throwable) null, new LoggerDataWrapper(lIIllIIIIllIIll, lIIllIIIIllIIlI));
        }
    }

    public static void addAppender(LoggerAppender lIIlIllllIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            f.add(lIIlIllllIIlIIl);
        }
    }

    public static Class a(String lIIlIlllIIlIIIl) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lIIlIlllIIlIIIl);
        } catch (ClassNotFoundException lIIlIlllIIlIIlI) {
            throw new NoClassDefFoundError().initCause(lIIlIlllIIlIIlI);
        }
    }

    public static void debug(String lIIllIIIIlIllII, long lIIllIIIIlIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isDebugEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947334, lIIllIIIIlIllII, (Throwable) null, new LoggerDataWrapper(lIIllIIIIlIlIll));
        }
    }

    public static void a(LoggingEvent lIIlIllllIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Iterator it = f.iterator();
        while (it.hasNext()) {
            ((LoggerAppender) it.next()).append(lIIlIllllIlIIIl);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public static void error(Object lIIlIllllllIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isErrorEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947331, mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688618, cK968.K[14] - 586605690) + lIIlIllllllIIll, (Throwable) null);
        }
    }

    public static void debug(Throwable lIIllIIIlIIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isDebugEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947334, mS(cK968.K[4] ^ 903688160, ((cK968.K[4] + 520) ^ 94) - 903688619, cK968.K[14] - 586605487), lIIllIIIlIIIlIl);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StackTraceElement a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (d || !e) {
            return null;
        }
        try {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int lIIllIIIllIIlll = ((cK968.K[11] + 249) ^ 885) - 790947335;
            int lIIllIIIllIllII = cK968.K[4] ^ 903688166;
            while (lIIllIIIllIllII < stackTrace.length - (((cK968.K[4] + 520) ^ 94) - 903688623)) {
                if (b.contains(stackTrace[lIIllIIIllIllII].getClassName())) {
                    lIIllIIIllIIlll = cK968.K[14] - 586648940;
                    String lIIllIIIllIllIl = stackTrace[lIIllIIIllIllII + (cK968.K[5] - 1168746790)].getClassName();
                    if (!lIIllIIIllIllIl.startsWith(mS(cK968.K[4] - 903688155, cK968.K[7] ^ 249687416, ((cK968.K[12] ^ 401) + 864) ^ 1055457017)) && !lIIllIIIllIllIl.startsWith(mS(((cK968.K[6] + 244) ^ 242) - 368121898, ((cK968.K[6] + 388) ^ 247) - 368122283, (-1518143143) + cK968.K[9])) && !b.contains(lIIllIIIllIllIl)) {
                        if (!c.contains(stackTrace[lIIllIIIllIllII + (cK968.K[3] ^ 954838592)].getMethodName())) {
                            return lIIllIIIllIllIl.startsWith(mS(cK968.K[13] - 570463755, ((cK968.K[2] + 714) ^ 165) - 1318589265, cK968.K[12] ^ 1055456872)) ? stackTrace[lIIllIIIllIllII + (cK968.K[9] - 1518186689)] : stackTrace[lIIllIIIllIllII + (((cK968.K[9] ^ 808) + 936) ^ 1518188434)];
                        }
                        lIIllIIIllIIlll = ((cK968.K[0] + 194) ^ 441) - 1240755556;
                    }
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (lIIllIIIllIIlll != 0 && !c.contains(stackTrace[lIIllIIIllIllII].getMethodName())) {
                    return stackTrace[lIIllIIIllIllII];
                }
                lIIllIIIllIllII++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            return stackTrace[stackTrace.length - ((-570463774) + cK968.K[13])];
        } catch (Throwable th) {
            d = cK968.K[6] ^ 368121813;
            return null;
        }
    }

    public static void error(String lIIlIlllllIlIIl, String lIIlIlllllIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isErrorEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947331, mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688618, cK968.K[14] - 586605690) + lIIlIlllllIlIIl, (Throwable) null, lIIlIlllllIlIII);
        }
    }

    public static void error(String lIIlIlllllIIIlI, String lIIlIllllIllllI, Throwable lIIlIlllllIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isErrorEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947331, mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688618, cK968.K[14] - 586605690) + lIIlIlllllIIIlI, lIIlIlllllIIIII, lIIlIllllIllllI);
        }
    }

    public static void warn(String lIIlIlllllllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isErrorEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947332, lIIlIlllllllIIl, (Throwable) null);
        }
    }

    public static void debug(String lIIllIIIlIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isDebugEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947334, lIIllIIIlIIlllI, (Throwable) null);
        }
    }

    public static void info(String lIIlIlllllllllI, String lIIlIllllllllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isErrorEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947333, lIIlIlllllllllI, (Throwable) null, lIIlIllllllllIl);
        }
    }

    public static void debug(String lIIllIIIlIIIIIl, String lIIllIIIlIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isDebugEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947334, lIIllIIIlIIIIIl, (Throwable) null, lIIllIIIlIIIIII);
        }
    }

    public static void error(String lIIlIlllllIllll, long lIIlIlllllIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isErrorEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947331, mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688618, cK968.K[14] - 586605690) + lIIlIlllllIllll, (Throwable) null, new LoggerDataWrapper(lIIlIlllllIlllI));
        }
    }

    public static void addLogOrigin(Class lIIlIllllIIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            b.add(lIIlIllllIIllII.getName());
        }
    }

    public static void removeAllAppenders() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            f.clear();
        }
    }

    public static void a(int lIIllIIIllIIIIl, String lIIllIIIllIIIII, Throwable lIIllIIIlIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        while (lIIllIIIllIIIII != null && lIIllIIIllIIIII.endsWith(mS(((cK968.K[11] + 249) ^ 885) - 790947309, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903644763))) {
            lIIllIIIllIIIII = lIIllIIIllIIIII.substring(cK968.K[14] - 586648940, lIIllIIIllIIIII.length() - (cK968.K[5] - 1168746790));
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        a(new LoggingEvent(lIIllIIIllIIIIl, lIIllIIIllIIIII, a(), lIIllIIIlIlllll));
    }

    public static void removeAppender(LoggerAppender lIIlIllllIIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            f.remove(lIIlIllllIIIllI);
        }
    }

    public static void a(int lIIllIIIlIlIlll, String lIIllIIIlIlIllI, Throwable lIIllIIIlIlIlIl, Object lIIllIIIlIlIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            a(new LoggingEvent(lIIllIIIlIlIlll, lIIllIIIlIlIllI, a(), lIIllIIIlIlIlIl, lIIllIIIlIlIlII));
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    public static boolean isErrorEnabled() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static boolean isLocationEnabled() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return e;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void info(String lIIllIIIIIIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isErrorEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947333, lIIllIIIIIIIlIl, (Throwable) null);
        }
    }

    public static void debug(String lIIllIIIIIlllll, long lIIllIIIIIllllI, long lIIllIIIIIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isDebugEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947334, lIIllIIIIIlllll, (Throwable) null, new LoggerDataWrapper(lIIllIIIIIllllI, lIIllIIIIIlllIl));
        }
    }

    public static void error(String lIIlIllllIlIlll, Throwable lIIlIllllIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isErrorEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947331, mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688618, cK968.K[14] - 586605690) + lIIlIllllIlIlll + mS(cK968.K[5] - 1168746764, cK968.K[4] - 903688165, cK968.K[7] ^ 249644551) + lIIlIllllIlIllI.toString(), lIIlIllllIlIllI);
        }
    }

    public static void threadDumpToFile() {
        String strMS;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        SimpleDateFormat lIIlIlllIlIIIIl = new SimpleDateFormat(mS(((cK968.K[11] + 249) ^ 885) - 790947307, cK968.K[4] ^ 903688168, ((cK968.K[4] + 520) ^ 94) - 903644186));
        int i2 = cK968.K[14] - 586648940;
        try {
            try {
                int i3 = cK968.K[5] - 1168746790;
                File lIIlIlllIlIIlII = new File(mS(cK968.K[4] - 903688124, cK968.K[7] ^ 249687414, ((cK968.K[12] ^ 401) + 864) ^ 1055455724) + lIIlIlllIlIIIIl.format(new Date()) + mS(((cK968.K[6] + 244) ^ 242) - 368121861, ((cK968.K[6] + 388) ^ 247) - 368122283, (-1518141774) + cK968.K[9]));
                FileWriter fileWriter = new FileWriter(lIIlIlllIlIIlII);
                for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                    Thread key = entry.getKey();
                    StringBuilder sbAppend = new StringBuilder().append(mS(cK968.K[3] ^ 954838648, cK968.K[13] - 570463767, ((cK968.K[2] + 714) ^ 165) - 1318548226)).append(key.getName()).append(mS(cK968.K[12] ^ 1055413669, cK968.K[9] - 1518186690, ((cK968.K[9] ^ 808) + 936) ^ 1518148841));
                    if (key.isDaemon()) {
                        strMS = mS(((cK968.K[0] + 194) ^ 441) - 1240755492, (-570463769) + cK968.K[13], cK968.K[6] ^ 368162435);
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        strMS = "";
                    }
                    fileWriter.write(sbAppend.append(strMS).append(mS(((cK968.K[15] ^ 262) + 4) ^ 503729776, ((cK968.K[7] ^ 553) + 602) ^ 249688488, ((cK968.K[15] ^ 799) + 720) ^ 503770319)).append(key.getPriority()).append(mS(((cK968.K[10] ^ 391) + 502) ^ 221372144, ((cK968.K[5] ^ 574) + 734) ^ 1168748020, cK968.K[7] ^ 249646759)).append(key.getId()).append(mS(((cK968.K[7] + 201) ^ 595) - 249687034, cK968.K[13] - 570463774, ((cK968.K[2] + 110) ^ 745) - 1318545413)).append(key.getState()).toString());
                    fileWriter.write(mS(((cK968.K[7] ^ 748) + 697) ^ 249688656, cK968.K[3] ^ 954838592, ((cK968.K[2] + 230) ^ 977) - 1318545034));
                    StackTraceElement[] lIIlIlllIlIIlIl = entry.getValue();
                    int lIIlIlllIlIlIII = ((cK968.K[7] + 871) ^ 141) - 249688169;
                    while (lIIlIlllIlIlIII < lIIlIlllIlIIlIl.length) {
                        fileWriter.write(mS(((cK968.K[10] ^ 984) + 912) ^ 221373048, (-1168746790) + cK968.K[5], cK968.K[9] - 1518144928));
                        fileWriter.write(lIIlIlllIlIIlIl[lIIlIlllIlIlIII].toString());
                        fileWriter.write(mS(((cK968.K[5] ^ 598) + 452) ^ 1168747823, cK968.K[12] ^ 1055413695, cK968.K[9] ^ 1518148502));
                        lIIlIlllIlIlIII++;
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    fileWriter.write(mS(((cK968.K[5] ^ 247) + 229) ^ 1168747236, ((cK968.K[14] + 653) ^ 333) - 586649234, ((cK968.K[12] + 434) ^ 403) - 1055371304));
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                fileWriter.close();
                info(mS(cK968.K[7] - 249687306, cK968.K[4] - 903688142, ((cK968.K[8] + 526) ^ 443) - 406563924) + lIIlIlllIlIIlII.getAbsolutePath());
                if (((cK968.K[2] + 374) ^ 28) - 1318589058 != 0) {
                    IOUtils.closeQuietly((Writer) null);
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                IOUtils.closeQuietly((Writer) null);
            } catch (Throwable th) {
                if (((cK968.K[0] + 905) ^ 804) - 1240755335 != 0) {
                    IOUtils.closeQuietly((Writer) null);
                    int i8 = cK968.K[1];
                    if (((i8 * (i8 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                IOUtils.closeQuietly((Writer) null);
            }
        } catch (Throwable th2) {
            if (i2 != 0) {
                IOUtils.closeQuietly((Writer) null);
            }
            throw th2;
        }
    }

    public static void debug(String lIIllIIIlIIlIlI, Throwable lIIllIIIlIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isDebugEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947334, lIIllIIIlIIlIlI, lIIllIIIlIIlIIl);
        }
    }

    public static void debugClassLoader(String lIIllIIIIIIllII, Object lIIllIIIIIIlIll) {
        Class<?> cls;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIllIIIIIIlIll == null) {
            a(((cK968.K[11] + 249) ^ 885) - 790947334, lIIllIIIIIIllII + mS(cK968.K[4] ^ 903688045, ((cK968.K[4] + 520) ^ 94) - 903688604, cK968.K[14] - 586600537), (Throwable) null, null);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        StringBuffer lIIllIIIIIIlllI = new StringBuffer();
        lIIllIIIIIIlllI.append(lIIllIIIIIIllII).append(mS(cK968.K[5] - 1168746764, cK968.K[4] - 903688165, cK968.K[7] ^ 249644551));
        if (lIIllIIIIIIlIll instanceof Class) {
            cls = (Class) lIIllIIIIIIlIll;
            lIIllIIIIIIlllI.append(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414032, ((cK968.K[6] + 244) ^ 242) - 368121908, ((cK968.K[6] + 388) ^ 247) - 368073154));
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            cls = lIIllIIIIIIlIll.getClass();
            lIIllIIIIIIlllI.append(mS((-1518186526) + cK968.K[9], cK968.K[3] ^ 954838600, cK968.K[13] - 570418715));
        }
        lIIllIIIIIIlllI.append(cls.getName() + mS(((cK968.K[2] + 714) ^ 165) - 1318589097, cK968.K[12] ^ 1055413681, cK968.K[9] - 1518140928));
        if (cls.getClassLoader() != null) {
            lIIllIIIIIIlllI.append(cls.getClassLoader().hashCode());
            lIIllIIIIIIlllI.append(mS(((cK968.K[9] ^ 808) + 936) ^ 1518188424, ((cK968.K[0] + 194) ^ 441) - 1240755556, (-570419877) + cK968.K[13]));
            lIIllIIIIIIlllI.append(cls.getClassLoader().getClass().getName());
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIIllIIIIIIlllI.append(mS(cK968.K[6] ^ 368121705, ((cK968.K[15] ^ 262) + 4) ^ 503729713, ((cK968.K[7] ^ 553) + 602) ^ 249643757));
        }
        a(((cK968.K[15] ^ 799) + 720) ^ 503729915, lIIllIIIIIIlllI.toString(), (Throwable) null, null);
    }

    public static void setLocationEnabled(boolean lIIllIIIlllIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            e = lIIllIIIlllIIll;
        }
    }

    public static void debug0x(String lIIllIIIIlIIllI, long lIIllIIIIlIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isDebugEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947334, lIIllIIIIlIIllI, (Throwable) null, new LoggerDataWrapper(mS(cK968.K[4] ^ 903687973, ((cK968.K[4] + 520) ^ 94) - 903688622, cK968.K[14] - 586602647) + Long.toHexString(lIIllIIIIlIIIll)));
        }
    }

    public static void error(Throwable lIIlIllllIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isErrorEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947331, mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688618, cK968.K[14] - 586605690) + lIIlIllllIllIll.toString(), lIIlIllllIllIll);
        }
    }

    static {
        Class clsA;
        mS_i0(fD);
        try {
            if (g == null) {
                clsA = a(mS(197, 23, 46766));
                g = clsA;
            } else {
                clsA = g;
            }
            a = clsA.getName();
            b = new HashSet();
            c = new HashSet();
            d = false;
            e = true;
            f = new Vector();
            b.add(a);
            addAppender(new StdOutAppender());
            c.add(mS(220, 5, 34987));
            c.add(mS(225, 3, 34878));
            c.add(mS(6, 5, 43453));
            c.add(mS(228, 5, 35283));
            c.add(mS(233, 4, 35193));
            c.add(mS(237, 4, 35341));
        } catch (Throwable lIIlIlllIIIllIl) {
            throw new RuntimeException(lIIlIlllIIIllIl);
        }
    }

    public static void debug(String lIIllIIIIIlIlll, boolean lIIllIIIIIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isDebugEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947334, lIIllIIIIIlIlll, (Throwable) null, new LoggerDataWrapper(lIIllIIIIIlIllI));
        }
    }

    public static void debug(String lIIllIIIIlllIll, Object lIIllIIIIlllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isDebugEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947334, lIIllIIIIlllIll, (Throwable) null, new LoggerDataWrapper(lIIllIIIIlllIlI));
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    public static boolean isDebugEnabled() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void threadDumpToConsole() {
        String strMS;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            StringBuffer lIIlIlllIlllIlI = new StringBuffer(mS(((cK968.K[11] + 249) ^ 885) - 790947094, cK968.K[4] ^ 903688182, ((cK968.K[4] + 520) ^ 94) - 903652651));
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread lIIlIlllIllllII = entry.getKey();
                StringBuilder sbAppend = new StringBuilder().append(mS(cK968.K[14] - 586648883, cK968.K[5] - 1168746783, cK968.K[4] - 903647121)).append(lIIlIlllIllllII.getName()).append(mS(cK968.K[7] ^ 249687398, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368078016));
                if (lIIlIlllIllllII.isDaemon()) {
                    strMS = mS(((cK968.K[6] + 388) ^ 247) - 368122222, (-1518186685) + cK968.K[9], cK968.K[3] ^ 954797846);
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    strMS = "";
                }
                lIIlIlllIlllIlI.append(sbAppend.append(strMS).append(mS(cK968.K[13] - 570463704, ((cK968.K[2] + 714) ^ 165) - 1318589265, cK968.K[12] ^ 1055455115)).append(lIIlIlllIllllII.getPriority()).append(mS(cK968.K[9] - 1518186614, ((cK968.K[9] ^ 808) + 936) ^ 1518188432, ((cK968.K[0] + 194) ^ 441) - 1240713611)).append(lIIlIlllIllllII.getId()).append(mS((-570463748) + cK968.K[13], cK968.K[6] ^ 368121813, ((cK968.K[15] ^ 262) + 4) ^ 503768397)).append(lIIlIlllIllllII.getState()).toString());
                lIIlIlllIlllIlI.append(mS(((cK968.K[7] ^ 553) + 602) ^ 249688500, ((cK968.K[15] ^ 799) + 720) ^ 503729915, ((cK968.K[10] ^ 391) + 502) ^ 221345256));
                StackTraceElement[] lIIlIlllIlllIll = entry.getValue();
                int lIIlIlllIllIIll = ((cK968.K[5] ^ 574) + 734) ^ 1168748023;
                while (lIIlIlllIllIIll < lIIlIlllIlllIll.length) {
                    lIIlIlllIlllIlI.append(mS(cK968.K[7] ^ 249687341, ((cK968.K[7] + 201) ^ 595) - 249687060, cK968.K[13] - 570422012));
                    lIIlIlllIlllIlI.append(lIIlIlllIlllIll[lIIlIlllIllIIll].toString());
                    lIIlIlllIlllIlI.append(mS(((cK968.K[2] + 110) ^ 745) - 1318589285, ((cK968.K[7] ^ 748) + 697) ^ 249688651, cK968.K[3] ^ 954795284));
                    lIIlIlllIllIIll++;
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                lIIlIlllIlllIlI.append(mS(((cK968.K[2] + 230) ^ 977) - 1318588814, ((cK968.K[7] + 871) ^ 141) - 249688135, ((cK968.K[10] ^ 984) + 912) ^ 221332627));
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            info(lIIlIlllIlllIlI.toString());
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable th) {
        }
    }

    public static void info(Object lIIllIIIIIIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isErrorEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947333, "" + lIIllIIIIIIIIlI, (Throwable) null);
        }
    }

    public static void error(String lIIlIllllllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (isErrorEnabled()) {
            a(((cK968.K[11] + 249) ^ 885) - 790947331, mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688618, cK968.K[14] - 586605690) + lIIlIllllllIllI, (Throwable) null);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 28196;
        sArr[1] = 17502;
        sArr[2] = 21981;
        sArr[3] = 2146;
        sArr[4] = -11157;
        sArr[5] = 20549;
        sArr[6] = 26096;
        sArr[7] = -26061;
        sArr[8] = -8567;
        sArr[9] = -20228;
        sArr[10] = 23532;
        sArr[11] = 10859;
        sArr[12] = 22511;
        sArr[13] = -5608;
        sArr[14] = -3763;
        sArr[15] = 20331;
        sArr[16] = -20941;
        sArr[17] = 11349;
        sArr[18] = -6670;
        sArr[19] = -20409;
        sArr[20] = -23520;
        sArr[21] = 4129;
        sArr[22] = -27145;
        sArr[23] = 2608;
        sArr[24] = -14730;
        sArr[25] = 22823;
        sArr[26] = -1104;
        sArr[27] = 6777;
        sArr[28] = 12227;
        sArr[29] = 14828;
        sArr[30] = -22242;
        sArr[31] = 5948;
        sArr[32] = 26183;
        sArr[33] = 11434;
        sArr[34] = -31161;
        sArr[35] = 12382;
        sArr[36] = 11274;
        sArr[37] = 14412;
        sArr[38] = -21019;
        sArr[39] = -9660;
        sArr[40] = 24204;
        sArr[41] = -14019;
        sArr[42] = -17509;
        sArr[43] = -26015;
        sArr[44] = 28661;
        sArr[45] = -11796;
        sArr[46] = -28334;
        sArr[47] = 32590;
        sArr[48] = 7784;
        sArr[49] = 5307;
        sArr[50] = -2576;
        sArr[51] = 22551;
        sArr[52] = -27620;
        sArr[53] = -8141;
        sArr[54] = 26062;
        sArr[55] = 2607;
        sArr[56] = 16005;
        sArr[57] = 4230;
        sArr[58] = -7177;
        sArr[59] = -15810;
        sArr[60] = 20434;
        sArr[61] = 31209;
        sArr[62] = -15952;
        sArr[63] = 16318;
        sArr[64] = -22845;
        sArr[65] = -15341;
        sArr[66] = -626;
        sArr[67] = -30569;
        sArr[68] = -872;
        sArr[69] = -10120;
        sArr[70] = 17907;
        sArr[71] = 17019;
        sArr[72] = -18881;
        sArr[73] = 4272;
        sArr[74] = -9180;
        sArr[75] = 14953;
        sArr[76] = -24581;
        sArr[77] = 25005;
        sArr[78] = -30332;
        sArr[79] = -30862;
        sArr[80] = -31111;
        sArr[81] = -5074;
        sArr[82] = -565;
        sArr[83] = -22434;
        sArr[84] = -25491;
        sArr[85] = -5979;
        sArr[86] = 32198;
        sArr[87] = 10911;
        sArr[88] = 24185;
        sArr[89] = -5958;
        sArr[90] = -1054;
        sArr[91] = 10807;
        sArr[92] = 8211;
        sArr[93] = -5596;
        sArr[94] = 31081;
        sArr[95] = -20599;
        sArr[96] = -8576;
        sArr[97] = 27742;
        sArr[98] = 32219;
        sArr[99] = 10318;
        sArr[100] = 7261;
        sArr[101] = 26677;
        sArr[102] = -458;
        sArr[103] = -21905;
        sArr[104] = -8503;
        sArr[105] = 26826;
        sArr[106] = 31666;
        sArr[107] = -21881;
        sArr[108] = -24541;
        sArr[109] = 27157;
        sArr[110] = -1668;
        sArr[111] = 12152;
        sArr[112] = 24205;
        sArr[113] = -5041;
        sArr[114] = -14871;
        sArr[115] = 167;
        sArr[116] = -21327;
        sArr[117] = 28845;
        sArr[118] = -6770;
        sArr[119] = -3355;
        sArr[120] = 10046;
        sArr[121] = 20646;
        sArr[122] = -27758;
        sArr[123] = 6910;
        sArr[124] = 3966;
        sArr[125] = 12653;
        sArr[126] = -24145;
        sArr[127] = -8244;
        sArr[128] = 28353;
        sArr[129] = 5451;
        sArr[130] = -31288;
        sArr[131] = -22377;
        sArr[132] = 5288;
        sArr[133] = -18244;
        sArr[134] = 3451;
        sArr[135] = -11594;
        sArr[136] = 12044;
        sArr[137] = -20297;
        sArr[138] = -31903;
        sArr[139] = 21194;
        sArr[140] = 5972;
        sArr[141] = 2419;
        sArr[142] = -7768;
        sArr[143] = -12342;
        sArr[144] = -14641;
        sArr[145] = 15685;
        sArr[146] = -16960;
        sArr[147] = -14207;
        sArr[148] = 1180;
        sArr[149] = 28884;
        sArr[150] = -27275;
        sArr[151] = -21808;
        sArr[152] = -22760;
        sArr[153] = 18625;
        sArr[154] = 13177;
        sArr[155] = -32040;
        sArr[156] = -12444;
        sArr[157] = -5789;
        sArr[158] = -15942;
        sArr[159] = -8315;
        sArr[160] = -10896;
        sArr[161] = 3890;
        sArr[162] = -29009;
        sArr[163] = -9306;
        sArr[164] = 30651;
        sArr[165] = 20682;
        sArr[166] = -12983;
        sArr[167] = 25348;
        sArr[168] = 16074;
        sArr[169] = 4149;
        sArr[170] = -29778;
        sArr[171] = 8947;
        sArr[172] = 14211;
        sArr[173] = 6454;
        sArr[174] = 31228;
        sArr[175] = -8198;
        sArr[176] = -22763;
        sArr[177] = 21671;
        sArr[178] = -25273;
        sArr[179] = -11988;
        sArr[180] = -715;
        sArr[181] = -9937;
        sArr[182] = 21792;
        sArr[183] = 21251;
        sArr[184] = -2343;
        sArr[185] = -22450;
        sArr[186] = -21636;
        sArr[187] = -19773;
        sArr[188] = 24413;
        sArr[189] = 31017;
        sArr[190] = -17920;
        sArr[191] = 16384;
        sArr[192] = 30501;
        sArr[193] = -29512;
        sArr[194] = -8875;
        sArr[195] = 8405;
        sArr[196] = 21736;
        sArr[197] = 12543;
        sArr[198] = 23832;
        sArr[199] = -19719;
        sArr[200] = -16703;
        sArr[201] = 8304;
        sArr[202] = 916;
        sArr[203] = -27927;
        sArr[204] = 24429;
        sArr[205] = -20210;
        sArr[206] = 25059;
        sArr[207] = -6177;
        sArr[208] = 26314;
        sArr[209] = 15630;
        sArr[210] = 11657;
        sArr[211] = 28928;
        sArr[212] = -2790;
        sArr[213] = -18292;
        sArr[214] = 11654;
        sArr[215] = 29384;
        sArr[216] = 30478;
        sArr[217] = -3967;
        sArr[218] = -7327;
        sArr[219] = -25800;
        sArr[220] = -28949;
        sArr[221] = -32510;
        sArr[222] = 14409;
        sArr[223] = 18009;
        sArr[224] = -10402;
        sArr[225] = -12968;
        sArr[226] = -11051;
        sArr[227] = -11956;
        sArr[228] = -25294;
        sArr[229] = -24302;
        sArr[230] = -29433;
        sArr[231] = 25440;
        sArr[232] = -28762;
        sArr[233] = -26162;
        sArr[234] = -19790;
        sArr[235] = 17287;
        sArr[236] = 16135;
        sArr[237] = 10467;
        sArr[238] = 2118;
        sArr[239] = 26178;
        sArr[240] = -2217;
        sArr[241] = 17788;
        sArr[242] = -13060;
        sArr[243] = 28977;
        sArr[244] = 17730;
        sArr[245] = 12628;
        sArr[246] = 1302;
        sArr[247] = 21327;
        sArr[248] = -2139;
        sArr[249] = -9746;
        sArr[250] = -5486;
        sArr[251] = 13159;
        sArr[252] = 1768;
        sArr[253] = -26352;
        sArr[254] = -14247;
        sArr[255] = -27047;
        sArr[256] = 14189;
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
