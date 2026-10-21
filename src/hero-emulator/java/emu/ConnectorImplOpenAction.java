package emu;

import java.security.PrivilegedExceptionAction;
import javax.microedition.io.ConnectionNotFoundException;
import org.microemu.microedition.io.ConnectorImpl;

public final class ConnectorImplOpenAction implements PrivilegedExceptionAction {
   public final ConnectorImpl connector;
   public final String name;
   public final int mode;
   public final boolean timeouts;

   @Override
   public final Object run() throws ConnectionNotFoundException {
      try {
         return !ConnectorImpl.debugConnectionInvocations && !ConnectorImpl.getNeedPrivilegedCalls(this.connector)
            ? ConnectorImpl.callA(this.connector, this.name, this.mode, this.timeouts)
            : ConnectorImpl.callA(this.connector, this.name, this.mode, this.timeouts, ConnectorImpl.getNeedPrivilegedCalls(this.connector));
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }
   }

   public ConnectorImplOpenAction(ConnectorImpl connectorImpl, String connectionName, int accessMode, boolean useTimeouts) {
      this.connector = connectorImpl;
      this.name = connectionName;
      this.mode = accessMode;
      this.timeouts = useTimeouts;
   }
}
