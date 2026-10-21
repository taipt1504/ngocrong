package javax.microedition.io;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import org.microemu.microedition.ImplFactory;

public class Connector {
   public static final int WRITE = 2;
   public static final int READ_WRITE = 3;
   public static final int READ = 1;

   public static Connection open(String name, int mode) throws Throwable {
      return ImplFactory.getCGFImplementation(name).open(name, mode);
   }

   public static Connection open(String name, int mode, boolean timeouts) throws Throwable {
      return ImplFactory.getCGFImplementation(name).open(name, mode, timeouts);
   }

   public static Connection open(String name) throws Throwable {
      return ImplFactory.getCGFImplementation(name).open(name);
   }

   public static DataOutputStream openDataOutputStream(String name) throws Throwable {
      return ImplFactory.getCGFImplementation(name).openDataOutputStream(name);
   }

   public static OutputStream openOutputStream(String name) throws Throwable {
      return ImplFactory.getCGFImplementation(name).openOutputStream(name);
   }

   public static InputStream openInputStream(String name) throws Throwable {
      return ImplFactory.getCGFImplementation(name).openInputStream(name);
   }

   public static DataInputStream openDataInputStream(String name) throws Throwable {
      return ImplFactory.getCGFImplementation(name).openDataInputStream(name);
   }
}
