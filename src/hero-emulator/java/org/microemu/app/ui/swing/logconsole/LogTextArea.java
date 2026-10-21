package org.microemu.app.ui.swing.logconsole;

import javax.swing.JTextArea;
import javax.swing.JViewport;

public class LogTextArea extends JTextArea {
   public LogTextCaret caret = new LogTextCaret();

   public LogTextArea(int rowCount, int columnCount, int maxLines) {
      super(rowCount, columnCount);
      this.setCaret(this.caret);
      this.setEditable(false);
   }

   @Override
   public void setText(String t) {
      super.setText(t);
      this.caret.setVisibilityAdjustment(true);
   }

   @Override
   public void append(String str) {
      super.append(str);
      JViewport jviewport;
      boolean flag = Math.abs((jviewport = (JViewport)this.getParent()).getViewPosition().getY() - (this.getHeight() - jviewport.getHeight())) < 100.0;
      this.caret.setVisibilityAdjustment(flag);
      if (flag) {
         this.setCaretPosition(this.getText().length());
      }
   }
}
