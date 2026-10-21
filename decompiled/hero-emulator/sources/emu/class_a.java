package emu;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import org.microemu.MIDletBridge;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_a.class */
public final class class_a extends Canvas {
    public final /* synthetic */ Displayable a;
    private static short[] fD = new short[30];

    @Override // javax.microedition.lcdui.Canvas, javax.microedition.lcdui.Displayable
    public final void keyPressed(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            Displayable.timeClick = System.currentTimeMillis();
            Display.getDisplay(MIDletBridge.getCurrentMIDlet()).setCurrent(this.a);
        }
    }

    @Override // javax.microedition.lcdui.Canvas, javax.microedition.lcdui.Displayable
    public final void paint(Graphics llIIlIIIlllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIIlIIIlllIIll = getWidth();
        int llIIlIIIlllIIlI = getHeight();
        llIIlIIIlllIlII.setColor(((cK968.K[11] + 249) ^ 885) - 790947335);
        llIIlIIIlllIlII.fillRect(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688624, llIIlIIIlllIIll, llIIlIIIlllIIlI);
        llIIlIIIlllIlII.setColor(cK968.K[14] - 569871725);
        llIIlIIIlllIlII.drawString(mS(cK968.K[5] - 1168746791, cK968.K[4] - 903688136, cK968.K[7] ^ 249644999), llIIlIIIlllIIll / (((cK968.K[12] ^ 401) + 864) ^ 1055414157), llIIlIIIlllIIlI / (((cK968.K[6] + 244) ^ 242) - 368121912), ((cK968.K[6] + 388) ^ 247) - 368122222);
    }

    @Override // javax.microedition.lcdui.Canvas, javax.microedition.lcdui.Displayable
    public final void pointerPressed(int i, int i2) {
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            Displayable.timeClick = System.currentTimeMillis();
            Display.getDisplay(MIDletBridge.getCurrentMIDlet()).setCurrent(this.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    public class_a(Displayable llIIlIIIlllllII) {
        this.a = llIIlIIIlllllII;
        setFullScreenMode(((cK968.K[11] + 249) ^ 885) - 790947334);
    }

    static {
        mS_i0(fD);
    }

    public final void a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            Display.getDisplay(MIDletBridge.getCurrentMIDlet()).setCurrent(this);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 9920;
        sArr[1] = -7076;
        sArr[2] = -31239;
        sArr[3] = 12368;
        sArr[4] = -15271;
        sArr[5] = -1963;
        sArr[6] = 28212;
        sArr[7] = 29329;
        sArr[8] = 5757;
        sArr[9] = -18374;
        sArr[10] = 9168;
        sArr[11] = -19863;
        sArr[12] = -8189;
        sArr[13] = -3562;
        sArr[14] = 343;
        sArr[15] = 32624;
        sArr[16] = -24845;
        sArr[17] = 5258;
        sArr[18] = -23033;
        sArr[19] = -24512;
        sArr[20] = -748;
        sArr[21] = 4195;
        sArr[22] = -6620;
        sArr[23] = -1203;
        sArr[24] = -12723;
        sArr[25] = 4342;
        sArr[26] = 15264;
        sArr[27] = 14966;
        sArr[28] = 28690;
        sArr[29] = 14851;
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
