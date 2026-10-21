package org.microemu.midp.media;

import emu.cK968;
import java.util.Enumeration;
import java.util.Vector;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/midp/media/BasicPlayer.class */
public abstract class BasicPlayer implements Player {
    public static /* synthetic */ String CONTROL_TYPE;
    public /* synthetic */ int a;
    public /* synthetic */ TimeBase c;
    public /* synthetic */ int b;
    public /* synthetic */ Vector d;
    private static short[] fD = new short[11];

    public synchronized void setState(int lllllIlIlIlIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a = lllllIlIlIlIIlI;
        }
    }

    @Override // javax.microedition.media.Player
    public synchronized void start() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            setState(((cK968.K[11] + 249) ^ 885) - 790946935);
        }
    }

    @Override // javax.microedition.media.Player
    public void deallocate() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public synchronized void setTimeBase(TimeBase lllllIlIIllllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c = lllllIlIIllllll;
        }
    }

    static {
        mS_i0(fD);
        CONTROL_TYPE = mS(0, 11, 43089);
    }

    @Override // javax.microedition.media.Player
    public synchronized void setLoopCount(int lllllIlIIllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b = lllllIlIIllIllI;
        }
    }

    @Override // javax.microedition.media.Player
    public synchronized void addPlayerListener(PlayerListener lllllIlIlllllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            getListenersVector().add(lllllIlIlllllII);
        }
    }

    @Override // javax.microedition.media.Player
    public int getState() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getLoopCount() {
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

    @Override // javax.microedition.media.Player
    public synchronized long setMediaTime(long j) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return 0L;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.media.Player
    public synchronized void stop() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            setState(((cK968.K[11] + 249) ^ 885) - 790947035);
        }
    }

    @Override // javax.microedition.media.Player
    public long getDuration() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return 0L;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public synchronized void setListenersVector(Vector lllllIlIIlIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.d = lllllIlIIlIIIIl;
        }
    }

    @Override // javax.microedition.media.Player
    public void prefetch() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public TimeBase getTimeBase() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.media.Player
    public long getMediaTime() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return 0L;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public BasicPlayer() {
        setListenersVector(new Vector());
        setLoopCount(((cK968.K[11] + 249) ^ 885) - 790947335);
        setState(cK968.K[4] ^ 903688066);
    }

    public Vector getListenersVector() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.media.Player
    public void realize() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // javax.microedition.media.Player
    public void removePlayerListener(PlayerListener lllllIlIllIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Enumeration enumerationElements = getListenersVector().elements();
        while (enumerationElements.hasMoreElements()) {
            PlayerListener playerListener = (PlayerListener) enumerationElements.nextElement();
            if (playerListener == lllllIlIllIlIlI) {
                getListenersVector().remove(playerListener);
                return;
            }
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -480;
        sArr[1] = -23449;
        sArr[2] = 19944;
        sArr[3] = 20571;
        sArr[4] = 17519;
        sArr[5] = 8270;
        sArr[6] = -29117;
        sArr[7] = 6780;
        sArr[8] = 20074;
        sArr[9] = 8411;
        sArr[10] = 23487;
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
