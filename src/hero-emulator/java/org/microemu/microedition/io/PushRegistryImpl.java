package org.microemu.microedition.io;

import javax.microedition.io.ConnectionNotFoundException;
import org.microemu.microedition.Implementation;

public class PushRegistryImpl implements Implementation, PushRegistryDelegate {
   @Override
   public String[] listConnections(boolean available) {
      return new String[0];
   }

   @Override
   public String getMIDlet(String connection) {
      return null;
   }

   @Override
   public void registerConnection(String connection, String midlet, String filter) {
   }

   @Override
   public boolean unregisterConnection(String connection) {
      return false;
   }

   @Override
   public long registerAlarm(String midlet, long time) throws ConnectionNotFoundException {
      throw new ConnectionNotFoundException();
   }

   @Override
   public String getFilter(String connection) {
      return null;
   }
}
