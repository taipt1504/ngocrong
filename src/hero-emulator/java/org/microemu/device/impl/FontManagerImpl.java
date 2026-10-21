package org.microemu.device.impl;

import java.net.URL;
import org.microemu.device.FontManager;

public interface FontManagerImpl extends FontManager {
   void setFont(String face, String style, String size, Font font);

   Font createSystemFont(String defName, String defStyle, int defSize, boolean antialias);

   void setAntialiasing(boolean antialias);

   Font createTrueTypeFont(URL defUrl, String defStyle, int defSize, boolean antialias);
}
