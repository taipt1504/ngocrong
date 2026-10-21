package org.microemu.app.util;

import emu.cK968;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.microedition.midlet.MIDlet;
import org.microemu.MIDletBridge;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;
import org.microemu.app.Main;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/ProxyManager.class */
public class ProxyManager {
    public static /* synthetic */ ProxyManager instance;
    private static short[] fD = new short[205];
    public /* synthetic */ List proxies = new ArrayList();
    public /* synthetic */ Map assignments = new HashMap();
    public /* synthetic */ Map activeConnections = new HashMap();
    public /* synthetic */ Map classToMidletId = new HashMap();

    public void triggerGlobalReconnect() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this.activeConnections) {
            System.out.println(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688158, ((cK968.K[4] + 520) ^ 94) - 903644424));
            ArrayList arrayList = new ArrayList(this.activeConnections.keySet());
            int llIlIlIIllIlIIl = cK968.K[14] - 586648940;
            while (llIlIlIIllIlIIl < arrayList.size()) {
                List llIlIlIIllIlIlI = (List) this.activeConnections.get(arrayList.get(llIlIlIIllIlIIl));
                if (llIlIlIIllIlIlI != null) {
                    int llIlIlIIllIlIll = llIlIlIIllIlIlI.size() - (cK968.K[5] - 1168746790);
                    while (llIlIlIIllIlIll >= 0) {
                        try {
                            Object obj = llIlIlIIllIlIlI.get(llIlIlIIllIlIll);
                            obj.getClass().getMethod(mS(cK968.K[4] - 903688110, cK968.K[7] ^ 249687416, ((cK968.K[12] ^ 401) + 864) ^ 1055455096), new Class[((cK968.K[6] + 244) ^ 242) - 368121914]).invoke(obj, new Object[((cK968.K[6] + 388) ^ 247) - 368122287]);
                            int i2 = cK968.K[1];
                            if (((i2 * (i2 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } catch (Exception e) {
                        }
                        llIlIlIIllIlIll--;
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    llIlIlIIllIlIlI.clear();
                }
                llIlIlIIllIlIIl++;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        int i5 = cK968.K[1];
        if (((i5 * (i5 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void setAssignments(Map llIlIIlllllIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.assignments = llIlIIlllllIIlI;
        }
    }

    public Map getAssignments() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.assignments;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void verifyApplication() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int[] iArr = new int[((cK968.K[11] + 249) ^ 885) - 790947321];
        iArr[cK968.K[4] ^ 903688166] = ((cK968.K[4] + 520) ^ 94) - 903688539;
        iArr[cK968.K[14] - 586648939] = cK968.K[5] - 1168746709;
        iArr[cK968.K[4] - 903688164] = cK968.K[7] ^ 249687330;
        iArr[((cK968.K[12] ^ 401) + 864) ^ 1055414156] = ((cK968.K[6] + 244) ^ 242) - 368121822;
        iArr[((cK968.K[6] + 388) ^ 247) - 368122283] = (-1518186646) + cK968.K[9];
        iArr[cK968.K[3] ^ 954838596] = cK968.K[13] - 570463693;
        iArr[((cK968.K[2] + 714) ^ 165) - 1318589265] = cK968.K[12] ^ 1055413700;
        iArr[cK968.K[9] - 1518186684] = ((cK968.K[9] ^ 808) + 936) ^ 1518188305;
        iArr[((cK968.K[0] + 194) ^ 441) - 1240755549] = (-570463654) + cK968.K[13];
        iArr[cK968.K[6] ^ 368121821] = ((cK968.K[15] ^ 262) + 4) ^ 503729753;
        iArr[((cK968.K[7] ^ 553) + 602) ^ 249688484] = ((cK968.K[15] ^ 799) + 720) ^ 503729787;
        iArr[((cK968.K[10] ^ 391) + 502) ^ 221372086] = ((cK968.K[5] ^ 574) + 734) ^ 1168747915;
        iArr[cK968.K[7] ^ 249687409] = ((cK968.K[7] + 201) ^ 595) - 249686934;
        iArr[cK968.K[13] - 570463762] = ((cK968.K[2] + 110) ^ 745) - 1318589306;
        StringBuffer llIlIlIIlIIIlIl = new StringBuffer();
        int length = iArr.length - (((cK968.K[7] ^ 748) + 697) ^ 249688651);
        int llIlIlIIlIIlIII = cK968.K[3] ^ 954838593;
        while (llIlIlIIlIIlIII < length) {
            llIlIlIIlIIIlIl.append((char) (iArr[llIlIlIIlIIlIII] - length));
            llIlIlIIlIIlIII++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (Main.TITLE == null || !Main.TITLE.equals(llIlIlIIlIIIlIl.toString())) {
            throw new IOException(mS(((cK968.K[2] + 230) ^ 977) - 1318588834, ((cK968.K[7] + 871) ^ 141) - 249688145, ((cK968.K[10] ^ 984) + 912) ^ 221331505));
        }
    }

    public String findProxyByMIDlet(MIDlet llIlIlIIIIIIlII, String llIlIlIIIIIIIll) {
        String llIlIlIIIIIlIlI;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIlIlIIIIIIlII == null || llIlIlIIIIIIIll == null) {
            return null;
        }
        String llIlIIllllllllI = llIlIlIIIIIIlII.getClass().getName();
        int llIlIlIIIIIIllI = ((cK968.K[11] + 249) ^ 885) - 790947334;
        while (llIlIlIIIIIIllI <= (cK968.K[4] ^ 903688178)) {
            String appProperty = MIDletBridge.getAppProperty(mS(((cK968.K[4] + 520) ^ 94) - 903688539, cK968.K[14] - 586648933, cK968.K[5] - 1168704729) + llIlIlIIIIIIllI);
            if (appProperty != null && appProperty.indexOf(mS(cK968.K[4] - 903688074, cK968.K[7] ^ 249687420, ((cK968.K[12] ^ 401) + 864) ^ 1055453776)) != ((cK968.K[6] + 244) ^ 242) - 368121915) {
                String llIlIlIIIIIlIIl = appProperty.substring(((cK968.K[6] + 388) ^ 247) - 368122287, appProperty.indexOf(mS((-1518186599) + cK968.K[9], cK968.K[3] ^ 954838592, cK968.K[13] - 570421312))).trim();
                if (llIlIIllllllllI.equals(appProperty.substring(appProperty.lastIndexOf(mS(((cK968.K[2] + 714) ^ 165) - 1318589179, cK968.K[12] ^ 1055413695, cK968.K[9] - 1518144228)) + (((cK968.K[9] ^ 808) + 936) ^ 1518188434)).trim()) && (llIlIlIIIIIlIlI = (String) this.assignments.get(llIlIlIIIIIIIll + mS(((cK968.K[0] + 194) ^ 441) - 1240755464, (-570463774) + cK968.K[13], cK968.K[6] ^ 368161488) + llIlIlIIIIIlIIl)) != null) {
                    return llIlIlIIIIIlIlI;
                }
            }
            llIlIlIIIIIIllI++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return null;
    }

    static {
        mS_i0(fD);
    }

    public void removeProxy(final String llIlIlIllIlIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIlIlIllIlIlII = this.proxies.size() - (((cK968.K[11] + 249) ^ 885) - 790947334);
        while (llIlIlIllIlIlII >= 0) {
            if (((ProxyInfo) this.proxies.get(llIlIlIllIlIlII)).getId().equals(llIlIlIllIlIIlI)) {
                this.proxies.remove(llIlIlIllIlIlII);
            }
            llIlIlIllIlIlII--;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        this.assignments.entrySet().removeIf(new Predicate() { // from class: org.microemu.app.util.ProxyManager.1
            @Override // java.util.function.Predicate
            public boolean test(Object llllIlIlIlIIIl) {
                int i3 = cK968.K[0];
                if (((i3 * (i3 + 1)) & 1) == 0) {
                    return ((Map.Entry) llllIlIlIlIIIl).getValue().equals(llIlIlIllIlIIlI);
                }
                try {
                    throw null;
                } catch (Throwable unused2) {
                    throw null;
                }
            }
        });
        triggerGlobalReconnect();
    }

    public void unregisterConnection(String llIlIlIlIIlIlII, Object llIlIlIlIIlIIll) {
        String strMS;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIlIlIlIIlIlII != null) {
            strMS = llIlIlIlIIlIlII;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            strMS = mS(((cK968.K[11] + 249) ^ 885) - 790947241, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903646115);
        }
        String llIlIlIlIIlIIlI = strMS;
        synchronized (this.activeConnections) {
            List llIlIlIlIIlIllI = (List) this.activeConnections.get(llIlIlIlIIlIIlI);
            if (llIlIlIlIIlIllI != null) {
                llIlIlIlIIlIllI.remove(llIlIlIlIIlIIll);
            }
        }
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void triggerSlotReconnect(int llIlIlIIllllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String str = mS(((cK968.K[11] + 249) ^ 885) - 790947228, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903645786) + llIlIlIIllllllI;
        synchronized (this.activeConnections) {
            List list = (List) this.activeConnections.get(str);
            if (list != null) {
                System.out.println(mS(cK968.K[14] - 586648828, cK968.K[5] - 1168746748, cK968.K[4] - 903640069) + llIlIlIIllllllI);
                int llIlIlIlIIIIIIl = list.size() - (cK968.K[7] ^ 249687420);
                while (llIlIlIlIIIIIIl >= 0) {
                    try {
                        Object llIlIlIlIIIIIlI = list.get(llIlIlIlIIIIIIl);
                        llIlIlIlIIIIIlI.getClass().getMethod(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414199, ((cK968.K[6] + 244) ^ 242) - 368121909, ((cK968.K[6] + 388) ^ 247) - 368081080), new Class[(-1518186691) + cK968.K[9]]).invoke(llIlIlIlIIIIIlI, new Object[cK968.K[3] ^ 954838593]);
                        int i2 = cK968.K[1];
                        if (((i2 * (i2 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (Exception e) {
                    }
                    llIlIlIlIIIIIIl--;
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                list.clear();
            }
        }
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public static synchronized ProxyManager getInstance() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (instance == null) {
            instance = new ProxyManager();
        }
        return instance;
    }

    public void registerMidletClass(String llIlIlIlIllIlIl, String llIlIlIlIllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.classToMidletId.put(llIlIlIlIllIlIl, llIlIlIlIllIlII);
        }
    }

    public String getAssignedProxyId(String llIlIlIIlIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (String) this.assignments.get(llIlIlIIlIllIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void registerConnection(String llIlIlIlIlIIlll, Object llIlIlIlIlIIllI) {
        String strMS;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIlIlIlIlIIlll != null) {
            strMS = llIlIlIlIlIIlll;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            strMS = mS(((cK968.K[11] + 249) ^ 885) - 790947241, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903646115);
        }
        String llIlIlIlIlIIlIl = strMS;
        synchronized (this.activeConnections) {
            List llIlIlIlIlIlIIl = (List) this.activeConnections.get(llIlIlIlIlIIlIl);
            if (llIlIlIlIlIlIIl == null) {
                llIlIlIlIlIlIIl = new ArrayList();
                this.activeConnections.put(llIlIlIlIlIIlIl, llIlIlIlIlIlIIl);
            }
            llIlIlIlIlIlIIl.add(llIlIlIlIlIIllI);
        }
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void setProxies(List llIlIIllllIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.proxies = llIlIIllllIllII;
        }
    }

    public List getProxies() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return Collections.unmodifiableList(this.proxies);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void assignProxy(String llIlIlIlIlllllI, String llIlIlIlIllllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIlIlIlIllllIl != null) {
            this.assignments.put(llIlIlIlIlllllI, llIlIlIlIllllIl);
            return;
        }
        this.assignments.remove(llIlIlIlIlllllI);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public ProxyInfo getProxyForCurrentThread() {
        ProxyInfo proxyById;
        MIDlet currentMIDlet;
        ProxyInfo llIlIlIIIlIllll;
        String name;
        int llIlIlIIIllIIlI;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Integer llIlIlIIIlIIIll = MIDletBridge.getThreadSlotId();
        if (llIlIlIIIlIIIll == null) {
            MicroEmulator microEmulator = MIDletBridge.getMicroEmulator();
            if (microEmulator instanceof SlotMicroEmulator) {
                llIlIlIIIlIIIll = Integer.valueOf(((SlotMicroEmulator) microEmulator).getSlotId());
            }
        }
        if (llIlIlIIIlIIIll == null) {
            RecordStoreManager recordStoreManager = MIDletBridge.getRecordStoreManager();
            if ((recordStoreManager instanceof FileRecordStoreManager) && (llIlIlIIIllIIlI = ((FileRecordStoreManager) recordStoreManager).getSlotId()) > 0) {
                llIlIlIIIlIIIll = Integer.valueOf(llIlIlIIIllIIlI);
            }
        }
        if (llIlIlIIIlIIIll == null && (name = Thread.currentThread().getName()) != null) {
            if (name.startsWith(mS(((cK968.K[11] + 249) ^ 885) - 790947180, cK968.K[4] ^ 903688173, ((cK968.K[4] + 520) ^ 94) - 903639544))) {
                try {
                    llIlIlIIIlIIIll = Integer.valueOf(name.substring(cK968.K[14] - 586648929));
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Exception e) {
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            } else if (name.startsWith(mS(cK968.K[5] - 1168746625, cK968.K[4] - 903688161, cK968.K[7] ^ 249650592))) {
                try {
                    llIlIlIIIlIIIll = Integer.valueOf(name.substring(((cK968.K[12] ^ 401) + 864) ^ 1055414154));
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Exception e2) {
                }
            }
        }
        if (llIlIlIIIlIIIll != null && llIlIlIIIlIIIll.intValue() > 0) {
            String str = (String) this.assignments.get(mS(((cK968.K[6] + 244) ^ 242) - 368121807, ((cK968.K[6] + 388) ^ 247) - 368122282, (-1518143853) + cK968.K[9]) + llIlIlIIIlIIIll);
            if (str == null || (llIlIlIIIlIllll = getProxyById(str)) == null || !llIlIlIIIlIllll.isEnabled()) {
                return null;
            }
            return llIlIlIIIlIllll;
        }
        String appProperty = MIDletBridge.getAppProperty(mS(cK968.K[3] ^ 954838762, cK968.K[13] - 570463764, ((cK968.K[2] + 714) ^ 165) - 1318543951));
        String llIlIlIIIlIIIIl = null;
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int llIlIlIIIlIIlll = cK968.K[12] ^ 1055413694;
        while (llIlIlIIIlIIlll < stackTrace.length) {
            String className = stackTrace[llIlIlIIIlIIlll].getClassName();
            if (!className.startsWith(mS(cK968.K[9] - 1518186509, ((cK968.K[9] ^ 808) + 936) ^ 1518188438, ((cK968.K[0] + 194) ^ 441) - 1240709944)) && !className.startsWith(mS((-570463588) + cK968.K[13], cK968.K[6] ^ 368121817, ((cK968.K[15] ^ 262) + 4) ^ 503774537))) {
                if (!className.startsWith(mS(((cK968.K[7] ^ 553) + 602) ^ 249688422, ((cK968.K[15] ^ 799) + 720) ^ 503729918, ((cK968.K[10] ^ 391) + 502) ^ 221342473))) {
                    String str2 = (String) this.classToMidletId.get(className);
                    if (str2 != null) {
                        llIlIlIIIlIIIIl = (String) this.assignments.get(str2);
                    }
                    if (llIlIlIIIlIIIIl == null && className.contains(mS(((cK968.K[5] ^ 574) + 734) ^ 1168747835, cK968.K[7] ^ 249687420, ((cK968.K[7] + 201) ^ 595) - 249640710))) {
                        String llIlIlIIIlIlIll = className.substring(cK968.K[13] - 570463775, className.indexOf(((cK968.K[2] + 110) ^ 745) - 1318589265) + (((cK968.K[7] ^ 748) + 697) ^ 249688651));
                        for (Map.Entry llIlIlIIIlIllIl : this.classToMidletId.entrySet()) {
                            if (((String) llIlIlIIIlIllIl.getKey()).startsWith(llIlIlIIIlIlIll)) {
                                llIlIlIIIlIIIIl = (String) this.assignments.get(llIlIlIIIlIllIl.getValue());
                                if (llIlIlIIIlIIIIl != null) {
                                    int i5 = cK968.K[1];
                                    if (((i5 * (i5 + 1)) & 1) == 0) {
                                        break;
                                    }
                                    throw null;
                                }
                            }
                            int i6 = cK968.K[1];
                            if (((i6 * (i6 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                    if (llIlIlIIIlIIIIl != null) {
                        int i7 = cK968.K[1];
                        if (((i7 * (i7 + 1)) & 1) == 0) {
                            break;
                        }
                        throw null;
                    }
                } else {
                    int i8 = cK968.K[1];
                    if (((i8 * (i8 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
            llIlIlIIIlIIlll++;
            int i9 = cK968.K[1];
            if (((i9 * (i9 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (llIlIlIIIlIIIIl == null && (currentMIDlet = MIDletBridge.getCurrentMIDlet()) != null) {
            llIlIlIIIlIIIIl = findProxyByMIDlet(currentMIDlet, appProperty);
        }
        if (llIlIlIIIlIIIIl == null && appProperty != null) {
            llIlIlIIIlIIIIl = (String) this.assignments.get(appProperty);
        }
        if (llIlIlIIIlIIIIl == null || (proxyById = getProxyById(llIlIlIIIlIIIIl)) == null || !proxyById.isEnabled()) {
            return null;
        }
        return proxyById;
    }

    public ProxyInfo getProxyById(String llIlIlIIlIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIlIlIIlIlIIIl == null) {
            return null;
        }
        int llIlIlIIlIlIIll = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (llIlIlIIlIlIIll < this.proxies.size()) {
            ProxyInfo llIlIlIIlIlIlII = (ProxyInfo) this.proxies.get(llIlIlIIlIlIIll);
            if (llIlIlIIlIlIlII.getId().equals(llIlIlIIlIlIIIl)) {
                return llIlIlIIlIlIlII;
            }
            llIlIlIIlIlIIll++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return null;
    }

    public void updateProxy(ProxyInfo llIlIlIllIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIlIlIllIIlIIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (llIlIlIllIIlIIl < this.proxies.size()) {
            ProxyInfo llIlIlIllIIlIlI = (ProxyInfo) this.proxies.get(llIlIlIllIIlIIl);
            if (llIlIlIllIIlIlI.getId().equals(llIlIlIllIIIlll.getId())) {
                this.proxies.set(llIlIlIllIIlIIl, llIlIlIllIIIlll);
                triggerGlobalReconnect();
                return;
            } else {
                llIlIlIllIIlIIl++;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
    }

    public void addProxy(ProxyInfo llIlIlIllIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.proxies.add(llIlIlIllIllIlI);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 19975;
        sArr[1] = -7029;
        sArr[2] = -6649;
        sArr[3] = 22592;
        sArr[4] = -11191;
        sArr[5] = -6047;
        sArr[6] = 24101;
        sArr[7] = -7583;
        sArr[8] = 3660;
        sArr[9] = -14091;
        sArr[10] = 21409;
        sArr[11] = -32138;
        sArr[12] = 24594;
        sArr[13] = 20995;
        sArr[14] = -30360;
        sArr[15] = -156;
        sArr[16] = 5653;
        sArr[17] = -903;
        sArr[18] = -18922;
        sArr[19] = -22483;
        sArr[20] = -7112;
        sArr[21] = -26508;
        sArr[22] = 7701;
        sArr[23] = 17006;
        sArr[24] = 26206;
        sArr[25] = 24839;
        sArr[26] = 17328;
        sArr[27] = -9594;
        sArr[28] = 1890;
        sArr[29] = -18061;
        sArr[30] = 6712;
        sArr[31] = -6058;
        sArr[32] = -28953;
        sArr[33] = 1193;
        sArr[34] = 3366;
        sArr[35] = -18147;
        sArr[36] = 23848;
        sArr[37] = 20740;
        sArr[38] = -29307;
        sArr[39] = -7364;
        sArr[40] = -24915;
        sArr[41] = -32747;
        sArr[42] = -27777;
        sArr[43] = 8915;
        sArr[44] = 3925;
        sArr[45] = 22884;
        sArr[46] = -15801;
        sArr[47] = 6211;
        sArr[48] = 16112;
        sArr[49] = -870;
        sArr[50] = 21817;
        sArr[51] = -5874;
        sArr[52] = -4833;
        sArr[53] = -12013;
        sArr[54] = -21134;
        sArr[55] = 4939;
        sArr[56] = 13863;
        sArr[57] = -14182;
        sArr[58] = -11270;
        sArr[59] = -3503;
        sArr[60] = 18393;
        sArr[61] = 10658;
        sArr[62] = -9850;
        sArr[63] = 26498;
        sArr[64] = 5783;
        sArr[65] = -9151;
        sArr[66] = -544;
        sArr[67] = 12469;
        sArr[68] = -4922;
        sArr[69] = -14254;
        sArr[70] = 21937;
        sArr[71] = -28022;
        sArr[72] = 30306;
        sArr[73] = 22733;
        sArr[74] = -971;
        sArr[75] = -17780;
        sArr[76] = 2060;
        sArr[77] = -20079;
        sArr[78] = 12630;
        sArr[79] = 24434;
        sArr[80] = -6551;
        sArr[81] = -2959;
        sArr[82] = 19952;
        sArr[83] = 14501;
        sArr[84] = -19274;
        sArr[85] = 8297;
        sArr[86] = -31316;
        sArr[87] = -21913;
        sArr[88] = -20948;
        sArr[89] = 24791;
        sArr[90] = -5105;
        sArr[91] = -7592;
        sArr[92] = 28546;
        sArr[93] = -15975;
        sArr[94] = 12633;
        sArr[95] = -20649;
        sArr[96] = -2454;
        sArr[97] = 7250;
        sArr[98] = 1523;
        sArr[99] = 10374;
        sArr[100] = -2919;
        sArr[101] = 28887;
        sArr[102] = 7556;
        sArr[103] = 19037;
        sArr[104] = -12747;
        sArr[105] = 230;
        sArr[106] = 31752;
        sArr[107] = -7654;
        sArr[108] = 16290;
        sArr[109] = 8617;
        sArr[110] = 22908;
        sArr[111] = -14471;
        sArr[112] = 1725;
        sArr[113] = -8955;
        sArr[114] = 11652;
        sArr[115] = -32585;
        sArr[116] = 7378;
        sArr[117] = 4330;
        sArr[118] = -27226;
        sArr[119] = 15082;
        sArr[120] = 28359;
        sArr[121] = -24465;
        sArr[122] = 11035;
        sArr[123] = 25328;
        sArr[124] = 30584;
        sArr[125] = 22939;
        sArr[126] = -7726;
        sArr[127] = 24562;
        sArr[128] = 9869;
        sArr[129] = 17667;
        sArr[130] = 30100;
        sArr[131] = 2215;
        sArr[132] = 25794;
        sArr[133] = 22780;
        sArr[134] = -6761;
        sArr[135] = -15624;
        sArr[136] = -20778;
        sArr[137] = 10367;
        sArr[138] = 4907;
        sArr[139] = -7424;
        sArr[140] = 32648;
        sArr[141] = -28279;
        sArr[142] = 482;
        sArr[143] = -12318;
        sArr[144] = 18077;
        sArr[145] = 23793;
        sArr[146] = -29297;
        sArr[147] = -31848;
        sArr[148] = 20401;
        sArr[149] = -9333;
        sArr[150] = -6387;
        sArr[151] = 22983;
        sArr[152] = 9509;
        sArr[153] = 31632;
        sArr[154] = -18170;
        sArr[155] = -27940;
        sArr[156] = 12125;
        sArr[157] = 12646;
        sArr[158] = 27279;
        sArr[159] = 27822;
        sArr[160] = 13730;
        sArr[161] = -14488;
        sArr[162] = -4375;
        sArr[163] = -23692;
        sArr[164] = -8313;
        sArr[165] = 9065;
        sArr[166] = -10950;
        sArr[167] = 27388;
        sArr[168] = 14018;
        sArr[169] = 26675;
        sArr[170] = -23659;
        sArr[171] = -7511;
        sArr[172] = -30925;
        sArr[173] = -5806;
        sArr[174] = 10762;
        sArr[175] = -22486;
        sArr[176] = 28463;
        sArr[177] = 9443;
        sArr[178] = 15711;
        sArr[179] = 225;
        sArr[180] = -23303;
        sArr[181] = -7947;
        sArr[182] = -25300;
        sArr[183] = -31993;
        sArr[184] = 32461;
        sArr[185] = 16440;
        sArr[186] = 15282;
        sArr[187] = 17083;
        sArr[188] = -28865;
        sArr[189] = 8520;
        sArr[190] = -13797;
        sArr[191] = 6169;
        sArr[192] = 22276;
        sArr[193] = -31482;
        sArr[194] = 28035;
        sArr[195] = -16174;
        sArr[196] = -19227;
        sArr[197] = -3831;
        sArr[198] = -27326;
        sArr[199] = 2817;
        sArr[200] = -20851;
        sArr[201] = 10296;
        sArr[202] = -7328;
        sArr[203] = 12985;
        sArr[204] = -252;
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
