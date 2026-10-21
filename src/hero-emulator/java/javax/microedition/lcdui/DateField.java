package javax.microedition.lcdui;

import emu.DateCanvas;
import emu.DateFieldDateTimeListener;
import emu.TimeCanvas;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class DateField extends Item {
   public static final int TIME = 2;
   public static final int DATE_TIME = 3;
   public static final int DATE = 1;
   public static Command saveCommand = new Command("Save", 4, 0);
   public static Command backCommand = new Command("Back", 2, 0);
   public CommandListener dateTimeListener = new DateFieldDateTimeListener(this);
   public String label;
   public DateCanvas dateCanvas;
   public TimeCanvas timeCanvas;
   public int mode;
   public ChoiceGroup dateTime;
   public Date date;
   public Date time;

   public void setDate(Date newDate) {
      this.date = newDate;
      this.updateDateTimeString();
   }

   @Override
   public int traverse(int gameKeyCode, int top, int bottom, boolean action) {
      return this.dateTime.traverse(gameKeyCode, top, bottom, action);
   }

   public void setInputMode(int inputMode) {
      if (inputMode > 0 && inputMode <= 3) {
         this.mode = inputMode;
         this.dateTime = new ChoiceGroup(this.label, 3, false);
         if ((inputMode & 1) != 0) {
            this.dateTime.append("[date]", (Image)null);
         }

         if ((inputMode & 2) != 0) {
            this.dateTime.append("[time]", (Image)null);
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   @Override
   public int paint(Graphics g) {
      super.paintContent(g);
      g.translate(0, super.getHeight());
      this.dateTime.paint(g);
      g.translate(0, -super.getHeight());
      return this.getHeight();
   }

   @Override
   public int getHeight() {
      return super.getHeight() + this.dateTime.getHeight();
   }

   @Override
   public boolean isFocusable() {
      return true;
   }

   public String formatTime() {
      if (this.time == null) {
         return "[time]";
      }

      Calendar calendar;
      (calendar = Calendar.getInstance()).setTime(this.time);
      int i = calendar.get(11);
      int j = calendar.get(12);
      return Integer.toString(i) + ":" + (j < 10 ? "0" : "") + j;
   }

   @Override
   public boolean select() {
      this.dateTime.select();
      if (this.dateTime.getSelectedIndex() == 0 && (this.mode & 1) != 0) {
         if (this.date != null) {
            this.dateCanvas.setTime(this.date);
         } else {
            this.dateCanvas.setTime(new Date());
         }

         this.getOwner().currentDisplay.setCurrent(this.dateCanvas);
      } else {
         if (this.time != null) {
            this.timeCanvas.setTime(this.time);
         } else {
            Calendar calendar;
            (calendar = Calendar.getInstance()).set(1, 1970);
            calendar.set(2, 0);
            calendar.set(5, 1);
            calendar.set(11, 12);
            calendar.set(12, 0);
            calendar.set(13, 0);
            this.timeCanvas.setTime(calendar.getTime());
         }

         this.getOwner().currentDisplay.setCurrent(this.timeCanvas);
      }

      return true;
   }

   public int getInputMode() {
      return this.mode;
   }

   public String formatDate() {
      if (this.date == null) {
         return "[date]";
      }

      Calendar calendar;
      (calendar = Calendar.getInstance()).setTime(this.date);
      int i = calendar.get(5);
      int j = calendar.get(2) + 1;
      int k = calendar.get(1);
      return Integer.toString(i) + "-" + j + "-" + k;
   }

   public void updateDateTimeString() {
      if ((this.mode & 1) != 0) {
         this.dateTime.set(0, this.formatDate(), (Image)null);
      }

      if ((this.mode & 2) != 0) {
         this.dateTime.set((this.mode & 1) != 0 ? 1 : 0, this.formatTime(), (Image)null);
      }
   }

   public Date getDate() {
      return this.date;
   }

   public DateField(String labelText, int inputMode, TimeZone timeZone) {
      super((String)null);
      this.label = labelText;
      this.setInputMode(inputMode);
      this.dateCanvas = new DateCanvas();
      this.dateCanvas.addCommand(saveCommand);
      this.dateCanvas.addCommand(backCommand);
      this.dateCanvas.setCommandListener(this.dateTimeListener);
      this.timeCanvas = new TimeCanvas();
      this.timeCanvas.addCommand(saveCommand);
      this.timeCanvas.addCommand(backCommand);
      this.timeCanvas.setCommandListener(this.dateTimeListener);
   }

   public DateField(String labelText, int inputMode) {
      this(labelText, inputMode, (TimeZone)null);
   }

   @Override
   public void setFocus(boolean state) {
      super.setFocus(state);
      this.dateTime.setFocus(state);
   }
}
