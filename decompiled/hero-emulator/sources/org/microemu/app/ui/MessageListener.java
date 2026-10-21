package org.microemu.app.ui;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/MessageListener.class */
public interface MessageListener {
    public static final /* synthetic */ int WARN = 2;
    public static final /* synthetic */ int INFO = 1;
    public static final /* synthetic */ int ERROR = 0;

    void showMessage(int i, String str, String str2, Throwable th);
}
