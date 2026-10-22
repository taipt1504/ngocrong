package org.microemu.app.ui.swing;

import java.awt.Component;
import java.util.Timer;
import java.util.TimerTask;
import org.microemu.device.j2se.J2SEButton;
import org.microemu.device.j2se.J2SEInputMethod;

public final class SwingDeviceComponentMouseRepeatedTimerTask extends TimerTask {
   public static SwingDeviceComponentMouseRepeatedTimerTask task;
   public Timer timer;
   public J2SEInputMethod inputMethod;
   public J2SEButton button;

   public static void schedule(Component component, J2SEButton pressedButton, J2SEInputMethod method) {
      if (task != null) {
         task.cancel();
      }

      (task = new SwingDeviceComponentMouseRepeatedTimerTask()).button = pressedButton;
      task.inputMethod = method;
      task.timer = new Timer();
      task.timer.scheduleAtFixedRate(task, 500L, 100L);
   }

   @Override
   public final void run() {
      if (this.inputMethod != null) {
         try {
            this.inputMethod.buttonPressed(this.button, '\u0000');
         } catch (Throwable throwable) {
            throw new RuntimeException(throwable);
         }
      }
   }

   public static void stop() {
      if (task != null) {
         task.inputMethod = null;
         if (task.timer != null) {
            task.timer.cancel();
         }

         task.cancel();
         task = null;
      }
   }

   public static void mouseReleased() {
      if (task != null && task.inputMethod != null) {
         task.inputMethod.buttonReleased(task.button, '\u0000');
         stop();
      }
   }
}
