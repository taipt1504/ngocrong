package org.microemu.app;

import emu.cK968;
import emu.cless_L;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.Authenticator;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.URL;
import java.net.URLConnection;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Vector;
import java.util.jar.Attributes;
import java.util.jar.JarInputStream;
import java.util.zip.ZipException;
import javax.microedition.midlet.MIDlet;
import org.microemu.EmulatorContext;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.MIDletEntry;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;
import org.microemu.app.classloader.ExtensionsClassLoader;
import org.microemu.app.classloader.MIDletClassLoader;
import org.microemu.app.classloader.MIDletClassLoaderConfig;
import org.microemu.app.launcher.Launcher;
import org.microemu.app.ui.Message;
import org.microemu.app.ui.ResponseInterfaceListener;
import org.microemu.app.ui.StatusBarListener;
import org.microemu.app.util.DeviceEntry;
import org.microemu.app.util.FileRecordStoreManager;
import org.microemu.app.util.IOUtils;
import org.microemu.app.util.MIDletResourceLoader;
import org.microemu.app.util.MIDletSystemProperties;
import org.microemu.app.util.MIDletThread;
import org.microemu.app.util.MidletURLReference;
import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.impl.Rectangle;
import org.microemu.log.Logger;
import org.microemu.log.StdOutAppender;
import org.microemu.microedition.ImplFactory;
import org.microemu.microedition.ImplementationInitialization;
import org.microemu.microedition.io.ConnectorImpl;
import org.microemu.util.Base64Coder;
import org.microemu.util.JadMidletEntry;
import org.microemu.util.JadProperties;
import org.microemu.util.MemoryRecordStoreManager;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/Common.class */
public class Common implements MicroEmulator, CommonInterface {
    public static /* synthetic */ Class u;
    public static /* synthetic */ Class s;
    public static /* synthetic */ Class q;
    public /* synthetic */ EmulatorContext emulatorContext;
    public static /* synthetic */ Class r;
    public static /* synthetic */ StatusBarListener c;
    public /* synthetic */ ExtensionsClassLoader g;
    public static /* synthetic */ Class v;
    public static /* synthetic */ Launcher b;
    public /* synthetic */ RecordStoreManager e;
    public static /* synthetic */ Common a;
    public static /* synthetic */ Class t;
    public /* synthetic */ MIDletClassLoaderConfig i;
    private static short[] fD = new short[2457];
    public /* synthetic */ JadProperties jad = new JadProperties();
    public /* synthetic */ JadProperties d = new JadProperties();
    public /* synthetic */ ResponseInterfaceListener f = null;
    public /* synthetic */ Vector h = new Vector();
    public /* synthetic */ boolean j = ((cK968.K[11] + 249) ^ 885) - 790947335;
    public /* synthetic */ boolean k = cK968.K[4] ^ 903688166;
    public /* synthetic */ String l = null;
    public /* synthetic */ String m = null;
    public /* synthetic */ String n = null;
    public /* synthetic */ Object o = new Object();
    public /* synthetic */ boolean p = ((cK968.K[4] + 520) ^ 94) - 903688624;

    public void a(String lllIllIlllIIIIl, boolean lllIllIlllIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            Common lllIllIllIlllll = a;
            new cless_L(this, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688169, ((cK968.K[4] + 520) ^ 94) - 903645203), lllIllIllIlllll, lllIllIlllIIIIl, lllIllIlllIIIII).start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    public static void openMIDletUrlAsync(final String lllIlllIIIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Thread thread = new Thread(new Runnable() { // from class: org.microemu.app.Common.2
            private static short[] fD = new short[22];

            static {
                mS_i0(fD);
            }

            @Override // java.lang.Runnable
            public void run() {
                int i2 = cK968.K[0];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused2) {
                        throw null;
                    }
                }
                try {
                    Common.openMIDletUrlSafe(lllIlllIIIIIIII);
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Throwable lIIllllIIlIIIll) {
                    Message.error(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903645393), mS(cK968.K[14] - 586648935, cK968.K[5] - 1168746776, cK968.K[4] - 903644816) + lllIlllIIIIIIII + mS(cK968.K[7] ^ 249687401, ((cK968.K[12] ^ 401) + 864) ^ 1055414157, ((cK968.K[6] + 244) ^ 242) - 368078000) + Message.getCauseMessage(lIIllllIIlIIIll), lIIllllIIlIIIll);
                }
            }

            private static void mS_i0(short[] sArr) {
                sArr[0] = 1572;
                sArr[1] = 15467;
                sArr[2] = 15836;
                sArr[3] = -28577;
                sArr[4] = 31850;
                sArr[5] = 8193;
                sArr[6] = 32259;
                sArr[7] = 16958;
                sArr[8] = 7828;
                sArr[9] = -5889;
                sArr[10] = -23577;
                sArr[11] = 19136;
                sArr[12] = 12378;
                sArr[13] = -3615;
                sArr[14] = 2374;
                sArr[15] = -18616;
                sArr[16] = 3677;
                sArr[17] = 9347;
                sArr[18] = 32286;
                sArr[19] = 18553;
                sArr[20] = 1058;
                sArr[21] = 28706;
            }

            private static String mS(int i2, int i3, int i4) {
                char[] cArr = new char[i3];
                for (int i5 = 0; i5 < i3; i5++) {
                    int i6 = (cK968.K[(i2 + i5) & 15] ^ (i4 + (i5 * 31))) & 65535;
                    int i7 = (fD[i2 + i5] - ((i5 & 7) * 13)) & 65535;
                    cArr[i5] = (char) ((((i7 << 5) | (i7 >>> 11)) & 65535) ^ i6);
                }
                return new String(cArr);
            }
        }, mS(((cK968.K[11] + 249) ^ 885) - 790947320, cK968.K[4] ^ 903688182, ((cK968.K[4] + 520) ^ 94) - 903644629));
        thread.setDaemon(cK968.K[14] - 586648939);
        thread.start();
    }

    public void notifyImplementationMIDletDestroyed() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((ImplementationInitialization) it.next()).notifyMIDletDestroyed();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    @Override // org.microemu.MicroEmulator
    public String getAppProperty(String lllIlllIIlIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lllIlllIIlIlIlI.equals(mS(((cK968.K[11] + 249) ^ 885) - 790947304, cK968.K[4] ^ 903688179, ((cK968.K[4] + 520) ^ 94) - 903643942))) {
            return mS(cK968.K[14] - 586648888, cK968.K[5] - 1168746778, cK968.K[4] - 903646955);
        }
        if (lllIlllIIlIlIlI.equals(mS(cK968.K[7] ^ 249687356, ((cK968.K[12] ^ 401) + 864) ^ 1055414170, ((cK968.K[6] + 244) ^ 242) - 368080326))) {
            return mS(((cK968.K[6] + 388) ^ 247) - 368122201, (-1518186683) + cK968.K[9], cK968.K[3] ^ 954796999);
        }
        if (lllIlllIIlIlIlI.equals(mS(cK968.K[13] - 570463681, ((cK968.K[2] + 714) ^ 165) - 1318589245, cK968.K[12] ^ 1055453882))) {
            return mS(cK968.K[9] - 1518186571, ((cK968.K[9] ^ 808) + 936) ^ 1518188443, ((cK968.K[0] + 194) ^ 441) - 1240708085);
        }
        if (lllIlllIIlIlIlI.equals(mS((-570463647) + cK968.K[13], cK968.K[6] ^ 368121799, ((cK968.K[15] ^ 262) + 4) ^ 503772510))) {
            return Locale.getDefault().getLanguage();
        }
        if (lllIlllIIlIlIlI.equals(mS(((cK968.K[7] ^ 553) + 602) ^ 249688381, ((cK968.K[15] ^ 799) + 720) ^ 503729903, ((cK968.K[10] ^ 391) + 502) ^ 221339891))) {
            return System.getProperty(mS(((cK968.K[5] ^ 574) + 734) ^ 1168747871, cK968.K[7] ^ 249687408, ((cK968.K[7] + 201) ^ 595) - 249641558));
        }
        String property = this.jad.getProperty(lllIlllIIlIlIlI);
        String lllIlllIIlIllII = property;
        if (property == null) {
            lllIlllIIlIllII = this.d.getProperty(lllIlllIIlIlIlI);
        }
        return lllIlllIIlIllII;
    }

    @Override // org.microemu.MicroEmulator
    public void notifyDestroyed(MIDletContext lllIlllIIIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Logger.debug(mS(((cK968.K[11] + 249) ^ 885) - 790947154, cK968.K[4] ^ 903688169, ((cK968.K[4] + 520) ^ 94) - 903642602));
        notifyImplementationMIDletDestroyed();
        startLauncher(lllIlllIIIlllIl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public MIDletContext a(Class lllIllIlIlIIlll, MIDletAccess mIDletAccess) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (mIDletAccess != 0) {
            try {
                mIDletAccess.destroyApp(((cK968.K[11] + 249) ^ 885) - 790947334);
            } catch (Throwable lllIllIlIllIIII) {
                Message.error(mS(cK968.K[4] ^ 903687970, ((cK968.K[4] + 520) ^ 94) - 903688598, cK968.K[14] - 586602154) + Message.getCauseMessage(lllIllIlIllIIII), lllIllIlIllIIII);
            }
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        MIDletContext mIDletContext = new MIDletContext();
        MIDletBridge.setThreadMIDletContext(mIDletContext);
        MIDletBridge.getRecordStoreManager().init(MIDletBridge.getMicroEmulator());
        try {
            try {
                Object lllIllIlIlIllll = lllIllIlIlIIlll.newInstance();
                if (!(lllIllIlIlIllll instanceof MIDlet)) {
                    Message.error(mS(cK968.K[5] - 1168746569, cK968.K[4] - 903688145, cK968.K[7] ^ 249652312), mS(((cK968.K[12] ^ 401) + 864) ^ 1055414140, ((cK968.K[6] + 244) ^ 242) - 368121908, ((cK968.K[6] + 388) ^ 247) - 368086686) + lllIllIlIlIIlll.getName() + mS((-1518186442) + cK968.K[9], cK968.K[3] ^ 954838612, cK968.K[13] - 570427667));
                    MIDletBridge.setThreadMIDletContext((MIDletContext) null);
                    return null;
                }
                MIDlet lllIllIlIlIlIlI = (MIDlet) lllIllIlIlIllll;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                try {
                    if (mIDletContext.getMIDlet() != lllIllIlIlIlIlI) {
                        throw new Error(mS(cK968.K[6] ^ 368121587, ((cK968.K[15] ^ 262) + 4) ^ 503729711, ((cK968.K[7] ^ 553) + 602) ^ 249656645));
                    }
                    mIDletContext.getMIDletAccess().startApp();
                    b.setCurrentMIDlet(lllIllIlIlIlIlI);
                    MIDletBridge.setCurrentMIDlet(lllIllIlIlIlIlI);
                    notifyImplementationMIDletStart();
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                    MIDletBridge.setThreadMIDletContext((MIDletContext) null);
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                    return mIDletContext;
                } catch (Throwable lllIllIlIlIlIll) {
                    Message.error(mS(((cK968.K[15] ^ 799) + 720) ^ 503729700, ((cK968.K[10] ^ 391) + 502) ^ 221372072, ((cK968.K[5] ^ 574) + 734) ^ 1168712914), mS(cK968.K[7] ^ 249687106, ((cK968.K[7] + 201) ^ 595) - 249687037, cK968.K[13] - 570429116) + Message.getCauseMessage(lllIllIlIlIlIll), lllIllIlIlIlIll);
                    MIDletBridge.destroyMIDletContext(mIDletContext);
                    MIDletBridge.setThreadMIDletContext((MIDletContext) null);
                    return null;
                }
            } catch (Throwable th) {
                MIDletBridge.setThreadMIDletContext((MIDletContext) null);
                throw th;
            }
        } catch (Throwable lllIllIlIlIllIl) {
            Message.error(mS(((cK968.K[2] + 714) ^ 165) - 1318589049, cK968.K[12] ^ 1055413675, cK968.K[9] - 1518151582), mS(((cK968.K[9] ^ 808) + 936) ^ 1518188189, ((cK968.K[0] + 194) ^ 441) - 1240755532, (-570430910) + cK968.K[13]) + Message.getCauseMessage(lllIllIlIlIllIl), lllIllIlIlIllIl);
            MIDletBridge.destroyMIDletContext(mIDletContext);
            MIDletBridge.setThreadMIDletContext((MIDletContext) null);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public static MIDletClassLoader a(Common common, boolean z) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return common.b((boolean) (((cK968.K[11] + 249) ^ 885) - 790947334));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void handleStartMidletException(Throwable th) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // org.microemu.MicroEmulator
    public Launcher getLauncher() {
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

    public static JadProperties a(String lllIlIlIllllIll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return b(lllIlIlIllllIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void notifyImplementationMIDletStart() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((ImplementationInitialization) it.next()).notifyMIDletStart();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public static MIDletContext a(Common lllIlIlIlllIIlI, Class lllIlIlIlllIIIl, MIDletAccess lllIlIlIlllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIlIlllIIlI.a(lllIlIlIlllIIIl, lllIlIlIlllIIII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.MicroEmulator
    public int checkPermission(String lllIllIlIIIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return MIDletSystemProperties.getPermission(lllIllIlIIIIllI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v113, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v60, types: [boolean, int] */
    public void loadJar(String lllIllIIIlllIlI, String lllIllIIIlllIIl, MIDletClassLoader lllIllIIIlllIII) throws ClassNotFoundException {
        URL lllIllIIIlllllI;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lllIllIIIlllIIl == null) {
            throw new ClassNotFoundException(mS(((cK968.K[11] + 249) ^ 885) - 790946992, cK968.K[4] ^ 903688140, ((cK968.K[4] + 520) ^ 94) - 903648639));
        }
        Logger.debug(mS(cK968.K[14] - 586648555, cK968.K[5] - 1168746784, cK968.K[4] - 903651132), lllIllIIIlllIIl);
        dispose();
        MIDletBridge.clear();
        a(cK968.K[7] ^ 249687421);
        try {
            try {
                lllIllIIIlllllI = new URL(lllIllIIIlllIIl);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (MalformedURLException lllIllIIlIIlIII) {
                if (lllIllIIIlllIlI == null) {
                    Logger.error(mS(((cK968.K[12] ^ 401) + 864) ^ 1055413767, ((cK968.K[6] + 244) ^ 242) - 368121892, ((cK968.K[6] + 388) ^ 247) - 368084709), lllIllIIlIIlIII);
                    a((boolean) ((-1518186690) + cK968.K[9]));
                    a(cK968.K[3] ^ 954838592);
                    return;
                }
                try {
                    lllIllIIIlllllI = new URL(lllIllIIIlllIlI.substring(cK968.K[13] - 570463775, lllIllIIIlllIlI.lastIndexOf(((cK968.K[2] + 714) ^ 165) - 1318589224) + (cK968.K[12] ^ 1055413695)) + lllIllIIIlllIIl);
                    this.jad.setCorrectedJarURL(lllIllIIIlllllI.toExternalForm());
                    Logger.debug(mS(cK968.K[9] - 1518186277, ((cK968.K[9] ^ 808) + 936) ^ 1518188440, ((cK968.K[0] + 194) ^ 441) - 1240717630), lllIllIIIlllllI);
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (MalformedURLException lllIllIIlIIlIIl) {
                    Logger.error(mS((-570463383) + cK968.K[13], cK968.K[6] ^ 368121794, ((cK968.K[15] ^ 262) + 4) ^ 503766269), lllIllIIlIIlIIl);
                    a(((cK968.K[7] ^ 553) + 602) ^ 249688495);
                    a(((cK968.K[15] ^ 799) + 720) ^ 503729915);
                    return;
                }
            }
            if (lllIllIIIlllllI.getUserInfo() != null) {
                String strSaveJar2TmpFile = saveJar2TmpFile(lllIllIIIlllIIl, ((cK968.K[10] ^ 391) + 502) ^ 221372092);
                if (strSaveJar2TmpFile == null) {
                    a(((cK968.K[5] ^ 574) + 734) ^ 1168748022);
                    return;
                }
                try {
                    lllIllIIIlllllI = new URL(strSaveJar2TmpFile);
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (MalformedURLException lllIllIIlIIIlll) {
                    Logger.error(mS(cK968.K[7] ^ 249687252, ((cK968.K[7] + 201) ^ 595) - 249687030, cK968.K[13] - 570425061), lllIllIIlIIIlll);
                }
            }
            lllIllIIIlllIII.addURL(lllIllIIIlllllI);
            Launcher.removeMIDletEntries();
            this.d.clear();
            try {
                try {
                    InputStream resourceAsStream = lllIllIIIlllIII.getResourceAsStream(mS(((cK968.K[2] + 110) ^ 745) - 1318588855, ((cK968.K[7] ^ 748) + 697) ^ 249688670, cK968.K[3] ^ 954811813));
                    if (resourceAsStream == null) {
                        if (!describeJarProblem(lllIllIIIlllllI, lllIllIIIlllIII)) {
                            Message.error(mS(((cK968.K[2] + 230) ^ 977) - 1318588419, ((cK968.K[7] + 871) ^ 141) - 249688132, ((cK968.K[10] ^ 984) + 912) ^ 221318435));
                        }
                        IOUtils.closeQuietly(resourceAsStream);
                        a((boolean) ((-1168746790) + cK968.K[5]));
                        return;
                    }
                    this.d.read(resourceAsStream);
                    Attributes mainAttributes = this.d.getMainAttributes();
                    Iterator<Object> it = mainAttributes.keySet().iterator();
                    while (it.hasNext()) {
                        Attributes.Name lllIllIIlIIIlIl = (Attributes.Name) it.next();
                        String lllIllIIlIIIlII = (String) mainAttributes.get(lllIllIIlIIIlIl);
                        this.jad.getMainAttributes().put(lllIllIIlIIIlIl, lllIllIIlIIIlII);
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    IOUtils.closeQuietly(resourceAsStream);
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                    Launcher.setSuiteName(this.jad.getSuiteName());
                    Enumeration lllIllIIIllllII = this.jad.getMidletEntries().elements();
                    while (lllIllIIIllllII.hasMoreElements()) {
                        JadMidletEntry lllIllIIlIIIIII = (JadMidletEntry) lllIllIIIllllII.nextElement();
                        Launcher.addMIDletEntry(new MIDletEntry(lllIllIIlIIIIII.getName(), lllIllIIIlllIII.loadClass(lllIllIIlIIIIII.getClassName())));
                        int i7 = cK968.K[1];
                        if (((i7 * (i7 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    startLauncher(MIDletBridge.getMIDletContext());
                    setStatusBar("");
                    a(cK968.K[9] ^ 1518186690);
                    int i8 = cK968.K[1];
                    if (((i8 * (i8 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Throwable th) {
                    IOUtils.closeQuietly((InputStream) null);
                    throw th;
                }
            } catch (IOException lllIllIIlIIIIIl) {
                Message.error(mS(cK968.K[9] - 1518186178, ((cK968.K[5] ^ 598) + 452) ^ 1168747810, cK968.K[12] ^ 1055438564), lllIllIIlIIIIIl);
                IOUtils.closeQuietly((InputStream) null);
                int i9 = cK968.K[1];
                if (((i9 * (i9 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        } catch (Throwable th2) {
            a(((cK968.K[5] ^ 247) + 229) ^ 1168747188);
            throw th2;
        }
    }

    static {
        mS_i0(fD);
        mS_i1(fD);
        mS_i2(fD);
        mS_i3(fD);
        mS_i4(fD);
        c = null;
    }

    public static Class c(String lllIlIlIllIIllI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lllIlIlIllIIllI);
        } catch (ClassNotFoundException lllIlIlIllIIlll) {
            throw new NoClassDefFoundError().initCause(lllIlIlIllIIlll);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v256, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v263, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v271, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v309, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v356, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v387, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v394, types: [boolean, int] */
    public boolean initParams(List lllIlIlllIIlIlI, DeviceEntry lllIlIlllIIlIIl, Class lllIlIlllIIlIII) throws ConfigurationException {
        String canonicalFileURL;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i2 = ((cK968.K[11] + 249) ^ 885) - 790947335;
        MIDletClassLoaderConfig lllIlIlllIIIllI = new MIDletClassLoaderConfig();
        Class<?> cls = null;
        String lllIlIlllIIIlII = null;
        int lllIlIlllIIIIll = cK968.K[4] ^ (-903688167);
        int lllIlIllIllIlIl = ((cK968.K[4] + 520) ^ 94) - 903688625;
        RecordStoreManager lllIlIlllIIIIIl = null;
        Iterator it = lllIlIlllIIlIlI.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            it.remove();
            if (str.equals(mS(cK968.K[14] - 586648404, cK968.K[5] - 1168746785, cK968.K[4] - 903629436)) || str.equals(mS(cK968.K[7] ^ 249687907, ((cK968.K[12] ^ 401) + 864) ^ 1055414154, ((cK968.K[6] + 244) ^ 242) - 368062981))) {
                System.out.println(usage());
                System.exit((-1518186691) + cK968.K[9]);
            } else if (str.equals(mS(((cK968.K[6] + 388) ^ 247) - 368121740, (-1518186687) + cK968.K[9], cK968.K[3] ^ 954812826))) {
                Config.setEmulatorID((String) it.next());
                it.remove();
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (str.equals(mS(cK968.K[13] - 570463224, ((cK968.K[2] + 714) ^ 165) - 1318589257, cK968.K[12] ^ 1055436179)) || str.equals(mS(cK968.K[9] - 1518186126, ((cK968.K[9] ^ 808) + 936) ^ 1518188446, ((cK968.K[0] + 194) ^ 441) - 1240691525)) || str.equals(mS((-570463197) + cK968.K[13], cK968.K[6] ^ 368121810, ((cK968.K[15] ^ 262) + 4) ^ 503756107))) {
                lllIlIlllIIIllI.addAppClassPath((String) it.next());
                it.remove();
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (str.equals(mS(((cK968.K[7] ^ 553) + 602) ^ 249689062, ((cK968.K[15] ^ 799) + 720) ^ 503729904, ((cK968.K[10] ^ 391) + 502) ^ 221324059))) {
                lllIlIlllIIIllI.addAppClass((String) it.next());
                it.remove();
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (str.startsWith(mS(((cK968.K[5] ^ 574) + 734) ^ 1168748453, cK968.K[7] ^ 249687414, ((cK968.K[7] + 201) ^ 595) - 249621994))) {
                this.k = cK968.K[13] - 570463774;
                this.n = str.substring(((cK968.K[2] + 110) ^ 745) - 1318589300);
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (str.equals(mS(((cK968.K[7] ^ 748) + 697) ^ 249688087, cK968.K[3] ^ 954838603, ((cK968.K[2] + 230) ^ 977) - 1318527280))) {
                this.k = ((cK968.K[7] + 871) ^ 141) - 249688168;
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (str.equals(mS(((cK968.K[10] ^ 984) + 912) ^ 221372495, (-1168746776) + cK968.K[5], cK968.K[9] - 1518124611))) {
                File file = new File((String) it.next());
                it.remove();
                if (file.exists()) {
                    canonicalFileURL = IOUtils.getCanonicalFileURL(file);
                    int i8 = cK968.K[1];
                    if (((i8 * (i8 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    canonicalFileURL = str;
                }
                this.l = canonicalFileURL;
                int i9 = cK968.K[1];
                if (((i9 * (i9 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (str.equals(mS(((cK968.K[5] ^ 598) + 452) ^ 1168748355, cK968.K[12] ^ 1055413678, cK968.K[9] ^ 1518158973))) {
                lllIlIlllIIIllI.setDelegationType((String) it.next());
                it.remove();
                int i10 = cK968.K[1];
                if (((i10 * (i10 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (str.equals(mS(((cK968.K[5] ^ 247) + 229) ^ 1168746547, ((cK968.K[14] + 653) ^ 333) - 586649246, ((cK968.K[12] + 434) ^ 403) - 1055350627))) {
                this.j = cK968.K[7] - 249687420;
                lllIlIlllIIIllI.setDelegationType(mS(cK968.K[4] - 903687498, ((cK968.K[8] + 526) ^ 443) - 406611765, ((cK968.K[2] + 374) ^ 28) - 1318537732));
                int i11 = cK968.K[1];
                if (((i11 * (i11 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (str.equals(mS(((cK968.K[0] + 905) ^ 804) - 1240754661, ((cK968.K[7] + 448) ^ 742) - 249687513, cK968.K[6] ^ 368172740)) || str.equals(mS(cK968.K[15] ^ 503729553, ((cK968.K[6] ^ 601) + 152) ^ 368121389, (-1055361778) + cK968.K[12]))) {
                if (it.hasNext()) {
                    String str2 = (String) it.next();
                    it.remove();
                    if (!str2.toLowerCase().endsWith(mS((-1240754318) + cK968.K[0], cK968.K[9] - 1518186687, ((cK968.K[2] + 742) ^ 138) - 1318578556))) {
                        try {
                            cls = Class.forName(str2);
                            int i12 = cK968.K[1];
                            if (((i12 * (i12 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } catch (ClassNotFoundException e) {
                        }
                    }
                    if (cls == null) {
                        lllIlIlllIIIlII = str2;
                        int i13 = cK968.K[1];
                        if (((i13 * (i13 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
            } else if (str.equals(mS((-586648256) + cK968.K[14], cK968.K[9] ^ 1518186706, cK968.K[15] ^ 503743402))) {
                lllIlIlllIIIIll = Integer.parseInt((String) it.next());
                it.remove();
                lllIlIllIllIlIl = Integer.parseInt((String) it.next());
                it.remove();
                lllIlIlllIIIlII = mS(((cK968.K[1] ^ 30) + 292) ^ 740173508, ((cK968.K[4] ^ 742) + 309) ^ 903687709, (-1168697438) + cK968.K[5]);
                int i14 = cK968.K[1];
                if (((i14 * (i14 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (str.equals(mS((-368121071) + cK968.K[6], cK968.K[5] - 1168746786, ((cK968.K[5] ^ 211) + 1000) ^ 1168731684))) {
                if (it.hasNext()) {
                    String str3 = (String) it.next();
                    it.remove();
                    if (str3.equals(mS(cK968.K[1] ^ 740172193, cK968.K[11] ^ 790946941, (-1318538378) + cK968.K[2]))) {
                        lllIlIlllIIIIIl = new FileRecordStoreManager();
                        int i15 = cK968.K[1];
                        if (((i15 * (i15 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (str3.equals(mS(((cK968.K[12] + 867) ^ 979) - 1055414276, ((cK968.K[1] ^ 190) + 944) ^ 740173731, ((cK968.K[8] ^ 210) + 669) ^ 406627173))) {
                        lllIlIlllIIIIIl = new MemoryRecordStoreManager();
                        int i16 = cK968.K[1];
                        if (((i16 * (i16 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
            } else if (str.equals(mS(((cK968.K[15] + 270) ^ 378) - 503729733, (-1168746780) + cK968.K[5], cK968.K[0] ^ 1240771215)) || str.equals(mS(((cK968.K[12] + 489) ^ 949) - 1055412499, cK968.K[13] ^ 570463765, (-1518135722) + cK968.K[9])) || str.equals(mS(((cK968.K[11] + 676) ^ 182) - 790946978, ((cK968.K[1] + 674) ^ 554) - 740173764, ((cK968.K[14] + 175) ^ 988) - 586593729))) {
                a().addClasspath((String) it.next());
                it.remove();
                int i17 = cK968.K[1];
                if (((i17 * (i17 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (str.equals(mS(cK968.K[6] - 368121032, cK968.K[14] - 586648934, ((cK968.K[13] ^ 588) + 511) ^ 570445820))) {
                registerImplementation((String) it.next(), (Map) null, cK968.K[15] ^ 503729972);
                it.remove();
                int i18 = cK968.K[1];
                if (((i18 * (i18 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (str.equals(mS((-368121026) + cK968.K[6], cK968.K[9] ^ 1518186693, (-903632218) + cK968.K[4]))) {
                this.p = (-570463774) + cK968.K[13];
                int i19 = cK968.K[1];
                if (((i19 * (i19 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (str.equals(mS(cK968.K[10] ^ 221371992, cK968.K[9] ^ 1518186706, cK968.K[7] ^ 249640518))) {
                Logger.setLocationEnabled(Boolean.valueOf((String) it.next()).booleanValue());
                int i20 = cK968.K[1];
                if (((i20 * (i20 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (str.equals(mS(cK968.K[5] ^ 1168747022, ((cK968.K[11] ^ 816) + 132) ^ 790947806, ((cK968.K[5] ^ 761) + 817) ^ 1168732633))) {
                MIDletClassLoader.traceClassLoading = cK968.K[11] - 790946936;
                int i21 = cK968.K[1];
                if (((i21 * (i21 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (str.equals(mS(cK968.K[8] - 406610230, (-1055413669) + cK968.K[12], cK968.K[6] ^ 368166611))) {
                MIDletClassLoader.traceSystemClassLoading = (-570463774) + cK968.K[13];
                int i22 = cK968.K[1];
                if (((i22 * (i22 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (str.equals(mS(((cK968.K[11] ^ 187) + 807) ^ 790947004, cK968.K[12] - 1055413675, ((cK968.K[11] ^ 453) + 138) ^ 790901364))) {
                MIDletClassLoader.enhanceCatchBlock = (-570463774) + cK968.K[13];
                int i23 = cK968.K[1];
                if (((i23 * (i23 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (str.equals(mS(((cK968.K[13] + 726) ^ 591) - 570464082, ((cK968.K[2] + 620) ^ 883) - 1318588640, cK968.K[8] - 406556261))) {
                StdOutAppender.enabled = cK968.K[2] ^ 1318588712;
                int i24 = cK968.K[1];
                if (((i24 * (i24 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (!str.equals(mS(((cK968.K[8] + 48) ^ 190) - 406610093, (-1168746781) + cK968.K[5], ((cK968.K[11] ^ 914) + 634) ^ 790904108))) {
                if (str.startsWith(mS(cK968.K[0] - 1240754337, ((cK968.K[1] + 985) ^ 675) - 740173189, ((cK968.K[2] ^ 956) + 614) ^ 1318599897))) {
                    Logger.warn(mS(cK968.K[6] ^ 368121007, cK968.K[13] ^ 570463758, ((cK968.K[5] ^ 689) + 519) ^ 1168738071) + str);
                    int i25 = cK968.K[1];
                    if (((i25 * (i25 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    this.m = str;
                    int i26 = cK968.K[1];
                    if (((i26 * (i26 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
            int i27 = cK968.K[1];
            if (((i27 * (i27 + 1)) & 1) != 0) {
                throw null;
            }
        }
        this.i = lllIlIlllIIIllI;
        Object lllIlIllIllllll = a();
        if (lllIlIlllIIIlII != null) {
            try {
                setDevice(DeviceImpl.create(this.emulatorContext, (ClassLoader) lllIlIllIllllll, lllIlIlllIIIlII, lllIlIlllIIlIII));
                DeviceDisplayImpl deviceDisplayImpl = (DeviceDisplayImpl) DeviceFactory.getDevice().getDeviceDisplay();
                if (lllIlIlllIIIIll != ((cK968.K[8] + 772) ^ 387) - 406611702 && lllIlIllIllIlIl != (((cK968.K[10] ^ 8) + 57) ^ (-221371778))) {
                    deviceDisplayImpl.setDisplayRectangle(new Rectangle(((cK968.K[12] + 843) ^ 814) - 1055414823, ((cK968.K[5] + 225) ^ 558) - 1168746534, lllIlIlllIIIIll, lllIlIllIllIlIl));
                }
                int i28 = cK968.K[1];
                if (((i28 * (i28 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (IOException lllIlIlllIlIllI) {
                Logger.error((Throwable) lllIlIlllIlIllI);
            }
        }
        if (DeviceFactory.getDevice() == null) {
            try {
                if (cls == null) {
                    if (lllIlIlllIIlIIl.getFileName() != null) {
                        URL[] urlArr = new URL[(-903688165) + cK968.K[4]];
                        urlArr[((cK968.K[15] ^ 707) + 213) ^ 503729867] = new File(Config.getConfigPath(), lllIlIlllIIlIIl.getFileName()).toURI().toURL();
                        lllIlIllIllllll = createExtensionsClassLoader(urlArr);
                    }
                    setDevice(DeviceImpl.create(this.emulatorContext, (ClassLoader) lllIlIllIllllll, lllIlIlllIIlIIl.getDescriptorLocation(), lllIlIlllIIlIII));
                    i2 = cK968.K[1] - 740172618;
                    int i29 = cK968.K[1];
                    if (((i29 * (i29 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    DeviceImpl deviceImpl = (DeviceImpl) cls.newInstance();
                    deviceImpl.init(this.emulatorContext);
                    setDevice(deviceImpl);
                }
                int i30 = cK968.K[1];
                if (((i30 * (i30 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (IOException lllIlIlllIlIIIl) {
                Logger.error((Throwable) lllIlIlllIlIIIl);
            } catch (IllegalAccessException lllIlIlllIlIIlI) {
                Logger.error((Throwable) lllIlIlllIlIIlI);
                int i31 = cK968.K[1];
                if (((i31 * (i31 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (InstantiationException lllIlIlllIlIIll) {
                Logger.error((Throwable) lllIlIlllIlIIll);
                int i32 = cK968.K[1];
                if (((i32 * (i32 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        try {
            Launcher launcher = new Launcher(this);
            b = launcher;
            launcher.setCurrentMIDlet(b);
            MIDletBridge.setThreadMIDletContext((MIDletContext) null);
            int i33 = cK968.K[1];
            if (((i33 * (i33 + 1)) & 1) != 0) {
                throw null;
            }
            if (getRecordStoreManager() == null) {
                if (lllIlIlllIIIIIl == null) {
                    String recordStoreManagerClassName = Config.getRecordStoreManagerClassName();
                    if (recordStoreManagerClassName != null) {
                        try {
                            setRecordStoreManager((RecordStoreManager) Class.forName(recordStoreManagerClassName).newInstance());
                            int i34 = cK968.K[1];
                            if (((i34 * (i34 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } catch (ClassNotFoundException lllIlIlllIIllll) {
                            Logger.error((Throwable) lllIlIlllIIllll);
                            int i35 = cK968.K[1];
                            if (((i35 * (i35 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } catch (IllegalAccessException lllIlIlllIIllIl) {
                            Logger.error((Throwable) lllIlIlllIIllIl);
                        } catch (InstantiationException lllIlIlllIIlllI) {
                            Logger.error((Throwable) lllIlIlllIIlllI);
                            int i36 = cK968.K[1];
                            if (((i36 * (i36 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                    if (getRecordStoreManager() == null) {
                        setRecordStoreManager(new FileRecordStoreManager());
                        int i37 = cK968.K[1];
                        if (((i37 * (i37 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                } else {
                    setRecordStoreManager(lllIlIlllIIIIIl);
                }
            }
            return i2;
        } catch (Throwable th) {
            MIDletBridge.setThreadMIDletContext((MIDletContext) null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    public void openMIDletUrl(String lllIllIlllIllIl) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.m = lllIllIlllIllIl;
        if (this.k) {
            a(lllIllIlllIllIl, cK968.K[6] ^ 368121812);
            return;
        }
        MIDletClassLoader lllIllIllllIIIl = b((boolean) (((cK968.K[11] + 249) ^ 885) - 790947334));
        try {
            setStatusBar(mS(cK968.K[4] ^ 903687286, ((cK968.K[4] + 520) ^ 94) - 903688614, cK968.K[14] - 586637662));
            this.jad.clear();
            if (lllIllIlllIllIl.toLowerCase().endsWith(mS(cK968.K[5] - 1168745869, cK968.K[4] - 903688162, cK968.K[7] ^ 249675891))) {
                Logger.debug(mS(((cK968.K[12] ^ 401) + 864) ^ 1055413265, ((cK968.K[6] + 244) ^ 242) - 368121907, ((cK968.K[6] + 388) ^ 247) - 368110292), lllIllIlllIllIl);
                this.jad = b(lllIllIlllIllIl);
                loadJar(lllIllIlllIllIl, this.jad.getJarURL(), lllIllIllllIIIl);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                this.jad.setCorrectedJarURL(lllIllIlllIllIl);
                loadJar((String) null, lllIllIlllIllIl, lllIllIllllIIIl);
            }
            Config.getUrlsMRU().push(new MidletURLReference(this.jad.getSuiteName(), lllIllIlllIllIl));
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (FileNotFoundException lllIllIllllIlII) {
            Message.error(mS((-1518185758) + cK968.K[9], cK968.K[3] ^ 954838607, cK968.K[13] - 570451644), lllIllIlllIllIl, lllIllIllllIlII);
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (ClassNotFoundException lllIllIllllIlIl) {
            Logger.error((Throwable) lllIllIllllIlIl);
            throw new IOException(lllIllIllllIlIl.getMessage());
        } catch (IllegalArgumentException lllIllIllllIIlI) {
            Logger.error(mS(((cK968.K[9] ^ 808) + 936) ^ 1518187552, ((cK968.K[0] + 194) ^ 441) - 1240755542, (-570455203) + cK968.K[13]), lllIllIlllIllIl, lllIllIllllIIlI);
            return;
        } catch (NullPointerException lllIllIllllIIll) {
            Logger.error(mS(((cK968.K[2] + 714) ^ 165) - 1318588324, cK968.K[12] ^ 1055413681, cK968.K[9] - 1518178119), lllIllIlllIllIl, lllIllIllllIIll);
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (MalformedURLException lllIllIllllIllI) {
            throw lllIllIllllIllI;
        }
        int i6 = cK968.K[1];
        if (((i6 * (i6 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public String saveJar2TmpFile(String lllIllIllIIIlll, boolean lllIllIllIIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        InputStream lllIllIllIIIlIl = null;
        try {
            try {
                URL url = new URL(this.jad.getJarURL());
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                if (url.getUserInfo() != null) {
                    uRLConnectionOpenConnection.setRequestProperty(mS(cK968.K[14] - 586647973, cK968.K[5] - 1168746778, cK968.K[4] - 903678892), mS(cK968.K[7] ^ 249687721, ((cK968.K[12] ^ 401) + 864) ^ 1055414153, ((cK968.K[6] + 244) ^ 242) - 368112036) + new String(Base64Coder.encode(url.getUserInfo().getBytes(mS(((cK968.K[11] + 249) ^ 885) - 790946373, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903679431)))));
                }
                lllIllIllIIIlIl = uRLConnectionOpenConnection.getInputStream();
                File lllIllIllIIlIll = null;
                String lllIllIllIIlIlI = MIDletSystemProperties.getSystemProperty(mS(((cK968.K[6] + 388) ^ 247) - 368121301, (-1518186677) + cK968.K[9], cK968.K[3] ^ 954829133));
                if (lllIllIllIIlIlI != null) {
                    File file = new File(lllIllIllIIlIlI, mS(cK968.K[13] - 570462775, ((cK968.K[2] + 714) ^ 165) - 1318589252, cK968.K[12] ^ 1055419599) + MIDletSystemProperties.getSystemProperty(mS(cK968.K[9] - 1518185672, ((cK968.K[9] ^ 808) + 936) ^ 1518188442, ((cK968.K[0] + 194) ^ 441) - 1240740339)));
                    lllIllIllIIlIll = file;
                    if (!file.exists() && !lllIllIllIIlIll.mkdirs()) {
                        lllIllIllIIlIll = null;
                    }
                }
                File lllIllIllIIlIll2 = File.createTempFile(mS((-570462747) + cK968.K[13], cK968.K[6] ^ 368121820, ((cK968.K[15] ^ 262) + 4) ^ 503739291), mS(((cK968.K[7] ^ 553) + 602) ^ 249689506, ((cK968.K[15] ^ 799) + 720) ^ 503729918, ((cK968.K[10] ^ 391) + 502) ^ 221372469), lllIllIllIIlIll);
                lllIllIllIIlIll2.deleteOnExit();
                IOUtils.copyToFile(lllIllIllIIIlIl, lllIllIllIIlIll2);
                String lllIllIllIIllII = IOUtils.getCanonicalFileClassLoaderURL(lllIllIllIIlIll2);
                IOUtils.closeQuietly(lllIllIllIIIlIl);
                return lllIllIllIIllII;
            } catch (Throwable th) {
                IOUtils.closeQuietly(lllIllIllIIIlIl);
                throw th;
            }
        } catch (IOException lllIllIllIIlIIl) {
            if (lllIllIllIIIllI) {
                Message.error(mS(((cK968.K[5] ^ 574) + 734) ^ 1168746983, cK968.K[7] ^ 249687406, ((cK968.K[7] + 201) ^ 595) - 249670876) + lllIllIllIIIlll, lllIllIllIIlIIl);
            }
            IOUtils.closeQuietly(lllIllIllIIIlIl);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return null;
        }
    }

    public static Object a(Common lllIlIlIllIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIlIlIllIlIll.o;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    public static void dispose() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        MIDletAccess mIDletAccess = MIDletBridge.getMIDletAccess();
        if (mIDletAccess != 0) {
            mIDletAccess.destroyApp(((cK968.K[11] + 249) ^ 885) - 790947334);
        }
        DeviceFactory.getDevice().getInputMethod().dispose();
    }

    public void a(boolean lllIllIIIlIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.f != null) {
            this.f.stateChanged(lllIllIIIlIIIII);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    public void loadImplementationsFromConfig() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        for (Map.Entry entry : Config.a().entrySet()) {
            registerImplementation((String) entry.getKey(), (Map) entry.getValue(), ((cK968.K[11] + 249) ^ 885) - 790947335);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public Device getDevice() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static ExtensionsClassLoader a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (a.g == null) {
            a.g = new ExtensionsClassLoader(new URL[((cK968.K[11] + 249) ^ 885) - 790947335], a.getClass().getClassLoader());
        }
        return a.g;
    }

    public void setDevice(Device lllIllIIIlIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            MIDletSystemProperties.setDevice(lllIllIIIlIlIII);
            DeviceFactory.setDevice(lllIllIIIlIlIII);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v28, types: [boolean, int] */
    @Override // org.microemu.app.CommonInterface
    public void initMIDlet(boolean lllIlIllIIIIIll) throws Throwable {
        int i;
        int i2;
        String canonicalFileURL;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Class clsLoadClass = null;
        if (this.m != null && isMIDletUrlExtension(this.m)) {
            File lllIlIllIIIlllI = new File(this.m);
            if (lllIlIllIIIlllI.exists()) {
                canonicalFileURL = IOUtils.getCanonicalFileURL(lllIlIllIIIlllI);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                canonicalFileURL = this.m;
            }
            String lllIlIllIIIllIl = canonicalFileURL;
            openMIDletUrl(lllIlIllIIIllIl);
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (this.m != null) {
            this.j = this.i.isClassLoaderDisabled();
            if (this.j) {
                try {
                    clsLoadClass = a.getClass().getClassLoader().loadClass(this.m);
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (ClassNotFoundException lllIlIllIIIlIII) {
                    Message.error(mS(cK968.K[6] ^ 368120823, ((cK968.K[15] ^ 262) + 4) ^ 503729714, ((cK968.K[7] ^ 553) + 602) ^ 249675840), mS(((cK968.K[15] ^ 799) + 720) ^ 503728850, ((cK968.K[10] ^ 391) + 502) ^ 221372064, ((cK968.K[5] ^ 574) + 734) ^ 1168744088) + Message.getCauseMessage(lllIlIllIIIlIII), lllIlIllIIIlIII);
                    return;
                }
            } else {
                MIDletClassLoader mIDletClassLoaderB = b((boolean) (((cK968.K[11] + 249) ^ 885) - 790947335));
                try {
                    mIDletClassLoaderB.addClassURL(this.m);
                    clsLoadClass = mIDletClassLoaderB.loadClass(this.m);
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                    int i8 = cK968.K[1];
                    if (((i8 * (i8 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (ClassNotFoundException lllIlIllIIIlIlI) {
                    Message.error(mS(((cK968.K[2] + 714) ^ 165) - 1318588212, cK968.K[12] ^ 1055413691, cK968.K[9] - 1518173909), mS(((cK968.K[9] ^ 808) + 936) ^ 1518187451, ((cK968.K[0] + 194) ^ 441) - 1240755528, (-570450608) + cK968.K[13]) + Message.getCauseMessage(lllIlIllIIIlIlI), lllIlIllIIIlIlI);
                    return;
                } catch (NoClassDefFoundError lllIlIllIIIlIll) {
                    Message.error(mS(((cK968.K[12] ^ 401) + 864) ^ 1055413164, ((cK968.K[6] + 244) ^ 242) - 368121909, ((cK968.K[6] + 388) ^ 247) - 368109505), mS((-1518185627) + cK968.K[9], cK968.K[3] ^ 954838620, cK968.K[13] - 570450608) + Message.getCauseMessage(lllIlIllIIIlIll), lllIlIllIIIlIll);
                    return;
                } catch (MalformedURLException lllIlIllIIIllII) {
                    Message.error(mS(cK968.K[4] ^ 903687109, ((cK968.K[4] + 520) ^ 94) - 903688619, cK968.K[14] - 586636158), mS(cK968.K[5] - 1168745727, cK968.K[4] - 903688137, cK968.K[7] ^ 249683474) + Message.getCauseMessage(lllIlIllIIIllII), lllIlIllIIIllII);
                    return;
                }
            }
        }
        if (this.k) {
            if (this.n != null) {
                a(this.n, cK968.K[7] ^ 249687420);
                return;
            }
            return;
        }
        if (clsLoadClass != null && this.l != null) {
            try {
                this.jad = b(this.l);
                int i9 = cK968.K[1];
                if (((i9 * (i9 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (IOException lllIlIllIIIIlll) {
                Logger.error(mS(((cK968.K[7] + 201) ^ 595) - 249685968, cK968.K[13] - 570463763, ((cK968.K[2] + 110) ^ 745) - 1318575394) + this.l + mS(((cK968.K[7] ^ 748) + 697) ^ 249689627, cK968.K[3] ^ 954838597, ((cK968.K[2] + 230) ^ 977) - 1318586718), lllIlIllIIIIlll);
            }
        }
        int i10 = ((cK968.K[7] + 871) ^ 141) - 249688169;
        if (clsLoadClass == null) {
            MIDletEntry selectedMidletEntry = b.getSelectedMidletEntry();
            if (lllIlIllIIIIIll && selectedMidletEntry != null) {
                if (null != a(selectedMidletEntry.getMIDletClass(), MIDletBridge.getMIDletAccess())) {
                    i2 = ((cK968.K[10] ^ 984) + 912) ^ 221372969;
                    int i11 = cK968.K[1];
                    if (((i11 * (i11 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    i2 = (-1168746791) + cK968.K[5];
                }
                i10 = i2;
            }
            int i12 = cK968.K[1];
            if (((i12 * (i12 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            if (null != a(clsLoadClass, MIDletBridge.getMIDletAccess())) {
                i = cK968.K[9] - 1518186690;
                int i13 = cK968.K[1];
                if (((i13 * (i13 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i = ((cK968.K[5] ^ 598) + 452) ^ 1168747829;
            }
            i10 = i;
        }
        if (i10 == 0) {
            startLauncher(MIDletBridge.getMIDletContext());
        }
    }

    public static void openMIDletUrlSafe(String lllIlllIIIIIlII) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            a.openMIDletUrl(lllIlllIIIIIlII);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v140, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v162, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v216, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v67, types: [boolean, int] */
    public boolean describeJarProblem(URL lllIllIIllIIlII, MIDletClassLoader mIDletClassLoader) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        InputStream lllIllIIllIIIlI = null;
        JarInputStream lllIllIIllIIIIl = null;
        int i2 = ((cK968.K[11] + 249) ^ 885) - 790947335;
        try {
            i2 = cK968.K[4] ^ 903688167;
            String str = mS(((cK968.K[4] + 520) ^ 94) - 903687584, cK968.K[14] - 586648921, cK968.K[5] - 1168730606) + lllIllIIllIIlII;
            try {
                URLConnection lllIllIIllIIllI = lllIllIIllIIlII.openConnection();
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                try {
                    try {
                        lllIllIIllIIIlI = lllIllIIllIIllI.getInputStream();
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                        try {
                            lllIllIIllIIIIl = new JarInputStream(lllIllIIllIIIlI);
                            int i5 = cK968.K[1];
                            if (((i5 * (i5 + 1)) & 1) != 0) {
                                throw null;
                            }
                            try {
                                try {
                                    if (lllIllIIllIIIIl.getNextJarEntry() == null) {
                                        Message.error(mS(cK968.K[13] - 570462630, ((cK968.K[2] + 714) ^ 165) - 1318589261, cK968.K[12] ^ 1055415045) + lllIllIIllIIlII);
                                        if (cK968.K[9] - 1518186691 != 0) {
                                            IOUtils.closeQuietly(lllIllIIllIIIIl);
                                            IOUtils.closeQuietly(lllIllIIllIIIlI);
                                            int i6 = cK968.K[1];
                                            if (((i6 * (i6 + 1)) & 1) != 0) {
                                                throw null;
                                            }
                                        }
                                        IOUtils.closeQuietly(lllIllIIllIIIIl);
                                        IOUtils.closeQuietly(lllIllIIllIIIlI);
                                        return ((cK968.K[2] + 110) ^ 745) - 1318589310;
                                    }
                                    while (lllIllIIllIIIIl.getNextJarEntry() != null) {
                                    }
                                    int i7 = ((cK968.K[9] ^ 808) + 936) ^ 1518188435;
                                    int i8 = cK968.K[1];
                                    if (((i8 * (i8 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    int i9 = cK968.K[1];
                                    if (((i9 * (i9 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    if (i7 != 0) {
                                        IOUtils.closeQuietly(lllIllIIllIIIIl);
                                        IOUtils.closeQuietly(lllIllIIllIIIlI);
                                        int i10 = cK968.K[1];
                                        if (((i10 * (i10 + 1)) & 1) != 0) {
                                            throw null;
                                        }
                                    }
                                    IOUtils.closeQuietly(lllIllIIllIIIIl);
                                    IOUtils.closeQuietly(lllIllIIllIIIlI);
                                    return cK968.K[7] ^ 249687421;
                                } catch (ZipException lllIllIIllIlIIl) {
                                    Message.error(mS(((cK968.K[0] + 194) ^ 441) - 1240754402, (-570463755) + cK968.K[13], cK968.K[6] ^ 368121663) + lllIllIIllIIlII, lllIllIIllIlIIl);
                                    if ((((cK968.K[15] ^ 262) + 4) ^ 503729719) != 0) {
                                        IOUtils.closeQuietly(lllIllIIllIIIIl);
                                        IOUtils.closeQuietly(lllIllIIllIIIlI);
                                        int i11 = cK968.K[1];
                                        if (((i11 * (i11 + 1)) & 1) != 0) {
                                            throw null;
                                        }
                                    }
                                    IOUtils.closeQuietly(lllIllIIllIIIIl);
                                    IOUtils.closeQuietly(lllIllIIllIIIlI);
                                    return cK968.K[13] - 570463774;
                                }
                            } catch (IOException lllIllIIllIlIII) {
                                Message.error(mS(((cK968.K[7] ^ 553) + 602) ^ 249689389, ((cK968.K[15] ^ 799) + 720) ^ 503729902, ((cK968.K[10] ^ 391) + 502) ^ 221371990) + lllIllIIllIIlII, lllIllIIllIlIII);
                                if ((((cK968.K[5] ^ 574) + 734) ^ 1168748023) != 0) {
                                    IOUtils.closeQuietly(lllIllIIllIIIIl);
                                    IOUtils.closeQuietly(lllIllIIllIIIlI);
                                    int i12 = cK968.K[1];
                                    if (((i12 * (i12 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                }
                                IOUtils.closeQuietly(lllIllIIllIIIIl);
                                IOUtils.closeQuietly(lllIllIIllIIIlI);
                                return ((cK968.K[7] + 201) ^ 595) - 249687060;
                            }
                        } catch (IOException lllIllIIllIlIlI) {
                            Message.error(str, lllIllIIllIlIlI);
                            if ((cK968.K[3] ^ 954838593) != 0) {
                                IOUtils.closeQuietly(lllIllIIllIIIIl);
                                IOUtils.closeQuietly(lllIllIIllIIIlI);
                                int i13 = cK968.K[1];
                                if (((i13 * (i13 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                            IOUtils.closeQuietly((InputStream) null);
                            IOUtils.closeQuietly(lllIllIIllIIIlI);
                            return ((cK968.K[7] ^ 748) + 697) ^ 249688651;
                        }
                    } catch (IOException lllIllIIllIlIll) {
                        Message.error(str, lllIllIIllIlIll);
                        if ((-1518186691) + cK968.K[9] != 0) {
                            IOUtils.closeQuietly((InputStream) null);
                            IOUtils.closeQuietly(lllIllIIllIIIlI);
                            int i14 = cK968.K[1];
                            if (((i14 * (i14 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        IOUtils.closeQuietly((InputStream) null);
                        IOUtils.closeQuietly((InputStream) null);
                        return cK968.K[3] ^ 954838592;
                    }
                } catch (FileNotFoundException lllIllIIllIllII) {
                    Message.error(mS(cK968.K[7] ^ 249686312, ((cK968.K[12] ^ 401) + 864) ^ 1055414187, ((cK968.K[6] + 244) ^ 242) - 368119237) + lllIllIIllIIlII, lllIllIIllIllII);
                    if (((cK968.K[6] + 388) ^ 247) - 368122287 != 0) {
                        IOUtils.closeQuietly((InputStream) null);
                        IOUtils.closeQuietly(lllIllIIllIIIlI);
                        int i15 = cK968.K[1];
                        if (((i15 * (i15 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    IOUtils.closeQuietly((InputStream) null);
                    IOUtils.closeQuietly((InputStream) null);
                    return ((cK968.K[2] + 230) ^ 977) - 1318588894;
                }
            } catch (IOException lllIllIIllIllIl) {
                Message.error(str, lllIllIIllIllIl);
                if (cK968.K[4] - 903688166 != 0) {
                    IOUtils.closeQuietly((InputStream) null);
                    IOUtils.closeQuietly((InputStream) null);
                    int i16 = cK968.K[1];
                    if (((i16 * (i16 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                IOUtils.closeQuietly((InputStream) null);
                IOUtils.closeQuietly((InputStream) null);
                return ((cK968.K[7] + 871) ^ 141) - 249688168;
            }
        } catch (Throwable th) {
            if (i2 != 0) {
                IOUtils.closeQuietly(lllIllIIllIIIIl);
                IOUtils.closeQuietly(lllIllIIllIIIlI);
            }
            throw th;
        }
    }

    public void setStatusBarListener(StatusBarListener lllIllIlIIIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            c = lllIllIlIIIlIlI;
        }
    }

    public static String usage() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return mS(((cK968.K[11] + 249) ^ 885) - 790946160, cK968.K[4] ^ 903687614, ((cK968.K[4] + 520) ^ 94) - 903656149);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.MicroEmulator
    public void destroyMIDletContext(MIDletContext lllIlllIIIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lllIlllIIIlIlIl != null && MIDletBridge.getMIDletContext() == lllIlllIIIlIlIl && !lllIlllIIIlIlIl.isLauncher()) {
            Logger.debug(mS(((cK968.K[11] + 249) ^ 885) - 790945560, cK968.K[4] ^ 903688178, ((cK968.K[4] + 520) ^ 94) - 903644969));
        }
        MIDletThread.contextDestroyed(lllIlllIIIlIlIl);
        synchronized (this.o) {
            this.o.notifyAll();
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public static JadProperties b(String lllIlIllIIllIlI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        JadProperties lllIlIllIIllIIl = new JadProperties();
        URL url = new URL(lllIlIllIIllIlI);
        if (url.getUserInfo() == null) {
            lllIlIllIIllIIl.read(url.openStream());
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            URLConnection lllIlIllIIllIll = url.openConnection();
            lllIlIllIIllIll.setRequestProperty(mS(cK968.K[14] - 586647973, cK968.K[5] - 1168746778, cK968.K[4] - 903678892), mS(cK968.K[7] ^ 249687721, ((cK968.K[12] ^ 401) + 864) ^ 1055414153, ((cK968.K[6] + 244) ^ 242) - 368112036) + new String(Base64Coder.encode(url.getUserInfo().getBytes(mS(((cK968.K[11] + 249) ^ 885) - 790946373, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903679431)))));
            lllIlIllIIllIIl.read(lllIlIllIIllIll.getInputStream());
        }
        return lllIlIllIIllIIl;
    }

    @Override // org.microemu.MicroEmulator
    public boolean platformRequest(String lllIllIlIIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.emulatorContext.platformRequest(lllIllIlIIIIIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void setStatusBar(String lllIllIIIlIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (c != null) {
            c.statusBarChanged(lllIllIIIlIIlIl);
        }
    }

    @Override // org.microemu.MicroEmulator
    public InputStream getResourceAsStream(String lllIlllIIlIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.emulatorContext.getResourceAsStream(lllIlllIIlIIIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.MicroEmulator
    public RecordStoreManager getRecordStoreManager() {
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

    public void setRecordStoreManager(RecordStoreManager lllIlllIIllIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.e = lllIlllIIllIIlI;
        }
    }

    public void setResponseInterfaceListener(ResponseInterfaceListener lllIllIIllllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.f = lllIllIIllllIll;
        }
    }

    public static ClassLoader createExtensionsClassLoader(URL[] lllIlIllIlIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new ExtensionsClassLoader(lllIlIllIlIIIIl, a());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public Common(EmulatorContext lllIlllIIlllIll) throws Throwable {
        a = this;
        this.emulatorContext = lllIlllIIlllIll;
        ImplFactory.instance();
        MIDletSystemProperties.initContext();
        ImplFactory.registerGCF(mS(cK968.K[14] - 586647145, cK968.K[5] - 1168746771, cK968.K[4] - 903644027), new ConnectorImpl());
        MIDletBridge.setMicroEmulator(this);
        Authenticator.setDefault(new Authenticator() { // from class: org.microemu.app.Common.1
            @Override // java.net.Authenticator
            public PasswordAuthentication getPasswordAuthentication() {
                int i = cK968.K[0];
                if (((i * (i + 1)) & 1) != 0) {
                    try {
                        throw null;
                    } catch (Throwable unused) {
                        throw null;
                    }
                }
                ProxyInfo proxyForCurrentThread = ProxyManager.getInstance().getProxyForCurrentThread();
                if (proxyForCurrentThread == null || proxyForCurrentThread.getUsername() == null || proxyForCurrentThread.getUsername().isEmpty()) {
                    return null;
                }
                return new PasswordAuthentication(proxyForCurrentThread.getUsername(), proxyForCurrentThread.getPassword().toCharArray());
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v40, types: [boolean, int] */
    public static boolean isMIDletUrlExtension(String lllIlllIIIIlIII) {
        int lllIlllIIIIlIlI;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lllIlllIIIIlIII == null) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        if ((lllIlllIIIIlIII.startsWith(mS(cK968.K[4] ^ 903686385, ((cK968.K[4] + 520) ^ 94) - 903688617, cK968.K[14] - 586604308)) || lllIlllIIIIlIII.startsWith(mS(cK968.K[5] - 1168744969, cK968.K[4] - 903688158, cK968.K[7] ^ 249643539))) && (lllIlllIIIIlIlI = lllIlllIIIIlIII.lastIndexOf(((cK968.K[12] ^ 401) + 864) ^ 1055414192)) != ((cK968.K[6] + 244) ^ 242) - 368121915) {
            lllIlllIIIIlIII = lllIlllIIIIlIII.substring(((cK968.K[6] + 388) ^ 247) - 368122287, lllIlllIIIIlIlI);
        }
        int lllIlllIIIIlIIl = lllIlllIIIIlIII.lastIndexOf((-1518186645) + cK968.K[9]);
        if (lllIlllIIIIlIIl == (cK968.K[3] ^ (-954838594))) {
            return cK968.K[13] - 570463775;
        }
        if (!lllIlllIIIIlIII.substring(lllIlllIIIIlIIl + (((cK968.K[2] + 714) ^ 165) - 1318589270), lllIlllIIIIlIII.length()).toLowerCase(Locale.ENGLISH).equals(mS(cK968.K[12] ^ 1055412888, cK968.K[9] - 1518186688, ((cK968.K[9] ^ 808) + 936) ^ 1518147492)) && !lllIlllIIIIlIII.substring(lllIlllIIIIlIIl + (((cK968.K[0] + 194) ^ 441) - 1240755556), lllIlllIIIIlIII.length()).toLowerCase(Locale.ENGLISH).equals(mS((-570461942) + cK968.K[13], cK968.K[6] ^ 368121815, ((cK968.K[15] ^ 262) + 4) ^ 503771025))) {
            return ((cK968.K[15] ^ 799) + 720) ^ 503729914;
        }
        boolean z = ((cK968.K[7] ^ 553) + 602) ^ 249688495;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v23, types: [boolean, int] */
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
    public void startLauncher(MIDletContext lllIllIlIIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lllIllIlIIlIIIl == null || !lllIllIlIIlIIIl.isLauncher()) {
            if (lllIllIlIIlIIIl != null) {
                try {
                    MIDletAccess mIDletAccess = lllIllIlIIlIIIl.getMIDletAccess();
                    if (mIDletAccess != 0) {
                        mIDletAccess.destroyApp(((cK968.K[11] + 249) ^ 885) - 790947334);
                    }
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Throwable lllIllIlIIlIlIl) {
                    Logger.error(mS(cK968.K[4] ^ 903686346, ((cK968.K[4] + 520) ^ 94) - 903688608, cK968.K[14] - 586607456), lllIllIlIIlIlIl);
                }
                if (this.p) {
                    System.exit(cK968.K[5] - 1168746791);
                }
            }
            try {
                try {
                    Launcher launcher = new Launcher(this);
                    b = launcher;
                    MIDletBridge.getMIDletAccess(launcher).startApp();
                    Launcher launcher2 = b;
                    launcher2.setCurrentMIDlet(launcher2);
                    MIDletBridge.setThreadMIDletContext((MIDletContext) null);
                } catch (Throwable lllIllIlIIlIIll) {
                    Message.error(mS(cK968.K[4] - 903686314, cK968.K[7] ^ 249687388, ((cK968.K[12] ^ 401) + 864) ^ 1055453456) + Message.getCauseMessage(lllIllIlIIlIIll), lllIllIlIIlIIll);
                    handleStartMidletException(lllIllIlIIlIIll);
                    MIDletBridge.setThreadMIDletContext((MIDletContext) null);
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            } catch (Throwable th) {
                MIDletBridge.setThreadMIDletContext((MIDletContext) null);
                throw th;
            }
        }
    }

    public void registerImplementation(String lllIllIIIIIlIlI, Map lllIllIIIIIlIIl, boolean lllIllIIIIIlIII) {
        Class clsC;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            Class<?> clsLoadClass = a().loadClass(lllIllIIIIIlIlI);
            if (q == null) {
                clsC = c(mS(((cK968.K[11] + 249) ^ 885) - 790945450, cK968.K[4] ^ 903688144, ((cK968.K[4] + 520) ^ 94) - 903640253));
                q = clsC;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                clsC = q;
            }
            if (clsC.isAssignableFrom(clsLoadClass)) {
                Object objNewInstance = clsLoadClass.newInstance();
                HashMap map = new HashMap();
                map.put(mS(cK968.K[14] - 586647001, cK968.K[5] - 1168746781, cK968.K[4] - 903642985), Config.getEmulatorID());
                if (lllIllIIIIIlIIl != null) {
                    map.putAll(lllIllIIIIIlIIl);
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    Map lllIllIIIIIlIIl2 = (Map) Config.a().get(lllIllIIIIIlIlI);
                    if (lllIllIIIIIlIIl2 != null) {
                        map.putAll(lllIllIIIIIlIIl2);
                    }
                }
                ((ImplementationInitialization) objNewInstance).registerImplementation(map);
                Logger.debug(mS(cK968.K[7] ^ 249686752, ((cK968.K[12] ^ 401) + 864) ^ 1055414166, ((cK968.K[6] + 244) ^ 242) - 368076078), lllIllIIIIIlIlI);
                this.h.add(objNewInstance);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
                return;
            }
            Logger.debug(mS(((cK968.K[6] + 388) ^ 247) - 368120313, (-1518186666) + cK968.K[9], cK968.K[3] ^ 954800616), lllIllIIIIIlIlI);
            int i6 = cK968.K[13] - 570463774;
            try {
                if (Modifier.isPublic(clsLoadClass.getConstructor((Class[]) null).getModifiers())) {
                    i6 = ((cK968.K[2] + 714) ^ 165) - 1318589271;
                    clsLoadClass.newInstance();
                }
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (NoSuchMethodException e) {
            }
            if (i6 != 0) {
                try {
                    Method lllIllIIIIlIlII = clsLoadClass.getMethod(mS(cK968.K[12] ^ 1055412849, cK968.K[9] - 1518186683, ((cK968.K[9] ^ 808) + 936) ^ 1518157456), (Class[]) null);
                    if (!Modifier.isStatic(lllIllIIIIlIlII.getModifiers())) {
                        Logger.debug(mS(((cK968.K[0] + 194) ^ 441) - 1240753550, (-570463728) + cK968.K[13], cK968.K[6] ^ 368155332));
                        return;
                    }
                    lllIllIIIIlIlII.invoke(clsLoadClass, (Object[]) null);
                    int i8 = cK968.K[1];
                    if (((i8 * (i8 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (NoSuchMethodException e2) {
                    Logger.debug(mS(((cK968.K[15] ^ 262) + 4) ^ 503728608, ((cK968.K[7] ^ 553) + 602) ^ 249688449, ((cK968.K[15] ^ 799) + 720) ^ 503759850));
                } catch (InvocationTargetException lllIllIIIIlIIlI) {
                    Logger.debug(mS(((cK968.K[10] ^ 391) + 502) ^ 221370043, ((cK968.K[5] ^ 574) + 734) ^ 1168747988, cK968.K[7] ^ 249654922), lllIllIIIIlIIlI.getCause());
                }
            }
        } catch (ClassNotFoundException lllIllIIIIIllll) {
            if (!lllIllIIIIIlIII) {
                Logger.warn(mS(((cK968.K[7] + 201) ^ 595) - 249684972, cK968.K[13] - 570463745, ((cK968.K[2] + 110) ^ 745) - 1318550232) + lllIllIIIIIllll);
                return;
            }
            Logger.error(mS(((cK968.K[7] ^ 748) + 697) ^ 249690637, cK968.K[3] ^ 954838620, ((cK968.K[2] + 230) ^ 977) - 1318548725), lllIllIIIIIllll);
            int i9 = cK968.K[1];
            if (((i9 * (i9 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (IllegalAccessException lllIllIIIIIllIl) {
            Logger.error(mS(cK968.K[9] - 1518184572, ((cK968.K[5] ^ 598) + 452) ^ 1168747816, cK968.K[12] ^ 1055443284), lllIllIIIIIllIl);
            int i10 = cK968.K[1];
            if (((i10 * (i10 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (InstantiationException lllIllIIIIIlllI) {
            Logger.error(mS(((cK968.K[7] + 871) ^ 141) - 249686050, ((cK968.K[10] ^ 984) + 912) ^ 221372981, (-1168706621) + cK968.K[5]), lllIllIIIIIlllI);
        } catch (Throwable lllIllIIIIIllII) {
            throw new RuntimeException(lllIllIIIIIllII);
        }
    }

    public MIDletClassLoader b(boolean lllIlIllIlIlIII) throws Throwable {
        Class clsC;
        Class<?> clsC2;
        Class clsC3;
        Class clsC4;
        Class clsC5;
        Class clsC6;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        MIDletClassLoader mIDletClassLoader = new MIDletClassLoader(a());
        if (s == null) {
            clsC = c(mS(((cK968.K[11] + 249) ^ 885) - 790945187, cK968.K[4] ^ 903688178, ((cK968.K[4] + 520) ^ 94) - 903647808));
            s = clsC;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsC = s;
        }
        if (r == null) {
            clsC2 = c(mS(cK968.K[14] - 586646772, cK968.K[5] - 1168746770, cK968.K[4] - 903650687));
            r = clsC2;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsC2 = r;
        }
        if (!clsC.isAssignableFrom(clsC2)) {
            Logger.error(mS(cK968.K[7] ^ 249685488, ((cK968.K[12] ^ 401) + 864) ^ 1055414026, ((cK968.K[6] + 244) ^ 242) - 368060794));
        }
        if (this.i != null) {
            try {
                mIDletClassLoader.configure(this.i, lllIlIllIlIlIII);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (MalformedURLException lllIlIllIlIlIlI) {
                Message.error(mS(((cK968.K[6] + 388) ^ 247) - 368121228, (-1518186686) + cK968.K[9], cK968.K[3] ^ 954834863), mS(cK968.K[13] - 570461453, ((cK968.K[2] + 714) ^ 165) - 1318589240, cK968.K[12] ^ 1055435993) + Message.getCauseMessage(lllIlIllIlIlIlI), lllIlIllIlIlIlI);
            }
        }
        if (r == null) {
            clsC3 = c(mS(cK968.K[9] - 1518184523, ((cK968.K[9] ^ 808) + 936) ^ 1518188422, ((cK968.K[0] + 194) ^ 441) - 1240718078));
            r = clsC3;
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsC3 = r;
        }
        mIDletClassLoader.disableClassPreporcessing(clsC3);
        if (t == null) {
            clsC4 = c(mS((-570461422) + cK968.K[13], cK968.K[6] ^ 368121846, ((cK968.K[15] ^ 262) + 4) ^ 503754796));
            t = clsC4;
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsC4 = t;
        }
        mIDletClassLoader.disableClassPreporcessing(clsC4);
        if (u == null) {
            clsC5 = c(mS(((cK968.K[7] ^ 553) + 602) ^ 249690365, ((cK968.K[15] ^ 799) + 720) ^ 503729883, ((cK968.K[10] ^ 391) + 502) ^ 221326671));
            u = clsC5;
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsC5 = u;
        }
        mIDletClassLoader.disableClassPreporcessing(clsC5);
        if (v == null) {
            clsC6 = c(mS(((cK968.K[5] ^ 574) + 734) ^ 1168745603, cK968.K[7] ^ 249687384, ((cK968.K[7] + 201) ^ 595) - 249635858));
            v = clsC6;
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsC6 = v;
        }
        mIDletClassLoader.disableClassPreporcessing(clsC6);
        MIDletResourceLoader.classLoader = mIDletClassLoader;
        return mIDletClassLoader;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 13870;
        sArr[1] = 5217;
        sArr[2] = 15838;
        sArr[3] = -24475;
        sArr[4] = 23649;
        sArr[5] = -12196;
        sArr[6] = -31171;
        sArr[7] = -1386;
        sArr[8] = -22924;
        sArr[9] = 6366;
        sArr[10] = -9255;
        sArr[11] = -13666;
        sArr[12] = 22570;
        sArr[13] = 29227;
        sArr[14] = 14720;
        sArr[15] = 3877;
        sArr[16] = -31159;
        sArr[17] = -17261;
        sArr[18] = -2542;
        sArr[19] = -10170;
        sArr[20] = -13217;
        sArr[21] = -20355;
        sArr[22] = 26163;
        sArr[23] = 23054;
        sArr[24] = -22956;
        sArr[25] = 12550;
        sArr[26] = -15449;
        sArr[27] = 8830;
        sArr[28] = -20474;
        sArr[29] = -26067;
        sArr[30] = 8544;
        sArr[31] = -26866;
        sArr[32] = -10717;
        sArr[33] = 1161;
        sArr[34] = -4572;
        sArr[35] = 16445;
        sArr[36] = 13382;
        sArr[37] = 14462;
        sArr[38] = -2527;
        sArr[39] = 23060;
        sArr[40] = -10646;
        sArr[41] = 24853;
        sArr[42] = -29762;
        sArr[43] = 19089;
        sArr[44] = -24721;
        sArr[45] = 31104;
        sArr[46] = -19899;
        sArr[47] = -8199;
        sArr[48] = 12020;
        sArr[49] = -6986;
        sArr[50] = 27955;
        sArr[51] = -11990;
        sArr[52] = -31622;
        sArr[53] = -24497;
        sArr[54] = 30158;
        sArr[55] = -17783;
        sArr[56] = 22111;
        sArr[57] = -32567;
        sArr[58] = -15310;
        sArr[59] = -15735;
        sArr[60] = 4001;
        sArr[61] = 25008;
        sArr[62] = 18835;
        sArr[63] = 22415;
        sArr[64] = 16036;
        sArr[65] = -27638;
        sArr[66] = -27221;
        sArr[67] = -32642;
        sArr[68] = 11409;
        sArr[69] = -16239;
        sArr[70] = -2586;
        sArr[71] = -17729;
        sArr[72] = -18795;
        sArr[73] = -10082;
        sArr[74] = 5122;
        sArr[75] = -7593;
        sArr[76] = -12329;
        sArr[77] = -13854;
        sArr[78] = -9847;
        sArr[79] = 4009;
        sArr[80] = -31076;
        sArr[81] = 19514;
        sArr[82] = 5563;
        sArr[83] = 30830;
        sArr[84] = 5249;
        sArr[85] = -24415;
        sArr[86] = -624;
        sArr[87] = -30127;
        sArr[88] = -27095;
        sArr[89] = -32558;
        sArr[90] = 31759;
        sArr[91] = 21076;
        sArr[92] = -30740;
        sArr[93] = -32290;
        sArr[94] = 10576;
        sArr[95] = -176;
        sArr[96] = -8589;
        sArr[97] = -15287;
        sArr[98] = 15850;
        sArr[99] = -10098;
        sArr[100] = -7025;
        sArr[101] = -26417;
        sArr[102] = -6782;
        sArr[103] = 31285;
        sArr[104] = 15995;
        sArr[105] = -24338;
        sArr[106] = -19492;
        sArr[107] = 27301;
        sArr[108] = 16441;
        sArr[109] = 8784;
        sArr[110] = -3793;
        sArr[111] = 32575;
        sArr[112] = 32324;
        sArr[113] = 31866;
        sArr[114] = 22005;
        sArr[115] = 30846;
        sArr[116] = -7041;
        sArr[117] = 6239;
        sArr[118] = -16910;
        sArr[119] = -15803;
        sArr[120] = 3818;
        sArr[121] = 85;
        sArr[122] = 21311;
        sArr[123] = -17642;
        sArr[124] = -105;
        sArr[125] = 10658;
        sArr[126] = 16905;
        sArr[127] = 26629;
        sArr[128] = -2376;
        sArr[129] = 21714;
        sArr[130] = 25969;
        sArr[131] = -22314;
        sArr[132] = 25815;
        sArr[133] = 12523;
        sArr[134] = -25174;
        sArr[135] = -19739;
        sArr[136] = 16067;
        sArr[137] = 20590;
        sArr[138] = -31961;
        sArr[139] = 19180;
        sArr[140] = 28542;
        sArr[141] = 31125;
        sArr[142] = -15922;
        sArr[143] = 26606;
        sArr[144] = 5769;
        sArr[145] = -769;
        sArr[146] = -10880;
        sArr[147] = 4227;
        sArr[148] = 5276;
        sArr[149] = 16600;
        sArr[150] = 28015;
        sArr[151] = -15662;
        sArr[152] = -2280;
        sArr[153] = 30923;
        sArr[154] = 29547;
        sArr[155] = 23258;
        sArr[156] = -26782;
        sArr[157] = -24215;
        sArr[158] = 2492;
        sArr[159] = -12358;
        sArr[160] = -2339;
        sArr[161] = 12135;
        sArr[162] = -22811;
        sArr[163] = -31888;
        sArr[164] = -117;
        sArr[165] = -27805;
        sArr[166] = 3808;
        sArr[167] = 417;
        sArr[168] = 24237;
        sArr[169] = -24552;
        sArr[170] = -29824;
        sArr[171] = 727;
        sArr[172] = 24433;
        sArr[173] = 354;
        sArr[174] = -9655;
        sArr[175] = 30793;
        sArr[176] = 5878;
        sArr[177] = -13156;
        sArr[178] = -23241;
        sArr[179] = -9968;
        sArr[180] = -27367;
        sArr[181] = 30932;
        sArr[182] = -2769;
        sArr[183] = 27362;
        sArr[184] = -14680;
        sArr[185] = 14427;
        sArr[186] = -15477;
        sArr[187] = -5421;
        sArr[188] = 10085;
        sArr[189] = -28394;
        sArr[190] = 10715;
        sArr[191] = -8201;
        sArr[192] = 30450;
        sArr[193] = 17636;
        sArr[194] = -23199;
        sArr[195] = -5848;
        sArr[196] = -29493;
        sArr[197] = 16650;
        sArr[198] = -21217;
        sArr[199] = 759;
        sArr[200] = 1741;
        sArr[201] = -10112;
        sArr[202] = -7266;
        sArr[203] = -19721;
        sArr[204] = 24339;
        sArr[205] = 12572;
        sArr[206] = -32271;
        sArr[207] = 16353;
        sArr[208] = -298;
        sArr[209] = 21788;
        sArr[210] = 30103;
        sArr[211] = -5872;
        sArr[212] = 27833;
        sArr[213] = -20325;
        sArr[214] = 19861;
        sArr[215] = -9528;
        sArr[216] = -14564;
        sArr[217] = 4240;
        sArr[218] = 19312;
        sArr[219] = 13127;
        sArr[220] = -14495;
        sArr[221] = -20084;
        sArr[222] = 24608;
        sArr[223] = 7741;
        sArr[224] = 24386;
        sArr[225] = 13692;
        sArr[226] = -8965;
        sArr[227] = 2430;
        sArr[228] = 21888;
        sArr[229] = 26976;
        sArr[230] = 17645;
        sArr[231] = -25786;
        sArr[232] = -4212;
        sArr[233] = -32259;
        sArr[234] = -17679;
        sArr[235] = 13238;
        sArr[236] = 20296;
        sArr[237] = 8512;
        sArr[238] = -32719;
        sArr[239] = 11823;
        sArr[240] = 12115;
        sArr[241] = -6807;
        sArr[242] = 27914;
        sArr[243] = -26328;
        sArr[244] = -10958;
        sArr[245] = 18730;
        sArr[246] = 19725;
        sArr[247] = 7016;
        sArr[248] = -2112;
        sArr[249] = 31215;
        sArr[250] = -15731;
        sArr[251] = -9372;
        sArr[252] = -14612;
        sArr[253] = 4371;
        sArr[254] = 14406;
        sArr[255] = -16798;
        sArr[256] = -151;
        sArr[257] = 21865;
        sArr[258] = -25336;
        sArr[259] = -18147;
        sArr[260] = 5430;
        sArr[261] = 18802;
        sArr[262] = 32010;
        sArr[263] = 7021;
        sArr[264] = 6066;
        sArr[265] = -19981;
        sArr[266] = -1379;
        sArr[267] = 31603;
        sArr[268] = 5883;
        sArr[269] = -26372;
        sArr[270] = -16278;
        sArr[271] = -8565;
        sArr[272] = 10113;
        sArr[273] = -17085;
        sArr[274] = -13120;
        sArr[275] = -15945;
        sArr[276] = -4668;
        sArr[277] = 18846;
        sArr[278] = 5303;
        sArr[279] = 11118;
        sArr[280] = 14150;
        sArr[281] = 14767;
        sArr[282] = -31973;
        sArr[283] = 25456;
        sArr[284] = -12532;
        sArr[285] = 16637;
        sArr[286] = -6024;
        sArr[287] = 18037;
        sArr[288] = -6256;
        sArr[289] = 3380;
        sArr[290] = 19664;
        sArr[291] = 16807;
        sArr[292] = -12878;
        sArr[293] = 2476;
        sArr[294] = -4955;
        sArr[295] = -9394;
        sArr[296] = -28906;
        sArr[297] = 29127;
        sArr[298] = 8938;
        sArr[299] = -9409;
        sArr[300] = 26307;
        sArr[301] = -12054;
        sArr[302] = 22690;
        sArr[303] = -12715;
        sArr[304] = -18592;
        sArr[305] = -2750;
        sArr[306] = 27871;
        sArr[307] = 12663;
        sArr[308] = 26000;
        sArr[309] = -11830;
        sArr[310] = 23779;
        sArr[311] = 19294;
        sArr[312] = -10460;
        sArr[313] = 16855;
        sArr[314] = 27383;
        sArr[315] = -3250;
        sArr[316] = -6442;
        sArr[317] = 30941;
        sArr[318] = -8016;
        sArr[319] = 7744;
        sArr[320] = -18580;
        sArr[321] = 23870;
        sArr[322] = 21723;
        sArr[323] = -28285;
        sArr[324] = -4732;
        sArr[325] = -11946;
        sArr[326] = -6825;
        sArr[327] = 19242;
        sArr[328] = 18286;
        sArr[329] = 18907;
        sArr[330] = 25299;
        sArr[331] = 31642;
        sArr[332] = -10454;
        sArr[333] = -3767;
        sArr[334] = -16258;
        sArr[335] = 24113;
        sArr[336] = 3894;
        sArr[337] = -2706;
        sArr[338] = -23314;
        sArr[339] = 22899;
        sArr[340] = -6796;
        sArr[341] = 12646;
        sArr[342] = -15031;
        sArr[343] = 31624;
        sArr[344] = 8143;
        sArr[345] = 4480;
        sArr[346] = 564;
        sArr[347] = -9223;
        sArr[348] = 13961;
        sArr[349] = -24412;
        sArr[350] = 219;
        sArr[351] = -20845;
        sArr[352] = -6250;
        sArr[353] = 17932;
        sArr[354] = 29835;
        sArr[355] = 18897;
        sArr[356] = 24020;
        sArr[357] = 498;
        sArr[358] = -11096;
        sArr[359] = -13415;
        sArr[360] = 14303;
        sArr[361] = -30321;
        sArr[362] = -23998;
        sArr[363] = 11272;
        sArr[364] = -31076;
        sArr[365] = 18581;
        sArr[366] = 6393;
        sArr[367] = -2429;
        sArr[368] = 30632;
        sArr[369] = -6661;
        sArr[370] = 29848;
        sArr[371] = 12737;
        sArr[372] = -4670;
        sArr[373] = 8706;
        sArr[374] = 7325;
        sArr[375] = -3480;
        sArr[376] = -18898;
        sArr[377] = -22367;
        sArr[378] = 29711;
        sArr[379] = -5544;
        sArr[380] = -6164;
        sArr[381] = -24059;
        sArr[382] = 25034;
        sArr[383] = -4238;
        sArr[384] = -18825;
        sArr[385] = 30108;
        sArr[386] = -29671;
        sArr[387] = 25104;
        sArr[388] = 32283;
        sArr[389] = 23030;
        sArr[390] = -31624;
        sArr[391] = 23601;
        sArr[392] = 28599;
        sArr[393] = 8479;
        sArr[394] = 19083;
        sArr[395] = -7200;
        sArr[396] = -22936;
        sArr[397] = -1943;
        sArr[398] = 16708;
        sArr[399] = 5954;
        sArr[400] = -16387;
        sArr[401] = 21905;
        sArr[402] = 29764;
        sArr[403] = -17928;
        sArr[404] = -18927;
        sArr[405] = -3543;
        sArr[406] = 17514;
        sArr[407] = 25639;
        sArr[408] = 20357;
        sArr[409] = 16688;
        sArr[410] = -15770;
        sArr[411] = -9297;
        sArr[412] = -10693;
        sArr[413] = 12378;
        sArr[414] = 8393;
        sArr[415] = 7909;
        sArr[416] = -10278;
        sArr[417] = 3556;
        sArr[418] = 3170;
        sArr[419] = 4632;
        sArr[420] = -20951;
        sArr[421] = 14907;
        sArr[422] = -3051;
        sArr[423] = -29746;
        sArr[424] = 8100;
        sArr[425] = 24893;
        sArr[426] = -17824;
        sArr[427] = 949;
        sArr[428] = 24121;
        sArr[429] = 10306;
        sArr[430] = -7913;
        sArr[431] = 3861;
        sArr[432] = -4098;
        sArr[433] = -18984;
        sArr[434] = -13225;
        sArr[435] = -3636;
        sArr[436] = -12833;
        sArr[437] = 25027;
        sArr[438] = -17220;
        sArr[439] = -29701;
        sArr[440] = 28739;
        sArr[441] = 8524;
        sArr[442] = -13776;
        sArr[443] = -3067;
        sArr[444] = 24201;
        sArr[445] = -16206;
        sArr[446] = -10009;
        sArr[447] = 18179;
        sArr[448] = -12276;
        sArr[449] = 7624;
        sArr[450] = 17509;
        sArr[451] = -26180;
        sArr[452] = -12844;
        sArr[453] = 25042;
        sArr[454] = -9047;
        sArr[455] = 27660;
        sArr[456] = -9090;
        sArr[457] = 10993;
        sArr[458] = -20061;
        sArr[459] = -14230;
        sArr[460] = -25085;
        sArr[461] = 19474;
        sArr[462] = -7333;
        sArr[463] = 30073;
        sArr[464] = 19463;
        sArr[465] = -4468;
        sArr[466] = -24579;
        sArr[467] = -19904;
        sArr[468] = -16821;
        sArr[469] = -19871;
        sArr[470] = 16414;
        sArr[471] = -10145;
        sArr[472] = -27569;
        sArr[473] = -3339;
        sArr[474] = -1614;
        sArr[475] = 28791;
        sArr[476] = 1495;
        sArr[477] = -9257;
        sArr[478] = 9004;
        sArr[479] = -728;
        sArr[480] = -29613;
        sArr[481] = 18085;
        sArr[482] = 28740;
        sArr[483] = -30103;
        sArr[484] = 22268;
        sArr[485] = 10966;
        sArr[486] = -24743;
        sArr[487] = -24302;
        sArr[488] = 7383;
        sArr[489] = -13758;
        sArr[490] = -5700;
        sArr[491] = 16642;
        sArr[492] = 9512;
        sArr[493] = 23367;
        sArr[494] = -7174;
        sArr[495] = 24088;
        sArr[496] = 17693;
        sArr[497] = 30421;
        sArr[498] = 20308;
        sArr[499] = -21672;
    }

    private static void mS_i1(short[] sArr) {
        sArr[500] = -6413;
        sArr[501] = -9497;
        sArr[502] = 12104;
        sArr[503] = 290;
        sArr[504] = -23322;
        sArr[505] = 19025;
        sArr[506] = 2506;
        sArr[507] = -32495;
        sArr[508] = 3385;
        sArr[509] = -21706;
        sArr[510] = 31755;
        sArr[511] = -6649;
        sArr[512] = 32044;
        sArr[513] = 9730;
        sArr[514] = -98;
        sArr[515] = -15737;
        sArr[516] = -24952;
        sArr[517] = -5496;
        sArr[518] = 10211;
        sArr[519] = 18584;
        sArr[520] = -21412;
        sArr[521] = -3417;
        sArr[522] = -30251;
        sArr[523] = -10210;
        sArr[524] = -23118;
        sArr[525] = -31799;
        sArr[526] = 11152;
        sArr[527] = -12898;
        sArr[528] = -7002;
        sArr[529] = 1586;
        sArr[530] = 32685;
        sArr[531] = 630;
        sArr[532] = 15991;
        sArr[533] = 8857;
        sArr[534] = 6100;
        sArr[535] = 26791;
        sArr[536] = -21495;
        sArr[537] = 15032;
        sArr[538] = 478;
        sArr[539] = -10187;
        sArr[540] = -23115;
        sArr[541] = 21444;
        sArr[542] = -23717;
        sArr[543] = 19797;
        sArr[544] = 25706;
        sArr[545] = -20908;
        sArr[546] = 20467;
        sArr[547] = -17843;
        sArr[548] = -29106;
        sArr[549] = -17884;
        sArr[550] = 18467;
        sArr[551] = -5973;
        sArr[552] = -25363;
        sArr[553] = 19040;
        sArr[554] = -11948;
        sArr[555] = 281;
        sArr[556] = -21079;
        sArr[557] = -23614;
        sArr[558] = 23547;
        sArr[559] = 7603;
        sArr[560] = 27830;
        sArr[561] = -14612;
        sArr[562] = 24429;
        sArr[563] = -23824;
        sArr[564] = 30451;
        sArr[565] = 21145;
        sArr[566] = 22393;
        sArr[567] = -26412;
        sArr[568] = -742;
        sArr[569] = -7547;
        sArr[570] = -18051;
        sArr[571] = 4420;
        sArr[572] = -23084;
        sArr[573] = -23701;
        sArr[574] = 23486;
        sArr[575] = 5562;
        sArr[576] = -8993;
        sArr[577] = -16647;
        sArr[578] = -12461;
        sArr[579] = -9542;
        sArr[580] = 26299;
        sArr[581] = 29371;
        sArr[582] = 32662;
        sArr[583] = -12087;
        sArr[584] = -13105;
        sArr[585] = 23158;
        sArr[586] = 10528;
        sArr[587] = 20727;
        sArr[588] = 26003;
        sArr[589] = -5246;
        sArr[590] = 1001;
        sArr[591] = 24036;
        sArr[592] = -17257;
        sArr[593] = 12025;
        sArr[594] = 30585;
        sArr[595] = -25969;
        sArr[596] = 30377;
        sArr[597] = -11547;
        sArr[598] = 16252;
        sArr[599] = -24353;
        sArr[600] = 7461;
        sArr[601] = 4824;
        sArr[602] = -32496;
        sArr[603] = 30951;
        sArr[604] = 11633;
        sArr[605] = -5324;
        sArr[606] = -11268;
        sArr[607] = -12777;
        sArr[608] = 7442;
        sArr[609] = -22844;
        sArr[610] = 28481;
        sArr[611] = -7352;
        sArr[612] = 24395;
        sArr[613] = -25913;
        sArr[614] = 14144;
        sArr[615] = -32514;
        sArr[616] = 1219;
        sArr[617] = 27178;
        sArr[618] = 31142;
        sArr[619] = 20715;
        sArr[620] = -21129;
        sArr[621] = 888;
        sArr[622] = 15437;
        sArr[623] = -12831;
        sArr[624] = 9484;
        sArr[625] = -14690;
        sArr[626] = 30523;
        sArr[627] = -1246;
        sArr[628] = -22755;
        sArr[629] = -29895;
        sArr[630] = 16154;
        sArr[631] = 26841;
        sArr[632] = 31905;
        sArr[633] = 16980;
        sArr[634] = 20852;
        sArr[635] = 6347;
        sArr[636] = 21843;
        sArr[637] = 19322;
        sArr[638] = 19397;
        sArr[639] = -25119;
        sArr[640] = 5350;
        sArr[641] = -16688;
        sArr[642] = -8337;
        sArr[643] = -23804;
        sArr[644] = -24803;
        sArr[645] = -11431;
        sArr[646] = -12541;
        sArr[647] = 30947;
        sArr[648] = -13129;
        sArr[649] = 27234;
        sArr[650] = -13942;
        sArr[651] = -30431;
        sArr[652] = -4675;
        sArr[653] = -21556;
        sArr[654] = 939;
        sArr[655] = 15819;
        sArr[656] = 3264;
        sArr[657] = -4346;
        sArr[658] = -30847;
        sArr[659] = -25862;
        sArr[660] = 16131;
        sArr[661] = 10971;
        sArr[662] = 18294;
        sArr[663] = -5967;
        sArr[664] = -4857;
        sArr[665] = 21106;
        sArr[666] = 18778;
        sArr[667] = 305;
        sArr[668] = -25363;
        sArr[669] = -9468;
        sArr[670] = 6727;
        sArr[671] = -11165;
        sArr[672] = 11608;
        sArr[673] = -110;
        sArr[674] = -20800;
        sArr[675] = 21317;
        sArr[676] = 16168;
        sArr[677] = 2860;
        sArr[678] = -10497;
        sArr[679] = -30376;
        sArr[680] = 26030;
        sArr[681] = 27679;
        sArr[682] = 10499;
        sArr[683] = -13864;
        sArr[684] = 25800;
        sArr[685] = 25313;
        sArr[686] = 6696;
        sArr[687] = 25668;
        sArr[688] = -27329;
        sArr[689] = -14415;
        sArr[690] = 24366;
        sArr[691] = -15499;
        sArr[692] = -24816;
        sArr[693] = -5324;
        sArr[694] = 9965;
        sArr[695] = 26925;
        sArr[696] = 9604;
        sArr[697] = 15413;
        sArr[698] = -16151;
        sArr[699] = 20910;
        sArr[700] = -23334;
        sArr[701] = -13643;
        sArr[702] = -19844;
        sArr[703] = -21364;
        sArr[704] = -25201;
        sArr[705] = 8007;
        sArr[706] = 11970;
        sArr[707] = 3019;
        sArr[708] = -18484;
        sArr[709] = 19268;
        sArr[710] = -28993;
        sArr[711] = 31105;
        sArr[712] = -12969;
        sArr[713] = -29750;
        sArr[714] = -16068;
        sArr[715] = 14721;
        sArr[716] = -27371;
        sArr[717] = 31398;
        sArr[718] = -17781;
        sArr[719] = 15495;
        sArr[720] = 7584;
        sArr[721] = 26420;
        sArr[722] = -12591;
        sArr[723] = 3000;
        sArr[724] = -4165;
        sArr[725] = 25431;
        sArr[726] = 11952;
        sArr[727] = -32367;
        sArr[728] = -31449;
        sArr[729] = 23512;
        sArr[730] = 6410;
        sArr[731] = -20143;
        sArr[732] = -29467;
        sArr[733] = 662;
        sArr[734] = 27227;
        sArr[735] = -29577;
        sArr[736] = -12942;
        sArr[737] = 1894;
        sArr[738] = -22815;
        sArr[739] = 31656;
        sArr[740] = 18347;
        sArr[741] = -27817;
        sArr[742] = 30380;
        sArr[743] = -13981;
        sArr[744] = 21801;
        sArr[745] = 9178;
        sArr[746] = -16179;
        sArr[747] = 26898;
        sArr[748] = 29858;
        sArr[749] = 2747;
        sArr[750] = -13750;
        sArr[751] = 15462;
        sArr[752] = 3425;
        sArr[753] = -28829;
        sArr[754] = 30432;
        sArr[755] = 23447;
        sArr[756] = -2230;
        sArr[757] = -3190;
        sArr[758] = 9893;
        sArr[759] = 6534;
        sArr[760] = 5452;
        sArr[761] = 1021;
        sArr[762] = -7903;
        sArr[763] = 14710;
        sArr[764] = -27502;
        sArr[765] = 15003;
        sArr[766] = 31344;
        sArr[767] = 3136;
        sArr[768] = 3431;
        sArr[769] = -30915;
        sArr[770] = -296;
        sArr[771] = 15233;
        sArr[772] = 3970;
        sArr[773] = 9154;
        sArr[774] = 16093;
        sArr[775] = -16088;
        sArr[776] = 21870;
        sArr[777] = 17223;
        sArr[778] = 12341;
        sArr[779] = 27132;
        sArr[780] = -5023;
        sArr[781] = -1396;
        sArr[782] = 19137;
        sArr[783] = -25391;
        sArr[784] = 1510;
        sArr[785] = 30732;
        sArr[786] = 20060;
        sArr[787] = 15283;
        sArr[788] = -4156;
        sArr[789] = -9276;
        sArr[790] = -20839;
        sArr[791] = 29170;
        sArr[792] = 9723;
        sArr[793] = -23702;
        sArr[794] = -22452;
        sArr[795] = 29219;
        sArr[796] = 29863;
        sArr[797] = 21165;
        sArr[798] = -15611;
        sArr[799] = 27893;
        sArr[800] = 11650;
        sArr[801] = -20473;
        sArr[802] = -18813;
        sArr[803] = -27716;
        sArr[804] = 18381;
        sArr[805] = -5139;
        sArr[806] = -31064;
        sArr[807] = -3621;
        sArr[808] = -16951;
        sArr[809] = -15503;
        sArr[810] = -16343;
        sArr[811] = -13838;
        sArr[812] = -898;
        sArr[813] = 25213;
        sArr[814] = -3372;
        sArr[815] = 1236;
        sArr[816] = -18950;
        sArr[817] = 20455;
        sArr[818] = 9858;
        sArr[819] = -3445;
        sArr[820] = -2396;
        sArr[821] = 2685;
        sArr[822] = -26625;
        sArr[823] = -24390;
        sArr[824] = -29568;
        sArr[825] = 25219;
        sArr[826] = 23035;
        sArr[827] = -12222;
        sArr[828] = -23516;
        sArr[829] = -23995;
        sArr[830] = -5380;
        sArr[831] = 7448;
        sArr[832] = -14813;
        sArr[833] = 22485;
        sArr[834] = 26194;
        sArr[835] = -27558;
        sArr[836] = 2035;
        sArr[837] = 21479;
        sArr[838] = -4538;
        sArr[839] = 8737;
        sArr[840] = 9703;
        sArr[841] = -11439;
        sArr[842] = -22326;
        sArr[843] = 529;
        sArr[844] = -11207;
        sArr[845] = -11720;
        sArr[846] = -21750;
        sArr[847] = 29959;
        sArr[848] = 17964;
        sArr[849] = -4154;
        sArr[850] = -31131;
        sArr[851] = -950;
        sArr[852] = 30691;
        sArr[853] = -15383;
        sArr[854] = 17962;
        sArr[855] = 16869;
        sArr[856] = -25173;
        sArr[857] = 11092;
        sArr[858] = 24720;
        sArr[859] = -9771;
        sArr[860] = -19359;
        sArr[861] = -32230;
        sArr[862] = 13008;
        sArr[863] = -6933;
        sArr[864] = 19958;
        sArr[865] = 30696;
        sArr[866] = 11877;
        sArr[867] = 15405;
        sArr[868] = 20519;
        sArr[869] = 21499;
        sArr[870] = -18916;
        sArr[871] = -19979;
        sArr[872] = -27246;
        sArr[873] = 4931;
        sArr[874] = -12171;
        sArr[875] = 12730;
        sArr[876] = -2994;
        sArr[877] = -28089;
        sArr[878] = -1236;
        sArr[879] = -29502;
        sArr[880] = -537;
        sArr[881] = 10175;
        sArr[882] = 24158;
        sArr[883] = 11267;
        sArr[884] = 14340;
        sArr[885] = 17368;
        sArr[886] = -24873;
        sArr[887] = 31146;
        sArr[888] = 3568;
        sArr[889] = 27846;
        sArr[890] = 32694;
        sArr[891] = 13941;
        sArr[892] = -13304;
        sArr[893] = -6657;
        sArr[894] = 11622;
        sArr[895] = -7338;
        sArr[896] = 17019;
        sArr[897] = 2193;
        sArr[898] = 23086;
        sArr[899] = 5165;
        sArr[900] = -22482;
        sArr[901] = 1070;
        sArr[902] = -3574;
        sArr[903] = 30315;
        sArr[904] = 21121;
        sArr[905] = -29390;
        sArr[906] = 32742;
        sArr[907] = 7745;
        sArr[908] = -15372;
        sArr[909] = 1527;
        sArr[910] = 15692;
        sArr[911] = -7352;
        sArr[912] = -15870;
        sArr[913] = 18565;
        sArr[914] = 10754;
        sArr[915] = 29753;
        sArr[916] = 10316;
        sArr[917] = 1136;
        sArr[918] = -9687;
        sArr[919] = -22936;
        sArr[920] = -11702;
        sArr[921] = 17659;
        sArr[922] = 1923;
        sArr[923] = -2474;
        sArr[924] = -25634;
        sArr[925] = -31233;
        sArr[926] = -15074;
        sArr[927] = -1254;
        sArr[928] = 12853;
        sArr[929] = -6009;
        sArr[930] = -21979;
        sArr[931] = -19381;
        sArr[932] = -18354;
        sArr[933] = 5168;
        sArr[934] = -1586;
        sArr[935] = -31185;
        sArr[936] = -17787;
        sArr[937] = -6867;
        sArr[938] = -30760;
        sArr[939] = 24302;
        sArr[940] = -19574;
        sArr[941] = 9523;
        sArr[942] = -31240;
        sArr[943] = 7192;
        sArr[944] = -17651;
        sArr[945] = -28461;
        sArr[946] = -11954;
        sArr[947] = -2949;
        sArr[948] = -8067;
        sArr[949] = -25503;
        sArr[950] = 6618;
        sArr[951] = 22171;
        sArr[952] = -30095;
        sArr[953] = -21276;
        sArr[954] = -10154;
        sArr[955] = -4557;
        sArr[956] = 17351;
        sArr[957] = 7616;
        sArr[958] = -4701;
        sArr[959] = 31649;
        sArr[960] = -23876;
        sArr[961] = 2126;
        sArr[962] = -24172;
        sArr[963] = -5027;
        sArr[964] = 14454;
        sArr[965] = 25745;
        sArr[966] = 18896;
        sArr[967] = 13896;
        sArr[968] = -3569;
        sArr[969] = 31936;
        sArr[970] = -12;
        sArr[971] = 1593;
        sArr[972] = -13367;
        sArr[973] = 5602;
        sArr[974] = 11675;
        sArr[975] = 13139;
        sArr[976] = -1450;
        sArr[977] = -28596;
        sArr[978] = 16845;
        sArr[979] = 3216;
        sArr[980] = -28599;
        sArr[981] = -25460;
        sArr[982] = -26203;
        sArr[983] = 16006;
        sArr[984] = 6732;
        sArr[985] = -27393;
        sArr[986] = 14289;
        sArr[987] = -25050;
        sArr[988] = 5038;
        sArr[989] = -16977;
        sArr[990] = 21898;
        sArr[991] = -9336;
        sArr[992] = -25941;
        sArr[993] = 127;
        sArr[994] = -15926;
        sArr[995] = 31805;
        sArr[996] = -24488;
        sArr[997] = 5168;
        sArr[998] = -5587;
        sArr[999] = -31123;
    }

    private static void mS_i2(short[] sArr) {
        sArr[1000] = 29419;
        sArr[1001] = -11178;
        sArr[1002] = 26430;
        sArr[1003] = 12053;
        sArr[1004] = -7275;
        sArr[1005] = -19036;
        sArr[1006] = 22023;
        sArr[1007] = 21507;
        sArr[1008] = -1360;
        sArr[1009] = 4314;
        sArr[1010] = -9863;
        sArr[1011] = 17614;
        sArr[1012] = -30497;
        sArr[1013] = 29905;
        sArr[1014] = -20046;
        sArr[1015] = 32525;
        sArr[1016] = 6907;
        sArr[1017] = -31642;
        sArr[1018] = -26799;
        sArr[1019] = -2309;
        sArr[1020] = -7297;
        sArr[1021] = 21896;
        sArr[1022] = -29219;
        sArr[1023] = -21541;
        sArr[1024] = -13628;
        sArr[1025] = 12614;
        sArr[1026] = 29123;
        sArr[1027] = 29842;
        sArr[1028] = 14481;
        sArr[1029] = 19633;
        sArr[1030] = 24938;
        sArr[1031] = -12607;
        sArr[1032] = -9467;
        sArr[1033] = -23368;
        sArr[1034] = -18584;
        sArr[1035] = -28879;
        sArr[1036] = -15528;
        sArr[1037] = -27309;
        sArr[1038] = 23992;
        sArr[1039] = 5044;
        sArr[1040] = -19813;
        sArr[1041] = -5904;
        sArr[1042] = -3701;
        sArr[1043] = -21324;
        sArr[1044] = -1867;
        sArr[1045] = -19211;
        sArr[1046] = 14734;
        sArr[1047] = -8765;
        sArr[1048] = 24865;
        sArr[1049] = -24686;
        sArr[1050] = 1284;
        sArr[1051] = 15691;
        sArr[1052] = -20257;
        sArr[1053] = -4362;
        sArr[1054] = 16059;
        sArr[1055] = -22323;
        sArr[1056] = -28310;
        sArr[1057] = -29920;
        sArr[1058] = 31389;
        sArr[1059] = 21759;
        sArr[1060] = -14087;
        sArr[1061] = -13067;
        sArr[1062] = -32426;
        sArr[1063] = 12079;
        sArr[1064] = 17082;
        sArr[1065] = 7206;
        sArr[1066] = 26510;
        sArr[1067] = -16667;
        sArr[1068] = -13467;
        sArr[1069] = -31404;
        sArr[1070] = 11801;
        sArr[1071] = 19507;
        sArr[1072] = -27968;
        sArr[1073] = 26828;
        sArr[1074] = 22857;
        sArr[1075] = 25854;
        sArr[1076] = 22799;
        sArr[1077] = 3363;
        sArr[1078] = -22172;
        sArr[1079] = -30946;
        sArr[1080] = 8843;
        sArr[1081] = -13252;
        sArr[1082] = -28833;
        sArr[1083] = 1716;
        sArr[1084] = -29900;
        sArr[1085] = 11615;
        sArr[1086] = -18906;
        sArr[1087] = 3110;
        sArr[1088] = 25297;
        sArr[1089] = 28855;
        sArr[1090] = 29016;
        sArr[1091] = -13075;
        sArr[1092] = -22276;
        sArr[1093] = -13063;
        sArr[1094] = 18715;
        sArr[1095] = 18166;
        sArr[1096] = 12988;
        sArr[1097] = -21401;
        sArr[1098] = 26527;
        sArr[1099] = 30440;
        sArr[1100] = 9074;
        sArr[1101] = 11529;
        sArr[1102] = -12832;
        sArr[1103] = 5088;
        sArr[1104] = 17155;
        sArr[1105] = 20831;
        sArr[1106] = -5925;
        sArr[1107] = 25935;
        sArr[1108] = -24222;
        sArr[1109] = 13592;
        sArr[1110] = 16630;
        sArr[1111] = 24407;
        sArr[1112] = 923;
        sArr[1113] = 3590;
        sArr[1114] = 20210;
        sArr[1115] = 12231;
        sArr[1116] = 9039;
        sArr[1117] = -17176;
        sArr[1118] = 27713;
        sArr[1119] = -3521;
        sArr[1120] = -25756;
        sArr[1121] = 6522;
        sArr[1122] = 28971;
        sArr[1123] = 17758;
        sArr[1124] = 31097;
        sArr[1125] = -19159;
        sArr[1126] = -32536;
        sArr[1127] = -14553;
        sArr[1128] = -13459;
        sArr[1129] = 26134;
        sArr[1130] = 9922;
        sArr[1131] = 14232;
        sArr[1132] = -23774;
        sArr[1133] = 21721;
        sArr[1134] = -21488;
        sArr[1135] = 29230;
        sArr[1136] = 21301;
        sArr[1137] = -26197;
        sArr[1138] = 4390;
        sArr[1139] = -19119;
        sArr[1140] = -20120;
        sArr[1141] = -8904;
        sArr[1142] = 24795;
        sArr[1143] = 24374;
        sArr[1144] = 894;
        sArr[1145] = -4623;
        sArr[1146] = -16724;
        sArr[1147] = -30863;
        sArr[1148] = -27907;
        sArr[1149] = -29442;
        sArr[1150] = -11183;
        sArr[1151] = 21071;
        sArr[1152] = 31610;
        sArr[1153] = 20836;
        sArr[1154] = -12029;
        sArr[1155] = -10889;
        sArr[1156] = -3711;
        sArr[1157] = 3421;
        sArr[1158] = -3874;
        sArr[1159] = -18537;
        sArr[1160] = -29843;
        sArr[1161] = 24022;
        sArr[1162] = 10048;
        sArr[1163] = 18223;
        sArr[1164] = -13621;
        sArr[1165] = -836;
        sArr[1166] = 17569;
        sArr[1167] = 6812;
        sArr[1168] = 21425;
        sArr[1169] = -30373;
        sArr[1170] = -24328;
        sArr[1171] = -31385;
        sArr[1172] = -5768;
        sArr[1173] = 25964;
        sArr[1174] = 24781;
        sArr[1175] = -4961;
        sArr[1176] = 226;
        sArr[1177] = -16743;
        sArr[1178] = -6857;
        sArr[1179] = 29964;
        sArr[1180] = -24170;
        sArr[1181] = 22427;
        sArr[1182] = -20494;
        sArr[1183] = 22918;
        sArr[1184] = 24745;
        sArr[1185] = -717;
        sArr[1186] = 29874;
        sArr[1187] = 14759;
        sArr[1188] = 24000;
        sArr[1189] = 31132;
        sArr[1190] = -29419;
        sArr[1191] = -19604;
        sArr[1192] = -30926;
        sArr[1193] = -30297;
        sArr[1194] = 25351;
        sArr[1195] = -9378;
        sArr[1196] = 30438;
        sArr[1197] = -26355;
        sArr[1198] = 22720;
        sArr[1199] = -24972;
        sArr[1200] = -14469;
        sArr[1201] = 29987;
        sArr[1202] = 27842;
        sArr[1203] = 27028;
        sArr[1204] = -8785;
        sArr[1205] = 16807;
        sArr[1206] = 3332;
        sArr[1207] = -19587;
        sArr[1208] = -6333;
        sArr[1209] = -22100;
        sArr[1210] = 21272;
        sArr[1211] = -25747;
        sArr[1212] = 18167;
        sArr[1213] = -20234;
        sArr[1214] = -16175;
        sArr[1215] = -4505;
        sArr[1216] = 26506;
        sArr[1217] = -736;
        sArr[1218] = 29905;
        sArr[1219] = 14724;
        sArr[1220] = 23967;
        sArr[1221] = 31159;
        sArr[1222] = -15114;
        sArr[1223] = -21683;
        sArr[1224] = -22765;
        sArr[1225] = 22972;
        sArr[1226] = -9496;
        sArr[1227] = 27453;
        sArr[1228] = -14649;
        sArr[1229] = -24346;
        sArr[1230] = 18591;
        sArr[1231] = -8617;
        sArr[1232] = -4262;
        sArr[1233] = -17072;
        sArr[1234] = 3295;
        sArr[1235] = -3721;
        sArr[1236] = 11661;
        sArr[1237] = -11832;
        sArr[1238] = 5352;
        sArr[1239] = -5283;
        sArr[1240] = 12068;
        sArr[1241] = -17973;
        sArr[1242] = 21253;
        sArr[1243] = 6988;
        sArr[1244] = -8488;
        sArr[1245] = 20697;
        sArr[1246] = -32596;
        sArr[1247] = 1606;
        sArr[1248] = 3947;
        sArr[1249] = -19135;
        sArr[1250] = -4900;
        sArr[1251] = 29031;
        sArr[1252] = -23170;
        sArr[1253] = 20824;
        sArr[1254] = -21159;
        sArr[1255] = -25812;
        sArr[1256] = -20622;
        sArr[1257] = 10717;
        sArr[1258] = -11563;
        sArr[1259] = 15260;
        sArr[1260] = -28890;
        sArr[1261] = 14662;
        sArr[1262] = 16508;
        sArr[1263] = -6603;
        sArr[1264] = 7996;
        sArr[1265] = 15727;
        sArr[1266] = 11502;
        sArr[1267] = -18062;
        sArr[1268] = -6803;
        sArr[1269] = -11929;
        sArr[1270] = 27977;
        sArr[1271] = 23355;
        sArr[1272] = -4223;
        sArr[1273] = -19990;
        sArr[1274] = -13594;
        sArr[1275] = -11349;
        sArr[1276] = 16183;
        sArr[1277] = -16072;
        sArr[1278] = -30578;
        sArr[1279] = 5664;
        sArr[1280] = 18250;
        sArr[1281] = 15711;
        sArr[1282] = -15107;
        sArr[1283] = 8545;
        sArr[1284] = -25250;
        sArr[1285] = 14711;
        sArr[1286] = -21192;
        sArr[1287] = -1269;
        sArr[1288] = -20655;
        sArr[1289] = -11782;
        sArr[1290] = 8886;
        sArr[1291] = -3207;
        sArr[1292] = 7943;
        sArr[1293] = -32471;
        sArr[1294] = -10146;
        sArr[1295] = 9744;
        sArr[1296] = -14566;
        sArr[1297] = 7566;
        sArr[1298] = 11531;
        sArr[1299] = 29011;
        sArr[1300] = -23212;
        sArr[1301] = -1656;
        sArr[1302] = 11559;
        sArr[1303] = 6938;
        sArr[1304] = 14176;
        sArr[1305] = 29195;
        sArr[1306] = -13629;
        sArr[1307] = -11382;
        sArr[1308] = 3866;
        sArr[1309] = 10521;
        sArr[1310] = -20372;
        sArr[1311] = 13826;
        sArr[1312] = 24357;
        sArr[1313] = -19073;
        sArr[1314] = -13026;
        sArr[1315] = -5821;
        sArr[1316] = -8892;
        sArr[1317] = 21014;
        sArr[1318] = -19305;
        sArr[1319] = -17430;
        sArr[1320] = -20560;
        sArr[1321] = 31003;
        sArr[1322] = -21869;
        sArr[1323] = 7131;
        sArr[1324] = -27029;
        sArr[1325] = 2184;
        sArr[1326] = 318;
        sArr[1327] = -8462;
        sArr[1328] = -20489;
        sArr[1329] = 19887;
        sArr[1330] = 9262;
        sArr[1331] = -1488;
        sArr[1332] = 24115;
        sArr[1333] = 18963;
        sArr[1334] = -15224;
        sArr[1335] = 15353;
        sArr[1336] = -6209;
        sArr[1337] = -28368;
        sArr[1338] = 8868;
        sArr[1339] = 7147;
        sArr[1340] = 24185;
        sArr[1341] = -12174;
        sArr[1342] = -30387;
        sArr[1343] = 14049;
        sArr[1344] = -22520;
        sArr[1345] = -31331;
        sArr[1346] = 23614;
        sArr[1347] = -7647;
        sArr[1348] = 17953;
        sArr[1349] = 18978;
        sArr[1350] = -23433;
        sArr[1351] = -17464;
        sArr[1352] = 24464;
        sArr[1353] = -14015;
        sArr[1354] = -15757;
        sArr[1355] = -1096;
        sArr[1356] = 26186;
        sArr[1357] = -28573;
        sArr[1358] = -20195;
        sArr[1359] = 24274;
        sArr[1360] = -26665;
        sArr[1361] = -29235;
        sArr[1362] = 1099;
        sArr[1363] = -26093;
        sArr[1364] = -20972;
        sArr[1365] = -9678;
        sArr[1366] = -15251;
        sArr[1367] = -19496;
        sArr[1368] = 24478;
        sArr[1369] = -20143;
        sArr[1370] = -13695;
        sArr[1371] = -5176;
        sArr[1372] = -8612;
        sArr[1373] = -12205;
        sArr[1374] = -14022;
        sArr[1375] = -26942;
        sArr[1376] = 2023;
        sArr[1377] = 13757;
        sArr[1378] = -21414;
        sArr[1379] = 6659;
        sArr[1380] = 19970;
        sArr[1381] = -11710;
        sArr[1382] = 17501;
        sArr[1383] = -21592;
        sArr[1384] = 18414;
        sArr[1385] = 6495;
        sArr[1386] = 16975;
        sArr[1387] = 5146;
        sArr[1388] = -20821;
        sArr[1389] = -26430;
        sArr[1390] = 24841;
        sArr[1391] = -10574;
        sArr[1392] = -4169;
        sArr[1393] = -2579;
        sArr[1394] = 17514;
        sArr[1395] = -5649;
        sArr[1396] = -23054;
        sArr[1397] = -9772;
        sArr[1398] = -9011;
        sArr[1399] = -21594;
        sArr[1400] = -14338;
        sArr[1401] = -9873;
        sArr[1402] = 25185;
        sArr[1403] = 13350;
        sArr[1404] = -18759;
        sArr[1405] = -18251;
        sArr[1406] = -28392;
        sArr[1407] = -4436;
        sArr[1408] = 12230;
        sArr[1409] = -16932;
        sArr[1410] = -13193;
        sArr[1411] = -3618;
        sArr[1412] = -14879;
        sArr[1413] = 18917;
        sArr[1414] = -23362;
        sArr[1415] = -17481;
        sArr[1416] = 24525;
        sArr[1417] = -13954;
        sArr[1418] = 16944;
        sArr[1419] = 5109;
        sArr[1420] = -22901;
        sArr[1421] = -26460;
        sArr[1422] = 20713;
        sArr[1423] = 9885;
        sArr[1424] = -12392;
        sArr[1425] = -14838;
        sArr[1426] = -29561;
        sArr[1427] = -3635;
        sArr[1428] = -8744;
        sArr[1429] = -19980;
        sArr[1430] = 19627;
        sArr[1431] = -21626;
        sArr[1432] = -8228;
        sArr[1433] = -11887;
        sArr[1434] = -19905;
        sArr[1435] = 31750;
        sArr[1436] = 11934;
        sArr[1437] = 30869;
        sArr[1438] = 12538;
        sArr[1439] = -8563;
        sArr[1440] = 6052;
        sArr[1441] = 3578;
        sArr[1442] = -21352;
        sArr[1443] = 6589;
        sArr[1444] = 19912;
        sArr[1445] = -11772;
        sArr[1446] = 17563;
        sArr[1447] = -21610;
        sArr[1448] = -22548;
        sArr[1449] = 22687;
        sArr[1450] = -9201;
        sArr[1451] = 27222;
        sArr[1452] = -22546;
        sArr[1453] = -22011;
        sArr[1454] = 18888;
        sArr[1455] = -26756;
        sArr[1456] = -4495;
        sArr[1457] = -15317;
        sArr[1458] = 17832;
        sArr[1459] = 26796;
        sArr[1460] = 25783;
        sArr[1461] = 16527;
        sArr[1462] = 3596;
        sArr[1463] = 10853;
        sArr[1464] = -6597;
        sArr[1465] = 12452;
        sArr[1466] = 21536;
        sArr[1467] = 23141;
        sArr[1468] = 10237;
        sArr[1469] = 23022;
        sArr[1470] = 471;
        sArr[1471] = 8047;
        sArr[1472] = 26242;
        sArr[1473] = 13352;
        sArr[1474] = -6727;
        sArr[1475] = 22684;
        sArr[1476] = 9383;
        sArr[1477] = 30879;
        sArr[1478] = -516;
        sArr[1479] = -17803;
        sArr[1480] = 26187;
        sArr[1481] = 6324;
        sArr[1482] = 13296;
        sArr[1483] = -13771;
        sArr[1484] = 10189;
        sArr[1485] = 18910;
        sArr[1486] = -30297;
        sArr[1487] = 12127;
        sArr[1488] = 26194;
        sArr[1489] = 31832;
        sArr[1490] = 11721;
        sArr[1491] = 6284;
        sArr[1492] = -15208;
        sArr[1493] = -32591;
        sArr[1494] = -25102;
        sArr[1495] = 23110;
        sArr[1496] = -31207;
        sArr[1497] = -10043;
        sArr[1498] = 27629;
        sArr[1499] = -11708;
    }

    private static void mS_i3(short[] sArr) {
        sArr[1500] = 16352;
        sArr[1501] = -3633;
        sArr[1502] = -5706;
        sArr[1503] = -20658;
        sArr[1504] = -6557;
        sArr[1505] = 1095;
        sArr[1506] = 9702;
        sArr[1507] = 8316;
        sArr[1508] = 19589;
        sArr[1509] = 28863;
        sArr[1510] = -14881;
        sArr[1511] = -32172;
        sArr[1512] = -29142;
        sArr[1513] = 12501;
        sArr[1514] = 27645;
        sArr[1515] = -3434;
        sArr[1516] = 28720;
        sArr[1517] = 16959;
        sArr[1518] = 8582;
        sArr[1519] = 18236;
        sArr[1520] = -27086;
        sArr[1521] = -29576;
        sArr[1522] = 11766;
        sArr[1523] = -26520;
        sArr[1524] = 19573;
        sArr[1525] = 30801;
        sArr[1526] = 3666;
        sArr[1527] = -28125;
        sArr[1528] = -20870;
        sArr[1529] = -32539;
        sArr[1530] = 7117;
        sArr[1531] = 6817;
        sArr[1532] = 12349;
        sArr[1533] = 12848;
        sArr[1534] = -18027;
        sArr[1535] = 3881;
        sArr[1536] = 24131;
        sArr[1537] = -9114;
        sArr[1538] = -23037;
        sArr[1539] = 4186;
        sArr[1540] = 9318;
        sArr[1541] = 10337;
        sArr[1542] = -8638;
        sArr[1543] = -17869;
        sArr[1544] = 26249;
        sArr[1545] = 6386;
        sArr[1546] = 15326;
        sArr[1547] = -32077;
        sArr[1548] = -14323;
        sArr[1549] = 29216;
        sArr[1550] = -11931;
        sArr[1551] = 7961;
        sArr[1552] = -4588;
        sArr[1553] = -19306;
        sArr[1554] = 30227;
        sArr[1555] = -1973;
        sArr[1556] = -23460;
        sArr[1557] = 18544;
        sArr[1558] = 28207;
        sArr[1559] = -9725;
        sArr[1560] = 5717;
        sArr[1561] = 2306;
        sArr[1562] = -21587;
        sArr[1563] = 6784;
        sArr[1564] = -6142;
        sArr[1565] = -15855;
        sArr[1566] = -13964;
        sArr[1567] = 12040;
        sArr[1568] = 28189;
        sArr[1569] = -13178;
        sArr[1570] = -23002;
        sArr[1571] = 30779;
        sArr[1572] = -9140;
        sArr[1573] = -14208;
        sArr[1574] = -23008;
        sArr[1575] = -13806;
        sArr[1576] = -12696;
        sArr[1577] = 28947;
        sArr[1578] = 3003;
        sArr[1579] = -32110;
        sArr[1580] = 18;
        sArr[1581] = -32386;
        sArr[1582] = -26045;
        sArr[1583] = -8198;
        sArr[1584] = -20753;
        sArr[1585] = -2889;
        sArr[1586] = -10954;
        sArr[1587] = -1752;
        sArr[1588] = -8901;
        sArr[1589] = -1765;
        sArr[1590] = -8817;
        sArr[1591] = -1311;
        sArr[1592] = -8521;
        sArr[1593] = 28712;
        sArr[1594] = -5236;
        sArr[1595] = 6881;
        sArr[1596] = 24418;
        sArr[1597] = 12682;
        sArr[1598] = -13741;
        sArr[1599] = -20501;
        sArr[1600] = -8450;
        sArr[1601] = -19291;
        sArr[1602] = -17083;
        sArr[1603] = 31000;
        sArr[1604] = 25899;
        sArr[1605] = 6443;
        sArr[1606] = -19072;
        sArr[1607] = -29967;
        sArr[1608] = 11976;
        sArr[1609] = 55;
        sArr[1610] = -25701;
        sArr[1611] = -25869;
        sArr[1612] = -20621;
        sArr[1613] = -1670;
        sArr[1614] = 12835;
        sArr[1615] = -2085;
        sArr[1616] = -12594;
        sArr[1617] = 9428;
        sArr[1618] = 23893;
        sArr[1619] = -9975;
        sArr[1620] = -8935;
        sArr[1621] = -9926;
        sArr[1622] = -6795;
        sArr[1623] = 10944;
        sArr[1624] = 1686;
        sArr[1625] = -16312;
        sArr[1626] = -23703;
        sArr[1627] = 2752;
        sArr[1628] = 24388;
        sArr[1629] = 2411;
        sArr[1630] = 10785;
        sArr[1631] = 26569;
        sArr[1632] = -20768;
        sArr[1633] = 3268;
        sArr[1634] = -21150;
        sArr[1635] = 6395;
        sArr[1636] = -10998;
        sArr[1637] = 31050;
        sArr[1638] = 23909;
        sArr[1639] = -1328;
        sArr[1640] = 5798;
        sArr[1641] = 22617;
        sArr[1642] = 21369;
        sArr[1643] = -27952;
        sArr[1644] = -4268;
        sArr[1645] = -3750;
        sArr[1646] = 27186;
        sArr[1647] = 1978;
        sArr[1648] = -29009;
        sArr[1649] = 19701;
        sArr[1650] = 28016;
        sArr[1651] = -3868;
        sArr[1652] = 7417;
        sArr[1653] = 26845;
        sArr[1654] = 3542;
        sArr[1655] = 4783;
        sArr[1656] = -6411;
        sArr[1657] = -28570;
        sArr[1658] = 11082;
        sArr[1659] = 29469;
        sArr[1660] = -24669;
        sArr[1661] = 4556;
        sArr[1662] = -5631;
        sArr[1663] = 32693;
        sArr[1664] = 32448;
        sArr[1665] = -27422;
        sArr[1666] = 25983;
        sArr[1667] = -26410;
        sArr[1668] = -21270;
        sArr[1669] = 234;
        sArr[1670] = -31292;
        sArr[1671] = -3395;
        sArr[1672] = 7941;
        sArr[1673] = 14455;
        sArr[1674] = 2905;
        sArr[1675] = -11474;
        sArr[1676] = -22605;
        sArr[1677] = -1604;
        sArr[1678] = -7663;
        sArr[1679] = -18521;
        sArr[1680] = -8560;
        sArr[1681] = 13586;
        sArr[1682] = 19855;
        sArr[1683] = 26823;
        sArr[1684] = 23776;
        sArr[1685] = -12038;
        sArr[1686] = 13747;
        sArr[1687] = 14990;
        sArr[1688] = 11988;
        sArr[1689] = -1913;
        sArr[1690] = 11047;
        sArr[1691] = 29436;
        sArr[1692] = -24699;
        sArr[1693] = 14763;
        sArr[1694] = -22046;
        sArr[1695] = -18540;
        sArr[1696] = -10599;
        sArr[1697] = -21245;
        sArr[1698] = 17826;
        sArr[1699] = 22711;
        sArr[1700] = -11056;
        sArr[1701] = -3828;
        sArr[1702] = -29277;
        sArr[1703] = -25954;
        sArr[1704] = 24292;
        sArr[1705] = 151;
        sArr[1706] = 19255;
        sArr[1707] = -11506;
        sArr[1708] = -14440;
        sArr[1709] = 2461;
        sArr[1710] = 4592;
        sArr[1711] = -16508;
        sArr[1712] = -6487;
        sArr[1713] = 22325;
        sArr[1714] = 30386;
        sArr[1715] = -17500;
        sArr[1716] = -22593;
        sArr[1717] = -1129;
        sArr[1718] = 18198;
        sArr[1719] = 20845;
        sArr[1720] = 15667;
        sArr[1721] = -13412;
        sArr[1722] = -14072;
        sArr[1723] = -11939;
        sArr[1724] = 3301;
        sArr[1725] = 11014;
        sArr[1726] = -19777;
        sArr[1727] = -9097;
        sArr[1728] = -21127;
        sArr[1729] = -24786;
        sArr[1730] = -14657;
        sArr[1731] = -27756;
        sArr[1732] = 18349;
        sArr[1733] = -29785;
        sArr[1734] = -26876;
        sArr[1735] = -18051;
        sArr[1736] = -6845;
        sArr[1737] = 21418;
        sArr[1738] = 28952;
        sArr[1739] = -18067;
        sArr[1740] = -23307;
        sArr[1741] = -1290;
        sArr[1742] = 17105;
        sArr[1743] = -11161;
        sArr[1744] = -17014;
        sArr[1745] = 20256;
        sArr[1746] = 20177;
        sArr[1747] = 21381;
        sArr[1748] = -28770;
        sArr[1749] = -21578;
        sArr[1750] = 14073;
        sArr[1751] = -9908;
        sArr[1752] = 17684;
        sArr[1753] = 13245;
        sArr[1754] = -16141;
        sArr[1755] = -22212;
        sArr[1756] = 5320;
        sArr[1757] = 23271;
        sArr[1758] = 21150;
        sArr[1759] = 13396;
        sArr[1760] = 30043;
        sArr[1761] = -24751;
        sArr[1762] = -22836;
        sArr[1763] = 23413;
        sArr[1764] = 18320;
        sArr[1765] = 13254;
        sArr[1766] = -16663;
        sArr[1767] = -22180;
        sArr[1768] = -13022;
        sArr[1769] = -3123;
        sArr[1770] = 2309;
        sArr[1771] = -30388;
        sArr[1772] = -19240;
        sArr[1773] = 15063;
        sArr[1774] = 2732;
        sArr[1775] = -18642;
        sArr[1776] = -12733;
        sArr[1777] = -5015;
        sArr[1778] = -14844;
        sArr[1779] = -32675;
        sArr[1780] = 23654;
        sArr[1781] = -1954;
        sArr[1782] = -12734;
        sArr[1783] = 23090;
        sArr[1784] = 18058;
        sArr[1785] = -28430;
        sArr[1786] = -13346;
        sArr[1787] = -19789;
        sArr[1788] = 16400;
        sArr[1789] = 18976;
        sArr[1790] = -11931;
        sArr[1791] = -18663;
        sArr[1792] = 19988;
        sArr[1793] = 13462;
        sArr[1794] = 17939;
        sArr[1795] = 10258;
        sArr[1796] = -3035;
        sArr[1797] = 18505;
        sArr[1798] = -27136;
        sArr[1799] = -17853;
        sArr[1800] = -4471;
        sArr[1801] = 10554;
        sArr[1802] = -19490;
        sArr[1803] = -21941;
        sArr[1804] = -12337;
        sArr[1805] = -26120;
        sArr[1806] = -14035;
        sArr[1807] = 10058;
        sArr[1808] = 1613;
        sArr[1809] = -25417;
        sArr[1810] = -27050;
        sArr[1811] = -10237;
        sArr[1812] = 19484;
        sArr[1813] = -28584;
        sArr[1814] = -14865;
        sArr[1815] = 27162;
        sArr[1816] = -29088;
        sArr[1817] = 2315;
        sArr[1818] = 11203;
        sArr[1819] = -17784;
        sArr[1820] = 6172;
        sArr[1821] = 4631;
        sArr[1822] = 20755;
        sArr[1823] = 26387;
        sArr[1824] = 5688;
        sArr[1825] = -31602;
        sArr[1826] = -29143;
        sArr[1827] = -28364;
        sArr[1828] = 3405;
        sArr[1829] = 31013;
        sArr[1830] = 19900;
        sArr[1831] = 21111;
        sArr[1832] = 7741;
        sArr[1833] = 30856;
        sArr[1834] = 9204;
        sArr[1835] = 31305;
        sArr[1836] = -18498;
        sArr[1837] = -30289;
        sArr[1838] = -22124;
        sArr[1839] = 18320;
        sArr[1840] = 1707;
        sArr[1841] = 7245;
        sArr[1842] = -16918;
        sArr[1843] = 10434;
        sArr[1844] = -27548;
        sArr[1845] = -24480;
        sArr[1846] = -19009;
        sArr[1847] = -13670;
        sArr[1848] = 1648;
        sArr[1849] = 28890;
        sArr[1850] = -29630;
        sArr[1851] = -19815;
        sArr[1852] = -22629;
        sArr[1853] = 31123;
        sArr[1854] = -32392;
        sArr[1855] = 24436;
        sArr[1856] = 28303;
        sArr[1857] = -23455;
        sArr[1858] = -29184;
        sArr[1859] = 26789;
        sArr[1860] = -3008;
        sArr[1861] = -30590;
        sArr[1862] = -27235;
        sArr[1863] = -5506;
        sArr[1864] = 1684;
        sArr[1865] = 6405;
        sArr[1866] = 11257;
        sArr[1867] = 19132;
        sArr[1868] = -4118;
        sArr[1869] = -32253;
        sArr[1870] = -24248;
        sArr[1871] = -16540;
        sArr[1872] = -27041;
        sArr[1873] = 19601;
        sArr[1874] = 9742;
        sArr[1875] = -10091;
        sArr[1876] = 3122;
        sArr[1877] = 24595;
        sArr[1878] = -14836;
        sArr[1879] = -5555;
        sArr[1880] = -4444;
        sArr[1881] = 8469;
        sArr[1882] = -21495;
        sArr[1883] = -21812;
        sArr[1884] = 4095;
        sArr[1885] = 6484;
        sArr[1886] = 24973;
        sArr[1887] = 8109;
        sArr[1888] = 9906;
        sArr[1889] = 19750;
        sArr[1890] = 32167;
        sArr[1891] = 30954;
        sArr[1892] = -15123;
        sArr[1893] = 6309;
        sArr[1894] = -8870;
        sArr[1895] = -13645;
        sArr[1896] = 32505;
        sArr[1897] = 20648;
        sArr[1898] = 23390;
        sArr[1899] = -21725;
        sArr[1900] = -12365;
        sArr[1901] = 28996;
        sArr[1902] = 2461;
        sArr[1903] = -28771;
        sArr[1904] = -2368;
        sArr[1905] = -4841;
        sArr[1906] = 5554;
        sArr[1907] = -22309;
        sArr[1908] = -21284;
        sArr[1909] = -28492;
        sArr[1910] = 1357;
        sArr[1911] = 27011;
        sArr[1912] = 15688;
        sArr[1913] = 9147;
        sArr[1914] = -11989;
        sArr[1915] = 18802;
        sArr[1916] = 15622;
        sArr[1917] = 19125;
        sArr[1918] = -32132;
        sArr[1919] = -31604;
        sArr[1920] = 23953;
        sArr[1921] = -30905;
        sArr[1922] = 32450;
        sArr[1923] = 7115;
        sArr[1924] = 10188;
        sArr[1925] = 11077;
        sArr[1926] = -31041;
        sArr[1927] = -5742;
        sArr[1928] = 30040;
        sArr[1929] = 27595;
        sArr[1930] = 14651;
        sArr[1931] = -32382;
        sArr[1932] = -25322;
        sArr[1933] = 12965;
        sArr[1934] = 31372;
        sArr[1935] = 1148;
        sArr[1936] = -25183;
        sArr[1937] = -8396;
        sArr[1938] = -14639;
        sArr[1939] = -14094;
        sArr[1940] = -17147;
        sArr[1941] = 18665;
        sArr[1942] = 5474;
        sArr[1943] = 11043;
        sArr[1944] = -2327;
        sArr[1945] = -10150;
        sArr[1946] = 9150;
        sArr[1947] = 10922;
        sArr[1948] = 30512;
        sArr[1949] = -11989;
        sArr[1950] = 20990;
        sArr[1951] = 32762;
        sArr[1952] = -225;
        sArr[1953] = 13497;
        sArr[1954] = 5464;
        sArr[1955] = 4413;
        sArr[1956] = 27966;
        sArr[1957] = -18198;
        sArr[1958] = -19159;
        sArr[1959] = 23268;
        sArr[1960] = -10582;
        sArr[1961] = 24661;
        sArr[1962] = -29810;
        sArr[1963] = 15061;
        sArr[1964] = -28829;
        sArr[1965] = 12564;
        sArr[1966] = -32307;
        sArr[1967] = 14317;
        sArr[1968] = -30992;
        sArr[1969] = 15590;
        sArr[1970] = -10905;
        sArr[1971] = 10538;
        sArr[1972] = -19155;
        sArr[1973] = -18203;
        sArr[1974] = -23296;
        sArr[1975] = -9501;
        sArr[1976] = -6471;
        sArr[1977] = -30612;
        sArr[1978] = 25436;
        sArr[1979] = -7389;
        sArr[1980] = -28741;
        sArr[1981] = -24110;
        sArr[1982] = -18003;
        sArr[1983] = -30775;
        sArr[1984] = 11969;
        sArr[1985] = -6907;
        sArr[1986] = -14986;
        sArr[1987] = 26873;
        sArr[1988] = -29436;
        sArr[1989] = -16164;
        sArr[1990] = 1393;
        sArr[1991] = 690;
        sArr[1992] = 24328;
        sArr[1993] = 2161;
        sArr[1994] = -23699;
        sArr[1995] = -13518;
        sArr[1996] = 10186;
        sArr[1997] = 4539;
        sArr[1998] = -26180;
        sArr[1999] = -462;
    }

    private static void mS_i4(short[] sArr) {
        sArr[2000] = -18633;
        sArr[2001] = -12947;
        sArr[2002] = -6936;
        sArr[2003] = -1682;
        sArr[2004] = -19087;
        sArr[2005] = -13995;
        sArr[2006] = 27982;
        sArr[2007] = 6913;
        sArr[2008] = -26794;
        sArr[2009] = 27143;
        sArr[2010] = 12969;
        sArr[2011] = -9344;
        sArr[2012] = -10492;
        sArr[2013] = 4395;
        sArr[2014] = 22626;
        sArr[2015] = -4600;
        sArr[2016] = 22303;
        sArr[2017] = 25989;
        sArr[2018] = -23264;
        sArr[2019] = 10555;
        sArr[2020] = -29366;
        sArr[2021] = 20874;
        sArr[2022] = -21213;
        sArr[2023] = -23792;
        sArr[2024] = 8037;
        sArr[2025] = -24042;
        sArr[2026] = 19130;
        sArr[2027] = 25487;
        sArr[2028] = 10003;
        sArr[2029] = 18716;
        sArr[2030] = -8079;
        sArr[2031] = -16891;
        sArr[2032] = 18416;
        sArr[2033] = -4684;
        sArr[2034] = -23505;
        sArr[2035] = -15834;
        sArr[2036] = 11833;
        sArr[2037] = -13795;
        sArr[2038] = 1174;
        sArr[2039] = 1007;
        sArr[2040] = -14411;
        sArr[2041] = 6438;
        sArr[2042] = -13686;
        sArr[2043] = -23585;
        sArr[2044] = 3683;
        sArr[2045] = -8052;
        sArr[2046] = 20801;
        sArr[2047] = -24843;
        sArr[2048] = -4098;
        sArr[2049] = 30114;
        sArr[2050] = 3135;
        sArr[2051] = 8726;
        sArr[2052] = -18903;
        sArr[2053] = -19923;
        sArr[2054] = -19293;
        sArr[2055] = 11093;
        sArr[2056] = 14107;
        sArr[2057] = -22066;
        sArr[2058] = -1282;
        sArr[2059] = 29509;
        sArr[2060] = 32471;
        sArr[2061] = -10000;
        sArr[2062] = 24655;
        sArr[2063] = -8611;
        sArr[2064] = -2204;
        sArr[2065] = 19802;
        sArr[2066] = 21717;
        sArr[2067] = -1634;
        sArr[2068] = 13727;
        sArr[2069] = 29119;
        sArr[2070] = -878;
        sArr[2071] = -27803;
        sArr[2072] = 28459;
        sArr[2073] = 4574;
        sArr[2074] = 6924;
        sArr[2075] = -27818;
        sArr[2076] = -26903;
        sArr[2077] = 30944;
        sArr[2078] = -1954;
        sArr[2079] = 30298;
        sArr[2080] = 22389;
        sArr[2081] = -27321;
        sArr[2082] = -4892;
        sArr[2083] = 31115;
        sArr[2084] = -2674;
        sArr[2085] = 22994;
        sArr[2086] = 21635;
        sArr[2087] = 9060;
        sArr[2088] = 20346;
        sArr[2089] = 26945;
        sArr[2090] = 23100;
        sArr[2091] = 25601;
        sArr[2092] = -18803;
        sArr[2093] = -14162;
        sArr[2094] = 6371;
        sArr[2095] = -28929;
        sArr[2096] = -22518;
        sArr[2097] = 1493;
        sArr[2098] = -17324;
        sArr[2099] = 16857;
        sArr[2100] = -25126;
        sArr[2101] = -26162;
        sArr[2102] = 1197;
        sArr[2103] = 9222;
        sArr[2104] = 8270;
        sArr[2105] = -11951;
        sArr[2106] = -1463;
        sArr[2107] = -15344;
        sArr[2108] = 7840;
        sArr[2109] = 26783;
        sArr[2110] = -28430;
        sArr[2111] = 28398;
        sArr[2112] = -30701;
        sArr[2113] = 11717;
        sArr[2114] = -27548;
        sArr[2115] = 10697;
        sArr[2116] = 11722;
        sArr[2117] = 4574;
        sArr[2118] = -2913;
        sArr[2119] = -3186;
        sArr[2120] = -18475;
        sArr[2121] = -9850;
        sArr[2122] = 23082;
        sArr[2123] = -11265;
        sArr[2124] = -18813;
        sArr[2125] = -3924;
        sArr[2126] = 2273;
        sArr[2127] = 7829;
        sArr[2128] = -10336;
        sArr[2129] = -510;
        sArr[2130] = -2910;
        sArr[2131] = -32329;
        sArr[2132] = -21040;
        sArr[2133] = -9718;
        sArr[2134] = 13475;
        sArr[2135] = 19358;
        sArr[2136] = 6116;
        sArr[2137] = 31127;
        sArr[2138] = -3529;
        sArr[2139] = 29710;
        sArr[2140] = 16022;
        sArr[2141] = 4253;
        sArr[2142] = 10480;
        sArr[2143] = 13956;
        sArr[2144] = -87;
        sArr[2145] = -27597;
        sArr[2146] = 17842;
        sArr[2147] = 2215;
        sArr[2148] = -6777;
        sArr[2149] = 18883;
        sArr[2150] = 25690;
        sArr[2151] = -29763;
        sArr[2152] = -30703;
        sArr[2153] = 2246;
        sArr[2154] = 11318;
        sArr[2155] = -3461;
        sArr[2156] = 12204;
        sArr[2157] = -5692;
        sArr[2158] = -15993;
        sArr[2159] = -12381;
        sArr[2160] = -360;
        sArr[2161] = 9298;
        sArr[2162] = 7633;
        sArr[2163] = -12074;
        sArr[2164] = 15479;
        sArr[2165] = -12210;
        sArr[2166] = 13771;
        sArr[2167] = 10892;
        sArr[2168] = -10317;
        sArr[2169] = -18146;
        sArr[2170] = 4758;
        sArr[2171] = -25637;
        sArr[2172] = -31123;
        sArr[2173] = -24468;
        sArr[2174] = 28991;
        sArr[2175] = 16187;
        sArr[2176] = 22521;
        sArr[2177] = -31345;
        sArr[2178] = -15312;
        sArr[2179] = 16915;
        sArr[2180] = -25068;
        sArr[2181] = -24043;
        sArr[2182] = 7275;
        sArr[2183] = 31780;
        sArr[2184] = 1922;
        sArr[2185] = -20173;
        sArr[2186] = 2663;
        sArr[2187] = 17324;
        sArr[2188] = 20028;
        sArr[2189] = -7227;
        sArr[2190] = -1237;
        sArr[2191] = 21799;
        sArr[2192] = -23486;
        sArr[2193] = 9876;
        sArr[2194] = 8241;
        sArr[2195] = -11688;
        sArr[2196] = 24155;
        sArr[2197] = -17865;
        sArr[2198] = 8142;
        sArr[2199] = 16433;
        sArr[2200] = 17607;
        sArr[2201] = -13768;
        sArr[2202] = -22100;
        sArr[2203] = 4337;
        sArr[2204] = 17797;
        sArr[2205] = -11466;
        sArr[2206] = -29701;
        sArr[2207] = -10729;
        sArr[2208] = 7442;
        sArr[2209] = 30404;
        sArr[2210] = 26433;
        sArr[2211] = 11080;
        sArr[2212] = 32589;
        sArr[2213] = 21191;
        sArr[2214] = 3904;
        sArr[2215] = 18689;
        sArr[2216] = -15145;
        sArr[2217] = -21944;
        sArr[2218] = 31162;
        sArr[2219] = -9985;
        sArr[2220] = 17814;
        sArr[2221] = 27430;
        sArr[2222] = -7158;
        sArr[2223] = 11782;
        sArr[2224] = 1307;
        sArr[2225] = -16713;
        sArr[2226] = -10413;
        sArr[2227] = -21703;
        sArr[2228] = -20670;
        sArr[2229] = -11562;
        sArr[2230] = 1837;
        sArr[2231] = -1776;
        sArr[2232] = 5350;
        sArr[2233] = -26023;
        sArr[2234] = -26229;
        sArr[2235] = 16592;
        sArr[2236] = 7528;
        sArr[2237] = 29463;
        sArr[2238] = -31782;
        sArr[2239] = 17910;
        sArr[2240] = -17171;
        sArr[2241] = 7909;
        sArr[2242] = 14180;
        sArr[2243] = -1239;
        sArr[2244] = 22322;
        sArr[2245] = 25318;
        sArr[2246] = 16157;
        sArr[2247] = -3872;
        sArr[2248] = -25418;
        sArr[2249] = 19051;
        sArr[2250] = 6555;
        sArr[2251] = -20256;
        sArr[2252] = -19080;
        sArr[2253] = -7417;
        sArr[2254] = 3049;
        sArr[2255] = 9705;
        sArr[2256] = 5372;
        sArr[2257] = -10526;
        sArr[2258] = 14195;
        sArr[2259] = -19688;
        sArr[2260] = -18655;
        sArr[2261] = -29967;
        sArr[2262] = 20238;
        sArr[2263] = 28911;
        sArr[2264] = 9413;
        sArr[2265] = 6766;
        sArr[2266] = -20118;
        sArr[2267] = 31023;
        sArr[2268] = 32201;
        sArr[2269] = 4976;
        sArr[2270] = 25529;
        sArr[2271] = -551;
        sArr[2272] = 5324;
        sArr[2273] = 24338;
        sArr[2274] = 14211;
        sArr[2275] = 23304;
        sArr[2276] = -6383;
        sArr[2277] = 14977;
        sArr[2278] = -6274;
        sArr[2279] = 28863;
        sArr[2280] = -8939;
        sArr[2281] = 6782;
        sArr[2282] = 6524;
        sArr[2283] = -3777;
        sArr[2284] = -27177;
        sArr[2285] = 21344;
        sArr[2286] = -5178;
        sArr[2287] = 19912;
        sArr[2288] = 5341;
        sArr[2289] = -16639;
        sArr[2290] = -26722;
        sArr[2291] = -5385;
        sArr[2292] = 24320;
        sArr[2293] = -11632;
        sArr[2294] = -28813;
        sArr[2295] = 22736;
        sArr[2296] = 21796;
        sArr[2297] = -3441;
        sArr[2298] = -32393;
        sArr[2299] = -14066;
        sArr[2300] = 1450;
        sArr[2301] = 21329;
        sArr[2302] = 29592;
        sArr[2303] = 30136;
        sArr[2304] = -11093;
        sArr[2305] = 28467;
        sArr[2306] = 6062;
        sArr[2307] = -5401;
        sArr[2308] = 30448;
        sArr[2309] = -7520;
        sArr[2310] = -18589;
        sArr[2311] = -10080;
        sArr[2312] = -2828;
        sArr[2313] = 19103;
        sArr[2314] = 6469;
        sArr[2315] = -3810;
        sArr[2316] = -6726;
        sArr[2317] = -25791;
        sArr[2318] = -11353;
        sArr[2319] = -8797;
        sArr[2320] = -23362;
        sArr[2321] = -26848;
        sArr[2322] = -10432;
        sArr[2323] = 19146;
        sArr[2324] = 5835;
        sArr[2325] = 2731;
        sArr[2326] = -8282;
        sArr[2327] = -12039;
        sArr[2328] = -25279;
        sArr[2329] = -17742;
        sArr[2330] = -32453;
        sArr[2331] = 14590;
        sArr[2332] = 11668;
        sArr[2333] = 21389;
        sArr[2334] = -13326;
        sArr[2335] = 24046;
        sArr[2336] = 7431;
        sArr[2337] = -2276;
        sArr[2338] = -18607;
        sArr[2339] = -25928;
        sArr[2340] = -326;
        sArr[2341] = -19778;
        sArr[2342] = -24681;
        sArr[2343] = 30966;
        sArr[2344] = 1294;
        sArr[2345] = -1345;
        sArr[2346] = 28939;
        sArr[2347] = 8400;
        sArr[2348] = 1380;
        sArr[2349] = -19587;
        sArr[2350] = -23614;
        sArr[2351] = -25120;
        sArr[2352] = -25385;
        sArr[2353] = -279;
        sArr[2354] = 1928;
        sArr[2355] = -1379;
        sArr[2356] = -31052;
        sArr[2357] = -5390;
        sArr[2358] = 24457;
        sArr[2359] = 22764;
        sArr[2360] = -23246;
        sArr[2361] = -1411;
        sArr[2362] = -18147;
        sArr[2363] = 10484;
        sArr[2364] = -8836;
        sArr[2365] = -3199;
        sArr[2366] = 7126;
        sArr[2367] = 17874;
        sArr[2368] = 13559;
        sArr[2369] = 28955;
        sArr[2370] = -18280;
        sArr[2371] = -6771;
        sArr[2372] = 14758;
        sArr[2373] = 25986;
        sArr[2374] = -7941;
        sArr[2375] = -20547;
        sArr[2376] = -1151;
        sArr[2377] = 9612;
        sArr[2378] = 30445;
        sArr[2379] = -4284;
        sArr[2380] = 21196;
        sArr[2381] = -23315;
        sArr[2382] = -11099;
        sArr[2383] = -11579;
        sArr[2384] = 7112;
        sArr[2385] = -30442;
        sArr[2386] = -20313;
        sArr[2387] = -7442;
        sArr[2388] = 12009;
        sArr[2389] = -31995;
        sArr[2390] = -20668;
        sArr[2391] = -3841;
        sArr[2392] = -19259;
        sArr[2393] = 25198;
        sArr[2394] = -13910;
        sArr[2395] = -8057;
        sArr[2396] = -27373;
        sArr[2397] = -11468;
        sArr[2398] = -3095;
        sArr[2399] = -4601;
        sArr[2400] = -2800;
        sArr[2401] = -254;
        sArr[2402] = -8321;
        sArr[2403] = 27356;
        sArr[2404] = -26919;
        sArr[2405] = -25835;
        sArr[2406] = 5939;
        sArr[2407] = 30990;
        sArr[2408] = 3282;
        sArr[2409] = -28034;
        sArr[2410] = -28232;
        sArr[2411] = 14487;
        sArr[2412] = 23846;
        sArr[2413] = 4901;
        sArr[2414] = 31736;
        sArr[2415] = -16907;
        sArr[2416] = 13593;
        sArr[2417] = -26893;
        sArr[2418] = -2158;
        sArr[2419] = 2767;
        sArr[2420] = 22332;
        sArr[2421] = -17640;
        sArr[2422] = -26855;
        sArr[2423] = -26288;
        sArr[2424] = 1431;
        sArr[2425] = -23550;
        sArr[2426] = -3846;
        sArr[2427] = -17983;
        sArr[2428] = 21737;
        sArr[2429] = 776;
        sArr[2430] = -15813;
        sArr[2431] = -15273;
        sArr[2432] = 7518;
        sArr[2433] = -6250;
        sArr[2434] = 28437;
        sArr[2435] = 11162;
        sArr[2436] = -8399;
        sArr[2437] = 807;
        sArr[2438] = -28922;
        sArr[2439] = 8545;
        sArr[2440] = -29273;
        sArr[2441] = 7188;
        sArr[2442] = 267;
        sArr[2443] = -7726;
        sArr[2444] = -29448;
        sArr[2445] = -13576;
        sArr[2446] = 587;
        sArr[2447] = 19527;
        sArr[2448] = 19821;
        sArr[2449] = 10118;
        sArr[2450] = 1829;
        sArr[2451] = 906;
        sArr[2452] = -16605;
        sArr[2453] = -29896;
        sArr[2454] = -22794;
        sArr[2455] = 28977;
        sArr[2456] = 13686;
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
