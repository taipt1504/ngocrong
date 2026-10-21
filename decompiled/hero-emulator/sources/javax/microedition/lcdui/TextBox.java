package javax.microedition.lcdui;

import emu.cK968;
import emu.class_w;
import emu.class_x;
import org.microemu.device.DeviceFactory;
import org.microemu.device.InputMethod;
import org.microemu.device.InputMethodListener;
import org.microemu.device.ui.TextBoxUI;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/TextBox.class */
public class TextBox extends Screen {
    public /* synthetic */ TextField tf;
    public /* synthetic */ InputMethodListener inputMethodListener;
    private static short[] fD = new short[47];

    public void insert(char[] lIIlIllIIIlllII, int lIIlIllIIIllIll, int lIIlIllIIIllIlI, int lIIlIllIIIllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.tf.insert(lIIlIllIIIlllII, lIIlIllIIIllIll, lIIlIllIIIllIlI, lIIlIllIIIllIIl);
        }
    }

    public int getMaxSize() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.tf.getMaxSize();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setString(String lIIlIlIlllIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.ui == null || !this.ui.getClass().getName().equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688137, ((cK968.K[4] + 520) ^ 94) - 903644595))) {
            this.tf.setString(lIIlIlIlllIllIl);
            return;
        }
        ((TextBoxUI) this.ui).setString(lIIlIlIlllIllIl);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public String getString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.ui == null || !this.ui.getClass().getName().equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688137, ((cK968.K[4] + 520) ^ 94) - 903644595))) {
            return this.tf.getString();
        }
        String string = ((TextBoxUI) this.ui).getString();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16, types: [boolean, int] */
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
    @Override // javax.microedition.lcdui.Screen, javax.microedition.lcdui.Displayable
    public void showNotify() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.showNotify();
        InputMethod lIIlIlIllIIlIlI = DeviceFactory.getDevice().getInputMethod();
        lIIlIlIllIIlIlI.setInputMethodListener(this.inputMethodListener);
        lIIlIlIllIIlIlI.setMaxSize(getMaxSize());
        setCaretPosition(getString().length());
        this.tf.setCaretVisible(((cK968.K[11] + 249) ^ 885) - 790947334);
    }

    public void setCaretPosition(int lIIlIlIllIlIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.tf.setCaretPosition(lIIlIlIllIlIIlI);
        class_w class_wVar = this.tf.stringComponent;
        if (class_wVar.b(lIIlIlIllIlIIlI) >= this.viewPortY) {
            if (class_wVar.b(lIIlIlIllIlIIlI) + class_w.a() > (this.viewPortY + this.viewPortHeight) - (((cK968.K[11] + 249) ^ 885) - 790947329)) {
                this.viewPortY = (class_wVar.b(lIIlIlIllIlIIlI) + class_w.a()) - (this.viewPortHeight - (cK968.K[4] ^ 903688160));
            }
        } else {
            this.viewPortY = class_wVar.b(lIIlIlIllIlIIlI);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public void setChars(char[] lIIlIllIIIIIlIl, int lIIlIllIIIIIlII, int lIIlIllIIIIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.tf.setChars(lIIlIllIIIIIlIl, lIIlIllIIIIIlII, lIIlIllIIIIIIll);
        }
    }

    public TextBox(String lIIlIllIlIIIllI, String lIIlIllIlIIIlIl, int lIIlIllIlIIIlII, int lIIlIllIIlllllI) {
        super(lIIlIllIlIIIllI);
        this.inputMethodListener = new class_x(this);
        this.tf = new TextField((String) null, lIIlIllIlIIIlIl, lIIlIllIlIIIlII, lIIlIllIIlllllI);
        super.setUI(DeviceFactory.getDevice().getUIFactory().createTextBoxUI(this));
    }

    @Override // javax.microedition.lcdui.Screen, javax.microedition.lcdui.Displayable
    public void hideNotify() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            DeviceFactory.getDevice().getInputMethod().removeInputMethodListener(this.inputMethodListener);
            super.hideNotify();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // javax.microedition.lcdui.Screen
    public int traverse(int lIIlIlIllIIIIlI, int lIIlIlIllIIIIIl, int lIIlIlIllIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIlIlIllIIIIlI2 = this.tf.traverse(lIIlIlIllIIIIlI, lIIlIlIllIIIIIl, lIIlIlIllIIIIII, ((cK968.K[11] + 249) ^ 885) - 790947334);
        if (lIIlIlIllIIIIlI2 != (cK968.K[4] ^ 1243795481)) {
            return lIIlIlIllIIIIlI2;
        }
        int i2 = ((cK968.K[4] + 520) ^ 94) - 903688624;
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
        return i2;
    }

    public int getChars(char[] lIIlIllIIlIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.tf.getChars(lIIlIllIIlIlllI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setConstraints(int lIIlIlIlllllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.tf.setConstraints(lIIlIlIlllllIll);
        }
    }

    public int setMaxSize(int lIIlIlIllllIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.tf.setMaxSize(lIIlIlIllllIIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void setTitle(String lIIlIlIlllIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.setTitle(lIIlIlIlllIIlIl);
        }
    }

    static {
        mS_i0(fD);
    }

    public int getCaretPosition() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.ui == null || !this.ui.getClass().getName().equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688137, ((cK968.K[4] + 520) ^ 94) - 903644595))) {
            return this.tf.getCaretPosition();
        }
        int caretPosition = ((TextBoxUI) this.ui).getCaretPosition();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return caretPosition;
    }

    public void setInitialInputMode(String str) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public void delete(int lIIlIllIIlllIIl, int lIIlIllIIlllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.tf.delete(lIIlIllIIlllIIl, lIIlIllIIlllIII);
        }
    }

    public int getConstraints() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.tf.getConstraints();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void insert(String lIIlIllIIIIllll, int lIIlIllIIIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.tf.insert(lIIlIllIIIIllll, lIIlIllIIIIlllI);
        }
    }

    public int size() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.tf.size();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void setTicker(Ticker ticker) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // javax.microedition.lcdui.Screen
    public int paintContent(Graphics lIIlIlIllIllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lIIlIlIllIllIIl.translate(((cK968.K[11] + 249) ^ 885) - 790947335, this.viewPortY);
        lIIlIlIllIllIIl.drawRect(cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903688623, getWidth() - (cK968.K[14] - 586648937), this.viewPortHeight - (cK968.K[5] - 1168746788));
        lIIlIlIllIllIIl.setClip(cK968.K[4] - 903688163, cK968.K[7] ^ 249687422, getWidth() - (((cK968.K[12] ^ 401) + 864) ^ 1055414153), this.viewPortHeight - (((cK968.K[6] + 244) ^ 242) - 368121908));
        lIIlIlIllIllIIl.translate(((cK968.K[6] + 388) ^ 247) - 368122284, (-1518186688) + cK968.K[9]);
        lIIlIlIllIllIIl.translate(cK968.K[3] ^ 954838593, -this.viewPortY);
        this.tf.paintContent(lIIlIlIllIllIIl);
        return this.tf.stringComponent.b() + (cK968.K[13] - 570463769);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 17980;
        sArr[1] = 11398;
        sArr[2] = -23035;
        sArr[3] = -22472;
        sArr[4] = -27565;
        sArr[5] = -20369;
        sArr[6] = 1574;
        sArr[7] = -13719;
        sArr[8] = 17991;
        sArr[9] = -28422;
        sArr[10] = -3174;
        sArr[11] = -3471;
        sArr[12] = 4091;
        sArr[13] = 29216;
        sArr[14] = 26963;
        sArr[15] = -145;
        sArr[16] = 11788;
        sArr[17] = 17526;
        sArr[18] = 22037;
        sArr[19] = 30762;
        sArr[20] = 3137;
        sArr[21] = 22655;
        sArr[22] = -18922;
        sArr[23] = 27257;
        sArr[24] = -2473;
        sArr[25] = 8458;
        sArr[26] = 13226;
        sArr[27] = -21889;
        sArr[28] = 22537;
        sArr[29] = -19952;
        sArr[30] = -5788;
        sArr[31] = 22369;
        sArr[32] = 19997;
        sArr[33] = -25485;
        sArr[34] = 3364;
        sArr[35] = -24297;
        sArr[36] = -19150;
        sArr[37] = -9974;
        sArr[38] = -17018;
        sArr[39] = 29512;
        sArr[40] = -346;
        sArr[41] = 6159;
        sArr[42] = -29830;
        sArr[43] = 8912;
        sArr[44] = -16552;
        sArr[45] = -11910;
        sArr[46] = 21043;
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
