package emu;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import org.microemu.app.ui.swing.RecordStoreManagerDialog;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/logTable.class */
public final class logTable extends DefaultTableCellRenderer {
    public /* synthetic */ Color a = new Color(((cK968.K[11] + 249) ^ 885) - 790947095, cK968.K[4] ^ 903687958, ((cK968.K[4] + 520) ^ 94) - 903688384);

    public final Component getTableCellRendererComponent(JTable lIIlIIIlIIlllII, Object lIIlIIIlIIllIll, boolean lIIlIIIlIIllIlI, boolean lIIlIIIlIIllIIl, int lIIlIIIlIIllIII, int lIIlIIIlIIlIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIlIIIlIIllIII % (((cK968.K[11] + 249) ^ 885) - 790947333) == 0) {
            setBackground(Color.WHITE);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            setBackground(this.a);
        }
        return super.getTableCellRendererComponent(lIIlIIIlIIlllII, lIIlIIIlIIllIll, lIIlIIIlIIllIlI, lIIlIIIlIIllIIl, lIIlIIIlIIllIII, lIIlIIIlIIlIlll);
    }

    public logTable(RecordStoreManagerDialog lIIlIIIlIlIIllI) {
    }
}
