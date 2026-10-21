package javax.microedition.media.control;

import javax.microedition.media.Control;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/media/control/VolumeControl.class */
public interface VolumeControl extends Control {
    boolean isMuted();

    int setLevel(int i);

    int getLevel();

    void setMute(boolean z);
}
