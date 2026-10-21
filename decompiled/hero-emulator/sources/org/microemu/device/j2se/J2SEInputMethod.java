package org.microemu.device.j2se;

import emu.cK968;
import emu.class_bT;
import java.awt.event.KeyEvent;
import java.util.Enumeration;
import java.util.List;
import java.util.Timer;
import java.util.Vector;
import javax.microedition.lcdui.Command;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceFactory;
import org.microemu.device.InputMethodEvent;
import org.microemu.device.impl.ButtonDetaultDeviceKeyCodes;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.InputMethodImpl;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.impl.ui.CommandManager;
import org.microemu.util.ThreadUtils;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/J2SEInputMethod.class */
public class J2SEInputMethod extends InputMethodImpl {
    public /* synthetic */ boolean a;
    private static short[] fD = new short[26];
    public /* synthetic */ Timer b = ThreadUtils.createTimer(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688188, ((cK968.K[4] + 520) ^ 94) - 903645250));
    public /* synthetic */ List c = new Vector();

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public void clipboardPaste(String lllIIlIlIlIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.inputMethodListener != null && this.inputMethodListener.getText() != null && this.inputMethodListener.getText().length() + lllIIlIlIlIIII.length() <= this.maxSize) {
            insertText(lllIIlIlIlIIII);
        }
        this.a = ((cK968.K[11] + 249) ^ 885) - 790947334;
    }

    public void buttonTyped(J2SEButton j2SEButton) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (!this.a) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v26, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public void buttonPressed(J2SEButton j2SEButton, char lllIIlIIlllllI) throws Throwable {
        Command lllIIlIlIIIIIl;
        DisplayAccess displayAccess;
        DisplayAccess displayAccess2;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lllIIlIIllllIl = lllIIlIIlllllI;
        if (j2SEButton != 0 && lllIIlIIlllllI == 0) {
            lllIIlIIllllIl = j2SEButton.getKeyCode();
        }
        this.a = ((cK968.K[11] + 249) ^ 885) - 790947335;
        if (DeviceFactory.getDevice().hasRepeatEvents()) {
            if (this.c.contains(Integer.valueOf(lllIIlIIllllIl))) {
                MIDletAccess lllIIlIlIIIlIl = MIDletBridge.getMIDletAccess();
                if (lllIIlIlIIIlIl == null || (displayAccess2 = lllIIlIlIIIlIl.getDisplayAccess()) == null) {
                    return;
                }
                displayAccess2.keyRepeated(lllIIlIIllllIl);
                this.a = cK968.K[4] ^ 903688167;
                return;
            }
            this.c.add(Integer.valueOf(lllIIlIIllllIl));
        }
        boolean lllIIlIIllllII = DeviceFactory.getDevice().getDeviceDisplay().isFullScreenMode();
        if (!(j2SEButton instanceof SoftButton) || lllIIlIIllllII || (lllIIlIlIIIIIl = ((SoftButton) j2SEButton).getCommand()) == null) {
            if (fireInputMethodListener(j2SEButton, lllIIlIIlllllI)) {
                this.a = cK968.K[14] - 586648939;
                return;
            }
            return;
        }
        MIDletAccess mIDletAccess = MIDletBridge.getMIDletAccess();
        if (mIDletAccess != null && (displayAccess = mIDletAccess.getDisplayAccess()) != null) {
            if (lllIIlIlIIIIIl.equals(CommandManager.CMD_MENU)) {
                CommandManager.getInstance().commandAction(lllIIlIlIIIIIl);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                displayAccess.commandAction(lllIIlIlIIIIIl, displayAccess.getCurrent());
            }
            this.a = ((cK968.K[4] + 520) ^ 94) - 903688623;
        }
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // org.microemu.device.InputMethod
    public int getGameAction(int lllIIllIIlllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        for (J2SEButton j2SEButton : DeviceFactory.getDevice().getButtons()) {
            if (j2SEButton.getKeyCode() == lllIIllIIlllII) {
                return ButtonDetaultDeviceKeyCodes.getGameAction(j2SEButton.getFunctionalName());
            }
        }
        return ((cK968.K[11] + 249) ^ 885) - 790947335;
    }

    public J2SEButton getButton(KeyEvent lllIIlIIIllIll) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        J2SEButton lllIIlIIIllIlI = J2SEDeviceButtonsHelper.getButton(lllIIlIIIllIll);
        if (lllIIlIIIllIlI != null) {
            return lllIIlIIIllIlI;
        }
        if (getInputMode() == ((cK968.K[11] + 249) ^ 885) - 790947334) {
            return null;
        }
        Enumeration enumerationElements = DeviceFactory.getDevice().getButtons().elements();
        while (enumerationElements.hasMoreElements()) {
            J2SEButton lllIIlIIIllIlI2 = (J2SEButton) enumerationElements.nextElement();
            if (lllIIlIIIllIlI2.isChar(lllIIlIIIllIll.getKeyChar(), getInputMode())) {
                return lllIIlIIIllIlI2;
            }
        }
        return null;
    }

    @Override // org.microemu.device.InputMethod
    public String getKeyName(int lllIIllIIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        for (J2SEButton j2SEButton : DeviceFactory.getDevice().getButtons()) {
            if (j2SEButton.getKeyCode() == lllIIllIIIlllI) {
                return j2SEButton.getName();
            }
        }
        return Character.toString((char) lllIIllIIIlllI);
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
    public void buttonReleased(J2SEButton lllIIlIIlIlIlI, char lllIIlIIlIlIIl) {
        DisplayAccess displayAccess;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lllIIlIIlIlIII = lllIIlIIlIlIIl;
        if (lllIIlIIlIlIlI != null && lllIIlIIlIlIIl == 0) {
            lllIIlIIlIlIII = lllIIlIIlIlIlI.getKeyCode();
        }
        if (DeviceFactory.getDevice().hasRepeatEvents()) {
            this.c.remove(Integer.valueOf(lllIIlIIlIlIII));
            this.b.schedule(new class_bT(this, lllIIlIIlIlIII), 50L);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        MIDletAccess mIDletAccess = MIDletBridge.getMIDletAccess();
        if (mIDletAccess == null || (displayAccess = mIDletAccess.getDisplayAccess()) == null) {
            return;
        }
        displayAccess.keyReleased(lllIIlIIlIlIII);
        this.a = ((cK968.K[11] + 249) ^ 885) - 790947335;
    }

    static {
        mS_i0(fD);
    }

    @Override // org.microemu.device.InputMethod
    public int getKeyCode(int lllIIllIIlIlII) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return J2SEDeviceButtonsHelper.getButton(ButtonDetaultDeviceKeyCodes.getButtonNameByGameAction(lllIIllIIlIlII)).getKeyCode();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v167, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v204, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v226, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v264, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v270, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v281, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v43, types: [boolean, int] */
    public boolean fireInputMethodListener(J2SEButton lllIIlIllIlIlI, char lllIIlIllIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        MIDletAccess mIDletAccess = MIDletBridge.getMIDletAccess();
        if (mIDletAccess == null) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        DisplayAccess lllIIlIllIllII = mIDletAccess.getDisplayAccess();
        if (lllIIlIllIllII == null) {
            return cK968.K[4] ^ 903688166;
        }
        int lllIIlIllIllIl = lllIIlIllIlIIl;
        if (lllIIlIllIlIlI != null && lllIIlIllIlIIl == 0) {
            lllIIlIllIllIl = lllIIlIllIlIlI.getKeyCode();
        }
        if (this.inputMethodListener == null) {
            lllIIlIllIllII.keyPressed(lllIIlIllIllIl);
            return ((cK968.K[4] + 520) ^ 94) - 903688623;
        }
        if (lllIIlIllIlIlI == null) {
            return cK968.K[14] - 586648939;
        }
        ButtonName functionalName = lllIIlIllIlIlI.getFunctionalName();
        if (functionalName == ButtonName.UP || functionalName == ButtonName.DOWN) {
            lllIIlIllIllII.keyPressed(lllIIlIllIlIlI.getKeyCode());
            return cK968.K[4] - 903688165;
        }
        int lllIIlIlllIIII = this.inputMethodListener.getCaretPosition();
        if (lllIIlIllIlIlI.isModeChange()) {
            switch (this.inputMethodListener.getConstraints() & (cK968.K[5] - 1168681256)) {
                case 0:
                case 1:
                case 4:
                    if (getInputMode() == cK968.K[4] - 903688165) {
                        setInputMode(cK968.K[7] ^ 249687423);
                        int i2 = cK968.K[1];
                        if (((i2 * (i2 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (getInputMode() == (((cK968.K[12] ^ 401) + 864) ^ 1055414157)) {
                        setInputMode(((cK968.K[6] + 244) ^ 242) - 368121911);
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (getInputMode() == ((cK968.K[6] + 388) ^ 247) - 368122284) {
                        setInputMode((-1518186690) + cK968.K[9]);
                    }
                    synchronized (this) {
                        if (this.lastButton != null) {
                            lllIIlIlllIIII++;
                            this.lastButton = null;
                            this.lastButtonCharIndex = cK968.K[3] ^ (-954838594);
                        }
                    }
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                    InputMethodEvent lllIIlIllllIII = new InputMethodEvent(cK968.K[13] - 570463774, lllIIlIlllIIII, this.inputMethodListener.getText());
                    this.inputMethodListener.caretPositionChanged(lllIIlIllllIII);
                    break;
            }
            return ((cK968.K[2] + 714) ^ 165) - 1318589270;
        }
        if (functionalName == ButtonName.LEFT || functionalName == ButtonName.RIGHT) {
            synchronized (this) {
                if (functionalName == ButtonName.LEFT && lllIIlIlllIIII > 0) {
                    lllIIlIlllIIII--;
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (functionalName == ButtonName.RIGHT && lllIIlIlllIIII < this.inputMethodListener.getText().length()) {
                    lllIIlIlllIIII++;
                }
                this.lastButton = null;
                this.lastButtonCharIndex = ((cK968.K[14] + 653) ^ 333) - 586649269;
            }
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
            InputMethodEvent lllIIlIllIllll = new InputMethodEvent(((cK968.K[12] + 434) ^ 403) - 1055413986, lllIIlIlllIIII, this.inputMethodListener.getText());
            this.inputMethodListener.caretPositionChanged(lllIIlIllIllll);
            return cK968.K[7] - 249687420;
        }
        if (functionalName == ButtonName.BACK_SPACE) {
            String lllIIlIlIlllIl = "";
            synchronized (this) {
                if (this.lastButton != null) {
                    lllIIlIlllIIII++;
                    this.lastButton = null;
                    this.lastButtonCharIndex = cK968.K[12] ^ (-1055413695);
                }
                if (lllIIlIlllIIII > 0) {
                    lllIIlIlllIIII--;
                    lllIIlIlIlllIl = lllIIlIlllIIII > 0 ? lllIIlIlIlllIl + this.inputMethodListener.getText().substring(cK968.K[9] - 1518186691, lllIIlIlllIIII) : "";
                    if (lllIIlIlllIIII < this.inputMethodListener.getText().length() - (((cK968.K[9] ^ 808) + 936) ^ 1518188434)) {
                        lllIIlIlIlllIl = lllIIlIlIlllIl + this.inputMethodListener.getText().substring(lllIIlIlllIIII + (((cK968.K[0] + 194) ^ 441) - 1240755556));
                    }
                }
            }
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
            if (!validate(lllIIlIlIlllIl, this.inputMethodListener.getConstraints())) {
                return (-570463774) + cK968.K[13];
            }
            this.inputMethodListener.inputMethodTextChanged(new InputMethodEvent(cK968.K[6] ^ 368121814, lllIIlIlllIIII, lllIIlIlIlllIl));
            this.inputMethodListener.caretPositionChanged(new InputMethodEvent(((cK968.K[15] ^ 262) + 4) ^ 503729718, lllIIlIlllIIII, lllIIlIlIlllIl));
            return ((cK968.K[7] ^ 553) + 602) ^ 249688495;
        }
        if (functionalName == ButtonName.DELETE) {
            String lllIIlIlIlllIl2 = this.inputMethodListener.getText();
            synchronized (this) {
                if (this.lastButton != null) {
                    this.lastButton = null;
                    this.lastButtonCharIndex = ((cK968.K[15] ^ 799) + 720) ^ (-503729915);
                }
                if (lllIIlIlllIIII != this.inputMethodListener.getText().length()) {
                    lllIIlIlIlllIl2 = this.inputMethodListener.getText().substring(((cK968.K[10] ^ 391) + 502) ^ 221372093, lllIIlIlllIIII) + this.inputMethodListener.getText().substring(lllIIlIlllIIII + (((cK968.K[5] ^ 574) + 734) ^ 1168748022));
                }
            }
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
            if (!validate(lllIIlIlIlllIl2, this.inputMethodListener.getConstraints())) {
                return cK968.K[7] ^ 249687420;
            }
            this.inputMethodListener.inputMethodTextChanged(new InputMethodEvent(((cK968.K[7] + 201) ^ 595) - 249687059, lllIIlIlllIIII, lllIIlIlIlllIl2));
            this.inputMethodListener.caretPositionChanged(new InputMethodEvent(cK968.K[13] - 570463774, lllIIlIlllIIII, lllIIlIlIlllIl2));
            return ((cK968.K[2] + 110) ^ 745) - 1318589310;
        }
        if (this.inputMethodListener.getText().length() < this.maxSize) {
            StringBuffer stringBuffer = new StringBuffer(this.inputMethodListener.getText());
            synchronized (this) {
                this.lastButtonCharIndex += ((cK968.K[7] ^ 748) + 697) ^ 249688651;
                char[] lllIIlIlllIIll = filterConstraints(filterInputMode(lllIIlIllIlIlI.getChars(getInputMode())));
                if (lllIIlIllIlIIl != 0) {
                    stringBuffer.append(lllIIlIllIlIIl);
                    lllIIlIlllIIII++;
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    if (lllIIlIlllIIll.length > 0) {
                        if (this.lastButtonCharIndex == lllIIlIlllIIll.length) {
                            if (lllIIlIlllIIll.length == (cK968.K[3] ^ 954838592)) {
                                if (this.lastButton != null) {
                                    lllIIlIlllIIII++;
                                }
                                this.lastButton = null;
                                int i10 = cK968.K[1];
                                if (((i10 * (i10 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                this.lastButtonCharIndex = ((cK968.K[2] + 230) ^ 977) - 1318588895;
                            }
                        }
                        if (this.lastButton != lllIIlIllIlIlI) {
                            if (this.lastButton != null) {
                                lllIIlIlllIIII++;
                            }
                            if (stringBuffer.length() < lllIIlIlllIIII) {
                                stringBuffer.append(lllIIlIlllIIll[((cK968.K[7] + 871) ^ 141) - 249688169]);
                                int i11 = cK968.K[1];
                                if (((i11 * (i11 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                stringBuffer.insert(lllIIlIlllIIII, lllIIlIlllIIll[((cK968.K[10] ^ 984) + 912) ^ 221372968]);
                            }
                            this.lastButton = lllIIlIllIlIlI;
                            this.lastButtonCharIndex = (-1168746791) + cK968.K[5];
                            int i12 = cK968.K[1];
                            if (((i12 * (i12 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            stringBuffer.setCharAt(lllIIlIlllIIII, lllIIlIlllIIll[this.lastButtonCharIndex]);
                            this.lastButton = lllIIlIllIlIlI;
                            int i13 = cK968.K[1];
                            if (((i13 * (i13 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                    this.resetKey = ((cK968.K[5] ^ 598) + 452) ^ 1168747829;
                    notify();
                }
                this.lastButton = null;
                this.lastButtonCharIndex = cK968.K[9] - 1518186692;
                this.resetKey = ((cK968.K[5] ^ 598) + 452) ^ 1168747829;
                notify();
            }
            int i14 = cK968.K[1];
            if (((i14 * (i14 + 1)) & 1) != 0) {
                throw null;
            }
            if (!validate(stringBuffer.toString(), this.inputMethodListener.getConstraints())) {
                return cK968.K[12] ^ 1055413694;
            }
            InputMethodEvent lllIIlIlllIIIl = new InputMethodEvent(cK968.K[9] ^ 1518186689, lllIIlIlllIIII, stringBuffer.toString());
            this.inputMethodListener.inputMethodTextChanged(lllIIlIlllIIIl);
        }
        return ((cK968.K[5] ^ 247) + 229) ^ 1168747189;
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public static boolean a(J2SEInputMethod lllIIlIIIlIlII, boolean z) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        ?? r1 = ((cK968.K[11] + 249) ^ 885) - 790947335;
        lllIIlIIIlIlII.a = r1;
        return r1;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -4567;
        sArr[1] = 17506;
        sArr[2] = -23071;
        sArr[3] = -1946;
        sArr[4] = -15257;
        sArr[5] = 10332;
        sArr[6] = -12742;
        sArr[7] = 6805;
        sArr[8] = 13938;
        sArr[9] = 6366;
        sArr[10] = 17366;
        sArr[11] = -1379;
        sArr[12] = -4051;
        sArr[13] = 27180;
        sArr[14] = 18815;
        sArr[15] = 30590;
        sArr[16] = 1592;
        sArr[17] = -25521;
        sArr[18] = -14864;
        sArr[19] = -10157;
        sArr[20] = 11350;
        sArr[21] = 20565;
        sArr[22] = 11819;
        sArr[23] = 14948;
        sArr[24] = 3650;
        sArr[25] = 8435;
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
