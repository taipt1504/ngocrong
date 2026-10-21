package javax.microedition.io;

import java.io.DataInput;
import java.io.DataOutput;
import java.net.UnknownHostException;

public interface Datagram extends DataInput, DataOutput {
   void reset();

   void setAddress(Datagram reference);

   void setData(byte[] buffer, int offset, int len);

   int getLength();

   int getOffset();

   void setAddress(String address) throws UnknownHostException;

   void setLength(int len);

   byte[] getData();

   String getAddress();
}
