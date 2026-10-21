package org.microemu.applet;

import emu.bj;
import emu.bk;
import emu.bl;
import emu.cK968;
import java.applet.Applet;
import java.awt.BorderLayout;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Locale;
import java.util.Vector;
import javax.microedition.midlet.MIDlet;
import javax.swing.Timer;
import org.microemu.EmulatorContext;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;
import org.microemu.app.launcher.Launcher;
import org.microemu.app.ui.swing.SwingDeviceComponent;
import org.microemu.app.util.MIDletResourceLoader;
import org.microemu.app.util.MIDletSystemProperties;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.j2se.J2SEDevice;
import org.microemu.device.ui.EventDispatcher;
import org.microemu.log.Logger;
import org.microemu.util.JadMidletEntry;
import org.microemu.util.JadProperties;
import org.microemu.util.MemoryRecordStoreManager;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/applet/Main.class */
public class Main extends Applet implements MicroEmulator {
    public /* synthetic */ RecordStoreManager b;
    public static /* synthetic */ Class h;
    public /* synthetic */ String e;
    public static /* synthetic */ Class g;
    private static short[] fD = new short[521];
    public /* synthetic */ MIDlet a = null;
    public /* synthetic */ JadProperties c = new JadProperties();
    public /* synthetic */ SwingDeviceComponent d = new SwingDeviceComponent();
    public /* synthetic */ EmulatorContext f = new bj(this);

    @Override // org.microemu.MicroEmulator
    public boolean platformRequest(String lIIlIIlIlIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.f.platformRequest(lIIlIIlIlIIlIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.MicroEmulator
    public Launcher getLauncher() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return null;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    public void init() {
        Class clsA;
        Class clsA2;
        Object lIIlIIllIIIIIIl;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.a == null) {
            MIDletSystemProperties.applyToJavaSystemProperties = ((cK968.K[11] + 249) ^ 885) - 790947335;
            MIDletBridge.setMicroEmulator(this);
            URL codeBase = getCodeBase();
            if (codeBase != null) {
                this.e = codeBase.getHost();
            }
            this.b = new MemoryRecordStoreManager();
            setLayout(new BorderLayout());
            add(this.d, mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688618, cK968.K[14] - 586605690));
            String lIIlIIllIIIIIlI = getParameter(mS(cK968.K[5] - 1168746785, cK968.K[4] - 903688160, cK968.K[7] ^ 249644205));
            if (lIIlIIllIIIIIlI == null) {
                Object j2SEDevice = new J2SEDevice();
                lIIlIIllIIIIIIl = j2SEDevice;
                DeviceFactory.setDevice((Device) j2SEDevice);
                try {
                    ((DeviceImpl) lIIlIIllIIIIIIl).init(this.f);
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (IOException lIIlIIllIIlIllI) {
                    throw new RuntimeException(lIIlIIllIIlIllI);
                }
            } else {
                try {
                    Object obj = (DeviceImpl) Class.forName(lIIlIIllIIIIIlI).newInstance();
                    lIIlIIllIIIIIIl = obj;
                    DeviceFactory.setDevice((Device) obj);
                    ((DeviceImpl) lIIlIIllIIIIIIl).init(this.f);
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (IOException | InstantiationException lIIlIIllIIIllIl) {
                    Logger.error((Throwable) lIIlIIllIIIllIl);
                    return;
                } catch (ClassNotFoundException lIIlIIllIIlIIII) {
                    try {
                        EmulatorContext emulatorContext = this.f;
                        if (g == null) {
                            clsA = a(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414147, ((cK968.K[6] + 244) ^ 242) - 368121890, ((cK968.K[6] + 388) ^ 247) - 368078507));
                            g = clsA;
                            int i4 = cK968.K[1];
                            if (((i4 * (i4 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            clsA = g;
                        }
                        ClassLoader classLoader = clsA.getClassLoader();
                        if (h == null) {
                            clsA2 = a(mS((-1518186655) + cK968.K[9], cK968.K[3] ^ 954838626, cK968.K[13] - 570418898));
                            h = clsA2;
                            int i5 = cK968.K[1];
                            if (((i5 * (i5 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            clsA2 = h;
                        }
                        Object objCreate = DeviceImpl.create(emulatorContext, classLoader, lIIlIIllIIIIIlI, clsA2);
                        lIIlIIllIIIIIIl = objCreate;
                        DeviceFactory.setDevice((Device) objCreate);
                        int i6 = cK968.K[1];
                        if (((i6 * (i6 + 1)) & 1) != 0) {
                            throw null;
                        }
                        int i7 = cK968.K[1];
                        if (((i7 * (i7 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (IOException e) {
                        Logger.error((Throwable) lIIlIIllIIlIIII);
                        return;
                    } catch (Throwable lIIlIIllIIlIIIl) {
                        throw new RuntimeException(lIIlIIllIIlIIIl);
                    }
                } catch (IllegalAccessException lIIlIIllIIIlllI) {
                    Logger.error((Throwable) lIIlIIllIIIlllI);
                    return;
                }
            }
            this.d.init();
            this.c.clear();
            try {
                URL lIIlIIllIIIllII = getClass().getClassLoader().getResource(mS(((cK968.K[2] + 714) ^ 165) - 1318589200, cK968.K[12] ^ 1055413674, cK968.K[9] - 1518144900));
                if (lIIlIIllIIIllII != null) {
                    this.c.read(lIIlIIllIIIllII.openStream());
                    if (this.c.getProperty(mS(((cK968.K[9] ^ 808) + 936) ^ 1518188488, ((cK968.K[0] + 194) ^ 441) - 1240755546, (-570421415) + cK968.K[13])) == null) {
                        this.c.clear();
                    }
                }
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (IOException lIIlIIllIIIlIll) {
                Logger.error((Throwable) lIIlIIllIIIlIll);
            }
            String lIIlIIllIIIIIII = null;
            String lIIlIIllIIIIIlI2 = getParameter(mS(cK968.K[6] ^ 368121778, ((cK968.K[15] ^ 262) + 4) ^ 503729716, ((cK968.K[7] ^ 553) + 602) ^ 249649113));
            if (lIIlIIllIIIIIlI2 != null) {
                InputStream lIIlIIllIIIlIIl = null;
                try {
                    lIIlIIllIIIlIIl = new URL(getCodeBase(), lIIlIIllIIIIIlI2).openStream();
                    this.c.read(lIIlIIllIIIlIIl);
                    Vector lIIlIIllIIIlIlI = this.c.getMidletEntries();
                    if (lIIlIIllIIIlIlI.size() > 0) {
                        lIIlIIllIIIIIII = ((JadMidletEntry) lIIlIIllIIIlIlI.elementAt(((cK968.K[15] ^ 799) + 720) ^ 503729914)).getClassName();
                    }
                    if (lIIlIIllIIIlIIl != null) {
                        try {
                            lIIlIIllIIIlIIl.close();
                            int i9 = cK968.K[1];
                            if (((i9 * (i9 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } catch (IOException e2) {
                            int i10 = cK968.K[1];
                            if (((i10 * (i10 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                } catch (IOException e3) {
                    if (lIIlIIllIIIlIIl != null) {
                        try {
                            lIIlIIllIIIlIIl.close();
                            int i11 = cK968.K[1];
                            if (((i11 * (i11 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } catch (IOException e4) {
                            int i12 = cK968.K[1];
                            if (((i12 * (i12 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                } catch (Throwable th) {
                    if (lIIlIIllIIIlIIl != null) {
                        try {
                            lIIlIIllIIIlIIl.close();
                            int i13 = cK968.K[1];
                            if (((i13 * (i13 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } catch (IOException e5) {
                        }
                    }
                    throw th;
                }
            }
            if (lIIlIIllIIIIIII == null) {
                String parameter = getParameter(mS(((cK968.K[10] ^ 391) + 502) ^ 221372116, ((cK968.K[5] ^ 574) + 734) ^ 1168748017, cK968.K[7] ^ 249645666));
                lIIlIIllIIIIIII = parameter;
                if (parameter == null) {
                    Logger.debug(mS(((cK968.K[7] + 201) ^ 595) - 249686950, cK968.K[13] - 570463747, ((cK968.K[2] + 110) ^ 745) - 1318541536));
                    int i14 = cK968.K[1];
                    if (((i14 * (i14 + 1)) & 1) != 0) {
                        throw null;
                    }
                    return;
                }
            }
            String lIIlIIllIIIIlIl = getParameter(mS(((cK968.K[7] ^ 748) + 697) ^ 249688769, cK968.K[3] ^ 954838599, ((cK968.K[2] + 230) ^ 977) - 1318540758));
            if (lIIlIIllIIIIlIl != null) {
                try {
                    EventDispatcher.maxFps = Integer.parseInt(lIIlIIllIIIIlIl);
                    int i15 = cK968.K[1];
                    if (((i15 * (i15 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (NumberFormatException e6) {
                }
            }
            MIDletResourceLoader.classLoader = getClass().getClassLoader();
            try {
                Class<?> cls = Class.forName(lIIlIIllIIIIIII);
                int i16 = cK968.K[1];
                if (((i16 * (i16 + 1)) & 1) != 0) {
                    throw null;
                }
                try {
                    this.a = (MIDlet) cls.newInstance();
                    int i17 = cK968.K[1];
                    if (((i17 * (i17 + 1)) & 1) != 0) {
                        throw null;
                    }
                    if (!((DeviceDisplayImpl) ((DeviceImpl) lIIlIIllIIIIIIl).getDeviceDisplay()).isResizable()) {
                        resize(((DeviceImpl) lIIlIIllIIIIIIl).getNormalImage().getWidth(), ((DeviceImpl) lIIlIIllIIIIIIl).getNormalImage().getHeight());
                        return;
                    }
                    resize(((DeviceImpl) lIIlIIllIIIIIIl).getDeviceDisplay().getFullWidth(), ((DeviceImpl) lIIlIIllIIIIIIl).getDeviceDisplay().getFullHeight());
                    int i18 = cK968.K[1];
                    if (((i18 * (i18 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Exception lIIlIIllIIIIllI) {
                    Logger.error(mS(cK968.K[9] ^ 1518186601, ((cK968.K[5] ^ 247) + 229) ^ 1168747175, ((cK968.K[14] + 653) ^ 333) - 586603852) + cls + mS(((cK968.K[12] + 434) ^ 403) - 1055413830, cK968.K[7] - 249687408, cK968.K[4] - 903639230), lIIlIIllIIIIllI);
                }
            } catch (ClassNotFoundException e7) {
                Logger.error(mS(((cK968.K[7] + 871) ^ 141) - 249688024, ((cK968.K[10] ^ 984) + 912) ^ 221372964, (-1168698318) + cK968.K[5]) + lIIlIIllIIIIIII + mS(cK968.K[9] - 1518186534, ((cK968.K[5] ^ 598) + 452) ^ 1168747832, cK968.K[12] ^ 1055451798));
            }
        }
    }

    public String getAppletInfo() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return mS(((cK968.K[11] + 249) ^ 885) - 790947147, cK968.K[4] ^ 903688147, ((cK968.K[4] + 520) ^ 94) - 903641621);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    public void start() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.d.requestFocus();
        new bk(this, mS(((cK968.K[11] + 249) ^ 885) - 790947094, cK968.K[4] ^ 903688168, ((cK968.K[4] + 520) ^ 94) - 903652945)).start();
        Timer timer = new Timer(cK968.K[14] - 586647940, new bl(this));
        timer.setRepeats((boolean) (cK968.K[5] - 1168746791));
        timer.start();
    }

    public String[][] getParameterInfo() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String[][] strArr = new String[((cK968.K[11] + 249) ^ 885) - 790947334][];
        int i2 = cK968.K[4] ^ 903688166;
        String[] strArr2 = new String[((cK968.K[4] + 520) ^ 94) - 903688621];
        strArr2[cK968.K[14] - 586648940] = mS(cK968.K[5] - 1168746686, cK968.K[4] - 903688160, cK968.K[7] ^ 249645666);
        strArr2[((cK968.K[12] ^ 401) + 864) ^ 1055414158] = mS(((cK968.K[6] + 244) ^ 242) - 368121659, ((cK968.K[6] + 388) ^ 247) - 368122270, (-1518150181) + cK968.K[9]);
        strArr2[cK968.K[3] ^ 954838595] = mS(cK968.K[13] - 570463503, ((cK968.K[2] + 714) ^ 165) - 1318589224, cK968.K[12] ^ 1055447027);
        strArr[i2] = strArr2;
        return strArr;
    }

    @Override // org.microemu.MicroEmulator
    public InputStream getResourceAsStream(String lIIlIIlIlIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.f.getResourceAsStream(lIIlIIlIlIlIIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static SwingDeviceComponent a(Main lIIlIIlIlIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIlIIlIlIIIIII.d;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.MicroEmulator
    public void destroyMIDletContext(MIDletContext mIDletContext) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    static {
        mS_i0(fD);
        mS_i1(fD);
    }

    @Override // org.microemu.MicroEmulator
    public int checkPermission(String str) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.MicroEmulator
    public void notifyDestroyed(MIDletContext mIDletContext) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public static Class a(String lIIlIIlIIlllIlI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lIIlIIlIIlllIlI);
        } catch (ClassNotFoundException lIIlIIlIIllllII) {
            throw new NoClassDefFoundError().initCause(lIIlIIlIIllllII);
        }
    }

    public static MIDlet b(Main lIIlIIlIIllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIlIIlIIllIlll.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public void destroy() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            MIDletBridge.getMIDletAccess(this.a).destroyApp(((cK968.K[11] + 249) ^ 885) - 790947334);
        }
    }

    public Main() {
        this.d.addKeyListener(this.d);
    }

    @Override // org.microemu.MicroEmulator
    public String getAppProperty(String lIIlIIlIllIIIll) {
        String lIIlIIlIllIIIll2;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIlIIlIllIIIll.equals(mS(((cK968.K[11] + 249) ^ 885) - 790947016, cK968.K[4] ^ 903688160, ((cK968.K[4] + 520) ^ 94) - 903654307))) {
            return mS(cK968.K[14] - 586648615, cK968.K[5] - 1168746788, cK968.K[4] - 903653428);
        }
        if (lIIlIIlIllIIIll.equals(mS(cK968.K[7] ^ 249687093, ((cK968.K[12] ^ 401) + 864) ^ 1055414170, ((cK968.K[6] + 244) ^ 242) - 368082883))) {
            lIIlIIlIllIIIll2 = mS(((cK968.K[6] + 388) ^ 247) - 368121938, (-1518186678) + cK968.K[9], cK968.K[3] ^ 954807721);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (lIIlIIlIllIIIll.equals(mS(cK968.K[13] - 570463413, ((cK968.K[2] + 714) ^ 165) - 1318589250, cK968.K[12] ^ 1055443167))) {
            lIIlIIlIllIIIll2 = mS(cK968.K[9] - 1518186308, ((cK968.K[9] ^ 808) + 936) ^ 1518188443, ((cK968.K[0] + 194) ^ 441) - 1240714738);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (lIIlIIlIllIIIll.equals(mS((-570463384) + cK968.K[13], cK968.K[6] ^ 368121806, ((cK968.K[15] ^ 262) + 4) ^ 503766214))) {
            lIIlIIlIllIIIll2 = mS(((cK968.K[7] ^ 553) + 602) ^ 249688079, ((cK968.K[15] ^ 799) + 720) ^ 503729906, ((cK968.K[10] ^ 391) + 502) ^ 221334240);
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (lIIlIIlIllIIIll.equals(mS(((cK968.K[5] ^ 574) + 734) ^ 1168747614, cK968.K[7] ^ 249687406, ((cK968.K[7] + 201) ^ 595) - 249648575))) {
            lIIlIIlIllIIIll2 = Locale.getDefault().getLanguage();
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (lIIlIIlIllIIIll.equals(mS(cK968.K[13] - 570463331, ((cK968.K[2] + 110) ^ 745) - 1318589290, ((cK968.K[7] ^ 748) + 697) ^ 249633649))) {
            lIIlIIlIllIIIll2 = System.getProperty(mS(cK968.K[3] ^ 954838928, ((cK968.K[2] + 230) ^ 977) - 1318588882, ((cK968.K[7] + 871) ^ 141) - 249627581));
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (lIIlIIlIllIIIll.equals(mS(((cK968.K[10] ^ 984) + 912) ^ 221373430, (-1168746776) + cK968.K[5], cK968.K[9] - 1518125584))) {
            lIIlIIlIllIIIll2 = mS(((cK968.K[5] ^ 598) + 452) ^ 1168747736, cK968.K[12] ^ 1055413690, cK968.K[9] ^ 1518165966);
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (lIIlIIlIllIIIll.equals(mS(((cK968.K[5] ^ 247) + 229) ^ 1168747332, ((cK968.K[14] + 653) ^ 333) - 586649244, ((cK968.K[12] + 434) ^ 403) - 1055356358))) {
            lIIlIIlIllIIIll2 = this.e;
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (getParameter(lIIlIIlIllIIIll) != null) {
            lIIlIIlIllIIIll2 = getParameter(lIIlIIlIllIIIll);
            int i9 = cK968.K[1];
            if (((i9 * (i9 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIIlIIlIllIIIll2 = this.c.getProperty(lIIlIIlIllIIIll);
        }
        return lIIlIIlIllIIIll2;
    }

    @Override // org.microemu.MicroEmulator
    public RecordStoreManager getRecordStoreManager() {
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

    public void stop() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            MIDletBridge.getMIDletAccess(this.a).pauseApp();
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 24101;
        sArr[1] = -930;
        sArr[2] = -18979;
        sArr[3] = -12190;
        sArr[4] = 27755;
        sArr[5] = -16313;
        sArr[6] = 1523;
        sArr[7] = -17868;
        sArr[8] = 22154;
        sArr[9] = 14587;
        sArr[10] = 31727;
        sArr[11] = -17740;
        sArr[12] = -20490;
        sArr[13] = 29175;
        sArr[14] = 18764;
        sArr[15] = -10422;
        sArr[16] = -16781;
        sArr[17] = -4986;
        sArr[18] = -20955;
        sArr[19] = 28810;
        sArr[20] = -21469;
        sArr[21] = -14281;
        sArr[22] = 7670;
        sArr[23] = -30159;
        sArr[24] = 9845;
        sArr[25] = -22238;
        sArr[26] = 13274;
        sArr[27] = -7519;
        sArr[28] = 14281;
        sArr[29] = 18920;
        sArr[30] = 20763;
        sArr[31] = 22329;
        sArr[32] = 15933;
        sArr[33] = 11446;
        sArr[34] = 32309;
        sArr[35] = 4218;
        sArr[36] = 9222;
        sArr[37] = -14274;
        sArr[38] = -14885;
        sArr[39] = -13762;
        sArr[40] = -18798;
        sArr[41] = 4411;
        sArr[42] = 9143;
        sArr[43] = 27388;
        sArr[44] = -22740;
        sArr[45] = -3779;
        sArr[46] = 4614;
        sArr[47] = 6182;
        sArr[48] = -20709;
        sArr[49] = 31967;
        sArr[50] = -27301;
        sArr[51] = 18772;
        sArr[52] = -27403;
        sArr[53] = -16179;
        sArr[54] = 21840;
        sArr[55] = 19213;
        sArr[56] = 3809;
        sArr[57] = 18506;
        sArr[58] = 9140;
        sArr[59] = 21259;
        sArr[60] = 12093;
        sArr[61] = 2349;
        sArr[62] = 27155;
        sArr[63] = -22506;
        sArr[64] = 30507;
        sArr[65] = -817;
        sArr[66] = 5483;
        sArr[67] = -14012;
        sArr[68] = 5349;
        sArr[69] = 16605;
        sArr[70] = -10944;
        sArr[71] = 31344;
        sArr[72] = 20040;
        sArr[73] = 20665;
        sArr[74] = -5093;
        sArr[75] = 31347;
        sArr[76] = 28658;
        sArr[77] = 16891;
        sArr[78] = -28252;
        sArr[79] = 28505;
        sArr[80] = 3661;
        sArr[81] = -939;
        sArr[82] = -27178;
        sArr[83] = -10103;
        sArr[84] = -27492;
        sArr[85] = -26438;
        sArr[86] = -16913;
        sArr[87] = 12864;
        sArr[88] = -27115;
        sArr[89] = 6345;
        sArr[90] = 21483;
        sArr[91] = 25098;
        sArr[92] = 1936;
        sArr[93] = 27065;
        sArr[94] = -22163;
        sArr[95] = 10121;
        sArr[96] = -4460;
        sArr[97] = -23432;
        sArr[98] = -16876;
        sArr[99] = -32702;
        sArr[100] = 9301;
        sArr[101] = 24729;
        sArr[102] = 19854;
        sArr[103] = 21097;
        sArr[104] = 7727;
        sArr[105] = -30531;
        sArr[106] = -17443;
        sArr[107] = 564;
        sArr[108] = 30652;
        sArr[109] = 2499;
        sArr[110] = 4502;
        sArr[111] = -2129;
        sArr[112] = 26307;
        sArr[113] = -25367;
        sArr[114] = 13700;
        sArr[115] = -1827;
        sArr[116] = -6936;
        sArr[117] = -18210;
        sArr[118] = -575;
        sArr[119] = 21174;
        sArr[120] = 22282;
        sArr[121] = -14219;
        sArr[122] = -23717;
        sArr[123] = 15092;
        sArr[124] = 12176;
        sArr[125] = 20895;
        sArr[126] = -32282;
        sArr[127] = -98;
        sArr[128] = 1683;
        sArr[129] = 13591;
        sArr[130] = -23148;
        sArr[131] = 22733;
        sArr[132] = -2858;
        sArr[133] = 30958;
        sArr[134] = -29263;
        sArr[135] = -1404;
        sArr[136] = 1754;
        sArr[137] = 6277;
        sArr[138] = -19667;
        sArr[139] = -5440;
        sArr[140] = -16548;
        sArr[141] = 363;
        sArr[142] = 25010;
        sArr[143] = 2002;
        sArr[144] = 28359;
        sArr[145] = -29454;
        sArr[146] = -29330;
        sArr[147] = -16201;
        sArr[148] = -2888;
        sArr[149] = -5928;
        sArr[150] = -23149;
        sArr[151] = 29416;
        sArr[152] = 14124;
        sArr[153] = -10121;
        sArr[154] = -3289;
        sArr[155] = -27922;
        sArr[156] = -30848;
        sArr[157] = -18104;
        sArr[158] = 12704;
        sArr[159] = -10342;
        sArr[160] = -8507;
        sArr[161] = 7448;
        sArr[162] = 30133;
        sArr[163] = -18212;
        sArr[164] = 16345;
        sArr[165] = 9035;
        sArr[166] = 16073;
        sArr[167] = 4484;
        sArr[168] = -6838;
        sArr[169] = 25525;
        sArr[170] = 23395;
        sArr[171] = -1351;
        sArr[172] = -18627;
        sArr[173] = -24220;
        sArr[174] = 14875;
        sArr[175] = 6187;
        sArr[176] = -14530;
        sArr[177] = 7398;
        sArr[178] = 13593;
        sArr[179] = -18193;
        sArr[180] = 25858;
        sArr[181] = -26362;
        sArr[182] = 19807;
        sArr[183] = 21312;
        sArr[184] = 3846;
        sArr[185] = 119;
        sArr[186] = -5261;
        sArr[187] = 29382;
        sArr[188] = -28909;
        sArr[189] = 24859;
        sArr[190] = 2544;
        sArr[191] = 4076;
        sArr[192] = 18135;
        sArr[193] = 15643;
        sArr[194] = -4712;
        sArr[195] = -16114;
        sArr[196] = -6984;
        sArr[197] = -20324;
        sArr[198] = -17003;
        sArr[199] = 4822;
        sArr[200] = -14563;
        sArr[201] = 141;
        sArr[202] = -15503;
        sArr[203] = -13498;
        sArr[204] = -22686;
        sArr[205] = 2443;
        sArr[206] = 20928;
        sArr[207] = 32732;
        sArr[208] = -4379;
        sArr[209] = 15628;
        sArr[210] = 26023;
        sArr[211] = -32515;
        sArr[212] = -29528;
        sArr[213] = 26796;
        sArr[214] = -10875;
        sArr[215] = 31462;
        sArr[216] = -16599;
        sArr[217] = -5984;
        sArr[218] = -1153;
        sArr[219] = 9045;
        sArr[220] = -16523;
        sArr[221] = -30340;
        sArr[222] = -32305;
        sArr[223] = 14283;
        sArr[224] = 28402;
        sArr[225] = 19769;
        sArr[226] = -14919;
        sArr[227] = -12050;
        sArr[228] = -29537;
        sArr[229] = -12101;
        sArr[230] = -17038;
        sArr[231] = 29365;
        sArr[232] = 16123;
        sArr[233] = -24402;
        sArr[234] = 13134;
        sArr[235] = -13533;
        sArr[236] = -20665;
        sArr[237] = 14698;
        sArr[238] = -22111;
        sArr[239] = 28605;
        sArr[240] = 26306;
        sArr[241] = -12989;
        sArr[242] = -802;
        sArr[243] = -16057;
        sArr[244] = -19128;
        sArr[245] = -14008;
        sArr[246] = -10973;
        sArr[247] = -9385;
        sArr[248] = -12388;
        sArr[249] = 487;
        sArr[250] = -17769;
        sArr[251] = -3234;
        sArr[252] = -2318;
        sArr[253] = 18697;
        sArr[254] = 24656;
        sArr[255] = 13839;
        sArr[256] = 30500;
        sArr[257] = -25208;
        sArr[258] = -732;
        sArr[259] = -3779;
        sArr[260] = 23878;
        sArr[261] = -1664;
        sArr[262] = 1313;
        sArr[263] = 15124;
        sArr[264] = 14186;
        sArr[265] = 8725;
        sArr[266] = 701;
        sArr[267] = 23510;
        sArr[268] = 3696;
        sArr[269] = 28799;
        sArr[270] = 28998;
        sArr[271] = -2306;
        sArr[272] = 8048;
        sArr[273] = 32023;
        sArr[274] = 13496;
        sArr[275] = 22925;
        sArr[276] = 5535;
        sArr[277] = 12701;
        sArr[278] = -17166;
        sArr[279] = -17460;
        sArr[280] = -26822;
        sArr[281] = -26197;
        sArr[282] = 6929;
        sArr[283] = -15516;
        sArr[284] = -24860;
        sArr[285] = -3859;
        sArr[286] = 197;
        sArr[287] = -14667;
        sArr[288] = 16192;
        sArr[289] = -12984;
        sArr[290] = -27453;
        sArr[291] = -20100;
        sArr[292] = -10867;
        sArr[293] = -30289;
        sArr[294] = 7398;
        sArr[295] = -1124;
        sArr[296] = 32521;
        sArr[297] = -3652;
        sArr[298] = 732;
        sArr[299] = 23349;
        sArr[300] = 20151;
        sArr[301] = 12510;
        sArr[302] = 12437;
        sArr[303] = -16731;
        sArr[304] = -24750;
        sArr[305] = 15670;
        sArr[306] = 21715;
        sArr[307] = -16020;
        sArr[308] = 32127;
        sArr[309] = 4541;
        sArr[310] = -27432;
        sArr[311] = -21589;
        sArr[312] = -24807;
        sArr[313] = 12748;
        sArr[314] = -17684;
        sArr[315] = -23741;
        sArr[316] = 28359;
        sArr[317] = 12494;
        sArr[318] = -5982;
        sArr[319] = -12726;
        sArr[320] = 14175;
        sArr[321] = -31419;
        sArr[322] = 29920;
        sArr[323] = 27001;
        sArr[324] = -10870;
        sArr[325] = 24951;
        sArr[326] = 1168;
        sArr[327] = -3215;
        sArr[328] = 18403;
        sArr[329] = -7858;
        sArr[330] = -19898;
        sArr[331] = -1011;
        sArr[332] = 5789;
        sArr[333] = 16572;
        sArr[334] = -14097;
        sArr[335] = 26379;
        sArr[336] = 4008;
        sArr[337] = 26082;
        sArr[338] = 21601;
        sArr[339] = 6630;
        sArr[340] = 7653;
        sArr[341] = -5669;
        sArr[342] = -29510;
        sArr[343] = -23531;
        sArr[344] = 4083;
        sArr[345] = 6494;
        sArr[346] = 21078;
        sArr[347] = 31773;
        sArr[348] = -31059;
        sArr[349] = -12179;
        sArr[350] = 4245;
        sArr[351] = -31051;
        sArr[352] = 28584;
        sArr[353] = 1582;
        sArr[354] = 29872;
        sArr[355] = 29154;
        sArr[356] = -27147;
        sArr[357] = 22957;
        sArr[358] = 21607;
        sArr[359] = -17510;
        sArr[360] = 2032;
        sArr[361] = 27043;
        sArr[362] = 25090;
        sArr[363] = -31783;
        sArr[364] = 5724;
        sArr[365] = -26491;
        sArr[366] = -3910;
        sArr[367] = 26326;
        sArr[368] = 12257;
        sArr[369] = -14781;
        sArr[370] = 11384;
        sArr[371] = -32369;
        sArr[372] = -2654;
        sArr[373] = -1562;
        sArr[374] = 31869;
        sArr[375] = -13344;
        sArr[376] = -24538;
        sArr[377] = -3625;
        sArr[378] = -17901;
        sArr[379] = 1000;
        sArr[380] = -4500;
        sArr[381] = -24459;
        sArr[382] = -28470;
        sArr[383] = 24192;
        sArr[384] = 4011;
        sArr[385] = -2561;
        sArr[386] = 17564;
        sArr[387] = 6592;
        sArr[388] = -11073;
        sArr[389] = 8343;
        sArr[390] = 17944;
        sArr[391] = 3071;
        sArr[392] = 24517;
        sArr[393] = 31030;
        sArr[394] = -7526;
        sArr[395] = -9233;
        sArr[396] = -16781;
        sArr[397] = -32644;
        sArr[398] = 31057;
        sArr[399] = 18149;
        sArr[400] = -8240;
        sArr[401] = 7634;
        sArr[402] = 1103;
        sArr[403] = 20996;
        sArr[404] = 3609;
        sArr[405] = 23101;
        sArr[406] = -15242;
        sArr[407] = -11313;
        sArr[408] = -8299;
        sArr[409] = -9913;
        sArr[410] = 23143;
        sArr[411] = -19522;
        sArr[412] = 7750;
        sArr[413] = -32659;
        sArr[414] = -1760;
        sArr[415] = 7892;
        sArr[416] = 26585;
        sArr[417] = -21062;
        sArr[418] = -15307;
        sArr[419] = -3602;
        sArr[420] = -513;
        sArr[421] = -26078;
        sArr[422] = -5031;
        sArr[423] = 9232;
        sArr[424] = -22554;
        sArr[425] = -16073;
        sArr[426] = -7577;
        sArr[427] = 29614;
        sArr[428] = -446;
        sArr[429] = 4153;
        sArr[430] = -16096;
        sArr[431] = 3856;
        sArr[432] = -6091;
        sArr[433] = -29277;
        sArr[434] = 25662;
        sArr[435] = 4583;
        sArr[436] = 7656;
        sArr[437] = 6698;
        sArr[438] = -29629;
        sArr[439] = -11274;
        sArr[440] = -18372;
        sArr[441] = 8519;
        sArr[442] = 18999;
        sArr[443] = -15362;
        sArr[444] = 17895;
        sArr[445] = 25606;
        sArr[446] = -19651;
        sArr[447] = -675;
        sArr[448] = 5218;
        sArr[449] = -14696;
        sArr[450] = -12269;
        sArr[451] = -7556;
        sArr[452] = 3629;
        sArr[453] = -7643;
        sArr[454] = 22536;
        sArr[455] = 6243;
        sArr[456] = -25429;
        sArr[457] = 17172;
        sArr[458] = 6668;
        sArr[459] = -20269;
        sArr[460] = -10761;
        sArr[461] = -29706;
        sArr[462] = 25421;
        sArr[463] = -25267;
        sArr[464] = -11150;
        sArr[465] = 3708;
        sArr[466] = 22521;
        sArr[467] = 14896;
        sArr[468] = 22075;
        sArr[469] = 2645;
        sArr[470] = -18408;
        sArr[471] = -22447;
        sArr[472] = -23385;
        sArr[473] = 17128;
        sArr[474] = 14740;
        sArr[475] = -28567;
        sArr[476] = -29179;
        sArr[477] = -15370;
        sArr[478] = -27875;
        sArr[479] = 29977;
        sArr[480] = 17454;
        sArr[481] = 20104;
        sArr[482] = 18471;
        sArr[483] = 21068;
        sArr[484] = 13909;
        sArr[485] = -3439;
        sArr[486] = -28734;
        sArr[487] = -20445;
        sArr[488] = 23673;
        sArr[489] = -9684;
        sArr[490] = 22940;
        sArr[491] = -12061;
        sArr[492] = 32123;
        sArr[493] = 13259;
        sArr[494] = -27874;
        sArr[495] = 23834;
        sArr[496] = -21441;
        sArr[497] = -8687;
        sArr[498] = -4208;
        sArr[499] = -13675;
    }

    private static void mS_i1(short[] sArr) {
        sArr[500] = 30366;
        sArr[501] = -30086;
        sArr[502] = 20465;
        sArr[503] = 14516;
        sArr[504] = -29558;
        sArr[505] = -15721;
        sArr[506] = -22011;
        sArr[507] = 18508;
        sArr[508] = 32228;
        sArr[509] = 23515;
        sArr[510] = 31678;
        sArr[511] = 19898;
        sArr[512] = -4913;
        sArr[513] = 9729;
        sArr[514] = 18336;
        sArr[515] = 31365;
        sArr[516] = 5772;
        sArr[517] = 12938;
        sArr[518] = -24607;
        sArr[519] = 18628;
        sArr[520] = 1178;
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
