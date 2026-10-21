package org.microemu.app.util;

import emu.cK968;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.WeakHashMap;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/MIDletTimer.class */
public class MIDletTimer extends Timer implements Runnable {
    public /* synthetic */ MIDletContext d;
    public /* synthetic */ boolean e;
    public /* synthetic */ List a;
    public /* synthetic */ MIDletThread f;
    public static /* synthetic */ Map b;
    public /* synthetic */ String c;
    private static short[] fD = new short[124];

    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    public MIDletTimer() throws Throwable {
        StackTraceElement[] llIIIllIIIllllI = new Throwable().getStackTrace();
        this.c = llIIIllIIIllllI[((cK968.K[11] + 249) ^ 885) - 790947334].getClassName() + mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688623, cK968.K[14] - 586605785) + llIIIllIIIllllI[cK968.K[5] - 1168746790].getMethodName();
        this.a = new ArrayList();
        this.e = cK968.K[4] - 903688166;
        this.f = new MIDletThread(this);
        this.f.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void contextDestroyed(MIDletContext llIIIlIlIIllIll) {
        Map llIIIlIlIIlllII;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIIlIlIIllIll == null || (llIIIlIlIIlllII = (Map) b.get(llIIIlIlIIllIll)) == null) {
            return;
        }
        for (Object obj : llIIIlIlIIlllII.keySet()) {
            if (obj != null) {
                if (obj instanceof MIDletTimer) {
                    MIDletTimer llIIIlIlIIlllll = (MIDletTimer) obj;
                    Logger.warn(mS(((cK968.K[11] + 249) ^ 885) - 790947334, cK968.K[4] ^ 903688189, ((cK968.K[4] + 520) ^ 94) - 903644938) + llIIIlIlIIlllll.c + mS(cK968.K[14] - 586648912, cK968.K[5] - 1168746776, cK968.K[4] - 903643709));
                    llIIIlIlIIlllll.e = cK968.K[7] ^ 249687420;
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    Logger.debug(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414180, ((cK968.K[6] + 244) ^ 242) - 368121893, ((cK968.K[6] + 388) ^ 247) - 368077417) + obj.getClass().getName() + mS((-1518186627) + cK968.K[9], cK968.K[3] ^ 954838592, cK968.K[13] - 570422348));
                }
            }
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        b.remove(llIIIlIlIIllIll);
    }

    public void a(TimerTask llIIIlIlIllIIll, long llIIIlIlIllIIlI, long llIIIlIlIllIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this.a) {
            ((MIDletTimerTask) llIIIlIlIllIIll).a = this;
            ((MIDletTimerTask) llIIIlIlIllIIll).b = llIIIlIlIllIIlI;
            ((MIDletTimerTask) llIIIlIlIllIIll).c = llIIIlIlIllIIIl;
            this.a.add(llIIIlIlIllIIll);
            this.a.notify();
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    @Override // java.util.Timer
    public void cancel() {
        Map map;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.d != null && (map = (Map) b.get(this.d)) != null) {
            map.remove(this);
        }
        this.e = ((cK968.K[11] + 249) ^ 885) - 790947334;
    }

    public static void a(MIDletTimer llIIIlIlIlIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIIlIlIlIIlll.d == null) {
            llIIIlIlIlIIlll.d = MIDletBridge.getMIDletContext();
        }
        if (llIIIlIlIlIIlll.d == null) {
            Logger.error(mS(((cK968.K[11] + 249) ^ 885) - 790947270, cK968.K[4] ^ 903688131, ((cK968.K[4] + 520) ^ 94) - 903646476), new Throwable());
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        Map map = (Map) b.get(llIIIlIlIlIIlll.d);
        Map map2 = map;
        if (map == null) {
            map2 = new HashMap();
            b.put(llIIIlIlIlIIlll.d, map2);
        }
        map2.put(llIIIlIlIlIIlll, llIIIlIlIlIIlll.d);
    }

    @Override // java.util.Timer
    public void schedule(TimerTask llIIIllIIIIIIlI, long llIIIllIIIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            a(this);
            a(llIIIllIIIIIIlI, System.currentTimeMillis() + llIIIllIIIIIIIl, -1L);
        }
    }

    /* JADX WARN: Type inference failed for: r1v64, types: [boolean, int] */
    @Override // java.lang.Runnable
    public void run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        while (!this.e) {
            MIDletTimerTask llIIIlIllIIIllI = null;
            long llIIIlIllIIIlIl = Long.MAX_VALUE;
            synchronized (this.a) {
                for (MIDletTimerTask mIDletTimerTask : this.a) {
                    if (mIDletTimerTask.b > System.currentTimeMillis()) {
                        if (mIDletTimerTask.b < llIIIlIllIIIlIl) {
                            llIIIlIllIIIlIl = mIDletTimerTask.b;
                            int i2 = cK968.K[1];
                            if (((i2 * (i2 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    } else if (llIIIlIllIIIllI == null) {
                        llIIIlIllIIIllI = mIDletTimerTask;
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (mIDletTimerTask.b < llIIIlIllIIIllI.b) {
                        if (llIIIlIllIIIllI.b < llIIIlIllIIIlIl) {
                            llIIIlIllIIIlIl = llIIIlIllIIIllI.b;
                        }
                        llIIIlIllIIIllI = mIDletTimerTask;
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (mIDletTimerTask.b < llIIIlIllIIIlIl) {
                        llIIIlIllIIIlIl = mIDletTimerTask.b;
                    }
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                if (llIIIlIllIIIllI != null) {
                    if (llIIIlIllIIIllI.c > 0) {
                        llIIIlIllIIIllI.d = ((cK968.K[11] + 249) ^ 885) - 790947334;
                    }
                    this.a.remove(llIIIlIllIIIllI);
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
            if (llIIIlIllIIIllI != null) {
                try {
                    llIIIlIllIIIllI.run();
                    synchronized (this.a) {
                        if (llIIIlIllIIIllI.c > 0) {
                            llIIIlIllIIIllI.b = System.currentTimeMillis() + llIIIlIllIIIllI.c;
                            this.a.add(llIIIlIllIIIllI);
                            if (llIIIlIllIIIllI.b < llIIIlIllIIIlIl) {
                                llIIIlIllIIIlIl = llIIIlIllIIIllI.b;
                            }
                        }
                    }
                    int i8 = cK968.K[1];
                    if (((i8 * (i8 + 1)) & 1) != 0) {
                        throw null;
                    }
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Throwable llIIIlIllIIlIII) {
                    Logger.debug(mS(cK968.K[4] ^ 903688064, ((cK968.K[4] + 520) ^ 94) - 903688602, cK968.K[14] - 586601612), llIIIlIllIIlIII);
                }
            }
            synchronized (this.a) {
                if (llIIIlIllIIIlIl == Long.MAX_VALUE) {
                    try {
                        this.a.wait();
                        int i10 = cK968.K[1];
                        if (((i10 * (i10 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (InterruptedException e) {
                    }
                } else {
                    long llIIIlIllIIIlll = llIIIlIllIIIlIl - System.currentTimeMillis();
                    if (llIIIlIllIIIlll > 0) {
                        this.a.wait(llIIIlIllIIIlll);
                    }
                }
                int i11 = cK968.K[1];
                if (((i11 * (i11 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int i12 = cK968.K[1];
            if (((i12 * (i12 + 1)) & 1) != 0) {
                throw null;
            }
            int i13 = cK968.K[1];
            if (((i13 * (i13 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    @Override // java.util.Timer
    public void schedule(TimerTask llIIIllIIIIllIl, Date llIIIllIIIIllII, long llIIIllIIIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            a(this);
            a(llIIIllIIIIllIl, llIIIllIIIIllII.getTime(), llIIIllIIIIlIll);
        }
    }

    @Override // java.util.Timer
    public void schedule(TimerTask llIIIlIlllllIII, long llIIIlIllllIlll, long llIIIlIllllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            a(this);
            a(llIIIlIlllllIII, System.currentTimeMillis() + llIIIlIllllIlll, llIIIlIllllIllI);
        }
    }

    @Override // java.util.Timer
    public void scheduleAtFixedRate(TimerTask llIIIlIlllIllII, Date llIIIlIlllIlIll, long llIIIlIlllIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            a(this);
            a(llIIIlIlllIllII, llIIIlIlllIlIll.getTime(), llIIIlIlllIlIlI);
        }
    }

    static {
        mS_i0(fD);
        b = new WeakHashMap();
    }

    @Override // java.util.Timer
    public void schedule(TimerTask llIIIllIIIlIlll, Date llIIIllIIIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            a(this);
            a(llIIIllIIIlIlll, llIIIllIIIlIllI.getTime(), -1L);
        }
    }

    @Override // java.util.Timer
    public void scheduleAtFixedRate(TimerTask llIIIlIlllIIIII, long llIIIlIllIlllll, long llIIIlIllIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            a(this);
            a(llIIIlIlllIIIII, System.currentTimeMillis() + llIIIlIllIlllll, llIIIlIllIllllI);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 15909;
        sArr[1] = 1101;
        sArr[2] = 9706;
        sArr[3] = 2113;
        sArr[4] = 19531;
        sArr[5] = 71;
        sArr[6] = 3624;
        sArr[7] = -5505;
        sArr[8] = -12586;
        sArr[9] = -24359;
        sArr[10] = -31807;
        sArr[11] = 664;
        sArr[12] = -16360;
        sArr[13] = 10757;
        sArr[14] = -20150;
        sArr[15] = -154;
        sArr[16] = 18011;
        sArr[17] = -7043;
        sArr[18] = 19964;
        sArr[19] = -32719;
        sArr[20] = -29630;
        sArr[21] = -22444;
        sArr[22] = 7701;
        sArr[23] = -1456;
        sArr[24] = -26970;
        sArr[25] = 233;
        sArr[26] = 27539;
        sArr[27] = 29289;
        sArr[28] = 22466;
        sArr[29] = -17940;
        sArr[30] = -16095;
        sArr[31] = 16177;
        sArr[32] = -18874;
        sArr[33] = 7340;
        sArr[34] = 15943;
        sArr[35] = 6242;
        sArr[36] = -21495;
        sArr[37] = -28599;
        sArr[38] = 11749;
        sArr[39] = 27206;
        sArr[40] = 13964;
        sArr[41] = -30403;
        sArr[42] = -7199;
        sArr[43] = 21082;
        sArr[44] = -20510;
        sArr[45] = 18921;
        sArr[46] = 20796;
        sArr[47] = -22728;
        sArr[48] = -22947;
        sArr[49] = 25831;
        sArr[50] = -12955;
        sArr[51] = -20240;
        sArr[52] = 3339;
        sArr[53] = -3869;
        sArr[54] = 23904;
        sArr[55] = 15139;
        sArr[56] = 9960;
        sArr[57] = -14256;
        sArr[58] = -5188;
        sArr[59] = 21161;
        sArr[60] = 18225;
        sArr[61] = -1710;
        sArr[62] = -1523;
        sArr[63] = -6102;
        sArr[64] = -22932;
        sArr[65] = 25661;
        sArr[66] = -12871;
        sArr[67] = 12400;
        sArr[68] = 13435;
        sArr[69] = -26473;
        sArr[70] = 5589;
        sArr[71] = 27280;
        sArr[72] = 18022;
        sArr[73] = -1877;
        sArr[74] = 31698;
        sArr[75] = 21032;
        sArr[76] = 22440;
        sArr[77] = 4535;
        sArr[78] = 18842;
        sArr[79] = 8088;
        sArr[80] = -14677;
        sArr[81] = -19411;
        sArr[82] = 32204;
        sArr[83] = -10143;
        sArr[84] = -17296;
        sArr[85] = -14170;
        sArr[86] = -23099;
        sArr[87] = -25954;
        sArr[88] = -27019;
        sArr[89] = 12472;
        sArr[90] = 31714;
        sArr[91] = -1480;
        sArr[92] = -26696;
        sArr[93] = 6695;
        sArr[94] = 22892;
        sArr[95] = -30842;
        sArr[96] = -31109;
        sArr[97] = 3165;
        sArr[98] = -548;
        sArr[99] = 12369;
        sArr[100] = -926;
        sArr[101] = -26570;
        sArr[102] = -12933;
        sArr[103] = 23227;
        sArr[104] = 18179;
        sArr[105] = -28557;
        sArr[106] = -13481;
        sArr[107] = -19668;
        sArr[108] = -30799;
        sArr[109] = 31193;
        sArr[110] = -13914;
        sArr[111] = 16322;
        sArr[112] = -2355;
        sArr[113] = 21744;
        sArr[114] = -4724;
        sArr[115] = 2275;
        sArr[116] = -778;
        sArr[117] = -20232;
        sArr[118] = -31381;
        sArr[119] = -11572;
        sArr[120] = 30482;
        sArr[121] = 2179;
        sArr[122] = -9369;
        sArr[123] = 2876;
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
