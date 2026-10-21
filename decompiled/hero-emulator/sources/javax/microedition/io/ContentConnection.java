package javax.microedition.io;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/io/ContentConnection.class */
public interface ContentConnection extends StreamConnection {
    long getLength();

    String getEncoding();

    String getType();
}
