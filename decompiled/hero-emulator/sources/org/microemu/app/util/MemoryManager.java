package org.microemu.app.util;

import com.sun.management.OperatingSystemMXBean;
import emu.cK968;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.List;
import javax.swing.SwingUtilities;
import org.microemu.app.Main;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/MemoryManager.class */
public class MemoryManager {
    public /* synthetic */ Main main;
    public static /* synthetic */ MemoryManager instance;
    public /* synthetic */ Thread monitorThread;
    private static short[] fD = new short[19];
    public /* synthetic */ boolean autoClean = ((cK968.K[11] + 249) ^ 885) - 790947335;
    public /* synthetic */ int thresholdMB = cK968.K[4] ^ 903688048;
    public /* synthetic */ long intervalMs = 60000;
    public /* synthetic */ long lastCleanTime = System.currentTimeMillis();
    public volatile /* synthetic */ boolean running = ((cK968.K[4] + 520) ^ 94) - 903688624;
    public final /* synthetic */ List listeners = new ArrayList();

    /* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/MemoryManager$MemoryListener.class */
    public interface MemoryListener {
        void onMemoryUpdate(double d, long j, long j2, long j3);
    }

    public void setAutoClean(boolean lIIllllIIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.autoClean = lIIllllIIllIlI;
        }
    }

    public static synchronized MemoryManager getInstance() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (instance == null) {
            instance = new MemoryManager();
        }
        return instance;
    }

    public double getProcessCpu() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            OperatingSystemMXBean operatingSystemMXBean = ManagementFactory.getOperatingSystemMXBean();
            if (operatingSystemMXBean instanceof OperatingSystemMXBean) {
                double processCpuLoad = operatingSystemMXBean.getProcessCpuLoad();
                if (processCpuLoad >= 0.0d) {
                    return processCpuLoad * 100.0d;
                }
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return 0.0d;
        } catch (Throwable th) {
            return 0.0d;
        }
    }

    public static /* synthetic */ boolean access$000(MemoryManager lIIllllIIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIllllIIIIIIl.running;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getThresholdMB() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.thresholdMB;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public boolean isAutoClean() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.autoClean;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public synchronized long cleanMemory() {
        long j;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Runtime lIIlllllIIllIl = Runtime.getRuntime();
        long lIIlllllIIllII = lIIlllllIIllIl.totalMemory() - lIIlllllIIllIl.freeMemory();
        if (this.main != null) {
            this.main.clearLogs();
        }
        System.gc();
        System.runFinalization();
        try {
            Thread.sleep(50L);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (InterruptedException e) {
        }
        System.gc();
        this.lastCleanTime = System.currentTimeMillis();
        Runtime lIIlllllIIlIll = Runtime.getRuntime();
        long lIIlllllIIlIlI = lIIlllllIIlIll.totalMemory() - lIIlllllIIlIll.freeMemory();
        long j2 = lIIlllllIIllII - lIIlllllIIlIlI;
        if (j2 > 0) {
            j = j2 / 1048576;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            j = 0;
        }
        long lIIlllllIIlIII = j;
        final double processCpu = getProcessCpu();
        final long j3 = lIIlllllIIlIlI / 1048576;
        final long lIIlllllIIIlIl = lIIlllllIIlIll.totalMemory() / 1048576;
        final long lIIlllllIIIlII = lIIlllllIIlIll.maxMemory() / 1048576;
        if (this.main != null) {
            SwingUtilities.invokeLater(new Runnable() { // from class: org.microemu.app.util.MemoryManager.4
                @Override // java.lang.Runnable
                public void run() {
                    int i4 = cK968.K[0];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        try {
                            throw null;
                        } catch (Throwable unused2) {
                            throw null;
                        }
                    } else if (MemoryManager.access$200(MemoryManager.this) != null) {
                        MemoryManager.access$200(MemoryManager.this).updateTitleStatus(processCpu, j3, lIIlllllIIIlIl);
                    }
                }
            });
        }
        synchronized (this.listeners) {
            int lIIlllllIIllll = ((cK968.K[11] + 249) ^ 885) - 790947335;
            while (lIIlllllIIllll < this.listeners.size()) {
                final MemoryListener lIIlllllIlIIII = (MemoryListener) this.listeners.get(lIIlllllIIllll);
                SwingUtilities.invokeLater(new Runnable() { // from class: org.microemu.app.util.MemoryManager.5
                    @Override // java.lang.Runnable
                    public void run() {
                        int i4 = cK968.K[0];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            try {
                                throw null;
                            } catch (Throwable unused2) {
                                throw null;
                            }
                        } else {
                            lIIlllllIlIIII.onMemoryUpdate(processCpu, j3, lIIlllllIIIlIl, lIIlllllIIIlII);
                        }
                    }
                });
                lIIlllllIIllll++;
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
        return lIIlllllIIlIII;
    }

    public static /* synthetic */ Main access$200(MemoryManager lIIlllIllllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIlllIllllIll.main;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public long getIntervalMs() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.intervalMs;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public synchronized void stop() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.running = ((cK968.K[11] + 249) ^ 885) - 790947335;
        if (this.monitorThread != null) {
            this.monitorThread.interrupt();
            this.monitorThread = null;
        }
    }

    public void addListener(MemoryListener lIIllllIlIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this.listeners) {
            if (!this.listeners.contains(lIIllllIlIllll)) {
                this.listeners.add(lIIllllIlIllll);
            }
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void setThresholdMB(int lIIllllIIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.thresholdMB = lIIllllIIlIIIl;
        }
    }

    static {
        mS_i0(fD);
    }

    public static /* synthetic */ void access$100(MemoryManager lIIlllIllllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            lIIlllIllllllI.tick();
        }
    }

    public void tick() {
        int i;
        int i2;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Runtime lIIlllllllIIlI = Runtime.getRuntime();
        long j = lIIlllllllIIlI.totalMemory();
        long lIIlllllllIIII = lIIlllllllIIlI.freeMemory();
        final double lIIllllllIllll = getProcessCpu();
        final long lIIllllllIlllI = (j - lIIlllllllIIII) / 1048576;
        final long lIIllllllIllIl = j / 1048576;
        final long jMaxMemory = lIIlllllllIIlI.maxMemory() / 1048576;
        if (this.main != null) {
            SwingUtilities.invokeLater(new Runnable() { // from class: org.microemu.app.util.MemoryManager.2
                @Override // java.lang.Runnable
                public void run() {
                    int i4 = cK968.K[0];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        try {
                            throw null;
                        } catch (Throwable unused2) {
                            throw null;
                        }
                    } else if (MemoryManager.access$200(MemoryManager.this) != null) {
                        MemoryManager.access$200(MemoryManager.this).updateTitleStatus(lIIllllllIllll, lIIllllllIlllI, lIIllllllIllIl);
                    }
                }
            });
        }
        synchronized (this.listeners) {
            int lIIlllllllIlll = ((cK968.K[11] + 249) ^ 885) - 790947335;
            while (lIIlllllllIlll < this.listeners.size()) {
                final MemoryListener lIIllllllllIII = (MemoryListener) this.listeners.get(lIIlllllllIlll);
                SwingUtilities.invokeLater(new Runnable() { // from class: org.microemu.app.util.MemoryManager.3
                    @Override // java.lang.Runnable
                    public void run() {
                        int i4 = cK968.K[0];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            try {
                                throw null;
                            } catch (Throwable unused2) {
                                throw null;
                            }
                        } else {
                            lIIllllllllIII.onMemoryUpdate(lIIllllllIllll, lIIllllllIlllI, lIIllllllIllIl, jMaxMemory);
                        }
                    }
                });
                lIIlllllllIlll++;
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
        if (this.autoClean) {
            long lIIlllllllIllI = System.currentTimeMillis();
            if (this.intervalMs <= 0 || lIIlllllllIllI - this.lastCleanTime < this.intervalMs) {
                i = ((cK968.K[4] + 520) ^ 94) - 903688624;
            } else {
                i = cK968.K[4] ^ 903688167;
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int i7 = i;
            if (this.thresholdMB <= 0 || lIIllllllIlllI < this.thresholdMB) {
                i2 = cK968.K[5] - 1168746791;
            } else {
                i2 = cK968.K[14] - 586648939;
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int lIIllllllIlIII = i2;
            if (i7 == 0 && lIIllllllIlIII == 0) {
                return;
            }
            cleanMemory();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    public synchronized void start(Main lIlIIIIIIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.main = lIlIIIIIIlIIIl;
        if (this.running) {
            return;
        }
        this.running = ((cK968.K[11] + 249) ^ 885) - 790947334;
        getProcessCpu();
        this.monitorThread = new Thread(new Runnable() { // from class: org.microemu.app.util.MemoryManager.1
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
                while (MemoryManager.access$000(MemoryManager.this)) {
                    try {
                        Thread.sleep(1000L);
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                        MemoryManager.access$100(MemoryManager.this);
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (InterruptedException e) {
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                        return;
                    }
                }
            }
        }, mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688605, cK968.K[14] - 586605443));
        this.monitorThread.setDaemon(cK968.K[5] - 1168746790);
        this.monitorThread.start();
    }

    public void setIntervalMs(long lIIllllIIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.intervalMs = lIIllllIIIlIII;
        }
    }

    public long getLastCleanTime() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.lastCleanTime;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void removeListener(MemoryListener lIIllllIlIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this.listeners) {
            this.listeners.remove(lIIllllIlIIlIl);
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -2515;
        sArr[1] = 13398;
        sArr[2] = 5621;
        sArr[3] = 16458;
        sArr[4] = -29597;
        sArr[5] = -12193;
        sArr[6] = -10697;
        sArr[7] = -32103;
        sArr[8] = -4489;
        sArr[9] = 20714;
        sArr[10] = 23499;
        sArr[11] = 17056;
        sArr[12] = -28632;
        sArr[13] = -17878;
        sArr[14] = -1662;
        sArr[15] = -4222;
        sArr[16] = 13885;
        sArr[17] = -27565;
        sArr[18] = -8700;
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
