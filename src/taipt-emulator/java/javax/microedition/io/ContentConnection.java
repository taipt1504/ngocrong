package javax.microedition.io;

public interface ContentConnection extends StreamConnection {
   long getLength();

   String getEncoding();

   String getType();
}
