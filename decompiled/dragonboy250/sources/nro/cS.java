package nro;

import java.util.Hashtable;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cS.class */
public final class cS extends Hashtable {
    public static final int jQ;
    private static int[] fv;

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public final synchronized Object remove(Object obj) {
        return super.remove(obj);
    }

    @Override // java.util.Hashtable, java.util.Map
    public final synchronized void clear() {
        super.clear();
    }

    static {
        ij();
        jQ = fv[0];
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public final synchronized Object put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    private static void ij() {
        fv = new int[1];
        fv[0] = (-((-9217) & 30591)) & (-1025) & 574947326;
    }

    public cS(String str) {
    }
}
