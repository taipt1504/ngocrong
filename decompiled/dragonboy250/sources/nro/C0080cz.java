package nro;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Enumeration;
import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.cz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cz.class */
public final class C0080cz {
    public static final int jq;
    public static cS b;
    private static int[] eY;

    public static void a(String str, byte b2, byte[] bArr) {
        String string = new StringBuffer().append(aA.bH).append(Y.b("!\u0018\t%\u0011+\u0013\u0002\r*")).append(str).toString();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(b2);
            for (int i = (eY[2] ^ jq) ^ jq; i < bArr.length; i++) {
                dataOutputStream.writeByte(bArr[i]);
            }
            C0008ah.a(string, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static aW a(String str, cS cSVar) {
        aW aWVar = (aW) cSVar.get(str);
        aW aWVar2 = aWVar;
        if (aWVar == null) {
            aWVar2 = new aW();
            aW aWVarA = a(str);
            if (aWVarA != null) {
                aWVar2.K = aWVarA.K;
                aWVar2.aa = aWVarA.aa;
            }
            cSVar.put(str, aWVar2);
        }
        aWVar2.ab = C0073cs.ab / 1000;
        if (aWVar2.K == null) {
            aWVar2.bB -= (eY[0] ^ jq) ^ jq;
            if (aWVar2.bB <= 0) {
                C0014an.a().q(str);
                aWVar2.bB = (eY[1] ^ jq) ^ jq;
            }
        }
        return aWVar2;
    }

    public static void a(cS cSVar, int i) {
        cT cTVar = new cT(Y.b("\u000b\u001d\u000b\u0004\u0003!\u0017\u0003 \u0014\u001d\u000f"));
        Enumeration enumerationKeys = cSVar.keys();
        while (enumerationKeys.hasMoreElements()) {
            String str = (String) enumerationKeys.nextElement();
            if ((C0073cs.ab / 1000) - ((aW) cSVar.get(str)).ab > 600) {
                cTVar.addElement(str);
            }
        }
        for (int i2 = (eY[2] ^ jq) ^ jq; i2 < cTVar.size(); i2++) {
            cSVar.remove((String) cTVar.elementAt(i2));
        }
    }

    public static void a(String str, Image image, byte b2) {
        b.put(str, new aW(image, b2));
    }

    private static void hA() {
        eY = new int[4];
        eY[0] = " ".length();
        eY[1] = (((112 ^ 78) + (((87 + 58) - 86) + 74)) - (((63 + 75) - (-10)) + 10)) + ((55 + 120) - 101) + 89;
        eY[2] = ((((32 + 61) - (-4)) + 110) ^ (((27 + 87) - 61) + 75)) & (((((40 + 99) - 45) + 43) ^ (((32 + 170) - 145) + 141)) ^ (-" ".length()));
        eY[3] = (-((-4121) & 5977)) & (-20518) & 574947301;
    }

    public static aW a(String str) {
        byte[] bArrA = C0008ah.a(new StringBuffer().append(aA.bH).append(Y.b("!\u0018\t%\u0011+\u0013\u0002\r*")).append(str).toString());
        if (bArrA == null) {
            return null;
        }
        try {
            aW aWVar = new aW();
            aWVar.aa = bArrA[(eY[2] ^ jq) ^ jq];
            aWVar.K = Image.createImage(bArrA, (eY[0] ^ jq) ^ jq, bArrA.length - ((eY[0] ^ jq) ^ jq));
            return aWVar;
        } catch (Exception e) {
            return null;
        }
    }

    static {
        hA();
        b = new cS(Y.b("\u0000U'\n\u000f'\u000b!\t\u0018\u000b"));
        jq = eY[3];
    }
}
