package nro;

import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.ce, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/ce.class */
public class C0059ce implements InterfaceC0078cx {
    public byte al;
    public byte am;
    public short r;
    public String dZ;
    public int gj;
    public byte an;
    public int gk;
    public int gl;
    public aV a;
    public int gm;
    public boolean bK;
    public long ap;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public C0049bv f231a;
    public int gn;
    public static aE e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public cR f232a;
    public static boolean bL;
    public int go;
    public int gp;
    public cW c;
    public int cC;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public cE[] f233a;
    public int cE;
    public boolean aK;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public cA f234a;
    public boolean bN;
    public long aq;
    public short t;
    public byte ao;
    public String bC;
    public cO d;
    public int dx;
    public static Image R;
    public short u;
    public int gr;
    public int dX;
    public byte[] m;
    public int gs;
    public boolean bO;
    public long ar;
    public C0016ap[] b;
    public int ct;
    public boolean bP;
    public short[] h;
    public int[] dE;
    public int dz;
    public C0072cr f;
    public long as;
    public int gt;
    public long at;
    public int bF;
    public int gu;
    public String bV;
    public boolean aP;
    public int gv;
    public long au;
    public static Image k;
    public C0059ce l;

    /* JADX INFO: renamed from: aP, reason: collision with other field name */
    public String f235aP;
    public boolean bQ;
    public boolean bR;
    public boolean bc;
    public int gw;
    public static Image S;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public static Image f236l;
    public int[] dF;
    public long av;
    public boolean bS;
    public int gx;

    /* JADX INFO: renamed from: ap, reason: collision with other field name */
    public byte f237ap;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public C0018ar f238b;
    public short v;
    public int gy;
    public int gz;
    public short w;
    public int gA;

    /* JADX INFO: renamed from: M, reason: collision with other field name */
    public String f239M;
    public int gB;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public cU f240a;
    public boolean bT;
    public int gC;
    public int dy;

    /* JADX INFO: renamed from: aq, reason: collision with other field name */
    public byte f241aq;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public cO f242e;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static final int[][][] f243b;
    public int gD;
    public short x;
    public int gE;
    public short y;
    public boolean bU;

    /* JADX INFO: renamed from: ar, reason: collision with other field name */
    public byte f244ar;
    public long aw;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public C0004ad f245a;
    public int gF;
    public static Image T;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public cO[] f246a;
    public int gG;
    public int cg;
    public int gH;
    public static boolean aU;
    public static int[][] o;
    public int gI;

    /* JADX INFO: renamed from: bV, reason: collision with other field name */
    public boolean f247bV;
    public static Image q;
    public int gJ;

    /* JADX INFO: renamed from: as, reason: collision with other field name */
    public byte f248as;
    public boolean bW;
    public long ax;
    public int cv;
    public int gK;
    public String eH;
    public Image U;
    public boolean bX;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public cO f249f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public C0003ac f250a;
    public static Image V;
    public int gL;
    public long ay;

    /* JADX INFO: renamed from: at, reason: collision with other field name */
    public byte f251at;
    public int gM;
    public int dg;
    public boolean bY;
    public boolean bZ;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public cE[][] f252a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public short[][] f253a;
    public int gN;
    public int gO;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    public C0059ce f254m;
    public C0072cr g;
    public int bB;
    public static Image W;

    /* JADX INFO: renamed from: au, reason: collision with other field name */
    public byte f255au;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public C0052by f256a;
    public int gP;
    public int gQ;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public C0038bk f257c;
    public long az;
    public static boolean ca;
    public int gR;
    public byte[] n;
    public int gS;
    public int gT;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public C0016ap f258d;
    public static short[] i;
    public long aA;
    public boolean aV;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public aL[] f259a;
    public boolean bq;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public static C0072cr f260h;
    public int gU;
    public boolean cb;
    public boolean cc;
    public int gX;
    public short z;

    /* JADX INFO: renamed from: bY, reason: collision with other field name */
    public int f261bY;
    public String aL;
    public int gY;
    public int gZ;
    public int ha;
    public int hb;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    public static C0059ce f262n;
    public int hc;
    public int hd;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public C0003ac f263b;
    public int he;

    /* JADX INFO: renamed from: x, reason: collision with other field name */
    public static Image f264x;
    public int hf;
    public boolean cd;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public cE[] f265b;
    public int hg;
    public int hh;
    public int cJ;
    public int dt;
    public static final int hi;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public C0038bk f266d;
    public int cp;
    public long aB;
    public int hj;
    public long aC;
    public boolean aT;
    public long aD;
    public int hk;
    public int hl;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public C0069co f267b;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public C0072cr f268i;
    public boolean ce;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public C0069co f269c;
    public static int[][] p;
    public boolean cf;
    public int hm;
    public int hn;

    /* JADX INFO: renamed from: cg, reason: collision with other field name */
    public boolean f270cg;
    public boolean ch;
    public boolean ci;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    public static C0059ce f271o;

    /* JADX INFO: renamed from: av, reason: collision with other field name */
    public byte f272av;
    public C0072cr j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public C0072cr f273k;
    public boolean cj;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public C0003ac f274c;
    public short A;
    public short B;
    public boolean ck;
    public int ho;
    public short C;
    public int hp;
    public boolean cl;
    public int ea;
    public short D;
    public boolean bn;
    public cT P;
    public long aE;

    /* JADX INFO: renamed from: dF, reason: collision with other field name */
    public int f276dF;

    /* JADX INFO: renamed from: r, reason: collision with other field name */
    public String[][] f277r;
    public int cQ;
    public int hq;
    public int hr;
    public boolean cm;
    public int dD;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public C0018ar f278c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public cE[] f279c;

    /* JADX INFO: renamed from: aw, reason: collision with other field name */
    public byte f280aw;

    /* JADX INFO: renamed from: cn, reason: collision with other field name */
    public boolean f281cn;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public bJ f282b;
    public int hs;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public static short[] f283j;
    public long aF;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public C0072cr f284l;
    public long aG;
    public int ht;
    public int hu;
    public C0063ci H;
    public boolean co;

    /* JADX INFO: renamed from: cp, reason: collision with other field name */
    public static boolean f285cp;
    public boolean cq;
    public boolean cr;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public C0038bk f286e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public cV f287a;
    public static boolean cs;

    /* JADX INFO: renamed from: ct, reason: collision with other field name */
    public boolean f288ct;
    public long aH;
    public long aI;

    /* JADX INFO: renamed from: cu, reason: collision with other field name */
    public static boolean f289cu;

    /* JADX INFO: renamed from: cv, reason: collision with other field name */
    public boolean f290cv;
    public int hw;
    public long aj;
    public int dh;
    public int hx;
    public String dP;
    public int hy;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    public byte[] f291o;
    public short E;
    public long aJ;
    public boolean bo;

    /* JADX INFO: renamed from: bO, reason: collision with other field name */
    public int f292bO;
    public int cR;
    public boolean cw;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public static Vector f293i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public cF f294a;
    public int hz;
    public boolean cx;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public static Image f295i;
    public int bH;
    public static short F;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public C0042bo[] f296a;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public C0038bk f297f;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    public byte[] f298p;
    public int hA;
    public boolean cy;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public C0059ce[] f299g;
    public static Image X;

    /* JADX INFO: renamed from: w, reason: collision with other field name */
    public static Image f300w;
    public boolean cz;
    public int hB;

    /* JADX INFO: renamed from: aK, reason: collision with other field name */
    public long f301aK;
    public boolean bm;
    public int bD;
    public int hC;

    /* JADX INFO: renamed from: aL, reason: collision with other field name */
    public long f302aL;

    /* JADX INFO: renamed from: bC, reason: collision with other field name */
    public int f303bC;
    public short G;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    public C0072cr f305m;
    public String[] Z;

    /* JADX INFO: renamed from: cp, reason: collision with other field name */
    public String f306cp;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public C0038bk f307g;
    public int hD;
    public boolean cA;
    public int dA;
    public int hE;
    public long aM;
    public boolean cB;

    /* JADX INFO: renamed from: H, reason: collision with other field name */
    public short f308H;
    public int hF;

    /* JADX INFO: renamed from: ax, reason: collision with other field name */
    public byte f309ax;

    /* JADX INFO: renamed from: cC, reason: collision with other field name */
    public boolean f310cC;
    public short I;

    /* JADX INFO: renamed from: ay, reason: collision with other field name */
    public byte f311ay;
    public String dK;
    public boolean cD;

    /* JADX INFO: renamed from: cE, reason: collision with other field name */
    public boolean f312cE;
    public int hG;
    private static int[] dG;
    public boolean cF;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public static short[] f313k;
    public int dr;
    public int[] dH;
    public long aN;

    /* JADX INFO: renamed from: cr, reason: collision with other field name */
    public int f314cr;
    public int hH;
    public int hI;
    public long aO;
    public boolean cG;
    public boolean cH;
    public int hJ;
    public int hK;
    public int hL;
    public int hM;

    /* JADX INFO: renamed from: aP, reason: collision with other field name */
    public long f315aP;

    /* JADX INFO: renamed from: cJ, reason: collision with other field name */
    public boolean f316cJ;
    public boolean aR;

    /* JADX INFO: renamed from: I, reason: collision with other field name */
    public C0063ci f317I;

    /* JADX INFO: renamed from: dE, reason: collision with other field name */
    public String f318dE;

    /* JADX INFO: renamed from: ci, reason: collision with other field name */
    public int f319ci;
    public int hN;
    public boolean cK;
    public int hO;
    public int[] dI;
    public byte af;

    /* JADX INFO: renamed from: R, reason: collision with other field name */
    public cT f320R;
    public boolean cL;

    /* JADX INFO: renamed from: bQ, reason: collision with other field name */
    public int f321bQ;
    public long aQ;
    public int hP;
    public int dN = (dG[0] ^ hi) ^ hi;
    public int gV = (dG[10] ^ hi) ^ hi;
    public int gq = (dG[10] ^ hi) ^ hi;

    /* JADX INFO: renamed from: bU, reason: collision with other field name */
    public int f275bU = (dG[1] ^ hi) ^ hi;
    public int cn = (dG[5] ^ hi) ^ hi;

    /* JADX INFO: renamed from: gu, reason: collision with other field name */
    public String f304gu = "";
    public int cS = (dG[11] ^ hi) ^ hi;
    public int eL = (dG[12] ^ hi) ^ hi;
    public int fl = (dG[13] ^ hi) ^ hi;
    public int cu = (dG[14] ^ hi) ^ hi;
    public boolean bI = (dG[1] ^ hi) ^ hi;
    public cT N = new cT(Y.b("\u001e&\u0005\u000e\u0004\t"));
    public cT O = new cT(Y.b("\u001e&\u0005\u000e\u0004\t4\u0006\u000f\u001d\u001a"));
    public cT L = new cT(Y.b("\u001e0\b\u0001H\u0006\u001a\u000e\u001a"));
    public boolean bi = (dG[1] ^ hi) ^ hi;
    public cT Q = new cT(Y.b("\u000e\u001a\r\u0012\u001b"));
    public int hv = (dG[15] ^ hi) ^ hi;
    public int gW = (dG[15] ^ hi) ^ hi;
    public boolean cI = (dG[1] ^ hi) ^ hi;
    public cT M = new cT(Y.b("\u001c\u0014\u001d\f'\u0017\u0016\n\u001a\u0006"));
    public boolean bM = (dG[0] ^ hi) ^ hi;
    public short s = ((dG[0] ^ hi) ^ hi) == true ? 1 : 0;

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(aA aAVar, int i2, int i3, int i4, int i5, boolean z) {
        int i6;
        this.f250a = C0075cu.f371a[this.gD];
        this.f263b = C0075cu.f371a[this.cv];
        this.f274c = C0075cu.f371a[this.cg];
        if (this.f261bY >= 0 && this.hw != ((dG[23] ^ hi) ^ hi)) {
            if (aI.a.containsKey(String.valueOf(this.f261bY))) {
                aI aIVar = (aI) aI.a.get(String.valueOf(this.f261bY));
                if (aIVar.e != null && z) {
                    a(aAVar, aIVar.e, i2, i3, i4, (dG[1] ^ hi) ^ hi);
                }
            } else {
                aI.a.put(String.valueOf(this.f261bY), new aI());
                C0014an.a().B(this.f261bY);
            }
        }
        int i7 = (dG[4] ^ hi) ^ hi;
        int i8 = (dG[10] ^ hi) ^ hi;
        int i9 = C0033bf.bH;
        int i10 = (dG[6] ^ hi) ^ hi;
        if (i4 == ((dG[1] ^ hi) ^ hi)) {
            i7 = (dG[0] ^ hi) ^ hi;
            i8 = (dG[0] ^ hi) ^ hi;
            i9 = (dG[0] ^ hi) ^ hi;
            i10 = (dG[1] ^ hi) ^ hi;
        }
        if (this.hw == ((dG[23] ^ hi) ^ hi)) {
            if (C0073cs.ih % ((dG[5] ^ hi) ^ hi) > 0) {
                aAVar.a(cF.ba, i2, (i3 - this.eL) - ((dG[13] ^ hi) ^ hi), (dG[17] ^ hi) ^ hi);
            }
            int i11 = (dG[0] ^ hi) ^ hi;
            if (this.gD == ((dG[129] ^ hi) ^ hi) || this.gD == ((dG[130] ^ hi) ^ hi) || this.gD == ((dG[131] ^ hi) ^ hi) || this.gD == ((dG[132] ^ hi) ^ hi) || this.gD == ((dG[133] ^ hi) ^ hi) || this.gD == ((dG[134] ^ hi) ^ hi) || this.gD == ((dG[135] ^ hi) ^ hi) || this.gD == ((dG[136] ^ hi) ^ hi) || this.gD == ((dG[137] ^ hi) ^ hi)) {
                i11 = (dG[20] ^ hi) ^ hi;
            }
            if (this.gD == ((dG[138] ^ hi) ^ hi)) {
                i11 = (dG[9] ^ hi) ^ hi;
            }
            C0020at.b(aAVar, (dG[139] ^ hi) ^ hi, i2, (((i3 - f243b[i5][(dG[4] ^ hi) ^ hi][(dG[4] ^ hi) ^ hi]) + this.f274c.a[f243b[i5][(dG[4] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag) - ((dG[4] ^ hi) ^ hi)) + i11, i7, C0033bf.bC);
            C0020at.b(aAVar, (dG[140] ^ hi) ^ hi, i2, (i3 - this.eL) - ((dG[16] ^ hi) ^ hi), (dG[0] ^ hi) ^ hi, (dG[38] ^ hi) ^ hi);
            C0020at.b(aAVar, this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].q, i2 + ((f243b[i5][(dG[0] ^ hi) ^ hi][(dG[1] ^ hi) ^ hi] + this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].M) * i10), (i3 - f243b[i5][(dG[0] ^ hi) ^ hi][(dG[4] ^ hi) ^ hi]) + this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag, i7, i8);
            e(aAVar, i5, (i3 - f243b[i5][(dG[4] ^ hi) ^ hi][(dG[4] ^ hi) ^ hi]) + this.f274c.a[f243b[i5][(dG[4] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag);
            if (h(this.gD)) {
                C0003ac c0003ac = C0075cu.f371a[m195m(this.gD)];
                C0020at.b(aAVar, c0003ac.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].q, i2 + ((f243b[i5][(dG[0] ^ hi) ^ hi][(dG[1] ^ hi) ^ hi] + c0003ac.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].M) * i10), (i3 - f243b[i5][(dG[0] ^ hi) ^ hi][(dG[4] ^ hi) ^ hi]) + c0003ac.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag, i7, i8);
            } else {
                C0020at.b(aAVar, this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].q, i2 + ((f243b[i5][(dG[0] ^ hi) ^ hi][(dG[1] ^ hi) ^ hi] + this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].M) * i10), (i3 - f243b[i5][(dG[0] ^ hi) ^ hi][(dG[4] ^ hi) ^ hi]) + this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag, i7, i8);
            }
            int i12 = (i3 - f243b[i5][(dG[4] ^ hi) ^ hi][(dG[4] ^ hi) ^ hi]) + this.f274c.a[f243b[i5][(dG[4] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag;
            try {
                if (this.w != ((dG[6] ^ hi) ^ hi)) {
                    if (g(i5)) {
                        if (this.f273k != null) {
                            this.f273k.a((C0073cs.ih / ((dG[5] ^ hi) ^ hi)) % this.f273k.bB, this.gV + (p[i5][(dG[0] ^ hi) ^ hi] * (this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[1] ^ hi) ^ hi : (dG[6] ^ hi) ^ hi)), i12 + p[i5][(dG[1] ^ hi) ^ hi], this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[0] ^ hi) ^ hi : (dG[4] ^ hi) ^ hi, (dG[38] ^ hi) ^ hi, aAVar);
                        } else {
                            this.f273k = bQ.m119a(new StringBuffer().append(this.dZ).append(this.f318dE).append((int) this.w).toString());
                        }
                    } else if (this.f != null) {
                        this.f.a((C0073cs.ih / ((dG[5] ^ hi) ^ hi)) % this.f.bB, this.gV + (p[i5][(dG[0] ^ hi) ^ hi] * (this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[1] ^ hi) ^ hi : (dG[6] ^ hi) ^ hi)), i12 + p[i5][(dG[1] ^ hi) ^ hi], this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[0] ^ hi) ^ hi : (dG[4] ^ hi) ^ hi, (dG[38] ^ hi) ^ hi, aAVar);
                    } else {
                        this.f = bQ.m119a(new StringBuffer().append(this.dZ).append((int) this.w).toString());
                    }
                }
            } catch (Exception e2) {
            }
            a(aAVar, i2 + ((f243b[i5][(dG[0] ^ hi) ^ hi][(dG[1] ^ hi) ^ hi] + this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].M) * i10), (i3 - f243b[i5][(dG[0] ^ hi) ^ hi][(dG[4] ^ hi) ^ hi]) + this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag, i7, i8);
        } else {
            e(aAVar, i5, (i3 - f243b[i5][(dG[4] ^ hi) ^ hi][(dG[4] ^ hi) ^ hi]) + this.f274c.a[f243b[i5][(dG[4] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag);
            try {
                if (h(this.gD)) {
                    C0003ac c0003ac2 = C0075cu.f371a[m195m(this.gD)];
                    C0020at.b(aAVar, c0003ac2.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].q, i2 + ((f243b[i5][(dG[0] ^ hi) ^ hi][(dG[1] ^ hi) ^ hi] + c0003ac2.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].M) * i10), (i3 - f243b[i5][(dG[0] ^ hi) ^ hi][(dG[4] ^ hi) ^ hi]) + c0003ac2.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag, i7, i8);
                } else {
                    C0020at.b(aAVar, this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].q, i2 + ((f243b[i5][(dG[0] ^ hi) ^ hi][(dG[1] ^ hi) ^ hi] + this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].M) * i10), (i3 - f243b[i5][(dG[0] ^ hi) ^ hi][(dG[4] ^ hi) ^ hi]) + this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag, i7, i8);
                }
                C0020at.b(aAVar, this.f263b.a[f243b[i5][(dG[1] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].q, i2 + ((f243b[i5][(dG[1] ^ hi) ^ hi][(dG[1] ^ hi) ^ hi] + this.f263b.a[f243b[i5][(dG[1] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].M) * i10), (i3 - f243b[i5][(dG[1] ^ hi) ^ hi][(dG[4] ^ hi) ^ hi]) + this.f263b.a[f243b[i5][(dG[1] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag, i7, i8);
                C0020at.b(aAVar, this.f274c.a[f243b[i5][(dG[4] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].q, i2 + ((f243b[i5][(dG[4] ^ hi) ^ hi][(dG[1] ^ hi) ^ hi] + this.f274c.a[f243b[i5][(dG[4] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].M) * i10), (i3 - f243b[i5][(dG[4] ^ hi) ^ hi][(dG[4] ^ hi) ^ hi]) + this.f274c.a[f243b[i5][(dG[4] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag, i7, i8);
                a(aAVar, i2 + ((f243b[i5][(dG[0] ^ hi) ^ hi][(dG[1] ^ hi) ^ hi] + this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].M) * i10), (i3 - f243b[i5][(dG[0] ^ hi) ^ hi][(dG[4] ^ hi) ^ hi]) + this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag, i7, i8);
            } catch (Exception e3) {
            }
        }
        this.eL = (this.f244ar == ((dG[1] ^ hi) ^ hi) || this.f316cJ) ? (dG[54] ^ hi) ^ hi : f243b[(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi][(dG[4] ^ hi) ^ hi] + this.f250a.a[f243b[(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag + ((dG[8] ^ hi) ^ hi);
        if (C0007ag.j(this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag) >= ((dG[11] ^ hi) ^ hi)) {
            i6 = this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag < 0 ? this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag + ((dG[2] ^ hi) ^ hi) : this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag - ((dG[2] ^ hi) ^ hi);
        } else {
            i6 = this.f250a.a[f243b[i5][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag;
        }
        this.gH = (i3 - f243b[i5][(dG[0] ^ hi) ^ hi][(dG[4] ^ hi) ^ hi]) + i6;
        if (this.hw == ((dG[1] ^ hi) ^ hi) && this.hf > 0 && !this.bT && !w() && !this.f312cE && this.f238b == null && i5 != ((dG[9] ^ hi) ^ hi) && this.f261bY < 0 && ((C0073cs.ih + this.hf) % ((dG[36] ^ hi) ^ hi) == 0 || this.bM)) {
            aAVar.a(this.ht == ((dG[1] ^ hi) ^ hi) ? f300w : V, i2 + (i10 * ((dG[72] ^ hi) ^ hi)), ((i3 - ((dG[12] ^ hi) ^ hi)) + (this.ht == ((dG[1] ^ hi) ^ hi) ? (dG[8] ^ hi) ^ hi : (dG[13] ^ hi) ^ hi)) - i5, i9);
        }
        if (this.f267b != null) {
            this.f267b.af(aAVar);
        }
        if (this.f269c != null) {
            this.f269c.af(aAVar);
        }
        if (this.f275bU != ((dG[1] ^ hi) ^ hi)) {
            if (this.f251at == 0 || this.f251at == ((dG[6] ^ hi) ^ hi)) {
                return;
            }
            int i13 = this.gq - this.eL;
            boolean z2 = this.cA;
            C0020at.b(aAVar, this.ho, this.gV, (i13 - ((dG[36] ^ hi) ^ hi)) + (C0073cs.ih % ((dG[29] ^ hi) ^ hi) > ((dG[8] ^ hi) ^ hi) ? (C0073cs.ih % ((dG[5] ^ hi) ^ hi)) / ((dG[4] ^ hi) ^ hi) : (dG[0] ^ hi) ^ hi), (dG[0] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi);
            return;
        }
        if (this.f251at == 0 || this.f251at == ((dG[6] ^ hi) ^ hi)) {
            return;
        }
        int i14 = this.gV - ((dG[8] ^ hi) ^ hi);
        int i15 = this.gq - this.eL;
        boolean z3 = this.cA;
        C0020at.b(aAVar, this.ho, i14, (i15 - ((dG[36] ^ hi) ^ hi)) + (C0073cs.ih % ((dG[29] ^ hi) ^ hi) > ((dG[8] ^ hi) ^ hi) ? (C0073cs.ih % ((dG[5] ^ hi) ^ hi)) / ((dG[4] ^ hi) ^ hi) : (dG[0] ^ hi) ^ hi), (dG[4] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean t() {
        if (this.gq >= C0075cu.iW && this.gq <= C0075cu.iW + C0075cu.bD + ((dG[36] ^ hi) ^ hi) && !m196y() && !this.f270cg && !this.f316cJ) {
            return (dG[1] ^ hi) ^ hi;
        }
        return (dG[0] ^ hi) ^ hi;
    }

    public final C0025ay b() {
        cV cVVar = f271o.f287a;
        if (cVVar != null && cVVar.i == 0 && cVVar.bC < ((dG[18] ^ hi) ^ hi)) {
            return null;
        }
        int size = C0023aw.w.size();
        int i2 = (dG[0] ^ hi) ^ hi;
        while (true) {
            int i3 = i2;
            if (i3 >= size) {
                return null;
            }
            C0025ay c0025ay = (C0025ay) C0023aw.w.elementAt(i3);
            if (C0005ae.f146s.size() >= size && !((C0005ae) C0005ae.f146s.elementAt(i3)).bf) {
                return null;
            }
            if (this.gV >= c0025ay.j && this.gV <= c0025ay.m && this.gq >= c0025ay.k && this.gq <= c0025ay.l && c0025ay.bA && c0025ay.bz) {
                return c0025ay;
            }
            i2 = (byte) (i3 + ((dG[1] ^ hi) ^ hi));
        }
    }

    private static void gm() {
        dG = new int[172];
        dG[0] = ((((8 + 45) - 43) + 123) ^ (((88 + 12) - 92) + 187)) & ((((56 ^ 20) & ((42 ^ 6) ^ (-1))) ^ (43 ^ 109)) ^ (-" ".length()));
        dG[1] = " ".length();
        dG[2] = (115 ^ 66) ^ (24 ^ 44);
        dG[3] = -(74 ^ 46);
        dG[4] = "  ".length();
        dG[5] = 1 ^ 5;
        dG[6] = -" ".length();
        dG[7] = 47 ^ 35;
        dG[8] = 34 ^ 40;
        dG[9] = (226 ^ 158) ^ (48 ^ 91);
        dG[10] = 185 ^ 161;
        dG[11] = (((28 + 85) - 80) + 148) ^ (((8 + 152) - 121) + 124);
        dG[12] = (77 ^ 74) ^ (128 ^ 167);
        dG[13] = "   ".length() ^ (200 ^ 192);
        dG[14] = (((150 + 70) - 91) + 82) ^ (((147 + 150) - 282) + 180);
        dG[15] = -((-2273) & 12271);
        dG[16] = 128 ^ 136;
        dG[17] = "   ".length();
        dG[18] = 50 ^ 52;
        dG[19] = (((54 + 135) - 90) + 60) ^ (((24 + 48) - (-58)) + 22);
        dG[20] = (121 ^ 37) ^ (218 ^ 137);
        dG[21] = 142 ^ 135;
        dG[22] = 108 ^ 97;
        dG[23] = (240 ^ 189) ^ (45 ^ 110);
        dG[24] = "   ".length() ^ (228 ^ 131);
        dG[25] = 159 ^ 189;
        dG[26] = 187 ^ 170;
        dG[27] = (218 ^ 188) ^ (242 ^ 134);
        dG[28] = (((148 + 203) - 275) + 139) ^ (((165 + 24) - 6) + 13);
        dG[29] = 166 ^ 178;
        dG[30] = (242 ^ 176) ^ (8 ^ 95);
        dG[31] = 113 ^ 104;
        dG[32] = (((13 + 97) - 18) + 73) ^ (((20 + 186) - 152) + 137);
        dG[33] = (62 ^ 42) ^ (201 ^ 198);
        dG[34] = (71 ^ 63) ^ (57 ^ 93);
        dG[35] = (173 ^ 159) ^ (93 ^ 114);
        dG[36] = (85 ^ 8) ^ (209 ^ 146);
        dG[37] = 219 ^ 196;
        dG[38] = 8 ^ 41;
        dG[39] = (86 ^ 94) ^ (184 ^ 128);
        dG[40] = 143 ^ 160;
        dG[41] = 73 ^ 118;
        dG[42] = 98 ^ 39;
        dG[43] = (((8 ^ 78) + (231 ^ 163)) - (229 ^ 181)) + (206 ^ 146);
        dG[44] = 100 ^ 76;
        dG[45] = -"   ".length();
        dG[46] = 54 ^ 31;
        dG[47] = (((25 + 74) - 63) + 148) ^ (((43 + 110) - 65) + 71);
        dG[48] = 5 ^ 116;
        dG[49] = (((3 + 131) - 67) + 102) ^ (((136 + 89) - 124) + 39);
        dG[50] = 198 ^ 143;
        dG[51] = (-2065) & 3064;
        dG[52] = (39 ^ 84) ^ " ".length();
        dG[53] = (((((75 + 99) - 77) + 30) + (((16 + 158) - 78) + 69)) - (((26 + 182) - 195) + 201)) + (222 ^ 129);
        dG[54] = (((7 + 0) - (-89)) + 77) ^ (((36 + 54) - 19) + 74);
        dG[55] = ((55 + 143) - 149) + 105;
        dG[56] = (-((-57) & 20537)) & (-515) & 21494;
        dG[57] = (((254 ^ 184) + (195 ^ 175)) - (238 ^ 170)) + (93 ^ 97);
        dG[58] = 30 ^ 88;
        dG[59] = -(70 ^ 82);
        dG[60] = (223 ^ 166) ^ (167 ^ 147);
        dG[61] = 92 ^ 15;
        dG[62] = (-((-16513) & 24533)) & (-16396) & 32607;
        dG[63] = ((132 + 51) - 179) + 149;
        dG[64] = 26 ^ 41;
        dG[65] = 95 ^ 107;
        dG[66] = (-((-10337) & 31993)) & (-1) & 32767;
        dG[67] = -(21 ^ 16);
        dG[68] = -(68 ^ 76);
        dG[69] = -(((86 ^ 118) & ((114 ^ 82) ^ (-1))) ^ (191 ^ 181));
        dG[70] = 25 ^ 43;
        dG[71] = 166 ^ 128;
        dG[72] = -"  ".length();
        dG[73] = ((142 + 44) - 45) + 99;
        dG[74] = (-((-24699) & 28795)) & (-9306) & 14335;
        dG[75] = (-((-1169) & 11423)) & (-2) & 12255;
        dG[76] = (-4098) & 7597;
        dG[77] = (45 ^ 118) ^ (191 ^ 199);
        dG[78] = (((194 + 32) - 57) + 49) ^ (((71 + 28) - 71) + 149);
        dG[79] = 71 ^ 106;
        dG[80] = ((84 + 91) - 83) + 40;
        dG[81] = ((18 + 69) - 12) + 56;
        dG[82] = (((197 + 124) - 225) + 123) ^ (((16 + 54) - (-35)) + 50);
        dG[83] = (53 ^ 20) ^ (99 ^ 34);
        dG[84] = -((((53 + 88) - 59) + 68) ^ (((30 + 64) - (-31)) + 21));
        dG[85] = 193 ^ 174;
        dG[86] = -(65 ^ 80);
        dG[87] = -((56 ^ 90) ^ (14 ^ 127));
        dG[88] = -(106 ^ 117);
        dG[89] = -(12 ^ 42);
        dG[90] = -((((32 + 88) - 43) + 100) ^ (((91 + 13) - 9) + 95));
        dG[91] = (-((-2049) & 19585)) & (-10273) & 28157;
        dG[92] = (-((-11) & 30859)) & (-513) & 31710;
        dG[93] = (-((-15733) & 32757)) & (-13345) & 30719;
        dG[94] = (-16963) & 17358;
        dG[95] = (-((-28227) & 32494)) & (-16705) & 21503;
        dG[96] = -(190 ^ 159);
        dG[97] = 115 ^ 74;
        dG[98] = 130 ^ 185;
        dG[99] = (118 ^ 22) ^ (11 ^ 81);
        dG[100] = 223 ^ 181;
        dG[101] = (((1 ^ 91) + (45 ^ 19)) - (64 ^ 44)) + (1 ^ 85);
        dG[102] = ((112 + 37) - 109) + 94;
        dG[103] = (((47 + 88) - 105) + 202) ^ (((69 + 128) - 123) + 95);
        dG[104] = (106 ^ 7) ^ (65 ^ 0);
        dG[105] = (-10371) & 60370;
        dG[106] = 173 ^ 196;
        dG[107] = (57 ^ 103) ^ (75 ^ 120);
        dG[108] = (-((-30935) & 31454)) & (-25) & 16186143;
        dG[109] = (-16962) & 24559;
        dG[110] = (-((-15413) & 15927)) & (-24577) & 32766;
        dG[111] = (-3) & 7679;
        dG[112] = (-((-3654) & 11847)) & (-513) & 16383;
        dG[113] = (((25 + 61) - (-124)) + 44) ^ (((98 + 126) - 191) + 145);
        dG[114] = (-((-21091) & 24311)) & (-24579) & 28158;
        dG[115] = (-((-1575) & 5871)) & (-1) & 6621;
        dG[116] = (-13549) & 15871;
        dG[117] = (-16897) & 24495;
        dG[118] = -((220 ^ 169) ^ (240 ^ 155));
        dG[119] = (((((25 + 115) - 36) + 56) + (((170 + 33) - 160) + 149)) - ((-26657) & 26942)) + ((33 + 23) - 14) + 93;
        dG[120] = (-((-4417) & 15809)) & (-515) & 12283;
        dG[121] = (-((-25475) & 29579)) & (-27681) & 32255;
        dG[122] = 195 ^ 187;
        dG[123] = (((195 ^ 158) + (109 ^ 14)) - (((48 + 46) - 91) + 125)) + (71 ^ 120);
        dG[124] = (186 ^ 162) ^ (54 ^ 116);
        dG[125] = (-15185) & 16379;
        dG[126] = (-25107) & 26302;
        dG[127] = (-((-25333) & 27390)) & (-16421) & 28477;
        dG[128] = (5 ^ 87) ^ (81 ^ 39);
        dG[129] = 112 ^ 41;
        dG[130] = (-((-491) & 23039)) & (-545) & 23549;
        dG[131] = (-((-2221) & 10431)) & (-19489) & 28158;
        dG[132] = (-27667) & 28127;
        dG[133] = (-((-6345) & 16105)) & (-16402) & 26623;
        dG[134] = (-((-24601) & 31801)) & (-16897) & 24559;
        dG[135] = (-((-4097) & 32295)) & (-4098) & 32759;
        dG[136] = (-27655) & 28119;
        dG[137] = (-15362) & 15827;
        dG[138] = (-6753) & 8043;
        dG[139] = (-21517) & 22350;
        dG[140] = (((89 + 58) - 34) + 118) ^ (((124 + 60) - 179) + 163);
        dG[141] = (-((-9506) & 26085)) & (-3601) & 20479;
        dG[142] = (((222 + 68) - 113) + 54) ^ (((113 + 61) - 3) + 12);
        dG[143] = ((183 + 49) - 132) + 100;
        dG[144] = -((((155 + 14) - 128) + 168) ^ (((2 + 136) - 88) + 113));
        dG[145] = ((38 + 66) - 23) + 48;
        dG[146] = (-((-2877) & 16255)) & (-18481) & 32122;
        dG[147] = (-((-31801) & 32254)) & (-12299) & 13775;
        dG[148] = (-13669) & 14180;
        dG[149] = (14 ^ 127) ^ (167 ^ 158);
        dG[150] = 239 ^ 196;
        dG[151] = (-((-24659) & 26967)) & (-8195) & 11767;
        dG[152] = (-16050) & 16319;
        dG[153] = ((104 + 134) - 183) + 86;
        dG[154] = (-2186) & 32185;
        dG[155] = -((108 ^ 4) ^ (201 ^ 172));
        dG[156] = -((((14 + 41) - 46) + 131) ^ (((48 + 81) - 36) + 40));
        dG[157] = (112 ^ 3) ^ (80 ^ 13);
        dG[158] = -((247 ^ 199) ^ (188 ^ 128));
        dG[159] = (204 ^ 134) ^ (205 ^ 182);
        dG[160] = -((77 ^ 37) ^ (243 ^ 144));
        dG[161] = -((159 ^ 143) ^ (209 ^ 198));
        dG[162] = -((238 ^ 152) ^ (203 ^ 175));
        dG[163] = -(82 ^ 92);
        dG[164] = -(171 ^ 173);
        dG[165] = -(10 ^ 26);
        dG[166] = (-((-11009) & 15195)) & (-2050) & 7035;
        dG[167] = (-((-19019) & 31471)) & (-19716) & 32767;
        dG[168] = 10 ^ 61;
        dG[169] = (-20898) & 21439;
        dG[170] = (-23553) & 24095;
        dG[171] = (-((-19585) & 24059)) & (-16901) & 574946302;
    }

    public void c(int[] iArr) {
        this.hp += (dG[1] ^ hi) ^ hi;
        if (this.hp > iArr.length - ((dG[1] ^ hi) ^ hi)) {
            this.hp = (dG[0] ^ hi) ^ hi;
        }
        this.gK = iArr[this.hp];
    }

    public final void d(boolean z) {
        this.bQ = z;
    }

    public void dd() {
        this.hj = (dG[0] ^ hi) ^ hi;
        this.f276dF += (dG[1] ^ hi) ^ hi;
        if (this.f275bU == ((dG[1] ^ hi) ^ hi)) {
            if ((C0023aw.g(this.gV + this.fl, this.gq - this.cu) & ((dG[5] ^ hi) ^ hi)) == ((dG[5] ^ hi) ^ hi)) {
                this.dA = (dG[0] ^ hi) ^ hi;
            }
        } else if ((C0023aw.g(this.gV - this.fl, this.gq - this.cu) & ((dG[16] ^ hi) ^ hi)) == ((dG[16] ^ hi) ^ hi)) {
            this.dA = (dG[0] ^ hi) ^ hi;
        }
        if (this.gq > this.eL && C0023aw.a(this.gV, (this.gq - this.eL) + ((dG[10] ^ hi) ^ hi), (dG[62] ^ hi) ^ hi)) {
            if (C0023aw.a(this.gV, this.gq, (dG[4] ^ hi) ^ hi)) {
                this.gq = C0023aw.l(this.gq);
            } else {
                this.hw = (dG[5] ^ hi) ^ hi;
                this.f276dF = (dG[0] ^ hi) ^ hi;
                this.bF = (dG[0] ^ hi) ^ hi;
                this.dy = (dG[1] ^ hi) ^ hi;
            }
        }
        this.gV += this.dA;
        this.gq += this.dy;
        if (this.gq < 0) {
            int i2 = (dG[0] ^ hi) ^ hi;
            this.dy = i2;
            this.gq = i2;
        }
        if (this.dy == 0) {
            if ((C0023aw.g(this.gV, this.gq) & ((dG[4] ^ hi) ^ hi)) != ((dG[4] ^ hi) ^ hi)) {
                this.hw = (dG[5] ^ hi) ^ hi;
                this.dA = (this.cn >> ((dG[1] ^ hi) ^ hi)) * this.f275bU;
                int i3 = (dG[0] ^ hi) ^ hi;
                this.bF = i3;
                this.f276dF = i3;
            }
        } else if (this.dy < 0) {
            this.dy += (dG[1] ^ hi) ^ hi;
            if (this.dy == 0) {
                this.dy = (dG[1] ^ hi) ^ hi;
            }
        } else {
            if (this.dy < ((dG[29] ^ hi) ^ hi) && this.f276dF % ((dG[2] ^ hi) ^ hi) == 0) {
                this.dy += (dG[1] ^ hi) ^ hi;
            }
            if (this.dy > ((dG[17] ^ hi) ^ hi)) {
                this.dy = (dG[17] ^ hi) ^ hi;
            }
            if ((C0023aw.g(this.gV, this.gq + ((dG[17] ^ hi) ^ hi)) & ((dG[4] ^ hi) ^ hi)) == ((dG[4] ^ hi) ^ hi) && this.gq <= C0023aw.k(this.gq + ((dG[17] ^ hi) ^ hi))) {
                int i4 = (dG[0] ^ hi) ^ hi;
                this.dy = i4;
                this.dA = i4;
                this.gq = C0023aw.k(this.gq + ((dG[17] ^ hi) ^ hi));
            }
        }
        if (this.dA > 0) {
            this.dA -= (dG[1] ^ hi) ^ hi;
        } else if (this.dA < 0) {
            this.dA += (dG[1] ^ hi) ^ hi;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void C(aA aAVar) {
        C0072cr c0072crM119a;
        C0072cr c0072crM119a2;
        if (this.ck) {
            return;
        }
        if (this.aV) {
            r(aAVar);
            return;
        }
        if (this.bQ) {
            if (this.bY) {
                C0075cu.f408bV = this.gV - C0075cu.cu;
                C0075cu.f363do = (this.gq - C0075cu.di) - ((dG[1] ^ hi) ^ hi);
                if (C0073cs.br) {
                    return;
                }
                C0075cu.f408bV += C0075cu.bu * this.f275bU;
                return;
            }
            return;
        }
        if (t()) {
            if (this.f231a != null) {
                C0049bv c0049bv = this.f231a;
                int i2 = (dG[12] ^ hi) ^ hi;
                int i3 = (dG[12] ^ hi) ^ hi;
                int i4 = C0073cs.ih % ((dG[8] ^ hi) ^ hi) > ((dG[2] ^ hi) ^ hi) ? (dG[1] ^ hi) ^ hi : (dG[0] ^ hi) ^ hi;
                if (c0049bv.bV > 0) {
                    i2 = c0049bv.f190do;
                    i3 = c0049bv.dq;
                    i4 = (dG[0] ^ hi) ^ hi;
                }
                C0020at.a(aAVar, c0049bv.q, c0049bv.bB, c0049bv.bu, c0049bv.bD + ((dG[17] ^ hi) ^ hi) + i4, i2, i3, c0049bv.bH == ((dG[1] ^ hi) ^ hi) ? (dG[0] ^ hi) ^ hi : (dG[4] ^ hi) ^ hi, C0033bf.cu);
            }
            if (!D.N && this.hu > C0075cu.iR && this.hu < C0075cu.iR + C0073cs.cl) {
                if (this.cA) {
                    if (this.bX || this.f290cv || this.cy) {
                        if (this.s >= F) {
                            C0072cr c0072crM119a3 = bQ.m119a(new StringBuffer().append(this.bV).append(this.s - F).append(Y.b("7E")).toString());
                            if (c0072crM119a3 != null) {
                                c0072crM119a3.a((this.hc / ((dG[4] ^ hi) ^ hi)) % c0072crM119a3.bB, this.hu, this.gY + this.hO, this.gU, (dG[17] ^ hi) ^ hi, aAVar);
                            }
                        } else if (!this.f288ct) {
                            if (this.cl) {
                                aAVar.b(S, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[54] ^ hi) ^ hi), (dG[54] ^ hi) ^ hi, (dG[54] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                            } else if (this.gI == ((dG[4] ^ hi) ^ hi)) {
                                if (this.cj) {
                                    aAVar.b(q, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[44] ^ hi) ^ hi), (dG[70] ^ hi) ^ hi, (dG[44] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                                } else {
                                    aAVar.b(W, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[44] ^ hi) ^ hi), (dG[70] ^ hi) ^ hi, (dG[44] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                                }
                            } else if (this.gI == ((dG[1] ^ hi) ^ hi)) {
                                if (this.cj) {
                                    aAVar.b(f236l, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[44] ^ hi) ^ hi), (dG[70] ^ hi) ^ hi, (dG[44] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                                } else {
                                    aAVar.b(T, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[44] ^ hi) ^ hi), (dG[70] ^ hi) ^ hi, (dG[44] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                                }
                            }
                        }
                    }
                } else if (!this.cA) {
                    if (this.s >= F) {
                        C0072cr c0072crM119a4 = bQ.m119a(new StringBuffer().append(this.bV).append(this.s - F).append(Y.b("7E")).toString());
                        if (c0072crM119a4 != null) {
                            c0072crM119a4.a((this.hc / ((dG[4] ^ hi) ^ hi)) % c0072crM119a4.bB, this.hu, this.gY + this.hO, this.gU, (dG[17] ^ hi) ^ hi, aAVar);
                        }
                    } else if (!this.f288ct) {
                        if (this.cl) {
                            aAVar.b(S, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[54] ^ hi) ^ hi), (dG[54] ^ hi) ^ hi, (dG[54] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                        } else if (this.cy) {
                            if (this.gI == ((dG[4] ^ hi) ^ hi)) {
                                if (this.cj) {
                                    aAVar.b(q, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[44] ^ hi) ^ hi), (dG[70] ^ hi) ^ hi, (dG[44] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                                } else {
                                    aAVar.b(W, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[44] ^ hi) ^ hi), (dG[70] ^ hi) ^ hi, (dG[44] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                                }
                            } else if (this.gI == ((dG[1] ^ hi) ^ hi)) {
                                if (this.cj) {
                                    aAVar.b(f236l, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[44] ^ hi) ^ hi), (dG[70] ^ hi) ^ hi, (dG[44] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                                } else {
                                    aAVar.b(T, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[44] ^ hi) ^ hi), (dG[70] ^ hi) ^ hi, (dG[44] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                                }
                            }
                        }
                    }
                }
            }
            if ((!C0023aw.o() || this.gq < C0023aw.er - ((dG[39] ^ hi) ^ hi)) && !this.bn) {
                if (this.bc && C0073cs.ih % ((dG[4] ^ hi) ^ hi) == 0) {
                    aAVar.U((dG[108] ^ hi) ^ hi);
                    if (this.l != null) {
                        aAVar.d(this.gV, this.gq - (this.eL / ((dG[4] ^ hi) ^ hi)), this.l.gV, this.l.gq - (this.l.eL / ((dG[4] ^ hi) ^ hi)));
                    }
                    if (this.f249f != null) {
                        aAVar.d(this.gV, this.gq - (this.eL / ((dG[4] ^ hi) ^ hi)), this.f249f.f205do, this.f249f.dq - (this.f249f.dN / ((dG[4] ^ hi) ^ hi)));
                    }
                }
                if (!N.ah && ((!this.cA || bL) && this.y < 0 && ((this.hw == ((dG[1] ^ hi) ^ hi) || this.hw == ((dG[18] ^ hi) ^ hi)) && bQ.a() - this.aA > 0 && !this.cw && this.dt >= ((dG[14] ^ hi) ^ hi)))) {
                    int i5 = (dG[109] ^ hi) ^ hi;
                    if (this.dt >= ((dG[28] ^ hi) ^ hi)) {
                        i5 = (dG[110] ^ hi) ^ hi;
                    }
                    if (this.dt >= ((dG[11] ^ hi) ^ hi)) {
                        i5 = (dG[111] ^ hi) ^ hi;
                    }
                    if (this.dt >= ((dG[31] ^ hi) ^ hi)) {
                        i5 = (dG[112] ^ hi) ^ hi;
                    }
                    if (i5 != ((dG[6] ^ hi) ^ hi)) {
                        bI bIVar = C0020at.a[i5];
                        if (bIVar == null) {
                            C0020at.l(i5);
                        } else {
                            aAVar.b(bIVar.K, (dG[0] ^ hi) ^ hi, ((C0073cs.ih / ((dG[5] ^ hi) ^ hi)) % ((dG[5] ^ hi) ^ hi)) * (aA.d(bIVar.K) / ((dG[5] ^ hi) ^ hi)), aA.a(bIVar.K), aA.d(bIVar.K) / ((dG[5] ^ hi) ^ hi), (dG[0] ^ hi) ^ hi, this.gV, this.gq + ((dG[4] ^ hi) ^ hi), (dG[38] ^ hi) ^ hi);
                        }
                    }
                }
                if (!D.N && ((!this.cA || f289cu) && this.y >= 0 && ((this.hw == ((dG[1] ^ hi) ^ hi) || this.hw == ((dG[18] ^ hi) ^ hi)) && !C0073cs.f345a.aJ && bQ.a() - this.aA > 0 && (c0072crM119a2 = bQ.m119a(new StringBuffer().append(this.f235aP).append((int) this.y).append(Y.b("7E")).toString())) != null))) {
                    c0072crM119a2.a((C0073cs.ih / ((dG[5] ^ hi) ^ hi)) % c0072crM119a2.bB, this.gV, this.gq, this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[0] ^ hi) ^ hi : (dG[4] ^ hi) ^ hi, (dG[38] ^ hi) ^ hi, aAVar);
                }
                v(aAVar);
                if (!D.N && this.u != ((dG[6] ^ hi) ^ hi)) {
                    if (this.j != null) {
                        this.j.a((C0073cs.ih / ((dG[5] ^ hi) ^ hi)) % this.j.bB, this.gV, this.gq + ((dG[17] ^ hi) ^ hi), this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[0] ^ hi) ^ hi : (dG[4] ^ hi) ^ hi, (dG[38] ^ hi) ^ hi, aAVar);
                    } else {
                        this.j = bQ.m119a(new StringBuffer().append(this.dK).append((int) this.u).append(Y.b("7E")).toString());
                    }
                }
                s(aAVar);
                if (this.bB > 0) {
                    if (C0073cs.ih % ((dG[4] ^ hi) ^ hi) == 0) {
                        a(aAVar, this.f303bC, this.bH, this.f275bU, (dG[31] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi);
                    } else if (this.bB > ((dG[2] ^ hi) ^ hi)) {
                        a(aAVar, this.f303bC, this.bH, this.f275bU, (dG[19] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi);
                    }
                }
                if (!t() && this.f238b != null && ((this.f238b.bC < ((dG[58] ^ hi) ^ hi) || this.f238b.bC > ((dG[113] ^ hi) ^ hi)) && (this.f238b.bC < ((dG[60] ^ hi) ^ hi) || this.f238b.bC > ((dG[61] ^ hi) ^ hi)))) {
                    if (this.f238b != null) {
                        this.cE = a().length;
                        this.f238b = null;
                    }
                    this.f296a = null;
                    this.f307g = null;
                    this.f266d = null;
                    this.gG = (dG[6] ^ hi) ^ hi;
                    this.gJ = (dG[6] ^ hi) ^ hi;
                    return;
                }
                if (this.hw != ((dG[20] ^ hi) ^ hi)) {
                    if (this.h == null || this.h[(dG[0] ^ hi) ^ hi] <= 0) {
                        int i6 = (f243b[this.gE][(dG[0] ^ hi) ^ hi][(dG[4] ^ hi) ^ hi] - C0075cu.f371a[m195m(this.gD)].a[f243b[this.gE][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].ag) + ((dG[2] ^ hi) ^ hi);
                        if ((!this.cF || this.cA) && (this.cA || C0023aw.f175h != ((dG[48] ^ hi) ^ hi) || this.gq < ((dG[114] ^ hi) ^ hi))) {
                            if (this.cA) {
                                d(aAVar, this.gV, (this.gq - (i6 + 5)) + ((dG[17] ^ hi) ^ hi));
                            } else {
                                int i7 = (f271o.f282b == null || this.cC != f271o.f282b.bC) ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi;
                                int i8 = (this.al == ((dG[17] ^ hi) ^ hi) || this.al == ((dG[2] ^ hi) ^ hi)) ? (dG[1] ^ hi) ^ hi : (dG[0] ^ hi) ^ hi;
                                int i9 = this.al == ((dG[5] ^ hi) ^ hi) ? (dG[1] ^ hi) ^ hi : (dG[0] ^ hi) ^ hi;
                                if (this.f304gu.startsWith(Y.b("L"))) {
                                    this.f304gu = this.f304gu.substring((dG[1] ^ hi) ^ hi);
                                    this.bW = (dG[1] ^ hi) ^ hi;
                                }
                                if (this.f304gu.startsWith(Y.b("K"))) {
                                    this.f304gu = this.f304gu.substring((dG[1] ^ hi) ^ hi);
                                    this.cL = (dG[1] ^ hi) ^ hi;
                                }
                                if (m206c().f254m != null && m206c().f254m.equals(this)) {
                                    i6 += 5;
                                    d(aAVar, this.gV, (this.gq - i6) + ((dG[17] ^ hi) ^ hi));
                                }
                                int iK = i6 + C0026az.f177F.k();
                                C0026az c0026az = C0026az.y;
                                if (this.bW || this.cL) {
                                    c0026az = C0026az.v;
                                } else if (i8 != 0) {
                                    c0026az = C0026az.H;
                                } else if (i9 != 0) {
                                    c0026az = C0026az.I;
                                } else if (i7 != 0) {
                                    c0026az = C0026az.r;
                                }
                                if (C0023aw.f175h == ((dG[57] ^ hi) ^ hi)) {
                                    if (this.ho == ((dG[115] ^ hi) ^ hi)) {
                                        c0026az = C0026az.L;
                                    } else if (this.ho == ((dG[116] ^ hi) ^ hi)) {
                                        c0026az = C0026az.e;
                                    }
                                }
                                if ((this.bi || i8 != 0 || i9 != 0) && i7 == 0) {
                                    if (bQ.bB == ((dG[1] ^ hi) ^ hi)) {
                                        c0026az.b(aAVar, this.f304gu, this.gV, this.gq - iK, (dG[4] ^ hi) ^ hi, C0026az.i);
                                    } else {
                                        c0026az.b(aAVar, this.f304gu, this.gV, this.gq - iK, (dG[4] ^ hi) ^ hi);
                                    }
                                    iK += C0026az.f177F.k();
                                }
                                if (i7 != 0) {
                                    if (m206c().f254m != null && m206c().f254m.equals(this)) {
                                        c0026az.b(aAVar, this.f304gu, this.gV, this.gq - iK, (dG[4] ^ hi) ^ hi, C0026az.i);
                                    } else if (this.f254m == null) {
                                        c0026az.b(aAVar, this.f304gu, this.gV - ((dG[8] ^ hi) ^ hi), (this.gq - iK) + ((dG[17] ^ hi) ^ hi), (dG[0] ^ hi) ^ hi, C0026az.A);
                                        d(aAVar, this.gV - ((dG[14] ^ hi) ^ hi), (this.gq - iK) + ((dG[8] ^ hi) ^ hi));
                                    }
                                }
                            }
                        }
                        if (this.f238b == null || a() == null || this.cE >= a().length) {
                            r(aAVar);
                        }
                        if (this.f256a != null) {
                            this.f256a.W(aAVar);
                        }
                        if (this.a != null) {
                            this.a.S(aAVar);
                        }
                        y(aAVar);
                        ab(aAVar);
                        if (!D.N && this.u != ((dG[6] ^ hi) ^ hi)) {
                            if (this.g != null) {
                                this.g.a((C0073cs.ih / ((dG[5] ^ hi) ^ hi)) % this.g.bB, this.gV, this.gq + ((dG[16] ^ hi) ^ hi), this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[0] ^ hi) ^ hi : (dG[4] ^ hi) ^ hi, (dG[38] ^ hi) ^ hi, aAVar);
                            } else {
                                this.g = bQ.m119a(new StringBuffer().append(this.dK).append((int) this.u).append(Y.b("7D")).toString());
                            }
                        }
                        if (!N.ah && bL) {
                            if (this.hw != ((dG[1] ^ hi) ^ hi) && this.hw != ((dG[18] ^ hi) ^ hi)) {
                                this.aA = bQ.a() + 1500;
                                this.ch = (dG[1] ^ hi) ^ hi;
                                this.cm = (dG[1] ^ hi) ^ hi;
                            } else if (bQ.a() - this.aA > 0) {
                                if (this.cw) {
                                    if (C0073cs.ih % ((dG[4] ^ hi) ^ hi) == 0) {
                                        this.hg += (dG[1] ^ hi) ^ hi;
                                    }
                                    if (this.hg > ((dG[18] ^ hi) ^ hi)) {
                                        this.hg = (dG[0] ^ hi) ^ hi;
                                    }
                                    aAVar.a(C0073cs.h[this.hg], this.gV, this.gq + ((dG[21] ^ hi) ^ hi), (dG[38] ^ hi) ^ hi);
                                } else {
                                    if (this.dt >= ((dG[23] ^ hi) ^ hi) && !C0073cs.aJ) {
                                        int i10 = (dG[0] ^ hi) ^ hi;
                                        if (bQ.a() - this.aA > -1000 && this.ch) {
                                            i10 = (dG[1] ^ hi) ^ hi;
                                            this.ch = (dG[0] ^ hi) ^ hi;
                                        }
                                        if (bQ.a() - this.aA > -500 && this.cm) {
                                            i10 = (dG[1] ^ hi) ^ hi;
                                            this.cm = (dG[0] ^ hi) ^ hi;
                                        }
                                        if (i10 != 0) {
                                            C0073cs.a().b((dG[6] ^ hi) ^ hi, this.gV - ((dG[68] ^ hi) ^ hi), this.gq);
                                            C0073cs.a().b((dG[1] ^ hi) ^ hi, this.gV - ((dG[16] ^ hi) ^ hi), this.gq);
                                            n((dG[1] ^ hi) ^ hi);
                                        }
                                    }
                                    if (this.dt == ((dG[23] ^ hi) ^ hi)) {
                                        if (C0073cs.ih % ((dG[4] ^ hi) ^ hi) == 0) {
                                            this.hg += (dG[1] ^ hi) ^ hi;
                                        }
                                        if (this.hg > ((dG[18] ^ hi) ^ hi)) {
                                            this.hg = (dG[0] ^ hi) ^ hi;
                                        }
                                        aAVar.a(C0073cs.k[this.hg], this.gV, this.gq + ((dG[21] ^ hi) ^ hi), (dG[38] ^ hi) ^ hi);
                                    } else if (this.dt == ((dG[20] ^ hi) ^ hi)) {
                                        if (C0073cs.ih % ((dG[4] ^ hi) ^ hi) == 0) {
                                            this.hg += (dG[1] ^ hi) ^ hi;
                                        }
                                        if (this.hg > ((dG[18] ^ hi) ^ hi)) {
                                            this.hg = (dG[0] ^ hi) ^ hi;
                                        }
                                        aAVar.a(C0073cs.h[this.hg], this.gV, this.gq + ((dG[21] ^ hi) ^ hi), (dG[38] ^ hi) ^ hi);
                                    } else if (this.dt >= ((dG[14] ^ hi) ^ hi)) {
                                        int i11 = (dG[6] ^ hi) ^ hi;
                                        if (this.dt >= ((dG[14] ^ hi) ^ hi) && this.dt < ((dG[11] ^ hi) ^ hi)) {
                                            i11 = (dG[117] ^ hi) ^ hi;
                                        }
                                        if (i11 != ((dG[6] ^ hi) ^ hi)) {
                                            bI bIVar2 = C0020at.a[(dG[117] ^ hi) ^ hi];
                                            if (bIVar2 == null) {
                                                C0020at.l((dG[117] ^ hi) ^ hi);
                                            } else {
                                                aAVar.b(bIVar2.K, (dG[0] ^ hi) ^ hi, ((C0073cs.ih / ((dG[5] ^ hi) ^ hi)) % ((dG[5] ^ hi) ^ hi)) * (aA.d(bIVar2.K) / ((dG[5] ^ hi) ^ hi)), aA.a(bIVar2.K), aA.d(bIVar2.K) / ((dG[5] ^ hi) ^ hi), (dG[0] ^ hi) ^ hi, this.gV, this.gq + ((dG[4] ^ hi) ^ hi), (dG[38] ^ hi) ^ hi);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if ((!this.cA || f289cu) && this.y >= 0) {
                            if (this.hw != ((dG[1] ^ hi) ^ hi) && this.hw != ((dG[18] ^ hi) ^ hi)) {
                                this.aA = bQ.a() + 1500;
                                this.ch = (dG[1] ^ hi) ^ hi;
                                this.cm = (dG[1] ^ hi) ^ hi;
                            } else if (!C0073cs.f345a.aJ && !C0073cs.aJ) {
                                int i12 = (dG[0] ^ hi) ^ hi;
                                if (bQ.a() - this.aA > -1000 && this.ch) {
                                    i12 = (dG[1] ^ hi) ^ hi;
                                    this.ch = (dG[0] ^ hi) ^ hi;
                                }
                                if (bQ.a() - this.aA > -500 && this.cm) {
                                    i12 = (dG[1] ^ hi) ^ hi;
                                    this.cm = (dG[0] ^ hi) ^ hi;
                                }
                                if (i12 != 0) {
                                    C0073cs.a().b((dG[6] ^ hi) ^ hi, this.gV - ((dG[68] ^ hi) ^ hi), this.gq);
                                    C0073cs.a().b((dG[1] ^ hi) ^ hi, this.gV - ((dG[16] ^ hi) ^ hi), this.gq);
                                    n((dG[1] ^ hi) ^ hi);
                                }
                                if (bQ.a() - this.aA > 0 && (c0072crM119a = bQ.m119a(new StringBuffer().append(this.f235aP).append((int) this.y).append(Y.b("7D")).toString())) != null) {
                                    c0072crM119a.a((C0073cs.ih / ((dG[5] ^ hi) ^ hi)) % c0072crM119a.bB, this.gV, this.gq + ((dG[4] ^ hi) ^ hi), this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[0] ^ hi) ^ hi : (dG[4] ^ hi) ^ hi, (dG[38] ^ hi) ^ hi, aAVar);
                                }
                            }
                        }
                        O(aAVar);
                        if (this.aR || this.t == 0 || this.B == 0 || this.hw == ((dG[23] ^ hi) ^ hi)) {
                            return;
                        }
                        int i13 = (dG[0] ^ hi) ^ hi;
                        int i14 = this.gV - ((dG[36] ^ hi) ^ hi);
                        int i15 = this.gq - ((dG[20] ^ hi) ^ hi);
                        if (C0007ag.j(this.gq - this.B) > ((dG[43] ^ hi) ^ hi)) {
                            if (this.gq > this.B) {
                                i13 = (dG[19] ^ hi) ^ hi;
                                i14 = this.gV;
                                i15 = (this.gq - ((dG[20] ^ hi) ^ hi)) - ((dG[54] ^ hi) ^ hi);
                            } else {
                                i13 = (dG[2] ^ hi) ^ hi;
                                i14 = this.gV;
                                i15 = (this.gq - ((dG[20] ^ hi) ^ hi)) + ((dG[54] ^ hi) ^ hi);
                            }
                        } else if (this.gV > this.t) {
                            i13 = (dG[4] ^ hi) ^ hi;
                        } else if (this.gV <= this.t) {
                            i14 = this.gV + ((dG[36] ^ hi) ^ hi);
                        }
                        if (C0073cs.ih % ((dG[8] ^ hi) ^ hi) >= ((dG[2] ^ hi) ^ hi)) {
                            if (C0007ag.j(this.gV - this.t) > ((dG[24] ^ hi) ^ hi)) {
                                aAVar.b(C0075cu.aj, (dG[0] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi, (dG[22] ^ hi) ^ hi, (dG[14] ^ hi) ^ hi, i13, i14, i15, C0033bf.cu);
                            } else if (C0007ag.j(this.gV - this.t) < ((dG[70] ^ hi) ^ hi)) {
                                aAVar.a(C0002ab.e, this.t + ((dG[118] ^ hi) ^ hi), (this.B - ((dG[54] ^ hi) ^ hi)) + ((dG[2] ^ hi) ^ hi), (dG[0] ^ hi) ^ hi);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cP() {
        this.ck = (dG[1] ^ hi) ^ hi;
        C0068cn.a(new C0069co((dG[78] ^ hi) ^ hi, this.gV, this.gq + ((dG[31] ^ hi) ^ hi), (dG[17] ^ hi) ^ hi, (dG[20] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi));
    }

    public final void h(int i2, int i3, int i4, int i5) {
        if (i2 != ((dG[6] ^ hi) ^ hi)) {
            this.gD = i2;
        }
        if (i3 != ((dG[6] ^ hi) ^ hi)) {
            this.cg = i3;
        }
        if (i4 != ((dG[6] ^ hi) ^ hi)) {
            this.cv = i4;
        }
        if (i5 != ((dG[6] ^ hi) ^ hi)) {
            this.f261bY = i5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(short s, short s2) {
        this.f244ar = ((dG[0] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0;
        this.f312cE = (dG[0] ^ hi) ^ hi;
        if (this.cA && this.cG) {
            return;
        }
        if (this.cA) {
            this.f310cC = (dG[1] ^ hi) ^ hi;
            for (int i2 = (dG[0] ^ hi) ^ hi; i2 < C0075cu.Z.size(); i2++) {
                ((C0059ce) C0075cu.Z.elementAt(i2)).gW = (dG[15] ^ hi) ^ hi;
            }
            if (C0073cs.f345a != null && C0073cs.f345a.f81a != null) {
                C0073cs.f345a.f81a = null;
            }
            if (C0073cs.b != null && C0073cs.b.f81a != null) {
                C0073cs.b.f81a = null;
            }
        }
        this.hw = (dG[2] ^ hi) ^ hi;
        this.bF = s;
        this.dD = s2;
        this.f276dF = (dG[0] ^ hi) ^ hi;
        this.aN = 0L;
        this.hv = (dG[15] ^ hi) ^ hi;
        this.gW = (dG[15] ^ hi) ^ hi;
        if (this.cA && this.f258d != null && this.f258d.a.S != ((dG[23] ^ hi) ^ hi)) {
            gL();
        }
        this.al = ((dG[0] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0;
    }

    public final void gn() {
        if (this.gQ != ((dG[6] ^ hi) ^ hi)) {
            this.gD = this.gQ;
            this.gQ = (dG[6] ^ hi) ^ hi;
        }
        if (this.gu != ((dG[6] ^ hi) ^ hi)) {
            this.cg = this.gu;
            this.gu = (dG[6] ^ hi) ^ hi;
        }
        if (this.hJ != ((dG[6] ^ hi) ^ hi)) {
            this.cv = this.hJ;
            this.hJ = (dG[6] ^ hi) ^ hi;
        }
        if (this.hP != ((dG[6] ^ hi) ^ hi)) {
            this.f261bY = this.hP;
            this.hP = (dG[6] ^ hi) ^ hi;
        }
    }

    public int y() {
        int i2;
        int i3 = (dG[77] ^ hi) ^ hi;
        try {
            i2 = !this.cA ? (dG[122] ^ hi) ^ hi : m206c().a(m206c().f240a.a[(dG[18] ^ hi) ^ hi]).eg * ((dG[2] ^ hi) ^ hi);
        } catch (Exception e2) {
            i2 = (dG[77] ^ hi) ^ hi;
        }
        return i2;
    }

    public void n(int i2) {
        if (C0073cs.aJ) {
            return;
        }
        if (i2 == ((dG[1] ^ hi) ^ hi)) {
            C0068cn.a(new C0069co((dG[28] ^ hi) ^ hi, this.gV - ((dG[2] ^ hi) ^ hi), this.gq + ((dG[29] ^ hi) ^ hi), (dG[4] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi, (dG[6] ^ hi) ^ hi));
            return;
        }
        if (i2 != ((dG[4] ^ hi) ^ hi)) {
            if (i2 != ((dG[17] ^ hi) ^ hi) || this.gk - this.gq > ((dG[2] ^ hi) ^ hi)) {
                return;
            }
            C0068cn.a(new C0069co((dG[28] ^ hi) ^ hi, this.gV - ((dG[2] ^ hi) ^ hi), this.gk + ((dG[29] ^ hi) ^ hi), (dG[4] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi, (dG[6] ^ hi) ^ hi));
            return;
        }
        if (!(this.cA && this.f244ar == ((dG[1] ^ hi) ^ hi)) && this.bm && C0073cs.ih % ((dG[2] ^ hi) ^ hi) == 0) {
            C0068cn.a(new C0069co((dG[11] ^ hi) ^ hi, this.gV - ((dG[2] ^ hi) ^ hi), this.gq + ((dG[77] ^ hi) ^ hi), (dG[4] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi, (dG[6] ^ hi) ^ hi));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(C0018ar c0018ar, int i2) {
        this.co = (dG[0] ^ hi) ^ hi;
        if (this.cH) {
            return;
        }
        if (this.cA && this.f258d.a.S == ((dG[21] ^ hi) ^ hi) && this.aN <= this.ar / 10) {
            return;
        }
        if (this.cA) {
            if (this.f242e == null && this.f254m == null) {
                gL();
            }
            if (this.f242e != null && (this.f242e.jL == ((dG[1] ^ hi) ^ hi) || this.f242e.jL == 0)) {
                gL();
            }
            if (this.f254m != null && (this.f254m.hw == ((dG[23] ^ hi) ^ hi) || this.f254m.hw == ((dG[2] ^ hi) ^ hi))) {
                gL();
            }
            if (this.f258d.a.S == ((dG[9] ^ hi) ^ hi)) {
                if (this.f254m != null && this.f254m.hD != 0) {
                    return;
                }
                if ((this.f242e != null && this.f242e.hD != 0) || this.hD != 0) {
                    return;
                }
            }
            if (this.cz || this.bR) {
                return;
            }
        }
        if ((!this.cA || this.a == null) && !C0023aw.i()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.cA) {
                if (m202B() && this.f254m == null) {
                    return;
                }
                if (jCurrentTimeMillis - this.f258d.af < this.f258d.eh) {
                    this.f258d.bu = (dG[1] ^ hi) ^ hi;
                    return;
                }
                this.f258d.af = jCurrentTimeMillis;
                if (this.f258d.a.ek == ((dG[4] ^ hi) ^ hi)) {
                    this.aF = 1L;
                } else if (this.f258d.a.ek != ((dG[1] ^ hi) ^ hi)) {
                    this.aF -= (long) this.f258d.ee;
                } else {
                    this.aF -= (((long) this.f258d.ee) * this.aE) / 100;
                }
                m206c().hb -= (dG[1] ^ hi) ^ hi;
                C0075cu.m227a().dc = (dG[1] ^ hi) ^ hi;
                C0075cu.m227a().bi = 0L;
                if (this.aF < 0) {
                    this.aF = 0L;
                }
            }
            if (this.cA) {
                if (this.f258d.a.S == ((dG[8] ^ hi) ^ hi)) {
                    C0014an.a().b(((dG[5] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
                }
                if (this.f258d.a.S == ((dG[13] ^ hi) ^ hi)) {
                    C0014an.a().b(((dG[5] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
                }
                if (this.f258d.a.S == ((dG[19] ^ hi) ^ hi)) {
                    aY.a();
                }
                if (this.f258d.a.S == ((dG[18] ^ hi) ^ hi)) {
                    C0014an.a().b(((dG[0] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
                    C0075cu.m227a().f425dM = (dG[1] ^ hi) ^ hi;
                    aY.a();
                }
                if (this.f258d.a.S == ((dG[16] ^ hi) ^ hi)) {
                    if (this.f247bV) {
                        C0014an.a().b(((dG[17] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
                        this.f247bV = (dG[0] ^ hi) ^ hi;
                        aY.a();
                    } else {
                        aY.a();
                        C0014an.a().b(((dG[1] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
                        this.f247bV = (dG[1] ^ hi) ^ hi;
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        this.aj = jCurrentTimeMillis2;
                        this.aH = jCurrentTimeMillis2;
                    }
                }
                if (this.f258d.a.S == ((dG[22] ^ hi) ^ hi)) {
                    if (this.f244ar != 0) {
                        C0075cu.m227a().iT = (dG[0] ^ hi) ^ hi;
                        return;
                    } else {
                        if (this.aK) {
                            return;
                        }
                        aY.a();
                        C0014an.a().b(((dG[18] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
                        this.gw = (dG[0] ^ hi) ^ hi;
                        this.f312cE = (dG[1] ^ hi) ^ hi;
                        return;
                    }
                }
                if (this.f258d.a.S == ((dG[23] ^ hi) ^ hi)) {
                    aY.a();
                    C0014an.a().b(((dG[19] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
                    e((dG[1] ^ hi) ^ hi);
                }
                if (this.f258d.a.S == ((dG[30] ^ hi) ^ hi)) {
                    C0014an.a().b(((dG[8] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
                    return;
                }
                if (this.f258d.a.S == ((dG[7] ^ hi) ^ hi)) {
                    C0014an.a().b(((dG[16] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
                }
                if (this.f258d.a.S == ((dG[28] ^ hi) ^ hi)) {
                    C0014an.a().b(((dG[21] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
                    return;
                }
            }
            if (this.f244ar == ((dG[1] ^ hi) ^ hi) && c0018ar.bC >= ((dG[77] ^ hi) ^ hi) && c0018ar.bC <= ((dG[46] ^ hi) ^ hi)) {
                c0018ar = C0075cu.f404a[(dG[100] ^ hi) ^ hi];
            }
            if (c0018ar.bC >= ((dG[101] ^ hi) ^ hi) && c0018ar.bC <= ((dG[102] ^ hi) ^ hi)) {
                c0018ar = C0075cu.f404a[c0018ar.bC - ((dG[103] ^ hi) ^ hi)];
                if (this.f254m != null) {
                    this.gV = this.f254m.gV;
                    this.gq = this.f254m.gq;
                    this.f232a = null;
                }
                if (this.f242e != null) {
                    this.gV = this.f242e.f205do;
                    this.gq = this.f242e.dq;
                    this.f232a = null;
                }
                C0011ak.b((dG[54] ^ hi) ^ hi, this.gV, this.gq, (dG[1] ^ hi) ^ hi);
                this.ci = (dG[1] ^ hi) ^ hi;
            }
            if (c0018ar.bC >= ((dG[78] ^ hi) ^ hi) && c0018ar.bC <= ((dG[48] ^ hi) ^ hi)) {
                c0018ar = C0075cu.f404a[c0018ar.bC - ((dG[104] ^ hi) ^ hi)];
                C0068cn.a(new C0069co((dG[9] ^ hi) ^ hi, this.gV, this.gq + (this.eL / ((dG[4] ^ hi) ^ hi)), (dG[17] ^ hi) ^ hi, (dG[4] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi));
            }
            b(c0018ar, i2);
        }
    }

    public C0069co a(int i2) {
        for (int i3 = (dG[0] ^ hi) ^ hi; i3 < this.P.size(); i3++) {
            C0069co c0069co = (C0069co) this.P.elementAt(i3);
            if (c0069co.bC == i2) {
                return c0069co;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean f(int i2) {
        if (this.f279c != null) {
            for (int i3 = (dG[0] ^ hi) ^ hi; i3 < this.f279c.length; i3++) {
                if (this.f279c[i3] != null && this.f279c[i3].a != null && this.f279c[i3].a.O == ((dG[151] ^ hi) ^ hi)) {
                    return (dG[1] ^ hi) ^ hi;
                }
            }
        }
        C0007ag.j(Y.b("\u001c\u001c\u0003G\u0003\f\u0017\u0002H\u001c\nG\u000b\u0004\u001bO\u001c\u0007\u000f\t\u000fEC]^@N\f\u0007E\u0006\u0006\u0005U\u001a\u000f\t\u001c"));
        return (dG[0] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void go() {
        this.ck = (dG[0] ^ hi) ^ hi;
        C0068cn.a(new C0069co((dG[78] ^ hi) ^ hi, this.gV, this.gq + ((dG[31] ^ hi) ^ hi), (dG[17] ^ hi) ^ hi, (dG[8] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi));
    }

    public static void cu() {
        f271o = null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x012b  */
    /* JADX WARN: Multi-variable type inference failed */
    public void cp() {
        gM();
        n((dG[17] ^ hi) ^ hi);
        this.hj = (dG[0] ^ hi) ^ hi;
        this.bM = (dG[0] ^ hi) ^ hi;
        if (this.f247bV) {
            this.f247bV = (dG[0] ^ hi) ^ hi;
            aY.a();
            C0014an.a().b(((dG[17] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
        }
        this.gV += this.dA;
        this.gq += this.dy;
        if (this.gq < 0) {
            this.gq = (dG[0] ^ hi) ^ hi;
            this.dy = (dG[6] ^ hi) ^ hi;
        }
        this.dy += (dG[1] ^ hi) ^ hi;
        if (this.dy > 0) {
            this.dy = (dG[0] ^ hi) ^ hi;
        }
        if (!this.cA && this.f232a != null) {
            int i2 = this.f232a.bC - this.gV;
            if (i2 > 0) {
                if (this.dA > i2) {
                    this.dA = i2;
                }
                if (this.dA < 0) {
                    this.dA = i2;
                }
            } else if (i2 >= 0) {
                this.dA = i2;
            } else {
                if (this.dA < i2) {
                    this.dA = i2;
                }
                if (this.dA > 0) {
                    this.dA = i2;
                }
            }
        }
        if (this.f275bU == ((dG[1] ^ hi) ^ hi)) {
            if ((C0023aw.g(this.gV + this.fl, this.gq - ((dG[1] ^ hi) ^ hi)) & ((dG[5] ^ hi) ^ hi)) == ((dG[5] ^ hi) ^ hi) && this.gV <= C0023aw.k(this.gV + this.fl) + ((dG[7] ^ hi) ^ hi)) {
                this.gV = C0023aw.k(this.gV + this.fl) - this.fl;
                this.dA = (dG[0] ^ hi) ^ hi;
            }
        } else if ((C0023aw.g(this.gV - this.fl, this.gq - ((dG[1] ^ hi) ^ hi)) & ((dG[16] ^ hi) ^ hi)) == ((dG[16] ^ hi) ^ hi) && this.gV >= C0023aw.k(this.gV - this.fl) + ((dG[7] ^ hi) ^ hi)) {
            this.gV = C0023aw.k((this.gV + ((dG[10] ^ hi) ^ hi)) - this.fl) + this.fl;
            this.dA = (dG[0] ^ hi) ^ hi;
        }
        if (this.dy == 0) {
            if (this.cA) {
                db();
            } else {
                dc();
            }
        }
        if (this.cA && !ca && u()) {
            C0014an.a().dJ();
            if (C0023aw.j()) {
                ca = (dG[1] ^ hi) ^ hi;
                C0014an.a().dQ();
            } else {
                C0014an.a().dD();
            }
            cs = (dG[1] ^ hi) ^ hi;
            ca = (dG[1] ^ hi) ^ hi;
            C0073cs.cu();
            C0073cs.cE();
            cB.Z();
            return;
        }
        if (this.hw != ((dG[14] ^ hi) ^ hi) && (C0023aw.a(this.gV, (this.gq - this.eL) + ((dG[10] ^ hi) ^ hi), (dG[62] ^ hi) ^ hi) || this.gq < 0)) {
            this.hw = (dG[5] ^ hi) ^ hi;
            this.f276dF = (dG[0] ^ hi) ^ hi;
            this.bF = (dG[0] ^ hi) ^ hi;
            this.dy = (dG[1] ^ hi) ^ hi;
            this.dg = (dG[0] ^ hi) ^ hi;
            if (this.gq < 0) {
                this.gq = (dG[0] ^ hi) ^ hi;
            }
            this.gq = C0023aw.l(this.gq + ((dG[31] ^ hi) ^ hi));
            C0073cs.cu();
        }
        if (this.dD < 0) {
            this.dD += (dG[1] ^ hi) ^ hi;
        }
        this.gE = (dG[19] ^ hi) ^ hi;
        if (this.cA || this.f232a == null || this.gq >= this.f232a.bH) {
            return;
        }
        dc();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b(C0059ce c0059ce) {
        if (c0059ce == null || m206c().f258d == null || m206c().f258d.a.em == ((dG[4] ^ hi) ^ hi) || !(m206c().f258d.a.em != ((dG[5] ^ hi) ^ hi) || c0059ce.hw == ((dG[23] ^ hi) ^ hi) || c0059ce.hw == ((dG[2] ^ hi) ^ hi))) {
            return (dG[0] ^ hi) ^ hi;
        }
        return (!((c0059ce.al == ((dG[17] ^ hi) ^ hi) && m206c().al == ((dG[17] ^ hi) ^ hi)) || m206c().al == ((dG[2] ^ hi) ^ hi) || c0059ce.al == ((dG[2] ^ hi) ^ hi) || ((m206c().al == ((dG[1] ^ hi) ^ hi) && c0059ce.al == ((dG[1] ^ hi) ^ hi)) || ((m206c().al == ((dG[5] ^ hi) ^ hi) && c0059ce.al == ((dG[5] ^ hi) ^ hi)) || ((m206c().hv >= 0 && m206c().hv == c0059ce.hf) || ((m206c().gW >= 0 && m206c().gW == c0059ce.hf && !m204C()) || ((c0059ce.gW >= 0 && c0059ce.gW == m206c().hf && !m204C()) || ((m206c().f251at == ((dG[16] ^ hi) ^ hi) && c0059ce.f251at != 0) || ((m206c().f251at != 0 && c0059ce.f251at == ((dG[16] ^ hi) ^ hi)) || (m206c().f251at != c0059ce.f251at && m206c().f251at != 0 && c0059ce.f251at != 0))))))))) || c0059ce.hw == ((dG[23] ^ hi) ^ hi) || c0059ce.hw == ((dG[2] ^ hi) ^ hi)) ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0059ce() {
        this.hw = (dG[2] ^ hi) ^ hi;
        byte[] bArr = new byte[(dG[16] ^ hi) ^ hi];
        bArr[(dG[0] ^ hi) ^ hi] = ((dG[0] ^ hi) ^ hi) == true ? 1 : 0;
        bArr[(dG[1] ^ hi) ^ hi] = ((dG[0] ^ hi) ^ hi) == true ? 1 : 0;
        bArr[(dG[4] ^ hi) ^ hi] = ((dG[1] ^ hi) ^ hi) == true ? 1 : 0;
        bArr[(dG[17] ^ hi) ^ hi] = ((dG[1] ^ hi) ^ hi) == true ? 1 : 0;
        bArr[(dG[5] ^ hi) ^ hi] = ((dG[4] ^ hi) ^ hi) == true ? 1 : 0;
        bArr[(dG[2] ^ hi) ^ hi] = ((dG[4] ^ hi) ^ hi) == true ? 1 : 0;
        bArr[(dG[18] ^ hi) ^ hi] = ((dG[1] ^ hi) ^ hi) == true ? 1 : 0;
        bArr[(dG[19] ^ hi) ^ hi] = ((dG[1] ^ hi) ^ hi) == true ? 1 : 0;
        this.n = bArr;
        this.f320R = new cT(Y.b("\u001e8\u0001\u0011\r5\u001d\u0006\u0006\u0001\u001d"));
        this.cx = (dG[1] ^ hi) ^ hi;
        this.f267b = null;
        this.f269c = null;
        int[] iArr = new int[(dG[20] ^ hi) ^ hi];
        iArr[(dG[0] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr[(dG[1] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr[(dG[4] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr[(dG[17] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr[(dG[5] ^ hi) ^ hi] = (dG[4] ^ hi) ^ hi;
        iArr[(dG[2] ^ hi) ^ hi] = (dG[4] ^ hi) ^ hi;
        iArr[(dG[18] ^ hi) ^ hi] = (dG[4] ^ hi) ^ hi;
        iArr[(dG[19] ^ hi) ^ hi] = (dG[4] ^ hi) ^ hi;
        iArr[(dG[16] ^ hi) ^ hi] = (dG[17] ^ hi) ^ hi;
        iArr[(dG[21] ^ hi) ^ hi] = (dG[17] ^ hi) ^ hi;
        iArr[(dG[8] ^ hi) ^ hi] = (dG[17] ^ hi) ^ hi;
        iArr[(dG[13] ^ hi) ^ hi] = (dG[17] ^ hi) ^ hi;
        iArr[(dG[7] ^ hi) ^ hi] = (dG[4] ^ hi) ^ hi;
        iArr[(dG[22] ^ hi) ^ hi] = (dG[4] ^ hi) ^ hi;
        iArr[(dG[23] ^ hi) ^ hi] = (dG[4] ^ hi) ^ hi;
        this.dI = iArr;
        this.bV = Y.b("\u0005\u001a\u001b\t\u001c:");
        this.hN = (dG[6] ^ hi) ^ hi;
        this.gG = (dG[6] ^ hi) ^ hi;
        this.gJ = (dG[6] ^ hi) ^ hi;
        this.f286e = null;
        this.f297f = null;
        this.f257c = null;
        this.f256a = null;
        this.a = null;
        this.aK = (dG[0] ^ hi) ^ hi;
        this.bO = (dG[0] ^ hi) ^ hi;
        this.cD = (dG[0] ^ hi) ^ hi;
        this.bN = (dG[0] ^ hi) ^ hi;
        this.gw = (dG[0] ^ hi) ^ hi;
        this.aA = 0L;
        this.gP = (dG[10] ^ hi) ^ hi;
        this.hm = (dG[10] ^ hi) ^ hi;
        this.hL = (dG[0] ^ hi) ^ hi;
        this.gH = (dG[12] ^ hi) ^ hi;
        this.hh = (dG[0] ^ hi) ^ hi;
        this.ao = ((dG[1] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0;
        this.f311ay = ((dG[1] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0;
        this.f312cE = (dG[0] ^ hi) ^ hi;
        this.cc = (dG[1] ^ hi) ^ hi;
        this.f270cg = (dG[0] ^ hi) ^ hi;
        this.hd = (dG[0] ^ hi) ^ hi;
        this.hF = (dG[24] ^ hi) ^ hi;
        this.gQ = (dG[6] ^ hi) ^ hi;
        this.gu = (dG[6] ^ hi) ^ hi;
        this.hJ = (dG[6] ^ hi) ^ hi;
        this.hP = (dG[6] ^ hi) ^ hi;
        this.P = new cT(Y.b("\u001e0\b\u0001"));
        this.hC = (dG[0] ^ hi) ^ hi;
        int[] iArr2 = new int[(dG[25] ^ hi) ^ hi];
        iArr2[(dG[0] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr2[(dG[1] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr2[(dG[4] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr2[(dG[17] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr2[(dG[5] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr2[(dG[2] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr2[(dG[18] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr2[(dG[19] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr2[(dG[16] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr2[(dG[21] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr2[(dG[8] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr2[(dG[13] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr2[(dG[7] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr2[(dG[22] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr2[(dG[23] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr2[(dG[20] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr2[(dG[14] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr2[(dG[26] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr2[(dG[27] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr2[(dG[28] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr2[(dG[29] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr2[(dG[30] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr2[(dG[11] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr2[(dG[9] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr2[(dG[10] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr2[(dG[31] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr2[(dG[32] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr2[(dG[33] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr2[(dG[34] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr2[(dG[35] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr2[(dG[36] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr2[(dG[37] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr2[(dG[12] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr2[(dG[38] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        this.dE = iArr2;
        int[] iArr3 = new int[(dG[9] ^ hi) ^ hi];
        iArr3[(dG[0] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr3[(dG[1] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr3[(dG[4] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr3[(dG[17] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr3[(dG[5] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr3[(dG[2] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr3[(dG[18] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr3[(dG[19] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr3[(dG[16] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr3[(dG[21] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr3[(dG[8] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr3[(dG[13] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr3[(dG[7] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr3[(dG[22] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr3[(dG[23] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr3[(dG[20] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr3[(dG[14] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr3[(dG[26] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr3[(dG[27] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr3[(dG[28] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr3[(dG[29] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr3[(dG[30] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr3[(dG[11] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        this.dF = iArr3;
        int[] iArr4 = new int[(dG[36] ^ hi) ^ hi];
        iArr4[(dG[0] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr4[(dG[1] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr4[(dG[4] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr4[(dG[17] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr4[(dG[5] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr4[(dG[2] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr4[(dG[18] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr4[(dG[19] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr4[(dG[16] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr4[(dG[21] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr4[(dG[8] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr4[(dG[13] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr4[(dG[7] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr4[(dG[22] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr4[(dG[23] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr4[(dG[20] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr4[(dG[14] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr4[(dG[26] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr4[(dG[27] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr4[(dG[28] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr4[(dG[29] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr4[(dG[30] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr4[(dG[11] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr4[(dG[9] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr4[(dG[10] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr4[(dG[31] ^ hi) ^ hi] = (dG[1] ^ hi) ^ hi;
        iArr4[(dG[32] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr4[(dG[33] ^ hi) ^ hi] = (dG[0] ^ hi) ^ hi;
        iArr4[(dG[34] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr4[(dG[35] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        this.dH = iArr4;
        this.gx = (dG[0] ^ hi) ^ hi;
        this.f235aP = Y.b("\t\u0000\u001c\u00067");
        this.y = ((dG[6] ^ hi) ^ hi) == true ? (short) 1 : (short) 0;
        this.dK = Y.b("\u001b\u0010\u001a8\r\u0003\u00140");
        this.u = ((dG[6] ^ hi) ^ hi) == true ? (short) 1 : (short) 0;
        this.bC = Y.b("\u0000\u0014\u001a8\u001b\u0004\u00070");
        this.dZ = Y.b("\u0000\u0014\u001a8\u001c\u0017\u0007\u0000\u000b*");
        this.f318dE = Y.b("\u0006\u0012\u000f\t\u000f:");
        this.w = ((dG[6] ^ hi) ^ hi) == true ? (short) 1 : (short) 0;
        this.am = ((dG[0] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0;
        this.gM = (dG[0] ^ hi) ^ hi;
        this.gN = (dG[0] ^ hi) ^ hi;
        this.aV = (dG[0] ^ hi) ^ hi;
        this.f284l = null;
        this.hw = (dG[18] ^ hi) ^ hi;
    }

    @Override // nro.InterfaceC0078cx
    public final int s() {
        return (dG[10] ^ hi) ^ hi;
    }

    public final String d() {
        String string = new StringBuffer().append(this.Z[this.dt]).append(Y.b("C")).append(this.aQ / 100).append(Y.b("F")).append(this.aQ % 100).append(Y.b("M")).toString();
        String strA = string;
        if (string.length() > ((dG[9] ^ hi) ^ hi) && strA.indexOf(Y.b("\u000bỐ\u001eG")) >= 0) {
            strA = C0007ag.a(strA, Y.b("\u000bỐ\u001eG"), Y.b("\u000b"));
        }
        return strA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(boolean z) {
        cV cVVar = m206c().f287a;
        String str = cVVar.r[cVVar.bC];
        if (str != null && !str.equals("")) {
            if (str.startsWith(Y.b("K"))) {
                String strA = cV.a(str, Y.b("K"), "");
                cW cWVar = new cW((dG[2] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi, (dG[3] ^ hi) ^ hi, (dG[3] ^ hi) ^ hi, (dG[2] ^ hi) ^ hi, C0075cu.b.h[m206c().ht][(dG[4] ^ hi) ^ hi]);
                int i2 = (dG[3] ^ hi) ^ hi;
                cWVar.gq = i2;
                cWVar.gV = i2;
                cWVar.cR = C0075cu.b.h[m206c().ht][(dG[4] ^ hi) ^ hi];
                cWVar.hf = (dG[2] ^ hi) ^ hi;
                if (C0073cs.f361a == C0075cu.f383a) {
                    aE.a(strA, cWVar);
                }
            } else {
                C0075cu.b.e(str, (dG[0] ^ hi) ^ hi);
            }
        }
        C0075cu.dq = (dG[1] ^ hi) ^ hi;
        C0007ag.k(new StringBuffer().append(Y.b("<4=,\u0010E")).append((int) m206c().f287a.i).toString());
        if (m206c().f287a.i <= ((dG[4] ^ hi) ^ hi)) {
            m206c().bI = (dG[0] ^ hi) ^ hi;
        } else {
            m206c().bI = (dG[1] ^ hi) ^ hi;
        }
        C0075cu.m227a().x = null;
        if (cVVar.i == 0) {
            bX.br = (dG[0] ^ hi) ^ hi;
            bX.bh = (dG[0] ^ hi) ^ hi;
            C0075cu.m227a().w = null;
            C0075cu.dq = (dG[0] ^ hi) ^ hi;
            C0075cu.m227a().x = null;
            if (cVVar.bC < ((dG[5] ^ hi) ^ hi)) {
                cL.bf = (dG[0] ^ hi) ^ hi;
                C0075cu.gC = (dG[6] ^ hi) ^ hi;
            }
            if (cVVar.bC == ((dG[5] ^ hi) ^ hi)) {
                C0075cu.gC = (dG[1] ^ hi) ^ hi;
                cL.bf = (dG[1] ^ hi) ^ hi;
            }
            if (cVVar.bC >= ((dG[2] ^ hi) ^ hi)) {
                C0075cu.m227a().w = C0075cu.m227a().u;
            }
        }
        if (cVVar.i == ((dG[1] ^ hi) ^ hi)) {
            C0075cu.dq = (dG[1] ^ hi) ^ hi;
        }
        if (cVVar.i > 0) {
            C0075cu.m227a().w = C0075cu.m227a().u;
            C0075cu.m227a().x = C0075cu.m227a().L;
        }
        if (cVVar.i >= 0) {
            C0002ab.aS = (dG[1] ^ hi) ^ hi;
        } else {
            C0002ab.aS = (dG[0] ^ hi) ^ hi;
        }
        if (cVVar.i < ((dG[7] ^ hi) ^ hi)) {
            C0073cs.f345a.f70b = aM.p;
        } else {
            C0073cs.f345a.f70b = aM.n;
        }
        C0073cs.f345a.f89a[(dG[0] ^ hi) ^ hi] = C0073cs.f345a.f70b;
        if (f271o.f287a.i > ((dG[8] ^ hi) ^ hi)) {
            C0008ah.b(Y.b("\u000e\u0014\u0005\u0002"), Y.b("\t\u0014"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Object obj) {
        if (I.a != null || C0101x.G) {
            return;
        }
        if (obj instanceof cO) {
            this.f242e = (cO) obj;
            gt();
            this.f254m = null;
            this.f294a = null;
        } else if (obj instanceof cW) {
            m206c().f242e = null;
            m206c().gt();
            m206c().c = (cW) obj;
            m206c().f254m = null;
            m206c().f294a = null;
        } else if (obj instanceof C0059ce) {
            m206c().f242e = null;
            m206c().gt();
            m206c().f254m = (C0059ce) obj;
            m206c().f294a = null;
        } else if (obj instanceof cF) {
            m206c().f242e = null;
            m206c().gt();
            m206c().f254m = null;
            m206c().f294a = (cF) obj;
        }
        f285cp = (dG[1] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(C0059ce c0059ce) {
        if (this.gV < c0059ce.gV) {
            this.f275bU = (dG[1] ^ hi) ^ hi;
        } else {
            this.f275bU = (dG[6] ^ hi) ^ hi;
        }
        this.l = c0059ce;
        this.bc = (dG[1] ^ hi) ^ hi;
        if (this.cA) {
            this.ap = System.currentTimeMillis();
            this.gp = y();
        }
    }

    public final C0025ay c() {
        cV cVVar = f271o.f287a;
        if (cVVar != null && cVVar.i == 0 && cVVar.bC < ((dG[18] ^ hi) ^ hi)) {
            return null;
        }
        int size = C0023aw.w.size();
        int i2 = (dG[0] ^ hi) ^ hi;
        while (true) {
            int i3 = i2;
            if (i3 >= size) {
                return null;
            }
            C0025ay c0025ay = (C0025ay) C0023aw.w.elementAt(i3);
            if (C0005ae.f146s.size() >= size && !((C0005ae) C0005ae.f146s.elementAt(i3)).bf) {
                return null;
            }
            if (this.gV >= c0025ay.j && this.gV <= c0025ay.m && this.gq >= c0025ay.k && this.gq <= c0025ay.l && c0025ay.bA && !c0025ay.bz) {
                return c0025ay;
            }
            i2 = (byte) (i3 + ((dG[1] ^ hi) ^ hi));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean u() {
        if (C0023aw.o() && this.gq >= C0023aw.er - ((dG[39] ^ hi) ^ hi)) {
            return (dG[1] ^ hi) ^ hi;
        }
        if (this.bn || this.bq) {
            return (dG[0] ^ hi) ^ hi;
        }
        int size = C0023aw.w.size();
        int i2 = (dG[0] ^ hi) ^ hi;
        while (true) {
            int i3 = i2;
            if (i3 >= size) {
                return (dG[0] ^ hi) ^ hi;
            }
            C0025ay c0025ay = (C0025ay) C0023aw.w.elementAt(i3);
            if ((C0023aw.f175h == ((dG[40] ^ hi) ^ hi) || C0023aw.o()) && this.gq <= c0025ay.k + c0025ay.l && this.gV > c0025ay.j && this.gV < c0025ay.m) {
                return (!C0023aw.o() || this.al == 0) ? (dG[1] ^ hi) ^ hi : (dG[0] ^ hi) ^ hi;
            }
            if (this.gV >= c0025ay.j && this.gV <= c0025ay.m && this.gq >= c0025ay.k && this.gq <= c0025ay.l && !c0025ay.bA) {
                return (dG[1] ^ hi) ^ hi;
            }
            i2 = (byte) (i3 + ((dG[1] ^ hi) ^ hi));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean g(int i2) {
        return (i2 == ((dG[4] ^ hi) ^ hi) || i2 == ((dG[17] ^ hi) ^ hi) || i2 == ((dG[5] ^ hi) ^ hi) || i2 == ((dG[2] ^ hi) ^ hi) || i2 == ((dG[18] ^ hi) ^ hi) || i2 == ((dG[21] ^ hi) ^ hi) || i2 == ((dG[8] ^ hi) ^ hi) || i2 == ((dG[22] ^ hi) ^ hi) || i2 == ((dG[23] ^ hi) ^ hi) || i2 == ((dG[20] ^ hi) ^ hi) || i2 == ((dG[14] ^ hi) ^ hi) || i2 == ((dG[32] ^ hi) ^ hi) || i2 == ((dG[33] ^ hi) ^ hi) || i2 == ((dG[34] ^ hi) ^ hi) || i2 == ((dG[35] ^ hi) ^ hi)) ? (dG[1] ^ hi) ^ hi : (dG[0] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gp() {
        if (this.cA && (this.bM || this.bq)) {
            C0075cu.m227a().iT = (dG[0] ^ hi) ^ hi;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.cA && jCurrentTimeMillis - this.f258d.af < this.f258d.eh) {
            this.f258d.bu = (dG[1] ^ hi) ^ hi;
            return;
        }
        if (this.f258d.a.S == ((dG[8] ^ hi) ^ hi)) {
            e((dG[0] ^ hi) ^ hi);
        }
        if (this.f258d.a.S == ((dG[13] ^ hi) ^ hi)) {
            e((dG[1] ^ hi) ^ hi);
        }
    }

    public void gq() {
        if (h(this.gD)) {
            this.gx += (dG[1] ^ hi) ^ hi;
            if (this.gx <= ((dG[127] ^ hi) ^ hi)) {
                return;
            }
        }
        this.gx = (dG[0] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean v() {
        return (this.f258d == null || !this.f258d.a.k()) ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cD() {
        cB.bZ();
        C0073cs.cC();
        this.f232a = null;
        this.f276dF += (dG[1] ^ hi) ^ hi;
        this.gV += (this.bF - this.gV) / ((dG[5] ^ hi) ^ hi);
        if (this.f276dF > ((dG[19] ^ hi) ^ hi)) {
            this.gq += (this.dD - this.gq) / ((dG[5] ^ hi) ^ hi);
        } else {
            this.gq += this.f276dF - ((dG[8] ^ hi) ^ hi);
        }
        if (C0007ag.j(this.bF - this.gV) < ((dG[5] ^ hi) ^ hi) && C0007ag.j(this.dD - this.gq) < ((dG[8] ^ hi) ^ hi)) {
            this.gV = this.bF;
            this.gq = this.dD;
            this.hw = (dG[1] ^ hi) ^ hi;
            this.dD = (dG[0] ^ hi) ^ hi;
            ca = (dG[0] ^ hi) ^ hi;
            C0014an.a().dJ();
        }
        this.gE = (dG[9] ^ hi) ^ hi;
    }

    public void gr() {
        for (int i2 = (dG[0] ^ hi) ^ hi; i2 < this.P.size(); i2++) {
            ((C0069co) this.P.elementAt(i2)).he();
        }
    }

    public void m(int i2) {
        if (I.a != null || C0101x.G) {
            return;
        }
        if (i2 == 0) {
            gt();
            this.f254m = null;
            this.f294a = null;
            return;
        }
        if (i2 == ((dG[1] ^ hi) ^ hi)) {
            this.f242e = null;
            this.f254m = null;
            this.f294a = null;
        } else if (i2 == ((dG[4] ^ hi) ^ hi)) {
            this.f242e = null;
            gt();
            this.f294a = null;
        } else if (i2 == ((dG[17] ^ hi) ^ hi)) {
            this.f242e = null;
            gt();
            this.f254m = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean w() {
        return (this.bO || this.f258d == null || !(this.f258d.a.S == ((dG[8] ^ hi) ^ hi) || this.f258d.a.S == ((dG[13] ^ hi) ^ hi))) ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c(C0059ce c0059ce) {
        return (c0059ce.hw == ((dG[20] ^ hi) ^ hi) || c0059ce.cF || C0075cu.iR > c0059ce.gV || c0059ce.gV > C0075cu.iR + C0073cs.cl || C0075cu.iW + ((dG[8] ^ hi) ^ hi) > c0059ce.gq || c0059ce.gq > C0075cu.iW + C0075cu.bD) ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi;
    }

    public int z() {
        int i2;
        int i3 = (dG[122] ^ hi) ^ hi;
        try {
            i2 = !this.cA ? (dG[122] ^ hi) ^ hi : (m206c().a(m206c().f240a.a[(dG[5] ^ hi) ^ hi]).eg * ((dG[8] ^ hi) ^ hi)) + ((dG[70] ^ hi) ^ hi);
        } catch (Exception e2) {
            i2 = (dG[122] ^ hi) ^ hi;
        }
        return i2;
    }

    public final void e(int i2, int i3, int i4) {
        this.f303bC = i2;
        this.bH = i3;
        this.bB = (dG[8] ^ hi) ^ hi;
    }

    public void dc() {
        this.hw = (dG[18] ^ hi) ^ hi;
        this.dD = (dG[0] ^ hi) ^ hi;
        this.dA = (dG[0] ^ hi) ^ hi;
        this.dy = (dG[0] ^ hi) ^ hi;
        int i2 = (dG[0] ^ hi) ^ hi;
        this.bF = i2;
        this.f276dF = i2;
    }

    public final void gs() {
        gC();
        gI();
        gx();
    }

    public int A() {
        int i2;
        int i3 = (dG[79] ^ hi) ^ hi;
        try {
            i2 = !this.cA ? (dG[79] ^ hi) ^ hi : (m206c().a(m206c().f240a.a[(dG[19] ^ hi) ^ hi]).eg * ((dG[2] ^ hi) ^ hi)) + ((dG[8] ^ hi) ^ hi);
        } catch (Exception e2) {
            i2 = (dG[79] ^ hi) ^ hi;
        }
        return i2;
    }

    @Override // nro.InterfaceC0078cx
    public final void cj() {
    }

    public void gt() {
        if (!this.cA || this.c == null) {
            return;
        }
        if (!C0073cs.f350a.aJ) {
            e = null;
        }
        this.c = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(byte b) {
        if (N.ad) {
            return;
        }
        this.ct = (dG[0] ^ hi) ^ hi;
        if (b == ((dG[5] ^ hi) ^ hi) || b == ((dG[2] ^ hi) ^ hi)) {
            if (this.cA) {
                C0014an.a().h(b);
            }
            C0068cn.a(new C0069co((dG[25] ^ hi) ^ hi, this.gV, this.gq + ((dG[7] ^ hi) ^ hi), (dG[4] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi, (dG[6] ^ hi) ^ hi));
        }
        if (b == ((dG[18] ^ hi) ^ hi)) {
            C0068cn.a(new C0069co((dG[71] ^ hi) ^ hi, this.gV, this.gq + ((dG[7] ^ hi) ^ hi), (dG[4] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi, (dG[6] ^ hi) ^ hi));
        }
        if (this.cA) {
            C0073cs.f345a.ck();
            cs = (dG[1] ^ hi) ^ hi;
        }
        this.f316cJ = (dG[1] ^ hi) ^ hi;
        if (b == ((dG[1] ^ hi) ^ hi)) {
            this.bm = (dG[0] ^ hi) ^ hi;
        } else {
            this.bm = (dG[1] ^ hi) ^ hi;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gu() {
        this.aN = this.ar;
        this.aF = this.aE;
        this.hw = (dG[1] ^ hi) ^ hi;
        int i2 = (dG[0] ^ hi) ^ hi;
        this.dD = i2;
        this.bF = i2;
        this.f276dF = i2;
        C0011ak.a((dG[107] ^ hi) ^ hi, this, (dG[4] ^ hi) ^ hi);
        C0075cu.m227a().y = null;
        C0075cu.dq = (dG[1] ^ hi) ^ hi;
    }

    public int B() {
        int i2;
        int i3 = (dG[13] ^ hi) ^ hi;
        try {
            i2 = !this.cA ? (dG[13] ^ hi) ^ hi : m206c().a(m206c().f240a.a[(dG[18] ^ hi) ^ hi]).eg + ((dG[5] ^ hi) ^ hi);
        } catch (Exception e2) {
            i2 = (dG[13] ^ hi) ^ hi;
        }
        return i2;
    }

    public int C() {
        return (dG[5] ^ hi) ^ hi;
    }

    public final void a(String str, short s, short s2, short s3) {
        this.C = s;
        this.eH = str;
        this.E = s2;
        this.D = s3;
        C0007ag.k(new StringBuffer().append(Y.b("\u001b\u0016SG")).append((int) s3).append(Y.b("H\u0018\u000f\u001fUE")).append((int) s2).toString());
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.aJ = jCurrentTimeMillis;
        this.aD = jCurrentTimeMillis;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gv() {
        this.bR = (dG[0] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gw() {
        if (this.hD != 0) {
            this.hD = (dG[0] ^ hi) ^ hi;
        }
        if (this.bc) {
            this.bc = (dG[0] ^ hi) ^ hi;
        }
        if (this.aT) {
            this.aT = (dG[0] ^ hi) ^ hi;
        }
        this.f267b = null;
        this.l = null;
        this.f249f = null;
        this.bR = (dG[0] ^ hi) ^ hi;
        this.cz = (dG[0] ^ hi) ^ hi;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public int m195m(int i2) {
        for (int i3 = (dG[0] ^ hi) ^ hi; i3 < o.length; i3++) {
            if (o[i3][(dG[0] ^ hi) ^ hi] == i2) {
                return o[i3][(this.gx / ((dG[5] ^ hi) ^ hi)) % o[i3].length];
            }
        }
        return i2;
    }

    public void cM() {
        int i2;
        if (this.hw == ((dG[23] ^ hi) ^ hi) || this.hw == ((dG[2] ^ hi) ^ hi)) {
            return;
        }
        if (this.f238b != null && ((this.f254m != null && b(this.f254m) && this.f254m.hw == ((dG[23] ^ hi) ^ hi)) || (this.f242e != null && this.f242e.jL == 0))) {
            if (!this.cA) {
                if ((C0023aw.g(this.gV, this.gq) & ((dG[4] ^ hi) ^ hi)) == ((dG[4] ^ hi) ^ hi)) {
                    this.hw = (dG[1] ^ hi) ^ hi;
                } else {
                    this.hw = (dG[18] ^ hi) ^ hi;
                }
                this.dD = (dG[0] ^ hi) ^ hi;
            }
            this.cE = (dG[0] ^ hi) ^ hi;
            this.f238b = null;
            this.f278c = null;
            this.f257c = null;
            this.f297f = null;
            this.f286e = null;
            int i3 = (dG[0] ^ hi) ^ hi;
            this.hx = i3;
            this.gs = i3;
            this.gn = i3;
            this.f242e = null;
            this.f254m = null;
            this.f296a = null;
            this.f232a = null;
            this.f256a = null;
            if ((C0023aw.g(this.gV, this.gq) & ((dG[4] ^ hi) ^ hi)) != ((dG[4] ^ hi) ^ hi)) {
                this.dg = (dG[2] ^ hi) ^ hi;
            }
        }
        if (this.f238b != null && this.f256a == null && a() != null && this.cE >= a().length) {
            if (!this.cA) {
                if ((C0023aw.g(this.gV, this.gq) & ((dG[4] ^ hi) ^ hi)) == ((dG[4] ^ hi) ^ hi)) {
                    this.hw = (dG[1] ^ hi) ^ hi;
                } else {
                    this.hw = (dG[18] ^ hi) ^ hi;
                }
                this.dD = (dG[0] ^ hi) ^ hi;
            }
            this.cE = (dG[0] ^ hi) ^ hi;
            this.f238b = null;
            this.f278c = null;
            this.f257c = null;
            this.f297f = null;
            this.f286e = null;
            int i4 = (dG[0] ^ hi) ^ hi;
            this.hx = i4;
            this.gs = i4;
            this.gn = i4;
            this.f256a = null;
            if ((C0023aw.g(this.gV, this.gq) & ((dG[4] ^ hi) ^ hi)) != ((dG[4] ^ hi) ^ hi)) {
                this.dg = (dG[2] ^ hi) ^ hi;
            }
        }
        C0017aq[] c0017aqArrA = a();
        if (c0017aqArrA == null || this.cE < 0 || this.cE > c0017aqArrA.length - ((dG[1] ^ hi) ^ hi)) {
            return;
        }
        if (c0017aqArrA[this.cE].bH != 0) {
            this.f286e = C0075cu.f364a[c0017aqArrA[this.cE].bH - ((dG[1] ^ hi) ^ hi)];
            int i5 = (dG[0] ^ hi) ^ hi;
            this.gl = i5;
            this.hz = i5;
            this.gn = i5;
        }
        if (c0017aqArrA[this.cE].bD != 0) {
            this.f297f = C0075cu.f364a[c0017aqArrA[this.cE].bD - ((dG[1] ^ hi) ^ hi)];
            int i6 = (dG[0] ^ hi) ^ hi;
            this.gS = i6;
            this.hI = i6;
            this.gs = i6;
        }
        if (c0017aqArrA[this.cE].cJ != 0) {
            this.f257c = C0075cu.f364a[c0017aqArrA[this.cE].cJ - ((dG[1] ^ hi) ^ hi)];
            int i7 = (dG[0] ^ hi) ^ hi;
            this.gX = i7;
            this.hB = i7;
            this.hx = i7;
        }
        int i8 = this.cE;
        if (c0017aqArrA != null && c0017aqArrA[i8] != null && i8 >= 0 && i8 <= c0017aqArrA.length - ((dG[1] ^ hi) ^ hi) && c0017aqArrA[i8].dn != 0) {
            int i9 = c0017aqArrA[i8].dn;
            if (i9 >= ((dG[24] ^ hi) ^ hi)) {
                InterfaceC0078cx interfaceC0078cx = this.f242e == null ? this.f254m : this.f242e;
                InterfaceC0078cx interfaceC0078cx2 = interfaceC0078cx;
                if (interfaceC0078cx != null) {
                    if (C0007ag.j(interfaceC0078cx2.mo203t() - this.gV) > C0007ag.j(interfaceC0078cx2.mo200u() - this.gq) * ((dG[5] ^ hi) ^ hi)) {
                        i2 = (dG[0] ^ hi) ^ hi;
                    } else {
                        i2 = interfaceC0078cx2.mo200u() < this.gq ? (dG[45] ^ hi) ^ hi : (dG[17] ^ hi) ^ hi;
                        if ((interfaceC0078cx2 instanceof C0030bc) && ((C0030bc) interfaceC0078cx2).bj) {
                            i2 = (dG[59] ^ hi) ^ hi;
                        }
                    }
                    this.a = new aV(this, i9 - ((dG[24] ^ hi) ^ hi), this.f278c, this.gV + ((c0017aqArrA[i8].bV - ((dG[8] ^ hi) ^ hi)) * this.f275bU), this.gq + c0017aqArrA[i8].f169do + i2);
                    if (this.f258d != null && (this.f258d.a.S == ((dG[1] ^ hi) ^ hi) || this.f258d.a.S == ((dG[17] ^ hi) ^ hi) || this.f258d.a.S == ((dG[2] ^ hi) ^ hi) || this.f258d.a.S == ((dG[13] ^ hi) ^ hi))) {
                        aY.a();
                    }
                } else if (this.cD || this.bO) {
                    gL();
                }
            } else {
                this.f256a = new C0052by(this, C0075cu.f375a[i9 - ((dG[1] ^ hi) ^ hi)]);
                this.f256a.bC = (dG[8] ^ hi) ^ hi;
                this.f256a.bH = this.gV + c0017aqArrA[i8].bV;
                this.f256a.bB = this.gq + c0017aqArrA[i8].f169do;
            }
        }
        if ((this.f242e != null || ((!this.cA && this.f254m != null) || (this.cA && this.f254m != null && ((b(this.f254m) || m202B()) && this.f256a == null && this.a == null)))) && this.cE == c0017aqArrA.length - ((dG[1] ^ hi) ^ hi)) {
            gK();
        }
        if (this.cA) {
            return;
        }
        InterfaceC0078cx interfaceC0078cx3 = null;
        if (this.f242e != null) {
            interfaceC0078cx3 = this.f242e;
        } else if (this.f254m != null) {
            interfaceC0078cx3 = this.f254m;
        }
        if (interfaceC0078cx3 != null) {
            if (C0007ag.j(interfaceC0078cx3.mo203t() - this.gV) < ((dG[8] ^ hi) ^ hi)) {
                if (interfaceC0078cx3.mo203t() > this.gV) {
                    this.gV -= (dG[8] ^ hi) ^ hi;
                } else {
                    this.gV += (dG[8] ^ hi) ^ hi;
                }
            }
            if (interfaceC0078cx3.mo203t() > this.gV) {
                this.f275bU = (dG[1] ^ hi) ^ hi;
            } else {
                this.f275bU = (dG[6] ^ hi) ^ hi;
            }
        }
    }

    public final void gx() {
        if (this.ht == 0) {
            this.cv = (dG[99] ^ hi) ^ hi;
        } else if (this.ht == ((dG[1] ^ hi) ^ hi)) {
            this.cv = (dG[54] ^ hi) ^ hi;
        } else if (this.ht == ((dG[4] ^ hi) ^ hi)) {
            this.cv = (dG[99] ^ hi) ^ hi;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean h(int i2) {
        for (int i3 = (dG[0] ^ hi) ^ hi; i3 < o.length; i3++) {
            if (o[i3][(dG[0] ^ hi) ^ hi] == i2) {
                return (dG[1] ^ hi) ^ hi;
            }
        }
        return (dG[0] ^ hi) ^ hi;
    }

    public int D() {
        int i2;
        int i3 = (dG[21] ^ hi) ^ hi;
        try {
            if (this.cA) {
                i2 = (m206c().a(m206c().f240a.a[(dG[4] ^ hi) ^ hi]).eg + ((dG[4] ^ hi) ^ hi)) * (j((dG[153] ^ hi) ^ hi) ? (dG[4] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi);
            } else {
                i2 = (dG[21] ^ hi) ^ hi;
            }
        } catch (Exception e2) {
            i2 = (dG[21] ^ hi) ^ hi;
        }
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean x() {
        return (this.f242e != null || (this.f254m != null && b(this.f254m))) ? (dG[1] ^ hi) ^ hi : (dG[0] ^ hi) ^ hi;
    }

    public final void b(aA aAVar, int i2, int i3, int i4) {
        C0003ac c0003ac = C0075cu.f371a[this.gD];
        C0020at.b(aAVar, c0003ac.a[f243b[(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].q, ((i2 + f243b[(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi][(dG[1] ^ hi) ^ hi]) + c0003ac.a[f243b[(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].M) - ((dG[17] ^ hi) ^ hi), i3 + ((dG[17] ^ hi) ^ hi), i4, (dG[128] ^ hi) ^ hi);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gy() {
        this.f316cJ = (dG[0] ^ hi) ^ hi;
        cs = (dG[0] ^ hi) ^ hi;
        this.ct = (dG[0] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gz() {
        this.f281cn = (dG[0] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void da() {
        this.hK += (dG[1] ^ hi) ^ hi;
        if (this.hK > this.n.length - ((dG[1] ^ hi) ^ hi)) {
            this.hK = (dG[0] ^ hi) ^ hi;
        }
        this.hc += (dG[1] ^ hi) ^ hi;
        if (this.hc > ((dG[51] ^ hi) ^ hi)) {
            this.hc = (dG[0] ^ hi) ^ hi;
        }
        if (this.f290cv && !this.cy) {
            this.gY = this.gq;
            if (this.gU == 0) {
                if (this.hu - this.gV >= this.hG) {
                    this.hu -= this.hG;
                    return;
                }
                this.hu = this.gV;
                this.cy = (dG[1] ^ hi) ^ hi;
                this.bX = (dG[0] ^ hi) ^ hi;
                return;
            }
            if (this.gU == ((dG[4] ^ hi) ^ hi)) {
                if (this.gV - this.hu >= this.hG) {
                    this.hu += this.hG;
                    return;
                }
                this.hu = this.gV;
                this.cy = (dG[1] ^ hi) ^ hi;
                this.bX = (dG[0] ^ hi) ^ hi;
                return;
            }
            return;
        }
        if (!this.cy) {
            if (!this.bX) {
                if (this.f290cv && this.cy && this.bX) {
                    return;
                }
                this.hu = C0075cu.iR - ((dG[24] ^ hi) ^ hi);
                this.gY = C0075cu.iW - ((dG[24] ^ hi) ^ hi);
                return;
            }
            if (this.gU == 0) {
                if (this.hu > C0075cu.iR - ((dG[24] ^ hi) ^ hi)) {
                    this.hu -= (dG[29] ^ hi) ^ hi;
                    return;
                }
                this.f290cv = (dG[0] ^ hi) ^ hi;
                this.cy = (dG[0] ^ hi) ^ hi;
                this.bX = (dG[0] ^ hi) ^ hi;
                return;
            }
            if (this.gU == ((dG[4] ^ hi) ^ hi)) {
                if (this.hu < C0075cu.iR + C0073cs.cl + ((dG[70] ^ hi) ^ hi)) {
                    this.hu += (dG[29] ^ hi) ^ hi;
                    return;
                }
                this.f290cv = (dG[0] ^ hi) ^ hi;
                this.cy = (dG[0] ^ hi) ^ hi;
                this.bX = (dG[0] ^ hi) ^ hi;
                return;
            }
            return;
        }
        if ((this.hw == ((dG[23] ^ hi) ^ hi) || this.gk - this.gq < ((dG[10] ^ hi) ^ hi)) && this.gk - this.gq < ((dG[10] ^ hi) ^ hi) && !this.bX) {
            this.f290cv = (dG[0] ^ hi) ^ hi;
            this.cy = (dG[0] ^ hi) ^ hi;
            this.bX = (dG[1] ^ hi) ^ hi;
            this.gr = (dG[0] ^ hi) ^ hi;
        }
        if (this.f276dF % ((dG[20] ^ hi) ^ hi) < ((dG[2] ^ hi) ^ hi)) {
            this.gE = (dG[0] ^ hi) ^ hi;
        } else {
            this.gE = (dG[1] ^ hi) ^ hi;
        }
        this.gU = this.f275bU;
        cH();
        if (this.gU < 0) {
            this.gU = (dG[0] ^ hi) ^ hi;
            this.hM = (dG[87] ^ hi) ^ hi;
        } else if (this.gU == ((dG[1] ^ hi) ^ hi)) {
            this.gU = (dG[4] ^ hi) ^ hi;
            this.hM = (dG[88] ^ hi) ^ hi;
            if (this.cl) {
                this.hM = (dG[89] ^ hi) ^ hi;
            }
        }
        if (a() != null) {
            this.hk = (dG[90] ^ hi) ^ hi;
        } else {
            this.hk = (dG[86] ^ hi) ^ hi;
        }
        this.gY = this.gq;
        this.hu = this.gV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gA() {
        if (this.bc) {
            this.bc = (dG[0] ^ hi) ^ hi;
            this.l = null;
            this.f249f = null;
        } else {
            this.hD = (dG[0] ^ hi) ^ hi;
            this.l = null;
            this.f249f = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y, reason: collision with other method in class */
    public final boolean m196y() {
        if (this.gV >= C0075cu.iR && this.gV <= C0075cu.iR + C0075cu.bF) {
            return (dG[0] ^ hi) ^ hi;
        }
        return (dG[1] ^ hi) ^ hi;
    }

    public final void gB() {
        try {
            cT cTVar = new cT(Y.b("\u0001\u0001\u000b\n\u001b"));
            for (int i2 = (dG[0] ^ hi) ^ hi; i2 < this.f265b.length; i2++) {
                cE cEVar = this.f265b[i2];
                if (cEVar != null && cEVar.a.bh && !cEVar.bl) {
                    cTVar.addElement(cEVar);
                }
            }
            for (int i3 = (dG[0] ^ hi) ^ hi; i3 < cTVar.size(); i3++) {
                cE cEVar2 = (cE) cTVar.elementAt(i3);
                if (cEVar2 != null) {
                    for (int i4 = i3 + ((dG[1] ^ hi) ^ hi); i4 < cTVar.size(); i4++) {
                        cE cEVar3 = (cE) cTVar.elementAt(i4);
                        if (cEVar3 != null && cEVar2.a.equals(cEVar3.a) && cEVar2.bg == cEVar3.bg) {
                            cEVar2.jw += cEVar3.jw;
                            this.f265b[cEVar3.di] = null;
                            cTVar.setElementAt(null, i4);
                        }
                    }
                }
            }
            for (int i5 = (dG[0] ^ hi) ^ hi; i5 < this.f265b.length; i5++) {
                if (this.f265b[i5] != null) {
                    for (int i6 = (dG[0] ^ hi) ^ hi; i6 <= i5; i6++) {
                        if (this.f265b[i6] == null) {
                            this.f265b[i6] = this.f265b[i5];
                            this.f265b[i6].di = i6;
                            this.f265b[i5] = null;
                            break;
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            C0007ag.k(Y.b("+\u001d\u000f\u0015F\u0007\u001d\u0017;\u001a\u001c\u0013@L"));
        }
    }

    public final void d(aA aAVar, int i2, int i3) {
        int i4 = (((int) (((long) (((int) this.aN) * ((dG[24] ^ hi) ^ hi))) / this.ar)) / ((dG[8] ^ hi) ^ hi)) - ((dG[1] ^ hi) ^ hi);
        int i5 = i4;
        if (i4 < 0) {
            i5 = (dG[0] ^ hi) ^ hi;
        }
        if (i5 > ((dG[21] ^ hi) ^ hi)) {
            i5 = (dG[21] ^ hi) ^ hi;
        }
        if (!this.cA) {
            aAVar.b(cO.bc, (dG[0] ^ hi) ^ hi, ((dG[18] ^ hi) ^ hi) * (((dG[21] ^ hi) ^ hi) - i5), (dG[21] ^ hi) ^ hi, (dG[18] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi, i2, (i3 - C0026az.f177F.k()) - ((dG[18] ^ hi) ^ hi), (dG[17] ^ hi) ^ hi);
        }
        if (this.al == 0) {
            if (m206c().f251at == 0 || this.f251at == 0) {
                return;
            }
            if (this.f251at != ((dG[16] ^ hi) ^ hi) && m206c().f251at != ((dG[16] ^ hi) ^ hi) && this.f251at == m206c().f251at) {
                return;
            }
        }
        this.gP = ((int) (((this.aN * 100) / this.ar) * ((long) this.hm))) / ((dG[24] ^ hi) ^ hi);
        int i6 = (int) ((this.aN * 100) / this.ar);
        if (i6 < ((dG[36] ^ hi) ^ hi)) {
            this.U = C0075cu.f394aD;
        } else if (i6 < ((dG[54] ^ hi) ^ hi)) {
            this.U = C0075cu.av;
        } else {
            this.U = C0075cu.am;
        }
        int iA = aA.a(C0075cu.au);
        int iD = aA.d(C0075cu.au);
        int i7 = (iA * i6) / ((dG[24] ^ hi) ^ hi);
        aAVar.a(C0075cu.au, i2 - (iA >> ((dG[1] ^ hi) ^ hi)), i3 - ((dG[1] ^ hi) ^ hi), (dG[29] ^ hi) ^ hi);
        if (this.gP >= ((dG[2] ^ hi) ^ hi) || C0073cs.ih % ((dG[18] ^ hi) ^ hi) < ((dG[17] ^ hi) ^ hi)) {
            aAVar.b(this.U, (dG[0] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi, i7, iD, (dG[0] ^ hi) ^ hi, i2 - (iA >> ((dG[1] ^ hi) ^ hi)), i3 - ((dG[1] ^ hi) ^ hi), (dG[29] ^ hi) ^ hi);
        }
    }

    public void di() {
        int i2 = (dG[1] ^ hi) ^ hi;
        for (int i3 = (dG[0] ^ hi) ^ hi; i3 < ((dG[43] ^ hi) ^ hi); i3 += 24) {
            if ((C0023aw.g(this.gV, this.gq + i3) & ((dG[4] ^ hi) ^ hi)) == ((dG[4] ^ hi) ^ hi) || this.gq + i3 > (C0023aw.bH * C0023aw.U) - ((dG[10] ^ hi) ^ hi)) {
                i2 = (dG[0] ^ hi) ^ hi;
                break;
            }
        }
        if (i2 != 0) {
            this.dg = (dG[44] ^ hi) ^ hi;
        }
    }

    public final void e(short s) {
        int i2 = (dG[6] ^ hi) ^ hi;
        int i3 = (dG[6] ^ hi) ^ hi;
        if (this.f242e != null) {
            i2 = (short) this.f242e.f205do;
            i3 = (short) this.f242e.dq;
        }
        if (this.f254m != null && !this.f254m.bW && !this.f254m.cL) {
            i2 = (short) this.f254m.gV;
            i3 = (short) this.f254m.gq;
        }
        C0014an.a().a((byte) s, (byte) this.f275bU, i2 == true ? (short) 1 : (short) 0, i3 == true ? (short) 1 : (short) 0);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final C0059ce m197b() {
        C0059ce c0059ce = new C0059ce();
        c0059ce.hf = this.hf;
        c0059ce.gV = this.gV;
        c0059ce.gq = this.gq;
        c0059ce.f275bU = this.f275bU;
        if (this.f279c != null) {
            c0059ce.f279c = new cE[this.f279c.length];
            for (int i2 = (dG[0] ^ hi) ^ hi; i2 < this.f279c.length; i2++) {
                if (this.f279c[i2] == null) {
                    c0059ce.f279c[i2] = null;
                } else {
                    cE[] cEVarArr = c0059ce.f279c;
                    cE cEVar = this.f279c[i2];
                    cE cEVar2 = new cE();
                    cEVar2.a = cEVar.a;
                    if (cEVar.ah != null) {
                        cEVar2.ah = new cT(Y.b("\u0001\u0001\u000b\nF\n\u0002\u001b\u0001\u001a\u0000\u0014"));
                        for (int i3 = (dG[0] ^ hi) ^ hi; i3 < cEVar.ah.size(); i3++) {
                            cG cGVar = new cG();
                            cGVar.a = ((cG) cEVar.ah.elementAt(i3)).a;
                            cGVar.bC = ((cG) cEVar.ah.elementAt(i3)).bC;
                            cEVar2.ah.addElement(cGVar);
                        }
                    }
                    cEVar2.bF = cEVar.bF;
                    cEVar2.bD = cEVar.bD;
                    cEVar2.di = cEVar.di;
                    cEVar2.jw = cEVar.jw;
                    cEVar2.bg = cEVar.bg;
                    cEVar2.bV = cEVar.bV;
                    cEVar2.f197do = cEVar.f197do;
                    cEVar2.dq = cEVar.dq;
                    cEVar2.dO = cEVar.dO;
                    cEVar2.dP = cEVar.dP;
                    cEVar2.dJ = cEVar.dJ;
                    cEVar2.dM = cEVar.dM;
                    cEVar2.dN = cEVar.dN;
                    cEVar2.bl = cEVar.bl;
                    cEVarArr[i2] = cEVar2;
                }
            }
        }
        return c0059ce;
    }

    public final int E() {
        return this.gF + this.cQ;
    }

    public void s(aA aAVar) {
        if (D.N) {
            return;
        }
        for (int i2 = (dG[0] ^ hi) ^ hi; i2 < this.P.size(); i2++) {
            C0069co c0069co = (C0069co) this.P.elementAt(i2);
            if (c0069co.bC >= ((dG[119] ^ hi) ^ hi)) {
                c0069co.af(aAVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cw() {
        int i2;
        int i3 = (this.f244ar != ((dG[1] ^ hi) ^ hi) || this.cA) ? (dG[1] ^ hi) ^ hi : (dG[4] ^ hi) ^ hi;
        gM();
        if (this.hw != ((dG[14] ^ hi) ^ hi) && (C0023aw.a(this.gV, (this.gq - this.eL) + ((dG[10] ^ hi) ^ hi), (dG[62] ^ hi) ^ hi) || this.gq < 0)) {
            if (this.gq - this.eL < 0) {
                this.gq = this.eL;
            }
            this.gE = (dG[19] ^ hi) ^ hi;
            this.hw = (dG[5] ^ hi) ^ hi;
            this.dA = (dG[0] ^ hi) ^ hi;
            this.bF = (dG[0] ^ hi) ^ hi;
            this.f232a = null;
            return;
        }
        int i4 = this.gq;
        int i5 = this.gD;
        if (f313k.length <= 0) {
            i2 = (dG[0] ^ hi) ^ hi;
            break;
        }
        int i6 = (dG[0] ^ hi) ^ hi;
        while (true) {
            if (i6 >= f313k.length) {
                i2 = (dG[0] ^ hi) ^ hi;
                break;
            } else {
                if (f313k[i6] == i5) {
                    i2 = (dG[1] ^ hi) ^ hi;
                    break;
                }
                i6++;
            }
        }
        if (i2 != 0) {
            if (C0073cs.ih % ((dG[17] ^ hi) ^ hi) == 0) {
                this.f276dF += (dG[1] ^ hi) ^ hi;
            }
            if (this.f276dF > ((dG[5] ^ hi) ^ hi)) {
                this.f276dF = (dG[0] ^ hi) ^ hi;
            }
            this.gE = this.f276dF + ((dG[4] ^ hi) ^ hi);
        } else {
            this.f276dF += (dG[1] ^ hi) ^ hi;
            if (this.f276dF >= ((dG[21] ^ hi) ^ hi)) {
                this.f276dF = (dG[0] ^ hi) ^ hi;
                if (!this.cA) {
                    int i7 = (dG[0] ^ hi) ^ hi;
                    this.dy = i7;
                    this.dA = i7;
                }
                this.f321bQ = (dG[0] ^ hi) ^ hi;
            }
            this.gE = (dG[16] ^ hi) ^ hi;
            if (C0007ag.j(this.dA) <= ((dG[5] ^ hi) ^ hi) && this.cA) {
                if (this.f232a != null) {
                    int iM201h = m201h(this.gV - this.f232a.bC);
                    int iM201h2 = m201h(this.gq - this.f232a.bH);
                    if (iM201h > iM201h2 * ((dG[8] ^ hi) ^ hi)) {
                        this.gE = (dG[16] ^ hi) ^ hi;
                    } else if (iM201h <= iM201h2 || iM201h <= ((dG[39] ^ hi) ^ hi) || iM201h2 <= ((dG[12] ^ hi) ^ hi)) {
                        this.gE = (dG[19] ^ hi) ^ hi;
                    } else {
                        this.gE = (dG[16] ^ hi) ^ hi;
                    }
                } else {
                    if (this.dy < 0) {
                        this.dy = (dG[0] ^ hi) ^ hi;
                    }
                    if (this.dy > ((dG[14] ^ hi) ^ hi)) {
                        this.dy = (dG[14] ^ hi) ^ hi;
                    }
                    this.gE = (dG[19] ^ hi) ^ hi;
                }
            }
            if (!this.cA) {
                if (m201h(this.dA) < ((dG[4] ^ hi) ^ hi)) {
                    this.dA = (this.f275bU << ((dG[1] ^ hi) ^ hi)) * i3;
                }
                if (this.dy != 0) {
                    this.gE = (dG[19] ^ hi) ^ hi;
                }
                if (m201h(this.dA) <= ((dG[4] ^ hi) ^ hi)) {
                    this.bF += (dG[1] ^ hi) ^ hi;
                    if (this.bF > ((dG[12] ^ hi) ^ hi)) {
                        this.hw = (dG[5] ^ hi) ^ hi;
                        this.dA = (dG[0] ^ hi) ^ hi;
                        this.dy = (dG[0] ^ hi) ^ hi;
                    }
                }
            }
        }
        if (this.f275bU == ((dG[1] ^ hi) ^ hi)) {
            if (C0023aw.a(this.gV + this.fl, this.gq - ((dG[1] ^ hi) ^ hi), (dG[5] ^ hi) ^ hi)) {
                this.dA = (dG[0] ^ hi) ^ hi;
                this.gV = C0023aw.k(this.gV + this.fl) - this.fl;
                if (this.dy == 0) {
                    this.f232a = null;
                }
            }
        } else if (C0023aw.a((this.gV - this.fl) - ((dG[1] ^ hi) ^ hi), this.gq - ((dG[1] ^ hi) ^ hi), (dG[16] ^ hi) ^ hi)) {
            this.dA = (dG[0] ^ hi) ^ hi;
            this.gV = C0023aw.k((this.gV - this.fl) - ((dG[1] ^ hi) ^ hi)) + C0023aw.U + this.fl;
            if (this.dy == 0) {
                this.f232a = null;
            }
        }
        this.gV += this.dA * i3;
        this.gq += this.dy * i3;
        if (!this.cy && i4 - this.gq == 0) {
            this.hj += (dG[1] ^ hi) ^ hi;
            this.he += (dG[1] ^ hi) ^ hi;
            this.hO += !this.bS ? (dG[1] ^ hi) ^ hi : (dG[6] ^ hi) ^ hi;
            if (this.he == ((dG[8] ^ hi) ^ hi)) {
                this.he = (dG[0] ^ hi) ^ hi;
                this.bS = !this.bS ? (dG[1] ^ hi) ^ hi : (dG[0] ^ hi) ^ hi;
            }
            if (this.hj > ((dG[29] ^ hi) ^ hi)) {
                this.dg = (dG[8] ^ hi) ^ hi;
                if (C0073cs.ih % ((dG[17] ^ hi) ^ hi) == 0) {
                    C0011ak.a((dG[85] ^ hi) ^ hi, this.gV + (this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[86] ^ hi) ^ hi : (dG[33] ^ hi) ^ hi), this.gq + this.hO + ((dG[22] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi, this.f275bU != ((dG[1] ^ hi) ^ hi) ? (dG[4] ^ hi) ^ hi : (dG[0] ^ hi) ^ hi);
                }
            }
        }
        if (this.cA) {
            if (this.dA > 0) {
                this.dA -= (dG[1] ^ hi) ^ hi;
            } else if (this.dA < 0) {
                this.dA += (dG[1] ^ hi) ^ hi;
            } else if (this.dy == 0) {
                this.hw = (dG[5] ^ hi) ^ hi;
                di();
                C0014an.a().dJ();
            }
            if ((C0023aw.g(this.gV, this.gq + ((dG[29] ^ hi) ^ hi)) & ((dG[4] ^ hi) ^ hi)) == ((dG[4] ^ hi) ^ hi) || (C0023aw.g(this.gV, this.gq + ((dG[44] ^ hi) ^ hi)) & ((dG[4] ^ hi) ^ hi)) == ((dG[4] ^ hi) ^ hi)) {
                if (this.dy == 0) {
                    this.dg = (dG[0] ^ hi) ^ hi;
                }
                this.bD = (dG[0] ^ hi) ^ hi;
                int i8 = (dG[0] ^ hi) ^ hi;
                this.dy = i8;
                this.dA = i8;
                int i9 = (dG[0] ^ hi) ^ hi;
                this.bF = i9;
                this.f276dF = i9;
                this.hw = (dG[5] ^ hi) ^ hi;
                n((dG[17] ^ hi) ^ hi);
            }
            if (m201h(this.gV - this.gv) > ((dG[83] ^ hi) ^ hi) || m201h(this.gq - this.gm) > ((dG[10] ^ hi) ^ hi)) {
                C0014an.a().dJ();
            }
        }
    }

    public static void cx() {
        C0075cu.m227a().iT = (dG[0] ^ hi) ^ hi;
        m206c().a(C0075cu.f404a[m206c().f258d.h], C0023aw.a(m206c().gV, m206c().gq, (dG[4] ^ hi) ^ hi) ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void r(aA aAVar) {
        try {
            if (this.aV) {
                a(aAVar, this.hs, this.hy, this.f275bU, this.gE, (dG[0] ^ hi) ^ hi);
            } else if (!this.cF) {
                a(aAVar, this.gV, this.gq + this.hO, this.f275bU, this.gE, (dG[1] ^ hi) ^ hi);
            } else if (this.cA) {
                if (C0073cs.ih % ((dG[70] ^ hi) ^ hi) == ((dG[39] ^ hi) ^ hi) || C0073cs.ih % ((dG[70] ^ hi) ^ hi) == ((dG[124] ^ hi) ^ hi)) {
                    C0020at.b(aAVar, (dG[126] ^ hi) ^ hi, this.gV, this.gq - ((dG[27] ^ hi) ^ hi), (dG[0] ^ hi) ^ hi, (dG[17] ^ hi) ^ hi);
                } else {
                    C0020at.b(aAVar, (dG[125] ^ hi) ^ hi, this.gV, this.gq - ((dG[27] ^ hi) ^ hi), (dG[0] ^ hi) ^ hi, (dG[17] ^ hi) ^ hi);
                }
            }
        } catch (Exception e2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(cO cOVar) {
        if (this.gV < cOVar.f205do) {
            this.f275bU = (dG[1] ^ hi) ^ hi;
        } else {
            this.f275bU = (dG[6] ^ hi) ^ hi;
        }
        this.f249f = cOVar;
        this.bc = (dG[1] ^ hi) ^ hi;
        if (this.cA) {
            this.ap = System.currentTimeMillis();
            this.gp = y();
        }
    }

    public final void c(aA aAVar, int i2, int i3, int i4) {
        C0020at.b(aAVar, C0075cu.f371a[this.gD].a[f243b[(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].q, i2, i3, (dG[0] ^ hi) ^ hi, (dG[8] ^ hi) ^ hi);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean i(int i2) {
        C0003ac c0003ac = C0075cu.f371a[this.gD];
        C0003ac c0003ac2 = C0075cu.f371a[this.cv];
        C0003ac c0003ac3 = C0075cu.f371a[this.cg];
        for (int i3 = (dG[0] ^ hi) ^ hi; i3 < f243b.length; i3++) {
            if (i2 != c0003ac.a[f243b[i3][(dG[0] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].q && i2 != c0003ac2.a[f243b[i3][(dG[1] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].q && i2 != c0003ac3.a[f243b[i3][(dG[4] ^ hi) ^ hi][(dG[0] ^ hi) ^ hi]].q) {
            }
            return (dG[1] ^ hi) ^ hi;
        }
        return (dG[0] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cS() {
        if (this.gV >= C0075cu.iR && this.gV <= C0075cu.iR + C0073cs.cl) {
            if (this.f244ar == 0) {
                aY.a();
            } else {
                aY.a();
            }
        }
        this.hj = (dG[0] ^ hi) ^ hi;
        this.bM = (dG[0] ^ hi) ^ hi;
        if (this.f247bV) {
            this.f247bV = (dG[0] ^ hi) ^ hi;
            aY.a();
            C0014an.a().b(((dG[17] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
        }
        int iM201h = (dG[0] ^ hi) ^ hi;
        if (!this.cA && this.f232a != null) {
            iM201h = m201h(this.gV - this.f232a.bC);
        }
        this.f276dF += (dG[1] ^ hi) ^ hi;
        if (this.f276dF >= ((dG[8] ^ hi) ^ hi)) {
            this.f276dF = (dG[0] ^ hi) ^ hi;
            this.f321bQ = (dG[0] ^ hi) ^ hi;
        }
        this.gE = (this.f276dF >> ((dG[1] ^ hi) ^ hi)) + ((dG[4] ^ hi) ^ hi);
        if ((C0023aw.g(this.gV, this.gq - ((dG[1] ^ hi) ^ hi)) & ((dG[82] ^ hi) ^ hi)) == ((dG[82] ^ hi) ^ hi)) {
            this.gV += this.dA >> ((dG[1] ^ hi) ^ hi);
        } else {
            this.gV += this.dA;
        }
        if (this.f275bU == ((dG[1] ^ hi) ^ hi)) {
            if (C0023aw.a(this.gV + this.fl, this.gq - this.cu, (dG[5] ^ hi) ^ hi)) {
                if (this.cA) {
                    this.dA = (dG[0] ^ hi) ^ hi;
                    this.gV = C0023aw.k(this.gV + this.fl) - this.fl;
                } else {
                    dc();
                }
            }
        } else if (C0023aw.a((this.gV - this.fl) - ((dG[1] ^ hi) ^ hi), this.gq - this.cu, (dG[16] ^ hi) ^ hi)) {
            if (this.cA) {
                this.dA = (dG[0] ^ hi) ^ hi;
                this.gV = C0023aw.k((this.gV - this.fl) - ((dG[1] ^ hi) ^ hi)) + C0023aw.U + this.fl;
            } else {
                dc();
            }
        }
        if (this.cA) {
            if (this.dA > 0) {
                this.dA -= (dG[1] ^ hi) ^ hi;
            } else if (this.dA < 0) {
                this.dA += (dG[1] ^ hi) ^ hi;
            } else {
                if (this.gV - this.gv != 0 && this.cA) {
                    C0014an.a().dJ();
                }
                this.hw = (dG[1] ^ hi) ^ hi;
                this.f321bQ = (dG[0] ^ hi) ^ hi;
            }
        }
        if ((C0023aw.g(this.gV, this.gq) & ((dG[4] ^ hi) ^ hi)) != ((dG[4] ^ hi) ^ hi)) {
            if (this.cA) {
                if (this.gV - this.gv != 0 || this.gq - this.gm != 0) {
                    C0014an.a().dJ();
                }
                this.gE = (dG[19] ^ hi) ^ hi;
                this.hw = (dG[5] ^ hi) ^ hi;
                this.dg = (dG[0] ^ hi) ^ hi;
                this.dA = ((dG[17] ^ hi) ^ hi) * this.f275bU;
                this.bF = (dG[0] ^ hi) ^ hi;
            } else {
                dc();
            }
        }
        if (!this.cA && this.f232a != null && m201h(this.gV - this.f232a.bC) > iM201h) {
            dc();
        }
        C0073cs.a().b(this.f275bU, this.gV - (this.f275bU << ((dG[17] ^ hi) ^ hi)), this.gq);
        gF();
        n((dG[4] ^ hi) ^ hi);
    }

    public final C0017aq[] a() {
        if (this.f238b == null || this.f278c == null) {
            return null;
        }
        return this.gz == 0 ? this.f278c.a : this.f278c.b;
    }

    public void a(aA aAVar, int i2, int i3, int i4, int i5) {
        if (!D.N && this.gD == ((dG[74] ^ hi) ^ hi)) {
            if (this.hw == ((dG[1] ^ hi) ^ hi) || this.hw == ((dG[18] ^ hi) ^ hi)) {
                if (f260h == null || f260h.Y == null) {
                    f260h = new C0072cr(bQ.b(Y.b("G\u0007\u000b\u0003\r\u001c\u0017A\u0018\u001b\t")), (dG[23] ^ hi) ^ hi, (dG[8] ^ hi) ^ hi);
                } else if (this.dH[this.hC] != ((dG[6] ^ hi) ^ hi)) {
                    int i6 = (dG[16] ^ hi) ^ hi;
                    if (i4 == ((dG[4] ^ hi) ^ hi)) {
                        i6 = (dG[68] ^ hi) ^ hi;
                    }
                    f260h.a(this.dH[this.hC], i2 + i6, i3 + ((dG[20] ^ hi) ^ hi), i4, i5, aAVar);
                }
            }
        }
    }

    public void y(aA aAVar) {
        if (D.N) {
            return;
        }
        if (this.f296a != null) {
            for (int i2 = (dG[0] ^ hi) ^ hi; i2 < this.f296a.length; i2++) {
                if (this.f296a[i2] != null) {
                    if (this.f296a[i2].b != null) {
                        int i3 = this.f296a[i2].b.dq;
                        if (this.f296a[i2].b instanceof C0030bc) {
                            i3 = this.f296a[i2].b.dq - ((dG[54] ^ hi) ^ hi);
                        }
                        if (this.f296a[i2].b instanceof C0043bp) {
                            i3 = this.f296a[i2].b.dq - ((dG[70] ^ hi) ^ hi);
                        }
                        if (this.f296a[i2].b instanceof aK) {
                            i3 = this.f296a[i2].b.dq - ((dG[44] ^ hi) ^ hi);
                        }
                        C0020at.b(aAVar, this.f296a[i2].v(), this.f296a[i2].b.f205do, i3, (dG[0] ^ hi) ^ hi, (dG[38] ^ hi) ^ hi);
                    } else if (this.f296a[i2].h != null) {
                        C0020at.b(aAVar, this.f296a[i2].v(), this.f296a[i2].h.gV, this.f296a[i2].h.gq, (dG[0] ^ hi) ^ hi, (dG[38] ^ hi) ^ hi);
                    }
                }
            }
        }
        if (this.gJ < 0 || this.f266d == null) {
            return;
        }
        C0020at.b(aAVar, this.f266d.a[this.gJ].bB, this.gV + this.f266d.a[this.gJ].bC, this.gq + this.f266d.a[this.gJ].bH, (dG[0] ^ hi) ^ hi, (dG[17] ^ hi) ^ hi);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x02cf  */
    public void cW() {
        if (this.bc) {
            return;
        }
        this.hj = (dG[0] ^ hi) ^ hi;
        if (this.gq + ((dG[5] ^ hi) ^ hi) >= C0023aw.er) {
            this.hw = (dG[1] ^ hi) ^ hi;
            if (this.cA) {
                aY.a();
            }
            int i2 = (dG[0] ^ hi) ^ hi;
            this.dy = i2;
            this.dA = i2;
            this.dD = (dG[0] ^ hi) ^ hi;
            return;
        }
        if (this.gq % ((dG[10] ^ hi) ^ hi) == 0 && (C0023aw.g(this.gV, this.gq) & ((dG[4] ^ hi) ^ hi)) == ((dG[4] ^ hi) ^ hi)) {
            this.dg = (dG[0] ^ hi) ^ hi;
            if (this.cA) {
                if (this.gq - this.gm > 0 || this.gV - this.gv != 0 || this.gq - this.gm < 0) {
                    C0014an.a().dJ();
                }
                int i3 = (dG[0] ^ hi) ^ hi;
                this.dy = i3;
                this.dA = i3;
                int i4 = (dG[0] ^ hi) ^ hi;
                this.bF = i4;
                this.f276dF = i4;
                this.hw = (dG[1] ^ hi) ^ hi;
                this.dD = (dG[0] ^ hi) ^ hi;
                return;
            }
            dc();
            this.gE = (dG[0] ^ hi) ^ hi;
            C0073cs.a().b((dG[6] ^ hi) ^ hi, this.gV - ((dG[68] ^ hi) ^ hi), this.gq);
            C0073cs.a().b((dG[1] ^ hi) ^ hi, this.gV - ((dG[16] ^ hi) ^ hi), this.gq);
            n((dG[1] ^ hi) ^ hi);
        }
        if (this.dg > 0) {
            this.dg -= (dG[1] ^ hi) ^ hi;
            if (this.dg % ((dG[8] ^ hi) ^ hi) > ((dG[2] ^ hi) ^ hi)) {
                this.gq += (dG[1] ^ hi) ^ hi;
                return;
            } else {
                this.gq -= (dG[1] ^ hi) ^ hi;
                return;
            }
        }
        if (this.dy < ((dG[84] ^ hi) ^ hi)) {
            this.gE = (dG[19] ^ hi) ^ hi;
        } else {
            this.gE = (dG[7] ^ hi) ^ hi;
        }
        this.gV += this.dA;
        if (!this.cA && this.f232a != null) {
            int i5 = this.f232a.bC - this.gV;
            if (i5 > 0) {
                if (this.dA > i5) {
                    this.dA = i5;
                }
                if (this.dA < 0) {
                    this.dA = i5;
                }
            } else if (i5 >= 0) {
                this.dA = i5;
            } else {
                if (this.dA < i5) {
                    this.dA = i5;
                }
                if (this.dA > 0) {
                    this.dA = i5;
                }
            }
        }
        this.dy += (dG[1] ^ hi) ^ hi;
        if (this.dy > ((dG[16] ^ hi) ^ hi)) {
            this.dy = (dG[16] ^ hi) ^ hi;
        }
        if (this.f278c == null) {
            this.gq += this.dy;
        }
        if (this.f275bU == ((dG[1] ^ hi) ^ hi)) {
            if ((C0023aw.g(this.gV + this.fl, this.gq - ((dG[1] ^ hi) ^ hi)) & ((dG[5] ^ hi) ^ hi)) == ((dG[5] ^ hi) ^ hi) && this.gV <= C0023aw.k(this.gV + this.fl) + ((dG[7] ^ hi) ^ hi)) {
                this.gV = C0023aw.k(this.gV + this.fl) - this.fl;
                this.dA = (dG[0] ^ hi) ^ hi;
            }
        } else if ((C0023aw.g(this.gV - this.fl, this.gq - ((dG[1] ^ hi) ^ hi)) & ((dG[16] ^ hi) ^ hi)) == ((dG[16] ^ hi) ^ hi) && this.gV >= C0023aw.k(this.gV - this.fl) + ((dG[7] ^ hi) ^ hi)) {
            this.gV = C0023aw.k((this.gV + ((dG[10] ^ hi) ^ hi)) - this.fl) + this.fl;
            this.dA = (dG[0] ^ hi) ^ hi;
        }
        if (this.dy <= ((dG[17] ^ hi) ^ hi) || ((this.bD != 0 && this.bD > C0023aw.l(this.gq + ((dG[17] ^ hi) ^ hi))) || (C0023aw.g(this.gV, this.gq + ((dG[17] ^ hi) ^ hi)) & ((dG[4] ^ hi) ^ hi)) != ((dG[4] ^ hi) ^ hi))) {
            this.gE = (dG[7] ^ hi) ^ hi;
            if (this.cA) {
                return;
            }
            if ((C0023aw.g(this.gV, this.gq + ((dG[1] ^ hi) ^ hi)) & ((dG[4] ^ hi) ^ hi)) == ((dG[4] ^ hi) ^ hi)) {
                this.gE = (dG[0] ^ hi) ^ hi;
            }
            if (this.f232a == null || this.gq <= this.f232a.bH) {
                return;
            }
            dc();
            this.gq = C0023aw.k(this.gq + ((dG[17] ^ hi) ^ hi));
            this.f232a = null;
            return;
        }
        if (!this.cA) {
            dc();
            this.gq = C0023aw.k(this.gq + ((dG[17] ^ hi) ^ hi));
            this.gE = (dG[0] ^ hi) ^ hi;
            C0073cs.a().b((dG[6] ^ hi) ^ hi, this.gV - ((dG[68] ^ hi) ^ hi), this.gq);
            C0073cs.a().b((dG[1] ^ hi) ^ hi, this.gV - ((dG[16] ^ hi) ^ hi), this.gq);
            n((dG[1] ^ hi) ^ hi);
            this.f232a = null;
            return;
        }
        this.bD = (dG[0] ^ hi) ^ hi;
        int i6 = (dG[0] ^ hi) ^ hi;
        this.dy = i6;
        this.dA = i6;
        int i7 = (dG[0] ^ hi) ^ hi;
        this.bF = i7;
        this.f276dF = i7;
        this.gq = C0023aw.k(this.gq + ((dG[17] ^ hi) ^ hi));
        this.hw = (dG[1] ^ hi) ^ hi;
        if (this.cA) {
            aY.a();
        }
        this.dD = (dG[0] ^ hi) ^ hi;
        C0073cs.a().b((dG[6] ^ hi) ^ hi, this.gV - ((dG[68] ^ hi) ^ hi), this.gq);
        C0073cs.a().b((dG[1] ^ hi) ^ hi, this.gV - ((dG[16] ^ hi) ^ hi), this.gq);
        n((dG[1] ^ hi) ^ hi);
        if (this.gq - this.gm > 0) {
            if (this.cA) {
                C0014an.a().dJ();
            }
        } else if ((this.gV - this.gv != 0 || this.gq - this.gm < 0) && this.cA) {
            C0014an.a().dJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z, reason: collision with other method in class */
    public final boolean m198z() {
        return (this.f258d == null || !this.f258d.a.j()) ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi;
    }

    public final void gC() {
        if (this.ht == 0) {
            this.cp = (dG[0] ^ hi) ^ hi;
        }
    }

    public final int F() {
        int i2 = this.gD;
        for (int i3 = (dG[0] ^ hi) ^ hi; i3 < i.length; i3++) {
            if (i2 == i[i3]) {
                return f283j[i3];
            }
        }
        return (dG[6] ^ hi) ^ hi;
    }

    public final void aa(aA aAVar) {
        if (D.N || this.bQ || this.gD == ((dG[120] ^ hi) ^ hi) || this.cv == ((dG[121] ^ hi) ^ hi) || this.bn || this.bK) {
            return;
        }
        byte b = C0023aw.U;
        if ((C0023aw.f175h < ((dG[52] ^ hi) ^ hi) || C0023aw.f175h > ((dG[122] ^ hi) ^ hi)) && C0023aw.f175h != ((dG[123] ^ hi) ^ hi) && C0023aw.f175h != ((dG[101] ^ hi) ^ hi) && !C0023aw.a(this.gt + (b / ((dG[4] ^ hi) ^ hi)), this.gk + ((dG[1] ^ hi) ^ hi), (dG[5] ^ hi) ^ hi)) {
            if (C0023aw.f((this.gt - (b / ((dG[4] ^ hi) ^ hi))) / b, (this.gk + ((dG[1] ^ hi) ^ hi)) / b) == 0) {
                aAVar.e((this.gt / b) * b, ((this.gk - ((dG[36] ^ hi) ^ hi)) / b) * b, (dG[24] ^ hi) ^ hi, (dG[24] ^ hi) ^ hi);
            } else if (C0023aw.f((this.gt + (b / ((dG[4] ^ hi) ^ hi))) / b, (this.gk + ((dG[1] ^ hi) ^ hi)) / b) == 0) {
                aAVar.e((this.gt / b) * b, ((this.gk - ((dG[36] ^ hi) ^ hi)) / b) * b, b, (dG[24] ^ hi) ^ hi);
            } else if (C0023aw.a(this.gt - (b / ((dG[4] ^ hi) ^ hi)), this.gk + ((dG[1] ^ hi) ^ hi), (dG[16] ^ hi) ^ hi)) {
                aAVar.e((this.gt / ((dG[10] ^ hi) ^ hi)) * b, ((this.gk - ((dG[36] ^ hi) ^ hi)) / b) * b, b, (dG[24] ^ hi) ^ hi);
            }
        }
        aAVar.a(C0023aw.p, this.gt, this.gk, (dG[17] ^ hi) ^ hi);
        aAVar.e(C0075cu.iR, C0075cu.iW - C0073cs.cF, C0075cu.bF, C0075cu.bD + (((dG[4] ^ hi) ^ hi) * C0073cs.cF));
    }

    public void e(aA aAVar, int i2, int i3) {
        try {
            if (this.w != ((dG[6] ^ hi) ^ hi)) {
                if (g(i2)) {
                    if (this.f268i != null) {
                        this.f268i.a((C0073cs.ih / ((dG[5] ^ hi) ^ hi)) % this.f268i.bB, this.gV + (p[i2][(dG[0] ^ hi) ^ hi] * (this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[1] ^ hi) ^ hi : (dG[6] ^ hi) ^ hi)), i3 + p[i2][(dG[1] ^ hi) ^ hi], this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[0] ^ hi) ^ hi : (dG[4] ^ hi) ^ hi, (dG[38] ^ hi) ^ hi, aAVar);
                    } else {
                        this.f268i = bQ.m119a(new StringBuffer().append(this.bC).append(this.f318dE).append((int) this.w).toString());
                    }
                } else if (this.f305m != null) {
                    this.f305m.a((C0073cs.ih / ((dG[5] ^ hi) ^ hi)) % this.f305m.bB, this.gV + (p[i2][(dG[0] ^ hi) ^ hi] * (this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[1] ^ hi) ^ hi : (dG[6] ^ hi) ^ hi)), i3 + p[i2][(dG[1] ^ hi) ^ hi], this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[0] ^ hi) ^ hi : (dG[4] ^ hi) ^ hi, (dG[38] ^ hi) ^ hi, aAVar);
                } else {
                    this.f305m = bQ.m119a(new StringBuffer().append(this.bC).append((int) this.w).toString());
                }
            }
        } catch (Exception e2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean j(int i2) {
        int i3 = (dG[0] ^ hi) ^ hi;
        for (int i4 = (dG[0] ^ hi) ^ hi; i4 < ((dG[2] ^ hi) ^ hi); i4++) {
            cE cEVar = m206c().f279c[i4];
            if (cEVar == null || cEVar.b == null) {
                return (dG[0] ^ hi) ^ hi;
            }
            for (int i5 = (dG[0] ^ hi) ^ hi; i5 < cEVar.b.length; i5++) {
                if (cEVar.b[i5].a.hS == i2) {
                    i3++;
                    if (i3 == ((dG[2] ^ hi) ^ hi)) {
                        return (dG[1] ^ hi) ^ hi;
                    }
                }
            }
        }
        return i3 == ((dG[2] ^ hi) ^ hi) ? (dG[1] ^ hi) ^ hi : (dG[0] ^ hi) ^ hi;
    }

    public void O(aA aAVar) {
        if (D.N) {
            return;
        }
        for (int i2 = (dG[0] ^ hi) ^ hi; i2 < this.P.size(); i2++) {
            C0069co c0069co = (C0069co) this.P.elementAt(i2);
            if (c0069co.cJ == ((dG[1] ^ hi) ^ hi)) {
                int i3 = (dG[1] ^ hi) ^ hi;
                if (c0069co.bu == 0) {
                    i3 = (this.hw == ((dG[1] ^ hi) ^ hi) || this.hw == ((dG[18] ^ hi) ^ hi)) ? (dG[1] ^ hi) ^ hi : (dG[0] ^ hi) ^ hi;
                }
                if (i3 != 0) {
                    c0069co.af(aAVar);
                }
            }
        }
    }

    public final void gD() {
        try {
            long j = 1;
            long j2 = 0;
            int i2 = (dG[0] ^ hi) ^ hi;
            int length = C0075cu.h.length - ((dG[1] ^ hi) ^ hi);
            while (length >= 0) {
                if (this.as >= C0075cu.h[length]) {
                    j = length == C0075cu.h.length - ((dG[1] ^ hi) ^ hi) ? 1L : C0075cu.h[length + ((dG[1] ^ hi) ^ hi)] - C0075cu.h[length];
                    j2 = this.as - C0075cu.h[length];
                    i2 = length;
                    break;
                }
                length--;
            }
            this.dt = i2;
            this.aQ = (int) ((j2 * 10000) / j);
        } catch (Exception e2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:759:0x3170  */
    /* JADX WARN: Multi-variable search skipped. Vars limit reached: 5328 (expected less than 5000) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v335, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v344, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v676, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v680, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v685, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1014, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1063, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1165, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1281, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1317, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1325, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1329, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1337, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1343, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1455, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1544, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1698, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1721, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1725, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1775, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1787, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1795, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1803, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1823, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1870, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1944, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1971, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1993, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2009, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2026, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2045, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2071, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2097, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2203, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2327, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2334 */
    /* JADX WARN: Type inference failed for: r1v2335 */
    /* JADX WARN: Type inference failed for: r1v31, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v35, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v39, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v471, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v496, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v823, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v855, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v871, types: [boolean] */
    public void Z() {
        int i2;
        int i3;
        String str;
        if (this.aV) {
            this.gE = (dG[9] ^ hi) ^ hi;
            this.I = (short) (this.I + ((dG[1] ^ hi) ^ hi));
            if (this.I > ((dG[43] ^ hi) ^ hi)) {
                this.aV = (dG[0] ^ hi) ^ hi;
                return;
            }
            return;
        }
        this.I = ((dG[0] ^ hi) ^ hi) == true ? (short) 1 : (short) 0;
        if (this.ck || this.bQ) {
            return;
        }
        if (this.f231a != null) {
            if (C0073cs.ih % ((dG[17] ^ hi) ^ hi) == 0) {
                if (m206c().f275bU == ((dG[1] ^ hi) ^ hi)) {
                    this.f231a.cJ = this.gV - ((dG[29] ^ hi) ^ hi);
                }
                if (m206c().f275bU == ((dG[6] ^ hi) ^ hi)) {
                    this.f231a.cJ = this.gV + ((dG[29] ^ hi) ^ hi);
                }
                this.f231a.bF = this.gq - ((dG[44] ^ hi) ^ hi);
                if (this.f231a.bu > this.gV) {
                    this.f231a.bH = (dG[6] ^ hi) ^ hi;
                } else {
                    this.f231a.bH = (dG[1] ^ hi) ^ hi;
                }
                if (this.f231a.cJ < ((dG[24] ^ hi) ^ hi)) {
                    this.f231a.cJ = (dG[24] ^ hi) ^ hi;
                }
                int i4 = this.f231a.cJ;
                int i5 = C0023aw.eq;
                int i6 = dG[24] ^ hi;
                i2 = hi;
                if (i4 > i5 - (i6 ^ i2)) {
                    C0049bv c0049bv = this.f231a;
                    int i7 = C0023aw.eq;
                    int i8 = dG[24] ^ hi;
                    i2 = hi;
                    c0049bv.cJ = i7 - (i8 ^ i2);
                }
            }
            C0049bv c0049bv2 = this.f231a;
            if (c0049bv2.bD != c0049bv2.bF) {
                c0049bv2.di = (c0049bv2.bF - c0049bv2.bD) << ((dG[4] ^ hi) ^ hi);
                c0049bv2.cu += c0049bv2.di;
                c0049bv2.bD += c0049bv2.cu >> ((dG[5] ^ hi) ^ hi);
                int i9 = c0049bv2.cu;
                int i10 = dG[20] ^ hi;
                i2 = hi;
                c0049bv2.cu = i9 & (i10 ^ i2);
            }
            if (c0049bv2.bu != c0049bv2.cJ) {
                c0049bv2.dn = (c0049bv2.cJ - c0049bv2.bu) << ((dG[4] ^ hi) ^ hi);
                c0049bv2.dm += c0049bv2.dn;
                c0049bv2.bu += c0049bv2.dm >> ((dG[5] ^ hi) ^ hi);
                int i11 = c0049bv2.dm;
                int i12 = dG[20] ^ hi;
                i2 = hi;
                c0049bv2.dm = i11 & (i12 ^ i2);
            }
            if (C0073cs.ih % ((dG[17] ^ hi) ^ hi) == 0) {
                c0049bv2.bB = c0049bv2.bJ[c0049bv2.dP];
                int i13 = c0049bv2.dP;
                int i14 = dG[1] ^ hi;
                i2 = hi;
                c0049bv2.dP = i13 + (i14 ^ i2);
            }
            if (c0049bv2.dP >= c0049bv2.bJ.length) {
                c0049bv2.dP = (dG[0] ^ hi) ^ hi;
            }
        }
        if (!this.cA && this.aN <= 0 && this.cC != ((dG[3] ^ hi) ^ hi) && this.hw != ((dG[23] ^ hi) ^ hi) && this.hw != ((dG[2] ^ hi) ^ hi)) {
            b((short) this.gV, (short) this.gq);
        }
        if (this.cq) {
            int i15 = this.gO;
            int i16 = dG[1] ^ hi;
            i2 = hi;
            this.gO = i15 + (i16 ^ i2);
            if (this.gO == ((dG[29] ^ hi) ^ hi)) {
                this.gO = (dG[0] ^ hi) ^ hi;
                this.cq = (dG[0] ^ hi) ^ hi;
            }
        } else if (this.aw > this.aN) {
            long j = (this.aw - this.aN) >> ((dG[1] ^ hi) ^ hi);
            long j2 = j;
            if (j < 1) {
                j2 = 1;
            }
            this.aw -= j2;
        } else {
            this.aw = this.aN;
        }
        if (this.D != 0) {
            this.aJ = System.currentTimeMillis();
            if (this.aJ - this.aD >= 1000) {
                this.aD = System.currentTimeMillis();
                short s = this.D;
                int i17 = dG[1] ^ hi;
                i2 = hi;
                this.D = (short) (s - (i17 ^ i2));
            }
        }
        if (this.aR) {
            if (C0073cs.ab > this.aq || this.hw == ((dG[23] ^ hi) ^ hi) || this.hw == ((dG[2] ^ hi) ^ hi)) {
                this.aq = 0L;
                this.aR = (dG[0] ^ hi) ^ hi;
            }
            if (this.gN == 0) {
                if (this.cr && this.gM < ((dG[29] ^ hi) ^ hi)) {
                    this.dy = (dG[45] ^ hi) ^ hi;
                    this.gq += this.dy;
                }
                if (this.m.length == ((dG[1] ^ hi) ^ hi)) {
                    this.gE = this.m[(dG[0] ^ hi) ^ hi];
                } else if (this.gM > this.m.length - ((dG[1] ^ hi) ^ hi)) {
                    this.gE = this.m[this.m.length - ((dG[1] ^ hi) ^ hi)];
                } else {
                    this.gE = this.m[this.gM];
                }
            } else if (this.gN == ((dG[1] ^ hi) ^ hi)) {
                this.gE = this.f291o[this.gM % this.f291o.length];
                if (bQ.a() - this.f315aP > 0) {
                    a((dG[4] ^ hi) ^ hi, ((dG[0] ^ hi) ^ hi) == true ? (short) 1 : (short) 0, (C0004ad) null, ((dG[0] ^ hi) ^ hi) == true ? (short) 1 : (short) 0, ((dG[0] ^ hi) ^ hi) == true ? (short) 1 : (short) 0, ((dG[0] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0, (C0004ad[]) null, ((dG[0] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
                }
                if (this.gM % ((dG[2] ^ hi) ^ hi) == 0) {
                    C0075cu.iK = (dG[2] ^ hi) ^ hi;
                }
                if (this.am == ((dG[1] ^ hi) ^ hi) && this.gM < ((dG[8] ^ hi) ^ hi)) {
                    if (!C0023aw.a(this.gV - ((this.fl + ((dG[1] ^ hi) ^ hi)) * this.f275bU), this.gq, this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[16] ^ hi) ^ hi : (dG[5] ^ hi) ^ hi)) {
                        this.gV -= this.f275bU;
                    }
                }
            } else if (this.gN == ((dG[4] ^ hi) ^ hi)) {
                if (this.f298p.length == ((dG[1] ^ hi) ^ hi)) {
                    this.gE = this.f298p[(dG[0] ^ hi) ^ hi];
                } else if (this.gM > this.f298p.length - ((dG[1] ^ hi) ^ hi)) {
                    this.gE = this.f298p[this.f298p.length - ((dG[1] ^ hi) ^ hi)];
                } else {
                    this.gE = this.f298p[this.gM];
                }
                if (this.cr) {
                    int i18 = (dG[0] ^ hi) ^ hi;
                    this.dy = i18;
                    this.dA = i18;
                    this.hw = (dG[5] ^ hi) ^ hi;
                }
                this.aR = (dG[0] ^ hi) ^ hi;
            }
            this.gM += (dG[1] ^ hi) ^ hi;
            if (this.cI) {
                gJ();
                return;
            }
            return;
        }
        if (this.gp > 0 && System.currentTimeMillis() - this.ap > 1000) {
            this.ap = System.currentTimeMillis();
            int i19 = this.gp;
            int i20 = dG[1] ^ hi;
            i2 = hi;
            this.gp = i19 - (i20 ^ i2);
        }
        if (this.gL > 0 && System.currentTimeMillis() - this.aG > 1000) {
            this.aG = System.currentTimeMillis();
            int i21 = this.gL;
            int i22 = dG[1] ^ hi;
            i2 = hi;
            this.gL = i21 - (i22 ^ i2);
        }
        if (this.cz) {
            if (!this.cf) {
                this.cf = (dG[1] ^ hi) ^ hi;
                this.hq = (dG[13] ^ hi) ^ hi;
                this.at = System.currentTimeMillis();
            }
            if (this.hq > 0 && System.currentTimeMillis() - this.at > 1000) {
                int i23 = this.hq;
                int i24 = dG[1] ^ hi;
                i2 = hi;
                this.hq = i23 - (i24 ^ i2);
                this.at = System.currentTimeMillis();
            }
            if (C0073cs.ih % ((dG[8] ^ hi) ^ hi) == 0) {
                int i25 = (dG[46] ^ hi) ^ hi;
                i2 = this.gV;
                C0068cn.a(new C0069co(i25, i2, this.gq, (dG[17] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi));
            }
        } else {
            this.cf = (dG[0] ^ hi) ^ hi;
        }
        if (this.hH == ((dG[1] ^ hi) ^ hi)) {
            if (!this.cB) {
                this.cB = (dG[1] ^ hi) ^ hi;
                this.gA = z();
                this.f302aL = System.currentTimeMillis();
            }
            if (this.gA > 0 && System.currentTimeMillis() - this.f302aL >= 1000) {
                this.f302aL = System.currentTimeMillis();
                int i26 = this.gA;
                int i27 = dG[1] ^ hi;
                i2 = hi;
                this.gA = i26 - (i27 ^ i2);
            }
        } else {
            this.cB = (dG[0] ^ hi) ^ hi;
        }
        if (this.f281cn) {
            this.f281cn = (dG[0] ^ hi) ^ hi;
            this.hl = (dG[36] ^ hi) ^ hi;
            this.az = System.currentTimeMillis();
            int i28 = (dG[47] ^ hi) ^ hi;
            i2 = this.gV;
            C0068cn.a(new C0069co(i28, i2, this.gq, (dG[17] ^ hi) ^ hi, (dG[17] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi));
        }
        if (this.hl > 0 && System.currentTimeMillis() - this.az >= 1000) {
            this.az = System.currentTimeMillis();
            int i29 = this.hl;
            int i30 = dG[1] ^ hi;
            i2 = hi;
            this.hl = i29 - (i30 ^ i2);
        }
        if (this.bR) {
            if (!this.ce) {
                this.ce = (dG[1] ^ hi) ^ hi;
                this.go = (dG[5] ^ hi) ^ hi;
                this.av = System.currentTimeMillis();
            }
            if (this.go > 0 && System.currentTimeMillis() - this.av > 1000) {
                int i31 = this.go;
                int i32 = dG[1] ^ hi;
                i2 = hi;
                this.go = i31 - (i32 ^ i2);
                this.av = System.currentTimeMillis();
            }
            if (C0073cs.ih % ((dG[2] ^ hi) ^ hi) == 0) {
                int i33 = (dG[48] ^ hi) ^ hi;
                int i34 = dG[1] ^ hi;
                i2 = hi;
                C0011ak.a(i33, this, i34 ^ i2);
            }
        } else {
            this.ce = (dG[0] ^ hi) ^ hi;
        }
        if (this.aT) {
            if (!this.cd) {
                this.cd = (dG[1] ^ hi) ^ hi;
                this.gR = A();
                this.f301aK = System.currentTimeMillis();
            }
            if (this.gR > 0 && System.currentTimeMillis() - this.f301aK > 1000) {
                this.f301aK = System.currentTimeMillis();
                int i35 = this.gR;
                int i36 = dG[1] ^ hi;
                i2 = hi;
                this.gR = i35 - (i36 ^ i2);
            }
            if (C0073cs.ih % ((dG[2] ^ hi) ^ hi) == 0) {
                i2 = (dG[38] ^ hi) ^ hi;
                this.f267b = new C0069co(i2, this.gV, this.gq + ((dG[49] ^ hi) ^ hi), (dG[17] ^ hi) ^ hi, (dG[17] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi);
            }
            if (this.f267b != null) {
                this.f267b.he();
                this.f267b.cu = this.gV;
                C0069co c0069co = this.f267b;
                int i37 = this.gq;
                int i38 = dG[49] ^ hi;
                i2 = hi;
                c0069co.di = i37 + (i38 ^ i2);
            }
        } else {
            this.cd = (dG[0] ^ hi) ^ hi;
        }
        if (this.cz && C0073cs.ih % ((dG[8] ^ hi) ^ hi) == 0) {
            int i39 = (dG[46] ^ hi) ^ hi;
            i2 = this.gV;
            C0068cn.a(new C0069co(i39, i2, this.gq, (dG[17] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi));
        }
        if (this.f281cn) {
            this.f281cn = (dG[0] ^ hi) ^ hi;
            int i40 = (dG[47] ^ hi) ^ hi;
            i2 = this.gV;
            C0068cn.a(new C0069co(i40, i2, this.gq, (dG[17] ^ hi) ^ hi, (dG[17] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi));
        }
        if (this.bR && C0073cs.ih % ((dG[2] ^ hi) ^ hi) == 0) {
            int i41 = (dG[48] ^ hi) ^ hi;
            int i42 = dG[1] ^ hi;
            i2 = hi;
            C0011ak.a(i41, this, i42 ^ i2);
        }
        if (this.aT) {
            int i43 = this.gH + ((dG[50] ^ hi) ^ hi);
            if (C0073cs.ih % ((dG[2] ^ hi) ^ hi) == 0) {
                i2 = (dG[38] ^ hi) ^ hi;
                this.f267b = new C0069co(i2, this.gV, i43, (dG[17] ^ hi) ^ hi, (dG[17] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi);
            }
            if (this.f267b != null) {
                this.f267b.he();
                this.f267b.cu = this.gV;
                this.f267b.di = i43;
            }
        }
        if (this.cc) {
            if (this.f269c == null && (str = (String) C0073cs.f358e.get(String.valueOf(this.hf))) != null) {
                String[] strArrA = C0007ag.a(str.trim(), Y.b("D"), (dG[0] ^ hi) ^ hi);
                short s2 = Short.parseShort(strArrA[(dG[0] ^ hi) ^ hi]);
                short s3 = Short.parseShort(strArrA[(dG[1] ^ hi) ^ hi]);
                this.f269c = new C0069co(s2, this.gV, this.gH + ((dG[50] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi, (dG[6] ^ hi) ^ hi, (dG[6] ^ hi) ^ hi);
                C0069co c0069co2 = this.f269c;
                int i44 = dG[51] ^ hi;
                i2 = hi;
                c0069co2.ae = ((long) (s3 * (i44 ^ i2))) + bQ.a();
            }
            if (this.f269c != null) {
                this.f269c.he();
                this.f269c.cu = this.gV;
                this.f269c.di = this.gH;
                if (this.f269c.ae <= bQ.a()) {
                    this.f269c = null;
                    C0073cs.f358e.remove(String.valueOf(this.hf));
                }
            }
        }
        if (this.f254m != null && this.f254m.gq < 0) {
            this.f254m = null;
        }
        if (this.f316cJ) {
            int i45 = this.ct;
            int i46 = dG[1] ^ hi;
            i2 = hi;
            this.ct = i45 + (i46 ^ i2);
        }
        if (this.bm && C0073cs.ih % ((dG[31] ^ hi) ^ hi) == 0) {
            int i47 = (dG[52] ^ hi) ^ hi;
            int i48 = dG[1] ^ hi;
            i2 = hi;
            C0011ak.a(i47, this, i48 ^ i2);
        }
        if (this.f270cg) {
            this.hd += (dG[1] ^ hi) ^ hi;
            if (this.hd == ((dG[1] ^ hi) ^ hi)) {
                this.hd = (dG[0] ^ hi) ^ hi;
                this.f270cg = (dG[0] ^ hi) ^ hi;
                this.gV = this.G;
                this.gq = this.x;
                int i49 = (dG[0] ^ hi) ^ hi;
                this.dD = i49;
                this.bF = i49;
                this.f276dF = i49;
                C0007ag.k(new StringBuffer().append(Y.b("\u001b\u0010\u001aG\u0018\n\nO\u0010HN")).append((int) this.G).append(Y.b("H\fSG")).append((int) this.x).toString());
                if (this.an == ((dG[1] ^ hi) ^ hi)) {
                    if (this.cA) {
                        this.gv = this.gV;
                        this.gm = this.gq;
                    }
                    this.f232a = null;
                    this.ci = (dG[0] ^ hi) ^ hi;
                    C0011ak.b((dG[53] ^ hi) ^ hi, this.gV, this.gq, (dG[1] ^ hi) ^ hi);
                } else {
                    C0011ak.b((dG[54] ^ hi) ^ hi, this.gV, this.gq, (dG[1] ^ hi) ^ hi);
                }
                if ((C0023aw.g(this.gV, this.gq) & ((dG[4] ^ hi) ^ hi)) == ((dG[4] ^ hi) ^ hi)) {
                    this.hw = (dG[1] ^ hi) ^ hi;
                    return;
                } else {
                    this.hw = (dG[5] ^ hi) ^ hi;
                    return;
                }
            }
            return;
        }
        cA();
        if (this.cH) {
            return;
        }
        if (this.bM) {
            if (C0073cs.ih % ((dG[2] ^ hi) ^ hi) == 0) {
                int i50 = (dG[48] ^ hi) ^ hi;
                int i51 = this.gV;
                int i52 = this.gq;
                i2 = (dG[1] ^ hi) ^ hi;
                C0011ak.b(i50, i51, i52, i2);
            }
            this.gE = (dG[9] ^ hi) ^ hi;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.aO >= 1000) {
                this.gC -= (dG[1] ^ hi) ^ hi;
                this.aO = jCurrentTimeMillis;
                if (this.gC < 0) {
                    this.bM = (dG[0] ^ hi) ^ hi;
                    this.hE = (dG[0] ^ hi) ^ hi;
                    if (this.cA) {
                        m206c().f310cC = (dG[0] ^ hi) ^ hi;
                        C0075cu.m227a().iO = (dG[0] ^ hi) ^ hi;
                        C0075cu.m227a().dL = (dG[0] ^ hi) ^ hi;
                    }
                }
            }
            if (C0023aw.f(this.gV / C0023aw.U, this.gq / C0023aw.U) == 0) {
                this.hj += (dG[1] ^ hi) ^ hi;
                this.he += (dG[1] ^ hi) ^ hi;
                this.hO += !this.bS ? (dG[1] ^ hi) ^ hi : (dG[6] ^ hi) ^ hi;
                if (this.he == ((dG[8] ^ hi) ^ hi)) {
                    this.he = (dG[0] ^ hi) ^ hi;
                    this.bS = !this.bS ? (dG[1] ^ hi) ^ hi : (dG[0] ^ hi) ^ hi;
                    return;
                }
                return;
            }
            return;
        }
        if (this.f312cE) {
            this.f310cC = (dG[1] ^ hi) ^ hi;
            this.gE = (dG[26] ^ hi) ^ hi;
            if (C0073cs.ih % ((dG[2] ^ hi) ^ hi) == 0) {
                C0011ak.b((dG[55] ^ hi) ^ hi, this.gV, this.gq - ((dG[8] ^ hi) ^ hi), (dG[4] ^ hi) ^ hi);
            }
            if (C0073cs.ih % ((dG[2] ^ hi) ^ hi) == 0) {
                C0011ak.b((dG[1] ^ hi) ^ hi, this.gV, this.gq + ((dG[8] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi);
            }
            this.gw += (dG[1] ^ hi) ^ hi;
            if (this.gw == ((dG[56] ^ hi) ^ hi)) {
                this.f312cE = (dG[0] ^ hi) ^ hi;
                this.f310cC = (dG[0] ^ hi) ^ hi;
                return;
            }
            return;
        }
        if (this.bN) {
            this.gw += (dG[1] ^ hi) ^ hi;
            int i53 = !C0023aw.a(m206c().gV, m206c().gq, (dG[4] ^ hi) ^ hi) ? (dG[1] ^ hi) ^ hi : (dG[0] ^ hi) ^ hi;
            cm();
            cM();
            this.h = null;
            this.f232a = null;
            this.gE = (dG[26] ^ hi) ^ hi;
            if (i53 != 0 && this.ht != ((dG[4] ^ hi) ^ hi)) {
                this.gE = (dG[7] ^ hi) ^ hi;
            }
            if (this.ht == ((dG[4] ^ hi) ^ hi)) {
                if (C0023aw.f175h != ((dG[57] ^ hi) ^ hi)) {
                    if (C0073cs.ih % ((dG[17] ^ hi) ^ hi) == 0) {
                        C0011ak.b((dG[55] ^ hi) ^ hi, this.gV, (this.gq - (this.eL / ((dG[4] ^ hi) ^ hi))) + ((dG[8] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi);
                    }
                    if (C0073cs.ih % ((dG[2] ^ hi) ^ hi) == 0) {
                        C0011ak.b((dG[52] ^ hi) ^ hi, this.gV + C0007ag.e((dG[59] ^ hi) ^ hi, (dG[29] ^ hi) ^ hi), this.gq + C0007ag.e((dG[59] ^ hi) ^ hi, (dG[29] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi);
                    }
                } else if (C0073cs.ih % ((dG[4] ^ hi) ^ hi) == 0) {
                    if (this.f275bU == ((dG[1] ^ hi) ^ hi)) {
                        C0011ak.b((dG[58] ^ hi) ^ hi, this.gV - ((dG[27] ^ hi) ^ hi), (this.gq - (this.eL / ((dG[4] ^ hi) ^ hi))) + ((dG[16] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi);
                        C0011ak.b((dG[58] ^ hi) ^ hi, this.gV + ((dG[9] ^ hi) ^ hi), (this.gq - (this.eL / ((dG[4] ^ hi) ^ hi))) + ((dG[20] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi);
                    } else {
                        C0011ak.b((dG[58] ^ hi) ^ hi, this.gV + ((dG[27] ^ hi) ^ hi), (this.gq - (this.eL / ((dG[4] ^ hi) ^ hi))) + ((dG[16] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi);
                        C0011ak.b((dG[58] ^ hi) ^ hi, this.gV - ((dG[9] ^ hi) ^ hi), (this.gq - (this.eL / ((dG[4] ^ hi) ^ hi))) + ((dG[20] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi);
                    }
                }
            }
            if (this.ht == ((dG[1] ^ hi) ^ hi) && C0073cs.ih % ((dG[4] ^ hi) ^ hi) == 0) {
                if (this.f275bU == ((dG[1] ^ hi) ^ hi)) {
                    C0011ak.b((dG[58] ^ hi) ^ hi, this.gV - ((dG[27] ^ hi) ^ hi), (this.gq - (this.eL / ((dG[4] ^ hi) ^ hi))) + ((dG[16] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi);
                    C0011ak.b((dG[58] ^ hi) ^ hi, this.gV + ((dG[9] ^ hi) ^ hi), (this.gq - (this.eL / ((dG[4] ^ hi) ^ hi))) + ((dG[20] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi);
                } else {
                    C0011ak.b((dG[58] ^ hi) ^ hi, this.gV + ((dG[27] ^ hi) ^ hi), (this.gq - (this.eL / ((dG[4] ^ hi) ^ hi))) + ((dG[16] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi);
                    C0011ak.b((dG[58] ^ hi) ^ hi, this.gV - ((dG[9] ^ hi) ^ hi), (this.gq - (this.eL / ((dG[4] ^ hi) ^ hi))) + ((dG[20] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi);
                }
            }
            if (this.ht == 0 && C0073cs.ih % ((dG[4] ^ hi) ^ hi) == 0) {
                if (this.f275bU == ((dG[1] ^ hi) ^ hi)) {
                    C0011ak.b((dG[58] ^ hi) ^ hi, this.gV - ((dG[27] ^ hi) ^ hi), (this.gq - (this.eL / ((dG[4] ^ hi) ^ hi))) + ((dG[16] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi);
                    C0011ak.b((dG[58] ^ hi) ^ hi, this.gV + ((dG[9] ^ hi) ^ hi), (this.gq - (this.eL / ((dG[4] ^ hi) ^ hi))) + ((dG[20] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi);
                } else {
                    C0011ak.b((dG[58] ^ hi) ^ hi, this.gV + ((dG[27] ^ hi) ^ hi), (this.gq - (this.eL / ((dG[4] ^ hi) ^ hi))) + ((dG[16] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi);
                    C0011ak.b((dG[58] ^ hi) ^ hi, this.gV - ((dG[9] ^ hi) ^ hi), (this.gq - (this.eL / ((dG[4] ^ hi) ^ hi))) + ((dG[20] ^ hi) ^ hi), (dG[1] ^ hi) ^ hi);
                }
            }
            this.aj = System.currentTimeMillis();
            C0007ag.k(new StringBuffer().append(Y.b("HUYI]E\u0015\u0000\u0006\u0012N\t\t\b\u0017\u0004$\u0014\u0014\u0002\u001aE")).append(this.f304gu).append(Y.b("7")).append(this.ht).toString());
            if (this.aj - this.aH > this.hE || this.aj - this.aH > 10000) {
                C0007ag.k(new StringBuffer().append(Y.b("T_PGPER\u0001\t\u0018\u000b\f$\u0004\b\n\u001aU\t\b\u0006\u0002R\u0017\u0007\u001b\tG")).append(this.f304gu).toString());
                gL();
                this.bN = (dG[0] ^ hi) ^ hi;
                if (this.cA) {
                    if (this.ht == ((dG[4] ^ hi) ^ hi)) {
                        C0007ag.k(new StringBuffer().append(Y.b("T_PGQE)\u0002\r(N\u001f\t\u001cR\u000b\tU\u0016\b\u0006\u0002RO")).append((int) m206c().f258d.h).toString());
                        m206c().a(C0075cu.f404a[m206c().f258d.h], i53 == 0 ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi);
                    }
                    if (this.ht == ((dG[1] ^ hi) ^ hi)) {
                        C0007ag.k(new StringBuffer().append(Y.b("T_PGQE)\u0002\r(N\t\t\b\u0017\fH\r\u0001\t\u000fE")).append((int) m206c().f258d.h).toString());
                        this.aK = (dG[1] ^ hi) ^ hi;
                        m206c().a(C0075cu.f404a[m206c().f258d.h], i53 == 0 ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi);
                    }
                    if (this.ht == 0) {
                        C0007ag.k(new StringBuffer().append(Y.b("T_PGQE)\u0002\r(N\t\t\b\u0017\fH\r\u0001\t\u000fE")).append((int) m206c().f258d.h).toString());
                        m206c().a(C0075cu.f404a[m206c().f258d.h], i53 == 0 ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi);
                    }
                    if (m206c().f258d.h >= ((dG[60] ^ hi) ^ hi) && m206c().f258d.h <= ((dG[61] ^ hi) ^ hi)) {
                        C0014an.a().b(((dG[5] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
                    }
                    i3 = m206c().f258d.h;
                } else {
                    if (this.ht == ((dG[4] ^ hi) ^ hi)) {
                        a(C0075cu.f404a[this.f314cr], i53 == 0 ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi);
                        C0007ag.k(new StringBuffer().append(Y.b("T_PGYUR\u0017\t\fN\u0003\tE\n\u0000\u0006\u0012NVYTROH")).append(this.f314cr).toString());
                    }
                    if (this.ht == ((dG[1] ^ hi) ^ hi)) {
                        a(C0075cu.f404a[this.f314cr], i53 == 0 ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi);
                        C0007ag.k(new StringBuffer().append(Y.b("T_PGYUR,7;/*-&R\u0017\u0007\u001b\tGZW@OHU")).append(this.f314cr).toString());
                    }
                    if (this.ht == 0) {
                        a(C0075cu.f404a[this.f314cr], i53 == 0 ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi);
                        C0007ag.k(new StringBuffer().append(Y.b("T_PGYURO+*:5),6.<U\u0016\b\u0006\u0002R\\[FNGH")).append(this.f314cr).toString());
                    }
                    i3 = this.f314cr;
                }
                if (this.ht == ((dG[4] ^ hi) ^ hi) && this.hw != ((dG[23] ^ hi) ^ hi) && this.hw != ((dG[2] ^ hi) ^ hi) && (i3 < ((dG[60] ^ hi) ^ hi) || i3 > ((dG[61] ^ hi) ^ hi))) {
                    C0075cu.m227a().o(this.gV, this.gq);
                }
                C0007ag.k(Y.b("T_PGYTR'\u0007\u0095\u0000G\u001c\r\u0092\u0001\u0000U\u001d\f\u0001\t\u001eO\u0006\u001a\u001aG\u000e\n\u0011\u001a\u001bUCGH6&.&1"));
            }
            this.gw += (dG[1] ^ hi) ^ hi;
            if (this.gw == ((dG[56] ^ hi) ^ hi)) {
                gL();
                return;
            }
            return;
        }
        if (this.cD) {
            cm();
            cM();
            this.h = null;
            this.f232a = null;
            this.gZ += (dG[1] ^ hi) ^ hi;
            if (C0023aw.a(this.gV, this.gq - this.eL, (dG[62] ^ hi) ^ hi)) {
                gL();
                return;
            }
            if (this.gZ == ((dG[29] ^ hi) ^ hi)) {
                this.aH = System.currentTimeMillis();
            }
            C0007ag.k(new StringBuffer().append(Y.b("T_PGYTR\bẻ\u001b\tG\u0019\u0010\u0013O\u000b\u0014\u001bG\u0003\f\u001c\u0007H\u001e\u0006\u000eHE")).append(this.f304gu).toString());
            if (this.gZ <= ((dG[29] ^ hi) ^ hi)) {
                if (this.hw != ((dG[23] ^ hi) ^ hi)) {
                    this.hw = (dG[17] ^ hi) ^ hi;
                }
                this.dy = (dG[45] ^ hi) ^ hi;
                this.gq += this.dy;
                this.gE = (dG[19] ^ hi) ^ hi;
                return;
            }
            this.aj = System.currentTimeMillis();
            if (this.aj - this.aH <= this.hE && this.aj - this.aH <= 10000) {
                this.gE = (dG[12] ^ hi) ^ hi;
                if (this.ht == 0 && C0073cs.ih % ((dG[17] ^ hi) ^ hi) == 0) {
                    C0011ak.b((dG[63] ^ hi) ^ hi, this.gV, this.gq - this.eL, (dG[4] ^ hi) ^ hi);
                }
                if (C0023aw.f175h == ((dG[57] ^ hi) ^ hi) && ((this.ht == ((dG[4] ^ hi) ^ hi) || this.ht == ((dG[1] ^ hi) ^ hi)) && C0073cs.ih % ((dG[17] ^ hi) ^ hi) == 0)) {
                    C0011ak.b((dG[63] ^ hi) ^ hi, this.gV, this.gq - this.eL, (dG[4] ^ hi) ^ hi);
                }
                this.gw += (dG[1] ^ hi) ^ hi;
                if (this.gw == ((dG[56] ^ hi) ^ hi)) {
                    gL();
                    return;
                }
                return;
            }
            C0007ag.k(new StringBuffer().append(Y.b("T_PGYWR\u0004ỗ\u0001N\u0013\u0000\u009f\u0011O\u001b\u001e\u0007\u000b\u0004ER\u001e\u001d\u0014N\u0004\t\u0010R\u0004\u0001\u001b\u0006G\u0003\r\u001bOa3\">H")).append(this.f304gu).toString());
            this.cD = (dG[0] ^ hi) ^ hi;
            if (this.cA) {
                this.aK = (dG[1] ^ hi) ^ hi;
                boolean zA = C0023aw.a(m206c().gV, m206c().gq, (dG[4] ^ hi) ^ hi);
                this.bO = (dG[1] ^ hi) ^ hi;
                a(C0075cu.f404a[m206c().f258d.h], zA ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi);
                return;
            }
            if (C0023aw.f175h == ((dG[57] ^ hi) ^ hi)) {
                this.aK = (dG[1] ^ hi) ^ hi;
                this.bO = (dG[1] ^ hi) ^ hi;
                a(C0075cu.f404a[this.f314cr], C0023aw.a(this.gV, this.gq, (dG[4] ^ hi) ^ hi) ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi);
                return;
            }
            return;
        }
        if (this.cA && C0073cs.cS) {
            if (this.f254m == null || this.f254m.hf < 0 || this.f254m.gV <= ((dG[24] ^ hi) ^ hi) || this.f254m.gV >= C0023aw.eq - ((dG[24] ^ hi) ^ hi) || c() != null || b() != null || m205D() || C0023aw.f175h == ((dG[64] ^ hi) ^ hi) || C0023aw.f175h == ((dG[65] ^ hi) ^ hi) || C0073cs.f345a.f121m.size() <= 0 || C0075cu.m227a().f399a != null) {
                this.f317I = null;
            } else {
                int iAbs = Math.abs(this.gV - this.f254m.gV);
                int iAbs2 = Math.abs(this.gq - this.f254m.gq);
                if (iAbs >= ((dG[54] ^ hi) ^ hi) || iAbs2 >= ((dG[44] ^ hi) ^ hi)) {
                    this.f317I = null;
                } else {
                    if (this.f317I == null) {
                        this.f317I = new C0063ci(aM.fq, (dG[66] ^ hi) ^ hi);
                        this.f317I.br = (dG[0] ^ hi) ^ hi;
                    }
                    this.f317I.dm = this.f254m.gV - C0075cu.iR;
                    this.f317I.dn = ((this.f254m.gq - this.f254m.eL) - ((dG[36] ^ hi) ^ hi)) - C0075cu.iW;
                }
            }
        }
        if (this.cI) {
            gJ();
        }
        if (this.bn) {
            return;
        }
        if (this.f234a != null) {
            this.f234a.hC();
        }
        if (this.bB > 0) {
            this.bB -= (dG[1] ^ hi) ^ hi;
        }
        if (this.af > 0 && C0073cs.ih % ((dG[4] ^ hi) ^ hi) == 0) {
            this.af = (byte) (this.af - ((dG[1] ^ hi) ^ hi));
            if (this.af == ((dG[36] ^ hi) ^ hi) || this.af == ((dG[54] ^ hi) ^ hi)) {
                this.af = ((dG[0] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0;
            }
        }
        cM();
        if (this.d != null) {
            if (this.ha != 0) {
                this.ha -= (dG[1] ^ hi) ^ hi;
            }
            if (this.ha == 0) {
                this.d.dS = this.f275bU == ((dG[1] ^ hi) ^ hi) ? this.gV - ((dG[36] ^ hi) ^ hi) : this.gV + ((dG[36] ^ hi) ^ hi);
                this.d.dY = this.gq - ((dG[54] ^ hi) ^ hi);
                int i54 = this.d.dS - this.d.f205do;
                int i55 = this.d.dY - this.d.dq;
                this.d.f205do += i54 / ((dG[5] ^ hi) ^ hi);
                this.d.dq += i55 / ((dG[5] ^ hi) ^ hi);
                this.d.dO = this.f275bU;
            }
        }
        if (this.f256a != null) {
            this.f256a.fE();
        }
        if (this.a != null) {
            this.a.eQ();
        }
        cm();
        if (this.hD != 0) {
            if (C0073cs.ih % ((dG[2] ^ hi) ^ hi) == 0) {
                C0068cn.a(new C0069co((dG[12] ^ hi) ^ hi, this.gV, this.gq + ((dG[10] ^ hi) ^ hi), (dG[17] ^ hi) ^ hi, (dG[2] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi));
                return;
            }
            return;
        }
        if (this.bR || this.cz) {
            return;
        }
        if (this.bc) {
            if (this.l != null && (this.l.hw == ((dG[23] ^ hi) ^ hi) || this.l.hw == ((dG[2] ^ hi) ^ hi))) {
                gA();
            }
            if (this.f249f != null && this.f249f.jL == ((dG[1] ^ hi) ^ hi)) {
                gA();
            }
            if (this.cA && this.hw == ((dG[4] ^ hi) ^ hi) && this.f232a != null) {
                this.bc = (dG[0] ^ hi) ^ hi;
                this.l = null;
                this.f249f = null;
            }
            if (C0023aw.a(this.gV, this.gq, (dG[4] ^ hi) ^ hi)) {
                this.gE = (dG[14] ^ hi) ^ hi;
                return;
            } else {
                this.gE = (dG[37] ^ hi) ^ hi;
                return;
            }
        }
        if (this.aN > 0) {
            for (int i56 = (dG[0] ^ hi) ^ hi; i56 < this.L.size(); i56++) {
                bG bGVar = (bG) this.L.elementAt(i56);
                if (C0073cs.cP) {
                    this.aN += (long) bGVar.q;
                    this.aF += (long) bGVar.q;
                }
            }
            if (this.dz > 0 && C0073cs.cT) {
                this.aN += (long) this.dz;
            }
            if (this.dx > 0 && C0073cs.cT) {
                this.aF += (long) this.dx;
            }
            if (this.aN > this.ar) {
                this.aN = this.ar;
            }
            if (this.aF > this.aE) {
                this.aF = this.aE;
            }
        }
        if (this.bY) {
            C0075cu.f408bV = this.gV - C0075cu.cu;
            C0075cu.f363do = (this.gq - C0075cu.di) - ((dG[1] ^ hi) ^ hi);
            if (!C0073cs.br) {
                C0075cu.f408bV += C0075cu.bu * this.f275bU;
            }
        }
        int i57 = this.cJ + ((dG[1] ^ hi) ^ hi);
        int i58 = dG[24] ^ hi;
        int i59 = hi;
        this.cJ = i57 % (i58 ^ i59);
        if (this.cA) {
            if (this.f254m != null && !C0075cu.Z.contains(this.f254m)) {
                this.f254m = null;
            }
            if (this.gV < ((dG[8] ^ hi) ^ hi)) {
                this.dA = (dG[0] ^ hi) ^ hi;
                this.gV = (dG[8] ^ hi) ^ hi;
            } else {
                int i60 = this.gV;
                int i61 = C0023aw.eq;
                int i62 = dG[8] ^ hi;
                i59 = hi;
                if (i60 > i61 - (i62 ^ i59)) {
                    int i63 = C0023aw.eq;
                    int i64 = dG[8] ^ hi;
                    i59 = hi;
                    this.gV = i63 - (i64 ^ i59);
                    this.dA = (dG[0] ^ hi) ^ hi;
                }
            }
            if (!ca && u()) {
                C0014an.a().dJ();
                if (C0023aw.j()) {
                    C0014an.a().dQ();
                    ca = (dG[1] ^ hi) ^ hi;
                } else {
                    C0014an.a().dD();
                }
                cs = (dG[1] ^ hi) ^ hi;
                ca = (dG[1] ^ hi) ^ hi;
                C0073cs.cu();
                C0073cs.cE();
                cB.Z();
                return;
            }
            if (this.hw != ((dG[5] ^ hi) ^ hi) && C0007ag.j(this.gV - this.gv) + C0007ag.j(this.gq - this.gm) >= ((dG[58] ^ hi) ^ hi) && this.gq - this.gm <= 0 && this.cA) {
                C0014an.a().dJ();
            }
            if (this.f310cC) {
                this.f232a = null;
            }
            if (this.f232a != null) {
                if (m201h(this.gV - this.f232a.bC) > ((dG[14] ^ hi) ^ hi) || m201h(this.gq - this.f232a.bH) > ((dG[14] ^ hi) ^ hi)) {
                    this.f275bU = this.f232a.bC > this.gV ? (dG[1] ^ hi) ^ hi : (dG[6] ^ hi) ^ hi;
                    if (C0023aw.a(this.gV, this.gq, (dG[4] ^ hi) ^ hi)) {
                        this.hw = (dG[4] ^ hi) ^ hi;
                        if (this.f232a != null) {
                            this.dA = this.cn * this.f275bU;
                            this.dy = (dG[0] ^ hi) ^ hi;
                        }
                        if (m201h(this.gV - this.f232a.bC) <= ((dG[8] ^ hi) ^ hi)) {
                            if (this.f232a.bH <= this.gq) {
                                aY.a();
                                this.gV = this.f232a.bC;
                                this.hw = (dG[8] ^ hi) ^ hi;
                                this.dy = (dG[67] ^ hi) ^ hi;
                                this.dA = (dG[0] ^ hi) ^ hi;
                            } else if (this.f232a.bH > this.gq) {
                                int i65 = (dG[0] ^ hi) ^ hi;
                                int i66 = this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[1] ^ hi) ^ hi : (dG[6] ^ hi) ^ hi;
                                for (int i67 = (dG[0] ^ hi) ^ hi; i67 < ((dG[4] ^ hi) ^ hi); i67++) {
                                    if (C0023aw.a(this.f232a.bC + (this.fl * i66), this.gq + (this.cu * i67), (dG[4] ^ hi) ^ hi)) {
                                        i65 = (dG[1] ^ hi) ^ hi;
                                        break;
                                    }
                                }
                                if (i65 != 0) {
                                    this.f232a = null;
                                    C0075cu.f383a.dA = (dG[0] ^ hi) ^ hi;
                                    this.hw = (dG[1] ^ hi) ^ hi;
                                    int i68 = (dG[0] ^ hi) ^ hi;
                                    this.dy = i68;
                                    this.dA = i68;
                                    cI();
                                } else {
                                    aY.a();
                                    this.gV = this.f232a.bC;
                                    this.hw = (dG[8] ^ hi) ^ hi;
                                    this.dy = (dG[67] ^ hi) ^ hi;
                                    this.dA = (dG[0] ^ hi) ^ hi;
                                    C0007ag.k(Y.b("\"\u0000\u0003G\u0004\u0010\u001c"));
                                }
                            }
                        }
                        if (this.f275bU == ((dG[1] ^ hi) ^ hi)) {
                            int i69 = this.gV + this.fl;
                            int i70 = this.gq - this.cu;
                            int i71 = dG[5] ^ hi;
                            i59 = hi;
                            if (C0023aw.a(i69, i70, i71 ^ i59)) {
                                this.dA = this.cn * this.f275bU;
                                this.hw = (dG[8] ^ hi) ^ hi;
                                this.dy = (dG[67] ^ hi) ^ hi;
                            }
                        } else {
                            int i72 = (this.gV - this.fl) - ((dG[1] ^ hi) ^ hi);
                            int i73 = this.gq - this.cu;
                            int i74 = dG[16] ^ hi;
                            i59 = hi;
                            if (C0023aw.a(i72, i73, i74 ^ i59)) {
                                this.dA = this.cn * this.f275bU;
                                this.hw = (dG[8] ^ hi) ^ hi;
                                this.dy = (dG[67] ^ hi) ^ hi;
                            }
                        }
                    } else {
                        int i75 = this.f232a.bH;
                        int i76 = this.gq;
                        int i77 = dG[8] ^ hi;
                        i59 = hi;
                        if (i75 < i76 + (i77 ^ i59)) {
                            this.hw = (dG[8] ^ hi) ^ hi;
                            this.dy = (dG[67] ^ hi) ^ hi;
                            if (m201h(this.gq - this.f232a.bH) <= ((dG[8] ^ hi) ^ hi)) {
                                this.gq = this.f232a.bH;
                                this.dy = (dG[0] ^ hi) ^ hi;
                            }
                            if (m201h(this.gV - this.f232a.bC) <= ((dG[8] ^ hi) ^ hi)) {
                                this.dA = (dG[0] ^ hi) ^ hi;
                            } else {
                                this.dA = this.cn * this.f275bU;
                            }
                        } else {
                            int i78 = this.gV;
                            int i79 = this.gq;
                            int i80 = dG[4] ^ hi;
                            i59 = hi;
                            if (C0023aw.a(i78, i79, i80 ^ i59)) {
                                this.f232a = null;
                                C0075cu.f383a.dA = (dG[0] ^ hi) ^ hi;
                                this.hw = (dG[1] ^ hi) ^ hi;
                                i59 = (dG[0] ^ hi) ^ hi;
                                this.dy = i59;
                                this.dA = i59;
                                cI();
                            } else {
                                if (this.hw == ((dG[8] ^ hi) ^ hi) || this.hw == ((dG[4] ^ hi) ^ hi)) {
                                    this.dy = (dG[0] ^ hi) ^ hi;
                                }
                                this.hw = (dG[5] ^ hi) ^ hi;
                            }
                        }
                        if (this.f232a.bH > this.gq) {
                            if (this.f275bU == ((dG[1] ^ hi) ^ hi)) {
                                int i81 = this.gV + this.fl;
                                int i82 = this.gq - this.cu;
                                int i83 = dG[5] ^ hi;
                                i59 = hi;
                                if (C0023aw.a(i81, i82, i83 ^ i59)) {
                                    i59 = (dG[0] ^ hi) ^ hi;
                                    this.dy = i59;
                                    this.dA = i59;
                                    this.hw = (dG[5] ^ hi) ^ hi;
                                    this.f232a = null;
                                    C0075cu.f383a.dA = (dG[0] ^ hi) ^ hi;
                                    cI();
                                }
                            } else {
                                int i84 = (this.gV - this.fl) - ((dG[1] ^ hi) ^ hi);
                                int i85 = this.gq - this.cu;
                                int i86 = dG[16] ^ hi;
                                i59 = hi;
                                if (C0023aw.a(i84, i85, i86 ^ i59)) {
                                    i59 = (dG[0] ^ hi) ^ hi;
                                    this.dy = i59;
                                    this.dA = i59;
                                    this.hw = (dG[5] ^ hi) ^ hi;
                                    this.f232a = null;
                                    C0075cu.f383a.dA = (dG[0] ^ hi) ^ hi;
                                    cI();
                                }
                            }
                        }
                    }
                } else {
                    this.gV = (this.f232a.bC + this.gV) / ((dG[4] ^ hi) ^ hi);
                    this.gq = this.f232a.bH;
                    this.f232a = null;
                    C0075cu.f383a.dA = (dG[0] ^ hi) ^ hi;
                    cI();
                    i59 = (dG[0] ^ hi) ^ hi;
                    this.dy = i59;
                    this.dA = i59;
                    if ((C0023aw.g(this.gV, this.gq) & ((dG[4] ^ hi) ^ hi)) == ((dG[4] ^ hi) ^ hi)) {
                        this.hw = (dG[1] ^ hi) ^ hi;
                    } else {
                        db();
                        di();
                    }
                    C0014an.a().dJ();
                }
            }
            df();
        } else {
            cd();
            if (this.hw == ((dG[1] ^ hi) ^ hi) || this.hw == ((dG[18] ^ hi) ^ hi)) {
                int i87 = (dG[0] ^ hi) ^ hi;
                if (this.f232a == null) {
                    i87 = (dG[1] ^ hi) ^ hi;
                } else if (m201h(this.f232a.bC - this.gV) < ((dG[26] ^ hi) ^ hi) && m201h(this.f232a.bH - this.gq) < ((dG[31] ^ hi) ^ hi)) {
                    this.gV = this.f232a.bC;
                    this.gq = this.f232a.bH;
                    this.f232a = null;
                    if ((C0023aw.g(this.gV, this.gq) & ((dG[4] ^ hi) ^ hi)) == ((dG[4] ^ hi) ^ hi)) {
                        this.hw = (dG[1] ^ hi) ^ hi;
                        this.dD = (dG[0] ^ hi) ^ hi;
                        C0073cs.a().b((dG[6] ^ hi) ^ hi, this.gV - ((dG[68] ^ hi) ^ hi), this.gq);
                        C0073cs c0073csA = C0073cs.a();
                        int i88 = (dG[1] ^ hi) ^ hi;
                        int i89 = this.gV - ((dG[16] ^ hi) ^ hi);
                        i59 = this.gq;
                        c0073csA.b(i88, i89, i59);
                    } else {
                        this.hw = (dG[5] ^ hi) ^ hi;
                        this.dy = (dG[0] ^ hi) ^ hi;
                        this.f276dF = (dG[0] ^ hi) ^ hi;
                    }
                    i87 = (dG[1] ^ hi) ^ hi;
                } else if ((this.gT == ((dG[8] ^ hi) ^ hi) || this.gE == ((dG[16] ^ hi) ^ hi)) && this.f320R.size() > 0) {
                    i87 = (dG[1] ^ hi) ^ hi;
                } else if (this.gq == this.f232a.bH) {
                    if (this.gV != this.f232a.bC) {
                        this.gV = (this.gV + this.f232a.bC) / ((dG[4] ^ hi) ^ hi);
                        int i90 = C0073cs.ih % ((dG[2] ^ hi) ^ hi);
                        int i91 = dG[4] ^ hi;
                        i59 = hi;
                        this.gE = i90 + (i91 ^ i59);
                    }
                } else if (this.gq < this.f232a.bH) {
                    this.gE = (dG[7] ^ hi) ^ hi;
                    this.gV = (this.gV + this.f232a.bC) / ((dG[4] ^ hi) ^ hi);
                    if (this.dy < 0) {
                        this.dy = (dG[0] ^ hi) ^ hi;
                    }
                    this.gq += this.dy;
                    if ((C0023aw.g(this.gV, this.gq) & ((dG[4] ^ hi) ^ hi)) == ((dG[4] ^ hi) ^ hi)) {
                        C0073cs.a().b((dG[6] ^ hi) ^ hi, this.gV - ((dG[68] ^ hi) ^ hi), this.gq);
                        C0073cs.a().b((dG[1] ^ hi) ^ hi, this.gV - ((dG[16] ^ hi) ^ hi), this.gq);
                    }
                    int i92 = this.dy;
                    int i93 = dG[1] ^ hi;
                    i59 = hi;
                    this.dy = i92 + (i93 ^ i59);
                    if (this.dy > ((dG[14] ^ hi) ^ hi)) {
                        int i94 = this.gq + this.f232a.bH;
                        int i95 = dG[4] ^ hi;
                        i59 = hi;
                        this.gq = i94 / (i95 ^ i59);
                    }
                } else {
                    this.gE = (dG[19] ^ hi) ^ hi;
                    this.gV = (this.gV + this.f232a.bC) / ((dG[4] ^ hi) ^ hi);
                    int i96 = this.gq + this.f232a.bH;
                    int i97 = dG[4] ^ hi;
                    i59 = hi;
                    this.gq = i96 / (i97 ^ i59);
                }
                if (i87 != 0 && this.f320R.size() > 0) {
                    this.f232a = (cR) this.f320R.firstElement();
                    this.f320R.removeElementAt((dG[0] ^ hi) ^ hi);
                    if (this.f232a.bB == ((dG[4] ^ hi) ^ hi)) {
                        int i98 = this.gV;
                        int i99 = this.gq;
                        int i100 = dG[7] ^ hi;
                        i59 = hi;
                        if ((C0023aw.g(i98, i99 + (i100 ^ i59)) & ((dG[4] ^ hi) ^ hi)) != ((dG[4] ^ hi) ^ hi)) {
                            this.hw = (dG[8] ^ hi) ^ hi;
                            this.f276dF = (dG[0] ^ hi) ^ hi;
                            this.bF = (dG[0] ^ hi) ^ hi;
                            this.dA = (-(this.gV - this.f232a.bC)) / ((dG[8] ^ hi) ^ hi);
                            int i101 = -(this.gq - this.f232a.bH);
                            int i102 = dG[8] ^ hi;
                            i59 = hi;
                            this.dy = i101 / (i102 ^ i59);
                            if (this.gV - this.f232a.bC > 0) {
                                this.f275bU = (dG[6] ^ hi) ^ hi;
                            } else if (this.gV - this.f232a.bC < 0) {
                                this.f275bU = (dG[1] ^ hi) ^ hi;
                            }
                        } else {
                            this.hw = (dG[4] ^ hi) ^ hi;
                            if (this.gV - this.f232a.bC > 0) {
                                this.f275bU = (dG[6] ^ hi) ^ hi;
                            } else if (this.gV - this.f232a.bC < 0) {
                                this.f275bU = (dG[1] ^ hi) ^ hi;
                            }
                            this.dA = this.cn * this.f275bU;
                            this.dy = (dG[0] ^ hi) ^ hi;
                        }
                    } else if (this.f232a.bB == ((dG[17] ^ hi) ^ hi)) {
                        if ((C0023aw.g(this.gV, this.gq + ((dG[9] ^ hi) ^ hi)) & ((dG[4] ^ hi) ^ hi)) != ((dG[4] ^ hi) ^ hi)) {
                            this.hw = (dG[8] ^ hi) ^ hi;
                            this.f276dF = (dG[0] ^ hi) ^ hi;
                            this.bF = (dG[0] ^ hi) ^ hi;
                            this.dA = (-(this.gV - this.f232a.bC)) / ((dG[8] ^ hi) ^ hi);
                            int i103 = -(this.gq - this.f232a.bH);
                            int i104 = dG[8] ^ hi;
                            i59 = hi;
                            this.dy = i103 / (i104 ^ i59);
                            if (this.gV - this.f232a.bC > 0) {
                                this.f275bU = (dG[6] ^ hi) ^ hi;
                            } else if (this.gV - this.f232a.bC < 0) {
                                this.f275bU = (dG[1] ^ hi) ^ hi;
                            }
                        } else {
                            this.hw = (dG[17] ^ hi) ^ hi;
                            C0073cs.a().b((dG[6] ^ hi) ^ hi, this.gV - ((dG[68] ^ hi) ^ hi), this.gq);
                            C0073cs.a().b((dG[1] ^ hi) ^ hi, this.gV - ((dG[16] ^ hi) ^ hi), this.gq);
                            if (this.gV - this.f232a.bC > 0) {
                                this.f275bU = (dG[6] ^ hi) ^ hi;
                            } else if (this.gV - this.f232a.bC < 0) {
                                this.f275bU = (dG[1] ^ hi) ^ hi;
                            }
                            int iM201h = m201h(this.gV - this.f232a.bC);
                            int i105 = dG[8] ^ hi;
                            i59 = hi;
                            this.dA = (iM201h / (i105 ^ i59)) * this.f275bU;
                            this.dy = (dG[69] ^ hi) ^ hi;
                        }
                    } else if (this.f232a.bB == ((dG[5] ^ hi) ^ hi)) {
                        this.hw = (dG[5] ^ hi) ^ hi;
                        if (this.gV - this.f232a.bC > 0) {
                            this.f275bU = (dG[6] ^ hi) ^ hi;
                        } else if (this.gV - this.f232a.bC < 0) {
                            this.f275bU = (dG[1] ^ hi) ^ hi;
                        }
                        int iM201h2 = m201h(this.gV - this.f232a.bC);
                        int i106 = dG[21] ^ hi;
                        i59 = hi;
                        this.dA = (iM201h2 / (i106 ^ i59)) * this.f275bU;
                        this.dy = (dG[0] ^ hi) ^ hi;
                    } else {
                        this.gV = this.f232a.bC;
                        this.gq = this.f232a.bH;
                        this.f232a = null;
                    }
                }
            }
        }
        switch (this.hw) {
            case 1:
                ca();
                break;
            case 2:
                cS();
                break;
            case 3:
                cp();
                break;
            case 4:
                cW();
                break;
            case 5:
                bT();
                break;
            case 6:
                if (this.f280aw <= 0) {
                    this.gE = (dG[0] ^ hi) ^ hi;
                } else if (this.gT == ((dG[8] ^ hi) ^ hi)) {
                    this.gV += this.dA;
                } else if (this.gE <= ((dG[1] ^ hi) ^ hi)) {
                    int i107 = this.f276dF;
                    int i108 = dG[1] ^ hi;
                    i59 = hi;
                    this.f276dF = i107 + (i108 ^ i59);
                    if (this.f276dF > ((dG[18] ^ hi) ^ hi)) {
                        this.gE = (dG[0] ^ hi) ^ hi;
                    } else {
                        this.gE = (dG[1] ^ hi) ^ hi;
                    }
                    if (this.f276dF > ((dG[8] ^ hi) ^ hi)) {
                        this.f276dF = (dG[0] ^ hi) ^ hi;
                    }
                }
                if (this.gE != ((dG[19] ^ hi) ^ hi) && this.gE != ((dG[7] ^ hi) ^ hi)) {
                    int i109 = this.gV;
                    int i110 = this.gq;
                    int i111 = dG[1] ^ hi;
                    i59 = hi;
                    if ((C0023aw.g(i109, i110 + (i111 ^ i59)) & ((dG[4] ^ hi) ^ hi)) != ((dG[4] ^ hi) ^ hi)) {
                        this.dA = (dG[0] ^ hi) ^ hi;
                        this.dy = (dG[0] ^ hi) ^ hi;
                        this.hw = (dG[5] ^ hi) ^ hi;
                        this.gE = (dG[19] ^ hi) ^ hi;
                    }
                }
                if (!this.cA) {
                    int i112 = this.dD;
                    int i113 = dG[1] ^ hi;
                    i59 = hi;
                    this.dD = i112 + (i113 ^ i59);
                    if (this.dD > ((dG[8] ^ hi) ^ hi)) {
                        int i114 = this.gV;
                        int i115 = this.gq;
                        int i116 = dG[1] ^ hi;
                        i59 = hi;
                        if ((C0023aw.g(i114, i115 + (i116 ^ i59)) & ((dG[4] ^ hi) ^ hi)) != ((dG[4] ^ hi) ^ hi)) {
                            int i117 = this.gq;
                            int i118 = dG[2] ^ hi;
                            i59 = hi;
                            this.gq = i117 + (i118 ^ i59);
                        } else {
                            this.gE = (dG[0] ^ hi) ^ hi;
                        }
                    }
                    if (this.dD > ((dG[70] ^ hi) ^ hi)) {
                        this.dD = (dG[0] ^ hi) ^ hi;
                        this.f232a = null;
                    }
                }
                break;
            case 9:
                bU();
                break;
            case 10:
                cw();
                break;
            case 12:
                dd();
                break;
            case 14:
                int i119 = this.f276dF;
                int i120 = dG[1] ^ hi;
                i59 = hi;
                this.f276dF = i119 + (i120 ^ i59);
                if (this.f276dF > ((dG[36] ^ hi) ^ hi)) {
                    this.f276dF = (dG[0] ^ hi) ^ hi;
                }
                if (this.f276dF % ((dG[20] ^ hi) ^ hi) < ((dG[2] ^ hi) ^ hi)) {
                    this.gE = (dG[0] ^ hi) ^ hi;
                } else {
                    this.gE = (dG[1] ^ hi) ^ hi;
                }
                break;
            case 16:
                cD();
                break;
        }
        if (this.f280aw > 0) {
            this.gE = (dG[9] ^ hi) ^ hi;
            byte b = this.f280aw;
            int i121 = dG[1] ^ hi;
            i59 = hi;
            this.f280aw = (byte) (b - (i121 ^ i59));
        }
        if (this.v != 0 || this.f308H != 0) {
            b(this.v, this.f308H);
            this.v = ((dG[0] ^ hi) ^ hi) == true ? (short) 1 : (short) 0;
            this.f308H = ((dG[0] ^ hi) ^ hi) == true ? (short) 1 : (short) 0;
        }
        if (this.h != null) {
            if (this.h[(dG[0] ^ hi) ^ hi] == 0) {
                short[] sArr = this.h;
                int i122 = (dG[0] ^ hi) ^ hi;
                sArr[i122] = (short) (sArr[i122] + ((dG[1] ^ hi) ^ hi));
                int i123 = (dG[54] ^ hi) ^ hi;
                int i124 = dG[1] ^ hi;
                i59 = hi;
                C0011ak.a(i123, this, i124 ^ i59);
            } else if (this.h[(dG[0] ^ hi) ^ hi] < ((dG[8] ^ hi) ^ hi)) {
                short[] sArr2 = this.h;
                int i125 = (dG[0] ^ hi) ^ hi;
                short s4 = sArr2[i125];
                i59 = (dG[1] ^ hi) ^ hi;
                sArr2[i125] = (short) (s4 + i59);
            } else {
                this.gV = this.h[(dG[1] ^ hi) ^ hi];
                this.gq = this.h[(dG[4] ^ hi) ^ hi];
                this.h = null;
                int i126 = (dG[54] ^ hi) ^ hi;
                int i127 = dG[1] ^ hi;
                i59 = hi;
                C0011ak.a(i126, this, i127 ^ i59);
                if (this.cA) {
                    if ((C0023aw.g(this.gV, this.gq) & ((dG[4] ^ hi) ^ hi)) != ((dG[4] ^ hi) ^ hi)) {
                        this.hw = (dG[5] ^ hi) ^ hi;
                        C0059ce c0059ceM206c = m206c();
                        C0018ar c0018ar = C0075cu.f404a[(dG[71] ^ hi) ^ hi];
                        int i128 = dG[1] ^ hi;
                        i59 = hi;
                        c0059ceM206c.b(c0018ar, i128 ^ i59);
                    } else {
                        C0014an.a().dJ();
                        C0059ce c0059ceM206c2 = m206c();
                        C0018ar c0018ar2 = C0075cu.f404a[(dG[71] ^ hi) ^ hi];
                        int i129 = dG[0] ^ hi;
                        i59 = hi;
                        c0059ceM206c2.b(c0018ar2, i129 ^ i59);
                    }
                }
            }
        }
        if (this.hw != ((dG[8] ^ hi) ^ hi)) {
            this.hO = (dG[0] ^ hi) ^ hi;
        }
        if (this.f247bV) {
            this.gE = (dG[26] ^ hi) ^ hi;
            if (C0073cs.ih % ((dG[5] ^ hi) ^ hi) == 0) {
                int i130 = (dG[1] ^ hi) ^ hi;
                int i131 = this.gV;
                int i132 = this.gq + C0073cs.cF;
                i59 = (dG[1] ^ hi) ^ hi;
                C0011ak.b(i130, i131, i132, i59);
            }
            if (this.cA) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis2 - this.aH >= 1000) {
                    C0007ag.k(new StringBuffer().append(Y.b("MHN")).append((int) this.f258d.g).toString());
                    this.aH = jCurrentTimeMillis2;
                    this.aN += (this.ar * ((long) this.f258d.g)) / 100;
                    this.aF += (this.aE * ((long) this.f258d.g)) / 100;
                    if (this.aN < this.ar) {
                        C0075cu.a(new StringBuffer().append(Y.b("C")).append((this.ar * ((long) this.f258d.g)) / 100).append(Y.b("H")).append(aM.dJ).toString(), this.gV, (this.gq - this.eL) - ((dG[29] ^ hi) ^ hi), (dG[0] ^ hi) ^ hi, (dG[6] ^ hi) ^ hi, (dG[21] ^ hi) ^ hi);
                    }
                    if (this.aF < this.aE) {
                        C0075cu.a(new StringBuffer().append(Y.b("C")).append((this.aE * ((long) this.f258d.g)) / 100).append(Y.b("H")).append(aM.aP).toString(), this.gV, (this.gq - this.eL) - ((dG[29] ^ hi) ^ hi), (dG[0] ^ hi) ^ hi, (dG[72] ^ hi) ^ hi, (dG[8] ^ hi) ^ hi);
                    }
                    C0014an.a().b(((dG[4] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
                }
            }
        }
        if (this.bK) {
            if (this.cA) {
                cs = (dG[1] ^ hi) ^ hi;
                this.hw = (dG[17] ^ hi) ^ hi;
                this.dy = (dG[68] ^ hi) ^ hi;
                if (this.gq <= C0023aw.er - ((dG[73] ^ hi) ^ hi)) {
                    this.bK = (dG[0] ^ hi) ^ hi;
                    cs = (dG[0] ^ hi) ^ hi;
                    this.hw = (dG[5] ^ hi) ^ hi;
                }
            } else {
                this.hw = (dG[17] ^ hi) ^ hi;
                this.dy = (dG[68] ^ hi) ^ hi;
                if (this.gq <= C0023aw.er - ((dG[73] ^ hi) ^ hi)) {
                    this.dy = (dG[0] ^ hi) ^ hi;
                    this.bK = (dG[0] ^ hi) ^ hi;
                    this.dy = (dG[0] ^ hi) ^ hi;
                    this.hw = (dG[1] ^ hi) ^ hi;
                }
            }
        }
        da();
        gr();
        if (this.gD == ((dG[74] ^ hi) ^ hi)) {
            if (C0073cs.ab - this.au > 0) {
                this.hC += (dG[1] ^ hi) ^ hi;
                if (this.hC > this.dH.length - ((dG[1] ^ hi) ^ hi)) {
                    this.hC = (dG[0] ^ hi) ^ hi;
                    this.au = C0073cs.ab + ((long) C0007ag.e((dG[75] ^ hi) ^ hi, (dG[76] ^ hi) ^ hi));
                    this.dH = this.dF;
                    if (C0007ag.g((dG[4] ^ hi) ^ hi) == 0) {
                        this.dH = this.dE;
                    }
                }
            } else {
                this.hC = (dG[0] ^ hi) ^ hi;
            }
        }
        gq();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gE() {
        this.aT = (dG[0] ^ hi) ^ hi;
        this.f267b = null;
    }

    public int G() {
        int i2;
        int i3 = (dG[152] ^ hi) ^ hi;
        try {
            i2 = !this.cA ? (dG[152] ^ hi) ^ hi : (m206c().a(m206c().f240a.a[(dG[5] ^ hi) ^ hi]).eg * ((dG[8] ^ hi) ^ hi)) + ((dG[143] ^ hi) ^ hi);
        } catch (Exception e2) {
            i2 = (dG[152] ^ hi) ^ hi;
        }
        return i2;
    }

    public void gF() {
        if (C0073cs.aJ) {
            return;
        }
        if (C0023aw.a(this.gV, this.gq + ((dG[1] ^ hi) ^ hi), (dG[147] ^ hi) ^ hi)) {
            C0023aw.b(this.gV, this.gq + ((dG[1] ^ hi) ^ hi), (dG[148] ^ hi) ^ hi);
            C0023aw.b(this.gV, this.gq - ((dG[4] ^ hi) ^ hi), (dG[148] ^ hi) ^ hi);
        }
        if (C0023aw.a(this.gV - C0023aw.U, this.gq + ((dG[1] ^ hi) ^ hi), (dG[148] ^ hi) ^ hi)) {
            C0023aw.c(this.gV - C0023aw.U, this.gq + ((dG[1] ^ hi) ^ hi), (dG[148] ^ hi) ^ hi);
            C0023aw.c(this.gV - C0023aw.U, this.gq - ((dG[4] ^ hi) ^ hi), (dG[148] ^ hi) ^ hi);
        }
        if (C0023aw.a(this.gV + C0023aw.U, this.gq + ((dG[1] ^ hi) ^ hi), (dG[148] ^ hi) ^ hi)) {
            C0023aw.c(this.gV + C0023aw.U, this.gq + ((dG[1] ^ hi) ^ hi), (dG[148] ^ hi) ^ hi);
            C0023aw.c(this.gV + C0023aw.U, this.gq - ((dG[4] ^ hi) ^ hi), (dG[148] ^ hi) ^ hi);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A, reason: collision with other method in class */
    public final boolean m199A() {
        if (this.f233a == null) {
            return (dG[0] ^ hi) ^ hi;
        }
        for (int i2 = (dG[0] ^ hi) ^ hi; i2 < this.f233a.length; i2++) {
            if (this.f233a[i2] != null && this.f233a[i2].a.aJ == ((dG[18] ^ hi) ^ hi)) {
                C0014an c0014anA = C0014an.a();
                int i3 = (dG[0] ^ hi) ^ hi;
                int i4 = (dG[1] ^ hi) ^ hi;
                int i5 = (dG[6] ^ hi) ^ hi;
                c0014anA.a(i3 == true ? (byte) 1 : (byte) 0, i4 == true ? (byte) 1 : (byte) 0, i5 == true ? (byte) 1 : (byte) 0, this.f233a[i2].a.O);
                return (dG[1] ^ hi) ^ hi;
            }
        }
        return (dG[0] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void bT() {
        this.bM = (dG[0] ^ hi) ^ hi;
        if (this.f247bV) {
            this.f247bV = (dG[0] ^ hi) ^ hi;
            aY.a();
            C0014an.a().b(((dG[17] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
        }
        this.f276dF += (dG[1] ^ hi) ^ hi;
        this.gV += (this.bF - this.gV) / ((dG[5] ^ hi) ^ hi);
        if (this.f276dF > ((dG[19] ^ hi) ^ hi)) {
            this.gq += (this.dD - this.gq) / ((dG[5] ^ hi) ^ hi);
        } else {
            this.gq += this.f276dF - ((dG[8] ^ hi) ^ hi);
        }
        if (C0007ag.j(this.bF - this.gV) < ((dG[5] ^ hi) ^ hi) && C0007ag.j(this.dD - this.gq) < ((dG[8] ^ hi) ^ hi)) {
            this.gV = this.bF;
            this.gq = this.dD;
            this.hw = (dG[23] ^ hi) ^ hi;
            if (this.cA) {
                C0075cu.m227a().hz();
                C0014an.a().dJ();
            }
        }
        this.gE = (dG[9] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gG() {
        this.cz = (dG[0] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gH() {
        if (I.a != null || C0101x.G) {
            return;
        }
        if (!(m206c().f238b == null && m206c().f256a == null && m206c().a == null && m206c().a() == null) && this.Q.size() == 0) {
            return;
        }
        this.Q.removeAllElements();
        int size = (dG[0] ^ hi) ^ hi;
        int i2 = C0075cu.iR + ((dG[8] ^ hi) ^ hi);
        int i3 = (C0075cu.iR + C0073cs.cl) - ((dG[8] ^ hi) ^ hi);
        int i4 = C0075cu.iW + ((dG[8] ^ hi) ^ hi);
        int i5 = C0075cu.iW + C0075cu.bD;
        for (int i6 = (dG[0] ^ hi) ^ hi; i6 < C0075cu.Z.size(); i6++) {
            C0059ce c0059ce = (C0059ce) C0075cu.Z.elementAt(i6);
            if (c0059ce.hw != ((dG[20] ^ hi) ^ hi) && !c0059ce.cF && i2 <= c0059ce.gV && c0059ce.gV <= i3 && i4 <= c0059ce.gq && c0059ce.gq <= i5 && c0059ce.hf != ((dG[144] ^ hi) ^ hi) && (C0023aw.f175h != ((dG[145] ^ hi) ^ hi) || (C0023aw.f175h == ((dG[145] ^ hi) ^ hi) && m206c().gq > ((dG[146] ^ hi) ^ hi)))) {
                this.Q.addElement(c0059ce);
                if (this.f254m != null && c0059ce.equals(this.f254m)) {
                    size = this.Q.size();
                }
            }
        }
        if (this.cA && m205D()) {
            C0007ag.k(Y.b("\u000b\u001aN\u0013\u0000\u0000R\u001b\t\u001bN\u0004\u0007\u000b\u0015O\u0006\u0012\u001b\b\u0001"));
            for (int i7 = (dG[0] ^ hi) ^ hi; i7 < C0075cu.f380ae.size(); i7++) {
                cO cOVar = (cO) C0075cu.f380ae.elementAt(i7);
                C0075cu.m227a();
                if (C0075cu.a(cOVar)) {
                    C0007ag.k(Y.b("\u000b\u001aN\u0013\u0000\u0000R\u001b\t\u001bN\b\u0006\u0002R\u001e\u001d\u0014\u0007"));
                    this.Q.addElement(cOVar);
                    if (this.f242e != null) {
                        size = this.Q.size();
                    }
                } else {
                    C0007ag.k(Y.b("\u0003\u001d\u0001\t\u000fE\u0006\u0007\rU\u001a\u0006\u0006E\u0011\u0000\u0006\u0012N\u0016\u001d\u0004\u001b"));
                    this.f242e = null;
                }
            }
            this.c = null;
            this.f294a = null;
            if (this.Q.size() > 0) {
                if (size >= this.Q.size()) {
                    size = (dG[0] ^ hi) ^ hi;
                }
                a(this.Q.elementAt(size));
                return;
            } else {
                this.f242e = null;
                gt();
                this.f254m = null;
                this.f294a = null;
                f285cp = (dG[0] ^ hi) ^ hi;
                return;
            }
        }
        for (int i8 = (dG[0] ^ hi) ^ hi; i8 < C0075cu.ad.size(); i8++) {
            cF cFVar = (cF) C0075cu.ad.elementAt(i8);
            if (i2 <= cFVar.bC && cFVar.bC <= i3 && i4 <= cFVar.bH && cFVar.bH <= i5) {
                this.Q.addElement(cFVar);
                if (this.f294a != null && cFVar.equals(this.f294a)) {
                    size = this.Q.size();
                }
            }
        }
        for (int i9 = (dG[0] ^ hi) ^ hi; i9 < C0075cu.f380ae.size(); i9++) {
            cO cOVar2 = (cO) C0075cu.f380ae.elementAt(i9);
            if (cOVar2.jL != ((dG[1] ^ hi) ^ hi) && cOVar2.jL != 0 && i2 <= cOVar2.f205do && cOVar2.f205do <= i3 && i4 <= cOVar2.dq && cOVar2.dq <= i5) {
                this.Q.addElement(cOVar2);
                if (this.f242e != null && cOVar2.equals(this.f242e)) {
                    size = this.Q.size();
                }
            }
        }
        for (int i10 = (dG[0] ^ hi) ^ hi; i10 < C0075cu.ab.size(); i10++) {
            cW cWVar = (cW) C0075cu.ab.elementAt(i10);
            if (cWVar.hw != ((dG[20] ^ hi) ^ hi) && i2 <= cWVar.gV && cWVar.gV <= i3 && i4 <= cWVar.gq && cWVar.gq <= i5) {
                this.Q.addElement(cWVar);
                if (this.c != null && cWVar.equals(this.c)) {
                    size = this.Q.size();
                }
            }
        }
        if (this.Q.size() > 0) {
            if (size >= this.Q.size()) {
                size = (dG[0] ^ hi) ^ hi;
            }
            a(this.Q.elementAt(size));
        } else {
            this.f242e = null;
            gt();
            this.f254m = null;
            this.f294a = null;
            f285cp = (dG[0] ^ hi) ^ hi;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(short s, short s2, byte b) {
        this.f270cg = (dG[1] ^ hi) ^ hi;
        this.G = s;
        this.x = s2;
        this.an = b;
        this.hd = (dG[0] ^ hi) ^ hi;
        if (this.cA) {
            if (C0073cs.f345a != null) {
                C0073cs.f345a.cx();
            }
            if (C0073cs.b != null) {
                C0073cs.b.cx();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(long j, long j2, boolean z, boolean z2) {
        String string;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.bZ = z;
        this.aP = z2;
        this.aN -= j;
        this.aF -= j2;
        C0075cu.m227a().f367di = (dG[1] ^ hi) ^ hi;
        C0075cu.m227a().bm = 0L;
        C0075cu.m227a().dc = (dG[1] ^ hi) ^ hi;
        C0075cu.m227a().bi = 0L;
        if (this.aN < 0) {
            this.aN = 0L;
        }
        if (this.aF < 0) {
            this.aF = 0L;
        }
        if (z2 || (!z2 && this.al != ((dG[5] ^ hi) ^ hi))) {
            if (j > 0) {
                string = new StringBuffer().append(Y.b("E")).append(j).toString();
                i2 = this.gV;
                i3 = this.gq - this.eL;
                i4 = (dG[0] ^ hi) ^ hi;
                i5 = (dG[72] ^ hi) ^ hi;
                i6 = !z ? (dG[0] ^ hi) ^ hi : (dG[17] ^ hi) ^ hi;
            } else if (this.cA) {
                string = aM.bP;
                i2 = this.gV;
                i3 = this.gq - this.eL;
                i4 = (dG[0] ^ hi) ^ hi;
                i5 = (dG[72] ^ hi) ^ hi;
                i6 = (dG[19] ^ hi) ^ hi;
            } else {
                string = aM.bP;
                i2 = this.gV;
                i3 = this.gq - this.eL;
                i4 = (dG[0] ^ hi) ^ hi;
                i5 = (dG[72] ^ hi) ^ hi;
                i6 = (dG[5] ^ hi) ^ hi;
            }
            C0075cu.a(string, i2, i3, i4, i5, i6);
        }
        if (j > 0) {
            this.f280aw = ((dG[18] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0;
        }
        C0011ak.a((dG[142] ^ hi) ^ hi, this, (dG[1] ^ hi) ^ hi);
        if (this.cG) {
            this.cG = (dG[0] ^ hi) ^ hi;
            cs = (dG[0] ^ hi) ^ hi;
            b((short) this.gt, (short) this.gk);
        }
    }

    @Override // nro.InterfaceC0078cx
    /* JADX INFO: renamed from: u, reason: collision with other method in class */
    public final int mo200u() {
        return this.gq;
    }

    public int H() {
        return this.f258d != null ? this.f258d.cJ : (dG[0] ^ hi) ^ hi;
    }

    /* JADX INFO: renamed from: h, reason: collision with other method in class */
    public static int m201h(int i2) {
        return i2 > 0 ? i2 : -i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v61, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v66, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v68, types: [boolean] */
    static {
        gm();
        V = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0013\u001bE\u0001\u001c\u0006\u0001H\u0016\u000e\u001c[\u001e\t\u000f"));
        f300w = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u001f\u000e\u001cX\u0000\u0006\u0005\u0000\u0019A\u0018\u001b\t"));
        f293i = new Vector();
        F = dG[154];
        f264x = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0006\u0007\u001d\u0016\u001b\b\u0001TBA\u0018\u001b\t"));
        T = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0006\u0007\u001d\u0016\u001b\b\u0001WBA\u0018\u001b\t"));
        X = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0006\u0007\u001d\u0016\u001b\b\u0001WCA\u0018\u001b\t"));
        W = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0006\u0007\u001d\u0016\u001b\b\u0001VBA\u0018\u001b\t"));
        R = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0006\u0007\u001d\u0016\u001b\b\u0001TCA\u0018\u001b\t"));
        f236l = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0006\u0007\u001d\u0016\u001b\b\u0001W@A\u0018\u001b\t"));
        k = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0006\u0007\u001d\u0016\u001b\b\u0001WAA\u0018\u001b\t"));
        q = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0006\u0007\u001d\u0016\u001b\b\u0001VCA\u0018\u001b\t"));
        f295i = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0000\u0000\u0006\u0012@\u0017\u0006\u0002"));
        S = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0011\u000e\u0006\u001d\u001c\b\u0006\u0002\\\u001f\u0006\u0012"));
        bQ.c(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u0000\u0004\u0004\u0001\u001cX[\u001e\t\u000f"));
        bQ.c(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u0000\u0004\u0004\u0001\u001cY[\u001e\t\u000f"));
        int[][][] iArr = new int[dG[38]][][];
        int i2 = dG[0];
        int[][] iArr2 = new int[dG[5]][];
        int i3 = dG[0];
        int[] iArr3 = new int[dG[17]];
        iArr3[dG[0]] = dG[0];
        iArr3[dG[1]] = dG[155];
        iArr3[dG[4]] = dG[25];
        iArr2[i3] = iArr3;
        int i4 = dG[1];
        int[] iArr4 = new int[dG[17]];
        iArr4[dG[0]] = dG[1];
        iArr4[dG[1]] = dG[68];
        iArr4[dG[4]] = dG[8];
        iArr2[i4] = iArr4;
        int i5 = dG[4];
        int[] iArr5 = new int[dG[17]];
        iArr5[dG[0]] = dG[1];
        iArr5[dG[1]] = dG[156];
        iArr5[dG[4]] = dG[14];
        iArr2[i5] = iArr5;
        int i6 = dG[17];
        int[] iArr6 = new int[dG[17]];
        iArr6[dG[0]] = dG[1];
        iArr6[dG[1]] = dG[156];
        iArr6[dG[4]] = dG[79];
        iArr2[i6] = iArr6;
        iArr[i2] = iArr2;
        int i7 = dG[1];
        int[][] iArr7 = new int[dG[5]][];
        int i8 = dG[0];
        int[] iArr8 = new int[dG[17]];
        iArr8[dG[0]] = dG[0];
        iArr8[dG[1]] = dG[155];
        iArr8[dG[4]] = dG[77];
        iArr7[i8] = iArr8;
        int i9 = dG[1];
        int[] iArr9 = new int[dG[17]];
        iArr9[dG[0]] = dG[1];
        iArr9[dG[1]] = dG[68];
        iArr9[dG[4]] = dG[8];
        iArr7[i9] = iArr9;
        int i10 = dG[4];
        int[] iArr10 = new int[dG[17]];
        iArr10[dG[0]] = dG[1];
        iArr10[dG[1]] = dG[156];
        iArr10[dG[4]] = dG[26];
        iArr7[i10] = iArr10;
        int i11 = dG[17];
        int[] iArr11 = new int[dG[17]];
        iArr11[dG[0]] = dG[1];
        iArr11[dG[1]] = dG[156];
        iArr11[dG[4]] = dG[157];
        iArr7[i11] = iArr11;
        iArr[i7] = iArr7;
        int i12 = dG[4];
        int[][] iArr12 = new int[dG[5]][];
        int i13 = dG[0];
        int[] iArr13 = new int[dG[17]];
        iArr13[dG[0]] = dG[1];
        iArr13[dG[1]] = dG[69];
        iArr13[dG[4]] = dG[38];
        iArr12[i13] = iArr13;
        int i14 = dG[1];
        int[] iArr14 = new int[dG[17]];
        iArr14[dG[0]] = dG[4];
        iArr14[dG[1]] = dG[69];
        iArr14[dG[4]] = dG[13];
        iArr12[i14] = iArr14;
        int i15 = dG[4];
        int[] iArr15 = new int[dG[17]];
        iArr15[dG[0]] = dG[4];
        iArr15[dG[1]] = dG[68];
        iArr15[dG[4]] = dG[14];
        iArr12[i15] = iArr15;
        int i16 = dG[17];
        int[] iArr16 = new int[dG[17]];
        iArr16[dG[0]] = dG[1];
        iArr16[dG[1]] = dG[158];
        iArr16[dG[4]] = dG[159];
        iArr12[i16] = iArr16;
        iArr[i12] = iArr12;
        int i17 = dG[17];
        int[][] iArr17 = new int[dG[5]][];
        int i18 = dG[0];
        int[] iArr18 = new int[dG[17]];
        iArr18[dG[0]] = dG[1];
        iArr18[dG[1]] = dG[69];
        iArr18[dG[4]] = dG[12];
        iArr17[i18] = iArr18;
        int i19 = dG[1];
        int[] iArr19 = new int[dG[17]];
        iArr19[dG[0]] = dG[17];
        iArr19[dG[1]] = dG[158];
        iArr19[dG[4]] = dG[8];
        iArr17[i19] = iArr19;
        int i20 = dG[4];
        int[] iArr20 = new int[dG[17]];
        iArr20[dG[0]] = dG[17];
        iArr20[dG[1]] = dG[160];
        iArr20[dG[4]] = dG[20];
        iArr17[i20] = iArr20;
        int i21 = dG[17];
        int[] iArr21 = new int[dG[17]];
        iArr21[dG[0]] = dG[1];
        iArr21[dG[1]] = dG[155];
        iArr21[dG[4]] = dG[40];
        iArr17[i21] = iArr21;
        iArr[i17] = iArr17;
        int i22 = dG[5];
        int[][] iArr22 = new int[dG[5]][];
        int i23 = dG[0];
        int[] iArr23 = new int[dG[17]];
        iArr23[dG[0]] = dG[1];
        iArr23[dG[1]] = dG[69];
        iArr23[dG[4]] = dG[25];
        iArr22[i23] = iArr23;
        int i24 = dG[1];
        int[] iArr24 = new int[dG[17]];
        iArr24[dG[0]] = dG[5];
        iArr24[dG[1]] = dG[68];
        iArr24[dG[4]] = dG[13];
        iArr22[i24] = iArr24;
        int i25 = dG[4];
        int[] iArr25 = new int[dG[17]];
        iArr25[dG[0]] = dG[5];
        iArr25[dG[1]] = dG[161];
        iArr25[dG[4]] = dG[26];
        iArr22[i25] = iArr25;
        int i26 = dG[17];
        int[] iArr26 = new int[dG[17]];
        iArr26[dG[0]] = dG[1];
        iArr26[dG[1]] = dG[158];
        iArr26[dG[4]] = dG[40];
        iArr22[i26] = iArr26;
        iArr[i22] = iArr22;
        int i27 = dG[2];
        int[][] iArr27 = new int[dG[5]][];
        int i28 = dG[0];
        int[] iArr28 = new int[dG[17]];
        iArr28[dG[0]] = dG[1];
        iArr28[dG[1]] = dG[69];
        iArr28[dG[4]] = dG[25];
        iArr27[i28] = iArr28;
        int i29 = dG[1];
        int[] iArr29 = new int[dG[17]];
        iArr29[dG[0]] = dG[2];
        iArr29[dG[1]] = dG[158];
        iArr29[dG[4]] = dG[13];
        iArr27[i29] = iArr29;
        int i30 = dG[4];
        int[] iArr30 = new int[dG[17]];
        iArr30[dG[0]] = dG[2];
        iArr30[dG[1]] = dG[156];
        iArr30[dG[4]] = dG[26];
        iArr27[i30] = iArr30;
        int i31 = dG[17];
        int[] iArr31 = new int[dG[17]];
        iArr31[dG[0]] = dG[1];
        iArr31[dG[1]] = dG[155];
        iArr31[dG[4]] = dG[159];
        iArr27[i31] = iArr31;
        iArr[i27] = iArr27;
        int i32 = dG[18];
        int[][] iArr32 = new int[dG[5]][];
        int i33 = dG[0];
        int[] iArr33 = new int[dG[17]];
        iArr33[dG[0]] = dG[1];
        iArr33[dG[1]] = dG[69];
        iArr33[dG[4]] = dG[38];
        iArr32[i33] = iArr33;
        int i34 = dG[1];
        int[] iArr34 = new int[dG[17]];
        iArr34[dG[0]] = dG[18];
        iArr34[dG[1]] = dG[69];
        iArr34[dG[4]] = dG[8];
        iArr32[i34] = iArr34;
        int i35 = dG[4];
        int[] iArr35 = new int[dG[17]];
        iArr35[dG[0]] = dG[18];
        iArr35[dG[1]] = dG[68];
        iArr35[dG[4]] = dG[14];
        iArr32[i35] = iArr35;
        int i36 = dG[17];
        int[] iArr36 = new int[dG[17]];
        iArr36[dG[0]] = dG[1];
        iArr36[dG[1]] = dG[158];
        iArr36[dG[4]] = dG[40];
        iArr32[i36] = iArr36;
        iArr[i32] = iArr32;
        int i37 = dG[19];
        int[][] iArr37 = new int[dG[5]][];
        int i38 = dG[0];
        int[] iArr38 = new int[dG[17]];
        iArr38[dG[0]] = dG[0];
        iArr38[dG[1]] = dG[156];
        iArr38[dG[4]] = dG[128];
        iArr37[i38] = iArr38;
        int i39 = dG[1];
        int[] iArr39 = new int[dG[17]];
        iArr39[dG[0]] = dG[19];
        iArr39[dG[1]] = dG[67];
        iArr39[dG[4]] = dG[26];
        iArr37[i39] = iArr39;
        int i40 = dG[4];
        int[] iArr40 = new int[dG[17]];
        iArr40[dG[0]] = dG[19];
        iArr40[dG[1]] = dG[160];
        iArr40[dG[4]] = dG[31];
        iArr37[i40] = iArr40;
        int i41 = dG[17];
        int[] iArr41 = new int[dG[17]];
        iArr41[dG[0]] = dG[1];
        iArr41[dG[1]] = dG[68];
        iArr41[dG[4]] = dG[159];
        iArr37[i41] = iArr41;
        iArr[i37] = iArr37;
        int i42 = dG[16];
        int[][] iArr42 = new int[dG[5]][];
        int i43 = dG[0];
        int[] iArr43 = new int[dG[17]];
        iArr43[dG[0]] = dG[0];
        iArr43[dG[1]] = dG[161];
        iArr43[dG[4]] = dG[77];
        iArr42[i43] = iArr43;
        int i44 = dG[1];
        int[] iArr44 = new int[dG[17]];
        iArr44[dG[0]] = dG[0];
        iArr44[dG[1]] = dG[162];
        iArr44[dG[4]] = dG[11];
        iArr42[i44] = iArr44;
        int i45 = dG[4];
        int[] iArr45 = new int[dG[17]];
        iArr45[dG[0]] = dG[19];
        iArr45[dG[1]] = dG[69];
        iArr45[dG[4]] = dG[31];
        iArr42[i45] = iArr45;
        int i46 = dG[17];
        int[] iArr46 = new int[dG[17]];
        iArr46[dG[0]] = dG[1];
        iArr46[dG[1]] = dG[161];
        iArr46[dG[4]] = dG[39];
        iArr42[i46] = iArr46;
        iArr[i42] = iArr42;
        int i47 = dG[21];
        int[][] iArr47 = new int[dG[5]][];
        int i48 = dG[0];
        int[] iArr48 = new int[dG[17]];
        iArr48[dG[0]] = dG[1];
        iArr48[dG[1]] = dG[160];
        iArr48[dG[4]] = dG[77];
        iArr47[i48] = iArr48;
        int i49 = dG[1];
        int[] iArr49 = new int[dG[17]];
        iArr49[dG[0]] = dG[8];
        iArr49[dG[1]] = dG[45];
        iArr49[dG[4]] = dG[31];
        iArr47[i49] = iArr49;
        int i50 = dG[4];
        int[] iArr50 = new int[dG[17]];
        iArr50[dG[0]] = dG[7];
        iArr50[dG[1]] = dG[69];
        iArr50[dG[4]] = dG[32];
        iArr47[i50] = iArr50;
        iArr47[dG[17]] = new int[dG[17]];
        iArr[i47] = iArr47;
        int i51 = dG[8];
        int[][] iArr51 = new int[dG[5]][];
        int i52 = dG[0];
        int[] iArr52 = new int[dG[17]];
        iArr52[dG[0]] = dG[1];
        iArr52[dG[1]] = dG[160];
        iArr52[dG[4]] = dG[49];
        iArr51[i52] = iArr52;
        int i53 = dG[1];
        int[] iArr53 = new int[dG[17]];
        iArr53[dG[0]] = dG[13];
        iArr53[dG[1]] = dG[45];
        iArr53[dG[4]] = dG[31];
        iArr51[i53] = iArr53;
        int i54 = dG[4];
        int[] iArr54 = new int[dG[17]];
        iArr54[dG[0]] = dG[7];
        iArr54[dG[1]] = dG[160];
        iArr54[dG[4]] = dG[33];
        iArr51[i54] = iArr54;
        iArr51[dG[17]] = new int[dG[17]];
        iArr[i51] = iArr51;
        int i55 = dG[13];
        int[][] iArr55 = new int[dG[5]][];
        int i56 = dG[0];
        int[] iArr56 = new int[dG[17]];
        iArr56[dG[0]] = dG[0];
        iArr56[dG[1]] = dG[163];
        iArr56[dG[4]] = dG[25];
        iArr55[i56] = iArr56;
        int i57 = dG[1];
        int[] iArr57 = new int[dG[17]];
        iArr57[dG[0]] = dG[7];
        iArr57[dG[1]] = dG[68];
        iArr57[dG[4]] = dG[30];
        iArr55[i57] = iArr57;
        int i58 = dG[4];
        int[] iArr58 = new int[dG[17]];
        iArr58[dG[0]] = dG[21];
        iArr58[dG[1]] = dG[161];
        iArr58[dG[4]] = dG[37];
        iArr55[i58] = iArr58;
        iArr55[dG[17]] = new int[dG[17]];
        iArr[i55] = iArr55;
        int i59 = dG[7];
        int[][] iArr59 = new int[dG[5]][];
        int i60 = dG[0];
        int[] iArr60 = new int[dG[17]];
        iArr60[dG[0]] = dG[0];
        iArr60[dG[1]] = dG[158];
        iArr60[dG[4]] = dG[77];
        iArr59[i60] = iArr60;
        int i61 = dG[1];
        int[] iArr61 = new int[dG[17]];
        iArr61[dG[0]] = dG[16];
        iArr61[dG[1]] = dG[67];
        iArr61[dG[4]] = dG[23];
        iArr59[i61] = iArr61;
        int i62 = dG[4];
        int[] iArr62 = new int[dG[17]];
        iArr62[dG[0]] = dG[16];
        iArr62[dG[1]] = dG[90];
        iArr62[dG[4]] = dG[35];
        iArr59[i62] = iArr62;
        int i63 = dG[17];
        int[] iArr63 = new int[dG[17]];
        iArr63[dG[0]] = dG[1];
        iArr63[dG[1]] = dG[156];
        iArr63[dG[4]] = dG[159];
        iArr59[i63] = iArr63;
        iArr[i59] = iArr59;
        int i64 = dG[22];
        int[][] iArr64 = new int[dG[5]][];
        int i65 = dG[0];
        int[] iArr65 = new int[dG[17]];
        iArr65[dG[0]] = dG[1];
        iArr65[dG[1]] = dG[156];
        iArr65[dG[4]] = dG[25];
        iArr64[i65] = iArr65;
        int i66 = dG[1];
        int[] iArr66 = new int[dG[17]];
        iArr66[dG[0]] = dG[21];
        iArr66[dG[1]] = dG[158];
        iArr66[dG[4]] = dG[21];
        iArr64[i66] = iArr66;
        int i67 = dG[4];
        int[] iArr67 = new int[dG[17]];
        iArr67[dG[0]] = dG[8];
        iArr67[dG[1]] = dG[161];
        iArr67[dG[4]] = dG[28];
        iArr64[i67] = iArr67;
        iArr64[dG[17]] = new int[dG[17]];
        iArr[i64] = iArr64;
        int i68 = dG[23];
        int[][] iArr68 = new int[dG[5]][];
        int i69 = dG[0];
        int[] iArr69 = new int[dG[17]];
        iArr69[dG[0]] = dG[1];
        iArr69[dG[1]] = dG[155];
        iArr69[dG[4]] = dG[25];
        iArr68[i69] = iArr69;
        int i70 = dG[1];
        int[] iArr70 = new int[dG[17]];
        iArr70[dG[0]] = dG[21];
        iArr70[dG[1]] = dG[158];
        iArr70[dG[4]] = dG[21];
        iArr68[i70] = iArr70;
        int i71 = dG[4];
        int[] iArr71 = new int[dG[17]];
        iArr71[dG[0]] = dG[13];
        iArr71[dG[1]] = dG[69];
        iArr71[dG[4]] = dG[28];
        iArr68[i71] = iArr71;
        iArr68[dG[17]] = new int[dG[17]];
        iArr[i68] = iArr68;
        int i72 = dG[20];
        int[][] iArr72 = new int[dG[5]][];
        int i73 = dG[0];
        int[] iArr73 = new int[dG[17]];
        iArr73[dG[0]] = dG[1];
        iArr73[dG[1]] = dG[68];
        iArr73[dG[4]] = dG[12];
        iArr72[i73] = iArr73;
        int i74 = dG[1];
        int[] iArr74 = new int[dG[17]];
        iArr74[dG[0]] = dG[21];
        iArr74[dG[1]] = dG[158];
        iArr74[dG[4]] = dG[21];
        iArr72[i74] = iArr74;
        int i75 = dG[4];
        int[] iArr75 = new int[dG[17]];
        iArr75[dG[0]] = dG[4];
        iArr75[dG[1]] = dG[164];
        iArr75[dG[4]] = dG[20];
        iArr72[i75] = iArr75;
        iArr72[dG[17]] = new int[dG[17]];
        iArr[i72] = iArr72;
        int i76 = dG[14];
        int[][] iArr76 = new int[dG[5]][];
        int i77 = dG[0];
        int[] iArr77 = new int[dG[17]];
        iArr77[dG[0]] = dG[1];
        iArr77[dG[1]] = dG[68];
        iArr77[dG[4]] = dG[12];
        iArr76[i77] = iArr77;
        int i78 = dG[1];
        int[] iArr78 = new int[dG[17]];
        iArr78[dG[0]] = dG[21];
        iArr78[dG[1]] = dG[158];
        iArr78[dG[4]] = dG[21];
        iArr76[i78] = iArr78;
        int i79 = dG[4];
        int[] iArr79 = new int[dG[17]];
        iArr79[dG[0]] = dG[22];
        iArr79[dG[1]] = dG[158];
        iArr79[dG[4]] = dG[14];
        iArr76[i79] = iArr79;
        iArr76[dG[17]] = new int[dG[17]];
        iArr[i76] = iArr76;
        int i80 = dG[26];
        int[][] iArr80 = new int[dG[5]][];
        int i81 = dG[0];
        int[] iArr81 = new int[dG[17]];
        iArr81[dG[0]] = dG[0];
        iArr81[dG[1]] = dG[69];
        iArr81[dG[4]] = dG[37];
        iArr80[i81] = iArr81;
        int i82 = dG[1];
        int[] iArr82 = new int[dG[17]];
        iArr82[dG[0]] = dG[21];
        iArr82[dG[1]] = dG[158];
        iArr82[dG[4]] = dG[21];
        iArr80[i82] = iArr82;
        int i83 = dG[4];
        int[] iArr83 = new int[dG[17]];
        iArr83[dG[0]] = dG[19];
        iArr83[dG[1]] = dG[155];
        iArr83[dG[4]] = dG[29];
        iArr80[i83] = iArr83;
        iArr80[dG[17]] = new int[dG[17]];
        iArr[i80] = iArr80;
        int i84 = dG[27];
        int[][] iArr84 = new int[dG[5]][];
        int i85 = dG[0];
        int[] iArr85 = new int[dG[17]];
        iArr85[dG[0]] = dG[0];
        iArr85[dG[1]] = dG[160];
        iArr85[dG[4]] = dG[12];
        iArr84[i85] = iArr85;
        int i86 = dG[1];
        int[] iArr86 = new int[dG[17]];
        iArr86[dG[0]] = dG[21];
        iArr86[dG[1]] = dG[158];
        iArr86[dG[4]] = dG[21];
        iArr84[i86] = iArr86;
        int i87 = dG[4];
        int[] iArr87 = new int[dG[17]];
        iArr87[dG[0]] = dG[16];
        iArr87[dG[1]] = dG[90];
        iArr87[dG[4]] = dG[32];
        iArr84[i87] = iArr87;
        iArr84[dG[17]] = new int[dG[17]];
        iArr[i84] = iArr84;
        int i88 = dG[28];
        int[][] iArr88 = new int[dG[5]][];
        int i89 = dG[0];
        int[] iArr89 = new int[dG[17]];
        iArr89[dG[0]] = dG[0];
        iArr89[dG[1]] = dG[156];
        iArr89[dG[4]] = dG[38];
        iArr88[i89] = iArr89;
        int i90 = dG[1];
        int[] iArr90 = new int[dG[17]];
        iArr90[dG[0]] = dG[21];
        iArr90[dG[1]] = dG[158];
        iArr90[dG[4]] = dG[21];
        iArr88[i90] = iArr90;
        int i91 = dG[4];
        int[] iArr91 = new int[dG[17]];
        iArr91[dG[0]] = dG[23];
        iArr91[dG[1]] = dG[68];
        iArr91[dG[4]] = dG[27];
        iArr88[i91] = iArr91;
        iArr88[dG[17]] = new int[dG[17]];
        iArr[i88] = iArr88;
        int i92 = dG[29];
        int[][] iArr92 = new int[dG[5]][];
        int i93 = dG[0];
        int[] iArr93 = new int[dG[17]];
        iArr93[dG[0]] = dG[0];
        iArr93[dG[1]] = dG[160];
        iArr93[dG[4]] = dG[38];
        iArr92[i93] = iArr93;
        int i94 = dG[1];
        int[] iArr94 = new int[dG[17]];
        iArr94[dG[0]] = dG[21];
        iArr94[dG[1]] = dG[158];
        iArr94[dG[4]] = dG[21];
        iArr92[i94] = iArr94;
        int i95 = dG[4];
        int[] iArr95 = new int[dG[17]];
        iArr95[dG[0]] = dG[20];
        iArr95[dG[1]] = dG[164];
        iArr95[dG[4]] = dG[28];
        iArr92[i95] = iArr95;
        iArr92[dG[17]] = new int[dG[17]];
        iArr[i92] = iArr92;
        int i96 = dG[30];
        int[][] iArr96 = new int[dG[5]][];
        int i97 = dG[0];
        int[] iArr97 = new int[dG[17]];
        iArr97[dG[0]] = dG[0];
        iArr97[dG[1]] = dG[165];
        iArr97[dG[4]] = dG[37];
        iArr96[i97] = iArr97;
        int i98 = dG[1];
        int[] iArr98 = new int[dG[17]];
        iArr98[dG[0]] = dG[21];
        iArr98[dG[1]] = dG[158];
        iArr98[dG[4]] = dG[21];
        iArr96[i98] = iArr98;
        int i99 = dG[4];
        int[] iArr99 = new int[dG[17]];
        iArr99[dG[0]] = dG[21];
        iArr99[dG[1]] = dG[68];
        iArr99[dG[4]] = dG[34];
        iArr96[i99] = iArr99;
        iArr96[dG[17]] = new int[dG[17]];
        iArr[i96] = iArr96;
        int i100 = dG[11];
        int[][] iArr100 = new int[dG[5]][];
        int i101 = dG[0];
        int[] iArr101 = new int[dG[17]];
        iArr101[dG[0]] = dG[0];
        iArr101[dG[1]] = dG[163];
        iArr101[dG[4]] = dG[25];
        iArr100[i101] = iArr101;
        int i102 = dG[1];
        int[] iArr102 = new int[dG[17]];
        iArr102[dG[0]] = dG[1];
        iArr102[dG[1]] = dG[68];
        iArr102[dG[4]] = dG[8];
        iArr100[i102] = iArr102;
        int i103 = dG[4];
        int[] iArr103 = new int[dG[17]];
        iArr103[dG[0]] = dG[16];
        iArr103[dG[1]] = dG[165];
        iArr103[dG[4]] = dG[34];
        iArr100[i103] = iArr103;
        iArr100[dG[17]] = new int[dG[17]];
        iArr[i100] = iArr100;
        int i104 = dG[9];
        int[][] iArr104 = new int[dG[5]][];
        int i105 = dG[0];
        int[] iArr105 = new int[dG[17]];
        iArr105[dG[0]] = dG[0];
        iArr105[dG[1]] = dG[68];
        iArr105[dG[4]] = dG[128];
        iArr104[i105] = iArr105;
        int i106 = dG[1];
        int[] iArr106 = new int[dG[17]];
        iArr106[dG[0]] = dG[19];
        iArr106[dG[1]] = dG[67];
        iArr106[dG[4]] = dG[26];
        iArr104[i106] = iArr106;
        int i107 = dG[4];
        int[] iArr107 = new int[dG[17]];
        iArr107[dG[0]] = dG[0];
        iArr107[dG[1]] = dG[67];
        iArr107[dG[4]] = dG[31];
        iArr104[i107] = iArr107;
        iArr104[dG[17]] = new int[dG[17]];
        iArr[i104] = iArr104;
        int i108 = dG[10];
        int[][] iArr108 = new int[dG[5]][];
        int i109 = dG[0];
        int[] iArr109 = new int[dG[17]];
        iArr109[dG[0]] = dG[0];
        iArr109[dG[1]] = dG[156];
        iArr109[dG[4]] = dG[37];
        iArr108[i109] = iArr109;
        int i110 = dG[1];
        int[] iArr110 = new int[dG[17]];
        iArr110[dG[0]] = dG[21];
        iArr110[dG[1]] = dG[158];
        iArr110[dG[4]] = dG[21];
        iArr108[i110] = iArr110;
        int i111 = dG[4];
        int[] iArr111 = new int[dG[17]];
        iArr111[dG[0]] = dG[0];
        iArr111[dG[1]] = dG[164];
        iArr111[dG[4]] = dG[29];
        iArr108[i111] = iArr111;
        iArr108[dG[17]] = new int[dG[17]];
        iArr[i108] = iArr108;
        int i112 = dG[31];
        int[][] iArr112 = new int[dG[5]][];
        int i113 = dG[0];
        int[] iArr113 = new int[dG[17]];
        iArr113[dG[0]] = dG[4];
        iArr113[dG[1]] = dG[156];
        iArr113[dG[4]] = dG[128];
        iArr112[i113] = iArr113;
        int i114 = dG[1];
        int[] iArr114 = new int[dG[17]];
        iArr114[dG[0]] = dG[22];
        iArr114[dG[1]] = dG[67];
        iArr114[dG[4]] = dG[26];
        iArr112[i114] = iArr114;
        int i115 = dG[4];
        int[] iArr115 = new int[dG[17]];
        iArr115[dG[0]] = dG[14];
        iArr115[dG[1]] = dG[160];
        iArr115[dG[4]] = dG[31];
        iArr112[i115] = iArr115;
        iArr112[dG[17]] = new int[dG[17]];
        iArr[i112] = iArr112;
        int i116 = dG[32];
        int[][] iArr116 = new int[dG[5]][];
        int i117 = dG[0];
        int[] iArr117 = new int[dG[17]];
        iArr117[dG[0]] = dG[1];
        iArr117[dG[1]] = dG[156];
        iArr117[dG[4]] = dG[25];
        iArr116[i117] = iArr117;
        int i118 = dG[1];
        int[] iArr118 = new int[dG[17]];
        iArr118[dG[0]] = dG[16];
        iArr118[dG[1]] = dG[67];
        iArr118[dG[4]] = dG[22];
        iArr116[i118] = iArr118;
        int i119 = dG[4];
        int[] iArr119 = new int[dG[17]];
        iArr119[dG[0]] = dG[8];
        iArr119[dG[1]] = dG[161];
        iArr119[dG[4]] = dG[28];
        iArr116[i119] = iArr119;
        iArr116[dG[17]] = new int[dG[17]];
        iArr[i116] = iArr116;
        int i120 = dG[33];
        int[][] iArr120 = new int[dG[5]][];
        int i121 = dG[0];
        int[] iArr121 = new int[dG[17]];
        iArr121[dG[0]] = dG[1];
        iArr121[dG[1]] = dG[155];
        iArr121[dG[4]] = dG[25];
        iArr120[i121] = iArr121;
        int i122 = dG[1];
        int[] iArr122 = new int[dG[17]];
        iArr122[dG[0]] = dG[16];
        iArr122[dG[1]] = dG[67];
        iArr122[dG[4]] = dG[22];
        iArr120[i122] = iArr122;
        int i123 = dG[4];
        int[] iArr123 = new int[dG[17]];
        iArr123[dG[0]] = dG[13];
        iArr123[dG[1]] = dG[69];
        iArr123[dG[4]] = dG[28];
        iArr120[i123] = iArr123;
        iArr120[dG[17]] = new int[dG[17]];
        iArr[i120] = iArr120;
        int i124 = dG[34];
        int[][] iArr124 = new int[dG[5]][];
        int i125 = dG[0];
        int[] iArr125 = new int[dG[17]];
        iArr125[dG[0]] = dG[1];
        iArr125[dG[1]] = dG[68];
        iArr125[dG[4]] = dG[12];
        iArr124[i125] = iArr125;
        int i126 = dG[1];
        int[] iArr126 = new int[dG[17]];
        iArr126[dG[0]] = dG[16];
        iArr126[dG[1]] = dG[67];
        iArr126[dG[4]] = dG[22];
        iArr124[i126] = iArr126;
        int i127 = dG[4];
        int[] iArr127 = new int[dG[17]];
        iArr127[dG[0]] = dG[4];
        iArr127[dG[1]] = dG[164];
        iArr127[dG[4]] = dG[20];
        iArr124[i127] = iArr127;
        iArr124[dG[17]] = new int[dG[17]];
        iArr[i124] = iArr124;
        int i128 = dG[35];
        int[][] iArr128 = new int[dG[5]][];
        int i129 = dG[0];
        int[] iArr129 = new int[dG[17]];
        iArr129[dG[0]] = dG[1];
        iArr129[dG[1]] = dG[68];
        iArr129[dG[4]] = dG[12];
        iArr128[i129] = iArr129;
        int i130 = dG[1];
        int[] iArr130 = new int[dG[17]];
        iArr130[dG[0]] = dG[16];
        iArr130[dG[1]] = dG[67];
        iArr130[dG[4]] = dG[22];
        iArr128[i130] = iArr130;
        int i131 = dG[4];
        int[] iArr131 = new int[dG[17]];
        iArr131[dG[0]] = dG[22];
        iArr131[dG[1]] = dG[158];
        iArr131[dG[4]] = dG[14];
        iArr128[i131] = iArr131;
        iArr128[dG[17]] = new int[dG[17]];
        iArr[i128] = iArr128;
        int i132 = dG[36];
        int[][] iArr132 = new int[dG[5]][];
        int i133 = dG[0];
        int[] iArr133 = new int[dG[17]];
        iArr133[dG[0]] = dG[0];
        iArr133[dG[1]] = dG[156];
        iArr133[dG[4]] = dG[38];
        iArr132[i133] = iArr133;
        int i134 = dG[1];
        int[] iArr134 = new int[dG[17]];
        iArr134[dG[0]] = dG[16];
        iArr134[dG[1]] = dG[67];
        iArr134[dG[4]] = dG[22];
        iArr132[i134] = iArr134;
        int i135 = dG[4];
        int[] iArr135 = new int[dG[17]];
        iArr135[dG[0]] = dG[23];
        iArr135[dG[1]] = dG[68];
        iArr135[dG[4]] = dG[27];
        iArr132[i135] = iArr135;
        iArr132[dG[17]] = new int[dG[17]];
        iArr[i132] = iArr132;
        int i136 = dG[37];
        int[][] iArr136 = new int[dG[5]][];
        int i137 = dG[0];
        int[] iArr137 = new int[dG[17]];
        iArr137[dG[0]] = dG[0];
        iArr137[dG[1]] = dG[160];
        iArr137[dG[4]] = dG[38];
        iArr136[i137] = iArr137;
        int i138 = dG[1];
        int[] iArr138 = new int[dG[17]];
        iArr138[dG[0]] = dG[16];
        iArr138[dG[1]] = dG[67];
        iArr138[dG[4]] = dG[22];
        iArr136[i138] = iArr138;
        int i139 = dG[4];
        int[] iArr139 = new int[dG[17]];
        iArr139[dG[0]] = dG[20];
        iArr139[dG[1]] = dG[164];
        iArr139[dG[4]] = dG[28];
        iArr136[i139] = iArr139;
        iArr136[dG[17]] = new int[dG[17]];
        iArr[i136] = iArr136;
        int i140 = dG[12];
        int[][] iArr140 = new int[dG[5]][];
        int i141 = dG[0];
        int[] iArr141 = new int[dG[17]];
        iArr141[dG[0]] = dG[0];
        iArr141[dG[1]] = dG[165];
        iArr141[dG[4]] = dG[12];
        iArr140[i141] = iArr141;
        int i142 = dG[1];
        int[] iArr142 = new int[dG[17]];
        iArr142[dG[0]] = dG[16];
        iArr142[dG[1]] = dG[67];
        iArr142[dG[4]] = dG[22];
        iArr140[i142] = iArr142;
        int i143 = dG[4];
        int[] iArr143 = new int[dG[17]];
        iArr143[dG[0]] = dG[21];
        iArr143[dG[1]] = dG[68];
        iArr143[dG[4]] = dG[35];
        iArr140[i143] = iArr143;
        iArr140[dG[17]] = new int[dG[17]];
        iArr[i140] = iArr140;
        f243b = iArr;
        int[] iArr144 = new int[dG[13]];
        iArr144[dG[0]] = dG[72];
        iArr144[dG[1]] = dG[164];
        iArr144[dG[4]] = dG[11];
        iArr144[dG[17]] = dG[30];
        iArr144[dG[5]] = dG[28];
        iArr144[dG[2]] = dG[11];
        iArr144[dG[18]] = dG[8];
        iArr144[dG[19]] = dG[72];
        iArr144[dG[16]] = dG[72];
        iArr144[dG[21]] = dG[2];
        iArr144[dG[8]] = dG[28];
        int[] iArr145 = new int[dG[13]];
        iArr145[dG[0]] = dG[21];
        iArr145[dG[1]] = dG[11];
        iArr145[dG[4]] = dG[31];
        iArr145[dG[17]] = dG[26];
        iArr145[dG[5]] = dG[32];
        iArr145[dG[2]] = dG[49];
        iArr145[dG[18]] = dG[128];
        iArr145[dG[19]] = dG[159];
        iArr145[dG[16]] = dG[70];
        iArr145[dG[21]] = dG[65];
        iArr145[dG[8]] = dG[128];
        String[][] strArr = new String[dG[4]][];
        int i144 = dG[0];
        String[] strArr2 = new String[dG[5]];
        strArr2[dG[0]] = Y.b("Y");
        strArr2[dG[1]] = Y.b("Y");
        strArr2[dG[4]] = Y.b("\u000b\u001d\u0007\u008d\u001dEC");
        strArr2[dG[17]] = Y.b("X");
        strArr[i144] = strArr2;
        int i145 = dG[1];
        String[] strArr3 = new String[dG[5]];
        strArr3[dG[0]] = Y.b("Z");
        strArr3[dG[1]] = Y.b("Z");
        strArr3[dG[4]] = Y.b("\u000b\u001d\u0007\u008d\u001dE@");
        strArr3[dG[17]] = Y.b("]");
        strArr[i145] = strArr3;
        int[][] iArr146 = new int[dG[8]][];
        int i146 = dG[0];
        int[] iArr147 = new int[dG[7]];
        iArr147[dG[0]] = dG[1];
        iArr147[dG[1]] = dG[0];
        iArr147[dG[4]] = dG[1];
        iArr147[dG[17]] = dG[51];
        iArr147[dG[5]] = dG[44];
        iArr147[dG[2]] = dG[1];
        iArr147[dG[18]] = dG[0];
        iArr147[dG[19]] = dG[29];
        iArr147[dG[16]] = dG[0];
        iArr147[dG[21]] = dG[0];
        iArr147[dG[8]] = dG[0];
        iArr147[dG[13]] = dG[0];
        iArr146[i146] = iArr147;
        int i147 = dG[1];
        int[] iArr148 = new int[dG[7]];
        iArr148[dG[0]] = dG[4];
        iArr148[dG[1]] = dG[1];
        iArr148[dG[4]] = dG[8];
        iArr148[dG[17]] = dG[51];
        iArr148[dG[5]] = dG[24];
        iArr148[dG[2]] = dG[1];
        iArr148[dG[18]] = dG[0];
        iArr148[dG[19]] = dG[44];
        iArr148[dG[16]] = dG[0];
        iArr148[dG[21]] = dG[0];
        iArr148[dG[8]] = dG[0];
        iArr148[dG[13]] = dG[0];
        iArr146[i147] = iArr148;
        int i148 = dG[4];
        int[] iArr149 = new int[dG[7]];
        iArr149[dG[0]] = dG[4];
        iArr149[dG[1]] = dG[4];
        iArr149[dG[4]] = dG[13];
        iArr149[dG[17]] = dG[166];
        iArr149[dG[5]] = dG[24];
        iArr149[dG[2]] = dG[1];
        iArr149[dG[18]] = dG[0];
        iArr149[dG[19]] = dG[79];
        iArr149[dG[16]] = dG[0];
        iArr149[dG[21]] = dG[0];
        iArr149[dG[8]] = dG[0];
        iArr149[dG[13]] = dG[0];
        iArr146[i148] = iArr149;
        int i149 = dG[17];
        int[] iArr150 = new int[dG[7]];
        iArr150[dG[0]] = dG[4];
        iArr150[dG[1]] = dG[17];
        iArr150[dG[4]] = dG[7];
        iArr150[dG[17]] = dG[167];
        iArr150[dG[5]] = dG[24];
        iArr150[dG[2]] = dG[1];
        iArr150[dG[18]] = dG[0];
        iArr150[dG[19]] = dG[70];
        iArr150[dG[16]] = dG[0];
        iArr150[dG[21]] = dG[0];
        iArr150[dG[8]] = dG[0];
        iArr150[dG[13]] = dG[0];
        iArr146[i149] = iArr150;
        int i150 = dG[5];
        int[] iArr151 = new int[dG[7]];
        iArr151[dG[0]] = dG[4];
        iArr151[dG[1]] = dG[5];
        iArr151[dG[4]] = dG[22];
        iArr151[dG[17]] = dG[56];
        iArr151[dG[5]] = dG[24];
        iArr151[dG[2]] = dG[1];
        iArr151[dG[18]] = dG[0];
        iArr151[dG[19]] = dG[168];
        iArr151[dG[16]] = dG[0];
        iArr151[dG[21]] = dG[0];
        iArr151[dG[8]] = dG[0];
        iArr151[dG[13]] = dG[0];
        iArr146[i150] = iArr151;
        int i151 = dG[2];
        int[] iArr152 = new int[dG[7]];
        iArr152[dG[0]] = dG[17];
        iArr152[dG[1]] = dG[1];
        iArr152[dG[4]] = dG[23];
        iArr152[dG[17]] = dG[56];
        iArr152[dG[5]] = dG[24];
        iArr152[dG[2]] = dG[1];
        iArr152[dG[18]] = dG[0];
        iArr152[dG[19]] = dG[54];
        iArr152[dG[16]] = dG[0];
        iArr152[dG[21]] = dG[0];
        iArr152[dG[8]] = dG[0];
        iArr152[dG[13]] = dG[0];
        iArr146[i151] = iArr152;
        int i152 = dG[18];
        int[] iArr153 = new int[dG[7]];
        iArr153[dG[0]] = dG[17];
        iArr153[dG[1]] = dG[4];
        iArr153[dG[4]] = dG[23];
        iArr153[dG[17]] = dG[56];
        iArr153[dG[5]] = dG[24];
        iArr153[dG[2]] = dG[1];
        iArr153[dG[18]] = dG[0];
        iArr153[dG[19]] = dG[54];
        iArr153[dG[16]] = dG[0];
        iArr153[dG[21]] = dG[0];
        iArr153[dG[8]] = dG[0];
        iArr153[dG[13]] = dG[0];
        iArr146[i152] = iArr153;
        int i153 = dG[19];
        int[] iArr154 = new int[dG[7]];
        iArr154[dG[0]] = dG[17];
        iArr154[dG[1]] = dG[17];
        iArr154[dG[4]] = dG[23];
        iArr154[dG[17]] = dG[56];
        iArr154[dG[5]] = dG[24];
        iArr154[dG[2]] = dG[1];
        iArr154[dG[18]] = dG[0];
        iArr154[dG[19]] = dG[54];
        iArr154[dG[16]] = dG[0];
        iArr154[dG[21]] = dG[0];
        iArr154[dG[8]] = dG[0];
        iArr154[dG[13]] = dG[0];
        iArr146[i153] = iArr154;
        int i154 = dG[16];
        int[] iArr155 = new int[dG[7]];
        iArr155[dG[0]] = dG[17];
        iArr155[dG[1]] = dG[5];
        iArr155[dG[4]] = dG[23];
        iArr155[dG[17]] = dG[56];
        iArr155[dG[5]] = dG[24];
        iArr155[dG[2]] = dG[1];
        iArr155[dG[18]] = dG[0];
        iArr155[dG[19]] = dG[54];
        iArr155[dG[16]] = dG[0];
        iArr155[dG[21]] = dG[0];
        iArr155[dG[8]] = dG[0];
        iArr155[dG[13]] = dG[0];
        iArr146[i154] = iArr155;
        int i155 = dG[21];
        int[] iArr156 = new int[dG[7]];
        iArr156[dG[0]] = dG[17];
        iArr156[dG[1]] = dG[2];
        iArr156[dG[4]] = dG[23];
        iArr156[dG[17]] = dG[56];
        iArr156[dG[5]] = dG[24];
        iArr156[dG[2]] = dG[1];
        iArr156[dG[18]] = dG[0];
        iArr156[dG[19]] = dG[54];
        iArr156[dG[16]] = dG[0];
        iArr156[dG[21]] = dG[0];
        iArr156[dG[8]] = dG[0];
        iArr156[dG[13]] = dG[0];
        iArr146[i155] = iArr156;
        f285cp = dG[0];
        int[][] iArr157 = new int[dG[1]][];
        int i156 = dG[0];
        int[] iArr158 = new int[dG[4]];
        iArr158[dG[0]] = dG[169];
        iArr158[dG[1]] = dG[170];
        iArr157[i156] = iArr158;
        o = iArr157;
        f289cu = dG[1];
        bL = dG[1];
        int[][] iArr159 = new int[dG[12]][];
        int i157 = dG[0];
        int[] iArr160 = new int[dG[4]];
        iArr160[dG[0]] = dG[2];
        iArr160[dG[1]] = dG[161];
        iArr159[i157] = iArr160;
        int i158 = dG[1];
        int[] iArr161 = new int[dG[4]];
        iArr161[dG[0]] = dG[2];
        iArr161[dG[1]] = dG[161];
        iArr159[i158] = iArr161;
        int i159 = dG[4];
        int[] iArr162 = new int[dG[4]];
        iArr162[dG[0]] = dG[2];
        iArr162[dG[1]] = dG[68];
        iArr159[i159] = iArr162;
        int i160 = dG[17];
        int[] iArr163 = new int[dG[4]];
        iArr163[dG[0]] = dG[2];
        iArr163[dG[1]] = dG[161];
        iArr159[i160] = iArr163;
        int i161 = dG[5];
        int[] iArr164 = new int[dG[4]];
        iArr164[dG[0]] = dG[2];
        iArr164[dG[1]] = dG[164];
        iArr159[i161] = iArr164;
        int i162 = dG[2];
        int[] iArr165 = new int[dG[4]];
        iArr165[dG[0]] = dG[2];
        iArr165[dG[1]] = dG[68];
        iArr159[i162] = iArr165;
        int i163 = dG[18];
        int[] iArr166 = new int[dG[4]];
        iArr166[dG[0]] = dG[2];
        iArr166[dG[1]] = dG[161];
        iArr159[i163] = iArr166;
        int i164 = dG[19];
        int[] iArr167 = new int[dG[4]];
        iArr167[dG[0]] = dG[21];
        iArr167[dG[1]] = dG[0];
        iArr159[i164] = iArr167;
        int i165 = dG[16];
        int[] iArr168 = new int[dG[4]];
        iArr168[dG[0]] = dG[13];
        iArr168[dG[1]] = dG[1];
        iArr159[i165] = iArr168;
        int i166 = dG[21];
        int[] iArr169 = new int[dG[4]];
        iArr169[dG[0]] = dG[5];
        iArr169[dG[1]] = dG[0];
        iArr159[i166] = iArr169;
        int i167 = dG[8];
        int[] iArr170 = new int[dG[4]];
        iArr170[dG[0]] = dG[5];
        iArr170[dG[1]] = dG[6];
        iArr159[i167] = iArr170;
        int i168 = dG[13];
        int[] iArr171 = new int[dG[4]];
        iArr171[dG[0]] = dG[5];
        iArr171[dG[1]] = dG[16];
        iArr159[i168] = iArr171;
        int i169 = dG[7];
        int[] iArr172 = new int[dG[4]];
        iArr172[dG[0]] = dG[18];
        iArr172[dG[1]] = dG[2];
        iArr159[i169] = iArr172;
        int i170 = dG[22];
        int[] iArr173 = new int[dG[4]];
        iArr173[dG[0]] = dG[18];
        iArr173[dG[1]] = dG[164];
        iArr159[i170] = iArr173;
        int i171 = dG[23];
        int[] iArr174 = new int[dG[4]];
        iArr174[dG[0]] = dG[4];
        iArr174[dG[1]] = dG[67];
        iArr159[i171] = iArr174;
        int i172 = dG[20];
        int[] iArr175 = new int[dG[4]];
        iArr175[dG[0]] = dG[19];
        iArr175[dG[1]] = dG[68];
        iArr159[i172] = iArr175;
        int i173 = dG[14];
        int[] iArr176 = new int[dG[4]];
        iArr176[dG[0]] = dG[19];
        iArr176[dG[1]] = dG[164];
        iArr159[i173] = iArr176;
        int i174 = dG[26];
        int[] iArr177 = new int[dG[4]];
        iArr177[dG[0]] = dG[16];
        iArr177[dG[1]] = dG[0];
        iArr159[i174] = iArr177;
        int i175 = dG[27];
        int[] iArr178 = new int[dG[4]];
        iArr178[dG[0]] = dG[19];
        iArr178[dG[1]] = dG[2];
        iArr159[i175] = iArr178;
        int i176 = dG[28];
        int[] iArr179 = new int[dG[4]];
        iArr179[dG[0]] = dG[21];
        iArr179[dG[1]] = dG[161];
        iArr159[i176] = iArr179;
        int i177 = dG[29];
        int[] iArr180 = new int[dG[4]];
        iArr180[dG[0]] = dG[19];
        iArr180[dG[1]] = dG[45];
        iArr159[i177] = iArr180;
        int i178 = dG[30];
        int[] iArr181 = new int[dG[4]];
        iArr181[dG[0]] = dG[4];
        iArr181[dG[1]] = dG[16];
        iArr159[i178] = iArr181;
        int i179 = dG[11];
        int[] iArr182 = new int[dG[4]];
        iArr182[dG[0]] = dG[5];
        iArr182[dG[1]] = dG[2];
        iArr159[i179] = iArr182;
        int i180 = dG[9];
        int[] iArr183 = new int[dG[4]];
        iArr183[dG[0]] = dG[8];
        iArr183[dG[1]] = dG[67];
        iArr159[i180] = iArr183;
        int i181 = dG[10];
        int[] iArr184 = new int[dG[4]];
        iArr184[dG[0]] = dG[21];
        iArr184[dG[1]] = dG[67];
        iArr159[i181] = iArr184;
        int i182 = dG[31];
        int[] iArr185 = new int[dG[4]];
        iArr185[dG[0]] = dG[21];
        iArr185[dG[1]] = dG[67];
        iArr159[i182] = iArr185;
        int i183 = dG[32];
        int[] iArr186 = new int[dG[4]];
        iArr186[dG[0]] = dG[18];
        iArr186[dG[1]] = dG[164];
        iArr159[i183] = iArr186;
        int i184 = dG[33];
        int[] iArr187 = new int[dG[4]];
        iArr187[dG[0]] = dG[4];
        iArr187[dG[1]] = dG[67];
        iArr159[i184] = iArr187;
        int i185 = dG[34];
        int[] iArr188 = new int[dG[4]];
        iArr188[dG[0]] = dG[19];
        iArr188[dG[1]] = dG[68];
        iArr159[i185] = iArr188;
        int i186 = dG[35];
        int[] iArr189 = new int[dG[4]];
        iArr189[dG[0]] = dG[19];
        iArr189[dG[1]] = dG[164];
        iArr159[i186] = iArr189;
        int i187 = dG[36];
        int[] iArr190 = new int[dG[4]];
        iArr190[dG[0]] = dG[21];
        iArr190[dG[1]] = dG[161];
        iArr159[i187] = iArr190;
        int i188 = dG[37];
        int[] iArr191 = new int[dG[4]];
        iArr191[dG[0]] = dG[19];
        iArr191[dG[1]] = dG[45];
        iArr159[i188] = iArr191;
        p = iArr159;
        f313k = new short[dG[0]];
        hi = dG[171];
    }

    public final void a(int i2, short s, C0004ad c0004ad, short s2, short s3, byte b, C0004ad[] c0004adArr, byte b2) {
        this.gN = i2;
        this.A = s;
        this.gM = (dG[0] ^ hi) ^ hi;
        this.f245a = c0004ad;
        this.f315aP = bQ.a() + ((long) s2);
        if (this.gN == ((dG[1] ^ hi) ^ hi)) {
            if (this.A == ((dG[10] ^ hi) ^ hi)) {
                C0075cu.a((dG[27] ^ hi) ^ hi, (dG[1] ^ hi) ^ hi, b, this, (C0004ad) null, (dG[17] ^ hi) ^ hi, s2, ((dG[0] ^ hi) ^ hi) == true ? (short) 1 : (short) 0);
                C0075cu.a((dG[10] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi, b, this, this.f245a, (dG[1] ^ hi) ^ hi, s2, s3);
            }
            if (this.A == ((dG[31] ^ hi) ^ hi)) {
                C0075cu.a((dG[28] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi, b, this, (C0004ad) null, (dG[17] ^ hi) ^ hi, s2, ((dG[0] ^ hi) ^ hi) == true ? (short) 1 : (short) 0);
                C0075cu.a((dG[31] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi, b, this, this.f245a, (dG[1] ^ hi) ^ hi, s2, s3);
            }
            if (this.A == ((dG[32] ^ hi) ^ hi)) {
                C0075cu.a((dG[29] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi, b, this, (C0004ad) null, (dG[17] ^ hi) ^ hi, s2, ((dG[0] ^ hi) ^ hi) == true ? (short) 1 : (short) 0);
                C0075cu.a((dG[32] ^ hi) ^ hi, b2, b, c0004ad.bH, c0004ad.bB, (dG[1] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi, s2, c0004adArr);
            }
        }
    }

    public final void f(int i2, int i3, int i4) {
        if (i4 == ((dG[1] ^ hi) ^ hi) || C0007ag.j(i2 - this.gV) > ((dG[24] ^ hi) ^ hi) || C0007ag.j(i3 - this.gq) > ((dG[141] ^ hi) ^ hi)) {
            e(this.gV, this.gq, (dG[8] ^ hi) ^ hi);
            this.gV = i2;
            this.gq = i3;
            this.f320R.removeAllElements();
            this.hw = (dG[18] ^ hi) ^ hi;
            this.dD = (dG[0] ^ hi) ^ hi;
            this.f232a = null;
            this.gE = (dG[31] ^ hi) ^ hi;
            return;
        }
        int i5 = (dG[0] ^ hi) ^ hi;
        int i6 = (dG[0] ^ hi) ^ hi;
        int i7 = i2 - this.gV;
        int i8 = i3 - this.gq;
        if (i7 == 0 && i8 == 0) {
            i6 = (dG[1] ^ hi) ^ hi;
            this.dD = (dG[0] ^ hi) ^ hi;
        } else if (i8 == 0) {
            i6 = (dG[4] ^ hi) ^ hi;
            if (i7 > 0) {
                i5 = (dG[1] ^ hi) ^ hi;
            }
            if (i7 < 0) {
                i5 = (dG[6] ^ hi) ^ hi;
            }
        } else if (i8 != 0) {
            if (i8 < 0) {
                i6 = (dG[17] ^ hi) ^ hi;
            }
            if (i8 > 0) {
                i6 = (dG[5] ^ hi) ^ hi;
            }
            if (i7 < 0) {
                i5 = (dG[6] ^ hi) ^ hi;
            }
            if (i7 > 0) {
                i5 = (dG[1] ^ hi) ^ hi;
            }
        }
        this.f320R.addElement(new cR(i2, i3, i6, i5));
        if (this.hw != ((dG[18] ^ hi) ^ hi)) {
            this.gT = this.hw;
        }
        this.hw = (dG[18] ^ hi) ^ hi;
        this.dD = (dG[0] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(boolean z) {
        if (this.aK) {
            return;
        }
        C0075cu.m227a().iT = (dG[0] ^ hi) ^ hi;
        if (!z) {
            if (this.cD) {
                return;
            }
            if (this.cA) {
                C0075cu.m227a().iT = (dG[0] ^ hi) ^ hi;
                this.f310cC = (dG[1] ^ hi) ^ hi;
                C0014an.a().b(((dG[5] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
            }
            this.bO = (dG[0] ^ hi) ^ hi;
            this.gw = (dG[0] ^ hi) ^ hi;
            this.cD = (dG[1] ^ hi) ^ hi;
            this.gZ = (dG[0] ^ hi) ^ hi;
            this.hE = (dG[105] ^ hi) ^ hi;
            return;
        }
        if (this.bN) {
            return;
        }
        this.gw = (dG[0] ^ hi) ^ hi;
        this.hE = (dG[105] ^ hi) ^ hi;
        this.gZ = (dG[0] ^ hi) ^ hi;
        this.aH = System.currentTimeMillis();
        if (this.cA) {
            this.f310cC = (dG[1] ^ hi) ^ hi;
            if (this.ht == ((dG[1] ^ hi) ^ hi)) {
                C0014an.a().b(((dG[5] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
            }
            if (C0023aw.f175h == ((dG[57] ^ hi) ^ hi) && this.ht != ((dG[1] ^ hi) ^ hi)) {
                C0014an.a().b(((dG[5] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
            }
        }
        if (this.ht == ((dG[1] ^ hi) ^ hi)) {
            aY.a();
        }
        if (C0023aw.f175h == ((dG[57] ^ hi) ^ hi) && this.ht != ((dG[1] ^ hi) ^ hi)) {
            aY.a();
        }
        this.bN = (dG[1] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(short s, boolean z, byte b, byte b2, byte b3, short s2, byte b4) {
        this.aR = (dG[1] ^ hi) ^ hi;
        this.aq = C0073cs.ab + 10000;
        this.A = s;
        this.cr = z;
        this.am = b;
        this.f275bU = b3;
        this.gM = (dG[0] ^ hi) ^ hi;
        this.gN = (dG[0] ^ hi) ^ hi;
        long jA = bQ.a();
        if (this.cA) {
            this.f258d.af = jA;
            if (this.f258d.a.ek == ((dG[4] ^ hi) ^ hi)) {
                this.aF = 1L;
            } else if (this.f258d.a.ek != ((dG[1] ^ hi) ^ hi)) {
                this.aF -= (long) this.f258d.ee;
            } else {
                this.aF -= (((long) this.f258d.ee) * this.aE) / 100;
            }
            m206c().hb -= (dG[1] ^ hi) ^ hi;
            C0075cu.m227a().dc = (dG[1] ^ hi) ^ hi;
            C0075cu.m227a().bi = 0L;
            if (this.aF < 0) {
                this.aF = 0L;
            }
        }
        if (s == ((dG[10] ^ hi) ^ hi)) {
            C0075cu.a((dG[27] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi, b2, m197b(), (C0004ad) null, (dG[17] ^ hi) ^ hi, s2, ((dG[0] ^ hi) ^ hi) == true ? (short) 1 : (short) 0);
            C0075cu.a((dG[30] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi, b2, m197b(), (C0004ad) null, (dG[1] ^ hi) ^ hi, s2, ((dG[0] ^ hi) ^ hi) == true ? (short) 1 : (short) 0);
        } else if (s == ((dG[31] ^ hi) ^ hi)) {
            C0075cu.a((dG[28] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi, b2, m197b(), (C0004ad) null, (dG[17] ^ hi) ^ hi, s2, ((dG[0] ^ hi) ^ hi) == true ? (short) 1 : (short) 0);
            C0075cu.a((dG[11] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi, b2, m197b(), (C0004ad) null, (dG[1] ^ hi) ^ hi, s2, ((dG[0] ^ hi) ^ hi) == true ? (short) 1 : (short) 0);
        } else if (s == ((dG[32] ^ hi) ^ hi)) {
            C0075cu.a((dG[29] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi, b2, m197b(), (C0004ad) null, (dG[17] ^ hi) ^ hi, s2, ((dG[0] ^ hi) ^ hi) == true ? (short) 1 : (short) 0);
            C0075cu.a((dG[9] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi, b2, m197b(), (C0004ad) null, (dG[1] ^ hi) ^ hi, s2, ((dG[0] ^ hi) ^ hi) == true ? (short) 1 : (short) 0);
        }
        if (this.am == ((dG[1] ^ hi) ^ hi)) {
            if (this.cr) {
                byte[] bArr = new byte[(dG[19] ^ hi) ^ hi];
                bArr[(dG[0] ^ hi) ^ hi] = ((dG[37] ^ hi) ^ hi) == true ? 1 : 0;
                bArr[(dG[1] ^ hi) ^ hi] = ((dG[37] ^ hi) ^ hi) == true ? 1 : 0;
                bArr[(dG[4] ^ hi) ^ hi] = ((dG[37] ^ hi) ^ hi) == true ? 1 : 0;
                bArr[(dG[17] ^ hi) ^ hi] = ((dG[37] ^ hi) ^ hi) == true ? 1 : 0;
                bArr[(dG[5] ^ hi) ^ hi] = ((dG[37] ^ hi) ^ hi) == true ? 1 : 0;
                bArr[(dG[2] ^ hi) ^ hi] = ((dG[37] ^ hi) ^ hi) == true ? 1 : 0;
                bArr[(dG[18] ^ hi) ^ hi] = ((dG[36] ^ hi) ^ hi) == true ? 1 : 0;
                this.m = bArr;
                byte[] bArr2 = new byte[(dG[1] ^ hi) ^ hi];
                bArr2[(dG[0] ^ hi) ^ hi] = ((dG[37] ^ hi) ^ hi) == true ? 1 : 0;
                this.f291o = bArr2;
                byte[] bArr3 = new byte[(dG[1] ^ hi) ^ hi];
                bArr3[(dG[0] ^ hi) ^ hi] = ((dG[7] ^ hi) ^ hi) == true ? 1 : 0;
                this.f298p = bArr3;
            } else {
                byte[] bArr4 = new byte[(dG[19] ^ hi) ^ hi];
                bArr4[(dG[0] ^ hi) ^ hi] = ((dG[29] ^ hi) ^ hi) == true ? 1 : 0;
                bArr4[(dG[1] ^ hi) ^ hi] = ((dG[29] ^ hi) ^ hi) == true ? 1 : 0;
                bArr4[(dG[4] ^ hi) ^ hi] = ((dG[29] ^ hi) ^ hi) == true ? 1 : 0;
                bArr4[(dG[17] ^ hi) ^ hi] = ((dG[29] ^ hi) ^ hi) == true ? 1 : 0;
                bArr4[(dG[5] ^ hi) ^ hi] = ((dG[29] ^ hi) ^ hi) == true ? 1 : 0;
                bArr4[(dG[2] ^ hi) ^ hi] = ((dG[29] ^ hi) ^ hi) == true ? 1 : 0;
                bArr4[(dG[18] ^ hi) ^ hi] = ((dG[28] ^ hi) ^ hi) == true ? 1 : 0;
                this.m = bArr4;
                byte[] bArr5 = new byte[(dG[1] ^ hi) ^ hi];
                bArr5[(dG[0] ^ hi) ^ hi] = ((dG[29] ^ hi) ^ hi) == true ? 1 : 0;
                this.f291o = bArr5;
                this.f298p = new byte[(dG[1] ^ hi) ^ hi];
            }
        }
        if (this.am == ((dG[4] ^ hi) ^ hi)) {
            if (this.cr) {
                byte[] bArr6 = new byte[(dG[1] ^ hi) ^ hi];
                bArr6[(dG[0] ^ hi) ^ hi] = ((dG[37] ^ hi) ^ hi) == true ? 1 : 0;
                this.m = bArr6;
                byte[] bArr7 = new byte[(dG[18] ^ hi) ^ hi];
                bArr7[(dG[0] ^ hi) ^ hi] = ((dG[32] ^ hi) ^ hi) == true ? 1 : 0;
                bArr7[(dG[1] ^ hi) ^ hi] = ((dG[32] ^ hi) ^ hi) == true ? 1 : 0;
                bArr7[(dG[4] ^ hi) ^ hi] = ((dG[32] ^ hi) ^ hi) == true ? 1 : 0;
                bArr7[(dG[17] ^ hi) ^ hi] = ((dG[33] ^ hi) ^ hi) == true ? 1 : 0;
                bArr7[(dG[5] ^ hi) ^ hi] = ((dG[33] ^ hi) ^ hi) == true ? 1 : 0;
                bArr7[(dG[2] ^ hi) ^ hi] = ((dG[33] ^ hi) ^ hi) == true ? 1 : 0;
                this.f291o = bArr7;
                byte[] bArr8 = new byte[(dG[1] ^ hi) ^ hi];
                bArr8[(dG[0] ^ hi) ^ hi] = ((dG[7] ^ hi) ^ hi) == true ? 1 : 0;
                this.f298p = bArr8;
            } else {
                byte[] bArr9 = new byte[(dG[1] ^ hi) ^ hi];
                bArr9[(dG[0] ^ hi) ^ hi] = ((dG[29] ^ hi) ^ hi) == true ? 1 : 0;
                this.m = bArr9;
                byte[] bArr10 = new byte[(dG[18] ^ hi) ^ hi];
                bArr10[(dG[0] ^ hi) ^ hi] = ((dG[22] ^ hi) ^ hi) == true ? 1 : 0;
                bArr10[(dG[1] ^ hi) ^ hi] = ((dG[22] ^ hi) ^ hi) == true ? 1 : 0;
                bArr10[(dG[4] ^ hi) ^ hi] = ((dG[22] ^ hi) ^ hi) == true ? 1 : 0;
                bArr10[(dG[17] ^ hi) ^ hi] = ((dG[23] ^ hi) ^ hi) == true ? 1 : 0;
                bArr10[(dG[5] ^ hi) ^ hi] = ((dG[23] ^ hi) ^ hi) == true ? 1 : 0;
                bArr10[(dG[2] ^ hi) ^ hi] = ((dG[23] ^ hi) ^ hi) == true ? 1 : 0;
                this.f291o = bArr10;
                this.f298p = new byte[(dG[1] ^ hi) ^ hi];
            }
        }
        if (this.am == ((dG[5] ^ hi) ^ hi)) {
            if (this.cr) {
                byte[] bArr11 = new byte[(dG[19] ^ hi) ^ hi];
                bArr11[(dG[0] ^ hi) ^ hi] = ((dG[19] ^ hi) ^ hi) == true ? 1 : 0;
                bArr11[(dG[1] ^ hi) ^ hi] = ((dG[19] ^ hi) ^ hi) == true ? 1 : 0;
                bArr11[(dG[4] ^ hi) ^ hi] = ((dG[19] ^ hi) ^ hi) == true ? 1 : 0;
                bArr11[(dG[17] ^ hi) ^ hi] = ((dG[7] ^ hi) ^ hi) == true ? 1 : 0;
                bArr11[(dG[5] ^ hi) ^ hi] = ((dG[7] ^ hi) ^ hi) == true ? 1 : 0;
                bArr11[(dG[2] ^ hi) ^ hi] = ((dG[7] ^ hi) ^ hi) == true ? 1 : 0;
                bArr11[(dG[18] ^ hi) ^ hi] = ((dG[7] ^ hi) ^ hi) == true ? 1 : 0;
                this.m = bArr11;
                byte[] bArr12 = new byte[(dG[1] ^ hi) ^ hi];
                bArr12[(dG[0] ^ hi) ^ hi] = ((dG[7] ^ hi) ^ hi) == true ? 1 : 0;
                this.f291o = bArr12;
                byte[] bArr13 = new byte[(dG[1] ^ hi) ^ hi];
                bArr13[(dG[0] ^ hi) ^ hi] = ((dG[7] ^ hi) ^ hi) == true ? 1 : 0;
                this.f298p = bArr13;
            } else {
                byte[] bArr14 = new byte[(dG[18] ^ hi) ^ hi];
                bArr14[(dG[0] ^ hi) ^ hi] = ((dG[26] ^ hi) ^ hi) == true ? 1 : 0;
                bArr14[(dG[1] ^ hi) ^ hi] = ((dG[26] ^ hi) ^ hi) == true ? 1 : 0;
                bArr14[(dG[4] ^ hi) ^ hi] = ((dG[26] ^ hi) ^ hi) == true ? 1 : 0;
                bArr14[(dG[17] ^ hi) ^ hi] = ((dG[27] ^ hi) ^ hi) == true ? 1 : 0;
                bArr14[(dG[5] ^ hi) ^ hi] = ((dG[27] ^ hi) ^ hi) == true ? 1 : 0;
                bArr14[(dG[2] ^ hi) ^ hi] = ((dG[27] ^ hi) ^ hi) == true ? 1 : 0;
                this.m = bArr14;
                byte[] bArr15 = new byte[(dG[1] ^ hi) ^ hi];
                bArr15[(dG[0] ^ hi) ^ hi] = ((dG[27] ^ hi) ^ hi) == true ? 1 : 0;
                this.f291o = bArr15;
                this.f298p = new byte[(dG[1] ^ hi) ^ hi];
            }
        }
        if (this.am == ((dG[17] ^ hi) ^ hi)) {
            if (!this.cr) {
                byte[] bArr16 = new byte[(dG[21] ^ hi) ^ hi];
                bArr16[(dG[0] ^ hi) ^ hi] = ((dG[10] ^ hi) ^ hi) == true ? 1 : 0;
                bArr16[(dG[1] ^ hi) ^ hi] = ((dG[10] ^ hi) ^ hi) == true ? 1 : 0;
                bArr16[(dG[4] ^ hi) ^ hi] = ((dG[10] ^ hi) ^ hi) == true ? 1 : 0;
                bArr16[(dG[17] ^ hi) ^ hi] = ((dG[26] ^ hi) ^ hi) == true ? 1 : 0;
                bArr16[(dG[5] ^ hi) ^ hi] = ((dG[26] ^ hi) ^ hi) == true ? 1 : 0;
                bArr16[(dG[2] ^ hi) ^ hi] = ((dG[26] ^ hi) ^ hi) == true ? 1 : 0;
                bArr16[(dG[18] ^ hi) ^ hi] = ((dG[27] ^ hi) ^ hi) == true ? 1 : 0;
                bArr16[(dG[19] ^ hi) ^ hi] = ((dG[27] ^ hi) ^ hi) == true ? 1 : 0;
                bArr16[(dG[16] ^ hi) ^ hi] = ((dG[27] ^ hi) ^ hi) == true ? 1 : 0;
                this.m = bArr16;
                byte[] bArr17 = new byte[(dG[1] ^ hi) ^ hi];
                bArr17[(dG[0] ^ hi) ^ hi] = ((dG[29] ^ hi) ^ hi) == true ? 1 : 0;
                this.f291o = bArr17;
                this.f298p = new byte[(dG[1] ^ hi) ^ hi];
                return;
            }
            byte[] bArr18 = new byte[(dG[8] ^ hi) ^ hi];
            bArr18[(dG[0] ^ hi) ^ hi] = ((dG[9] ^ hi) ^ hi) == true ? 1 : 0;
            bArr18[(dG[1] ^ hi) ^ hi] = ((dG[9] ^ hi) ^ hi) == true ? 1 : 0;
            bArr18[(dG[4] ^ hi) ^ hi] = ((dG[9] ^ hi) ^ hi) == true ? 1 : 0;
            bArr18[(dG[17] ^ hi) ^ hi] = ((dG[19] ^ hi) ^ hi) == true ? 1 : 0;
            bArr18[(dG[5] ^ hi) ^ hi] = ((dG[19] ^ hi) ^ hi) == true ? 1 : 0;
            bArr18[(dG[2] ^ hi) ^ hi] = ((dG[19] ^ hi) ^ hi) == true ? 1 : 0;
            bArr18[(dG[18] ^ hi) ^ hi] = ((dG[7] ^ hi) ^ hi) == true ? 1 : 0;
            bArr18[(dG[19] ^ hi) ^ hi] = ((dG[7] ^ hi) ^ hi) == true ? 1 : 0;
            bArr18[(dG[16] ^ hi) ^ hi] = ((dG[7] ^ hi) ^ hi) == true ? 1 : 0;
            bArr18[(dG[21] ^ hi) ^ hi] = ((dG[7] ^ hi) ^ hi) == true ? 1 : 0;
            this.m = bArr18;
            byte[] bArr19 = new byte[(dG[1] ^ hi) ^ hi];
            bArr19[(dG[0] ^ hi) ^ hi] = ((dG[37] ^ hi) ^ hi) == true ? 1 : 0;
            this.f291o = bArr19;
            byte[] bArr20 = new byte[(dG[1] ^ hi) ^ hi];
            bArr20[(dG[0] ^ hi) ^ hi] = ((dG[7] ^ hi) ^ hi) == true ? 1 : 0;
            this.f298p = bArr20;
        }
    }

    public final void gI() {
        if (this.ht == 0) {
            this.cg = (dG[97] ^ hi) ^ hi;
        } else if (this.ht == ((dG[1] ^ hi) ^ hi)) {
            this.cg = (dG[98] ^ hi) ^ hi;
        } else if (this.ht == ((dG[4] ^ hi) ^ hi)) {
            this.cg = (dG[97] ^ hi) ^ hi;
        }
    }

    public final void a(C0069co c0069co) {
        j((dG[0] ^ hi) ^ hi, c0069co.bC);
        this.P.addElement(c0069co);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: B, reason: collision with other method in class */
    public final boolean m202B() {
        return (this.f258d == null || !this.f258d.a.l()) ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi;
    }

    /* JADX WARN: Code duplicated, block: B:182:0x0826  */
    /* JADX WARN: Code duplicated, block: B:221:0x0959  */
    /* JADX WARN: Multi-variable type inference failed */
    public void df() {
        if (I.a != null || C0101x.G) {
            return;
        }
        if (m206c().f238b != null || m206c().f256a != null || m206c().a != null) {
            this.hh = (dG[143] ^ hi) ^ hi;
            return;
        }
        if (this.hh > 0) {
            this.hh -= (dG[1] ^ hi) ^ hi;
            return;
        }
        if (f285cp && this.f254m != null && (this.f254m.hw == ((dG[20] ^ hi) ^ hi) || this.f254m.cF)) {
            this.f254m = null;
        }
        if (C0073cs.ih % ((dG[4] ^ hi) ^ hi) == 0 || b(this.f254m)) {
            return;
        }
        int i2 = (dG[0] ^ hi) ^ hi;
        if (this.f240a != null && (this.f240a.bC == 0 || this.f240a.bC == ((dG[1] ^ hi) ^ hi) || this.f240a.bC == ((dG[17] ^ hi) ^ hi) || this.f240a.bC == ((dG[2] ^ hi) ^ hi))) {
            i2 = (dG[44] ^ hi) ^ hi;
        }
        int[] iArr = new int[(dG[5] ^ hi) ^ hi];
        iArr[(dG[0] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr[(dG[1] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr[(dG[4] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        iArr[(dG[17] ^ hi) ^ hi] = (dG[6] ^ hi) ^ hi;
        int i3 = C0075cu.iR - ((dG[8] ^ hi) ^ hi);
        int i4 = C0075cu.iR + C0073cs.cl + ((dG[8] ^ hi) ^ hi);
        int i5 = C0075cu.iW;
        int i6 = ((C0075cu.iW + C0073cs.dj) - C0075cu.cJ) + ((dG[8] ^ hi) ^ hi);
        if (f285cp) {
            if (this.f242e != null && this.f242e.jL != ((dG[1] ^ hi) ^ hi) && this.f242e.jL != 0 && i3 <= this.f242e.f205do && this.f242e.f205do <= i4 && i5 <= this.f242e.dq && this.f242e.dq <= i6) {
                return;
            }
            if (this.c != null && i3 <= this.c.gV && this.c.gV <= i4 && i5 <= this.c.gq && this.c.gq <= i6) {
                return;
            }
            if (this.f254m != null && i3 <= this.f254m.gV && this.f254m.gV <= i4 && i5 <= this.f254m.gq && this.f254m.gq <= i6) {
                return;
            }
            if (this.f294a != null && i3 <= this.f294a.bC && this.f294a.bC <= i4 && i5 <= this.f294a.bH && this.f294a.bH <= i6) {
                return;
            } else {
                f285cp = (dG[0] ^ hi) ^ hi;
            }
        }
        int i7 = m206c().gV - ((dG[142] ^ hi) ^ hi);
        int i8 = m206c().gV + ((dG[142] ^ hi) ^ hi);
        int i9 = m206c().gq - ((dG[36] ^ hi) ^ hi);
        int i10 = m206c().gq + ((dG[36] ^ hi) ^ hi);
        if (this.c != null && this.c.f210a.bC == ((dG[18] ^ hi) ^ hi)) {
            i7 = m206c().gV - ((dG[29] ^ hi) ^ hi);
            i8 = m206c().gV + ((dG[29] ^ hi) ^ hi);
            i9 = m206c().gq - ((dG[8] ^ hi) ^ hi);
            i10 = m206c().gq + ((dG[8] ^ hi) ^ hi);
        }
        if (this.c == null) {
            for (int i11 = (dG[0] ^ hi) ^ hi; i11 < C0075cu.ab.size(); i11++) {
                cW cWVar = (cW) C0075cu.ab.elementAt(i11);
                if (cWVar.hw != ((dG[20] ^ hi) ^ hi)) {
                    int iAbs = Math.abs(m206c().gV - cWVar.gV);
                    int iAbs2 = Math.abs(m206c().gq - cWVar.gq);
                    int i12 = iAbs > iAbs2 ? iAbs : iAbs2;
                    i7 = m206c().gV - ((dG[142] ^ hi) ^ hi);
                    i8 = m206c().gV + ((dG[142] ^ hi) ^ hi);
                    i9 = m206c().gq - ((dG[36] ^ hi) ^ hi);
                    i10 = m206c().gq + ((dG[36] ^ hi) ^ hi);
                    if (cWVar.f210a.bC == ((dG[18] ^ hi) ^ hi)) {
                        i7 = m206c().gV - ((dG[29] ^ hi) ^ hi);
                        i8 = m206c().gV + ((dG[29] ^ hi) ^ hi);
                        i9 = m206c().gq - ((dG[8] ^ hi) ^ hi);
                        i10 = m206c().gq + ((dG[8] ^ hi) ^ hi);
                    }
                    if (i7 <= cWVar.gV && cWVar.gV <= i8 && i9 <= cWVar.gq && cWVar.gq <= i10 && (this.c == null || i12 < iArr[(dG[1] ^ hi) ^ hi])) {
                        this.c = cWVar;
                        iArr[(dG[1] ^ hi) ^ hi] = i12;
                    }
                }
            }
        } else {
            if (i7 <= this.c.gV && this.c.gV <= i8 && i9 <= this.c.gq && this.c.gq <= i10) {
                m((dG[1] ^ hi) ^ hi);
                return;
            }
            gt();
            for (int i13 = (dG[0] ^ hi) ^ hi; i13 < C0075cu.ab.size(); i13++) {
                cW cWVar2 = (cW) C0075cu.ab.elementAt(i13);
                if (cWVar2.hw != ((dG[20] ^ hi) ^ hi)) {
                    int iAbs3 = Math.abs(m206c().gV - cWVar2.gV);
                    int iAbs4 = Math.abs(m206c().gq - cWVar2.gq);
                    int i14 = iAbs3 > iAbs4 ? iAbs3 : iAbs4;
                    i7 = m206c().gV - ((dG[142] ^ hi) ^ hi);
                    i8 = m206c().gV + ((dG[142] ^ hi) ^ hi);
                    i9 = m206c().gq - ((dG[36] ^ hi) ^ hi);
                    i10 = m206c().gq + ((dG[36] ^ hi) ^ hi);
                    if (cWVar2.f210a.bC == ((dG[18] ^ hi) ^ hi)) {
                        i7 = m206c().gV - ((dG[29] ^ hi) ^ hi);
                        i8 = m206c().gV + ((dG[29] ^ hi) ^ hi);
                        i9 = m206c().gq - ((dG[8] ^ hi) ^ hi);
                        i10 = m206c().gq + ((dG[8] ^ hi) ^ hi);
                    }
                    if (i7 <= cWVar2.gV && cWVar2.gV <= i8 && i9 <= cWVar2.gq && cWVar2.gq <= i10 && (this.c == null || i14 < iArr[(dG[1] ^ hi) ^ hi])) {
                        this.c = cWVar2;
                        iArr[(dG[1] ^ hi) ^ hi] = i14;
                    }
                }
            }
        }
        if (this.f294a == null) {
            for (int i15 = (dG[0] ^ hi) ^ hi; i15 < C0075cu.ad.size(); i15++) {
                cF cFVar = (cF) C0075cu.ad.elementAt(i15);
                int iAbs5 = Math.abs(m206c().gV - cFVar.bC);
                int iAbs6 = Math.abs(m206c().gq - cFVar.bH);
                int i16 = iAbs5 > iAbs6 ? iAbs5 : iAbs6;
                if (iAbs5 <= ((dG[39] ^ hi) ^ hi) && iAbs6 <= ((dG[39] ^ hi) ^ hi) && (this.f294a == null || i16 < iArr[(dG[17] ^ hi) ^ hi])) {
                    if (C0075cu.m227a().iT != 0) {
                        C0075cu.m227a();
                        if (!C0075cu.r() || cFVar.a.aJ == ((dG[21] ^ hi) ^ hi)) {
                            this.f294a = cFVar;
                            iArr[(dG[17] ^ hi) ^ hi] = i16;
                        }
                    } else {
                        this.f294a = cFVar;
                        iArr[(dG[17] ^ hi) ^ hi] = i16;
                    }
                }
            }
        } else {
            if (i7 <= this.f294a.bC && this.f294a.bC <= i8 && i9 <= this.f294a.bH && this.f294a.bH <= i10) {
                m((dG[17] ^ hi) ^ hi);
                return;
            }
            this.f294a = null;
            for (int i17 = (dG[0] ^ hi) ^ hi; i17 < C0075cu.ad.size(); i17++) {
                cF cFVar2 = (cF) C0075cu.ad.elementAt(i17);
                int iAbs7 = Math.abs(m206c().gV - cFVar2.bC);
                int iAbs8 = Math.abs(m206c().gq - cFVar2.bH);
                int i18 = iAbs7 > iAbs8 ? iAbs7 : iAbs8;
                if (i7 <= cFVar2.bC && cFVar2.bC <= i8 && i9 <= cFVar2.bH && cFVar2.bH <= i10 && (this.f294a == null || i18 < iArr[(dG[17] ^ hi) ^ hi])) {
                    if (C0075cu.m227a().iT != 0) {
                        C0075cu.m227a();
                        if (!C0075cu.r() || cFVar2.a.aJ == ((dG[21] ^ hi) ^ hi)) {
                            this.f294a = cFVar2;
                            iArr[(dG[17] ^ hi) ^ hi] = i18;
                        }
                    } else {
                        this.f294a = cFVar2;
                        iArr[(dG[17] ^ hi) ^ hi] = i18;
                    }
                }
            }
        }
        int I = (m206c().gV - m206c().I()) - ((dG[8] ^ hi) ^ hi);
        int I2 = m206c().gV + m206c().I() + ((dG[8] ^ hi) ^ hi);
        int iH = ((m206c().gq - m206c().H()) - i2) - ((dG[29] ^ hi) ^ hi);
        int iH2 = m206c().gq + m206c().H() + ((dG[29] ^ hi) ^ hi);
        int i19 = iH2;
        if (iH2 > m206c().gq + ((dG[36] ^ hi) ^ hi)) {
            i19 = m206c().gq + ((dG[36] ^ hi) ^ hi);
        }
        if (this.f242e == null) {
            for (int i20 = (dG[0] ^ hi) ^ hi; i20 < C0075cu.f380ae.size(); i20++) {
                cO cOVar = (cO) C0075cu.f380ae.elementAt(i20);
                int iAbs9 = Math.abs(m206c().gV - cOVar.f205do);
                int iAbs10 = Math.abs(m206c().gq - cOVar.dq);
                int i21 = iAbs9 > iAbs10 ? iAbs9 : iAbs10;
                if (I <= cOVar.f205do && cOVar.f205do <= I2 && iH <= cOVar.dq && cOVar.dq <= i19 && (this.f242e == null || i21 < iArr[(dG[0] ^ hi) ^ hi])) {
                    this.f242e = cOVar;
                    iArr[(dG[0] ^ hi) ^ hi] = i21;
                }
            }
        } else {
            if (this.f242e.jL != ((dG[1] ^ hi) ^ hi) && this.f242e.jL != 0 && I <= this.f242e.f205do && this.f242e.f205do <= I2 && iH <= this.f242e.dq && this.f242e.dq <= i19) {
                m((dG[0] ^ hi) ^ hi);
                return;
            }
            this.f242e = null;
            for (int i22 = (dG[0] ^ hi) ^ hi; i22 < C0075cu.f380ae.size(); i22++) {
                cO cOVar2 = (cO) C0075cu.f380ae.elementAt(i22);
                int iAbs11 = Math.abs(m206c().gV - cOVar2.f205do);
                int iAbs12 = Math.abs(m206c().gq - cOVar2.dq);
                int i23 = iAbs11 > iAbs12 ? iAbs11 : iAbs12;
                if (I <= cOVar2.f205do && cOVar2.f205do <= I2 && iH <= cOVar2.dq && cOVar2.dq <= i19 && (this.f242e == null || i23 < iArr[(dG[0] ^ hi) ^ hi])) {
                    this.f242e = cOVar2;
                    iArr[(dG[0] ^ hi) ^ hi] = i23;
                }
            }
        }
        if (this.f254m == null) {
            for (int i24 = (dG[0] ^ hi) ^ hi; i24 < C0075cu.Z.size(); i24++) {
                C0059ce c0059ce = (C0059ce) C0075cu.Z.elementAt(i24);
                if (c0059ce.hw != ((dG[20] ^ hi) ^ hi) && !c0059ce.cF && this.v == 0 && this.f308H == 0) {
                    int iAbs13 = Math.abs(m206c().gV - c0059ce.gV);
                    int iAbs14 = Math.abs(m206c().gq - c0059ce.gq);
                    int i25 = iAbs13 > iAbs14 ? iAbs13 : iAbs14;
                    if (I <= c0059ce.gV && c0059ce.gV <= I2 && iH <= c0059ce.gq && c0059ce.gq <= i19 && (this.f254m == null || i25 < iArr[(dG[4] ^ hi) ^ hi])) {
                        this.f254m = c0059ce;
                        iArr[(dG[4] ^ hi) ^ hi] = i25;
                    }
                }
            }
        } else {
            if (I <= this.f254m.gV && this.f254m.gV <= I2 && iH <= this.f254m.gq && this.f254m.gq <= i19 && this.f254m.hw != ((dG[20] ^ hi) ^ hi) && !this.f254m.cF) {
                m((dG[4] ^ hi) ^ hi);
                return;
            }
            this.f254m = null;
            for (int i26 = (dG[0] ^ hi) ^ hi; i26 < C0075cu.Z.size(); i26++) {
                C0059ce c0059ce2 = (C0059ce) C0075cu.Z.elementAt(i26);
                if (c0059ce2.hw != ((dG[20] ^ hi) ^ hi) && !c0059ce2.cF && this.v == 0 && this.f308H == 0) {
                    int iAbs15 = Math.abs(m206c().gV - c0059ce2.gV);
                    int iAbs16 = Math.abs(m206c().gq - c0059ce2.gq);
                    int i27 = iAbs15 > iAbs16 ? iAbs15 : iAbs16;
                    if (I <= c0059ce2.gV && c0059ce2.gV <= I2 && iH <= c0059ce2.gq && c0059ce2.gq <= i19 && (this.f254m == null || i27 < iArr[(dG[4] ^ hi) ^ hi])) {
                        this.f254m = c0059ce2;
                        iArr[(dG[4] ^ hi) ^ hi] = i27;
                    }
                }
            }
        }
        int i28 = (dG[6] ^ hi) ^ hi;
        for (int i29 = (dG[0] ^ hi) ^ hi; i29 < iArr.length; i29++) {
            if (i28 == ((dG[6] ^ hi) ^ hi)) {
                if (iArr[i29] != ((dG[6] ^ hi) ^ hi)) {
                    i28 = i29;
                }
            } else if (iArr[i29] < iArr[i28] && iArr[i29] != ((dG[6] ^ hi) ^ hi)) {
                i28 = i29;
            }
        }
        m(i28);
        if (this.cA && m205D()) {
            if (this.f242e != null && !this.f242e.dW) {
                this.f242e = null;
            }
            this.c = null;
            this.f294a = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(byte b) {
        int i2 = (dG[1] ^ hi) ^ hi;
        for (int i3 = (dG[0] ^ hi) ^ hi; i3 < C0075cu.Y.size(); i3++) {
            bL bLVar = (bL) C0075cu.Y.elementAt(i3);
            if (bLVar != null) {
                if (bLVar.L == b) {
                    return (dG[1] ^ hi) ^ hi;
                }
                i2 = (dG[0] ^ hi) ^ hi;
            }
        }
        return i2;
    }

    public int I() {
        return this.f258d != null ? this.f258d.di : (dG[0] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.InterfaceC0078cx
    public final boolean p() {
        return (dG[0] ^ hi) ^ hi;
    }

    public final void gJ() {
        int i2 = (dG[0] ^ hi) ^ hi;
        this.gt = this.gV;
        if (C0023aw.a(this.gV, this.gq, (dG[4] ^ hi) ^ hi)) {
            this.gk = this.gq;
            return;
        }
        this.gk = this.gq;
        while (i2 < ((dG[36] ^ hi) ^ hi)) {
            i2++;
            this.gk += (dG[10] ^ hi) ^ hi;
            if (C0023aw.a(this.gt, this.gk, (dG[4] ^ hi) ^ hi)) {
                if (this.gk % ((dG[10] ^ hi) ^ hi) != 0) {
                    this.gk -= this.gk % ((dG[10] ^ hi) ^ hi);
                    return;
                }
                return;
            }
        }
    }

    public final void ab(aA aAVar) {
        if (!D.N && this.hu > C0075cu.iR && this.hu < C0075cu.iR + C0073cs.cl) {
            if (this.cA) {
                if (this.bX || this.f290cv || this.cy) {
                    if (this.s >= F) {
                        C0072cr c0072crM119a = bQ.m119a(new StringBuffer().append(this.bV).append(this.s - F).append(Y.b("7D")).toString());
                        if (c0072crM119a != null) {
                            c0072crM119a.a((this.hc / ((dG[4] ^ hi) ^ hi)) % c0072crM119a.bB, this.hu, this.gY + this.hO, this.gU, (dG[17] ^ hi) ^ hi, aAVar);
                            return;
                        }
                        return;
                    }
                    if (this.f288ct) {
                        c(this.dI);
                        if (cO.a[(dG[70] ^ hi) ^ hi] == null || cO.a[(dG[70] ^ hi) ^ hi].d == null) {
                            bW();
                            return;
                        } else {
                            cO.a[(dG[70] ^ hi) ^ hi].d.c(aAVar, this.gK, this.hu + (this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[68] ^ hi) ^ hi : (dG[16] ^ hi) ^ hi), this.gY + ((dG[77] ^ hi) ^ hi), this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi);
                            return;
                        }
                    }
                    if (this.cl) {
                        aAVar.b(f295i, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[54] ^ hi) ^ hi), (dG[54] ^ hi) ^ hi, (dG[54] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                        return;
                    }
                    if (this.gI == 0) {
                        if (this.cj) {
                            aAVar.b(R, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[44] ^ hi) ^ hi), (dG[70] ^ hi) ^ hi, (dG[44] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                            return;
                        } else {
                            aAVar.b(f264x, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[44] ^ hi) ^ hi), (dG[70] ^ hi) ^ hi, (dG[44] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                            return;
                        }
                    }
                    if (this.gI == ((dG[1] ^ hi) ^ hi)) {
                        if (this.cj) {
                            aAVar.b(k, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[44] ^ hi) ^ hi), (dG[70] ^ hi) ^ hi, (dG[44] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                            return;
                        } else {
                            aAVar.b(X, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[44] ^ hi) ^ hi), (dG[70] ^ hi) ^ hi, (dG[44] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (this.cA) {
                return;
            }
            if (this.s >= F) {
                C0072cr c0072crM119a2 = bQ.m119a(new StringBuffer().append(this.bV).append(this.s - F).append(Y.b("7D")).toString());
                if (c0072crM119a2 != null) {
                    c0072crM119a2.a((this.hc / ((dG[4] ^ hi) ^ hi)) % c0072crM119a2.bB, this.hu, this.gY + this.hO, this.gU, (dG[17] ^ hi) ^ hi, aAVar);
                    return;
                }
                return;
            }
            if (this.f288ct) {
                c(this.dI);
                if (cO.a[(dG[70] ^ hi) ^ hi] == null || cO.a[(dG[70] ^ hi) ^ hi].d == null) {
                    bW();
                    return;
                } else {
                    cO.a[(dG[70] ^ hi) ^ hi].d.c(aAVar, this.gK, this.hu + (this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[68] ^ hi) ^ hi : (dG[16] ^ hi) ^ hi), this.gY + ((dG[77] ^ hi) ^ hi), this.f275bU == ((dG[1] ^ hi) ^ hi) ? (dG[0] ^ hi) ^ hi : (dG[1] ^ hi) ^ hi, (dG[0] ^ hi) ^ hi);
                    return;
                }
            }
            if (this.cl) {
                aAVar.b(f295i, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[54] ^ hi) ^ hi), (dG[54] ^ hi) ^ hi, (dG[54] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                return;
            }
            if (this.cy) {
                if (this.gI == 0) {
                    if (this.cj) {
                        aAVar.b(R, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[44] ^ hi) ^ hi), (dG[70] ^ hi) ^ hi, (dG[44] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                        return;
                    } else {
                        aAVar.b(f264x, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[44] ^ hi) ^ hi), (dG[70] ^ hi) ^ hi, (dG[44] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                        return;
                    }
                }
                if (this.gI == ((dG[1] ^ hi) ^ hi)) {
                    if (this.cj) {
                        aAVar.b(k, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[44] ^ hi) ^ hi), (dG[70] ^ hi) ^ hi, (dG[44] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                    } else {
                        aAVar.b(X, (dG[0] ^ hi) ^ hi, this.n[this.hK] * ((dG[44] ^ hi) ^ hi), (dG[70] ^ hi) ^ hi, (dG[44] ^ hi) ^ hi, this.gU, this.hu + this.hM, this.gY + this.hk + this.hO, (dG[0] ^ hi) ^ hi);
                    }
                }
            }
        }
    }

    public final void b(C0018ar c0018ar, int i2) {
        this.f238b = c0018ar;
        if (c0018ar.bC >= 0 && c0018ar.bC <= ((dG[18] ^ hi) ^ hi)) {
            int iE = C0007ag.e((dG[0] ^ hi) ^ hi, c0018ar.bC + ((dG[5] ^ hi) ^ hi)) - ((dG[1] ^ hi) ^ hi);
            int i3 = iE;
            if (iE < 0) {
                i3 = (dG[0] ^ hi) ^ hi;
            }
            if (i3 > ((dG[18] ^ hi) ^ hi)) {
                i3 = (dG[18] ^ hi) ^ hi;
            }
            this.f278c = C0075cu.f404a[i3];
        } else if (c0018ar.bC >= ((dG[23] ^ hi) ^ hi) && c0018ar.bC <= ((dG[29] ^ hi) ^ hi)) {
            int iE2 = C0007ag.e((dG[0] ^ hi) ^ hi, (c0018ar.bC - ((dG[23] ^ hi) ^ hi)) + ((dG[5] ^ hi) ^ hi)) - ((dG[1] ^ hi) ^ hi);
            int i4 = iE2;
            if (iE2 < 0) {
                i4 = (dG[0] ^ hi) ^ hi;
            }
            if (i4 > ((dG[18] ^ hi) ^ hi)) {
                i4 = (dG[18] ^ hi) ^ hi;
            }
            this.f278c = C0075cu.f404a[i4 + ((dG[23] ^ hi) ^ hi)];
        } else if (c0018ar.bC >= ((dG[34] ^ hi) ^ hi) && c0018ar.bC <= ((dG[25] ^ hi) ^ hi)) {
            int iE3 = C0007ag.e((dG[0] ^ hi) ^ hi, ((this.f244ar == ((dG[1] ^ hi) ^ hi) ? (dG[106] ^ hi) ^ hi : c0018ar.bC) - (this.f244ar == ((dG[1] ^ hi) ^ hi) ? (dG[106] ^ hi) ^ hi : (dG[34] ^ hi) ^ hi)) + ((dG[5] ^ hi) ^ hi)) - ((dG[1] ^ hi) ^ hi);
            int i5 = iE3;
            if (iE3 < 0) {
                i5 = (dG[0] ^ hi) ^ hi;
            }
            if (i5 > ((dG[18] ^ hi) ^ hi)) {
                i5 = (dG[18] ^ hi) ^ hi;
            }
            if (this.f244ar == ((dG[1] ^ hi) ^ hi)) {
                i5 = (dG[0] ^ hi) ^ hi;
            }
            this.f278c = C0075cu.f404a[i5 + (this.f244ar == ((dG[1] ^ hi) ^ hi) ? (dG[106] ^ hi) ^ hi : (dG[34] ^ hi) ^ hi)];
        } else if (c0018ar.bC >= ((dG[41] ^ hi) ^ hi) && c0018ar.bC <= ((dG[42] ^ hi) ^ hi)) {
            int iE4 = C0007ag.e((dG[0] ^ hi) ^ hi, (c0018ar.bC - ((dG[41] ^ hi) ^ hi)) + ((dG[5] ^ hi) ^ hi)) - ((dG[1] ^ hi) ^ hi);
            int i6 = iE4;
            if (iE4 < 0) {
                i6 = (dG[0] ^ hi) ^ hi;
            }
            if (i6 > ((dG[18] ^ hi) ^ hi)) {
                i6 = (dG[18] ^ hi) ^ hi;
            }
            this.f278c = C0075cu.f404a[i6 + ((dG[41] ^ hi) ^ hi)];
        } else if (c0018ar.bC < ((dG[78] ^ hi) ^ hi) || c0018ar.bC > ((dG[107] ^ hi) ^ hi)) {
            this.f278c = c0018ar;
        } else {
            int iE5 = C0007ag.e((dG[0] ^ hi) ^ hi, (c0018ar.bC - ((dG[78] ^ hi) ^ hi)) + ((dG[5] ^ hi) ^ hi)) - ((dG[1] ^ hi) ^ hi);
            int i7 = iE5;
            if (iE5 < 0) {
                i7 = (dG[0] ^ hi) ^ hi;
            }
            if (i7 > ((dG[18] ^ hi) ^ hi)) {
                i7 = (dG[18] ^ hi) ^ hi;
            }
            this.f278c = C0075cu.f404a[i7 + ((dG[78] ^ hi) ^ hi)];
        }
        this.gz = i2;
        this.cE = (dG[0] ^ hi) ^ hi;
        int i8 = (dG[0] ^ hi) ^ hi;
        this.gX = i8;
        this.gS = i8;
        this.gl = i8;
        this.hB = i8;
        this.hI = i8;
        this.hz = i8;
        this.hx = i8;
        this.gs = i8;
        this.gn = i8;
        this.f286e = null;
        this.f297f = null;
        this.f257c = null;
        this.dy = (dG[0] ^ hi) ^ hi;
    }

    public void cH() {
        if (N.ah || this.cw || this.f316cJ || this.f270cg || this.bW || this.cL || this.f244ar == ((dG[1] ^ hi) ^ hi)) {
            return;
        }
        if (!this.cA || bL || this.y < 0) {
            if (this.cA || this.y < 0) {
                this.hj += (dG[1] ^ hi) ^ hi;
                if (this.dt < ((dG[21] ^ hi) ^ hi) || this.dt >= ((dG[23] ^ hi) ^ hi)) {
                    return;
                }
                if ((this.hj == ((dG[44] ^ hi) ^ hi) || this.hj == ((dG[70] ^ hi) ^ hi)) && !C0073cs.aJ) {
                    C0073cs.a().b((dG[6] ^ hi) ^ hi, this.gV + ((dG[16] ^ hi) ^ hi), this.gq);
                    C0073cs.a().b((dG[1] ^ hi) ^ hi, this.gV - ((dG[16] ^ hi) ^ hi), this.gq);
                    n((dG[1] ^ hi) ^ hi);
                }
                if (this.hj > ((dG[70] ^ hi) ^ hi)) {
                    switch (this.ht) {
                        case 0:
                            if (C0073cs.ih % ((dG[31] ^ hi) ^ hi) == 0) {
                                C0011ak.a((dG[52] ^ hi) ^ hi, this, (dG[1] ^ hi) ^ hi);
                            }
                            if (this.dt >= ((dG[22] ^ hi) ^ hi) && C0073cs.ih % ((dG[5] ^ hi) ^ hi) == 0) {
                                C0011ak.a((dG[80] ^ hi) ^ hi, this, (dG[1] ^ hi) ^ hi);
                                break;
                            }
                            break;
                        case 1:
                            if (C0073cs.ih % ((dG[5] ^ hi) ^ hi) == 0) {
                                C0011ak.a((dG[80] ^ hi) ^ hi, this, (dG[1] ^ hi) ^ hi);
                            }
                            if (this.dt >= ((dG[22] ^ hi) ^ hi) && C0073cs.ih % ((dG[7] ^ hi) ^ hi) == 0) {
                                C0011ak.a((dG[52] ^ hi) ^ hi, this, (dG[1] ^ hi) ^ hi);
                            }
                            if (this.dt >= ((dG[22] ^ hi) ^ hi) && C0073cs.ih % ((dG[31] ^ hi) ^ hi) == 0) {
                                C0011ak.a((dG[81] ^ hi) ^ hi, this, (dG[1] ^ hi) ^ hi);
                                break;
                            }
                            break;
                        case 2:
                            if (C0073cs.ih % ((dG[5] ^ hi) ^ hi) == 0) {
                                C0011ak.a((dG[81] ^ hi) ^ hi, this, (dG[1] ^ hi) ^ hi);
                            }
                            if (this.dt >= ((dG[22] ^ hi) ^ hi) && C0073cs.ih % ((dG[31] ^ hi) ^ hi) == 0) {
                                C0011ak.a((dG[52] ^ hi) ^ hi, this, (dG[1] ^ hi) ^ hi);
                                break;
                            }
                            break;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gK() {
        if (!this.cA) {
            C0018ar c0018ar = this.f278c;
            if (this.a != null) {
                c0018ar = this.a.a;
            }
            if (c0018ar != null) {
                if (this.f246a != null) {
                    this.f296a = new C0042bo[this.f246a.length];
                    for (int i2 = (dG[0] ^ hi) ^ hi; i2 < this.f246a.length; i2++) {
                        this.f296a[i2] = new C0042bo();
                        this.f296a[i2].f187b = C0075cu.f364a[c0018ar.bH - ((dG[1] ^ hi) ^ hi)];
                        this.f296a[i2].b = this.f246a[i2];
                    }
                    this.f246a = null;
                    return;
                }
                if (this.f299g != null) {
                    this.f296a = new C0042bo[this.f299g.length];
                    for (int i3 = (dG[0] ^ hi) ^ hi; i3 < this.f299g.length; i3++) {
                        this.f296a[i3] = new C0042bo();
                        this.f296a[i3].f187b = C0075cu.f364a[c0018ar.bH - ((dG[1] ^ hi) ^ hi)];
                        this.f296a[i3].h = this.f299g[i3];
                    }
                    this.f299g = null;
                    return;
                }
                return;
            }
            return;
        }
        C0018ar c0018ar2 = this.f278c;
        if (this.a != null) {
            c0018ar2 = this.a.a;
        }
        if (c0018ar2 != null) {
            cT cTVar = new cT(Y.b("\u001e8\u0001\u0005"));
            cT cTVar2 = new cT(Y.b("\u001e6\u0006\u0006\u001a"));
            if (this.f254m != null) {
                cTVar2.addElement(this.f254m);
            } else if (this.f242e != null) {
                cTVar.addElement(this.f242e);
            }
            this.f296a = new C0042bo[cTVar.size() + cTVar2.size()];
            for (int i4 = (dG[0] ^ hi) ^ hi; i4 < cTVar.size(); i4++) {
                this.f296a[i4] = new C0042bo();
                this.f296a[i4].f187b = C0075cu.f364a[c0018ar2.bH - ((dG[1] ^ hi) ^ hi)];
                if (!m198z()) {
                    this.f296a[i4].b = (cO) cTVar.elementAt(i4);
                }
            }
            for (int i5 = (dG[0] ^ hi) ^ hi; i5 < cTVar2.size(); i5++) {
                this.f296a[i5 + cTVar.size()] = new C0042bo();
                this.f296a[i5 + cTVar.size()].f187b = C0075cu.f364a[c0018ar2.bH - ((dG[1] ^ hi) ^ hi)];
                this.f296a[i5 + cTVar.size()].h = (C0059ce) cTVar2.elementAt(i5);
            }
            int i6 = (dG[0] ^ hi) ^ hi;
            if (this.f242e != null) {
                i6 = (dG[1] ^ hi) ^ hi;
            } else if (this.f254m != null) {
                i6 = (dG[4] ^ hi) ^ hi;
            }
            if (cTVar.size() == 0 && cTVar2.size() == 0) {
                gL();
            }
            if (!this.cA || m198z() || this.co) {
                return;
            }
            C0014an.a().a(cTVar, cTVar2, i6);
            this.co = (dG[1] ^ hi) ^ hi;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ca() {
        this.bU = (dG[0] ^ hi) ^ hi;
        this.bo = (dG[0] ^ hi) ^ hi;
        this.dA = (dG[0] ^ hi) ^ hi;
        this.dy = (dG[0] ^ hi) ^ hi;
        this.f276dF += (dG[1] ^ hi) ^ hi;
        if (this.f276dF > ((dG[36] ^ hi) ^ hi)) {
            this.f276dF = (dG[0] ^ hi) ^ hi;
        }
        if (this.f276dF % ((dG[20] ^ hi) ^ hi) < ((dG[2] ^ hi) ^ hi)) {
            this.gE = (dG[0] ^ hi) ^ hi;
        } else {
            this.gE = (dG[1] ^ hi) ^ hi;
        }
        gF();
        if (!this.cA) {
            this.dD += (dG[1] ^ hi) ^ hi;
            if (this.dD > ((dG[70] ^ hi) ^ hi)) {
                this.dD = (dG[0] ^ hi) ^ hi;
                this.f232a = null;
            }
        }
        cH();
        if (this.cA && C0075cu.Z.size() != 0 && C0023aw.f175h == ((dG[70] ^ hi) ^ hi)) {
            C0059ce c0059ce = (C0059ce) C0075cu.Z.elementAt((dG[0] ^ hi) ^ hi);
            if (c0059ce.cK) {
                if (c0059ce.hw != ((dG[4] ^ hi) ^ hi)) {
                    c0059ce.f(this.gV + ((dG[79] ^ hi) ^ hi), this.gq, (dG[0] ^ hi) ^ hi);
                }
                System.currentTimeMillis();
                if (C0007ag.j((this.gV + ((dG[79] ^ hi) ^ hi)) - c0059ce.gV) <= ((dG[8] ^ hi) ^ hi)) {
                    c0059ce.cK = (dG[0] ^ hi) ^ hi;
                }
            } else {
                if (c0059ce.hw != ((dG[4] ^ hi) ^ hi)) {
                    c0059ce.f(this.gV - ((dG[79] ^ hi) ^ hi), this.gq, (dG[0] ^ hi) ^ hi);
                }
                System.currentTimeMillis();
                if (C0007ag.j((this.gV - ((dG[79] ^ hi) ^ hi)) - c0059ce.gV) <= ((dG[8] ^ hi) ^ hi)) {
                    c0059ce.cK = (dG[1] ^ hi) ^ hi;
                }
            }
            if (C0073cs.ih % ((dG[24] ^ hi) ^ hi) == 0) {
                c0059ce.v(Y.b("+Ớ\rG\u000b\u009c\u001fO\u000b\u0000\u0003"));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(int i2, int i3) {
        cB.bZ();
        C0007ag.k(new StringBuffer().append(Y.b(":0=3H5=&&!N\u001fUE")).append(i2).append(Y.b("H\fSG")).append(i3).toString());
        this.f232a = null;
        if (this.gq - i3 == 0) {
            this.gV = i2;
            ca = (dG[0] ^ hi) ^ hi;
            cs = (dG[0] ^ hi) ^ hi;
        } else {
            this.hw = (dG[14] ^ hi) ^ hi;
            this.bF = i2;
            this.dD = i3;
            this.f276dF = (dG[0] ^ hi) ^ hi;
            m206c().gv = i2;
            m206c().gm = i3;
        }
    }

    public final void j(int i2, int i3) {
        if (i2 == ((dG[6] ^ hi) ^ hi)) {
            this.P.removeAllElements();
        } else if (a(i3) != null) {
            this.P.removeElement(a(i3));
        }
    }

    public final void c(short s, short s2) {
        this.v = s;
        this.f308H = s2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gL() {
        this.cD = (dG[0] ^ hi) ^ hi;
        this.bN = (dG[0] ^ hi) ^ hi;
        this.bO = (dG[0] ^ hi) ^ hi;
        this.aK = (dG[0] ^ hi) ^ hi;
        if (this.cA && this.hw != ((dG[23] ^ hi) ^ hi) && this.hw != ((dG[2] ^ hi) ^ hi)) {
            this.f310cC = (dG[0] ^ hi) ^ hi;
        }
        C0075cu.m227a().iT = (dG[0] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void gM() {
        if (this.cA) {
            int i2 = (dG[0] ^ hi) ^ hi;
            int i3 = (dG[6] ^ hi) ^ hi;
            cE[] cEVarArr = this.f279c;
            for (int i4 = (dG[0] ^ hi) ^ hi; i4 < cEVarArr.length; i4++) {
                if (cEVarArr[i4] != null && (cEVarArr[i4].a.aJ == ((dG[10] ^ hi) ^ hi) || cEVarArr[i4].a.aJ == ((dG[9] ^ hi) ^ hi))) {
                    i3 = cEVarArr[i4].a.e >= 0 ? (short) (F + cEVarArr[i4].a.e) : cEVarArr[i4].a.O;
                    i2 = (dG[1] ^ hi) ^ hi;
                    break;
                }
            }
            this.cj = (dG[0] ^ hi) ^ hi;
            this.f288ct = (dG[0] ^ hi) ^ hi;
            this.cl = (dG[0] ^ hi) ^ hi;
            this.s = ((dG[6] ^ hi) ^ hi) == true ? (short) 1 : (short) 0;
            if (i3 == ((dG[91] ^ hi) ^ hi) || i3 == ((dG[92] ^ hi) ^ hi) || i3 == ((dG[93] ^ hi) ^ hi)) {
                this.cj = (dG[1] ^ hi) ^ hi;
            } else if (i3 == ((dG[94] ^ hi) ^ hi)) {
                this.cl = (dG[1] ^ hi) ^ hi;
            } else if (i3 == ((dG[95] ^ hi) ^ hi)) {
                this.f288ct = (dG[1] ^ hi) ^ hi;
            } else if (i3 >= F) {
                this.s = i3 == true ? (short) 1 : (short) 0;
            }
            this.bP = i2;
            if (C0023aw.l()) {
                this.bP = (dG[0] ^ hi) ^ hi;
            }
        }
        if (this.bP) {
            if (this.gk - this.gq <= ((dG[29] ^ hi) ^ hi)) {
                this.gB = this.gV;
            }
            if (this.gr < ((dG[24] ^ hi) ^ hi)) {
                this.gr = C0007ag.j(this.gB - this.gV);
            }
            if (this.gr < ((dG[58] ^ hi) ^ hi) || this.gk - this.gq <= ((dG[36] ^ hi) ^ hi) || this.f290cv || this.bX) {
                return;
            }
            int i5 = this.ht;
            int i6 = this.f275bU;
            int i7 = this.hf;
            this.gU = i6;
            this.gI = i5;
            this.hG = (dG[36] ^ hi) ^ hi;
            if (this.gU < 0) {
                this.gU = (dG[0] ^ hi) ^ hi;
                this.hu = C0075cu.iR + C0073cs.cl + ((dG[70] ^ hi) ^ hi);
                this.hM = (dG[87] ^ hi) ^ hi;
            } else if (this.gU == ((dG[1] ^ hi) ^ hi)) {
                this.gU = (dG[4] ^ hi) ^ hi;
                this.hu = C0075cu.iR - ((dG[24] ^ hi) ^ hi);
                this.hM = (dG[96] ^ hi) ^ hi;
            }
            this.hk = (dG[86] ^ hi) ^ hi;
            this.gY = this.gq;
            this.hK = (dG[0] ^ hi) ^ hi;
            this.hc = (dG[0] ^ hi) ^ hi;
            this.cy = (dG[0] ^ hi) ^ hi;
            this.bX = (dG[0] ^ hi) ^ hi;
            this.f290cv = (dG[1] ^ hi) ^ hi;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void v(String str) {
        if (C0084g.j && str.toLowerCase().startsWith(Y.b("\u001b\u0014\u0001G\u001bǕR\u001f\u0000Ẑ"))) {
            C0084g.i = (dG[1] ^ hi) ^ hi;
        }
        if (this.f234a == null) {
            this.f234a = new cA();
        }
        this.f234a.a(str, (dG[0] ^ hi) ^ hi, (C0059ce) null, (dG[0] ^ hi) ^ hi);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0176  */
    public void cA() {
        int i2;
        if (this.cA && this.hw == ((dG[8] ^ hi) ^ hi) && this.gE == ((dG[16] ^ hi) ^ hi) && this.hj > ((dG[29] ^ hi) ^ hi) && C0073cs.ih % ((dG[29] ^ hi) ^ hi) == 0) {
            aY.a();
        }
        if (this.f238b == null || a() == null || this.cE >= a().length) {
            return;
        }
        if (this.f238b == null) {
            i2 = (dG[0] ^ hi) ^ hi;
        } else if (this.f238b.bC >= 0 && this.f238b.bC <= ((dG[18] ^ hi) ^ hi)) {
            i2 = (dG[1] ^ hi) ^ hi;
        } else if (this.f238b.bC >= ((dG[23] ^ hi) ^ hi) && this.f238b.bC <= ((dG[29] ^ hi) ^ hi)) {
            i2 = (dG[1] ^ hi) ^ hi;
        } else if (this.f238b.bC >= ((dG[34] ^ hi) ^ hi) && this.f238b.bC <= ((dG[25] ^ hi) ^ hi)) {
            i2 = (dG[1] ^ hi) ^ hi;
        } else if (this.f238b.bC < ((dG[41] ^ hi) ^ hi) || this.f238b.bC > ((dG[42] ^ hi) ^ hi)) {
            i2 = (dG[0] ^ hi) ^ hi;
        } else {
            i2 = (dG[1] ^ hi) ^ hi;
        }
        if (i2 != 0) {
            if ((this.cA || (!this.cA && this.gV >= C0075cu.iR && this.gV <= C0075cu.iR + C0073cs.cl)) && C0073cs.ih % ((dG[2] ^ hi) ^ hi) == 0) {
                if (this.gE == ((dG[21] ^ hi) ^ hi) || this.gE == ((dG[8] ^ hi) ^ hi) || this.gE == ((dG[13] ^ hi) ^ hi)) {
                    aY.a();
                } else {
                    aY.a();
                }
            }
        }
    }

    @Override // nro.InterfaceC0078cx
    /* JADX INFO: renamed from: t, reason: collision with other method in class */
    public final int mo203t() {
        return this.gV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cm() {
        if (this.f296a != null) {
            for (int i2 = (dG[0] ^ hi) ^ hi; i2 < this.f296a.length; i2++) {
                if (this.f296a[i2] != null) {
                    if (this.f296a[i2].b != null) {
                        if (!this.f296a[i2].bs) {
                            this.f296a[i2].b.dj();
                            this.f296a[i2].b.t = this;
                            if (this.cA) {
                                m206c();
                                m206c();
                                int i3 = (dG[1] ^ hi) ^ hi;
                                new Random().nextInt((dG[13] ^ hi) ^ hi);
                            }
                            int iMo200u = this.f296a[i2].b.dN >> ((dG[1] ^ hi) ^ hi);
                            if (this.f296a[i2].b.O()) {
                                iMo200u = this.f296a[i2].b.mo200u() + ((dG[29] ^ hi) ^ hi);
                            }
                            C0075cu.c(this.f296a[i2].b.f205do, this.f296a[i2].b.dq - iMo200u, this.f275bU);
                            this.f296a[i2].bs = (dG[1] ^ hi) ^ hi;
                        }
                    } else if (this.f296a[i2].h != null && !this.f296a[i2].bs) {
                        if (this.f296a[i2].h.hf >= 0) {
                            this.f296a[i2].h.gO();
                        }
                        C0075cu.c(this.f296a[i2].h.gV, this.f296a[i2].h.gq - (this.f296a[i2].h.eL >> ((dG[1] ^ hi) ^ hi)), this.f275bU);
                        this.f296a[i2].bs = (dG[1] ^ hi) ^ hi;
                    }
                    this.f296a[i2].bC += (dG[1] ^ hi) ^ hi;
                    if (this.f296a[i2].bC >= this.f296a[i2].f187b.a.length) {
                        this.f296a[i2] = null;
                    }
                }
            }
        }
        if (this.gJ < 0 || this.f266d == null || C0073cs.ih % ((dG[4] ^ hi) ^ hi) != 0) {
            return;
        }
        this.gJ += (dG[1] ^ hi) ^ hi;
        if (this.gJ >= this.f266d.a.length) {
            this.gJ = (dG[6] ^ hi) ^ hi;
            this.f266d = null;
        }
    }

    public final C0016ap a(C0019as c0019as) {
        for (int i2 = (dG[0] ^ hi) ^ hi; i2 < this.N.size(); i2++) {
            if (((C0016ap) this.N.elementAt(i2)).a.S == c0019as.S) {
                return (C0016ap) this.N.elementAt(i2);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C, reason: collision with other method in class */
    public static boolean m204C() {
        return (C0023aw.f175h == ((dG[1] ^ hi) ^ hi) || C0023aw.f175h == ((dG[33] ^ hi) ^ hi) || C0023aw.f175h == ((dG[149] ^ hi) ^ hi) || C0023aw.f175h == ((dG[8] ^ hi) ^ hi) || C0023aw.f175h == ((dG[26] ^ hi) ^ hi) || C0023aw.f175h == ((dG[11] ^ hi) ^ hi) || C0023aw.f175h == ((dG[12] ^ hi) ^ hi) || C0023aw.f175h == ((dG[71] ^ hi) ^ hi) || C0023aw.f175h == ((dG[150] ^ hi) ^ hi) || C0023aw.f175h == ((dG[39] ^ hi) ^ hi)) ? (dG[1] ^ hi) ^ hi : (dG[0] ^ hi) ^ hi;
    }

    public final void gN() {
        this.gQ = this.gD;
        this.gu = this.cg;
        this.hJ = this.cv;
        this.hP = this.f261bY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: D, reason: collision with other method in class */
    public final boolean m205D() {
        return (this.al == ((dG[5] ^ hi) ^ hi) || this.al == ((dG[17] ^ hi) ^ hi)) ? (dG[1] ^ hi) ^ hi : (dG[0] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static C0059ce m206c() {
        if (f271o == null) {
            C0059ce c0059ce = new C0059ce();
            f271o = c0059ce;
            c0059ce.cA = (dG[1] ^ hi) ^ hi;
            f271o.bY = (dG[1] ^ hi) ^ hi;
        }
        return f271o;
    }

    public static void ce() {
        m206c().f287a = null;
        for (int i2 = (dG[0] ^ hi) ^ hi; i2 < m206c().f233a.length; i2++) {
            if (m206c().f233a[i2] != null && m206c().f233a[i2].a.aJ == ((dG[16] ^ hi) ^ hi)) {
                m206c().f233a[i2] = null;
            }
        }
        cW.cV();
    }

    public void v(aA aAVar) {
        if (D.N) {
            return;
        }
        for (int i2 = (dG[0] ^ hi) ^ hi; i2 < this.P.size(); i2++) {
            C0069co c0069co = (C0069co) this.P.elementAt(i2);
            if (c0069co.cJ == 0) {
                int i3 = (dG[1] ^ hi) ^ hi;
                if (c0069co.bu == 0) {
                    i3 = (this.hw == ((dG[1] ^ hi) ^ hi) || this.hw == ((dG[18] ^ hi) ^ hi)) ? (dG[1] ^ hi) ^ hi : (dG[0] ^ hi) ^ hi;
                }
                if (i3 != 0) {
                    c0069co.af(aAVar);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cd() {
        if (C0073cs.ih % ((dG[29] ^ hi) ^ hi) != 0 || this.hf < 0) {
            return;
        }
        this.bi = (dG[1] ^ hi) ^ hi;
        for (int i2 = (dG[0] ^ hi) ^ hi; i2 < C0075cu.Z.size(); i2++) {
            C0059ce c0059ce = null;
            try {
                c0059ce = (C0059ce) C0075cu.Z.elementAt(i2);
            } catch (Exception e2) {
            }
            if (c0059ce != null && !c0059ce.equals(this) && ((c0059ce.gq == this.gq && C0007ag.j(c0059ce.gV - this.gV) < ((dG[77] ^ hi) ^ hi)) || (this.gq - c0059ce.gq < ((dG[12] ^ hi) ^ hi) && this.gq - c0059ce.gq > 0 && C0007ag.j(c0059ce.gV - this.gV) < ((dG[10] ^ hi) ^ hi)))) {
                this.bi = (dG[0] ^ hi) ^ hi;
            }
        }
        for (int i3 = (dG[0] ^ hi) ^ hi; i3 < C0075cu.ab.size(); i3++) {
            cW cWVar = null;
            try {
                cWVar = (cW) C0075cu.ab.elementAt(i3);
            } catch (Exception e3) {
            }
            if (cWVar != null && cWVar.gq == this.gq && C0007ag.j(cWVar.gV - this.gV) < ((dG[10] ^ hi) ^ hi)) {
                this.bi = (dG[0] ^ hi) ^ hi;
            }
        }
    }

    public void db() {
        this.bD = this.gq;
        this.f276dF = (dG[0] ^ hi) ^ hi;
        this.bF = (dG[0] ^ hi) ^ hi;
        this.hw = (dG[8] ^ hi) ^ hi;
        this.dA = this.f275bU << ((dG[4] ^ hi) ^ hi);
        this.dy = (dG[0] ^ hi) ^ hi;
        this.gq = C0023aw.l(this.gq) + ((dG[7] ^ hi) ^ hi);
        if (this.cA) {
            if (this.gV - this.gv == 0 && this.gq - this.gm == 0) {
                return;
            }
            if (C0007ag.j(m206c().gV - m206c().gv) > ((dG[83] ^ hi) ^ hi) || C0007ag.j(m206c().gq - m206c().gm) > ((dG[10] ^ hi) ^ hi)) {
                C0014an.a().dJ();
            }
        }
    }

    public static void bW() {
        if (cO.a[(dG[70] ^ hi) ^ hi].d == null) {
            cO.a[(dG[70] ^ hi) ^ hi].d = new C0070cp();
            String strB = Y.b("G8\u0001\u0005GPB");
            if ("".getClass().getResourceAsStream(strB) != null) {
                cO.a[(dG[70] ^ hi) ^ hi].d.y(new StringBuffer().append(strB).append(Y.b("G\u0011\u000f\u0013\t")).toString());
                cO.a[(dG[70] ^ hi) ^ hi].d.K = bQ.b(new StringBuffer().append(strB).append(Y.b("G\u001c\u0003\u0000F\u0015\u001c\b")).toString());
            } else {
                C0014an.a().t((dG[70] ^ hi) ^ hi);
            }
            cO.aj.addElement(Y.b("]E"));
        }
    }

    public final void a(aA aAVar, short[] sArr, int i2, int i3, int i4, boolean z) {
        int i5 = (dG[0] ^ hi) ^ hi;
        int i6 = (dG[0] ^ hi) ^ hi;
        if (this.hw == ((dG[18] ^ hi) ^ hi)) {
            i5 = (dG[16] ^ hi) ^ hi;
            i6 = (dG[26] ^ hi) ^ hi;
        }
        if (this.hw == ((dG[1] ^ hi) ^ hi)) {
            if (this.f276dF % ((dG[20] ^ hi) ^ hi) < ((dG[2] ^ hi) ^ hi)) {
                i5 = (dG[16] ^ hi) ^ hi;
                i6 = (dG[26] ^ hi) ^ hi;
            } else {
                i5 = (dG[16] ^ hi) ^ hi;
                i6 = (dG[27] ^ hi) ^ hi;
            }
        }
        if (this.hw == ((dG[4] ^ hi) ^ hi)) {
            if (this.gE <= ((dG[17] ^ hi) ^ hi)) {
                i5 = (dG[19] ^ hi) ^ hi;
                i6 = (dG[26] ^ hi) ^ hi;
            } else {
                i5 = (dG[19] ^ hi) ^ hi;
                i6 = (dG[27] ^ hi) ^ hi;
            }
        }
        if (this.hw == ((dG[17] ^ hi) ^ hi) || this.hw == ((dG[21] ^ hi) ^ hi)) {
            i5 = (dG[2] ^ hi) ^ hi;
            i6 = (dG[29] ^ hi) ^ hi;
        }
        if (this.hw == ((dG[5] ^ hi) ^ hi)) {
            if (this.gE == ((dG[16] ^ hi) ^ hi)) {
                i5 = (dG[2] ^ hi) ^ hi;
                i6 = (dG[14] ^ hi) ^ hi;
            } else {
                i5 = (dG[2] ^ hi) ^ hi;
                i6 = (dG[29] ^ hi) ^ hi;
            }
        }
        if (this.hw == ((dG[8] ^ hi) ^ hi)) {
            if (this.gE == ((dG[16] ^ hi) ^ hi)) {
                i5 = (dG[0] ^ hi) ^ hi;
                i6 = (dG[9] ^ hi) ^ hi;
            } else {
                i5 = (dG[2] ^ hi) ^ hi;
                i6 = (dG[11] ^ hi) ^ hi;
            }
        }
        if (this.f280aw > 0) {
            i5 = (dG[2] ^ hi) ^ hi;
            i6 = (dG[27] ^ hi) ^ hi;
        }
        if (this.f238b != null && a() != null && this.cE < a().length) {
            i5 = (dG[6] ^ hi) ^ hi;
            i6 = (dG[26] ^ hi) ^ hi;
        }
        this.hL += (dG[1] ^ hi) ^ hi;
        if (this.hL > ((dG[127] ^ hi) ^ hi)) {
            this.hL = (dG[0] ^ hi) ^ hi;
        }
        int length = (byte) ((this.hL / ((dG[5] ^ hi) ^ hi)) % sArr.length);
        if (!z) {
            if (sArr.length == ((dG[4] ^ hi) ^ hi)) {
                length = (dG[1] ^ hi) ^ hi;
            }
            if (sArr.length == ((dG[17] ^ hi) ^ hi)) {
                if (sArr[(dG[4] ^ hi) ^ hi] >= 0) {
                    length = (dG[4] ^ hi) ^ hi;
                    if (C0073cs.ih % ((dG[8] ^ hi) ^ hi) > ((dG[2] ^ hi) ^ hi)) {
                        length = (dG[1] ^ hi) ^ hi;
                    }
                } else {
                    length = (dG[1] ^ hi) ^ hi;
                }
            }
        } else if (sArr.length > ((dG[1] ^ hi) ^ hi) && ((length == 0 || length == ((dG[1] ^ hi) ^ hi)) && this.hw != ((dG[1] ^ hi) ^ hi) && this.hw != ((dG[18] ^ hi) ^ hi))) {
            this.hL = (dG[0] ^ hi) ^ hi;
            length = (dG[0] ^ hi) ^ hi;
            if (C0073cs.ih % ((dG[8] ^ hi) ^ hi) > ((dG[2] ^ hi) ^ hi)) {
                length = (dG[1] ^ hi) ^ hi;
            }
        }
        C0020at.b(aAVar, sArr[length], i2 + (i4 == ((dG[1] ^ hi) ^ hi) ? -i5 : i5), i3 - i6, i4 == ((dG[1] ^ hi) ^ hi) ? (dG[0] ^ hi) ^ hi : (dG[4] ^ hi) ^ hi, C0033bf.cu);
    }

    public final void ac(aA aAVar) {
        this.hj = (dG[0] ^ hi) ^ hi;
        C0017aq[] c0017aqArrA = a();
        this.gE = c0017aqArrA[this.cE].bC;
        r(aAVar);
        if (this.f275bU == ((dG[1] ^ hi) ^ hi)) {
            if (this.f286e != null) {
                if (this.hz == 0) {
                    this.hz = c0017aqArrA[this.cE].bB;
                }
                if (this.gl == 0) {
                    this.gl = c0017aqArrA[this.cE].bF;
                }
                C0020at.b(aAVar, this.f286e.a[this.gn].bB, this.gV + this.hz + this.f286e.a[this.gn].bC, this.gq + this.gl + this.f286e.a[this.gn].bH, (dG[0] ^ hi) ^ hi, (dG[17] ^ hi) ^ hi);
                this.gn += (dG[1] ^ hi) ^ hi;
                if (this.gn >= this.f286e.a.length) {
                    this.f286e = null;
                    int i2 = (dG[0] ^ hi) ^ hi;
                    this.gl = i2;
                    this.hz = i2;
                    this.gn = i2;
                }
            }
            if (this.f297f != null) {
                if (this.hI == 0) {
                    this.hI = c0017aqArrA[this.cE].cu;
                }
                if (this.gS == 0) {
                    this.gS = c0017aqArrA[this.cE].di;
                }
                C0020at.b(aAVar, this.f297f.a[this.gs].bB, this.gV + this.hI + this.f297f.a[this.gs].bC, this.gq + this.gS + this.f297f.a[this.gs].bH, (dG[0] ^ hi) ^ hi, (dG[17] ^ hi) ^ hi);
                this.gs += (dG[1] ^ hi) ^ hi;
                if (this.gs >= this.f297f.a.length) {
                    this.f297f = null;
                    int i3 = (dG[0] ^ hi) ^ hi;
                    this.gS = i3;
                    this.hI = i3;
                    this.gs = i3;
                }
            }
            if (this.f257c != null) {
                if (this.hB == 0) {
                    this.hB = c0017aqArrA[this.cE].bu;
                }
                if (this.gX == 0) {
                    this.gX = c0017aqArrA[this.cE].dm;
                }
                C0020at.b(aAVar, this.f257c.a[this.hx].bB, this.gV + this.hB + this.f257c.a[this.hx].bC, this.gq + this.gX + this.f257c.a[this.hx].bH, (dG[0] ^ hi) ^ hi, (dG[17] ^ hi) ^ hi);
                this.hx += (dG[1] ^ hi) ^ hi;
                if (this.hx >= this.f257c.a.length) {
                    this.f257c = null;
                    int i4 = (dG[0] ^ hi) ^ hi;
                    this.gX = i4;
                    this.hB = i4;
                    this.hx = i4;
                }
            }
        } else {
            if (this.f286e != null) {
                if (this.hz == 0) {
                    this.hz = c0017aqArrA[this.cE].bB;
                }
                if (this.gl == 0) {
                    this.gl = c0017aqArrA[this.cE].bF;
                }
                C0020at.b(aAVar, this.f286e.a[this.gn].bB, (this.gV - this.hz) - this.f286e.a[this.gn].bC, this.gq + this.gl + this.f286e.a[this.gn].bH, (dG[4] ^ hi) ^ hi, (dG[17] ^ hi) ^ hi);
                this.gn += (dG[1] ^ hi) ^ hi;
                if (this.gn >= this.f286e.a.length) {
                    this.f286e = null;
                    this.gn = (dG[0] ^ hi) ^ hi;
                    this.hz = (dG[0] ^ hi) ^ hi;
                    this.gl = (dG[0] ^ hi) ^ hi;
                }
            }
            if (this.f297f != null) {
                if (this.hI == 0) {
                    this.hI = c0017aqArrA[this.cE].cu;
                }
                if (this.gS == 0) {
                    this.gS = c0017aqArrA[this.cE].di;
                }
                C0020at.b(aAVar, this.f297f.a[this.gs].bB, (this.gV - this.hI) - this.f297f.a[this.gs].bC, this.gq + this.gS + this.f297f.a[this.gs].bH, (dG[4] ^ hi) ^ hi, (dG[17] ^ hi) ^ hi);
                this.gs += (dG[1] ^ hi) ^ hi;
                if (this.gs >= this.f297f.a.length) {
                    this.f297f = null;
                    this.gs = (dG[0] ^ hi) ^ hi;
                    this.hI = (dG[0] ^ hi) ^ hi;
                    this.gS = (dG[0] ^ hi) ^ hi;
                }
            }
            if (this.f257c != null) {
                if (this.hB == 0) {
                    this.hB = c0017aqArrA[this.cE].bu;
                }
                if (this.gX == 0) {
                    this.gX = c0017aqArrA[this.cE].dm;
                }
                C0020at.b(aAVar, this.f257c.a[this.hx].bB, (this.gV - this.hB) - this.f257c.a[this.hx].bC, this.gq + this.gX + this.f257c.a[this.hx].bH, (dG[4] ^ hi) ^ hi, (dG[17] ^ hi) ^ hi);
                this.hx += (dG[1] ^ hi) ^ hi;
                if (this.hx >= this.f257c.a.length) {
                    this.f257c = null;
                    this.hx = (dG[0] ^ hi) ^ hi;
                    this.hB = (dG[0] ^ hi) ^ hi;
                    this.gX = (dG[0] ^ hi) ^ hi;
                }
            }
        }
        this.cE += (dG[1] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gO() {
        C0075cu.m227a().f367di = (dG[1] ^ hi) ^ hi;
        C0075cu.m227a().bm = 0L;
        C0075cu.m227a().dc = (dG[1] ^ hi) ^ hi;
        C0075cu.m227a().bi = 0L;
        this.f280aw = ((dG[18] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0;
        C0011ak.a((dG[16] ^ hi) ^ hi, this, (dG[1] ^ hi) ^ hi);
        this.cq = (dG[1] ^ hi) ^ hi;
        this.gO = (dG[0] ^ hi) ^ hi;
    }

    public void cI() {
        if (this.H != null) {
            C0063ci c0063ci = this.H;
            this.H = null;
            c0063ci.gW();
        }
    }

    @Override // nro.InterfaceC0078cx
    /* JADX INFO: renamed from: r */
    public final int mo44r() {
        return (dG[12] ^ hi) ^ hi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public static C0059ce m207d() {
        if (f262n == null) {
            C0059ce c0059ce = new C0059ce();
            f262n = c0059ce;
            c0059ce.cA = (dG[0] ^ hi) ^ hi;
        }
        return f262n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void bU() {
        this.bM = (dG[0] ^ hi) ^ hi;
        if (this.f247bV) {
            this.f247bV = (dG[0] ^ hi) ^ hi;
            aY.a();
            C0014an.a().b(((dG[17] ^ hi) ^ hi) == true ? (byte) 1 : (byte) 0);
        }
        this.gV += this.dA * this.f275bU;
        this.gq += this.gy;
        this.gy += (dG[1] ^ hi) ^ hi;
        if (this.f276dF == 0) {
            this.gE = (dG[19] ^ hi) ^ hi;
        } else {
            this.gE = (dG[9] ^ hi) ^ hi;
        }
        if (this.gy == ((dG[45] ^ hi) ^ hi)) {
            this.gE = (dG[16] ^ hi) ^ hi;
        } else if (this.gy == ((dG[72] ^ hi) ^ hi)) {
            this.gE = (dG[21] ^ hi) ^ hi;
        } else if (this.gy == ((dG[6] ^ hi) ^ hi)) {
            this.gE = (dG[8] ^ hi) ^ hi;
        } else if (this.gy == 0) {
            this.gE = (dG[13] ^ hi) ^ hi;
        }
        if (this.gy == 0) {
            this.hw = (dG[18] ^ hi) ^ hi;
            this.dD = (dG[0] ^ hi) ^ hi;
            ((cR) this.f320R.firstElement()).bB = (dG[5] ^ hi) ^ hi;
            this.f276dF = (dG[0] ^ hi) ^ hi;
            this.dy = (dG[1] ^ hi) ^ hi;
        }
    }
}
