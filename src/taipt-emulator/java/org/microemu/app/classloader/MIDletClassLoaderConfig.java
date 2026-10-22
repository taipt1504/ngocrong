package org.microemu.app.classloader;

import java.util.List;
import java.util.Vector;
import org.microemu.app.ConfigurationException;

public class MIDletClassLoaderConfig {
   public static final int DELEGATION_SYSTEM = 3;
   public static final int DELEGATION_STRICT = 0;
   public static final int DELEGATION_RELAXED = 1;
   public static final int DELEGATION_DELEGATING = 2;
   public int delegationType = 0;
   public boolean delegationSelected = false;
   public List appclasses = new Vector();
   public List appclasspath = new Vector();

   public void addAppClass(String className) throws ConfigurationException {
      if (this.delegationType == 3) {
         throw new ConfigurationException("Can't extend system CLASSPATH");
      }

      this.appclasses.add(className);
   }

   public int getDelegationType(boolean forJad) {
      return !this.delegationSelected && !forJad ? 1 : this.delegationType;
   }

   public void setDelegationType(String delegation) throws ConfigurationException {
      if ("strict".equalsIgnoreCase(delegation)) {
         this.delegationType = 0;
      } else if ("relaxed".equalsIgnoreCase(delegation)) {
         this.delegationType = 1;
      } else if ("delegating".equalsIgnoreCase(delegation)) {
         this.delegationType = 2;
      } else {
         if (!"system".equalsIgnoreCase(delegation)) {
            throw new ConfigurationException("Unknown delegationType [" + delegation + "]");
         }

         if (this.appclasses.size() != 0 || this.appclasspath.size() != 0) {
            throw new ConfigurationException("Can't extend system CLASSPATH");
         }

         this.delegationType = 3;
      }

      this.delegationSelected = true;
   }

   public boolean isClassLoaderDisabled() {
      return this.delegationType == 3;
   }

   public void addAppClassPath(String path) throws ConfigurationException {
      if (this.delegationType == 3) {
         throw new ConfigurationException("Can't extend system CLASSPATH");
      }

      this.appclasspath.add(path);
   }
}
