package nro;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import javax.microedition.rms.RecordStore;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cX.class */
public class cX extends Thread {
    public static final int jV;
    public String gx;
    public String b;
    private static int[] fB;
    public String gy;

    private static void io() {
        fB = new int[3];
        fB[0] = " ".length();
        fB[1] = (3 ^ 84) & ((16 ^ 71) ^ (-1));
        fB[2] = (-4951) & 574929878;
    }

    public cX(String str, String str2, String str3) {
        this.b = str;
        this.gx = str2;
        this.gy = str3;
    }

    static {
        io();
        jV = fB[2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            E.o = dn.b(E.o, new StringBuffer().append(this.b).append(Y.b("R")).append(this.gx).append(Y.b("R")).append(this.gy).append(Y.b("RETWRU")).toString());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeUTF(E.o);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            RecordStore recordStoreOpenRecordStore = RecordStore.openRecordStore(Y.b("$\u001c\u001d\u001376\u0017\u001d\u001e\u0010\u001c"), (fB[0] ^ jV) ^ jV);
            if (recordStoreOpenRecordStore.getNumRecords() == 0) {
                recordStoreOpenRecordStore.addRecord(byteArray, (fB[1] ^ jV) ^ jV, byteArray.length);
            } else {
                recordStoreOpenRecordStore.setRecord((fB[0] ^ jV) ^ jV, byteArray, (fB[1] ^ jV) ^ jV, byteArray.length);
            }
            recordStoreOpenRecordStore.closeRecordStore();
            dataOutputStream.close();
            byteArrayOutputStream.close();
            C0073cs.z(Y.b("ŸẠ\u0007G!5R\u001b\u0000\u0095\u0000\u000fH\u0006\u0086\u0001\u000fYN\u0011\u001d\fR\u0003\u009a\u001b\tG\u001c\r\u001d\u008e\u001cU\t\u0006\u0005\u0000RžẫU\u001aỄ\u0001E\u001eỎ\u0001U\nẈH\t\u001bẨ\u001d"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
