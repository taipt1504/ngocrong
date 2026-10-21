package org.microemu.microedition.io;

import javax.microedition.io.ConnectionNotFoundException;

public interface PushRegistryDelegate {
   long registerAlarm(String midlet, long time) throws ConnectionNotFoundException;

   String getMIDlet(String connection);

   boolean unregisterConnection(String connection);

   String getFilter(String connection);

   void registerConnection(String connection, String midlet, String filter);

   String[] listConnections(boolean available);
}
