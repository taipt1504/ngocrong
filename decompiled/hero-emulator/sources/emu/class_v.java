package emu;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.Item;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_v.class */
public class class_v extends Item {
    public /* synthetic */ class_w d;
    public /* synthetic */ Image c;

    @Override // javax.microedition.lcdui.Item
    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.c == null || this.c.getHeight() <= this.d.b()) {
            return this.d.b();
        }
        int height = this.c.getHeight();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return height;
    }

    public final void b(boolean lIIlllIIlIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.d.a(lIIlllIIlIIlll);
        }
    }

    @Override // javax.microedition.lcdui.Item
    public int paint(Graphics lIIlllIIIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.d == null) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        if (this.c != null) {
            lIIlllIIIlllll.drawImage(this.c, cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648920);
            lIIlllIIIlllll.translate(this.c.getWidth() + (cK968.K[5] - 1168746789), cK968.K[4] - 903688166);
        }
        int lIIlllIIlIIIIl = this.d.a(lIIlllIIIlllll);
        if (this.c != null) {
            lIIlllIIIlllll.translate((-this.c.getWidth()) - (cK968.K[7] ^ 249687423), ((cK968.K[12] ^ 401) + 864) ^ 1055414159);
        }
        return lIIlllIIlIIIIl;
    }

    public class_v(String lIIlllIlIIIIII, Image lIIlllIIllllll, String lIIlllIIlllllI) {
        super(lIIlllIlIIIIII);
        this.d = new class_w(lIIlllIIlllllI);
        a(lIIlllIIllllll);
    }

    public final void a(String lIIlllIIllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.d.a(lIIlllIIllIIII);
        }
    }

    public void a(Image lIIlllIIllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.c = lIIlllIIllIllI;
        if (this.c != null) {
            this.d.c(lIIlllIIllIllI.getWidth() + (((cK968.K[11] + 249) ^ 885) - 790947333));
        }
    }
}
