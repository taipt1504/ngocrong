package org.microemu.log;

public class LoggingEvent {
   public static final int WARN = 3;
   public static final int INFO = 2;
   public static final int DEBUG = 1;
   public static final int ERROR = 4;
   public int level;
   public String message;
   public StackTraceElement location;
   public Throwable throwable;
   public long eventTime;
   public Object data;
   public boolean hasData = false;

   public void setData(Object eventData) {
      this.data = eventData;
      this.hasData = true;
   }

   public boolean hasData() {
      return this.hasData;
   }

   public Throwable getThrowable() {
      return this.throwable;
   }

   public int getLevel() {
      return this.level;
   }

   public LoggingEvent(int eventLevel, String eventMessage, StackTraceElement callLocation, Throwable cause) {
      this();
      this.level = eventLevel;
      this.message = eventMessage;
      this.location = callLocation;
      this.throwable = cause;
   }

   public String getMessage() {
      return this.message;
   }

   public StackTraceElement getLocation() {
      return this.location;
   }

   public LoggingEvent() {
      this.eventTime = System.currentTimeMillis();
   }

   public String getFormatedData() {
      if (this.hasData()) {
         return this.getData() == null ? "{null}" : this.getData().toString();
      } else {
         return "";
      }
   }

   public Object getData() {
      return this.data;
   }

   public LoggingEvent(int eventLevel, String eventMessage, StackTraceElement callLocation, Throwable cause, Object eventData) {
      this(eventLevel, eventMessage, callLocation, cause);
      this.setData(eventData);
   }

   public long getEventTime() {
      return this.eventTime;
   }
}
