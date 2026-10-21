package org.microemu.device;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/InputMethodEvent.class */
public class InputMethodEvent {
    public /* synthetic */ String b;
    public /* synthetic */ int a;
    public static final /* synthetic */ int INPUT_METHOD_TEXT_CHANGED = 2;
    public static final /* synthetic */ int CARET_POSITION_CHANGED = 1;

    public int getCaret() {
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

    public String getText() {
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

    public InputMethodEvent(int lIlIIIllIlIlll, int lIlIIIllIlIllI, String lIlIIIllIlIlIl) {
        this.a = lIlIIIllIlIllI;
        this.b = lIlIIIllIlIlIl;
    }
}
