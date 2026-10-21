package nro;

import java.util.Vector;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bC.class */
public final class bC implements Runnable {
    private static int[] cV;
    public static final int fH;
    public C0015ao d;
    public final Vector h = new Vector();

    public static Vector a(bC bCVar) {
        return bCVar.h;
    }

    private static void fI() {
        cV = new int[2];
        cV[0] = ((50 ^ 76) ^ (106 ^ 42)) & (((118 ^ 56) ^ (204 ^ 188)) ^ (-" ".length()));
        cV[1] = (-261) & 574925188;
    }

    public final void c(cN cNVar) {
        this.h.addElement(cNVar);
    }

    public bC(C0015ao c0015ao) {
        this.d = c0015ao;
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (this.d.bt) {
            try {
                if (this.d.bf) {
                    while (this.h.size() > 0) {
                        cN cNVar = (cN) this.h.elementAt((cV[0] ^ fH) ^ fH);
                        this.h.removeElementAt((cV[0] ^ fH) ^ fH);
                        C0015ao.a(this.d, cNVar);
                    }
                }
                try {
                    Thread.sleep(10L);
                } catch (Exception e) {
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    static {
        fI();
        fH = cV[1];
    }
}
