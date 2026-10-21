package org.microemu.cldc.socket;

import java.io.IOException;
import org.microemu.cldc.ClosedConnection;

public class Connection implements ClosedConnection {
   public void close() {
   }

   @Override
   public javax.microedition.io.Connection open(String name) throws IOException {
      if (!org.microemu.cldc.http.Connection.isAllowNetworkConnection()) {
         throw new IOException("No network");
      }

      int i = name.lastIndexOf(58);
      int j = Integer.parseInt(name.substring(i + 1));
      String s;
      return (s = name.substring(9, i)).length() > 0 ? new SocketConnection(s, j) : new ServerSocketConnection(j);
   }
}
