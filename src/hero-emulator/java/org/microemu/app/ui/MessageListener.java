package org.microemu.app.ui;

public interface MessageListener {
   int WARN = 2;
   int INFO = 1;
   int ERROR = 0;

   void showMessage(int level, String title, String text, Throwable throwable);
}
