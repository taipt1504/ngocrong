package nro;

import java.io.DataInputStream;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cV.class */
public class cV {
    public int bC;
    public String[] aa;
    public short i;
    public String[] V;
    public short[] g;
    public String[] r;
    public String[] v;
    public short K;
    private static int[] fy;
    public static final int jT;

    public static String d(int i) {
        String string;
        int i2 = (fy[3] ^ jT) ^ jT;
        if (i > ((fy[8] ^ jT) ^ jT)) {
            i2 = i / ((fy[8] ^ jT) ^ jT);
            i %= (fy[8] ^ jT) ^ jT;
        }
        int i3 = (fy[3] ^ jT) ^ jT;
        if (i2 > ((fy[8] ^ jT) ^ jT)) {
            i3 = i2 / ((fy[8] ^ jT) ^ jT);
            i2 %= (fy[8] ^ jT) ^ jT;
        }
        int i4 = (fy[3] ^ jT) ^ jT;
        if (i3 > ((fy[9] ^ jT) ^ jT)) {
            i4 = i3 / ((fy[9] ^ jT) ^ jT);
            i3 %= (fy[9] ^ jT) ^ jT;
        }
        if (i4 > 0) {
            string = new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("").append(i4).toString()).append(Y.b("\f")).toString()).append(i3).append(Y.b("\u0000")).toString();
        } else if (i3 > 0) {
            string = new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("").append(i3).toString()).append(Y.b("\u0000")).toString()).append(i2).append(Y.b("O")).toString();
        } else {
            String string2 = new StringBuffer().append(i2 > ((fy[10] ^ jT) ^ jT) ? new StringBuffer().append("").append(i2).toString() : new StringBuffer().append("").append(Y.b("X")).append(i2).toString()).append(Y.b("R")).toString();
            string = i > ((fy[10] ^ jT) ^ jT) ? new StringBuffer().append(string2).append(i).toString() : new StringBuffer().append(string2).append(Y.b("X")).append(i).toString();
        }
        return string;
    }

    public static String c(int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone(Y.b("/8:L_")));
        calendar.setTime(new Date(((long) i) * 1000));
        int i2 = calendar.get((fy[4] ^ jT) ^ jT);
        calendar.get((fy[5] ^ jT) ^ jT);
        int i3 = calendar.get((fy[6] ^ jT) ^ jT);
        int i4 = calendar.get((fy[7] ^ jT) ^ jT) + ((fy[1] ^ jT) ^ jT);
        return new StringBuffer().append(i3).append(Y.b("G")).append(i4).append(Y.b("G")).append(calendar.get((fy[1] ^ jT) ^ jT)).append(Y.b("H")).append(i2).append(Y.b("\u0000")).toString();
    }

    static {
        im();
        jT = fy[11];
    }

    public static byte[] a(DataInputStream dataInputStream) {
        try {
            byte[] bArr = new byte[dataInputStream.readInt()];
            dataInputStream.read(bArr);
            return bArr;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String e(int i) {
        String string;
        int i2 = (fy[3] ^ jT) ^ jT;
        if (i > ((fy[8] ^ jT) ^ jT)) {
            i2 = i / ((fy[8] ^ jT) ^ jT);
        }
        int i3 = (fy[3] ^ jT) ^ jT;
        if (i2 > ((fy[8] ^ jT) ^ jT)) {
            i3 = i2 / ((fy[8] ^ jT) ^ jT);
            i2 %= (fy[8] ^ jT) ^ jT;
        }
        int i4 = (fy[3] ^ jT) ^ jT;
        if (i3 > ((fy[9] ^ jT) ^ jT)) {
            i4 = i3 / ((fy[9] ^ jT) ^ jT);
            i3 %= (fy[9] ^ jT) ^ jT;
        }
        if (i4 > 0) {
            string = new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("").append(i4).toString()).append(Y.b("\f")).toString()).append(i3).append(Y.b("\u0000")).toString();
        } else if (i3 > 0) {
            string = new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("").append(i3).toString()).append(Y.b("\u0000")).toString()).append(i2).append(Y.b("O")).toString();
        } else {
            if (i2 == 0) {
                i2 = (fy[1] ^ jT) ^ jT;
            }
            string = new StringBuffer().append(new StringBuffer().append("").append(i2).toString()).append(Y.b("\u0018\u001d")).toString();
        }
        return string;
    }

    private static void im() {
        fy = new int[12];
        fy[0] = 137 ^ 157;
        fy[1] = " ".length();
        fy[2] = -" ".length();
        fy[3] = (106 ^ 103) & ((203 ^ 198) ^ (-1));
        fy[4] = 99 ^ 104;
        fy[5] = (225 ^ 140) ^ (207 ^ 174);
        fy[6] = 13 ^ 8;
        fy[7] = "  ".length();
        fy[8] = (((123 + 120) - 153) + 47) ^ (((138 + 92) - 205) + 156);
        fy[9] = 76 ^ 84;
        fy[10] = (224 ^ 196) ^ (190 ^ 147);
        fy[11] = (-5907) & 574930834;
    }

    public cV() {
    }

    public static String f(long j) {
        String string;
        String string2 = "";
        long j2 = (j / 1000) + 1;
        for (int i = (fy[3] ^ jT) ^ jT; i < j2; i++) {
            if (j < 1000) {
                string2 = new StringBuffer().append(j).append(string2).toString();
                break;
            }
            long j3 = j % 1000;
            if (j3 == 0) {
                string = new StringBuffer().append(Y.b("FE^W")).append(string2).toString();
            } else if (j3 < 10) {
                string = new StringBuffer().append(Y.b("FE^")).append(j3).append(string2).toString();
            } else {
                string = j3 < 100 ? new StringBuffer().append(Y.b("FE")).append(j3).append(string2).toString() : new StringBuffer().append(Y.b("F")).append(j3).append(string2).toString();
            }
            string2 = string;
            j /= 1000;
        }
        return string2;
    }

    public cV(short s, byte b, String str, String str2, String[] strArr, short[] sArr, short s2, String[] strArr2) {
        this.i = s;
        this.bC = b;
        this.v = C0026az.t.a(str, C0002ab.cW - ((fy[0] ^ jT) ^ jT));
        this.V = C0026az.f177F.a(str2, C0002ab.cW - ((fy[0] ^ jT) ^ jT));
        this.aa = strArr;
        this.g = sArr;
        this.K = s2;
        this.r = strArr2;
    }

    public static String[] b(String str, String str2) {
        cT cTVar = new cT("");
        if (!str.endsWith(str2)) {
            str = new StringBuffer().append(String.valueOf(str)).append(str2).toString();
        }
        int length = (fy[3] ^ jT) ^ jT;
        int iIndexOf = str.indexOf(str2);
        while (true) {
            int i = iIndexOf;
            if (i == ((fy[2] ^ jT) ^ jT)) {
                String[] strArr = new String[cTVar.size()];
                cTVar.copyInto(strArr);
                return strArr;
            }
            cTVar.addElement(str.substring(length, i));
            length = i + str2.length();
            iIndexOf = str.indexOf(str2, length);
        }
    }

    public static String a(String str, String str2, String str3) {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            int iIndexOf = str.indexOf(str2);
            if (iIndexOf == ((fy[2] ^ jT) ^ jT)) {
                stringBuffer.append(str);
                return stringBuffer.toString();
            }
            stringBuffer.append(new StringBuffer().append(str.substring((fy[3] ^ jT) ^ jT, iIndexOf)).append(str3).toString());
            str = str.substring(iIndexOf + str2.length());
        }
    }

    public static byte[] a(cN cNVar) {
        try {
            int i = cNVar.b().readInt();
            if (i <= ((fy[1] ^ jT) ^ jT)) {
                return null;
            }
            byte[] bArr = new byte[i];
            cNVar.b().read(bArr);
            return bArr;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
