package emu;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import org.microemu.app.ui.swing.RecordStoreManagerDialog;

public final class LogTableCellRenderer extends DefaultTableCellRenderer {
   public Color alternateRowColor = new Color(240, 240, 240);

   @Override
   public final Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
      if (row % 2 == 0) {
         this.setBackground(Color.WHITE);
      } else {
         this.setBackground(this.alternateRowColor);
      }

      return super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
   }

   public LogTableCellRenderer(RecordStoreManagerDialog dialog) {
   }
}
