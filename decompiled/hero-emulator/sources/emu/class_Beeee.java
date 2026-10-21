package emu;

import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.game.GameCanvas;
import org.microemu.GameCanvasKeyAccess;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_Beeee.class */
public final class class_Beeee implements GameCanvasKeyAccess {
    public final /* synthetic */ GameCanvas a;

    public class_Beeee(GameCanvas lIllIlllllIIllI, byte lIllIlllllIIlIl) {
        this(lIllIlllllIIllI);
    }

    @Override // org.microemu.GameCanvasKeyAccess
    public final void recordKeyReleased(GameCanvas gameCanvas, int lIllIlllllllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            int lIllIllllllIlll = (((cK968.K[11] + 249) ^ 885) - 790947334) << lIllIlllllllIII;
            GameCanvas.access$272(this.a, lIllIllllllIlll ^ (cK968.K[4] ^ (-903688167)));
        }
    }

    @Override // org.microemu.GameCanvasKeyAccess
    public final boolean suppressedKeyEvents(GameCanvas lIlllIIIIIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return GameCanvas.access$000(lIlllIIIIIIlIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.GameCanvasKeyAccess
    public final void setActualKeyState(GameCanvas gameCanvas, int lIllIlllllIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            GameCanvas.access$202(this.a, lIllIlllllIllll);
        }
    }

    public class_Beeee(GameCanvas lIlllIIIIIIlllI) {
        this.a = lIlllIIIIIIlllI;
    }

    @Override // org.microemu.GameCanvasKeyAccess
    public final void initBuffer() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.offscreenBuffer = Image.createImage(this.a.getWidth(), this.a.getHeight());
        }
    }

    @Override // org.microemu.GameCanvasKeyAccess
    public final void recordKeyPressed(GameCanvas gameCanvas, int lIlllIIIIIIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlllIIIIIIIIIl = (((cK968.K[11] + 249) ^ 885) - 790947334) << lIlllIIIIIIIIlI;
        GameCanvas.access$176(this.a, lIlllIIIIIIIIIl);
        GameCanvas.access$276(this.a, lIlllIIIIIIIIIl);
    }
}
