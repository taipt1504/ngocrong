package org.microemu.log;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/log/LoggingEvent.class */
public class LoggingEvent {
    public /* synthetic */ long eventTime;
    public static final /* synthetic */ int ERROR;
    public /* synthetic */ Object data;
    public /* synthetic */ String message;
    public /* synthetic */ int level;
    public /* synthetic */ boolean hasData;
    public /* synthetic */ StackTraceElement location;
    public static final /* synthetic */ int DEBUG;
    public static final /* synthetic */ int WARN;
    public static final /* synthetic */ int INFO;
    public /* synthetic */ Throwable throwable;
    private static short[] fD = new short[6];

    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    public void setData(Object lIllIIlllllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.data = lIllIIlllllllI;
            this.hasData = ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
    }

    public boolean hasData() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.hasData;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Throwable getThrowable() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.throwable;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getLevel() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.level;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public LoggingEvent(int lIllIlIIIlllll, String lIllIlIIIllllI, StackTraceElement lIllIlIIIlllIl, Throwable lIllIlIIIlllII) {
        this();
        this.level = lIllIlIIIlllll;
        this.message = lIllIlIIIllllI;
        this.location = lIllIlIIIlllIl;
        this.throwable = lIllIlIIIlllII;
    }

    public String getMessage() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.message;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
        WARN = 3;
        INFO = 2;
        DEBUG = 1;
        ERROR = 4;
    }

    public StackTraceElement getLocation() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.location;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    public LoggingEvent() {
        this.hasData = ((cK968.K[11] + 249) ^ 885) - 790947335;
        this.eventTime = System.currentTimeMillis();
    }

    public String getFormatedData() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!hasData()) {
            return "";
        }
        if (getData() != null) {
            return getData().toString();
        }
        String strMS = mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688160, ((cK968.K[4] + 520) ^ 94) - 903645374);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return strMS;
    }

    public Object getData() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.data;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public LoggingEvent(int lIllIlIIIIllll, String lIllIlIIIIlllI, StackTraceElement lIllIlIIIIllIl, Throwable lIllIlIIIIllII, Object lIllIlIIIIlIll) {
        this(lIllIlIIIIllll, lIllIlIIIIlllI, lIllIlIIIIllIl, lIllIlIIIIllII);
        setData(lIllIlIIIIlIll);
    }

    public long getEventTime() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.eventTime;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -25052;
        sArr[1] = -23458;
        sArr[2] = 28125;
        sArr[3] = 4194;
        sArr[4] = 9323;
        sArr[5] = -18361;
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
