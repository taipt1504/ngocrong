package javax.microedition.lcdui;

import emu.cK968;
import emu.class_w;
import emu.class_y;
import org.microemu.device.DeviceFactory;
import org.microemu.device.InputMethod;
import org.microemu.device.InputMethodListener;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/TextField.class */
public class TextField extends Item {
    public /* synthetic */ boolean caretVisible;
    public /* synthetic */ int maxSize;
    public static final /* synthetic */ int INITIAL_CAPS_SENTENCE;
    public static final /* synthetic */ int NON_PREDICTIVE;
    public static final /* synthetic */ int PHONENUMBER;
    public static final /* synthetic */ int DECIMAL;
    public static final /* synthetic */ int SENSITIVE;
    public /* synthetic */ InputMethodListener inputMethodListener;
    public static final /* synthetic */ int EMAILADDR;
    public /* synthetic */ String field;
    public static final /* synthetic */ int NUMERIC;
    public static final /* synthetic */ int ANY;
    public /* synthetic */ int constraints;
    public /* synthetic */ int caret;
    public static final /* synthetic */ int CONSTRAINT_MASK;
    public /* synthetic */ class_w stringComponent;
    public static final /* synthetic */ int PASSWORD;
    public static final /* synthetic */ int URL;
    public static final /* synthetic */ int INITIAL_CAPS_WORD;
    public static final /* synthetic */ int UNEDITABLE;
    private static short[] fD = new short[32];

    @Override // javax.microedition.lcdui.Item
    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return super.getHeight() + this.stringComponent.b() + (((cK968.K[11] + 249) ^ 885) - 790947327);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getConstraints() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.constraints;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v25, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v39, types: [boolean, int] */
    public void setString(String lIlllIIllIlllII, int lIlllIIllIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!InputMethod.validate(lIlllIIllIlllII, this.constraints)) {
            throw new IllegalArgumentException();
        }
        if (lIlllIIllIlllII == null) {
            this.field = "";
            this.stringComponent.a("");
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            if (lIlllIIllIlllII.length() > this.maxSize) {
                throw new IllegalArgumentException();
            }
            this.field = lIlllIIllIlllII;
            if ((this.constraints & (((cK968.K[11] + 249) ^ 885) - 790881799)) == 0) {
                this.stringComponent.a(lIlllIIllIlllII);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                int lIlllIIllIlllll = cK968.K[4] ^ 903688166;
                while (lIlllIIllIlllll < lIlllIIllIlllII.length()) {
                    stringBuffer.append((char) (((cK968.K[4] + 520) ^ 94) - 903688582));
                    lIlllIIllIlllll++;
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                this.stringComponent.a(stringBuffer.toString());
            }
        }
        setCaretPosition(lIlllIIllIllIll);
        setCaretVisible(cK968.K[14] - 586648940);
        repaint();
    }

    public void setString(String lIlllIIlllIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            setString(lIlllIIlllIIlll, lIlllIIlllIIlll.length());
        }
    }

    static {
        mS_i0(fD);
        ANY = 0;
        INITIAL_CAPS_WORD = 1048576;
        EMAILADDR = 1;
        SENSITIVE = 262144;
        PASSWORD = 65536;
        DECIMAL = 5;
        CONSTRAINT_MASK = 65535;
        NUMERIC = 2;
        UNEDITABLE = 131072;
        PHONENUMBER = 3;
        INITIAL_CAPS_SENTENCE = 2097152;
        NON_PREDICTIVE = 524288;
        URL = 4;
    }

    public void setChars(char[] lIlllIIllIIlIII, int lIlllIIllIIIlll, int lIlllIIllIIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlllIIllIIlIII == null) {
            setString("");
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            if (lIlllIIllIIIllI > this.maxSize) {
                throw new IllegalArgumentException();
            }
            String lIlllIIllIIlIlI = new String(lIlllIIllIIlIII, lIlllIIllIIIlll, lIlllIIllIIIllI);
            if (!InputMethod.validate(lIlllIIllIIlIlI, this.constraints)) {
                throw new IllegalArgumentException();
            }
            setString(lIlllIIllIIlIlI);
        }
        repaint();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19, types: [boolean, int] */
    @Override // javax.microedition.lcdui.Item
    public void setFocus(boolean lIlllIIIIllIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.setFocus(lIlllIIIIllIIlI);
        if (!lIlllIIIIllIIlI) {
            DeviceFactory.getDevice().getInputMethod().removeInputMethodListener(this.inputMethodListener);
            setCaretVisible(cK968.K[4] ^ 903688166);
            return;
        }
        InputMethod inputMethod = DeviceFactory.getDevice().getInputMethod();
        inputMethod.setInputMethodListener(this.inputMethodListener);
        inputMethod.setMaxSize(getMaxSize());
        setCaretVisible(((cK968.K[11] + 249) ^ 885) - 790947334);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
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

    public int getChars(char[] lIlllIIllIlIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlllIIllIlIIlI.length < this.field.length()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        getString().getChars(((cK968.K[11] + 249) ^ 885) - 790947335, this.field.length(), lIlllIIllIlIIlI, cK968.K[4] ^ 903688166);
        return this.field.length();
    }

    @Override // javax.microedition.lcdui.Item
    public int traverse(int lIlllIIIlIlIlIl, int lIlllIIIlIlIlII, int lIlllIIIlIlIIll, boolean z) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlllIIIlIlIlIl == ((cK968.K[11] + 249) ^ 885) - 790947334) {
            if (lIlllIIIlIlIlII <= 0) {
                return cK968.K[4] ^ 1243795481;
            }
            int i2 = -lIlllIIIlIlIlII;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
            return i2;
        }
        if (lIlllIIIlIlIlIl != ((cK968.K[4] + 520) ^ 94) - 903688618) {
            return cK968.K[5] - 1168746791;
        }
        if (getHeight() <= lIlllIIIlIlIIll) {
            return cK968.K[14] - (-1560834707);
        }
        int height = getHeight() - lIlllIIIlIlIIll;
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
        return height;
    }

    @Override // javax.microedition.lcdui.Item
    public void paintContent(Graphics lIlllIIIllIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.stringComponent.a(lIlllIIIllIlIll);
        if (this.caretVisible) {
            int lIlllIIIllIlllI = this.stringComponent.a(this.caret);
            int iB = this.stringComponent.b(this.caret);
            lIlllIIIllIlIll.drawLine(lIlllIIIllIlllI, iB, lIlllIIIllIlllI, iB + Font.getDefaultFont().getHeight());
        }
    }

    public void insert(char[] lIlllIIlIlIlllI, int lIlllIIlIlIllIl, int lIlllIIlIlIllII, int lIlllIIlIlIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (lIlllIIlIlIllIl + lIlllIIlIlIllII > lIlllIIlIlIlllI.length) {
                throw new ArrayIndexOutOfBoundsException();
            }
            insert(new String(lIlllIIlIlIlllI, lIlllIIlIlIllIl, lIlllIIlIlIllII), lIlllIIlIlIlIll);
        }
    }

    public void delete(int lIlllIIlIIlllII, int lIlllIIlIIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlllIIlIIlllII + lIlllIIlIIllllI > this.field.length()) {
            throw new StringIndexOutOfBoundsException();
        }
        String lIlllIIlIlIIIIl = lIlllIIlIIlllII > 0 ? getString().substring(((cK968.K[11] + 249) ^ 885) - 790947335, lIlllIIlIIlllII) : "";
        if (lIlllIIlIIlllII + lIlllIIlIIllllI < this.field.length()) {
            lIlllIIlIlIIIIl = lIlllIIlIlIIIIl + getString().substring(lIlllIIlIIlllII + lIlllIIlIIllllI);
        }
        setString(lIlllIIlIlIIIIl);
        repaint();
    }

    public int setMaxSize(int lIlllIIlIIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlllIIlIIlIIll <= 0) {
            throw new IllegalArgumentException();
        }
        if (this.field.length() > lIlllIIlIIlIIll) {
            setString(getString().substring(((cK968.K[11] + 249) ^ 885) - 790947335, lIlllIIlIIlIIll));
        }
        this.maxSize = lIlllIIlIIlIIll;
        return lIlllIIlIIlIIll;
    }

    public void setConstraints(int lIlllIIlIIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if ((lIlllIIlIIIIlll & (((cK968.K[11] + 249) ^ 885) - 790881800)) < 0 || (lIlllIIlIIIIlll & (cK968.K[4] ^ 903729177)) > ((cK968.K[4] + 520) ^ 94) - 903688619) {
            throw new IllegalArgumentException(mS(cK968.K[14] - 586648940, cK968.K[5] - 1168746779, cK968.K[4] - 903645058) + lIlllIIlIIIIlll + mS(cK968.K[7] ^ 249687409, ((cK968.K[12] ^ 401) + 864) ^ 1055414171, ((cK968.K[6] + 244) ^ 242) - 368077954));
        }
        this.constraints = lIlllIIlIIIIlll;
        if (InputMethod.validate(this.field, lIlllIIlIIIIlll)) {
            return;
        }
        setString("");
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Item
    public int paint(Graphics lIlllIIIlllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.paintContent(lIlllIIIlllIlll);
        lIlllIIIlllIlll.translate(((cK968.K[11] + 249) ^ 885) - 790947335, super.getHeight());
        int lIlllIIIlllIllI = lIlllIIIlllIlll.getColor();
        if (!hasFocus()) {
            lIlllIIIlllIlll.setGrayScale(cK968.K[4] ^ 903688089);
        }
        lIlllIIIlllIlll.drawRect(((cK968.K[4] + 520) ^ 94) - 903688623, cK968.K[14] - 586648939, this.owner.getWidth() - (cK968.K[5] - 1168746788), this.stringComponent.b() + (cK968.K[4] - 903688162));
        if (!hasFocus()) {
            lIlllIIIlllIlll.setColor(lIlllIIIlllIllI);
        }
        lIlllIIIlllIlll.translate(cK968.K[7] ^ 249687422, ((cK968.K[12] ^ 401) + 864) ^ 1055414156);
        paintContent(lIlllIIIlllIlll);
        lIlllIIIlllIlll.translate(((cK968.K[6] + 244) ^ 242) - 368121917, ((cK968.K[6] + 388) ^ 247) - 368122290);
        lIlllIIIlllIlll.translate((-1518186691) + cK968.K[9], -super.getHeight());
        return getHeight();
    }

    public TextField(String lIlllIIllllIllI, String lIlllIIllllIlIl, int lIlllIIllllIlII, int lIlllIIllllIIll) {
        super(lIlllIIllllIllI);
        this.inputMethodListener = new class_y(this);
        if (lIlllIIllllIlII <= 0) {
            throw new IllegalArgumentException();
        }
        setConstraints(lIlllIIllllIIll);
        if (!InputMethod.validate(lIlllIIllllIlIl, lIlllIIllllIIll)) {
            throw new IllegalArgumentException();
        }
        this.maxSize = lIlllIIllllIlII;
        this.stringComponent = new class_w();
        if (lIlllIIllllIlIl != null) {
            setString(lIlllIIllllIlIl);
        } else {
            setString("");
        }
        this.stringComponent.c(((cK968.K[11] + 249) ^ 885) - 790947327);
    }

    public void setCaretVisible(boolean lIlllIIIlIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.caretVisible = lIlllIIIlIlllIl;
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    @Override // javax.microedition.lcdui.Item
    public boolean isFocusable() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getCaretPosition() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.caret;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    @Override // javax.microedition.lcdui.Item
    public void pointerPressed(int lIlllIIIlIIIIIl, int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        setCaretVisible(((cK968.K[11] + 249) ^ 885) - 790947334);
        int lIlllIIIIllllll = lIlllIIIlIIIIIl - (cK968.K[4] ^ 903688165);
        if (lIlllIIIIllllll <= 0) {
            setCaretPosition(((cK968.K[4] + 520) ^ 94) - 903688624);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (this.field != null) {
            int length = this.field.length();
            int lIlllIIIlIIIIll = length;
            int lIlllIIIlIIIlIl = cK968.K[14] - 586648940;
            while (lIlllIIIlIIIlIl <= length) {
                if (this.stringComponent.a(lIlllIIIlIIIlIl) >= lIlllIIIIllllll) {
                    lIlllIIIlIIIIll = lIlllIIIlIIIlIl;
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) == 0) {
                        break;
                    } else {
                        throw null;
                    }
                }
                lIlllIIIlIIIlIl++;
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            setCaretPosition(lIlllIIIlIIIIll);
        }
        repaint();
    }

    public String getString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.field;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getMaxSize() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.maxSize;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void insert(String lIlllIIlIllIlll, int lIlllIIlIlllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!InputMethod.validate(lIlllIIlIllIlll, this.constraints)) {
            throw new IllegalArgumentException();
        }
        if (this.field.length() + lIlllIIlIllIlll.length() > this.maxSize) {
            throw new IllegalArgumentException();
        }
        String lIlllIIlIllllII = (lIlllIIlIlllIIl > 0 ? getString().substring(((cK968.K[11] + 249) ^ 885) - 790947335, lIlllIIlIlllIIl) : "") + lIlllIIlIllIlll;
        if (lIlllIIlIlllIIl < this.field.length()) {
            lIlllIIlIllllII = lIlllIIlIllllII + getString().substring(lIlllIIlIlllIIl + (cK968.K[4] ^ 903688167));
        }
        setString(lIlllIIlIllllII);
        repaint();
    }

    public int size() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.field.length();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setCaretPosition(int lIlllIIIllIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.caret = lIlllIIIllIIIll;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -4576;
        sArr[1] = 15466;
        sArr[2] = 9705;
        sArr[3] = -26530;
        sArr[4] = -27537;
        sArr[5] = 20558;
        sArr[6] = 24131;
        sArr[7] = 19068;
        sArr[8] = 1642;
        sArr[9] = 24795;
        sArr[10] = 19391;
        sArr[11] = 662;
        sArr[12] = 14321;
        sArr[13] = 2554;
        sArr[14] = 18769;
        sArr[15] = 1855;
        sArr[16] = 32310;
        sArr[17] = -19268;
        sArr[18] = -10695;
        sArr[19] = -14224;
        sArr[20] = -11239;
        sArr[21] = 8249;
        sArr[22] = -524;
        sArr[23] = -17881;
        sArr[24] = -387;
        sArr[25] = 8496;
        sArr[26] = 21454;
        sArr[27] = 12967;
        sArr[28] = -16445;
        sArr[29] = -24086;
        sArr[30] = -1759;
        sArr[31] = -20687;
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
