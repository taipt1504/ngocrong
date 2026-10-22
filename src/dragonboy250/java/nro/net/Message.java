package nro.net;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public final class Message {
   public ByteArrayOutputStream byteArrayOutputStream = null;
   public DataOutputStream write = null;
   public ByteArrayInputStream bais = null;
   public DataInputStream read = null;
   public byte command;

   public Message(byte cmd) {
      this.command = cmd;
      this.byteArrayOutputStream = new ByteArrayOutputStream(1024);
      this.write = new DataOutputStream(this.byteArrayOutputStream);
   }

   public final DataInputStream reader() {
      return this.read;
   }

   public final void cleanup() {
      try {
         if (this.read != null) {
            this.read.close();
         }

         if (this.write != null) {
            this.write.close();
            return;
         }
      } catch (IOException ioexception) {
      }
   }

   public Message() {
   }

   public final DataOutputStream writer() {
      return this.write;
   }

   public Message(byte cmd, byte[] data) {
      this.command = cmd;
      this.bais = new ByteArrayInputStream(data);
      this.read = new DataInputStream(this.bais);
   }

   public final byte[] getData() {
      return this.byteArrayOutputStream.toByteArray();
   }

   public final int readInt() throws IOException {
      return this.read.readInt();
   }
}
