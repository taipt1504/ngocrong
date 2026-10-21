package nro;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Image;

public final class SplashScr extends mScreen {
   public static final byte UNUSED_STATE_0 = 0;
   public static int nData = -1;
   public static int maxData = -1;
   public static SplashScr instance;
   public static Image imgLogo = mSystem.load("/gamelogo.png");
   public static int splashScrStat;
   public static String unusedString;
   public boolean isCheckConnect = false;

   public static void loadImg() {
      imgLogo = mSystem.load("/gamelogo.png");
   }

   public static void loadIP() {
      Res.err(">>>>>loadIP:  svselect == " + Rms.loadRMSInt(ServerListScreen.rmsSvSelect));
      ServerListScreen.setIpSelect(Rms.loadRMSInt(ServerListScreen.rmsSvSelect), false);
      if (ServerListScreen.ipSelect == -1) {
         Res.err(">>>loadIP:  svselect == -1");
         byte b0 = ServerListScreen.serverPriority;
         boolean flag = true;
         ServerListScreen.setIpSelect(ServerListScreen.serverPriority, true);
      }

      ServerListScreen.connectSelectedServer();
   }

   public static String decodeTextFromImageLsb(String path) {
      InputStream inputstream = null;

      try {
         inputstream = Runtime.getRuntime().getClass().getResourceAsStream(path);
         if (inputstream == null) {
            return "Error: Image not found!";
         }

         Image image = Image.createImage(inputstream);
         int i = image.getWidth();
         int j = image.getHeight();
         int[] aint = new int[i * j];
         image.getRGB(aint, 0, i, 0, 0, i, j);
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         int k = 0;
         byte b0 = 0;

         for (int l = 0; l < aint.length; l++) {
            int i1 = aint[l];
            int j1 = i1 & 1;
            b0 = (byte)(b0 << 1 | j1);
            if (++k == 8) {
               if (b0 == 0) {
                  break;
               }

               bytearrayoutputstream.write(b0);
               k = 0;
               b0 = 0;
            }
         }

         bytearrayoutputstream.close();
         byte[] abyte = bytearrayoutputstream.toByteArray();
         return new String(abyte, 0, abyte.length, "UTF-8");
      } catch (Exception exception1) {
         return "Error decoding!";
      } finally {
         try {
            if (inputstream != null) {
               inputstream.close();
            }
         } catch (Exception exception) {
         }
      }
   }

   public SplashScr() {
      instance = this;
   }

   public final void paint(mGraphics g) {
      if (imgLogo != null && splashScrStat < 30) {
         g.setColor(0);
         g.fillRect(0, 0, GameCanvas.w, GameCanvas.h);
         g.drawImage(imgLogo, GameCanvas.w / 2, GameCanvas.h / 2, 3);
      }

      if (nData != -1) {
         g.setColor(0);
         g.fillRect(0, 0, GameCanvas.w, GameCanvas.h);
         g.drawImage(LoginScr.imgTitle, GameCanvas.w / 2, GameCanvas.h / 2 - 24, StaticObj.BOTTOM_HCENTER);
         GameCanvas.paintShukiren(GameCanvas.hw, GameCanvas.h / 2 + 24, g);
         mFont.tahoma_7b_white.drawString(g, mResources.loading + nData * 100 / maxData + "%", GameCanvas.w / 2, GameCanvas.h / 2, 2);
      } else if (splashScrStat >= 30) {
         g.setColor(0);
         g.fillRect(0, 0, GameCanvas.w, GameCanvas.h);
         GameCanvas.paintShukiren(GameCanvas.hw, GameCanvas.hh, g);
         ServerListScreen.paintLoadingStatus(g);
      }
   }

   public final void update() {
      if (++splashScrStat == 30 && !this.isCheckConnect) {
         this.isCheckConnect = true;
         if (Rms.loadRMSInt("serverchat") != -1) {
            GameScr.isPaintChatVip = Rms.loadRMSInt("serverchat") == 0;
         }

         if (Rms.loadRMSInt("isPlaySound") != -1) {
            GameCanvas.isPlaySound = Rms.loadRMSInt("isPlaySound") == 1;
         }

         if (GameCanvas.isPlaySound) {
            SoundMn.gI();
         }

         SoundMn.gI();
         SoundMn.getStrOption();
         ServerListScreen.loadIP();
      }

      if (splashScrStat >= 150) {
         if (Session_ME.gI().isConnected()) {
            ServerListScreen.loadScreen = true;
         } else {
            mSystem.onDisconnected(true);
            if (GameCanvas.serverScreen == null) {
               GameCanvas.serverScreen = new ServerListScreen();
            }
         }

         GameCanvas.serverScreen.switchToMe();
         System.gc();
      }

      ServerListScreen.updateLoadingStatus();
   }

   public static void loadSplashScr() {
      splashScrStat = 0;
   }
}
