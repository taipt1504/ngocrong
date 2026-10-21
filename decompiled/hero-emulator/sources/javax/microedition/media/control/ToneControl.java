package javax.microedition.media.control;

import javax.microedition.media.Control;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/media/control/ToneControl.class */
public interface ToneControl extends Control {
    public static final /* synthetic */ byte RESOLUTION = -4;
    public static final /* synthetic */ byte BLOCK_START = -5;
    public static final /* synthetic */ byte REPEAT = -9;
    public static final /* synthetic */ byte SILENCE = -1;
    public static final /* synthetic */ byte SET_VOLUME = -8;
    public static final /* synthetic */ byte C4 = 60;
    public static final /* synthetic */ byte PLAY_BLOCK = -7;
    public static final /* synthetic */ byte TEMPO = -3;
    public static final /* synthetic */ byte VERSION = -2;
    public static final /* synthetic */ byte BLOCK_END = -6;

    void setSequence(byte[] bArr);
}
