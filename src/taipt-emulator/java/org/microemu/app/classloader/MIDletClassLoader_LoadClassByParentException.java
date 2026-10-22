package org.microemu.app.classloader;

public final class MIDletClassLoader_LoadClassByParentException extends ClassNotFoundException {
   public MIDletClassLoader_LoadClassByParentException(String name) {
      super(name);
   }
}
