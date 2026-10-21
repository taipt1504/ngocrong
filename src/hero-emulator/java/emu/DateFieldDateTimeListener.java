package emu;

import java.util.Calendar;
import java.util.Date;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.DateField;
import javax.microedition.lcdui.Displayable;

public final class DateFieldDateTimeListener implements CommandListener {
   public final DateField dateField;

   public DateFieldDateTimeListener(DateField field) {
      this.dateField = field;
   }

   @Override
   public final void commandAction(Command command, Displayable displayable) {
      if (command == DateField.backCommand) {
         this.dateField.getOwner().currentDisplay.setCurrent(this.dateField.owner);
      } else if (command == DateField.saveCommand) {
         Calendar calendar = Calendar.getInstance();
         Calendar calendar1;
         (calendar1 = Calendar.getInstance()).setTime(new Date(0L));
         if (displayable == this.dateField.dateCanvas) {
            DateCanvas datecanvas = this.dateField.dateCanvas;
            this.dateField.dateCanvas.cal.set(1, datecanvas.year);
            datecanvas.cal.set(2, datecanvas.month);
            datecanvas.cal.set(5, datecanvas.day);
            calendar.setTime(datecanvas.cal.getTime());
            calendar1.set(5, calendar.get(5));
            calendar1.set(2, calendar.get(2));
            calendar1.set(1, calendar.get(1));
            this.dateField.date = calendar1.getTime();
         } else {
            TimeCanvas timecanvas = this.dateField.timeCanvas;
            this.dateField.timeCanvas.cal.set(11, timecanvas.hours);
            timecanvas.cal.set(12, timecanvas.minutes);
            calendar.setTime(timecanvas.cal.getTime());
            calendar1.set(11, calendar.get(11));
            calendar1.set(12, calendar.get(12));
            this.dateField.time = calendar1.getTime();
         }

         this.dateField.updateDateTimeString();
         this.dateField.getOwner().currentDisplay.setCurrent(this.dateField.owner);
      }
   }
}
