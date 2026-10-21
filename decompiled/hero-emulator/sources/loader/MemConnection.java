package loader;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: Bootstrap.java */
/* JADX INFO: loaded from: HERO-Emulator-V2.jar:loader/MemConnection.class */
class MemConnection extends URLConnection {
    private final byte[] data;
    private final String name;

    public MemConnection(URL u, byte[] data, String name) {
        super(u);
        this.data = data;
        this.name = name;
    }

    @Override // java.net.URLConnection
    public void connect() {
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() {
        return new ByteArrayInputStream(this.data);
    }

    @Override // java.net.URLConnection
    public int getContentLength() {
        return this.data.length;
    }

    @Override // java.net.URLConnection
    public String getContentType() {
        return guessContentTypeFromName(this.name);
    }
}
