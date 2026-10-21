package javax.microedition.io;

import java.io.IOException;
import java.net.SocketException;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/io/DatagramConnection.class */
public interface DatagramConnection extends Connection {
    Datagram newDatagram(int i, String str) throws UnknownHostException;

    Datagram newDatagram(byte[] bArr, int i, String str) throws UnknownHostException;

    void send(Datagram datagram) throws IOException;

    void receive(Datagram datagram) throws IOException;

    Datagram newDatagram(int i) throws UnknownHostException;

    int getNominalLength() throws SocketException;

    Datagram newDatagram(byte[] bArr, int i) throws UnknownHostException;

    int getMaximumLength() throws SocketException;
}
