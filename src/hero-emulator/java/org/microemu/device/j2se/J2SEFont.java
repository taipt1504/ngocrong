package org.microemu.device.j2se;

import org.microemu.device.impl.Font;

public interface J2SEFont extends Font {
   java.awt.Font getFont();

   void setAntialiasing(boolean enabled);
}
