package org.microemu.device;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/InputMethodListener.class */
public interface InputMethodListener {
    String getText();

    void caretPositionChanged(InputMethodEvent inputMethodEvent);

    void inputMethodTextChanged(InputMethodEvent inputMethodEvent);

    int getConstraints();

    int getCaretPosition();
}
