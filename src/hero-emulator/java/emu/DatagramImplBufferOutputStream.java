package emu;

import java.io.OutputStream;
import java.nio.BufferOverflowException;
import org.microemu.cldc.datagram.DatagramImpl;

public final class DatagramImplBufferOutputStream extends OutputStream {
   public final DatagramImpl datagram;
   public int originalOffset;
   public int offset;

   public DatagramImplBufferOutputStream(DatagramImpl datagramImpl) {
      this.datagram = datagramImpl;
      this.originalOffset = DatagramImpl.getPacket(datagramImpl).getOffset();
      this.offset = this.originalOffset;
   }

   @Override
   public final void write(int b) {
      byte[] abyte = DatagramImpl.getPacket(this.datagram).getData();
      if (this.offset == abyte.length - 1) {
         throw new BufferOverflowException();
      }

      abyte[this.offset++] = (byte)b;
   }
}
