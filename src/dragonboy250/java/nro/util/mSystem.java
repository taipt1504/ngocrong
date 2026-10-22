package nro.util;

import javax.microedition.io.ConnectionNotFoundException;
import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.TaiptMidlet;
import nro.gfx.FrameImage;
import nro.gfx.ImgByName;
import nro.gfx.MainImage;
import nro.gfx.XorImageLoader;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.model.Char;
import nro.net.Controller;
import nro.net.Session_ME;
import nro.screen.GameScr;
import nro.screen.LoginScr;
import nro.screen.ServerListScreen;
import nro.screen.SplashScr;

public final class mSystem {
   public static boolean unusedFlag1 = false;
   public static boolean unusedFlag2 = false;
   public static Image imgBlack = load("/mainImage/black.png");
   public static int clientType = 1;
   public static byte unusedByte = 0;
   public static byte curINAPP = 0;
   public static byte maxINAPP = 5;
   public static boolean unusedFlag3 = false;
   public static String publicID;

   public static Image loadImageRMS(String path) {
      String s = "/x" + mGraphics.zoomLevel + path;
      Res.outz("path load rms= " + path);
      Image image;
      if ((image = XorImageLoader.loadImage(path)) == null) {
         String[] astring = Res.split(Res.split(s, ".", 0)[0], "/", 0);
         byte[] abyte;
         if ((abyte = Rms.loadRMS("x" + mGraphics.zoomLevel + astring[astring.length - 1])) != null) {
            image = Image.createImage(abyte, 0, abyte.length);
         }
      }

      return image;
   }

   public static void paintFlyText(mGraphics g) {
      for (int i = 0; i < 5; i++) {
         if (GameScr.flyTextState[i] != -1 && GameCanvas.isPaint(GameScr.flyTextX[i], GameScr.flyTextY[i])) {
            if (GameScr.flyTextColor[i] == 0) {
               mFont.bigNumber_red.drawStringCenter(g, GameScr.flyTextString[i], GameScr.flyTextX[i], GameScr.flyTextY[i], 2);
            } else if (GameScr.flyTextColor[i] == 1) {
               mFont.bigNumber_yellow.drawStringCenter(g, GameScr.flyTextString[i], GameScr.flyTextX[i], GameScr.flyTextY[i], 2);
            } else if (GameScr.flyTextColor[i] == 2) {
               mFont.bigNumber_green.drawStringCenter(g, GameScr.flyTextString[i], GameScr.flyTextX[i], GameScr.flyTextY[i], 2);
            } else if (GameScr.flyTextColor[i] == 3) {
               mFont.bigNumber_yellow.drawStringBd(g, GameScr.flyTextString[i], GameScr.flyTextX[i], GameScr.flyTextY[i], 2, mFont.bigNumber_green);
            } else if (GameScr.flyTextColor[i] == 8) {
               mFont.tahoma_7_green.drawStringBd(g, GameScr.flyTextString[i], GameScr.flyTextX[i], GameScr.flyTextY[i], 2, mFont.tahoma_7b_dark);
            } else if (GameScr.flyTextColor[i] == 4) {
               mFont.tahoma_7_white.drawStringBd(g, GameScr.flyTextString[i], GameScr.flyTextX[i], GameScr.flyTextY[i], 2, mFont.tahoma_7_grey);
            } else if (GameScr.flyTextColor[i] == 5) {
               mFont.bigNumber_orange.drawStringCenter(g, GameScr.flyTextString[i], GameScr.flyTextX[i], GameScr.flyTextY[i], 2);
            } else if (GameScr.flyTextColor[i] == 6) {
               mFont.bigNumber_yellow.drawStringBd(g, GameScr.flyTextString[i], GameScr.flyTextX[i], GameScr.flyTextY[i], 2, mFont.bigNumber_red);
            } else if (GameScr.flyTextColor[i] == 7) {
               mFont.tahoma_7b_white.drawStringBd(g, GameScr.flyTextString[i], GameScr.flyTextX[i], GameScr.flyTextY[i], 2, mFont.tahoma_7b_dark);
            } else if (GameScr.flyTextColor[i] == 9) {
               mFont.tahoma_7_red.drawStringBd(g, GameScr.flyTextString[i], GameScr.flyTextX[i], GameScr.flyTextY[i], 2, mFont.tahoma_7b_dark);
            } else if (GameScr.flyTextColor[i] == 10) {
               mFont.tahoma_7_blue1.drawStringBd(g, GameScr.flyTextString[i], GameScr.flyTextX[i], GameScr.flyTextY[i], 2, mFont.tahoma_7b_dark);
            }
         }
      }
   }

   public static void waitWhileStopRead() {
      while (Controller.isStopReadMessage) {
         try {
            Thread.sleep(1000L);
         } catch (InterruptedException interruptedexception) {
            interruptedexception.printStackTrace();
         }
      }
   }

   public static int getWidth(Image img) {
      return clientType == 5 ? img.getWidth() : img.getWidth();
   }

   public static void paintBlackStrip(mGraphics g, int x, int y, int width) {
      width = width / mGraphics.getImageWidth(imgBlack) + 1;

      for (int i = 0; i < width; i++) {
         g.drawImage(imgBlack, x + i * mGraphics.getImageWidth(imgBlack), y, 0);
      }
   }

   public static void resetCurInapp() {
      curINAPP = 0;
   }

   public static void onDisconnected(boolean isResetServer) {
      Session_ME.gI().clearSendingMessage();
      Session_ME.gI2().clearSendingMessage();
      if (Controller.isLoadingData) {
         GameCanvas.instance.resetToLoginScrz();
         GameCanvas.startOK(mResources.pls_restart_game_error, 8885, null);
      } else {
         if (GameCanvas.currentScreen != GameCanvas.serverScreen) {
            GameCanvas.startOK(mResources.maychutathoacmatsong + " [2]", 8884, null);
         } else {
            GameCanvas.endDlg();
         }

         Char.isLoadingMap = false;
         if (isResetServer) {
            ServerListScreen.flagServer = 0;
         }

         GameCanvas.instance.resetToLoginScrz();
      }
   }

   public static FrameImage getFrameImage(String name) {
      FrameImage frameimage = null;
      MainImage mainimage = null;
      if ((mainimage = ImgByName.getImagePath(name, ImgByName.hashImagePath)).img != null) {
         int i;
         if ((i = mainimage.img.getHeight() / mainimage.nFrame) <= 0) {
            i = 1;
         }

         frameimage = new FrameImage(mainimage.img, mainimage.img.getWidth(), i);
      }

      return frameimage;
   }

   public static void println(String str) {
   }

   public static long currentTimeMillis() {
      return System.currentTimeMillis();
   }

   public static String numberTostring(long number) {
      String s = "" + number;
      boolean flag = false;

      try {
         if (number < 0L) {
            flag = true;
            number = -number;
            s = "" + number;
         }

         String s1;
         int i;
         if (number >= 1000000000L) {
            s1 = "b";
            long j = number / 1000000000L;
            i = ("" + j).length();
         } else if (number >= 1000000L) {
            s1 = "m";
            long k = number / 1000000L;
            i = ("" + k).length();
         } else {
            if (number < 1000L) {
               if (flag) {
                  return "-" + s;
               }

               return s;
            }

            s1 = "k";
            long l = number / 1000L;
            i = ("" + l).length();
         }

         int i1;
         if ((i1 = Integer.parseInt(s.substring(i, 2))) == 0) {
            s = s.substring(0, i) + s1;
         } else if (i1 % 10 == 0) {
            s = s.substring(0, i) + "," + s.substring(i, 1) + s1;
         } else {
            s = s.substring(0, i) + "," + s.substring(i, 2) + s1;
         }
      } catch (Exception exception) {
      }

      return flag ? "-" + s : s;
   }

   public static Image load(String path) {
      Image image = null;

      try {
         image = XorImageLoader.loadImage(path);
      } catch (Exception exception) {
      }

      return image;
   }

   public static void openHotlineUrl() {
      try {
         TaiptMidlet.instance.platformRequest(ServerListScreen.linkweb);
      } catch (ConnectionNotFoundException connectionnotfoundexception) {
         connectionnotfoundexception.printStackTrace();
      }
   }

   public static Image loadImage(String path) {
      path = "/x" + mGraphics.zoomLevel + path;
      Image image = null;

      try {
         image = Image.createImage(path);
      } catch (Exception exception) {
      }

      return image;
   }

   public static String getTimeCountDown(long timeStart, int secondCount, boolean isOnlySecond, boolean isShortText) {
      long i;
      return (i = (timeStart + secondCount * 1000 - System.currentTimeMillis()) / 1000L) <= 0L ? "" : String.valueOf(i);
   }

   public static int getHeight(Image img) {
      return clientType == 5 ? img.getHeight() : img.getWidth();
   }

   public static void onConnectionFail(boolean isResetServer) {
      if (GameCanvas.currentScreen.equals(SplashScr.instance)) {
         GameCanvas.startOK(mResources.maychutathoacmatsong + " [1]", 8884, null);
      } else {
         Session_ME.gI().clearSendingMessage();
         Session_ME.gI2().clearSendingMessage();
         ServerListScreen.isWait = false;
         if (Controller.isLoadingData) {
            GameCanvas.startOK(mResources.maychutathoacmatsong, 8885, null);
         } else {
            LoginScr.isContinueToLogin = false;
            LoginScr.serverName = ServerListScreen.nameServer[ServerListScreen.ipSelect];
            if (GameCanvas.currentScreen != GameCanvas.serverScreen) {
               Res.outz("===========> 2 vào OnconnectFail");
            } else {
               GameCanvas.endDlg();
               ServerListScreen.loadScreen = true;
               GameCanvas.serverScreen.switchToMe();
            }

            Char.isLoadingMap = false;
            if (isResetServer) {
               ServerListScreen.flagServer = 0;
            }
         }
      }
   }
}
