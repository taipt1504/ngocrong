package loader;

import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;

/* JADX INFO: compiled from: Bootstrap.java */
/* JADX INFO: loaded from: HERO-Emulator-V2.jar:loader/MemHandler.class */
class MemHandler extends URLStreamHandler {
    private final byte[] data;
    private final String name;

    public MemHandler(byte[] data, String name) {
        this.data = data;
        this.name = name;
    }

    @Override // java.net.URLStreamHandler
    protected URLConnection openConnection(URL u) {
        return new MemConnection(u, this.data, this.name);
    }
}
