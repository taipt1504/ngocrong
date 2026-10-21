package javax.microedition.lcdui;

import emu.cK968;
import org.microemu.DisplayAccess;
import org.microemu.MIDletBridge;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/Ticker.class */
public class Ticker {
    public /* synthetic */ String text;
    public /* synthetic */ Ticker instance;
    public static /* synthetic */ int PAINT_TIMEOUT = 250;
    public static /* synthetic */ int PAINT_MOVE = 5;
    public static /* synthetic */ int PAINT_GAP = 10;
    public /* synthetic */ int textPos = ((cK968.K[11] + 249) ^ 885) - 790947335;
    public /* synthetic */ int resetTextPosTo = cK968.K[4] ^ (-903688167);

    public void setString(String llllIlIlIIIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (llllIlIlIIIIIlI == null) {
                throw new NullPointerException();
            }
            this.text = llllIlIlIIIIIlI;
        }
    }

    public int paintContent(Graphics llllIlIIlllIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Font defaultFont = Font.getDefaultFont();
        synchronized (this.instance) {
            int iStringWidth = defaultFont.stringWidth(this.text) + PAINT_GAP;
            llllIlIIlllIIlI.drawString(this.text, this.textPos, ((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688178);
            int llllIlIIlllIlII = this.textPos + iStringWidth;
            DisplayAccess llllIlIIlllIllI = MIDletBridge.getMIDletAccess().getDisplayAccess();
            while (llllIlIIlllIlII < llllIlIIlllIllI.getCurrent().getWidth()) {
                llllIlIIlllIIlI.drawString(this.text, llllIlIIlllIlII, ((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648920);
                llllIlIIlllIlII += iStringWidth;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            if (this.textPos + iStringWidth < 0) {
                this.resetTextPosTo = this.textPos + iStringWidth;
            }
        }
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
        return defaultFont.getHeight();
    }

    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return Font.getDefaultFont().getHeight();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Ticker(String llllIlIlIIIlIll) {
        this.instance = null;
        if (llllIlIlIIIlIll == null) {
            throw new NullPointerException();
        }
        this.instance = this;
        this.text = llllIlIlIIIlIll;
    }

    public String getString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.text;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
