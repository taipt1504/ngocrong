package org.microemu.microedition.io;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.io.Connection;
import org.microemu.microedition.Implementation;

public interface ConnectorDelegate extends Implementation {
   OutputStream openOutputStream(String name) throws IOException;

   Connection open(String name, int mode) throws IOException;

   InputStream openInputStream(String name) throws IOException;

   DataOutputStream openDataOutputStream(String name) throws IOException;

   Connection open(String name) throws IOException;

   DataInputStream openDataInputStream(String name) throws IOException;

   Connection open(String name, int mode, boolean timeouts) throws IOException;
}
