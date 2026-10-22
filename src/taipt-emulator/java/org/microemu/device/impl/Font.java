package org.microemu.device.impl;

public interface Font {
   int charWidth(char ch);

   int charsWidth(char[] ch, int offset, int length);

   int stringWidth(String str);

   int getBaselinePosition();

   int getHeight();
}
