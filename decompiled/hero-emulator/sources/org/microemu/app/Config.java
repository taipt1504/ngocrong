package org.microemu.app;

import emu.XMLElement;
import emu.XMLParseException;
import emu.cK968;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Vector;
import javax.microedition.lcdui.Displayable;
import org.microemu.EmulatorContext;
import org.microemu.app.util.DeviceEntry;
import org.microemu.app.util.IOUtils;
import org.microemu.app.util.MIDletSystemProperties;
import org.microemu.app.util.MRUList;
import org.microemu.app.util.MemoryManager;
import org.microemu.app.util.MidletURLReference;
import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;
import org.microemu.device.impl.Rectangle;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/Config.class */
public class Config {
    public static /* synthetic */ DeviceEntry d;
    public static /* synthetic */ XMLElement c;
    public static /* synthetic */ File a;
    public static /* synthetic */ DeviceEntry e;
    public static /* synthetic */ EmulatorContext f;
    public static /* synthetic */ MRUList g;
    public static /* synthetic */ String b;
    private static short[] fD = new short[840];

    public static Rectangle getDeviceEntryDisplaySize(DeviceEntry lIIIIlIlIIIIlI) {
        XMLElement xMLElementB;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement xMLElementB2 = c.b(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688161, ((cK968.K[4] + 520) ^ 94) - 903645611));
        if (xMLElementB2 == null) {
            return null;
        }
        Enumeration lIIIIlIlIIIIll = xMLElementB2.b.elements();
        while (lIIIIlIlIIIIll.hasMoreElements()) {
            XMLElement xMLElement = (XMLElement) lIIIIlIlIIIIll.nextElement();
            if (xMLElement.c.equals(mS(cK968.K[14] - 586648933, cK968.K[5] - 1168746785, cK968.K[4] - 903644657)) && xMLElement.c(mS(cK968.K[7] ^ 249687408, ((cK968.K[12] ^ 401) + 864) ^ 1055414149, ((cK968.K[6] + 244) ^ 242) - 368078363), (String) null).equals(lIIIIlIlIIIIlI.getDescriptorLocation()) && (xMLElementB = xMLElement.b(mS(((cK968.K[6] + 388) ^ 247) - 368122264, (-1518186682) + cK968.K[9], cK968.K[3] ^ 954795327))) != null) {
                Rectangle lIIIIlIlIIIlIl = new Rectangle();
                lIIIIlIlIIIlIl.x = xMLElementB.a(mS(cK968.K[13] - 570463743, ((cK968.K[2] + 714) ^ 165) - 1318589270, cK968.K[12] ^ 1055455629), cK968.K[9] - 1518186692);
                lIIIIlIlIIIlIl.y = xMLElementB.a(mS(((cK968.K[9] ^ 808) + 936) ^ 1518188466, ((cK968.K[0] + 194) ^ 441) - 1240755556, (-570419655) + cK968.K[13]), cK968.K[6] ^ (-368121813));
                lIIIIlIlIIIlIl.width = xMLElementB.a(mS(((cK968.K[15] ^ 262) + 4) ^ 503729685, ((cK968.K[7] ^ 553) + 602) ^ 249688491, ((cK968.K[15] ^ 799) + 720) ^ 503767859), ((cK968.K[10] ^ 391) + 502) ^ (-221372094));
                lIIIIlIlIIIlIl.height = xMLElementB.a(mS(((cK968.K[5] ^ 574) + 734) ^ 1168747984, cK968.K[7] ^ 249687419, ((cK968.K[7] + 201) ^ 595) - 249642368), cK968.K[13] - 570463776);
                return lIIIIlIlIIIlIl;
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return null;
    }

    public static void setAutoSleepEnabled(boolean lIIIIIlllIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement xMLElementC = c.c(mS(((cK968.K[11] + 249) ^ 885) - 790947290, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903643576));
        if (lIIIIIlllIllIl) {
            xMLElementC.a(mS(cK968.K[14] - 586648882, cK968.K[5] - 1168746784, cK968.K[4] - 903647103), (Object) mS(cK968.K[7] ^ 249687356, ((cK968.K[12] ^ 401) + 864) ^ 1055414155, ((cK968.K[6] + 244) ^ 242) - 368080649));
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            xMLElementC.a(mS(((cK968.K[6] + 388) ^ 247) - 368122229, (-1518186684) + cK968.K[9], cK968.K[3] ^ 954797606), (Object) mS(cK968.K[13] - 570463706, ((cK968.K[2] + 714) ^ 165) - 1318589266, cK968.K[12] ^ 1055455078));
        }
        saveConfig();
    }

    public static boolean isAutoSleepEnabled() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement xMLElementB = c.b(mS(((cK968.K[11] + 249) ^ 885) - 790947290, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903643576));
        if (xMLElementB != null) {
            return xMLElementB.a(mS(cK968.K[14] - 586648882, cK968.K[5] - 1168746784, cK968.K[4] - 903647103), Displayable.enableAutoSleep);
        }
        boolean z = Displayable.enableAutoSleep;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return z;
    }

    static {
        mS_i0(fD);
        mS_i1(fD);
        c = new XMLElement();
        g = new MRUList(MidletURLReference.class, mS(74, 6, 41892));
    }

    public static void setTabCount(int lIIIIIIIlllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIIIIIIlllllI < ((cK968.K[11] + 249) ^ 885) - 790947334) {
            lIIIIIIIlllllI = cK968.K[4] ^ 903688167;
        }
        XMLElement xMLElementC = c.c(mS(((cK968.K[4] + 520) ^ 94) - 903688544, cK968.K[14] - 586648936, cK968.K[5] - 1168704971));
        xMLElementC.b.removeAllElements();
        xMLElementC.a.clear();
        xMLElementC.a(mS(cK968.K[4] - 903688082, cK968.K[7] ^ 249687416, ((cK968.K[12] ^ 401) + 864) ^ 1055454092), (Object) String.valueOf(lIIIIIIIlllllI));
        saveConfig();
    }

    public static File b() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            File file = new File(System.getProperty(mS(((cK968.K[11] + 249) ^ 885) - 790947246, cK968.K[4] ^ 903688175, ((cK968.K[4] + 520) ^ 94) - 903646376)) + mS(cK968.K[14] - 586648842, cK968.K[5] - 1168746775, cK968.K[4] - 903645196));
            if (b == null) {
                return file;
            }
            File file2 = new File(file, b);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return file2;
        } catch (SecurityException lIIIlIIIIlIIlI) {
            Logger.error(mS(cK968.K[7] ^ 249687311, ((cK968.K[12] ^ 401) + 864) ^ 1055414168, ((cK968.K[6] + 244) ^ 242) - 368074123), lIIIlIIIIlIIlI);
            return null;
        }
    }

    public static void a(String lIIIIllllIlIIl) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        File lIIIIllllIlIII = new File(getConfigPath(), lIIIIllllIlIIl);
        if (!lIIIIllllIlIII.exists() || lIIIIllllIlIII.length() == 0) {
            c();
            return;
        }
        try {
            try {
                FileInputStream lIIIIllllIIlll = new FileInputStream(lIIIIllllIlIII);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] lIIIIllllIlllI = new byte[((cK968.K[11] + 249) ^ 885) - 790943239];
                do {
                    int lIIIIllllIllIl = lIIIIllllIIlll.read(lIIIIllllIlllI);
                    if (lIIIIllllIllIl == (cK968.K[4] ^ (-903688167))) {
                        String lIIIIllllIllII = new String(byteArrayOutputStream.toByteArray(), mS(cK968.K[14] - 586648803, cK968.K[5] - 1168746786, cK968.K[4] - 903639866)).trim();
                        if (lIIIIllllIllII.startsWith(mS(cK968.K[7] ^ 249687539, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368073761))) {
                            lIIIIllllIllII = lIIIIllllIllII.substring(((cK968.K[6] + 388) ^ 247) - 368122286).trim();
                        }
                        if (lIIIIllllIllII.isEmpty()) {
                            c();
                            IOUtils.closeQuietly(lIIIIllllIIlll);
                            return;
                        } else {
                            XMLElement xMLElement = new XMLElement();
                            c = xMLElement;
                            xMLElement.a(new StringReader(lIIIIllllIllII), (-1518186690) + cK968.K[9]);
                            IOUtils.closeQuietly(lIIIIllllIIlll);
                            return;
                        }
                    }
                    byteArrayOutputStream.write(lIIIIllllIlllI, ((cK968.K[4] + 520) ^ 94) - 903688624, lIIIIllllIllIl);
                    i = cK968.K[1];
                } while (((i * (i + 1)) & 1) == 0);
                throw null;
            } catch (Throwable th) {
                IOUtils.closeQuietly((InputStream) null);
                throw th;
            }
        } catch (XMLParseException | IOException lIIIIllllIlIlI) {
            Logger.error((Throwable) lIIIIllllIlIlI);
            c();
            IOUtils.closeQuietly((InputStream) null);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public static MRUList getUrlsMRU() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return g;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void setWindow(String lIIIIIllIlIIlI, Rectangle lIIIIIllIlIIIl, boolean lIIIIIllIlIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement lIIIIIllIIllll = c.c(mS(((cK968.K[11] + 249) ^ 885) - 790947192, cK968.K[4] ^ 903688161, ((cK968.K[4] + 520) ^ 94) - 903640064)).c(lIIIIIllIlIIlI);
        if (lIIIIIllIlIIII) {
            lIIIIIllIIllll.a(mS(cK968.K[14] - 586648790, cK968.K[5] - 1168746784, cK968.K[4] - 903639347), (Object) mS(cK968.K[7] ^ 249687356, ((cK968.K[12] ^ 401) + 864) ^ 1055414155, ((cK968.K[6] + 244) ^ 242) - 368080649));
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIIIIIllIIllll.e(mS(((cK968.K[6] + 388) ^ 247) - 368122137, (-1518186684) + cK968.K[9], cK968.K[3] ^ 954798322));
        }
        XMLElement lIIIIIllIIlllI = lIIIIIllIIllll.c(mS(cK968.K[13] - 570463743, ((cK968.K[2] + 714) ^ 165) - 1318589270, cK968.K[12] ^ 1055455629));
        lIIIIIllIIlllI.d = String.valueOf(lIIIIIllIlIIIl.x);
        XMLElement lIIIIIllIIlllI2 = lIIIIIllIIllll.c(mS(cK968.K[9] - 1518186658, ((cK968.K[9] ^ 808) + 936) ^ 1518188434, ((cK968.K[0] + 194) ^ 441) - 1240711437));
        lIIIIIllIIlllI2.d = String.valueOf(lIIIIIllIlIIIl.y);
        XMLElement lIIIIIllIIlllI3 = lIIIIIllIIllll.c(mS((-570463741) + cK968.K[13], cK968.K[6] ^ 368121809, ((cK968.K[15] ^ 262) + 4) ^ 503768062));
        lIIIIIllIIlllI3.d = String.valueOf(lIIIIIllIlIIIl.width);
        XMLElement lIIIIIllIIlllI4 = lIIIIIllIIllll.c(mS(((cK968.K[7] ^ 553) + 602) ^ 249688457, ((cK968.K[15] ^ 799) + 720) ^ 503729916, ((cK968.K[10] ^ 391) + 502) ^ 221343784));
        lIIIIIllIIlllI4.d = String.valueOf(lIIIIIllIlIIIl.height);
        saveConfig();
    }

    public static void d() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Object lIIIIllIIllIII = null;
        Enumeration lIIIIllIIlIlll = c.b.elements();
        while (lIIIIllIIlIlll.hasMoreElements()) {
            XMLElement xMLElement = (XMLElement) lIIIIllIIlIlll.nextElement();
            if (xMLElement.c.equals(mS(cK968.K[13] - 570463529, ((cK968.K[2] + 110) ^ 745) - 1318589294, ((cK968.K[7] ^ 748) + 697) ^ 249658907))) {
                lIIIIllIIllIII = new HashMap();
                Enumeration lIIIIllIIllIIl = xMLElement.b.elements();
                while (lIIIIllIIllIIl.hasMoreElements()) {
                    XMLElement xMLElement2 = (XMLElement) lIIIIllIIllIIl.nextElement();
                    if (xMLElement2.c.equals(mS(cK968.K[3] ^ 954838854, ((cK968.K[2] + 230) ^ 977) - 1318588880, ((cK968.K[7] + 871) ^ 141) - 249651401))) {
                        String lIIIIllIIlllIl = mS(((cK968.K[10] ^ 984) + 912) ^ 221373235, (-1168746787) + cK968.K[5], cK968.K[9] - 1518153488);
                        String lIIIIllIIlllII = xMLElement2.d(lIIIIllIIlllIl, (String) null);
                        String lIIIIllIIlllIl2 = mS(((cK968.K[5] ^ 598) + 452) ^ 1168747555, cK968.K[12] ^ 1055413691, cK968.K[9] ^ 1518153934);
                        ((Map) lIIIIllIIllIII).put(lIIIIllIIlllII, xMLElement2.d(lIIIIllIIlllIl2, (String) null));
                        int i2 = cK968.K[1];
                        if (((i2 * (i2 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        if (lIIIIllIIllIII == null) {
            Object properties = new Properties();
            lIIIIllIIllIII = properties;
            ((Map) properties).put(mS(((cK968.K[11] + 249) ^ 885) - 790947178, cK968.K[4] ^ 903688188, ((cK968.K[4] + 520) ^ 94) - 903643537), mS(cK968.K[14] - 586648757, cK968.K[5] - 1168746783, cK968.K[4] - 903642203));
            ((Map) lIIIIllIIllIII).put(mS(cK968.K[7] ^ 249687490, ((cK968.K[12] ^ 401) + 864) ^ 1055414170, ((cK968.K[6] + 244) ^ 242) - 368075408), mS(((cK968.K[6] + 388) ^ 247) - 368122075, (-1518186683) + cK968.K[9], cK968.K[3] ^ 954800637));
            ((Map) lIIIIllIIllIII).put(mS(cK968.K[13] - 570463555, ((cK968.K[2] + 714) ^ 165) - 1318589245, cK968.K[12] ^ 1055448196), Boolean.TRUE.toString());
            XMLElement xMLElementC = c.c(mS(cK968.K[9] - 1518186445, ((cK968.K[9] ^ 808) + 936) ^ 1518188418, ((cK968.K[0] + 194) ^ 441) - 1240719636));
            for (Map.Entry lIIIIllIlIIIIl : ((Map) lIIIIllIIllIII).entrySet()) {
                XMLElement xMLElementA = xMLElementC.a(mS((-570463512) + cK968.K[13], cK968.K[6] ^ 368121819, ((cK968.K[15] ^ 262) + 4) ^ 503759255));
                xMLElementA.a(mS(((cK968.K[7] ^ 553) + 602) ^ 249688248, ((cK968.K[15] ^ 799) + 720) ^ 503729919, ((cK968.K[10] ^ 391) + 502) ^ 221339312), lIIIIllIlIIIIl.getValue());
                xMLElementA.a(mS(((cK968.K[5] ^ 574) + 734) ^ 1168747756, cK968.K[7] ^ 249687417, ((cK968.K[7] + 201) ^ 595) - 249653858), lIIIIllIlIIIIl.getKey());
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            saveConfig();
        }
        MIDletSystemProperties.setProperties((Map) lIIIIllIIllIII);
    }

    public static void saveMemoryConfig() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement lIIIIIIlIIllll = c.c(mS(((cK968.K[11] + 249) ^ 885) - 790947048, cK968.K[4] ^ 903688160, ((cK968.K[4] + 520) ^ 94) - 903655491));
        lIIIIIIlIIllll.b.removeAllElements();
        lIIIIIIlIIllll.a(mS(cK968.K[14] - 586648647, cK968.K[5] - 1168746782, cK968.K[4] - 903654498), String.valueOf(MemoryManager.getInstance().isAutoClean()));
        lIIIIIIlIIllll.a(mS(cK968.K[7] ^ 249687123, ((cK968.K[12] ^ 401) + 864) ^ 1055414147, ((cK968.K[6] + 244) ^ 242) - 368088112), String.valueOf(MemoryManager.getInstance().getThresholdMB()));
        lIIIIIIlIIllll.a(mS(((cK968.K[6] + 388) ^ 247) - 368121973, (-1518186680) + cK968.K[9], cK968.K[3] ^ 954804466), String.valueOf(MemoryManager.getInstance().getIntervalMs()));
        saveConfig();
    }

    public static void loadMemoryConfig() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement lIIIIIIlIlllIl = c.b(mS(((cK968.K[11] + 249) ^ 885) - 790947048, cK968.K[4] ^ 903688160, ((cK968.K[4] + 520) ^ 94) - 903655491));
        if (lIIIIIIlIlllIl != null) {
            boolean zEqualsIgnoreCase = lIIIIIIlIlllIl.c(mS(cK968.K[14] - 586648647, cK968.K[5] - 1168746782, cK968.K[4] - 903654498), mS(cK968.K[7] ^ 249687352, ((cK968.K[12] ^ 401) + 864) ^ 1055414154, ((cK968.K[6] + 244) ^ 242) - 368080226)).equalsIgnoreCase(mS(((cK968.K[6] + 388) ^ 247) - 368122222, (-1518186687) + cK968.K[9], cK968.K[3] ^ 954797936));
            int lIIIIIIllIIIII = lIIIIIIlIlllIl.a(mS(cK968.K[13] - 570463473, ((cK968.K[2] + 714) ^ 165) - 1318589259, cK968.K[12] ^ 1055445428), cK968.K[9] - 1518186541);
            long lIIIIIIlIllllI = 60000;
            try {
                lIIIIIIlIllllI = Long.parseLong(lIIIIIIlIlllIl.c(mS(((cK968.K[9] ^ 808) + 936) ^ 1518188201, ((cK968.K[0] + 194) ^ 441) - 1240755546, (-570429292) + cK968.K[13]), mS(cK968.K[6] ^ 368121489, ((cK968.K[15] ^ 262) + 4) ^ 503729714, ((cK968.K[7] ^ 553) + 602) ^ 249656950)));
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (NumberFormatException e2) {
            }
            MemoryManager.getInstance().setAutoClean(zEqualsIgnoreCase);
            MemoryManager.getInstance().setThresholdMB(lIIIIIIllIIIII);
            MemoryManager.getInstance().setIntervalMs(lIIIIIIlIllllI);
        }
    }

    public static String getTabViewMode() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement xMLElementB = c.b(mS(((cK968.K[11] + 249) ^ 885) - 790947005, cK968.K[4] ^ 903688173, ((cK968.K[4] + 520) ^ 94) - 903649709));
        return (xMLElementB == null || xMLElementB.d == null || xMLElementB.d.trim().isEmpty()) ? mS(cK968.K[14] - 586648599, cK968.K[5] - 1168746785, cK968.K[4] - 903648939) : xMLElementB.d.trim().toUpperCase();
    }

    public static String getRecordStoreManagerClassName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement xMLElementB = c.b(mS(((cK968.K[11] + 249) ^ 885) - 790946988, cK968.K[4] ^ 903688180, ((cK968.K[4] + 520) ^ 94) - 903648691));
        if (xMLElementB == null) {
            return null;
        }
        String lIIIIlIIIIllIl = mS(cK968.K[14] - 586648575, cK968.K[5] - 1168746786, cK968.K[4] - 903647814);
        return xMLElementB.d(lIIIIlIIIIllIl, (String) null);
    }

    public static void c() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement lIIIIlllIllIll = new XMLElement();
        c = lIIIIlllIllIll;
        lIIIIlllIllIll.c = mS(((cK968.K[11] + 249) ^ 885) - 790946965, cK968.K[4] ^ 903688160, ((cK968.K[4] + 520) ^ 94) - 903648324);
    }

    public static void addDeviceEntry(DeviceEntry lIIIIlIlllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Enumeration enumerationElements = getDeviceEntries().elements();
        while (enumerationElements.hasMoreElements()) {
            if (((DeviceEntry) enumerationElements.nextElement()).getDescriptorLocation().equals(lIIIIlIlllIIII.getDescriptorLocation())) {
                return;
            }
        }
        XMLElement lIIIIlIlllIIIl = c.c(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688161, ((cK968.K[4] + 520) ^ 94) - 903645611)).a(mS(cK968.K[14] - 586648933, cK968.K[5] - 1168746785, cK968.K[4] - 903644657));
        if (lIIIIlIlllIIII.isDefaultDevice()) {
            lIIIIlIlllIIIl.a(mS(cK968.K[7] ^ 249687045, ((cK968.K[12] ^ 401) + 864) ^ 1055414152, ((cK968.K[6] + 244) ^ 242) - 368081373), (Object) mS(((cK968.K[6] + 388) ^ 247) - 368122222, (-1518186687) + cK968.K[9], cK968.K[3] ^ 954797936));
        }
        lIIIIlIlllIIIl.a(mS(cK968.K[13] - 570463492, ((cK968.K[2] + 714) ^ 165) - 1318589267, cK968.K[12] ^ 1055446029), lIIIIlIlllIIII.getName());
        lIIIIlIlllIIIl.a(mS(cK968.K[9] - 1518186308, ((cK968.K[9] ^ 808) + 936) ^ 1518188443, ((cK968.K[0] + 194) ^ 441) - 1240714738), lIIIIlIlllIIII.getFileName());
        lIIIIlIlllIIIl.a(mS((-570463762) + cK968.K[13], cK968.K[6] ^ 368121822, ((cK968.K[15] ^ 262) + 4) ^ 503768104), lIIIIlIlllIIII.getDescriptorLocation());
        saveConfig();
    }

    public static void saveConfig() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        g.save(c.c(mS(((cK968.K[11] + 249) ^ 885) - 790946944, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903651662)).c(mS(cK968.K[14] - 586648544, cK968.K[5] - 1168746785, cK968.K[4] - 903651000)));
        File lIIIIlllIlIIlI = new File(getConfigPath(), mS(cK968.K[7] ^ 249687279, ((cK968.K[12] ^ 401) + 864) ^ 1055414171, ((cK968.K[6] + 244) ^ 242) - 368084260));
        getConfigPath().mkdirs();
        FileWriter lIIIIlllIlIIIl = null;
        try {
            try {
                lIIIIlllIlIIIl = new FileWriter(lIIIIlllIlIIlI);
                c.a(lIIIIlllIlIIIl);
                lIIIIlllIlIIIl.close();
                IOUtils.closeQuietly(lIIIIlllIlIIIl);
            } catch (Throwable th) {
                IOUtils.closeQuietly(lIIIIlllIlIIIl);
                throw th;
            }
        } catch (IOException lIIIIlllIlIIll) {
            Logger.error((Throwable) lIIIIlllIlIIll);
            IOUtils.closeQuietly(lIIIIlllIlIIIl);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v47, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v49, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static Vector getDeviceEntries() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Vector vector = new Vector();
        if (d == null) {
            d = new DeviceEntry(mS(((cK968.K[11] + 249) ^ 885) - 790946913, cK968.K[4] ^ 903688168, ((cK968.K[4] + 520) ^ 94) - 903650088), (String) null, mS(cK968.K[14] - 586648504, cK968.K[5] - 1168746753, cK968.K[4] - 903628432), cK968.K[7] ^ 249687420, ((cK968.K[12] ^ 401) + 864) ^ 1055414159);
        }
        d.setDefaultDevice(((cK968.K[6] + 244) ^ 242) - 368121913);
        vector.add(d);
        if (e == null) {
            DeviceEntry deviceEntry = new DeviceEntry(mS(((cK968.K[6] + 388) ^ 247) - 368121813, (-1518186675) + cK968.K[9], cK968.K[3] ^ 954811251), (String) null, mS(cK968.K[13] - 570463285, ((cK968.K[2] + 714) ^ 165) - 1318589231, cK968.K[12] ^ 1055438068), (boolean) (cK968.K[9] - 1518186690), ((cK968.K[9] ^ 808) + 936) ^ 1518188435);
            e = deviceEntry;
            addDeviceEntry(deviceEntry);
            addDeviceEntry(new DeviceEntry(mS(((cK968.K[0] + 194) ^ 441) - 1240755027, (-570463762) + cK968.K[13], cK968.K[6] ^ 368177861), (String) null, mS(((cK968.K[15] ^ 262) + 4) ^ 503729192, ((cK968.K[7] ^ 553) + 602) ^ 249688451, ((cK968.K[15] ^ 799) + 720) ^ 503756712), ((cK968.K[10] ^ 391) + 502) ^ 221372093, ((cK968.K[5] ^ 574) + 734) ^ 1168748023));
            addDeviceEntry(new DeviceEntry(mS(cK968.K[7] ^ 249687857, ((cK968.K[7] + 201) ^ 595) - 249687047, cK968.K[13] - 570398617), (String) null, mS(((cK968.K[2] + 110) ^ 745) - 1318588709, ((cK968.K[7] ^ 748) + 697) ^ 249688676, cK968.K[3] ^ 954817709), (boolean) (((cK968.K[2] + 230) ^ 977) - 1318588895), (boolean) (((cK968.K[7] + 871) ^ 141) - 249688169)));
        }
        XMLElement xMLElementB = c.b(mS(((cK968.K[10] ^ 984) + 912) ^ 221372968, (-1168746784) + cK968.K[5], cK968.K[9] - 1518143678));
        if (xMLElementB == null) {
            return vector;
        }
        Enumeration lIIIIllIIIIIII = xMLElementB.b.elements();
        while (lIIIIllIIIIIII.hasMoreElements()) {
            XMLElement lIIIIllIIIIIIl = (XMLElement) lIIIIllIIIIIII.nextElement();
            if (lIIIIllIIIIIIl.c.equals(mS(((cK968.K[5] ^ 598) + 452) ^ 1168747826, cK968.K[12] ^ 1055413688, cK968.K[9] ^ 1518147894))) {
                int i2 = ((cK968.K[5] ^ 247) + 229) ^ 1168747189;
                if (lIIIIllIIIIIIl.d(mS(((cK968.K[14] + 653) ^ 333) - 586648892, ((cK968.K[12] + 434) ^ 403) - 1055413980, cK968.K[7] - 249646880), (String) null) != null && lIIIIllIIIIIIl.d(mS(cK968.K[4] - 903687790, ((cK968.K[8] + 526) ^ 443) - 406611764, ((cK968.K[2] + 374) ^ 28) - 1318548517), (String) null).equals(mS(((cK968.K[0] + 905) ^ 804) - 1240755270, ((cK968.K[7] + 448) ^ 742) - 249687511, cK968.K[6] ^ 368162533))) {
                    i2 = cK968.K[15] ^ 503729972;
                    d.setDefaultDevice(((cK968.K[6] ^ 601) + 152) ^ 368121381);
                }
                String strC = lIIIIllIIIIIIl.c(mS((-1055413411) + cK968.K[12], (-586648936) + cK968.K[14], cK968.K[9] ^ 1518154096), (String) null);
                String lIIIIllIIIIlIl = lIIIIllIIIIIIl.c(mS(cK968.K[15] ^ 503729738, ((cK968.K[1] ^ 30) + 292) ^ 740172913, ((cK968.K[4] ^ 742) + 309) ^ 903721286), (String) null);
                String strC2 = lIIIIllIIIIIIl.c(mS((-1168746426) + cK968.K[5], (-368121807) + cK968.K[6], cK968.K[5] - 1168706439), (String) null);
                String strC3 = lIIIIllIIIIIIl.c(mS(((cK968.K[5] ^ 211) + 1000) ^ 1168747985, cK968.K[1] ^ 740172609, cK968.K[11] ^ 790908518), (String) null);
                if (strC3 == null) {
                    vector.add(new DeviceEntry(strC, lIIIIllIIIIlIl, (boolean) i2, strC2, f));
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    vector.add(new DeviceEntry(strC, lIIIIllIIIIlIl, strC3, i2));
                }
            }
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return vector;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v18, types: [boolean, int] */
    public static boolean isWindowOnStart(String lIIIIIlllllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement xMLElementB = c.b(mS(((cK968.K[11] + 249) ^ 885) - 790947192, cK968.K[4] ^ 903688161, ((cK968.K[4] + 520) ^ 94) - 903640064));
        if (xMLElementB == null) {
            return cK968.K[14] - 586648940;
        }
        XMLElement lIIIIIlllllIlI = xMLElementB.b(lIIIIIlllllIIl);
        return lIIIIIlllllIlI == null ? cK968.K[5] - 1168746791 : lIIIIIlllllIlI.d(mS(cK968.K[4] - 903688016, cK968.K[7] ^ 249687418, ((cK968.K[12] ^ 401) + 864) ^ 1055451452), mS(((cK968.K[6] + 244) ^ 242) - 368121845, ((cK968.K[6] + 388) ^ 247) - 368122282, (-1518145003) + cK968.K[9])).trim().toLowerCase().equals(mS(cK968.K[3] ^ 954838528, cK968.K[13] - 570463771, ((cK968.K[2] + 714) ^ 165) - 1318548006));
    }

    public static Map a() {
        String strC;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        HashMap map = new HashMap();
        XMLElement lIIIIllIllIlIl = c.b(mS(((cK968.K[11] + 249) ^ 885) - 790946687, cK968.K[4] ^ 903688172, ((cK968.K[4] + 520) ^ 94) - 903625418));
        if (lIIIIllIllIlIl == null) {
            return map;
        }
        Enumeration enumerationElements = lIIIIllIllIlIl.b.elements();
        while (enumerationElements.hasMoreElements()) {
            XMLElement lIIIIllIlllIll = (XMLElement) enumerationElements.nextElement();
            if (lIIIIllIlllIll.c.equals(mS(cK968.K[14] - 586648282, cK968.K[5] - 1168746782, cK968.K[4] - 903624865)) && (strC = lIIIIllIlllIll.c(mS(cK968.K[7] ^ 249688038, ((cK968.K[12] ^ 401) + 864) ^ 1055414150, ((cK968.K[6] + 244) ^ 242) - 368070312), (String) null)) != null) {
                HashMap lIIIIllIlllIIl = new HashMap();
                lIIIIllIlllIIl.put(mS(((cK968.K[6] + 388) ^ 247) - 368121611, (-1518186681) + cK968.K[9], cK968.K[3] ^ 954819763), getEmulatorID());
                Enumeration lIIIIllIlllIII = lIIIIllIlllIll.b.elements();
                while (lIIIIllIlllIII.hasMoreElements()) {
                    XMLElement lIIIIllIllllIl = (XMLElement) lIIIIllIlllIII.nextElement();
                    if (lIIIIllIllllIl.c.equals(mS(cK968.K[13] - 570463089, ((cK968.K[2] + 714) ^ 165) - 1318589261, cK968.K[12] ^ 1055432410))) {
                        Enumeration enumerationElements2 = lIIIIllIllllIl.b.elements();
                        while (enumerationElements2.hasMoreElements()) {
                            XMLElement lIIIIllIlllllI = (XMLElement) enumerationElements2.nextElement();
                            if (lIIIIllIlllllI.c.equals(mS(cK968.K[9] - 1518185995, ((cK968.K[9] ^ 808) + 936) ^ 1518188443, ((cK968.K[0] + 194) ^ 441) - 1240702901))) {
                                String lIIIIllIllllll = lIIIIllIlllllI.d(mS((-570463492) + cK968.K[13], cK968.K[6] ^ 368121808, ((cK968.K[15] ^ 262) + 4) ^ 503762820), (String) null);
                                lIIIIllIlllIIl.put(lIIIIllIllllll, lIIIIllIlllllI.d(mS(((cK968.K[7] ^ 553) + 602) ^ 249688248, ((cK968.K[15] ^ 799) + 720) ^ 503729919, ((cK968.K[10] ^ 391) + 502) ^ 221339312), (String) null));
                            }
                            int i2 = cK968.K[1];
                            if (((i2 * (i2 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
                map.put(strC, lIIIIllIlllIIl);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        return map;
    }

    public static void setTabViewMode(String lIIIIIIIllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIIIIIIllIlIl == null || lIIIIIIIllIlIl.trim().isEmpty()) {
            lIIIIIIIllIlIl = mS(((cK968.K[11] + 249) ^ 885) - 790946994, cK968.K[4] ^ 903688160, ((cK968.K[4] + 520) ^ 94) - 903649397);
        }
        c.c(mS(cK968.K[14] - 586648610, cK968.K[5] - 1168746780, cK968.K[4] - 903649251)).d = lIIIIIIIllIlIl.trim().toUpperCase();
        saveConfig();
    }

    public static Rectangle getWindow(String lIIIIIlllIIlII, Rectangle lIIIIIlllIIIll) {
        XMLElement xMLElementB;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement lIIIIIlllIIIlI = c.b(mS(((cK968.K[11] + 249) ^ 885) - 790947192, cK968.K[4] ^ 903688161, ((cK968.K[4] + 520) ^ 94) - 903640064));
        if (lIIIIIlllIIIlI != null && (xMLElementB = lIIIIIlllIIIlI.b(lIIIIIlllIIlII)) != null) {
            Rectangle rectangle = new Rectangle();
            rectangle.x = xMLElementB.a(mS(cK968.K[14] - 586648908, cK968.K[5] - 1168746790, cK968.K[4] - 903644083), lIIIIIlllIIIll.x);
            rectangle.y = xMLElementB.a(mS(cK968.K[7] ^ 249687388, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368077794), lIIIIIlllIIIll.y);
            rectangle.width = xMLElementB.a(mS(((cK968.K[6] + 388) ^ 247) - 368122253, (-1518186686) + cK968.K[9], cK968.K[3] ^ 954794888), lIIIIIlllIIIll.width);
            rectangle.height = xMLElementB.a(mS(cK968.K[13] - 570463736, ((cK968.K[2] + 714) ^ 165) - 1318589265, cK968.K[12] ^ 1055456043), lIIIIIlllIIIll.height);
            return rectangle;
        }
        return lIIIIIlllIIIll;
    }

    public static void setRecordStoreManagerClassName(String lIIIIlIIIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            c.c(mS(((cK968.K[11] + 249) ^ 885) - 790946988, cK968.K[4] ^ 903688180, ((cK968.K[4] + 520) ^ 94) - 903648691)).a(mS(cK968.K[14] - 586648575, cK968.K[5] - 1168746786, cK968.K[4] - 903647814), (Object) lIIIIlIIIIlIII);
            saveConfig();
        }
    }

    public static void setRecentDirectory(String lIIIIIlIllIlIl, String lIIIIIlIllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            c.c(mS(((cK968.K[11] + 249) ^ 885) - 790946944, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903651662)).c(lIIIIIlIllIlIl).d = lIIIIIlIllIllI;
            saveConfig();
        }
    }

    public static void setEmulatorID(String lIIIIIIlllIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            b = lIIIIIIlllIIlI;
        }
    }

    public static void changeDeviceEntry(DeviceEntry lIIIIlIlIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement lIIIIlIlIlIlIl = c.b(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688161, ((cK968.K[4] + 520) ^ 94) - 903645611));
        if (lIIIIlIlIlIlIl != null) {
            Enumeration enumerationElements = lIIIIlIlIlIlIl.b.elements();
            while (enumerationElements.hasMoreElements()) {
                XMLElement xMLElement = (XMLElement) enumerationElements.nextElement();
                if (xMLElement.c.equals(mS(cK968.K[14] - 586648933, cK968.K[5] - 1168746785, cK968.K[4] - 903644657)) && xMLElement.c(mS(cK968.K[7] ^ 249687408, ((cK968.K[12] ^ 401) + 864) ^ 1055414149, ((cK968.K[6] + 244) ^ 242) - 368078363), (String) null).equals(lIIIIlIlIlIllI.getDescriptorLocation())) {
                    if (lIIIIlIlIlIllI.isDefaultDevice()) {
                        xMLElement.a(mS(((cK968.K[6] + 388) ^ 247) - 368121911, (-1518186684) + cK968.K[9], cK968.K[3] ^ 954806300), (Object) mS(cK968.K[13] - 570463710, ((cK968.K[2] + 714) ^ 165) - 1318589267, cK968.K[12] ^ 1055454351));
                        int i2 = cK968.K[1];
                        if (((i2 * (i2 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        xMLElement.e(mS(cK968.K[9] - 1518186315, ((cK968.K[9] ^ 808) + 936) ^ 1518188436, ((cK968.K[0] + 194) ^ 441) - 1240715016));
                    }
                    saveConfig();
                    return;
                }
            }
        }
    }

    public static String getRecentDirectory(String lIIIIIlIllllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String lIIIIIlIlllIll = mS(((cK968.K[11] + 249) ^ 885) - 790946631, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903636061);
        XMLElement lIIIIIlIllllIl = c.b(mS(cK968.K[14] - 586648549, cK968.K[5] - 1168746786, cK968.K[4] - 903651204));
        if (lIIIIIlIllllIl != null) {
            return lIIIIIlIllllIl.c(lIIIIIlIllllll, lIIIIIlIlllIll);
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return lIIIIIlIlllIll;
    }

    public static void removeDeviceEntry(DeviceEntry lIIIIlIllIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement lIIIIlIllIIIlI = c.b(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688161, ((cK968.K[4] + 520) ^ 94) - 903645611));
        if (lIIIIlIllIIIlI != null) {
            Enumeration lIIIIlIllIIlII = lIIIIlIllIIIlI.b.elements();
            while (lIIIIlIllIIlII.hasMoreElements()) {
                XMLElement xMLElement = (XMLElement) lIIIIlIllIIlII.nextElement();
                if (xMLElement.c.equals(mS(cK968.K[14] - 586648933, cK968.K[5] - 1168746785, cK968.K[4] - 903644657))) {
                    String lIIIIlIllIIllI = xMLElement.c(mS(cK968.K[7] ^ 249687408, ((cK968.K[12] ^ 401) + 864) ^ 1055414149, ((cK968.K[6] + 244) ^ 242) - 368078363), (String) null);
                    if (lIIIIlIllIIllI == null) {
                        lIIIIlIllIIIlI.b(xMLElement);
                        saveConfig();
                        int i2 = cK968.K[1];
                        if (((i2 * (i2 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (lIIIIlIllIIllI.equals(lIIIIlIllIIIll.getDescriptorLocation())) {
                        lIIIIlIllIIIlI.b(xMLElement);
                        saveConfig();
                        return;
                    }
                }
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
    }

    public static File getConfigPath() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (a == null) {
            a = b();
        }
        return a;
    }

    public static void setDeviceEntryDisplaySize(DeviceEntry lIIIIlIIIllIIl, Rectangle lIIIIlIIIllIII) {
        XMLElement xMLElementB;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIIIlIIIllIIl == null || (xMLElementB = c.b(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688161, ((cK968.K[4] + 520) ^ 94) - 903645611))) == null) {
            return;
        }
        Enumeration enumerationElements = xMLElementB.b.elements();
        while (enumerationElements.hasMoreElements()) {
            XMLElement lIIIIlIIIllllI = (XMLElement) enumerationElements.nextElement();
            if (lIIIIlIIIllllI.c.equals(mS(cK968.K[14] - 586648933, cK968.K[5] - 1168746785, cK968.K[4] - 903644657)) && lIIIIlIIIllllI.c(mS(cK968.K[7] ^ 249687408, ((cK968.K[12] ^ 401) + 864) ^ 1055414149, ((cK968.K[6] + 244) ^ 242) - 368078363), (String) null).equals(lIIIIlIIIllIIl.getDescriptorLocation())) {
                XMLElement xMLElementC = lIIIIlIIIllllI.c(mS(((cK968.K[6] + 388) ^ 247) - 368122264, (-1518186682) + cK968.K[9], cK968.K[3] ^ 954795327));
                XMLElement xMLElementC2 = xMLElementC.c(mS(cK968.K[13] - 570463743, ((cK968.K[2] + 714) ^ 165) - 1318589270, cK968.K[12] ^ 1055455629));
                String lIIIIlIIIllIll = String.valueOf(lIIIIlIIIllIII.x);
                xMLElementC2.d = lIIIIlIIIllIll;
                XMLElement xMLElementC3 = xMLElementC.c(mS(cK968.K[9] - 1518186658, ((cK968.K[9] ^ 808) + 936) ^ 1518188434, ((cK968.K[0] + 194) ^ 441) - 1240711437));
                String lIIIIlIIIllIll2 = String.valueOf(lIIIIlIIIllIII.y);
                xMLElementC3.d = lIIIIlIIIllIll2;
                XMLElement xMLElementC4 = xMLElementC.c(mS((-570463741) + cK968.K[13], cK968.K[6] ^ 368121809, ((cK968.K[15] ^ 262) + 4) ^ 503768062));
                String lIIIIlIIIllIll3 = String.valueOf(lIIIIlIIIllIII.width);
                xMLElementC4.d = lIIIIlIIIllIll3;
                XMLElement xMLElementC5 = xMLElementC.c(mS(((cK968.K[7] ^ 553) + 602) ^ 249688457, ((cK968.K[15] ^ 799) + 720) ^ 503729916, ((cK968.K[10] ^ 391) + 502) ^ 221343784));
                String lIIIIlIIIllIll4 = String.valueOf(lIIIIlIIIllIII.height);
                xMLElementC5.d = lIIIIlIIIllIll4;
                saveConfig();
                return;
            }
        }
    }

    public static void saveProxies() {
        String id;
        String name;
        String host;
        String username;
        String password;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement xMLElementC = c.c(mS(((cK968.K[11] + 249) ^ 885) - 790946630, cK968.K[4] ^ 903688161, ((cK968.K[4] + 520) ^ 94) - 903635654));
        xMLElementC.b.removeAllElements();
        for (ProxyInfo proxyInfo : ProxyManager.getInstance().getProxies()) {
            XMLElement xMLElementA = xMLElementC.a(mS(cK968.K[14] - 586648228, cK968.K[5] - 1168746786, cK968.K[4] - 903634975));
            String strMS = mS(cK968.K[7] ^ 249687984, ((cK968.K[12] ^ 401) + 864) ^ 1055414157, ((cK968.K[6] + 244) ^ 242) - 368068851);
            if (proxyInfo.getId() != null) {
                id = proxyInfo.getId();
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                id = "";
            }
            xMLElementA.a(strMS, id);
            String strMS2 = mS(((cK968.K[6] + 388) ^ 247) - 368121568, (-1518186687) + cK968.K[9], cK968.K[3] ^ 954822390);
            if (proxyInfo.getName() != null) {
                name = proxyInfo.getName();
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                name = "";
            }
            xMLElementA.a(strMS2, name);
            xMLElementA.a(mS(cK968.K[13] - 570463052, ((cK968.K[2] + 714) ^ 165) - 1318589267, cK968.K[12] ^ 1055430133), proxyInfo.getType().name());
            String strMS3 = mS(cK968.K[9] - 1518185964, ((cK968.K[9] ^ 808) + 936) ^ 1518188439, ((cK968.K[0] + 194) ^ 441) - 1240705926);
            if (proxyInfo.getHost() != null) {
                host = proxyInfo.getHost();
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                host = "";
            }
            xMLElementA.a(strMS3, host);
            xMLElementA.a(mS((-570463044) + cK968.K[13], cK968.K[6] ^ 368121808, ((cK968.K[15] ^ 262) + 4) ^ 503746372), String.valueOf(proxyInfo.getPort()));
            String strMS4 = mS(((cK968.K[7] ^ 553) + 602) ^ 249688945, ((cK968.K[15] ^ 799) + 720) ^ 503729906, ((cK968.K[10] ^ 391) + 502) ^ 221322478);
            if (proxyInfo.getUsername() != null) {
                username = proxyInfo.getUsername();
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                username = "";
            }
            xMLElementA.a(strMS4, username);
            String strMS5 = mS(((cK968.K[5] ^ 574) + 734) ^ 1168748304, cK968.K[7] ^ 249687413, ((cK968.K[7] + 201) ^ 595) - 249637018);
            if (proxyInfo.getPassword() != null) {
                password = proxyInfo.getPassword();
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                password = "";
            }
            xMLElementA.a(strMS5, password);
            xMLElementA.a(mS(cK968.K[13] - 570463024, ((cK968.K[2] + 110) ^ 745) - 1318589304, ((cK968.K[7] ^ 748) + 697) ^ 249640922), String.valueOf(proxyInfo.isEnabled()));
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
        }
        XMLElement xMLElementC2 = c.c(mS(cK968.K[3] ^ 954838199, ((cK968.K[2] + 230) ^ 977) - 1318588884, ((cK968.K[7] + 871) ^ 141) - 249637258));
        xMLElementC2.b.removeAllElements();
        for (Map.Entry entry : ProxyManager.getInstance().getAssignments().entrySet()) {
            XMLElement xMLElementA2 = xMLElementC2.a(mS(((cK968.K[10] ^ 984) + 912) ^ 221372713, (-1168746781) + cK968.K[5], cK968.K[9] - 1518135648));
            xMLElementA2.a(mS(((cK968.K[5] ^ 598) + 452) ^ 1168748094, cK968.K[12] ^ 1055413686, cK968.K[9] ^ 1518168428), (String) entry.getKey());
            xMLElementA2.a(mS(((cK968.K[5] ^ 247) + 229) ^ 1168746918, ((cK968.K[14] + 653) ^ 333) - 586649261, ((cK968.K[12] + 434) ^ 403) - 1055357983), (String) entry.getValue());
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        }
        saveConfig();
    }

    public static String getEmulatorID() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void loadProxies() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement lIIIIIlIlIIIIl = c.b(mS(((cK968.K[11] + 249) ^ 885) - 790946630, cK968.K[4] ^ 903688161, ((cK968.K[4] + 520) ^ 94) - 903635654));
        if (lIIIIIlIlIIIIl != null) {
            ArrayList arrayList = new ArrayList();
            Enumeration enumerationElements = lIIIIIlIlIIIIl.b.elements();
            while (enumerationElements.hasMoreElements()) {
                XMLElement lIIIIIlIlIlIIl = (XMLElement) enumerationElements.nextElement();
                if (lIIIIIlIlIlIIl.c.equals(mS(cK968.K[14] - 586648228, cK968.K[5] - 1168746786, cK968.K[4] - 903634975))) {
                    ProxyInfo proxyInfo = new ProxyInfo();
                    proxyInfo.setId(lIIIIIlIlIlIIl.c(mS(cK968.K[7] ^ 249687984, ((cK968.K[12] ^ 401) + 864) ^ 1055414157, ((cK968.K[6] + 244) ^ 242) - 368068851), ""));
                    proxyInfo.setName(lIIIIIlIlIlIIl.c(mS(((cK968.K[6] + 388) ^ 247) - 368121568, (-1518186687) + cK968.K[9], cK968.K[3] ^ 954822390), ""));
                    try {
                        proxyInfo.setType(ProxyInfo.Type.valueOf(lIIIIIlIlIlIIl.c(mS(cK968.K[13] - 570463052, ((cK968.K[2] + 714) ^ 165) - 1318589267, cK968.K[12] ^ 1055430133), mS(cK968.K[9] - 1518185897, ((cK968.K[9] ^ 808) + 936) ^ 1518188439, ((cK968.K[0] + 194) ^ 441) - 1240699351))));
                        int i2 = cK968.K[1];
                        if (((i2 * (i2 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (Exception e2) {
                        proxyInfo.setType(ProxyInfo.Type.HTTP);
                    }
                    proxyInfo.setHost(lIIIIIlIlIlIIl.c(mS((-570463048) + cK968.K[13], cK968.K[6] ^ 368121808, ((cK968.K[15] ^ 262) + 4) ^ 503746536), ""));
                    proxyInfo.setPort(lIIIIIlIlIlIIl.a(mS(((cK968.K[7] ^ 553) + 602) ^ 249688949, ((cK968.K[15] ^ 799) + 720) ^ 503729918, ((cK968.K[10] ^ 391) + 502) ^ 221323214), ((cK968.K[5] ^ 574) + 734) ^ 1168749159));
                    proxyInfo.setUsername(lIIIIIlIlIlIIl.c(mS(cK968.K[7] ^ 249687970, ((cK968.K[7] + 201) ^ 595) - 249687053, cK968.K[13] - 570414028), ""));
                    proxyInfo.setPassword(lIIIIIlIlIlIIl.c(mS(((cK968.K[2] + 110) ^ 745) - 1318588568, ((cK968.K[7] ^ 748) + 697) ^ 249688642, cK968.K[3] ^ 954821946), ""));
                    proxyInfo.setEnabled(lIIIIIlIlIlIIl.c(mS(((cK968.K[2] + 230) ^ 977) - 1318588144, ((cK968.K[7] + 871) ^ 141) - 249688162, ((cK968.K[10] ^ 984) + 912) ^ 221325240), mS((-1168746726) + cK968.K[5], cK968.K[9] - 1518186687, ((cK968.K[5] ^ 598) + 452) ^ 1168706564)).equalsIgnoreCase(mS(cK968.K[12] ^ 1055413759, cK968.K[9] ^ 1518186695, ((cK968.K[5] ^ 247) + 229) ^ 1168706436)));
                    if (!proxyInfo.getId().isEmpty()) {
                        arrayList.add(proxyInfo);
                    }
                }
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            ProxyManager.getInstance().setProxies(arrayList);
        }
        XMLElement lIIIIIlIlIIIII = c.b(mS(((cK968.K[14] + 653) ^ 333) - 586648510, ((cK968.K[12] + 434) ^ 403) - 1055413976, cK968.K[7] - 249636510));
        if (lIIIIIlIlIIIII != null) {
            HashMap map = new HashMap();
            Enumeration lIIIIIlIlIIIlI = lIIIIIlIlIIIII.b.elements();
            while (lIIIIIlIlIIIlI.hasMoreElements()) {
                XMLElement xMLElement = (XMLElement) lIIIIIlIlIIIlI.nextElement();
                if (xMLElement.c.equals(mS(cK968.K[4] - 903687397, ((cK968.K[8] + 526) ^ 443) - 406611761, ((cK968.K[2] + 374) ^ 28) - 1318538015))) {
                    String strC = xMLElement.c(mS(((cK968.K[0] + 905) ^ 804) - 1240754556, ((cK968.K[7] + 448) ^ 742) - 249687507, cK968.K[6] ^ 368168571), "");
                    String lIIIIIlIlIIlIl = xMLElement.c(mS(cK968.K[15] ^ 503729190, ((cK968.K[6] ^ 601) + 152) ^ 368121378, (-1055357690) + cK968.K[12]), "");
                    if (!strC.isEmpty()) {
                        map.put(strC, lIIIIIlIlIIlIl);
                    }
                }
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            ProxyManager.getInstance().setAssignments(map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    public static boolean isLogConsoleLocationEnabled() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement xMLElementB = c.b(mS(((cK968.K[11] + 249) ^ 885) - 790946537, cK968.K[4] ^ 903688172, ((cK968.K[4] + 520) ^ 94) - 903632156));
        if (xMLElementB != null) {
            return xMLElementB.a(mS(cK968.K[5] - 1168745983, cK968.K[4] - 903688151, cK968.K[7] ^ 249638936), ((cK968.K[12] ^ 401) + 864) ^ 1055414158);
        }
        ?? r0 = cK968.K[14] - 586648939;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return r0;
    }

    public static void setLogConsoleLocationEnabled(boolean lIIIIlIIIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement lIIIIlIIIIIIII = c.c(mS(((cK968.K[11] + 249) ^ 885) - 790946537, cK968.K[4] ^ 903688172, ((cK968.K[4] + 520) ^ 94) - 903632156));
        if (lIIIIlIIIIIIIl) {
            lIIIIlIIIIIIII.a(mS(cK968.K[14] - 586648132, cK968.K[5] - 1168746776, cK968.K[4] - 903631489), (Object) mS(cK968.K[7] ^ 249687356, ((cK968.K[12] ^ 401) + 864) ^ 1055414155, ((cK968.K[6] + 244) ^ 242) - 368080649));
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIIIIlIIIIIIII.a(mS(((cK968.K[6] + 388) ^ 247) - 368121479, (-1518186676) + cK968.K[9], cK968.K[3] ^ 954823460), (Object) mS(cK968.K[13] - 570463706, ((cK968.K[2] + 714) ^ 165) - 1318589266, cK968.K[12] ^ 1055455078));
        }
        saveConfig();
    }

    public static void loadConfig(DeviceEntry lIIIlIIIIIIIll, EmulatorContext lIIIlIIIIIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        d = lIIIlIIIIIIIll;
        f = lIIIlIIIIIIIlI;
        try {
            try {
                if (new File(getConfigPath(), mS(((cK968.K[11] + 249) ^ 885) - 790946933, cK968.K[4] ^ 903688178, ((cK968.K[4] + 520) ^ 94) - 903650970)).exists()) {
                    a(mS(cK968.K[14] - 586648538, cK968.K[5] - 1168746771, cK968.K[4] - 903650512));
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    if (new File(getConfigPath(), mS(cK968.K[7] ^ 249687626, ((cK968.K[12] ^ 401) + 864) ^ 1055414149, ((cK968.K[6] + 244) ^ 242) - 368064777)).exists()) {
                        a(mS(((cK968.K[6] + 388) ^ 247) - 368121464, (-1518186681) + cK968.K[9], cK968.K[3] ^ 954823024));
                        Enumeration lIIIlIIIIIIlIl = getDeviceEntries().elements();
                        while (lIIIlIIIIIIlIl.hasMoreElements()) {
                            DeviceEntry deviceEntry = (DeviceEntry) lIIIlIIIIIIlIl.nextElement();
                            if (deviceEntry.canRemove()) {
                                removeDeviceEntry(deviceEntry);
                                File lIIIlIIIIIlIII = new File(getConfigPath(), deviceEntry.getFileName());
                                File fileCreateTempFile = File.createTempFile(mS(cK968.K[13] - 570462942, ((cK968.K[2] + 714) ^ 165) - 1318589268, cK968.K[12] ^ 1055425952), mS(cK968.K[9] - 1518185855, ((cK968.K[9] ^ 808) + 936) ^ 1518188439, ((cK968.K[0] + 194) ^ 441) - 1240701893), getConfigPath());
                                IOUtils.copyFile(lIIIlIIIIIlIII, fileCreateTempFile);
                                deviceEntry.setFileName(fileCreateTempFile.getName());
                                addDeviceEntry(deviceEntry);
                            }
                            int i3 = cK968.K[1];
                            if (((i3 * (i3 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        c();
                    }
                    if (e == null) {
                        getDeviceEntries();
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        saveConfig();
                    }
                }
                if (c == null) {
                    c();
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            } catch (Throwable th) {
                if (c == null) {
                    c();
                }
                throw th;
            }
        } catch (IOException lIIIlIIIIIIlII) {
            Logger.error((Throwable) lIIIlIIIIIIlII);
            c();
            if (c == null) {
                c();
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        g.read(c.c(mS((-570463384) + cK968.K[13], cK968.K[6] ^ 368121809, ((cK968.K[15] ^ 262) + 4) ^ 503766613)).c(mS(((cK968.K[7] ^ 553) + 602) ^ 249688098, ((cK968.K[15] ^ 799) + 720) ^ 503729916, ((cK968.K[10] ^ 391) + 502) ^ 221335443)));
        d();
        loadProxies();
        loadMemoryConfig();
    }

    public static int getTabCount() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement lIIIIIIlIIIlIl = c.b(mS(((cK968.K[11] + 249) ^ 885) - 790947255, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903646804));
        if (lIIIIIIlIIIlIl != null) {
            String lIIIIIIlIIIllI = lIIIIIIlIIIlIl.d(mS(cK968.K[14] - 586648856, cK968.K[5] - 1168746786, cK968.K[4] - 903646179), null);
            if (lIIIIIIlIIIllI == null) {
                Enumeration lIIIIIIlIIlIII = lIIIIIIlIIIlIl.b.elements();
                while (lIIIIIIlIIlIII.hasMoreElements()) {
                    XMLElement lIIIIIIlIIlIIl = (XMLElement) lIIIIIIlIIlIII.nextElement();
                    if (mS(cK968.K[7] ^ 249687337, ((cK968.K[12] ^ 401) + 864) ^ 1055414154, ((cK968.K[6] + 244) ^ 242) - 368079927).equals(lIIIIIIlIIlIIl.c) && lIIIIIIlIIlIIl.d != null && !lIIIIIIlIIlIIl.d.trim().isEmpty()) {
                        lIIIIIIlIIIllI = lIIIIIIlIIlIIl.d.trim();
                    }
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
            if (lIIIIIIlIIIllI != null) {
                try {
                    int lIIIIIIlIIIlll = Integer.parseInt(lIIIIIIlIIIllI);
                    if (lIIIIIIlIIIlll < ((cK968.K[6] + 388) ^ 247) - 368122286) {
                        lIIIIIIlIIIlll = (-1518186690) + cK968.K[9];
                    }
                    return lIIIIIIlIIIlll;
                } catch (NumberFormatException e2) {
                }
            }
        }
        return cK968.K[3] ^ 954838592;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -8669;
        sArr[1] = 21605;
        sArr[2] = -4638;
        sArr[3] = 20569;
        sArr[4] = 9324;
        sArr[5] = 4176;
        sArr[6] = -14778;
        sArr[7] = 25127;
        sArr[8] = 7805;
        sArr[9] = 12526;
        sArr[10] = -9246;
        sArr[11] = 23207;
        sArr[12] = 24635;
        sArr[13] = 8675;
        sArr[14] = -18106;
        sArr[15] = -8382;
        sArr[16] = 11863;
        sArr[17] = 5249;
        sArr[18] = -8672;
        sArr[19] = 16501;
        sArr[20] = 21638;
        sArr[21] = -2030;
        sArr[22] = -31247;
        sArr[23] = -30157;
        sArr[24] = 22153;
        sArr[25] = -7950;
        sArr[26] = 31710;
        sArr[27] = 4787;
        sArr[28] = 20495;
        sArr[29] = 544;
        sArr[30] = -18075;
        sArr[31] = 14105;
        sArr[32] = -29182;
        sArr[33] = 21627;
        sArr[34] = -18972;
        sArr[35] = 43;
        sArr[36] = 11302;
        sArr[37] = -22430;
        sArr[38] = -12797;
        sArr[39] = 540;
        sArr[40] = 7778;
        sArr[41] = -14067;
        sArr[42] = -21563;
        sArr[43] = 652;
        sArr[44] = -10216;
        sArr[45] = 31180;
        sArr[46] = -3595;
        sArr[47] = -28651;
        sArr[48] = 1800;
        sArr[49] = -2865;
        sArr[50] = 30031;
        sArr[51] = 14658;
        sArr[52] = -15019;
        sArr[53] = 8396;
        sArr[54] = -17086;
        sArr[55] = -19717;
        sArr[56] = -10543;
        sArr[57] = -1982;
        sArr[58] = 5098;
        sArr[59] = -30159;
        sArr[60] = -10299;
        sArr[61] = -13860;
        sArr[62] = 6563;
        sArr[63] = -26701;
        sArr[64] = -328;
        sArr[65] = 29712;
        sArr[66] = 21901;
        sArr[67] = -10092;
        sArr[68] = 27799;
        sArr[69] = -14244;
        sArr[70] = 5559;
        sArr[71] = 14986;
        sArr[72] = -22944;
        sArr[73] = -28461;
        sArr[74] = 19444;
        sArr[75] = -26037;
        sArr[76] = -14389;
        sArr[77] = -28230;
        sArr[78] = 18813;
        sArr[79] = -2148;
        sArr[80] = -27015;
        sArr[81] = -29681;
        sArr[82] = -31312;
        sArr[83] = 22675;
        sArr[84] = 13404;
        sArr[85] = 20600;
        sArr[86] = 1465;
        sArr[87] = -25998;
        sArr[88] = -12745;
        sArr[89] = -3923;
        sArr[90] = -23603;
        sArr[91] = -11740;
        sArr[92] = 20396;
        sArr[93] = -22063;
        sArr[94] = 14726;
        sArr[95] = -14430;
        sArr[96] = -18777;
        sArr[97] = 29737;
        sArr[98] = -4682;
        sArr[99] = -20391;
        sArr[100] = -25514;
        sArr[101] = -14286;
        sArr[102] = 3635;
        sArr[103] = -11668;
        sArr[104] = 20146;
        sArr[105] = -22245;
        sArr[106] = -1105;
        sArr[107] = -5516;
        sArr[108] = 6144;
        sArr[109] = -30175;
        sArr[110] = -20138;
        sArr[111] = -16526;
        sArr[112] = 9853;
        sArr[113] = 31921;
        sArr[114] = 9566;
        sArr[115] = 28852;
        sArr[116] = 11461;
        sArr[117] = 10425;
        sArr[118] = -31336;
        sArr[119] = 6899;
        sArr[120] = -8377;
        sArr[121] = 20660;
        sArr[122] = 9012;
        sArr[123] = -7413;
        sArr[124] = -2165;
        sArr[125] = 16762;
        sArr[126] = -7747;
        sArr[127] = -16421;
        sArr[128] = 30414;
        sArr[129] = -15016;
        sArr[130] = -27282;
        sArr[131] = 26785;
        sArr[132] = -21326;
        sArr[133] = -26412;
        sArr[134] = 1417;
        sArr[135] = 21186;
        sArr[136] = 30488;
        sArr[137] = -12191;
        sArr[138] = -1253;
        sArr[139] = -21792;
        sArr[140] = -10389;
        sArr[141] = 31116;
        sArr[142] = 22140;
        sArr[143] = -26729;
        sArr[144] = -6502;
        sArr[145] = 23824;
        sArr[146] = 3489;
        sArr[147] = 4276;
        sArr[148] = -11057;
        sArr[149] = -3833;
        sArr[150] = 17736;
        sArr[151] = 2731;
        sArr[152] = -30991;
        sArr[153] = 14500;
        sArr[154] = 29508;
        sArr[155] = 11035;
        sArr[156] = 16291;
        sArr[157] = 26931;
        sArr[158] = -9738;
        sArr[159] = 24594;
        sArr[160] = -22777;
        sArr[161] = -815;
        sArr[162] = -17072;
        sArr[163] = -7867;
        sArr[164] = -17066;
        sArr[165] = 8386;
        sArr[166] = 23873;
        sArr[167] = 15100;
        sArr[168] = 18130;
        sArr[169] = -4033;
        sArr[170] = -29787;
        sArr[171] = 15100;
        sArr[172] = 1916;
        sArr[173] = -20189;
        sArr[174] = 23046;
        sArr[175] = 2;
        sArr[176] = 7959;
        sArr[177] = -27455;
        sArr[178] = 7520;
        sArr[179] = -7883;
        sArr[180] = 15686;
        sArr[181] = 30930;
        sArr[182] = -6863;
        sArr[183] = -21771;
        sArr[184] = -22839;
        sArr[185] = 28724;
        sArr[186] = 23454;
        sArr[187] = -25930;
        sArr[188] = 20302;
        sArr[189] = -24223;
        sArr[190] = -15836;
        sArr[191] = -26665;
        sArr[192] = -10534;
        sArr[193] = 1232;
        sArr[194] = -4767;
        sArr[195] = 16628;
        sArr[196] = 13583;
        sArr[197] = 14663;
        sArr[198] = -2716;
        sArr[199] = 23261;
        sArr[200] = -10589;
        sArr[201] = 24652;
        sArr[202] = -29819;
        sArr[203] = 19150;
        sArr[204] = -24744;
        sArr[205] = -30377;
        sArr[206] = -15826;
        sArr[207] = 20422;
        sArr[208] = 22251;
        sArr[209] = -831;
        sArr[210] = -10916;
        sArr[211] = 8421;
        sArr[212] = -17216;
        sArr[213] = -22270;
        sArr[214] = 21789;
        sArr[215] = -23856;
        sArr[216] = 16151;
        sArr[217] = 12422;
        sArr[218] = -15498;
        sArr[219] = -7359;
        sArr[220] = 12007;
        sArr[221] = -32506;
        sArr[222] = -30659;
        sArr[223] = -18851;
        sArr[224] = 28514;
        sArr[225] = -31336;
        sArr[226] = -4845;
        sArr[227] = -7810;
        sArr[228] = -27347;
        sArr[229] = -14043;
        sArr[230] = -19192;
        sArr[231] = -29853;
        sArr[232] = -12375;
        sArr[233] = 531;
        sArr[234] = 27404;
        sArr[235] = 13267;
        sArr[236] = -4361;
        sArr[237] = 246;
        sArr[238] = 2125;
        sArr[239] = -2482;
        sArr[240] = -20622;
        sArr[241] = 25992;
        sArr[242] = -2781;
        sArr[243] = 6508;
        sArr[244] = -19171;
        sArr[245] = -1739;
        sArr[246] = -19233;
        sArr[247] = -23784;
        sArr[248] = 30558;
        sArr[249] = -13817;
        sArr[250] = 17091;
        sArr[251] = -15480;
        sArr[252] = -14574;
        sArr[253] = 10549;
        sArr[254] = -18430;
        sArr[255] = -27106;
        sArr[256] = 28457;
        sArr[257] = 17819;
        sArr[258] = -744;
        sArr[259] = -30369;
        sArr[260] = 25946;
        sArr[261] = 406;
        sArr[262] = 13519;
        sArr[263] = 29461;
        sArr[264] = -22678;
        sArr[265] = 29205;
        sArr[266] = 19133;
        sArr[267] = 980;
        sArr[268] = 18032;
        sArr[269] = 16513;
        sArr[270] = 10566;
        sArr[271] = -258;
        sArr[272] = 6131;
        sArr[273] = 28089;
        sArr[274] = -15308;
        sArr[275] = 14893;
        sArr[276] = 3638;
        sArr[277] = 25102;
        sArr[278] = 31933;
        sArr[279] = -31882;
        sArr[280] = -20676;
        sArr[281] = -7763;
        sArr[282] = 25377;
        sArr[283] = 9005;
        sArr[284] = 28333;
        sArr[285] = 6358;
        sArr[286] = -14177;
        sArr[287] = -20879;
        sArr[288] = -24708;
        sArr[289] = 27950;
        sArr[290] = 27819;
        sArr[291] = -11854;
        sArr[292] = -16979;
        sArr[293] = 4439;
        sArr[294] = 5294;
        sArr[295] = 23441;
        sArr[296] = -6299;
        sArr[297] = 472;
        sArr[298] = -25847;
        sArr[299] = 4942;
        sArr[300] = 5864;
        sArr[301] = 26769;
        sArr[302] = -28599;
        sArr[303] = -22937;
        sArr[304] = 1882;
        sArr[305] = 19810;
        sArr[306] = -4893;
        sArr[307] = 24982;
        sArr[308] = 28073;
        sArr[309] = 16839;
        sArr[310] = -27500;
        sArr[311] = 6989;
        sArr[312] = -219;
        sArr[313] = -3627;
        sArr[314] = -11555;
        sArr[315] = 11044;
        sArr[316] = -8526;
        sArr[317] = 20657;
        sArr[318] = -30588;
        sArr[319] = 28290;
        sArr[320] = -18521;
        sArr[321] = 23935;
        sArr[322] = -6986;
        sArr[323] = 12635;
        sArr[324] = -6820;
        sArr[325] = 18806;
        sArr[326] = -25459;
        sArr[327] = -9404;
        sArr[328] = -16502;
        sArr[329] = 14841;
        sArr[330] = -17879;
        sArr[331] = -11282;
        sArr[332] = -4474;
        sArr[333] = 18584;
        sArr[334] = -12065;
        sArr[335] = 30463;
        sArr[336] = -30732;
        sArr[337] = -10695;
        sArr[338] = -7091;
        sArr[339] = -1594;
        sArr[340] = -10801;
        sArr[341] = 16770;
        sArr[342] = 31875;
        sArr[343] = 13244;
        sArr[344] = 18452;
        sArr[345] = -30339;
        sArr[346] = -28057;
        sArr[347] = -19457;
        sArr[348] = 15963;
        sArr[349] = 14444;
        sArr[350] = -14159;
        sArr[351] = -2355;
        sArr[352] = 14280;
        sArr[353] = 32331;
        sArr[354] = 21703;
        sArr[355] = -9834;
        sArr[356] = 1441;
        sArr[357] = -30275;
        sArr[358] = 23677;
        sArr[359] = 27575;
        sArr[360] = 26637;
        sArr[361] = 27062;
        sArr[362] = 19042;
        sArr[363] = -29745;
        sArr[364] = 1643;
        sArr[365] = -8098;
        sArr[366] = -1902;
        sArr[367] = 22190;
        sArr[368] = -22605;
        sArr[369] = 9757;
        sArr[370] = 15457;
        sArr[371] = 10666;
        sArr[372] = 5547;
        sArr[373] = 16843;
        sArr[374] = -21370;
        sArr[375] = -5159;
        sArr[376] = 24530;
        sArr[377] = -11901;
        sArr[378] = -5577;
        sArr[379] = 5116;
        sArr[380] = -26996;
        sArr[381] = 22661;
        sArr[382] = 30942;
        sArr[383] = 1665;
        sArr[384] = 4012;
        sArr[385] = -18946;
        sArr[386] = -4965;
        sArr[387] = 450;
        sArr[388] = 19645;
        sArr[389] = 14489;
        sArr[390] = -4582;
        sArr[391] = -13333;
        sArr[392] = -10319;
        sArr[393] = 31002;
        sArr[394] = -11629;
        sArr[395] = -23590;
        sArr[396] = 5671;
        sArr[397] = -18362;
        sArr[398] = 6397;
        sArr[399] = -8419;
        sArr[400] = -2014;
        sArr[401] = -18984;
        sArr[402] = -19438;
        sArr[403] = 2549;
        sArr[404] = -6656;
        sArr[405] = -26120;
        sArr[406] = 29781;
        sArr[407] = 19510;
        sArr[408] = -30708;
        sArr[409] = 6517;
        sArr[410] = -30136;
        sArr[411] = -17522;
        sArr[412] = -4570;
        sArr[413] = -12233;
        sArr[414] = 256;
        sArr[415] = -20704;
        sArr[416] = -20461;
        sArr[417] = -2537;
        sArr[418] = 1056;
        sArr[419] = -7707;
        sArr[420] = 32240;
        sArr[421] = 16904;
        sArr[422] = -15352;
        sArr[423] = -1046;
        sArr[424] = -26704;
        sArr[425] = 14681;
        sArr[426] = -30075;
        sArr[427] = -19494;
        sArr[428] = 18018;
        sArr[429] = -3995;
        sArr[430] = 16596;
        sArr[431] = 32467;
        sArr[432] = -26632;
        sArr[433] = -562;
        sArr[434] = -17303;
        sArr[435] = -1550;
        sArr[436] = -458;
        sArr[437] = 526;
        sArr[438] = 16395;
        sArr[439] = 2126;
        sArr[440] = 27810;
        sArr[441] = -9461;
        sArr[442] = -26105;
        sArr[443] = 8396;
        sArr[444] = -516;
        sArr[445] = -17427;
        sArr[446] = 27478;
        sArr[447] = 23894;
        sArr[448] = -917;
        sArr[449] = 13967;
        sArr[450] = 12320;
        sArr[451] = -32125;
        sArr[452] = 20006;
        sArr[453] = 2590;
        sArr[454] = -20485;
        sArr[455] = -30626;
        sArr[456] = -23374;
        sArr[457] = 15131;
        sArr[458] = 12759;
        sArr[459] = 14491;
        sArr[460] = -21041;
        sArr[461] = 29662;
        sArr[462] = 8997;
        sArr[463] = 3395;
        sArr[464] = 9274;
        sArr[465] = -16704;
        sArr[466] = 14395;
        sArr[467] = -1420;
        sArr[468] = -25067;
        sArr[469] = -17875;
        sArr[470] = 30702;
        sArr[471] = -20437;
        sArr[472] = 27777;
        sArr[473] = -3284;
        sArr[474] = 385;
        sArr[475] = 26711;
        sArr[476] = -4641;
        sArr[477] = -13306;
        sArr[478] = -15559;
        sArr[479] = -12971;
        sArr[480] = -23462;
        sArr[481] = 26308;
        sArr[482] = 16379;
        sArr[483] = 16910;
        sArr[484] = 22057;
        sArr[485] = 10853;
        sArr[486] = 10236;
        sArr[487] = -30625;
        sArr[488] = -21339;
        sArr[489] = 11096;
        sArr[490] = 10723;
        sArr[491] = 4152;
        sArr[492] = -29252;
        sArr[493] = -17437;
        sArr[494] = 15258;
        sArr[495] = -12874;
        sArr[496] = -4927;
        sArr[497] = -10653;
        sArr[498] = 12184;
        sArr[499] = 10863;
    }

    private static void mS_i1(short[] sArr) {
        sArr[500] = 24194;
        sArr[501] = 27269;
        sArr[502] = 12254;
        sArr[503] = 8383;
        sArr[504] = 23685;
        sArr[505] = 29432;
        sArr[506] = -26128;
        sArr[507] = 6215;
        sArr[508] = 7631;
        sArr[509] = 15316;
        sArr[510] = 17321;
        sArr[511] = 11685;
        sArr[512] = -4918;
        sArr[513] = -29036;
        sArr[514] = 1963;
        sArr[515] = -30112;
        sArr[516] = -22919;
        sArr[517] = 8853;
        sArr[518] = -52;
        sArr[519] = -1907;
        sArr[520] = -11179;
        sArr[521] = 27400;
        sArr[522] = -7744;
        sArr[523] = -14313;
        sArr[524] = -21089;
        sArr[525] = -5178;
        sArr[526] = 9083;
        sArr[527] = 17813;
        sArr[528] = -25446;
        sArr[529] = 9860;
        sArr[530] = -28765;
        sArr[531] = 8805;
        sArr[532] = 15984;
        sArr[533] = 29320;
        sArr[534] = -28732;
        sArr[535] = -24442;
        sArr[536] = 23644;
        sArr[537] = 13061;
        sArr[538] = 18907;
        sArr[539] = -20451;
        sArr[540] = 23990;
        sArr[541] = -15449;
        sArr[542] = -31856;
        sArr[543] = 17840;
        sArr[544] = -13131;
        sArr[545] = -6417;
        sArr[546] = 18284;
        sArr[547] = 4851;
        sArr[548] = 5876;
        sArr[549] = 17128;
        sArr[550] = 28615;
        sArr[551] = -16198;
        sArr[552] = -2816;
        sArr[553] = 12907;
        sArr[554] = -28317;
        sArr[555] = -32472;
        sArr[556] = -582;
        sArr[557] = -3143;
        sArr[558] = -13300;
        sArr[559] = -2656;
        sArr[560] = -15163;
        sArr[561] = 30431;
        sArr[562] = -14469;
        sArr[563] = 27360;
        sArr[564] = -2333;
        sArr[565] = 17123;
        sArr[566] = 14264;
        sArr[567] = -6007;
        sArr[568] = 21711;
        sArr[569] = -13696;
        sArr[570] = -9932;
        sArr[571] = 20729;
        sArr[572] = 9611;
        sArr[573] = 25506;
        sArr[574] = 27611;
        sArr[575] = 13715;
        sArr[576] = -27498;
        sArr[577] = 9997;
        sArr[578] = 8077;
        sArr[579] = 21200;
        sArr[580] = -4397;
        sArr[581] = 4851;
        sArr[582] = -6232;
        sArr[583] = -28519;
        sArr[584] = -21283;
        sArr[585] = -25968;
        sArr[586] = 20804;
        sArr[587] = -26359;
        sArr[588] = -31397;
        sArr[589] = 31571;
        sArr[590] = 13240;
        sArr[591] = -29260;
        sArr[592] = -31538;
        sArr[593] = 32545;
        sArr[594] = -10306;
        sArr[595] = -29978;
        sArr[596] = -14715;
        sArr[597] = -15676;
        sArr[598] = 10074;
        sArr[599] = 14525;
        sArr[600] = 23827;
        sArr[601] = -29242;
        sArr[602] = 6526;
        sArr[603] = 197;
        sArr[604] = -25263;
        sArr[605] = -13486;
        sArr[606] = 19495;
        sArr[607] = -8665;
        sArr[608] = -692;
        sArr[609] = -6430;
        sArr[610] = 7957;
        sArr[611] = 15070;
        sArr[612] = 20215;
        sArr[613] = -25841;
        sArr[614] = -8368;
        sArr[615] = 12556;
        sArr[616] = 19666;
        sArr[617] = 17019;
        sArr[618] = -22193;
        sArr[619] = 2196;
        sArr[620] = 3360;
        sArr[621] = 19263;
        sArr[622] = 13302;
        sArr[623] = 15890;
        sArr[624] = -739;
        sArr[625] = -16625;
        sArr[626] = 14116;
        sArr[627] = -25877;
        sArr[628] = -18714;
        sArr[629] = -11486;
        sArr[630] = 3907;
        sArr[631] = -5862;
        sArr[632] = -2846;
        sArr[633] = 4747;
        sArr[634] = 26975;
        sArr[635] = -30556;
        sArr[636] = -720;
        sArr[637] = 19250;
        sArr[638] = 1030;
        sArr[639] = -16894;
        sArr[640] = 21805;
        sArr[641] = 16127;
        sArr[642] = 32564;
        sArr[643] = 15067;
        sArr[644] = 22232;
        sArr[645] = -3406;
        sArr[646] = -12365;
        sArr[647] = 28907;
        sArr[648] = -29545;
        sArr[649] = -3510;
        sArr[650] = -32406;
        sArr[651] = -1855;
        sArr[652] = -27319;
        sArr[653] = 27472;
        sArr[654] = 11299;
        sArr[655] = 11810;
        sArr[656] = 21725;
        sArr[657] = 11955;
        sArr[658] = 18224;
        sArr[659] = -5417;
        sArr[660] = -28966;
        sArr[661] = 798;
        sArr[662] = -8393;
        sArr[663] = 28952;
        sArr[664] = 9453;
        sArr[665] = -28000;
        sArr[666] = -26328;
        sArr[667] = 16748;
        sArr[668] = 7408;
        sArr[669] = 29463;
        sArr[670] = -32178;
        sArr[671] = 17502;
        sArr[672] = -12940;
        sArr[673] = 14233;
        sArr[674] = 30516;
        sArr[675] = 29477;
        sArr[676] = -28885;
        sArr[677] = -9441;
        sArr[678] = -28930;
        sArr[679] = -3751;
        sArr[680] = -4689;
        sArr[681] = -11238;
        sArr[682] = 6402;
        sArr[683] = 473;
        sArr[684] = -4880;
        sArr[685] = -27937;
        sArr[686] = -15821;
        sArr[687] = 9267;
        sArr[688] = -17064;
        sArr[689] = -10386;
        sArr[690] = 28425;
        sArr[691] = 25455;
        sArr[692] = 26474;
        sArr[693] = -25722;
        sArr[694] = 28383;
        sArr[695] = -22248;
        sArr[696] = -27315;
        sArr[697] = -3080;
        sArr[698] = 2208;
        sArr[699] = 8567;
        sArr[700] = -17133;
        sArr[701] = 13058;
        sArr[702] = -28055;
        sArr[703] = 11369;
        sArr[704] = 15627;
        sArr[705] = -28818;
        sArr[706] = -24833;
        sArr[707] = 13090;
        sArr[708] = -12499;
        sArr[709] = 17253;
        sArr[710] = -22782;
        sArr[711] = 20835;
        sArr[712] = 11614;
        sArr[713] = -17401;
        sArr[714] = 20611;
        sArr[715] = 10696;
        sArr[716] = 9312;
        sArr[717] = -30008;
        sArr[718] = 29215;
        sArr[719] = 25726;
        sArr[720] = 28017;
        sArr[721] = -24775;
        sArr[722] = -12630;
        sArr[723] = -3214;
        sArr[724] = -20597;
        sArr[725] = -3223;
        sArr[726] = -12576;
        sArr[727] = 20839;
        sArr[728] = 7483;
        sArr[729] = 27566;
        sArr[730] = 16672;
        sArr[731] = -11990;
        sArr[732] = 7344;
        sArr[733] = -7463;
        sArr[734] = 17038;
        sArr[735] = -25495;
        sArr[736] = -8834;
        sArr[737] = -218;
        sArr[738] = 22213;
        sArr[739] = 922;
        sArr[740] = 20395;
        sArr[741] = 15265;
        sArr[742] = -4352;
        sArr[743] = -20110;
        sArr[744] = 19786;
        sArr[745] = 19379;
        sArr[746] = 22813;
        sArr[747] = -13966;
        sArr[748] = 15568;
        sArr[749] = -15647;
        sArr[750] = -7514;
        sArr[751] = 1111;
        sArr[752] = -8868;
        sArr[753] = 10064;
        sArr[754] = 16075;
        sArr[755] = 2932;
        sArr[756] = 18317;
        sArr[757] = 19399;
        sArr[758] = 22155;
        sArr[759] = -32404;
        sArr[760] = -6862;
        sArr[761] = -19485;
        sArr[762] = -7929;
        sArr[763] = 26972;
        sArr[764] = 21728;
        sArr[765] = 4841;
        sArr[766] = -21930;
        sArr[767] = -17326;
        sArr[768] = -6851;
        sArr[769] = 20258;
        sArr[770] = -12605;
        sArr[771] = -25754;
        sArr[772] = 32617;
        sArr[773] = -1112;
        sArr[774] = 9923;
        sArr[775] = 26998;
        sArr[776] = 23996;
        sArr[777] = -19513;
        sArr[778] = 28855;
        sArr[779] = -9748;
        sArr[780] = -13202;
        sArr[781] = -19817;
        sArr[782] = 25312;
        sArr[783] = -8994;
        sArr[784] = 9713;
        sArr[785] = 24601;
        sArr[786] = 9914;
        sArr[787] = -21594;
        sArr[788] = -16457;
        sArr[789] = 21421;
        sArr[790] = 28300;
        sArr[791] = 8679;
        sArr[792] = 9788;
        sArr[793] = -13395;
        sArr[794] = 12340;
        sArr[795] = 521;
        sArr[796] = 13451;
        sArr[797] = 8852;
        sArr[798] = -23924;
        sArr[799] = 19628;
        sArr[800] = 32159;
        sArr[801] = -12250;
        sArr[802] = -16746;
        sArr[803] = 985;
        sArr[804] = -8220;
        sArr[805] = 11260;
        sArr[806] = -22959;
        sArr[807] = -26222;
        sArr[808] = -8757;
        sArr[809] = 17270;
        sArr[810] = 30;
        sArr[811] = -11787;
        sArr[812] = 23669;
        sArr[813] = -19836;
        sArr[814] = -7450;
        sArr[815] = 11494;
        sArr[816] = 5520;
        sArr[817] = -12297;
        sArr[818] = -26984;
        sArr[819] = -13397;
        sArr[820] = -24642;
        sArr[821] = -11266;
        sArr[822] = 16019;
        sArr[823] = 31121;
        sArr[824] = 28135;
        sArr[825] = 5016;
        sArr[826] = 16444;
        sArr[827] = -5615;
        sArr[828] = -21359;
        sArr[829] = -11620;
        sArr[830] = -3133;
        sArr[831] = -29317;
        sArr[832] = -2962;
        sArr[833] = -28775;
        sArr[834] = -31208;
        sArr[835] = 23565;
        sArr[836] = 18419;
        sArr[837] = -27692;
        sArr[838] = 24141;
        sArr[839] = -28146;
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
