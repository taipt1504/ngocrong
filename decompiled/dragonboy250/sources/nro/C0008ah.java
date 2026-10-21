package nro;

import java.io.InputStream;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotFoundException;

/* JADX INFO: renamed from: nro.ah, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/ah.class */
public final class C0008ah {
    public static String N;
    public static String O;
    public static String P;
    private static int[] aY;
    public static final int dH;
    public static String Q;
    public static String R;
    public static String a;
    public static String S;

    public static void a(String str, int i) {
        try {
            byte[] bArr = new byte[(aY[0] ^ dH) ^ dH];
            bArr[(aY[1] ^ dH) ^ dH] = (byte) i;
            a(str, bArr);
        } catch (Exception e) {
        }
    }

    static {
        dq();
        Q = Y.b(":\u0010\u001d1\r\u0017\u0001\u0006\u0007\u001b");
        a = Y.b("\u000b\u0019\u0007\u0002\u0006\u0011\u0006\u0016\u0018\u0010");
        N = Y.b("\u0004\u0014\u001d\u00132\n\u001d\u0002\u0004\u0010\u0018\u0002\u0004");
        O = Y.b("\u001d\u0006\u000b\u0015)\n");
        S = Y.b("\t\u0016\r");
        R = Y.b("\u0018\u0014\u001d\u0014");
        P = Y.b("\u000b\u001d\u000b\u0004\u0003");
        dH = aY[3];
    }

    public static String d(String str) {
        byte[] bArrA = a(str);
        if (bArrA == null) {
            return null;
        }
        try {
            return new String(bArrA, Y.b("=!(JP"));
        } catch (Exception e) {
            return new String(bArrA);
        }
    }

    public static int c(String str) {
        byte[] bArrA = a(str);
        return bArrA == null ? (aY[2] ^ dH) ^ dH : bArrA[(aY[1] ^ dH) ^ dH];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static byte[] a(String str) {
        try {
            RecordStore recordStoreOpenRecordStore = RecordStore.openRecordStore(new StringBuffer().append(Y.b("\u001e\u001f")).append(str).toString(), (aY[1] ^ dH) ^ dH);
            byte[] record = recordStoreOpenRecordStore.getRecord((aY[0] ^ dH) ^ dH);
            recordStoreOpenRecordStore.closeRecordStore();
            return record;
        } catch (Exception e) {
            return null;
        }
    }

    public static void b(String str, String str2) {
        try {
            a(str, str2.getBytes(Y.b("=!(JP")));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void l(String str) {
        for (int i = (aY[1] ^ dH) ^ dH; i < RecordStore.listRecordStores().length; i++) {
            if (RecordStore.listRecordStores().equals(str)) {
                try {
                    RecordStore.deleteRecordStore(str);
                } catch (RecordStoreException e) {
                    e.printStackTrace();
                } catch (RecordStoreNotFoundException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public static void Z() {
        C0007ag.k(Y.b("+9+&:E3#$"));
        try {
            String[] strArrListRecordStores = RecordStore.listRecordStores();
            if (strArrListRecordStores != null) {
                for (int i = (aY[1] ^ dH) ^ dH; i < strArrListRecordStores.length; i++) {
                    if (strArrListRecordStores[i] != null && strArrListRecordStores[i] != Y.b("Z[[IX") && strArrListRecordStores[i] != C0012al.Y && strArrListRecordStores[i] != S && strArrListRecordStores[i] != R && strArrListRecordStores[i] != P) {
                        RecordStore.deleteRecordStore(strArrListRecordStores[i]);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String e(String str) {
        String str2;
        InputStream inputStreamM78a = m78a(Y.b("G").concat(str));
        try {
            byte[] bArr = new byte[inputStreamM78a.available()];
            inputStreamM78a.read(bArr);
            str2 = new String(bArr, Y.b("=!(JP"));
        } catch (Exception e) {
            str2 = "";
        }
        return str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(String str, byte[] bArr) {
        try {
            RecordStore recordStoreOpenRecordStore = RecordStore.openRecordStore(new StringBuffer().append(Y.b("\u001e\u001f")).append(str).toString(), (aY[0] ^ dH) ^ dH);
            if (recordStoreOpenRecordStore.getNumRecords() > 0) {
                recordStoreOpenRecordStore.setRecord((aY[0] ^ dH) ^ dH, bArr, (aY[1] ^ dH) ^ dH, bArr.length);
            } else {
                recordStoreOpenRecordStore.addRecord(bArr, (aY[1] ^ dH) ^ dH, bArr.length);
            }
            recordStoreOpenRecordStore.closeRecordStore();
        } catch (Exception e) {
            C0007ag.k(new StringBuffer().append(Y.b("\n\u001cN\u000b\u0007\fR\u001c\t\u0003\u000bGEH_BEXCJEH_BEXCJEH_BEXCJE")).append(str).toString());
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static InputStream m78a(String str) {
        return "".getClass().getResourceAsStream(str);
    }

    private static void dq() {
        aY = new int[4];
        aY[0] = " ".length();
        aY[1] = (75 ^ 77) & ((76 ^ 74) ^ (-1));
        aY[2] = -" ".length();
        aY[3] = (-16400) & 574941327;
    }
}
