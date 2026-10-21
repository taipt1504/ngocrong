package org.microemu.device;

import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Image;

public interface DeviceDisplay {
   int getWidth();

   boolean isFullScreenMode();

   MutableImage getDisplayImage();

   Image createRGBImage(int[] rgb, int width, int height, boolean processAlpha);

   Image createImage(String name) throws IOException;

   Image createImage(InputStream is) throws IOException;

   Image createImage(Image source);

   Image createImage(int width, int height);

   void repaint(int x, int y, int width, int height);

   void setScrollUp(boolean state);

   int numAlphaLevels();

   boolean isColor();

   void setScrollDown(boolean state);

   int getFullWidth();

   int getFullHeight();

   int numColors();

   Image createImage(byte[] imageData, int imageOffset, int imageLength) throws IOException;

   int getHeight();

   Image createImage(Image image, int x, int y, int width, int height, int transform);
}
