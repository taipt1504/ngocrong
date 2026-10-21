package javax.microedition.lcdui;

import emu.cK968;
import emu.class_w;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/Screen.class */
public abstract class Screen extends Displayable {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v66, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // javax.microedition.lcdui.Displayable
    public final void paint(Graphics lIIlIIIlIllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIlIIIlIllIllI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        if (this.viewPortY == 0) {
            this.currentDisplay.setScrollUp(cK968.K[4] ^ 903688166);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            this.currentDisplay.setScrollUp(((cK968.K[4] + 520) ^ 94) - 903688623);
        }
        lIIlIIIlIllIlll.setGrayScale(cK968.K[14] - 586648685);
        lIIlIIIlIllIlll.fillRect(cK968.K[5] - 1168746791, cK968.K[4] - 903688166, getWidth(), getHeight());
        lIIlIIIlIllIlll.setGrayScale(cK968.K[7] ^ 249687421);
        if (getTicker() != null) {
            lIIlIIIlIllIllI = (((cK968.K[12] ^ 401) + 864) ^ 1055414159) + getTicker().paintContent(lIIlIIIlIllIlll);
        }
        lIIlIIIlIllIlll.translate(((cK968.K[6] + 244) ^ 242) - 368121914, lIIlIIIlIllIllI);
        int i3 = lIIlIIIlIllIllI;
        class_w lIIlIIIlIllIlII = new class_w(getTitle());
        int iA = lIIlIIIlIllIllI + lIIlIIIlIllIlII.a(lIIlIIIlIllIlll);
        lIIlIIIlIllIlll.drawLine(((cK968.K[6] + 388) ^ 247) - 368122287, lIIlIIIlIllIlII.b(), getWidth(), lIIlIIIlIllIlII.b());
        int lIIlIIIlIllIllI2 = iA + 1;
        lIIlIIIlIllIlll.translate((-1518186691) + cK968.K[9], lIIlIIIlIllIllI2 - i3);
        lIIlIIIlIllIlll.setClip(cK968.K[3] ^ 954838593, cK968.K[13] - 570463775, getWidth(), getHeight() - lIIlIIIlIllIllI2);
        lIIlIIIlIllIlll.translate(((cK968.K[2] + 714) ^ 165) - 1318589271, -this.viewPortY);
        int iPaintContent = lIIlIIIlIllIllI2 + paintContent(lIIlIIIlIllIlll);
        lIIlIIIlIllIlll.translate(cK968.K[12] ^ 1055413694, this.viewPortY);
        if (iPaintContent - this.viewPortY > getHeight()) {
            this.currentDisplay.setScrollDown(cK968.K[9] - 1518186690);
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            this.currentDisplay.setScrollDown(((cK968.K[9] ^ 808) + 936) ^ 1518188435);
        }
        lIIlIIIlIllIlll.translate(((cK968.K[0] + 194) ^ 441) - 1240755557, -lIIlIIIlIllIllI2);
    }

    @Override // javax.microedition.lcdui.Displayable
    public void keyRepeated(int lIIlIIIllIIIIII) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            keyPressed(lIIlIIIllIIIIII);
        }
    }

    public abstract int paintContent(Graphics graphics);

    public abstract int traverse(int i, int i2, int i3);

    public void scroll(int lIIlIIIllIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.viewPortY += traverse(lIIlIIIllIIllll, this.viewPortY, this.viewPortY + this.viewPortHeight);
            repaint();
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void keyPressed(int lIIlIIIllIIlIIl) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIlIIIllIIlIIl2 = Display.getGameAction(lIIlIIIllIIlIIl);
        if (lIIlIIIllIIlIIl2 == ((cK968.K[11] + 249) ^ 885) - 790947334 || lIIlIIIllIIlIIl2 == (cK968.K[4] ^ 903688160)) {
            this.viewPortY += traverse(lIIlIIIllIIlIIl2, this.viewPortY, this.viewPortY + this.viewPortHeight);
            repaint();
        }
    }

    public Screen(String lIIlIIIllIlIIll) {
        super(lIIlIIIllIlIIll);
    }

    @Override // javax.microedition.lcdui.Displayable
    public void hideNotify() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.hideNotify();
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void showNotify() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.viewPortY = ((cK968.K[11] + 249) ^ 885) - 790947335;
            super.showNotify();
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void repaint() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.repaint();
        }
    }
}
