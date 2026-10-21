package nro;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.io.Connector;
import javax.microedition.io.SocketConnection;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aO.class */
public final class aO {
    private static int[] bW;
    public static final int eQ;
    public SocketConnection a;

    static {
        eF();
        eQ = bW[0];
    }

    public final DataInputStream a() {
        try {
            return this.a.openDataInputStream();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final DataOutputStream m50a() {
        try {
            return this.a.openDataOutputStream();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void eE() {
        try {
            this.a.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public aO(String str, int i) {
        try {
            this.a = Connector.open(new StringBuffer().append(Y.b("\u001b\u001a\r\f\r\u0011H@G")).append(str).append(Y.b("R")).append(i).toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void eF() {
        bW = new int[1];
        bW[0] = (-21811) & 574946738;
    }
}
