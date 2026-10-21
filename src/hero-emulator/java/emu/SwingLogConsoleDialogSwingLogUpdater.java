package emu;

import org.microemu.app.ui.swing.SwingLogConsoleDialog;

public final class SwingLogConsoleDialogSwingLogUpdater implements Runnable {
   public final SwingLogConsoleDialog dialog;

   public String getNextLine() {
      synchronized (SwingLogConsoleDialog.getLogLinesQueue(this.dialog)) {
         if (SwingLogConsoleDialog.getLogLinesQueue(this.dialog).isEmpty()) {
            return null;
         }

         String s = (String)SwingLogConsoleDialog.getLogLinesQueue(this.dialog).firstElement();
         SwingLogConsoleDialog.getLogLinesQueue(this.dialog).removeElementAt(0);
         return s;
      }
   }

   @Override
   public final void run() {
      String s;
      while ((s = this.getNextLine()) != null) {
         SwingLogConsoleDialog.getLogArea(this.dialog).append(s);
      }
   }

   public SwingLogConsoleDialogSwingLogUpdater(SwingLogConsoleDialog consoleDialog) {
      this.dialog = consoleDialog;
   }

   public SwingLogConsoleDialogSwingLogUpdater(SwingLogConsoleDialog consoleDialog, byte unused) {
      this(consoleDialog);
   }
}
