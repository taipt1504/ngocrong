package org.microemu.microedition.io;

import java.io.IOException;
import javax.microedition.io.Connection;

public interface ConnectionImplementation {
   Connection openConnection(String name, int mode, boolean timeouts) throws IOException;
}
