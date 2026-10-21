package nro;

import java.util.Vector;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cT.class */
public class cT extends Vector {
    public String Q;
    public static final int jR;
    private static int[] fw;

    @Override // java.util.Vector
    public synchronized void removeAllElements() {
        super.removeAllElements();
    }

    @Override // java.util.Vector
    public synchronized boolean removeElement(Object obj) {
        return super.removeElement(obj);
    }

    @Override // java.util.Vector
    public synchronized void addElement(Object obj) {
        if (size() > ((fw[0] ^ jR) ^ jR)) {
            System.out.println(new StringBuffer().append(Y.b("\u0014\t\u0012\u001b\u0014\u0019\u000e\u0013\u0014\t\u0012\u001b\u0014\u0019\u000e\u0013\u0014\t\u0012\u001b\u0014\u0019\u000e\u0013\u0014\t\u0012\u001b\u0014\u0019\u000e\u0013\u0014\t\u0012\u001b\u0014\u0019\u000e\u0013\u0014\t\u0012\u001b")).append(this.Q).append(Y.b("H\u001b\u001b\nUE")).append(size()).toString());
        }
        super.addElement(obj);
    }

    public cT() {
    }

    static {
        ik();
        jR = fw[1];
    }

    @Override // java.util.Vector
    public synchronized void insertElementAt(Object obj, int i) {
        if (size() > ((fw[0] ^ jR) ^ jR)) {
            System.out.println(new StringBuffer().append(Y.b("\u0014\t\u0012\u001b\u0014\u0019\u000e\u0013\u0014\t\u0012\u001b\u0014\u0019\u000e\u0013\u0014\t\u0012\u001b\u0014\u0019\u000e\u0013\u0014\t\u0012\u001b\u0014\u0019\u000e\u0013\u0014\t\u0012\u001b\u0014\u0019\u000e\u0013\u0014\t\u0012\u001b")).append(this.Q).append(Y.b("H\u001b\u001b\nUE")).append(size()).toString());
        }
        super.insertElementAt(obj, i);
    }

    private static void ik() {
        fw = new int[2];
        fw[0] = (-1048) & 2047;
        fw[1] = (-((-22569) & 24430)) & (-27) & 574926815;
    }

    public cT(String str) {
        this.Q = str;
    }

    @Override // java.util.Vector
    public synchronized void removeElementAt(int i) {
        super.removeElementAt(i);
    }
}
