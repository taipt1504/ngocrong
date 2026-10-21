package org.microemu.device.impl;

import emu.cK968;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/impl/ButtonName.class */
public final class ButtonName {
    public static final /* synthetic */ ButtonName KEY_STAR;
    public static final /* synthetic */ ButtonName SELECT;
    public /* synthetic */ String b = mS(((cK968.K[11] + 249) ^ 885) - 790947264, cK968.K[4] ^ 903688165, ((cK968.K[4] + 520) ^ 94) - 903646900);
    public static final /* synthetic */ ButtonName KEY_NUM9;
    public static final /* synthetic */ ButtonName SOFT2;
    public static /* synthetic */ Map a;
    public static final /* synthetic */ ButtonName RIGHT;
    public static final /* synthetic */ ButtonName KEY_NUM8;
    public static final /* synthetic */ ButtonName DOWN;
    public static final /* synthetic */ ButtonName KEY_NUM5;
    public static final /* synthetic */ ButtonName KEY_POUND;
    public static final /* synthetic */ ButtonName KEY_NUM7;
    public static final /* synthetic */ ButtonName LEFT;
    public static final /* synthetic */ ButtonName SOFT1;
    public static final /* synthetic */ ButtonName KEY_NUM0;
    public static final /* synthetic */ ButtonName DELETE;
    public static final /* synthetic */ ButtonName UP;
    public static final /* synthetic */ ButtonName SOFT3;
    public static final /* synthetic */ ButtonName KEY_NUM6;
    public static final /* synthetic */ ButtonName KEY_NUM2;
    public static final /* synthetic */ ButtonName BACK_SPACE;
    public static final /* synthetic */ ButtonName KEY_NUM4;
    public static final /* synthetic */ ButtonName KEY_NUM1;
    public static /* synthetic */ Class c;
    public static final /* synthetic */ ButtonName KEY_NUM3;
    private static short[] fD = new short[74];

    public final String toString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        Class clsA;
        Class<?> clsA2;
        mS_i0(fD);
        a = new HashMap();
        SOFT1 = new ButtonName();
        SOFT2 = new ButtonName();
        SOFT3 = new ButtonName();
        SELECT = new ButtonName(mS(0, 3, 43193));
        UP = new ButtonName(mS(3, 1, 43010));
        DOWN = new ButtonName(mS(4, 1, 43047));
        LEFT = new ButtonName(mS(5, 1, 43084));
        RIGHT = new ButtonName(mS(6, 1, 43121));
        BACK_SPACE = new ButtonName();
        DELETE = new ButtonName();
        KEY_NUM0 = new ButtonName(mS(7, 1, 43414));
        KEY_NUM1 = new ButtonName(mS(8, 1, 43451));
        KEY_NUM2 = new ButtonName(mS(9, 1, 43488));
        KEY_NUM3 = new ButtonName(mS(10, 1, 43269));
        KEY_NUM4 = new ButtonName(mS(11, 1, 43306));
        KEY_NUM5 = new ButtonName(mS(12, 1, 43343));
        KEY_NUM6 = new ButtonName(mS(13, 1, 43380));
        KEY_NUM7 = new ButtonName(mS(14, 1, 43673));
        KEY_NUM8 = new ButtonName(mS(15, 1, 43710));
        KEY_NUM9 = new ButtonName(mS(16, 1, 43747));
        KEY_STAR = new ButtonName(new String[]{mS(17, 1, 43528), mS(18, 4, 43622), mS(22, 8, 43846)});
        KEY_POUND = new ButtonName(new String[]{mS(30, 1, 44265), mS(31, 5, 44122)});
        try {
            if (c == null) {
                clsA = a(mS(36, 35, 44877));
                c = clsA;
            } else {
                clsA = c;
            }
            Field[] lIIIlllIIlllllI = clsA.getDeclaredFields();
            for (int lIIIlllIIllllll = 0; lIIIlllIIllllll < lIIIlllIIlllllI.length; lIIIlllIIllllll++) {
                try {
                    Class<?> type = lIIIlllIIlllllI[lIIIlllIIllllll].getType();
                    if (c == null) {
                        clsA2 = a(mS(36, 35, 44877));
                        c = clsA2;
                    } else {
                        clsA2 = c;
                    }
                    if (type == clsA2) {
                        try {
                            ((ButtonName) lIIIlllIIlllllI[lIIIlllIIllllll].get(null)).b = lIIIlllIIlllllI[lIIIlllIIllllll].getName();
                        } catch (IllegalAccessException e) {
                        }
                    }
                } catch (Throwable lIIIlllIlIIIIII) {
                    throw new RuntimeException(lIIIlllIlIIIIII);
                }
            }
        } catch (Throwable lIIIlllIlIIIIIl) {
            throw new RuntimeException(lIIIlllIlIIIIIl);
        }
    }

    public final String getName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Class a(String lIIIlllIlIIIlll) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lIIIlllIlIIIlll);
        } catch (ClassNotFoundException lIIIlllIlIIIlIl) {
            throw new NoClassDefFoundError().initCause(lIIIlllIlIIIlIl);
        }
    }

    public ButtonName(String[] lIIIlllIlIlIlII) {
        for (int lIIIlllIlIlIllI = cK968.K[14] - 586648940; lIIIlllIlIlIllI < lIIIlllIlIlIlII.length; lIIIlllIlIlIllI++) {
            a.put(lIIIlllIlIlIlII[lIIIlllIlIlIllI], this);
        }
    }

    public ButtonName(String lIIIlllIlIlllII) {
        a.put(lIIIlllIlIlllII, this);
    }

    public ButtonName() {
    }

    public static ButtonName getButtonName(String lIIIlllIllIlIII) {
        Class clsA;
        Class<?> clsA2;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String upperCase = lIIIlllIllIlIII.toUpperCase();
        try {
            if (c == null) {
                clsA = a(mS(((cK968.K[11] + 249) ^ 885) - 790947299, cK968.K[4] ^ 903688133, ((cK968.K[4] + 520) ^ 94) - 903643747));
                c = clsA;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                clsA = c;
            }
            Field field = clsA.getField(upperCase);
            Class<?> type = field.getType();
            if (c == null) {
                clsA2 = a(mS(cK968.K[14] - 586648904, cK968.K[5] - 1168746756, cK968.K[4] - 903643289));
                c = clsA2;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                clsA2 = c;
            }
            if (type == clsA2) {
                return (ButtonName) field.get(null);
            }
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
            ButtonName buttonName = (ButtonName) a.get(upperCase);
            ButtonName lIIIlllIllIIllI = buttonName;
            if (buttonName == null) {
                ButtonName buttonName2 = new ButtonName();
                lIIIlllIllIIllI = buttonName2;
                buttonName2.b = lIIIlllIllIlIII;
            }
            return lIIIlllIllIIllI;
        } catch (NoSuchFieldException e) {
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable th) {
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -31193;
        sArr[1] = -19349;
        sArr[2] = -25114;
        sArr[3] = -20432;
        sArr[4] = 11324;
        sArr[5] = 14345;
        sArr[6] = -16897;
        sArr[7] = -9690;
        sArr[8] = -14737;
        sArr[9] = -30520;
        sArr[10] = -19549;
        sArr[11] = 14955;
        sArr[12] = 10214;
        sArr[13] = -5638;
        sArr[14] = 4414;
        sArr[15] = -24787;
        sArr[16] = 1590;
        sArr[17] = 19531;
        sArr[18] = -4648;
        sArr[19] = -32719;
        sArr[20] = 7234;
        sArr[21] = -20412;
        sArr[22] = -25114;
        sArr[23] = 23103;
        sArr[24] = 5783;
        sArr[25] = 10496;
        sArr[26] = -31766;
        sArr[27] = -30017;
        sArr[28] = 28701;
        sArr[29] = 23085;
        sArr[30] = 12557;
        sArr[31] = -231;
        sArr[32] = 26126;
        sArr[33] = 13462;
        sArr[34] = -29163;
        sArr[35] = -26550;
        sArr[36] = 9222;
        sArr[37] = -14274;
        sArr[38] = -14885;
        sArr[39] = -13762;
        sArr[40] = -18798;
        sArr[41] = 4411;
        sArr[42] = 9143;
        sArr[43] = 27388;
        sArr[44] = -22740;
        sArr[45] = -3779;
        sArr[46] = 4614;
        sArr[47] = 6182;
        sArr[48] = -20709;
        sArr[49] = 31967;
        sArr[50] = -27301;
        sArr[51] = 18772;
        sArr[52] = -27403;
        sArr[53] = -16179;
        sArr[54] = 21840;
        sArr[55] = 19213;
        sArr[56] = 5857;
        sArr[57] = -20404;
        sArr[58] = 15284;
        sArr[59] = 6923;
        sArr[60] = 12093;
        sArr[61] = 18733;
        sArr[62] = 21013;
        sArr[63] = -24555;
        sArr[64] = -214;
        sArr[65] = -23344;
        sArr[66] = 19819;
        sArr[67] = 2371;
        sArr[68] = 21733;
        sArr[69] = 12509;
        sArr[70] = -10944;
        sArr[71] = 31359;
        sArr[72] = 13895;
        sArr[73] = -16202;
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
