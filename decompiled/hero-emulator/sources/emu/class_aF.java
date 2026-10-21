package emu;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.PlainDocument;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aF.class */
public final class class_aF extends PlainDocument {
    public final /* synthetic */ class_aE a;

    public final void insertString(int llIIlllIIlIIllI, String llIIlllIIlIIlIl, AttributeSet llIIlllIIlIIlII) throws BadLocationException {
        int i;
        int i2;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIlllIIlIIlIl != null) {
            char[] charArray = llIIlllIIlIIlIl.toCharArray();
            int llIIlllIIlIlIlI = ((cK968.K[11] + 249) ^ 885) - 790947335;
            while (llIIlllIIlIlIlI < charArray.length) {
                if (!Character.isDigit(charArray[llIIlllIIlIlIlI])) {
                    return;
                }
                llIIlllIIlIlIlI++;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            String llIIlllIIlIlIII = getText(cK968.K[4] ^ 903688166, getLength());
            super.insertString(llIIlllIIlIIllI, llIIlllIIlIIlIl, llIIlllIIlIIlII);
            int i5 = Integer.parseInt(getText(((cK968.K[4] + 520) ^ 94) - 903688624, getLength()));
            if (i5 < class_aE.a(this.a)) {
                i = cK968.K[14] - 586648939;
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i = cK968.K[5] - 1168746791;
            }
            if (i5 > class_aE.b(this.a)) {
                i2 = cK968.K[4] - 903688165;
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i2 = cK968.K[7] ^ 249687421;
            }
            if ((i | i2) != 0) {
                replace(((cK968.K[12] ^ 401) + 864) ^ 1055414159, getLength(), llIIlllIIlIlIII, llIIlllIIlIIlII);
            }
        }
    }

    public class_aF(class_aE llIIlllIIllIIll) {
        this.a = llIIlllIIllIIll;
    }
}
