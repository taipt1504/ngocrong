package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.ui.swing.ResizeDeviceDisplayDialog;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aD.class */
public final class class_aD implements ActionListener {
    public final /* synthetic */ ResizeDeviceDisplayDialog a;

    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String text = ResizeDeviceDisplayDialog.a(this.a).getText();
        ResizeDeviceDisplayDialog.a(this.a).setText(ResizeDeviceDisplayDialog.b(this.a).getText());
        ResizeDeviceDisplayDialog.b(this.a).setText(text);
    }

    public class_aD(ResizeDeviceDisplayDialog lIlIIllIlIIIIIl) {
        this.a = lIlIIllIlIIIIIl;
    }
}
