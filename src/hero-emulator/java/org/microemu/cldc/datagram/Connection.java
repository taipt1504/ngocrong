package org.microemu.cldc.datagram;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import javax.microedition.io.Datagram;
import javax.microedition.io.DatagramConnection;
import javax.microedition.io.UDPDatagramConnection;
import org.microemu.microedition.io.ConnectionImplementation;

public class Connection implements UDPDatagramConnection, ConnectionImplementation, DatagramConnection {
   public static final String PROTOCOL = "datagram://";
   public String address;
   public DatagramSocket socket;

   @Override
   public int getNominalLength() throws SocketException {
      return this.getMaximumLength();
   }

   @Override
   public int getMaximumLength() throws SocketException {
      return Math.min(this.socket.getReceiveBufferSize(), this.socket.getSendBufferSize());
   }

   @Override
   public javax.microedition.io.Connection openConnection(String name, int mode, boolean timeouts) throws IOException {
      if (!org.microemu.cldc.http.Connection.isAllowNetworkConnection()) {
         throw new IOException("No network");
      }

      if (!name.startsWith("datagram://")) {
         throw new IOException("Invalid Protocol " + name);
      }

      this.address = name.substring(11);
      if ((mode = this.address.indexOf(58)) == -1) {
         throw new IOException("port missing");
      }

      int i = Integer.parseInt(this.address.substring(mode + 1));
      if (mode == 0) {
         this.socket = new DatagramSocket(i);
      } else {
         String s = this.address.substring(0, mode);
         this.socket = new DatagramSocket();
         this.socket.connect(InetAddress.getByName(s), i);
      }

      return this;
   }

   @Override
   public void send(Datagram dgram) throws IOException {
      DatagramImpl datagramimpl;
      this.socket.send((datagramimpl = (DatagramImpl)dgram).packet);
   }

   @Override
   public void close() {
      this.socket.close();
   }

   @Override
   public Datagram newDatagram(byte[] buf, int size, String addr) throws UnknownHostException {
      DatagramImpl datagramimpl;
      (datagramimpl = new DatagramImpl(buf, size)).setAddress(addr);
      return datagramimpl;
   }

   @Override
   public String getLocalAddress() throws UnknownHostException {
      InetAddress inetaddress;
      if (this.socket.getInetAddress() == null) {
         inetaddress = InetAddress.getLocalHost();
      } else {
         inetaddress = this.socket.getLocalAddress();
      }

      return inetaddress.getHostAddress();
   }

   @Override
   public Datagram newDatagram(byte[] buf, int size) throws UnknownHostException {
      return this.newDatagram(buf, size, this.address);
   }

   @Override
   public int getLocalPort() {
      return this.socket.getLocalPort();
   }

   @Override
   public Datagram newDatagram(int size) throws UnknownHostException {
      return this.newDatagram(size, this.address);
   }

   @Override
   public void receive(Datagram dgram) throws IOException {
      DatagramImpl datagramimpl;
      this.socket.receive((datagramimpl = (DatagramImpl)dgram).packet);
   }

   @Override
   public Datagram newDatagram(int size, String addr) throws UnknownHostException {
      DatagramImpl datagramimpl;
      (datagramimpl = new DatagramImpl(size)).setAddress(addr);
      return datagramimpl;
   }
}
