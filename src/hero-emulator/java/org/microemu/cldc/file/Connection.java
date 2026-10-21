package org.microemu.cldc.file;

import java.io.IOException;
import org.microemu.microedition.io.ConnectionImplementation;

public class Connection implements ConnectionImplementation {
   public static final int CONNECTIONTYPE_SYSTEM_FS = 0;
   public static final String PROTOCOL = "file://";
   public static int connectionType = 0;

   @Override
   public javax.microedition.io.Connection openConnection(String name, int mode, boolean timeouts) throws IOException {
      if (!name.startsWith("file://")) {
         throw new IOException("Invalid Protocol " + name);
      } else {
         return new FileSystemFileConnection((String)null, name.substring(7), (FileSystemConnectorImpl)null);
      }
   }

   public static int getConnectionType() {
      return 0;
   }
}
