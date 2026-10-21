package nro;

import java.io.InputStream;
import javax.microedition.io.Connector;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/C.class */
public class C {
    public static final int ao;
    private static int[] Q;
    public static Image a;

    public static void b(aA aAVar) {
        aAVar.U((Q[1] ^ ao) ^ ao);
        aAVar.c((Q[1] ^ ao) ^ ao, (Q[1] ^ ao) ^ ao, C0073cs.cl, C0073cs.dj);
        aAVar.a(a, C0073cs.cl / ((Q[4] ^ ao) ^ ao), C0073cs.dj / ((Q[4] ^ ao) ^ ao), (Q[5] ^ ao) ^ ao);
    }

    static {
        aA();
        az();
        ao = Q[6];
    }

    public static void az() {
        InputStream inputStreamOpenInputStream = null;
        try {
            try {
                String string = E.t;
                if (string.indexOf(Y.b("\u001b\u0001\u0001\u0015\t\u0002\u0017@\r\u0018\u001b\u000b\t\u0011\u0017\u000bGE")) != ((Q[0] ^ ao) ^ ao)) {
                    Y.b("\u001b\u0001\u0001\u0015\t\u0002\u0017@\r\u0018\u001b\u000b\t\u0011\u0017\u000bGE");
                    Y.b("\u001b\u0011\r\u0006\u001a\u0001");
                    int iIndexOf = string.indexOf(Y.b("\u001b\u0001\u0001\u0015\t\u0002\u0017@\r\u0018\u001b\u000b\t\u0011\u0017\u000bGE"));
                    string = new StringBuffer().append(string.substring((Q[1] ^ ao) ^ ao, iIndexOf)).append(Y.b("\u001b\u0011\r\u0006\u001a\u0001")).append(string.substring(iIndexOf + Y.b("\u001b\u0001\u0001\u0015\t\u0002\u0017@\r\u0018\u001b\u000b\t\u0011\u0017\u000bGE").length())).toString();
                }
                if (!string.startsWith(Y.b("\u000e\u001c\u0002\u0002RJ]@"))) {
                    if (string.startsWith(Y.b("\u000e\u001c\u0002\u0002RJ]"))) {
                        string = new StringBuffer().append(Y.b("\u000e\u001c\u0002\u0002RJ]@")).append(string.substring((Q[2] ^ ao) ^ ao)).toString();
                    } else {
                        string = new StringBuffer().append(Y.b("\u000e\u001c\u0002\u0002RJ]@")).append(string.startsWith(Y.b("G")) ? string.substring((Q[3] ^ ao) ^ ao) : string).toString();
                    }
                }
                System.out.println(new StringBuffer().append(Y.b("8\u0014\u001a\u000fH\u0016\u0013\u001aH\u001e\u0006\u000eH\u0016\u0007\u000eRU")).append(string).toString());
                inputStreamOpenInputStream = Connector.openInputStream(string);
                if (inputStreamOpenInputStream != null) {
                    a = Image.createImage(inputStreamOpenInputStream);
                    System.out.println(Y.b("VKPG&\u0004\u0002O\t\u001b\u0006G<-3! U-(&\"S"));
                }
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Exception e) {
                    }
                }
            } catch (Exception e2) {
                System.out.println(new StringBuffer().append(Y.b("VKPG$\n\u001bUH")).append(e2.getMessage()).toString());
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Exception e3) {
                    }
                }
            }
        } catch (Throwable th) {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (Exception e4) {
                    throw th;
                }
            }
            throw th;
        }
    }

    private static void aA() {
        Q = new int[7];
        Q[0] = -" ".length();
        Q[1] = (45 ^ 124) & ((238 ^ 191) ^ (-1));
        Q[2] = (((62 + 8) - 26) + 115) ^ (((92 + 103) - 171) + 128);
        Q[3] = " ".length();
        Q[4] = "  ".length();
        Q[5] = "   ".length();
        Q[6] = (-((-325) & 1389)) & (-4881) & 574930872;
    }
}
