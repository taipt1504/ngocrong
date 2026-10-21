package nro;

/* JADX INFO: renamed from: nro.bt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bt.class */
public final class C0047bt extends cT {
    public static final int fy;
    public static C0047bt a;
    public static C0047bt b;
    public static C0047bt c;
    public static C0047bt d;
    private static int[] cK;

    public C0047bt(String str) {
        super(str);
    }

    public static void Z() {
        c.bZ();
        d.bZ();
        a.bZ();
        b.bZ();
    }

    public final void V(aA aAVar) {
        for (int i = (cK[1] ^ fy) ^ fy; i < size(); i++) {
            C0071cq c0071cq = (C0071cq) elementAt(i);
            if (c0071cq != null && !c0071cq.bj) {
                ((C0071cq) elementAt(i)).ag(aAVar);
            }
        }
    }

    public static void a(C0071cq c0071cq) {
        a.addElement(c0071cq);
    }

    static {
        fx();
        b = new C0047bt(Y.b("\u0004\u001a\u0019"));
        d = new C0047bt(Y.b("\u0005\u001c\n"));
        a = new C0047bt(Y.b("\u0005\u001c\nU"));
        c = new C0047bt(Y.b("\u0000\u001c"));
        fy = cK[2];
    }

    public void bZ() {
        for (int size = size() - ((cK[0] ^ fy) ^ fy); size >= 0; size--) {
            C0071cq c0071cq = (C0071cq) elementAt(size);
            if (c0071cq != null) {
                c0071cq.hi();
                if (c0071cq.bj) {
                    removeElementAt(size);
                }
            }
        }
    }

    public static void cv() {
        c.dj();
        b.dj();
        d.dj();
        a.dj();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void dj() {
        for (int size = size() - ((cK[0] ^ fy) ^ fy); size >= 0; size--) {
            C0071cq c0071cq = (C0071cq) elementAt(size);
            if (c0071cq != null) {
                c0071cq.bj = (cK[0] ^ fy) ^ fy;
                removeElementAt(size);
            }
        }
    }

    public static void b(C0071cq c0071cq) {
        c.addElement(c0071cq);
    }

    public static void c(C0071cq c0071cq) {
        d.addElement(c0071cq);
    }

    private static void fx() {
        cK = new int[3];
        cK[0] = " ".length();
        cK[1] = ((197 ^ 178) ^ (191 ^ 151)) & (((94 ^ 38) ^ (31 ^ 56)) ^ (-" ".length()));
        cK[2] = (-16643) & 574941570;
    }

    public static void d(C0071cq c0071cq) {
        b.addElement(c0071cq);
    }
}
