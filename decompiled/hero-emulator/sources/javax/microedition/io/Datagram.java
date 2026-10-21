package javax.microedition.io;

import java.io.DataInput;
import java.io.DataOutput;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/io/Datagram.class */
public interface Datagram extends DataInput, DataOutput {
    void reset();

    void setAddress(Datagram datagram);

    void setData(byte[] bArr, int i, int i2);

    int getLength();

    int getOffset();

    void setAddress(String str) throws UnknownHostException;

    void setLength(int i);

    byte[] getData();

    String getAddress();
}
