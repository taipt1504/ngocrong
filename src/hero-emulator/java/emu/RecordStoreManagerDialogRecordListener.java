package emu;

import java.util.Date;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreNotOpenException;
import org.microemu.app.ui.swing.RecordStoreManagerDialog;
import org.microemu.util.ExtendedRecordListener;

public final class RecordStoreManagerDialogRecordListener implements ExtendedRecordListener {
   public final RecordStoreManagerDialog this$0;

   @Override
   public final void recordChanged(RecordStore recordStore, int recordId) {
   }

   @Override
   public final void recordStoreEvent(int type, long timestamp, String recordStoreName) {
      String s = null;
      switch (type) {
         case 8:
            s = "opened";
            break;
         case 9:
            s = "closed";
            break;
         case 10:
            s = "deleted";
      }

      RecordStoreManagerDialog.getModelTable(this.this$0)
         .addRow(new Object[]{RecordStoreManagerDialog.getDateFormat(this.this$0).format(new Date(timestamp)), "store " + s, recordStoreName, null});
      RecordStoreManagerDialog.getLogTable(this.this$0)
         .scrollRectToVisible(
            RecordStoreManagerDialog.getLogTable(this.this$0).getCellRect(RecordStoreManagerDialog.getModelTable(this.this$0).getRowCount() - 1, 0, true)
         );
   }

   @Override
   public final void recordEvent(int type, long timestamp, RecordStore recordStore, int recordId) {
      String s = null;
      switch (type) {
         case 1:
            s = "added";
            break;
         case 2:
            s = "read";
            break;
         case 3:
            s = "changed";
            break;
         case 4:
            s = "deleted";
      }

      try {
         RecordStoreManagerDialog.getModelTable(this.this$0)
            .addRow(
               new Object[]{
                  RecordStoreManagerDialog.getDateFormat(this.this$0).format(new Date(timestamp)),
                  "record " + s,
                  recordStore.getName(),
                  "recordId = " + recordId
               }
            );
      } catch (RecordStoreNotOpenException recordstorenotopenexception) {
         recordstorenotopenexception.printStackTrace();
      }

      RecordStoreManagerDialog.getLogTable(this.this$0)
         .scrollRectToVisible(
            RecordStoreManagerDialog.getLogTable(this.this$0).getCellRect(RecordStoreManagerDialog.getModelTable(this.this$0).getRowCount() - 1, 0, true)
         );
   }

   public RecordStoreManagerDialogRecordListener(RecordStoreManagerDialog dialog) {
      this.this$0 = dialog;
   }

   @Override
   public final void recordAdded(RecordStore recordStore, int recordId) {
   }

   @Override
   public final void recordDeleted(RecordStore recordStore, int recordId) {
   }
}
