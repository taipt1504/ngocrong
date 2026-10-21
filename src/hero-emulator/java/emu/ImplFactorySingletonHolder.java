package emu;

import org.microemu.microedition.ImplFactory;

public final class ImplFactorySingletonHolder {
   public static ImplFactory instance = new ImplFactory((byte)0);

   public static ImplFactory getInstance() {
      return instance;
   }
}
