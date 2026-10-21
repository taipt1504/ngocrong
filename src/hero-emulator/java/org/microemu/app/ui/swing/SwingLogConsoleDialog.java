package org.microemu.app.ui.swing;

import emu.MenuClearListener;
import emu.MenuRecordLocationListener;
import emu.SwingLogConsoleDialogStdOutListener;
import emu.SwingLogConsoleDialogSwingLogUpdater;
import emu.SwingLogConsoleDialogThreadDumpToConsoleListener;
import emu.SwingLogConsoleDialogThreadDumpToFileListener;
import java.awt.Font;
import java.awt.Frame;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import org.microemu.app.ui.swing.logconsole.LogTextArea;
import org.microemu.app.util.RuntimeDetect;
import org.microemu.log.Logger;
import org.microemu.log.LoggerAppender;
import org.microemu.log.LoggingEvent;
import org.microemu.log.QueueAppender;
import org.microemu.log.StdOutAppender;

public class SwingLogConsoleDialog extends JFrame implements LoggerAppender {
   public Vector logLinesQueue = new Vector();
   public LogTextArea logArea;
   public boolean isShown;

   @Override
   public void setVisible(boolean b) {
      super.setVisible(b);
      this.isShown = true;
      if (this.isShown) {
         SwingUtilities.invokeLater(new SwingLogConsoleDialogSwingLogUpdater(this, (byte)0));
      }
   }

   public static LogTextArea getLogArea(SwingLogConsoleDialog dialog) {
      return dialog.logArea;
   }

   public void clearLog() {
      synchronized (this.logLinesQueue) {
         this.logLinesQueue.clear();
      }

      if (this.logArea != null) {
         SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
               SwingLogConsoleDialog.this.logArea.setText("");
            }
         });
      }
   }

   @Override
   public void append(LoggingEvent event) {
      long i = event.getEventTime();
      StringBuffer stringbuffer = new StringBuffer(new SimpleDateFormat("HH:mm:ss.SSS ").format(new Date(i)));
      if (event.getLevel() == 4) {
         stringbuffer.append("Error:");
      }

      stringbuffer.append(event.getMessage());
      if (event.hasData()) {
         stringbuffer.append(" [").append(event.getFormatedData()).append("]");
      }

      String s;
      StackTraceElement stacktraceelement;
      if ((s = (stacktraceelement = event.getLocation()) == null
               ? ""
               : stacktraceelement.getClassName()
                  + "."
                  + stacktraceelement.getMethodName()
                  + "("
                  + stacktraceelement.getFileName()
                  + ":"
                  + stacktraceelement.getLineNumber()
                  + ")")
            .length()
         > 0) {
         stringbuffer.append("\n\t  ");
      }

      stringbuffer.append(s);
      if (event.getThrowable() != null) {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         PrintStream printstream = new PrintStream(bytearrayoutputstream);
         event.getThrowable().printStackTrace(printstream);
         printstream.flush();
         stringbuffer.append(bytearrayoutputstream.toString());
      }

      stringbuffer.append("\n");
      String s1 = stringbuffer.toString();
      SwingLogConsoleDialog swinglogconsoledialog = this;
      boolean flag = false;
      synchronized (this.logLinesQueue) {
         if (swinglogconsoledialog.logLinesQueue.isEmpty()) {
            flag = true;
         }

         swinglogconsoledialog.logLinesQueue.addElement(s1);
      }

      if (flag && this.isShown) {
         SwingUtilities.invokeLater(new SwingLogConsoleDialogSwingLogUpdater(this, (byte)0));
      }
   }

   public static Vector getLogLinesQueue(SwingLogConsoleDialog dialog) {
      return dialog.logLinesQueue;
   }

   public SwingLogConsoleDialog(Frame owner, QueueAppender appender) {
      super("Log console");
      this.setIconImage(owner.getIconImage());
      JMenuBar jmenubar = new JMenuBar();
      JMenu jmenu = new JMenu("Log");
      JMenuItem jmenuitem;
      (jmenuitem = new JMenuItem("Clear")).addActionListener(new MenuClearListener(this));
      jmenu.add(jmenuitem);
      jmenu.addSeparator();
      JCheckBoxMenuItem jcheckboxmenuitem;
      (jcheckboxmenuitem = new JCheckBoxMenuItem("Show record location")).setState(Logger.isLocationEnabled());
      jcheckboxmenuitem.addActionListener(new MenuRecordLocationListener(this, jcheckboxmenuitem));
      jmenu.add(jcheckboxmenuitem);
      (jcheckboxmenuitem = new JCheckBoxMenuItem("Write to standard output")).setState(StdOutAppender.enabled);
      jcheckboxmenuitem.addActionListener(new SwingLogConsoleDialogStdOutListener(this, jcheckboxmenuitem));
      jmenu.add(jcheckboxmenuitem);
      jmenubar.add(jmenu);
      if (RuntimeDetect.isJava15()) {
         jmenu = new JMenu("Threads");
         (jmenuitem = new JMenuItem("ThreadDump to console")).addActionListener(new SwingLogConsoleDialogThreadDumpToConsoleListener(this));
         jmenu.add(jmenuitem);
         (jmenuitem = new JMenuItem("ThreadDump to file")).addActionListener(new SwingLogConsoleDialogThreadDumpToFileListener(this));
         jmenu.add(jmenuitem);
         jmenubar.add(jmenu);
      }

      this.setJMenuBar(jmenubar);
      this.logArea = new LogTextArea(20, 40, 1000);
      Font font = new Font("Monospaced", 0, 12);
      this.logArea.setFont(font);
      JScrollPane jscrollpane;
      (jscrollpane = new JScrollPane(this.logArea)).setAutoscrolls(false);
      this.getContentPane().add(jscrollpane);
      Logger.addAppender(this);
      Logger.removeAppender(appender);

      LoggingEvent loggingevent;
      while ((loggingevent = appender.poll()) != null) {
         this.append(loggingevent);
      }
   }
}
