package perfstub;

import javax.microedition.midlet.MIDlet;

/**
 * Empty MIDlet of the bench stub: one "game" thread that calls nro.ManagerHook.tick() every -Dnro.perf.tick ms (40 by
 * default, a frame at tg = 60), like GameCanvas.update calls the real hook. Draws nothing, opens nothing.
 */
public final class StubMidlet extends MIDlet {
   private volatile boolean running;

   protected void startApp() {
      if (running) {
         return;
      }

      running = true;
      final long tick = Math.max(1L, Long.parseLong(prop("nro.perf.tick", "40")));
      Thread t = new Thread(new Runnable() {
         public void run() {
            while (running) {
               long t0 = System.currentTimeMillis();
               try {
                  nro.ManagerHook.tick();
               } catch (Throwable e) {
                  e.printStackTrace();
               }

               long left = tick - (System.currentTimeMillis() - t0);
               try {
                  Thread.sleep(Math.max(1L, left));
               } catch (InterruptedException e) {
                  return;
               }
            }
         }
      }, "perfstub-game");
      t.setDaemon(true);
      t.start();
   }

   protected void pauseApp() {
   }

   protected void destroyApp(boolean unconditional) {
      running = false;
   }

   static String prop(String key, String def) {
      String v = System.getProperty(key);
      return v != null && v.length() > 0 ? v : def;
   }
}
