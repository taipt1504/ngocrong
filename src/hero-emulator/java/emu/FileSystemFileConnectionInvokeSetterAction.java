package emu;

import java.io.IOException;
import java.lang.reflect.Method;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionInvokeSetterAction implements PrivilegedExceptionAction {
   public final FileSystemFileConnection connection;
   public final Method method;
   public final Boolean value;

   public FileSystemFileConnectionInvokeSetterAction(FileSystemFileConnection fileConnection, Method setter, Boolean argument) {
      this.connection = fileConnection;
      this.method = setter;
      this.value = argument;
   }

   @Override
   public final Object run() throws IOException {
      try {
         this.method.invoke(FileSystemFileConnection.getFile(this.connection), this.value);
      } catch (Exception exception) {
         throw new IOException(exception.getCause().getMessage());
      }

      FileSystemFileConnection.getFile(this.connection).setReadOnly();
      return null;
   }
}
