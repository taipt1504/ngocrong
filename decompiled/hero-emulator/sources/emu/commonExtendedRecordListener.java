package emu;

import java.util.Date;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreNotOpenException;
import javax.swing.table.DefaultTableModel;
import org.microemu.app.ui.swing.RecordStoreManagerDialog;
import org.microemu.util.ExtendedRecordListener;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/commonExtendedRecordListener.class */
public final class commonExtendedRecordListener implements ExtendedRecordListener {
    public final /* synthetic */ RecordStoreManagerDialog a;
    private static short[] fD = new short[59];

    @Override // javax.microedition.rms.RecordListener
    public final void recordChanged(RecordStore recordStore, int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.microemu.util.ExtendedRecordListener
    public final void recordStoreEvent(int lllIlllIlIlIII, long lllIlllIlIIlll, String lllIlllIlIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String lllIlllIlIIlIl = null;
        switch (lllIlllIlIlIII) {
            case 8:
                lllIlllIlIIlIl = mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688160, ((cK968.K[4] + 520) ^ 94) - 903645374);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 9:
                lllIlllIlIIlIl = mS(cK968.K[14] - 586648934, cK968.K[5] - 1168746785, cK968.K[4] - 903644694);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 10:
                lllIlllIlIIlIl = mS(cK968.K[7] ^ 249687409, ((cK968.K[12] ^ 401) + 864) ^ 1055414152, ((cK968.K[6] + 244) ^ 242) - 368078201);
                break;
        }
        DefaultTableModel defaultTableModelC = RecordStoreManagerDialog.c(this.a);
        Object[] objArr = new Object[((cK968.K[6] + 388) ^ 247) - 368122283];
        objArr[(-1518186691) + cK968.K[9]] = RecordStoreManagerDialog.d(this.a).format(new Date(lllIlllIlIIlll));
        objArr[cK968.K[3] ^ 954838592] = mS(cK968.K[13] - 570463756, ((cK968.K[2] + 714) ^ 165) - 1318589265, cK968.K[12] ^ 1055456783) + lllIlllIlIIlIl;
        objArr[cK968.K[9] - 1518186689] = lllIlllIlIIllI;
        objArr[((cK968.K[9] ^ 808) + 936) ^ 1518188432] = null;
        defaultTableModelC.addRow(objArr);
        RecordStoreManagerDialog.e(this.a).scrollRectToVisible(RecordStoreManagerDialog.e(this.a).getCellRect(RecordStoreManagerDialog.c(this.a).getRowCount() - (((cK968.K[0] + 194) ^ 441) - 1240755556), (-570463775) + cK968.K[13], cK968.K[6] ^ 368121813));
    }

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.microemu.util.ExtendedRecordListener
    public final void recordEvent(int lllIlllIlllIlI, long lllIlllIlllIIl, RecordStore lllIlllIlllIII, int lllIlllIllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String lllIlllIllIllI = null;
        switch (lllIlllIlllIlI) {
            case 1:
                lllIlllIllIllI = mS(((cK968.K[11] + 249) ^ 885) - 790947310, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903644724);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 2:
                lllIlllIllIllI = mS(cK968.K[14] - 586648910, cK968.K[5] - 1168746787, cK968.K[4] - 903644100);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 3:
                lllIlllIllIllI = mS(cK968.K[7] ^ 249687391, ((cK968.K[12] ^ 401) + 864) ^ 1055414152, ((cK968.K[6] + 244) ^ 242) - 368077387);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 4:
                lllIlllIllIllI = mS(((cK968.K[6] + 388) ^ 247) - 368122275, (-1518186684) + cK968.K[9], cK968.K[3] ^ 954795136);
                break;
        }
        try {
            DefaultTableModel defaultTableModelC = RecordStoreManagerDialog.c(this.a);
            Object[] objArr = new Object[cK968.K[13] - 570463771];
            objArr[((cK968.K[2] + 714) ^ 165) - 1318589271] = RecordStoreManagerDialog.d(this.a).format(new Date(lllIlllIlllIIl));
            objArr[cK968.K[12] ^ 1055413695] = mS(cK968.K[9] - 1518186650, ((cK968.K[9] ^ 808) + 936) ^ 1518188436, ((cK968.K[0] + 194) ^ 441) - 1240710771) + lllIlllIllIllI;
            objArr[(-570463773) + cK968.K[13]] = lllIlllIlllIII.getName();
            objArr[cK968.K[6] ^ 368121815] = mS(((cK968.K[15] ^ 262) + 4) ^ 503729671, ((cK968.K[7] ^ 553) + 602) ^ 249688485, ((cK968.K[15] ^ 799) + 720) ^ 503767483) + lllIlllIllIlll;
            defaultTableModelC.addRow(objArr);
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (RecordStoreNotOpenException lllIlllIllllII) {
            lllIlllIllllII.printStackTrace();
        }
        RecordStoreManagerDialog.e(this.a).scrollRectToVisible(RecordStoreManagerDialog.e(this.a).getCellRect(RecordStoreManagerDialog.c(this.a).getRowCount() - (((cK968.K[10] ^ 391) + 502) ^ 221372092), ((cK968.K[5] ^ 574) + 734) ^ 1168748023, cK968.K[7] ^ 249687420));
    }

    public commonExtendedRecordListener(RecordStoreManagerDialog lllIllllIIIllI) {
        this.a = lllIllllIIIllI;
    }

    @Override // javax.microedition.rms.RecordListener
    public final void recordAdded(RecordStore recordStore, int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // javax.microedition.rms.RecordListener
    public final void recordDeleted(RecordStore recordStore, int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 15908;
        sArr[1] = 21598;
        sArr[2] = -4643;
        sArr[3] = 98;
        sArr[4] = 27755;
        sArr[5] = 28743;
        sArr[6] = 15859;
        sArr[7] = -3532;
        sArr[8] = -24950;
        sArr[9] = -5893;
        sArr[10] = 19439;
        sArr[11] = -19788;
        sArr[12] = -8200;
        sArr[13] = -11791;
        sArr[14] = -1703;
        sArr[15] = 30537;
        sArr[16] = -24978;
        sArr[17] = -27516;
        sArr[18] = -16865;
        sArr[19] = 6188;
        sArr[20] = 5167;
        sArr[21] = 14383;
        sArr[22] = 17924;
        sArr[23] = -21955;
        sArr[24] = -2431;
        sArr[25] = -3874;
        sArr[26] = -1086;
        sArr[27] = 14999;
        sArr[28] = 6167;
        sArr[29] = 6688;
        sArr[30] = -7927;
        sArr[31] = -28891;
        sArr[32] = -8678;
        sArr[33] = -31583;
        sArr[34] = 9701;
        sArr[35] = 14350;
        sArr[36] = 21543;
        sArr[37] = 10335;
        sArr[38] = -14846;
        sArr[39] = -28067;
        sArr[40] = -349;
        sArr[41] = 6386;
        sArr[42] = -23650;
        sArr[43] = 21107;
        sArr[44] = -2053;
        sArr[45] = 6652;
        sArr[46] = 10581;
        sArr[47] = -12461;
        sArr[48] = 19993;
        sArr[49] = 29807;
        sArr[50] = -23029;
        sArr[51] = -32716;
        sArr[52] = 19509;
        sArr[53] = -1931;
        sArr[54] = 13841;
        sArr[55] = 6979;
        sArr[56] = 24227;
        sArr[57] = 12306;
        sArr[58] = -17534;
    }

    private static String mS(int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = (cK968.K[(i + i4) & 15] ^ (i3 + (i4 * 31))) & 65535;
            int i6 = (fD[i + i4] - ((i4 & 7) * 13)) & 65535;
            cArr[i4] = (char) ((((i6 << 5) | (i6 >>> 11)) & 65535) ^ i5);
        }
        return new String(cArr);
    }
}
