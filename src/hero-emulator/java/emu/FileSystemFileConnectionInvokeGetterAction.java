package emu;

import java.io.IOException;
import java.lang.reflect.Method;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionInvokeGetterAction implements PrivilegedExceptionAction {
   public final FileSystemFileConnection connection;
   public final Method method;

   public FileSystemFileConnectionInvokeGetterAction(FileSystemFileConnection fileConnection, Method getter) {
      this.connection = fileConnection;
      this.method = getter;
   }

   @Override
   public final Object run() throws IOException {
      try {
         return this.method.invoke(FileSystemFileConnection.getFile(this.connection));
      } catch (Exception exception) {
         throw new IOException(exception.getCause().getMessage());
      }
   }
}
