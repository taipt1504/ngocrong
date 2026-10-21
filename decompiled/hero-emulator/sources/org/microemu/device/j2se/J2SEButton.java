package org.microemu.device.j2se;

import emu.cK968;
import java.util.Hashtable;
import java.util.StringTokenizer;
import org.microemu.device.impl.Button;
import org.microemu.device.impl.ButtonDetaultDeviceKeyCodes;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.Shape;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/J2SEButton.class */
public class J2SEButton implements Button {
    public /* synthetic */ int g;
    public static /* synthetic */ Class i;
    public /* synthetic */ int[] e;
    public /* synthetic */ String b;
    public /* synthetic */ boolean a;
    public /* synthetic */ Hashtable h;
    public /* synthetic */ String f;
    public /* synthetic */ ButtonName c;
    public /* synthetic */ Shape d;
    private static short[] fD = new short[39];

    /* JADX WARN: Type inference failed for: r0v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v32, types: [boolean, int] */
    public boolean isChar(char lIllIIlIIIlIII, int lIllIIlIIIIlll) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.h == null) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        char lIllIIlIIIlIII2 = Character.toLowerCase(lIllIIlIIIlIII);
        char[] chars = getChars(lIllIIlIIIIlll);
        if (chars != null) {
            int lIllIIlIIIlIll = cK968.K[4] ^ 903688166;
            while (lIllIIlIIIlIll < chars.length) {
                if (lIllIIlIIIlIII2 == Character.toLowerCase(chars[lIllIIlIIIlIll])) {
                    return ((cK968.K[4] + 520) ^ 94) - 903688623;
                }
                lIllIIlIIIlIll++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        return cK968.K[14] - 586648940;
    }

    public static int a(String lIllIIIlllIIll) {
        int lIllIIIlllIIII;
        Class clsB;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            if (i == null) {
                clsB = b(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688177, ((cK968.K[4] + 520) ^ 94) - 903645307));
                i = clsB;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                clsB = i;
            }
            lIllIIIlllIIII = clsB.getField(lIllIIIlllIIll).getInt(null);
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable th) {
            try {
                lIllIIIlllIIII = Integer.parseInt(lIllIIIlllIIll);
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (NumberFormatException e) {
                lIllIIIlllIIII = cK968.K[14] - 586648941;
            }
        }
        return lIllIIIlllIIII;
    }

    public int[] getKeyboardKeyCodes() {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return this.e;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r8v4, types: [boolean, int] */
    public J2SEButton(ButtonName lIllIIllIllIlI) {
        this(((cK968.K[11] + 249) ^ 885) - 790927333, lIllIIllIllIlI.getName(), (Shape) null, cK968.K[4] ^ (-1243795482), (String) null, (String) null, (Hashtable) null, ((cK968.K[4] + 520) ^ 94) - 903688624);
    }

    public String getName() {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return this.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public boolean isModeChange() {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return this.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public ButtonName getFunctionalName() {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return this.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public char[] getKeyboardCharCodes() {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.f != null) {
            return this.f.toCharArray();
        }
        char[] cArr = new char[((cK968.K[11] + 249) ^ 885) - 790947335];
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
        return cArr;
    }

    static {
        mS_i0(fD);
    }

    public int getKeyboardKey() {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.e.length != 0) {
            return this.e[cK968.K[4] ^ 903688166];
        }
        int i3 = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
        return i3;
    }

    public static Class b(String lIllIIIllIlIlI) throws Throwable {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lIllIIIllIlIlI);
        } catch (ClassNotFoundException lIllIIIllIlIII) {
            throw new NoClassDefFoundError().initCause(lIllIIIllIlIII);
        }
    }

    public char[] getChars(int lIllIIlIIlIlIl) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        char[] lIllIIlIIlIlII = null;
        switch (lIllIIlIIlIlIl) {
            case 1:
                lIllIIlIIlIlII = (char[]) this.h.get(mS(((cK968.K[11] + 249) ^ 885) - 790947312, cK968.K[4] ^ 903688165, ((cK968.K[4] + 520) ^ 94) - 903644836));
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 2:
                lIllIIlIIlIlII = (char[]) this.h.get(mS(cK968.K[14] - 586648914, cK968.K[5] - 1168746788, cK968.K[4] - 903644267));
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 3:
                lIllIIlIIlIlII = (char[]) this.h.get(mS(cK968.K[7] ^ 249687392, ((cK968.K[12] ^ 401) + 864) ^ 1055414156, ((cK968.K[6] + 244) ^ 242) - 368077648));
                break;
        }
        if (lIllIIlIIlIlII == null) {
            lIllIIlIIlIlII = (char[]) this.h.get(mS(((cK968.K[6] + 388) ^ 247) - 368122255, (-1518186685) + cK968.K[9], cK968.K[3] ^ 954794963));
        }
        if (lIllIIlIIlIlII == null) {
            lIllIIlIIlIlII = new char[cK968.K[13] - 570463775];
        }
        return lIllIIlIIlIlII;
    }

    public int getKeyCode() {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return this.g;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r1v22, types: [boolean] */
    public J2SEButton(int lIllIIllIIIIll, String lIllIIllIIIIlI, Shape lIllIIllIIIIIl, int lIllIIllIIIIII, String lIllIIlIllllll, String lIllIIlIlllllI, Hashtable lIllIIlIllllIl, boolean lIllIIlIllllII) {
        J2SEButton lIllIIlIlllIll;
        ?? r18;
        this.b = lIllIIllIIIIlI;
        this.d = lIllIIllIIIIIl;
        if (lIllIIllIIIIll >= ((cK968.K[11] + 249) ^ 885) - 790927333) {
            this.c = ButtonName.getButtonName(lIllIIllIIIIlI);
        } else {
            this.c = J2SEButtonDefaultKeyCodes.getBackwardCompatibleName(a(lIllIIlIllllll));
            if (this.c == null) {
                this.c = ButtonName.getButtonName(lIllIIllIIIIlI);
            }
        }
        if (lIllIIllIIIIll >= (cK968.K[4] ^ 903700932)) {
            lIllIIlIlllIll = this;
            r18 = lIllIIlIllllII;
        } else {
            lIllIIlIlllIll = this;
            r18 = this.c == ButtonName.KEY_POUND ? ((cK968.K[4] + 520) ^ 94) - 903688623 : cK968.K[14] - 586648940;
        }
        lIllIIlIlllIll.a = r18;
        if (lIllIIllIIIIII == cK968.K[5] - (-978736857)) {
            this.g = ButtonDetaultDeviceKeyCodes.getKeyCode(this.c);
        } else {
            this.g = lIllIIllIIIIII;
        }
        if (lIllIIlIllllll != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(lIllIIlIllllll, mS(cK968.K[4] - 903688128, cK968.K[7] ^ 249687420, ((cK968.K[12] ^ 401) + 864) ^ 1055455902));
            while (stringTokenizer.hasMoreTokens()) {
                int lIllIIllIIIllI = a(stringTokenizer.nextToken());
                if (lIllIIllIIIllI != ((cK968.K[6] + 244) ^ 242) - 368121915) {
                    if (this.e == null) {
                        this.e = new int[((cK968.K[6] + 388) ^ 247) - 368122286];
                    } else {
                        int[] iArr = new int[this.e.length + (-1518186690) + cK968.K[9]];
                        System.arraycopy(this.e, cK968.K[3] ^ 954838593, iArr, cK968.K[13] - 570463775, this.e.length);
                        this.e = iArr;
                    }
                    this.e[this.e.length - (((cK968.K[2] + 714) ^ 165) - 1318589270)] = lIllIIllIIIllI;
                }
            }
        }
        if (this.e == null || this.e.length == 0) {
            this.e = J2SEButtonDefaultKeyCodes.getKeyCodes(this.c);
        }
        if (lIllIIlIlllllI != null) {
            this.f = lIllIIlIlllllI;
        } else {
            this.f = J2SEButtonDefaultKeyCodes.getCharCodes(this.c);
        }
        this.h = lIllIIlIllllIl;
    }

    public Shape getShape() {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return this.d;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 11818;
        sArr[1] = -2976;
        sArr[2] = 28123;
        sArr[3] = -28572;
        sArr[4] = -13209;
        sArr[5] = -20411;
        sArr[6] = 26176;
        sArr[7] = 14995;
        sArr[8] = -29069;
        sArr[9] = 20708;
        sArr[10] = -5164;
        sArr[11] = -19813;
        sArr[12] = -12241;
        sArr[13] = 6694;
        sArr[14] = 10635;
        sArr[15] = -14466;
        sArr[16] = -10694;
        sArr[17] = -19376;
        sArr[18] = 30186;
        sArr[19] = -22444;
        sArr[20] = 5205;
        sArr[21] = 18517;
        sArr[22] = -463;
        sArr[23] = 562;
        sArr[24] = 24200;
        sArr[25] = -12041;
        sArr[26] = -11341;
        sArr[27] = 2698;
        sArr[28] = 10252;
        sArr[29] = -24108;
        sArr[30] = 14605;
        sArr[31] = -2259;
        sArr[32] = 24079;
        sArr[33] = -21375;
        sArr[34] = -20994;
        sArr[35] = 6213;
        sArr[36] = 15424;
        sArr[37] = 8316;
        sArr[38] = 11735;
    }

    private static String mS(int i2, int i3, int i4) {
        char[] cArr = new char[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = (cK968.K[(i2 + i5) & 15] ^ (i4 + (i5 * 31))) & 65535;
            int i7 = (fD[i2 + i5] - ((i5 & 7) * 13)) & 65535;
            cArr[i5] = (char) ((((i7 << 5) | (i7 >>> 11)) & 65535) ^ i6);
        }
        return new String(cArr);
    }
}
