package org.microemu.microedition.io;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.io.Connection;
import javax.microedition.io.InputConnection;
import javax.microedition.io.OutputConnection;

public abstract class ConnectorAdapter implements ConnectorDelegate {
   @Override
   public Connection open(String name) throws IOException {
      return this.open(name, 3, false);
   }

   @Override
   public InputStream openInputStream(String name) throws IOException {
      return ((InputConnection)this.open(name)).openInputStream();
   }

   @Override
   public Connection open(String name, int mode) throws IOException {
      return this.open(name, mode, false);
   }

   @Override
   public DataInputStream openDataInputStream(String name) throws IOException {
      return ((InputConnection)this.open(name)).openDataInputStream();
   }

   @Override
   public abstract Connection open(String name, int mode, boolean timeouts) throws IOException;

   @Override
   public DataOutputStream openDataOutputStream(String name) throws IOException {
      return ((OutputConnection)this.open(name)).openDataOutputStream();
   }

   @Override
   public OutputStream openOutputStream(String name) throws IOException {
      return ((OutputConnection)this.open(name)).openOutputStream();
   }
}
