package org.microemu.device.j2se;

import emu.cK968;
import emu.class_bO;
import java.util.HashMap;
import java.util.Map;
import org.microemu.device.impl.ButtonName;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/J2SEButtonDefaultKeyCodes.class */
public class J2SEButtonDefaultKeyCodes {
    public static /* synthetic */ Map b;
    public static /* synthetic */ Map a;
    private static short[] fD = new short[12];

    public static ButtonName getBackwardCompatibleName(int lllIlllIlIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (ButtonName) b.get(Integer.valueOf(lllIlllIlIIIIII));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
        a = new HashMap();
        b = new HashMap();
        a(ButtonName.SOFT1, 112);
        a(ButtonName.SOFT2, 113);
        a(ButtonName.SELECT, 10);
        a(ButtonName.UP, 38, 224);
        a(ButtonName.DOWN, 40, 225);
        a(ButtonName.LEFT, 37, 226);
        a(ButtonName.RIGHT, 39, 227);
        a(ButtonName.BACK_SPACE, 8);
        a(ButtonName.DELETE, 12, 127);
        a(ButtonName.KEY_NUM0, 48, 96).b = mS(0, 1, 43155);
        a(ButtonName.KEY_NUM1, 49, 97).b = mS(1, 1, 43192);
        a(ButtonName.KEY_NUM2, 50, 98).b = mS(2, 1, 43229);
        a(ButtonName.KEY_NUM3, 51, 99).b = mS(3, 1, 43010);
        a(ButtonName.KEY_NUM4, 52, 100).b = mS(4, 1, 43047);
        a(ButtonName.KEY_NUM5, 53, 101).b = mS(5, 1, 43084);
        a(ButtonName.KEY_NUM6, 54, 102).b = mS(6, 1, 43121);
        a(ButtonName.KEY_NUM7, 55, 103).b = mS(7, 1, 43414);
        a(ButtonName.KEY_NUM8, 56, 104).b = mS(8, 1, 43451);
        a(ButtonName.KEY_NUM9, 57, 105).b = mS(9, 1, 43488);
        a(ButtonName.KEY_STAR, 106, 151).b = mS(10, 1, 43269);
        a(ButtonName.KEY_POUND, 31, 109).b = mS(11, 1, 43306);
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [byte, int] */
    public static class_bO a(ButtonName lllIlllIlIIlIIl, int lllIlllIlIIlIII, int lllIlllIlIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        class_bO lllIlllIlIIIllI = new class_bO(((cK968.K[11] + 249) ^ 885) - 790947335);
        int[] iArr = new int[cK968.K[4] ^ 903688164];
        iArr[((cK968.K[4] + 520) ^ 94) - 903688624] = lllIlllIlIIlIII;
        iArr[cK968.K[14] - 586648939] = lllIlllIlIIIlll;
        lllIlllIlIIIllI.a = iArr;
        a.put(lllIlllIlIIlIIl, lllIlllIlIIIllI);
        b.put(Integer.valueOf(lllIlllIlIIlIII), lllIlllIlIIlIIl);
        return lllIlllIlIIIllI;
    }

    public static String getCharCodes(ButtonName lllIlllIlIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        class_bO lllIlllIlIllIIl = (class_bO) a.get(lllIlllIlIllIlI);
        if (lllIlllIlIllIIl != null) {
            return lllIlllIlIllIIl.b;
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return "";
    }

    public static int[] getKeyCodes(ButtonName lllIlllIllIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        class_bO class_bo = (class_bO) a.get(lllIlllIllIIIII);
        if (class_bo != null) {
            return class_bo.a;
        }
        int[] iArr = new int[((cK968.K[11] + 249) ^ 885) - 790947335];
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return iArr;
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [byte, int] */
    public static class_bO a(ButtonName lllIlllIlIlIIll, int lllIlllIlIlIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        class_bO lllIlllIlIlIIIl = new class_bO(((cK968.K[11] + 249) ^ 885) - 790947335);
        int[] iArr = new int[cK968.K[4] ^ 903688167];
        iArr[((cK968.K[4] + 520) ^ 94) - 903688624] = lllIlllIlIlIIlI;
        lllIlllIlIlIIIl.a = iArr;
        a.put(lllIlllIlIlIIll, lllIlllIlIlIIIl);
        b.put(Integer.valueOf(lllIlllIlIlIIlI), lllIlllIlIlIIll);
        return lllIlllIlIlIIIl;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -12763;
        sArr[1] = 5214;
        sArr[2] = 15822;
        sArr[3] = -32717;
        sArr[4] = -21441;
        sArr[5] = -4086;
        sArr[6] = -25092;
        sArr[7] = -7642;
        sArr[8] = -29073;
        sArr[9] = -12088;
        sArr[10] = 31651;
        sArr[11] = -32149;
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
