package org.microemu.device;

import javax.microedition.lcdui.Font;

public interface FontManager {
   int charWidth(Font f, char ch);

   int charsWidth(Font f, char[] ch, int offset, int length);

   int stringWidth(Font f, String str);

   int getBaselinePosition(Font f);

   int getHeight(Font f);

   void init();
}
