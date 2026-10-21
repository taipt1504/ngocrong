package emu;

import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemConnectorImpl;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemConnectorOpenAction implements PrivilegedExceptionAction {
   public final FileSystemConnectorImpl connector;
   public final String url;

   public FileSystemConnectorOpenAction(FileSystemConnectorImpl connectorImpl, String connectionUrl) {
      this.connector = connectorImpl;
      this.url = connectionUrl;
   }

   @Override
   public final Object run() throws IOException {
      return new FileSystemFileConnection(FileSystemConnectorImpl.getFsRoot(this.connector), this.url.substring(7), this.connector);
   }
}
