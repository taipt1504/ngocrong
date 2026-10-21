package nro;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.PrintStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/** Research-only capture harness (never committed to src/): message log, screenshots, scripted input. */
public final class Trace {
   /** Replaced by apply.sh with the capture directory (MicroEmulator rewrites System.getProperty for MIDlets). */
   static final String CAP_DIR = "@CAP_DIR@";
   static final String DIR = CAP_DIR;
   static PrintStream out;
   static long t0 = System.currentTimeMillis();
   static long lastPoll;
   static String shotName;
   static boolean inShot;
   static int[] pendingRelease = new int[0];

   static synchronized void log(String dir, Session_ME s, byte cmd, byte[] data) {
      if (DIR == null) return;
      try {
         if (out == null) out = new PrintStream(new FileOutputStream(new File(DIR, "msgs.tsv"), true), true, "UTF-8");
         int sub = data != null && data.length > 0 ? data[0] : -999;
         boolean redact = cmd == -101 || (cmd == -29 && dir.equals("C>S") && (sub == 0 || sub == 1));
         StringBuffer hex = new StringBuffer();
         if (redact) hex.append("REDACTED");
         else if (data != null) for (int i = 0; i < data.length; i++) {
            int b = data[i] & 255;
            hex.append(Character.forDigit(b >> 4, 16)).append(Character.forDigit(b & 15, 16));
         }
         out.println((System.currentTimeMillis() - t0) + "\t" + dir + "\t" + (s == Session_ME.instance2 ? 2 : 1) + "\t" + cmd + "\t"
            + (cmd == -28 || cmd == -29 || cmd == -30 ? String.valueOf(sub) : "") + "\t" + (data == null ? 0 : data.length) + "\t" + hex);
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   static void note(String text) {
      log("NOTE", Session_ME.instance, (byte)0, null);
      out.println("#\t" + text);
   }

   /** Called on the game thread from GameCanvas.paint. */
   static void onPaint(GameCanvas c) {
      if (shotName == null || inShot) return;
      inShot = true;
      try {
         int w = c.getWidth(), h = c.getHeight();
         Image im = Image.createImage(w, h);
         c.paint(im.getGraphics());
         int[] px = new int[w * h];
         im.getRGB(px, 0, w, 0, 0, w, h);
         java.awt.image.BufferedImage bi = new java.awt.image.BufferedImage(w, h, java.awt.image.BufferedImage.TYPE_INT_RGB);
         bi.setRGB(0, 0, w, h, px, 0, w);
         javax.imageio.ImageIO.write(bi, "png", new File(DIR, shotName + ".png"));
      } catch (Throwable e) {
         e.printStackTrace();
      }
      shotName = null;
      inShot = false;
   }

   /** Called on the game thread once per update: runs commands appended to $nro.cap/cmd.txt. */
   static void tick(GameCanvas c) {
      if (DIR == null) return;
      for (int i = 0; i < pendingRelease.length; i++) c.keyReleased(pendingRelease[i]);
      pendingRelease = new int[0];
      long now = System.currentTimeMillis();
      if (now - lastPoll < 200) return;
      lastPoll = now;
      File f = new File(DIR, "cmd.txt");
      if (!f.exists()) return;
      try {
         BufferedReader r = new BufferedReader(new FileReader(f));
         String line = r.readLine();
         r.close();
         f.delete();
         if (line == null) return;
         String[] a = line.trim().split(" ");
         note("cmd " + line.trim());
         if (a[0].equals("shot")) shotName = a[1];
         else if (a[0].equals("key")) { c.keyPressed(Integer.parseInt(a[1])); pendingRelease = new int[]{Integer.parseInt(a[1])}; }
         else if (a[0].equals("tap")) { c.pointerPressed(Integer.parseInt(a[1]), Integer.parseInt(a[2])); c.pointerReleased(Integer.parseInt(a[1]), Integer.parseInt(a[2])); }
         else if (a[0].equals("servers")) {
            StringBuffer sb = new StringBuffer("servers:");
            for (int i = 0; ServerListScreen.nameServer != null && i < ServerListScreen.nameServer.length; i++)
               sb.append(" [").append(i).append("] ").append(ServerListScreen.nameServer[i]).append(" ").append(ServerListScreen.address[i]).append(":").append(ServerListScreen.port[i]);
            note(sb.toString() + " | screen=" + (GameCanvas.currentScreen == null ? "null" : GameCanvas.currentScreen.getClass().getName()));
         } else if (a[0].equals("state")) {
            Char me = Char.myCharz();
            note("screen=" + (GameCanvas.currentScreen == null ? "null" : GameCanvas.currentScreen.getClass().getName())
               + " map=" + TileMap.mapID + " zone=" + TileMap.zoneID + " xy=" + (me == null ? "-" : me.cx + "," + me.cy));
         } else if (a[0].equals("login")) {
            BufferedReader cr = new BufferedReader(new FileReader(CAP_DIR + "/cred"));
            String u = cr.readLine(), p = cr.readLine();
            cr.close();
            Rms.saveRMSString(Rms.rmsAcc, u);
            Rms.saveRMSString(Rms.rmsPass, p);
            ServerListScreen.setIpSelect(Integer.parseInt(a[1]), true);
            ServerListScreen.tWaitToLogin = 0;
            ServerListScreen.waitToLogin = true;
         }
      } catch (Exception e) {
         e.printStackTrace();
      }
   }
}
