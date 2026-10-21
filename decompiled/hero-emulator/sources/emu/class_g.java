package emu;

import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_g.class */
public class class_g extends class_v {
    public /* synthetic */ boolean a;
    public /* synthetic */ Image e;
    public final /* synthetic */ ChoiceGroup f;
    public /* synthetic */ Font b;

    @Override // emu.class_v, javax.microedition.lcdui.Item
    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlIIllIllIlIII = ((cK968.K[11] + 249) ^ 885) - 790947335;
        if (this.e != null) {
            lIlIIllIllIlIII = this.e.getHeight();
        }
        if (this.c != null && this.c.getHeight() > lIlIIllIllIlIII) {
            lIlIIllIllIlIII = this.c.getHeight();
        }
        if (this.d.b() > lIlIIllIllIlIII) {
            lIlIIllIllIlIII = this.d.b();
        }
        return lIlIIllIllIlIII;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    public class_g(ChoiceGroup lIlIIllIlllllII, String lIlIIllIllllIll, Image lIlIIllIllllIlI, String lIlIIllIllllIIl) {
        super((String) null, lIlIIllIllllIlI, lIlIIllIllllIIl);
        this.f = lIlIIllIlllllII;
        a((boolean) (((cK968.K[11] + 249) ^ 885) - 790947335));
        this.b = Font.getDefaultFont();
    }

    @Override // emu.class_v
    public final void a(Image lIlIIllIlllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.c = lIlIIllIlllIIII;
        int lIlIIllIllIllll = ((cK968.K[11] + 249) ^ 885) - 790947335;
        if (this.e != null) {
            lIlIIllIllIllll = (cK968.K[4] ^ 903688166) + this.e.getWidth();
        }
        if (this.c != null) {
            lIlIIllIllIllll += lIlIIllIlllIIII.getWidth();
        }
        if (lIlIIllIllIllll > 0) {
            lIlIIllIllIllll += 2;
        }
        this.d.c(lIlIIllIllIllll);
    }

    public final void a(boolean lIlIIllIlIlIllI) {
        Image imageAccess$300;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.a = lIlIIllIlIlIllI;
        if (this.f.choiceType == ((cK968.K[11] + 249) ^ 885) - 790947332 || this.f.choiceType == (cK968.K[4] ^ 903688162)) {
            return;
        }
        if (((cK968.K[4] + 520) ^ 94) - 903688623 == this.f.choiceType) {
            if (lIlIIllIlIlIllI) {
                imageAccess$300 = ChoiceGroup.access$000();
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                imageAccess$300 = ChoiceGroup.access$100();
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        } else if (lIlIIllIlIlIllI) {
            imageAccess$300 = ChoiceGroup.access$200();
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            imageAccess$300 = ChoiceGroup.access$300();
        }
        this.e = imageAccess$300;
    }

    @Override // emu.class_v, javax.microedition.lcdui.Item
    public int paint(Graphics lIlIIllIlIllllI) {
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
        int lIlIIllIlIllIll = cK968.K[4] ^ 903688166;
        if (this.e != null) {
            lIlIIllIlIllllI.drawImage(this.e, ((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648940, cK968.K[5] - 1168746771);
            if (this.c != null) {
                lIlIIllIlIllIll = this.e.getWidth();
                lIlIIllIlIllllI.translate(this.e.getWidth(), cK968.K[4] - 903688166);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                lIlIIllIlIllIll = this.e.getWidth() + (cK968.K[7] ^ 249687423);
                lIlIIllIlIllllI.translate(this.e.getWidth() + (((cK968.K[12] ^ 401) + 864) ^ 1055414157), ((cK968.K[6] + 244) ^ 242) - 368121914);
            }
        }
        if (this.c != null) {
            lIlIIllIlIllIll += this.c.getWidth() + (((cK968.K[6] + 388) ^ 247) - 368122285);
            lIlIIllIlIllllI.drawImage(this.c, (-1518186691) + cK968.K[9], cK968.K[3] ^ 954838593, cK968.K[13] - 570463755);
            lIlIIllIlIllllI.translate(this.c.getWidth() + (((cK968.K[2] + 714) ^ 165) - 1318589269), cK968.K[12] ^ 1055413694);
        }
        int iA = this.d.a(lIlIIllIlIllllI);
        if (lIlIIllIlIllIll != 0) {
            lIlIIllIlIllllI.translate(-lIlIIllIlIllIll, cK968.K[9] - 1518186691);
        }
        return iA;
    }
}
