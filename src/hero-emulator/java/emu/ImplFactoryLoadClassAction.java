package emu;

import java.security.PrivilegedExceptionAction;
import org.microemu.microedition.ImplFactory;

public final class ImplFactoryLoadClassAction implements PrivilegedExceptionAction {
   public final String className;

   @Override
   public final Object run() throws IllegalAccessException, InstantiationException {
      Class oclass = null;

      try {
         oclass = (ImplFactory.class$org$microemu$microedition$ImplFactory == null
               ? (ImplFactory.class$org$microemu$microedition$ImplFactory = ImplFactory.class$("org.microemu.microedition.ImplFactory"))
               : ImplFactory.class$org$microemu$microedition$ImplFactory)
            .getClassLoader()
            .loadClass(this.className);
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }

      try {
         oclass.getConstructor((Class<?>[])null);
      } catch (NoSuchMethodException nosuchmethodexception) {
         throw new InstantiationException("No default constructor in class " + this.className);
      }

      return oclass.newInstance();
   }

   public ImplFactoryLoadClassAction(ImplFactory factory, String name) {
      this.className = name;
   }
}
