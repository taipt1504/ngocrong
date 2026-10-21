package org.microemu.device.impl;

import java.io.IOException;
import java.net.URL;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Image;
import org.microemu.device.DeviceDisplay;

public interface DeviceDisplayImpl extends DeviceDisplay {
   SoftButton createSoftButton(
      int skinVersion,
      String name,
      Shape shape,
      int keyCode,
      String keyboardKeys,
      Rectangle paintable,
      String alignmentName,
      Vector commands,
      javax.microedition.lcdui.Font font
   );

   void setResizable(boolean state);

   void setMode123Image(PositionedImage object);

   SoftButton createSoftButton(int skinVersion, String name, Rectangle paintable, Image normalImage, Image pressedImage);

   void setNumAlphaLevels(int i);

   void setNumColors(int i);

   boolean isResizable();

   void setModeAbcLowerImage(PositionedImage object);

   void setForegroundColor(Color color);

   Image createSystemImage(URL url) throws IOException;

   void setDisplayRectangle(Rectangle rectangle);

   void setDisplayPaintable(Rectangle rectangle);

   void setBackgroundColor(Color color);

   void setIsColor(boolean b);

   Button createButton(
      int skinVersion, String name, Shape shape, int keyCode, String keyboardKeys, String keyboardChars, Hashtable inputToChars, boolean modeChange
   );

   void setModeAbcUpperImage(PositionedImage object);
}
