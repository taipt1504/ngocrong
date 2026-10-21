package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.microedition.lcdui.Displayable;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.capture.AnimatedGifEncoder;
import org.microemu.app.util.SafeSecurityManager;
import org.microemu.device.impl.Rectangle;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cless_S.class */
public final class cless_S implements ActionListener {
    public /* synthetic */ Main a;
    private static short[] fD = new short[45];

    public cless_S(Main lIllIIlIIlIlllI) {
        this.a = lIllIIlIIlIlllI;
    }

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v21, types: [boolean, int] */
    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this.a) {
            if (Main.g(this.a) != null) {
                Main.g(this.a).finish();
                Main.a(this.a, (AnimatedGifEncoder) null);
            }
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        if (Main.m(this.a) != null) {
            Config.setWindow(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688172, ((cK968.K[4] + 520) ^ 94) - 903645554), new Rectangle(Main.m(this.a).getX(), Main.m(this.a).getY(), Main.m(this.a).getWidth(), Main.m(this.a).getHeight()), Main.m(this.a).isVisible());
        }
        if (Main.c(this.a) != null) {
            Config.setWindow(mS(cK968.K[14] - 586648930, cK968.K[5] - 1168746773, cK968.K[4] - 903644574), new Rectangle(Main.c(this.a).getX(), Main.c(this.a).getY(), Main.c(this.a).getWidth(), Main.c(this.a).getHeight()), Main.c(this.a).isVisible());
        }
        if (Main.p(this.a) != null) {
            Config.setWindow(mS(cK968.K[7] ^ 249687393, ((cK968.K[12] ^ 401) + 864) ^ 1055414146, ((cK968.K[6] + 244) ^ 242) - 368077495), new Rectangle(Main.p(this.a).getX(), Main.p(this.a).getY(), ((cK968.K[6] + 388) ^ 247) - 368122287, (-1518186691) + cK968.K[9]), cK968.K[3] ^ 954838593);
        }
        Config.setAutoSleepEnabled(Displayable.enableAutoSleep);
        if (this.a != null && this.a.getWidth() > cK968.K[13] - 570463575 && this.a.getHeight() > ((cK968.K[2] + 714) ^ 165) - 1318589071 && (this.a.getExtendedState() & (cK968.K[12] ^ 1055413695)) == 0) {
            Config.setWindow(mS(cK968.K[9] - 1518186650, ((cK968.K[9] ^ 808) + 936) ^ 1518188439, ((cK968.K[0] + 194) ^ 441) - 1240710828), new Rectangle(this.a.getX(), this.a.getY(), this.a.getWidth(), this.a.getHeight()), (-570463774) + cK968.K[13]);
        }
        SafeSecurityManager.setAllowExit(cK968.K[6] ^ 368121813);
        System.exit(((cK968.K[15] ^ 262) + 4) ^ 503729719);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 17954;
        sArr[1] = -13208;
        sArr[2] = -25117;
        sArr[3] = -14245;
        sArr[4] = -25491;
        sArr[5] = -32691;
        sArr[6] = -440;
        sArr[7] = 10875;
        sArr[8] = 18025;
        sArr[9] = -26404;
        sArr[10] = -11333;
        sArr[11] = -9600;
        sArr[12] = -8172;
        sArr[13] = -22003;
        sArr[14] = -11918;
        sArr[15] = -26770;
        sArr[16] = 24200;
        sArr[17] = -2917;
        sArr[18] = 15824;
        sArr[19] = 24632;
        sArr[20] = -5055;
        sArr[21] = -18370;
        sArr[22] = 19988;
        sArr[23] = 17015;
        sArr[24] = 20173;
        sArr[25] = -5824;
        sArr[26] = -5240;
        sArr[27] = -7601;
        sArr[28] = 30658;
        sArr[29] = -3605;
        sArr[30] = 24864;
        sArr[31] = -12484;
        sArr[32] = 1600;
        sArr[33] = -29526;
        sArr[34] = -29112;
        sArr[35] = -24482;
        sArr[36] = 29711;
        sArr[37] = 26699;
        sArr[38] = 3554;
        sArr[39] = 8773;
        sArr[40] = -6517;
        sArr[41] = -18192;
        sArr[42] = -13396;
        sArr[43] = 14961;
        sArr[44] = 14333;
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
