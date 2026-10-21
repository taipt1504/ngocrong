package org.microemu.microedition;

import emu.ImplFactoryLoadClassAction;
import emu.ImplFactoryNewInstanceAction;
import emu.ImplFactorySingletonHolder;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.util.HashMap;
import java.util.Map;
import org.microemu.microedition.io.ConnectorDelegate;

public class ImplFactory {
   public static final String DEFAULT = "org.microemu.default";
   public static Class class$org$microemu$microedition$io$ConnectorDelegate;
   public static Class class$org$microemu$microedition$ImplFactory;
   public Map implementationsGCF;
   public AccessControlContext acc;
   public Map implementations = new HashMap();

   public Object getDefaultImplementation(Class delegateInterface) {
      try {
         String s;
         if ((s = delegateInterface.getName()).endsWith("Delegate")) {
            s = s.substring(0, s.length() - 8);
         }

         s = s + "Impl";
         return AccessController.doPrivileged(new ImplFactoryLoadClassAction(this, s), this.acc);
      } catch (Throwable throwable) {
         throw new RuntimeException("Unable create " + delegateInterface.getName() + " implementation", throwable);
      }
   }

   public static Implementation getImplementation(Class origClass, Class delegateInterface) {
      Object object;
      if ((object = instance().implementations.get(delegateInterface)) != null) {
         return object instanceof Class ? (Implementation)instance().implementationNewInstance((Class)object) : (Implementation)object;
      } else {
         return (Implementation)instance().getDefaultImplementation(delegateInterface);
      }
   }

   public ImplFactory(byte dummy) {
      this();
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   public static void register(Class delegate, Class implementationClass) {
      instance().implementations.put(delegate, implementationClass);
   }

   public static ImplFactory instance() {
      return ImplFactorySingletonHolder.getInstance();
   }

   public static void registerGCF(String scheme, Object implementation) throws Throwable {
      if (!(class$org$microemu$microedition$io$ConnectorDelegate == null
            ? (class$org$microemu$microedition$io$ConnectorDelegate = class$("org.microemu.microedition.io.ConnectorDelegate"))
            : class$org$microemu$microedition$io$ConnectorDelegate)
         .isAssignableFrom(implementation.getClass())) {
         throw new IllegalArgumentException();
      }

      if (scheme == null) {
         scheme = "org.microemu.default";
      }

      Object object;
      if ((object = instance().implementationsGCF.get(scheme)) instanceof ImplementationUnloadable) {
         ((ImplementationUnloadable)object).unregisterImplementation();
      }

      instance().implementationsGCF.put(scheme, implementation);
   }

   public static String getCGFScheme(String name) {
      return name.substring(0, name.indexOf(58));
   }

   public static void unregister(Class delegate, Class implementation) {
   }

   public static void register(Class delegate, Object implementationInstance) {
      instance().implementations.put(delegate, implementationInstance);
   }

   public ImplFactory() {
      this.implementationsGCF = new HashMap();
      this.acc = AccessController.getContext();
   }

   public static ConnectorDelegate getCGFImplementation(String name) throws Throwable {
      name = getCGFScheme(name);
      ConnectorDelegate connectordelegate;
      if ((connectordelegate = (ConnectorDelegate)instance().implementationsGCF.get(name)) != null) {
         return connectordelegate;
      } else {
         return (connectordelegate = (ConnectorDelegate)instance().implementationsGCF.get("org.microemu.default")) != null
            ? connectordelegate
            : (ConnectorDelegate)instance()
               .getDefaultImplementation(
                  class$org$microemu$microedition$io$ConnectorDelegate == null
                     ? (class$org$microemu$microedition$io$ConnectorDelegate = class$("org.microemu.microedition.io.ConnectorDelegate"))
                     : class$org$microemu$microedition$io$ConnectorDelegate
               );
      }
   }

   public Object implementationNewInstance(Class implClass) {
      try {
         return AccessController.doPrivileged(new ImplFactoryNewInstanceAction(this, implClass), this.acc);
      } catch (Throwable throwable) {
         throw new RuntimeException("Unable create " + implClass.getName() + " implementation", throwable);
      }
   }

   public static void unregistedGCF(String scheme, Object implementation) throws Throwable {
      if (!(class$org$microemu$microedition$io$ConnectorDelegate == null
            ? (class$org$microemu$microedition$io$ConnectorDelegate = class$("org.microemu.microedition.io.ConnectorDelegate"))
            : class$org$microemu$microedition$io$ConnectorDelegate)
         .isAssignableFrom(implementation.getClass())) {
         throw new IllegalArgumentException();
      }

      if (scheme == null) {
         scheme = "org.microemu.default";
      }

      if (instance().implementationsGCF.get(scheme) == implementation) {
         instance().implementationsGCF.remove(scheme);
      }
   }
}
