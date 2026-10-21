package javax.microedition.io;

import java.io.IOException;
import java.net.SocketException;
import java.net.UnknownHostException;

public interface DatagramConnection extends Connection {
   Datagram newDatagram(int size, String addr) throws UnknownHostException;

   Datagram newDatagram(byte[] buf, int size, String addr) throws UnknownHostException;

   void send(Datagram dgram) throws IOException;

   void receive(Datagram dgram) throws IOException;

   Datagram newDatagram(int size) throws UnknownHostException;

   int getNominalLength() throws SocketException;

   Datagram newDatagram(byte[] buf, int size) throws UnknownHostException;

   int getMaximumLength() throws SocketException;
}
