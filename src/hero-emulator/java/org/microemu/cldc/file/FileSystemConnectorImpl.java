package org.microemu.cldc.file;

import emu.FileSystemConnectorOpenAction;
import java.io.IOException;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.List;
import java.util.Vector;
import org.microemu.microedition.ImplementationUnloadable;
import org.microemu.microedition.io.ConnectorAdapter;

public class FileSystemConnectorImpl extends ConnectorAdapter implements ImplementationUnloadable {
   public static final String PROTOCOL = "file://";
   public AccessControlContext acc = AccessController.getContext();
   public List openConnection = new Vector();
   public String fsRoot;

   @Override
   public javax.microedition.io.Connection open(String name, int mode, boolean timeouts) throws IOException {
      if (!name.startsWith("file://")) {
         throw new IOException("Invalid Protocol " + name);
      }

      javax.microedition.io.Connection connection = (javax.microedition.io.Connection)doPrivilegedIO(new FileSystemConnectorOpenAction(this, name), this.acc);
      this.openConnection.add(connection);
      return connection;
   }

   public FileSystemConnectorImpl(String root) {
      this.fsRoot = root;
   }

   public static String getFsRoot(FileSystemConnectorImpl connector) {
      return connector.fsRoot;
   }

   @Override
   public void unregisterImplementation() throws Throwable {
      FileSystem.unregisterImplementation(this);
   }

   public static Object doPrivilegedIO(PrivilegedExceptionAction action, AccessControlContext context) throws IOException {
      try {
         return AccessController.doPrivileged(action, context);
      } catch (PrivilegedActionException privilegedactionexception) {
         if (privilegedactionexception.getCause() instanceof IOException) {
            throw (IOException)privilegedactionexception.getCause();
         } else {
            throw new IOException(privilegedactionexception.toString());
         }
      }
   }
}
