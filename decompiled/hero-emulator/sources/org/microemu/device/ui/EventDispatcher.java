package org.microemu.device.ui;

import emu.cK968;
import emu.class_bU;
import org.microemu.device.DeviceFactory;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/ui/EventDispatcher.class */
public class EventDispatcher implements Runnable {
    public static /* synthetic */ int maxFps;
    public static final /* synthetic */ String EVENT_DISPATCHER_NAME;
    private static short[] fD = new short[12];
    public volatile /* synthetic */ boolean a = ((cK968.K[11] + 249) ^ 885) - 790947335;
    public /* synthetic */ Event b = null;
    public /* synthetic */ Event c = null;
    public /* synthetic */ PaintEvent d = null;
    public /* synthetic */ PointerEvent e = null;
    public /* synthetic */ Object f = new Object();
    public /* synthetic */ long g = 0;

    /* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/ui/EventDispatcher$Event.class */
    public abstract class Event implements Runnable {
        public /* synthetic */ Event a = null;

        public Event(EventDispatcher lIlllIlllIIllIl) {
        }
    }

    /* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/ui/EventDispatcher$HideNotifyEvent.class */
    public final class HideNotifyEvent extends Event {
        public /* synthetic */ Runnable b;

        public HideNotifyEvent(EventDispatcher lIlIIIIIIlllll, Runnable lIlIIIIIIllllI) {
            super(lIlIIIIIIlllll);
            this.b = lIlIIIIIIllllI;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) != 0) {
                try {
                    throw null;
                } catch (Throwable unused) {
                    throw null;
                }
            } else {
                this.b.run();
            }
        }
    }

    /* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/ui/EventDispatcher$PaintEvent.class */
    public final class PaintEvent extends Event {
        public /* synthetic */ int c;
        public /* synthetic */ int d;
        public /* synthetic */ int e;
        public /* synthetic */ int b;

        public final void merge(PaintEvent lIllIIllIIIlIII) {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) != 0) {
                try {
                    throw null;
                } catch (Throwable unused) {
                    throw null;
                }
            }
            int i2 = this.b + this.d;
            int i3 = this.c + this.e;
            this.b = Math.min(this.b, lIllIIllIIIlIII.b);
            int iMax = Math.max(i2, lIllIIllIIIlIII.b + lIllIIllIIIlIII.d);
            this.c = Math.min(this.c, lIllIIllIIIlIII.c);
            int iMax2 = Math.max(i3, lIllIIllIIIlIII.c + lIllIIllIIIlIII.e);
            this.d = iMax - this.b;
            this.e = iMax2 - this.c;
        }

        public PaintEvent(EventDispatcher lIllIIllIIllIll, int lIllIIllIIllIlI, int lIllIIllIIllIIl, int lIllIIllIIllIII, int lIllIIllIIlIlll) {
            super(lIllIIllIIllIll);
            this.b = ((cK968.K[11] + 249) ^ 885) - 790947336;
            this.c = cK968.K[4] ^ (-903688167);
            this.d = ((cK968.K[4] + 520) ^ 94) - 903688625;
            this.e = cK968.K[14] - 586648941;
            this.b = lIllIIllIIllIlI;
            this.c = lIllIIllIIllIIl;
            this.d = lIllIIllIIllIII;
            this.e = lIllIIllIIlIlll;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) != 0) {
                try {
                    throw null;
                } catch (Throwable unused) {
                    throw null;
                }
            } else {
                DeviceFactory.getDevice().getDeviceDisplay().repaint(this.b, this.c, this.d, this.e);
            }
        }
    }

    /* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/ui/EventDispatcher$PointerEvent.class */
    public final class PointerEvent extends Event {
        public /* synthetic */ short c;
        public /* synthetic */ int e;
        public /* synthetic */ int d;
        public /* synthetic */ Runnable b;
        public static final /* synthetic */ short POINTER_PRESSED = 0;
        public static final /* synthetic */ short POINTER_RELEASED = 1;
        public static final /* synthetic */ short POINTER_DRAGGED = 2;

        public static int c(PointerEvent lIIllIIIIIlllI) {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) == 0) {
                return lIIllIIIIIlllI.e;
            }
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }

        public PointerEvent(EventDispatcher lIIllIIIlIllll, Runnable lIIllIIIlIlllI, short lIIllIIIlIllIl, int lIIllIIIlIllII, int lIIllIIIlIlIll) {
            super(lIIllIIIlIllll);
            this.b = lIIllIIIlIlllI;
            this.c = lIIllIIIlIllIl;
            this.d = lIIllIIIlIllII;
            this.e = lIIllIIIlIlIll;
        }

        public static short a(PointerEvent lIIllIIIlIIIII) {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) == 0) {
                return lIIllIIIlIIIII.c;
            }
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }

        public static int a(PointerEvent lIIllIIIIlllII, int lIIllIIIIllIll) {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) != 0) {
                try {
                    throw null;
                } catch (Throwable unused) {
                    throw null;
                }
            }
            lIIllIIIIlllII.d = lIIllIIIIllIll;
            return lIIllIIIIllIll;
        }

        public static int b(PointerEvent lIIllIIIIlIIll, int lIIllIIIIlIIlI) {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) != 0) {
                try {
                    throw null;
                } catch (Throwable unused) {
                    throw null;
                }
            }
            lIIllIIIIlIIll.e = lIIllIIIIlIIlI;
            return lIIllIIIIlIIlI;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) != 0) {
                try {
                    throw null;
                } catch (Throwable unused) {
                    throw null;
                }
            } else {
                this.b.run();
            }
        }

        public static int b(PointerEvent lIIllIIIIlIlll) {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) == 0) {
                return lIIllIIIIlIlll.d;
            }
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/ui/EventDispatcher$ShowNotifyEvent.class */
    public final class ShowNotifyEvent extends Event {
        public /* synthetic */ Runnable b;

        @Override // java.lang.Runnable
        public final void run() {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) != 0) {
                try {
                    throw null;
                } catch (Throwable unused) {
                    throw null;
                }
            } else {
                this.b.run();
            }
        }

        public ShowNotifyEvent(EventDispatcher lIllIIIIlIllIl, Runnable lIllIIIIlIllII) {
            super(lIllIIIIlIllIl);
            this.b = lIllIIIIlIllII;
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public final void cancel() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.a = ((cK968.K[11] + 249) ^ 885) - 790947334;
        synchronized (this) {
            notify();
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void post(Event lIIlllIlIIIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            lIIlllIlIIIIllI.run();
        }
    }

    public void put(Event lIIlllIlIIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            if ((lIIlllIlIIllllI instanceof PaintEvent) && this.d != null) {
                this.d.merge((PaintEvent) lIIlllIlIIllllI);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if ((lIIlllIlIIllllI instanceof PointerEvent) && this.e != null && PointerEvent.a((PointerEvent) lIIlllIlIIllllI) == ((cK968.K[11] + 249) ^ 885) - 790947333) {
                PointerEvent.a(this.e, PointerEvent.b((PointerEvent) lIIlllIlIIllllI));
                PointerEvent.b(this.e, PointerEvent.c((PointerEvent) lIIlllIlIIllllI));
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                if (lIIlllIlIIllllI instanceof PaintEvent) {
                    this.d = (PaintEvent) lIIlllIlIIllllI;
                }
                if ((lIIlllIlIIllllI instanceof PointerEvent) && PointerEvent.a((PointerEvent) lIIlllIlIIllllI) == (cK968.K[4] ^ 903688164)) {
                    this.e = (PointerEvent) lIIlllIlIIllllI;
                }
                if (this.c != null) {
                    this.c.a = lIIlllIlIIllllI;
                }
                this.c = lIIlllIlIIllllI;
                if (this.b == null) {
                    this.b = lIIlllIlIIllllI;
                }
                notify();
            }
        }
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void put(Runnable lIIlllIlIIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            put((Event) new class_bU(this, lIIlllIlIIlIllI));
        }
    }

    public void serviceRepaints() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this.f) {
            synchronized (this) {
                if (this.d == null) {
                    return;
                }
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
                try {
                    this.f.wait();
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (InterruptedException e) {
                }
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
    }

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
        while (!this.a) {
            Event lIIlllIlIllIIll = null;
            synchronized (this) {
                if (this.b != null) {
                    lIIlllIlIllIIll = this.b;
                    if (maxFps > 0 && (lIIlllIlIllIIll instanceof PaintEvent)) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.g;
                        if (jCurrentTimeMillis < (((cK968.K[11] + 249) ^ 885) - 790946335) / maxFps) {
                            lIIlllIlIllIIll = null;
                            try {
                                wait(((long) ((cK968.K[4] ^ 903687182) / maxFps)) - jCurrentTimeMillis);
                                int i2 = cK968.K[1];
                                if (((i2 * (i2 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } catch (InterruptedException e) {
                            }
                        }
                    }
                    if (lIIlllIlIllIIll != null) {
                        this.b = lIIlllIlIllIIll.a;
                        if (this.b == null) {
                            this.c = null;
                        }
                        if ((lIIlllIlIllIIll instanceof PointerEvent) && PointerEvent.a((PointerEvent) lIIlllIlIllIIll) == ((cK968.K[4] + 520) ^ 94) - 903688622) {
                            this.e = null;
                            int i3 = cK968.K[1];
                            if (((i3 * (i3 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                } else {
                    try {
                        wait();
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (InterruptedException e2) {
                    }
                }
            }
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
            if (lIIlllIlIllIIll != null) {
                if (lIIlllIlIllIIll instanceof PaintEvent) {
                    synchronized (this.f) {
                        this.d = null;
                        this.g = System.currentTimeMillis();
                        post(lIIlllIlIllIIll);
                        this.f.notifyAll();
                    }
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    post(lIIlllIlIllIIll);
                }
            }
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    static {
        mS_i0(fD);
        EVENT_DISPATCHER_NAME = mS(0, 12, 43108);
        maxFps = -1;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -8672;
        sArr[1] = -2966;
        sArr[2] = 32233;
        sArr[3] = 28766;
        sArr[4] = -27537;
        sArr[5] = -22448;
        sArr[6] = -2493;
        sArr[7] = 17020;
        sArr[8] = -6550;
        sArr[9] = -5925;
        sArr[10] = -9281;
        sArr[11] = 8852;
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
