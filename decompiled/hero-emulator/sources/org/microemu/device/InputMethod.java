package org.microemu.device;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/InputMethod.class */
public abstract class InputMethod {
    public static final /* synthetic */ int INPUT_ABC_LOWER;
    public static final /* synthetic */ int INPUT_123;
    public static final /* synthetic */ int INPUT_ABC_UPPER;
    public static final /* synthetic */ int INPUT_NONE;
    public /* synthetic */ int maxSize;
    private static short[] fD = new short[1];
    public /* synthetic */ int a = ((cK968.K[11] + 249) ^ 885) - 790947335;
    public /* synthetic */ InputMethodListener inputMethodListener = null;

    static {
        mS_i0(fD);
        INPUT_NONE = 0;
        INPUT_ABC_LOWER = 3;
        INPUT_123 = 1;
        INPUT_ABC_UPPER = 2;
    }

    public void setInputMethodListener(InputMethodListener lIIllIllIlIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.inputMethodListener = lIIllIllIlIIllI;
        switch (lIIllIllIlIIllI.getConstraints() & (((cK968.K[11] + 249) ^ 885) - 790881800)) {
            case 0:
            case 1:
            case 4:
                setInputMode(cK968.K[4] ^ 903688165);
                return;
            case 2:
            case 3:
            case 5:
                setInputMode(((cK968.K[4] + 520) ^ 94) - 903688623);
                return;
            default:
                return;
        }
    }

    public void setMaxSize(int lIIllIllIIlIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.maxSize = lIIllIllIIlIlII;
        }
    }

    public int getInputMode() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setInputMode(int lIIllIllIIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a = lIIllIllIIllIlI;
        }
    }

    public InputMethodListener getInputMethodListener() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.inputMethodListener;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public abstract void dispose();

    public void removeInputMethodListener(InputMethodListener lIIllIllIlIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (lIIllIllIlIllII == this.inputMethodListener) {
            this.inputMethodListener = null;
            setInputMode(((cK968.K[11] + 249) ^ 885) - 790947335);
        }
    }

    public abstract String getKeyName(int i);

    public abstract int getKeyCode(int i) throws Throwable;

    /* JADX WARN: Type inference failed for: r0v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v30, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v42, types: [boolean, int] */
    public static boolean validate(String lIIllIllIIIllII, int lIIllIllIIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        switch (lIIllIllIIIlIll & (((cK968.K[11] + 249) ^ 885) - 790881800)) {
            case 0:
            case 1:
            case 3:
            case 4:
            default:
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 2:
                if (lIIllIllIIIllII != null && lIIllIllIIIllII.length() > 0 && !lIIllIllIIIllII.equals(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688623, cK968.K[14] - 586605785))) {
                    try {
                        Integer.parseInt(lIIllIllIIIllII);
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (NumberFormatException e) {
                        return cK968.K[5] - 1168746791;
                    }
                }
                break;
            case 5:
                if (lIIllIllIIIllII != null && lIIllIllIIIllII.length() > 0 && !lIIllIllIIIllII.equals(mS(cK968.K[4] - 903688166, cK968.K[7] ^ 249687420, ((cK968.K[12] ^ 401) + 864) ^ 1055457052))) {
                    try {
                        Double.valueOf(lIIllIllIIIllII);
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (NumberFormatException e2) {
                        return ((cK968.K[6] + 244) ^ 242) - 368121914;
                    }
                }
                break;
        }
        return ((cK968.K[6] + 388) ^ 247) - 368122286;
    }

    public abstract int getGameAction(int i);

    private static void mS_i0(short[] sArr) {
        sArr[0] = 9765;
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
