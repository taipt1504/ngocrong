package org.microemu;

import emu.cK968;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;
import javax.microedition.lcdui.game.GameCanvas;
import javax.microedition.media.Player;
import javax.microedition.midlet.MIDlet;
import org.microemu.app.launcher.Launcher;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/MIDletBridge.class */
public class MIDletBridge {
    public static /* synthetic */ Map b;
    public static /* synthetic */ InheritableThreadLocal threadEmulator;
    public static /* synthetic */ MIDlet d;
    public static /* synthetic */ ArrayList f;
    public static /* synthetic */ ThreadLocal a;
    public static /* synthetic */ InheritableThreadLocal threadRms;
    public static /* synthetic */ MicroEmulator c;
    public static /* synthetic */ InheritableThreadLocal threadSlotId;
    public static /* synthetic */ Map e;
    private static short[] fD = new short[1];

    public static GameCanvasKeyAccess getGameCanvasKeyAccess(GameCanvas lIIIIIlIlIlIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (GameCanvasKeyAccess) e.get(lIIIIIlIlIlIlII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void setThreadMIDletContext(MIDletContext lIIIIIllIllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            a.set(lIIIIIllIllIlIl);
        }
    }

    public static int checkPermission(String lIIIIIlIllIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return c.checkPermission(lIIIIIlIllIIIII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void destroyMIDletContext(MIDletContext lIIIIIlIllIIllI) {
        MicroEmulator microEmulator;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIIIIlIllIIllI != null) {
            if (lIIIIIlIllIIllI.getMicroEmulator() != null) {
                microEmulator = lIIIIIlIllIIllI.getMicroEmulator();
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                microEmulator = getMicroEmulator();
            }
            MicroEmulator lIIIIIlIllIIlll = microEmulator;
            if (lIIIIIlIllIIlll != null && lIIIIIlIllIIlll != c) {
                lIIIIIlIllIIlll.destroyMIDletContext(lIIIIIlIllIIllI);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (c != null) {
                c.destroyMIDletContext(lIIIIIlIllIIllI);
            }
            int lIIIIIlIllIlIlI = f.size() - (((cK968.K[11] + 249) ^ 885) - 790947334);
            while (lIIIIIlIllIlIlI >= 0) {
                ((Player) f.get(lIIIIIlIllIlIlI)).close();
                lIIIIIlIllIlIlI--;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            f.clear();
            if (b.containsValue(lIIIIIlIllIIllI)) {
                for (Map.Entry lIIIIIlIllIlIIl : b.entrySet()) {
                    if (lIIIIIlIllIlIIl.getValue() == lIIIIIlIllIIllI) {
                        b.remove(lIIIIIlIllIlIIl.getKey());
                        return;
                    } else {
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
            }
        }
    }

    public static MIDletAccess getMIDletAccess() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        MIDletContext mIDletContext = getMIDletContext();
        if (mIDletContext != null) {
            return mIDletContext.getMIDletAccess();
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return null;
    }

    public static void addMediaPlayer(Player lIIIIIlIlIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            f.add(lIIIIIlIlIIlIll);
        }
    }

    public static void setMicroEmulator(MicroEmulator lIIIIIllIlllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            c = lIIIIIllIlllIll;
        }
    }

    public static void notifyDestroyed(MIDlet lIIIIIlIlllIlII) {
        MIDletContext mIDletContext;
        MicroEmulator microEmulator;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIIIIlIlllIlII != null) {
            mIDletContext = getMIDletContext(lIIIIIlIlllIlII);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            mIDletContext = null;
        }
        MIDletContext lIIIIIlIlllIIll = mIDletContext;
        if (lIIIIIlIlllIIll == null) {
            lIIIIIlIlllIIll = getMIDletContext();
        }
        if (lIIIIIlIlllIIll == null || lIIIIIlIlllIIll.getMicroEmulator() == null) {
            microEmulator = getMicroEmulator();
        } else {
            microEmulator = lIIIIIlIlllIIll.getMicroEmulator();
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        MicroEmulator lIIIIIlIlllIIlI = microEmulator;
        if (lIIIIIlIlllIIlI != null) {
            lIIIIIlIlllIIlI.notifyDestroyed(lIIIIIlIlllIIll);
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (c != null) {
            c.notifyDestroyed(lIIIIIlIlllIIll);
        }
        destroyMIDletContext(lIIIIIlIlllIIll);
    }

    public static RecordStoreManager getRecordStoreManager() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        RecordStoreManager lIIIIIllIIlIllI = (RecordStoreManager) threadRms.get();
        if (lIIIIIllIIlIllI != null) {
            return lIIIIIllIIlIllI;
        }
        MicroEmulator microEmulator = getMicroEmulator();
        if (microEmulator != null) {
            RecordStoreManager recordStoreManager = microEmulator.getRecordStoreManager();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return recordStoreManager;
        }
        if (c == null) {
            return null;
        }
        RecordStoreManager recordStoreManager2 = c.getRecordStoreManager();
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
        return recordStoreManager2;
    }

    public static void removeMediaPlayer(Player lIIIIIlIlIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            f.remove(lIIIIIlIlIIlIII);
        }
    }

    public static void setThreadRecordStoreManager(RecordStoreManager lIIIIIlllIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            threadRms.set(lIIIIIlllIIIIIl);
        }
    }

    public static void setThreadMicroEmulator(MicroEmulator lIIIIIllIlllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            threadEmulator.set(lIIIIIllIlllllI);
        }
    }

    public static boolean platformRequest(String lIIIIIlIlIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return c.platformRequest(lIIIIIlIlIlllIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static MIDletContext getMIDletContext(MIDlet lIIIIIllIlIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (MIDletContext) b.get(lIIIIIllIlIlIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static MIDletAccess getMIDletAccess(MIDlet lIIIIIllIIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getMIDletContext(lIIIIIllIIllIlI).getMIDletAccess();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
        a = new InheritableThreadLocal();
        b = new WeakHashMap();
        c = null;
        d = null;
        e = new WeakHashMap();
        f = new ArrayList();
        threadRms = new InheritableThreadLocal();
        threadEmulator = new InheritableThreadLocal();
        threadSlotId = new InheritableThreadLocal();
    }

    public static void setThreadSlotId(Integer lIIIIIlllIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            threadSlotId.set(lIIIIIlllIIIlII);
        }
    }

    public static MIDletContext getMIDletContext() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        MIDletContext mIDletContext = (MIDletContext) a.get();
        if (mIDletContext == null) {
            return getMIDletContext(d);
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return mIDletContext;
    }

    public static void registerGameCanvasKeyAccess(GameCanvas lIIIIIlIlIlIIII, GameCanvasKeyAccess lIIIIIlIlIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            e.put(lIIIIIlIlIlIIII, lIIIIIlIlIIllll);
        }
    }

    public static void setCurrentMIDlet(MIDlet lIIIIIllIlIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            d = lIIIIIllIlIIIll;
        }
    }

    public static Integer getThreadSlotId() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (Integer) threadSlotId.get();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static InputStream getResourceAsStream(Class lIIIIIllIIIIIll, String lIIIIIlIllllllI) {
        String strSubstring;
        String strSubstring2;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIIIIllIIIIIll != null) {
            InputStream resourceAsStream = lIIIIIllIIIIIll.getResourceAsStream(lIIIIIlIllllllI);
            if (resourceAsStream != null) {
                return resourceAsStream;
            }
            if (lIIIIIlIllllllI.startsWith(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903645469))) {
                strSubstring2 = lIIIIIlIllllllI.substring(cK968.K[14] - 586648939);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                strSubstring2 = mS(cK968.K[5] - 1168746791, cK968.K[4] - 903688165, cK968.K[7] ^ 249644526) + lIIIIIlIllllllI;
            }
            String lIIIIIlIlllllII = strSubstring2;
            InputStream resourceAsStream2 = lIIIIIllIIIIIll.getResourceAsStream(lIIIIIlIlllllII);
            if (resourceAsStream2 != null) {
                return resourceAsStream2;
            }
        }
        MIDlet currentMIDlet = getCurrentMIDlet();
        if (currentMIDlet != null) {
            InputStream resourceAsStream3 = currentMIDlet.getClass().getResourceAsStream(lIIIIIlIllllllI);
            if (resourceAsStream3 != null) {
                return resourceAsStream3;
            }
            if (lIIIIIlIllllllI.startsWith(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414159, ((cK968.K[6] + 244) ^ 242) - 368121913, ((cK968.K[6] + 388) ^ 247) - 368079132))) {
                strSubstring = lIIIIIlIllllllI.substring((-1518186690) + cK968.K[9]);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                strSubstring = mS(cK968.K[3] ^ 954838593, cK968.K[13] - 570463774, ((cK968.K[2] + 714) ^ 165) - 1318546116) + lIIIIIlIllllllI;
            }
            String lIIIIIllIIIIlII = strSubstring;
            InputStream resourceAsStream4 = currentMIDlet.getClass().getResourceAsStream(lIIIIIllIIIIlII);
            if (resourceAsStream4 != null) {
                return resourceAsStream4;
            }
        }
        MicroEmulator microEmulator = getMicroEmulator();
        if (microEmulator != null) {
            InputStream resourceAsStream5 = microEmulator.getResourceAsStream(lIIIIIlIllllllI);
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
            return resourceAsStream5;
        }
        if (c == null) {
            return null;
        }
        InputStream resourceAsStream6 = c.getResourceAsStream(lIIIIIlIllllllI);
        int i5 = cK968.K[1];
        if (((i5 * (i5 + 1)) & 1) != 0) {
            throw null;
        }
        return resourceAsStream6;
    }

    public static String getAppProperty(String lIIIIIllIIlIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        MicroEmulator microEmulator = getMicroEmulator();
        if (microEmulator != null) {
            String appProperty = microEmulator.getAppProperty(lIIIIIllIIlIIII);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return appProperty;
        }
        if (c == null) {
            return null;
        }
        String appProperty2 = c.getAppProperty(lIIIIIllIIlIIII);
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
        return appProperty2;
    }

    public static void clear() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        d = null;
        for (Map.Entry entry : b.entrySet()) {
            if (((MIDletContext) entry.getValue()).getMIDlet() instanceof Launcher) {
                b.clear();
                b.put(entry.getKey(), entry.getValue());
                return;
            }
        }
        b.clear();
    }

    public static MicroEmulator getMicroEmulator() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        MicroEmulator lIIIIIllIlllIII = (MicroEmulator) threadEmulator.get();
        if (lIIIIIllIlllIII == null) {
            return c;
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return lIIIIIllIlllIII;
    }

    public static void notifyDestroyed() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            notifyDestroyed((MIDlet) null);
        }
    }

    public static void registerMIDletAccess(MIDletAccess lIIIIIllIllIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        MIDletContext mIDletContext = (MIDletContext) a.get();
        MIDletContext lIIIIIllIllIIII = mIDletContext;
        if (mIDletContext == null) {
            MIDletContext mIDletContext2 = new MIDletContext();
            lIIIIIllIllIIII = mIDletContext2;
            setThreadMIDletContext(mIDletContext2);
        }
        lIIIIIllIllIIII.setMIDletAccess(lIIIIIllIllIIIl);
        registerMIDletContext(lIIIIIllIllIIII);
    }

    public static void removeMIDletContext(MIDletContext lIIIIIlIllllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIIIIlIllllIIl != null) {
            if (d == lIIIIIlIllllIIl.getMIDlet()) {
                d = null;
            }
            b.values().remove(lIIIIIlIllllIIl);
            if (lIIIIIlIllllIIl.getMIDlet() != null) {
                b.remove(lIIIIIlIllllIIl.getMIDlet());
            }
        }
    }

    public static MIDlet getCurrentMIDlet() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        MIDletContext lIIIIIllIlIIIII = getMIDletContext();
        if (lIIIIIllIlIIIII != null) {
            return lIIIIIllIlIIIII.getMIDlet();
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return null;
    }

    public static void registerMIDletContext(MIDletContext lIIIIIllIlIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            b.put(lIIIIIllIlIllII.getMIDlet(), lIIIIIllIlIllII);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 13861;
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
