package org.microemu.device.impl;

import emu.cK968;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceFactory;
import org.microemu.device.InputMethod;
import org.microemu.device.InputMethodEvent;
import org.microemu.device.InputMethodListener;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/impl/InputMethodImpl.class */
public abstract class InputMethodImpl extends InputMethod implements Runnable {
    public /* synthetic */ boolean resetKey;
    private static short[] fD = new short[17];
    public /* synthetic */ Button lastButton = null;
    public /* synthetic */ int lastButtonCharIndex = ((cK968.K[11] + 249) ^ 885) - 790947336;
    public /* synthetic */ boolean a = cK968.K[4] ^ 903688166;
    public /* synthetic */ Thread b = new Thread(this, mS(((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648923, cK968.K[5] - 1168703332));

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    @Override // org.microemu.device.InputMethod
    public void dispose() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.a = ((cK968.K[11] + 249) ^ 885) - 790947334;
        synchronized (this) {
            notify();
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v33, types: [boolean, int] */
    @Override // java.lang.Runnable
    public void run() {
        int caretPosition;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        while (!this.a) {
            try {
                this.resetKey = ((cK968.K[11] + 249) ^ 885) - 790947334;
                synchronized (this) {
                    wait(1500L);
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                    synchronized (this) {
                        if (this.resetKey && this.lastButton != null && this.inputMethodListener != null && (caretPosition = this.inputMethodListener.getCaretPosition() + (cK968.K[4] ^ 903688167)) <= this.inputMethodListener.getText().length()) {
                            this.lastButton = null;
                            this.lastButtonCharIndex = ((cK968.K[4] + 520) ^ 94) - 903688625;
                            this.inputMethodListener.caretPositionChanged(new InputMethodEvent(cK968.K[14] - 586648939, caretPosition, this.inputMethodListener.getText()));
                        }
                    }
                }
            } catch (InterruptedException e) {
            }
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    static {
        mS_i0(fD);
    }

    public void pointerPressed(int lIIlllIIllIIIII, int lIIlllIIlIlllll) {
        MIDletAccess lIIlllIIllIIIlI;
        DisplayAccess displayAccess;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (!DeviceFactory.getDevice().hasPointerEvents() || (lIIlllIIllIIIlI = MIDletBridge.getMIDletAccess()) == null || (displayAccess = lIIlllIIllIIIlI.getDisplayAccess()) == null) {
                return;
            }
            displayAccess.pointerPressed(lIIlllIIllIIIII, lIIlllIIlIlllll);
        }
    }

    public void pointerDragged(int lIIlllIIlIIIllI, int lIIlllIIlIIIlIl) {
        MIDletAccess lIIlllIIlIIlIII;
        DisplayAccess displayAccess;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (!DeviceFactory.getDevice().hasPointerMotionEvents() || (lIIlllIIlIIlIII = MIDletBridge.getMIDletAccess()) == null || (displayAccess = lIIlllIIlIIlIII.getDisplayAccess()) == null) {
                return;
            }
            displayAccess.pointerDragged(lIIlllIIlIIIllI, lIIlllIIlIIIlIl);
        }
    }

    @Override // org.microemu.device.InputMethod
    public void setInputMethodListener(InputMethodListener lIIlllIIllIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.setInputMethodListener(lIIlllIIllIlIlI);
        this.lastButton = null;
        this.lastButtonCharIndex = ((cK968.K[11] + 249) ^ 885) - 790947336;
    }

    public char[] filterInputMode(char[] lIIlllIIIIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIlllIIIIlIlIl == null) {
            return new char[((cK968.K[11] + 249) ^ 885) - 790947335];
        }
        int lIIlllIIIIllIlI = getInputMode();
        char[] lIIlllIIIIllIIl = new char[lIIlllIIIIlIlIl.length];
        int lIIlllIIIIllIII = cK968.K[4] ^ 903688166;
        int lIIlllIIIIlIlll = ((cK968.K[4] + 520) ^ 94) - 903688624;
        while (lIIlllIIIIllIII < lIIlllIIIIlIlIl.length) {
            if (lIIlllIIIIllIlI == cK968.K[14] - 586648938) {
                lIIlllIIIIllIIl[lIIlllIIIIlIlll] = Character.toUpperCase(lIIlllIIIIlIlIl[lIIlllIIIIllIII]);
                lIIlllIIIIlIlll++;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIIlllIIIIllIlI == cK968.K[5] - 1168746788) {
                lIIlllIIIIllIIl[lIIlllIIIIlIlll] = Character.toLowerCase(lIIlllIIIIlIlIl[lIIlllIIIIllIII]);
                lIIlllIIIIlIlll++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIIlllIIIIllIlI == cK968.K[4] - 903688165 && (Character.isDigit(lIIlllIIIIlIlIl[lIIlllIIIIllIII]) || lIIlllIIIIlIlIl[lIIlllIIIIllIII] == (cK968.K[7] ^ 249687376) || lIIlllIIIIlIlIl[lIIlllIIIIllIII] == (((cK968.K[12] ^ 401) + 864) ^ 1055414177))) {
                lIIlllIIIIllIIl[lIIlllIIIIlIlll] = lIIlllIIIIlIlIl[lIIlllIIIIllIII];
                lIIlllIIIIlIlll++;
            }
            lIIlllIIIIllIII++;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (lIIlllIIIIllIII != lIIlllIIIIlIlll) {
            char[] lIIlllIIIIlIlIl2 = new char[lIIlllIIIIlIlll];
            System.arraycopy(lIIlllIIIIllIIl, ((cK968.K[6] + 244) ^ 242) - 368121914, lIIlllIIIIlIlIl2, ((cK968.K[6] + 388) ^ 247) - 368122287, lIIlllIIIIlIlll);
            lIIlllIIIIllIIl = lIIlllIIIIlIlIl2;
        }
        return lIIlllIIIIllIIl;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0118  */
    /* JADX WARN: Code duplicated, block: B:59:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:? A[LOOP:0: B:9:0x0034->B:60:?, LOOP_END, SYNTHETIC] */
    public char[] filterConstraints(char[] lIIlllIIIlIlIIl) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        char[] lIIlllIIIlIlIII = new char[lIIlllIIIlIlIIl.length];
        int lIIlllIIIlIIlll = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int lIIlllIIIlIIIIl = cK968.K[4] ^ 903688166;
        while (lIIlllIIIlIIlll < lIIlllIIIlIlIIl.length) {
            switch (this.inputMethodListener.getConstraints() & (((cK968.K[4] + 520) ^ 94) - 903623089)) {
                case 0:
                    lIIlllIIIlIlIII[lIIlllIIIlIIIIl] = lIIlllIIIlIlIIl[lIIlllIIIlIIlll];
                    lIIlllIIIlIIIIl++;
                case 1:
                case 3:
                default:
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                    lIIlllIIIlIIlll++;
                    i = cK968.K[1];
                    if (((i * (i + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 2:
                    if (Character.isDigit(lIIlllIIIlIlIIl[lIIlllIIIlIIlll]) || lIIlllIIIlIlIIl[lIIlllIIIlIIlll] == cK968.K[14] - 586648895) {
                        lIIlllIIIlIlIII[lIIlllIIIlIIIIl] = lIIlllIIIlIlIIl[lIIlllIIIlIIlll];
                        lIIlllIIIlIIIIl++;
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    lIIlllIIIlIIlll++;
                    i = cK968.K[1];
                    if (((i * (i + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 4:
                    if (lIIlllIIIlIlIIl[lIIlllIIIlIIlll] == cK968.K[5] - 1168746781) {
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        lIIlllIIIlIlIII[lIIlllIIIlIIIIl] = lIIlllIIIlIlIIl[lIIlllIIIlIIlll];
                        lIIlllIIIlIIIIl++;
                    }
                    lIIlllIIIlIIlll++;
                    i = cK968.K[1];
                    if (((i * (i + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 5:
                    if (Character.isDigit(lIIlllIIIlIlIIl[lIIlllIIIlIIlll]) || lIIlllIIIlIlIIl[lIIlllIIIlIIlll] == cK968.K[4] - 903688121 || lIIlllIIIlIlIIl[lIIlllIIIlIIlll] == (cK968.K[7] ^ 249687379)) {
                        lIIlllIIIlIlIII[lIIlllIIIlIIIIl] = lIIlllIIIlIlIIl[lIIlllIIIlIIlll];
                        lIIlllIIIlIIIIl++;
                    } else {
                        int i6 = cK968.K[1];
                        if (((i6 * (i6 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    lIIlllIIIlIIlll++;
                    i = cK968.K[1];
                    if (((i * (i + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
            }
        }
        if (lIIlllIIIlIIlll != lIIlllIIIlIIIIl) {
            char[] cArr = new char[lIIlllIIIlIIIIl];
            System.arraycopy(lIIlllIIIlIlIII, ((cK968.K[12] ^ 401) + 864) ^ 1055414159, cArr, ((cK968.K[6] + 244) ^ 242) - 368121914, lIIlllIIIlIIIIl);
            lIIlllIIIlIlIII = cArr;
        }
        return lIIlllIIIlIlIII;
    }

    public void pointerReleased(int lIIlllIIlIlIIll, int lIIlllIIlIlIIlI) {
        MIDletAccess mIDletAccess;
        DisplayAccess displayAccess;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (!DeviceFactory.getDevice().hasPointerEvents() || (mIDletAccess = MIDletBridge.getMIDletAccess()) == null || (displayAccess = mIDletAccess.getDisplayAccess()) == null) {
                return;
            }
            displayAccess.pointerReleased(lIIlllIIlIlIIll, lIIlllIIlIlIIlI);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    public InputMethodImpl() {
        this.b.setDaemon(cK968.K[4] - 903688165);
        this.b.start();
    }

    public void insertText(String lIIlllIIIllIllI) {
        String lIIlllIIIlllIIl;
        int lIIlllIIIlllIlI;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIlllIIIllIllI.length() > 0) {
            int lIIlllIIIlllIlI2 = this.inputMethodListener.getCaretPosition();
            String lIIlllIIIlllIIl2 = "";
            synchronized (this) {
                if (this.lastButton != null) {
                    lIIlllIIIlllIlI2++;
                    this.lastButton = null;
                    this.lastButtonCharIndex = ((cK968.K[11] + 249) ^ 885) - 790947336;
                }
                lIIlllIIIlllIIl = (lIIlllIIIlllIlI2 > 0 ? lIIlllIIIlllIIl2 + this.inputMethodListener.getText().substring(cK968.K[4] ^ 903688166, lIIlllIIIlllIlI2) : "") + lIIlllIIIllIllI;
                if (lIIlllIIIlllIlI2 < this.inputMethodListener.getText().length()) {
                    lIIlllIIIlllIIl = lIIlllIIIlllIIl + this.inputMethodListener.getText().substring(lIIlllIIIlllIlI2);
                }
                lIIlllIIIlllIlI = lIIlllIIIlllIlI2 + lIIlllIIIllIllI.length();
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            if (validate(lIIlllIIIlllIIl, this.inputMethodListener.getConstraints())) {
                InputMethodEvent lIIlllIIIlllIII = new InputMethodEvent(((cK968.K[4] + 520) ^ 94) - 903688622, lIIlllIIIlllIlI, lIIlllIIIlllIIl);
                this.inputMethodListener.inputMethodTextChanged(lIIlllIIIlllIII);
                InputMethodEvent lIIlllIIIlllIII2 = new InputMethodEvent(cK968.K[14] - 586648939, lIIlllIIIlllIlI, lIIlllIIIlllIIl);
                this.inputMethodListener.caretPositionChanged(lIIlllIIIlllIII2);
            }
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -31188;
        sArr[1] = 15459;
        sArr[2] = -12812;
        sArr[3] = -24505;
        sArr[4] = 27745;
        sArr[5] = -24486;
        sArr[6] = 26172;
        sArr[7] = -21865;
        sArr[8] = 3701;
        sArr[9] = -20256;
        sArr[10] = -5160;
        sArr[11] = -21856;
        sArr[12] = 4139;
        sArr[13] = -9686;
        sArr[14] = -7807;
        sArr[15] = 1921;
        sArr[16] = 28222;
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
