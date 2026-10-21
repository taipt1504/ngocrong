package org.microemu.cldc.datagram;

import emu.DatagramImplBufferOutputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import javax.microedition.io.Datagram;

public class DatagramImpl implements Datagram {
   public DatagramPacket packet;
   public DataInputStream dis;
   public DatagramImplBufferOutputStream os;
   public DataOutputStream dos;

   @Override
   public byte readByte() throws IOException {
      return this.dis.readByte();
   }

   @Override
   public void writeByte(int v) throws IOException {
      this.dos.writeByte(v);
   }

   @Override
   public void write(byte[] b) throws IOException {
      this.dos.write(b);
   }

   @Override
   public int readInt() throws IOException {
      return this.dis.readInt();
   }

   @Override
   public void readFully(byte[] b, int off, int len) throws IOException {
      this.dis.read(b, off, len);
   }

   public DatagramImpl(byte[] buf, int length) {
      this.packet = new DatagramPacket(buf, length);
      this.initialiseInOut();
   }

   @Override
   public boolean readBoolean() throws IOException {
      return this.dis.readBoolean();
   }

   @Override
   public void writeFloat(float v) throws IOException {
      this.dos.writeFloat(v);
   }

   @Override
   public int getOffset() {
      return this.packet.getOffset();
   }

   @Override
   public short readShort() throws IOException {
      return this.dis.readShort();
   }

   @Override
   public int skipBytes(int n) throws IOException {
      return this.dis.skipBytes(n);
   }

   @Override
   public void writeDouble(double v) throws IOException {
      this.dos.writeDouble(v);
   }

   @Override
   public int readUnsignedShort() throws IOException {
      return this.dis.readUnsignedShort();
   }

   public DatagramImpl(int size) {
      if (size <= 0) {
         throw new IllegalArgumentException("Invalid size: " + size);
      }

      this.packet = new DatagramPacket(new byte[size], size);
      this.initialiseInOut();
   }

   @Override
   public int getLength() {
      return this.packet.getLength();
   }

   @Override
   public long readLong() throws IOException {
      return this.dis.readLong();
   }

   @Override
   public int readUnsignedByte() throws IOException {
      return this.dis.readUnsignedByte();
   }

   @Override
   public char readChar() throws IOException {
      return this.dis.readChar();
   }

   @Override
   public void writeShort(int v) throws IOException {
      this.dos.writeShort(v);
   }

   @Override
   public void readFully(byte[] b) throws IOException {
      this.dis.readFully(b);
   }

   @Override
   public double readDouble() throws IOException {
      return this.dis.readDouble();
   }

   @Override
   public void writeBoolean(boolean v) throws IOException {
      this.dos.writeBoolean(v);
   }

   @Override
   public void writeBytes(String s) throws IOException {
      this.dos.writeBytes(s);
   }

   @Override
   public void setAddress(Datagram reference) {
      DatagramImpl datagramimpl;
      this.packet.setAddress((datagramimpl = (DatagramImpl)reference).packet.getAddress());
      this.packet.setPort((datagramimpl = (DatagramImpl)reference).packet.getPort());
   }

   @Override
   public byte[] getData() {
      return this.packet.getData();
   }

   @Override
   public void writeInt(int v) throws IOException {
      this.dos.writeInt(v);
   }

   @Override
   public void reset() {
      try {
         DatagramImplBufferOutputStream datagramimplbufferoutputstream = null;
         datagramimplbufferoutputstream = this.os;
         this.os.offset = datagramimplbufferoutputstream.originalOffset;
         this.dis.reset();
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }
   }

   @Override
   public void writeChar(int v) throws IOException {
      this.dos.writeChar(v);
   }

   @Override
   public float readFloat() throws IOException {
      return this.dis.readFloat();
   }

   @Override
   public String readUTF() throws IOException {
      return this.dis.readUTF();
   }

   @Override
   public void writeLong(long v) throws IOException {
      this.dos.writeLong(v);
   }

   @Override
   public void write(int b) throws IOException {
      this.dos.write(b);
   }

   @Override
   public String getAddress() {
      return this.packet.getAddress().getCanonicalHostName() + ":" + this.packet.getPort();
   }

   @Override
   public void setAddress(String address) throws UnknownHostException {
      if (address == null) {
         throw new NullPointerException("address cannot emu.be null");
      }

      int i;
      if ((i = address.indexOf(58)) == -1) {
         throw new IllegalArgumentException("Missing port in address: " + address);
      }

      String s = address.substring(0, i);
      address = address.substring(i + 1);
      this.packet.setAddress(InetAddress.getByName(s));
      this.packet.setPort(Integer.parseInt(address));
   }

   @Override
   public void setLength(int len) {
      this.packet.setLength(len);
   }

   @Override
   public String readLine() throws IOException {
      return this.dis.readLine();
   }

   @Override
   public void write(byte[] b, int off, int len) throws IOException {
      this.dos.write(b, off, len);
   }

   @Override
   public void writeChars(String v) throws IOException {
      this.dos.writeChars(v);
   }

   @Override
   public void setData(byte[] buffer, int offset, int len) {
      this.packet.setData(buffer, offset, len);
   }

   public static DatagramPacket getPacket(DatagramImpl datagram) {
      return datagram.packet;
   }

   public void initialiseInOut() {
      this.os = new DatagramImplBufferOutputStream(this);
      this.dos = new DataOutputStream(this.os);
      this.dis = new DataInputStream(new ByteArrayInputStream(this.packet.getData()));
   }

   @Override
   public void writeUTF(String str) throws IOException {
      this.dos.writeUTF(str);
   }
}
