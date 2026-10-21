package emu;

import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.List;
import javax.microedition.lcdui.TextBox;
import org.microemu.device.impl.ui.CommandImplUI;
import org.microemu.device.j2se.J2SEDevice;
import org.microemu.device.j2se.ui.J2SEAlertUI;
import org.microemu.device.j2se.ui.J2SECanvasUI;
import org.microemu.device.j2se.ui.J2SEFormUI;
import org.microemu.device.j2se.ui.J2SEListUI;
import org.microemu.device.j2se.ui.J2SETextBoxUI;
import org.microemu.device.ui.AlertUI;
import org.microemu.device.ui.CanvasUI;
import org.microemu.device.ui.CommandUI;
import org.microemu.device.ui.EventDispatcher;
import org.microemu.device.ui.FormUI;
import org.microemu.device.ui.ListUI;
import org.microemu.device.ui.TextBoxUI;
import org.microemu.device.ui.UIFactory;

public final class J2SEDeviceUIFactory implements UIFactory {
   @Override
   public final CanvasUI createCanvasUI(Canvas canvas) {
      return new J2SECanvasUI(canvas);
   }

   @Override
   public final AlertUI createAlertUI(Alert alert) {
      return new J2SEAlertUI(alert);
   }

   public J2SEDeviceUIFactory(J2SEDevice device) {
   }

   @Override
   public final EventDispatcher createEventDispatcher(Display display) {
      EventDispatcher eventdispatcher = new EventDispatcher();
      Thread thread;
      (thread = new Thread(eventdispatcher, "event-thread")).setDaemon(true);
      thread.start();
      return eventdispatcher;
   }

   @Override
   public final TextBoxUI createTextBoxUI(TextBox textBox) {
      return new J2SETextBoxUI(textBox);
   }

   @Override
   public final ListUI createListUI(List list) {
      return new J2SEListUI(list);
   }

   @Override
   public final CommandUI createCommandUI(Command command) {
      return new CommandImplUI(command);
   }

   @Override
   public final FormUI createFormUI(Form form) {
      return new J2SEFormUI(form);
   }
}
