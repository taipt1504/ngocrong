package nro;

import javax.microedition.midlet.MIDlet;

public class hero69 extends MIDlet {
   public static String IP = "112.213.94.23";
   public static hero69 instance;
   public static int PORT = 14445;
   public static int VERSION = 248;
   public static GameCanvas gameCanvas;
   public static boolean isConnect2;
   public static String IP2;
   public static int PORT2;
   public static boolean isStartGame;

   public void pauseApp() {
   }

   public void destroyApp(boolean unconditional) {
   }

   public hero69() {
      instance = this;
   }

   public void startApp() {
      if (!isStartGame) {
         GameCanvas gamecanvas = gameCanvas = new GameCanvas();
         new Thread(gamecanvas).start();
         Session_ME.gI().setHandler(Controller.gI());
         Session_ME.gI2().setHandler(Controller.gI());
         Session_ME.gI2().isMainSession = false;
         SplashScr.loadImg();
         SplashScr.loadSplashScr();
         GameCanvas.currentScreen = new SplashScr();
         TCanvas.setCurrentScreen(instance);
         isStartGame = true;
      }
   }

   public final void exit() {
      TCanvas.bRun = false;
      System.gc();
      this.notifyDestroyed();
   }
}
