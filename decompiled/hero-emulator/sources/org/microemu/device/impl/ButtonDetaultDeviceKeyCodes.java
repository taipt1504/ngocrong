package org.microemu.device.impl;

import emu.cK968;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/impl/ButtonDetaultDeviceKeyCodes.class */
public abstract class ButtonDetaultDeviceKeyCodes {
    public static /* synthetic */ Map a;
    public static /* synthetic */ Map b;
    private static short[] fD = new short[15];

    public static int getKeyCode(ButtonName lIlIllIlIIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Integer lIlIllIIlllllll = (Integer) a.get(lIlIllIlIIIIIII);
        if (lIlIllIIlllllll == null) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        int iIntValue = lIlIllIIlllllll.intValue();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return iIntValue;
    }

    static {
        mS_i0(fD);
        a = new HashMap();
        b = new HashMap();
        a(ButtonName.SOFT1, -6);
        a(ButtonName.SOFT2, -7);
        a(ButtonName.SELECT, -5, 8);
        a(ButtonName.UP, -1, 1);
        a(ButtonName.DOWN, -2, 6);
        a(ButtonName.LEFT, -3, 2);
        a(ButtonName.RIGHT, -4, 5);
        a(ButtonName.BACK_SPACE, -8);
        a(ButtonName.KEY_NUM0, 48);
        a(ButtonName.KEY_NUM1, 49, 9);
        a(ButtonName.KEY_NUM2, 50);
        a(ButtonName.KEY_NUM3, 51, 10);
        a(ButtonName.KEY_NUM4, 52);
        a(ButtonName.KEY_NUM5, 53);
        a(ButtonName.KEY_NUM6, 54);
        a(ButtonName.KEY_NUM7, 55, 11);
        a(ButtonName.KEY_NUM8, 56);
        a(ButtonName.KEY_NUM9, 57, 12);
        a(ButtonName.KEY_STAR, 42);
        a(ButtonName.KEY_POUND, 35);
    }

    public static int getGameAction(ButtonName lIlIllIIllllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Integer num = (Integer) b.get(lIlIllIIllllIlI);
        if (num == null) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        int iIntValue = num.intValue();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return iIntValue;
    }

    public static ButtonName getButtonNameByGameAction(int lIlIllIIlllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Integer numValueOf = Integer.valueOf(lIlIllIIlllIIII);
        if (b.containsValue(numValueOf)) {
            for (Map.Entry lIlIllIIlllIIlI : b.entrySet()) {
                if (lIlIllIIlllIIlI.getValue().equals(numValueOf)) {
                    return (ButtonName) lIlIllIIlllIIlI.getKey();
                }
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        throw new IllegalArgumentException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688169, ((cK968.K[4] + 520) ^ 94) - 903645203) + lIlIllIIlllIIII);
    }

    public static void a(ButtonName lIlIllIIllIlIII, int lIlIllIIllIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            a.put(lIlIllIIllIlIII, Integer.valueOf(lIlIllIIllIIlll));
        }
    }

    public static void a(ButtonName lIlIllIIllIIIIl, int lIlIllIIllIIIII, int lIlIllIIlIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            a(lIlIllIIllIIIIl, lIlIllIIllIIIII);
            b.put(lIlIllIIllIIIIl, Integer.valueOf(lIlIllIIlIlllll));
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 30254;
        sArr[1] = -9119;
        sArr[2] = -546;
        sArr[3] = -3995;
        sArr[4] = -15264;
        sArr[5] = -4004;
        sArr[6] = 32317;
        sArr[7] = 23188;
        sArr[8] = 13940;
        sArr[9] = -24355;
        sArr[10] = 15321;
        sArr[11] = 4766;
        sArr[12] = 2090;
        sArr[13] = 2603;
        sArr[14] = 6526;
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
