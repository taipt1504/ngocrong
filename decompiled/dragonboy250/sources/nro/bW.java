package nro;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bW.class */
public final class bW {
    public byte ag;
    public String Q;
    public static cT v;
    private static int[] dp;
    public static final int gb;
    public static cT I;

    private static void ge() {
        dp = new int[2];
        dp[0] = (154 ^ 160) & ((71 ^ 125) ^ (-1));
        dp[1] = (-17523) & 574942450;
    }

    public static void Z() {
        cT cTVar = new cT("");
        byte[] bArrA = C0008ah.a(Y.b("!\u0018\u000f\u0000\r6\u001d\u001a\u001a\u0016\u000b"));
        if (bArrA == null) {
            C0014an.a().b(cTVar);
            return;
        }
        v = new cT("");
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArrA));
        try {
            int i = dataInputStream.readShort();
            String[] strArr = new String[i];
            byte[] bArr = new byte[i];
            for (int i2 = (dp[0] ^ gb) ^ gb; i2 < i; i2++) {
                strArr[i2] = dataInputStream.readUTF();
                bArr[i2] = dataInputStream.readByte();
                v.addElement(new bW(strArr[i2], bArr[i2]));
            }
            dataInputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        C0007ag.k(new StringBuffer().append(Y.b("\u001e&N\u0014\u0001\u001f\u0017RH")).append(I.size()).append(Y.b("H\u0003<*;E\u0001\u0006\u0012\u0010SG")).append(v.size()).toString());
        C0014an.a().b(cTVar);
    }

    public bW(String str, byte b) {
        this.Q = str;
        this.ag = b;
    }

    static {
        ge();
        I = new cT("");
        v = new cT("");
        gb = dp[1];
    }

    public static void cv() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeShort(I.size());
            for (int i = (dp[0] ^ gb) ^ gb; i < I.size(); i++) {
                dataOutputStream.writeUTF(((bW) I.elementAt(i)).Q);
                dataOutputStream.writeByte(((bW) I.elementAt(i)).ag);
            }
            C0008ah.a(Y.b("!\u0018\u000f\u0000\r6\u001d\u001a\u001a\u0016\u000b"), byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
