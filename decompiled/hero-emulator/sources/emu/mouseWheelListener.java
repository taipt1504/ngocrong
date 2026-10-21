package emu;

import java.awt.Component;
import java.awt.Container;
import java.awt.event.KeyEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import org.microemu.app.ui.swing.EmulatorSlotPanel;
import org.microemu.app.ui.swing.SwingDisplayComponent;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/mouseWheelListener.class */
public final class mouseWheelListener implements MouseWheelListener {
    public final /* synthetic */ SwingDisplayComponent a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v2, types: [char, int] */
    public final void mouseWheelMoved(MouseWheelEvent mouseWheelEvent) {
        int i;
        Component componentA;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.a == null) {
            return;
        }
        if (mouseWheelEvent.getWheelRotation() > 0) {
            i = ((cK968.K[11] + 249) ^ 885) - 790947295;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i = cK968.K[4] ^ 903688128;
        }
        int i4 = i;
        if (SwingDisplayComponent.a(this.a) != null) {
            componentA = SwingDisplayComponent.a(this.a);
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            componentA = this.a;
        }
        Component component = componentA;
        if (component == null) {
            return;
        }
        KeyEvent keyEvent = new KeyEvent(component, ((cK968.K[4] + 520) ^ 94) - 903688223, System.currentTimeMillis(), cK968.K[14] - 586648940, i4, (char) (cK968.K[5] - 1168681256));
        KeyEvent keyEvent2 = new KeyEvent(component, cK968.K[4] - 903687764, System.currentTimeMillis(), cK968.K[7] ^ 249687421, i4, (((cK968.K[12] ^ 401) + 864) ^ 1055434864) == true ? (char) 1 : (char) 0);
        if (SwingDisplayComponent.a(this.a) != null) {
            SwingDisplayComponent.a(this.a).keyPressed(keyEvent);
            SwingDisplayComponent.a(this.a).keyReleased(keyEvent2);
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        Container parent = this.a.getParent();
        while (parent != null && !(parent instanceof EmulatorSlotPanel)) {
            parent = parent.getParent();
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (parent instanceof EmulatorSlotPanel) {
            EmulatorSlotPanel emulatorSlotPanel = (EmulatorSlotPanel) parent;
            emulatorSlotPanel.handleKeyEvent(keyEvent, ((cK968.K[6] + 244) ^ 242) - 368121913);
            emulatorSlotPanel.handleKeyEvent(keyEvent2, ((cK968.K[6] + 388) ^ 247) - 368122287);
        }
    }

    public mouseWheelListener(SwingDisplayComponent llIIlIIlIIllIlI) {
        this.a = llIIlIIlIIllIlI;
    }
}
