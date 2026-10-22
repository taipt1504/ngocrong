package javax.microedition.io.file;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import javax.microedition.io.StreamConnection;

public interface FileConnection extends StreamConnection {
   void mkdir() throws IOException;

   boolean canRead();

   void setWritable(boolean writable) throws IOException;

   void truncate(long byteOffset) throws IOException;

   long availableSize();

   OutputStream openOutputStream(long byteOffset) throws IOException;

   @Override
   DataInputStream openDataInputStream() throws IOException;

   @Override
   InputStream openInputStream() throws IOException;

   long fileSize() throws IOException;

   boolean exists();

   @Override
   DataOutputStream openDataOutputStream() throws IOException;

   void setHidden(boolean hidden);

   String getPath();

   void setReadable(boolean readable) throws IOException;

   void rename(String newName) throws IOException;

   Enumeration list() throws IOException;

   long lastModified();

   void delete() throws IOException;

   void create() throws IOException;

   boolean canWrite();

   String getURL();

   long directorySize(boolean includeSubDirs) throws IOException;

   @Override
   OutputStream openOutputStream() throws IOException;

   long usedSize() throws IOException;

   boolean isDirectory();

   boolean isOpen();

   void setFileConnection(String fileName);

   boolean isHidden();

   String getName();

   Enumeration list(String filter, boolean includeHidden) throws IOException;

   long totalSize();
}
