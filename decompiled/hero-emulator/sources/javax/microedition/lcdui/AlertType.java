package javax.microedition.lcdui;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/AlertType.class */
public class AlertType {
    public static final /* synthetic */ AlertType INFO = new AlertType();
    public static final /* synthetic */ AlertType WARNING = new AlertType();
    public static final /* synthetic */ AlertType ERROR = new AlertType();
    public static final /* synthetic */ AlertType ALARM = new AlertType();
    public static final /* synthetic */ AlertType CONFIRMATION = new AlertType();

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    public boolean playSound(Display display) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
