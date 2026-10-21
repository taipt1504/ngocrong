package javax.microedition.io.file;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import javax.microedition.io.StreamConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/io/file/FileConnection.class */
public interface FileConnection extends StreamConnection {
    void mkdir() throws IOException;

    boolean canRead();

    void setWritable(boolean z) throws IOException;

    void truncate(long j) throws IOException;

    long availableSize();

    OutputStream openOutputStream(long j) throws IOException;

    @Override // javax.microedition.io.InputConnection
    DataInputStream openDataInputStream() throws IOException;

    @Override // javax.microedition.io.InputConnection
    InputStream openInputStream() throws IOException;

    long fileSize() throws IOException;

    boolean exists();

    @Override // javax.microedition.io.OutputConnection
    DataOutputStream openDataOutputStream() throws IOException;

    void setHidden(boolean z);

    String getPath();

    void setReadable(boolean z) throws IOException;

    void rename(String str) throws IOException;

    Enumeration list() throws IOException;

    long lastModified();

    void delete() throws IOException;

    void create() throws IOException;

    boolean canWrite();

    String getURL();

    long directorySize(boolean z) throws IOException;

    @Override // javax.microedition.io.OutputConnection
    OutputStream openOutputStream() throws IOException;

    long usedSize() throws IOException;

    boolean isDirectory();

    boolean isOpen();

    void setFileConnection(String str);

    boolean isHidden();

    String getName();

    Enumeration list(String str, boolean z) throws IOException;

    long totalSize();
}
