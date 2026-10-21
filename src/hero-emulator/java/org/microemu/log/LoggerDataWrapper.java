package org.microemu.log;

public class LoggerDataWrapper {
   public String text;

   public LoggerDataWrapper(Object value) {
      this.text = String.valueOf(value);
   }

   public LoggerDataWrapper(String first, String second) {
      this.text = first + " " + second;
   }

   public LoggerDataWrapper(long first, long second) {
      this.text = first + " " + second;
   }

   public LoggerDataWrapper(long value) {
      this.text = String.valueOf(value);
   }

   public LoggerDataWrapper(boolean value) {
      this.text = String.valueOf(value);
   }

   @Override
   public String toString() {
      return this.text;
   }
}
